package com.my.target;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.NonNull;
import android.util.Base64;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.my.target.common.models.ImageData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.myTargetCameraBridge;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.FetchService;

/* JADX INFO: compiled from: FooterView.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class ec extends RelativeLayout {
    private final boolean aW;

    @NonNull
    private final cm aw;

    @NonNull
    private final RelativeLayout br;

    @NonNull
    private final ImageView bs;

    @NonNull
    private final ImageView bt;

    @NonNull
    private final View.OnClickListener bu;

    /* JADX WARN: Illegal instructions before constructor call */
    public ec(@NonNull Context context, @NonNull cm cmVar, boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ec;-><init>(Landroid/content/Context;Lcom/my/target/cm;Z)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cmVar, z, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ec;-><init>(Landroid/content/Context;Lcom/my/target/cm;Z)V");
    }

    final void H() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ec;->H()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ec;->H()V");
            safedk_ec_H_e3edae4d4f95eeab711c246bf4650857();
            startTimeStats.stopMeasure("Lcom/my/target/ec;->H()V");
        }
    }

    final void a(int i, boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ec;->a(IZ)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ec;->a(IZ)V");
            safedk_ec_a_900fcb12e900c6afdb290ddcef4b8b09(i, z);
            startTimeStats.stopMeasure("Lcom/my/target/ec;->a(IZ)V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public final void setBanner(com.my.target.core.models.banners.h banner) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ec;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ec;->setBanner(Lcom/my/target/core/models/banners/h;)V");
            safedk_ec_setBanner_2ac84fe6430c65ddda4cb21cfe306d7a(banner);
            startTimeStats.stopMeasure("Lcom/my/target/ec;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ec(Context p1, cm p2, boolean p3, StartTimeStats p4) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ec;-><init>(Landroid/content/Context;Lcom/my/target/cm;Z)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ec;-><init>(Landroid/content/Context;Lcom/my/target/cm;Z)V")) {
            return;
        }
        super(p1);
        this.br = new RelativeLayout(p1);
        this.bs = new ImageView(p1);
        cm.a(this.bs, "logo_image");
        this.bt = new ImageView(p1);
        cm.a(this.bt, "store_image");
        this.aw = p2;
        this.aW = p3;
        this.bu = new a(p1, (byte) 0);
    }

    public void safedk_ec_setBanner_2ac84fe6430c65ddda4cb21cfe306d7a(com.my.target.core.models.banners.h p0) {
        ImageData storeIcon = p0.getStoreIcon();
        if ("store".equals(p0.getNavigationType()) && storeIcon != null && storeIcon.getData() != null) {
            this.bt.setImageBitmap(storeIcon.getData());
        }
    }

    void safedk_ec_H_e3edae4d4f95eeab711c246bf4650857() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12, -1);
        this.br.setLayoutParams(layoutParams);
        ImageView imageView = this.bs;
        Context context = getContext();
        byte[] bArrDecode = Base64.decode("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", 0);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = FetchService.ACTION_LOGGING;
        options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
        imageView.setImageBitmap(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
        RelativeLayout relativeLayout = this.br;
        ImageView imageView2 = this.bs;
        if (imageView2 != null) {
            relativeLayout.addView(imageView2);
        }
        RelativeLayout relativeLayout2 = this.br;
        ImageView imageView3 = this.bt;
        if (imageView3 != null) {
            relativeLayout2.addView(imageView3);
        }
        RelativeLayout relativeLayout3 = this.br;
        if (relativeLayout3 != null) {
            addView(relativeLayout3);
        }
    }

    void safedk_ec_a_900fcb12e900c6afdb290ddcef4b8b09(int p0, boolean p1) {
        int i = p0 / 3;
        if (this.aW) {
            i = p0 / 5;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, i);
        if (p1) {
            layoutParams.setMargins(this.aw.n(8), this.aw.n(4), this.aw.n(8), this.aw.n(16));
        } else {
            layoutParams.setMargins(this.aw.n(24), this.aw.n(16), this.aw.n(18), this.aw.n(16));
        }
        layoutParams.addRule(15, -1);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.addRule(20);
        } else {
            layoutParams.addRule(9);
        }
        this.bt.setScaleType(ImageView.ScaleType.FIT_START);
        this.bt.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, i);
        if (p1) {
            layoutParams2.setMargins(this.aw.n(8), this.aw.n(4), this.aw.n(8), this.aw.n(16));
        } else {
            layoutParams2.setMargins(this.aw.n(24), this.aw.n(16), this.aw.n(24), this.aw.n(16));
        }
        layoutParams2.addRule(15, -1);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.addRule(21);
        } else {
            layoutParams2.addRule(11);
        }
        this.bs.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.bs.setLayoutParams(layoutParams2);
        this.bs.setOnClickListener(this.bu);
    }

    /* JADX INFO: compiled from: FooterView.java */
    private static class a implements View.OnClickListener {

        @NonNull
        private final Context context;

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, "com.my.target");
            myTargetCameraBridge.activityStartActivity(p0, p1);
        }

        public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
        }

        /* synthetic */ a(Context context, byte b) {
            this(context);
        }

        private a(@NonNull Context context) {
            this.context = context;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://target.my.com/"));
                if (!(this.context instanceof Activity)) {
                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                }
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, intent);
            } catch (Throwable th) {
                g.a(th.getMessage());
            }
        }
    }
}
