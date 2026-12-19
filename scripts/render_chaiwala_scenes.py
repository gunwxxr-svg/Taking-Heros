import argparse
import math
import os
import sys
from collections import defaultdict, deque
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

def parent_to_head_bone(obj, arm):
    bpy.ops.object.select_all(action='DESELECT')
    obj.select_set(True)
    arm.select_set(True)
    bpy.context.view_layer.objects.active = arm
    arm.data.bones.active = arm.data.bones['head']
    bpy.ops.object.parent_set(type='BONE', keep_transform=True)
    bpy.ops.object.select_all(action='DESELECT')
    bpy.context.view_layer.update()
    parent_mat = obj.matrix_world @ obj.matrix_basis.inverted()
    return parent_mat.to_3x3().inverted()

def sculpt_mouth_pocket_and_eye_sockets(mesh_obj, fwd, pos_x):
    """Add real 3D openable oral cavity at h=0.761 and recess eye sockets at h=0.838 for 3D eyeballs."""
    bpy.context.view_layer.update()
    mw = mesh_obj.matrix_world
    inv_mw = mw.inverted()
    inv_m3 = mw.to_3x3().inverted()
    mesh = mesh_obj.data

    zs = [(mw @ v.co).z for v in mesh.vertices]
    xs = [(mw @ v.co).dot(pos_x) for v in mesh.vertices]
    z_min, z_max = min(zs), max(zs)
    H = max(z_max - z_min, 1e-4)
    cx = 0.5 * (min(xs) + max(xs))
    z_lip = z_min + 0.761 * H

    # Weld all unwelded UV-island boundary cracks into 1 single water-tight manifold mesh!
    bm = bmesh.new()
    bm.from_mesh(mesh)
    bmesh.ops.remove_doubles(bm, verts=bm.verts[:], dist=0.002)
    bm.verts.ensure_lookup_table()
    bm.edges.ensure_lookup_table()
    bm.faces.ensure_lookup_table()
    bmesh.ops.recalc_face_normals(bm, faces=bm.faces[:])
    for f in bm.faces:
        f.smooth = True

    # 1. Recess left & right eyeball sockets slightly inward (-fwd) so glossy 3D eyeballs sit cleanly
    for sgn in (-1.0, 1.0):
        ex_c = cx + sgn * 0.050 * H
        ez_c = z_min + 0.838 * H
        for v in bm.verts:
            wp = mw @ v.co
            dx = (wp.dot(pos_x) - ex_c) / (0.022 * H)
            dz = (wp.z - ez_c) / (0.015 * H)
            yf = wp.dot(fwd) / H
            r2 = dx * dx + dz * dz
            if r2 < 1.0 and 0.055 <= yf <= 0.092:
                # Never depress the glasses nose bridge or upper rim
                if abs(wp.dot(pos_x) - cx) / H >= 0.027 and wp.z <= z_min + 0.848 * H:
                    fac = (1.0 - r2) ** 0.7
                    v.co = inv_mw @ (wp - fwd * (0.022 * H * fac))

    # 2. Bisect horizontal lip seam at z_lip ONLY inside mouth oval, split edges & extrude deep 3D mouth cavity
    mouth_vs = set()
    for v in bm.verts:
        wp = mw @ v.co
        if abs(wp.dot(pos_x) - cx) / H <= 0.050 and 0.746 <= (wp.z - z_min) / H <= 0.776 and wp.dot(fwd) / H >= 0.072:
            mouth_vs.add(v)
    mouth_faces = [f for f in bm.faces if any(v in mouth_vs for v in f.verts)]
    mouth_edges = list({e for f in mouth_faces for e in f.edges})
    mouth_verts = list({v for f in mouth_faces for v in f.verts})

    plane_co_l = inv_mw @ (pos_x * cx + Vector((0, 0, z_lip)))
    plane_no_l = inv_m3 @ Vector((0, 0, 1))
    res = bmesh.ops.bisect_plane(
        bm, geom=mouth_verts + mouth_edges + mouth_faces,
        plane_co=plane_co_l, plane_no=plane_no_l.normalized()
    )
    bm.verts.ensure_lookup_table()
    bm.edges.ensure_lookup_table()
    bm.faces.ensure_lookup_table()

    lip_edges = []
    for g in res.get('geom_cut', []):
        if isinstance(g, bmesh.types.BMEdge):
            mid = mw @ (0.5 * (g.verts[0].co + g.verts[1].co))
            if abs(mid.dot(pos_x) - cx) / H <= 0.043 and mid.dot(fwd) / H >= 0.075:
                lip_edges.append(g)

    cavity_faces = []
    if lip_edges:
        split_ret = bmesh.ops.split_edges(bm, edges=lip_edges)
        bm.verts.ensure_lookup_table()
        bm.edges.ensure_lookup_table()
        bm.faces.ensure_lookup_table()

        open_edges = [
            e for e in bm.edges
            if e.is_boundary and len(e.link_faces) == 1
            and abs(0.5 * ((mw @ e.verts[0].co).z + (mw @ e.verts[1].co).z) - z_lip) <= 0.003 * H
            and (mw @ e.verts[0].co).dot(fwd) / H >= 0.072
            and abs((mw @ e.verts[0].co).dot(pos_x) - cx) / H <= 0.046
        ]
        front_v_upper = {}
        for e in open_edges:
            is_up = (mw @ e.link_faces[0].calc_center_median()).z >= z_lip
            for v in e.verts:
                front_v_upper[v] = is_up

        if open_edges:
            ext = bmesh.ops.extrude_edge_only(bm, edges=open_edges)
            back_verts = [g for g in ext['geom'] if isinstance(g, bmesh.types.BMVert)]
            ext_faces = [g for g in ext['geom'] if isinstance(g, bmesh.types.BMFace)]
            back_edges = [g for g in ext['geom'] if isinstance(g, bmesh.types.BMEdge) and all(v in back_verts for v in g.verts)]
            back_set = set(back_verts)

            for v in back_verts:
                # Find paired front vertex along extruded side edge
                is_up = True
                for e in v.link_edges:
                    ov = e.other_vert(v)
                    if ov not in back_set and ov in front_v_upper:
                        is_up = front_v_upper[ov]
                        break
                dz_back = 0.012 * H if is_up else -0.012 * H
                wp = mw @ v.co
                v.co = inv_mw @ (wp - fwd * (0.048 * H) + Vector((0, 0, dz_back)))

            for f in ext_faces:
                f.material_index = 1
                f.smooth = True
            cavity_faces.extend(ext_faces)

            if back_edges:
                cap = bmesh.ops.contextual_create(bm, geom=back_edges)
                for f in cap.get('faces', []):
                    f.material_index = 1
                    f.smooth = True
                    cavity_faces.append(f)

    bm.normal_update()
    bm.to_mesh(mesh)
    bm.free()

    # Keep track of per-vertex lip upper/lower side (+1 upper, -1 lower, 0 interior-back) using linked face center!
    bm2 = bmesh.new()
    bm2.from_mesh(mesh)
    bm2.verts.ensure_lookup_table()
    lip_side = []
    for v in bm2.verts:
        wp = mw @ v.co
        avg_z = sum((mw @ f.calc_center_median()).z for f in v.link_faces) / max(1, len(v.link_faces))
        all_cav = len(v.link_faces) > 0 and all(f.material_index == 1 for f in v.link_faces)
        lip_side.append((avg_z >= z_lip, all_cav, wp))
    bm2.free()

    print(f"Sculpted 3D mouth cavity ({len(cavity_faces)} cav faces, {len(lip_edges)} split lip edges) & eye sockets.")
    return z_min, z_max, H, cx, z_lip, lip_side

def clean_weights_exact(mesh_obj, arm, fwd, pos_x, z_min, H, cx):
    """Exact cross-section torso + rolled sleeve weight cleaning: zero spikes, zero underarm fins."""
    bpy.context.view_layer.update()
    mw = mesh_obj.matrix_world
    mesh = mesh_obj.data
    verts_w = [mw @ v.co for v in mesh.vertices]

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
        for ia in range(len(vs)):
            ra = v_rep[vs[ia]]
            rb = v_rep[vs[(ia + 1) % len(vs)]]
            if ra != rb:
                adj[ra].add(rb)
                adj[rb].add(ra)

    arm_band = [i for i, p in enumerate(verts_w) if 0.30 < (p.z - z_min) / H < 0.44]
    h_l_seed = max(arm_band, key=lambda i: verts_w[i].dot(pos_x))
    h_r_seed = min(arm_band, key=lambda i: verts_w[i].dot(pos_x))

    def bfs_below(seed, h_lim=0.455):
        seen = {v_rep[seed]}
        q = deque([v_rep[seed]])
        while q:
            u = q.popleft()
            for w in adj[u]:
                if w not in seen and ((verts_w[w].z - z_min) / H) <= h_lim:
                    seen.add(w)
                    q.append(w)
        return seen

    arm_below = bfs_below(h_l_seed, 0.455) | bfs_below(h_r_seed, 0.455)
    arm_bones = {'shoulder.L', 'upperArm.L', 'lowerArm.L', 'hand.L',
                 'shoulder.R', 'upperArm.R', 'lowerArm.R', 'hand.R'}
    leg_l_bones = {'upperLeg.L', 'lowerLeg.L', 'foot.L', 'toe.L'}
    leg_r_bones = {'upperLeg.R', 'lowerLeg.R', 'foot.R', 'toe.R'}
    leg_bones = leg_l_bones | leg_r_bones

    vg_map = {vg.index: vg.name for vg in mesh_obj.vertex_groups}
    bw = []
    back_sleeve_reps = set()

    for i, v in enumerate(mesh.vertices):
        wmap = {}
        for g in v.groups:
            bn = vg_map.get(g.group, '')
            if bn and g.weight > 0.0:
                wmap[bn] = g.weight
        p = verts_w[i]
        h = (p.z - z_min) / H
        dx = (p.dot(pos_x) - cx) / H
        lat = abs(dx)
        yf = p.dot(fwd) / H

        lock_torso = False
        if h <= 0.458:
            lock_torso = (v_rep[i] not in arm_below)
        elif h > 0.67:
            lock_torso = True
        else:
            if yf > 0.010 and lat < 0.182:
                lock_torso = True
            elif yf <= 0.010 and lat < 0.122:
                lock_torso = True

        if lock_torso:
            rem = sum(wmap.pop(b, 0.0) for b in arm_bones)
            if rem > 0.0:
                tgt = 'head' if h > 0.72 else ('chest' if h > 0.50 else ('spine' if h > 0.38 else 'hips'))
                wmap[tgt] = wmap.get(tgt, 0.0) + rem
        elif h <= 0.458 and v_rep[i] in arm_below:
            side = 'L' if dx >= 0 else 'R'
            t_rem = sum(wmap.pop(b, 0.0) for b in ('hips', 'spine', 'chest', 'neck', 'head', 'shoulder.L', 'shoulder.R'))
            if t_rem > 0.0:
                wmap[f'upperArm.{side}'] = wmap.get(f'upperArm.{side}', 0.0) + t_rem
            if yf <= 0.010 and lat >= 0.155 and 0.42 <= h <= 0.62:
                back_sleeve_reps.add(v_rep[i])
        elif 0.458 < h <= 0.62 and yf <= 0.008 and lat >= 0.162:
            back_sleeve_reps.add(v_rep[i])

        if h > 0.32:
            lrem = sum(wmap.pop(b, 0.0) for b in leg_bones)
            if lrem > 0.0:
                wmap['hips'] = wmap.get('hips', 0.0) + lrem
        else:
            if dx > 0.02:
                crem = sum(wmap.pop(b, 0.0) for b in leg_r_bones)
                if crem > 0.0:
                    wmap['hips'] = wmap.get('hips', 0.0) + crem
            elif dx < -0.02:
                crem = sum(wmap.pop(b, 0.0) for b in leg_l_bones)
                if crem > 0.0:
                    wmap['hips'] = wmap.get('hips', 0.0) + crem

        tot = sum(wmap.values()) or 1.0
        bw.append({k: val / tot for k, val in wmap.items() if val > 1e-4})

    # Smooth shoulder/armhole transition on the welded manifold mesh without bleeding onto front gamchha!
    for _ in range(20):
        nxt = list(bw)
        for i in range(len(verts_w)):
            p = verts_w[i]
            h = (p.z - z_min) / H
            yf = p.dot(fwd) / H
            lat = abs(p.dot(pos_x) - cx) / H
            if 0.445 <= h <= 0.68 and not (yf > 0.010 and lat < 0.178):
                ri = v_rep[i]
                nbs = [nb for nb in adj[ri] if (verts_w[nb] - p).length < 0.04 * H and ((verts_w[nb].z - z_min) / H >= 0.440 or v_rep[nb] in arm_below)]
                if not nbs:
                    continue
                acc = defaultdict(float)
                for k, w in bw[i].items():
                    acc[k] += 0.50 * w
                inv = 0.50 / len(nbs)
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

    print(f"Exact zero-fin weights applied ({len(verts_w)} verts, sleeve_mask={len(back_sleeve_reps)}).")
    return v_rep, back_sleeve_reps

