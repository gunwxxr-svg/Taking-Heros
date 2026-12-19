import argparse
import math
import os
import sys
import bpy
import bmesh
from mathutils import Matrix, Vector

CLIP_FRAMES = {
    '01_blink': 3,
    '02_cake': 110,
    '03_chilli': 125,
    '04_fart': 14,
    '05_frenchSandwich': 69,
    '06_hungry': 31,
    '07_iceCream': 112,
    '08_listen': 1,
    '09_milk': 106,
    '10_pokeFootLeft': 40,
    '11_pokeFootRight': 39,
    '12_pokeHead': 22,
    '13_pokeKnockout': 83,
    '14_pokeTail': 22,
    '15_skretchScreen': 43,
    '16_stomach': 47,
    '17_strokeHappyLong': 69,
    '18_talk02_DC': 17,
    '19_talk02_IC': 17,
    '20_talk04_DC': 17,
    '21_talk04_IC': 17,
    '22_watermelon': 113,
    '23_yawn': 30,
}

def clear_scene():
    bpy.ops.wm.read_factory_settings(use_empty=True)

def find_rig():
    arm = None
    meshes = []
    for o in bpy.data.objects:
        if o.type == 'ARMATURE':
            arm = o
        elif o.type == 'MESH':
            meshes.append(o)
    keep = next((m for m in meshes if 'LOD2' in m.name), max(meshes, key=lambda o: len(o.data.vertices)))
    for m in meshes:
        if m != keep:
            bpy.data.objects.remove(m, do_unlink=True)
    return arm, keep

def detect_axes(arm):
    bpy.context.view_layer.update()
    bones = arm.pose.bones
    def bpos(n):
        return (arm.matrix_world @ bones[n].head) if n in bones else None

    toe_l = bpos('toe.L') or bpos('foot.L')
    foot_l = bpos('foot.L') or bpos('lowerLeg.L')
    if toe_l and foot_l:
        f = toe_l - foot_l
        f.z = 0.0
        fwd = f.normalized() if f.length > 1e-4 else Vector((0.0, -1.0, 0.0))
    else:
        fwd = Vector((0.0, -1.0, 0.0))
    up = Vector((0.0, 0.0, 1.0))
    cam_right = (-fwd).cross(up).normalized()
    arm_l = bpos('upperArm.L')
    arm_r = bpos('upperArm.R')
    if arm_l and arm_r:
        pos_x = (arm_l - arm_r).normalized()
        pos_x.z = 0.0
        pos_x.normalize()
    else:
        pos_x = cam_right
    return fwd, cam_right, pos_x, up

def clean_weights_topological(mesh_obj, arm, fwd, pos_x):
    """Eliminate jacket/kurta spikes using topological hand isolation below h=0.46 + smooth seam."""
    from collections import defaultdict, deque
    bpy.context.view_layer.update()
    mw = mesh_obj.matrix_world
    mesh = mesh_obj.data
    verts_w = [mw @ v.co for v in mesh.vertices]
    zs = [p.z for p in verts_w]
    xs = [p.dot(pos_x) for p in verts_w]
    z_min, z_max = min(zs), max(zs)
    H = max(z_max - z_min, 1e-4)
    cx = 0.5 * (min(xs) + max(xs))

    # Weld coinciding vertices and build mesh adjacency
    coord_rep = {}
    v_rep = [0] * len(verts_w)
    for i, p in enumerate(verts_w):
        k = (round(p.x, 3), round(p.y, 3), round(p.z, 3))
        if k not in coord_rep:
            coord_rep[k] = i
        v_rep[i] = coord_rep[k]
    adj = defaultdict(set)
    for poly in mesh.polygons:
        vs = list(poly.vertices)
        for idx_a in range(len(vs)):
            ra = v_rep[vs[idx_a]]
            rb = v_rep[vs[(idx_a + 1) % len(vs)]]
            if ra != rb:
                adj[ra].add(rb)
                adj[rb].add(ra)

    # Topological BFS from hand seeds below h=0.460 separates hands/wrists from kurta/jacket 100%!
    arm_band = [i for i, p in enumerate(verts_w) if 0.30 < (p.z - z_min) / H < 0.44]
    h_l_seed = max(arm_band, key=lambda i: verts_w[i].dot(pos_x))
    h_r_seed = min(arm_band, key=lambda i: verts_w[i].dot(pos_x))

    def bfs_below(seed, h_lim=0.460):
        seen = {v_rep[seed]}
        q = deque([v_rep[seed]])
        while q:
            u = q.popleft()
            for w in adj[u]:
                if w not in seen and ((verts_w[w].z - z_min) / H) <= h_lim:
                    seen.add(w)
                    q.append(w)
        return seen

    arm_reps = bfs_below(h_l_seed, 0.460) | bfs_below(h_r_seed, 0.460)
    arm_bones = {'shoulder.L', 'upperArm.L', 'lowerArm.L', 'hand.L',
                 'shoulder.R', 'upperArm.R', 'lowerArm.R', 'hand.R'}
    leg_l_bones = {'upperLeg.L', 'lowerLeg.L', 'foot.L', 'toe.L'}
    leg_r_bones = {'upperLeg.R', 'lowerLeg.R', 'foot.R', 'toe.R'}
    leg_bones = leg_l_bones | leg_r_bones

    vg_map = {vg.index: vg.name for vg in mesh_obj.vertex_groups}
    bw = []
    for i, v in enumerate(mesh.vertices):
        wmap = {}
        for g in v.groups:
            bn = vg_map.get(g.group, '')
            if bn and g.weight > 0.0:
                wmap[bn] = g.weight
        p = verts_w[i]
        h = (p.z - z_min) / H
        dx = p.dot(pos_x) - cx
        lat = abs(dx) / H
        yf = p.dot(fwd) / H

        lock_torso = False
        if h <= 0.460:
            lock_torso = (v_rep[i] not in arm_reps)
        elif h > 0.67:
            lock_torso = True
        else:
            t = min(1.0, (h - 0.460) / (0.655 - 0.460))
            seam = 0.188 * (1.0 - t) + 0.125 * t
            if yf > 0.015:
                seam = max(seam, 0.188 - 0.04 * t)
            if yf < -0.045 and h <= 0.56:
                seam = max(seam, 0.194 - 0.03 * t)
            lock_torso = (lat < seam)

        if lock_torso:
            rem = sum(wmap.pop(b, 0.0) for b in arm_bones)
            if rem > 0.0:
                tgt = 'head' if h > 0.72 else ('chest' if h > 0.50 else ('spine' if h > 0.38 else 'hips'))
                wmap[tgt] = wmap.get(tgt, 0.0) + rem

        # Prevent kurta skirt or cross-leg weight bleed
        if h > 0.32:
            lrem = sum(wmap.pop(b, 0.0) for b in leg_bones)
            if lrem > 0.0:
                wmap['hips'] = wmap.get('hips', 0.0) + lrem
        else:
            if dx > 0.02 * H:
                crem = sum(wmap.pop(b, 0.0) for b in leg_r_bones)
                if crem > 0.0:
                    wmap['hips'] = wmap.get('hips', 0.0) + crem
            elif dx < -0.02 * H:
                crem = sum(wmap.pop(b, 0.0) for b in leg_l_bones)
                if crem > 0.0:
                    wmap['hips'] = wmap.get('hips', 0.0) + crem

        tot = sum(wmap.values()) or 1.0
        bw.append({k: val / tot for k, val in wmap.items() if val > 1e-4})

    # Smooth ONLY shoulder seam (h >= 0.455) without crossing gap
    for _ in range(10):
        nxt = list(bw)
        for i in range(len(verts_w)):
            h = (verts_w[i].z - z_min) / H
            if 0.455 <= h <= 0.68:
                ri = v_rep[i]
                nbs = [nb for nb in adj[ri] if (verts_w[nb] - verts_w[i]).length < 0.05 * H]
                if not nbs:
                    continue
                acc = defaultdict(float)
                for k, w in bw[i].items():
                    acc[k] += 0.5 * w
                inv = 0.5 / len(nbs)
                for nb in nbs:
                    for k, w in bw[nb].items():
                        acc[k] += inv * w
                tot = sum(acc.values()) or 1.0
                nxt[i] = {k: val / tot for k, val in acc.items() if val > 1e-4}
        bw = nxt

    name_to_vg = {vg.name: vg for vg in mesh_obj.vertex_groups}
    for vg in mesh_obj.vertex_groups:
        vg.remove(range(len(verts_w)))
    for i, wmap in enumerate(bw):
        for bn, w in wmap.items():
            if bn in name_to_vg and w > 1e-4:
                name_to_vg[bn].add([i], w, 'REPLACE')

    print(f"Topological rig weights cleaned cleanly ({len(verts_w)} verts, arm_reps={len(arm_reps)}).")
    return z_min, z_max, H, cx

