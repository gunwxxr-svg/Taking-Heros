import argparse
import json
import math
import os
import sys
from collections import defaultdict, deque
import bpy
import bmesh
from mathutils import Matrix, Vector

DEFAULT_LANDMARKS = {
    'eye_h': 0.838,
    'eye_x': 0.049,
    'eye_y_fwd': 0.0595,
    'eye_r': 0.0185,
    'eyelid_skin_rgb': [0.50, 0.29, 0.22],
    'lip_h': 0.7575,
    'mouth_w': 0.043,
    'mouth_yf_min': 0.072,
    'belly_h': 0.42,
    'head_mask_h': 0.69,
    'eye_rough_h_min': 0.815,
    'eye_rough_h_max': 0.858,
    'sleeve_h_min': 0.42,
    'sleeve_h_max': 0.62,
}
HERO_LM = dict(DEFAULT_LANDMARKS)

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
    '24_namaste': 32,
    '25_chaiSip': 40,
}

PROP_TEX_DIR = os.path.join(os.path.dirname(os.path.abspath(__file__)), 'prop_textures')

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
    """Add real 3D openable oral cavity at exact lip_h and recessed eye sockets at eye_h."""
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
    lip_h = float(HERO_LM['lip_h'])
    mouth_w = float(HERO_LM['mouth_w'])
    mouth_yf_min = float(HERO_LM['mouth_yf_min'])
    eye_h = float(HERO_LM['eye_h'])
    eye_x = float(HERO_LM['eye_x'])
    z_lip = z_min + lip_h * H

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

    # 1. Gently recess L/R eyeball sockets tightly matched to eyeball radius (zero black border gap!)
    for sgn in (-1.0, 1.0):
        ex_c = cx + sgn * eye_x * H
        ez_c = z_min + eye_h * H
        for v in bm.verts:
            wp = mw @ v.co
            dx = (wp.dot(pos_x) - ex_c) / (0.0205 * H)
            dz = (wp.z - ez_c) / (0.0155 * H)
            yf = wp.dot(fwd) / H
            r2 = dx * dx + dz * dz
            if r2 < 1.0 and 0.055 <= yf <= 0.095:
                if abs(wp.dot(pos_x) - cx) / H >= 0.026 and wp.z <= z_min + (eye_h + 0.016) * H:
                    top_fade = min(1.0, max(0.0, (z_min + (eye_h + 0.016) * H - wp.z) / (0.010 * H)))
                    fac = ((1.0 - r2) ** 0.70) * top_fade
                    v.co = inv_mw @ (wp - fwd * (0.0235 * H * fac))

    # 2. Bisect horizontal lip seam RIGHT between upper & lower lips (below mustache & upper lip!)
    mouth_vs = set()
    for v in bm.verts:
        wp = mw @ v.co
        if abs(wp.dot(pos_x) - cx) / H <= mouth_w + 0.008 and abs((wp.z - z_min) / H - lip_h) <= 0.013 and wp.dot(fwd) / H >= mouth_yf_min:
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
            if abs(mid.dot(pos_x) - cx) / H <= mouth_w and mid.dot(fwd) / H >= mouth_yf_min + 0.002:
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
            and abs(0.5 * ((mw @ e.verts[0].co).z + (mw @ e.verts[1].co).z) - z_lip) <= 0.0022 * H
            and (mw @ e.verts[0].co).dot(fwd) / H >= mouth_yf_min
            and abs((mw @ e.verts[0].co).dot(pos_x) - cx) / H <= mouth_w + 0.003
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

    lip_h = (z_lip - z_min) / H
    eye_h = float(HERO_LM['eye_h'])
    eye_x = float(HERO_LM['eye_x'])
    belly_c = pos_x * cx - fwd * (0.04 * H) + Vector((0, 0, z_min + float(HERO_LM['belly_h']) * H))
    eye_l_c = Vector((0, 0, z_min + eye_h * H)) + pos_x * (eye_x * H) + fwd * (0.075 * H)
    eye_r_c = Vector((0, 0, z_min + eye_h * H)) - pos_x * (eye_x * H) + fwd * (0.075 * H)

    for i, v in enumerate(mesh.vertices):
        wp = mw @ v.co
        h = (wp.z - z_min) / H
        dx = wp.dot(pos_x) - cx
        lat = abs(dx) / H
        yf = wp.dot(fwd) / H
        is_upper_lip, is_cav, _ = lip_side[i]

        # 1. JawOpen: organic oval parting right between lips, keeping mustache & pink upper lip intact!
        if (lip_h - 0.068) <= h <= (lip_h + 0.011) and lat <= 0.056 and yf >= 0.025:
            if is_upper_lip and wp.z <= z_lip + 0.0085 * H:
                arch_u = math.cos(min(1.0, lat / 0.044) * math.pi * 0.5) ** 1.15
                wt = max(0.0, 1.0 - max(0.0, wp.z - z_lip) / (0.0085 * H)) * arch_u
                sk_jaw.data[i].co = inv_mw @ (wp + Vector((0, 0, 0.005 * H * wt)) - fwd * (0.003 * H * wt))
            elif not is_upper_lip:
                arch_l = math.cos(min(1.0, lat / 0.055) * math.pi * 0.5) ** 1.15
                bot_fade = math.sin(min(1.0, max(0.0, (h - (lip_h - 0.066)) / 0.066)) * math.pi * 0.5)
                top_prox = max(0.0, 1.0 - max(0.0, z_lip - wp.z) / (0.016 * H))
                drop = 0.044 * H * bot_fade * arch_l
                recess = 0.012 * H * top_prox * arch_l
                sk_jaw.data[i].co = inv_mw @ (wp + Vector((0, 0, -drop)) - fwd * recess)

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
    def make_mat(nm, col, r=0.25, sub=0.0, spec=0.45):
        m = bpy.data.materials.new(nm); m.use_nodes = True
        b = m.node_tree.nodes.get('Principled BSDF')
        b.inputs['Base Color'].default_value = (*col, 1.0)
        b.inputs['Roughness'].default_value = r
        if 'Specular IOR Level' in b.inputs:
            b.inputs['Specular IOR Level'].default_value = spec
        if sub > 0 and 'Subsurface Weight' in b.inputs:
            b.inputs['Subsurface Weight'].default_value = sub
            if 'Subsurface Scale' in b.inputs:
                b.inputs['Subsurface Scale'].default_value = 0.004 * H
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
    elts[0].position = 0.32; elts[0].color = (0.012, 0.010, 0.012, 1.0)    # Sharp Black Pupil
    elts[1].position = 0.36; elts[1].color = (0.28, 0.13, 0.04, 1.0)       # Warm Chestnut Iris
    e2 = ramp.color_ramp.elements.new(0.66); e2.color = (0.11, 0.045, 0.015, 1.0) # Iris Limbal Ring
    e3 = ramp.color_ramp.elements.new(0.70); e3.color = (0.96, 0.96, 0.98, 1.0)   # Crisp White Sclera
    nt.links.new(math_r.outputs['Value'], ramp.inputs['Fac'])
    nt.links.new(ramp.outputs['Color'], bs_e.inputs['Base Color'])

    # Linear warm skin tone matched to recessed brow/cheek socket shadow + matte finish + crisp lash crease
    skin_rgb = tuple(HERO_LM['eyelid_skin_rgb'])
    m_lid = make_mat('EyelidSkin', skin_rgb, r=0.90, sub=0.0, spec=0.02)
    m_lash = make_mat('LashCrease', (0.07, 0.032, 0.020), r=0.75, sub=0.0, spec=0.04)
    m_teeth = make_mat('TeethWhite', (0.95, 0.94, 0.90), r=0.18)
    m_tongue = make_mat('TonguePink', (0.86, 0.24, 0.30), r=0.30, sub=0.22)

    # Local +Z -> world fwd rotation (track='Z', up='Y')!
    eye_base_rot = fwd.to_track_quat('Z', 'Y').to_euler()

    eyes = {}
    lids = {}
    r_eye = float(HERO_LM['eye_r']) * H
    eye_h = float(HERO_LM['eye_h'])
    eye_x = float(HERO_LM['eye_x'])
    eye_yf = float(HERO_LM['eye_y_fwd'])
    for s_name, sgn in (('L', 1.0), ('R', -1.0)):
        loc = pos_x * (cx + sgn * eye_x * H) + fwd * (eye_yf * H) + Vector((0, 0, z_min + eye_h * H))
        bpy.ops.mesh.primitive_uv_sphere_add(segments=26, ring_count=18, radius=1.0)
        eo = bpy.context.active_object; eo.name = f'Eye3D_{s_name}'
        eo.scale = (r_eye, r_eye, r_eye)
        eo.location = loc
        eo.rotation_euler = eye_base_rot
        eo.data.materials.append(m_eye)
        for f in eo.data.polygons: f.use_smooth = True
        parent_to_head_bone(eo, arm)
        eyes[s_name] = (eo, eo.location.copy(), eo.rotation_euler.copy())

        # Upper Eyelid hemispherical dome strictly outside eyeball radius (1.045 * r_eye) so sclera never pokes through!
        bpy.ops.mesh.primitive_uv_sphere_add(segments=24, ring_count=16, radius=1.045 * r_eye)
        lo = bpy.context.active_object; lo.name = f'Lid3D_{s_name}'
        lo.data.materials.append(m_lid)
        lo.data.materials.append(m_lash)
        bm = bmesh.new(); bm.from_mesh(lo.data)
        bmesh.ops.bisect_plane(bm, geom=bm.verts[:]+bm.edges[:]+bm.faces[:],
                               plane_co=(0, 0, 0), plane_no=(0, -1, 0), clear_outer=True)
        bmesh.ops.bisect_plane(bm, geom=bm.verts[:]+bm.edges[:]+bm.faces[:],
                               plane_co=(0, 0, 0), plane_no=(0, -0.15, -0.989), clear_outer=True)
        bmesh.ops.recalc_face_normals(bm, faces=bm.faces[:])
        for bf in bm.faces:
            c = bf.calc_center_median()
            bf.material_index = 1 if (c.y < 0.22 * r_eye and c.z > 0.16 * r_eye) else 0
            bf.smooth = True
        bm.to_mesh(lo.data); bm.free()
        lo.location = loc
        lo.rotation_euler = eye_base_rot
        parent_to_head_bone(lo, arm)
        lids[s_name] = (lo, lo.location.copy(), lo.rotation_euler.copy())

        # Matching Lower Eyelid cup rising smoothly on blink so closed eye shows a seamless lashline!
        bpy.ops.mesh.primitive_uv_sphere_add(segments=24, ring_count=16, radius=1.038 * r_eye)
        lo_b = bpy.context.active_object; lo_b.name = f'LidBot3D_{s_name}'
        lo_b.data.materials.append(m_lid)
        bm_b = bmesh.new(); bm_b.from_mesh(lo_b.data)
        bmesh.ops.bisect_plane(bm_b, geom=bm_b.verts[:]+bm_b.edges[:]+bm_b.faces[:],
                               plane_co=(0, 0, 0), plane_no=(0, 1, 0), clear_outer=True)
        bmesh.ops.bisect_plane(bm_b, geom=bm_b.verts[:]+bm_b.edges[:]+bm_b.faces[:],
                               plane_co=(0, 0, 0), plane_no=(0, 0.20, -0.980), clear_outer=True)
        bmesh.ops.recalc_face_normals(bm_b, faces=bm_b.faces[:])
        for bf in bm_b.faces: bf.smooth = True
        bm_b.to_mesh(lo_b.data); bm_b.free()
        lo_b.location = loc
        lo_b.rotation_euler = eye_base_rot
        parent_to_head_bone(lo_b, arm)
        lids[f'{s_name}_lo'] = (lo_b, lo_b.location.copy(), lo_b.rotation_euler.copy())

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

def make_mat(nm, col, r=0.4, met=0.0, em=None, em_s=0.0, alpha=1.0, coat=0.0, sub=0.0, spec=0.45):
    m = bpy.data.materials.new(nm); m.use_nodes = True
    b = m.node_tree.nodes.get('Principled BSDF')
    b.inputs['Base Color'].default_value = (*col, 1.0)
    b.inputs['Roughness'].default_value = r
    b.inputs['Metallic'].default_value = met
    if 'Specular IOR Level' in b.inputs: b.inputs['Specular IOR Level'].default_value = spec
    if coat > 0 and 'Coat Weight' in b.inputs: b.inputs['Coat Weight'].default_value = coat
    if sub > 0 and 'Subsurface Weight' in b.inputs:
        b.inputs['Subsurface Weight'].default_value = sub
        if 'Subsurface Scale' in b.inputs: b.inputs['Subsurface Scale'].default_value = 0.005
    if alpha < 1.0 and 'Alpha' in b.inputs: b.inputs['Alpha'].default_value = alpha
    if em is not None and 'Emission Color' in b.inputs:
        b.inputs['Emission Color'].default_value = (*em, 1.0)
        b.inputs['Emission Strength'].default_value = em_s
    return m

