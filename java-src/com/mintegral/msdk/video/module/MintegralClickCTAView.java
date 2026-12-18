package com.mintegral.msdk.video.module;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.mintegral.msdk.base.common.c.b;
import com.mintegral.msdk.video.module.a.a.e;
import com.mintegral.msdk.widget.a;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class MintegralClickCTAView extends MintegralBaseView {
    private ViewGroup f;
    private ImageView g;
    private TextView h;
    private TextView i;
    private String j;

    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralClickCTAView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickCTAView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickCTAView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralClickCTAView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickCTAView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickCTAView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    static /* synthetic */ void a(MintegralClickCTAView mintegralClickCTAView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->a(Lcom/mintegral/msdk/video/module/MintegralClickCTAView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->a(Lcom/mintegral/msdk/video/module/MintegralClickCTAView;)V");
            safedk_MintegralClickCTAView_a_b3cd5c0adf3ce3526b734bb8561ee6ab(mintegralClickCTAView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->a(Lcom/mintegral/msdk/video/module/MintegralClickCTAView;)V");
        }
    }

    private void b() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->b()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->b()V");
            safedk_MintegralClickCTAView_b_77a3fb4b07f56a8c761a36d06075c86c();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->b()V");
        }
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView
    protected final void a() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->a()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.a();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->a()V");
        safedk_MintegralClickCTAView_a_683936fea72695b9a6dc54653bb007f0();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->a()V");
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView
    public void init(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->init(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->init(Landroid/content/Context;)V");
            safedk_MintegralClickCTAView_init_5afec926e3cb6204cb1aa19387058f6c(context);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->init(Landroid/content/Context;)V");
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

    public void preLoadData() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->preLoadData()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->preLoadData()V");
            safedk_MintegralClickCTAView_preLoadData_7ef7bb93e61348d1d152bd70ddb9065b();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->preLoadData()V");
        }
    }

    public void setUnitId(String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->setUnitId(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->setUnitId(Ljava/lang/String;)V");
            safedk_MintegralClickCTAView_setUnitId_a27943311af6b3040f69e2c8ca3bb693(str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickCTAView;->setUnitId(Ljava/lang/String;)V");
        }
    }

    static void safedk_MintegralClickCTAView_a_b3cd5c0adf3ce3526b734bb8561ee6ab(MintegralClickCTAView p0) {
        p0.b();
    }

    public void safedk_MintegralClickCTAView_setUnitId_a27943311af6b3040f69e2c8ca3bb693(String p0) {
        this.j = p0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralClickCTAView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickCTAView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralClickCTAView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralClickCTAView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickCTAView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralClickCTAView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    public void safedk_MintegralClickCTAView_init_5afec926e3cb6204cb1aa19387058f6c(Context p0) {
        int iFindLayout = findLayout("mintegral_reward_clickable_cta");
        if (iFindLayout >= 0) {
            this.c.inflate(iFindLayout, this);
            this.f = (ViewGroup) findViewById(findID("mintegral_viewgroup_ctaroot"));
            this.g = (ImageView) findViewById(findID("mintegral_iv_appicon"));
            this.h = (TextView) findViewById(findID("mintegral_tv_desc"));
            this.i = (TextView) findViewById(findID("mintegral_tv_install"));
            this.e = isNotNULL(this.f, this.g, this.h, this.i);
            a();
            setWrapContent();
        }
    }

    protected void safedk_MintegralClickCTAView_a_683936fea72695b9a6dc54653bb007f0() {
        super.a();
        if (this.e) {
            this.i.setOnClickListener(new a() { // from class: com.mintegral.msdk.video.module.MintegralClickCTAView.1
                @Override // com.mintegral.msdk.widget.a
                protected final void a() {
                    MintegralClickCTAView.this.d.a(105, "");
                }
            });
        }
    }

    public void safedk_MintegralClickCTAView_preLoadData_7ef7bb93e61348d1d152bd70ddb9065b() {
        if (this.e && this.b != null) {
            this.i.setText(this.b.getAdCall());
            if (!TextUtils.isEmpty(this.b.getIconUrl())) {
                this.h.setText(this.b.getAppName());
                b.a(this.a.getApplicationContext()).a(this.b.getIconUrl(), new e(this.g, this.b, this.j) { // from class: com.mintegral.msdk.video.module.MintegralClickCTAView.2
                    @Override // com.mintegral.msdk.video.module.a.a.e, com.mintegral.msdk.base.common.c.c
                    public final void onFailedLoad(String str, String str2) {
                        super.onFailedLoad(str, str2);
                        MintegralClickCTAView.a(MintegralClickCTAView.this);
                    }
                });
                return;
            }
            b();
        }
    }

    private void safedk_MintegralClickCTAView_b_77a3fb4b07f56a8c761a36d06075c86c() {
        this.f.setBackgroundColor(0);
        this.g.setVisibility(8);
        this.h.setVisibility(8);
    }
}