def setup_projected_ai_material(mesh_obj, fwd, pos_x, up, z_min, H, cx, front_tex_path, back_tex_path):
    """Create pixel-locked UV_Front + UV_Back projections + Rest-Normal Blend + Roughness + Chili Blush."""
    mesh = mesh_obj.data
    mw = mesh_obj.matrix_world
    m3 = mw.to_3x3().inverted().transposed()
    cz = z_min + 0.5 * H
    scale_uv = 0.88 / H

    # Remove old UVs cleanly and add exact orthographic projection UVs
    while len(mesh.uv_layers) > 0:
        mesh.uv_layers.remove(mesh.uv_layers[0])
    uv_front = mesh.uv_layers.new(name='UV_Front').data
    uv_back = mesh.uv_layers.new(name='UV_Back').data

    for poly in mesh.polygons:
        for li in poly.loop_indices:
            vi = mesh.loops[li].vertex_index
            wp = mw @ mesh.vertices[vi].co
            dx = wp.dot(pos_x) - cx
            dz = wp.z - cz
            v_coord = 0.5 + dz * scale_uv
            uv_front[li].uv = (0.5 - dx * scale_uv, v_coord)
            uv_back[li].uv = (0.5 + dx * scale_uv, v_coord)

    # Point attributes for Rest-Pose FrontBlend, Roughness map, Subsurface mask, and HeadMask (for Chili blush)
    def make_float_attr(name, vals):
        if name in mesh.attributes:
            mesh.attributes.remove(mesh.attributes[name])
        attr = mesh.attributes.new(name=name, type='FLOAT', domain='POINT')
        attr.data.foreach_set('value', vals)

    front_blend = []
    part_rough = []
    part_sss = []
    head_mask = []
    for v in mesh.vertices:
        wp = mw @ v.co
        wn = (m3 @ v.normal).normalized()
        ndf = wn.dot(fwd)
        t = max(0.0, min(1.0, (ndf + 0.22) / 0.44))
        front_blend.append(3 * t * t - 2 * t * t * t)

        h = (wp.z - z_min) / H
        lat = abs(wp.dot(pos_x) - cx) / H
        yf = wp.dot(fwd) / H

        # Glossy eyes/glasses + smooth skin + matte woven fabric
        if 0.79 <= h <= 0.855 and lat <= 0.115 and yf >= 0.03:
            part_rough.append(0.18)
            part_sss.append(0.02)
        elif h >= 0.69 or (lat >= 0.195 and 0.30 <= h <= 0.45):
            part_rough.append(0.46)
            part_sss.append(0.10)
        elif h <= 0.075:
            part_rough.append(0.42)  # Leather sandals
            part_sss.append(0.0)
        else:
            part_rough.append(0.76)  # Khadi / wool fabric
            part_sss.append(0.02)

        hm = max(0.0, min(1.0, (h - 0.69) / 0.05))
        head_mask.append(hm)

    make_float_attr('FrontBlend', front_blend)
    make_float_attr('PartRough', part_rough)
    make_float_attr('PartSSS', part_sss)
    make_float_attr('HeadMask', head_mask)

    mat = bpy.data.materials.new('ChaiWalaAI')
    mat.use_nodes = True
    nt = mat.node_tree
    nt.nodes.clear()

    out_n = nt.nodes.new('ShaderNodeOutputMaterial')
    bsdf = nt.nodes.new('ShaderNodeBsdfPrincipled')
    nt.links.new(bsdf.outputs['BSDF'], out_n.inputs['Surface'])

    img_f = bpy.data.images.load(front_tex_path)
    img_b = bpy.data.images.load(back_tex_path)

    uv_f_node = nt.nodes.new('ShaderNodeUVMap'); uv_f_node.uv_map = 'UV_Front'
    uv_b_node = nt.nodes.new('ShaderNodeUVMap'); uv_b_node.uv_map = 'UV_Back'

    tex_f = nt.nodes.new('ShaderNodeTexImage'); tex_f.image = img_f; tex_f.extension = 'EXTEND'
    tex_b = nt.nodes.new('ShaderNodeTexImage'); tex_b.image = img_b; tex_b.extension = 'EXTEND'
    nt.links.new(uv_f_node.outputs['UV'], tex_f.inputs['Vector'])
    nt.links.new(uv_b_node.outputs['UV'], tex_b.inputs['Vector'])

    a_fb = nt.nodes.new('ShaderNodeAttribute'); a_fb.attribute_name = 'FrontBlend'
    mix_fb = nt.nodes.new('ShaderNodeMix'); mix_fb.data_type = 'RGBA'
    nt.links.new(a_fb.outputs['Fac'], mix_fb.inputs['Factor'])
    nt.links.new(tex_b.outputs['Color'], mix_fb.inputs[6])  # A
    nt.links.new(tex_f.outputs['Color'], mix_fb.inputs[7])  # B

    # Chili blush node (animated via node input!)
    chili_val = nt.nodes.new('ShaderNodeValue'); chili_val.name = 'ChiliBlush'; chili_val.outputs[0].default_value = 0.0
    a_hm = nt.nodes.new('ShaderNodeAttribute'); a_hm.attribute_name = 'HeadMask'
    mul_hm = nt.nodes.new('ShaderNodeMath'); mul_hm.operation = 'MULTIPLY'
    nt.links.new(chili_val.outputs['Value'], mul_hm.inputs[0])
    nt.links.new(a_hm.outputs['Fac'], mul_hm.inputs[1])

    mix_red = nt.nodes.new('ShaderNodeMix'); mix_red.data_type = 'RGBA'
    mix_red.inputs[7].default_value = (0.92, 0.09, 0.05, 1.0)
    nt.links.new(mul_hm.outputs['Value'], mix_red.inputs['Factor'])
    nt.links.new(mix_fb.outputs[2], mix_red.inputs[6])
    nt.links.new(mix_red.outputs[2], bsdf.inputs['Base Color'])

    a_rg = nt.nodes.new('ShaderNodeAttribute'); a_rg.attribute_name = 'PartRough'
    nt.links.new(a_rg.outputs['Fac'], bsdf.inputs['Roughness'])
    a_sss = nt.nodes.new('ShaderNodeAttribute'); a_sss.attribute_name = 'PartSSS'
    if 'Subsurface Weight' in bsdf.inputs:
        nt.links.new(a_sss.outputs['Fac'], bsdf.inputs['Subsurface Weight'])
    if 'Specular IOR Level' in bsdf.inputs:
        bsdf.inputs['Specular IOR Level'].default_value = 0.35

    mesh.materials.clear()
    mesh.materials.append(mat)
    return mat, chili_val

def add_facial_and_belly_keys(mesh_obj, arm, fwd, pos_x, z_min, H, cx):
    mesh = mesh_obj.data
    mw = mesh_obj.matrix_world
    inv_mw = mw.inverted()
    bones = arm.pose.bones
    head_p = mw @ bones['head'].head if 'head' in bones else Vector((0, 0, z_min + 0.78 * H))

    def ensure_sk(name):
        if not mesh.shape_keys:
            mesh_obj.shape_key_add(name='Basis')
        return mesh_obj.shape_key_add(name=name)

    sk_jaw = ensure_sk('JawOpen')
    sk_puff = ensure_sk('CheeksPuff')
    sk_blink = ensure_sk('EyesBlink')
    sk_belly = ensure_sk('BellyBig')

    # Mouth & eye centers verified from clay_front coordinates:
    mouth_c = Vector((0, 0, z_min + 0.765 * H)) + fwd * (0.095 * H)
    eye_l_c = Vector((0, 0, z_min + 0.823 * H)) + pos_x * (0.052 * H) + fwd * (0.09 * H)
    eye_r_c = Vector((0, 0, z_min + 0.823 * H)) - pos_x * (0.052 * H) + fwd * (0.09 * H)
    belly_c = Vector((0, 0, z_min + 0.42 * H)) + fwd * (0.04 * H)

    for i, v in enumerate(mesh.vertices):
        wp = mw @ v.co
        h = (wp.z - z_min) / H
        dx = wp.dot(pos_x) - cx
        lat = abs(dx) / H
        yf = wp.dot(fwd) / H

        # 1. JawOpen (lower jaw/chin/beard smoothly downward)
        if 0.695 <= h <= 0.778 and lat <= 0.085 and yf >= 0.035:
            wt = math.sin(min(1.0, max(0.0, (0.778 - h) / 0.083)) * math.pi * 0.75) * (1.0 - lat / 0.085)
            sk_jaw.data[i].co = inv_mw @ (wp + Vector((0, 0, -0.040 * H * wt)))

        # 2. CheeksPuff
        if 0.74 <= h <= 0.805 and 0.035 <= lat <= 0.115 and yf >= 0.03:
            wt = math.sin(min(1.0, (lat - 0.035) / 0.08) * math.pi)
            push = (pos_x * (1 if dx > 0 else -1) * 0.65 + fwd * 0.75).normalized() * (0.025 * H * wt)
            sk_puff.data[i].co = inv_mw @ (wp + push)

        # 3. EyesBlink (pinch upper/lower lid height cleanly around eyes)
        d_el = (wp - eye_l_c).length / H
        d_er = (wp - eye_r_c).length / H
        if (d_el < 0.042 or d_er < 0.042) and yf > 0.06:
            ec = eye_l_c if d_el < d_er else eye_r_c
            wt = math.cos(min(1.0, min(d_el, d_er) / 0.042) * math.pi * 0.5)
            sk_blink.data[i].co = inv_mw @ (wp + Vector((0, 0, (ec.z - wp.z) * 0.58 * wt)))

        # 4. BellyBig (for Watermelon & Milk bloat!)
        if 0.32 <= h <= 0.55 and lat < 0.18:
            vh = math.sin(min(1.0, (h - 0.32) / 0.23) * math.pi)
            vl = max(0.0, 1.0 - lat / 0.18)
            out_dir = Vector((wp.x - belly_c.x, wp.y - belly_c.y, 0.0))
            if yf < 0.0:
                out_dir *= 0.25
            if out_dir.length > 1e-4:
                sk_belly.data[i].co = inv_mw @ (wp + out_dir.normalized() * (0.165 * H * vh * vl))

    return head_p

