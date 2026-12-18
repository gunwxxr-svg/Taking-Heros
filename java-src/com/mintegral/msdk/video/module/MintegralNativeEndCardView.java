package com.mintegral.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mintegral.msdk.base.common.c.b;
import com.mintegral.msdk.base.controller.a;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.l;
import com.mintegral.msdk.video.module.a.a.e;
import com.mintegral.msdk.video.module.a.a.j;
import com.mintegral.msdk.videocommon.view.StarLevelView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class MintegralNativeEndCardView extends MintegralBaseView {
    private ViewGroup f;
    private ViewGroup g;
    private ImageView h;
    private ImageView i;
    private TextView j;
    private TextView k;
    private StarLevelView l;
    private View m;
    private View n;
    private String o;

    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralNativeEndCardView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralNativeEndCardView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    private void a(View view) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->a(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->a(Landroid/view/View;)V");
            safedk_MintegralNativeEndCardView_a_d172683c4921590cce0c4e5bfd94da3b(view);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->a(Landroid/view/View;)V");
        }
    }

    private void b() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->b()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->b()V");
            safedk_MintegralNativeEndCardView_b_ec6d77cbcfedaf4eb04d6a2aeb96b263();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->b()V");
        }
    }

    private boolean b(View view) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->b(Landroid/view/View;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->b(Landroid/view/View;)Z");
        boolean zSafedk_MintegralNativeEndCardView_b_960359cf0d2b0eb63cb21dcde03b0320 = safedk_MintegralNativeEndCardView_b_960359cf0d2b0eb63cb21dcde03b0320(view);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->b(Landroid/view/View;)Z");
        return zSafedk_MintegralNativeEndCardView_b_960359cf0d2b0eb63cb21dcde03b0320;
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView
    protected final void a() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->a()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.a();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->a()V");
        safedk_MintegralNativeEndCardView_a_75a29138353f06380689b2046718b253();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->a()V");
    }

    public boolean canBackPress() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->canBackPress()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->canBackPress()Z");
        boolean zSafedk_MintegralNativeEndCardView_canBackPress_5150198e015704daf0d49bd2da20cd2c = safedk_MintegralNativeEndCardView_canBackPress_5150198e015704daf0d49bd2da20cd2c();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->canBackPress()Z");
        return zSafedk_MintegralNativeEndCardView_canBackPress_5150198e015704daf0d49bd2da20cd2c;
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView
    public void init(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->init(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->init(Landroid/content/Context;)V");
            safedk_MintegralNativeEndCardView_init_037df025c5278b558cd2f98dc8a8211b(context);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->init(Landroid/content/Context;)V");
        }
    }

    public void notifyShowListener() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->notifyShowListener()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->notifyShowListener()V");
            safedk_MintegralNativeEndCardView_notifyShowListener_dd22ab194c0acf14105155f9cc9b5549();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->notifyShowListener()V");
        }
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->onSelfConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onSelfConfigurationChanged(configuration);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->onSelfConfigurationChanged(Landroid/content/res/Configuration;)V");
        safedk_MintegralNativeEndCardView_onSelfConfigurationChanged_b8b7344784cb5f3d1a3fea0092221938(configuration);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->onSelfConfigurationChanged(Landroid/content/res/Configuration;)V");
    }

    public void preLoadData() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->preLoadData()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->preLoadData()V");
            safedk_MintegralNativeEndCardView_preLoadData_0aaf34d80b139b2d1fe906c43dc175ee();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->preLoadData()V");
        }
    }

    public void setUnitId(String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->setUnitId(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->setUnitId(Ljava/lang/String;)V");
            safedk_MintegralNativeEndCardView_setUnitId_254cc2b0a82ca61626dfe09a08fcf530(str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;->setUnitId(Ljava/lang/String;)V");
        }
    }

    public void safedk_MintegralNativeEndCardView_setUnitId_254cc2b0a82ca61626dfe09a08fcf530(String p0) {
        this.o = p0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralNativeEndCardView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralNativeEndCardView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralNativeEndCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    public void safedk_MintegralNativeEndCardView_preLoadData_0aaf34d80b139b2d1fe906c43dc175ee() {
        if (this.b != null && this.e) {
            b.a(this.a.getApplicationContext()).a(this.b.getImageUrl(), new e(this.h, this.b, this.o));
            b.a(this.a.getApplicationContext()).a(this.b.getIconUrl(), new j(this.i, l.a(a.d().i(), 8.0f)));
            this.j.setText(this.b.getAppName());
            this.k.setText(this.b.getAppDesc());
            this.l.removeAllViews();
            double rating = this.b.getRating();
            if (rating <= 0.0d) {
                rating = 5.0d;
            }
            this.l.initScore(rating);
        }
    }

    public void safedk_MintegralNativeEndCardView_onSelfConfigurationChanged_b8b7344784cb5f3d1a3fea0092221938(Configuration p0) {
        super.onSelfConfigurationChanged(p0);
        if (p0.orientation == 2) {
            removeView(this.f);
            a(this.g);
        } else {
            removeView(this.g);
            a(this.f);
        }
    }

    public boolean safedk_MintegralNativeEndCardView_canBackPress_5150198e015704daf0d49bd2da20cd2c() {
        return this.m != null && this.m.getVisibility() == 0;
    }

    public void safedk_MintegralNativeEndCardView_notifyShowListener_dd22ab194c0acf14105155f9cc9b5549() {
        this.d.a(110, "");
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    private void safedk_MintegralNativeEndCardView_a_d172683c4921590cce0c4e5bfd94da3b(View p0) {
        if (p0 == null) {
            init(this.a);
            preLoadData();
            return;
        }
        if (p0.getParent() != null) {
            ((ViewGroup) p0.getParent()).removeView(p0);
            if (p0 != null) {
                addView(p0);
            }
        } else {
            addView(p0);
        }
        b(p0);
        a();
        b();
    }

    private void safedk_MintegralNativeEndCardView_b_ec6d77cbcfedaf4eb04d6a2aeb96b263() {
        float f;
        float f2;
        if (this.e) {
            float f3 = l.f(this.a);
            if (isLandscape()) {
                f2 = f3 * 0.6f;
                float f4 = (f2 * 627.0f) / 1200.0f;
                int iA = l.a(this.a.getApplicationContext(), 20.0f);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.g.findViewById(findID("mintegral_view_shadow")).getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new RelativeLayout.LayoutParams(iA, -1);
                }
                layoutParams.leftMargin = (int) (f2 - iA);
                f = f4;
            } else {
                f = (f3 * 627.0f) / 1200.0f;
                f2 = f3;
            }
            ViewGroup.LayoutParams layoutParams2 = this.h.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
            }
            layoutParams2.width = (int) f2;
            layoutParams2.height = (int) f;
        }
    }

    protected void safedk_MintegralNativeEndCardView_a_75a29138353f06380689b2046718b253() {
        if (this.e) {
            this.m.setOnClickListener(new View.OnClickListener() { // from class: com.mintegral.msdk.video.module.MintegralNativeEndCardView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MintegralNativeEndCardView.this.d.a(104, "");
                }
            });
            this.n.setOnClickListener(new com.mintegral.msdk.widget.a() { // from class: com.mintegral.msdk.video.module.MintegralNativeEndCardView.2
                @Override // com.mintegral.msdk.widget.a
                protected final void a() {
                    MintegralNativeEndCardView.this.d.a(105, "");
                }
            });
            this.i.setOnClickListener(new com.mintegral.msdk.widget.a() { // from class: com.mintegral.msdk.video.module.MintegralNativeEndCardView.3
                @Override // com.mintegral.msdk.widget.a
                protected final void a() {
                    MintegralNativeEndCardView.this.d.a(105, "");
                }
            });
            this.h.setOnClickListener(new com.mintegral.msdk.widget.a() { // from class: com.mintegral.msdk.video.module.MintegralNativeEndCardView.4
                @Override // com.mintegral.msdk.widget.a
                protected final void a() {
                    MintegralNativeEndCardView.this.d.a(105, "");
                }
            });
        }
    }

    private boolean safedk_MintegralNativeEndCardView_b_960359cf0d2b0eb63cb21dcde03b0320(View p0) {
        try {
            this.h = (ImageView) p0.findViewById(findID("mintegral_iv_adbanner"));
            this.i = (ImageView) p0.findViewById(findID("mintegral_iv_icon"));
            this.j = (TextView) p0.findViewById(findID("mintegral_tv_apptitle"));
            this.k = (TextView) p0.findViewById(findID("mintegral_tv_appdesc"));
            this.l = (StarLevelView) p0.findViewById(findID("mintegral_sv_starlevel"));
            this.m = p0.findViewById(findID("mintegral_iv_close"));
            this.n = p0.findViewById(findID("mintegral_tv_cta"));
            return isNotNULL(this.h, this.i, this.j, this.k, this.l, this.m, this.n);
        } catch (Throwable th) {
            h.c(MintegralBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    public void safedk_MintegralNativeEndCardView_init_037df025c5278b558cd2f98dc8a8211b(Context p0) {
        boolean zB;
        String str = "mintegral_reward_endcard_native_hor";
        if (isLandscape()) {
            str = "mintegral_reward_endcard_native_land";
        }
        int iFindLayout = findLayout(str);
        if (iFindLayout <= 0) {
            return;
        }
        if (isLandscape()) {
            this.g = (ViewGroup) this.c.inflate(iFindLayout, (ViewGroup) null);
            ViewGroup viewGroup = this.g;
            if (viewGroup != null) {
                addView(viewGroup);
            }
            zB = b(this.g);
        } else {
            this.f = (ViewGroup) this.c.inflate(iFindLayout, (ViewGroup) null);
            ViewGroup viewGroup2 = this.f;
            if (viewGroup2 != null) {
                addView(viewGroup2);
            }
            zB = b(this.f);
        }
        this.e = zB;
        a();
        b();
    }
}
