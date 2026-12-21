"""
Ultra-detailed Blender 4.2 Cycles renderer for Talking Heros Punjabi Hero AI.
Assembles:
  - punjabi_rigged.fbx (model_LOD1 ~81.9k verts, 22-bone humanoid skeleton)
  - sunglasses.fbx (lod (1).fbx chunky matte-black frame + smoky tinted glass lenses)
  - mouth_teeth_tongue.obj (base.obj sculpted upper/lower dental arches & gums)
  - tex_front_dilated.png + tex_back_dilated.png (1024x1024 aligned orthographic PBR textures)
  - tex_eyeball_iris.png (512x512 Pixar chestnut-brown iris texture on 36x24 glossy eyeballs)

Reuses prop geometry & base choreography helpers from render_chaiwala_scenes.py while
upgrading geometry density, raycasted chibi face landmarks, sunglasses physics/bounce,
material micro-detail, lighting, and expressive animations (23 clips / 1,147 frames).
"""
import argparse
import json
import math
import os
import sys
from collections import defaultdict, deque

import bpy
import bmesh
from mathutils import Matrix, Vector

SCRIPT_DIR = os.path.dirname(os.path.abspath(__file__))
if SCRIPT_DIR not in sys.path:
    sys.path.insert(0, SCRIPT_DIR)

import render_chaiwala_scenes as base

# Override base CLIP_FRAMES to exact 23 clips (1,147 frames — no namaste / chaiSip)
BASE_CLIPS_23 = [
    '01_blink', '02_cake', '03_chilli', '04_fart', '05_frenchSandwich',
    '06_hungry', '07_iceCream', '08_listen', '09_milk', '10_pokeFootLeft',
    '11_pokeFootRight', '12_pokeHead', '13_pokeKnockout', '14_pokeTail',
    '15_skretchScreen', '16_stomach', '17_strokeHappyLong', '18_talk02_DC',
    '19_talk02_IC', '20_talk04_DC', '21_talk04_IC', '22_watermelon', '23_yawn',
]

DEFAULT_LM = {
    'eye_h': 0.758,
    'eye_x': 0.058,
    'eye_y_fwd': 0.068,
    'eye_r': 0.025,
    'eyelid_skin_rgb': [0.44, 0.23, 0.14],
    'lip_h': 0.665,
    'mouth_w': 0.048,
    'mouth_yf_min': 0.065,
    'belly_h': 0.42,
    'head_mask_h': 0.59,
    'eye_rough_h_min': 0.735,
    'eye_rough_h_max': 0.785,
    'sleeve_h_min': 0.38,
    'sleeve_h_max': 0.54,
}
HERO_LM = dict(DEFAULT_LM)


def find_rig_hd():
    arm = None
    meshes = []
    for o in bpy.data.objects:
        if o.type == 'ARMATURE':
            arm = o
        elif o.type == 'MESH':
            meshes.append(o)
    # Prefer LOD1 (~82k verts) for 2.2x sharper face, beard, hair & fingers than LOD2
    keep = next((m for m in meshes if 'LOD1' in m.name), None)
    if keep is None:
        keep = next((m for m in meshes if 'LOD2' in m.name), max(meshes, key=lambda o: len(o.data.vertices)))
    for m in meshes:
        if m != keep:
            bpy.data.objects.remove(m, do_unlink=True)
    print(f"Selected HD rig mesh: {keep.name} ({len(keep.data.vertices)} verts, {len(keep.data.polygons)} faces)")
    return arm, keep


def measure_character_landmarks(mesh_obj, fwd, pos_x):
    """Raycast front face surface directly on the live 3D mesh so chibi eyes, mouth & glasses fit pixel-perfect."""
    bpy.context.view_layer.update()
    mw = mesh_obj.matrix_world
    inv_mw = mw.inverted()
    inv_m3 = mw.to_3x3().inverted()
    zs = [(mw @ v.co).z for v in mesh_obj.data.vertices]
    xs = [(mw @ v.co).dot(pos_x) for v in mesh_obj.data.vertices]
    z_min, z_max = min(zs), max(zs)
    H = max(z_max - z_min, 1e-4)
    cx = 0.5 * (min(xs) + max(xs))

    def cast_world(origin_w, dir_w):
        hit, loc_l, norm_l, _ = mesh_obj.ray_cast(inv_mw @ origin_w, (inv_m3 @ dir_w).normalized())
        if hit:
            return mw @ loc_l
        return None

    eye_h = float(HERO_LM['eye_h'])
    eye_x = float(HERO_LM['eye_x'])
    lip_h = float(HERO_LM['lip_h'])

    z_eye = z_min + eye_h * H
    z_lip = z_min + lip_h * H

    # Raycast eye surface L/R
    eye_hits = []
    for sgn in (-1.0, 1.0):
        org = pos_x * (cx + sgn * eye_x * H) + fwd * (1.2 * H) + Vector((0, 0, z_eye))
        hp = cast_world(org, -fwd)
        if hp is not None:
            eye_hits.append(hp.dot(fwd))
    eye_surf_yf = (sum(eye_hits) / len(eye_hits)) if eye_hits else (float(HERO_LM['eye_y_fwd']) * H)

    # Raycast lip surface centerline
    lip_org = pos_x * cx + fwd * (1.2 * H) + Vector((0, 0, z_lip))
    lip_hp = cast_world(lip_org, -fwd)
    lip_surf_yf = lip_hp.dot(fwd) if lip_hp is not None else eye_surf_yf

    # Raycast nose tip between eye_h and lip_h
    nose_yf = lip_surf_yf
    for hn in (0.715, 0.725, 0.735, 0.705):
        n_hp = cast_world(pos_x * cx + fwd * (1.2 * H) + Vector((0, 0, z_min + hn * H)), -fwd)
        if n_hp is not None and n_hp.dot(fwd) > nose_yf:
            nose_yf = n_hp.dot(fwd)

    # Raycast side temple width at eye_h (avoiding ears by checking slightly above eye_h too)
    temple_hits = []
    for sgn in (-1.0, 1.0):
        org = pos_x * (cx + sgn * 0.60 * H) + fwd * (eye_surf_yf - 0.04 * H) + Vector((0, 0, z_eye + 0.015 * H))
        hp = cast_world(org, -pos_x * sgn)
        if hp is not None:
            temple_hits.append(abs(hp.dot(pos_x) - cx))
    head_half_w = (sum(temple_hits) / len(temple_hits)) if temple_hits else (0.145 * H)

    # Also measure ear-front distance back from eye_surf_yf for glasses temples
    ear_hits = []
    for sgn in (-1.0, 1.0):
        org = pos_x * (cx + sgn * 0.60 * H) + fwd * (eye_surf_yf - 0.09 * H) + Vector((0, 0, z_min + (eye_h - 0.01) * H))
        hp = cast_world(org, -pos_x * sgn)
        if hp is not None:
            ear_hits.append(abs(hp.dot(pos_x) - cx))
    ear_half_w = (sum(ear_hits) / len(ear_hits)) if ear_hits else (head_half_w * 1.12)

    # Find widest eye_x face-front depth profile for crisp socket check
    info = {
        'z_min': z_min, 'z_max': z_max, 'H': H, 'cx': cx,
        'z_eye': z_eye, 'z_lip': z_lip,
        'eye_surf_yf': eye_surf_yf,
        'lip_surf_yf': lip_surf_yf,
        'nose_yf': nose_yf,
        'head_half_w': head_half_w,
        'ear_half_w': ear_half_w,
    }
    print(
        f"Raycast landmarks: H={H:.4f} eye_surf_yf={eye_surf_yf/H:.4f}H "
        f"lip_surf_yf={lip_surf_yf/H:.4f}H nose_yf={nose_yf/H:.4f}H "
        f"head_w={2*head_half_w/H:.4f}H ear_w={2*ear_half_w/H:.4f}H"
    )
    return info