def setup_projected_ai_materials(mesh_obj, fwd, pos_x, z_min, H, cx, v_rep, back_sleeve_reps, front_tex_path, back_tex_path):
    """Apply UV_Front & UV_Back AI textures with sleeve back-mask (zero gamchha bleed!) + dark oral cavity mat."""
    mesh = mesh_obj.data
    mw = mesh_obj.matrix_world
    m3 = mw.to_3x3().inverted().transposed()
    cz = z_min + 0.5 * H
    scale_uv = 0.88 / H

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
            vc = 0.5 + dz * scale_uv
            uv_front[li].uv = (0.5 - dx * scale_uv, vc)
            uv_back[li].uv = (0.5 + dx * scale_uv, vc)

    def make_float_attr(name, vals):
        if name in mesh.attributes:
            mesh.attributes.remove(mesh.attributes[name])
        attr = mesh.attributes.new(name=name, type='FLOAT', domain='POINT')
        attr.data.foreach_set('value', vals)

    front_blend, part_rough, part_sss, head_mask = [], [], [], []
    for i, v in enumerate(mesh.vertices):
        wp = mw @ v.co
        wn = (m3 @ v.normal).normalized()
        ndf = wn.dot(fwd)
        h = (wp.z - z_min) / H
        lat = abs(wp.dot(pos_x) - cx) / H
        yf = wp.dot(fwd) / H

        # Behind-gamchha sleeve samples cleanly from UV_Back white sleeve!
        if v_rep[i] in back_sleeve_reps or (yf <= 0.008 and lat >= 0.155 and 0.42 <= h <= 0.62):
            fb = 0.0
        else:
            t = max(0.0, min(1.0, (ndf + 0.22) / 0.44))
            fb = 3 * t * t - 2 * t * t * t
        front_blend.append(fb)

        if 0.815 <= h <= 0.858 and lat <= 0.095 and yf >= 0.03:
            part_rough.append(0.18); part_sss.append(0.02)
        elif h >= 0.69 or (lat >= 0.195 and 0.30 <= h <= 0.45):
            part_rough.append(0.45); part_sss.append(0.10)
        elif h <= 0.075:
            part_rough.append(0.42); part_sss.append(0.0)
        else:
            part_rough.append(0.76); part_sss.append(0.02)

        head_mask.append(max(0.0, min(1.0, (h - 0.69) / 0.05)))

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
    uv_f_n = nt.nodes.new('ShaderNodeUVMap'); uv_f_n.uv_map = 'UV_Front'
    uv_b_n = nt.nodes.new('ShaderNodeUVMap'); uv_b_n.uv_map = 'UV_Back'
    tex_f = nt.nodes.new('ShaderNodeTexImage'); tex_f.image = img_f; tex_f.extension = 'EXTEND'
    tex_b = nt.nodes.new('ShaderNodeTexImage'); tex_b.image = img_b; tex_b.extension = 'EXTEND'
    nt.links.new(uv_f_n.outputs['UV'], tex_f.inputs['Vector'])
    nt.links.new(uv_b_n.outputs['UV'], tex_b.inputs['Vector'])

    a_fb = nt.nodes.new('ShaderNodeAttribute'); a_fb.attribute_name = 'FrontBlend'
    mix_fb = nt.nodes.new('ShaderNodeMix'); mix_fb.data_type = 'RGBA'
    nt.links.new(a_fb.outputs['Fac'], mix_fb.inputs['Factor'])
    nt.links.new(tex_b.outputs['Color'], mix_fb.inputs[6])
    nt.links.new(tex_f.outputs['Color'], mix_fb.inputs[7])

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

    # Oral Cavity dark burgundy inner mouth material (slot 1)
    m_cav = bpy.data.materials.new('OralCavity')
    m_cav.use_nodes = True
    bs_c = m_cav.node_tree.nodes.get('Principled BSDF')
    bs_c.inputs['Base Color'].default_value = (0.18, 0.015, 0.02, 1.0)
    bs_c.inputs['Roughness'].default_value = 0.65

    mesh.materials.clear()
    mesh.materials.append(mat)
    mesh.materials.append(m_cav)
    return mat, chili_val

def add_facial_and_belly_shape_keys(mesh_obj, fwd, pos_x, z_min, H, cx, z_lip, lip_side):
    mesh = mesh_obj.data
    mw = mesh_obj.matrix_world
    inv_mw = mw.inverted()
    if not mesh.shape_keys:
        mesh_obj.shape_key_add(name='Basis')

    sk_jaw = mesh_obj.shape_key_add(name='JawOpen')
    sk_puff = mesh_obj.shape_key_add(name='CheeksPuff')
    sk_blink = mesh_obj.shape_key_add(name='EyesBlink')
    sk_belly = mesh_obj.shape_key_add(name='BellyBig')

    belly_c = pos_x * cx - fwd * (0.04 * H) + Vector((0, 0, z_min + 0.42 * H))
    eye_l_c = Vector((0, 0, z_min + 0.838 * H)) + pos_x * (0.050 * H) + fwd * (0.075 * H)
    eye_r_c = Vector((0, 0, z_min + 0.838 * H)) - pos_x * (0.050 * H) + fwd * (0.075 * H)

    for i, v in enumerate(mesh.vertices):
        wp = mw @ v.co
        h = (wp.z - z_min) / H
        dx = wp.dot(pos_x) - cx
        lat = abs(dx) / H
        yf = wp.dot(fwd) / H
        is_upper_lip, is_cav, _ = lip_side[i]

        # 1. JawOpen: cleanly separates upper & lower lips at z_lip to open hollow mouth cavity!
        if 0.688 <= h <= 0.785 and lat <= 0.088 and yf >= 0.020:
            edge_fade = max(0.0, 1.0 - max(0.0, (lat - 0.032) / 0.056))
            if is_upper_lip and wp.z <= z_lip + 0.015 * H:
                wt = max(0.0, 1.0 - (wp.z - z_lip) / (0.015 * H)) * edge_fade
                sk_jaw.data[i].co = inv_mw @ (wp + Vector((0, 0, 0.008 * H * wt)))
            elif not is_upper_lip:
                bot_fade = math.sin(min(1.0, max(0.0, (h - 0.688) / 0.075)) * math.pi * 0.5)
                drop = 0.048 * H * bot_fade * edge_fade
                sk_jaw.data[i].co = inv_mw @ (wp + Vector((0, 0, -drop)))

        # 2. CheeksPuff
        if 0.74 <= h <= 0.810 and 0.035 <= lat <= 0.118 and yf >= 0.03:
            wt = math.sin(min(1.0, (lat - 0.035) / 0.083) * math.pi)
            push = (pos_x * (1 if dx > 0 else -1) * 0.65 + fwd * 0.75).normalized() * (0.026 * H * wt)
            sk_puff.data[i].co = inv_mw @ (wp + push)

        # 3. EyesBlink fallback lid tighten around 3D eye sockets
        d_el = (wp - eye_l_c).length / H
        d_er = (wp - eye_r_c).length / H
        if (d_el < 0.034 or d_er < 0.034) and yf > 0.045:
            ec = eye_l_c if d_el < d_er else eye_r_c
            wt = math.cos(min(1.0, min(d_el, d_er) / 0.034) * math.pi * 0.5)
            sk_blink.data[i].co = inv_mw @ (wp + Vector((0, 0, (ec.z - wp.z) * 0.35 * wt)))

        # 4. BellyBig: smooth proportional radial scaling from deep spine pivot (zero vest/pocket z-fighting!)
        if 0.28 <= h <= 0.57 and lat < 0.20:
            vh = math.sin(min(1.0, (h - 0.28) / 0.29) * math.pi) ** 0.85
            vl = max(0.0, 1.0 - (lat / 0.20) ** 2)
            vf_front = max(0.15, min(1.0, (yf + 0.03) / 0.09))
            r_vec = Vector((wp.x - belly_c.x, wp.y - belly_c.y, 0.0))
            sk_belly.data[i].co = inv_mw @ (wp + r_vec * (0.95 * vh * vl * vf_front))

