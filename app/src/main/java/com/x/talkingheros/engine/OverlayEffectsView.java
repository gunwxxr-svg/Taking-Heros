package com.x.talkingheros.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;

import com.x.talkingheros.R;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/**
 * 2D Foreground effects overlay: flying food props, chilli fire puffs,
 * fart clouds, screen claw scratches, pet sparkles, and knockout dizzy stars.
 */
public final class OverlayEffectsView extends View {

    private static final class Particle {
        float x, y, vx, vy, size, life, maxLife;
        int color;
        int kind; // 0=circle puff, 1=star/sparkle, 2=heart
    }

    private final List<Particle> particles = new ArrayList<>();
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Random random = new Random();

    private Bitmap activeFoodBmp;
    private long foodStartMs;
    private long foodDurationMs;

    private long scratchStartMs;
    private long scratchDurationMs;

    private long koStartMs;
    private long koDurationMs;

    private long chilliStartMs;
    private long chilliDurationMs;

    public OverlayEffectsView(Context context) {
        super(context);
    }

    public OverlayEffectsView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void triggerFood(HeroAction foodAction, long durationMs) {
        int resId = switch (foodAction) {
            case CHILLI -> R.drawable.food_pepper;
            case SANDWICH -> R.drawable.food_sandwich;
            case MILK -> R.drawable.food_milk;
            case CAKE -> R.drawable.food_cake;
            case ICE_CREAM -> R.drawable.food_icecream;
            case WATERMELON -> R.drawable.food_watermelon;
            default -> 0;
        };
        if (resId != 0) {
            activeFoodBmp = BitmapFactory.decodeResource(getResources(), resId);
            foodStartMs = SystemClock.uptimeMillis();
            foodDurationMs = Math.min(1350L, durationMs / 2L);
            if (foodAction == HeroAction.CHILLI) {
                chilliStartMs = foodStartMs + 750L;
                chilliDurationMs = Math.max(900L, durationMs - 900L);
            }
            invalidate();
        }
    }

    public void triggerFart() {
        float cx = getWidth() * 0.50f;
        float cy = getHeight() * 0.62f;
        for (int i = 0; i < 16; i++) {
            Particle p = new Particle();
            p.x = cx + (random.nextFloat() - 0.5f) * 60f;
            p.y = cy + (random.nextFloat() - 0.5f) * 30f;
            p.vx = (random.nextFloat() - 0.5f) * 4.5f;
            p.vy = -2.0f - random.nextFloat() * 3.5f;
            p.size = 26f + random.nextFloat() * 34f;
            p.maxLife = 900f + random.nextFloat() * 600f;
            p.life = p.maxLife;
            p.color = Color.rgb(125 + random.nextInt(40), 195 + random.nextInt(45), 60);
            p.kind = 0;
            particles.add(p);
        }
        invalidate();
    }

    public void triggerScratch(long durationMs) {
        scratchStartMs = SystemClock.uptimeMillis();
        scratchDurationMs = Math.max(1800L, durationMs);
        invalidate();
    }

    public void triggerKnockout(long durationMs) {
        koStartMs = SystemClock.uptimeMillis();
        koDurationMs = durationMs;
        invalidate();
    }

