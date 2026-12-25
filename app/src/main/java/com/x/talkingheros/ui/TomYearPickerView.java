package com.x.talkingheros.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/**
 * Custom 5-row Talking-style birth-year wheel picker with high-contrast dark ink on warm cream.
 * Completely immune to Android DayNight / OEM Dark-Mode NumberPicker white-on-white issues.
 */
public final class TomYearPickerView extends View {

    public interface OnYearChangedListener {
        void onYearChanged(int yearOrZero);
    }

    private static final int VISIBLE_ROWS = 5;
    private static final int MIN_YEAR = 1940;

    private final List<String> labels = new ArrayList<>();
    private final List<Integer> years = new ArrayList<>();

    private final Paint bgPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint borderPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint highlightPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint dividerPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint fadePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF bounds = new RectF();

    private final OverScroller scroller;
    private final int touchSlop;
    private final int minFlingVel;
    private final int maxFlingVel;
    private VelocityTracker velocityTracker;

    private float rowHeight = 1f;
    private float scrollY = 0f;
    private float downY = 0f;
    private float lastY = 0f;
    private boolean dragging = false;
    private int currentIndex = 0;
    private int lastReportedYear = -1;
    private OnYearChangedListener listener;

    private Typeface wheelTypeface;
    private Shader topFadeShader;
    private Shader bottomFadeShader;

    public TomYearPickerView(Context context) {
        this(context, null);
    }

    public TomYearPickerView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.scroller = new OverScroller(context);
        ViewConfiguration vc = ViewConfiguration.get(context);
        this.touchSlop = vc.getScaledTouchSlop();
        this.minFlingVel = vc.getScaledMinimumFlingVelocity();
        this.maxFlingVel = vc.getScaledMaximumFlingVelocity();

        try {
            wheelTypeface = Typeface.createFromAsset(context.getAssets(), "fonts/ExpresswayCdBold.ttf");
        } catch (Throwable ignored) {
            wheelTypeface = Typeface.DEFAULT_BOLD;
        }

        bgPaint.setColor(Color.parseColor("#FFFDF7"));
        borderPaint.setStyle(Paint.Style.STROKE);
        borderPaint.setColor(Color.parseColor("#C7A77F"));
        borderPaint.setStrokeWidth(dp(2f));

        highlightPaint.setColor(Color.parseColor("#24D4A36A"));
        dividerPaint.setColor(Color.parseColor("#B68E5E"));
        dividerPaint.setStrokeWidth(dp(2f));

        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(wheelTypeface);