def make_simple_mat(name, color, rough=0.4, metallic=0.0, emission=None, em_str=0.0, alpha=1.0):
    mat = bpy.data.materials.new(name=name)
    mat.use_nodes = True
    bsdf = mat.node_tree.nodes.get('Principled BSDF')
    bsdf.inputs['Base Color'].default_value = (*color, 1.0)
    bsdf.inputs['Roughness'].default_value = rough
    bsdf.inputs['Metallic'].default_value = metallic
    if alpha < 1.0 and 'Alpha' in bsdf.inputs:
        bsdf.inputs['Alpha'].default_value = alpha
    if emission is not None and 'Emission Color' in bsdf.inputs:
        bsdf.inputs['Emission Color'].default_value = (*emission, 1.0)
        bsdf.inputs['Emission Strength'].default_value = em_str
    return mat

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

class RigAnimator:
    def __init__(self, arm, mesh_obj, fwd, pos_x, cam_right, up, z_min, H, chili_val):
        self.arm = arm
        self.mesh_obj = mesh_obj
        self.fwd = fwd
        self.pos_x = pos_x
        self.cam_right = cam_right
        self.up = up
        self.z_min = z_min
        self.H = H
        self.chili_val = chili_val
        self.base_arm_loc = arm.location.copy()
        self.base_arm_rot = arm.rotation_euler.copy()
        self.base_arm_scale = arm.scale.copy()

        bpy.context.view_layer.update()
        def bdir(a, b):
            if a in arm.pose.bones and b in arm.pose.bones:
                return (arm.matrix_world @ arm.pose.bones[b].head - arm.matrix_world @ arm.pose.bones[a].head).normalized()
            return -up

        self.u_arm_L = bdir('upperArm.L', 'lowerArm.L')
        self.u_arm_R = bdir('upperArm.R', 'lowerArm.R')
        self.l_arm_L = bdir('lowerArm.L', 'hand.L')
        self.l_arm_R = bdir('lowerArm.R', 'hand.R')
        self.u_leg_L = bdir('upperLeg.L', 'lowerLeg.L')
        self.u_leg_R = bdir('upperLeg.R', 'lowerLeg.R')
        self.l_leg_L = bdir('lowerLeg.L', 'foot.L')
        self.l_leg_R = bdir('lowerLeg.R', 'foot.R')

        self.all_bones = [
            'hips', 'spine', 'chest', 'neck', 'head',
            'shoulder.L', 'upperArm.L', 'lowerArm.L', 'hand.L',
            'shoulder.R', 'upperArm.R', 'lowerArm.R', 'hand.R',
            'upperLeg.L', 'lowerLeg.L', 'foot.L', 'toe.L',
            'upperLeg.R', 'lowerLeg.R', 'foot.R', 'toe.R',
        ]
        self.props = []

    def track(self, obj):
        self.props.append(obj)
        return obj

    def cleanup_scene_animation(self):
        if self.arm.animation_data:
            self.arm.animation_data_clear()
        if self.mesh_obj.data.shape_keys and self.mesh_obj.data.shape_keys.animation_data:
            self.mesh_obj.data.shape_keys.animation_data_clear()
        if self.mesh_obj.data.shape_keys:
            for kb in self.mesh_obj.data.shape_keys.key_blocks:
                kb.value = 0.0
        self.arm.location = self.base_arm_loc.copy()
        self.arm.rotation_euler = self.base_arm_rot.copy()
        self.arm.scale = self.base_arm_scale.copy()
        self.arm.hide_render = False
        self.mesh_obj.hide_render = False
        self.chili_val.outputs[0].default_value = 0.0
        if self.chili_val.id_data.animation_data:
            self.chili_val.id_data.animation_data_clear()
        for b in self.arm.pose.bones:
            b.rotation_mode = 'QUATERNION'
            b.rotation_quaternion = (1.0, 0.0, 0.0, 0.0)
            b.location = (0.0, 0.0, 0.0)
        for o in self.props:
            if o.name in bpy.data.objects:
                bpy.data.objects.remove(o, do_unlink=True)
        self.props.clear()

    def key_bone(self, bname, frame, R_world):
        set_bone_world_rot(self.arm, bname, R_world)
        if bname in self.arm.pose.bones:
            self.arm.pose.bones[bname].keyframe_insert(data_path='rotation_quaternion', frame=frame)

    def key_neutral(self, frame):
        I = Matrix.Identity(3)
        for b in self.all_bones:
            self.key_bone(b, frame, I)

    def key_root(self, frame, loc=(0, 0, 0), yaw=0.0, pitch=0.0):
        self.arm.location = self.base_arm_loc + Vector(loc)
        self.arm.keyframe_insert('location', frame=frame)
        if abs(yaw) > 1e-4 or abs(pitch) > 1e-4:
            self.key_bone('hips', frame, axis_rot(self.up, yaw) @ axis_rot(self.pos_x, pitch))

    def key_sk(self, name, frame, val):
        if self.mesh_obj.data.shape_keys and name in self.mesh_obj.data.shape_keys.key_blocks:
            kb = self.mesh_obj.data.shape_keys.key_blocks[name]
            kb.value = val
            kb.keyframe_insert(data_path='value', frame=frame)

    def reset_sk(self, frame):
        for sk_name in ('JawOpen', 'CheeksPuff', 'EyesBlink', 'BellyBig'):
            self.key_sk(sk_name, frame, 0.0)

    def key_chili_blush(self, frame, val):
        self.chili_val.outputs[0].default_value = val
        self.chili_val.outputs[0].keyframe_insert('default_value', frame=frame)

    def anim_arm(self, side, frame, up_tilt=0.0, fwd_tilt=0.0, out_tilt=0.0, elbow_flex=0.0):
        u_d = self.u_arm_L if side == 'L' else self.u_arm_R
        l_d = self.l_arm_L if side == 'L' else self.l_arm_R
        out_dir = self.pos_x if side == 'L' else -self.pos_x
        in_dir = -out_dir
        Ru = (rot_toward(u_d, self.up, up_tilt)
              @ rot_toward(u_d, self.fwd, fwd_tilt)
              @ rot_toward(u_d, out_dir if out_tilt >= 0 else in_dir, abs(out_tilt)))
        self.key_bone(f'upperArm.{side}', frame, Ru)
        if abs(elbow_flex) > 1e-4:
            Rl = rot_toward(l_d, self.fwd, elbow_flex) @ rot_toward(l_d, in_dir, elbow_flex * 0.35)
            self.key_bone(f'lowerArm.{side}', frame, Rl)

    def key_visibility(self, objs, vis_ranges):
        """vis_ranges: list of (start_frame, end_frame) where objects are visible."""
        f_end = bpy.context.scene.frame_end
        vis_set = set()
        for a, b in vis_ranges:
            vis_set.update(range(a, b + 1))
        prev = None
        for f in range(1, f_end + 1):
            show = f in vis_set
            if show != prev:
                for o in objs:
                    o.hide_render = not show
                    o.keyframe_insert('hide_render', frame=f)
                prev = show

    # ---- Scene Animators ----
    def build_01_blink(self):
        self.key_neutral(1); self.reset_sk(1)
        self.key_neutral(2); self.key_sk('EyesBlink', 2, 1.0)
        self.key_neutral(3); self.reset_sk(3)

    def build_08_listen(self):
        self.key_neutral(1); self.reset_sk(1)
        self.key_bone('spine', 1, axis_rot(self.pos_x, 0.14) @ axis_rot(self.up, 0.18))
        self.key_bone('head', 1, axis_rot(self.up, 0.25) @ axis_rot(self.pos_x, -0.08))
        self.anim_arm('R', 1, up_tilt=0.85, fwd_tilt=0.45, out_tilt=0.15, elbow_flex=1.35)

    def build_04_fart(self):
        self.key_neutral(1); self.reset_sk(1)
        self.key_bone('spine', 5, axis_rot(self.pos_x, 0.18) @ axis_rot(self.fwd, -0.10))
        self.key_bone('hips', 5, axis_rot(self.pos_x, -0.14) @ axis_rot(self.up, 0.15))
        self.key_bone('upperLeg.L', 5, rot_toward(self.u_leg_L, self.pos_x, 0.35))
        self.key_sk('EyesBlink', 5, 0.80); self.key_sk('CheeksPuff', 5, 0.45)

        self.key_neutral(9)
        self.key_bone('spine', 9, axis_rot(self.pos_x, 0.22) @ axis_rot(self.fwd, 0.12))
        self.key_bone('hips', 9, axis_rot(self.pos_x, -0.16) @ axis_rot(self.up, -0.15))
        self.key_sk('EyesBlink', 9, 0.70); self.key_sk('JawOpen', 9, 0.35)
        self.key_neutral(14); self.reset_sk(14)

    def build_talk(self, max_jaw, bounce):
        for f in range(1, 18):
            t = (f - 1) / 16.0
            self.key_neutral(f)
            self.key_bone('head', f, axis_rot(self.pos_x, -0.05 * t) @ axis_rot(self.up, bounce * math.sin(t * math.pi)))
            self.key_sk('JawOpen', f, max_jaw * t)

    def build_06_hungry(self):
        self.key_neutral(1); self.reset_sk(1)
        for f, jaw, arm_u in ((8, 0.2, 0.7), (15, 0.75, 0.9), (22, 0.85, 0.85)):
            self.key_neutral(f)
            self.key_bone('head', f, axis_rot(self.pos_x, -0.10))
            self.anim_arm('R', f, up_tilt=arm_u, fwd_tilt=0.55, elbow_flex=1.05)
            self.key_sk('JawOpen', f, jaw)
        self.key_neutral(31); self.reset_sk(31)

    def build_23_yawn(self):
        self.key_neutral(1); self.reset_sk(1)
        self.key_neutral(14)
        self.key_bone('spine', 14, axis_rot(self.pos_x, -0.15))
        self.key_bone('head', 14, axis_rot(self.pos_x, -0.35))
        self.anim_arm('L', 14, up_tilt=0.65, out_tilt=0.35, elbow_flex=0.7)
        self.anim_arm('R', 14, up_tilt=0.65, out_tilt=0.35, elbow_flex=0.7)
        self.key_sk('JawOpen', 14, 1.0); self.key_sk('EyesBlink', 14, 0.85)
        self.key_neutral(22)
        self.key_bone('head', 22, axis_rot(self.pos_x, -0.22))
        self.key_sk('JawOpen', 22, 0.50); self.key_sk('EyesBlink', 22, 0.50)
        self.key_neutral(30); self.reset_sk(30)

    def build_10_11_poke_foot(self, side):
        opp = 'R' if side == 'L' else 'L'
        u_leg = self.u_leg_L if side == 'L' else self.u_leg_R
        n_end = 40 if side == 'L' else 39
        self.key_neutral(1); self.reset_sk(1)
        for f, hop in ((8, 0.08 * self.H), (15, 0.14 * self.H), (22, 0.06 * self.H)):
            self.key_neutral(f)
            self.key_root(f, loc=(0, 0, hop))
            self.key_bone('spine', f, axis_rot(self.pos_x, 0.35))
            self.key_bone('head', f, axis_rot(self.pos_x, -0.25))
            self.key_bone(f'upperLeg.{side}', f, rot_toward(u_leg, self.fwd, 1.15))
            self.anim_arm('L', f, fwd_tilt=0.95, out_tilt=-0.25, elbow_flex=0.6)
            self.anim_arm('R', f, fwd_tilt=0.95, out_tilt=-0.25, elbow_flex=0.6)
            self.key_sk('JawOpen', f, 0.85 if f == 15 else 0.4); self.key_sk('EyesBlink', f, 0.85)
        self.key_neutral(30); self.key_root(30)
        self.key_bone('head', 30, axis_rot(self.pos_x, 0.12))
        self.key_sk('EyesBlink', 30, 0.35); self.key_sk('JawOpen', 30, 0.0)
        self.key_neutral(n_end); self.reset_sk(n_end); self.key_root(n_end)

    def build_12_poke_head(self):
        self.key_neutral(1); self.reset_sk(1)
        for f, yaw, pitch, jaw in ((5, 0.35, -0.30, 0.65), (10, -0.28, 0.18, 0.25), (15, 0.18, -0.10, 0.10)):
            self.key_neutral(f)
            self.key_bone('spine', f, axis_rot(self.pos_x, pitch * 0.5))
            self.key_bone('head', f, axis_rot(self.up, yaw) @ axis_rot(self.pos_x, pitch))
            self.key_sk('EyesBlink', f, 0.90); self.key_sk('JawOpen', f, jaw)
        self.key_neutral(22); self.reset_sk(22)

    def build_13_poke_knockout(self):
        self.key_neutral(1); self.reset_sk(1); self.key_root(1)
        self.key_neutral(12)
        self.key_bone('head', 12, axis_rot(self.pos_x, -0.35) @ axis_rot(self.up, 0.25))
        self.anim_arm('L', 12, up_tilt=0.85, out_tilt=0.55)
        self.anim_arm('R', 12, up_tilt=0.85, out_tilt=0.55)
        self.key_sk('EyesBlink', 12, 1.0); self.key_sk('JawOpen', 12, 0.70)

        # Fall flat on back (Frames 26..58)
        fall_loc = -self.fwd * (0.25 * self.H) + Vector((0, 0, 0.14 * self.H))
        for f in (28, 56):
            self.key_neutral(f)
            self.key_root(f, loc=fall_loc, pitch=-1.42)
            self.anim_arm('L', f, out_tilt=0.65)
            self.anim_arm('R', f, out_tilt=0.65)
            self.key_sk('EyesBlink', f, 1.0); self.key_sk('JawOpen', f, 0.30)

        # Dizzy stars orbiting forehead while down (28..64)
        m_star = make_simple_mat('StarGold', (1.0, 0.85, 0.12), rough=0.2, emission=(1.0, 0.78, 0.10), em_str=8.0)
        star_root = self.track(bpy.data.objects.new('StarRoot', None))
        bpy.context.scene.collection.objects.link(star_root)
        star_root.location = -self.fwd * (0.55 * self.H) + Vector((0, 0, self.z_min + 0.32 * self.H))
        stars = []
        for si in range(3):
            a = si * (2 * math.pi / 3.0)
            bpy.ops.mesh.primitive_ico_sphere_add(subdivisions=1, radius=0.042 * self.H)
            st = self.track(bpy.context.active_object)
            st.data.materials.append(m_star)
            st.parent = star_root
            st.location = (math.cos(a) * 0.14 * self.H, math.sin(a) * 0.14 * self.H, 0.0)
            stars.append(st)
        self.key_visibility(stars, [(26, 65)])
        for f in (26, 45, 65):
            star_root.rotation_euler = (0.0, 0.0, (f - 26) * 0.28)
            star_root.keyframe_insert('rotation_euler', frame=f)

        # Sit up & recover (68..83)
        self.key_neutral(68); self.key_root(68, loc=(0, 0, 0))
        self.key_bone('spine', 68, axis_rot(self.pos_x, 0.35))
        self.key_sk('EyesBlink', 68, 0.35); self.key_sk('JawOpen', 68, 0.0)
        self.key_neutral(83); self.reset_sk(83); self.key_root(83)

    def build_14_poke_tail(self):
        self.key_neutral(1); self.reset_sk(1)
        for f in (6, 15):
            self.key_neutral(f)
            self.key_bone('spine', f, axis_rot(self.up, 0.38))
            self.key_bone('head', f, axis_rot(self.up, -0.32) @ axis_rot(self.pos_x, 0.12))
            self.anim_arm('L', f, fwd_tilt=0.80, out_tilt=-0.45, elbow_flex=0.95)
            self.anim_arm('R', f, fwd_tilt=0.80, out_tilt=-0.45, elbow_flex=0.95)
            self.key_sk('EyesBlink', f, 0.55); self.key_sk('JawOpen', f, 0.35 if f == 9 else 0.0)
        self.key_neutral(22); self.reset_sk(22)

    def build_15_skretch_screen(self):
        self.key_neutral(1); self.reset_sk(1); self.key_root(1)
        # Step close to glass and rake fingers down!
        for f, z_arm in ((10, 0.3), (17, 1.05), (26, 0.70), (34, 0.25)):
            self.key_neutral(f)
            self.key_root(f, loc=self.fwd * (0.28 * self.H))
            self.key_bone('spine', f, axis_rot(self.pos_x, 0.15))
            self.anim_arm('L', f, up_tilt=z_arm, fwd_tilt=1.05, out_tilt=-0.10, elbow_flex=0.25)
            self.anim_arm('R', f, up_tilt=z_arm, fwd_tilt=1.05, out_tilt=-0.10, elbow_flex=0.25)
            self.key_sk('JawOpen', f, 0.35)

        # Glowing glass scratch streaks floating near camera lens (18..40)
        m_scr = make_simple_mat('ScratchLine', (0.95, 0.98, 1.0), rough=0.1, emission=(0.9, 0.95, 1.0), em_str=5.5, alpha=0.85)
        sc_objs = []
        for idx, offset in enumerate((-0.12, -0.04, 0.04, 0.12)):
            bpy.ops.mesh.primitive_cylinder_add(vertices=8, radius=0.004 * self.H, depth=0.45 * self.H)
            sl = self.track(bpy.context.active_object)
            sl.data.materials.append(m_scr)
            sl.location = self.fwd * (0.72 * self.H) + self.cam_right * (offset * self.H) + Vector((0, 0, self.z_min + 0.54 * self.H))
            sl.rotation_euler = (0.0, 0.08 * (idx - 1.5), 0.0)
            sc_objs.append(sl)
        self.key_visibility(sc_objs, [(18, 40)])
        self.key_neutral(43); self.reset_sk(43); self.key_root(43)

    def build_16_stomach(self):
        self.key_neutral(1); self.reset_sk(1)
        for f, bend, jaw in ((10, 0.36, 0.35), (20, 0.42, 0.55), (32, 0.14, 0.25)):
            self.key_neutral(f)
            self.key_bone('spine', f, axis_rot(self.pos_x, bend))
            self.key_bone('head', f, axis_rot(self.pos_x, -bend * 0.6))
            self.anim_arm('L', f, fwd_tilt=0.85, out_tilt=-0.45, elbow_flex=0.85)
            self.anim_arm('R', f, fwd_tilt=0.85, out_tilt=-0.45, elbow_flex=0.85)
            self.key_sk('EyesBlink', f, 0.70); self.key_sk('JawOpen', f, jaw)
        self.key_neutral(47); self.reset_sk(47)

    def build_17_stroke_happy(self):
        self.key_neutral(1); self.reset_sk(1)
        for f, sway in ((14, 0.22), (28, -0.22), (42, 0.20), (56, -0.18)):
            self.key_neutral(f)
            self.key_bone('spine', f, axis_rot(self.fwd, sway * 0.4))
            self.key_bone('head', f, axis_rot(self.fwd, sway) @ axis_rot(self.pos_x, -0.06))
            self.key_sk('EyesBlink', f, 0.90)
        self.key_neutral(69); self.reset_sk(69)

    def build_02_cake(self):
        H, z_min, fwd, cam_right, up = self.H, self.z_min, self.fwd, self.cam_right, self.up
        self.key_neutral(1); self.reset_sk(1)
        # 1..20 Happy at cake; 22..30 Puff cheeks & blow; 32..43 Arms out + slam; 44..75 Blink w/ icing; 76..92 Wipe face
        self.key_bone('spine', 1, axis_rot(self.pos_x, 0.10))
        self.key_sk('JawOpen', 1, 0.40)
        self.key_bone('spine', 18, axis_rot(self.pos_x, 0.12))
        self.key_sk('JawOpen', 18, 0.55)

        self.key_neutral(25)
        self.key_bone('spine', 25, axis_rot(self.pos_x, 0.20))
        self.key_sk('CheeksPuff', 25, 1.0); self.key_sk('EyesBlink', 25, 0.85); self.key_sk('JawOpen', 25, 0.0)

        self.key_neutral(33)
        self.key_bone('spine', 33, axis_rot(self.pos_x, -0.22))
        self.key_bone('head', 33, axis_rot(self.pos_x, -0.26))
        self.anim_arm('L', 33, up_tilt=1.05, out_tilt=0.40, elbow_flex=0.3)
        self.anim_arm('R', 33, up_tilt=1.05, out_tilt=0.40, elbow_flex=0.3)
        self.key_sk('CheeksPuff', 33, 0.0); self.key_sk('EyesBlink', 33, 1.0)

        self.key_neutral(46)
        self.anim_arm('L', 46, up_tilt=0.60, out_tilt=0.35)
        self.anim_arm('R', 46, up_tilt=0.60, out_tilt=0.35)
        self.key_sk('EyesBlink', 46, 0.80)

        self.key_neutral(60)
        self.key_sk('EyesBlink', 60, 0.15)
        self.key_neutral(72)
        self.key_sk('EyesBlink', 72, 0.10)

        for f, yaw in ((79, 0.12), (86, -0.10)):
            self.key_neutral(f)
            self.anim_arm('R', f, up_tilt=0.48, fwd_tilt=0.95, out_tilt=-0.45, elbow_flex=1.35)
            self.key_bone('head', f, axis_rot(up, yaw))
            self.key_sk('JawOpen', f, 0.25); self.key_sk('EyesBlink', f, 0.25)

        self.key_neutral(96); self.reset_sk(96)
        self.key_neutral(110); self.reset_sk(110)

        # ---- Cake Props (Floor cake 1..30, Plate Slam + Shards 31..43, Face Frosting & Candles 33..89) ----
        m_plate = make_simple_mat('Plate', (0.95, 0.95, 0.97), rough=0.16)
        m_sponge = make_simple_mat('Sponge', (0.22, 0.09, 0.04), rough=0.72)
        m_pink = make_simple_mat('IcingPink', (0.96, 0.44, 0.68), rough=0.28)
        m_cream = make_simple_mat('Cream', (0.98, 0.88, 0.72), rough=0.42)
        m_c1 = make_simple_mat('CdlW', (0.96, 0.96, 0.96), rough=0.35)
        m_c2 = make_simple_mat('CdlR', (0.92, 0.10, 0.25), rough=0.35)
        m_flame = make_simple_mat('Flame', (1.0, 0.80, 0.22), rough=0.2, emission=(1.0, 0.68, 0.12), em_str=16.0)
        m_smoke = make_simple_mat('Smoke', (0.78, 0.80, 0.84), rough=0.9, alpha=0.45)

        cake_root = self.track(bpy.data.objects.new('CakeFloorRoot', None))
        bpy.context.scene.collection.objects.link(cake_root)
        cake_root.location = fwd * (0.42 * H) + Vector((0, 0, z_min))

        floor_parts = []
        bpy.ops.mesh.primitive_cylinder_add(vertices=36, radius=0.26 * H, depth=0.014 * H)
        pl = self.track(bpy.context.active_object); pl.data.materials.append(m_plate); pl.parent = cake_root; pl.location = (0, 0, 0.01 * H)
        floor_parts.append(pl)

        bpy.ops.mesh.primitive_cylinder_add(vertices=36, radius=0.20 * H, depth=0.15 * H)
        sp = self.track(bpy.context.active_object); sp.data.materials.append(m_sponge); sp.parent = cake_root; sp.location = (0, 0, 0.095 * H)
        floor_parts.append(sp)

        bpy.ops.mesh.primitive_cylinder_add(vertices=42, radius=0.208 * H, depth=0.075 * H)
        ic = self.track(bpy.context.active_object); ic.data.materials.append(m_pink); ic.parent = cake_root; ic.location = (0, 0, 0.145 * H)
        floor_parts.append(ic)

        for k in range(8):
            a = k * (2 * math.pi / 8.0)
            bpy.ops.mesh.primitive_cone_add(vertices=12, radius1=0.025 * H, radius2=0.004 * H, depth=0.032 * H)
            sw = self.track(bpy.context.active_object); sw.data.materials.append(m_cream); sw.parent = cake_root
            sw.location = (math.cos(a) * 0.14 * H, math.sin(a) * 0.14 * H, 0.20 * H)
            floor_parts.append(sw)

        flames, smokes = [], []
        for ci, ang in enumerate([0.3, 1.3, 2.3, 3.4, 4.4, 5.5]):
            r = 0.09 * H if ci % 2 == 0 else 0.055 * H
            px, py = math.cos(ang) * r, math.sin(ang) * r
            bpy.ops.mesh.primitive_cylinder_add(vertices=12, radius=0.009 * H, depth=0.08 * H)
            cd = self.track(bpy.context.active_object); cd.data.materials.append(m_c1 if ci % 2 == 0 else m_c2)
            cd.parent = cake_root; cd.location = (px, py, 0.225 * H); floor_parts.append(cd)

            bpy.ops.mesh.primitive_uv_sphere_add(segments=10, ring_count=8, radius=0.011 * H)
            fl = self.track(bpy.context.active_object); fl.data.materials.append(m_flame); fl.parent = cake_root
            fl.location = (px, py, 0.278 * H); fl.scale = (0.7, 0.7, 1.6); flames.append(fl)

            bpy.ops.mesh.primitive_ico_sphere_add(subdivisions=2, radius=0.024 * H)
            sm = self.track(bpy.context.active_object); sm.data.materials.append(m_smoke); sm.parent = cake_root
            sm.location = (px, py, 0.29 * H); smokes.append(sm)

        self.key_visibility(floor_parts, [(1, 30)])
        self.key_visibility(flames, [(1, 27)])
        self.key_visibility(smokes, [(24, 30)])
        for fi, fl in enumerate(flames):
            for fr in (1, 10, 20, 25):
                fl.scale = (0.7, 0.7, (0.2 if fr == 25 else 1.6) + 0.3 * ((fr + fi) % 2))
                fl.keyframe_insert('scale', frame=fr)
        for sm in smokes:
            sm.location = (sm.location.x, sm.location.y, 0.29 * H); sm.keyframe_insert('location', frame=24)
            sm.location = (sm.location.x, sm.location.y, 0.44 * H); sm.keyframe_insert('location', frame=30)

        # Breaking White Plate halves (solid bisected discs!) + icing coating flying at face (Frames 31..42)
        face_c = Vector((0, 0, z_min + 0.80 * H)) + fwd * (0.14 * H)
        plate_halves = []
        for s_name, s_sgn in (('SlamPlateL', -1.0), ('SlamPlateR', 1.0)):
            bpy.ops.mesh.primitive_cylinder_add(vertices=32, radius=0.25 * H, depth=0.015 * H)
            p_obj = self.track(bpy.context.active_object); p_obj.name = s_name
            p_obj.data.materials.append(m_plate)
            bm = bmesh.new(); bm.from_mesh(p_obj.data)
            bmesh.ops.bisect_plane(
                bm, geom=bm.verts[:] + bm.edges[:] + bm.faces[:],
                plane_co=(0.0, 0.0, 0.0), plane_no=(-s_sgn, 0.0, 0.0),
                clear_inner=True
            )
            b_edges = [e for e in bm.edges if e.is_boundary]
            if b_edges:
                bmesh.ops.contextual_create(bm, geom=b_edges)
            bm.to_mesh(p_obj.data); bm.free()
            # Frosting smear disc adhered on top of plate half
            bpy.ops.mesh.primitive_cylinder_add(vertices=24, radius=0.20 * H, depth=0.010 * H)
            ic_half = self.track(bpy.context.active_object)
            ic_half.data.materials.append(m_pink)
            bm2 = bmesh.new(); bm2.from_mesh(ic_half.data)
            bmesh.ops.bisect_plane(
                bm2, geom=bm2.verts[:] + bm2.edges[:] + bm2.faces[:],
                plane_co=(0.0, 0.0, 0.0), plane_no=(-s_sgn, 0.0, 0.0),
                clear_inner=True
            )
            b_edges2 = [e for e in bm2.edges if e.is_boundary]
            if b_edges2:
                bmesh.ops.contextual_create(bm2, geom=b_edges2)
            bm2.to_mesh(ic_half.data); bm2.free()
            ic_half.parent = p_obj; ic_half.location = (0, 0, 0.008 * H)
            plate_halves.append((p_obj, ic_half, s_sgn))
        all_plate_objs = [o for tup in plate_halves for o in tup[:2]]
        self.key_visibility(all_plate_objs, [(31, 42)])

        slant_q = (-fwd).to_track_quat('Z', 'Y').to_euler()
        for p_obj, _, s_sgn in plate_halves:
            p_obj.location = face_c + fwd * (0.28 * H) - up * (0.22 * H) - cam_right * (0.12 * H)
            p_obj.rotation_euler = slant_q
            p_obj.keyframe_insert('location', frame=31); p_obj.keyframe_insert('rotation_euler', frame=31)

            p_obj.location = face_c + cam_right * (s_sgn * 0.04 * H)
            p_obj.rotation_euler = (slant_q.x + 0.1, slant_q.y + s_sgn * 0.25, slant_q.z)
            p_obj.keyframe_insert('location', frame=33); p_obj.keyframe_insert('rotation_euler', frame=33)

            p_obj.location = face_c + cam_right * (s_sgn * 0.26 * H) - up * (0.45 * H)
            p_obj.rotation_euler = (slant_q.x + 1.1, slant_q.y + s_sgn * 1.4, slant_q.z + 0.7)
            p_obj.keyframe_insert('location', frame=42); p_obj.keyframe_insert('rotation_euler', frame=42)

        # Face Frosting Splat across FOREHEAD, CHEEKS, NOSE & 3 STUCK CANDLES (Frames 33..78)
        splats = []
        splat_defs = [
            (-0.048, 0.042, 0.088, 0.036, (1.35, 0.35, 0.85), False),
            (0.052, 0.038, 0.088, 0.034, (1.30, 0.35, 0.90), False),
            (0.004, 0.062, 0.085, 0.032, (1.45, 0.32, 0.75), False),
            (-0.058, -0.022, 0.098, 0.034, (1.20, 0.38, 1.05), False),
            (0.050, -0.028, 0.098, 0.032, (1.15, 0.38, 1.00), True),
            (0.000, -0.014, 0.115, 0.026, (1.10, 0.45, 0.85), True),
        ]
        for dx, dh, df, r, sc_v, keep_long in splat_defs:
            bpy.ops.mesh.primitive_ico_sphere_add(subdivisions=3, radius=r * H)
            bl = self.track(bpy.context.active_object); bl.data.materials.append(m_pink)
            bl.location = Vector((0, 0, z_min + (0.80 + dh) * H)) + cam_right * (dx * H) + fwd * (df * H)
            bl.scale = sc_v
            splats.append((bl, keep_long))
        self.key_visibility([b for b, k in splats if not k], [(33, 78)])
        self.key_visibility([b for b, k in splats if k], [(33, 88)])

        stuck_cdls = []
        for dx, dh, tilt in ((-0.04, 0.075, -0.35), (0.01, 0.090, 0.10), (0.05, 0.070, 0.42)):
            bpy.ops.mesh.primitive_cylinder_add(vertices=10, radius=0.009 * H, depth=0.075 * H)
            sc = self.track(bpy.context.active_object); sc.data.materials.append(m_c2)
            sc.location = Vector((0, 0, z_min + (0.80 + dh) * H)) + cam_right * (dx * H) + fwd * (0.08 * H)
            sc.rotation_euler = (0.35, tilt, 0.0)
            stuck_cdls.append(sc)
        self.key_visibility(stuck_cdls, [(33, 78)])

    def build_03_chilli(self):
        H, z_min, fwd, cam_right = self.H, self.z_min, self.fwd, self.cam_right
        self.key_neutral(1); self.reset_sk(1); self.key_root(1); self.key_chili_blush(1, 0.0)

        # 1..25 Hold & inspect red pepper, 26..35 Eat pepper
        for f in (1, 18):
            self.key_neutral(f)
            self.anim_arm('R', f, up_tilt=0.40, fwd_tilt=0.80, elbow_flex=1.05)
            self.key_sk('JawOpen', f, 0.45 if f == 18 else 0.0)
        self.key_neutral(30)
        self.anim_arm('R', 30, up_tilt=0.65, fwd_tilt=0.95, out_tilt=-0.35, elbow_flex=1.35)
        self.key_sk('JawOpen', 30, 0.90)

        # 36..62 Turn red & run off-screen viewer-right!
        self.key_chili_blush(36, 0.2); self.key_chili_blush(45, 0.85); self.key_chili_blush(105, 0.85); self.key_chili_blush(115, 0.0)
        self.key_neutral(46)
        self.key_root(46, loc=cam_right * (0.45 * H) + Vector((0, 0, 0.06 * H)), yaw=-1.2)
        self.key_sk('JawOpen', 46, 1.0); self.key_sk('EyesBlink', 46, 0.85)
        self.anim_arm('L', 46, up_tilt=1.0, out_tilt=0.5); self.anim_arm('R', 46, up_tilt=1.0, out_tilt=0.5)

        self.key_root(60, loc=cam_right * (1.85 * H), yaw=-1.4)
        self.key_root(92, loc=cam_right * (1.85 * H), yaw=1.4)

        # 96..115 Jump back panting & fanning mouth!
        for f, fan in ((100, 0.8), (108, 0.5), (115, 0.9)):
            self.key_neutral(f); self.key_root(f, loc=(0, 0, 0))
            self.anim_arm('R', f, up_tilt=0.6, fwd_tilt=0.85, elbow_flex=fan + 0.4)
            self.key_sk('JawOpen', f, 0.85)

        self.key_neutral(125); self.reset_sk(125); self.key_root(125)

        # Pepper prop + steam puff
        m_pepper = make_simple_mat('RedPepper', (0.90, 0.05, 0.03), rough=0.22)
        bpy.ops.mesh.primitive_cone_add(vertices=16, radius1=0.025 * H, radius2=0.004 * H, depth=0.14 * H)
        pep = self.track(bpy.context.active_object); pep.data.materials.append(m_pepper)
        pep.location = Vector((0, 0, z_min + 0.55 * H)) + fwd * (0.28 * H) + cam_right * (-0.16 * H)
        pep.rotation_euler = (0.9, 0.3, 0.2)
        pep.keyframe_insert('location', frame=1)
        pep.location = Vector((0, 0, z_min + 0.76 * H)) + fwd * (0.14 * H)
        pep.keyframe_insert('location', frame=30)
        self.key_visibility([pep], [(1, 31)])

    def build_05_french_sandwich(self):
        H, z_min, fwd, cam_right = self.H, self.z_min, self.fwd, self.cam_right
        self.key_neutral(1); self.reset_sk(1)
        for f in (1, 10):
            self.key_neutral(f)
            self.anim_arm('L', f, up_tilt=0.35, fwd_tilt=0.85, elbow_flex=0.95)
            self.anim_arm('R', f, up_tilt=0.35, fwd_tilt=0.85, elbow_flex=0.95)
            self.key_sk('JawOpen', f, 0.65 if f == 10 else 0.3)

        # Swallow wide tilt back (14..24)
        self.key_neutral(16)
        self.key_bone('spine', 16, axis_rot(self.pos_x, -0.25))
        self.key_bone('head', 16, axis_rot(self.pos_x, -0.45))
        self.anim_arm('L', 16, up_tilt=0.75, fwd_tilt=0.80, elbow_flex=1.0)
        self.anim_arm('R', 16, up_tilt=0.75, fwd_tilt=0.80, elbow_flex=1.0)
        self.key_sk('JawOpen', 16, 1.0)

        # Pat tummy happily (30..52)
        for f, jaw in ((32, 0.0), (42, 0.2), (52, 0.0)):
            self.key_neutral(f)
            self.anim_arm('R', f, fwd_tilt=0.75, out_tilt=-0.45, elbow_flex=0.9)
            self.key_sk('JawOpen', f, jaw); self.key_sk('EyesBlink', f, 0.3 if f == 42 else 0.0)
        self.key_neutral(69); self.reset_sk(69)

        # Baguette sandwich prop
        m_bread = make_simple_mat('Baguette', (0.78, 0.48, 0.18), rough=0.65)
        m_let = make_simple_mat('Lettuce', (0.20, 0.72, 0.16), rough=0.55)
        m_tom = make_simple_mat('Tomato', (0.88, 0.14, 0.10), rough=0.35)
        sub_root = self.track(bpy.data.objects.new('SubRoot', None)); bpy.context.scene.collection.objects.link(sub_root)
        sub_parts = []
        bpy.ops.mesh.primitive_cylinder_add(vertices=20, radius=0.048 * H, depth=0.42 * H)
        br = self.track(bpy.context.active_object); br.data.materials.append(m_bread); br.parent = sub_root
        br.rotation_euler = (0, math.radians(90), 0); sub_parts.append(br)
        bpy.ops.mesh.primitive_cylinder_add(vertices=16, radius=0.050 * H, depth=0.38 * H)
        lt = self.track(bpy.context.active_object); lt.data.materials.append(m_let); lt.parent = sub_root
        lt.rotation_euler = (0, math.radians(90), 0); lt.scale = (0.3, 1.0, 1.0); sub_parts.append(lt)
        bpy.ops.mesh.primitive_cylinder_add(vertices=16, radius=0.049 * H, depth=0.36 * H)
        tm = self.track(bpy.context.active_object); tm.data.materials.append(m_tom); tm.parent = sub_root
        tm.rotation_euler = (0, math.radians(90), 0); tm.scale = (0.25, 0.9, 1.0); tm.location = (0, 0, 0.01 * H); sub_parts.append(tm)
        self.key_visibility(sub_parts, [(1, 24)])

        sub_root.location = Vector((0, 0, z_min + 0.52 * H)) + fwd * (0.26 * H)
        sub_root.keyframe_insert('location', frame=1); sub_root.keyframe_insert('rotation_euler', frame=1)
        sub_root.location = Vector((0, 0, z_min + 0.80 * H)) + fwd * (0.14 * H)
        sub_root.rotation_euler = (0, -0.55, 0)
        sub_root.keyframe_insert('location', frame=18); sub_root.keyframe_insert('rotation_euler', frame=18)

    def build_07_ice_cream(self):
        H, z_min, fwd, cam_right = self.H, self.z_min, self.fwd, self.cam_right
        self.key_neutral(1); self.reset_sk(1); self.key_root(1)
        # 1..55 lick popsicle; 65..95 brain freeze rocket upward; 96..112 drop back
        for f, jaw in ((1, 0.35), (22, 0.70), (45, 0.85), (60, 0.35)):
            self.key_neutral(f)
            self.anim_arm('R', f, up_tilt=0.45, fwd_tilt=0.90, out_tilt=-0.2, elbow_flex=1.15)
            self.key_bone('head', f, axis_rot(self.pos_x, 0.12))
            self.key_sk('JawOpen', f, jaw)

        self.key_neutral(68); self.key_sk('EyesBlink', 68, 1.0); self.key_sk('JawOpen', 68, 0.9)
        self.anim_arm('L', 68, up_tilt=1.2, out_tilt=0.5); self.anim_arm('R', 68, up_tilt=1.2, out_tilt=0.5)
        self.key_root(68, loc=(0, 0, 0))
        self.key_root(84, loc=(0, 0, 1.65 * H))
        self.key_root(96, loc=(0, 0, 0.10 * H))
        self.key_neutral(100); self.key_root(100); self.key_sk('EyesBlink', 100, 0.2); self.key_sk('JawOpen', 100, 0.0)
        self.key_neutral(112); self.reset_sk(112); self.key_root(112)

        # Rainbow popsicle
        m_stick = make_simple_mat('PopStick', (0.78, 0.62, 0.42), rough=0.7)
        m_p1 = make_simple_mat('PopRed', (0.95, 0.15, 0.22), rough=0.25)
        m_p2 = make_simple_mat('PopYel', (0.98, 0.82, 0.12), rough=0.25)
        m_p3 = make_simple_mat('PopGrn', (0.20, 0.82, 0.28), rough=0.25)
        pop_root = self.track(bpy.data.objects.new('PopRoot', None)); bpy.context.scene.collection.objects.link(pop_root)
        parts = []
        bpy.ops.mesh.primitive_cube_add(size=0.04 * H)
        stk = self.track(bpy.context.active_object); stk.scale = (0.25, 0.1, 1.8); stk.data.materials.append(m_stick); stk.parent = pop_root; parts.append(stk)
        for idx, m in enumerate((m_p3, m_p2, m_p1)):
            bpy.ops.mesh.primitive_cube_add(size=0.06 * H)
            b = self.track(bpy.context.active_object); b.scale = (0.75, 0.35, 0.5); b.data.materials.append(m)
            b.parent = pop_root; b.location = (0, 0, (0.055 + idx * 0.03) * H); parts.append(b)
        self.key_visibility(parts, [(1, 64)])
        pop_root.location = Vector((0, 0, z_min + 0.58 * H)) + fwd * (0.25 * H) - cam_right * (0.14 * H)
        pop_root.keyframe_insert('location', frame=1)
        pop_root.location = Vector((0, 0, z_min + 0.72 * H)) + fwd * (0.18 * H) - cam_right * (0.04 * H)
        pop_root.keyframe_insert('location', frame=25)
        pop_root.keyframe_insert('location', frame=55)

    def build_09_milk(self):
        H, z_min, fwd, cam_right = self.H, self.z_min, self.fwd, self.cam_right
        self.key_neutral(1); self.reset_sk(1); self.key_root(1)
        # 1..30 sip straw; 38..62 float up with balloon; 66..88 crash & dizzy; 92..106 idle
        for f in (1, 15, 30):
            self.key_neutral(f)
            self.anim_arm('R', f, up_tilt=0.4, fwd_tilt=0.85, elbow_flex=1.0)
            self.key_sk('CheeksPuff', f, -0.3 if f == 15 else 0.0)
        self.key_neutral(45)
        self.key_root(45, loc=(0, 0, 0.45 * H))
        self.key_sk('BellyBig', 45, 0.65); self.key_sk('EyesBlink', 45, 0.35)
        self.anim_arm('L', 45, up_tilt=0.8, out_tilt=0.45); self.anim_arm('R', 45, up_tilt=0.8, out_tilt=0.45)

        self.key_neutral(60); self.key_root(60, loc=(0, 0, 1.55 * H)); self.key_sk('BellyBig', 60, 0.75)
        self.key_neutral(70); self.key_root(70, loc=(0, 0, 0.0)); self.key_sk('BellyBig', 70, 0.0); self.key_sk('EyesBlink', 70, 1.0)
        self.key_bone('spine', 70, axis_rot(self.pos_x, 0.32))
        self.key_neutral(88); self.key_root(88); self.key_sk('EyesBlink', 88, 0.3)
        self.key_neutral(106); self.reset_sk(106); self.key_root(106)

        m_steel = make_simple_mat('JugSteel', (0.78, 0.80, 0.84), rough=0.22, metallic=0.85)
        m_bal = make_simple_mat('BalloonRed', (0.94, 0.14, 0.16), rough=0.22)
        bpy.ops.mesh.primitive_cylinder_add(vertices=24, radius=0.075 * H, depth=0.18 * H)
        jug = self.track(bpy.context.active_object); jug.data.materials.append(m_steel)
        jug.location = Vector((0, 0, z_min + 0.50 * H)) + fwd * (0.25 * H) - cam_right * (0.16 * H)
        self.key_visibility([jug], [(1, 34)])

        bpy.ops.mesh.primitive_uv_sphere_add(segments=24, ring_count=16, radius=0.18 * H)
        bal = self.track(bpy.context.active_object); bal.data.materials.append(m_bal)
        bal.location = Vector((0, 0, z_min + 1.08 * H)) + fwd * (0.10 * H) - cam_right * (0.06 * H)
        bal.keyframe_insert('location', frame=35)
        bal.location = Vector((0, 0, z_min + 2.4 * H)) + fwd * (0.10 * H)
        bal.keyframe_insert('location', frame=60)
        self.key_visibility([bal], [(35, 62)])

    def build_22_watermelon(self):
        H, z_min, fwd = self.H, self.z_min, self.fwd
        self.key_neutral(1); self.reset_sk(1); self.key_root(1)
        # 1..16 hold watermelon; 20..30 swallow whole; 34..82 giant belly bloat; 86..98 hop/burp; 102..113 idle
        for f in (1, 12):
            self.key_neutral(f)
            self.anim_arm('L', f, up_tilt=0.35, fwd_tilt=0.90, elbow_flex=0.95)
            self.anim_arm('R', f, up_tilt=0.35, fwd_tilt=0.90, elbow_flex=0.95)
        self.key_neutral(22)
        self.key_bone('spine', 22, axis_rot(self.pos_x, -0.22))
        self.key_bone('head', 22, axis_rot(self.pos_x, -0.45))
        self.anim_arm('L', 22, up_tilt=0.75, fwd_tilt=0.80, elbow_flex=1.0)
        self.anim_arm('R', 22, up_tilt=0.75, fwd_tilt=0.80, elbow_flex=1.0)
        self.key_sk('JawOpen', 22, 1.0)

        for f in (38, 65, 82):
            self.key_neutral(f)
            self.key_sk('BellyBig', f, 1.0)
            self.key_sk('JawOpen', f, 0.25 if f == 65 else 0.0)
            self.anim_arm('L', f, out_tilt=0.38, fwd_tilt=0.35)
            self.anim_arm('R', f, out_tilt=0.38, fwd_tilt=0.35)

        self.key_neutral(92); self.key_root(92, loc=(0, 0, 0.14 * H)); self.key_sk('BellyBig', 92, 0.25); self.key_sk('JawOpen', 92, 0.70)
        self.key_neutral(102); self.key_root(102); self.reset_sk(102)
        self.key_neutral(113); self.reset_sk(113); self.key_root(113)

        m_mel = make_simple_mat('Watermelon', (0.10, 0.48, 0.12), rough=0.30)
        bpy.ops.mesh.primitive_uv_sphere_add(segments=24, ring_count=16, radius=0.14 * H)
        mel = self.track(bpy.context.active_object); mel.data.materials.append(m_mel); mel.scale = (1.25, 0.9, 0.9)
        mel.location = Vector((0, 0, z_min + 0.50 * H)) + fwd * (0.28 * H)
        mel.keyframe_insert('location', frame=1)
        mel.location = Vector((0, 0, z_min + 0.78 * H)) + fwd * (0.14 * H)
        mel.keyframe_insert('location', frame=22)
        self.key_visibility([mel], [(1, 24)])

    def render_clip(self, clip_name, out_dir):
        self.cleanup_scene_animation()
        n_frames = CLIP_FRAMES[clip_name]
        sc = bpy.context.scene
        sc.frame_start = 1
        sc.frame_end = n_frames
        sc.render.fps = 10

        dispatch = {
            '01_blink': self.build_01_blink,
            '02_cake': self.build_02_cake,
            '03_chilli': self.build_03_chilli,
            '04_fart': self.build_04_fart,
            '05_frenchSandwich': self.build_05_french_sandwich,
            '06_hungry': self.build_06_hungry,
            '07_iceCream': self.build_07_ice_cream,
            '08_listen': self.build_08_listen,
            '09_milk': self.build_09_milk,
            '10_pokeFootLeft': lambda: self.build_10_11_poke_foot('L'),
            '11_pokeFootRight': lambda: self.build_10_11_poke_foot('R'),
            '12_pokeHead': self.build_12_poke_head,
            '13_pokeKnockout': self.build_13_poke_knockout,
            '14_pokeTail': self.build_14_poke_tail,
            '15_skretchScreen': self.build_15_skretch_screen,
            '16_stomach': self.build_16_stomach,
            '17_strokeHappyLong': self.build_17_stroke_happy,
            '18_talk02_DC': lambda: self.build_talk(0.45, 0.04),
            '19_talk02_IC': lambda: self.build_talk(0.60, 0.06),
            '20_talk04_DC': lambda: self.build_talk(0.85, 0.08),
            '21_talk04_IC': lambda: self.build_talk(1.00, 0.10),
            '22_watermelon': self.build_22_watermelon,
            '23_yawn': self.build_23_yawn,
        }
        dispatch[clip_name]()

        clip_dir = os.path.join(out_dir, clip_name)
        os.makedirs(clip_dir, exist_ok=True)
        for fr in range(1, n_frames + 1):
            sc.frame_set(fr)
            sc.render.filepath = os.path.join(clip_dir, f'{fr:04d}.png')
            bpy.ops.render.render(write_still=True)
        print(f"Finished {clip_name} ({n_frames} frames)")

    def render_lookdev(self, out_dir):
        os.makedirs(out_dir, exist_ok=True)
        sc = bpy.context.scene
        cam = sc.camera

        # 1. Neutral front framing check
        self.cleanup_scene_animation()
        self.key_neutral(1); sc.frame_set(1)
        sc.render.filepath = os.path.join(out_dir, 'lookdev_front.png')
        bpy.ops.render.render(write_still=True)

        # 2. 85-deg T-Pose spike check
        self.cleanup_scene_animation()
        self.key_neutral(1)
        self.anim_arm('L', 1, up_tilt=1.48)
        self.anim_arm('R', 1, up_tilt=1.48)
        sc.frame_set(1)
        sc.render.filepath = os.path.join(out_dir, 'lookdev_tpose.png')
        bpy.ops.render.render(write_still=True)

        # 3. Back turnaround check (move cam to back temporarily)
        orig_loc, orig_rot = cam.location.copy(), cam.rotation_euler.copy()
        back_pos = Vector((0, 0, self.z_min + 0.50 * self.H)) - self.fwd * (1.60 * self.H)
        cam_target = Vector((0, 0, self.z_min + 0.495 * self.H))
        cam.location = back_pos
        cam.rotation_euler = (cam_target - back_pos).normalized().to_track_quat('-Z', 'Y').to_euler()
        self.cleanup_scene_animation()
        self.key_neutral(1); sc.frame_set(1)
        sc.render.filepath = os.path.join(out_dir, 'lookdev_back.png')
        bpy.ops.render.render(write_still=True)
        cam.location, cam.rotation_euler = orig_loc, orig_rot

        # 4. Cake key frames (1, 32, 45, 78)
        self.cleanup_scene_animation()
        sc.frame_start = 1; sc.frame_end = 110
        self.build_02_cake()
        for fr in (1, 32, 45, 78):
            sc.frame_set(fr)
            sc.render.filepath = os.path.join(out_dir, f'lookdev_cake_{fr:04d}.png')
            bpy.ops.render.render(write_still=True)