def build_3d_eyes_and_mouth_organs(arm, fwd, pos_x, z_min, H, cx, z_lip):
    """Build real 3D Glossy Eyeballs + Irises + Eyelids, Upper/Lower Teeth, and Articulated Tongue parented to head."""
    def make_mat(nm, col, r=0.25, sub=0.0):
        m = bpy.data.materials.new(nm); m.use_nodes = True
        b = m.node_tree.nodes.get('Principled BSDF')
        b.inputs['Base Color'].default_value = (*col, 1.0)
        b.inputs['Roughness'].default_value = r
        if sub > 0 and 'Subsurface Weight' in b.inputs:
            b.inputs['Subsurface Weight'].default_value = sub
        return m

    # Procedural Eyeball material (white sclera + warm chestnut iris + dark limbal ring + large black pupil)
    m_eye = bpy.data.materials.new('EyeballMat'); m_eye.use_nodes = True
    nt = m_eye.node_tree; nt.nodes.clear()
    out_e = nt.nodes.new('ShaderNodeOutputMaterial')
    bs_e = nt.nodes.new('ShaderNodeBsdfPrincipled')
    bs_e.inputs['Roughness'].default_value = 0.04
    if 'Coat Weight' in bs_e.inputs: bs_e.inputs['Coat Weight'].default_value = 1.0
    nt.links.new(bs_e.outputs['BSDF'], out_e.inputs['Surface'])

    tc = nt.nodes.new('ShaderNodeTexCoord')
    sep = nt.nodes.new('ShaderNodeSeparateXYZ')
    nt.links.new(tc.outputs['Object'], sep.inputs['Vector'])
    math_r = nt.nodes.new('ShaderNodeMath'); math_r.operation = 'SQRT'
    math_x2 = nt.nodes.new('ShaderNodeMath'); math_x2.operation = 'MULTIPLY'
    math_y2 = nt.nodes.new('ShaderNodeMath'); math_y2.operation = 'MULTIPLY'
    math_add = nt.nodes.new('ShaderNodeMath'); math_add.operation = 'ADD'
    nt.links.new(sep.outputs['X'], math_x2.inputs[0]); nt.links.new(sep.outputs['X'], math_x2.inputs[1])
    nt.links.new(sep.outputs['Y'], math_y2.inputs[0]); nt.links.new(sep.outputs['Y'], math_y2.inputs[1])
    nt.links.new(math_x2.outputs['Value'], math_add.inputs[0])
    nt.links.new(math_y2.outputs['Value'], math_add.inputs[1])
    nt.links.new(math_add.outputs['Value'], math_r.inputs[0])

    ramp = nt.nodes.new('ShaderNodeValToRGB')
    elts = ramp.color_ramp.elements
    elts[0].position = 0.30; elts[0].color = (0.012, 0.010, 0.012, 1.0)    # Sharp Black Pupil
    elts[1].position = 0.34; elts[1].color = (0.28, 0.13, 0.04, 1.0)       # Warm Chestnut Iris
    e2 = ramp.color_ramp.elements.new(0.62); e2.color = (0.12, 0.05, 0.015, 1.0)  # Iris Limbal Ring
    e3 = ramp.color_ramp.elements.new(0.66); e3.color = (0.96, 0.96, 0.98, 1.0)   # Crisp White Sclera
    nt.links.new(math_r.outputs['Value'], ramp.inputs['Fac'])
    nt.links.new(ramp.outputs['Color'], bs_e.inputs['Base Color'])

    m_lid = make_mat('EyelidSkin', (0.68, 0.36, 0.22), r=0.45, sub=0.12)
    m_teeth = make_mat('TeethWhite', (0.95, 0.94, 0.90), r=0.18)
    m_tongue = make_mat('TonguePink', (0.85, 0.25, 0.30), r=0.32, sub=0.20)

    # Local +Z -> world fwd rotation (track='Z', up='Y')!
    eye_base_rot = fwd.to_track_quat('Z', 'Y').to_euler()

    eyes = {}
    lids = {}
    r_eye = 0.0195 * H
    for s_name, sgn in (('L', 1.0), ('R', -1.0)):
        loc = pos_x * (cx + sgn * 0.050 * H) + fwd * (0.069 * H) + Vector((0, 0, z_min + 0.838 * H))
        bpy.ops.mesh.primitive_uv_sphere_add(segments=24, ring_count=16, radius=1.0)
        eo = bpy.context.active_object; eo.name = f'Eye3D_{s_name}'
        eo.scale = (r_eye, r_eye, r_eye)
        eo.location = loc
        eo.rotation_euler = eye_base_rot
        eo.data.materials.append(m_eye)
        parent_to_head_bone(eo, arm)
        eyes[s_name] = (eo, eo.location.copy(), eo.rotation_euler.copy())

        # Upper Eyelid 113-deg dome shell (Y >= 0 and 0.40*Y + 0.916*Z >= 0) so blink=0 opens completely!
        bpy.ops.mesh.primitive_uv_sphere_add(segments=24, ring_count=16, radius=1.08 * r_eye)
        lo = bpy.context.active_object; lo.name = f'Lid3D_{s_name}'
        bm = bmesh.new(); bm.from_mesh(lo.data)
        bmesh.ops.bisect_plane(bm, geom=bm.verts[:]+bm.edges[:]+bm.faces[:],
                               plane_co=(0, 0, 0), plane_no=(0, -1, 0), clear_outer=True)
        bmesh.ops.bisect_plane(bm, geom=bm.verts[:]+bm.edges[:]+bm.faces[:],
                               plane_co=(0, 0, 0), plane_no=(0, -0.40, -0.916), clear_outer=True)
        bm.to_mesh(lo.data); bm.free()
        lo.location = loc
        lo.rotation_euler = eye_base_rot
        lo.data.materials.append(m_lid)
        parent_to_head_bone(lo, arm)
        lids[s_name] = (lo, lo.location.copy(), lo.rotation_euler.copy())

    # Teeth & Tongue nested deep inside hollow oral cavity at rest (yf = 0.060*H) so closed lips show ZERO white teeth!
    def build_tooth_row(name, is_upper):
        bpy.ops.mesh.primitive_cube_add(size=1.0)
        root_t = bpy.context.active_object; root_t.name = name
        bm = bmesh.new()
        z_t = z_lip + (0.004 * H if is_upper else -0.004 * H)
        n_teeth = 8
        for k in range(n_teeth):
            frac = (k - (n_teeth - 1) * 0.5) / ((n_teeth - 1) * 0.5)
            ang = frac * 0.85
            tx = cx + math.sin(ang) * 0.036 * H
            ty = 0.060 * H - (1.0 - math.cos(ang)) * 0.022 * H
            c = pos_x * tx + fwd * ty + Vector((0, 0, z_t))
            mat_box = Matrix.Translation(c) @ Matrix.Diagonal((0.0085 * H, 0.0045 * H, 0.0082 * H, 1.0))
            bmesh.ops.create_cube(bm, size=1.0, matrix=mat_box)
        bm.to_mesh(root_t.data); bm.free()
        for f in root_t.data.polygons: f.use_smooth = True
        root_t.data.materials.append(m_teeth)
        inv_p = parent_to_head_bone(root_t, arm)
        return root_t, root_t.location.copy(), inv_p

    up_teeth, up_teeth_loc, up_inv_p = build_tooth_row('UpperTeeth3D', True)
    lo_teeth, lo_teeth_loc, lo_inv_p = build_tooth_row('LowerTeeth3D', False)

    bpy.ops.mesh.primitive_uv_sphere_add(segments=20, ring_count=12, radius=1.0)
    tongue = bpy.context.active_object; tongue.name = 'Tongue3D'
    tongue.scale = (0.024 * H, 0.028 * H, 0.0085 * H)
    tongue.location = pos_x * cx + fwd * (0.050 * H) + Vector((0, 0, z_lip - 0.006 * H))
    tongue.data.materials.append(m_tongue)
    tg_inv_p = parent_to_head_bone(tongue, arm)

    return {
        'eyes': eyes, 'lids': lids, 'eye_base_rot': eye_base_rot,
        'up_teeth': (up_teeth, up_teeth_loc, up_inv_p),
        'lo_teeth': (lo_teeth, lo_teeth_loc, lo_inv_p),
        'tongue': (tongue, tongue.location.copy(), tongue.scale.copy(), tg_inv_p),
    }

def make_mat(nm, col, r=0.4, met=0.0, em=None, em_s=0.0, alpha=1.0):
    m = bpy.data.materials.new(nm); m.use_nodes = True
    b = m.node_tree.nodes.get('Principled BSDF')
    b.inputs['Base Color'].default_value = (*col, 1.0)
    b.inputs['Roughness'].default_value = r
    b.inputs['Metallic'].default_value = met
    if alpha < 1.0 and 'Alpha' in b.inputs: b.inputs['Alpha'].default_value = alpha
    if em is not None and 'Emission Color' in b.inputs:
        b.inputs['Emission Color'].default_value = (*em, 1.0)
        b.inputs['Emission Strength'].default_value = em_s
    return m

def make_candy_candle_mat():
    m = bpy.data.materials.new('CandyCandle'); m.use_nodes = True
    nt = m.node_tree; nt.nodes.clear()
    out_n = nt.nodes.new('ShaderNodeOutputMaterial')
    bs = nt.nodes.new('ShaderNodeBsdfPrincipled'); bs.inputs['Roughness'].default_value = 0.25
    nt.links.new(bs.outputs['BSDF'], out_n.inputs['Surface'])
    tc = nt.nodes.new('ShaderNodeTexCoord')
    wv = nt.nodes.new('ShaderNodeTexWave'); wv.wave_type = 'BANDS'; wv.bands_direction = 'DIAGONAL'
    wv.inputs['Scale'].default_value = 8.0
    nt.links.new(tc.outputs['Object'], wv.inputs['Vector'])
    cr = nt.nodes.new('ShaderNodeValToRGB')
    cr.color_ramp.elements[0].position = 0.45; cr.color_ramp.elements[0].color = (0.96, 0.96, 0.96, 1.0)
    cr.color_ramp.elements[1].position = 0.52; cr.color_ramp.elements[1].color = (0.92, 0.12, 0.28, 1.0)
    nt.links.new(wv.outputs['Fac'], cr.inputs['Fac'])
    nt.links.new(cr.outputs['Color'], bs.inputs['Base Color'])
    return m

