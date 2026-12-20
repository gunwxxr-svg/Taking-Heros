# Talking Heros — 2-Minute Next Character Swap Guide

Is repo me poora 3D animation rig + prop library + Android game engine **modular** banaya gaya hai taaki agla character sirf **2 minute setup + 10-12 minute cloud render** me build ho jaaye.

## Required Inputs (Bas 3 Files)
1. **Rigged Humanoid FBX** (`new_hero_rigged.fbx` — Mixamo bone names: `hips`, `spine`, `head`, `upperArm.L/R`, `lowerArm.L/R`, `hand.L/R`, `upperLeg.L/R`, `lowerLeg.L/R`, `foot.L/R`)
2. **Front AI Texture PNG** (`tex_front.png`, 1024x1024)
3. **Back AI Texture PNG** (`tex_back.png`, 1024x1024)

## Step-by-Step (Total ~2 Min Active Work + ~12 Min Cloud Render)
1. **Auto-generate `heroes/<hero_id>/hero.json` & inspect landmarks**:
   ```bash
   python3 scripts/setup_new_hero.py \
     --hero hero2 \
     --name "Captain X" \
     --fbx /path/to/hero2_rigged.fbx \
     --front /path/to/hero2_front.png \
     --back /path/to/hero2_back.png
   ```
   Ye automatically face skin color (`eyelid_skin_rgb`) aur lip seam height (`lip_h`) detect karke `heroes/hero2/hero.json` save karta hai.
2. **Commit & push `heroes/hero2/hero.json`**, phir 30-second **LookDev** test run karein:
   ```bash
   GH_TOKEN="<token>" python3 scripts/setup_new_hero.py \
     --hero hero2 --name "Captain X" \
     --fbx /path/to/hero2_rigged.fbx \
     --front /path/to/hero2_front.png \
     --back /path/to/hero2_back.png \
     --upload-and-dispatch lookdev
   ```
3. **LookDev verify karke Full 8-Shard Render (`1,219` frames in ~8-10 min)** chalaye:
   GitHub Actions -> `Render Chai Wala` workflow me `mode: render_all` aur `hero_id: hero2` run karein, aur Android workflow se signed APK + Play Store AAB build karein!
