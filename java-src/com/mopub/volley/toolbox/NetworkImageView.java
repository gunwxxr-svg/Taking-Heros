package com.mopub.volley.toolbox;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.mopub.volley.VolleyError;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkImageView extends ImageView {
    private int mDefaultImageId;
    private int mErrorImageId;
    private ImageLoader.ImageContainer mImageContainer;
    private ImageLoader mImageLoader;
    private String mUrl;

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkImageView(Context context) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/toolbox/NetworkImageView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/toolbox/NetworkImageView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkImageView(Context context, AttributeSet attrs) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/toolbox/NetworkImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/toolbox/NetworkImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkImageView(Context context, AttributeSet attrs, int defStyle) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/toolbox/NetworkImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyle, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/volley/toolbox/NetworkImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    static /* synthetic */ int access$000(NetworkImageView x0) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/toolbox/NetworkImageView;->access$000(Lcom/mopub/volley/toolbox/NetworkImageView;)I");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/volley/toolbox/NetworkImageView;->access$000(Lcom/mopub/volley/toolbox/NetworkImageView;)I");
        int i = x0.mErrorImageId;
        startTimeStats.stopMeasure("Lcom/mopub/volley/toolbox/NetworkImageView;->access$000(Lcom/mopub/volley/toolbox/NetworkImageView;)I");
        return i;
    }

    static /* synthetic */ int access$100(NetworkImageView x0) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/toolbox/NetworkImageView;->access$100(Lcom/mopub/volley/toolbox/NetworkImageView;)I");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/volley/toolbox/NetworkImageView;->access$100(Lcom/mopub/volley/toolbox/NetworkImageView;)I");
        int i = x0.mDefaultImageId;
        startTimeStats.stopMeasure("Lcom/mopub/volley/toolbox/NetworkImageView;->access$100(Lcom/mopub/volley/toolbox/NetworkImageView;)I");
        return i;
    }

    private void setDefaultImageOrNull() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/toolbox/NetworkImageView;->setDefaultImageOrNull()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/volley/toolbox/NetworkImageView;->setDefaultImageOrNull()V");
            safedk_NetworkImageView_setDefaultImageOrNull_acf98271fa75d7005dfda089b7789678();
            startTimeStats.stopMeasure("Lcom/mopub/volley/toolbox/NetworkImageView;->setDefaultImageOrNull()V");
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/toolbox/NetworkImageView;->drawableStateChanged()V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.drawableStateChanged();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/volley/toolbox/NetworkImageView;->drawableStateChanged()V");
        safedk_NetworkImageView_drawableStateChanged_0c3d0ea417bf6c67fd7e0538da03dce9();
        startTimeStats.stopMeasure("Lcom/mopub/volley/toolbox/NetworkImageView;->drawableStateChanged()V");
    }

    void loadImageIfNecessary(boolean isInLayoutPass) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/toolbox/NetworkImageView;->loadImageIfNecessary(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/volley/toolbox/NetworkImageView;->loadImageIfNecessary(Z)V");
            safedk_NetworkImageView_loadImageIfNecessary_510de62fc5ff89d1f0cb12cffae28997(isInLayoutPass);
            startTimeStats.stopMeasure("Lcom/mopub/volley/toolbox/NetworkImageView;->loadImageIfNecessary(Z)V");
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/toolbox/NetworkImageView;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/volley/toolbox/NetworkImageView;->onDetachedFromWindow()V");
        safedk_NetworkImageView_onDetachedFromWindow_4606cdc4204b577288a030074306d256();
        startTimeStats.stopMeasure("Lcom/mopub/volley/toolbox/NetworkImageView;->onDetachedFromWindow()V");
    }

    @Override // android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/toolbox/NetworkImageView;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onLayout(changed, left, top, right, bottom);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/volley/toolbox/NetworkImageView;->onLayout(ZIIII)V");
        safedk_NetworkImageView_onLayout_fa45d2e1cd63908b0529791c7798ba34(changed, left, top, right, bottom);
        startTimeStats.stopMeasure("Lcom/mopub/volley/toolbox/NetworkImageView;->onLayout(ZIIII)V");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mopub")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setDefaultImageResId(int defaultImage) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/toolbox/NetworkImageView;->setDefaultImageResId(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/volley/toolbox/NetworkImageView;->setDefaultImageResId(I)V");
            safedk_NetworkImageView_setDefaultImageResId_ee1ba4de8ba5d304282a05d0c40a081a(defaultImage);
            startTimeStats.stopMeasure("Lcom/mopub/volley/toolbox/NetworkImageView;->setDefaultImageResId(I)V");
        }
    }

    public void setErrorImageResId(int errorImage) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/toolbox/NetworkImageView;->setErrorImageResId(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/volley/toolbox/NetworkImageView;->setErrorImageResId(I)V");
            safedk_NetworkImageView_setErrorImageResId_7708d6f4e8f0e744c7286177f0c0b953(errorImage);
            startTimeStats.stopMeasure("Lcom/mopub/volley/toolbox/NetworkImageView;->setErrorImageResId(I)V");
        }
    }

    public void setImageUrl(String url, ImageLoader imageLoader) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/toolbox/NetworkImageView;->setImageUrl(Ljava/lang/String;Lcom/mopub/volley/toolbox/ImageLoader;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/volley/toolbox/NetworkImageView;->setImageUrl(Ljava/lang/String;Lcom/mopub/volley/toolbox/ImageLoader;)V");
            safedk_NetworkImageView_setImageUrl_fb4941a576b7a4eae9b43b0ee2f97f74(url, imageLoader);
            startTimeStats.stopMeasure("Lcom/mopub/volley/toolbox/NetworkImageView;->setImageUrl(Ljava/lang/String;Lcom/mopub/volley/toolbox/ImageLoader;)V");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private NetworkImageView(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/toolbox/NetworkImageView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/toolbox/NetworkImageView;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private NetworkImageView(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/toolbox/NetworkImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/toolbox/NetworkImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NetworkImageView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/volley/toolbox/NetworkImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/volley/toolbox/NetworkImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3);
        }
    }

    public void safedk_NetworkImageView_setImageUrl_fb4941a576b7a4eae9b43b0ee2f97f74(String p0, ImageLoader p1) {
        this.mUrl = p0;
        this.mImageLoader = p1;
        loadImageIfNecessary(false);
    }

    public void safedk_NetworkImageView_setDefaultImageResId_ee1ba4de8ba5d304282a05d0c40a081a(int p0) {
        this.mDefaultImageId = p0;
    }

    public void safedk_NetworkImageView_setErrorImageResId_7708d6f4e8f0e744c7286177f0c0b953(int p0) {
        this.mErrorImageId = p0;
    }

    void safedk_NetworkImageView_loadImageIfNecessary_510de62fc5ff89d1f0cb12cffae28997(boolean p0) {
        int width = getWidth();
        int height = getHeight();
        boolean wrapWidth = false;
        boolean wrapHeight = false;
        if (getLayoutParams() != null) {
            wrapWidth = getLayoutParams().width == -2;
            wrapHeight = getLayoutParams().height == -2;
        }
        boolean isFullyWrapContent = wrapWidth && wrapHeight;
        if (width != 0 || height != 0 || isFullyWrapContent) {
            if (TextUtils.isEmpty(this.mUrl)) {
                if (this.mImageContainer != null) {
                    this.mImageContainer.cancelRequest();
                    this.mImageContainer = null;
                }
                setDefaultImageOrNull();
                return;
            }
            if (this.mImageContainer != null && this.mImageContainer.getRequestUrl() != null) {
                if (!this.mImageContainer.getRequestUrl().equals(this.mUrl)) {
                    this.mImageContainer.cancelRequest();
                    setDefaultImageOrNull();
                } else {
                    return;
                }
            }
            int maxWidth = wrapWidth ? 0 : width;
            int maxHeight = wrapHeight ? 0 : height;
            ImageLoader.ImageContainer newContainer = this.mImageLoader.get(this.mUrl, new AnonymousClass1(p0), maxWidth, maxHeight);
            this.mImageContainer = newContainer;
        }
    }

    /* JADX INFO: renamed from: com.mopub.volley.toolbox.NetworkImageView$1, reason: invalid class name */
    class AnonymousClass1 implements ImageLoader.ImageListener {
        final /* synthetic */ boolean val$isInLayoutPass;

        AnonymousClass1(boolean z) {
            this.val$isInLayoutPass = z;
        }

        @Override // com.mopub.volley.Response.ErrorListener
        public void onErrorResponse(VolleyError error) {
            if (NetworkImageView.access$000(NetworkImageView.this) != 0) {
                NetworkImageView.this.setImageResource(NetworkImageView.access$000(NetworkImageView.this));
            }
        }

        @Override // com.mopub.volley.toolbox.ImageLoader.ImageListener
        public void onResponse(final ImageLoader.ImageContainer response, boolean isImmediate) {
            if (isImmediate && this.val$isInLayoutPass) {
                NetworkImageView.this.post(new Runnable() { // from class: com.mopub.volley.toolbox.NetworkImageView.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass1.this.onResponse(response, false);
                    }
                });
            } else if (response.getBitmap() != null) {
                NetworkImageView.this.setImageBitmap(response.getBitmap());
            } else if (NetworkImageView.access$100(NetworkImageView.this) != 0) {
                NetworkImageView.this.setImageResource(NetworkImageView.access$100(NetworkImageView.this));
            }
        }
    }

    private void safedk_NetworkImageView_setDefaultImageOrNull_acf98271fa75d7005dfda089b7789678() {
        if (this.mDefaultImageId != 0) {
            setImageResource(this.mDefaultImageId);
        } else {
            setImageBitmap(null);
        }
    }

    protected void safedk_NetworkImageView_onLayout_fa45d2e1cd63908b0529791c7798ba34(boolean p0, int p1, int p2, int p3, int p4) {
        super.onLayout(p0, p1, p2, p3, p4);
        loadImageIfNecessary(true);
    }

    protected void safedk_NetworkImageView_onDetachedFromWindow_4606cdc4204b577288a030074306d256() {
        if (this.mImageContainer != null) {
            this.mImageContainer.cancelRequest();
            setImageBitmap(null);
            this.mImageContainer = null;
        }
        super.onDetachedFromWindow();
    }

    protected void safedk_NetworkImageView_drawableStateChanged_0c3d0ea417bf6c67fd7e0538da03dce9() {
        super.drawableStateChanged();
        invalidate();
    }
}
