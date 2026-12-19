import bpy
import bmesh
import math
import os
import sys
from mathutils import Vector, Matrix

def clear_scene():
    bpy.ops.wm.read_factory_settings(use_empty=True)

def find_objects():
    arm = None
    meshes = []
    for o in bpy.data.objects:
        if o.type == 'ARMATURE':
            arm = o
        elif o.type == 'MESH':
            meshes.append(o)
    return arm, meshes

def keep_lod2(meshes):
    keep = None
    for m in meshes:
        if 'LOD2' in m.name:
            keep = m
            break
    if keep is None:
        keep = max(meshes, key=lambda o: len(o.data.vertices))
    for m in meshes:
        if m != keep:
            bpy.data.objects.remove(m, do_unlink=True)
    return keep

def detect_axes(arm):
    bpy.context.view_layer.update()
    bones = arm.pose.bones
    def bpos(name):
        return (arm.matrix_world @ bones[name].head) if name in bones else None

    toe_l = bpos('toe.L') or bpos('foot.L')
    foot_l = bpos('foot.L') or bpos('lowerLeg.L')
    if toe_l and foot_l:
        f = toe_l - foot_l
        f.z = 0.0
        fwd = f.normalized() if f.length > 1e-4 else Vector((0.0, -1.0, 0.0))
    else:
        fwd = Vector((0.0, -1.0, 0.0))
    up = Vector((0.0, 0.0, 1.0))
    # Character's right/left orthogonal vector
    right = fwd.cross(up).normalized()
    return fwd, right, up

def clean_kurta_weights(mesh_obj, arm, fwd, right):
    bpy.context.view_layer.update()
    bones = arm.pose.bones
    def bpos(name):
        return (arm.matrix_world @ bones[name].head) if name in bones else None

    arm_l = bpos('upperArm.L')
    arm_r = bpos('upperArm.R')
    hips_p = bpos('hips')
    chest_p = bpos('chest')
    if not (arm_l and arm_r and hips_p and chest_p):
        return

    center_r = 0.5 * (arm_l.dot(right) + arm_r.dot(right))
    arm_half_span = 0.5 * abs(arm_l.dot(right) - arm_r.dot(right))

    vg_map = {vg.index: vg.name for vg in mesh_obj.vertex_groups}
    name_to_vg = {vg.name: vg for vg in mesh_obj.vertex_groups}
    arm_bones = {'shoulder.L','upperArm.L','lowerArm.L','hand.L',
                 'shoulder.R','upperArm.R','lowerArm.R','hand.R'}
    leg_bones = {'upperLeg.L','lowerLeg.L','foot.L','toe.L',
                 'upperLeg.R','lowerLeg.R','foot.R','toe.R'}

    zs = [(mesh_obj.matrix_world @ v.co).z for v in mesh_obj.data.vertices]
    z_min, z_max = min(zs), max(zs)
    H = max(z_max - z_min, 1e-4)

    mw = mesh_obj.matrix_world
    cleaned_arm = 0
    cleaned_leg = 0

    for v in mesh_obj.data.vertices:
        wp = mw @ v.co
        lat = abs(wp.dot(right) - center_r)
        h_norm = (wp.z - z_min) / H

        # Core torso/kurta: eliminate arm bone bleed so arms moving don't stretch kurta!
        if lat < arm_half_span * 0.90 and 0.24 < h_norm < 0.78:
            removed = 0.0
            for g in list(v.groups):
                bname = vg_map.get(g.group, '')
                if bname in arm_bones and g.weight > 0.0:
                    removed += g.weight
                    name_to_vg[bname].remove([v.index])
            if removed > 0.0:
                target = 'chest' if h_norm > 0.55 else 'spine'
                if target in name_to_vg:
                    name_to_vg[target].add([v.index], removed, 'ADD')
                cleaned_arm += 1

        # Lower kurta skirt hem: keep mostly attached to hips/spine rather than legs
        if 0.30 < h_norm < 0.47:
            excess = 0.0
            for g in list(v.groups):
                bname = vg_map.get(g.group, '')
                if bname in leg_bones and g.weight > 0.18:
                    excess += (g.weight - 0.18)
                    name_to_vg[bname].add([v.index], 0.18, 'REPLACE')
            if excess > 0.0 and 'hips' in name_to_vg:
                name_to_vg['hips'].add([v.index], excess, 'ADD')
                cleaned_leg += 1

    bpy.context.view_layer.objects.active = mesh_obj
    mesh_obj.select_set(True)
    bpy.ops.object.vertex_group_normalize_all(lock_active=False)
    mesh_obj.select_set(False)
    print(f"Kurta weights cleaned: torso-arm={cleaned_arm}, hem-leg={cleaned_leg}")