def sculpt_chibi_mouth_and_sockets(mesh_obj, fwd, pos_x, lm):
    """Carve crisp eye sockets & deep oral cavity using exact raycasted surface depths."""
    bpy.context.view_layer.update()
    mw = mesh_obj.matrix_world
    inv_mw = mw.inverted()
    inv_m3 = mw.to_3x3().inverted()
    mesh = mesh_obj.data

    z_min, H, cx = lm['z_min'], lm['H'], lm['cx']
    z_lip, z_eye = lm['z_lip'], lm['z_eye']
    eye_surf_yf, lip_surf_yf = lm['eye_surf_yf'], lm['lip_surf_yf']
    eye_x = float(HERO_LM['eye_x'])
    eye_r = float(HERO_LM['eye_r'])
    lip_h = float(HERO_LM['lip_h'])
    mouth_w = float(HERO_LM['mouth_w'])

    bm = bmesh.new()
    bm.from_mesh(mesh)
    bmesh.ops.remove_doubles(bm, verts=bm.verts[:], dist=0.0018 * H)
    bm.verts.ensure_lookup_table()
    bm.edges.ensure_lookup_table()
    bm.faces.ensure_lookup_table()
    bmesh.ops.recalc_face_normals(bm, faces=bm.faces[:])
    for f in bm.faces:
        f.smooth = True

    # 1. Recess L/R eye sockets smoothly to fit glossy Pixar eyeballs snugly with zero seam gap!
    rx_sock = eye_r * 1.18 * H
    rz_sock = eye_r * 0.90 * H
    yf_lo = eye_surf_yf - 0.045 * H
    yf_hi = eye_surf_yf + 0.040 * H
    for sgn in (-1.0, 1.0):
        ex_c = cx + sgn * eye_x * H
        for v in bm.verts:
            wp = mw @ v.co
            dx = (wp.dot(pos_x) - ex_c) / rx_sock
            dz = (wp.z - z_eye) / rz_sock
            yf = wp.dot(fwd)
            r2 = dx * dx + dz * dz
            if r2 < 1.0 and yf_lo <= yf <= yf_hi:
                # Avoid pinching inner nose bridge!
                if abs(wp.dot(pos_x) - cx) >= 0.022 * H:
                    fac = (1.0 - r2) ** 0.72
                    v.co = inv_mw @ (wp - fwd * (0.028 * H * fac))

    # 2. Split horizontal lip seam at exact z_lip & extrude deep dark oral pocket!
    yf_cut_min = lip_surf_yf - 0.048 * H
    mouth_vs = set()
    for v in bm.verts:
        wp = mw @ v.co
        if (abs(wp.dot(pos_x) - cx) <= (mouth_w + 0.014) * H
                and abs(wp.z - z_lip) <= 0.018 * H
                and wp.dot(fwd) >= yf_cut_min):
            mouth_vs.add(v)
    mouth_faces = [f for f in bm.faces if any(v in mouth_vs for v in f.verts)]
    mouth_edges = list({e for f in mouth_faces for e in f.edges})
    mouth_verts = list({v for f in mouth_faces for v in f.verts})

    lip_edges = []
    cavity_faces = []
    if mouth_faces:
        plane_co_l = inv_mw @ (pos_x * cx + Vector((0, 0, z_lip)))
        plane_no_l = (inv_m3 @ Vector((0, 0, 1))).normalized()
        res = bmesh.ops.bisect_plane(
            bm, geom=mouth_verts + mouth_edges + mouth_faces,
            plane_co=plane_co_l, plane_no=plane_no_l
        )
        bm.verts.ensure_lookup_table()
        bm.edges.ensure_lookup_table()
        bm.faces.ensure_lookup_table()

        for g in res.get('geom_cut', []):
            if isinstance(g, bmesh.types.BMEdge):
                mid = mw @ (0.5 * (g.verts[0].co + g.verts[1].co))
                if abs(mid.dot(pos_x) - cx) <= mouth_w * H and mid.dot(fwd) >= yf_cut_min + 0.004 * H:
                    lip_edges.append(g)

    if lip_edges:
        bmesh.ops.split_edges(bm, edges=lip_edges)
        bm.verts.ensure_lookup_table()
        bm.edges.ensure_lookup_table()
        bm.faces.ensure_lookup_table()

        open_edges = [
            e for e in bm.edges
            if e.is_boundary and len(e.link_faces) == 1
            and abs(0.5 * ((mw @ e.verts[0].co).z + (mw @ e.verts[1].co).z) - z_lip) <= 0.003 * H
            and (mw @ e.verts[0].co).dot(fwd) >= yf_cut_min
            and abs((mw @ e.verts[0].co).dot(pos_x) - cx) <= (mouth_w + 0.005) * H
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
                is_up = True
                for e in v.link_edges:
                    ov = e.other_vert(v)
                    if ov not in back_set and ov in front_v_upper:
                        is_up = front_v_upper[ov]
                        break
                dz_back = 0.020 * H if is_up else -0.020 * H
                wp = mw @ v.co
                v.co = inv_mw @ (wp - fwd * (0.068 * H) + Vector((0, 0, dz_back)))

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

    # Also mark all recessed interior lip faces cleanly dark burgundy so zero beige skin strips flash inside open mouth
    for f in bm.faces:
        if f.material_index == 0:
            fc = mw @ f.calc_center_median()
            if (abs(fc.dot(pos_x) - cx) <= (mouth_w + 0.008) * H
                    and abs(fc.z - z_lip) <= 0.015 * H
                    and (lip_surf_yf - 0.080 * H) <= fc.dot(fwd) <= (lip_surf_yf - 0.002 * H)):
                f.material_index = 1
                f.smooth = True

    bm.normal_update()
    bm.to_mesh(mesh)
    bm.free()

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

    print(f"Sculpted chibi mouth cavity ({len(cavity_faces)} cav faces, {len(lip_edges)} lip edges) & eye sockets.")
    return lip_side


def clean_weights_punjabi(mesh_obj, arm, fwd, pos_x, z_min, H, cx):
    """Symmetric clean weights tuned for big-head A-pose tee/jeans hero (no stole asymmetry!)."""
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

    # Hands sit wide outward in clean A-pose around h=0.22..0.38!
    arm_band = [i for i, p in enumerate(verts_w) if 0.22 < (p.z - z_min) / H < 0.38]
    h_l_seed = max(arm_band, key=lambda i: verts_w[i].dot(pos_x))
    h_r_seed = min(arm_band, key=lambda i: verts_w[i].dot(pos_x))

    def bfs_below(seed, h_lim=0.435):
        seen = {v_rep[seed]}
        q = deque([v_rep[seed]])
        while q:
            u = q.popleft()
            for w in adj[u]:
                if w not in seen and ((verts_w[w].z - z_min) / H) <= h_lim:
                    seen.add(w)
                    q.append(w)
        return seen

    arm_below = bfs_below(h_l_seed, 0.435) | bfs_below(h_r_seed, 0.435)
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
        dx = (p.dot(pos_x) - cx) / H
        lat = abs(dx)

        lock_torso = False
        if h <= 0.438:
            lock_torso = (v_rep[i] not in arm_below)
        elif h > 0.59:
            lock_torso = True
        elif lat < 0.095:
            lock_torso = True

        if lock_torso:
            rem = sum(wmap.pop(b, 0.0) for b in arm_bones)
            if rem > 0.0:
                tgt = 'head' if h > 0.60 else ('chest' if h > 0.46 else ('spine' if h > 0.34 else 'hips'))
                wmap[tgt] = wmap.get(tgt, 0.0) + rem
        elif h <= 0.438 and v_rep[i] in arm_below:
            side = 'L' if dx >= 0 else 'R'
            t_rem = sum(wmap.pop(b, 0.0) for b in ('hips', 'spine', 'chest', 'neck', 'head', 'shoulder.L', 'shoulder.R'))
            if t_rem > 0.0:
                wmap[f'upperArm.{side}'] = wmap.get(f'upperArm.{side}', 0.0) + t_rem

        # Keep head/beard strictly locked to head bone so chin never stretches into tee!
        if h >= 0.595:
            wmap = {'head': 1.0}

        if h > 0.29:
            lrem = sum(wmap.pop(b, 0.0) for b in leg_bones)
            if lrem > 0.0:
                wmap['hips'] = wmap.get('hips', 0.0) + lrem
        else:
            if dx > 0.015:
                crem = sum(wmap.pop(b, 0.0) for b in leg_r_bones)
                if crem > 0.0:
                    wmap['hips'] = wmap.get('hips', 0.0) + crem
            elif dx < -0.015:
                crem = sum(wmap.pop(b, 0.0) for b in leg_l_bones)
                if crem > 0.0:
                    wmap['hips'] = wmap.get('hips', 0.0) + crem

        tot = sum(wmap.values()) or 1.0
        bw.append({k: val / tot for k, val in wmap.items() if val > 1e-4})

    # Smooth shoulder/sleeve transition symmetrically
    for _ in range(18):
        nxt = list(bw)
        for i in range(len(verts_w)):
            p = verts_w[i]
            h = (p.z - z_min) / H
            if 0.41 <= h <= 0.58:
                nbs = [nb for nb in adj[v_rep[i]] if (verts_w[nb] - p).length < 0.035 * H]
                if not nbs:
                    continue
                acc = defaultdict(float)
                for k, w in bw[i].items():
                    acc[k] += 0.52 * w
                inv = 0.48 / len(nbs)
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

    print(f"Symmetric Punjabi hero weights applied ({len(verts_w)} verts).")


def setup_punjabi_materials(mesh_obj, fwd, pos_x, z_min, H, cx, front_tex_path, back_tex_path, lip_surf_yf=None):
    """Dual UV_Front + UV_Back 1024px textures with micro-skin grain bump, crisp zone roughness & SSS."""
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
            uv_front[li].uv = (0.5 + dx * scale_uv, vc)
            uv_back[li].uv = (0.5 - dx * scale_uv, vc)

    def make_float_attr(name, vals):
        if name in mesh.attributes:
            mesh.attributes.remove(mesh.attributes[name])
        attr = mesh.attributes.new(name=name, type='FLOAT', domain='POINT')
        attr.data.foreach_set('value', vals)

    front_blend, part_rough, part_sss, head_mask, skin_mask, neck_fix = [], [], [], [], [], []
    neck_yf_max = (lip_surf_yf - 0.068 * H) if lip_surf_yf is not None else None
    for v in mesh.vertices:
        wp = mw @ v.co
        wn = (m3 @ v.normal).normalized()
        ndf = wn.dot(fwd)
        h = (wp.z - z_min) / H
        lat = abs(wp.dot(pos_x) - cx) / H
        yf_w = wp.dot(fwd)

        t = max(0.0, min(1.0, (ndf + 0.12) / 0.24))
        front_blend.append(3 * t * t - 2 * t * t * t)

        # Eliminate overhanging black beard UV projection bleeding onto the narrow recessed neck cylinder (keeping collar pure navy!)
        if neck_yf_max is not None and 0.578 <= h <= 0.622 and lat <= 0.048 and yf_w <= neck_yf_max:
            nf_d = max(0.0, min(1.0, (neck_yf_max - yf_w) / (0.014 * H)))
            nf_h = max(0.0, min(1.0, (h - 0.578) / 0.010)) * max(0.0, min(1.0, (0.622 - h) / 0.008))
            nf_l = max(0.0, min(1.0, (0.048 - lat) / 0.008))
            neck_fix.append(nf_d * nf_h * nf_l)
        else:
            neck_fix.append(0.0)

        # Crisp PBR zone roughness: glossy shoes, matte beard/hair/cotton tee/denim, satin warm skin
        if h >= 0.855:  # Hair crown
            part_rough.append(0.58); part_sss.append(0.0); skin_mask.append(0.0)
        elif 0.59 <= h <= 0.655:  # Full beard zone
            part_rough.append(0.78); part_sss.append(0.0); skin_mask.append(0.0)
        elif 0.655 < h < 0.855:  # Face skin + ears
            part_rough.append(0.44); part_sss.append(0.14); skin_mask.append(1.0)
        elif h >= 0.555:  # Neck
            part_rough.append(0.46); part_sss.append(0.12); skin_mask.append(0.8)
        elif lat >= 0.175 and 0.22 <= h <= 0.42:  # Arms & hands
            part_rough.append(0.45); part_sss.append(0.10); skin_mask.append(0.8)
        elif h <= 0.065:  # Dark sneakers + white sole
            part_rough.append(0.32); part_sss.append(0.0); skin_mask.append(0.0)
        elif h <= 0.34:  # Denim jeans
            part_rough.append(0.84); part_sss.append(0.0); skin_mask.append(0.0)
        else:  # Navy cotton tee
            part_rough.append(0.82); part_sss.append(0.02); skin_mask.append(0.0)

        head_mask.append(max(0.0, min(1.0, (h - 0.59) / 0.06)))

    make_float_attr('FrontBlend', front_blend)
    make_float_attr('PartRough', part_rough)
    make_float_attr('PartSSS', part_sss)
    make_float_attr('HeadMask', head_mask)
    make_float_attr('SkinMask', skin_mask)
    make_float_attr('NeckSkinFix', neck_fix)

    mat = bpy.data.materials.new('PunjabiHeroAI')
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

    a_nf = nt.nodes.new('ShaderNodeAttribute'); a_nf.attribute_name = 'NeckSkinFix'
    mix_neck = nt.nodes.new('ShaderNodeMix'); mix_neck.data_type = 'RGBA'
    mix_neck.inputs[7].default_value = (0.76, 0.52, 0.40, 1.0)
    nt.links.new(a_nf.outputs['Fac'], mix_neck.inputs['Factor'])
    nt.links.new(mix_fb.outputs[2], mix_neck.inputs[6])

    chili_val = nt.nodes.new('ShaderNodeValue'); chili_val.name = 'ChiliBlush'; chili_val.outputs[0].default_value = 0.0
    a_hm = nt.nodes.new('ShaderNodeAttribute'); a_hm.attribute_name = 'HeadMask'
    mul_hm = nt.nodes.new('ShaderNodeMath'); mul_hm.operation = 'MULTIPLY'
    nt.links.new(chili_val.outputs['Value'], mul_hm.inputs[0])
    nt.links.new(a_hm.outputs['Fac'], mul_hm.inputs[1])

    mix_red = nt.nodes.new('ShaderNodeMix'); mix_red.data_type = 'RGBA'
    mix_red.inputs[7].default_value = (0.92, 0.10, 0.06, 1.0)
    nt.links.new(mul_hm.outputs['Value'], mix_red.inputs['Factor'])
    nt.links.new(mix_neck.outputs[2], mix_red.inputs[6])
    nt.links.new(mix_red.outputs[2], bsdf.inputs['Base Color'])

    a_rg = nt.nodes.new('ShaderNodeAttribute'); a_rg.attribute_name = 'PartRough'
    nt.links.new(a_rg.outputs['Fac'], bsdf.inputs['Roughness'])
    a_sss = nt.nodes.new('ShaderNodeAttribute'); a_sss.attribute_name = 'PartSSS'
    if 'Subsurface Weight' in bsdf.inputs:
        nt.links.new(a_sss.outputs['Fac'], bsdf.inputs['Subsurface Weight'])
        if 'Subsurface Scale' in bsdf.inputs:
            bsdf.inputs['Subsurface Scale'].default_value = 0.0045 * H
    if 'Specular IOR Level' in bsdf.inputs:
        bsdf.inputs['Specular IOR Level'].default_value = 0.36

    # Ultra-subtle procedural micro-surface bump (gives Pixar skin & cloth real light response!)
    tc = nt.nodes.new('ShaderNodeTexCoord')
    noise = nt.nodes.new('ShaderNodeTexNoise')
    noise.inputs['Scale'].default_value = 260.0
    noise.inputs['Detail'].default_value = 4.0
    noise.inputs['Roughness'].default_value = 0.6
    nt.links.new(tc.outputs['Object'], noise.inputs['Vector'])
    bump = nt.nodes.new('ShaderNodeBump')
    bump.inputs['Strength'].default_value = 0.032
    bump.inputs['Distance'].default_value = 0.0012 * H
    nt.links.new(noise.outputs['Fac'], bump.inputs['Height'])
    nt.links.new(bump.outputs['Normal'], bsdf.inputs['Normal'])

    m_cav = bpy.data.materials.new('OralCavity')
    m_cav.use_nodes = True
    bs_c = m_cav.node_tree.nodes.get('Principled BSDF')
    bs_c.inputs['Base Color'].default_value = (0.045, 0.006, 0.010, 1.0)
    bs_c.inputs['Roughness'].default_value = 0.85
    if 'Specular IOR Level' in bs_c.inputs:
        bs_c.inputs['Specular IOR Level'].default_value = 0.05

    mesh.materials.clear()
    mesh.materials.append(mat)
    mesh.materials.append(m_cav)
    return mat, chili_val


def add_chibi_shape_keys(mesh_obj, fwd, pos_x, lm, lip_side):
    mesh = mesh_obj.data
    mw = mesh_obj.matrix_world
    inv_mw = mw.inverted()
    if not mesh.shape_keys:
        mesh_obj.shape_key_add(name='Basis')

    sk_jaw = mesh_obj.shape_key_add(name='JawOpen')
    sk_puff = mesh_obj.shape_key_add(name='CheeksPuff')
    sk_blink = mesh_obj.shape_key_add(name='EyesBlink')
    sk_belly = mesh_obj.shape_key_add(name='BellyBig')

    z_min, H, cx, z_lip, z_eye = lm['z_min'], lm['H'], lm['cx'], lm['z_lip'], lm['z_eye']
    lip_h = float(HERO_LM['lip_h'])
    eye_h = float(HERO_LM['eye_h'])
    eye_x = float(HERO_LM['eye_x'])
    mouth_w = float(HERO_LM['mouth_w'])
    eye_surf_yf, lip_surf_yf = lm['eye_surf_yf'], lm['lip_surf_yf']
    belly_c = pos_x * cx - fwd * (0.04 * H) + Vector((0, 0, z_min + float(HERO_LM['belly_h']) * H))
    eye_l_c = Vector((0, 0, z_eye)) + pos_x * (cx + eye_x * H) + fwd * eye_surf_yf
    eye_r_c = Vector((0, 0, z_eye)) + pos_x * (cx - eye_x * H) + fwd * eye_surf_yf

    for i, v in enumerate(mesh.vertices):
        wp = mw @ v.co
        h = (wp.z - z_min) / H
        dx = wp.dot(pos_x) - cx
        lat = abs(dx) / H
        yf = wp.dot(fwd)
        is_upper_lip, _, _ = lip_side[i]

        # 1. JawOpen: smooth rounded Pixar oval opening ending cleanly at split corners (ZERO spiky side triangles!)
        if (lip_h - 0.068) <= h <= (lip_h + 0.013) and lat <= (mouth_w * 0.98) and yf >= (lip_surf_yf - 0.070 * H):
            lat_n = min(1.0, lat / max(mouth_w * 0.98, 1e-4))
            arch_oval = (1.0 - lat_n * lat_n) ** 0.85
            if is_upper_lip and wp.z <= z_lip + 0.011 * H:
                wt = max(0.0, 1.0 - max(0.0, wp.z - z_lip) / (0.011 * H)) * arch_oval
                sk_jaw.data[i].co = inv_mw @ (wp + Vector((0, 0, 0.007 * H * wt)) - fwd * (0.002 * H * wt))
            elif not is_upper_lip:
                bot_fade = math.sin(min(1.0, max(0.0, (h - (lip_h - 0.068)) / 0.068)) * math.pi * 0.5) ** 0.88
                top_prox = max(0.0, 1.0 - max(0.0, z_lip - wp.z) / (0.018 * H))
                drop = 0.048 * H * bot_fade * arch_oval
                recess = 0.009 * H * top_prox * arch_oval
                sk_jaw.data[i].co = inv_mw @ (wp + Vector((0, 0, -drop)) - fwd * recess)

        # 2. CheeksPuff
        if (lip_h + 0.005) <= h <= (eye_h - 0.015) and 0.045 <= lat <= 0.145 and yf >= (lip_surf_yf - 0.06 * H):
            wt = math.sin(min(1.0, (lat - 0.045) / 0.100) * math.pi)
            push = (pos_x * (1 if dx > 0 else -1) * 0.65 + fwd * 0.75).normalized() * (0.032 * H * wt)
            sk_puff.data[i].co = inv_mw @ (wp + push)

        # 3. EyesBlink gentle lid tighten around 3D eye sockets
        d_el = (wp - eye_l_c).length / H
        d_er = (wp - eye_r_c).length / H
        if (d_el < 0.044 or d_er < 0.044) and yf > eye_surf_yf - 0.045 * H:
            ec = eye_l_c if d_el < d_er else eye_r_c
            wt = math.cos(min(1.0, min(d_el, d_er) / 0.044) * math.pi * 0.5)
            sk_blink.data[i].co = inv_mw @ (wp + Vector((0, 0, (ec.z - wp.z) * 0.30 * wt)))

        # 4. BellyBig radial tummy inflation
        if 0.25 <= h <= 0.52 and lat < 0.19:
            vh = math.sin(min(1.0, (h - 0.25) / 0.27) * math.pi) ** 0.85
            vl = max(0.0, 1.0 - (lat / 0.19) ** 2)
            vf_front = max(0.15, min(1.0, ((yf / H) + 0.04) / 0.10))
            r_vec = Vector((wp.x - belly_c.x, wp.y - belly_c.y, 0.0))
            sk_belly.data[i].co = inv_mw @ (wp + r_vec * (0.92 * vh * vl * vf_front))


def _load_and_fit_mouth_obj(mouth_obj_path, arm, fwd, pos_x, lm, m_teeth, m_gums, m_tongue):
    """Import sculpted base.obj teeth/gums/tongue, orient cleanly facing +fwd, split Upper/Lower arches."""
    before = set(bpy.data.objects)
    try:
        bpy.ops.wm.obj_import(filepath=mouth_obj_path, forward_axis='NEGATIVE_Z', up_axis='Y')
    except Exception:
        return None, None
    new_objs = [o for o in bpy.data.objects if o not in before and o.type == 'MESH']
    if not new_objs:
        return None, None
    src = new_objs[0]
    src.name = 'ImportedMouthRaw'
    bpy.ops.object.select_all(action='DESELECT')
    src.select_set(True)
    bpy.context.view_layer.objects.active = src
    bpy.ops.object.transform_apply(location=True, rotation=True, scale=True)

    # Decimate smoothly to ~10k faces for fast Cycles BVH without losing any sculpted tooth curve!
    if len(src.data.polygons) > 16000:
        dec = src.modifiers.new('Dec', 'DECIMATE')
        dec.ratio = 12000.0 / float(len(src.data.polygons))
        bpy.ops.object.modifier_apply(modifier=dec.name)

    verts = [v.co.copy() for v in src.data.vertices]
    # Measure axis spans in world space (Z should be height; front arc is widest horizontal axis)
    xs = [v.x for v in verts]; ys = [v.y for v in verts]; zs = [v.z for v in verts]
    minx, maxx = min(xs), max(xs)
    miny, maxy = min(ys), max(ys)
    minz, maxz = min(zs), max(zs)
    cx0, cy0, cz0 = 0.5 * (minx + maxx), 0.5 * (miny + maxy), 0.5 * (minz + maxz)
    span_w = max(maxx - minx, 1e-4)
    span_d = max(maxy - miny, 1e-4)

    # Determine which side along Y (after OBJ import) is the CLOSED rounded front of the U-arch!
    # The front curved side has higher vertex count near x=center!
    mid_band = [v for v in verts if abs(v.x - cx0) < 0.25 * span_w]
    y_pos_cnt = sum(1 for v in mid_band if v.y > cy0)
    y_neg_cnt = sum(1 for v in mid_band if v.y <= cy0)
    front_sign = 1.0 if y_pos_cnt >= y_neg_cnt else -1.0
    print(f"Mouth OBJ imported: {len(verts)}v span=({span_w:.2f},{span_d:.2f},{maxz-minz:.2f}) front_sign_y={front_sign}")

    H, cx, z_lip, lip_surf_yf = lm['H'], lm['cx'], lm['z_lip'], lm['lip_surf_yf']
    target_w = 0.066 * H
    sc = target_w / span_w
    target_c = pos_x * cx + fwd * (lip_surf_yf - 0.056 * H) + Vector((0, 0, z_lip - 0.002 * H))
    # Map src_front -> world fwd keeping world +Z upright!
    ang = math.atan2(fwd.y, fwd.x) - math.atan2(front_sign, 0.0)
    R_align = Matrix.Rotation(ang, 3, 'Z')

    # Classify faces into Upper (0) vs Lower (1) + assign material indices (0=Teeth, 1=Gums, 2=Tongue)
    def split_arch(is_upper, out_name):
        bm = bmesh.new()
        bm.from_mesh(src.data)
        to_del = []
        mid_z = cz0
        for f in bm.faces:
            fc = f.calc_center_median()
            if (fc.z >= mid_z) != is_upper:
                to_del.append(f)
        if to_del:
            bmesh.ops.delete(bm, geom=to_del, context='FACES')
        for v in bm.verts:
            p_rel = Vector((v.co.x - cx0, v.co.y - cy0, (v.co.z - cz0) * 0.62)) * sc
            v.co = target_c + (R_align @ p_rel)

        # Assign teeth vs gums vs tongue based on arch anatomy relative to center
        if len(bm.verts) == 0:
            bm.free()
            return None
        b_zs = [v.co.z for v in bm.verts]
        b_zmin, b_zmax = min(b_zs), max(b_zs)
        b_h = max(b_zmax - b_zmin, 1e-5)
        for f in bm.faces:
            fc = f.calc_center_median()
            rel_x = abs((fc - target_c).dot(pos_x)) / target_w
            rel_y = (fc - target_c).dot(fwd) / (span_d * sc)
            rel_z = (fc.z - b_zmin) / b_h
            if not is_upper and rel_x < 0.28 and -0.35 < rel_y < 0.28 and 0.25 < rel_z < 0.90:
                f.material_index = 2  # Smooth pink tongue dome!
            elif is_upper and rel_z > 0.56:
                f.material_index = 1  # Upper coral gums
            elif not is_upper and rel_z < 0.42:
                f.material_index = 1  # Lower coral gums
            else:
                f.material_index = 0  # Rounded soft ivory teeth!
            f.smooth = True

        me = bpy.data.meshes.new(out_name)
        bmesh.ops.recalc_face_normals(bm, faces=bm.faces[:])
        bm.to_mesh(me)
        bm.free()
        obj = bpy.data.objects.new(out_name, me)
        bpy.context.scene.collection.objects.link(obj)
        obj.data.materials.append(m_teeth)
        obj.data.materials.append(m_gums)
        obj.data.materials.append(m_tongue)
        bpy.ops.object.select_all(action='DESELECT')
        obj.select_set(True)
        bpy.context.view_layer.objects.active = obj
        bpy.ops.object.origin_set(type='ORIGIN_GEOMETRY', center='BOUNDS')
        inv_p = base.parent_to_head_bone(obj, arm)
        return obj, obj.location.copy(), inv_p

    up_res = split_arch(True, 'UpperTeeth3D')
    lo_res = split_arch(False, 'LowerTeeth3D')
    bpy.data.objects.remove(src, do_unlink=True)
    return up_res, lo_res


def build_punjabi_organs_and_glasses(arm, fwd, pos_x, lm, eyeball_tex_path, sunglasses_fbx_path, mouth_obj_path):
    """Build real textured Pixar eyeballs, matte eyelids, sculpted base.obj teeth/gums/tongue & fitted sunglasses.fbx."""
    H, cx, z_min, z_lip, z_eye = lm['H'], lm['cx'], lm['z_min'], lm['z_lip'], lm['z_eye']
    eye_surf_yf, lip_surf_yf = lm['eye_surf_yf'], lm['lip_surf_yf']

    def make_mat(nm, col, r=0.25, sub=0.0, spec=0.45, coat=0.0, alpha=1.0):
        m = bpy.data.materials.new(nm); m.use_nodes = True
        b = m.node_tree.nodes.get('Principled BSDF')
        b.inputs['Base Color'].default_value = (*col, 1.0)
        b.inputs['Roughness'].default_value = r
        if 'Specular IOR Level' in b.inputs: b.inputs['Specular IOR Level'].default_value = spec
        if coat > 0 and 'Coat Weight' in b.inputs: b.inputs['Coat Weight'].default_value = coat
        if sub > 0 and 'Subsurface Weight' in b.inputs:
            b.inputs['Subsurface Weight'].default_value = sub
            if 'Subsurface Scale' in b.inputs: b.inputs['Subsurface Scale'].default_value = 0.004 * H
        if alpha < 1.0 and 'Alpha' in b.inputs:
            b.inputs['Alpha'].default_value = alpha
        return m

    # 1. REAL PIXAR EYEBALL MATERIAL from 04_eyeball_single_front.jpg (planar front UV -> sphere!)
    m_eye = bpy.data.materials.new('PixarEyeballAI'); m_eye.use_nodes = True
    nt = m_eye.node_tree; nt.nodes.clear()
    out_e = nt.nodes.new('ShaderNodeOutputMaterial')
    bs_e = nt.nodes.new('ShaderNodeBsdfPrincipled')
    bs_e.inputs['Roughness'].default_value = 0.03
    if 'Coat Weight' in bs_e.inputs: bs_e.inputs['Coat Weight'].default_value = 1.0
    if 'Coat Roughness' in bs_e.inputs: bs_e.inputs['Coat Roughness'].default_value = 0.02
    if 'IOR' in bs_e.inputs: bs_e.inputs['IOR'].default_value = 1.45
    nt.links.new(bs_e.outputs['BSDF'], out_e.inputs['Surface'])
    tex_eye = nt.nodes.new('ShaderNodeTexImage')
    tex_eye.image = bpy.data.images.load(eyeball_tex_path)
    tex_eye.extension = 'EXTEND'
    uv_n = nt.nodes.new('ShaderNodeUVMap'); uv_n.uv_map = 'IrisUV'
    nt.links.new(uv_n.outputs['UV'], tex_eye.inputs['Vector'])
    nt.links.new(tex_eye.outputs['Color'], bs_e.inputs['Base Color'])

    skin_rgb = tuple(HERO_LM['eyelid_skin_rgb'])
    m_lid = make_mat('EyelidSkin', skin_rgb, r=0.88, sub=0.04, spec=0.04)
    m_lash = make_mat('LashCrease', (0.04, 0.025, 0.020), r=0.68, sub=0.0, spec=0.06)
    m_teeth = make_mat('TeethIvory', (0.94, 0.92, 0.87), r=0.16, coat=0.45, spec=0.52)
    m_gums = make_mat('GumsCoral', (0.86, 0.42, 0.40), r=0.35, sub=0.16, spec=0.35)
    m_tongue = make_mat('TongueWet', (0.88, 0.28, 0.34), r=0.22, coat=0.38, sub=0.26, spec=0.45)

    eye_base_rot = fwd.to_track_quat('Z', 'Y').to_euler()
    r_eye = float(HERO_LM['eye_r']) * H
    eye_x = float(HERO_LM['eye_x'])
    eye_y_center = eye_surf_yf - 0.56 * r_eye

    eyes, lids = {}, {}
    for s_name, sgn in (('L', 1.0), ('R', -1.0)):
        loc = pos_x * (cx + sgn * eye_x * H) + fwd * eye_y_center + Vector((0, 0, z_eye))
        bpy.ops.mesh.primitive_uv_sphere_add(segments=36, ring_count=24, radius=1.0)
        eo = bpy.context.active_object; eo.name = f'Eye3D_{s_name}'
        eo.scale = (r_eye, r_eye, r_eye)
        # Map front hemisphere (+Z pole facing camera) directly onto IrisUV [0..1]
        me_e = eo.data
        uv_l = me_e.uv_layers.new(name='IrisUV').data
        for poly in me_e.polygons:
            poly.use_smooth = True
            for li in poly.loop_indices:
                vco = me_e.vertices[me_e.loops[li].vertex_index].co
                # Slightly tighten iris projection (0.56 -> clear balanced Pixar brown iris size!)
                uv_l[li].uv = (0.5 + vco.x * 0.50, 0.5 + vco.y * 0.50)
        eo.location = loc
        eo.rotation_euler = eye_base_rot
        eo.data.materials.append(m_eye)
        base.parent_to_head_bone(eo, arm)
        eyes[s_name] = (eo, eo.location.copy(), eo.rotation_euler.copy())

        # Upper Eyelid hemispherical cap with crisp dark lashline rim
        bpy.ops.mesh.primitive_uv_sphere_add(segments=28, ring_count=18, radius=1.046 * r_eye)
        lo = bpy.context.active_object; lo.name = f'Lid3D_{s_name}'
        lo.data.materials.append(m_lid); lo.data.materials.append(m_lash)
        bm = bmesh.new(); bm.from_mesh(lo.data)
        bmesh.ops.bisect_plane(bm, geom=bm.verts[:]+bm.edges[:]+bm.faces[:],
                               plane_co=(0, 0, 0), plane_no=(0, -1, 0), clear_outer=True)
        bmesh.ops.bisect_plane(bm, geom=bm.verts[:]+bm.edges[:]+bm.faces[:],
                               plane_co=(0, 0, 0), plane_no=(0, -0.15, -0.989), clear_outer=True)
        bmesh.ops.recalc_face_normals(bm, faces=bm.faces[:])
        for bf in bm.faces:
            c = bf.calc_center_median()
            bf.material_index = 1 if (c.y < 0.24 * r_eye and c.z > 0.14 * r_eye) else 0
            bf.smooth = True
        bm.to_mesh(lo.data); bm.free()
        lo.location = loc; lo.rotation_euler = eye_base_rot
        base.parent_to_head_bone(lo, arm)
        lids[s_name] = (lo, lo.location.copy(), lo.rotation_euler.copy())

        # Lower Eyelid rising smoothly on blink
        bpy.ops.mesh.primitive_uv_sphere_add(segments=28, ring_count=18, radius=1.038 * r_eye)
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
        lo_b.location = loc; lo_b.rotation_euler = eye_base_rot
        base.parent_to_head_bone(lo_b, arm)
        lids[f'{s_name}_lo'] = (lo_b, lo_b.location.copy(), lo_b.rotation_euler.copy())

    # 2. REAL SCULPTED MOUTH (base.obj arches & gums) + dynamic articulated tongue
    up_res, lo_res = (None, None)
    if mouth_obj_path and os.path.exists(mouth_obj_path):
        up_res, lo_res = _load_and_fit_mouth_obj(mouth_obj_path, arm, fwd, pos_x, lm, m_teeth, m_gums, m_tongue)

    if up_res is None or lo_res is None:
        print("Falling back to procedural teeth rows.")
        def build_fb(name, is_upper):
            bpy.ops.mesh.primitive_cube_add(size=1.0)
            root_t = bpy.context.active_object; root_t.name = name
            bm = bmesh.new()
            z_t = z_lip + (0.005 * H if is_upper else -0.005 * H)
            for k in range(8):
                frac = (k - 3.5) / 3.5
                ang = frac * 0.85
                c = pos_x * (cx + math.sin(ang) * 0.038 * H) + fwd * (lip_surf_yf - 0.032 * H - (1.0 - math.cos(ang)) * 0.022 * H) + Vector((0, 0, z_t))
                bmesh.ops.create_cube(bm, size=1.0, matrix=Matrix.Translation(c) @ Matrix.Diagonal((0.009 * H, 0.005 * H, 0.009 * H, 1.0)))
            bm.to_mesh(root_t.data); bm.free()
            for f in root_t.data.polygons: f.use_smooth = True
            root_t.data.materials.append(m_teeth)
            inv_p = base.parent_to_head_bone(root_t, arm)
            return root_t, root_t.location.copy(), inv_p
        up_res = build_fb('UpperTeeth3D', True)
        lo_res = build_fb('LowerTeeth3D', False)

    # Articulated smooth pink licking tongue seated FLUSH & dead-center on lower dental bed
    bpy.ops.mesh.primitive_uv_sphere_add(segments=26, ring_count=16, radius=1.0)
    tongue = bpy.context.active_object; tongue.name = 'Tongue3D'
    tongue.scale = (0.0185 * H, 0.030 * H, 0.0082 * H)
    tongue.location = pos_x * cx + fwd * (lip_surf_yf - 0.044 * H) + Vector((0, 0, z_lip - 0.016 * H))
    for p in tongue.data.polygons: p.use_smooth = True
    tongue.data.materials.append(m_tongue)
    tg_inv_p = base.parent_to_head_bone(tongue, arm)

    # Smooth velvet dark burgundy oral cavity back wall hiding all stretched inner mesh edges cleanly!
    m_throat = make_mat('ThroatVelvet', (0.040, 0.004, 0.008), r=0.92, spec=0.02)
    bpy.ops.mesh.primitive_uv_sphere_add(segments=28, ring_count=16, radius=1.0)
    throat = bpy.context.active_object; throat.name = 'OralBackdrop3D'
    throat.scale = (0.048 * H, 0.024 * H, 0.038 * H)
    throat.location = pos_x * cx + fwd * (lip_surf_yf - 0.068 * H) + Vector((0, 0, z_lip - 0.018 * H))
    for p in throat.data.polygons: p.use_smooth = True
    throat.data.materials.append(m_throat)
    base.parent_to_head_bone(throat, arm)

    # 3. REAL FITTED SUNGLASSES (lod (1).fbx) — Deep Charcoal Matte Frame + Glossy Dark Tinted Lenses
    glasses_info = None
    if sunglasses_fbx_path and os.path.exists(sunglasses_fbx_path):
        glasses_info = _load_and_fit_sunglasses(sunglasses_fbx_path, arm, fwd, pos_x, lm)

    return {
        'eyes': eyes, 'lids': lids, 'eye_base_rot': eye_base_rot,
        'up_teeth': up_res,
        'lo_teeth': lo_res,
        'tongue': (tongue, tongue.location.copy(), tongue.scale.copy(), tg_inv_p),
        'throat': throat,
        'glasses': glasses_info,
    }


def _load_and_fit_sunglasses(fbx_path, arm, fwd, pos_x, lm):
    """Import lod (1).fbx sunglasses, auto-orient upright facing +fwd, fit across temples/ears, apply frame + smoky glass tint."""
    before = set(bpy.data.objects)
    bpy.ops.import_scene.fbx(filepath=fbx_path)
    new_meshes = [o for o in bpy.data.objects if o not in before and o.type == 'MESH']
    if not new_meshes:
        return None
    # Pick crisp ~25k-vert LOD2 mesh (sharp bevels, super fast render)
    keep = next((m for m in new_meshes if 'model.002' in m.name or 'LOD2' in m.name),
                min(new_meshes, key=lambda o: abs(len(o.data.vertices) - 25000)))
    for m in new_meshes:
        if m != keep:
            bpy.data.objects.remove(m, do_unlink=True)
    # Remove any empty non-mesh extras imported
    for o in list(bpy.data.objects):
        if o not in before and o != keep and o.type != 'ARMATURE':
            bpy.data.objects.remove(o, do_unlink=True)

    keep.name = 'Sunglasses3D'
    bpy.ops.object.select_all(action='DESELECT')
    keep.select_set(True)
    bpy.context.view_layer.objects.active = keep
    bpy.ops.object.transform_apply(location=True, rotation=True, scale=True)

    verts = [v.co.copy() for v in keep.data.vertices]
    xs = [v.x for v in verts]; ys = [v.y for v in verts]; zs = [v.z for v in verts]
    spans = [(max(xs)-min(xs), 0, min(xs), max(xs)),
             (max(ys)-min(ys), 1, min(ys), max(ys)),
             (max(zs)-min(zs), 2, min(zs), max(zs))]
    spans.sort(reverse=True)
    w_span, w_ax, w_min, w_max = spans[0]
    d_span, d_ax, d_min, d_max = spans[1]
    h_span, h_ax, h_min, h_max = spans[2]
    print(f"Sunglasses raw spans: W(axis {w_ax})={w_span:.3f}, D(axis {d_ax})={d_span:.3f}, H(axis {h_ax})={h_span:.3f}")

    def unit_axis(ax):
        v = Vector((0.0, 0.0, 0.0)); v[ax] = 1.0; return v

    # Along depth axis: thick front lens rim has WAY MORE vertices than temple rear tips!
    d_mid = 0.5 * (d_min + d_max)
    n_pos = sum(1 for v in verts if v[d_ax] > d_mid)
    n_neg = sum(1 for v in verts if v[d_ax] <= d_mid)
    front_sign = 1.0 if n_pos >= n_neg else -1.0

    # Along height axis: far temple ear-hooks curve DOWNWARD (-up) relative to the main front rim!
    far_verts = [v for v in verts if (v[d_ax] - d_mid) * front_sign < -0.35 * d_span]
    near_verts = [v for v in verts if (v[d_ax] - d_mid) * front_sign > 0.30 * d_span]
    h_far_avg = sum(v[h_ax] for v in far_verts) / max(1, len(far_verts))
    h_near_avg = sum(v[h_ax] for v in near_verts) / max(1, len(near_verts))
    # Hook bends DOWN -> far average is lower along UP axis -> if h_far_avg < h_near_avg then +h_ax is UP
    up_sign = 1.0 if h_far_avg <= h_near_avg else -1.0

    src_d = unit_axis(d_ax) * front_sign
    src_h = unit_axis(h_ax) * up_sign
    src_w = src_d.cross(src_h).normalized()
    up_w = Vector((0.0, 0.0, 1.0))
    dst_w = fwd.cross(up_w).normalized()
    M_src = Matrix((src_w, src_d, src_h)).transposed()
    M_dst = Matrix((dst_w, fwd, up_w)).transposed()
    R_fit = M_dst @ M_src.inverted()

    H, cx, z_eye = lm['H'], lm['cx'], lm['z_eye']
    eye_surf_yf, nose_yf, ear_half_w = lm['eye_surf_yf'], lm['nose_yf'], lm['ear_half_w']
    # Scale width to snugly clear the ears/temples just like reference #2!
    target_w = max(2.0 * ear_half_w * 0.94, 0.255 * H)
    sc = target_w / max(w_span, 1e-4)

    # Center rim horizontally at cx, vertically centered on eyes, front rim slightly ahead of nose bridge
    rim_c_d = (d_max if front_sign > 0 else d_min)
    c_src = Vector((0.0, 0.0, 0.0))
    c_src[w_ax] = 0.5 * (w_min + w_max)
    c_src[d_ax] = rim_c_d
    c_src[h_ax] = 0.5 * (h_min + h_max)

    front_target = pos_x * cx + fwd * (max(eye_surf_yf, nose_yf) + 0.012 * H) + Vector((0, 0, z_eye - 0.002 * H))

    bm = bmesh.new()
    bm.from_mesh(keep.data)
    for v in bm.verts:
        p_local = (v.co - c_src) * sc
        v.co = front_target + (R_fit @ p_local)

    # Dual materials: 0 = deep jet-black matte-satin acetate frame, 1 = smoky translucent glass lenses (eyes show cleanly!)
    m_frame = bpy.data.materials.new('GlassesFrameMat'); m_frame.use_nodes = True
    bf = m_frame.node_tree.nodes.get('Principled BSDF')
    bf.inputs['Base Color'].default_value = (0.005, 0.005, 0.006, 1.0)
    bf.inputs['Roughness'].default_value = 0.42
    if 'Coat Weight' in bf.inputs: bf.inputs['Coat Weight'].default_value = 0.08
    if 'Specular IOR Level' in bf.inputs: bf.inputs['Specular IOR Level'].default_value = 0.28

    m_lens = bpy.data.materials.new('GlassesLensTint'); m_lens.use_nodes = True
    bl = m_lens.node_tree.nodes.get('Principled BSDF')
    bl.inputs['Base Color'].default_value = (0.008, 0.009, 0.012, 1.0)
    bl.inputs['Roughness'].default_value = 0.04
    if 'Coat Weight' in bl.inputs: bl.inputs['Coat Weight'].default_value = 1.0
    if 'Coat Roughness' in bl.inputs: bl.inputs['Coat Roughness'].default_value = 0.03
    if 'Specular IOR Level' in bl.inputs: bl.inputs['Specular IOR Level'].default_value = 0.68
    if 'Alpha' in bl.inputs: bl.inputs['Alpha'].default_value = 0.96

    # Classify lens faces inside left/right openings near front rim
    half_h = 0.5 * h_span * sc
    lens_faces = 0
    for f in bm.faces:
        fc = f.calc_center_median()
        rel = fc - front_target
        lat = abs(rel.dot(pos_x)) / target_w
        dz = abs(rel.z) / max(half_h, 1e-5)
        df = rel.dot(fwd) / max(d_span * sc, 1e-5)
        if df > -0.18 and 0.075 < lat < 0.435 and dz < 0.72 and abs(f.normal.dot(fwd)) > 0.60:
            f.material_index = 1
            lens_faces += 1
        else:
            f.material_index = 0
        f.smooth = True

    bmesh.ops.recalc_face_normals(bm, faces=bm.faces[:])
    bm.to_mesh(keep.data)
    bm.free()

    keep.data.materials.clear()
    keep.data.materials.append(m_frame)
    keep.data.materials.append(m_lens)
    # CRITICAL: move object origin from floor (0,0,0) to sunglasses center so tilt/roll NEVER swings off head!
    bpy.ops.object.select_all(action='DESELECT')
    keep.select_set(True)
    bpy.context.view_layer.objects.active = keep
    bpy.ops.object.origin_set(type='ORIGIN_GEOMETRY', center='BOUNDS')
    inv_p = base.parent_to_head_bone(keep, arm)
    print(f"Fitted Sunglasses3D: target_w={target_w/H:.4f}H lens_faces={lens_faces}/{len(keep.data.polygons)} origin={tuple(round(x,3) for x in keep.location)}")
    return (keep, keep.location.copy(), keep.rotation_euler.copy(), inv_p)


class PunjabiAnimator(base.RigAnimator):
    """Enhanced RigAnimator with natural relaxed standing pose, sunglasses bounce & Talking-Tom detailed comedy."""

    def cleanup_scene_animation(self):
        super().cleanup_scene_animation()
        gl = self.organs.get('glasses')
        if gl is not None:
            go, gloc, grot, _ = gl
            if go.animation_data:
                go.animation_data_clear()
            go.location = gloc.copy()
            go.rotation_euler = grot.copy()
        th = self.organs.get('throat')
        if th is not None:
            if th.animation_data:
                th.animation_data_clear()
            th.hide_render = True

    def key_neutral(self, frame):
        """Natural relaxed standing pose matching user reference (arms hanging comfortably at sides, subtle bend)."""
        super().key_neutral(frame)
        # Drop both arms from wide 30-deg A-pose naturally down alongside thighs with slight breathing clearance
        for side in ('L', 'R'):
            self.anim_arm(side, frame, up_tilt=0.0, fwd_tilt=0.04, out_tilt=-0.46, elbow_flex=0.12, hand_in=0.16)

    def key_face(self, frame, jaw=0.0, blink=0.0, puff=0.0, belly=0.0, look_x=0.0, look_y=0.0, tongue_out=0.0, tongue_up=0.0, tongue_x=0.0):
        super().key_face(frame, jaw=jaw, blink=blink, puff=puff, belly=belly,
                         look_x=look_x, look_y=look_y, tongue_out=tongue_out,
                         tongue_up=tongue_up, tongue_x=tongue_x)
        # Keep teeth, tongue & velvet throat backdrop 100% hidden when lips are closed
        hide_mouth = (jaw < 0.08 and tongue_out < 0.08)
        for k in ('up_teeth', 'lo_teeth', 'tongue'):
            obj = self.organs[k][0]
            obj.hide_render = hide_mouth
            obj.keyframe_insert('hide_render', frame=frame)
        th = self.organs.get('throat')
        if th is not None:
            th.hide_render = hide_mouth
            th.keyframe_insert('hide_render', frame=frame)
        # Seat gleaming teeth & tongue symmetrically inside smooth oval cavity
        up_t, up_loc0, up_inv_p = self.organs['up_teeth']
        up_delta_w = Vector((0, 0, -0.010 * self.H * jaw)) + self.fwd * (0.018 * self.H * jaw)
        up_t.location = up_loc0 + (up_inv_p @ up_delta_w)
        up_t.keyframe_insert('location', frame=frame)
        lo_t, lo_loc0, lo_inv_p = self.organs['lo_teeth']
        lo_delta_w = Vector((0, 0, -0.025 * self.H * jaw)) + self.fwd * (0.014 * self.H * jaw)
        lo_t.location = lo_loc0 + (lo_inv_p @ lo_delta_w)
        lo_t.keyframe_insert('location', frame=frame)
        tg, tg_loc0, tg_sc0, tg_inv_p = self.organs['tongue']
        tg_delta_w = (
            Vector((0, 0, (-0.016 * jaw + 0.008 * tongue_up) * self.H))
            + self.fwd * ((0.012 * jaw + 0.032 * tongue_out) * self.H)
            + self.cam_right * (0.008 * tongue_x * self.H)
        )
        tg.location = tg_loc0 + (tg_inv_p @ tg_delta_w)
        tg.keyframe_insert('location', frame=frame)

    def key_glasses(self, frame, down=0.0, fwd_off=0.0, tilt_roll=0.0, tilt_pitch=0.0):
        gl = self.organs.get('glasses')
        if gl is None:
            return
        go, gloc0, grot0, inv_p = gl
        dw = Vector((0, 0, -down * self.H)) + self.fwd * (fwd_off * self.H)
        go.location = gloc0 + (inv_p @ dw)
        R = grot0.to_matrix() @ Matrix.Rotation(tilt_roll, 3, 'Y') @ Matrix.Rotation(tilt_pitch, 3, 'X')
        go.rotation_euler = R.to_euler()
        go.keyframe_insert('location', frame=frame)
        go.keyframe_insert('rotation_euler', frame=frame)

    def build_talk(self, max_jaw, bounce):
        """Expressive Punjabi groove talk from natural relaxed stance with rhythmic lip sync & glasses bounce."""
        for f in range(1, 18):
            t = (f - 1) / 16.0
            s = math.sin(t * math.pi)
            s2 = math.sin(t * 2.0 * math.pi)
            self.key_neutral(f)
            self.key_bone('hips', f, base.axis_rot(self.fwd, 0.025 * s2))
            self.key_bone('chest', f, base.axis_rot(self.pos_x, 0.045 * s) @ base.axis_rot(self.up, 0.04 * s2))
            self.key_bone('head', f, base.axis_rot(self.pos_x, -0.09 * s) @ base.axis_rot(self.up, bounce * 1.15 * s) @ base.axis_rot(self.fwd, bounce * 0.55 * s2))
            if f in (4, 8, 12, 15):
                self.anim_arm('R', f, fwd_tilt=0.45 * s, out_tilt=-0.10, elbow_flex=0.72 * s)
                self.anim_arm('L', f, fwd_tilt=0.22 * s, out_tilt=-0.28, elbow_flex=0.35 * s)
            jaw_w = max_jaw * (0.28 + 0.72 * abs(math.sin(t * 2.4 * math.pi)))
            self.key_face(f, jaw=jaw_w, tongue_out=0.18 * s, blink=0.95 if f == 9 else 0.0)
            self.key_glasses(f, down=0.002 * s, tilt_roll=0.018 * s2)

    def build_05_french_sandwich(self):
        """Talking-Tom detailed burger comedy: eager big bite -> accidentally CHOMPS OWN HAND -> shakes hand OWW! -> blows fingers -> happy chew!"""
        H, fwd, cam_right, up = self.H, self.fwd, self.cam_right, self.up
        self.key_neutral(1); self.reset_face(1)

        # 1. Lift burger excitedly with both hands straight toward open mouth
        for f, up_t, fw_t, jw, ly in (
            (1,  0.18, 0.70, 0.22, -0.35),
            (8,  0.40, 0.85, 0.65, -0.18),
            (12, 0.58, 0.90, 0.90, -0.05),
        ):
            self.key_neutral(f)
            self.key_bone('spine', f, base.axis_rot(self.pos_x, 0.08))
            self.anim_arm('L', f, up_tilt=up_t, fwd_tilt=fw_t, out_tilt=-0.06, elbow_flex=1.02)
            self.anim_arm('R', f, up_tilt=up_t, fwd_tilt=fw_t, out_tilt=-0.06, elbow_flex=1.02)
            self.key_face(f, jaw=jw, look_y=ly)

        # 2. Giant eager CHOMP bite directly into burger (f=17)!
        self.key_neutral(17)
        self.key_bone('spine', 17, base.axis_rot(self.pos_x, -0.18))
        self.key_bone('head', 17, base.axis_rot(self.pos_x, -0.34))
        self.anim_arm('L', 17, up_tilt=0.70, fwd_tilt=0.88, out_tilt=-0.06, elbow_flex=1.08)
        self.anim_arm('R', 17, up_tilt=0.70, fwd_tilt=0.88, out_tilt=-0.06, elbow_flex=1.08)
        self.key_face(17, jaw=1.0)
        self.key_glasses(17, down=0.005, tilt_pitch=-0.05)

        # 3. OH NO!! Accidentally bites his own RIGHT hand/fingers (f=20..24)!
        for f, yaw, roll, blk, jw in (
            (20, -0.14,  0.14, 0.95, 0.14),
            (22,  0.22, -0.18, 0.10, 0.20),
            (24, -0.24,  0.20, 0.92, 0.16),
        ):
            self.key_neutral(f)
            self.key_bone('spine', f, base.axis_rot(self.pos_x, -0.12) @ base.axis_rot(self.fwd, roll * 0.5))
            self.key_bone('head', f, base.axis_rot(up, yaw) @ base.axis_rot(self.fwd, roll) @ base.axis_rot(self.pos_x, -0.22))
            # Right hand jammed RIGHT AT mouth level while left hand flinches outward in panic!
            self.anim_arm('R', f, up_tilt=1.08, fwd_tilt=0.96, out_tilt=-0.20, elbow_flex=1.35)
            self.anim_arm('L', f, up_tilt=0.25, fwd_tilt=0.45, out_tilt=0.18, elbow_flex=0.68)
            self.key_face(f, jaw=jw, blink=blk, puff=0.30, look_x=yaw * 1.4)
            self.key_glasses(f, down=0.012, tilt_roll=-roll * 0.9)

        # 4. Yanks bitten right hand out & FRANTICALLY SHAKES wrist in front of face shouting "OWW!" (f=27..38)
        for f, shk, yaw, jw in (
            (27,  0.42, -0.12, 0.88),
            (30, -0.45,  0.14, 0.92),
            (33,  0.42, -0.10, 0.85),
            (36, -0.35,  0.10, 0.72),
        ):
            self.key_neutral(f)
            self.key_bone('spine', f, base.axis_rot(self.pos_x, -0.14) @ base.axis_rot(up, -yaw * 0.5))
            self.key_bone('head', f, base.axis_rot(self.pos_x, -0.16) @ base.axis_rot(up, yaw))
            self.anim_arm('R', f, up_tilt=0.92 + 0.14 * (1 if shk > 0 else -1), fwd_tilt=0.90, out_tilt=0.10 + shk * 0.22, elbow_flex=1.18 + shk * 0.28, hand_up=shk * 0.85)
            self.anim_arm('L', f, up_tilt=0.18, fwd_tilt=0.38, out_tilt=-0.22, elbow_flex=0.52)
            self.key_face(f, jaw=jw, blink=0.45 if f in (27, 33) else 0.08, look_x=0.25 if shk > 0 else -0.25)
            self.key_glasses(f, down=0.010, tilt_roll=shk * 0.25)

        # 5. Blows cool air onto his hurt right fingers (f=40..50)
        for f, pu in ((41, 0.95), (45, 0.45), (49, 0.92)):
            self.key_neutral(f)
            self.key_bone('spine', f, base.axis_rot(self.pos_x, 0.08))
            self.key_bone('head', f, base.axis_rot(self.pos_x, 0.10) @ base.axis_rot(up, -0.10))
            self.anim_arm('R', f, up_tilt=0.96, fwd_tilt=0.96, out_tilt=-0.16, elbow_flex=1.30)
            self.key_face(f, jaw=0.08, puff=pu, blink=0.22, look_y=-0.15)
            self.key_glasses(f, down=0.004, tilt_roll=0.0)

        # 6. Satisfied yummy chew + happy tummy pat (f=54..63)
        for f, jaw, pu, blk in ((55, 0.0, 0.55, 0.0), (59, 0.26, 0.22, 0.28), (63, 0.0, 0.42, 0.0)):
            self.key_neutral(f)
            self.key_bone('head', f, base.axis_rot(self.pos_x, 0.08 * math.sin(f)) @ base.axis_rot(self.fwd, 0.07 * math.cos(f)))
            self.anim_arm('L', f, fwd_tilt=0.72, out_tilt=-0.12, elbow_flex=0.92)
            self.key_face(f, jaw=jaw, puff=pu, blink=blk)
        self.key_neutral(69); self.reset_face(69); self.key_glasses(69)

        # ---- Reuse Gourmet AI-Textured Layered Sesame Burger Prop ----
        m_bun = base.make_ai_prop_mat('BurgerBunAI', 'tex_burger_bun.jpg', roughness=0.46, bump_str=0.28, scale=1.5)
        m_pat = base.make_ai_prop_mat('BurgerPattyAI', 'tex_burger_patty.jpg', roughness=0.52, bump_str=0.38, scale=1.6)
        m_chz = base.make_ai_prop_mat('BurgerCheeseAI', 'tex_cheese.jpg', roughness=0.28, bump_str=0.06, sub=0.10, scale=1.5, sat=1.18)
        m_let = base.make_ai_prop_mat('BurgerLettuceAI', 'tex_lettuce.jpg', roughness=0.36, bump_str=0.22, sub=0.14, scale=1.6, sat=1.22)
        m_tom = base.make_ai_prop_mat('BurgerTomatoAI', 'tex_tomato_slice.jpg', roughness=0.18, bump_str=0.10, coat=0.45, scale=1.0, use_uv=True, sat=1.18)

        burg_root = self.track(bpy.data.objects.new('BurgerRoot', None))
        bpy.context.scene.collection.objects.link(burg_root)
        R_b = 0.068 * H

        def build_burger(prefix, is_bitten):
            objs = []
            bm_top = bmesh.new(); bmesh.ops.create_uvsphere(bm_top, u_segments=32, v_segments=16, radius=R_b)
            for v in bm_top.verts: v.co.z = max(0.0, v.co.z) * 0.56
            tb = self.make_bmesh_obj(f'{prefix}Top', bm_top, m_bun, parent=burg_root); tb.location = (0, 0, 0.020 * H); objs.append(tb)
            bm_lt = bmesh.new(); n_ang = 40; cv = bm_lt.verts.new((0, 0, 0))
            in_r = [bm_lt.verts.new((R_b*0.55*math.cos(2*math.pi*i/n_ang), R_b*0.55*math.sin(2*math.pi*i/n_ang), 0.002*H)) for i in range(n_ang)]
            out_r = [bm_lt.verts.new((R_b*(1.08+0.12*math.sin(6*2*math.pi*i/n_ang))*math.cos(2*math.pi*i/n_ang),
                                      R_b*(1.08+0.12*math.sin(6*2*math.pi*i/n_ang))*math.sin(2*math.pi*i/n_ang),
                                      0.008*H*math.sin(9*2*math.pi*i/n_ang))) for i in range(n_ang)]
            for i in range(n_ang):
                ni = (i + 1) % n_ang
                bm_lt.faces.new((cv, in_r[i], in_r[ni])); bm_lt.faces.new((in_r[i], out_r[i], out_r[ni], in_r[ni]))
            bmesh.ops.solidify(bm_lt, geom=bm_lt.faces[:], thickness=0.003 * H)
            lb = self.make_bmesh_obj(f'{prefix}Let', bm_lt, m_let, parent=burg_root); lb.location = (0, 0, 0.015 * H); objs.append(lb)
            for ti, (tx, ty) in enumerate(((-0.022*H, -0.024*H), (0.024*H, 0.020*H))):
                bm_tm = bmesh.new(); uv_t = bm_tm.loops.layers.uv.new('UVMap'); r_tm = R_b * 0.72
                tr = [bm_tm.verts.new((r_tm*math.cos(2*math.pi*k/24), r_tm*math.sin(2*math.pi*k/24), 0.005*H)) for k in range(24)]
                br = [bm_tm.verts.new((r_tm*math.cos(2*math.pi*k/24), r_tm*math.sin(2*math.pi*k/24), -0.005*H)) for k in range(24)]
                ft = bm_tm.faces.new(tr); fb = bm_tm.faces.new(list(reversed(br)))
                for lp in list(ft.loops) + list(fb.loops):
                    lp[uv_t].uv = (0.5 + lp.vert.co.x / (2.05 * r_tm), 0.5 + lp.vert.co.y / (2.05 * r_tm))
                for k in range(24):
                    nk = (k + 1) % 24
                    fs = bm_tm.faces.new((br[k], br[nk], tr[nk], tr[k]))
                    for lp in fs.loops: lp[uv_t].uv = (0.04, 0.5)
                tm_o = self.make_bmesh_obj(f'{prefix}Tom{ti}', bm_tm, m_tom, parent=burg_root); tm_o.location = (tx, ty, 0.011 * H); objs.append(tm_o)
            bm_cz = bmesh.new(); g_ret = bmesh.ops.create_grid(bm_cz, x_segments=6, y_segments=6, size=R_b*0.90)
            for v in g_ret['verts']:
                d = max(abs(v.co.x), abs(v.co.y)) / (R_b * 0.90)
                if d > 0.72: v.co.z -= (d - 0.72) * 0.036 * H
            bmesh.ops.solidify(bm_cz, geom=bm_cz.faces[:], thickness=0.005 * H)
            cz_o = self.make_bmesh_obj(f'{prefix}Chz', bm_cz, m_chz, parent=burg_root); cz_o.location = (0, 0, 0.004 * H); cz_o.rotation_euler = (0, 0, math.radians(38)); objs.append(cz_o)
            bm_pt = bmesh.new(); bmesh.ops.create_icosphere(bm_pt, subdivisions=3, radius=R_b*0.98)
            for v in bm_pt.verts: v.co.z *= 0.22
            pt_o = self.make_bmesh_obj(f'{prefix}Pat', bm_pt, m_pat, parent=burg_root); pt_o.location = (0, 0, -0.010 * H); objs.append(pt_o)
            bm_bt = bmesh.new(); bmesh.ops.create_uvsphere(bm_bt, u_segments=24, v_segments=10, radius=R_b*0.94)
            for v in bm_bt.verts: v.co.z = min(0.0, v.co.z) * 0.28 + 0.004 * H * (1.0 if v.co.z > 0 else 0.0)
            bt_o = self.make_bmesh_obj(f'{prefix}Bot', bm_bt, m_bun, parent=burg_root); bt_o.location = (0, 0, -0.022 * H); objs.append(bt_o)
            if is_bitten:
                for ob in objs:
                    bm_c = bmesh.new(); bm_c.from_mesh(ob.data)
                    bmesh.ops.bisect_plane(bm_c, geom=bm_c.verts[:]+bm_c.edges[:]+bm_c.faces[:],
                                           plane_co=(0, 0.018*H - ob.location.y, 0), plane_no=(0, -1, 0), clear_inner=True)
                    bm_c.to_mesh(ob.data); bm_c.free()
            return objs

        whole_p = build_burger('BurgW_', False)
        bitten_p = build_burger('BurgB_', True)
        self.key_visibility(whole_p, [(1, 16)])
        self.key_visibility(bitten_p, [(17, 19)])
        for f, m_mix, sc, rot_b in (
            (1,  0.00, 1.00, (0.30, 0.0, 0.0)),
            (8,  0.30, 1.00, (0.40, 0.0, 0.0)),
            (12, 0.62, 0.98, (0.46, 0.0, 0.0)),
            (17, 1.00, 0.88, (0.28, 0.0, 0.0)),
            (19, 1.02, 0.25, (0.34, 0.0, 0.0)),
        ):
            p_l = self.hand_pos('L', f); p_r = self.hand_pos('R', f)
            hp = 0.5 * (p_l + p_r) + fwd * (0.072 * H) + Vector((0, 0, 0.012 * H))
            mp = self.mouth_pos(f, fwd_off=0.014 if m_mix < 0.9 else -0.016, up_off=-0.018)
            burg_root.location = hp.lerp(mp, min(1.0, m_mix))
            burg_root.rotation_euler = rot_b; burg_root.scale = (sc, sc, sc)
            burg_root.keyframe_insert('location', frame=f)
            burg_root.keyframe_insert('rotation_euler', frame=f)
            burg_root.keyframe_insert('scale', frame=f)

    def build_22_watermelon(self):
        """Talking-Tom detailed watermelon: gulp whole -> big belly pat -> PTOO! PTOO! spits 10 glossy black seeds in 2 comedic bursts!"""
        H, z_min, fwd, cam_right, up = self.H, self.z_min, self.fwd, self.cam_right, self.up
        self.key_neutral(1); self.reset_face(1); self.key_root(1)

        # 1. Lift watermelon up to mouth
        for f, up_t, jw in ((1, 0.24, 0.0), (12, 0.44, 0.38), (18, 0.64, 0.80)):
            self.key_neutral(f)
            self.anim_arm('L', f, up_tilt=up_t, fwd_tilt=0.88, out_tilt=0.06, elbow_flex=0.92)
            self.anim_arm('R', f, up_tilt=up_t, fwd_tilt=0.88, out_tilt=0.06, elbow_flex=0.92)
            self.key_face(f, jaw=jw, look_y=-0.30)

        # 2. Whole gulp!
        self.key_neutral(23)
        self.key_bone('spine', 23, base.axis_rot(self.pos_x, -0.22))
        self.key_bone('head', 23, base.axis_rot(self.pos_x, -0.44))
        self.anim_arm('L', 23, up_tilt=0.82, fwd_tilt=0.86, out_tilt=0.08, elbow_flex=0.98)
        self.anim_arm('R', 23, up_tilt=0.82, fwd_tilt=0.86, out_tilt=0.08, elbow_flex=0.98)
        self.key_face(23, jaw=1.0)

        # 3. Big belly pat satisfaction
        for f in (30, 35):
            self.key_neutral(f)
            self.key_bone('head', f, base.axis_rot(self.pos_x, 0.08))
            self.anim_arm('L', f, fwd_tilt=0.68, out_tilt=-0.04, elbow_flex=0.90)
            self.anim_arm('R', f, fwd_tilt=0.68, out_tilt=-0.04, elbow_flex=0.90)
            self.key_face(f, belly=1.0, jaw=0.04, puff=0.25, blink=0.22 if f == 35 else 0.0)

        # 4. Inhale puff anticipation -> 2 comedic SEED-SPITTING bursts ("PTOO! PTOO!")!
        self.key_neutral(39)
        self.key_bone('spine', 39, base.axis_rot(self.pos_x, -0.14))
        self.key_bone('head', 39, base.axis_rot(self.pos_x, -0.22))
        self.key_face(39, belly=1.0, puff=1.0, jaw=0.04, blink=0.45)

        for f, pitch_h, yaw_h, jw, t_o, pu in (
            (43,  0.18, -0.10, 0.56, 0.65, 0.15),
            (46,  0.22,  0.08, 0.68, 0.85, 0.10),
            (49, -0.10,  0.00, 0.10, 0.05, 0.95),
            (53,  0.20,  0.12, 0.62, 0.78, 0.12),
            (56,  0.24, -0.10, 0.72, 0.88, 0.08),
            (60,  0.08,  0.00, 0.16, 0.10, 0.25),
        ):
            self.key_neutral(f)
            self.key_bone('spine', f, base.axis_rot(self.pos_x, pitch_h * 0.55) @ base.axis_rot(up, yaw_h * 0.5))
            self.key_bone('head', f, base.axis_rot(self.pos_x, pitch_h) @ base.axis_rot(up, yaw_h))
            self.anim_arm('L', f, up_tilt=0.08, fwd_tilt=0.18, out_tilt=-0.36, elbow_flex=0.36)
            self.anim_arm('R', f, up_tilt=0.08, fwd_tilt=0.18, out_tilt=-0.36, elbow_flex=0.36)
            self.key_face(f, belly=1.0, jaw=jw, tongue_out=t_o, puff=pu, blink=0.35 if jw > 0.5 else 0.0)
            self.key_glasses(f, down=0.008 if jw > 0.5 else 0.0, tilt_pitch=pitch_h * 0.25)

        # 5. Wipe mouth with back of hand + hiccup hop deflate!
        for f, tilt_a in ((68, 0.55), (78, 0.25)):
            self.key_neutral(f)
            self.key_bone('head', f, base.axis_rot(self.pos_x, 0.06))
            self.anim_arm('R', f, up_tilt=tilt_a, fwd_tilt=0.86, out_tilt=-0.10, elbow_flex=1.18)
            self.key_face(f, belly=0.90, jaw=0.12, blink=0.25 if f == 68 else 0.0)
        self.key_root(84, loc=(0, 0, 0))
        self.key_neutral(92); self.key_root(92, loc=(0, 0, 0.14 * H)); self.key_face(92, belly=0.20, jaw=0.72, blink=0.40)
        self.key_neutral(102); self.key_root(102); self.reset_face(102)
        self.key_neutral(113); self.reset_face(113); self.key_root(113); self.key_glasses(113)

        # ---- AI-Textured Oval Ribbed Watermelon + Dried Stem Vine ----
        m_mel = base.make_ai_prop_mat('WatermelonRindAI', 'tex_watermelon_rind.jpg', roughness=0.22, bump_str=0.22, coat=0.35, scale=1.0, use_uv=True, sat=1.18, val=0.95, spec=0.38)
        m_vine = base.make_mat('MelonStem', (0.28, 0.22, 0.08), r=0.72)
        m_seed = base.make_mat('WatermelonSeed', (0.015, 0.012, 0.010), r=0.14, coat=0.85, spec=0.65)

        mel_root = self.track(bpy.data.objects.new('MelonRoot', None))
        bpy.context.scene.collection.objects.link(mel_root)
        bm_m = bmesh.new(); uv_m = bm_m.loops.layers.uv.new('UVMap')
        nr, ns = 24, 36; m_rings = []
        for ir in range(1, nr - 1):
            phi = (ir / (nr - 1)) * math.pi; z_u = -math.cos(phi); r_lat = math.sin(phi); rv = []
            for k in range(ns):
                th = (k / ns) * 2.0 * math.pi; lobe = 1.0 + 0.022 * math.cos(10 * th)
                rv.append((bm_m.verts.new((z_u*0.132*H, r_lat*0.092*H*lobe*math.cos(th), r_lat*0.092*H*lobe*math.sin(th))), k/ns, ir/(nr-1)))
            m_rings.append(rv)
        for ir in range(len(m_rings) - 1):
            for k in range(ns):
                nk = (k + 1) % ns
                v00, u00, w00 = m_rings[ir][k]; v01, u01, w01 = m_rings[ir][nk]
                v11, u11, w11 = m_rings[ir+1][nk]; v10, u10, w10 = m_rings[ir+1][k]
                if nk == 0: u01 = 1.0; u11 = 1.0
                fb = bm_m.faces.new((v00, v01, v11, v10))
                fb.loops[0][uv_m].uv = (u00*2.0, w00); fb.loops[1][uv_m].uv = (u01*2.0, w01)
                fb.loops[2][uv_m].uv = (u11*2.0, w11); fb.loops[3][uv_m].uv = (u10*2.0, w10)
        pole_l = bm_m.verts.new((-0.132*H, 0.0, 0.0)); pole_r = bm_m.verts.new((0.132*H, 0.0, 0.0))
        for k in range(ns):
            nk = (k + 1) % ns
            fpl = bm_m.faces.new((pole_l, m_rings[0][nk][0], m_rings[0][k][0]))
            for lp in fpl.loops: lp[uv_m].uv = (k/ns*2.0, 0.0)
            fpr = bm_m.faces.new((pole_r, m_rings[-1][k][0], m_rings[-1][nk][0]))
            for lp in fpr.loops: lp[uv_m].uv = (k/ns*2.0, 1.0)
        mel = self.make_bmesh_obj('WatermelonMesh', bm_m, m_mel, parent=mel_root)
        bpy.ops.mesh.primitive_cylinder_add(vertices=10, radius=0.007*H, depth=0.028*H)
        st_m = self.track(bpy.context.active_object); st_m.data.materials.append(m_vine)
        st_m.parent = mel_root; st_m.location = (-0.138*H, 0, 0.006*H); st_m.rotation_euler = (0.0, 1.35, 0.0)
        for p in st_m.data.polygons: p.use_smooth = True

        for f, m_mix, sc in ((1, 0.0, 1.0), (12, 0.35, 1.0), (18, 0.72, 0.94), (23, 1.00, 0.62), (26, 1.00, 0.18)):
            p_l = self.hand_pos('L', f); p_r = self.hand_pos('R', f)
            hp = 0.5 * (p_l + p_r) + fwd * (0.095 * H) + Vector((0, 0, 0.018 * H))
            mp = self.mouth_pos(f, fwd_off=0.026 if m_mix < 0.9 else -0.020, up_off=-0.012)
            mel_root.location = hp.lerp(mp, m_mix); mel_root.scale = (sc, sc, sc)
            mel_root.keyframe_insert('location', frame=f); mel_root.keyframe_insert('scale', frame=f)
        self.key_visibility([mel, st_m], [(1, 26)])

        # ---- 10 Glossy Black Teardrop Watermelon Seeds spraying forward & DOWN cleanly below sunglasses! ----
        seed_specs = [
            # (start_frame, end_frame, side_vel, fwd_dist, lift_h)
            (41, 50, -0.34, 0.88, -0.02),
            (42, 51,  0.28, 0.94, -0.04),
            (43, 52, -0.10, 1.05,  0.00),
            (43, 52,  0.38, 0.84, -0.06),
            (44, 53, -0.24, 0.96, -0.05),
            (51, 60,  0.32, 0.96, -0.02),
            (52, 61, -0.36, 0.88, -0.04),
            (53, 62,  0.08, 1.08,  0.00),
            (53, 62, -0.22, 0.92, -0.06),
            (54, 63,  0.30, 0.98, -0.05),
        ]
        for idx, (fs, fe, sv, fd, lh) in enumerate(seed_specs):
            bm_sd = bmesh.new()
            bmesh.ops.create_uvsphere(bm_sd, u_segments=12, v_segments=10, radius=0.018 * H)
            for v in bm_sd.verts:
                v.co.x *= 0.62
                v.co.y *= 1.48 if v.co.y > 0 else 0.92
                v.co.z *= 0.36
            sd = self.make_bmesh_obj(f'MelonSeed_{idx}', bm_sd, m_seed, smooth=True)
            m0 = self.mouth_pos(fs, fwd_off=0.075, up_off=-0.036)
            mid_f = (fs + fe) // 2
            p_mid = m0 + fwd * (fd * 0.56 * H) + cam_right * (sv * 0.58 * H) + up * (lh * H)
            p_end = m0 + fwd * (fd * H) + cam_right * (sv * H) - up * (0.48 * H)
            sd.location = m0; sd.rotation_euler = (0.0, 0.0, 0.0)
            sd.keyframe_insert('location', frame=fs); sd.keyframe_insert('rotation_euler', frame=fs)
            sd.location = p_mid; sd.rotation_euler = (2.8, 1.9 * (1 if idx % 2 else -1), 1.4)
            sd.keyframe_insert('location', frame=mid_f); sd.keyframe_insert('rotation_euler', frame=mid_f)
            sd.location = p_end; sd.rotation_euler = (6.0, 4.2, 3.0)
            sd.keyframe_insert('location', frame=fe); sd.keyframe_insert('rotation_euler', frame=fe)
            self.key_visibility([sd], [(fs, fe)])

    def build_03_chilli(self):
        super().build_03_chilli()
        self.key_glasses(1, down=0.0, tilt_pitch=0.0)
        self.key_glasses(30, down=0.016, fwd_off=0.006, tilt_pitch=0.08)
        self.key_glasses(46, down=0.020, fwd_off=0.008, tilt_pitch=0.10, tilt_roll=-0.06)
        self.key_glasses(80, down=0.020, fwd_off=0.008, tilt_pitch=0.10, tilt_roll=0.08)
        self.key_glasses(112, down=0.012, fwd_off=0.004, tilt_pitch=0.05)
        self.key_glasses(125, down=0.0, fwd_off=0.0, tilt_pitch=0.0, tilt_roll=0.0)

    def build_12_poke_head(self):
        super().build_12_poke_head()
        self.key_glasses(1, tilt_roll=0.0)
        self.key_glasses(4, down=0.010, tilt_roll=-0.18, tilt_pitch=0.06)
        self.key_glasses(8, down=0.012, tilt_roll=0.22, tilt_pitch=-0.04)
        self.key_glasses(12, down=0.006, tilt_roll=-0.10)
        self.key_glasses(22, down=0.0, tilt_roll=0.0, tilt_pitch=0.0)

    def build_13_poke_knockout(self):
        super().build_13_poke_knockout()
        self.key_glasses(1, tilt_roll=0.0)
        self.key_glasses(7, down=0.010, tilt_roll=0.22, tilt_pitch=0.08)
        self.key_glasses(28, down=0.012, tilt_roll=-0.26, tilt_pitch=0.10)
        self.key_glasses(56, down=0.012, tilt_roll=-0.26, tilt_pitch=0.10)
        self.key_glasses(70, down=0.008, tilt_roll=0.12)
        self.key_glasses(83, down=0.0, tilt_roll=0.0, tilt_pitch=0.0)

    def render_lookdev(self, out_dir):
        os.makedirs(out_dir, exist_ok=True)
        sc = bpy.context.scene
        cam = sc.camera
        orig_loc, orig_rot, orig_lens = cam.location.copy(), cam.rotation_euler.copy(), cam.data.lens

        def restore_cam():
            cam.location = orig_loc.copy()
            cam.rotation_euler = orig_rot.copy()
            cam.data.lens = orig_lens

        def set_cam(pos, tgt, lens=35.0):
            cam.location = pos
            cam.rotation_euler = (tgt - pos).normalized().to_track_quat('-Z', 'Y').to_euler()
            cam.data.lens = lens

        def snap(builder, fr_list, prefix):
            self.cleanup_scene_animation()
            sc.frame_start = 1; sc.frame_end = max(fr_list) + 10
            builder()
            for fr in fr_list:
                sc.frame_set(fr)
                sc.render.filepath = os.path.join(out_dir, f'{prefix}_{fr:04d}.png' if len(fr_list) > 1 else f'{prefix}.png')
                bpy.ops.render.render(write_still=True)

        H, z_min, fwd, cam_right = self.H, self.z_min, self.fwd, self.cam_right
        head_tgt = Vector((0, 0, z_min + 0.74 * H))

        self.cleanup_scene_animation(); self.key_neutral(1); self.key_face(1); sc.frame_set(1)
        sc.render.filepath = os.path.join(out_dir, 'lookdev_01_front.png'); bpy.ops.render.render(write_still=True)

        set_cam(head_tgt + fwd * (0.62 * H) + cam_right * (0.04 * H), head_tgt, lens=50.0)
        sc.render.filepath = os.path.join(out_dir, 'lookdev_02_face_closeup.png'); bpy.ops.render.render(write_still=True)

        set_cam(head_tgt + fwd * (0.58 * H) + cam_right * (0.55 * H) + Vector((0, 0, 0.05 * H)), head_tgt, lens=45.0)
        sc.render.filepath = os.path.join(out_dir, 'lookdev_03_side_3q.png'); bpy.ops.render.render(write_still=True)

        self.cleanup_scene_animation(); self.key_neutral(1)
        self.key_face(1, jaw=1.0, tongue_out=0.42, look_x=-0.25); self.key_glasses(1, down=0.008)
        sc.frame_set(1)
        set_cam(head_tgt + fwd * (0.60 * H) - Vector((0, 0, 0.03 * H)), head_tgt - Vector((0, 0, 0.03 * H)), lens=50.0)
        sc.render.filepath = os.path.join(out_dir, 'lookdev_04_mouth_open.png'); bpy.ops.render.render(write_still=True)

        body_tgt = Vector((0, 0, z_min + 0.56 * H))
        self.cleanup_scene_animation(); self.key_neutral(1); sc.frame_set(1)
        set_cam(body_tgt - fwd * (1.38 * H) + Vector((0, 0, 0.06 * H)), body_tgt, lens=35.0)
        sc.render.filepath = os.path.join(out_dir, 'lookdev_05_back.png'); bpy.ops.render.render(write_still=True)

        restore_cam()
        snap(self.build_05_french_sandwich, [17, 21, 30], 'lookdev_06_burger')
        snap(self.build_22_watermelon, [23, 46, 56], 'lookdev_07_melon')
        snap(self.build_03_chilli, [24, 46], 'lookdev_08_chilli')
        snap(self.build_07_ice_cream, [18], 'lookdev_09_icecream')
        snap(self.build_02_cake, [32], 'lookdev_10_cake')
        snap(self.build_13_poke_knockout, [42], 'lookdev_11_knockout')


def setup_punjabi_camera_lights(fwd, cam_right, z_min, H):
    """Rich cinematic Pixar studio lighting with deep blacks, warm golden skin & AgX contrast."""
    sc = bpy.context.scene
    cam_d = bpy.data.cameras.new('Cam'); cam_d.lens = 35.0
    cam_o = bpy.data.objects.new('Cam', cam_d); sc.collection.objects.link(cam_o)
    cam_pos = Vector((0, 0, z_min + 0.58 * H)) + fwd * (1.42 * H)
    cam_tgt = Vector((0, 0, z_min + 0.56 * H))
    cam_o.location = cam_pos
    cam_o.rotation_euler = (cam_tgt - cam_pos).normalized().to_track_quat('-Z', 'Y').to_euler()
    sc.camera = cam_o

    def add_area(nm, loc, e, col, sz, tgt=cam_tgt):
        ld = bpy.data.lights.new(nm, type='AREA'); ld.energy = e; ld.color = col; ld.size = sz
        lo = bpy.data.objects.new(nm, ld); sc.collection.objects.link(lo)
        lo.location = loc; lo.rotation_euler = (tgt - loc).normalized().to_track_quat('-Z', 'Y').to_euler()

    head_tgt = Vector((0, 0, z_min + 0.74 * H))
    add_area('KeyWarm', cam_pos + cam_right * (1.05 * H) + Vector((0, 0, 0.95 * H)), 96.0 * H * H, (1.0, 0.91, 0.78), 1.3 * H)
    add_area('FillCool', cam_pos - cam_right * (1.25 * H) + Vector((0, 0, 0.45 * H)), 32.0 * H * H, (0.76, 0.86, 1.0), 1.9 * H)
    add_area('RimGolden', -fwd * (1.10 * H) - cam_right * (0.35 * H) + Vector((0, 0, 1.55 * H)), 72.0 * H * H, (1.0, 0.82, 0.54), 1.3 * H, tgt=head_tgt)
    add_area('GlintTop', cam_pos - cam_right * (0.55 * H) + Vector((0, 0, 0.85 * H)), 18.0 * H * H, (0.95, 0.97, 1.0), 0.7 * H, tgt=head_tgt)

    w = bpy.data.worlds.new('World'); sc.world = w; w.use_nodes = True
    bg = w.node_tree.nodes.get('Background')
    bg.inputs['Color'].default_value = (0.14, 0.12, 0.10, 1.0); bg.inputs['Strength'].default_value = 0.42

    # Crisp Blender 4.2 AgX look for deep jet-black hair/beard/shades & punchy shirt colors
    try:
        sc.view_settings.view_transform = 'AgX'
        sc.view_settings.look = 'AgX - Medium High Contrast'
        sc.view_settings.exposure = -0.15
    except Exception:
        pass


def main():
    argv = sys.argv[sys.argv.index('--') + 1:]
    ap = argparse.ArgumentParser()
    ap.add_argument('--fbx', required=True)
    ap.add_argument('--sunglasses', default='')
    ap.add_argument('--mouth-obj', default='')
    ap.add_argument('--front-tex', required=True)
    ap.add_argument('--back-tex', required=True)
    ap.add_argument('--eyeball-tex', required=True)
    ap.add_argument('--out', required=True)
    ap.add_argument('--config', default='')
    ap.add_argument('--mode', choices=('lookdev', 'render'), default='lookdev')
    ap.add_argument('--clips', default='')
    ap.add_argument('--samples', type=int, default=12)
    args = ap.parse_args(argv)

    if args.config and os.path.exists(args.config):
        with open(args.config, 'r', encoding='utf-8') as cf:
            cfg = json.load(cf)
        HERO_LM.update(cfg.get('landmarks', {}))
        base.HERO_LM.update(HERO_LM)
        print(f"Loaded hero landmarks from {args.config}: eye_h={HERO_LM['eye_h']}, lip_h={HERO_LM['lip_h']}")

    base.clear_scene()
    bpy.ops.import_scene.fbx(filepath=args.fbx)
    arm, mesh_obj = find_rig_hd()
    if arm.animation_data:
        arm.animation_data_clear()

    fwd, cam_right, pos_x, up = base.detect_axes(arm)
    lm = measure_character_landmarks(mesh_obj, fwd, pos_x)
    lip_side = sculpt_chibi_mouth_and_sockets(mesh_obj, fwd, pos_x, lm)
    clean_weights_punjabi(mesh_obj, arm, fwd, pos_x, lm['z_min'], lm['H'], lm['cx'])
    mat, chili_val = setup_punjabi_materials(mesh_obj, fwd, pos_x, lm['z_min'], lm['H'], lm['cx'], args.front_tex, args.back_tex, lip_surf_yf=lm['lip_surf_yf'])
    add_chibi_shape_keys(mesh_obj, fwd, pos_x, lm, lip_side)
    organs = build_punjabi_organs_and_glasses(arm, fwd, pos_x, lm, args.eyeball_tex, args.sunglasses, args.mouth_obj)

    cs = mesh_obj.modifiers.new('CorrectiveSmooth', 'CORRECTIVE_SMOOTH')
    cs.factor = 0.45; cs.iterations = 5

    setup_punjabi_camera_lights(fwd, cam_right, lm['z_min'], lm['H'])

    bpy.ops.mesh.primitive_plane_add(size=6.0 * lm['H'], location=(0, 0, lm['z_min'] - 0.001))
    sc_plane = bpy.context.active_object; sc_plane.name = 'ShadowCatcherFloor'; sc_plane.is_shadow_catcher = True

    sc = bpy.context.scene; sc.render.engine = 'CYCLES'; sc.cycles.device = 'CPU'
    sc.cycles.samples = args.samples; sc.cycles.use_adaptive_sampling = True; sc.cycles.adaptive_threshold = 0.04
    sc.cycles.use_denoising = True; sc.cycles.denoiser = 'OPENIMAGEDENOISE'; sc.cycles.use_persistent_data = True
    sc.cycles.max_bounces = 4; sc.cycles.diffuse_bounces = 2; sc.cycles.glossy_bounces = 2; sc.cycles.transparent_max_bounces = 4
    sc.render.resolution_x = 682; sc.render.resolution_y = 1024; sc.render.resolution_percentage = 100
    sc.render.image_settings.file_format = 'PNG'; sc.render.image_settings.color_mode = 'RGBA'; sc.render.film_transparent = True

    anim = PunjabiAnimator(arm, mesh_obj, fwd, pos_x, cam_right, up, lm['z_min'], lm['H'], lm['z_lip'], chili_val, organs)
    if args.mode == 'lookdev':
        anim.render_lookdev(args.out)
    else:
        clips = [c.strip() for c in args.clips.split(',') if c.strip()] if args.clips else BASE_CLIPS_23
        for cname in clips:
            anim.render_clip(cname, args.out)


if __name__ == '__main__':
    main()
