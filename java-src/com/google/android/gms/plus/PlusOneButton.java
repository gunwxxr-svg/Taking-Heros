package com.google.android.gms.plus;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ViewUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.plus.internal.zzm;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.GooglePlusCameraBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class PlusOneButton extends FrameLayout {

    @Deprecated
    public static final int ANNOTATION_BUBBLE = 1;

    @Deprecated
    public static final int ANNOTATION_INLINE = 2;

    @Deprecated
    public static final int ANNOTATION_NONE = 0;

    @Deprecated
    public static final int DEFAULT_ACTIVITY_REQUEST_CODE = -1;

    @Deprecated
    public static final int SIZE_MEDIUM = 1;

    @Deprecated
    public static final int SIZE_SMALL = 0;

    @Deprecated
    public static final int SIZE_STANDARD = 3;

    @Deprecated
    public static final int SIZE_TALL = 2;
    private int mSize;
    private View zzi;
    private int zzj;
    private String zzk;
    private int zzl;
    private OnPlusOneClickListener zzm;

    @Deprecated
    protected class DefaultOnPlusOneClickListener implements View.OnClickListener, OnPlusOneClickListener {
        private final OnPlusOneClickListener zzn;

        @Deprecated
        public DefaultOnPlusOneClickListener(OnPlusOneClickListener onPlusOneClickListener) {
            this.zzn = onPlusOneClickListener;
        }

        public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, "com.google.android.gms.plus");
            GooglePlusCameraBridge.activityStartActivityForResult(p0, p1, p2);
        }

        @Override // android.view.View.OnClickListener
        @Deprecated
        public void onClick(View view) {
            Intent intent = (Intent) PlusOneButton.zza(PlusOneButton.this).getTag();
            if (this.zzn != null) {
                this.zzn.onPlusOneClick(intent);
            } else {
                onPlusOneClick(intent);
            }
        }

        @Override // com.google.android.gms.plus.PlusOneButton.OnPlusOneClickListener
        @Deprecated
        public void onPlusOneClick(Intent intent) {
            Context context = PlusOneButton.this.getContext();
            if (!(context instanceof Activity) || intent == null) {
                return;
            }
            safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221((Activity) context, intent, PlusOneButton.zzb(PlusOneButton.this));
        }
    }

    @Deprecated
    public interface OnPlusOneClickListener {
        @Deprecated
        void onPlusOneClick(Intent intent);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public PlusOneButton(Context context) {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusOneButton;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public PlusOneButton(Context context, AttributeSet attributeSet) {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusOneButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PlusOneButton(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.plus|Lcom/google/android/gms/plus/PlusOneButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.mSize = getSize(p1, p2);
        this.zzj = getAnnotation(p1, p2);
        this.zzl = -1;
        zza(getContext());
        if (isInEditMode()) {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private PlusOneButton(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.plus|Lcom/google/android/gms/plus/PlusOneButton;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    @Deprecated
    protected static int getAnnotation(Context context, AttributeSet attributeSet) {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;->getAnnotation(Landroid/content/Context;Landroid/util/AttributeSet;)I");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusOneButton;->getAnnotation(Landroid/content/Context;Landroid/util/AttributeSet;)I");
        int iSafedk_PlusOneButton_getAnnotation_71fe9b437ff92440d8a4a771b75ff9ec = safedk_PlusOneButton_getAnnotation_71fe9b437ff92440d8a4a771b75ff9ec(context, attributeSet);
        startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusOneButton;->getAnnotation(Landroid/content/Context;Landroid/util/AttributeSet;)I");
        return iSafedk_PlusOneButton_getAnnotation_71fe9b437ff92440d8a4a771b75ff9ec;
    }

    @Deprecated
    protected static int getSize(Context context, AttributeSet attributeSet) {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;->getSize(Landroid/content/Context;Landroid/util/AttributeSet;)I");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusOneButton;->getSize(Landroid/content/Context;Landroid/util/AttributeSet;)I");
        int iSafedk_PlusOneButton_getSize_d1e23636f4f80cbf91a0411b31029f6e = safedk_PlusOneButton_getSize_d1e23636f4f80cbf91a0411b31029f6e(context, attributeSet);
        startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusOneButton;->getSize(Landroid/content/Context;Landroid/util/AttributeSet;)I");
        return iSafedk_PlusOneButton_getSize_d1e23636f4f80cbf91a0411b31029f6e;
    }

    @Deprecated
    protected static int safedk_PlusOneButton_getAnnotation_71fe9b437ff92440d8a4a771b75ff9ec(Context p0, AttributeSet p1) {
        String xmlAttributeString = ViewUtils.getXmlAttributeString("http://schemas.android.com/apk/lib/com.google.android.gms.plus", "annotation", p0, p1, true, false, "PlusOneButton");
        if ("INLINE".equalsIgnoreCase(xmlAttributeString)) {
            return 2;
        }
        return !HlsMediaPlaylist.ENCRYPTION_METHOD_NONE.equalsIgnoreCase(xmlAttributeString) ? 1 : 0;
    }

    @Deprecated
    protected static int safedk_PlusOneButton_getSize_d1e23636f4f80cbf91a0411b31029f6e(Context p0, AttributeSet p1) {
        String xmlAttributeString = ViewUtils.getXmlAttributeString("http://schemas.android.com/apk/lib/com.google.android.gms.plus", "size", p0, p1, true, false, "PlusOneButton");
        if ("SMALL".equalsIgnoreCase(xmlAttributeString)) {
            return 0;
        }
        if ("MEDIUM".equalsIgnoreCase(xmlAttributeString)) {
            return 1;
        }
        return "TALL".equalsIgnoreCase(xmlAttributeString) ? 2 : 3;
    }

    static View safedk_PlusOneButton_zza_10cf78883305328b8c93ff108a037220(PlusOneButton p0) {
        return p0.zzi;
    }

    private void safedk_PlusOneButton_zza_d8d22c1d6f99eb40f89c95afb0b89e20(Context p0) {
        if (this.zzi != null) {
            removeView(this.zzi);
        }
        this.zzi = zzm.zza(p0, this.mSize, this.zzj, this.zzk, this.zzl);
        setOnPlusOneClickListener(this.zzm);
        View view = this.zzi;
        if (view != null) {
            addView(view);
        }
    }

    static int safedk_PlusOneButton_zzb_91bd0dae8b995b8045b4c46d65e5f6db(PlusOneButton p0) {
        return p0.zzl;
    }

    static /* synthetic */ View zza(PlusOneButton plusOneButton) {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;->zza(Lcom/google/android/gms/plus/PlusOneButton;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusOneButton;->zza(Lcom/google/android/gms/plus/PlusOneButton;)Landroid/view/View;");
        View viewSafedk_PlusOneButton_zza_10cf78883305328b8c93ff108a037220 = safedk_PlusOneButton_zza_10cf78883305328b8c93ff108a037220(plusOneButton);
        startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusOneButton;->zza(Lcom/google/android/gms/plus/PlusOneButton;)Landroid/view/View;");
        return viewSafedk_PlusOneButton_zza_10cf78883305328b8c93ff108a037220;
    }

    private final void zza(Context context) {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;->zza(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusOneButton;->zza(Landroid/content/Context;)V");
            safedk_PlusOneButton_zza_d8d22c1d6f99eb40f89c95afb0b89e20(context);
            startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusOneButton;->zza(Landroid/content/Context;)V");
        }
    }

    static /* synthetic */ int zzb(PlusOneButton plusOneButton) {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;->zzb(Lcom/google/android/gms/plus/PlusOneButton;)I");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusOneButton;->zzb(Lcom/google/android/gms/plus/PlusOneButton;)I");
        int iSafedk_PlusOneButton_zzb_91bd0dae8b995b8045b4c46d65e5f6db = safedk_PlusOneButton_zzb_91bd0dae8b995b8045b4c46d65e5f6db(plusOneButton);
        startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusOneButton;->zzb(Lcom/google/android/gms/plus/PlusOneButton;)I");
        return iSafedk_PlusOneButton_zzb_91bd0dae8b995b8045b4c46d65e5f6db;
    }

    @Deprecated
    public final void initialize(String str, int i) {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;->initialize(Ljava/lang/String;I)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusOneButton;->initialize(Ljava/lang/String;I)V");
            safedk_PlusOneButton_initialize_e62f3093162efa0adeb177119b8472ea(str, i);
            startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusOneButton;->initialize(Ljava/lang/String;I)V");
        }
    }

    @Deprecated
    public final void initialize(String str, OnPlusOneClickListener onPlusOneClickListener) {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;->initialize(Ljava/lang/String;Lcom/google/android/gms/plus/PlusOneButton$OnPlusOneClickListener;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusOneButton;->initialize(Ljava/lang/String;Lcom/google/android/gms/plus/PlusOneButton$OnPlusOneClickListener;)V");
            safedk_PlusOneButton_initialize_4eb012b03af5ff5dbea75ac0c3d9b1fd(str, onPlusOneClickListener);
            startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusOneButton;->initialize(Ljava/lang/String;Lcom/google/android/gms/plus/PlusOneButton$OnPlusOneClickListener;)V");
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusOneButton;->onLayout(ZIIII)V");
        safedk_PlusOneButton_onLayout_bcced62703d88bedd09412b85f85b238(z, i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusOneButton;->onLayout(ZIIII)V");
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected final void onMeasure(int i, int i2) {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusOneButton;->onMeasure(II)V");
            safedk_PlusOneButton_onMeasure_5153c8a3ab8a1b11c9ae8bdb52932561(i, i2);
            startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusOneButton;->onMeasure(II)V");
        }
    }

    @VisibleForTesting
    @Deprecated
    public final void plusOneClick() {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;->plusOneClick()V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusOneButton;->plusOneClick()V");
            safedk_PlusOneButton_plusOneClick_750706bac5bdaaba62d78dc92458eca9();
            startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusOneButton;->plusOneClick()V");
        }
    }

    @Deprecated
    public void safedk_PlusOneButton_initialize_4eb012b03af5ff5dbea75ac0c3d9b1fd(String p0, OnPlusOneClickListener p1) {
        this.zzk = p0;
        this.zzl = 0;
        zza(getContext());
        setOnPlusOneClickListener(p1);
    }

    @Deprecated
    public void safedk_PlusOneButton_initialize_e62f3093162efa0adeb177119b8472ea(String p0, int p1) {
        Preconditions.checkState(getContext() instanceof Activity, "To use this method, the PlusOneButton must be placed in an Activity. Use initialize(String, OnPlusOneClickListener).");
        this.zzk = p0;
        this.zzl = p1;
        zza(getContext());
    }

    protected void safedk_PlusOneButton_onLayout_bcced62703d88bedd09412b85f85b238(boolean p0, int p1, int p2, int p3, int p4) {
        this.zzi.layout(0, 0, p3 - p1, p4 - p2);
    }

    protected void safedk_PlusOneButton_onMeasure_5153c8a3ab8a1b11c9ae8bdb52932561(int p0, int p1) {
        View view = this.zzi;
        measureChild(view, p0, p1);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @VisibleForTesting
    @Deprecated
    public void safedk_PlusOneButton_plusOneClick_750706bac5bdaaba62d78dc92458eca9() {
        this.zzi.performClick();
    }

    @Deprecated
    public void safedk_PlusOneButton_setAnnotation_2c788facca683a16f2f187857b121b3e(int p0) {
        this.zzj = p0;
        zza(getContext());
    }

    @VisibleForTesting
    @Deprecated
    public void safedk_PlusOneButton_setIntent_c4d7e8f67885da81866effebce915efd(Intent p0) {
        this.zzi.setTag(p0);
    }

    @Deprecated
    public void safedk_PlusOneButton_setOnPlusOneClickListener_bc3dc42143bf405387d7851072a05c2d(OnPlusOneClickListener p0) {
        this.zzm = p0;
        this.zzi.setOnClickListener(new DefaultOnPlusOneClickListener(p0));
    }

    @Deprecated
    public void safedk_PlusOneButton_setSize_50849c59ba2cd8f5459619b3f7fd416c(int p0) {
        this.mSize = p0;
        zza(getContext());
    }

    @Deprecated
    public final void setAnnotation(int i) {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;->setAnnotation(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusOneButton;->setAnnotation(I)V");
            safedk_PlusOneButton_setAnnotation_2c788facca683a16f2f187857b121b3e(i);
            startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusOneButton;->setAnnotation(I)V");
        }
    }

    @VisibleForTesting
    @Deprecated
    public final void setIntent(Intent intent) {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;->setIntent(Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusOneButton;->setIntent(Landroid/content/Intent;)V");
            safedk_PlusOneButton_setIntent_c4d7e8f67885da81866effebce915efd(intent);
            startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusOneButton;->setIntent(Landroid/content/Intent;)V");
        }
    }

    @Deprecated
    public final void setOnPlusOneClickListener(OnPlusOneClickListener onPlusOneClickListener) {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;->setOnPlusOneClickListener(Lcom/google/android/gms/plus/PlusOneButton$OnPlusOneClickListener;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusOneButton;->setOnPlusOneClickListener(Lcom/google/android/gms/plus/PlusOneButton$OnPlusOneClickListener;)V");
            safedk_PlusOneButton_setOnPlusOneClickListener_bc3dc42143bf405387d7851072a05c2d(onPlusOneClickListener);
            startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusOneButton;->setOnPlusOneClickListener(Lcom/google/android/gms/plus/PlusOneButton$OnPlusOneClickListener;)V");
        }
    }

    @Deprecated
    public final void setSize(int i) {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/PlusOneButton;->setSize(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/PlusOneButton;->setSize(I)V");
            safedk_PlusOneButton_setSize_50849c59ba2cd8f5459619b3f7fd416c(i);
            startTimeStats.stopMeasure("Lcom/google/android/gms/plus/PlusOneButton;->setSize(I)V");
        }
    }
}
