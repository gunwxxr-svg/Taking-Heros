package com.x.talkingheros.engine;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/**
 * Thread-safe lightweight particle overlay for touch sparkles, comic fart cloud puffs,
 * and glass scratch highlights synced identically between screen View and MP4 video recorder.
 */
public final class OverlayEffectsView extends View {

    private static final class Particle {
        float xNorm, yNorm, vxNorm, vyNorm, radiusFrac, alpha;
        int color;
        long startMs, durationMs;
        int kind; // 0=sparkle, 1=fart, 2=scratchLine
        float angleDeg;
    }

    private final List<Particle> particles = new ArrayList<>();
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Random random = new Random();
    private long scratchUntilMs = 0L;

    public OverlayEffectsView(Context context) {
        super(context);
    }

    public OverlayEffectsView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void triggerFood(HeroAction foodAction, long durationMs) {
        // 3D Blender props already render natively in HeroStageView frames.
    }

    public void triggerKnockout(long durationMs) {
        // 3D golden spinning stars already render natively in HeroStageView knockout frames.
    }

    public void triggerFart() {
        long now = SystemClock.uptimeMillis();
        synchronized (particles) {
            for (int i = 0; i < 12; i++) {
                Particle p = new Particle();
                p.kind = 1;
                p.xNorm = 0.44f + random.nextFloat() * 0.14f;
                p.yNorm = 0.68f + random.nextFloat() * 0.08f;
                p.vxNorm = (random.nextFloat() - 0.5f) * 0.28f;
                p.vyNorm = -0.08f - random.nextFloat() * 0.14f;
                p.radiusFrac = 0.032f + random.nextFloat() * 0.035f;
                p.color = Color.argb(175, 118, 175, 62);
                p.alpha = 0.80f;
                p.startMs = now + i * 28L;
                p.durationMs = 1150L + random.nextInt(350);
                particles.add(p);
            }
        }
        postInvalidateOnAnimation();
    }

    public void triggerScratch(long durationMs) {
        long now = SystemClock.uptimeMillis();
        scratchUntilMs = now + Math.max(1200L, durationMs);
        synchronized (particles) {
            for (int i = 0; i < 4; i++) {
                Particle p = new Particle();
                p.kind = 2;
                p.xNorm = 0.34f + i * 0.095f;
                p.yNorm = 0.34f + (i % 2) * 0.04f;
                p.radiusFrac = 0.36f;
                p.color = Color.argb(215, 240, 248, 255);
                p.alpha = 0.90f;
                p.startMs = now + 900L + i * 90L;
                p.durationMs = Math.max(1800L, durationMs - 900L);
                p.angleDeg = -8f + i * 4.5f;
                particles.add(p);
            }
        }
        postInvalidateOnAnimation();
    }

    public void triggerStrokeSparkles(float screenX, float screenY) {
        long now = SystemClock.uptimeMillis();
        float w = Math.max(1f, getWidth());
        float h = Math.max(1f, getHeight());
        synchronized (particles) {
            for (int i = 0; i < 3; i++) {
                Particle p = new Particle();
                p.kind = 0;
                p.xNorm = (screenX / w) + (random.nextFloat() - 0.5f) * 0.03f;
                p.yNorm = (screenY / h) + (random.nextFloat() - 0.5f) * 0.02f;
                p.vxNorm = (random.nextFloat() - 0.5f) * 0.14f;
                p.vyNorm = -0.10f - random.nextFloat() * 0.14f;
                p.radiusFrac = 0.011f + random.nextFloat() * 0.012f;
                p.color = (i % 2 == 0) ? Color.rgb(255, 224, 92) : Color.rgb(255, 165, 58);
                p.alpha = 0.95f;
                p.startMs = now;
                p.durationMs = 580L;
                particles.add(p);
            }
        }
        postInvalidateOnAnimation();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        boolean active = renderEffects(canvas, getWidth(), getHeight());
        if (active) {
            postInvalidateOnAnimation();
        }
    }

    public void drawForRecorder(Canvas canvas, int dstW, int dstH) {
        renderEffects(canvas, dstW, dstH);
    }

    private boolean renderEffects(Canvas canvas, int w, int h) {
        if (canvas == null || w <= 0 || h <= 0) return false;
        long now = SystemClock.uptimeMillis();
        boolean anyActive = now < scratchUntilMs;
        synchronized (particles) {
            Iterator<Particle> it = particles.iterator();
            while (it.hasNext()) {
                Particle p = it.next();
                if (now < p.startMs) {
                    anyActive = true;
                    continue;
                }
                long elapsed = now - p.startMs;
                if (elapsed >= p.durationMs) {
                    it.remove();
                    continue;
                }
                anyActive = true;
                float t = elapsed / (float) p.durationMs;
                float fade = (t < 0.15f) ? (t / 0.15f) : (1f - (t - 0.15f) / 0.85f);
                fade = Math.max(0f, Math.min(1f, fade));

                if (p.kind == 2) {
                    // Translucent glassy claw scratch streak
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeCap(Paint.Cap.ROUND);
                    paint.setStrokeWidth(Math.max(3f, w * 0.008f));
                    paint.setColor(p.color);
                    paint.setAlpha((int) (210 * p.alpha * fade));
                    float sx = p.xNorm * w;
                    float sy = p.yNorm * h;
                    float len = p.radiusFrac * h * Math.min(1f, elapsed / 240f);
                    double rad = Math.toRadians(p.angleDeg);
                    float ex = sx + (float) Math.sin(rad) * len;
                    float ey = sy + (float) Math.cos(rad) * len;
                    canvas.drawLine(sx, sy, ex, ey, paint);
                    paint.setStyle(Paint.Style.FILL);
                } else {
                    float sec = elapsed / 1000f;
                    float cx = (p.xNorm + p.vxNorm * sec) * w;
                    float cy = (p.yNorm + p.vyNorm * sec) * h;
                    float rad = p.radiusFrac * w * (p.kind == 1 ? (1f + t * 0.9f) : (1f - t * 0.4f));
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(p.color);
                    paint.setAlpha((int) (255 * p.alpha * fade));
                    canvas.drawCircle(cx, cy, rad, paint);
                }
            }
        }
        return anyActive;
    }
}