def make_ai_prop_mat(nm, tex_filename, roughness=0.35, metallic=0.0, bump_str=0.20, coat=0.0, sub=0.0, scale=1.0, use_uv=False, sat=1.0, val=1.0, spec=0.42):
    """Build Cycles PBR material driven by high-res AI image texture + micro bump relief."""
    tex_path = os.path.join(PROP_TEX_DIR, tex_filename)
    if not os.path.exists(tex_path):
        raise FileNotFoundError(f"Missing prop texture: {tex_path}")
    m = bpy.data.materials.new(nm); m.use_nodes = True
    nt = m.node_tree; nt.nodes.clear()
    out_n = nt.nodes.new('ShaderNodeOutputMaterial')
    bs = nt.nodes.new('ShaderNodeBsdfPrincipled')
    bs.inputs['Roughness'].default_value = roughness
    bs.inputs['Metallic'].default_value = metallic
    if coat > 0 and 'Coat Weight' in bs.inputs: bs.inputs['Coat Weight'].default_value = coat
    if sub > 0 and 'Subsurface Weight' in bs.inputs:
        bs.inputs['Subsurface Weight'].default_value = sub
        if 'Subsurface Scale' in bs.inputs: bs.inputs['Subsurface Scale'].default_value = 0.005
    if 'Specular IOR Level' in bs.inputs: bs.inputs['Specular IOR Level'].default_value = spec
    nt.links.new(bs.outputs['BSDF'], out_n.inputs['Surface'])

    tc = nt.nodes.new('ShaderNodeTexCoord')
    mp = nt.nodes.new('ShaderNodeMapping')
    mp.inputs['Scale'].default_value = (scale, scale, scale)
    nt.links.new(tc.outputs['UV' if use_uv else 'Generated'], mp.inputs['Vector'])

    tx = nt.nodes.new('ShaderNodeTexImage')
    tx.image = bpy.data.images.load(tex_path, check_existing=True)
    tx.extension = 'REPEAT'
    if not use_uv:
        tx.projection = 'BOX'
        tx.projection_blend = 0.25
    nt.links.new(mp.outputs['Vector'], tx.inputs['Vector'])

    if abs(sat - 1.0) > 1e-3 or abs(val - 1.0) > 1e-3:
        hsv = nt.nodes.new('ShaderNodeHueSaturation')
        hsv.inputs['Saturation'].default_value = sat
        hsv.inputs['Value'].default_value = val
        nt.links.new(tx.outputs['Color'], hsv.inputs['Color'])
        nt.links.new(hsv.outputs['Color'], bs.inputs['Base Color'])
    else:
        nt.links.new(tx.outputs['Color'], bs.inputs['Base Color'])

    if bump_str > 0.0:
        bw = nt.nodes.new('ShaderNodeRGBToBW')
        bmp = nt.nodes.new('ShaderNodeBump')
        bmp.inputs['Strength'].default_value = bump_str
        bmp.inputs['Distance'].default_value = 0.0025
        nt.links.new(tx.outputs['Color'], bw.inputs['Color'])
        nt.links.new(bw.outputs['Val'], bmp.inputs['Height'])
        nt.links.new(bmp.outputs['Normal'], bs.inputs['Normal'])
    return m

