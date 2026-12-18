package com.mopub.mobileads;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import com.mopub.common.util.Dips;
import com.mopub.common.util.Utils;
import com.mopub.mobileads.resource.CloseButtonDrawable;
import com.mopub.mobileads.resource.DrawableConstants;
import com.mopub.network.Networking;
import com.mopub.volley.VolleyError;
import com.mopub.volley.toolbox.ImageLoader;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class VastVideoCloseButtonWidget extends RelativeLayout {

    @NonNull
    private CloseButtonDrawable mCloseButtonDrawable;
    private final int mEdgePadding;

    @NonNull
    private final ImageLoader mImageLoader;
    private final int mImagePadding;

    @NonNull
    private ImageView mImageView;
    private final int mTextRightMargin;

    @NonNull
    private TextView mTextView;
    private final int mWidgetHeight;

    /* JADX WARN: Illegal instructions before constructor call */
    public VastVideoCloseButtonWidget(@NonNull Context context) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCloseButtonWidget;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCloseButtonWidget;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ ImageView access$000(VastVideoCloseButtonWidget x0) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->access$000(Lcom/mopub/mobileads/VastVideoCloseButtonWidget;)Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->access$000(Lcom/mopub/mobileads/VastVideoCloseButtonWidget;)Landroid/widget/ImageView;");
        ImageView imageView = x0.mImageView;
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->access$000(Lcom/mopub/mobileads/VastVideoCloseButtonWidget;)Landroid/widget/ImageView;");
        return imageView;
    }

    private void createImageView() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->createImageView()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->createImageView()V");
            safedk_VastVideoCloseButtonWidget_createImageView_318cc1302d166c3b303e34b548eed62e();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->createImageView()V");
        }
    }

    private void createTextView() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->createTextView()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->createTextView()V");
            safedk_VastVideoCloseButtonWidget_createTextView_3f8aeed1414dcda509890fe1b1dcc50c();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->createTextView()V");
        }
    }

    @VisibleForTesting
    @Deprecated
    ImageView getImageView() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->getImageView()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->getImageView()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_VastVideoCloseButtonWidget_getImageView_e9e5f8e9d82805701fbac4bd19ab60f5 = safedk_VastVideoCloseButtonWidget_getImageView_e9e5f8e9d82805701fbac4bd19ab60f5();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->getImageView()Landroid/widget/ImageView;");
        return imageViewSafedk_VastVideoCloseButtonWidget_getImageView_e9e5f8e9d82805701fbac4bd19ab60f5;
    }

    @VisibleForTesting
    @Deprecated
    TextView getTextView() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->getTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->getTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_VastVideoCloseButtonWidget_getTextView_9817a61e108065a2e980b69bbf98fb3f = safedk_VastVideoCloseButtonWidget_getTextView_9817a61e108065a2e980b69bbf98fb3f();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->getTextView()Landroid/widget/TextView;");
        return textViewSafedk_VastVideoCloseButtonWidget_getTextView_9817a61e108065a2e980b69bbf98fb3f;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mopub")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @VisibleForTesting
    @Deprecated
    void setImageView(ImageView imageView) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->setImageView(Landroid/widget/ImageView;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->setImageView(Landroid/widget/ImageView;)V");
            safedk_VastVideoCloseButtonWidget_setImageView_91d13147ac65181710feecd829ba23a1(imageView);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->setImageView(Landroid/widget/ImageView;)V");
        }
    }

    void setOnTouchListenerToContent(@Nullable View.OnTouchListener onTouchListener) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->setOnTouchListenerToContent(Landroid/view/View$OnTouchListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->setOnTouchListenerToContent(Landroid/view/View$OnTouchListener;)V");
            safedk_VastVideoCloseButtonWidget_setOnTouchListenerToContent_081d7c32017609ce370bd3e952b286a4(onTouchListener);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->setOnTouchListenerToContent(Landroid/view/View$OnTouchListener;)V");
        }
    }

    void updateCloseButtonIcon(@NonNull String imageUrl) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->updateCloseButtonIcon(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->updateCloseButtonIcon(Ljava/lang/String;)V");
            safedk_VastVideoCloseButtonWidget_updateCloseButtonIcon_abaa02e7554e06de59074015a5268d37(imageUrl);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->updateCloseButtonIcon(Ljava/lang/String;)V");
        }
    }

    void updateCloseButtonText(@Nullable String text) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->updateCloseButtonText(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->updateCloseButtonText(Ljava/lang/String;)V");
            safedk_VastVideoCloseButtonWidget_updateCloseButtonText_db2d8d3e76bc58bae1636fb84bf085b5(text);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCloseButtonWidget;->updateCloseButtonText(Ljava/lang/String;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VastVideoCloseButtonWidget(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCloseButtonWidget;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/VastVideoCloseButtonWidget;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        setId((int) Utils.generateUniqueId());
        this.mEdgePadding = Dips.dipsToIntPixels(6.0f, p1);
        this.mImagePadding = Dips.dipsToIntPixels(15.0f, p1);
        this.mWidgetHeight = Dips.dipsToIntPixels(56.0f, p1);
        this.mTextRightMargin = Dips.dipsToIntPixels(0.0f, p1);
        this.mCloseButtonDrawable = new CloseButtonDrawable();
        this.mImageLoader = Networking.getImageLoader(p1);
        createImageView();
        createTextView();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, this.mWidgetHeight);
        layoutParams.addRule(11);
        setLayoutParams(layoutParams);
    }

    private void safedk_VastVideoCloseButtonWidget_createImageView_318cc1302d166c3b303e34b548eed62e() {
        this.mImageView = new ImageView(getContext());
        this.mImageView.setId((int) Utils.generateUniqueId());
        RelativeLayout.LayoutParams iconLayoutParams = new RelativeLayout.LayoutParams(this.mWidgetHeight, this.mWidgetHeight);
        iconLayoutParams.addRule(11);
        this.mImageView.setImageDrawable(this.mCloseButtonDrawable);
        this.mImageView.setPadding(this.mImagePadding, this.mImagePadding + this.mEdgePadding, this.mImagePadding + this.mEdgePadding, this.mImagePadding);
        View view = this.mImageView;
        if (view != null) {
            addView(view, iconLayoutParams);
        }
    }

    private void safedk_VastVideoCloseButtonWidget_createTextView_3f8aeed1414dcda509890fe1b1dcc50c() {
        this.mTextView = new TextView(getContext());
        this.mTextView.setSingleLine();
        this.mTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.mTextView.setTextColor(-1);
        this.mTextView.setTextSize(20.0f);
        this.mTextView.setTypeface(DrawableConstants.CloseButton.TEXT_TYPEFACE);
        this.mTextView.setText("");
        RelativeLayout.LayoutParams textLayoutParams = new RelativeLayout.LayoutParams(-2, -2);
        textLayoutParams.addRule(15);
        textLayoutParams.addRule(0, this.mImageView.getId());
        this.mTextView.setPadding(0, this.mEdgePadding, 0, 0);
        textLayoutParams.setMargins(0, 0, this.mTextRightMargin, 0);
        View view = this.mTextView;
        if (view != null) {
            addView(view, textLayoutParams);
        }
    }

    void safedk_VastVideoCloseButtonWidget_updateCloseButtonText_db2d8d3e76bc58bae1636fb84bf085b5(String p0) {
        if (this.mTextView != null) {
            this.mTextView.setText(p0);
        }
    }

    void safedk_VastVideoCloseButtonWidget_updateCloseButtonIcon_abaa02e7554e06de59074015a5268d37(final String p0) {
        this.mImageLoader.get(p0, new ImageLoader.ImageListener() { // from class: com.mopub.mobileads.VastVideoCloseButtonWidget.1
            @Override // com.mopub.volley.toolbox.ImageLoader.ImageListener
            public void onResponse(ImageLoader.ImageContainer imageContainer, boolean isImmediate) {
                Bitmap bitmap = imageContainer.getBitmap();
                if (bitmap != null) {
                    VastVideoCloseButtonWidget.access$000(VastVideoCloseButtonWidget.this).setImageBitmap(bitmap);
                } else {
                    MoPubLog.d(String.format("%s returned null bitmap", p0));
                }
            }

            @Override // com.mopub.volley.Response.ErrorListener
            public void onErrorResponse(VolleyError volleyError) {
                MoPubLog.d("Failed to load image.", volleyError);
            }
        });
    }

    void safedk_VastVideoCloseButtonWidget_setOnTouchListenerToContent_081d7c32017609ce370bd3e952b286a4(View.OnTouchListener p0) {
        this.mImageView.setOnTouchListener(p0);
        this.mTextView.setOnTouchListener(p0);
    }

    @VisibleForTesting
    @Deprecated
    ImageView safedk_VastVideoCloseButtonWidget_getImageView_e9e5f8e9d82805701fbac4bd19ab60f5() {
        return this.mImageView;
    }

    @VisibleForTesting
    @Deprecated
    void safedk_VastVideoCloseButtonWidget_setImageView_91d13147ac65181710feecd829ba23a1(ImageView p0) {
        this.mImageView = p0;
    }

    @VisibleForTesting
    @Deprecated
    TextView safedk_VastVideoCloseButtonWidget_getTextView_9817a61e108065a2e980b69bbf98fb3f() {
        return this.mTextView;
    }
}