def setup_camera_lights(fwd, cam_right, z_min, H):
    sc = bpy.context.scene
    cam_d = bpy.data.cameras.new('Cam'); cam_d.lens = 35.0
    cam_o = bpy.data.objects.new('Cam', cam_d); sc.collection.objects.link(cam_o)
    cam_pos = Vector((0, 0, z_min + 0.50 * H)) + fwd * (1.60 * H)
    cam_tgt = Vector((0, 0, z_min + 0.495 * H))
    cam_o.location = cam_pos
    cam_o.rotation_euler = (cam_tgt - cam_pos).normalized().to_track_quat('-Z', 'Y').to_euler()
    sc.camera = cam_o

    def add_area(nm, loc, e, col, sz):
        ld = bpy.data.lights.new(nm, type='AREA'); ld.energy = e; ld.color = col; ld.size = sz
        lo = bpy.data.objects.new(nm, ld); sc.collection.objects.link(lo)
        lo.location = loc
        lo.rotation_euler = (cam_tgt - loc).normalized().to_track_quat('-Z', 'Y').to_euler()

    add_area('KeyWarm', cam_pos + cam_right * (1.1 * H) + Vector((0, 0, 1.1 * H)), 140.0 * H * H, (1.0, 0.90, 0.76), 1.3 * H)
    add_area('FillCool', cam_pos - cam_right * (1.3 * H) + Vector((0, 0, 0.4 * H)), 55.0 * H * H, (0.72, 0.84, 1.0), 1.8 * H)
    add_area('RimWarm', -fwd * (1.0 * H) + Vector((0, 0, 1.5 * H)), 110.0 * H * H, (1.0, 0.78, 0.48), 1.2 * H)

    w = bpy.data.worlds.new('World'); sc.world = w; w.use_nodes = True
    bg = w.node_tree.nodes.get('Background')
    bg.inputs['Color'].default_value = (0.14, 0.12, 0.10, 1.0)
    bg.inputs['Strength'].default_value = 0.70

