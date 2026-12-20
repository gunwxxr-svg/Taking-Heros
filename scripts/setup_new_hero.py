#!/usr/bin/env python3
"""
2-Minute Hero Onboarding Tool for Talking Heros (com.x.talkingheros)
Generates a character profile under heroes/<hero_id>/hero.json, auto-samples linear skin tone
for eyelids from the front character texture, optionally uploads assets to GitHub Releases,
and triggers GitHub Actions LookDev / 8-Shard Full Render (10-12 min cloud pipeline).
"""
import argparse
import json
import os
import subprocess
import urllib.request
from PIL import Image


def sample_cheek_linear_rgb(front_png_path: str):
    """Estimate eyelid skin RGB (linear space) from forehead/cheek zone of front texture."""
    im = Image.open(front_png_path).convert('RGB')
    w, h = im.size
    samples = []
    # Front texture mapping puts head center near x=0.50w, forehead/cheek around y=0.22..0.26h
    for x_f, y_f in ((0.44, 0.25), (0.56, 0.25), (0.48, 0.21)):
        cx, cy = int(x_f * w), int(y_f * h)
        for dx in range(-4, 5):
            for dy in range(-4, 5):
                r, g, b = im.getpixel((min(w - 1, max(0, cx + dx)), min(h - 1, max(0, cy + dy))))
                if r > 60 and g > 40:
                    samples.append((r, g, b))
    if not samples:
        return [0.50, 0.29, 0.22]
    mr = sum(p[0] for p in samples) / (len(samples) * 255.0)
    mg = sum(p[1] for p in samples) / (len(samples) * 255.0)
    mb = sum(p[2] for p in samples) / (len(samples) * 255.0)
    # Convert sRGB -> linear Blender color
    return [round(mr ** 2.2, 3), round(mg ** 2.2, 3), round(mb ** 2.2, 3)]


def detect_lip_crease_h(front_png_path: str):
    """Find darkest horizontal lip seam near face centerline in front texture."""
    im = Image.open(front_png_path).convert('RGB')
    w, h = im.size
    x = w // 2
    y0, y1 = int(0.25 * h), int(0.30 * h)
    best_y = min(
        range(y0, y1),
        key=lambda yy: sum(im.getpixel((x, yy)))
    )
    v = 1.0 - (best_y / float(h))
    h_world = 0.5 + (v - 0.5) / 0.88
    return round(h_world, 4)


def gh_api(url: str, token: str, method: str = 'GET', data=None, content_type='application/json'):
    hdr = {
        'Authorization': f'Bearer {token}',
        'Accept': 'application/vnd.github+json',
        'User-Agent': 'TalkingHeros-SetupWizard',
    }
    if content_type:
        hdr['Content-Type'] = content_type
    req = urllib.request.Request(url, data=data, headers=hdr, method=method)
    with urllib.request.urlopen(req) as resp:
        raw = resp.read().decode('utf-8') if resp.length != 0 else ''
        return resp.status, (json.loads(raw) if raw.strip() else {})


def upload_release_assets(repo: str, tag: str, token: str, files: dict):
    try:
        _, rel = gh_api(f'https://api.github.com/repos/{repo}/releases/tags/{tag}', token)
    except Exception:
        _, rel = gh_api(
            f'https://api.github.com/repos/{repo}/releases',
            token,
            method='POST',
            data=json.dumps({'tag_name': tag, 'name': f'Hero Seed Assets ({tag})'}).encode(),
        )
    upload_base = rel['upload_url'].split('{')[0]
    existing = {a['name']: a['id'] for a in rel.get('assets', [])}
    for name, fpath in files.items():
        if name in existing:
            gh_api(f'https://api.github.com/repos/{repo}/releases/assets/{existing[name]}', token, method='DELETE')
        with open(fpath, 'rb') as fp:
            blob = fp.read()
        status, _ = gh_api(f'{upload_base}?name={name}', token, method='POST', data=blob, content_type='application/octet-stream')
        print(f'Uploaded {name} -> HTTP {status}')


