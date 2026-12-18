package com.bee7.gamewall.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;
import com.bee7.gamewall.R;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class AutoResizeSingleLineTextView extends TextView implements TextWatcher {
    private Paint mTestPaint;
    private boolean needResize;
    private int strokeColor;
    private float strokeWidth;

    /* JADX WARN: Illegal instructions before constructor call */
    public AutoResizeSingleLineTextView(Context context) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AutoResizeSingleLineTextView(Context context, AttributeSet attrs) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AutoResizeSingleLineTextView(Context context, AttributeSet attrs, int defStyle) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyle, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    private void initAttrs(AttributeSet attrs) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->initAttrs(Landroid/util/AttributeSet;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->initAttrs(Landroid/util/AttributeSet;)V");
            safedk_AutoResizeSingleLineTextView_initAttrs_173fa9d427e649c342263d751d6986d1(attrs);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->initAttrs(Landroid/util/AttributeSet;)V");
        }
    }

    private void repositionCompoundDrawable(int viewWidth, int iconSpace) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->repositionCompoundDrawable(II)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->repositionCompoundDrawable(II)V");
            safedk_AutoResizeSingleLineTextView_repositionCompoundDrawable_20587c204dbd7edb86a5ab031f6f0bdb(viewWidth, iconSpace);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->repositionCompoundDrawable(II)V");
        }
    }

    private void resizeText(int textSpace) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->resizeText(I)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->resizeText(I)V");
            safedk_AutoResizeSingleLineTextView_resizeText_b2328e4cc37fca003926e559a0201e33(textSpace);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->resizeText(I)V");
        }
    }

    private int scaleCompoundDrawable() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->scaleCompoundDrawable()I");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->scaleCompoundDrawable()I");
        int iSafedk_AutoResizeSingleLineTextView_scaleCompoundDrawable_4c7d70b1a11be46506bceb654a311282 = safedk_AutoResizeSingleLineTextView_scaleCompoundDrawable_4c7d70b1a11be46506bceb654a311282();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->scaleCompoundDrawable()I");
        return iSafedk_AutoResizeSingleLineTextView_scaleCompoundDrawable_4c7d70b1a11be46506bceb654a311282;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->afterTextChanged(Landroid/text/Editable;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->afterTextChanged(Landroid/text/Editable;)V");
            safedk_AutoResizeSingleLineTextView_afterTextChanged_5e83a425119f6d5dce93c6d2f85667c1(s);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->afterTextChanged(Landroid/text/Editable;)V");
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->beforeTextChanged(Ljava/lang/CharSequence;III)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->beforeTextChanged(Ljava/lang/CharSequence;III)V");
            safedk_AutoResizeSingleLineTextView_beforeTextChanged_4919946678ebd3a19b89b388b5848b8f(s, start, count, after);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->beforeTextChanged(Ljava/lang/CharSequence;III)V");
        }
    }

    public void calculateTextSize(int viewWidth) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->calculateTextSize(I)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->calculateTextSize(I)V");
            safedk_AutoResizeSingleLineTextView_calculateTextSize_344933a9c3fbbf66f759549a65609390(viewWidth);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->calculateTextSize(I)V");
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->onFinishInflate()V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onFinishInflate();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->onFinishInflate()V");
        safedk_AutoResizeSingleLineTextView_onFinishInflate_66ad273658df4473081375df52b0c924();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->onFinishInflate()V");
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->onMeasure(II)V");
            safedk_AutoResizeSingleLineTextView_onMeasure_9c91a695ec0afb23370cc948e5556282(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->onMeasure(II)V");
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->onSizeChanged(IIII)V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onSizeChanged(w, h, oldw, oldh);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->onSizeChanged(IIII)V");
        safedk_AutoResizeSingleLineTextView_onSizeChanged_fef81964cb2c5919e157c47db4de672e(w, h, oldw, oldh);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->onSizeChanged(IIII)V");
    }

    @Override // android.widget.TextView, android.text.TextWatcher
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->onTextChanged(Ljava/lang/CharSequence;III)V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onTextChanged(s, start, before, count);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->onTextChanged(Ljava/lang/CharSequence;III)V");
        safedk_AutoResizeSingleLineTextView_onTextChanged_cd7fcf42f530f24be834a9974ac85c23(s, start, before, count);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;->onTextChanged(Ljava/lang/CharSequence;III)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AutoResizeSingleLineTextView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.mTestPaint = new Paint();
        this.needResize = true;
        this.strokeColor = 0;
        this.strokeWidth = 0.0f;
        addTextChangedListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AutoResizeSingleLineTextView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.mTestPaint = new Paint();
        this.needResize = true;
        this.strokeColor = 0;
        this.strokeWidth = 0.0f;
        initAttrs(p2);
        addTextChangedListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AutoResizeSingleLineTextView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/views/AutoResizeSingleLineTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.mTestPaint = new Paint();
        this.needResize = true;
        this.strokeColor = 0;
        this.strokeWidth = 0.0f;
        initAttrs(p2);
        addTextChangedListener(this);
    }

    protected void safedk_AutoResizeSingleLineTextView_onFinishInflate_66ad273658df4473081375df52b0c924() {
        super.onFinishInflate();
        setSingleLine();
    }

    private void safedk_AutoResizeSingleLineTextView_initAttrs_173fa9d427e649c342263d751d6986d1(AttributeSet p0) {
        TypedArray a = getContext().obtainStyledAttributes(p0, R.styleable.AutoResizeSingleLineTextView);
        int N = a.getIndexCount();
        for (int i = 0; i < N; i++) {
            int attr = a.getIndex(i);
            if (attr == R.styleable.AutoResizeSingleLineTextView_strokeColor) {
                this.strokeColor = a.getColor(attr, 0);
            } else if (attr == R.styleable.AutoResizeSingleLineTextView_strokeWidth) {
                this.strokeWidth = a.getDimension(attr, 0.0f);
            }
        }
        a.recycle();
        if (this.strokeWidth > 0.0f) {
            getPaint().setStyle(Paint.Style.STROKE);
            getPaint().setStrokeWidth(this.strokeWidth);
            setTextColor(this.strokeColor);
        }
    }

    protected void safedk_AutoResizeSingleLineTextView_onMeasure_9c91a695ec0afb23370cc948e5556282(int p0, int p1) {
        super.onMeasure(p0, p1);
        calculateTextSize(getMeasuredWidth());
    }

    public void safedk_AutoResizeSingleLineTextView_calculateTextSize_344933a9c3fbbf66f759549a65609390(int p0) {
        if (this.needResize) {
            this.needResize = false;
            resizeText(p0);
            int iconSpace = scaleCompoundDrawable();
            repositionCompoundDrawable(p0, iconSpace);
        }
    }

    private void safedk_AutoResizeSingleLineTextView_repositionCompoundDrawable_20587c204dbd7edb86a5ab031f6f0bdb(int p0, int p1) {
        if (p1 != 0) {
            Rect bounds = new Rect();
            getPaint().getTextBounds(getText().toString(), 0, getText().length(), bounds);
            int drawablePadding = (((p0 - getPaddingLeft()) - bounds.width()) - p1) - getCompoundDrawablePadding();
            setPadding(getPaddingLeft(), getPaddingTop(), drawablePadding, getPaddingBottom());
        }
    }

    private int safedk_AutoResizeSingleLineTextView_scaleCompoundDrawable_4c7d70b1a11be46506bceb654a311282() {
        if (getCompoundDrawables()[2] == null) {
            return 0;
        }
        BitmapDrawable drawable = (BitmapDrawable) getCompoundDrawables()[2];
        Bitmap original = drawable.getBitmap();
        float aspectRatio = original.getHeight() / original.getWidth();
        int height = (int) getTextSize();
        int width = Math.round(height / aspectRatio);
        if (width <= 0 || height <= 0) {
            return 0;
        }
        Bitmap scaledBitmap = Bitmap.createScaledBitmap(original, width, height, false);
        Drawable scaledDrawable = new BitmapDrawable(getResources(), scaledBitmap);
        int drawablePadding = (int) (scaledDrawable.getIntrinsicWidth() * 0.2f);
        setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        setCompoundDrawablePadding(drawablePadding);
        setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, scaledDrawable, (Drawable) null);
        return scaledDrawable.getIntrinsicWidth() + drawablePadding;
    }

    private void safedk_AutoResizeSingleLineTextView_resizeText_b2328e4cc37fca003926e559a0201e33(int p0) {
        float width;
        if (getCompoundDrawables()[2] == null) {
            width = p0 - (getPaddingLeft() + getPaddingRight());
        } else {
            TypedValue typedValue = new TypedValue();
            getResources().getValue(R.dimen.gamewall_title_width_factor, typedValue, true);
            float widthFactor = typedValue.getFloat();
            width = (p0 * widthFactor) - (getPaddingLeft() + getPaddingRight());
        }
        this.mTestPaint.set(getPaint());
        float baseTextWidth = this.mTestPaint.measureText(getText().toString());
        if (baseTextWidth > width) {
            int newSize = (int) ((width / baseTextWidth) * getTextSize() * 0.99f);
            super.setTextSize(0, newSize);
        }
    }

    protected void safedk_AutoResizeSingleLineTextView_onSizeChanged_fef81964cb2c5919e157c47db4de672e(int p0, int p1, int p2, int p3) {
        if (p0 != p2 || p1 != p3) {
        }
    }

    public void safedk_AutoResizeSingleLineTextView_afterTextChanged_5e83a425119f6d5dce93c6d2f85667c1(Editable p0) {
    }

    public void safedk_AutoResizeSingleLineTextView_beforeTextChanged_4919946678ebd3a19b89b388b5848b8f(CharSequence p0, int p1, int p2, int p3) {
    }

    public void safedk_AutoResizeSingleLineTextView_onTextChanged_cd7fcf42f530f24be834a9974ac85c23(CharSequence p0, int p1, int p2, int p3) {
        this.needResize = true;
    }
}
