package com.x.talkingheros.engine;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/**
 * Interactive OpenGL ES 3.0 character view with body-region tap hit-testing and petting stroke detection.
 */
public final class HeroGLSurfaceView extends GLSurfaceView {

    public interface TouchCallback {
        void onZoneTapped(HeroAction zoneAction);
        void onStroke(float screenX, float screenY);
    }

    private ChaiWalaRenderer renderer;
    private TouchCallback touchCallback;

    private float downX, downY, lastStrokeX, lastStrokeY;
    private boolean dragging = false;
    private final int touchSlop;
    private long lastStrokeEventMs = 0L;

    public HeroGLSurfaceView(Context context) {
        this(context, null);
    }

    public HeroGLSurfaceView(Context context, AttributeSet attrs) {
        super(context, attrs);
        setEGLContextClientVersion(3);
        setEGLConfigChooser(8, 8, 8, 8, 16, 0);
        touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public void initRenderer(ChaiWalaRenderer.ReadyListener readyListener, TouchCallback callback) {
        this.touchCallback = callback;
        this.renderer = new ChaiWalaRenderer(getContext(), readyListener);
        setRenderer(renderer);
        setRenderMode(RENDERMODE_CONTINUOUSLY);
    }

    public ChaiWalaRenderer getHeroRenderer() {
        return renderer;
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (touchCallback == null || getWidth() == 0 || getHeight() == 0) {
            return super.onTouchEvent(event);
        }

        float x = event.getX();
        float y = event.getY();
        float nx = x / getWidth();
        float ny = y / getHeight();

        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                downX = x;
                downY = y;
                lastStrokeX = x;
                lastStrokeY = y;
                dragging = false;
                return true;

            case MotionEvent.ACTION_MOVE:
                float dx = x - downX;
                float dy = y - downY;
                if (!dragging && (dx * dx + dy * dy) > touchSlop * touchSlop) {
                    dragging = true;
                }
                if (dragging && ny >= 0.16f && ny <= 0.68f && nx >= 0.24f && nx <= 0.76f) {
                    long now = System.currentTimeMillis();
                    float stepDist = (float) Math.hypot(x - lastStrokeX, y - lastStrokeY);
                    if (stepDist > 22f && now - lastStrokeEventMs > 180L) {
                        lastStrokeEventMs = now;
                        lastStrokeX = x;
                        lastStrokeY = y;
                        touchCallback.onStroke(x, y);
                    }
                }
                return true;

            case MotionEvent.ACTION_UP:
                if (!dragging && nx >= 0.22f && nx <= 0.78f && ny >= 0.16f && ny <= 0.88f) {
                    HeroAction action;
                    if (ny < 0.42f) {
                        action = HeroAction.POKE_HEAD;
                    } else if (ny < 0.66f) {
                        action = (nx < 0.30f || nx > 0.70f) ? HeroAction.POKE_SIDE : HeroAction.POKE_BELLY;
                    } else {
                        action = (nx < 0.50f) ? HeroAction.POKE_LEFT_FOOT : HeroAction.POKE_RIGHT_FOOT;
                    }
                    touchCallback.onZoneTapped(action);
                }
                dragging = false;
                return true;
        }
        return super.onTouchEvent(event);
    }
}