def main():
    argv = sys.argv[sys.argv.index('--') + 1:]
    ap = argparse.ArgumentParser()
    ap.add_argument('--fbx', required=True)
    ap.add_argument('--front-tex', required=True)
    ap.add_argument('--back-tex', required=True)
    ap.add_argument('--out', required=True)
    ap.add_argument('--mode', choices=('lookdev', 'render'), default='lookdev')
    ap.add_argument('--clips', default='')
    ap.add_argument('--samples', type=int, default=8)
    args = ap.parse_args(argv)

    clear_scene()
    bpy.ops.import_scene.fbx(filepath=args.fbx)
    arm, mesh_obj = find_rig()
    if arm.animation_data:
        arm.animation_data_clear()

    fwd, cam_right, pos_x, up = detect_axes(arm)
    z_min, z_max, H, cx = clean_weights_topological(mesh_obj, arm, fwd, pos_x)
    mat, chili_val = setup_projected_ai_material(mesh_obj, fwd, pos_x, up, z_min, H, cx, args.front_tex, args.back_tex)
    add_facial_and_belly_keys(mesh_obj, arm, fwd, pos_x, z_min, H, cx)

    cs = mesh_obj.modifiers.new('CorrectiveSmooth', 'CORRECTIVE_SMOOTH')
    cs.factor = 0.40
    cs.iterations = 4

    setup_camera_lights(fwd, cam_right, z_min, H)

    bpy.ops.mesh.primitive_plane_add(size=6.0 * H, location=(0, 0, z_min - 0.001))
    sc_plane = bpy.context.active_object
    sc_plane.name = 'ShadowCatcherFloor'
    sc_plane.is_shadow_catcher = True

    sc = bpy.context.scene
    sc.render.engine = 'CYCLES'
    sc.cycles.device = 'CPU'
    sc.cycles.samples = args.samples
    sc.cycles.use_adaptive_sampling = True
    sc.cycles.adaptive_threshold = 0.05
    sc.cycles.use_denoising = True
    sc.cycles.denoiser = 'OPENIMAGEDENOISE'
    sc.cycles.use_persistent_data = True
    sc.cycles.max_bounces = 3
    sc.cycles.diffuse_bounces = 1
    sc.cycles.glossy_bounces = 1
    sc.render.resolution_x = 682
    sc.render.resolution_y = 1024
    sc.render.resolution_percentage = 100
    sc.render.image_settings.file_format = 'PNG'
    sc.render.image_settings.color_mode = 'RGBA'
    sc.render.film_transparent = True

    anim = RigAnimator(arm, mesh_obj, fwd, pos_x, cam_right, up, z_min, H, chili_val)
    if args.mode == 'lookdev':
        anim.render_lookdev(args.out)
    else:
        clips = [c.strip() for c in args.clips.split(',') if c.strip()] if args.clips else sorted(CLIP_FRAMES.keys())
        for cname in clips:
            anim.render_clip(cname, args.out)

if __name__ == '__main__':
    main()