def colorize_and_shade_chai_wala(mesh_obj, arm, fwd, right):
    mesh = mesh_obj.data
    mw = mesh_obj.matrix_world
    zs = [(mw @ v.co).z for v in mesh.vertices]
    z_min, z_max = min(zs), max(zs)
    H = max(z_max - z_min, 1e-4)

    bones = arm.pose.bones
    head_p = mw @ bones['head'].head if 'head' in bones else Vector((0, 0, z_min + 0.80 * H))
    arm_l_p = mw @ bones['upperArm.L'].head if 'upperArm.L' in bones else Vector((0.2 * H, 0, 0.65 * H))
    arm_r_p = mw @ bones['upperArm.R'].head if 'upperArm.R' in bones else Vector((-0.2 * H, 0, 0.65 * H))
    center_r = 0.5 * (arm_l_p.dot(right) + arm_r_p.dot(right))

    vg_map = {vg.index: vg.name for vg in mesh_obj.vertex_groups}

    SKIN = (0.80, 0.53, 0.36)
    HAIR = (0.62, 0.64, 0.68)
    DARK_GLASS = (0.10, 0.10, 0.13)
    KURTA = (0.94, 0.90, 0.84)
    JACKET = (0.44, 0.22, 0.11)
    GAMCHHA = (0.88, 0.34, 0.08)
    DHOTI = (0.90, 0.87, 0.80)
    SANDAL = (0.18, 0.10, 0.06)

    v_cols = []
    for v in mesh.vertices:
        wp = mw @ v.co
        h = (wp.z - z_min) / H
        lat = abs(wp.dot(right) - center_r)
        fwd_d = (wp - head_p).dot(fwd)

        arm_w = sum(g.weight for g in v.groups if vg_map.get(g.group,'') in ('lowerArm.L','hand.L','lowerArm.R','hand.R'))
        upper_arm_w = sum(g.weight for g in v.groups if vg_map.get(g.group,'') in ('upperArm.L','upperArm.R'))

        col = KURTA
        if h >= 0.715:
            if h > 0.895 or (fwd_d < -0.02 * H and h > 0.755):
                col = HAIR
            elif 0.836 <= h <= 0.872 and fwd_d > 0.04 * H and lat < 0.095 * H:
                col = DARK_GLASS
            elif 0.750 <= h <= 0.812 and fwd_d > 0.052 * H and lat < 0.088 * H:
                col = HAIR
            else:
                col = SKIN
        elif h >= 0.33:
            if arm_w > 0.42 and h < 0.50:
                col = SKIN
            elif upper_arm_w > 0.42:
                col = KURTA
            elif h < 0.435:
                col = KURTA
            else:
                if fwd_d > 0.032 * H and (0.045 * H <= lat <= 0.108 * H):
                    col = GAMCHHA
                elif fwd_d > 0.042 * H and lat < 0.032 * H and h > 0.64:
                    col = KURTA
                else:
                    col = JACKET
        elif h >= 0.075:
            col = DHOTI
        else:
            col = SANDAL if (h < 0.030 or (0.030 <= h <= 0.062 and fwd_d < 0.055 * H)) else SKIN

        v_cols.append(col)

    if 'Col' in mesh.color_attributes:
        mesh.color_attributes.remove(mesh.color_attributes['Col'])
    ca = mesh.color_attributes.new(name='Col', type='FLOAT_COLOR', domain='POINT')
    for i, c in enumerate(v_cols):
        ca.data[i].color = (c[0]**2.2, c[1]**2.2, c[2]**2.2, 1.0)

    mat = bpy.data.materials.new(name='ChaiWalaStylized')
    mat.use_nodes = True
    nt = mat.node_tree
    nt.nodes.clear()
    out = nt.nodes.new('ShaderNodeOutputMaterial')
    bsdf = nt.nodes.new('ShaderNodeBsdfPrincipled')
    bsdf.inputs['Roughness'].default_value = 0.62
    if 'Subsurface Weight' in bsdf.inputs:
        bsdf.inputs['Subsurface Weight'].default_value = 0.06
    attr = nt.nodes.new('ShaderNodeAttribute')
    attr.attribute_name = 'Col'
    nt.links.new(attr.outputs['Color'], bsdf.inputs['Base Color'])
    nt.links.new(bsdf.outputs['BSDF'], out.inputs['Surface'])

    mesh.materials.clear()
    mesh.materials.append(mat)
    print('Colorized Chai Wala mesh!')

def add_facial_shape_keys(mesh_obj, arm, fwd, right):
    mesh = mesh_obj.data
    mw = mesh_obj.matrix_world
    zs = [(mw @ v.co).z for v in mesh.vertices]
    z_min, z_max = min(zs), max(zs)
    H = max(z_max - z_min, 1e-4)

    bones = arm.pose.bones
    head_p = mw @ bones['head'].head if 'head' in bones else Vector((0, 0, z_min + 0.80 * H))

    mouth_c = Vector((head_p.x, head_p.y, z_min + 0.772 * H)) + fwd * (0.095 * H)
    eye_l_c = Vector((head_p.x, head_p.y, z_min + 0.848 * H)) + fwd * (0.085 * H) + right * (0.048 * H)
    eye_r_c = Vector((head_p.x, head_p.y, z_min + 0.848 * H)) + fwd * (0.085 * H) - right * (0.048 * H)
    cheek_l_c = Vector((head_p.x, head_p.y, z_min + 0.792 * H)) + fwd * (0.085 * H) + right * (0.068 * H)
    cheek_r_c = Vector((head_p.x, head_p.y, z_min + 0.792 * H)) + fwd * (0.085 * H) - right * (0.068 * H)

    inv_mw = mw.inverted()
    if not mesh.shape_keys:
        mesh_obj.shape_key_add(name='Basis')

    sk_jaw = mesh_obj.shape_key_add(name='JawOpen')
    sk_puff = mesh_obj.shape_key_add(name='CheeksPuff')
    sk_squint = mesh_obj.shape_key_add(name='EyesSquint')

    for i, v in enumerate(mesh.vertices):
        wp = mw @ v.co
        d_m = (wp - mouth_c).length / H
        if d_m < 0.095 and wp.z < mouth_c.z + 0.015 * H:
            w = math.cos(min(1.0, d_m / 0.095) * math.pi * 0.5) ** 1.5
            new_wp = wp + Vector((0, 0, -0.045 * H * w)) - fwd * (0.015 * H * w)
            sk_jaw.data[i].co = inv_mw @ new_wp

        d_cl = (wp - cheek_l_c).length / H
        d_cr = (wp - cheek_r_c).length / H
        if d_cl < 0.075 or d_cr < 0.075:
            w = math.cos(min(1.0, min(d_cl, d_cr) / 0.075) * math.pi * 0.5)
            side = right if d_cl < d_cr else -right
            new_wp = wp + (side * 0.030 + fwd * 0.025) * H * w
            sk_puff.data[i].co = inv_mw @ new_wp

        d_el = (wp - eye_l_c).length / H
        d_er = (wp - eye_r_c).length / H
        if d_el < 0.055 or d_er < 0.055:
            ec = eye_l_c if d_el < d_er else eye_r_c
            w = math.cos(min(1.0, min(d_el, d_er) / 0.055) * math.pi * 0.5)
            dz = (ec.z - wp.z) * 0.42 * w
            new_wp = wp + Vector((0, 0, dz))
            sk_squint.data[i].co = inv_mw @ new_wp

    return z_min, H, head_p

