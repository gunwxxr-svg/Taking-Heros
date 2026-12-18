package com.mintegral.msdk.reward.player;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.l;
import com.mintegral.msdk.base.utils.q;
import com.mintegral.msdk.base.utils.t;
import com.mintegral.msdk.mtgjscommon.windvane.WindVaneWebView;
import com.mintegral.msdk.out.Campaign;
import com.mintegral.msdk.video.js.activity.VideoWebViewActivity;
import com.mintegral.msdk.video.module.MintegralContainerView;
import com.mintegral.msdk.video.module.MintegralVideoView;
import com.mintegral.msdk.video.module.a.a.f;
import com.mintegral.msdk.video.module.a.a.m;
import com.mintegral.msdk.video.module.a.a.n;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MTGRewardVideoActivity extends VideoWebViewActivity {
    public static final String INTENT_ISIV = "isIV";
    public static final String INTENT_MUTE = "mute";
    public static final String INTENT_REWARD = "reward";
    public static final String INTENT_UNITID = "unitId";
    public static final String INTENT_USERID = "userId";
    private View a;
    private String b;
    private String c;
    private com.mintegral.msdk.videocommon.b.c d;
    private int e;
    private CampaignEx f;
    private com.mintegral.msdk.videocommon.e.c g;
    private com.mintegral.msdk.videocommon.download.a h;
    private com.mintegral.msdk.reward.a.d i;
    private boolean j;
    private boolean k;
    private boolean l;
    private Runnable m;

    /* JADX WARN: Illegal instructions before constructor call */
    public MTGRewardVideoActivity() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/reward/player/MTGRewardVideoActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/reward/player/MTGRewardVideoActivity;-><init>()V");
    }

    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    @Override // com.mintegral.msdk.video.js.activity.VideoWebViewActivity, com.mintegral.msdk.video.js.activity.AbstractActivity, com.mintegral.msdk.video.js.activity.AbstractJSActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mintegral.msdk");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.mintegral.msdk.video.js.activity.AbstractActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/reward/player/MTGRewardVideoActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/reward/player/MTGRewardVideoActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_MTGRewardVideoActivity_onCreate_b2238018d4474c587e2ef7989d0a4052(bundle);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/reward/player/MTGRewardVideoActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // com.mintegral.msdk.video.js.activity.VideoWebViewActivity, com.mintegral.msdk.video.js.activity.AbstractJSActivity, android.app.Activity
    public void onDestroy() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/reward/player/MTGRewardVideoActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/reward/player/MTGRewardVideoActivity;->onDestroy()V");
        safedk_MTGRewardVideoActivity_onDestroy_3118b4db16aa3bb22a36201ffceef541();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/reward/player/MTGRewardVideoActivity;->onDestroy()V");
    }

    private MTGRewardVideoActivity(StartTimeStats p1) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/reward/player/MTGRewardVideoActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/reward/player/MTGRewardVideoActivity;-><init>()V")) {
            this.e = 2;
            this.j = false;
            this.k = false;
            this.l = false;
            this.m = new Runnable() { // from class: com.mintegral.msdk.reward.player.MTGRewardVideoActivity.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (MTGRewardVideoActivity.this.a != null) {
                        MTGRewardVideoActivity.this.a.setVisibility(8);
                    }
                }
            };
        }
    }

    static /* synthetic */ boolean c(MTGRewardVideoActivity mTGRewardVideoActivity) {
        mTGRewardVideoActivity.j = true;
        return true;
    }

    public void safedk_MTGRewardVideoActivity_onCreate_b2238018d4474c587e2ef7989d0a4052(Bundle p0) {
        super.onCreate(p0);
        int iA = q.a(getApplicationContext(), "mintegral_reward_activity_open", "anim");
        int iA2 = q.a(getApplicationContext(), "mintegral_reward_activity_stay", "anim");
        if (iA > 1 && iA2 > 1) {
            overridePendingTransition(iA, iA2);
        }
    }

    @Override // com.mintegral.msdk.video.js.activity.AbstractJSActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.l = true;
        try {
            getJSVideoModule().videoOperate(2);
        } catch (Throwable th) {
            h.c("AbstractJSActivity", th.getMessage(), th);
        }
    }

    @Override // com.mintegral.msdk.video.js.activity.VideoWebViewActivity, com.mintegral.msdk.video.js.activity.AbstractJSActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        try {
            if (this.l) {
                getJSVideoModule().videoOperate(1);
            }
            l.a(getWindow().getDecorView());
        } catch (Throwable th) {
            h.c("AbstractJSActivity", th.getMessage(), th);
        }
    }

    public void safedk_MTGRewardVideoActivity_onDestroy_3118b4db16aa3bb22a36201ffceef541() {
        super.onDestroy();
        if (!this.k) {
            a();
        }
    }

    @Override // com.mintegral.msdk.video.js.activity.VideoWebViewActivity, android.app.Activity
    public void finish() {
        super.finish();
        a();
    }

    @Override // com.mintegral.msdk.video.js.activity.AbstractActivity
    public boolean checkEnv(Intent intent) {
        CampaignEx.b rewardTemplateMode;
        boolean zA = false;
        this.b = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "unitId");
        this.c = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "userId");
        this.e = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, "mute", 2);
        this.mIsIV = safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(intent, INTENT_ISIV, false);
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "reward");
        if (TextUtils.isEmpty(this.b)) {
            return false;
        }
        com.mintegral.msdk.videocommon.e.b.a();
        this.g = com.mintegral.msdk.videocommon.e.b.a(com.mintegral.msdk.base.controller.a.d().k(), this.b);
        if (this.g == null) {
            this.g = com.mintegral.msdk.videocommon.e.b.d();
        }
        this.h = com.mintegral.msdk.videocommon.download.c.getInstance().a(this.b);
        if (this.h != null) {
            this.f = this.h.k();
            this.h.a(true);
            this.h.b(false);
        }
        this.d = com.mintegral.msdk.videocommon.b.c.a(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
        this.i = com.mintegral.msdk.reward.b.a.b.get(this.b);
        if (this.h == null || this.f == null || this.d == null) {
            return false;
        }
        this.i = new com.mintegral.msdk.reward.c.b(this.g, this.i);
        registerErrorListener(new com.mintegral.msdk.reward.c.d(this.i));
        com.mintegral.msdk.videocommon.e.c cVar = this.g;
        CampaignEx campaignEx = this.f;
        if (campaignEx != null && (rewardTemplateMode = campaignEx.getRewardTemplateMode()) != null) {
            zA = a(rewardTemplateMode.b());
        }
        if (!zA && cVar != null) {
            a(this.g.a());
        }
        return true;
    }

    @Override // com.mintegral.msdk.video.js.activity.VideoWebViewActivity, com.mintegral.msdk.video.js.activity.AbstractActivity
    protected void loadVideoData() {
        registerJsFactory(new com.mintegral.msdk.video.js.a.c(this, this.windVaneWebView, this.mintegralVideoView, this.mintegralContainerView, getCampaignEx()));
        WindVaneWebView windVaneWebView = this.windVaneWebView;
        com.mintegral.msdk.videocommon.download.c.getInstance().a(true);
        getJSCommon().a(this.e);
        getJSCommon().a(this.b);
        getJSCommon().a(this.g);
        getJSCommon().a(new c(this, (byte) 0));
        if (windVaneWebView != null) {
            ViewGroup viewGroup = (ViewGroup) findViewById(q.a(getApplicationContext(), "mintegral_video_templete_webview_parent", "id"));
            windVaneWebView.setApiManagerContext(this);
            if (windVaneWebView.getParent() != null) {
                defaultLoad(0, "preload template webview is null or load error");
                return;
            }
            if (windVaneWebView.getObject() instanceof com.mintegral.msdk.video.js.b.h) {
                getJSContainerModule().readyStatus(((com.mintegral.msdk.video.js.b.h) windVaneWebView.getObject()).g());
                super.loadVideoData();
                ((com.mintegral.msdk.video.js.b.b) getJSCommon()).e.a();
            }
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (windVaneWebView != null) {
                viewGroup.addView(windVaneWebView, layoutParams);
                return;
            }
            return;
        }
        defaultLoad(0, "preload template webview is null or load error");
    }

    @Override // com.mintegral.msdk.video.js.activity.VideoWebViewActivity
    public void loadModuleDatas() {
        byte b2 = 0;
        this.mintegralVideoView.setSoundState(this.e);
        this.mintegralVideoView.setCampaign(this.f);
        this.mintegralVideoView.setPlayURL(b());
        this.mintegralVideoView.setVideoSkipTime(this.g.e());
        this.mintegralVideoView.setBufferTimeout(c());
        this.mintegralVideoView.setNotifyListener(new n(this.jsFactory, this.f, this.d, this.h, this.b, this.g.g(), this.g.e(), new d(this, b2)));
        this.mintegralContainerView.setCampaign(this.f);
        this.mintegralContainerView.setUnitID(this.b);
        this.mintegralContainerView.setCloseDelayTime(this.g.k());
        this.mintegralContainerView.setVideoInteractiveType(this.g.i());
        this.mintegralContainerView.setEndscreenType(this.g.m());
        if (this.f.getPlayable_ads_without_video() == 2) {
            this.mintegralContainerView.setNotifyListener(new com.mintegral.msdk.video.module.a.a.h(this.f, this.h, this.d, this.b, new b(this, b2)));
            this.mintegralContainerView.preLoadData();
            this.mintegralContainerView.showPlayableView();
        } else {
            this.mintegralContainerView.setNotifyListener(new com.mintegral.msdk.video.module.a.a.c(this.jsFactory, this.f, this.d, this.h, this.b, new a(this, this.f)));
            this.mintegralContainerView.preLoadData();
            this.mintegralVideoView.preLoadData();
        }
    }

    @Override // com.mintegral.msdk.video.js.activity.AbstractActivity
    public void receiveSuccess() {
        super.receiveSuccess();
        h.a("AbstractJSActivity", "receiveSuccess ,start hybrid");
        this.mHandler.removeCallbacks(this.jsbridgeConnectTimeout);
        this.mHandler.postDelayed(this.m, 250L);
    }

    @Override // com.mintegral.msdk.video.js.activity.VideoWebViewActivity, com.mintegral.msdk.video.js.activity.AbstractActivity
    public void defaultLoad(int i, String str) {
        byte b2 = 0;
        super.defaultLoad(i, str);
        h.a("AbstractJSActivity", "hybrid load error ,start defaultLoad,desc:" + str);
        if (isLoadSuccess()) {
            if (this.f.getPlayable_ads_without_video() == 2) {
                this.mintegralContainerView.setCampaign(this.f);
                this.mintegralContainerView.setUnitID(this.b);
                this.mintegralContainerView.setCloseDelayTime(this.g.k());
                this.mintegralContainerView.setNotifyListener(new com.mintegral.msdk.video.module.a.a.h(this.f, this.h, this.d, this.b, new b(this, b2)));
                this.mintegralContainerView.preLoadData();
                this.mintegralContainerView.showPlayableView();
                return;
            }
            a(i, str);
            this.a.setVisibility(8);
            loadModuleDatas();
            this.mintegralVideoView.setNotifyListener(new m(this.mintegralVideoView, this.mintegralContainerView, this.f, this.d, this.h, this.b, this.g.g(), this.g.e(), new d(this, b2)));
            this.mintegralVideoView.defaultShow();
            this.mintegralContainerView.setNotifyListener(new com.mintegral.msdk.video.module.a.a.b(this.mintegralVideoView, this.mintegralContainerView, this.f, this.d, this.h, this.b, new a(this, this.f)));
            this.mintegralContainerView.defaultShow();
            return;
        }
        a(i, str);
        finish();
    }

    @Override // com.mintegral.msdk.video.js.activity.VideoWebViewActivity
    public VideoWebViewActivity.a getH5Templete() {
        return null;
    }

    @Override // com.mintegral.msdk.video.js.activity.AbstractActivity
    public int getLayoutID() {
        return findLayout("mintegral_reward_activity_video_templete");
    }

    @Override // com.mintegral.msdk.video.js.activity.VideoWebViewActivity
    public WindVaneWebView findWindVaneWebView() {
        try {
            com.mintegral.msdk.videocommon.a.C0131a c0131aA = com.mintegral.msdk.videocommon.a.a(this.f);
            if (c0131aA != null && c0131aA.b()) {
                com.mintegral.msdk.videocommon.a.b(this.f);
                return c0131aA.a();
            }
        } catch (Exception e) {
            if (MIntegralConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return null;
    }

    @Override // com.mintegral.msdk.video.js.activity.VideoWebViewActivity
    public MintegralVideoView findMintegralVideoView() {
        return (MintegralVideoView) findViewById(findID("mintegral_video_templete_videoview"));
    }

    @Override // com.mintegral.msdk.video.js.activity.VideoWebViewActivity
    public MintegralContainerView findMintegralContainerView() {
        return (MintegralContainerView) findViewById(findID("mintegral_video_templete_container"));
    }

    @Override // com.mintegral.msdk.video.js.activity.VideoWebViewActivity
    public boolean initViews() {
        this.a = findViewById(findID("mintegral_video_templete_progressbar"));
        return this.a != null;
    }

    @Override // com.mintegral.msdk.video.js.activity.VideoWebViewActivity
    public CampaignEx getCampaignEx() {
        return this.f;
    }

    @Override // com.mintegral.msdk.video.js.activity.AbstractJSActivity
    public boolean canBackPress() {
        return this.mintegralContainerView == null || this.mintegralContainerView.canBackPress();
    }

    @Override // com.mintegral.msdk.video.js.activity.AbstractJSActivity, android.app.Activity
    public void onBackPressed() {
        if (this.mintegralContainerView != null && this.mintegralContainerView.endcardIsPlayable()) {
            if (canBackPress()) {
                finish();
                return;
            }
            return;
        }
        super.onBackPressed();
    }

    private void a() {
        try {
            this.k = true;
            if (this.i != null) {
                this.i.a(this.j, this.d);
            }
            this.mHandler.removeCallbacks(this.m);
            com.mintegral.msdk.reward.b.a.b();
            if (!this.mIsIV && this.j) {
                h.a("AbstractJSActivity", "sendToServerRewardInfo");
                com.mintegral.msdk.video.module.b.a.a(this.f, this.d, this.b, this.c);
            }
            com.mintegral.msdk.videocommon.a.b(this.f);
        } catch (Throwable th) {
            h.c("AbstractJSActivity", th.getMessage(), th);
        }
    }

    private void a(int i, String str) {
        try {
            com.mintegral.msdk.base.entity.n nVar = new com.mintegral.msdk.base.entity.n();
            nVar.i("2000037");
            nVar.e("code=" + i + ",desc=" + str);
            String strD = "";
            if (this.f != null && this.f.getRewardTemplateMode() != null) {
                strD = this.f.getRewardTemplateMode().d();
            }
            nVar.d(strD);
            nVar.g(this.b);
            String id = "";
            if (this.f != null) {
                id = this.f.getId();
            }
            nVar.h(id);
            int iN = com.mintegral.msdk.base.utils.c.n(getApplicationContext());
            nVar.a(iN);
            nVar.k(com.mintegral.msdk.base.utils.c.a(getApplicationContext(), iN));
            com.mintegral.msdk.video.module.b.a.a(com.mintegral.msdk.base.entity.n.b(nVar), this.b);
        } catch (Throwable th) {
            h.c("AbstractJSActivity", th.getMessage(), th);
        }
    }

    private String b() {
        String videoUrlEncode = this.f.getVideoUrlEncode();
        try {
            if (this.h.h() == 5) {
                String strC = this.h.c();
                if (!t.a(strC) && MintegralFilesBridge.fileExists(new File(strC))) {
                    return strC;
                }
            }
        } catch (Throwable th) {
            h.c("AbstractJSActivity", th.getMessage(), th);
        }
        return videoUrlEncode;
    }

    private boolean a(int i) {
        try {
            switch (i) {
                case 1:
                    setRequestedOrientation(1);
                    break;
                case 2:
                    setRequestedOrientation(0);
                    break;
                default:
                    return false;
            }
            return true;
        } catch (Throwable th) {
            h.c("AbstractJSActivity", th.getMessage(), th);
        }
    }

    private static int c() {
        int i = 5;
        try {
            com.mintegral.msdk.videocommon.e.b.a();
            com.mintegral.msdk.videocommon.e.a aVarB = com.mintegral.msdk.videocommon.e.b.b();
            if (aVarB == null) {
                com.mintegral.msdk.videocommon.e.b.a();
                com.mintegral.msdk.videocommon.e.b.c();
            }
            if (aVarB != null) {
                i = (int) aVarB.i();
            }
            h.b("AbstractJSActivity", "MintegralBaseView buffetTimeout:" + i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return i;
    }

    private final class d extends f {
        private d() {
        }

        /* synthetic */ d(MTGRewardVideoActivity mTGRewardVideoActivity, byte b) {
            this();
        }

        @Override // com.mintegral.msdk.video.module.a.a.f, com.mintegral.msdk.video.module.a.a
        public final void a(int i, Object obj) {
            super.a(i, obj);
            switch (i) {
                case 2:
                case 11:
                case 12:
                    if (i == 12) {
                        MTGRewardVideoActivity.this.i.a("play error");
                    }
                    break;
                case 10:
                    MTGRewardVideoActivity.this.i.a();
                    break;
                case 16:
                    MTGRewardVideoActivity.this.getJSCommon().d();
                    break;
                case 17:
                    MTGRewardVideoActivity.c(MTGRewardVideoActivity.this);
                    break;
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private final class a extends com.mintegral.msdk.video.module.a.a.a {
        public a(Activity activity, CampaignEx campaignEx) {
            super(activity, campaignEx);
        }

        @Override // com.mintegral.msdk.video.module.a.a.a, com.mintegral.msdk.video.module.a.a.f, com.mintegral.msdk.video.module.a.a
        public final void a(int i, Object obj) {
            super.a(i, obj);
            switch (i) {
                case 105:
                    MTGRewardVideoActivity.this.getJSCommon().b(1, "");
                    break;
                case 106:
                case 113:
                    MTGRewardVideoActivity.this.i.b(MTGRewardVideoActivity.this.b);
                    break;
                case 108:
                    MTGRewardVideoActivity.this.getJSCommon().a(new com.mintegral.msdk.video.js.b.b.C0128b(MTGRewardVideoActivity.this.getJSCommon(), new c(MTGRewardVideoActivity.this, (byte) 0)));
                    MTGRewardVideoActivity.this.getJSCommon().b(1, "");
                    break;
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private final class b extends f {
        private b() {
        }

        /* synthetic */ b(MTGRewardVideoActivity mTGRewardVideoActivity, byte b) {
            this();
        }

        @Override // com.mintegral.msdk.video.module.a.a.f, com.mintegral.msdk.video.module.a.a
        public final void a(int i, Object obj) {
            super.a(i, obj);
            switch (i) {
                case 100:
                    MTGRewardVideoActivity.this.mHandler.postDelayed(MTGRewardVideoActivity.this.m, 250L);
                    MTGRewardVideoActivity.this.i.a();
                    break;
                case 101:
                case 102:
                    MTGRewardVideoActivity.this.getJSCommon().d();
                    break;
                case 103:
                    MTGRewardVideoActivity.c(MTGRewardVideoActivity.this);
                    MTGRewardVideoActivity.this.getJSCommon().d();
                    break;
            }
        }
    }

    private class c extends com.mintegral.msdk.video.js.b.b.a {
        private c() {
        }

        /* synthetic */ c(MTGRewardVideoActivity mTGRewardVideoActivity, byte b) {
            this();
        }

        @Override // com.mintegral.msdk.video.js.b.b.a, com.mintegral.msdk.video.js.b.a
        public final void a() {
            super.a();
            MTGRewardVideoActivity.this.receiveSuccess();
        }

        @Override // com.mintegral.msdk.video.js.b.b.a, com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public final void onStartRedirection(Campaign campaign, String str) {
            super.onStartRedirection(campaign, str);
            MTGRewardVideoActivity.g(MTGRewardVideoActivity.this);
        }

        @Override // com.mintegral.msdk.video.js.b.b.a, com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public final void onFinishRedirection(Campaign campaign, String str) {
            super.onFinishRedirection(campaign, str);
            MTGRewardVideoActivity.h(MTGRewardVideoActivity.this);
            if (campaign != null && (campaign instanceof CampaignEx)) {
                try {
                    CampaignEx campaignEx = (CampaignEx) campaign;
                    String strOptString = new JSONObject(MTGRewardVideoActivity.this.getJSVideoModule().getCurrentProgress()).optString("progress", "");
                    if (campaignEx.getLinkType() == 3 && campaignEx.getEndcard_click_result() == 2 && strOptString.equals("1.0")) {
                        MTGRewardVideoActivity.this.finish();
                    }
                    Log.i("this is jindu--->", strOptString);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.mintegral.msdk.video.js.b.b.a, com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public final void onRedirectionFailed(Campaign campaign, String str) {
            super.onRedirectionFailed(campaign, str);
            MTGRewardVideoActivity.h(MTGRewardVideoActivity.this);
        }

        @Override // com.mintegral.msdk.video.js.b.b.a, com.mintegral.msdk.video.js.b.a
        public final void b() {
            super.b();
            MTGRewardVideoActivity.this.i.b(MTGRewardVideoActivity.this.b);
        }

        @Override // com.mintegral.msdk.video.js.b.b.a, com.mintegral.msdk.video.js.b.a
        public final void a(int i, String str) {
            super.a(i, str);
            MTGRewardVideoActivity.this.defaultLoad(i, str);
        }

        @Override // com.mintegral.msdk.video.js.b.b.a, com.mintegral.msdk.video.js.b.a
        public final void c() {
            super.c();
            if (MTGRewardVideoActivity.this.mHandler != null) {
                MTGRewardVideoActivity.this.mHandler.removeCallbacks(MTGRewardVideoActivity.this.receiveRunnable);
            }
        }
    }

    static /* synthetic */ void g(MTGRewardVideoActivity mTGRewardVideoActivity) {
        if (!mTGRewardVideoActivity.isLoadSuccess()) {
            return;
        }
        mTGRewardVideoActivity.runOnUiThread(new Runnable() { // from class: com.mintegral.msdk.reward.player.MTGRewardVideoActivity.2
            @Override // java.lang.Runnable
            public final void run() {
                MTGRewardVideoActivity.this.a.setBackgroundColor(0);
                MTGRewardVideoActivity.this.a.setVisibility(0);
                MTGRewardVideoActivity.this.a.bringToFront();
            }
        });
    }

    static /* synthetic */ void h(MTGRewardVideoActivity mTGRewardVideoActivity) {
        if (!mTGRewardVideoActivity.isLoadSuccess()) {
            return;
        }
        mTGRewardVideoActivity.runOnUiThread(new Runnable() { // from class: com.mintegral.msdk.reward.player.MTGRewardVideoActivity.3
            @Override // java.lang.Runnable
            public final void run() {
                MTGRewardVideoActivity.this.a.setVisibility(8);
            }
        });
    }
}