        initYearItems();
    }

    private void initYearItems() {
        labels.clear();
        years.clear();
        int maxYear = Calendar.getInstance().get(Calendar.YEAR);
        int blankAfterYear = Math.max(MIN_YEAR + 1, maxYear - 28);
        int blankIdx = 0;

        for (int y = maxYear; y >= MIN_YEAR; y--) {
            if (y == blankAfterYear) {
                blankIdx = labels.size();
                labels.add("--");
                years.add(0);
            }
            labels.add(String.valueOf(y));
            years.add(y);
        }
        currentIndex = blankIdx;
        lastReportedYear = 0;
    }

    public void setOnYearChangedListener(@Nullable OnYearChangedListener listener) {
        this.listener = listener;
        if (listener != null) {
            listener.onYearChanged(getSelectedYearOrZero());
        }
    }

    public int getSelectedYearOrZero() {
        if (currentIndex < 0 || currentIndex >= years.size()) return 0;
        return years.get(currentIndex);
    }

    private float maxScroll() {
        return Math.max(0f, (labels.size() - 1) * rowHeight);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        rowHeight = Math.max(1f, h / (float) VISIBLE_ROWS);
        scrollY = currentIndex * rowHeight;

        float fadeH = rowHeight * 1.15f;
        int creamSolid = Color.parseColor("#F5FFFDF7");
        int creamClear = Color.parseColor("#00FFFDF7");
        topFadeShader = new LinearGradient(0f, 0f, 0f, fadeH, creamSolid, creamClear, Shader.TileMode.CLAMP);
        bottomFadeShader = new LinearGradient(0f, h - fadeH, 0f, h, creamClear, creamSolid, Shader.TileMode.CLAMP);
    }

    @Override
    public void computeScroll() {
        if (scroller.computeScrollOffset()) {
            scrollY = clampScroll(scroller.getCurrY());
            updateIndexFromScroll();
            postInvalidateOnAnimation();
        } else if (!dragging) {
            float target = Math.round(scrollY / rowHeight) * rowHeight;
            if (Math.abs(scrollY - target) > 0.5f) {
                scrollY = clampScroll(target);
                updateIndexFromScroll();
                invalidate();
            }
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int w = getWidth();
        int h = getHeight();
        if (w <= 0 || h <= 0 || labels.isEmpty()) return;

        float pad = dp(1.5f);
        float radius = dp(14f);
        bounds.set(pad, pad, w - pad, h - pad);
        canvas.drawRoundRect(bounds, radius, radius, bgPaint);

        float centerY = h * 0.5f;
        float bandTop = centerY - rowHeight * 0.5f;
        float bandBot = centerY + rowHeight * 0.5f;
        canvas.drawRect(pad, bandTop, w - pad, bandBot, highlightPaint);
        canvas.drawLine(dp(12f), bandTop, w - dp(12f), bandTop, dividerPaint);
        canvas.drawLine(dp(12f), bandBot, w - dp(12f), bandBot, dividerPaint);

        float centerFloat = scrollY / rowHeight;
        int base = (int) Math.floor(centerFloat);
        int from = Math.max(0, base - 3);
        int to = Math.min(labels.size() - 1, base + 3);

        for (int i = from; i <= to; i++) {
            float dist = i - centerFloat;
            float yCenter = centerY + dist * rowHeight;
            float absDist = Math.abs(dist);
            float t = Math.min(1f, absDist / 2.2f);

            float textSp = 27f - 9f * t;
            textPaint.setTextSize(sp(textSp));
            textPaint.setColor(lerpColor(
                    Color.parseColor("#2B2118"),
                    Color.parseColor("#9C8B79"),
                    t));
            int alpha = Math.round(255f * (1f - 0.55f * Math.min(1f, absDist / 2.4f)));
            textPaint.setAlpha(alpha);

            Paint.FontMetrics fm = textPaint.getFontMetrics();
            float baseline = yCenter - (fm.ascent + fm.descent) * 0.5f;
            canvas.drawText(labels.get(i), w * 0.5f, baseline, textPaint);
        }

        if (topFadeShader != null) {
            fadePaint.setShader(topFadeShader);
            canvas.drawRect(pad, pad, w - pad, rowHeight * 1.15f, fadePaint);
        }
        if (bottomFadeShader != null) {
            fadePaint.setShader(bottomFadeShader);
            canvas.drawRect(pad, h - rowHeight * 1.15f, w - pad, h - pad, fadePaint);
        }
        fadePaint.setShader(null);

        canvas.drawRoundRect(bounds, radius, radius, borderPaint);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
        }
        velocityTracker.addMovement(event);

        int action = event.getActionMasked();
        float y = event.getY();

        switch (action) {
            case MotionEvent.ACTION_DOWN:
                if (!scroller.isFinished()) {
                    scroller.abortAnimation();
                }
                downY = y;
                lastY = y;
                dragging = false;
                return true;

            case MotionEvent.ACTION_MOVE:
                float dy = lastY - y;
                lastY = y;
                if (!dragging && Math.abs(y - downY) > touchSlop) {
                    dragging = true;
                }
                if (dragging) {
                    scrollY = clampScroll(scrollY + dy);
                    updateIndexFromScroll();
                    invalidate();
                }
                return true;

            case MotionEvent.ACTION_UP:
                if (!dragging) {
                    float centerOffset = (y - getHeight() * 0.5f);
                    int step = Math.round(centerOffset / rowHeight);
                    if (step != 0) {
                        scrollToIndex(currentIndex + step);
                    }
                } else {
                    velocityTracker.computeCurrentVelocity(1000, maxFlingVel);
                    int velY = (int) -velocityTracker.getYVelocity();
                    if (Math.abs(velY) > minFlingVel) {
                        scroller.fling(
                                0, Math.round(scrollY),
                                0, velY,
                                0, 0,
                                0, Math.round(maxScroll()));
                        // Snap final resting target to row boundary
                        int finalIdx = Math.max(0, Math.min(labels.size() - 1,
                                Math.round(scroller.getFinalY() / rowHeight)));
                        scroller.setFinalY(Math.round(finalIdx * rowHeight));
                        postInvalidateOnAnimation();
                    } else {
                        snapToNearest();
                    }
                }
                dragging = false;
                recycleVelocity();
                return true;

            case MotionEvent.ACTION_CANCEL:
                dragging = false;
                snapToNearest();
                recycleVelocity();
                return true;
        }
        return super.onTouchEvent(event);
    }

    private void scrollToIndex(int idx) {
        int clamped = Math.max(0, Math.min(labels.size() - 1, idx));
        int startY = Math.round(scrollY);
        int delta = Math.round(clamped * rowHeight) - startY;
        scroller.startScroll(0, startY, 0, delta, 240);
        postInvalidateOnAnimation();
    }

    private void snapToNearest() {
        int nearest = Math.max(0, Math.min(labels.size() - 1, Math.round(scrollY / rowHeight)));
        scrollToIndex(nearest);
    }

    private float clampScroll(float val) {
        return Math.max(0f, Math.min(maxScroll(), val));
    }

    private void updateIndexFromScroll() {
        int idx = Math.max(0, Math.min(labels.size() - 1, Math.round(scrollY / rowHeight)));
        currentIndex = idx;
        int yr = years.get(idx);
        if (yr != lastReportedYear) {
            lastReportedYear = yr;
            if (listener != null) {
                listener.onYearChanged(yr);
            }
        }
    }

    private void recycleVelocity() {
        if (velocityTracker != null) {
            velocityTracker.recycle();
            velocityTracker = null;
        }
    }

    private float dp(float v) {
        return v * getResources().getDisplayMetrics().density;
    }

    private float sp(float v) {
        return v * getResources().getDisplayMetrics().scaledDensity;
    }

    private static int lerpColor(int a, int b, float t) {
        int ar = Color.red(a), ag = Color.green(a), ab = Color.blue(a);
        int br = Color.red(b), bg = Color.green(b), bb = Color.blue(b);
        return Color.rgb(
                Math.round(ar + (br - ar) * t),
                Math.round(ag + (bg - ag) * t),
                Math.round(ab + (bb - ab) * t));
    }
}
