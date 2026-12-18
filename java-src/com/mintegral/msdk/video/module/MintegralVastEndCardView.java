package com.mintegral.msdk.video.module;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mintegral.msdk.widget.a;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class MintegralVastEndCardView extends MintegralBaseView {
    private ViewGroup f;
    private View g;
    private View h;

    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralVastEndCardView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralVastEndCardView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView
    protected final void a() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;->a()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.a();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;->a()V");
        safedk_MintegralVastEndCardView_a_e0e3a58327eccc017b4f4e82d803bfda();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;->a()V");
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView
    public void init(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;->init(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;->init(Landroid/content/Context;)V");
            safedk_MintegralVastEndCardView_init_7ceb73f9cf073b15a06efc80afb427ee(context);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;->init(Landroid/content/Context;)V");
        }
    }

    public void notifyShowListener() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;->notifyShowListener()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;->notifyShowListener()V");
            safedk_MintegralVastEndCardView_notifyShowListener_5ce3338c808febe7d5980722dd6e51fe();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;->notifyShowListener()V");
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
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;->preLoadData()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;->preLoadData()V");
            safedk_MintegralVastEndCardView_preLoadData_9fb080dcc6c2e1b9bc039a102fb22944();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;->preLoadData()V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralVastEndCardView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralVastEndCardView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralVastEndCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    public void safedk_MintegralVastEndCardView_init_7ceb73f9cf073b15a06efc80afb427ee(Context p0) {
        int iFindLayout = findLayout("mintegral_reward_endcard_vast");
        if (iFindLayout >= 0) {
            this.c.inflate(iFindLayout, this);
            this.f = (ViewGroup) findViewById(findID("mintegral_rl_content"));
            this.g = findViewById(findID("mintegral_iv_vastclose"));
            this.h = findViewById(findID("mintegral_iv_vastok"));
            this.e = isNotNULL(this.f, this.g, this.h);
            a();
            if (!this.e) {
                return;
            }
            setMatchParent();
            setBackgroundResource(findColor("mintegral_reward_endcard_vast_bg"));
            setClickable(true);
            ((RelativeLayout.LayoutParams) this.f.getLayoutParams()).addRule(13, -1);
        }
    }

    protected void safedk_MintegralVastEndCardView_a_e0e3a58327eccc017b4f4e82d803bfda() {
        super.a();
        if (this.e) {
            this.g.setOnClickListener(new View.OnClickListener() { // from class: com.mintegral.msdk.video.module.MintegralVastEndCardView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MintegralVastEndCardView.this.d.a(104, "");
                }
            });
            this.h.setOnClickListener(new a() { // from class: com.mintegral.msdk.video.module.MintegralVastEndCardView.2
                @Override // com.mintegral.msdk.widget.a
                protected final void a() {
                    MintegralVastEndCardView.this.d.a(108, "");
                }
            });
        }
    }

    public void safedk_MintegralVastEndCardView_preLoadData_9fb080dcc6c2e1b9bc039a102fb22944() {
    }

    public void safedk_MintegralVastEndCardView_notifyShowListener_5ce3338c808febe7d5980722dd6e51fe() {
        this.d.a(111, "");
    }
}