def make_mat(name, color, rough=0.4, metallic=0.0, emission=None, emission_strength=0.0, alpha=1.0):
    mat = bpy.data.materials.new(name=name)
    mat.use_nodes = True
    bsdf = mat.node_tree.nodes.get('Principled BSDF')
    bsdf.inputs['Base Color'].default_value = (color[0], color[1], color[2], 1.0)
    bsdf.inputs['Roughness'].default_value = rough
    bsdf.inputs['Metallic'].default_value = metallic
    if alpha < 1.0 and 'Alpha' in bsdf.inputs:
        bsdf.inputs['Alpha'].default_value = alpha
    if emission is not None and 'Emission Color' in bsdf.inputs:
        bsdf.inputs['Emission Color'].default_value = (emission[0], emission[1], emission[2], 1.0)
        bsdf.inputs['Emission Strength'].default_value = emission_strength
    return mat

def build_blender3d_alley(fwd, right, up, z_min, H):
    col = bpy.data.collections.new('Blender3DAlley')
    bpy.context.scene.collection.children.link(col)
    alley_objs = []

    def move_to_col(o):
        for c in list(o.users_collection): c.objects.unlink(o)
        col.objects.link(o)
        alley_objs.append(o)

    m_brick = bpy.data.materials.new('BrickWallMat')
    m_brick.use_nodes = True
    nt = m_brick.node_tree
    bsdf = nt.nodes.get('Principled BSDF')
    tc = nt.nodes.new('ShaderNodeTexCoord')
    brick = nt.nodes.new('ShaderNodeTexBrick')
    brick.inputs['Scale'].default_value = 5.5
    brick.inputs['Mortar Size'].default_value = 0.024
    brick.inputs['Mortar Smooth'].default_value = 0.25
    brick.inputs['Color1'].default_value = (0.44, 0.13, 0.03, 1.0)
    brick.inputs['Color2'].default_value = (0.64, 0.23, 0.05, 1.0)
    brick.inputs['Mortar'].default_value = (0.16, 0.11, 0.08, 1.0)
    brick.inputs['Brick Width'].default_value = 0.55
    brick.inputs['Row Height'].default_value = 0.24
    nt.links.new(tc.outputs['Object'], brick.inputs['Vector'])
    nt.links.new(brick.outputs['Color'], bsdf.inputs['Base Color'])
    bsdf.inputs['Roughness'].default_value = 0.85

    m_floor = make_mat('AlleyFloor', (0.21, 0.19, 0.20), rough=0.88)
    m_ledge = make_mat('AlleyLedge', (0.35, 0.28, 0.23), rough=0.80)
    m_can = make_mat('TrashCanMetal', (0.19, 0.20, 0.21), rough=0.45, metallic=0.65)
    m_paper = make_mat('Paper', (0.72, 0.68, 0.60), rough=0.92)

    bpy.ops.mesh.primitive_plane_add(size=10.0 * H, location=(0, 0, z_min - 0.002))
    fl = bpy.context.active_object; fl.name = 'AlleyFloorObj'
    fl.data.materials.append(m_floor); move_to_col(fl)

    back = -fwd
    # Left angled wall & right angled wall forming corner behind character
    bpy.ops.mesh.primitive_plane_add(size=6.0 * H, location=back * (1.28 * H) - right * (0.55 * H) + Vector((0,0,1.4*H)))
    w1 = bpy.context.active_object; w1.name = 'WallLeft'
    w1.rotation_euler = (math.radians(90), 0, math.radians(-22))
    w1.data.materials.append(m_brick); move_to_col(w1)

    bpy.ops.mesh.primitive_plane_add(size=6.0 * H, location=back * (1.10 * H) + right * (1.45 * H) + Vector((0,0,1.4*H)))
    w2 = bpy.context.active_object; w2.name = 'WallRight'
    w2.rotation_euler = (math.radians(90), 0, math.radians(68))
    w2.data.materials.append(m_brick); move_to_col(w2)

    # Concrete ledge along left wall base
    bpy.ops.mesh.primitive_cube_add(size=1.0, location=back * (1.21 * H) - right * (0.50 * H) + Vector((0,0,z_min + 0.22*H)))
    l1 = bpy.context.active_object; l1.scale = (3.8 * H, 0.16 * H, 0.08 * H)
    l1.rotation_euler = (0, 0, math.radians(-22))
    l1.data.materials.append(m_ledge); move_to_col(l1)

    # Metal trash can on right side (positive along -right? Wait: right = fwd x up -> viewer's left! So viewer's right = -right!)
    viewer_right = -right
    can_loc = back * (0.78 * H) + viewer_right * (0.72 * H) + Vector((0, 0, z_min + 0.42 * H))
    bpy.ops.mesh.primitive_cylinder_add(vertices=24, radius=0.22*H, depth=0.84*H, location=can_loc)
    can = bpy.context.active_object; can.name = 'TrashCan'
    can.data.materials.append(m_can); move_to_col(can)
    bpy.ops.mesh.primitive_cylinder_add(vertices=24, radius=0.24*H, depth=0.08*H, location=can_loc + Vector((0,0,0.44*H)))
    lid = bpy.context.active_object; lid.data.materials.append(m_can); move_to_col(lid)

    # Crumpled paper ball beside trash can
    bpy.ops.mesh.primitive_ico_sphere_add(subdivisions=2, radius=0.045*H, location=can_loc - viewer_right*(0.30*H) + fwd*(0.10*H) - Vector((0,0,0.38*H)))
    pap = bpy.context.active_object; pap.data.materials.append(m_paper); move_to_col(pap)

    return col, alley_objs