def make_watermelon_mat():
    m = bpy.data.materials.new('WatermelonRind'); m.use_nodes = True
    nt = m.node_tree; nt.nodes.clear()
    out_n = nt.nodes.new('ShaderNodeOutputMaterial')
    bs = nt.nodes.new('ShaderNodeBsdfPrincipled'); bs.inputs['Roughness'].default_value = 0.20
    nt.links.new(bs.outputs['BSDF'], out_n.inputs['Surface'])
    tc = nt.nodes.new('ShaderNodeTexCoord')
    wv = nt.nodes.new('ShaderNodeTexWave'); wv.wave_type = 'BANDS'; wv.bands_direction = 'Z'
    wv.inputs['Scale'].default_value = 3.8; wv.inputs['Distortion'].default_value = 2.8; wv.inputs['Detail'].default_value = 2.0
    nt.links.new(tc.outputs['Object'], wv.inputs['Vector'])
    cr = nt.nodes.new('ShaderNodeValToRGB')
    cr.color_ramp.elements[0].position = 0.36; cr.color_ramp.elements[0].color = (0.04, 0.22, 0.04, 1.0)
    cr.color_ramp.elements[1].position = 0.64; cr.color_ramp.elements[1].color = (0.36, 0.72, 0.16, 1.0)
    nt.links.new(wv.outputs['Fac'], cr.inputs['Fac'])
    nt.links.new(cr.outputs['Color'], bs.inputs['Base Color'])
    return m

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
    def __init__(self, arm, mesh_obj, fwd, pos_x, cam_right, up, z_min, H, z_lip, chili_val, organs):
        self.arm = arm
        self.mesh_obj = mesh_obj
        self.fwd = fwd
        self.pos_x = pos_x
        self.cam_right = cam_right
        self.up = up
        self.z_min = z_min
        self.H = H
        self.z_lip = z_lip
        self.chili_val = chili_val
        self.organs = organs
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

        # Reset head-attached organs & animations
        for eo, loc, rot in self.organs['eyes'].values():
            if eo.animation_data: eo.animation_data_clear()
            eo.location = loc.copy(); eo.rotation_euler = rot.copy()
        for lo, loc, rot in self.organs['lids'].values():
            if lo.animation_data: lo.animation_data_clear()
            lo.location = loc.copy(); lo.rotation_euler = rot.copy()
        for key in ('up_teeth', 'lo_teeth', 'tongue'):
            obj = self.organs[key][0]
            if obj.animation_data: obj.animation_data_clear()
            obj.location = self.organs[key][1].copy()
            if key == 'tongue': obj.scale = self.organs[key][2].copy()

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

    def key_face(self, frame, jaw=0.0, blink=0.0, puff=0.0, belly=0.0, look_x=0.0, look_y=0.0, tongue_out=0.0):
        """Animate vertex shape keys AND real 3D eyelids, eyeballs, teeth & tongue synchronously!"""
        for nm, val in (('JawOpen', jaw), ('CheeksPuff', puff), ('EyesBlink', blink), ('BellyBig', belly)):
            if self.mesh_obj.data.shape_keys and nm in self.mesh_obj.data.shape_keys.key_blocks:
                kb = self.mesh_obj.data.shape_keys.key_blocks[nm]
                kb.value = val; kb.keyframe_insert(data_path='value', frame=frame)

        # Eyelids rotate down in bone-local coords around X when blinking (116-deg upper dome)
        for s_name, (lo, _, b_rot) in self.organs['lids'].items():
            ang_open = -0.42 + blink * 1.77
            R = b_rot.to_matrix() @ Matrix.Rotation(ang_open, 3, 'X')
            lo.rotation_euler = R.to_euler()
            lo.keyframe_insert('rotation_euler', frame=frame)

        # Eyeballs gaze look_x / look_y
        for s_name, (eo, _, b_rot) in self.organs['eyes'].items():
            R = (b_rot.to_matrix()
                 @ Matrix.Rotation(look_x * 0.45, 3, 'Y')
                 @ Matrix.Rotation(-look_y * 0.38, 3, 'X'))
            eo.rotation_euler = R.to_euler()
            eo.keyframe_insert('rotation_euler', frame=frame)

        # Teeth & Tongue glide forward ONLY as mouth opens so closed mouth is 100% leak-free!
        up_t, up_loc0, up_inv_p = self.organs['up_teeth']
        up_delta_w = Vector((0, 0, 0.005 * self.H * jaw)) + self.fwd * (0.014 * self.H * jaw)
        up_t.location = up_loc0 + (up_inv_p @ up_delta_w)
        up_t.keyframe_insert('location', frame=frame)

        lo_t, lo_loc0, lo_inv_p = self.organs['lo_teeth']
        lo_delta_w = Vector((0, 0, -0.036 * self.H * jaw)) + self.fwd * (0.012 * self.H * jaw)
        lo_t.location = lo_loc0 + (lo_inv_p @ lo_delta_w)
        lo_t.keyframe_insert('location', frame=frame)

        tg, tg_loc0, tg_sc0, tg_inv_p = self.organs['tongue']
        tg_delta_w = Vector((0, 0, -0.022 * self.H * jaw)) + self.fwd * ((0.012 * jaw + 0.032 * tongue_out) * self.H)
        tg.location = tg_loc0 + (tg_inv_p @ tg_delta_w)
        tg.scale = (tg_sc0.x, tg_sc0.y * (1.0 + 0.55 * tongue_out), tg_sc0.z)
        tg.keyframe_insert('location', frame=frame)
        tg.keyframe_insert('scale', frame=frame)

    def reset_face(self, frame):
        self.key_face(frame)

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

    # ---- All 23 Scene Choreographies ----
    def build_01_blink(self):
        self.key_neutral(1); self.key_face(1, blink=0.0)
        self.key_neutral(2); self.key_face(2, blink=1.0)
        self.key_neutral(3); self.key_face(3, blink=0.0)

    def build_08_listen(self):
        self.key_neutral(1)
        self.key_bone('spine', 1, axis_rot(self.pos_x, 0.14) @ axis_rot(self.up, 0.18))
        self.key_bone('head', 1, axis_rot(self.up, 0.25) @ axis_rot(self.pos_x, -0.08))
        self.anim_arm('R', 1, up_tilt=0.85, fwd_tilt=0.45, out_tilt=0.15, elbow_flex=1.35)
        self.key_face(1, look_x=-0.5, look_y=0.1)

    def build_04_fart(self):
        self.key_neutral(1); self.reset_face(1)
        self.key_bone('spine', 5, axis_rot(self.pos_x, 0.18) @ axis_rot(self.fwd, -0.10))
        self.key_bone('hips', 5, axis_rot(self.pos_x, -0.14) @ axis_rot(self.up, 0.15))
        self.key_bone('upperLeg.L', 5, rot_toward(self.u_leg_L, self.pos_x, 0.35))
        self.key_face(5, blink=0.85, puff=0.45)

        self.key_neutral(9)
        self.key_bone('spine', 9, axis_rot(self.pos_x, 0.22) @ axis_rot(self.fwd, 0.12))
        self.key_bone('hips', 9, axis_rot(self.pos_x, -0.16) @ axis_rot(self.up, -0.15))
        self.key_face(9, blink=0.70, jaw=0.35)
        self.key_neutral(14); self.reset_face(14)

    def build_talk(self, max_jaw, bounce):
        for f in range(1, 18):
            t = (f - 1) / 16.0
            self.key_neutral(f)
            self.key_bone('head', f, axis_rot(self.pos_x, -0.05 * t) @ axis_rot(self.up, bounce * math.sin(t * math.pi)))
            self.key_face(f, jaw=max_jaw * t, tongue_out=0.25 * t)

    def build_06_hungry(self):
        self.key_neutral(1); self.reset_face(1)
        for f, jaw, arm_u in ((8, 0.25, 0.7), (15, 0.85, 0.9), (22, 0.95, 0.85)):
            self.key_neutral(f)
            self.key_bone('head', f, axis_rot(self.pos_x, -0.10))
            self.anim_arm('R', f, up_tilt=arm_u, fwd_tilt=0.55, elbow_flex=1.05)
            self.key_face(f, jaw=jaw, look_y=-0.3)
        self.key_neutral(31); self.reset_face(31)

    def build_23_yawn(self):
        self.key_neutral(1); self.reset_face(1)
        self.key_neutral(14)
        self.key_bone('spine', 14, axis_rot(self.pos_x, -0.15))
        self.key_bone('head', 14, axis_rot(self.pos_x, -0.35))
        self.anim_arm('L', 14, up_tilt=0.65, out_tilt=0.35, elbow_flex=0.7)
        self.anim_arm('R', 14, up_tilt=0.65, out_tilt=0.35, elbow_flex=0.7)
        self.key_face(14, jaw=1.0, blink=0.85)
        self.key_neutral(22)
        self.key_bone('head', 22, axis_rot(self.pos_x, -0.22))
        self.key_face(22, jaw=0.5, blink=0.5)
        self.key_neutral(30); self.reset_face(30)

    def build_10_11_poke_foot(self, side):
        u_leg = self.u_leg_L if side == 'L' else self.u_leg_R
        n_end = 40 if side == 'L' else 39
        self.key_neutral(1); self.reset_face(1); self.key_root(1); self.key_root(4, loc=(0, 0, 0))
        for f, hop in ((8, 0.08 * self.H), (15, 0.14 * self.H), (22, 0.06 * self.H)):
            self.key_neutral(f)
            self.key_root(f, loc=(0, 0, hop))
            self.key_bone('spine', f, axis_rot(self.pos_x, 0.35))
            self.key_bone('head', f, axis_rot(self.pos_x, -0.25))
            self.key_bone(f'upperLeg.{side}', f, rot_toward(u_leg, self.fwd, 1.15))
            self.anim_arm('L', f, fwd_tilt=0.95, out_tilt=-0.25, elbow_flex=0.6)
            self.anim_arm('R', f, fwd_tilt=0.95, out_tilt=-0.25, elbow_flex=0.6)
            self.key_face(f, jaw=0.90 if f == 15 else 0.45, blink=0.85)
        self.key_neutral(30); self.key_root(30)
        self.key_bone('head', 30, axis_rot(self.pos_x, 0.12))
        self.key_face(30, blink=0.35)
        self.key_neutral(n_end); self.reset_face(n_end); self.key_root(n_end)

    def build_12_poke_head(self):
        self.key_neutral(1); self.reset_face(1)
        for f, yaw, pitch, jaw in ((5, 0.35, -0.30, 0.65), (10, -0.28, 0.18, 0.25), (15, 0.18, -0.10, 0.10)):
            self.key_neutral(f)
            self.key_bone('spine', f, axis_rot(self.pos_x, pitch * 0.5))
            self.key_bone('head', f, axis_rot(self.up, yaw) @ axis_rot(self.pos_x, pitch))
            self.key_face(f, blink=0.90, jaw=jaw)
        self.key_neutral(22); self.reset_face(22)

    def build_13_poke_knockout(self):
        self.key_neutral(1); self.reset_face(1); self.key_root(1)
        self.key_neutral(12); self.key_root(13, loc=(0, 0, 0))
        self.key_bone('head', 12, axis_rot(self.pos_x, -0.35) @ axis_rot(self.up, 0.25))
        self.anim_arm('L', 12, up_tilt=0.85, out_tilt=0.55)
        self.anim_arm('R', 12, up_tilt=0.85, out_tilt=0.55)
        self.key_face(12, blink=1.0, jaw=0.70)

        fall_loc = -self.fwd * (0.25 * self.H) + Vector((0, 0, 0.14 * self.H))
        for f in (28, 56):
            self.key_neutral(f)
            self.key_root(f, loc=fall_loc, pitch=-1.42)
            self.anim_arm('L', f, out_tilt=0.65); self.anim_arm('R', f, out_tilt=0.65)
            self.key_face(f, blink=1.0, jaw=0.35)

        m_star = make_mat('StarGold', (1.0, 0.85, 0.12), r=0.2, em=(1.0, 0.78, 0.10), em_s=8.0)
        star_root = self.track(bpy.data.objects.new('StarRoot', None)); bpy.context.scene.collection.objects.link(star_root)
        star_root.location = -self.fwd * (0.55 * self.H) + Vector((0, 0, self.z_min + 0.32 * self.H))
        stars = []
        for si in range(3):
            a = si * (2 * math.pi / 3.0)
            bpy.ops.mesh.primitive_ico_sphere_add(subdivisions=1, radius=0.042 * self.H)
            st = self.track(bpy.context.active_object); st.data.materials.append(m_star); st.parent = star_root
            st.location = (math.cos(a) * 0.14 * self.H, math.sin(a) * 0.14 * self.H, 0.0); stars.append(st)
        self.key_visibility(stars, [(26, 65)])
        for f in (26, 45, 65):
            star_root.rotation_euler = (0.0, 0.0, (f - 26) * 0.28); star_root.keyframe_insert('rotation_euler', frame=f)

        self.key_neutral(68); self.key_root(68, loc=(0, 0, 0))
        self.key_bone('spine', 68, axis_rot(self.pos_x, 0.35))
        self.key_face(68, blink=0.35)
        self.key_neutral(83); self.reset_face(83); self.key_root(83)

    def build_14_poke_tail(self):
        self.key_neutral(1); self.reset_face(1)
        for f in (6, 15):
            self.key_neutral(f)
            self.key_bone('spine', f, axis_rot(self.up, 0.38))
            self.key_bone('head', f, axis_rot(self.up, -0.32) @ axis_rot(self.pos_x, 0.12))
            self.anim_arm('L', f, fwd_tilt=0.80, out_tilt=-0.45, elbow_flex=0.95)
            self.anim_arm('R', f, fwd_tilt=0.80, out_tilt=-0.45, elbow_flex=0.95)
            self.key_face(f, blink=0.55, jaw=0.35 if f == 6 else 0.0, look_x=0.6)
        self.key_neutral(22); self.reset_face(22)

    def build_15_skretch_screen(self):
        self.key_neutral(1); self.reset_face(1); self.key_root(1); self.key_root(5, loc=(0, 0, 0))
        for f, z_arm in ((10, 0.35), (17, 1.05), (26, 0.65), (34, 0.25)):
            self.key_neutral(f)
            self.key_root(f, loc=self.fwd * (0.28 * self.H))
            self.key_bone('spine', f, axis_rot(self.pos_x, 0.15))
            self.anim_arm('L', f, up_tilt=z_arm, fwd_tilt=1.05, out_tilt=-0.10, elbow_flex=0.25)
            self.anim_arm('R', f, up_tilt=z_arm, fwd_tilt=1.05, out_tilt=-0.10, elbow_flex=0.25)
            self.key_face(f, jaw=0.35)

        m_scr = make_mat('ScratchLine', (0.95, 0.98, 1.0), r=0.1, em=(0.92, 0.96, 1.0), em_s=5.0, alpha=0.85)
        sc_objs = []
        for idx, offset in enumerate((-0.11, -0.036, 0.036, 0.11)):
            bpy.ops.mesh.primitive_cone_add(vertices=10, radius1=0.005 * self.H, radius2=0.001 * self.H, depth=0.48 * self.H)
            sl = self.track(bpy.context.active_object); sl.data.materials.append(m_scr)
            sl.location = self.fwd * (0.72 * self.H) + self.cam_right * (offset * self.H) + Vector((0, 0, self.z_min + 0.56 * self.H))
            sl.rotation_euler = (0.0, 0.07 * (idx - 1.5), 0.0); sc_objs.append(sl)
        self.key_visibility(sc_objs, [(18, 40)])
        self.key_neutral(43); self.reset_face(43); self.key_root(43)

    def build_16_stomach(self):
        self.key_neutral(1); self.reset_face(1)
        for f, bend, jaw, t_out in ((10, 0.36, 0.35, 0.0), (20, 0.42, 0.65, 0.5), (32, 0.14, 0.25, 0.7)):
            self.key_neutral(f)
            self.key_bone('spine', f, axis_rot(self.pos_x, bend))
            self.key_bone('head', f, axis_rot(self.pos_x, -bend * 0.6))
            self.anim_arm('L', f, fwd_tilt=0.85, out_tilt=-0.45, elbow_flex=0.85)
            self.anim_arm('R', f, fwd_tilt=0.85, out_tilt=-0.45, elbow_flex=0.85)
            self.key_face(f, blink=0.70, jaw=jaw, tongue_out=t_out)
        self.key_neutral(47); self.reset_face(47)

    def build_17_stroke_happy(self):
        self.key_neutral(1); self.reset_face(1)
        for f, sway in ((14, 0.22), (28, -0.22), (42, 0.20), (56, -0.18)):
            self.key_neutral(f)
            self.key_bone('spine', f, axis_rot(self.fwd, sway * 0.4))
            self.key_bone('head', f, axis_rot(self.fwd, sway) @ axis_rot(self.pos_x, -0.06))
            self.key_face(f, blink=0.90)
        self.key_neutral(69); self.reset_face(69)

    def build_02_cake(self):
        H, z_min, fwd, cam_right, up = self.H, self.z_min, self.fwd, self.cam_right, self.up
        self.key_neutral(1); self.reset_face(1)
        self.key_bone('spine', 1, axis_rot(self.pos_x, 0.10))
        self.key_face(1, jaw=0.25, look_y=-0.55)
        self.key_bone('spine', 18, axis_rot(self.pos_x, 0.12))
        self.key_face(18, jaw=0.35, look_y=-0.55)

        self.key_neutral(25)
        self.key_bone('spine', 25, axis_rot(self.pos_x, 0.20))
        self.key_face(25, puff=1.0, blink=0.85, look_y=-0.55)

        self.key_neutral(32)
        self.key_bone('spine', 32, axis_rot(self.pos_x, -0.18))
        self.key_bone('head', 32, axis_rot(self.pos_x, -0.22))
        self.anim_arm('L', 32, up_tilt=0.22, fwd_tilt=0.45, out_tilt=0.25, elbow_flex=0.80)
        self.anim_arm('R', 32, up_tilt=0.22, fwd_tilt=0.45, out_tilt=0.25, elbow_flex=0.80)
        self.key_face(32, blink=1.0)

        self.key_neutral(46)
        self.anim_arm('L', 46, up_tilt=0.05, out_tilt=0.12, elbow_flex=0.35)
        self.anim_arm('R', 46, up_tilt=0.05, out_tilt=0.12, elbow_flex=0.35)
        self.key_face(46, blink=0.55)

        self.key_neutral(60); self.key_face(60, blink=0.15)
        self.key_neutral(72); self.key_face(72, blink=0.10)

        for f, yaw in ((79, 0.12), (86, -0.10)):
            self.key_neutral(f)
            self.anim_arm('R', f, up_tilt=0.18, fwd_tilt=1.08, out_tilt=0.16, elbow_flex=1.35)
            self.key_bone('head', f, axis_rot(up, yaw))
            self.key_face(f, jaw=0.28, blink=0.15)

        self.key_neutral(96); self.reset_face(96)
        self.key_neutral(110); self.reset_face(110)

        # ---- High-Detail Tom-Matched Cake Props ----
        m_plate = make_mat('PlatePorc', (0.94, 0.94, 0.96), r=0.16)
        m_sponge = make_mat('ChocSponge', (0.20, 0.08, 0.03), r=0.72)
        m_pink = make_mat('PinkIcing', (0.96, 0.44, 0.68), r=0.24)
        m_cream = make_mat('CreamSwirl', (0.98, 0.88, 0.72), r=0.40)
        m_candy = make_candy_candle_mat()
        m_flame = make_mat('Flame', (1.0, 0.80, 0.22), r=0.2, em=(1.0, 0.68, 0.12), em_s=16.0)
        m_smoke = make_mat('Smoke', (0.78, 0.80, 0.84), r=0.9, alpha=0.45)
        m_slam_hand = make_mat('SlamHandSkin', (0.86, 0.56, 0.42), r=0.48)

        cake_root = self.track(bpy.data.objects.new('CakeFloorRoot', None))
        bpy.context.scene.collection.objects.link(cake_root)
        cake_root.location = fwd * (0.29 * H) + Vector((0, 0, z_min))
        cake_root.scale = (0.80, 0.80, 0.80)

        floor_parts = []
        bpy.ops.mesh.primitive_cylinder_add(vertices=48, radius=0.25 * H, depth=0.015 * H)
        pl = self.track(bpy.context.active_object); pl.data.materials.append(m_plate); pl.parent = cake_root; pl.location = (0, 0, 0.01 * H); floor_parts.append(pl)

        bpy.ops.mesh.primitive_cylinder_add(vertices=48, radius=0.195 * H, depth=0.15 * H)
        sp = self.track(bpy.context.active_object); sp.data.materials.append(m_sponge); sp.parent = cake_root; sp.location = (0, 0, 0.095 * H); floor_parts.append(sp)

        bpy.ops.mesh.primitive_cylinder_add(vertices=48, radius=0.203 * H, depth=0.075 * H)
        ic = self.track(bpy.context.active_object); ic.data.materials.append(m_pink); ic.parent = cake_root; ic.location = (0, 0, 0.145 * H); floor_parts.append(ic)

        for k in range(14):
            a = k * (2 * math.pi / 14.0)
            bpy.ops.mesh.primitive_uv_sphere_add(segments=12, ring_count=8, radius=0.022 * H)
            dr = self.track(bpy.context.active_object); dr.data.materials.append(m_pink); dr.parent = cake_root
            dr.scale = (0.7, 0.7, 1.9 if k % 2 == 0 else 1.2)
            dr.location = (math.cos(a) * 0.198 * H, math.sin(a) * 0.198 * H, 0.115 * H)
            floor_parts.append(dr)

        for k in range(8):
            a = k * (2 * math.pi / 8.0)
            bpy.ops.mesh.primitive_cone_add(vertices=16, radius1=0.026 * H, radius2=0.004 * H, depth=0.035 * H)
            sw = self.track(bpy.context.active_object); sw.data.materials.append(m_cream); sw.parent = cake_root
            sw.location = (math.cos(a) * 0.138 * H, math.sin(a) * 0.138 * H, 0.20 * H); floor_parts.append(sw)

        flames, smokes = [], []
        for ci, ang in enumerate([0.3, 1.3, 2.3, 3.4, 4.4, 5.5]):
            r = 0.088 * H if ci % 2 == 0 else 0.052 * H
            px, py = math.cos(ang) * r, math.sin(ang) * r
            bpy.ops.mesh.primitive_cylinder_add(vertices=14, radius=0.009 * H, depth=0.08 * H)
            cd = self.track(bpy.context.active_object); cd.data.materials.append(m_candy)
            cd.parent = cake_root; cd.location = (px, py, 0.225 * H); floor_parts.append(cd)

            bpy.ops.mesh.primitive_uv_sphere_add(segments=12, ring_count=8, radius=0.011 * H)
            fl = self.track(bpy.context.active_object); fl.data.materials.append(m_flame); fl.parent = cake_root
            fl.location = (px, py, 0.278 * H); fl.scale = (0.7, 0.7, 1.6); flames.append(fl)

            bpy.ops.mesh.primitive_ico_sphere_add(subdivisions=2, radius=0.024 * H)
            sm = self.track(bpy.context.active_object); sm.data.materials.append(m_smoke); sm.parent = cake_root
            sm.location = (px, py, 0.29 * H); smokes.append(sm)

        for o in floor_parts + flames + smokes:
            for p in o.data.polygons: p.use_smooth = True

        self.key_visibility(floor_parts, [(1, 29)])
        self.key_visibility(flames, [(1, 26)])
        self.key_visibility(smokes, [(24, 29)])
        for fi, fl in enumerate(flames):
            for fr in (1, 10, 20, 25):
                fl.scale = (0.7, 0.7, (0.2 if fr == 25 else 1.6) + 0.3 * ((fr + fi) % 2))
                fl.keyframe_insert('scale', frame=fr)
        for sm in smokes:
            sm.location = (sm.location.x, sm.location.y, 0.29 * H); sm.keyframe_insert('location', frame=24)
            sm.location = (sm.location.x, sm.location.y, 0.44 * H); sm.keyframe_insert('location', frame=29)

        # Breaking White Porcelain Plate facing CAMERA + Frosting/Crumbs + Throwing Hand (Frames 30..42)!
        face_c = Vector((0, 0, z_min + 0.80 * H)) + fwd * (0.145 * H)
        plate_halves = []
        slam_extras = []
        for s_name, s_sgn in (('SlamPlateL', -1.0), ('SlamPlateR', 1.0)):
            bpy.ops.mesh.primitive_cylinder_add(vertices=40, radius=0.140 * H, depth=0.012 * H)
            p_obj = self.track(bpy.context.active_object); p_obj.name = s_name; p_obj.data.materials.append(m_plate)
            bm = bmesh.new(); bm.from_mesh(p_obj.data)
            bmesh.ops.bisect_plane(bm, geom=bm.verts[:]+bm.edges[:]+bm.faces[:], plane_co=(0,0,0), plane_no=(s_sgn, -0.22 * s_sgn, 0), clear_inner=True)
            b_e = [e for e in bm.edges if e.is_boundary]
            if b_e: bmesh.ops.contextual_create(bm, geom=b_e)
            bm.to_mesh(p_obj.data); bm.free()
            for p in p_obj.data.polygons: p.use_smooth = True

            bpy.ops.mesh.primitive_cylinder_add(vertices=32, radius=0.152 * H, depth=0.008 * H)
            ic_half = self.track(bpy.context.active_object); ic_half.data.materials.append(m_pink)
            bm2 = bmesh.new(); bm2.from_mesh(ic_half.data)
            bmesh.ops.bisect_plane(bm2, geom=bm2.verts[:]+bm2.edges[:]+bm2.faces[:], plane_co=(0,0,0), plane_no=(s_sgn, -0.22 * s_sgn, 0), clear_inner=True)
            b_e2 = [e for e in bm2.edges if e.is_boundary]
            if b_e2: bmesh.ops.contextual_create(bm2, geom=b_e2)
            bm2.to_mesh(ic_half.data); bm2.free()
            for p in ic_half.data.polygons: p.use_smooth = True
            ic_half.parent = p_obj; ic_half.location = (0, 0, -0.008 * H)
            plate_halves.append((p_obj, ic_half, s_sgn))

            # Asymmetric pink frosting & sponge crumbs splashed onto the FRONT/crack side of broken plate!
            plate_splats = [
                (-0.025, 0.055, 0.026, (1.5, 0.9, 0.35), False),
                (-0.068, 0.015, 0.030, (1.2, 1.4, 0.35), True),
                (-0.042, -0.052, 0.022, (1.4, 0.8, 0.35), False),
            ] if s_sgn < 0 else [
                (0.038, 0.032, 0.028, (1.3, 1.1, 0.35), False),
                (0.075, -0.020, 0.024, (1.6, 0.8, 0.35), False),
                (0.022, -0.048, 0.020, (1.1, 1.2, 0.35), True),
            ]
            for bx, by, br, bsc, is_choc in plate_splats:
                bpy.ops.mesh.primitive_ico_sphere_add(subdivisions=2, radius=br * H)
                sm_b = self.track(bpy.context.active_object)
                sm_b.data.materials.append(m_sponge if is_choc else m_pink)
                sm_b.parent = p_obj
                sm_b.scale = bsc
                sm_b.location = (bx * H, by * H, 0.008 * H)
                for p in sm_b.data.polygons: p.use_smooth = True
                slam_extras.append(sm_b)

        # Realistic peach skin hand & fingers slamming left plate edge
        p_left = plate_halves[0][0]
        bpy.ops.mesh.primitive_uv_sphere_add(segments=18, ring_count=12, radius=0.034 * H)
        palm = self.track(bpy.context.active_object); palm.data.materials.append(m_slam_hand)
        palm.parent = p_left; palm.scale = (1.2, 0.85, 0.60); palm.location = (-0.118 * H, -0.025 * H, 0.014 * H)
        for p in palm.data.polygons: p.use_smooth = True
        slam_extras.append(palm)
        for fi, fy in enumerate((-0.024, 0.0, 0.024)):
            bpy.ops.mesh.primitive_cylinder_add(vertices=14, radius=0.009 * H, depth=0.040 * H)
            fn = self.track(bpy.context.active_object); fn.data.materials.append(m_slam_hand)
            fn.parent = p_left; fn.rotation_euler = (0.0, math.pi * 0.5, 0.1 * fi)
            fn.location = (-0.095 * H, (fy - 0.018) * H, 0.016 * H)
            for p in fn.data.polygons: p.use_smooth = True
            slam_extras.append(fn)

        self.key_visibility([o for t in plate_halves for o in t[:2]] + slam_extras, [(30, 42)])
        slant_q = (fwd + cam_right * 0.25 - up * 0.16).normalized().to_track_quat('Z', 'Y').to_euler()
        for p_obj, _, s_sgn in plate_halves:
            p_obj.location = face_c + fwd * (0.28 * H) - up * (0.24 * H) - cam_right * (0.22 * H)
            p_obj.rotation_euler = slant_q
            p_obj.keyframe_insert('location', frame=30); p_obj.keyframe_insert('rotation_euler', frame=30)
            p_obj.location = face_c + cam_right * (s_sgn * 0.022 * H)
            p_obj.rotation_euler = (slant_q.x + 0.08, slant_q.y - s_sgn * 0.20, slant_q.z + s_sgn * 0.14)
            p_obj.keyframe_insert('location', frame=32); p_obj.keyframe_insert('rotation_euler', frame=32)
            p_obj.location = face_c + cam_right * (s_sgn * 0.050 * H) - up * (0.06 * H)
            p_obj.rotation_euler = (slant_q.x + 0.25, slant_q.y - s_sgn * 0.34, slant_q.z + s_sgn * 0.26)
            p_obj.keyframe_insert('location', frame=35); p_obj.keyframe_insert('rotation_euler', frame=35)
            p_obj.location = face_c + cam_right * (s_sgn * 0.26 * H) - up * (0.45 * H)
            p_obj.rotation_euler = (slant_q.x + 1.0, slant_q.y + s_sgn * 1.1, slant_q.z + 0.6)
            p_obj.keyframe_insert('location', frame=42); p_obj.keyframe_insert('rotation_euler', frame=42)

        # Organic asymmetric dripping frosting on forehead, nose, & left cheek (eyes stay expressive!) + 3 striped candles!
        splats = []
        splat_defs = [
            (0.008, 0.072, 0.082, 0.032, (1.55, 0.28, 0.85), (0.05, 0.1, 0.12), False),   # Forehead cream dollop holding candles
            (-0.044, 0.070, 0.084, 0.020, (1.30, 0.24, 1.05), (0.0, 0.0, -0.25), False), # Left brow drip above glasses
            (-0.056, -0.015, 0.088, 0.022, (1.10, 0.26, 1.40), (0.0, 0.1, 0.20), False), # Left cheek smear
            (0.002, -0.004, 0.114, 0.018, (1.10, 0.35, 0.90), (0.0, 0.05, 0.0), True),   # Nose tip frosting
            (0.042, -0.026, 0.095, 0.019, (1.25, 0.28, 0.75), (-0.1, -0.2, -0.2), True), # Right mustache smear (for licking!)
        ]
        for dx, dh, df, r, sc_v, rot_v, keep_long in splat_defs:
            bpy.ops.mesh.primitive_ico_sphere_add(subdivisions=3, radius=r * H)
            bl = self.track(bpy.context.active_object); bl.data.materials.append(m_pink)
            bl.location = Vector((0, 0, z_min + (0.80 + dh) * H)) + cam_right * (dx * H) + fwd * (df * H)
            bl.scale = sc_v; bl.rotation_euler = rot_v
            for p in bl.data.polygons: p.use_smooth = True
            splats.append((bl, keep_long))
        self.key_visibility([b for b, k in splats if not k], [(32, 78)])
        self.key_visibility([b for b, k in splats if k], [(32, 88)])

        stuck_cdls = []
        for dx, dh, tilt in ((-0.028, 0.088, -0.30), (0.012, 0.098, 0.08), (0.048, 0.082, 0.38)):
            bpy.ops.mesh.primitive_cylinder_add(vertices=16, radius=0.0085 * H, depth=0.075 * H)
            sc = self.track(bpy.context.active_object); sc.data.materials.append(m_candy)
            sc.location = Vector((0, 0, z_min + (0.80 + dh) * H)) + cam_right * (dx * H) + fwd * (0.075 * H)
            sc.rotation_euler = (0.35, tilt, 0.0)
            for p in sc.data.polygons: p.use_smooth = True
            stuck_cdls.append(sc)
        self.key_visibility(stuck_cdls, [(32, 78)])

    def build_03_chilli(self):
        H, z_min, fwd, cam_right = self.H, self.z_min, self.fwd, self.cam_right
        self.key_neutral(1); self.reset_face(1); self.key_root(1); self.key_chili_blush(1, 0.0)

        for f in (1, 18):
            self.key_neutral(f)
            self.anim_arm('R', f, up_tilt=0.40, fwd_tilt=0.80, elbow_flex=1.05)
            self.key_face(f, jaw=0.45 if f == 18 else 0.0, look_x=0.35, look_y=-0.2)
        self.key_neutral(30)
        self.anim_arm('R', 30, up_tilt=0.65, fwd_tilt=0.95, out_tilt=-0.35, elbow_flex=1.35)
        self.key_face(30, jaw=0.95, tongue_out=0.6)

        self.key_chili_blush(36, 0.2); self.key_chili_blush(45, 0.90); self.key_chili_blush(105, 0.90); self.key_chili_blush(115, 0.0)
        self.key_root(34, loc=(0, 0, 0))
        self.key_neutral(46)
        self.key_root(46, loc=cam_right * (0.45 * H) + Vector((0, 0, 0.06 * H)), yaw=-1.2)
        self.key_face(46, jaw=1.0, blink=0.85, tongue_out=1.0)
        self.anim_arm('L', 46, up_tilt=1.0, out_tilt=0.5); self.anim_arm('R', 46, up_tilt=1.0, out_tilt=0.5)

        self.key_root(60, loc=cam_right * (1.85 * H), yaw=-1.4)
        self.key_root(92, loc=cam_right * (1.85 * H), yaw=1.4)

        for f, fan in ((100, 0.8), (108, 0.5), (115, 0.9)):
            self.key_neutral(f); self.key_root(f, loc=(0, 0, 0))
            self.anim_arm('R', f, up_tilt=0.6, fwd_tilt=0.85, elbow_flex=fan + 0.4)
            self.key_face(f, jaw=0.90, tongue_out=1.0)
        self.key_neutral(125); self.reset_face(125); self.key_root(125)

        # Curved Glossy Red Chilli Pepper + Green Stem
        m_pep = make_mat('RedPepper', (0.90, 0.04, 0.02), r=0.16)
        m_stem = make_mat('GreenStem', (0.14, 0.52, 0.08), r=0.45)
        bpy.ops.mesh.primitive_cone_add(vertices=24, radius1=0.024 * H, radius2=0.004 * H, depth=0.14 * H)
        pep = self.track(bpy.context.active_object); pep.data.materials.append(m_pep)
        for p in pep.data.polygons: p.use_smooth = True
        bpy.ops.mesh.primitive_cylinder_add(vertices=12, radius=0.007 * H, depth=0.03 * H)
        st = self.track(bpy.context.active_object); st.data.materials.append(m_stem)
        for p in st.data.polygons: p.use_smooth = True
        st.parent = pep; st.location = (0, 0, -0.075 * H)
        pep.location = Vector((0, 0, z_min + 0.56 * H)) + fwd * (0.28 * H) - cam_right * (0.16 * H)
        pep.rotation_euler = (0.9, 0.3, 0.2); pep.keyframe_insert('location', frame=1)
        pep.location = Vector((0, 0, z_min + 0.75 * H)) + fwd * (0.14 * H); pep.keyframe_insert('location', frame=30)
        self.key_visibility([pep, st], [(1, 31)])

    def build_05_french_sandwich(self):
        H, z_min, fwd = self.H, self.z_min, self.fwd
        self.key_neutral(1); self.reset_face(1)
        for f in (1, 10):
            self.key_neutral(f)
            self.anim_arm('L', f, up_tilt=0.35, fwd_tilt=0.85, elbow_flex=0.95)
            self.anim_arm('R', f, up_tilt=0.35, fwd_tilt=0.85, elbow_flex=0.95)
            self.key_face(f, jaw=0.65 if f == 10 else 0.35, look_y=-0.35)

        self.key_neutral(16)
        self.key_bone('spine', 16, axis_rot(self.pos_x, -0.25))
        self.key_bone('head', 16, axis_rot(self.pos_x, -0.45))
        self.anim_arm('L', 16, up_tilt=0.75, fwd_tilt=0.80, elbow_flex=1.0)
        self.anim_arm('R', 16, up_tilt=0.75, fwd_tilt=0.80, elbow_flex=1.0)
        self.key_face(16, jaw=1.0)

        for f, jaw in ((32, 0.0), (42, 0.2), (52, 0.0)):
            self.key_neutral(f)
            self.anim_arm('R', f, fwd_tilt=0.75, out_tilt=-0.45, elbow_flex=0.9)
            self.key_face(f, jaw=jaw, blink=0.3 if f == 42 else 0.0)
        self.key_neutral(69); self.reset_face(69)

        m_bread = make_mat('Baguette', (0.78, 0.48, 0.18), r=0.58)
        m_let = make_mat('Lettuce', (0.20, 0.72, 0.16), r=0.50)
        m_tom = make_mat('Tomato', (0.88, 0.12, 0.08), r=0.28)
        m_chz = make_mat('Cheese', (0.98, 0.80, 0.14), r=0.38)
        sub_root = self.track(bpy.data.objects.new('SubRoot', None)); bpy.context.scene.collection.objects.link(sub_root)
        sub_parts = []
        bpy.ops.mesh.primitive_cylinder_add(vertices=28, radius=0.048 * H, depth=0.44 * H)
        br = self.track(bpy.context.active_object); br.data.materials.append(m_bread); br.parent = sub_root
        br.rotation_euler = (0, math.radians(90), 0); sub_parts.append(br)
        bpy.ops.mesh.primitive_cylinder_add(vertices=20, radius=0.052 * H, depth=0.40 * H)
        lt = self.track(bpy.context.active_object); lt.data.materials.append(m_let); lt.parent = sub_root
        lt.rotation_euler = (0, math.radians(90), 0); lt.scale = (0.3, 1.0, 1.0); sub_parts.append(lt)
        bpy.ops.mesh.primitive_cylinder_add(vertices=20, radius=0.050 * H, depth=0.38 * H)
        tm = self.track(bpy.context.active_object); tm.data.materials.append(m_tom); tm.parent = sub_root
        tm.rotation_euler = (0, math.radians(90), 0); tm.scale = (0.25, 0.9, 1.0); tm.location = (0, 0, 0.01 * H); sub_parts.append(tm)
        for o in (br, lt, tm):
            for p in o.data.polygons: p.use_smooth = True
        bpy.ops.mesh.primitive_cube_add(size=0.04 * H)
        cz = self.track(bpy.context.active_object); cz.data.materials.append(m_chz); cz.parent = sub_root
        cz.scale = (6.0, 1.4, 0.25); cz.location = (0, 0, -0.01 * H); sub_parts.append(cz)
        self.key_visibility(sub_parts, [(1, 24)])

        sub_root.location = Vector((0, 0, z_min + 0.52 * H)) + fwd * (0.26 * H)
        sub_root.keyframe_insert('location', frame=1); sub_root.keyframe_insert('rotation_euler', frame=1)
        sub_root.location = Vector((0, 0, z_min + 0.78 * H)) + fwd * (0.14 * H)
        sub_root.rotation_euler = (0, -0.55, 0)
        sub_root.keyframe_insert('location', frame=18); sub_root.keyframe_insert('rotation_euler', frame=18)

    def build_07_ice_cream(self):
        H, z_min, fwd, cam_right = self.H, self.z_min, self.fwd, self.cam_right
        self.key_neutral(1); self.reset_face(1); self.key_root(1)
        for f, jaw, t_out in ((1, 0.35, 0.2), (22, 0.75, 0.95), (45, 0.85, 1.0), (60, 0.4, 0.3)):
            self.key_neutral(f)
            self.anim_arm('R', f, up_tilt=0.45, fwd_tilt=0.90, out_tilt=-0.2, elbow_flex=1.15)
            self.key_bone('head', f, axis_rot(self.pos_x, 0.12))
            self.key_face(f, jaw=jaw, tongue_out=t_out, look_x=0.35, look_y=-0.3)

        self.key_neutral(68); self.key_face(68, blink=1.0, jaw=0.90)
        self.anim_arm('L', 68, up_tilt=1.2, out_tilt=0.5); self.anim_arm('R', 68, up_tilt=1.2, out_tilt=0.5)
        self.key_root(68, loc=(0, 0, 0))
        self.key_root(84, loc=(0, 0, 1.65 * H))
        self.key_root(96, loc=(0, 0, 0.10 * H))
        self.key_neutral(100); self.key_root(100); self.key_face(100, blink=0.2)
        self.key_neutral(112); self.reset_face(112); self.key_root(112)

        m_stick = make_mat('PopStick', (0.78, 0.62, 0.42), r=0.65)
        m_p1 = make_mat('PopRed', (0.95, 0.12, 0.18), r=0.20)
        m_p2 = make_mat('PopYel', (0.98, 0.82, 0.10), r=0.20)
        m_p3 = make_mat('PopGrn', (0.20, 0.82, 0.25), r=0.20)
        pop_root = self.track(bpy.data.objects.new('PopRoot', None)); bpy.context.scene.collection.objects.link(pop_root)
        parts = []
        bpy.ops.mesh.primitive_cube_add(size=0.04 * H)
        stk = self.track(bpy.context.active_object); stk.scale = (0.25, 0.1, 1.8); stk.data.materials.append(m_stick); stk.parent = pop_root; parts.append(stk)
        for idx, m in enumerate((m_p3, m_p2, m_p1)):
            bpy.ops.mesh.primitive_cube_add(size=0.06 * H)
            b = self.track(bpy.context.active_object); b.scale = (0.78, 0.35, 0.5); b.data.materials.append(m)
            b.parent = pop_root; b.location = (0, 0, (0.055 + idx * 0.03) * H); parts.append(b)
        self.key_visibility(parts, [(1, 64)])
        pop_root.location = Vector((0, 0, z_min + 0.58 * H)) + fwd * (0.25 * H) - cam_right * (0.14 * H)
        pop_root.keyframe_insert('location', frame=1)
        pop_root.location = Vector((0, 0, z_min + 0.72 * H)) + fwd * (0.18 * H) - cam_right * (0.04 * H)
        pop_root.keyframe_insert('location', frame=25); pop_root.keyframe_insert('location', frame=55)

    def build_09_milk(self):
        H, z_min, fwd, cam_right = self.H, self.z_min, self.fwd, self.cam_right
        self.key_neutral(1); self.reset_face(1); self.key_root(1)
        for f in (1, 15, 30):
            self.key_neutral(f)
            self.anim_arm('R', f, up_tilt=0.4, fwd_tilt=0.85, elbow_flex=1.0)
            self.key_face(f, puff=-0.25 if f == 15 else 0.0, look_x=0.25, look_y=-0.2)
        self.key_root(34, loc=(0, 0, 0))
        self.key_neutral(45)
        self.key_root(45, loc=(0, 0, 0.45 * H))
        self.key_face(45, belly=0.65, blink=0.35, look_y=0.55)
        self.anim_arm('L', 45, up_tilt=0.8, out_tilt=0.45); self.anim_arm('R', 45, up_tilt=0.8, out_tilt=0.45)

        self.key_neutral(60); self.key_root(60, loc=(0, 0, 1.55 * H)); self.key_face(60, belly=0.75)
        self.key_neutral(70); self.key_root(70, loc=(0, 0, 0.0)); self.key_face(70, blink=1.0)
        self.key_bone('spine', 70, axis_rot(self.pos_x, 0.32))
        self.key_neutral(88); self.key_root(88); self.key_face(88, blink=0.3)
        self.key_neutral(106); self.reset_face(106); self.key_root(106)

        m_steel = make_mat('JugSteel', (0.78, 0.80, 0.84), r=0.20, met=0.88)
        m_milk = make_mat('MilkTop', (0.98, 0.98, 0.96), r=0.12)
        m_straw = make_candy_candle_mat()
        m_bal = make_mat('BalloonPink', (0.95, 0.14, 0.48), r=0.18)
        bpy.ops.mesh.primitive_cylinder_add(vertices=36, radius=0.075 * H, depth=0.18 * H)
        jug = self.track(bpy.context.active_object); jug.data.materials.append(m_steel)
        jug.location = Vector((0, 0, z_min + 0.50 * H)) + fwd * (0.25 * H) - cam_right * (0.16 * H)
        for p in jug.data.polygons: p.use_smooth = True
        bpy.ops.mesh.primitive_cylinder_add(vertices=32, radius=0.068 * H, depth=0.01 * H)
        mlk = self.track(bpy.context.active_object); mlk.data.materials.append(m_milk)
        mlk.parent = jug; mlk.location = (0, 0, 0.088 * H)

        # Crazy-Loop Spiral Straw!
        curve_d = bpy.data.curves.new('CrazyStraw', type='CURVE'); curve_d.dimensions = '3D'; curve_d.bevel_depth = 0.0055 * H
        spl = curve_d.splines.new('NURBS'); pts = []
        for s_i in range(26):
            u = s_i / 25.0
            sx = -0.14 * H * (1 - u) + 0.02 * H * math.cos(u * 4.5 * math.pi) * math.sin(u * math.pi)
            sz = (0.56 + u * 0.20) * H + 0.02 * H * math.sin(u * 4.5 * math.pi) * math.sin(u * math.pi)
            pts.append((sx, 0, sz, 1.0))
        spl.points.add(len(pts) - 1)
        for pi_idx, pv in enumerate(pts): spl.points[pi_idx].co = pv
        straw_obj = self.track(bpy.data.objects.new('CrazyStrawObj', curve_d))
        bpy.context.scene.collection.objects.link(straw_obj)
        straw_obj.data.materials.append(m_straw)
        straw_obj.location = fwd * (0.20 * H) + Vector((0, 0, z_min))
        self.key_visibility([jug, mlk, straw_obj], [(1, 34)])

        bpy.ops.mesh.primitive_uv_sphere_add(segments=36, ring_count=20, radius=0.18 * H)
        bal = self.track(bpy.context.active_object); bal.data.materials.append(m_bal)
        for p in bal.data.polygons: p.use_smooth = True
        bal.location = Vector((0, 0, z_min + 1.08 * H)) + fwd * (0.10 * H) - cam_right * (0.06 * H)
        bal.keyframe_insert('location', frame=35)
        bal.location = Vector((0, 0, z_min + 2.4 * H)) + fwd * (0.10 * H)
        bal.keyframe_insert('location', frame=60)
        self.key_visibility([bal], [(35, 62)])

    def build_22_watermelon(self):
        H, z_min, fwd = self.H, self.z_min, self.fwd
        self.key_neutral(1); self.reset_face(1); self.key_root(1)
        for f in (1, 12):
            self.key_neutral(f)
            self.anim_arm('L', f, up_tilt=0.35, fwd_tilt=0.90, elbow_flex=0.95)
            self.anim_arm('R', f, up_tilt=0.35, fwd_tilt=0.90, elbow_flex=0.95)
            self.key_face(f, look_y=-0.35)
        self.key_neutral(22)
        self.key_bone('spine', 22, axis_rot(self.pos_x, -0.22))
        self.key_bone('head', 22, axis_rot(self.pos_x, -0.45))
        self.anim_arm('L', 22, up_tilt=0.75, fwd_tilt=0.80, elbow_flex=1.0)
        self.anim_arm('R', 22, up_tilt=0.75, fwd_tilt=0.80, elbow_flex=1.0)
        self.key_face(22, jaw=1.0)

        for f in (38, 65, 82):
            self.key_neutral(f)
            self.key_face(f, belly=1.0, jaw=0.25 if f == 65 else 0.0, look_y=-0.45)
            self.anim_arm('L', f, out_tilt=0.38, fwd_tilt=0.35)
            self.anim_arm('R', f, out_tilt=0.38, fwd_tilt=0.35)

        self.key_root(84, loc=(0, 0, 0))
        self.key_neutral(92); self.key_root(92, loc=(0, 0, 0.14 * H)); self.key_face(92, belly=0.25, jaw=0.75)
        self.key_neutral(102); self.key_root(102); self.reset_face(102)
        self.key_neutral(113); self.reset_face(113); self.key_root(113)

        m_mel = make_watermelon_mat()
        bpy.ops.mesh.primitive_uv_sphere_add(segments=48, ring_count=28, radius=0.14 * H)
        mel = self.track(bpy.context.active_object); mel.data.materials.append(m_mel); mel.scale = (1.28, 0.9, 0.9)
        for p in mel.data.polygons: p.use_smooth = True
        mel.location = Vector((0, 0, z_min + 0.50 * H)) + fwd * (0.28 * H); mel.keyframe_insert('location', frame=1)
        mel.location = Vector((0, 0, z_min + 0.78 * H)) + fwd * (0.14 * H); mel.keyframe_insert('location', frame=22)
        self.key_visibility([mel], [(1, 24)])

    def render_clip(self, clip_name, out_dir):
        self.cleanup_scene_animation()
        n_frames = CLIP_FRAMES[clip_name]
        sc = bpy.context.scene; sc.frame_start = 1; sc.frame_end = n_frames; sc.render.fps = 10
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
            '18_talk02_DC': lambda: self.build_talk(0.55, 0.04),
            '19_talk02_IC': lambda: self.build_talk(0.75, 0.06),
            '20_talk04_DC': lambda: self.build_talk(0.90, 0.08),
            '21_talk04_IC': lambda: self.build_talk(1.00, 0.10),
            '22_watermelon': self.build_22_watermelon,
            '23_yawn': self.build_23_yawn,
        }
        dispatch[clip_name]()
        clip_dir = os.path.join(out_dir, clip_name); os.makedirs(clip_dir, exist_ok=True)
        for fr in range(1, n_frames + 1):
            sc.frame_set(fr)
            sc.render.filepath = os.path.join(clip_dir, f'{fr:04d}.png')
            bpy.ops.render.render(write_still=True)
        print(f"Finished {clip_name} ({n_frames} frames)")

    def render_lookdev(self, out_dir):
        os.makedirs(out_dir, exist_ok=True)
        sc = bpy.context.scene; cam = sc.camera

        self.cleanup_scene_animation(); self.key_neutral(1); self.key_face(1, look_x=0.0, look_y=0.0); sc.frame_set(1)
        sc.render.filepath = os.path.join(out_dir, 'lookdev_front.png'); bpy.ops.render.render(write_still=True)

        # Open mouth showing Teeth + Tongue + Hollow Oral Cavity!
        self.cleanup_scene_animation(); self.key_neutral(1)
        self.key_face(1, jaw=1.0, tongue_out=0.45, look_x=-0.35); sc.frame_set(1)
        sc.render.filepath = os.path.join(out_dir, 'lookdev_mouth_open.png'); bpy.ops.render.render(write_still=True)

        # Blink closed eyelids
        self.cleanup_scene_animation(); self.key_neutral(1); self.key_face(1, blink=1.0); sc.frame_set(1)
        sc.render.filepath = os.path.join(out_dir, 'lookdev_blink.png'); bpy.ops.render.render(write_still=True)

        # 85deg T-Pose zero-fin & zero orange bleed check
        self.cleanup_scene_animation(); self.key_neutral(1)
        self.anim_arm('L', 1, up_tilt=1.48); self.anim_arm('R', 1, up_tilt=1.48); sc.frame_set(1)
        sc.render.filepath = os.path.join(out_dir, 'lookdev_tpose.png'); bpy.ops.render.render(write_still=True)

        # Cake key frames (1, 32, 45, 78) + Watermelon F45 bloat
        self.cleanup_scene_animation(); sc.frame_start = 1; sc.frame_end = 110; self.build_02_cake()
        for fr in (1, 32, 45, 78):
            sc.frame_set(fr); sc.render.filepath = os.path.join(out_dir, f'lookdev_cake_{fr:04d}.png')
            bpy.ops.render.render(write_still=True)

        self.cleanup_scene_animation(); sc.frame_start = 1; sc.frame_end = 113; self.build_22_watermelon()
        for fr in (1, 45):
            sc.frame_set(fr); sc.render.filepath = os.path.join(out_dir, f'lookdev_watermelon_{fr:04d}.png')
            bpy.ops.render.render(write_still=True)

