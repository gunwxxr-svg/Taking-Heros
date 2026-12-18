package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Pair;
import android.widget.TextView;
import com.outfit7.talkingfriends.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class MagicTextView extends TextView {
    private WeakHashMap<String, Pair<Canvas, Bitmap>> canvasStore;
    private boolean frozen;
    private int[] lockedCompoundPadding;
    private ArrayList<Shadow> outerShadows;
    private Integer strokeColor;
    private Paint.Join strokeJoin;
    private float strokeMiter;
    private float strokeWidth;
    private Bitmap tempBitmap;
    private Canvas tempCanvas;

    public MagicTextView(Context context) {
        super(context);
        this.frozen = false;
        init(null);
    }

    public MagicTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.frozen = false;
        init(attrs);
    }

    public MagicTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.frozen = false;
        init(attrs);
    }

    public void init(AttributeSet attrs) {
        Typeface tf;
        this.outerShadows = new ArrayList<>();
        if (this.canvasStore == null) {
            this.canvasStore = new WeakHashMap<>();
        }
        if (attrs != null) {
            TypedArray a = getContext().obtainStyledAttributes(attrs, R.styleable.MagicTextView);
            String typefaceName = a.getString(R.styleable.MagicTextView_typeface);
            if (typefaceName != null) {
                try {
                    tf = Typeface.createFromAsset(getContext().getAssets(), String.format("fonts/%s.ttf", typefaceName));
                } catch (Exception e) {
                    tf = Typeface.createFromAsset(getContext().getAssets(), String.format("%s.ttf", typefaceName));
                }
                if (tf != null) {
                    setTypeface(tf);
                }
            }
            if (a.hasValue(R.styleable.MagicTextView_detailed_background)) {
                Drawable background = a.getDrawable(R.styleable.MagicTextView_detailed_background);
                if (background != null) {
                    setBackgroundDrawable(background);
                } else {
                    setBackgroundColor(a.getColor(R.styleable.MagicTextView_detailed_background, -16777216));
                }
            }
            if (a.hasValue(R.styleable.MagicTextView_outerShadowColor)) {
                addOuterShadow(a.getDimensionPixelSize(R.styleable.MagicTextView_outerShadowRadius, 0), a.getDimensionPixelOffset(R.styleable.MagicTextView_outerShadowDx, 0), a.getDimensionPixelOffset(R.styleable.MagicTextView_outerShadowDy, 0), a.getColor(R.styleable.MagicTextView_outerShadowColor, -16777216));
            }
            if (a.hasValue(R.styleable.MagicTextView_strokeColor)) {
                float strokeWidth = a.getDimensionPixelSize(R.styleable.MagicTextView_strokeWidth, 1);
                int strokeColor = a.getColor(R.styleable.MagicTextView_strokeColor, -16777216);
                float strokeMiter = a.getDimensionPixelSize(R.styleable.MagicTextView_strokeMiter, 10);
                Paint.Join strokeJoin = null;
                switch (a.getInt(R.styleable.MagicTextView_strokeJoinStyle, 0)) {
                    case 0:
                        strokeJoin = Paint.Join.MITER;
                        break;
                    case 1:
                        strokeJoin = Paint.Join.BEVEL;
                        break;
                    case 2:
                        strokeJoin = Paint.Join.ROUND;
                        break;
                }
                setStroke(strokeWidth, strokeColor, strokeJoin, strokeMiter);
            }
        }
    }

    public void setStroke(float width, int color, Paint.Join join, float miter) {
        this.strokeWidth = width;
        this.strokeColor = Integer.valueOf(color);
        this.strokeJoin = join;
        this.strokeMiter = miter;
    }

    public void setStroke(float width, int color) {
        setStroke(width, color, Paint.Join.MITER, 10.0f);
    }

    public void addOuterShadow(float r, float dx, float dy, int color) {
        if (r == 0.0f) {
            r = 1.0E-4f;
        }
        this.outerShadows.add(new Shadow(r, dx, dy, color));
    }

    public void clearOuterShadows() {
        this.outerShadows.clear();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        freeze();
        Drawable restoreBackground = getBackground();
        Drawable[] restoreDrawables = getCompoundDrawables();
        int restoreColor = getCurrentTextColor();
        setCompoundDrawables(null, null, null, null);
        for (Shadow shadow : this.outerShadows) {
            setShadowLayer(shadow.r, shadow.dx, shadow.dy, shadow.color);
            super.onDraw(canvas);
        }
        setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        setTextColor(restoreColor);
        if (this.strokeColor != null) {
            TextPaint paint = getPaint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeJoin(this.strokeJoin);
            paint.setStrokeMiter(this.strokeMiter);
            setTextColor(this.strokeColor.intValue());
            paint.setStrokeWidth(this.strokeWidth);
            super.onDraw(canvas);
            paint.setStyle(Paint.Style.FILL);
            setTextColor(restoreColor);
        }
        if (restoreDrawables != null) {
            setCompoundDrawablesWithIntrinsicBounds(restoreDrawables[0], restoreDrawables[1], restoreDrawables[2], restoreDrawables[3]);
        }
        setBackgroundDrawable(restoreBackground);
        setTextColor(restoreColor);
        unfreeze();
    }

    private void generateTempCanvas() {
        String key = String.format("%dx%d", Integer.valueOf(getWidth()), Integer.valueOf(getHeight()));
        Pair<Canvas, Bitmap> stored = this.canvasStore.get(key);
        if (stored != null) {
            this.tempCanvas = (Canvas) stored.first;
            this.tempBitmap = (Bitmap) stored.second;
        } else {
            this.tempCanvas = new Canvas();
            this.tempBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            this.tempCanvas.setBitmap(this.tempBitmap);
            this.canvasStore.put(key, new Pair<>(this.tempCanvas, this.tempBitmap));
        }
    }

    public void freeze() {
        this.lockedCompoundPadding = new int[]{getCompoundPaddingLeft(), getCompoundPaddingRight(), getCompoundPaddingTop(), getCompoundPaddingBottom()};
        this.frozen = true;
    }

    public void unfreeze() {
        this.frozen = false;
    }

    @Override // android.view.View
    public void requestLayout() {
        if (!this.frozen) {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public void postInvalidate() {
        if (!this.frozen) {
            super.postInvalidate();
        }
    }

    @Override // android.view.View
    public void postInvalidate(int left, int top, int right, int bottom) {
        if (!this.frozen) {
            super.postInvalidate(left, top, right, bottom);
        }
    }

    @Override // android.view.View
    public void invalidate() {
        if (!this.frozen) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public void invalidate(Rect rect) {
        if (!this.frozen) {
            super.invalidate(rect);
        }
    }

    @Override // android.view.View
    public void invalidate(int l, int t, int r, int b) {
        if (!this.frozen) {
            super.invalidate(l, t, r, b);
        }
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        return !this.frozen ? super.getCompoundPaddingLeft() : this.lockedCompoundPadding[0];
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        return !this.frozen ? super.getCompoundPaddingRight() : this.lockedCompoundPadding[1];
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingTop() {
        return !this.frozen ? super.getCompoundPaddingTop() : this.lockedCompoundPadding[2];
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingBottom() {
        return !this.frozen ? super.getCompoundPaddingBottom() : this.lockedCompoundPadding[3];
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class Shadow {
        int color;
        float dx;
        float dy;
        float r;

        public Shadow(float r, float dx, float dy, int color) {
            this.r = r;
            this.dx = dx;
            this.dy = dy;
            this.color = color;
        }
    }
}