def build_cake_props(arm, head_p, fwd, right, z_min, H):
    cake_root = bpy.data.objects.new('CakeRoot', None)
    bpy.context.scene.collection.objects.link(cake_root)
    cake_pos = Vector((0.0, 0.0, z_min)) + fwd * (0.46 * H)
    cake_root.location = cake_pos

    m_plate = make_mat('PlateWhite', (0.92, 0.92, 0.95), rough=0.18)
    m_sponge = make_mat('ChocSponge', (0.20, 0.08, 0.03), rough=0.72)
    m_pink = make_mat('PinkIcing', (0.96, 0.45, 0.68), rough=0.28)
    m_cream = make_mat('CreamSwirl', (0.97, 0.85, 0.70), rough=0.45)
    m_candle_w = make_mat('CandleWhite', (0.96, 0.96, 0.96), rough=0.35)
    m_candle_r = make_mat('CandleRed', (0.88, 0.08, 0.22), rough=0.35)
    m_flame = make_mat('FlameGlow', (1.0, 0.75, 0.20), rough=0.2, emission=(1.0, 0.65, 0.12), emission_strength=14.0)
    m_smoke = make_mat('SmokePuff', (0.78, 0.78, 0.82), rough=0.9, alpha=0.45)

    cake_parts = []

    # Plate halves (local to cake_root)
    plate_halves = []
    for side_name, side_sign in (('PlateLeft', -1.0), ('PlateRight', 1.0)):
        bpy.ops.mesh.primitive_cylinder_add(vertices=32, radius=0.27*H, depth=0.016*H)
        p_obj = bpy.context.active_object
        p_obj.name = side_name
        p_obj.data.materials.append(m_plate)
        bm = bmesh.new(); bm.from_mesh(p_obj.data)
        to_del = [v for v in bm.verts if (v.co.x * side_sign) < -0.005]
        bmesh.ops.delete(bm, geom=to_del, context='VERTS')
        bm.to_mesh(p_obj.data); bm.free()
        p_obj.parent = cake_root
        p_obj.location = (0, 0, 0.010 * H)
        plate_halves.append((p_obj, side_sign))

    # Chocolate cake base
    bpy.ops.mesh.primitive_cylinder_add(vertices=36, radius=0.205*H, depth=0.16*H)
    sponge = bpy.context.active_object; sponge.name = 'CakeSponge'
    sponge.data.materials.append(m_sponge)
    sponge.parent = cake_root; sponge.location = (0, 0, 0.10 * H)
    cake_parts.append(sponge)

    # Pink icing cap
    bpy.ops.mesh.primitive_cylinder_add(vertices=48, radius=0.212*H, depth=0.09*H)
    icing = bpy.context.active_object; icing.name = 'CakeIcing'
    icing.data.materials.append(m_pink)
    icing.parent = cake_root; icing.location = (0, 0, 0.155 * H)
    cake_parts.append(icing)

    for k in range(10):
        ang = k * (2 * math.pi / 10.0)
        r = 0.208 * H
        dl = 0.035 * H if k % 2 == 0 else 0.022 * H
        bpy.ops.mesh.primitive_uv_sphere_add(segments=12, ring_count=8, radius=0.028*H)
        drip = bpy.context.active_object
        drip.scale = (0.7, 0.7, 1.8)
        drip.data.materials.append(m_pink)
        drip.parent = cake_root
        drip.location = (math.cos(ang)*r, math.sin(ang)*r, 0.125*H - dl*0.4)
        cake_parts.append(drip)

    for k in range(8):
        ang = k * (2 * math.pi / 8.0)
        r = 0.15 * H
        bpy.ops.mesh.primitive_cone_add(vertices=12, radius1=0.026*H, radius2=0.004*H, depth=0.035*H)
        sw = bpy.context.active_object
        sw.data.materials.append(m_cream)
        sw.parent = cake_root
        sw.location = (math.cos(ang)*r, math.sin(ang)*r, 0.215 * H)
        cake_parts.append(sw)

    flames = []
    smokes = []
    candle_angles = [0.2, 1.2, 2.2, 3.2, 4.3, 5.4]
    for ci, ang in enumerate(candle_angles):
        r = 0.095 * H if ci % 2 == 0 else 0.06 * H
        cx, cy = math.cos(ang)*r, math.sin(ang)*r
        bpy.ops.mesh.primitive_cylinder_add(vertices=12, radius=0.009*H, depth=0.085*H)
        cdl = bpy.context.active_object
        cdl.data.materials.append(m_candle_r if ci % 2 == 0 else m_candle_w)
        cdl.parent = cake_root
        cdl.location = (cx, cy, 0.24 * H)
        cake_parts.append(cdl)

        bpy.ops.mesh.primitive_uv_sphere_add(segments=10, ring_count=8, radius=0.011*H)
        fl = bpy.context.active_object
        fl.scale = (0.7, 0.7, 1.8)
        fl.data.materials.append(m_flame)
        fl.parent = cake_root
        fl.location = (cx, cy, 0.295 * H)
        flames.append(fl)

        bpy.ops.mesh.primitive_uv_sphere_add(segments=8, ring_count=6, radius=0.016*H)
        sm = bpy.context.active_object
        sm.data.materials.append(m_smoke)
        sm.parent = cake_root
        sm.location = (cx, cy, 0.30 * H)
        smokes.append(sm)

    ldata = bpy.data.lights.new('CandleLight', type='POINT')
    ldata.energy = 16.0
    ldata.color = (1.0, 0.72, 0.35)
    lobj = bpy.data.objects.new('CandleLight', ldata)
    bpy.context.scene.collection.objects.link(lobj)
    lobj.location = cake_pos + Vector((0, 0, 0.33 * H))

    # Face Cake Splat Blobs & 3 Stuck Candles properly parented to 'head' bone
    splat_root = bpy.data.objects.new('FaceSplatRoot', None)
    bpy.context.scene.collection.objects.link(splat_root)
    splat_root.parent = arm
    splat_root.parent_type = 'BONE'
    splat_root.parent_bone = 'head'
    bpy.context.view_layer.update()

    blob_offsets = [
        (0.05, 0.11, 0.08, 0.055),
        (-0.055, 0.105, 0.075, 0.045),
        (0.06, 0.115, 0.01, 0.050),
        (-0.06, 0.115, 0.005, 0.048),
        (0.01, 0.125, 0.025, 0.036),
        (0.00, 0.115, -0.025, 0.032),
        (0.05, 0.105, -0.045, 0.040),
    ]
    splat_blobs = []
    for bi, (rx, fz, dz, br) in enumerate(blob_offsets):
        wp = head_p + right * (rx * H) + fwd * (fz * H) + Vector((0, 0, dz * H))
        bpy.ops.mesh.primitive_uv_sphere_add(segments=12, ring_count=8, radius=br*H, location=wp)
        bl = bpy.context.active_object
        bl.scale = (1.15, 0.55, 0.95)
        bl.data.materials.append(m_pink if bi % 4 != 3 else m_sponge)
        bl.parent = splat_root
        bl.matrix_parent_inverse = splat_root.matrix_world.inverted()
        splat_blobs.append(bl)

    stuck_candles = []
    for rx, fz, dz, tilt in [(-0.01, 0.095, 0.12, (0.2, 0.25, 0)),
                             (0.08, 0.09, 0.02, (0.4, 1.1, 0)),
                             (-0.085, 0.085, 0.03, (-0.3, -1.0, 0))]:
        wp = head_p + right * (rx * H) + fwd * (fz * H) + Vector((0, 0, dz * H))
        bpy.ops.mesh.primitive_cylinder_add(vertices=12, radius=0.009*H, depth=0.09*H, location=wp)
        sc = bpy.context.active_object
        sc.rotation_euler = tilt
        sc.data.materials.append(m_candle_r)
        sc.parent = splat_root
        sc.matrix_parent_inverse = splat_root.matrix_world.inverted()
        stuck_candles.append(sc)

    return cake_root, cake_parts, plate_halves, flames, smokes, lobj, splat_blobs, stuck_candles