def setup_camera_lights(fwd, cam_right, z_min, H):
    """Exact Tom framing (feet ~ y=950, top of head ~ y=245, ~705px tall on 682x1024 alley floor)."""
    sc = bpy.context.scene
    cam_d = bpy.data.cameras.new('Cam'); cam_d.lens = 35.0
    cam_o = bpy.data.objects.new('Cam', cam_d); sc.collection.objects.link(cam_o)
    cam_pos = Vector((0, 0, z_min + 0.64 * H)) + fwd * (1.38 * H)
    cam_tgt = Vector((0, 0, z_min + 0.62 * H))
    cam_o.location = cam_pos
    cam_o.rotation_euler = (cam_tgt - cam_pos).normalized().to_track_quat('-Z', 'Y').to_euler()
    sc.camera = cam_o

    def add_area(nm, loc, e, col, sz):
        ld = bpy.data.lights.new(nm, type='AREA'); ld.energy = e; ld.color = col; ld.size = sz
        lo = bpy.data.objects.new(nm, ld); sc.collection.objects.link(lo)
        lo.location = loc; lo.rotation_euler = (cam_tgt - loc).normalized().to_track_quat('-Z', 'Y').to_euler()

    add_area('KeyWarm', cam_pos + cam_right * (1.0 * H) + Vector((0, 0, 1.0 * H)), 125.0 * H * H, (1.0, 0.90, 0.76), 1.3 * H)
    add_area('FillCool', cam_pos - cam_right * (1.2 * H) + Vector((0, 0, 0.4 * H)), 48.0 * H * H, (0.72, 0.84, 1.0), 1.8 * H)
    add_area('RimWarm', -fwd * (1.0 * H) + Vector((0, 0, 1.5 * H)), 95.0 * H * H, (1.0, 0.78, 0.48), 1.2 * H)

    w = bpy.data.worlds.new('World'); sc.world = w; w.use_nodes = True
    bg = w.node_tree.nodes.get('Background')
    bg.inputs['Color'].default_value = (0.14, 0.12, 0.10, 1.0); bg.inputs['Strength'].default_value = 0.68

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
    z_min, z_max, H, cx, z_lip, lip_side = sculpt_mouth_pocket_and_eye_sockets(mesh_obj, fwd, pos_x)
    v_rep, back_sleeve_reps = clean_weights_exact(mesh_obj, arm, fwd, pos_x, z_min, H, cx)
    mat, chili_val = setup_projected_ai_materials(mesh_obj, fwd, pos_x, z_min, H, cx, v_rep, back_sleeve_reps, args.front_tex, args.back_tex)
    add_facial_and_belly_shape_keys(mesh_obj, fwd, pos_x, z_min, H, cx, z_lip, lip_side)
    organs = build_3d_eyes_and_mouth_organs(arm, fwd, pos_x, z_min, H, cx, z_lip)

    cs = mesh_obj.modifiers.new('CorrectiveSmooth', 'CORRECTIVE_SMOOTH')
    cs.factor = 0.50; cs.iterations = 6

    setup_camera_lights(fwd, cam_right, z_min, H)

    bpy.ops.mesh.primitive_plane_add(size=6.0 * H, location=(0, 0, z_min - 0.001))
    sc_plane = bpy.context.active_object; sc_plane.name = 'ShadowCatcherFloor'; sc_plane.is_shadow_catcher = True

    sc = bpy.context.scene; sc.render.engine = 'CYCLES'; sc.cycles.device = 'CPU'
    sc.cycles.samples = args.samples; sc.cycles.use_adaptive_sampling = True; sc.cycles.adaptive_threshold = 0.05
    sc.cycles.use_denoising = True; sc.cycles.denoiser = 'OPENIMAGEDENOISE'; sc.cycles.use_persistent_data = True
    sc.cycles.max_bounces = 3; sc.cycles.diffuse_bounces = 1; sc.cycles.glossy_bounces = 1
    sc.render.resolution_x = 682; sc.render.resolution_y = 1024; sc.render.resolution_percentage = 100
    sc.render.image_settings.file_format = 'PNG'; sc.render.image_settings.color_mode = 'RGBA'; sc.render.film_transparent = True

    anim = RigAnimator(arm, mesh_obj, fwd, pos_x, cam_right, up, z_min, H, z_lip, chili_val, organs)
    if args.mode == 'lookdev':
        anim.render_lookdev(args.out)
    else:
        clips = [c.strip() for c in args.clips.split(',') if c.strip()] if args.clips else sorted(CLIP_FRAMES.keys())
        for cname in clips:
            anim.render_clip(cname, args.out)

if __name__ == '__main__':
    main()