def main():
    ap = argparse.ArgumentParser(description='Fast 2-minute setup for adding or swapping a Talking Heros character')
    ap.add_argument('--hero', required=True, help='Hero ID slug, e.g. neta_ji or captain_x')
    ap.add_argument('--name', required=True, help='Display name shown in UI/settings')
    ap.add_argument('--fbx', required=True, help='Path to rigged humanoid .fbx (Mixamo-compatible bone names)')
    ap.add_argument('--front', required=True, help='Path to 1024x1024 front AI orthographic texture PNG')
    ap.add_argument('--back', required=True, help='Path to 1024x1024 back AI orthographic texture PNG')
    ap.add_argument('--pitch', type=float, default=6.0, help='Default SoundTouch voice pitch semitones')
    ap.add_argument('--rate', type=float, default=15.0, help='Default SoundTouch voice rate pct')
    ap.add_argument('--eye-h', type=float, default=0.838, help='Normalized eye height (0..1 of character height)')
    ap.add_argument('--lip-h', type=float, default=0.0, help='Normalized lip seam height (0 = auto-detect)')
    ap.add_argument('--upload-and-dispatch', choices=('', 'lookdev', 'render_all'), default='')
    ap.add_argument('--token', default=os.environ.get('GH_TOKEN', ''))
    args = ap.parse_args()

    lip_h = args.lip_h if args.lip_h > 0 else detect_lip_crease_h(args.front)
    skin_rgb = sample_cheek_linear_rgb(args.front)

    cfg = {
        'hero_id': args.hero,
        'display_name': args.name,
        'app_name': 'Talking Heros',
        'company_name': 'X LLC',
        'package_id': 'com.x.talkingheros',
        'voice_pitch_semitones': args.pitch,
        'voice_rate_pct': args.rate,
        'landmarks': {
            'eye_h': args.eye_h,
            'eye_x': 0.049,
            'eye_y_fwd': 0.0595,
            'eye_r': 0.0185,
            'eyelid_skin_rgb': skin_rgb,
            'lip_h': lip_h,
            'mouth_w': 0.043,
            'mouth_yf_min': 0.072,
            'belly_h': 0.42,
            'head_mask_h': 0.69,
            'eye_rough_h_min': 0.815,
            'eye_rough_h_max': 0.858,
            'sleeve_h_min': 0.42,
            'sleeve_h_max': 0.62,
        },
        'clips': 25,
        'total_frames': 1219,
    }

    hero_dir = os.path.join('heroes', args.hero)
    os.makedirs(hero_dir, exist_ok=True)
    out_json = os.path.join(hero_dir, 'hero.json')
    with open(out_json, 'w', encoding='utf-8') as f:
        json.dump(cfg, f, indent=2)
    print(f'Wrote {out_json} (lip_h={lip_h}, eyelid_skin_rgb={skin_rgb})')

    if args.upload_and_dispatch:
        if not args.token:
            raise SystemExit('Provide --token or GH_TOKEN to upload & dispatch to GitHub Actions')
        repo = subprocess.check_output(['git', 'config', '--get', 'remote.origin.url']).decode().strip().split('github.com/')[-1].removesuffix('.git')
        tag = f'seed-assets-{args.hero}'
        upload_release_assets(repo, tag, args.token, {
            f'{args.hero}_rigged.fbx': args.fbx,
            'tex_front_dilated.png': args.front,
            'tex_back_dilated.png': args.back,
        })
        st, _ = gh_api(
            f'https://api.github.com/repos/{repo}/actions/workflows/render-chaiwala.yml/dispatches',
            args.token,
            method='POST',
            data=json.dumps({'ref': 'main', 'inputs': {'mode': args.upload_and_dispatch, 'samples': '8', 'hero_id': args.hero}}).encode(),
        )
        print(f'Dispatched render-chaiwala.yml (mode={args.upload_and_dispatch}, hero_id={args.hero}) -> HTTP {st}')


if __name__ == '__main__':
    main()