def set_bone_world_rot(arm, bone_name, R_world):
    if bone_name not in arm.pose.bones:
        return
    pb = arm.pose.bones[bone_name]
    arm_m = arm.matrix_world.to_3x3()
    rest_w = arm_m @ pb.bone.matrix_local.to_3x3()
    local_r = rest_w.inverted() @ R_world @ rest_w
    pb.rotation_mode = 'QUATERNION'
    pb.rotation_quaternion = local_r.to_quaternion()

def rot_toward(from_dir, target_dir, angle):
    ax = from_dir.cross(target_dir)
    if ax.length < 1e-5:
        return Matrix.Identity(3)
    return Matrix.Rotation(angle, 3, ax.normalized())

def axis_rot(axis, angle_rad):
    return Matrix.Rotation(angle_rad, 3, axis.normalized())

def animate_cake_scene(arm, mesh_obj, fwd, right, up, z_min, H, props):
    cake_root, cake_parts, plate_halves, flames, smokes, candle_light, splat_blobs, stuck_candles = props
    scene = bpy.context.scene
    scene.frame_start = 1
    scene.frame_end = 110
    scene.render.fps = 10

    # Measure rest arm directions dynamically so rotations are 100% axis-safe!
    bpy.context.view_layer.update()
    def bdir(a, b):
        if a in arm.pose.bones and b in arm.pose.bones:
            return (arm.matrix_world @ arm.pose.bones[b].head - arm.matrix_world @ arm.pose.bones[a].head).normalized()
        return -up

    u_arm_L = bdir('upperArm.L', 'lowerArm.L')
    u_arm_R = bdir('upperArm.R', 'lowerArm.R')
    l_arm_L = bdir('lowerArm.L', 'hand.L')
    l_arm_R = bdir('lowerArm.R', 'hand.R')

    def key_bone(bname, frame, R_world):
        set_bone_world_rot(arm, bname, R_world)
        if bname in arm.pose.bones:
            arm.pose.bones[bname].keyframe_insert(data_path='rotation_quaternion', frame=frame)

    def key_all_neutral(frame):
        I = Matrix.Identity(3)
        for b in ['hips','spine','chest','neck','head',
                  'shoulder.L','upperArm.L','lowerArm.L','hand.L',
                  'shoulder.R','upperArm.R','lowerArm.R','hand.R',
                  'upperLeg.L','lowerLeg.L','upperLeg.R','lowerLeg.R']:
            key_bone(b, frame, I)

    def key_sk(name, frame, val):
        if mesh_obj.data.shape_keys and name in mesh_obj.data.shape_keys.key_blocks:
            kb = mesh_obj.data.shape_keys.key_blocks[name]
            kb.value = val
            kb.keyframe_insert(data_path='value', frame=frame)

    # 1. Cake appears, smiles warmly (Frames 1..18)
    key_all_neutral(1)
    key_bone('spine', 1, axis_rot(right, 0.12))
    key_bone('chest', 1, axis_rot(right, 0.10))
    key_bone('head', 1, axis_rot(right, -0.08))
    key_sk('JawOpen', 1, 0.50); key_sk('CheeksPuff', 1, 0.0); key_sk('EyesSquint', 1, 0.0)

    key_all_neutral(12)
    key_bone('spine', 12, axis_rot(right, 0.14))
    key_bone('head', 12, axis_rot(right, -0.10) @ axis_rot(up, 0.08))
    key_sk('JawOpen', 12, 0.65)

    # 2. Blow candles (Frames 19..30)
    key_all_neutral(20)
    key_bone('spine', 20, axis_rot(right, -0.08))
    key_bone('head', 20, axis_rot(right, -0.10))
    key_sk('JawOpen', 20, 0.12); key_sk('CheeksPuff', 20, 0.40); key_sk('EyesSquint', 20, 0.45)

    key_all_neutral(25)
    key_bone('spine', 25, axis_rot(right, 0.22))
    key_bone('chest', 25, axis_rot(right, 0.15))
    key_bone('head', 25, axis_rot(right, 0.10))
    key_sk('JawOpen', 25, 0.05); key_sk('CheeksPuff', 25, 1.0); key_sk('EyesSquint', 25, 0.90)

    key_all_neutral(30)
    key_bone('spine', 30, axis_rot(right, 0.18))
    key_sk('CheeksPuff', 30, 0.85); key_sk('EyesSquint', 30, 0.75)

    # 3. Cake slams into face! Throw both arms UP and OUT in shock! (Frames 31..46)
    key_all_neutral(33)
    key_bone('spine', 33, axis_rot(right, -0.20))
    key_bone('chest', 33, axis_rot(right, -0.12))
    key_bone('head', 33, axis_rot(right, -0.24))
    key_bone('upperArm.L', 33, rot_toward(u_arm_L, up, 1.15) @ rot_toward(u_arm_L, fwd, 0.25))
    key_bone('lowerArm.L', 33, rot_toward(l_arm_L, up, 0.65))
    key_bone('upperArm.R', 33, rot_toward(u_arm_R, up, 1.15) @ rot_toward(u_arm_R, fwd, 0.25))
    key_bone('lowerArm.R', 33, rot_toward(l_arm_R, up, 0.65))
    key_sk('CheeksPuff', 33, 0.0); key_sk('EyesSquint', 33, 1.0); key_sk('JawOpen', 33, 0.0)

    key_all_neutral(45)
    key_bone('spine', 45, axis_rot(right, -0.08))
    key_bone('head', 45, axis_rot(right, -0.10))
    key_bone('upperArm.L', 45, rot_toward(u_arm_L, up, 0.75))
    key_bone('upperArm.R', 45, rot_toward(u_arm_R, up, 0.75))
    key_sk('EyesSquint', 45, 0.85)

    # 4. Stunned blinking with frosting on face (Frames 55..72)
    key_all_neutral(60)
    key_bone('head', 60, axis_rot(up, -0.06))
    key_sk('EyesSquint', 60, 0.15); key_sk('JawOpen', 60, 0.10)
    key_all_neutral(72)
    key_sk('EyesSquint', 72, 0.20)

    # 5. Right arm lifts up toward face to wipe frosting (Frames 73..90)
    key_all_neutral(78)
    key_bone('upperArm.R', 78, rot_toward(u_arm_R, fwd, 1.05) @ rot_toward(u_arm_R, up, 0.45))
    key_bone('lowerArm.R', 78, rot_toward(l_arm_R, up, 1.35))
    key_bone('head', 78, axis_rot(up, 0.12) @ axis_rot(right, -0.08))
    key_sk('EyesSquint', 78, 0.35); key_sk('JawOpen', 78, 0.25)

    key_all_neutral(85)
    key_bone('upperArm.R', 85, rot_toward(u_arm_R, fwd, 0.85) @ rot_toward(u_arm_R, up, 0.35))
    key_bone('lowerArm.R', 85, rot_toward(l_arm_R, up, 1.15))
    key_bone('head', 85, axis_rot(up, -0.12))
    key_sk('EyesSquint', 85, 0.10); key_sk('JawOpen', 85, 0.15)

    # 6. Return to idle (Frames 95..110)
    key_all_neutral(96)
    key_sk('EyesSquint', 96, 0.0); key_sk('JawOpen', 96, 0.0)
    key_all_neutral(110)

    # ---- Props Animation ----
    base_loc = cake_root.location.copy()
    face_slam_loc = Vector((0.0, 0.0, z_min + 0.72 * H)) + fwd * (0.20 * H)

    cake_root.location = base_loc
    cake_root.rotation_euler = (0, 0, 0)
    cake_root.keyframe_insert('location', frame=1)
    cake_root.keyframe_insert('location', frame=30)
    cake_root.keyframe_insert('rotation_euler', frame=30)

    cake_root.location = face_slam_loc
    cake_root.rotation_euler = (0.95, 0.0, 0.1)
    cake_root.keyframe_insert('location', frame=32)
    cake_root.keyframe_insert('rotation_euler', frame=32)

    for o in cake_parts:
        o.hide_render = False
        o.keyframe_insert('hide_render', frame=1)
        o.keyframe_insert('hide_render', frame=32)
        o.hide_render = True
        o.keyframe_insert('hide_render', frame=33)

    for p_obj, sgn in plate_halves:
        p_obj.hide_render = False
        p_obj.keyframe_insert('hide_render', frame=1)
        p_obj.location = (0, 0, 0.010 * H)
        p_obj.rotation_euler = (0, 0, 0)
        p_obj.keyframe_insert('location', frame=31)
        p_obj.keyframe_insert('rotation_euler', frame=31)

        p_obj.location = (sgn * 0.16 * H, -0.15 * H, 0.05 * H)
        p_obj.rotation_euler = (0.4, sgn * 0.6, sgn * 0.3)
        p_obj.keyframe_insert('location', frame=34)
        p_obj.keyframe_insert('rotation_euler', frame=34)

        p_obj.location = (sgn * 0.25 * H, -0.10 * H, -0.85 * H)
        p_obj.rotation_euler = (1.1, sgn * 1.4, sgn * 0.8)
        p_obj.keyframe_insert('location', frame=43)
        p_obj.keyframe_insert('rotation_euler', frame=43)

        p_obj.hide_render = True
        p_obj.keyframe_insert('hide_render', frame=44)

    for fi, fl in enumerate(flames):
        fl.hide_render = False
        fl.keyframe_insert('hide_render', frame=1)
        for fr in (1, 10, 18, 22):
            fl.scale = (0.7 + 0.1*((fr+fi)%2), 0.7, 1.6 + 0.35*((fr+fi)%3))
            fl.keyframe_insert('scale', frame=fr)
        fl.scale = (0.01, 0.01, 0.01)
        fl.keyframe_insert('scale', frame=26 + (fi % 3))
        fl.hide_render = True
        fl.keyframe_insert('hide_render', frame=29)

    candle_light.data.energy = 16.0
    candle_light.data.keyframe_insert('energy', frame=22)
    candle_light.data.energy = 0.0
    candle_light.data.keyframe_insert('energy', frame=28)

    for si, sm in enumerate(smokes):
        sm.hide_render = True
        sm.keyframe_insert('hide_render', frame=1)
        sm.hide_render = False
        sm.keyframe_insert('hide_render', frame=24 + (si % 2))
        sm.scale = (0.4, 0.4, 0.4)
        sm.keyframe_insert('scale', frame=24)
        sm.location = (sm.location.x, sm.location.y, 0.42 * H)
        sm.scale = (1.6, 1.6, 2.0)
        sm.keyframe_insert('location', frame=31)
        sm.keyframe_insert('scale', frame=31)
        sm.hide_render = True
        sm.keyframe_insert('hide_render', frame=32)

    for bi, bl in enumerate(splat_blobs):
        bl.hide_render = True
        bl.keyframe_insert('hide_render', frame=1)
        bl.hide_render = False
        bl.keyframe_insert('hide_render', frame=32)
        bl.hide_render = True
        bl.keyframe_insert('hide_render', frame=89 if bi in (4, 5) else 77)

    for sc in stuck_candles:
        sc.hide_render = True
        sc.keyframe_insert('hide_render', frame=1)
        sc.hide_render = False
        sc.keyframe_insert('hide_render', frame=32)
        sc.hide_render = True
        sc.keyframe_insert('hide_render', frame=77)