def make_candy_candle_mat():
    m = bpy.data.materials.new('CandyCandle'); m.use_nodes = True
    nt = m.node_tree; nt.nodes.clear()
    out_n = nt.nodes.new('ShaderNodeOutputMaterial')
    bs = nt.nodes.new('ShaderNodeBsdfPrincipled'); bs.inputs['Roughness'].default_value = 0.22
    if 'Coat Weight' in bs.inputs: bs.inputs['Coat Weight'].default_value = 0.45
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
        self.h_dir_L = (arm.matrix_world @ arm.pose.bones['hand.L'].tail - arm.matrix_world @ arm.pose.bones['hand.L'].head).normalized() if 'hand.L' in arm.pose.bones else -up
        self.h_dir_R = (arm.matrix_world @ arm.pose.bones['hand.R'].tail - arm.matrix_world @ arm.pose.bones['hand.R'].head).normalized() if 'hand.R' in arm.pose.bones else -up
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
            if key == 'tongue':
                obj.scale = self.organs[key][2].copy()
                obj.rotation_euler = (0.0, 0.0, 0.0)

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

    def key_face(self, frame, jaw=0.0, blink=0.0, puff=0.0, belly=0.0, look_x=0.0, look_y=0.0, tongue_out=0.0, tongue_up=0.0, tongue_x=0.0):
        """Animate vertex shape keys AND real 3D eyelids, eyeballs, teeth & articulated tongue synchronously!"""
        for nm, val in (('JawOpen', jaw), ('CheeksPuff', puff), ('EyesBlink', blink), ('BellyBig', belly)):
            if self.mesh_obj.data.shape_keys and nm in self.mesh_obj.data.shape_keys.key_blocks:
                kb = self.mesh_obj.data.shape_keys.key_blocks[nm]
                kb.value = val; kb.keyframe_insert(data_path='value', frame=frame)

        # Upper + Lower Eyelids rotate synchronously with wider natural open stance and clean closed lash seam
        for s_name, (lo, _, b_rot) in self.organs['lids'].items():
            if s_name.endswith('_lo'):
                ang_open = 0.62 - blink * 1.76
            else:
                ang_open = -0.34 + blink * 1.66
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
        up_delta_w = Vector((0, 0, -0.001 * self.H * jaw)) + self.fwd * (0.013 * self.H * jaw)
        up_t.location = up_loc0 + (up_inv_p @ up_delta_w)
        up_t.keyframe_insert('location', frame=frame)

        lo_t, lo_loc0, lo_inv_p = self.organs['lo_teeth']
        lo_delta_w = Vector((0, 0, -0.032 * self.H * jaw)) + self.fwd * (0.012 * self.H * jaw)
        lo_t.location = lo_loc0 + (lo_inv_p @ lo_delta_w)
        lo_t.keyframe_insert('location', frame=frame)

        tg, tg_loc0, tg_sc0, tg_inv_p = self.organs['tongue']
        tg_delta_w = (
            Vector((0, 0, (-0.020 * jaw + 0.008 * tongue_up) * self.H))
            + self.fwd * ((0.012 * jaw + 0.028 * tongue_out) * self.H)
            + self.cam_right * (0.009 * tongue_x * self.H)
        )
        tg.location = tg_loc0 + (tg_inv_p @ tg_delta_w)
        tg.scale = (
            tg_sc0.x * (0.94 if tongue_out > 0.3 else 1.0),
            tg_sc0.y * (1.0 + 0.55 * tongue_out),
            tg_sc0.z * (1.0 + 0.12 * tongue_out),
        )
        tg.rotation_euler = (-0.22 * tongue_up, 0.0, -0.22 * tongue_x)
        tg.keyframe_insert('location', frame=frame)
        tg.keyframe_insert('scale', frame=frame)
        tg.keyframe_insert('rotation_euler', frame=frame)

    def reset_face(self, frame):
        self.key_face(frame)

    def key_chili_blush(self, frame, val):
        self.chili_val.outputs[0].default_value = val
        self.chili_val.outputs[0].keyframe_insert('default_value', frame=frame)

    def anim_arm(self, side, frame, up_tilt=0.0, fwd_tilt=0.0, out_tilt=0.0, elbow_flex=0.0, hand_up=0.0, hand_in=0.0, elbow_in=None):
        u_d = self.u_arm_L if side == 'L' else self.u_arm_R
        l_d = self.l_arm_L if side == 'L' else self.l_arm_R
        out_dir = self.pos_x if side == 'L' else -self.pos_x
        in_dir = -out_dir
        Ru = (rot_toward(u_d, self.up, up_tilt)
              @ rot_toward(u_d, self.fwd, fwd_tilt)
              @ rot_toward(u_d, out_dir if out_tilt >= 0 else in_dir, abs(out_tilt)))
        self.key_bone(f'upperArm.{side}', frame, Ru)
        if elbow_in is not None:
            Rl = rot_toward(self.fwd, in_dir, elbow_in) @ rot_toward(l_d, self.fwd, elbow_flex)
            self.key_bone(f'lowerArm.{side}', frame, Rl)
        elif abs(elbow_flex) > 1e-4:
            Rl = rot_toward(l_d, self.fwd, elbow_flex) @ rot_toward(l_d, in_dir, elbow_flex * 0.35)
            self.key_bone(f'lowerArm.{side}', frame, Rl)
        if abs(hand_up) > 1e-4 or abs(hand_in) > 1e-4:
            bpy.context.view_layer.update()
            bname = f'hand.{side}'
            if bname in self.arm.pose.bones:
                pb_h = self.arm.pose.bones[bname]
                cur_dir = (self.arm.matrix_world @ pb_h.tail - self.arm.matrix_world @ pb_h.head).normalized()
                Rh = rot_toward(cur_dir, self.up, hand_up) @ rot_toward(cur_dir, in_dir, hand_in)
                cur_w = self.arm.matrix_world.to_3x3() @ pb_h.matrix.to_3x3()
                pb_h.rotation_mode = 'QUATERNION'
                pb_h.rotation_quaternion = (cur_w.inverted() @ Rh @ cur_w).to_quaternion()
                pb_h.keyframe_insert(data_path='rotation_quaternion', frame=frame)

    def aim_forearm_and_hand_to(self, side, frame, target_world, hand_dir_world=None):
        """Directly aim lowerArm toward target_world so palms touch flush at midline (Namaste)!"""
        bpy.context.scene.frame_set(frame)
        bpy.context.view_layer.update()
        lb = f'lowerArm.{side}'
        if lb in self.arm.pose.bones:
            pb_l = self.arm.pose.bones[lb]
            l_head = self.arm.matrix_world @ pb_l.head
            cur_dir = (self.arm.matrix_world @ pb_l.tail - l_head).normalized()
            want_dir = (target_world - l_head)
            if want_dir.length > 1e-4:
                want_dir.normalize()
                ang = math.acos(max(-1.0, min(1.0, cur_dir.dot(want_dir))))
                Rl = cur_dir.rotation_difference(want_dir).to_matrix()
                if ang > 1e-3:
                    cur_w = self.arm.matrix_world.to_3x3() @ pb_l.matrix.to_3x3()
                    pb_l.rotation_mode = 'QUATERNION'
                    pb_l.rotation_quaternion = pb_l.rotation_quaternion @ (cur_w.inverted() @ Rl @ cur_w).to_quaternion()
                    pb_l.keyframe_insert(data_path='rotation_quaternion', frame=frame)
        if hand_dir_world is not None:
            bpy.context.view_layer.update()
            hb = f'hand.{side}'
            if hb in self.arm.pose.bones:
                pb_h = self.arm.pose.bones[hb]
                h_head = self.arm.matrix_world @ pb_h.head
                cur_hd = (self.arm.matrix_world @ pb_h.tail - h_head).normalized()
                want_hd = hand_dir_world.normalized()
                Rh = cur_hd.rotation_difference(want_hd).to_matrix()
                cur_w = self.arm.matrix_world.to_3x3() @ pb_h.matrix.to_3x3()
                pb_h.rotation_mode = 'QUATERNION'
                pb_h.rotation_quaternion = pb_h.rotation_quaternion @ (cur_w.inverted() @ Rh @ cur_w).to_quaternion()
                pb_h.keyframe_insert(data_path='rotation_quaternion', frame=frame)

    def key_walk_cycle(self, frame, loc=(0, 0, 0), yaw=0.0, lean=0.14, phase=0.0, stride=0.58, knee_lift=0.68, arm_swing=0.55, bob=0.032):
        """Natural bouncy cartoon walk/run step keeping character grounded and expressive."""
        s = math.sin(phase)
        c = math.cos(phase)
        bob_z = abs(s) * bob * self.H
        self.key_root(frame, loc=(loc[0], loc[1], loc[2] + bob_z), yaw=yaw)
        self.key_bone('hips', frame, axis_rot(self.up, yaw + 0.14 * s) @ axis_rot(self.fwd, 0.08 * s))
        self.key_bone('spine', frame, axis_rot(self.pos_x, lean) @ axis_rot(self.up, -0.22 * s))
        self.key_bone('head', frame, axis_rot(self.pos_x, -lean * 0.55) @ axis_rot(self.up, 0.18 * math.sin(phase * 2.0)))
        for side, sgn in (('L', 1.0), ('R', -1.0)):
            u_leg = self.u_leg_L if side == 'L' else self.u_leg_R
            leg_swing = s * sgn * stride
            kn_bend = max(0.05, (c * sgn * 0.5 + 0.5) * knee_lift)
            self.key_bone(f'upperLeg.{side}', frame, rot_toward(u_leg, self.fwd, leg_swing))
            self.key_bone(f'lowerLeg.{side}', frame, axis_rot(self.pos_x, kn_bend))
            self.key_bone(f'foot.{side}', frame, axis_rot(self.pos_x, -0.35 * kn_bend))
            self.anim_arm(side, frame, up_tilt=0.16 + 0.18 * abs(s), fwd_tilt=0.35 - s * sgn * arm_swing, out_tilt=0.22, elbow_flex=0.72)

    def mouth_pos(self, frame, fwd_off=0.0, up_off=0.0, side_off=0.0):
        """Evaluate exact animated world center of Chai Wala's outer lips at `frame`."""
        bpy.context.scene.frame_set(frame)
        bpy.context.view_layer.update()
        up_t = self.organs['up_teeth'][0]
        if up_t.data.vertices:
            local_c = sum((v.co for v in up_t.data.vertices), Vector((0.0, 0.0, 0.0))) / len(up_t.data.vertices)
            p = up_t.matrix_world @ local_c
        else:
            p = Vector((0.0, 0.0, self.z_lip)) + self.fwd * (0.060 * self.H)
        # up_teeth sits recessed inside oral pocket; offset forward to exact outer lips seam
        return p + self.fwd * ((0.042 + fwd_off) * self.H) + self.up * ((-0.006 + up_off) * self.H) + self.cam_right * (side_off * self.H)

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

    def hand_pos(self, side, frame, fwd_off=0.0, up_off=0.0, side_off=0.0):
        """Evaluate exact animated world position of Chai Wala's palm at `frame` after arm poses are keyed."""
        bpy.context.scene.frame_set(frame)
        bpy.context.view_layer.update()
        bname = f'hand.{side}'
        if bname in self.arm.pose.bones:
            pb = self.arm.pose.bones[bname]
            p = self.arm.matrix_world @ pb.head.lerp(pb.tail, 0.52)
        else:
            p = Vector((0, 0, self.z_min + 0.55 * self.H)) + self.fwd * (0.25 * self.H)
        return p + self.fwd * (fwd_off * self.H) + self.up * (up_off * self.H) + self.cam_right * (side_off * self.H)

    def make_bmesh_obj(self, name, bm, mat, smooth=True, parent=None):
        me = bpy.data.meshes.new(name)
        bmesh.ops.recalc_face_normals(bm, faces=bm.faces[:])
        bm.normal_update()
        bm.to_mesh(me)
        bm.free()
        if smooth:
            for poly in me.polygons:
                poly.use_smooth = True
        obj = self.track(bpy.data.objects.new(name, me))
        bpy.context.scene.collection.objects.link(obj)
        obj.data.materials.append(mat)
        if parent is not None:
            obj.parent = parent
        return obj

    def _build_5point_star(self, name, radius, thickness, mat, parent=None):
        bm = bmesh.new()
        r_out = radius
        r_in = radius * 0.42
        top_v = bm.verts.new((0, 0, thickness))
        bot_v = bm.verts.new((0, 0, -thickness))
        ring = []
        for k in range(10):
            a = k * (math.pi / 5.0) - math.pi * 0.5
            rr = r_out if k % 2 == 0 else r_in
            ring.append(bm.verts.new((math.cos(a) * rr, math.sin(a) * rr, 0.0)))
        for k in range(10):
            nk = (k + 1) % 10
            bm.faces.new((top_v, ring[k], ring[nk]))
            bm.faces.new((bot_v, ring[nk], ring[k]))
        return self.make_bmesh_obj(name, bm, mat, smooth=False, parent=parent)

    # ---- All 25 Expressive Scene Choreographies ----
    def build_01_blink(self):
        self.key_neutral(1); self.key_face(1, blink=0.0)
        self.key_neutral(2); self.key_bone('chest', 2, axis_rot(self.pos_x, -0.02)); self.key_face(2, blink=1.0)
        self.key_neutral(3); self.key_face(3, blink=0.0)

    def build_08_listen(self):
        self.key_neutral(1)
        self.key_bone('hips', 1, axis_rot(self.up, -0.10))
        self.key_bone('spine', 1, axis_rot(self.pos_x, 0.14) @ axis_rot(self.up, 0.16))
        self.key_bone('chest', 1, axis_rot(self.pos_x, 0.06))
        self.key_bone('head', 1, axis_rot(self.up, 0.28) @ axis_rot(self.pos_x, -0.06) @ axis_rot(self.fwd, -0.12))
        self.anim_arm('R', 1, up_tilt=0.92, fwd_tilt=0.42, out_tilt=0.14, elbow_flex=1.42)
        self.anim_arm('L', 1, up_tilt=0.06, out_tilt=0.12, elbow_flex=0.32)
        self.key_face(1, look_x=-0.50, look_y=0.12, jaw=0.06)

    def build_04_fart(self):
        self.key_neutral(1); self.reset_face(1)
        # Anticipation lean + surprised squat + left leg pop
        self.key_bone('spine', 4, axis_rot(self.pos_x, 0.22) @ axis_rot(self.fwd, -0.12))
        self.key_bone('hips', 4, axis_rot(self.pos_x, -0.16) @ axis_rot(self.up, 0.18))
        self.key_bone('upperLeg.L', 4, rot_toward(self.u_leg_L, self.pos_x, 0.40))
        self.key_bone('lowerLeg.L', 4, axis_rot(self.pos_x, 0.35))
        self.anim_arm('L', 4, out_tilt=0.30, elbow_flex=0.45)
        self.anim_arm('R', 4, fwd_tilt=0.65, out_tilt=-0.15, elbow_flex=1.15)
        self.key_face(4, blink=0.88, puff=0.55)

        # Nose pinch / wave hand in front of face
        self.key_neutral(9)
        self.key_bone('spine', 9, axis_rot(self.pos_x, 0.18) @ axis_rot(self.fwd, 0.14))
        self.key_bone('hips', 9, axis_rot(self.pos_x, -0.14) @ axis_rot(self.up, -0.16))
        self.key_bone('head', 9, axis_rot(self.up, -0.25) @ axis_rot(self.pos_x, -0.10))
        self.anim_arm('R', 9, up_tilt=0.55, fwd_tilt=0.85, out_tilt=-0.10, elbow_flex=1.35)
        self.key_face(9, blink=0.72, jaw=0.38, look_x=0.35)
        self.key_neutral(14); self.reset_face(14)

    def build_talk(self, max_jaw, bounce):
        for f in range(1, 18):
            t = (f - 1) / 16.0
            s = math.sin(t * math.pi)
            self.key_neutral(f)
            self.key_bone('chest', f, axis_rot(self.pos_x, 0.03 * s))
            self.key_bone('head', f, axis_rot(self.pos_x, -0.07 * s) @ axis_rot(self.up, bounce * s) @ axis_rot(self.fwd, bounce * 0.4 * math.sin(t * 2 * math.pi)))
            if f in (5, 11):
                self.anim_arm('R', f, fwd_tilt=0.35 * s, out_tilt=0.14, elbow_flex=0.55 * s)
            self.key_face(f, jaw=max_jaw * (0.4 + 0.6 * math.sin(t * math.pi)), tongue_out=0.22 * s, blink=0.9 if f == 9 else 0.0)

    def build_06_hungry(self):
        self.key_neutral(1); self.reset_face(1)
        for f, jaw, arm_u, sway in ((6, 0.25, 0.58, 0.08), (13, 0.85, 0.85, -0.08), (20, 0.95, 0.78, 0.06), (26, 0.45, 0.60, -0.04)):
            self.key_neutral(f)
            self.key_bone('spine', f, axis_rot(self.pos_x, 0.10) @ axis_rot(self.fwd, sway))
            self.key_bone('head', f, axis_rot(self.pos_x, -0.14) @ axis_rot(self.fwd, sway * 1.4))
            self.anim_arm('R', f, up_tilt=0.10, fwd_tilt=0.75, out_tilt=-0.42, elbow_flex=arm_u + 0.35)
            self.anim_arm('L', f, fwd_tilt=0.25, out_tilt=0.15, elbow_flex=0.45)
            self.key_face(f, jaw=jaw, look_y=0.22, blink=0.25 if f in (6, 20) else 0.0)
        self.key_neutral(31); self.reset_face(31)

    def build_23_yawn(self):
        self.key_neutral(1); self.reset_face(1)
        # Cooldown crouch anticipation
        self.key_neutral(6)
        self.key_bone('spine', 6, axis_rot(self.pos_x, 0.10))
        self.anim_arm('L', 6, fwd_tilt=0.25, elbow_flex=0.4); self.anim_arm('R', 6, fwd_tilt=0.25, elbow_flex=0.4)
        self.key_face(6, jaw=0.2, blink=0.4)
        # Big overhead stretch + wide yawn
        self.key_neutral(14)
        self.key_bone('spine', 14, axis_rot(self.pos_x, -0.16))
        self.key_bone('chest', 14, axis_rot(self.pos_x, -0.10))
        self.key_bone('head', 14, axis_rot(self.pos_x, -0.36))
        self.anim_arm('L', 14, up_tilt=0.95, out_tilt=0.55, elbow_flex=0.55)
        self.anim_arm('R', 14, up_tilt=0.95, out_tilt=0.55, elbow_flex=0.55)
        self.key_face(14, jaw=1.0, blink=0.88)
        # Slow relaxed drop
        self.key_neutral(22)
        self.key_bone('head', 22, axis_rot(self.pos_x, -0.18))
        self.anim_arm('L', 22, up_tilt=0.30, out_tilt=0.25, elbow_flex=0.3)
        self.anim_arm('R', 22, up_tilt=0.30, out_tilt=0.25, elbow_flex=0.3)
        self.key_face(22, jaw=0.45, blink=0.55)
        self.key_neutral(30); self.reset_face(30)

    def build_10_11_poke_foot(self, side):
        u_leg = self.u_leg_L if side == 'L' else self.u_leg_R
        n_end = 40 if side == 'L' else 39
        self.key_neutral(1); self.reset_face(1); self.key_root(1)
        self.key_neutral(4); self.key_root(4, loc=(0, 0, -0.02 * self.H)); self.key_bone('spine', 4, axis_rot(self.pos_x, 0.14))
        for f, hop, leg_a, fl_out in ((9, 0.08 * self.H, 1.05, 0.34), (16, 0.16 * self.H, 1.24, 0.44), (24, 0.07 * self.H, 0.96, 0.30)):
            self.key_neutral(f)
            self.key_root(f, loc=(0, 0, hop))
            self.key_bone('spine', f, axis_rot(self.pos_x, 0.32))
            self.key_bone('head', f, axis_rot(self.pos_x, -0.24))
            self.key_bone(f'upperLeg.{side}', f, rot_toward(u_leg, self.fwd, leg_a))
            self.key_bone(f'lowerLeg.{side}', f, axis_rot(self.pos_x, 0.85))
            # Keep arms flung outward/forward for balance so forearms NEVER clip through orange stole!
            self.anim_arm('L', f, up_tilt=0.40, fwd_tilt=0.62, out_tilt=fl_out, elbow_flex=0.75)
            self.anim_arm('R', f, up_tilt=0.40, fwd_tilt=0.62, out_tilt=fl_out, elbow_flex=0.75)
            self.key_face(f, jaw=0.90 if f == 16 else 0.55, blink=0.58 if f == 16 else 0.25, look_y=-0.35)
        self.key_neutral(32); self.key_root(32)
        self.key_bone('head', 32, axis_rot(self.pos_x, 0.12))
        self.key_face(32, blink=0.22)
        self.key_neutral(n_end); self.reset_face(n_end); self.key_root(n_end)

    def build_12_poke_head(self):
        self.key_neutral(1); self.reset_face(1)
        for f, yaw, pitch, roll, jaw, blk, out_a in (
            (4,  0.42, -0.28,  0.22, 0.78, 0.52, 0.42),
            (8, -0.44,  0.14, -0.24, 0.65, 0.35, 0.36),
            (12, 0.38, -0.10,  0.18, 0.55, 0.20, 0.32),
            (16, -0.26, 0.06, -0.12, 0.28, 0.10, 0.24),
        ):
            self.key_neutral(f)
            self.key_bone('spine', f, axis_rot(self.pos_x, pitch * 0.42) @ axis_rot(self.fwd, roll * 0.38))
            self.key_bone('neck', f, axis_rot(self.up, yaw * 0.42))
            self.key_bone('head', f, axis_rot(self.up, yaw) @ axis_rot(self.pos_x, pitch) @ axis_rot(self.fwd, roll))
            # Wave both hands defensively outward like "Nooo!" without crossing stole
            self.anim_arm('L', f, up_tilt=0.45, fwd_tilt=0.58, out_tilt=out_a, elbow_flex=0.72)
            self.anim_arm('R', f, up_tilt=0.45, fwd_tilt=0.58, out_tilt=out_a, elbow_flex=0.72)
            self.key_face(f, blink=blk, jaw=jaw, look_x=-yaw * 0.9)
        self.key_neutral(22); self.reset_face(22)

    def build_13_poke_knockout(self):
        self.key_neutral(1); self.reset_face(1); self.key_root(1)
        # Dizzy stagger before fall
        self.key_neutral(7); self.key_bone('head', 7, axis_rot(self.pos_x, -0.32) @ axis_rot(self.up, 0.28))
        self.key_face(7, blink=0.95, jaw=0.72, look_x=0.4)
        self.key_neutral(14); self.key_root(14, loc=(0, 0, 0))
        self.key_bone('spine', 14, axis_rot(self.fwd, -0.22) @ axis_rot(self.pos_x, -0.15))
        self.key_bone('head', 14, axis_rot(self.pos_x, -0.25) @ axis_rot(self.up, -0.32))
        self.anim_arm('L', 14, up_tilt=0.90, out_tilt=0.60); self.anim_arm('R', 14, up_tilt=0.90, out_tilt=0.60)
        self.key_face(14, blink=1.0, jaw=0.55)

        bpy.context.scene.frame_set(1); bpy.context.view_layer.update()
        hips_rel_z = ((self.arm.matrix_world @ self.arm.pose.bones['hips'].head).z - self.z_min) if 'hips' in self.arm.pose.bones else 0.48 * self.H
        fall_loc = -self.fwd * (0.28 * self.H) + Vector((0, 0, 0.13 * self.H - hips_rel_z))
        for f in (28, 56):
            self.key_neutral(f)
            self.key_root(f, loc=fall_loc, pitch=-1.45)
            self.key_bone('upperLeg.L', f, axis_rot(self.pos_x, -0.20) @ axis_rot(self.fwd, 0.08))
            self.key_bone('upperLeg.R', f, axis_rot(self.pos_x, -0.20) @ axis_rot(self.fwd, -0.08))
            self.key_bone('lowerLeg.L', f, axis_rot(self.pos_x, 0.36))
            self.key_bone('lowerLeg.R', f, axis_rot(self.pos_x, 0.36))
            self.anim_arm('L', f, out_tilt=0.72, elbow_flex=0.28); self.anim_arm('R', f, out_tilt=0.72, elbow_flex=0.28)
            self.key_face(f, blink=1.0, jaw=0.32)

        m_star = make_ai_prop_mat('StarGoldAI', 'tex_knockout_star.jpg', roughness=0.14, metallic=0.88, bump_str=0.06, coat=0.65, scale=2.0, sat=1.35, val=1.12)
        m_spark = make_mat('StarSparkle', (1.0, 0.92, 0.45), r=0.10, em=(1.0, 0.85, 0.25), em_s=10.0)
        bpy.context.scene.frame_set(28); bpy.context.view_layer.update()
        if 'head' in self.arm.pose.bones:
            head_w = self.arm.matrix_world @ self.arm.pose.bones['head'].head
        else:
            head_w = -self.fwd * (0.55 * self.H) + Vector((0, 0, self.z_min + 0.18 * self.H))

        star_root = self.track(bpy.data.objects.new('StarRoot', None)); bpy.context.scene.collection.objects.link(star_root)
        star_root.location = head_w + self.up * (0.20 * self.H) + self.fwd * (0.08 * self.H)
        star_tilt = self.track(bpy.data.objects.new('StarTiltRing', None)); bpy.context.scene.collection.objects.link(star_tilt)
        star_tilt.parent = star_root
        star_tilt.rotation_euler = (-0.28, 0.08, 0.0)

        stars = []
        n_stars = 4
        for si in range(n_stars):
            a = si * (2.0 * math.pi / n_stars)
            st = self._build_5point_star(f'KOStar_{si}', 0.064 * self.H, 0.018 * self.H, m_star, parent=star_tilt)
            st.location = (math.cos(a) * 0.19 * self.H, math.sin(a) * 0.19 * self.H, 0.0)
            st.rotation_euler = (math.radians(78), 0.0, a)
            st.keyframe_insert('rotation_euler', frame=25)
            st.rotation_euler = (math.radians(78), 2.0 * math.pi, a + 2.0 * math.pi)
            st.keyframe_insert('rotation_euler', frame=66)
            stars.append(st)

            # Twinkling mini diamond spark opposite each star
            a_sp = a + math.pi / n_stars
            bpy.ops.mesh.primitive_ico_sphere_add(subdivisions=1, radius=0.015 * self.H)
            sp = self.track(bpy.context.active_object); sp.data.materials.append(m_spark)
            sp.parent = star_tilt
            sp.location = (math.cos(a_sp) * 0.155 * self.H, math.sin(a_sp) * 0.155 * self.H, 0.025 * self.H * (1 if si % 2 == 0 else -1))
            stars.append(sp)

        self.key_visibility(stars, [(25, 66)])
        star_tilt.rotation_euler = (-0.28, 0.08, 0.0); star_tilt.keyframe_insert('rotation_euler', frame=25)
        star_tilt.rotation_euler = (-0.28, 0.08, 4.5 * math.pi); star_tilt.keyframe_insert('rotation_euler', frame=66)
        for obj_lin in [star_tilt] + stars[::2]:
            if obj_lin.animation_data and obj_lin.animation_data.action:
                for fc in obj_lin.animation_data.action.fcurves:
                    for kp in fc.keyframe_points:
                        kp.interpolation = 'LINEAR'

        # Groggy recovery rubbing head
        self.key_neutral(70); self.key_root(70, loc=(0, 0, 0))
        self.key_bone('spine', 70, axis_rot(self.pos_x, 0.32))
        self.anim_arm('R', 70, up_tilt=0.88, fwd_tilt=0.45, elbow_flex=1.30)
        self.key_face(70, blink=0.40)
        self.key_neutral(83); self.reset_face(83); self.key_root(83)

    def build_14_poke_tail(self):
        self.key_neutral(1); self.reset_face(1); self.key_root(1)
        for f, z_hop, twist, jaw, blk in ((5, 0.06 * self.H, 0.48, 0.72, 0.25), (11, 0.02 * self.H, -0.34, 0.52, 0.42), (16, 0.0, 0.16, 0.18, 0.12)):
            self.key_neutral(f)
            self.key_root(f, loc=(0, 0, z_hop))
            self.key_bone('hips', f, axis_rot(self.up, twist * 0.5))
            self.key_bone('spine', f, axis_rot(self.up, twist))
            self.key_bone('head', f, axis_rot(self.up, -twist * 0.90) @ axis_rot(self.pos_x, 0.08))
            # Startled "Nooo!" arms outward/forward clear of orange stole!
            self.anim_arm('L', f, up_tilt=0.38, fwd_tilt=0.52, out_tilt=0.34, elbow_flex=0.72)
            self.anim_arm('R', f, up_tilt=0.38, fwd_tilt=0.52, out_tilt=0.34, elbow_flex=0.72)
            self.key_face(f, blink=blk, jaw=jaw, look_x=0.65 if f == 5 else -0.45)
        self.key_neutral(22); self.reset_face(22); self.key_root(22)

    def build_15_skretch_screen(self):
        self.key_neutral(1); self.reset_face(1); self.key_root(1); self.key_root(5, loc=(0, 0, 0))
        for f, zL, zR, yaw in (
            (10, 0.95, 0.35, -0.10),
            (17, 0.25, 1.05, 0.12),
            (25, 1.00, 0.30, -0.12),
            (33, 0.20, 0.85, 0.08),
        ):
            self.key_neutral(f)
            self.key_root(f, loc=self.fwd * (0.28 * self.H), yaw=yaw)
            self.key_bone('spine', f, axis_rot(self.pos_x, 0.18))
            self.anim_arm('L', f, up_tilt=zL, fwd_tilt=1.08, out_tilt=0.06, elbow_flex=0.22)
            self.anim_arm('R', f, up_tilt=zR, fwd_tilt=1.08, out_tilt=0.06, elbow_flex=0.22)
            self.key_face(f, jaw=0.38, look_x=yaw * 2.0)

        m_scr = make_mat('ScratchLine', (0.95, 0.98, 1.0), r=0.1, em=(0.92, 0.96, 1.0), em_s=2.4, alpha=0.55)
        sc_objs = []
        for idx, offset in enumerate((-0.11, -0.036, 0.036, 0.11)):
            bpy.ops.mesh.primitive_cone_add(vertices=10, radius1=0.0028 * self.H, radius2=0.0006 * self.H, depth=0.44 * self.H)
            sl = self.track(bpy.context.active_object); sl.data.materials.append(m_scr)
            sl.location = self.fwd * (0.72 * self.H) + self.cam_right * (offset * self.H) + Vector((0, 0, self.z_min + 0.56 * self.H))
            sl.rotation_euler = (0.0, 0.07 * (idx - 1.5), 0.0); sc_objs.append(sl)
        self.key_visibility(sc_objs, [(17, 40)])
        self.key_neutral(43); self.reset_face(43); self.key_root(43)

    def build_16_stomach(self):
        self.key_neutral(1); self.reset_face(1)
        for f, bend, jaw, t_out, belly_v, blk in (
            (8,  0.28, 0.42, 0.0,  -0.18, 0.40),
            (18, 0.36, 0.72, 0.45, -0.22, 0.58),
            (28, 0.20, 0.35, 0.50, -0.10, 0.42),
            (38, -0.06, 0.15, 0.15, 0.0,  0.15),
        ):
            self.key_neutral(f)
            self.key_bone('spine', f, axis_rot(self.pos_x, bend))
            self.key_bone('head', f, axis_rot(self.pos_x, -bend * 0.55))
            # Keep forearms clearly in front of belly without clipping orange stole
            self.anim_arm('L', f, fwd_tilt=0.82, out_tilt=0.14, elbow_flex=0.95)
            self.anim_arm('R', f, fwd_tilt=0.82, out_tilt=0.14, elbow_flex=0.95)
            self.key_face(f, blink=blk, jaw=jaw, tongue_out=t_out, belly=belly_v)
        self.key_neutral(47); self.reset_face(47)

    def build_17_stroke_happy(self):
        self.key_neutral(1); self.reset_face(1)
        for f, sway in ((12, 0.22), (26, -0.22), (40, 0.20), (54, -0.18)):
            self.key_neutral(f)
            self.key_bone('spine', f, axis_rot(self.fwd, sway * 0.42))
            self.key_bone('chest', f, axis_rot(self.pos_x, -0.05))
            self.key_bone('head', f, axis_rot(self.fwd, sway) @ axis_rot(self.pos_x, -0.06))
            self.anim_arm('L', f, up_tilt=0.14, out_tilt=0.22, elbow_flex=0.35)
            self.anim_arm('R', f, up_tilt=0.14, out_tilt=0.22, elbow_flex=0.35)
            self.key_face(f, blink=0.58 if f in (12, 40) else 0.12, jaw=0.14)
        self.key_neutral(69); self.reset_face(69)

    def build_02_cake(self):
        H, z_min, fwd, cam_right, up = self.H, self.z_min, self.fwd, self.cam_right, self.up
        self.key_neutral(1); self.reset_face(1)
        self.key_bone('spine', 1, axis_rot(self.pos_x, 0.12))
        self.key_face(1, jaw=0.25, look_y=-0.55)
        self.key_bone('spine', 16, axis_rot(self.pos_x, 0.16))
        self.key_face(16, jaw=0.38, look_y=-0.55)

        # Puff cheeks deeply to blow out birthday candles
        self.key_neutral(24)
        self.key_bone('spine', 24, axis_rot(self.pos_x, 0.24))
        self.key_bone('head', 24, axis_rot(self.pos_x, 0.10))
        self.key_face(24, puff=1.0, blink=0.68, look_y=-0.55)

        # Shock recoil as frosting plate slams face
        self.key_neutral(32)
        self.key_bone('spine', 32, axis_rot(self.pos_x, -0.22))
        self.key_bone('head', 32, axis_rot(self.pos_x, -0.26))
        self.anim_arm('L', 32, up_tilt=0.26, fwd_tilt=0.48, out_tilt=0.28, elbow_flex=0.85)
        self.anim_arm('R', 32, up_tilt=0.26, fwd_tilt=0.48, out_tilt=0.28, elbow_flex=0.85)
        self.key_face(32, blink=1.0)

        self.key_neutral(48)
        self.anim_arm('L', 48, up_tilt=0.06, out_tilt=0.14, elbow_flex=0.35)
        self.anim_arm('R', 48, up_tilt=0.06, out_tilt=0.14, elbow_flex=0.35)
        self.key_face(48, blink=0.42)

        self.key_neutral(60); self.key_face(60, blink=0.10)
        self.key_neutral(72); self.key_face(72, blink=0.06, look_x=0.35, look_y=-0.25)

        # Expressive upward/sideways tongue lick cleaning mustache frosting!
        for f, yaw, t_o, t_up, t_x in ((79, 0.14, 0.95, 0.72, -0.35), (86, -0.14, 1.0, 0.85, 0.35), (92, 0.08, 0.72, 0.45, 0.0)):
            self.key_neutral(f)
            self.anim_arm('R', f, up_tilt=0.30, fwd_tilt=0.95, out_tilt=0.14, elbow_flex=1.18)
            self.key_bone('head', f, axis_rot(up, yaw))
            self.key_face(f, jaw=0.42, tongue_out=t_o, tongue_up=t_up, tongue_x=t_x, blink=0.18)

        self.key_neutral(98); self.reset_face(98)
        self.key_neutral(110); self.reset_face(110)

        # ---- High-Detail AI-Textured Bakery Cake + Porcelain Plate ----
        m_plate = make_mat('PlatePorc', (0.95, 0.95, 0.97), r=0.12, coat=0.75)
        m_sponge = make_ai_prop_mat('ChocSpongeAI', 'tex_cake_sponge.jpg', roughness=0.68, bump_str=0.36, scale=1.8, sat=1.15, val=0.85)
        m_pink = make_ai_prop_mat('PinkIcingAI', 'tex_cake_frosting.jpg', roughness=0.26, bump_str=0.18, coat=0.28, sub=0.12, scale=1.6, sat=1.55, val=0.86)
        m_cream = make_mat('CreamSwirl', (0.98, 0.90, 0.78), r=0.34, sub=0.12)
        m_candy = make_candy_candle_mat()
        m_flame = make_mat('Flame', (1.0, 0.80, 0.22), r=0.2, em=(1.0, 0.68, 0.12), em_s=16.0)
        m_smoke = make_mat('Smoke', (0.78, 0.80, 0.84), r=0.9, alpha=0.45)
        m_slam_hand = make_mat('SlamHandSkin', (0.50, 0.29, 0.22), r=0.52, sub=0.0, spec=0.22)

        cake_root = self.track(bpy.data.objects.new('CakeFloorRoot', None))
        bpy.context.scene.collection.objects.link(cake_root)
        cake_root.location = fwd * (0.33 * H) + Vector((0, 0, z_min))
        cake_root.scale = (0.80, 0.80, 0.80)

        floor_parts = []
        bpy.ops.mesh.primitive_cylinder_add(vertices=48, radius=0.25 * H, depth=0.015 * H)
        pl = self.track(bpy.context.active_object); pl.data.materials.append(m_plate); pl.parent = cake_root; pl.location = (0, 0, 0.01 * H); floor_parts.append(pl)

        bpy.ops.mesh.primitive_cylinder_add(vertices=48, radius=0.195 * H, depth=0.095 * H)
        sp = self.track(bpy.context.active_object); sp.data.materials.append(m_sponge); sp.parent = cake_root; sp.location = (0, 0, 0.068 * H); floor_parts.append(sp)

        bpy.ops.mesh.primitive_cylinder_add(vertices=48, radius=0.203 * H, depth=0.075 * H)
        ic = self.track(bpy.context.active_object); ic.data.materials.append(m_pink); ic.parent = cake_root; ic.location = (0, 0, 0.148 * H); floor_parts.append(ic)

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

        face_c = Vector((0, 0, z_min + 0.80 * H)) + fwd * (0.145 * H)
        plate_halves = []
        slam_extras = []
        def bisect_half(obj, s_sgn):
            bm_h = bmesh.new(); bm_h.from_mesh(obj.data)
            bmesh.ops.bisect_plane(bm_h, geom=bm_h.verts[:]+bm_h.edges[:]+bm_h.faces[:],
                                   plane_co=(0,0,0), plane_no=(s_sgn, -0.18 * s_sgn, 0), clear_inner=True)
            b_e = [e for e in bm_h.edges if e.is_boundary]
            if b_e: bmesh.ops.contextual_create(bm_h, geom=b_e)
            bmesh.ops.recalc_face_normals(bm_h, faces=bm_h.faces[:])
            bm_h.to_mesh(obj.data); bm_h.free()
            for p in obj.data.polygons: p.use_smooth = True

        for s_name, s_sgn in (('SlamPlateL', -1.0), ('SlamPlateR', 1.0)):
            bpy.ops.mesh.primitive_cylinder_add(vertices=40, radius=0.135 * H, depth=0.012 * H)
            p_obj = self.track(bpy.context.active_object); p_obj.name = s_name; p_obj.data.materials.append(m_plate)
            bisect_half(p_obj, s_sgn)

            # Thick dark chocolate sponge layer + pink strawberry icing rim visible around plate edge
            bpy.ops.mesh.primitive_cylinder_add(vertices=36, radius=0.122 * H, depth=0.044 * H)
            sp_half = self.track(bpy.context.active_object); sp_half.data.materials.append(m_sponge)
            bisect_half(sp_half, s_sgn)
            sp_half.parent = p_obj; sp_half.location = (0, 0, -0.028 * H)
            slam_extras.append(sp_half)

            bpy.ops.mesh.primitive_cylinder_add(vertices=36, radius=0.146 * H, depth=0.016 * H)
            ic_half = self.track(bpy.context.active_object); ic_half.data.materials.append(m_pink)
            bisect_half(ic_half, s_sgn)
            ic_half.parent = p_obj; ic_half.location = (0, 0, -0.010 * H)
            plate_halves.append((p_obj, ic_half, s_sgn))

            plate_splats = [
                (-0.025, 0.055, 0.028, (1.5, 0.9, 0.42), False),
                (-0.068, 0.015, 0.032, (1.2, 1.4, 0.45), True),
                (-0.042, -0.052, 0.024, (1.4, 0.8, 0.40), False),
            ] if s_sgn < 0 else [
                (0.038, 0.032, 0.030, (1.3, 1.1, 0.42), False),
                (0.075, -0.020, 0.026, (1.6, 0.8, 0.40), False),
                (0.022, -0.048, 0.022, (1.1, 1.2, 0.45), True),
            ]
            for bx, by, br, bsc, is_choc in plate_splats:
                bpy.ops.mesh.primitive_ico_sphere_add(subdivisions=2, radius=br * H)
                sm_b = self.track(bpy.context.active_object)
                sm_b.data.materials.append(m_sponge if is_choc else m_pink)
                sm_b.parent = p_obj; sm_b.scale = bsc
                sm_b.location = (bx * H, by * H, 0.008 * H)
                for p in sm_b.data.polygons: p.use_smooth = True
                slam_extras.append(sm_b)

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
            p_obj.location = face_c - cam_right * (s_sgn * 0.002 * H)
            p_obj.rotation_euler = (slant_q.x + 0.04, slant_q.y, slant_q.z)
            p_obj.keyframe_insert('location', frame=32); p_obj.keyframe_insert('rotation_euler', frame=32)
            p_obj.location = face_c + cam_right * (s_sgn * 0.036 * H) - up * (0.06 * H)
            p_obj.rotation_euler = (slant_q.x + 0.25, slant_q.y - s_sgn * 0.34, slant_q.z + s_sgn * 0.26)
            p_obj.keyframe_insert('location', frame=35); p_obj.keyframe_insert('rotation_euler', frame=35)
            p_obj.location = face_c + cam_right * (s_sgn * 0.26 * H) - up * (0.45 * H)
            p_obj.rotation_euler = (slant_q.x + 1.0, slant_q.y + s_sgn * 1.1, slant_q.z + 0.6)
            p_obj.keyframe_insert('location', frame=42); p_obj.keyframe_insert('rotation_euler', frame=42)

        splats = []
        splat_defs = [
            (0.008, 0.072, 0.082, 0.032, (1.55, 0.28, 0.85), (0.05, 0.1, 0.12), False),
            (-0.044, 0.070, 0.084, 0.020, (1.30, 0.24, 1.05), (0.0, 0.0, -0.25), False),
            (-0.056, -0.015, 0.088, 0.022, (1.10, 0.26, 1.40), (0.0, 0.1, 0.20), False),
            (0.002, -0.004, 0.114, 0.018, (1.10, 0.35, 0.90), (0.0, 0.05, 0.0), True),
            (0.042, -0.026, 0.095, 0.019, (1.25, 0.28, 0.75), (-0.1, -0.2, -0.2), True),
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

        # Bring red chilli right UP and INTO open mouth (tracked cleanly to mouth_pos!)
        for f, up_t, fw_t, out_t, el_f, jw, t_out, lx, ly, h_pitch in (
            (1,  0.40, 0.80,  0.04, 1.05, 0.10, 0.0,   0.32, -0.22,  0.08),
            (10, 0.60, 0.90, -0.06, 1.18, 0.42, 0.15,  0.20, -0.14,  0.04),
            (18, 0.78, 0.94, -0.14, 1.24, 0.78, 0.25,  0.08, -0.06, -0.02),
            (24, 0.92, 0.94, -0.18, 1.28, 0.95, 0.35,  0.0,   0.0,  -0.06),
            (29, 0.86, 0.90, -0.12, 1.20, 0.18, 0.0,   0.0,   0.0,   0.10),
        ):
            self.key_neutral(f)
            self.key_bone('spine', f, axis_rot(self.pos_x, 0.06 * min(1.0, f / 24.0)))
            self.key_bone('head', f, axis_rot(self.pos_x, h_pitch) @ axis_rot(self.up, -0.14 if f < 16 else 0.0))
            self.anim_arm('R', f, up_tilt=up_t, fwd_tilt=fw_t, out_tilt=out_t, elbow_flex=el_f)
            self.anim_arm('L', f, up_tilt=0.08, out_tilt=0.16, elbow_flex=0.35)
            self.key_face(f, jaw=jw, tongue_out=t_out, look_x=lx, look_y=ly, blink=0.45 if f == 29 else 0.0)

        # Quick chomp swallow + blush heats up!
        self.key_chili_blush(30, 0.20); self.key_chili_blush(38, 0.95); self.key_chili_blush(110, 0.95); self.key_chili_blush(120, 0.0)
        self.key_neutral(34)
        self.key_root(34, loc=(0, 0, 0))
        self.anim_arm('L', 34, up_tilt=0.55, out_tilt=0.48, elbow_flex=0.65)
        self.anim_arm('R', 34, up_tilt=0.55, out_tilt=0.48, elbow_flex=0.65)
        self.key_bone('head', 34, axis_rot(self.pos_x, -0.22))
        self.key_face(34, jaw=0.92, tongue_out=0.85, tongue_up=0.2, blink=0.45)

        # Panicked bouncy run right -> off-screen -> dash back left-to-right -> run back center!
        walk_right = [
            (40, 0.14, -1.10, 0.8),
            (46, 0.36, -1.32, 2.5),
            (52, 0.68, -1.42, 4.2),
            (58, 1.25, -1.45, 6.0),
            (63, 1.65, -1.45, 7.6),
        ]
        for f, x_r, yw, ph in walk_right:
            self.key_neutral(f)
            self.key_walk_cycle(f, loc=tuple(cam_right * (x_r * H)), yaw=yw, lean=0.22, phase=ph, stride=0.68, knee_lift=0.82, arm_swing=0.68, bob=0.048)
            self.key_face(f, jaw=0.90, tongue_out=1.0, blink=0.35 if (f % 10 == 0) else 0.0, look_x=0.3)

        # Turn around and frantic dash across stage right -> center -> left
        walk_across = [
            (68,  1.20, 1.40, 1.0),
            (74,  0.46, 1.42, 2.8),
            (80,  0.04, 1.40, 4.6),
            (86, -0.44, 1.42, 6.4),
            (92, -1.15, 1.42, 8.0),
        ]
        for f, x_r, yw, ph in walk_across:
            self.key_neutral(f)
            self.key_walk_cycle(f, loc=tuple(cam_right * (x_r * H)), yaw=yw, lean=0.24, phase=ph, stride=0.72, knee_lift=0.86, arm_swing=0.74, bob=0.052)
            self.key_face(f, jaw=0.95, tongue_out=1.0, blink=0.25 if (f % 12 == 0) else 0.0)

        # Walk panting back into center frame & fan burning tongue!
        for f, x_r, yw, ph in ((97, -0.82, -1.25, 1.2), (102, -0.28, -0.65, 2.8)):
            self.key_neutral(f)
            self.key_walk_cycle(f, loc=tuple(cam_right * (x_r * H)), yaw=yw, lean=0.18, phase=ph, stride=0.58, knee_lift=0.68, arm_swing=0.55, bob=0.036)
            self.key_face(f, jaw=0.85, tongue_out=0.95, blink=0.20)

        for f, fan, yaw_h in ((107, 0.85, 0.14), (112, 0.42, -0.14), (117, 0.88, 0.10)):
            self.key_neutral(f); self.key_root(f, loc=(0, 0, 0))
            self.key_bone('head', f, axis_rot(self.up, yaw_h))
            self.anim_arm('R', f, up_tilt=0.54, fwd_tilt=0.88, out_tilt=0.12, elbow_flex=fan + 0.35)
            self.anim_arm('L', f, up_tilt=0.20, out_tilt=0.22, elbow_flex=0.45)
            self.key_face(f, jaw=0.85, tongue_out=1.0, tongue_x=0.35 if f == 112 else -0.35, blink=0.28 if f == 112 else 0.0)
        self.key_neutral(125); self.reset_face(125); self.key_root(125)

        # ---- Sculpted 3D Curved 5-Ribbed Red Chilli + 6-Sepal Calyx & Curved Stem ----
        m_pep = make_ai_prop_mat('RedChilliAI', 'tex_chilli_skin.jpg', roughness=0.28, bump_str=0.24, coat=0.20, scale=1.8, use_uv=True, sat=1.25, val=0.82, spec=0.32)
        m_stem = make_mat('GreenStem', (0.12, 0.48, 0.07), r=0.42, sub=0.08)

        chilli_root = self.track(bpy.data.objects.new('ChilliRoot', None))
        bpy.context.scene.collection.objects.link(chilli_root)

        bm = bmesh.new()
        uv_layer = bm.loops.layers.uv.new('UVMap')
        n_rings, n_segs = 32, 28
        ch_len = 0.175 * H
        rings = []
        for ir in range(n_rings):
            t = ir / (n_rings - 1)
            cx_c = -0.042 * H * (t ** 1.85)
            cy_c = 0.012 * H * math.sin(t * math.pi)
            cz_c = (t - 0.12) * ch_len
            if t < 0.09:
                rad = (0.017 + 0.011 * (t / 0.09)) * H
            else:
                rad = 0.028 * H * ((1.0 - ((t - 0.09) / 0.91) ** 1.25)) + 0.0022 * H
            ring_v = []
            for iseg in range(n_segs):
                th = (iseg / n_segs) * 2.0 * math.pi
                flute = 1.0 - 0.095 * (0.5 + 0.5 * math.cos(5.0 * th)) * math.sin(t * math.pi)
                r_local = rad * flute
                vx = cx_c + r_local * math.cos(th)
                vy = cy_c + r_local * math.sin(th)
                ring_v.append((bm.verts.new((vx, vy, cz_c)), iseg / n_segs, t))
            rings.append(ring_v)

        for ir in range(n_rings - 1):
            for iseg in range(n_segs):
                ns = (iseg + 1) % n_segs
                v00, u00, w00 = rings[ir][iseg]
                v01, u01, w01 = rings[ir][ns]
                v11, u11, w11 = rings[ir + 1][ns]
                v10, u10, w10 = rings[ir + 1][iseg]
                if ns == 0:
                    u01 = 1.0; u11 = 1.0
                f_b = bm.faces.new((v00, v01, v11, v10))
                f_b.loops[0][uv_layer].uv = (u00, w00)
                f_b.loops[1][uv_layer].uv = (u01, w01)
                f_b.loops[2][uv_layer].uv = (u11, w11)
                f_b.loops[3][uv_layer].uv = (u10, w10)

        top_ctr = bm.verts.new((0.0, 0.0, -0.12 * ch_len + 0.008 * H))
        bot_ctr = bm.verts.new((-0.042 * H, 0.0, 0.88 * ch_len + 0.004 * H))
        for iseg in range(n_segs):
            ns = (iseg + 1) % n_segs
            f1 = bm.faces.new((top_ctr, rings[0][iseg][0], rings[0][ns][0]))
            for lp in f1.loops: lp[uv_layer].uv = (0.5, 0.0)
            f2 = bm.faces.new((bot_ctr, rings[-1][ns][0], rings[-1][iseg][0]))
            for lp in f2.loops: lp[uv_layer].uv = (0.5, 1.0)
        pep_obj = self.make_bmesh_obj('RedChilliMesh', bm, m_pep, smooth=True, parent=chilli_root)

        bm_s = bmesh.new()
        st_rings = 14
        st_pts = []
        for ir in range(st_rings):
            t = ir / (st_rings - 1)
            r_s = (0.017 - 0.011 * t) * H
            sx = 0.010 * H * (t ** 1.5)
            sz = (-0.115 * ch_len) - t * (0.042 * H)
            rv = []
            for iseg in range(12):
                th = (iseg / 12.0) * 2.0 * math.pi
                fl = 1.0 + (0.30 * (1.0 - t) if t < 0.25 else 0.0) * abs(math.cos(3.0 * th))
                rv.append(bm_s.verts.new((sx + r_s * fl * math.cos(th), r_s * fl * math.sin(th), sz)))
            st_pts.append(rv)
        for ir in range(st_rings - 1):
            for iseg in range(12):
                ns = (iseg + 1) % 12
                bm_s.faces.new((st_pts[ir][iseg], st_pts[ir + 1][iseg], st_pts[ir + 1][ns], st_pts[ir][ns]))
        bmesh.ops.contextual_create(bm_s, geom=st_pts[-1])
        stem_obj = self.make_bmesh_obj('ChilliCalyxStem', bm_s, m_stem, smooth=True, parent=chilli_root)

        # Interpolate chilli directly from palm (f=1) RIGHT INTO open mouth (f=24..28), shrinking as swallowed!
        for f, m_mix, sc, rot_e in (
            (1,  0.00, 1.00, (0.28, -0.25, 0.10)),
            (10, 0.28, 1.00, (0.35, -0.45, 0.10)),
            (18, 0.65, 0.96, (0.42, -0.78, 0.06)),
            (24, 0.96, 0.78, (0.50, -1.05, 0.0)),
            (27, 1.08, 0.42, (0.55, -1.15, 0.0)),
            (29, 1.15, 0.14, (0.55, -1.15, 0.0)),
        ):
            hp = self.hand_pos('R', f, fwd_off=0.068, up_off=0.022, side_off=0.022)
            mp = self.mouth_pos(f, fwd_off=0.025 if m_mix < 0.9 else -0.020, up_off=-0.015)
            chilli_root.location = hp.lerp(mp, min(1.0, m_mix))
            if m_mix > 1.0:
                chilli_root.location = mp - self.fwd * (0.04 * H * (m_mix - 1.0) / 0.15)
            chilli_root.rotation_euler = rot_e
            chilli_root.scale = (sc, sc, sc)
            chilli_root.keyframe_insert('location', frame=f)
            chilli_root.keyframe_insert('rotation_euler', frame=f)
            chilli_root.keyframe_insert('scale', frame=f)
        self.key_visibility([pep_obj, stem_obj], [(1, 29)])

    def build_05_french_sandwich(self):
        H, z_min, fwd = self.H, self.z_min, self.fwd
        self.key_neutral(1); self.reset_face(1)
        for f, up_t, fw_t, jw, ly in (
            (1,  0.22, 0.72, 0.25, -0.35),
            (8,  0.42, 0.85, 0.65, -0.18),
            (12, 0.58, 0.90, 0.88, -0.05),
        ):
            self.key_neutral(f)
            self.key_bone('spine', f, axis_rot(self.pos_x, 0.08))
            self.anim_arm('L', f, up_tilt=up_t, fwd_tilt=fw_t, out_tilt=-0.02, elbow_flex=1.02)
            self.anim_arm('R', f, up_tilt=up_t, fwd_tilt=fw_t, out_tilt=-0.02, elbow_flex=1.02)
            self.key_face(f, jaw=jw, look_y=ly)

        # Wide chomp bite frame!
        self.key_neutral(17)
        self.key_bone('spine', 17, axis_rot(self.pos_x, -0.22))
        self.key_bone('head', 17, axis_rot(self.pos_x, -0.38))
        self.anim_arm('L', 17, up_tilt=0.72, fwd_tilt=0.86, out_tilt=-0.04, elbow_flex=1.08)
        self.anim_arm('R', 17, up_tilt=0.72, fwd_tilt=0.86, out_tilt=-0.04, elbow_flex=1.08)
        self.key_face(17, jaw=1.0)

        # Bite clamp + happy chew + tummy pat
        self.key_neutral(22)
        self.key_bone('head', 22, axis_rot(self.pos_x, 0.12))
        self.anim_arm('L', 22, up_tilt=0.45, fwd_tilt=0.78, elbow_flex=0.95)
        self.anim_arm('R', 22, up_tilt=0.45, fwd_tilt=0.78, elbow_flex=0.95)
        self.key_face(22, jaw=0.10, puff=0.45, blink=0.32)

        for f, jaw, pu, blk in ((32, 0.0, 0.55, 0.0), (40, 0.24, 0.25, 0.28), (48, 0.0, 0.45, 0.0), (56, 0.16, 0.15, 0.0)):
            self.key_neutral(f)
            self.key_bone('head', f, axis_rot(self.pos_x, 0.08 * math.sin(f)) @ axis_rot(self.fwd, 0.08 * math.cos(f)))
            self.anim_arm('R', f, fwd_tilt=0.76, out_tilt=0.04, elbow_flex=0.92)
            self.key_face(f, jaw=jaw, puff=pu, blink=blk)
        self.key_neutral(69); self.reset_face(69)

        # ---- Gourmet AI-Textured Layered Sesame Burger ----
        m_bun = make_ai_prop_mat('BurgerBunAI', 'tex_burger_bun.jpg', roughness=0.46, bump_str=0.28, scale=1.5)
        m_pat = make_ai_prop_mat('BurgerPattyAI', 'tex_burger_patty.jpg', roughness=0.52, bump_str=0.38, scale=1.6)
        m_chz = make_ai_prop_mat('BurgerCheeseAI', 'tex_cheese.jpg', roughness=0.28, bump_str=0.06, sub=0.10, scale=1.5, sat=1.18)
        m_let = make_ai_prop_mat('BurgerLettuceAI', 'tex_lettuce.jpg', roughness=0.36, bump_str=0.22, sub=0.14, scale=1.6, sat=1.22)
        m_tom = make_ai_prop_mat('BurgerTomatoAI', 'tex_tomato_slice.jpg', roughness=0.18, bump_str=0.10, coat=0.45, scale=1.0, use_uv=True, sat=1.18)

        burg_root = self.track(bpy.data.objects.new('BurgerRoot', None))
        bpy.context.scene.collection.objects.link(burg_root)
        R_b = 0.068 * H

        def build_burger_variant(prefix, is_bitten):
            objs = []
            # 1. Domed Top Bun
            bm_top = bmesh.new()
            bmesh.ops.create_uvsphere(bm_top, u_segments=32, v_segments=16, radius=R_b)
            for v in bm_top.verts:
                v.co.z = max(0.0, v.co.z) * 0.56
            top_b = self.make_bmesh_obj(f'{prefix}TopBun', bm_top, m_bun, parent=burg_root)
            top_b.location = (0, 0, 0.020 * H); objs.append(top_b)

            # 2. Crisp Wavy Lettuce Skirt (sculpted sine-ruffled organic disc)
            bm_lt = bmesh.new()
            n_ang = 44
            c_v = bm_lt.verts.new((0, 0, 0))
            in_r = [bm_lt.verts.new((R_b * 0.55 * math.cos(2 * math.pi * i / n_ang), R_b * 0.55 * math.sin(2 * math.pi * i / n_ang), 0.002 * H)) for i in range(n_ang)]
            out_r = []
            for i in range(n_ang):
                th = 2 * math.pi * i / n_ang
                rr = R_b * (1.08 + 0.12 * math.sin(6 * th))
                zz = 0.008 * H * math.sin(9 * th)
                out_r.append(bm_lt.verts.new((rr * math.cos(th), rr * math.sin(th), zz)))
            for i in range(n_ang):
                ni = (i + 1) % n_ang
                bm_lt.faces.new((c_v, in_r[i], in_r[ni]))
                bm_lt.faces.new((in_r[i], out_r[i], out_r[ni], in_r[ni]))
            bmesh.ops.solidify(bm_lt, geom=bm_lt.faces[:], thickness=0.003 * H)
            lt_b = self.make_bmesh_obj(f'{prefix}Lettuce', bm_lt, m_let, parent=burg_root)
            lt_b.location = (0, 0, 0.015 * H); objs.append(lt_b)

            # 3. Two Glossy Sliced Tomatoes with top-down centered UVs
            for ti, (tx, ty) in enumerate(((-0.022 * H, -0.024 * H), (0.024 * H, 0.020 * H))):
                bm_tm = bmesh.new()
                uv_t = bm_tm.loops.layers.uv.new('UVMap')
                r_tm = R_b * 0.72
                top_ring = [bm_tm.verts.new((r_tm * math.cos(2 * math.pi * k / 28), r_tm * math.sin(2 * math.pi * k / 28), 0.005 * H)) for k in range(28)]
                bot_ring = [bm_tm.verts.new((r_tm * math.cos(2 * math.pi * k / 28), r_tm * math.sin(2 * math.pi * k / 28), -0.005 * H)) for k in range(28)]
                f_top = bm_tm.faces.new(top_ring)
                f_bot = bm_tm.faces.new(list(reversed(bot_ring)))
                for lp in f_top.loops:
                    lp[uv_t].uv = (0.5 + lp.vert.co.x / (2.05 * r_tm), 0.5 + lp.vert.co.y / (2.05 * r_tm))
                for lp in f_bot.loops:
                    lp[uv_t].uv = (0.5 + lp.vert.co.x / (2.05 * r_tm), 0.5 + lp.vert.co.y / (2.05 * r_tm))
                for k in range(28):
                    nk = (k + 1) % 28
                    fs = bm_tm.faces.new((bot_ring[k], bot_ring[nk], top_ring[nk], top_ring[k]))
                    for lp in fs.loops: lp[uv_t].uv = (0.04, 0.5)
                tm_o = self.make_bmesh_obj(f'{prefix}Tomato{ti}', bm_tm, m_tom, parent=burg_root)
                tm_o.location = (tx, ty, 0.011 * H); objs.append(tm_o)

            # 4. Melted Cheddar Cheese Slice neatly fitted to patty size
            bm_cz = bmesh.new()
            g_ret = bmesh.ops.create_grid(bm_cz, x_segments=8, y_segments=8, size=R_b * 0.90)
            for v in g_ret['verts']:
                dist = max(abs(v.co.x), abs(v.co.y)) / (R_b * 0.90)
                if dist > 0.72:
                    v.co.z -= (dist - 0.72) * 0.036 * H
            bmesh.ops.solidify(bm_cz, geom=bm_cz.faces[:], thickness=0.005 * H)
            cz_o = self.make_bmesh_obj(f'{prefix}Cheese', bm_cz, m_chz, parent=burg_root)
            cz_o.location = (0, 0, 0.004 * H); cz_o.rotation_euler = (0, 0, math.radians(38)); objs.append(cz_o)

            # 5. Thick Char-Grilled Beef Patty
            bm_pt = bmesh.new()
            bmesh.ops.create_icosphere(bm_pt, subdivisions=3, radius=R_b * 0.98)
            for v in bm_pt.verts:
                v.co.z *= 0.22
                v.co.x += 0.002 * H * math.sin(v.co.y * 90)
            pt_o = self.make_bmesh_obj(f'{prefix}Patty', bm_pt, m_pat, parent=burg_root)
            pt_o.location = (0, 0, -0.010 * H); objs.append(pt_o)

            # 6. Toasted Base Bun
            bm_bot = bmesh.new()
            bmesh.ops.create_uvsphere(bm_bot, u_segments=28, v_segments=12, radius=R_b * 0.94)
            for v in bm_bot.verts:
                v.co.z = min(0.0, v.co.z) * 0.28 + 0.004 * H * (1.0 if v.co.z > 0 else 0.0)
            bot_o = self.make_bmesh_obj(f'{prefix}BotBun', bm_bot, m_bun, parent=burg_root)
            bot_o.location = (0, 0, -0.022 * H); objs.append(bot_o)

            if is_bitten:
                for ob in objs:
                    bm_c = bmesh.new(); bm_c.from_mesh(ob.data)
                    bmesh.ops.bisect_plane(bm_c, geom=bm_c.verts[:]+bm_c.edges[:]+bm_c.faces[:],
                                           plane_co=(0, 0.018 * H - ob.location.y, 0), plane_no=(0, -1, 0), clear_inner=True)
                    bm_c.to_mesh(ob.data); bm_c.free()
            return objs

        whole_parts = build_burger_variant('BurgWhole_', False)
        bitten_parts = build_burger_variant('BurgBite_', True)
        self.key_visibility(whole_parts, [(1, 16)])
        self.key_visibility(bitten_parts, [(17, 25)])

        for f, m_mix, sc, rot_b in (
            (1,  0.00, 1.00, (0.30, 0.0, 0.0)),
            (8,  0.30, 1.00, (0.40, 0.0, 0.0)),
            (12, 0.62, 0.98, (0.46, 0.0, 0.0)),
            (17, 1.00, 0.90, (0.28, 0.0, 0.0)),
            (21, 0.85, 0.65, (0.36, 0.0, 0.0)),
            (24, 0.45, 0.25, (0.42, 0.0, 0.0)),
        ):
            p_l = self.hand_pos('L', f); p_r = self.hand_pos('R', f)
            hp = 0.5 * (p_l + p_r) + fwd * (0.072 * H) + Vector((0, 0, 0.012 * H))
            mp = self.mouth_pos(f, fwd_off=0.015 if m_mix < 0.9 else -0.012, up_off=-0.018)
            burg_root.location = hp.lerp(mp, m_mix)
            burg_root.rotation_euler = rot_b
            burg_root.scale = (sc, sc, sc)
            burg_root.keyframe_insert('location', frame=f)
            burg_root.keyframe_insert('rotation_euler', frame=f)
            burg_root.keyframe_insert('scale', frame=f)

    def build_07_ice_cream(self):
        H, z_min, fwd, cam_right = self.H, self.z_min, self.fwd, self.cam_right
        self.key_neutral(1); self.reset_face(1); self.key_root(1)
        # Expressive upward licking strokes where tongue sweeps RIGHT across the gelato scoop!
        for f, jaw, t_out, t_up, t_x, up_t, fw_t, out_t, lx, ly, blk, h_pitch, h_yaw in (
            (1,  0.22, 0.10, 0.0,  0.0,   0.46, 0.88, -0.08,  0.24, -0.22, 0.0,  0.10, -0.08),
            (10, 0.42, 0.55, 0.20, 0.10,  0.64, 0.95, -0.14,  0.12, -0.10, 0.0,  0.06, -0.05),
            (18, 0.48, 0.78, 0.55, 0.0,   0.74, 0.96, -0.16,  0.04, -0.06, 0.18, 0.04, -0.04),
            (26, 0.38, 0.50, 0.15, 0.15,  0.60, 0.93, -0.12,  0.12, -0.10, 0.0,  0.08, -0.05),
            (34, 0.50, 0.82, 0.60, -0.10, 0.76, 0.96, -0.16,  0.02, -0.05, 0.22, 0.04, -0.02),
            (44, 0.40, 0.52, 0.20, 0.12,  0.62, 0.94, -0.14,  0.10, -0.08, 0.0,  0.08, -0.05),
            (52, 0.46, 0.76, 0.52, 0.0,   0.72, 0.96, -0.16,  0.04, -0.06, 0.18, 0.04, -0.04),
            (60, 0.26, 0.18, 0.0,  0.0,   0.50, 0.88, -0.10,  0.20, -0.18, 0.0,  0.10, -0.08),
        ):
            self.key_neutral(f)
            self.anim_arm('R', f, up_tilt=up_t, fwd_tilt=fw_t, out_tilt=out_t, elbow_flex=1.22)
            self.key_bone('head', f, axis_rot(self.pos_x, h_pitch) @ axis_rot(self.up, h_yaw))
            self.key_face(f, jaw=jaw, tongue_out=t_out, tongue_up=t_up, tongue_x=t_x, look_x=lx, look_y=ly, blink=blk)

        # BRAIN FREEZE shiver + quick step + rocket jump!
        self.key_neutral(65); self.key_root(65, loc=(0, 0, 0))
        self.key_bone('spine', 65, axis_rot(self.pos_x, 0.14)); self.key_face(65, blink=0.45, puff=0.45)
        for f, sx in ((68, 0.03), (70, -0.03)):
            self.key_neutral(f)
            self.key_walk_cycle(f, loc=tuple(cam_right * (sx * H)), yaw=0.0, lean=0.10, phase=f * 1.4, stride=0.25, knee_lift=0.35, arm_swing=0.20, bob=0.02)
            self.key_face(f, jaw=0.65, puff=0.45, blink=0.55)
        self.key_neutral(73); self.key_face(73, jaw=0.92, puff=0.50, look_x=0.35, look_y=0.45)
        self.anim_arm('L', 73, up_tilt=1.25, out_tilt=0.55); self.anim_arm('R', 73, up_tilt=1.25, out_tilt=0.55)
        self.key_root(73, loc=(0, 0, 0.22 * H))
        self.key_root(84, loc=(0, 0, 1.68 * H), yaw=0.15)
        self.key_root(96, loc=(0, 0, 0.08 * H)); self.key_bone('spine', 96, axis_rot(self.pos_x, 0.25))
        self.key_neutral(102); self.key_root(102); self.key_face(102, blink=0.22, look_x=-0.3)
        self.key_neutral(112); self.reset_face(112); self.key_root(112)

        # ---- Sculpted Crisp Waffle Cone + Marbled Gelato Scoops + Glossy Cherry ----
        m_waffle = make_ai_prop_mat('WaffleConeAI', 'tex_waffle_cone.jpg', roughness=0.48, bump_str=0.35, scale=1.8, use_uv=True, sat=1.18, val=0.94)
        m_gelato = make_ai_prop_mat('GelatoScoopAI', 'tex_icecream_gelato.jpg', roughness=0.32, bump_str=0.22, sub=0.06, scale=1.2, sat=1.38, val=1.08)
        m_cherry = make_mat('MaraschinoCherry', (0.85, 0.04, 0.10), r=0.10, coat=0.85)
        m_ch_stem = make_mat('CherryStem', (0.14, 0.42, 0.08), r=0.45)

        ice_root = self.track(bpy.data.objects.new('IceCreamRoot', None))
        bpy.context.scene.collection.objects.link(ice_root)
        parts = []

        bm_w = bmesh.new(); uv_w = bm_w.loops.layers.uv.new('UVMap')
        nr, ns = 12, 28
        w_rings = []
        for ir in range(nr):
            t = ir / (nr - 1)
            rr = (0.004 + t * 0.040) * H
            zz = (-0.08 + t * 0.13) * H
            rv = [(bm_w.verts.new((rr * math.cos(2 * math.pi * k / ns), rr * math.sin(2 * math.pi * k / ns), zz)), k / ns, t) for k in range(ns)]
            w_rings.append(rv)
        for ir in range(nr - 1):
            for k in range(ns):
                nk = (k + 1) % ns
                v00, u00, w00 = w_rings[ir][k]; v01, u01, w01 = w_rings[ir][nk]
                v11, u11, w11 = w_rings[ir + 1][nk]; v10, u10, w10 = w_rings[ir + 1][k]
                if nk == 0: u01 = 1.0; u11 = 1.0
                f_b = bm_w.faces.new((v00, v01, v11, v10))
                f_b.loops[0][uv_w].uv = (u00 * 2.0, w00 * 2.0); f_b.loops[1][uv_w].uv = (u01 * 2.0, w01 * 2.0)
                f_b.loops[2][uv_w].uv = (u11 * 2.0, w11 * 2.0); f_b.loops[3][uv_w].uv = (u10 * 2.0, w10 * 2.0)
        bmesh.ops.contextual_create(bm_w, geom=[x[0] for x in w_rings[0]])
        cone_o = self.make_bmesh_obj('WaffleCone', bm_w, m_waffle, parent=ice_root); parts.append(cone_o)

        bm_s1 = bmesh.new()
        bmesh.ops.create_uvsphere(bm_s1, u_segments=28, v_segments=16, radius=0.045 * H)
        for v in bm_s1.verts:
            if v.co.z < 0.0:
                th = math.atan2(v.co.y, v.co.x)
                r_fac = 1.0 + 0.14 * math.sin(8 * th)
                v.co.x *= r_fac; v.co.y *= r_fac; v.co.z *= 0.65
        sc1 = self.make_bmesh_obj('GelatoScoop1', bm_s1, m_gelato, parent=ice_root)
        sc1.location = (0, 0, 0.064 * H); parts.append(sc1)

        bpy.ops.mesh.primitive_uv_sphere_add(segments=26, ring_count=16, radius=0.036 * H)
        sc2 = self.track(bpy.context.active_object); sc2.data.materials.append(m_gelato)
        sc2.parent = ice_root; sc2.location = (0, 0, 0.106 * H)
        for p in sc2.data.polygons: p.use_smooth = True; parts.append(sc2)

        bpy.ops.mesh.primitive_uv_sphere_add(segments=18, ring_count=12, radius=0.014 * H)
        ch = self.track(bpy.context.active_object); ch.data.materials.append(m_cherry)
        ch.parent = ice_root; ch.location = (0.004 * H, 0, 0.144 * H)
        for p in ch.data.polygons: p.use_smooth = True; parts.append(ch)

        bpy.ops.mesh.primitive_cylinder_add(vertices=8, radius=0.0022 * H, depth=0.022 * H)
        cs_o = self.track(bpy.context.active_object); cs_o.data.materials.append(m_ch_stem)
        cs_o.parent = ch; cs_o.location = (0.003 * H, 0, 0.016 * H); cs_o.rotation_euler = (0.15, 0.35, 0.0)
        parts.append(cs_o)

        self.key_visibility(parts, [(1, 64)])
        # Align scoop RIGHT in front of tongue tip during licks (18, 34, 52)!
        for f, m_mix, tilt in (
            (1,  0.15, (0.18, -0.14, 0.0)),
            (10, 0.60, (0.22, -0.18, 0.0)),
            (18, 0.95, (0.24, -0.22, 0.0)),
            (26, 0.65, (0.20, -0.16, 0.0)),
            (34, 0.98, (0.25, -0.22, 0.0)),
            (44, 0.65, (0.20, -0.16, 0.0)),
            (52, 0.95, (0.24, -0.22, 0.0)),
            (60, 0.25, (0.18, -0.14, 0.0)),
        ):
            hp = self.hand_pos('R', f, fwd_off=0.070, up_off=0.020, side_off=-0.012)
            # Offset scoop center DOWN by ~0.075*H so the top gelato ball sits directly on the tongue tip!
            mp = self.mouth_pos(f, fwd_off=0.068, up_off=-0.076, side_off=-0.010)
            ice_root.location = hp.lerp(mp, m_mix)
            ice_root.rotation_euler = tilt
            ice_root.keyframe_insert('location', frame=f); ice_root.keyframe_insert('rotation_euler', frame=f)

    def build_09_milk(self):
        H, z_min, fwd, cam_right = self.H, self.z_min, self.fwd, self.cam_right
        self.key_neutral(1); self.reset_face(1); self.key_root(1)
        for f, jw in ((1, 0.0), (14, -0.28), (28, -0.24), (33, 0.0)):
            self.key_neutral(f)
            self.anim_arm('R', f, up_tilt=0.42, fwd_tilt=0.86, elbow_flex=1.05)
            self.anim_arm('L', f, up_tilt=0.08, out_tilt=0.12, elbow_flex=0.35)
            self.key_face(f, puff=jw, look_x=0.28, look_y=-0.22, blink=0.50 if f == 14 else 0.0)
        self.key_root(34, loc=(0, 0, 0))
        self.key_neutral(46)
        self.key_root(46, loc=(0, 0, 0.48 * H), yaw=0.12)
        self.key_face(46, belly=0.72, blink=0.35, look_y=0.55)
        self.anim_arm('L', 46, up_tilt=0.85, out_tilt=0.48); self.anim_arm('R', 46, up_tilt=0.85, out_tilt=0.48)

        self.key_neutral(60); self.key_root(60, loc=(0, 0, 1.58 * H), yaw=-0.12); self.key_face(60, belly=0.82, puff=0.3)
        self.key_neutral(70); self.key_root(70, loc=(0, 0, 0.0)); self.key_face(70, blink=1.0)
        self.key_bone('spine', 70, axis_rot(self.pos_x, 0.34))
        self.key_neutral(88); self.key_root(88); self.key_face(88, blink=0.25)
        self.key_neutral(106); self.reset_face(106); self.key_root(106)

        m_steel = make_mat('JugSteelClean', (0.76, 0.79, 0.83), r=0.22, met=0.92, coat=0.15, spec=0.65)
        m_milk = make_ai_prop_mat('MilkFoamAI', 'tex_milk_foam.jpg', roughness=0.24, bump_str=0.08, sub=0.08, scale=1.4, val=1.08)
        m_straw = make_candy_candle_mat()
        m_bal = make_mat('BalloonPink', (0.95, 0.14, 0.48), r=0.14, coat=0.70, sub=0.12)

        jug_pos = self.hand_pos('R', 14, fwd_off=0.072, up_off=-0.015, side_off=0.012)
        # Double-walled stainless tumbler with crisp rolled lip and clean barrel normals
        prof = [
            (0.0, -0.082), (0.044, -0.082), (0.045, -0.078), (0.056, 0.068),
            (0.061, 0.076), (0.061, 0.082), (0.057, 0.084), (0.054, 0.080),
            (0.052, 0.055),
        ]
        bm_j = bmesh.new()
        ns_j = 36
        jr = []
        for rr_f, zz_f in prof:
            rr, zz = rr_f * H, zz_f * H
            if rr < 1e-6:
                v0 = bm_j.verts.new((0.0, 0.0, zz))
                jr.append([v0])
            else:
                jr.append([bm_j.verts.new((rr * math.cos(2 * math.pi * k / ns_j), rr * math.sin(2 * math.pi * k / ns_j), zz)) for k in range(ns_j)])
        for k in range(ns_j):
            bm_j.faces.new((jr[0][0], jr[1][(k + 1) % ns_j], jr[1][k]))
        for ir in range(1, len(jr) - 1):
            for k in range(ns_j):
                nk = (k + 1) % ns_j
                bm_j.faces.new((jr[ir][k], jr[ir][nk], jr[ir + 1][nk], jr[ir + 1][k]))
        jug = self.make_bmesh_obj('SteelMilkTumbler', bm_j, m_steel, smooth=False)
        for p in jug.data.polygons:
            p.use_smooth = abs(p.normal.z) < 0.80
        jug.location = jug_pos

        bpy.ops.mesh.primitive_cylinder_add(vertices=36, radius=0.053 * H, depth=0.008 * H)
        mlk = self.track(bpy.context.active_object); mlk.data.materials.append(m_milk)
        mlk.parent = jug; mlk.location = (0, 0, 0.066 * H)
        for p in mlk.data.polygons: p.use_smooth = False

        # Spiral Candy Straw directly from tumbler top straight into exact outer lips
        curve_d = bpy.data.curves.new('CrazyStraw', type='CURVE'); curve_d.dimensions = '3D'; curve_d.bevel_depth = 0.0058 * H
        spl = curve_d.splines.new('NURBS'); pts = []
        mouth_p = self.mouth_pos(14, fwd_off=-0.012, up_off=-0.006)
        cup_p = jug_pos + Vector((0, 0, 0.072 * H))
        for s_i in range(28):
            u = s_i / 27.0
            lp = cup_p.lerp(mouth_p, u)
            spiral = self.cam_right * (0.018 * H * math.cos(u * 4.5 * math.pi) * math.sin(u * math.pi)) + Vector((0, 0, 0.014 * H * math.sin(u * 4.5 * math.pi) * math.sin(u * math.pi)))
            pts.append((lp.x + spiral.x, lp.y + spiral.y, lp.z + spiral.z, 1.0))
        spl.points.add(len(pts) - 1)
        for pi_idx, pv in enumerate(pts): spl.points[pi_idx].co = pv
        straw_obj = self.track(bpy.data.objects.new('CrazyStrawObj', curve_d))
        bpy.context.scene.collection.objects.link(straw_obj)
        straw_obj.data.materials.append(m_straw)
        self.key_visibility([jug, mlk, straw_obj], [(1, 34)])

        bpy.ops.mesh.primitive_uv_sphere_add(segments=36, ring_count=20, radius=0.18 * H)
        bal = self.track(bpy.context.active_object); bal.data.materials.append(m_bal)
        for p in bal.data.polygons: p.use_smooth = True
        bal.location = Vector((0, 0, z_min + 1.06 * H)) + fwd * (0.115 * H) - cam_right * (0.05 * H)
        bal.scale = (0.25, 0.25, 0.25); bal.keyframe_insert('location', frame=35); bal.keyframe_insert('scale', frame=35)
        bal.scale = (1.0, 1.0, 1.0); bal.keyframe_insert('scale', frame=44)
        bal.location = Vector((0, 0, z_min + 2.4 * H)) + fwd * (0.115 * H)
        bal.keyframe_insert('location', frame=60)
        self.key_visibility([bal], [(35, 62)])

    def build_22_watermelon(self):
        H, z_min, fwd = self.H, self.z_min, self.fwd
        self.key_neutral(1); self.reset_face(1); self.key_root(1)
        for f, up_t, jw in ((1, 0.24, 0.0), (12, 0.44, 0.35), (18, 0.64, 0.78)):
            self.key_neutral(f)
            self.anim_arm('L', f, up_tilt=up_t, fwd_tilt=0.88, out_tilt=0.10, elbow_flex=0.92)
            self.anim_arm('R', f, up_tilt=up_t, fwd_tilt=0.88, out_tilt=0.10, elbow_flex=0.92)
            self.key_face(f, jaw=jw, look_y=-0.32)
        self.key_neutral(23)
        self.key_bone('spine', 23, axis_rot(self.pos_x, -0.22))
        self.key_bone('head', 23, axis_rot(self.pos_x, -0.44))
        self.anim_arm('L', 23, up_tilt=0.82, fwd_tilt=0.86, out_tilt=0.10, elbow_flex=0.98)
        self.anim_arm('R', 23, up_tilt=0.82, fwd_tilt=0.86, out_tilt=0.10, elbow_flex=0.98)
        self.key_face(23, jaw=1.0)

        for f, tilt_a in ((38, 0.38), (52, 0.32), (66, 0.42), (80, 0.35)):
            self.key_neutral(f)
            self.key_bone('head', f, axis_rot(self.pos_x, 0.14 if f == 66 else 0.06))
            self.key_face(f, belly=1.0, jaw=0.28 if f == 66 else 0.0, look_y=-0.45, blink=0.35 if f == 52 else 0.0)
            self.anim_arm('L', f, out_tilt=tilt_a, fwd_tilt=0.42, elbow_flex=0.45)
            self.anim_arm('R', f, out_tilt=tilt_a, fwd_tilt=0.42, elbow_flex=0.45)

        self.key_root(84, loc=(0, 0, 0))
        self.key_neutral(92); self.key_root(92, loc=(0, 0, 0.15 * H)); self.key_face(92, belly=0.22, jaw=0.78, blink=0.45)
        self.key_neutral(102); self.key_root(102); self.reset_face(102)
        self.key_neutral(113); self.reset_face(113); self.key_root(113)

        # ---- AI-Textured Oval Ribbed Watermelon + Dried Stem Vine ----
        m_mel = make_ai_prop_mat('WatermelonRindAI', 'tex_watermelon_rind.jpg', roughness=0.22, bump_str=0.22, coat=0.35, scale=1.0, use_uv=True, sat=1.18, val=0.95, spec=0.38)
        m_vine = make_mat('MelonStem', (0.28, 0.22, 0.08), r=0.72)

        mel_root = self.track(bpy.data.objects.new('MelonRoot', None))
        bpy.context.scene.collection.objects.link(mel_root)

        bm_m = bmesh.new(); uv_m = bm_m.loops.layers.uv.new('UVMap')
        nr, ns = 24, 36
        m_rings = []
        for ir in range(1, nr - 1):
            phi = (ir / (nr - 1)) * math.pi
            z_u = -math.cos(phi)
            r_lat = math.sin(phi)
            rv = []
            for k in range(ns):
                th = (k / ns) * 2.0 * math.pi
                lobe = 1.0 + 0.022 * math.cos(10 * th)
                rx = r_lat * 0.092 * H * lobe * math.cos(th)
                ry = r_lat * 0.092 * H * lobe * math.sin(th)
                rz = z_u * 0.132 * H
                rv.append((bm_m.verts.new((rz, rx, ry)), k / ns, ir / (nr - 1)))
            m_rings.append(rv)
        for ir in range(len(m_rings) - 1):
            for k in range(ns):
                nk = (k + 1) % ns
                v00, u00, w00 = m_rings[ir][k]; v01, u01, w01 = m_rings[ir][nk]
                v11, u11, w11 = m_rings[ir + 1][nk]; v10, u10, w10 = m_rings[ir + 1][k]
                if nk == 0: u01 = 1.0; u11 = 1.0
                f_b = bm_m.faces.new((v00, v01, v11, v10))
                f_b.loops[0][uv_m].uv = (u00 * 2.0, w00); f_b.loops[1][uv_m].uv = (u01 * 2.0, w01)
                f_b.loops[2][uv_m].uv = (u11 * 2.0, w11); f_b.loops[3][uv_m].uv = (u10 * 2.0, w10)
        pole_l = bm_m.verts.new((-0.132 * H, 0.0, 0.0))
        pole_r = bm_m.verts.new((0.132 * H, 0.0, 0.0))
        for k in range(ns):
            nk = (k + 1) % ns
            f_pl = bm_m.faces.new((pole_l, m_rings[0][nk][0], m_rings[0][k][0]))
            for lp in f_pl.loops: lp[uv_m].uv = (k / ns * 2.0, 0.0)
            f_pr = bm_m.faces.new((pole_r, m_rings[-1][k][0], m_rings[-1][nk][0]))
            for lp in f_pr.loops: lp[uv_m].uv = (k / ns * 2.0, 1.0)
        mel = self.make_bmesh_obj('WatermelonMesh', bm_m, m_mel, parent=mel_root)

        bpy.ops.mesh.primitive_cylinder_add(vertices=10, radius=0.007 * H, depth=0.028 * H)
        st_m = self.track(bpy.context.active_object); st_m.data.materials.append(m_vine)
        st_m.parent = mel_root; st_m.location = (-0.138 * H, 0, 0.006 * H); st_m.rotation_euler = (0.0, 1.35, 0.0)
        for p in st_m.data.polygons: p.use_smooth = True

        # Bring watermelon right into open mouth and shrink smoothly as gulped whole!
        for f, m_mix, sc in ((1, 0.0, 1.0), (12, 0.35, 1.0), (18, 0.72, 0.94), (23, 1.00, 0.62), (26, 1.00, 0.18)):
            p_l = self.hand_pos('L', f); p_r = self.hand_pos('R', f)
            hp = 0.5 * (p_l + p_r) + fwd * (0.095 * H) + Vector((0, 0, 0.018 * H))
            mp = self.mouth_pos(f, fwd_off=0.028 if m_mix < 0.9 else -0.020, up_off=-0.010)
            mel_root.location = hp.lerp(mp, m_mix)
            mel_root.rotation_euler = (0.0, 0.0, 0.0)
            mel_root.scale = (sc, sc, sc)
            mel_root.keyframe_insert('location', frame=f)
            mel_root.keyframe_insert('rotation_euler', frame=f)
            mel_root.keyframe_insert('scale', frame=f)
        self.key_visibility([mel, st_m], [(1, 26)])

    def build_24_namaste(self):
        """Warm joyful Namaste greeting with palms literally joined flush together at chest center!"""
        H = self.H
        self.key_neutral(1); self.reset_face(1); self.key_root(1)
        for f, bow, sway, blk in (
            (7,  0.08,  0.0,  0.04),
            (15, 0.14,  0.0,  0.08),
            (22, -0.03, 0.08, 0.04),
            (27, -0.03, -0.08, 0.04),
        ):
            self.key_neutral(f)
            self.key_bone('spine', f, axis_rot(self.pos_x, bow * 0.55) @ axis_rot(self.fwd, sway))
            self.key_bone('head', f, axis_rot(self.pos_x, bow) @ axis_rot(self.fwd, -sway * 0.8))
            # Pull elbows forward & slightly inward so forearms reach exact sternum midline flush!
            self.anim_arm('L', f, up_tilt=0.14, fwd_tilt=1.02, out_tilt=-0.22, elbow_flex=0.72)
            self.anim_arm('R', f, up_tilt=0.14, fwd_tilt=1.02, out_tilt=-0.22, elbow_flex=0.72)
            bpy.context.scene.frame_set(f); bpy.context.view_layer.update()
            chest_mid = Vector((0.0, 0.0, self.z_min + 0.565 * H)) + self.fwd * (0.195 * H) + self.cam_right * (0.01 * H * sway * 10)
            self.aim_forearm_and_hand_to('L', f, chest_mid + self.cam_right * (0.004 * H), hand_dir_world=self.up + self.fwd * 0.15 - self.cam_right * 0.12)
            self.aim_forearm_and_hand_to('R', f, chest_mid - self.cam_right * (0.004 * H), hand_dir_world=self.up + self.fwd * 0.15 + self.cam_right * 0.12)
            self.key_face(f, jaw=0.12 if f in (15, 22, 27) else 0.02, blink=blk)
        self.key_neutral(32); self.reset_face(32); self.key_root(32)

    def build_25_chai_sip(self):
        """Signature Chai Wala sipping steaming clay Kulhad masala chai directly at lips in blissful delight!"""
        H = self.H
        self.key_neutral(1); self.reset_face(1); self.key_root(1)
        for f, up_t, fw_t, jw, pu, blk, hpitch in (
            (1,  0.44, 0.84, 0.0,  0.0,  0.0,  0.0),
            (12, 0.74, 0.94, 0.12, -0.24, 0.06, -0.06),
            (22, 0.84, 0.94, 0.10, -0.32, 0.20,  0.08),
            (30, 0.52, 0.82, 0.28,  0.22, 0.08, -0.08),
        ):
            self.key_neutral(f)
            self.key_bone('spine', f, axis_rot(self.pos_x, -0.06 if f >= 28 else 0.06))
            self.key_bone('head', f, axis_rot(self.pos_x, hpitch))
            self.anim_arm('R', f, up_tilt=up_t, fwd_tilt=fw_t, out_tilt=-0.12, elbow_flex=1.24)
            self.key_face(f, jaw=jw, puff=pu, blink=blk, look_y=-0.20 if f < 24 else 0.15)
        self.key_neutral(40); self.reset_face(40)

        # Authentic ribbed matte terracotta kulhad + rich frothy masala chai + rising steam puffs
        m_clay = make_mat('KulhadClay', (0.48, 0.16, 0.065), r=0.82, sub=0.0, spec=0.18)
        m_chai = make_mat('MasalaChai', (0.42, 0.19, 0.075), r=0.14, coat=0.45, sub=0.06)
        m_steam = make_mat('ChaiSteam', (0.94, 0.92, 0.88), r=0.9, alpha=0.35)
        cup_root = self.track(bpy.data.objects.new('KulhadRoot', None))
        bpy.context.scene.collection.objects.link(cup_root)
        prof_k = [
            (0.0, -0.042), (0.025, -0.042), (0.028, -0.030), (0.031, -0.015),
            (0.035, 0.0), (0.039, 0.018), (0.044, 0.036), (0.046, 0.048),
            (0.043, 0.052), (0.040, 0.046), (0.038, 0.034),
        ]
        bm_k = bmesh.new(); ns_k = 32; kr = []
        for rr_f, zz_f in prof_k:
            rr, zz = rr_f * H, zz_f * H
            if rr < 1e-6:
                kr.append([bm_k.verts.new((0.0, 0.0, zz))])
            else:
                kr.append([bm_k.verts.new((rr * math.cos(2 * math.pi * k / ns_k), rr * math.sin(2 * math.pi * k / ns_k), zz)) for k in range(ns_k)])
        for k in range(ns_k):
            bm_k.faces.new((kr[0][0], kr[1][(k + 1) % ns_k], kr[1][k]))
        for ir in range(1, len(kr) - 1):
            for k in range(ns_k):
                nk = (k + 1) % ns_k
                bm_k.faces.new((kr[ir][k], kr[ir][nk], kr[ir + 1][nk], kr[ir + 1][k]))
        kul = self.make_bmesh_obj('KulhadCup', bm_k, m_clay, smooth=False, parent=cup_root)
        for p in kul.data.polygons:
            p.use_smooth = abs(p.normal.z) < 0.78

        bpy.ops.mesh.primitive_cylinder_add(vertices=32, radius=0.040 * H, depth=0.008 * H)
        tea = self.track(bpy.context.active_object); tea.data.materials.append(m_chai)
        tea.parent = cup_root; tea.location = (0, 0, 0.042 * H)
        for p in tea.data.polygons: p.use_smooth = False

        steams = []
        for si, sx in enumerate((-0.015, 0.004, 0.018)):
            bpy.ops.mesh.primitive_ico_sphere_add(subdivisions=2, radius=0.016 * H)
            sm = self.track(bpy.context.active_object); sm.data.materials.append(m_steam)
            sm.parent = cup_root
            for p in sm.data.polygons: p.use_smooth = True
            sm.location = (sx * H, 0.0, (0.068 + si * 0.018) * H); sm.keyframe_insert('location', frame=1)
            sm.location = ((sx + 0.012 * (si - 1)) * H, 0.0, (0.135 + si * 0.022) * H); sm.keyframe_insert('location', frame=30)
            steams.append(sm)

        # Bring kulhad rim cleanly straight up to mouth_pos on sip frames (12, 22)!
        for f, m_mix, rot_k in (
            (1,  0.10, (0.10, 0.08, 0.0)),
            (12, 0.94, (0.34, 0.06, 0.0)),
            (22, 1.00, (0.52, 0.04, 0.0)),
            (30, 0.25, (0.14, 0.08, 0.0)),
        ):
            hp = self.hand_pos('R', f, fwd_off=0.072, up_off=0.005, side_off=0.012)
            mp = self.mouth_pos(f, fwd_off=0.036, up_off=-0.042, side_off=0.0)
            cup_root.location = hp.lerp(mp, m_mix)
            cup_root.rotation_euler = rot_k
            cup_root.keyframe_insert('location', frame=f); cup_root.keyframe_insert('rotation_euler', frame=f)
        self.key_visibility([kul, tea] + steams, [(1, 34)])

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
            '24_namaste': self.build_24_namaste,
            '25_chaiSip': self.build_25_chai_sip,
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
        sc = bpy.context.scene

        def snap(builder, fr_list, prefix):
            self.cleanup_scene_animation()
            sc.frame_start = 1; sc.frame_end = max(fr_list) + 10
            builder()
            for fr in fr_list:
                sc.frame_set(fr)
                sc.render.filepath = os.path.join(out_dir, f'{prefix}_{fr:04d}.png' if len(fr_list) > 1 else f'{prefix}.png')
                bpy.ops.render.render(write_still=True)

        self.cleanup_scene_animation(); self.key_neutral(1); self.key_face(1, look_x=0.0, look_y=0.0); sc.frame_set(1)
        sc.render.filepath = os.path.join(out_dir, 'lookdev_front.png'); bpy.ops.render.render(write_still=True)

        self.cleanup_scene_animation(); self.key_neutral(1)
        self.key_face(1, jaw=1.0, tongue_out=0.45, look_x=-0.35); sc.frame_set(1)
        sc.render.filepath = os.path.join(out_dir, 'lookdev_mouth_open.png'); bpy.ops.render.render(write_still=True)

        self.cleanup_scene_animation(); self.key_neutral(1); self.key_face(1, blink=1.0); sc.frame_set(1)
        sc.render.filepath = os.path.join(out_dir, 'lookdev_blink.png'); bpy.ops.render.render(write_still=True)

        snap(self.build_03_chilli, [18, 24, 46], 'lookdev_chilli')
        snap(self.build_05_french_sandwich, [12, 17], 'lookdev_burger')
        snap(self.build_07_ice_cream, [18, 34], 'lookdev_icecream')
        snap(self.build_02_cake, [1, 32, 86], 'lookdev_cake')
        snap(self.build_09_milk, [14], 'lookdev_milk')
        snap(lambda: self.build_10_11_poke_foot('L'), [16], 'lookdev_pokefoot')
        snap(self.build_12_poke_head, [4, 8], 'lookdev_pokehead')
        snap(self.build_13_poke_knockout, [42], 'lookdev_knockout')
        snap(self.build_22_watermelon, [18, 23, 45], 'lookdev_watermelon')
        snap(self.build_24_namaste, [15], 'lookdev_namaste')
        snap(self.build_25_chai_sip, [22], 'lookdev_chai_sip')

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
    ap.add_argument('--config', default='')
    ap.add_argument('--mode', choices=('lookdev', 'render'), default='lookdev')
    ap.add_argument('--clips', default='')
    ap.add_argument('--samples', type=int, default=8)
    args = ap.parse_args(argv)

    if args.config and os.path.exists(args.config):
        with open(args.config, 'r', encoding='utf-8') as cf:
            cfg = json.load(cf)
        HERO_LM.update(cfg.get('landmarks', {}))
        print(f"Loaded hero landmarks from {args.config}: lip_h={HERO_LM['lip_h']}, eye_h={HERO_LM['eye_h']}")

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