    public void triggerStrokeSparkles(float screenX, float screenY) {
        for (int i = 0; i < 4; i++) {
            Particle p = new Particle();
            p.x = screenX + (random.nextFloat() - 0.5f) * 50f;
            p.y = screenY + (random.nextFloat() - 0.5f) * 40f;
            p.vx = (random.nextFloat() - 0.5f) * 2.4f;
            p.vy = -2.8f - random.nextFloat() * 2.2f;
            p.size = 16f + random.nextFloat() * 14f;
            p.maxLife = 750f;
            p.life = p.maxLife;
            p.color = (i % 2 == 0) ? Color.rgb(255, 105, 145) : Color.rgb(255, 215, 70);
            p.kind = (i % 2 == 0) ? 2 : 1;
            particles.add(p);
        }
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        long now = SystemClock.uptimeMillis();
        boolean keepAnimating = false;
        int w = getWidth();
        int h = getHeight();
        if (w <= 0 || h <= 0) return;

        // 1. Flying food item into mouth
        if (activeFoodBmp != null) {
            long el = now - foodStartMs;
            if (el < foodDurationMs) {
                keepAnimating = true;
                float t = el / (float) foodDurationMs;
                float sx = w * 0.80f, sy = h * 0.78f;
                float mx = w * 0.50f, my = h * 0.34f;
                float cx = sx + (mx - sx) * t;
                float cy = sy + (my - sy) * t - (float) Math.sin(t * Math.PI) * (h * 0.16f);
                float sz = w * 0.22f * (1.0f - t * 0.65f);
                paint.setAlpha((int) (255 * Math.min(1f, (1f - t) * 2.5f)));
                RectF dst = new RectF(cx - sz * 0.5f, cy - sz * 0.5f, cx + sz * 0.5f, cy + sz * 0.5f);
                canvas.drawBitmap(activeFoodBmp, null, dst, paint);
                paint.setAlpha(255);
            } else {
                activeFoodBmp = null;
            }
        }

        // 2. Chilli fire breath
        if (chilliDurationMs > 0 && now >= chilliStartMs && now - chilliStartMs < chilliDurationMs) {
            keepAnimating = true;
            if (particles.size() < 40) {
                Particle p = new Particle();
                p.x = w * 0.50f + (random.nextFloat() - 0.5f) * 28f;
                p.y = h * 0.34f + (random.nextFloat() - 0.5f) * 16f;
                p.vx = (random.nextFloat() - 0.5f) * 7.0f;
                p.vy = -1.5f - random.nextFloat() * 4.5f;
                p.size = 20f + random.nextFloat() * 26f;
                p.maxLife = 450f;
                p.life = p.maxLife;
                p.color = random.nextBoolean() ? Color.rgb(255, 110, 20) : Color.rgb(255, 220, 45);
                p.kind = 0;
                particles.add(p);
            }
        }

        // 3. Screen scratch marks
        if (scratchDurationMs > 0 && now - scratchStartMs < scratchDurationMs) {
            keepAnimating = true;
            float t = (now - scratchStartMs) / (float) scratchDurationMs;
            float drawFrac = Math.min(1.0f, t / 0.25f);
            float alpha = (t > 0.65f) ? Math.max(0f, 1.0f - (t - 0.65f) / 0.35f) : 1.0f;
            drawScratchMarks(canvas, w, h, drawFrac, alpha);
        } else {
            scratchDurationMs = 0;
        }

        // 4. Knockout orbiting stars
        if (koDurationMs > 0 && now - koStartMs < koDurationMs) {
            keepAnimating = true;
            float t = (now - koStartMs) / 1000f;
            float cx = w * 0.50f;
            float cy = h * 0.20f;
            paint.setColor(Color.rgb(255, 215, 50));
            for (int i = 0; i < 4; i++) {
                double ang = t * 4.2 + i * (Math.PI / 2.0);
                float sx = cx + (float) Math.cos(ang) * (w * 0.20f);
                float sy = cy + (float) Math.sin(ang) * (h * 0.032f);
                drawStar(canvas, sx, sy, 18f, paint);
            }
        } else {
            koDurationMs = 0;
        }

        // 5. Update & draw particles
        if (!particles.isEmpty()) {
            keepAnimating = true;
            Iterator<Particle> it = particles.iterator();
            while (it.hasNext()) {
                Particle p = it.next();
                p.x += p.vx;
                p.y += p.vy;
                p.life -= 16f;
                if (p.life <= 0f) {
                    it.remove();
                    continue;
                }
                float ratio = p.life / p.maxLife;
                paint.setColor(p.color);
                paint.setAlpha((int) (220 * ratio));
                if (p.kind == 0) {
                    canvas.drawCircle(p.x, p.y, p.size * (1.25f - ratio * 0.4f), paint);
                } else if (p.kind == 1) {
                    drawStar(canvas, p.x, p.y, p.size, paint);
                } else {
                    drawHeart(canvas, p.x, p.y, p.size, paint);
                }
            }
            paint.setAlpha(255);
        }

        if (keepAnimating) {
            postInvalidateOnAnimation();
        }
    }

    private void drawScratchMarks(Canvas canvas, int w, int h, float frac, float alpha) {
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        int a = (int) (235 * alpha);

        float[][] lines = {
                {w * 0.22f, h * 0.20f, w * 0.62f, h * 0.72f},
                {w * 0.38f, h * 0.16f, w * 0.76f, h * 0.68f},
                {w * 0.54f, h * 0.21f, w * 0.86f, h * 0.64f}
        };
        for (float[] l : lines) {
            float ex = l[0] + (l[2] - l[0]) * frac;
            float ey = l[1] + (l[3] - l[1]) * frac;
            paint.setStrokeWidth(22f);
            paint.setColor(Color.argb(a, 50, 15, 10));
            canvas.drawLine(l[0], l[1], ex, ey, paint);
            paint.setStrokeWidth(11f);
            paint.setColor(Color.argb(a, 240, 235, 225));
            canvas.drawLine(l[0], l[1], ex, ey, paint);
        }
        paint.setStyle(Paint.Style.FILL);
    }

    private static void drawStar(Canvas c, float cx, float cy, float r, Paint p) {
        Path path = new Path();
        for (int i = 0; i < 10; i++) {
            double ang = i * Math.PI / 5.0 - Math.PI / 2.0;
            float rad = (i % 2 == 0) ? r : r * 0.45f;
            float px = cx + (float) Math.cos(ang) * rad;
            float py = cy + (float) Math.sin(ang) * rad;
            if (i == 0) path.moveTo(px, py);
            else path.lineTo(px, py);
        }
        path.close();
        c.drawPath(path, p);
    }

    private static void drawHeart(Canvas c, float cx, float cy, float s, Paint p) {
        Path path = new Path();
        path.moveTo(cx, cy + s * 0.45f);
        path.cubicTo(cx - s * 1.1f, cy - s * 0.25f, cx - s * 0.5f, cy - s * 0.95f, cx, cy - s * 0.35f);
        path.cubicTo(cx + s * 0.5f, cy - s * 0.95f, cx + s * 1.1f, cy - s * 0.25f, cx, cy + s * 0.45f);
        c.drawPath(path, p);
    }
}