def setup_camera_and_lights(fwd, right, up, z_min, H):
    cam_data = bpy.data.cameras.new('Cam')
    cam_data.lens = 38.0
    cam_obj = bpy.data.objects.new('Cam', cam_data)
    bpy.context.scene.collection.objects.link(cam_obj)

    cam_pos = Vector((0.0, 0.0, z_min + 0.68 * H)) + fwd * (2.60 * H)
    cam_target = Vector((0.0, 0.0, z_min + 0.56 * H)) + fwd * (0.08 * H)
    cam_obj.location = cam_pos
    cam_obj.rotation_euler = (cam_target - cam_pos).normalized().to_track_quat('-Z', 'Y').to_euler()
    bpy.context.scene.camera = cam_obj

    def add_area(name, loc, energy, color, size):
        ld = bpy.data.lights.new(name, type='AREA')
        ld.energy = energy; ld.color = color; ld.size = size
        lo = bpy.data.objects.new(name, ld)
        bpy.context.scene.collection.objects.link(lo)
        lo.location = loc
        lo.rotation_euler = (cam_target - loc).normalized().to_track_quat('-Z', 'Y').to_euler()
        return lo

    add_area('KeyWarm', cam_pos - right * (1.2*H) + Vector((0,0,1.2*H)), 230.0 * H*H, (1.0, 0.88, 0.72), 1.4*H)
    add_area('FillCool', cam_pos + right * (1.4*H) + Vector((0,0,0.4*H)), 80.0 * H*H, (0.68, 0.80, 1.0), 2.0*H)
    add_area('RimBack', -fwd * (1.1*H) + Vector((0,0,1.6*H)), 145.0 * H*H, (1.0, 0.75, 0.45), 1.2*H)

    w = bpy.data.worlds.new('World')
    bpy.context.scene.world = w
    w.use_nodes = True
    bg = w.node_tree.nodes.get('Background')
    bg.inputs['Color'].default_value = (0.09, 0.07, 0.06, 1.0)
    bg.inputs['Strength'].default_value = 0.65

def main():
    fbx_path = sys.argv[sys.argv.index('--') + 1]
    out_dir = sys.argv[sys.argv.index('--') + 2]
    os.makedirs(out_dir, exist_ok=True)

    clear_scene()
    bpy.ops.import_scene.fbx(filepath=fbx_path)
    arm, meshes = find_objects()
    if arm.animation_data:
        arm.animation_data_clear()
    mesh_obj = keep_lod2(meshes)

    fwd, right, up = detect_axes(arm)
    print(f'Detected axes fwd={fwd[:]}, right={right[:]}')

    clean_kurta_weights(mesh_obj, arm, fwd, right)
    colorize_and_shade_chai_wala(mesh_obj, arm, fwd, right)
    z_min, H, head_p = add_facial_shape_keys(mesh_obj, arm, fwd, right)

    cs = mesh_obj.modifiers.new('CorrectiveSmooth', 'CORRECTIVE_SMOOTH')
    cs.factor = 0.45
    cs.iterations = 4

    setup_camera_and_lights(fwd, right, up, z_min, H)

    sc = bpy.context.scene
    sc.render.engine = 'CYCLES'
    sc.cycles.device = 'CPU'
    sc.cycles.use_adaptive_sampling = True
    sc.cycles.adaptive_threshold = 0.04
    sc.cycles.use_denoising = True
    sc.cycles.denoiser = 'OPENIMAGEDENOISE'
    sc.cycles.max_bounces = 3
    sc.cycles.diffuse_bounces = 1
    sc.cycles.glossy_bounces = 1
    sc.render.resolution_x = 682
    sc.render.resolution_y = 1024
    sc.render.resolution_percentage = 100
    sc.render.image_settings.file_format = 'PNG'

    # Step 1: Render static Blender 3D Alleyway BEFORE building/animating cake props!
    alley_col, alley_objs = build_blender3d_alley(fwd, right, up, z_min, H)
    mesh_obj.hide_render = True
    sc.render.image_settings.color_mode = 'RGB'
    sc.render.film_transparent = False
    sc.cycles.samples = 24
    sc.render.filepath = os.path.join(out_dir, 'alley_blender3d_bg.png')
    bpy.ops.render.render(write_still=True)

    # Step 2: Hide 3D alley, unhide Chai Wala, add Shadow Catcher floor + Cake props & animate!
    for o in alley_objs:
        o.hide_render = True
    mesh_obj.hide_render = False

    bpy.ops.mesh.primitive_plane_add(size=8.0 * H, location=(0, 0, z_min - 0.001))
    sc_plane = bpy.context.active_object
    sc_plane.name = 'ShadowCatcherFloor'
    sc_plane.is_shadow_catcher = True

    props = build_cake_props(arm, head_p, fwd, right, z_min, H)
    animate_cake_scene(arm, mesh_obj, fwd, right, up, z_min, H, props)

    sc.render.image_settings.color_mode = 'RGBA'
    sc.render.film_transparent = True
    sc.cycles.samples = 10

    rgba_dir = os.path.join(out_dir, 'rgba_frames')
    os.makedirs(rgba_dir, exist_ok=True)
    for fr in range(1, 111):
        sc.frame_set(fr)
        sc.render.filepath = os.path.join(rgba_dir, f'{fr:04d}.png')
        bpy.ops.render.render(write_still=True)

    print('Blender 110 RGBA frames + 3D alley backdrop finished!')

if __name__ == '__main__':
    main()
