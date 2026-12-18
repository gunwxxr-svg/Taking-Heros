package com.mintegral.msdk.nativex.view;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.AudienceNetworkActivity;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.b.u;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.entity.n;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.l;
import com.mintegral.msdk.base.utils.q;
import com.mintegral.msdk.base.utils.t;
import com.mintegral.msdk.base.webview.BrowserView;
import com.mintegral.msdk.mtgjscommon.windvane.g;
import com.mintegral.msdk.nativex.view.mtgfullview.BaseView;
import com.mintegral.msdk.nativex.view.mtgfullview.MIntegralTopFullView;
import com.mintegral.msdk.out.Campaign;
import com.mintegral.msdk.out.NativeListener;
import com.mintegral.msdk.out.OnMTGMediaViewListener;
import com.mintegral.msdk.video.js.bridge.IRewardBridge;
import com.mintegral.msdk.videocommon.download.k;
import com.mintegral.msdk.videocommon.view.MyImageView;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralAccelerometerBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MTGMediaView extends LinearLayout implements com.mintegral.msdk.playercommon.c, IRewardBridge {
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_1_LANDING_PAGE = 1;
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_2_NORMAL_FULLSCREEN = 2;
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_3_NORMAL_FULLSCREEN_ENDCARD = 3;
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_4_NORMAL_FULLSCREEN_LP = 4;
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_6_SMALLVIDEO = 6;
    public static final String TAG = "MTGMediaView";
    private static int k;
    private static int l;
    private RelativeLayout A;
    private ImageView B;
    private TextView C;
    private ProgressBar D;
    private RelativeLayout E;
    private int F;
    private Handler G;
    private CampaignEx H;
    private Timer I;
    private int J;
    private int K;
    private double L;
    private double M;
    private int N;
    private int O;
    private d P;
    private SensorManager Q;
    private Sensor R;
    private com.mintegral.msdk.videocommon.download.a S;
    private a T;
    private OnMTGMediaViewListener U;
    private int V;
    private boolean W;
    private boolean Z;
    private boolean a;
    private RelativeLayout aa;
    private ImageView ab;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean m;
    private boolean n;
    private MediaViewPlayerView o;
    private RelativeLayout p;
    private RelativeLayout q;
    private RelativeLayout r;
    private WindVaneWebViewForNV s;
    private WindVaneWebViewForNV t;
    private RelativeLayout u;
    private MyImageView v;
    private ProgressBar w;
    private View x;
    private BaseView y;
    private RelativeLayout z;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;-><clinit>()V");
            safedk_MTGMediaView_clinit_644db66213e845226d586db2e1cd127c();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MTGMediaView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MTGMediaView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    private void A() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->A()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->A()V");
            safedk_MTGMediaView_A_e5b5d5a3243a183c70c8bdd8343721a5();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->A()V");
        }
    }

    static /* synthetic */ void A(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->A(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->A(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_A_10d1c277740d2fcbfc2ed6bab5d69115(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->A(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    static /* synthetic */ boolean B(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->B(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->B(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        boolean zSafedk_MTGMediaView_B_45f980103412a0ddb88c772267145c47 = safedk_MTGMediaView_B_45f980103412a0ddb88c772267145c47(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->B(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        return zSafedk_MTGMediaView_B_45f980103412a0ddb88c772267145c47;
    }

    static /* synthetic */ TextView C(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->C(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->C(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Landroid/widget/TextView;");
        TextView textViewSafedk_MTGMediaView_C_34017539500d051d42e854d7d7b46d52 = safedk_MTGMediaView_C_34017539500d051d42e854d7d7b46d52(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->C(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Landroid/widget/TextView;");
        return textViewSafedk_MTGMediaView_C_34017539500d051d42e854d7d7b46d52;
    }

    static /* synthetic */ float D(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->D(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)F");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->D(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)F");
        float fSafedk_MTGMediaView_D_e09e9390abc47e4d1b2e1ac6f77f2166 = safedk_MTGMediaView_D_e09e9390abc47e4d1b2e1ac6f77f2166(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->D(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)F");
        return fSafedk_MTGMediaView_D_e09e9390abc47e4d1b2e1ac6f77f2166;
    }

    static /* synthetic */ boolean E(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->E(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->E(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        boolean zSafedk_MTGMediaView_E_764cd136daa5524e72f37fd4155472cf = safedk_MTGMediaView_E_764cd136daa5524e72f37fd4155472cf(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->E(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        return zSafedk_MTGMediaView_E_764cd136daa5524e72f37fd4155472cf;
    }

    static /* synthetic */ void F(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->F(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->F(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_F_93ae6f451673193e8ff894444ead64ef(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->F(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    static /* synthetic */ void G(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->G(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->G(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_G_a735691c6fe044815e5dc6bd71b16c8b(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->G(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    static /* synthetic */ void H(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->H(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->H(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_H_b1ba202bfa0d471603fb836c73e57ff6(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->H(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    static /* synthetic */ void I(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->I(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->I(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_I_f9386417e085fd12d1076b5938b1e7e2(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->I(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    static /* synthetic */ void J(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->J(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->J(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_J_d3722487d3db21b7df67a334d90d6b0d(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->J(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    static /* synthetic */ void K(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->K(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->K(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_K_e22391865c02d7e243c0000434681d96(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->K(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    static /* synthetic */ void L(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->L(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->L(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_L_c675389b537602f936471eb21d1a7abc(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->L(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    static /* synthetic */ void M(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->M(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->M(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_M_5c357511b22525bda847296cb8938d40(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->M(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    static /* synthetic */ void N(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->N(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->N(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_N_875cbd083efd0c138680e270e8f53196(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->N(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    static /* synthetic */ void O(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->O(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->O(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_O_74b8f09458b7ac9f409a7fdb757e28df(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->O(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    static /* synthetic */ void P(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->P(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->P(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_P_85c71ba43641d3437f8b72becc5df10d(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->P(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    static /* synthetic */ int a(MTGMediaView mTGMediaView, int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;I)I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;I)I");
        int iSafedk_MTGMediaView_a_290a451a15d6e7a009b8b7c494e1c20e = safedk_MTGMediaView_a_290a451a15d6e7a009b8b7c494e1c20e(mTGMediaView, i);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;I)I");
        return iSafedk_MTGMediaView_a_290a451a15d6e7a009b8b7c494e1c20e;
    }

    static /* synthetic */ a a(MTGMediaView mTGMediaView, a aVar) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;)Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (a) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;)Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;");
        a aVarSafedk_MTGMediaView_a_e989bc76a7ee38d4b44cf77975ff4460 = safedk_MTGMediaView_a_e989bc76a7ee38d4b44cf77975ff4460(mTGMediaView, aVar);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;)Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;");
        return aVarSafedk_MTGMediaView_a_e989bc76a7ee38d4b44cf77975ff4460;
    }

    private a a(boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Z)Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (a) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Z)Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;");
        a aVarSafedk_MTGMediaView_a_1e732cae13646b6be007d4babc77b78a = safedk_MTGMediaView_a_1e732cae13646b6be007d4babc77b78a(z);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Z)Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;");
        return aVarSafedk_MTGMediaView_a_1e732cae13646b6be007d4babc77b78a;
    }

    private static String a(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(I)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(I)Ljava/lang/String;");
        String strSafedk_MTGMediaView_a_47c5d8411384df0711c3ca8be59d8949 = safedk_MTGMediaView_a_47c5d8411384df0711c3ca8be59d8949(i);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(I)Ljava/lang/String;");
        return strSafedk_MTGMediaView_a_47c5d8411384df0711c3ca8be59d8949;
    }

    private static String a(List<CampaignEx> list, String str, String str2) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        String strSafedk_MTGMediaView_a_9d70a11aec893d2b9e94647093190e4e = safedk_MTGMediaView_a_9d70a11aec893d2b9e94647093190e4e(list, str, str2);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        return strSafedk_MTGMediaView_a_9d70a11aec893d2b9e94647093190e4e;
    }

    private void a() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a()V");
            safedk_MTGMediaView_a_30692f1b6fd13c793787fd671c294f73();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a()V");
        }
    }

    private void a(int i, int i2) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(II)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(II)V");
            safedk_MTGMediaView_a_26f687a1e8187ed35ee70f3d80534bf5(i, i2);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(II)V");
        }
    }

    private void a(View view, float f2, float f3) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Landroid/view/View;FF)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Landroid/view/View;FF)V");
            safedk_MTGMediaView_a_250cf74cf69a3f3b9bb5bf615a21290e(view, f2, f3);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Landroid/view/View;FF)V");
        }
    }

    static /* synthetic */ void a(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_a_57f1210378b01c59e61e378627b01c21(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    static /* synthetic */ void a(MTGMediaView mTGMediaView, Campaign campaign, String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Lcom/mintegral/msdk/out/Campaign;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Lcom/mintegral/msdk/out/Campaign;Ljava/lang/String;)V");
            safedk_MTGMediaView_a_919a1943d376b731fd6d744067018d7a(mTGMediaView, campaign, str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Lcom/mintegral/msdk/out/Campaign;Ljava/lang/String;)V");
        }
    }

    private boolean a(View view) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Landroid/view/View;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Landroid/view/View;)Z");
        boolean zSafedk_MTGMediaView_a_029467a28488287c764d71ccab1d9dbd = safedk_MTGMediaView_a_029467a28488287c764d71ccab1d9dbd(view);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Landroid/view/View;)Z");
        return zSafedk_MTGMediaView_a_029467a28488287c764d71ccab1d9dbd;
    }

    static /* synthetic */ boolean a(MTGMediaView mTGMediaView, View view) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Landroid/view/View;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Landroid/view/View;)Z");
        boolean zSafedk_MTGMediaView_a_ea1de979271b5db84ea0f3b33a07ca0a = safedk_MTGMediaView_a_ea1de979271b5db84ea0f3b33a07ca0a(mTGMediaView, view);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Landroid/view/View;)Z");
        return zSafedk_MTGMediaView_a_ea1de979271b5db84ea0f3b33a07ca0a;
    }

    static /* synthetic */ boolean a(MTGMediaView mTGMediaView, boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Z)Z");
        boolean zSafedk_MTGMediaView_a_7c471b3c3de422d64f0a05b2c079856c = safedk_MTGMediaView_a_7c471b3c3de422d64f0a05b2c079856c(mTGMediaView, z);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->a(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Z)Z");
        return zSafedk_MTGMediaView_a_7c471b3c3de422d64f0a05b2c079856c;
    }

    static /* synthetic */ int b(MTGMediaView mTGMediaView, int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->b(Lcom/mintegral/msdk/nativex/view/MTGMediaView;I)I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->b(Lcom/mintegral/msdk/nativex/view/MTGMediaView;I)I");
        int iSafedk_MTGMediaView_b_9e273f7c4f74a11c38b737707753b05a = safedk_MTGMediaView_b_9e273f7c4f74a11c38b737707753b05a(mTGMediaView, i);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->b(Lcom/mintegral/msdk/nativex/view/MTGMediaView;I)I");
        return iSafedk_MTGMediaView_b_9e273f7c4f74a11c38b737707753b05a;
    }

    private void b() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->b()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->b()V");
            safedk_MTGMediaView_b_0f1c2f48043ed61e1bf6a6fd647eb53b();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->b()V");
        }
    }

    static /* synthetic */ void b(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->b(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->b(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_b_8f2efa975a39b2dc800b119dd555ff7c(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->b(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    static /* synthetic */ void b(MTGMediaView mTGMediaView, Campaign campaign, String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->b(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Lcom/mintegral/msdk/out/Campaign;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->b(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Lcom/mintegral/msdk/out/Campaign;Ljava/lang/String;)V");
            safedk_MTGMediaView_b_1519968ffc3dd6abce4d970512669cc1(mTGMediaView, campaign, str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->b(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Lcom/mintegral/msdk/out/Campaign;Ljava/lang/String;)V");
        }
    }

    static /* synthetic */ boolean b(MTGMediaView mTGMediaView, boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->b(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->b(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Z)Z");
        boolean zSafedk_MTGMediaView_b_cc5a0352056820ff5783e2777b684614 = safedk_MTGMediaView_b_cc5a0352056820ff5783e2777b684614(mTGMediaView, z);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->b(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Z)Z");
        return zSafedk_MTGMediaView_b_cc5a0352056820ff5783e2777b684614;
    }

    private void c() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->c()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->c()V");
            safedk_MTGMediaView_c_9bfcd65610e1debc7251e674e7724ad7();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->c()V");
        }
    }

    static /* synthetic */ void c(MTGMediaView mTGMediaView, Campaign campaign, String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->c(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Lcom/mintegral/msdk/out/Campaign;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->c(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Lcom/mintegral/msdk/out/Campaign;Ljava/lang/String;)V");
            safedk_MTGMediaView_c_910512c360f858d4db93b4c503ca33f3(mTGMediaView, campaign, str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->c(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Lcom/mintegral/msdk/out/Campaign;Ljava/lang/String;)V");
        }
    }

    static /* synthetic */ boolean c(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->c(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->c(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        boolean zSafedk_MTGMediaView_c_09a1e70f95ff8ff8fb6f88992e7b53b6 = safedk_MTGMediaView_c_09a1e70f95ff8ff8fb6f88992e7b53b6(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->c(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        return zSafedk_MTGMediaView_c_09a1e70f95ff8ff8fb6f88992e7b53b6;
    }

    static /* synthetic */ boolean c(MTGMediaView mTGMediaView, boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->c(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->c(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Z)Z");
        boolean zSafedk_MTGMediaView_c_0bf51519fba7c55cd25723da1f87ef48 = safedk_MTGMediaView_c_0bf51519fba7c55cd25723da1f87ef48(mTGMediaView, z);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->c(Lcom/mintegral/msdk/nativex/view/MTGMediaView;Z)Z");
        return zSafedk_MTGMediaView_c_0bf51519fba7c55cd25723da1f87ef48;
    }

    private void d() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->d()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->d()V");
            safedk_MTGMediaView_d_e0d6078ec3622dd177bf29b6591ac9da();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->d()V");
        }
    }

    static /* synthetic */ void d(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->d(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->d(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_d_b0d267b12ad02e09cb5837178921e365(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->d(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    private void e() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->e()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->e()V");
            safedk_MTGMediaView_e_a653ada42fb09d9b9b96e8b38c2f143b();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->e()V");
        }
    }

    static /* synthetic */ boolean e(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->e(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->e(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        boolean zSafedk_MTGMediaView_e_3815840f573439d7b552c2dda082c39a = safedk_MTGMediaView_e_3815840f573439d7b552c2dda082c39a(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->e(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        return zSafedk_MTGMediaView_e_3815840f573439d7b552c2dda082c39a;
    }

    static /* synthetic */ View f(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->f(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->f(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Landroid/view/View;");
        View viewSafedk_MTGMediaView_f_eaa6cb94f808c99dc74744dd8a243caa = safedk_MTGMediaView_f_eaa6cb94f808c99dc74744dd8a243caa(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->f(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Landroid/view/View;");
        return viewSafedk_MTGMediaView_f_eaa6cb94f808c99dc74744dd8a243caa;
    }

    private void f() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->f()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->f()V");
            safedk_MTGMediaView_f_aca6a27a20000d79d3811fe6acd4ece3();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->f()V");
        }
    }

    static /* synthetic */ MediaViewPlayerView g(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->g(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/nativex/view/MediaViewPlayerView;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (MediaViewPlayerView) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/nativex/view/MediaViewPlayerView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->g(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/nativex/view/MediaViewPlayerView;");
        MediaViewPlayerView mediaViewPlayerViewSafedk_MTGMediaView_g_c2784494ed3b6639995f8ff11e5587f5 = safedk_MTGMediaView_g_c2784494ed3b6639995f8ff11e5587f5(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->g(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/nativex/view/MediaViewPlayerView;");
        return mediaViewPlayerViewSafedk_MTGMediaView_g_c2784494ed3b6639995f8ff11e5587f5;
    }

    private void g() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->g()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->g()V");
            safedk_MTGMediaView_g_1e24fe4cea9183cfd53830fb5ec497d9();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->g()V");
        }
    }

    private void h() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->h()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->h()V");
            safedk_MTGMediaView_h_ae39c5a93426c90d68db76a3f4bde5e4();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->h()V");
        }
    }

    static /* synthetic */ void h(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->h(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->h(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_h_007fd45d9ed7b949a814b33a06296f9a(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->h(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    private void i() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->i()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->i()V");
            safedk_MTGMediaView_i_a3dd0b1bc7a5f575604e9a92e15b2a0a();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->i()V");
        }
    }

    static /* synthetic */ void i(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->i(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->i(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_i_a51d6d6c89b6c3e2d6c068f0a67368c5(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->i(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    private void j() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->j()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->j()V");
            safedk_MTGMediaView_j_90453a511ee44081249fda1976458401();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->j()V");
        }
    }

    static /* synthetic */ void j(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->j(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->j(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_j_1d1c41a77d0ba96023a53e6b81c1ebfa(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->j(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    static /* synthetic */ a k(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->k(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (a) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->k(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;");
        a aVarSafedk_MTGMediaView_k_42d59c34ae0b8ecc695e0dafa5daa5f4 = safedk_MTGMediaView_k_42d59c34ae0b8ecc695e0dafa5daa5f4(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->k(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;");
        return aVarSafedk_MTGMediaView_k_42d59c34ae0b8ecc695e0dafa5daa5f4;
    }

    private String k() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->k()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->k()Ljava/lang/String;");
        String strSafedk_MTGMediaView_k_254e9ee8d65390cdc08397280d48f473 = safedk_MTGMediaView_k_254e9ee8d65390cdc08397280d48f473();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->k()Ljava/lang/String;");
        return strSafedk_MTGMediaView_k_254e9ee8d65390cdc08397280d48f473;
    }

    static /* synthetic */ MyImageView l(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->l(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/videocommon/view/MyImageView;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (MyImageView) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/videocommon/view/MyImageView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->l(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/videocommon/view/MyImageView;");
        MyImageView myImageViewSafedk_MTGMediaView_l_14964569d663bb1ca2333769fda3d947 = safedk_MTGMediaView_l_14964569d663bb1ca2333769fda3d947(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->l(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/videocommon/view/MyImageView;");
        return myImageViewSafedk_MTGMediaView_l_14964569d663bb1ca2333769fda3d947;
    }

    private void l() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->l()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->l()V");
            safedk_MTGMediaView_l_f097f141300e5c4df98da76ebcf06414();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->l()V");
        }
    }

    private String m() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->m()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->m()Ljava/lang/String;");
        String strSafedk_MTGMediaView_m_995017ef0d11f1bbe9c71709648e8af9 = safedk_MTGMediaView_m_995017ef0d11f1bbe9c71709648e8af9();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->m()Ljava/lang/String;");
        return strSafedk_MTGMediaView_m_995017ef0d11f1bbe9c71709648e8af9;
    }

    static /* synthetic */ void m(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->m(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->m(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_m_c9227a14c0c91814eed69cc547d582d7(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->m(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    private void n() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->n()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->n()V");
            safedk_MTGMediaView_n_f40de1468026e8a4dfa469e617465d5f();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->n()V");
        }
    }

    static /* synthetic */ void n(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->n(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->n(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_n_9c6e29516592dd161872dd52cd20cf53(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->n(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    private com.mintegral.msdk.b.d o() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->o()Lcom/mintegral/msdk/b/d;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->o()Lcom/mintegral/msdk/b/d;");
        com.mintegral.msdk.b.d dVarSafedk_MTGMediaView_o_0628cad2bdf2bb67cf1402fd18c0892c = safedk_MTGMediaView_o_0628cad2bdf2bb67cf1402fd18c0892c();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->o()Lcom/mintegral/msdk/b/d;");
        return dVarSafedk_MTGMediaView_o_0628cad2bdf2bb67cf1402fd18c0892c;
    }

    static /* synthetic */ void o(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->o(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->o(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_o_588b8d0c73bee1179ad89cc3a4493660(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->o(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    static /* synthetic */ void p(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->p(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->p(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
            safedk_MTGMediaView_p_1e956a5b97fe1cf374dddff09f2e3abc(mTGMediaView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->p(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)V");
        }
    }

    private boolean p() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->p()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->p()Z");
        boolean zSafedk_MTGMediaView_p_d34ef3b9e1b0923c361ecb70d31cdbee = safedk_MTGMediaView_p_d34ef3b9e1b0923c361ecb70d31cdbee();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->p()Z");
        return zSafedk_MTGMediaView_p_d34ef3b9e1b0923c361ecb70d31cdbee;
    }

    private View q() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->q()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->q()Landroid/view/View;");
        View viewSafedk_MTGMediaView_q_fae5b88c85c28eb95f43a683b4e01649 = safedk_MTGMediaView_q_fae5b88c85c28eb95f43a683b4e01649();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->q()Landroid/view/View;");
        return viewSafedk_MTGMediaView_q_fae5b88c85c28eb95f43a683b4e01649;
    }

    static /* synthetic */ boolean q(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->q(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->q(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        boolean zSafedk_MTGMediaView_q_0bb006e440ad7aadd52c95055e9ec50e = safedk_MTGMediaView_q_0bb006e440ad7aadd52c95055e9ec50e(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->q(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        return zSafedk_MTGMediaView_q_0bb006e440ad7aadd52c95055e9ec50e;
    }

    static /* synthetic */ Handler r(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->r(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Landroid/os/Handler;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (Handler) DexBridge.generateEmptyObject("Landroid/os/Handler;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->r(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Landroid/os/Handler;");
        Handler handlerSafedk_MTGMediaView_r_e63845914a7f77205f82eebcee79ffee = safedk_MTGMediaView_r_e63845914a7f77205f82eebcee79ffee(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->r(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Landroid/os/Handler;");
        return handlerSafedk_MTGMediaView_r_e63845914a7f77205f82eebcee79ffee;
    }

    private void r() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->r()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->r()V");
            safedk_MTGMediaView_r_31e9f0ce4ca8011062610a67c6ce3c85();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->r()V");
        }
    }

    static /* synthetic */ CampaignEx s(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->s(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/base/entity/CampaignEx;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (CampaignEx) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/base/entity/CampaignEx;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->s(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/base/entity/CampaignEx;");
        CampaignEx campaignExSafedk_MTGMediaView_s_f665355d17fece007db1173cef624110 = safedk_MTGMediaView_s_f665355d17fece007db1173cef624110(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->s(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/base/entity/CampaignEx;");
        return campaignExSafedk_MTGMediaView_s_f665355d17fece007db1173cef624110;
    }

    private boolean s() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->s()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->s()Z");
        boolean zSafedk_MTGMediaView_s_e45b46fb4cc71d8da389f4c45567edaf = safedk_MTGMediaView_s_e45b46fb4cc71d8da389f4c45567edaf();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->s()Z");
        return zSafedk_MTGMediaView_s_e45b46fb4cc71d8da389f4c45567edaf;
    }

    static /* synthetic */ WindVaneWebViewForNV t(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->t(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (WindVaneWebViewForNV) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->t(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;");
        WindVaneWebViewForNV windVaneWebViewForNVSafedk_MTGMediaView_t_69e861012a895c4a2c68c5ed51b7ffe9 = safedk_MTGMediaView_t_69e861012a895c4a2c68c5ed51b7ffe9(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->t(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;");
        return windVaneWebViewForNVSafedk_MTGMediaView_t_69e861012a895c4a2c68c5ed51b7ffe9;
    }

    private void t() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->t()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->t()V");
            safedk_MTGMediaView_t_3bfc792d8badfa81ad8b73aed04528e3();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->t()V");
        }
    }

    private float u() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->u()F");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->u()F");
        float fSafedk_MTGMediaView_u_2fa51210936b7bfef78f1e217e185f9c = safedk_MTGMediaView_u_2fa51210936b7bfef78f1e217e185f9c();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->u()F");
        return fSafedk_MTGMediaView_u_2fa51210936b7bfef78f1e217e185f9c;
    }

    static /* synthetic */ View u(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->u(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->u(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Landroid/view/View;");
        View viewSafedk_MTGMediaView_u_977b388ebb4e5b5029590acc54895af7 = safedk_MTGMediaView_u_977b388ebb4e5b5029590acc54895af7(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->u(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Landroid/view/View;");
        return viewSafedk_MTGMediaView_u_977b388ebb4e5b5029590acc54895af7;
    }

    private float v() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->v()F");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->v()F");
        float fSafedk_MTGMediaView_v_4e3ebe521eee2f33edbf3324ca72e485 = safedk_MTGMediaView_v_4e3ebe521eee2f33edbf3324ca72e485();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->v()F");
        return fSafedk_MTGMediaView_v_4e3ebe521eee2f33edbf3324ca72e485;
    }

    static /* synthetic */ boolean v(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->v(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->v(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        boolean zSafedk_MTGMediaView_v_db44ce846bacab20100f6b824720d801 = safedk_MTGMediaView_v_db44ce846bacab20100f6b824720d801(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->v(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        return zSafedk_MTGMediaView_v_db44ce846bacab20100f6b824720d801;
    }

    static /* synthetic */ BaseView w(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->w(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (BaseView) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->w(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;");
        BaseView baseViewSafedk_MTGMediaView_w_86dc6423736ee318e8c1b76c79e6ae25 = safedk_MTGMediaView_w_86dc6423736ee318e8c1b76c79e6ae25(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->w(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;");
        return baseViewSafedk_MTGMediaView_w_86dc6423736ee318e8c1b76c79e6ae25;
    }

    private void w() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->w()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->w()V");
            safedk_MTGMediaView_w_222c127a1dbe0c629893616b7eede962();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->w()V");
        }
    }

    static /* synthetic */ String x(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->x(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->x(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Ljava/lang/String;");
        String strSafedk_MTGMediaView_x_b80fa49492e6b93424f1c7f71918266c = safedk_MTGMediaView_x_b80fa49492e6b93424f1c7f71918266c(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->x(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Ljava/lang/String;");
        return strSafedk_MTGMediaView_x_b80fa49492e6b93424f1c7f71918266c;
    }

    private void x() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->x()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->x()V");
            safedk_MTGMediaView_x_65b72130ce447e350a31274fa8f359d3();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->x()V");
        }
    }

    static /* synthetic */ WindVaneWebViewForNV y(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->y(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (WindVaneWebViewForNV) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->y(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;");
        WindVaneWebViewForNV windVaneWebViewForNVSafedk_MTGMediaView_y_3260cda201ebe825fee34c06230125f7 = safedk_MTGMediaView_y_3260cda201ebe825fee34c06230125f7(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->y(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;");
        return windVaneWebViewForNVSafedk_MTGMediaView_y_3260cda201ebe825fee34c06230125f7;
    }

    private void y() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->y()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->y()V");
            safedk_MTGMediaView_y_716210e2c11ced4540f1cfcea2937544();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->y()V");
        }
    }

    private WindVaneWebViewForNV z() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->z()Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (WindVaneWebViewForNV) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->z()Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;");
        WindVaneWebViewForNV windVaneWebViewForNVSafedk_MTGMediaView_z_ee7cf11d43f5b9d98c0eff180e2e1a6c = safedk_MTGMediaView_z_ee7cf11d43f5b9d98c0eff180e2e1a6c();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->z()Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;");
        return windVaneWebViewForNVSafedk_MTGMediaView_z_ee7cf11d43f5b9d98c0eff180e2e1a6c;
    }

    static /* synthetic */ boolean z(MTGMediaView mTGMediaView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->z(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->z(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        boolean zSafedk_MTGMediaView_z_b3caf4d0dd0ed7a03d03a5f90842022c = safedk_MTGMediaView_z_b3caf4d0dd0ed7a03d03a5f90842022c(mTGMediaView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->z(Lcom/mintegral/msdk/nativex/view/MTGMediaView;)Z");
        return zSafedk_MTGMediaView_z_b3caf4d0dd0ed7a03d03a5f90842022c;
    }

    @Override // com.mintegral.msdk.playercommon.c
    public void OnBufferingEnd() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->OnBufferingEnd()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->OnBufferingEnd()V");
            safedk_MTGMediaView_OnBufferingEnd_2c795201292b0a1a4f6ecc01227f567d();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->OnBufferingEnd()V");
        }
    }

    @Override // com.mintegral.msdk.playercommon.c
    public void OnBufferingStart(String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->OnBufferingStart(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->OnBufferingStart(Ljava/lang/String;)V");
            safedk_MTGMediaView_OnBufferingStart_ed50396e487b8207a4688b43c41d00ce(str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->OnBufferingStart(Ljava/lang/String;)V");
        }
    }

    public boolean canShowVideo() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->canShowVideo()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->canShowVideo()Z");
        boolean zSafedk_MTGMediaView_canShowVideo_339f6e8204b2f20229000aa7021d6d6b = safedk_MTGMediaView_canShowVideo_339f6e8204b2f20229000aa7021d6d6b();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->canShowVideo()Z");
        return zSafedk_MTGMediaView_canShowVideo_339f6e8204b2f20229000aa7021d6d6b;
    }

    public void changeNoticeURL() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->changeNoticeURL()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->changeNoticeURL()V");
            safedk_MTGMediaView_changeNoticeURL_ca2e3ed1843ac5e3b9bd5994f09112d7();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->changeNoticeURL()V");
        }
    }

    public void destory() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->destory()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->destory()V");
            safedk_MTGMediaView_destory_0adc10dde9fb1868b4ff95f0bd1d8df5();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->destory()V");
        }
    }

    public void exitFullScreen() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->exitFullScreen()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->exitFullScreen()V");
            safedk_MTGMediaView_exitFullScreen_a1479e74c900e0b30e5fe1e3c299e823();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->exitFullScreen()V");
        }
    }

    public String getAddNVT2ToNoticeURL() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->getAddNVT2ToNoticeURL()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->getAddNVT2ToNoticeURL()Ljava/lang/String;");
        String strSafedk_MTGMediaView_getAddNVT2ToNoticeURL_37ed13cdf64afb5cfa8343997a9571eb = safedk_MTGMediaView_getAddNVT2ToNoticeURL_37ed13cdf64afb5cfa8343997a9571eb();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->getAddNVT2ToNoticeURL()Ljava/lang/String;");
        return strSafedk_MTGMediaView_getAddNVT2ToNoticeURL_37ed13cdf64afb5cfa8343997a9571eb;
    }

    @Override // com.mintegral.msdk.video.js.bridge.IRewardBridge
    public void getEndScreenInfo(Object obj, String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->getEndScreenInfo(Ljava/lang/Object;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->getEndScreenInfo(Ljava/lang/Object;Ljava/lang/String;)V");
            safedk_MTGMediaView_getEndScreenInfo_e969ab8e28df2f27fe87255f18d20109(obj, str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->getEndScreenInfo(Ljava/lang/Object;Ljava/lang/String;)V");
        }
    }

    public int handleViewStyleResult$21377bb9() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->handleViewStyleResult$21377bb9()I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->handleViewStyleResult$21377bb9()I");
        int iSafedk_MTGMediaView_handleViewStyleResult$21377bb9_7f05937846d6af6aa329f00b86e00939 = safedk_MTGMediaView_handleViewStyleResult$21377bb9_7f05937846d6af6aa329f00b86e00939();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->handleViewStyleResult$21377bb9()I");
        return iSafedk_MTGMediaView_handleViewStyleResult$21377bb9_7f05937846d6af6aa329f00b86e00939;
    }

    public void hideEndCardWebViewCloseBtn() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->hideEndCardWebViewCloseBtn()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->hideEndCardWebViewCloseBtn()V");
            safedk_MTGMediaView_hideEndCardWebViewCloseBtn_422158976c29a908e0b3f31d9557aa75();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->hideEndCardWebViewCloseBtn()V");
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IRewardBridge
    public void install(Object obj, String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->install(Ljava/lang/Object;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->install(Ljava/lang/Object;Ljava/lang/String;)V");
            safedk_MTGMediaView_install_ac2eff11c191299c32c48320292a07c3(obj, str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->install(Ljava/lang/Object;Ljava/lang/String;)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onAttachedToWindow()V");
        safedk_MTGMediaView_onAttachedToWindow_8aa1c0b06b86053ae77d94adb0956b5c();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onAttachedToWindow()V");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onDetachedFromWindow()V");
        safedk_MTGMediaView_onDetachedFromWindow_bd0cd47c03c5a00de9539f8d933ada26();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onDetachedFromWindow()V");
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onMeasure(II)V");
            safedk_MTGMediaView_onMeasure_084191fbc1d7075c64298b1ab85c846b(i, i2);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onMeasure(II)V");
        }
    }

    @Override // com.mintegral.msdk.playercommon.c
    public void onPlayCompleted() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlayCompleted()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlayCompleted()V");
            safedk_MTGMediaView_onPlayCompleted_7e272ab452ae4f865d26e7f8dbf65846();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlayCompleted()V");
        }
    }

    @Override // com.mintegral.msdk.playercommon.c
    public void onPlayError(String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlayError(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlayError(Ljava/lang/String;)V");
            safedk_MTGMediaView_onPlayError_6b2aa00c2bfa7d6523c3c4fca61ad861(str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlayError(Ljava/lang/String;)V");
        }
    }

    @Override // com.mintegral.msdk.playercommon.c
    public void onPlayProgress(int i, int i2) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlayProgress(II)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlayProgress(II)V");
            safedk_MTGMediaView_onPlayProgress_f0e57d82c84d66bd38044177d4fb0da6(i, i2);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlayProgress(II)V");
        }
    }

    @Override // com.mintegral.msdk.playercommon.c
    public void onPlayProgressMS(int i, int i2) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlayProgressMS(II)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlayProgressMS(II)V");
            safedk_MTGMediaView_onPlayProgressMS_c370dbfc7c993e6999d91d5da7e94583(i, i2);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlayProgressMS(II)V");
        }
    }

    @Override // com.mintegral.msdk.playercommon.c
    public void onPlaySetDataSourceError(String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlaySetDataSourceError(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlaySetDataSourceError(Ljava/lang/String;)V");
            safedk_MTGMediaView_onPlaySetDataSourceError_c16a7355c79cd882273d0abc7b884d3b(str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlaySetDataSourceError(Ljava/lang/String;)V");
        }
    }

    @Override // com.mintegral.msdk.playercommon.c
    public void onPlayStarted(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlayStarted(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlayStarted(I)V");
            safedk_MTGMediaView_onPlayStarted_2c2b1b2a66482821e0fb0589af380477(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onPlayStarted(I)V");
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onWindowFocusChanged(Z)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onWindowFocusChanged(z);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onWindowFocusChanged(Z)V");
        safedk_MTGMediaView_onWindowFocusChanged_1c45156cd59fb409f0dac144cf2d6b17(z);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->onWindowFocusChanged(Z)V");
    }

    public void setAllowLoopPlay(boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setAllowLoopPlay(Z)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setAllowLoopPlay(Z)V");
            safedk_MTGMediaView_setAllowLoopPlay_e4c7455f5c02729b54d48a5d7af8a2e0(z);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setAllowLoopPlay(Z)V");
        }
    }

    public void setAllowScreenChange(boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setAllowScreenChange(Z)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setAllowScreenChange(Z)V");
            safedk_MTGMediaView_setAllowScreenChange_65535fd4322b312f8ef9014dabc82a99(z);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setAllowScreenChange(Z)V");
        }
    }

    public void setAllowVideoRefresh(boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setAllowVideoRefresh(Z)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setAllowVideoRefresh(Z)V");
            safedk_MTGMediaView_setAllowVideoRefresh_2c873d1300ac864d3bbf0c026336a581(z);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setAllowVideoRefresh(Z)V");
        }
    }

    public void setIsAllowFullScreen(boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setIsAllowFullScreen(Z)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setIsAllowFullScreen(Z)V");
            safedk_MTGMediaView_setIsAllowFullScreen_a0c066777cb4e63c9536e6a217c030ae(z);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setIsAllowFullScreen(Z)V");
        }
    }

    public void setNativeAd(Campaign campaign) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setNativeAd(Lcom/mintegral/msdk/out/Campaign;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setNativeAd(Lcom/mintegral/msdk/out/Campaign;)V");
            safedk_MTGMediaView_setNativeAd_99bf2456f9af583ca7a3bba6753f9690(campaign);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setNativeAd(Lcom/mintegral/msdk/out/Campaign;)V");
        }
    }

    public void setOnMediaViewListener(OnMTGMediaViewListener onMTGMediaViewListener) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setOnMediaViewListener(Lcom/mintegral/msdk/out/OnMTGMediaViewListener;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setOnMediaViewListener(Lcom/mintegral/msdk/out/OnMTGMediaViewListener;)V");
            safedk_MTGMediaView_setOnMediaViewListener_834c1c9be5c314bf584b25d28ef2f9f5(onMTGMediaViewListener);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setOnMediaViewListener(Lcom/mintegral/msdk/out/OnMTGMediaViewListener;)V");
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IRewardBridge
    public void setOrientation(Object obj, String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setOrientation(Ljava/lang/Object;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setOrientation(Ljava/lang/Object;Ljava/lang/String;)V");
            safedk_MTGMediaView_setOrientation_498d3feaef5052d05c5abf4e927f5df6(obj, str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->setOrientation(Ljava/lang/Object;Ljava/lang/String;)V");
        }
    }

    public void showEndCardWebViewCloseBtn() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->showEndCardWebViewCloseBtn()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->showEndCardWebViewCloseBtn()V");
            safedk_MTGMediaView_showEndCardWebViewCloseBtn_ddc63e00ed65a4ab0b90f26f512079b3();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->showEndCardWebViewCloseBtn()V");
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IRewardBridge
    public void toggleCloseBtn(Object obj, String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->toggleCloseBtn(Ljava/lang/Object;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->toggleCloseBtn(Ljava/lang/Object;Ljava/lang/String;)V");
            safedk_MTGMediaView_toggleCloseBtn_33268cb3c1aa80d780385f4533ec8884(obj, str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->toggleCloseBtn(Ljava/lang/Object;Ljava/lang/String;)V");
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IRewardBridge
    public void triggerCloseBtn(Object obj, String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->triggerCloseBtn(Ljava/lang/Object;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->triggerCloseBtn(Ljava/lang/Object;Ljava/lang/String;)V");
            safedk_MTGMediaView_triggerCloseBtn_7c42ee6a33613cd9c2614c8189ded519(obj, str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->triggerCloseBtn(Ljava/lang/Object;Ljava/lang/String;)V");
        }
    }

    public void updateViewManger(boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;->updateViewManger(Z)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView;->updateViewManger(Z)V");
            safedk_MTGMediaView_updateViewManger_16ed417cfaf8fb691de8be0d344d3d96(z);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView;->updateViewManger(Z)V");
        }
    }

    static void safedk_MTGMediaView_A_10d1c277740d2fcbfc2ed6bab5d69115(MTGMediaView p0) {
        p0.r();
    }

    static boolean safedk_MTGMediaView_B_45f980103412a0ddb88c772267145c47(MTGMediaView p0) {
        p0.n = true;
        return true;
    }

    static TextView safedk_MTGMediaView_C_34017539500d051d42e854d7d7b46d52(MTGMediaView p0) {
        return p0.C;
    }

    static float safedk_MTGMediaView_D_e09e9390abc47e4d1b2e1ac6f77f2166(MTGMediaView p0) {
        return p0.u();
    }

    static boolean safedk_MTGMediaView_E_764cd136daa5524e72f37fd4155472cf(MTGMediaView p0) {
        return p0.j;
    }

    static void safedk_MTGMediaView_F_93ae6f451673193e8ff894444ead64ef(MTGMediaView p0) {
        p0.x();
    }

    static void safedk_MTGMediaView_G_a735691c6fe044815e5dc6bd71b16c8b(MTGMediaView p0) {
        p0.g();
    }

    static void safedk_MTGMediaView_H_b1ba202bfa0d471603fb836c73e57ff6(MTGMediaView p0) {
        p0.e();
    }

    static void safedk_MTGMediaView_I_f9386417e085fd12d1076b5938b1e7e2(MTGMediaView p0) {
        p0.f();
    }

    static void safedk_MTGMediaView_J_d3722487d3db21b7df67a334d90d6b0d(MTGMediaView p0) {
        p0.w();
    }

    static void safedk_MTGMediaView_K_e22391865c02d7e243c0000434681d96(MTGMediaView p0) {
        p0.d();
    }

    static void safedk_MTGMediaView_L_c675389b537602f936471eb21d1a7abc(MTGMediaView p0) {
        p0.c();
    }

    static int safedk_MTGMediaView_a_290a451a15d6e7a009b8b7c494e1c20e(MTGMediaView p0, int p1) {
        p0.N = p1;
        return p1;
    }

    static boolean safedk_MTGMediaView_a_7c471b3c3de422d64f0a05b2c079856c(MTGMediaView p0, boolean p1) {
        p0.i = p1;
        return p1;
    }

    static a safedk_MTGMediaView_a_e989bc76a7ee38d4b44cf77975ff4460(MTGMediaView p0, a p1) {
        p0.T = p1;
        return p1;
    }

    static boolean safedk_MTGMediaView_a_ea1de979271b5db84ea0f3b33a07ca0a(MTGMediaView p0, View p1) {
        return p0.a(p1);
    }

    static int safedk_MTGMediaView_b_9e273f7c4f74a11c38b737707753b05a(MTGMediaView p0, int p1) {
        p0.O = p1;
        return p1;
    }

    static boolean safedk_MTGMediaView_b_cc5a0352056820ff5783e2777b684614(MTGMediaView p0, boolean p1) {
        p0.j = p1;
        return p1;
    }

    static boolean safedk_MTGMediaView_c_09a1e70f95ff8ff8fb6f88992e7b53b6(MTGMediaView p0) {
        return p0.h;
    }

    static boolean safedk_MTGMediaView_c_0bf51519fba7c55cd25723da1f87ef48(MTGMediaView p0, boolean p1) {
        p0.W = p1;
        return p1;
    }

    static boolean safedk_MTGMediaView_e_3815840f573439d7b552c2dda082c39a(MTGMediaView p0) {
        return p0.d;
    }

    static View safedk_MTGMediaView_f_eaa6cb94f808c99dc74744dd8a243caa(MTGMediaView p0) {
        return p0.x;
    }

    static MediaViewPlayerView safedk_MTGMediaView_g_c2784494ed3b6639995f8ff11e5587f5(MTGMediaView p0) {
        return p0.o;
    }

    static void safedk_MTGMediaView_j_1d1c41a77d0ba96023a53e6b81c1ebfa(MTGMediaView p0) {
        p0.j();
    }

    static a safedk_MTGMediaView_k_42d59c34ae0b8ecc695e0dafa5daa5f4(MTGMediaView p0) {
        return p0.T;
    }

    static MyImageView safedk_MTGMediaView_l_14964569d663bb1ca2333769fda3d947(MTGMediaView p0) {
        return p0.v;
    }

    static boolean safedk_MTGMediaView_q_0bb006e440ad7aadd52c95055e9ec50e(MTGMediaView p0) {
        p0.h = false;
        return false;
    }

    static Handler safedk_MTGMediaView_r_e63845914a7f77205f82eebcee79ffee(MTGMediaView p0) {
        return p0.G;
    }

    static CampaignEx safedk_MTGMediaView_s_f665355d17fece007db1173cef624110(MTGMediaView p0) {
        return p0.H;
    }

    static WindVaneWebViewForNV safedk_MTGMediaView_t_69e861012a895c4a2c68c5ed51b7ffe9(MTGMediaView p0) {
        return p0.z();
    }

    static View safedk_MTGMediaView_u_977b388ebb4e5b5029590acc54895af7(MTGMediaView p0) {
        return p0.q();
    }

    static boolean safedk_MTGMediaView_v_db44ce846bacab20100f6b824720d801(MTGMediaView p0) {
        return p0.W;
    }

    static BaseView safedk_MTGMediaView_w_86dc6423736ee318e8c1b76c79e6ae25(MTGMediaView p0) {
        return p0.y;
    }

    static String safedk_MTGMediaView_x_b80fa49492e6b93424f1c7f71918266c(MTGMediaView p0) {
        return p0.k();
    }

    static WindVaneWebViewForNV safedk_MTGMediaView_y_3260cda201ebe825fee34c06230125f7(MTGMediaView p0) {
        return p0.t;
    }

    static boolean safedk_MTGMediaView_z_b3caf4d0dd0ed7a03d03a5f90842022c(MTGMediaView p0) {
        return p0.i;
    }

    static void safedk_MTGMediaView_clinit_644db66213e845226d586db2e1cd127c() {
        k = 2;
        l = 1;
    }

    public void safedk_MTGMediaView_getEndScreenInfo_e969ab8e28df2f27fe87255f18d20109(Object p0, String p1) {
        String strEncodeToString;
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.H);
            String strA = a(arrayList, k(), "MAL_8.13.0,3.0.1");
            if (!TextUtils.isEmpty(strA)) {
                strEncodeToString = Base64.encodeToString(strA.getBytes(), 2);
            } else {
                strEncodeToString = "";
            }
            h.d(TAG, "====getEndScreenInfo-mCampaign.name:" + this.H.getAppName());
            g.a();
            g.a(p0, strEncodeToString);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void safedk_MTGMediaView_install_ac2eff11c191299c32c48320292a07c3(Object p0, String p1) {
        j();
    }

    public void safedk_MTGMediaView_toggleCloseBtn_33268cb3c1aa80d780385f4533ec8884(Object p0, String p1) {
        try {
            if (!TextUtils.isEmpty(p1)) {
                try {
                    new JSONObject(p1).optInt("state", 1);
                } catch (Exception e2) {
                }
            }
            h.d(TAG, "SHOW CLOSE BTN ");
            showEndCardWebViewCloseBtn();
            g.a();
            g.a(p0, a(0));
        } catch (Exception e3) {
            e3.printStackTrace();
            g.a();
            g.b(p0, a(1));
        }
    }

    public void safedk_MTGMediaView_triggerCloseBtn_7c42ee6a33613cd9c2614c8189ded519(Object p0, String p1) {
        try {
            exitFullScreen();
            g.a();
            g.a(p0, a(0));
        } catch (Exception e2) {
            e2.printStackTrace();
            g.a();
            g.b(p0, a(1));
        }
    }

    public void safedk_MTGMediaView_setOrientation_498d3feaef5052d05c5abf4e927f5df6(Object p0, String p1) {
    }

    private static String safedk_MTGMediaView_a_47c5d8411384df0711c3ca8be59d8949(int p0) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", p0);
            String string = jSONObject.toString();
            if (TextUtils.isEmpty(string)) {
                return "";
            }
            return Base64.encodeToString(string.getBytes(), 2);
        } catch (Throwable th) {
            h.d(TAG, "code to string is error");
            return "";
        }
    }

    private static String safedk_MTGMediaView_a_9d70a11aec893d2b9e94647093190e4e(List<CampaignEx> list, String p1, String p2) {
        try {
            if (list.size() <= 0) {
                return null;
            }
            JSONArray camplistToJson = CampaignEx.parseCamplistToJson(list);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("campaignList", camplistToJson);
            jSONObject.put(MIntegralConstans.PROPERTIES_UNIT_ID, p1);
            jSONObject.put("sdk_info", p2);
            return jSONObject.toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes.dex */
    private static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        private static final /* synthetic */ a[] e = null;

        static {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;-><clinit>()V");
            safedk_MTGMediaView$a_clinit_74db40847e40929bf3a83c351d0ab725();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_MTGMediaView$a_clinit_74db40847e40929bf3a83c351d0ab725() {
            a = new a("BIG_IMAGE", 0);
            b = new a("VIDEO", 1);
            c = new a("FB", 2);
            d = new a("GIF", 3);
            e = new a[]{a, b, c, d};
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MTGMediaView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/nativex/view/MTGMediaView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.a = true;
        this.b = true;
        this.c = true;
        this.d = true;
        this.e = true;
        this.f = true;
        this.g = true;
        this.h = false;
        this.i = false;
        this.j = false;
        this.m = false;
        this.n = false;
        this.S = null;
        this.T = null;
        this.W = false;
        this.Z = false;
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MTGMediaView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/nativex/view/MTGMediaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.a = true;
        this.b = true;
        this.c = true;
        this.d = true;
        this.e = true;
        this.f = true;
        this.g = true;
        this.h = false;
        this.i = false;
        this.j = false;
        this.m = false;
        this.n = false;
        this.S = null;
        this.T = null;
        this.W = false;
        this.Z = false;
        a();
    }

    protected void safedk_MTGMediaView_onAttachedToWindow_8aa1c0b06b86053ae77d94adb0956b5c() {
        super.onAttachedToWindow();
        try {
            h.b(TAG, "onAttachedToWindow start:" + (this.H == null ? "" : this.H.getAppName()));
            if (this.c) {
                try {
                    this.Q = (SensorManager) getContext().getSystemService("sensor");
                    this.R = this.Q.getDefaultSensor(1);
                    this.P = new d(this, (byte) 0);
                    MintegralAccelerometerBridge.sensorManagerRegisterListener(this.Q, this.P, this.R, 2);
                    h.b(TAG, "register sensorlistener");
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            if (Build.VERSION.SDK_INT >= 11) {
                this.g = isHardwareAccelerated();
            }
            b();
            try {
                n();
                this.I = new Timer();
                this.I.schedule(new TimerTask() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.13
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public final void run() {
                        MTGMediaView.r(MTGMediaView.this).post(new Runnable() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.13.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    if (MTGMediaView.f(MTGMediaView.this) != null && MTGMediaView.f(MTGMediaView.this).getParent() == null) {
                                        MTGMediaView.q(MTGMediaView.this);
                                        if (MTGMediaView.g(MTGMediaView.this) != null && MTGMediaView.g(MTGMediaView.this).curIsFullScreen()) {
                                            h.b(MTGMediaView.TAG, "handler mPlayerView.setExitFullScreen();");
                                            MTGMediaView.g(MTGMediaView.this).setExitFullScreen();
                                        }
                                    }
                                    Message messageObtain = Message.obtain();
                                    if (MTGMediaView.c(MTGMediaView.this)) {
                                        messageObtain.what = 2;
                                    } else {
                                        messageObtain.what = 1;
                                    }
                                    MTGMediaView.r(MTGMediaView.this).sendMessage(messageObtain);
                                } catch (Throwable th2) {
                                    th2.printStackTrace();
                                }
                            }
                        });
                    }
                }, 0L, 300L);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            h.b(TAG, "onAttachedToWindow setDisplay finalmCurDisplayMode:" + this.T);
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    protected void safedk_MTGMediaView_onDetachedFromWindow_bd0cd47c03c5a00de9539f8d933ada26() {
        super.onDetachedFromWindow();
        try {
            h.b(TAG, new StringBuilder("onDetachedFromWindow appname:").append(this.H).toString() == null ? "" : this.H.getAppName());
            n();
            try {
                if (this.Q != null && this.P != null) {
                    this.Q.unregisterListener(this.P);
                    h.b(TAG, "unRegister sensorlistener");
                    return;
                }
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        th2.printStackTrace();
    }

    public void safedk_MTGMediaView_onWindowFocusChanged_1c45156cd59fb409f0dac144cf2d6b17(boolean p0) {
        super.onWindowFocusChanged(p0);
        try {
            h.d(TAG, "hasWindowFocus:" + p0);
            this.e = p0;
            if (this.T == a.b && this.o != null) {
                this.o.setIsFrontDesk(p0);
            }
            try {
                if (!this.h) {
                    h.b(TAG, "initFullPlayeron WindowFocuse 在半屏 return");
                } else if (this.o != null) {
                    if (this.e) {
                        if (this.o.isPlaying()) {
                            h.b(TAG, "fullscreen windowfocuse true isPlaying do nothing return");
                        } else if (this.o != null && !this.o.isComplete() && !this.o.getIsActiviePause()) {
                            h.d(TAG, "fullscreen windowfocuse true startOrPlayVideo");
                            this.o.onClickPlayButton();
                        }
                    } else {
                        h.b(TAG, "fullscreen windowfocuse false pasue======");
                        this.o.pause();
                    }
                } else {
                    h.d(TAG, "fullscreen playerview is null return");
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            requestLayout();
            h.b(TAG, "onWindowFocusChanged reqeusetlaytout");
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    protected void safedk_MTGMediaView_onMeasure_084191fbc1d7075c64298b1ab85c846b(int p0, int p1) {
        super.onMeasure(p0, p1);
        try {
            this.J = getHeight();
            this.K = getWidth();
            if (this.K == 0) {
                this.K = getMeasuredWidth();
                h.c(TAG, "onMeasure 宽度为0 调用getMeasuredWidth mDevWidth:" + this.K);
            }
            if (this.J == 0) {
                this.J = getMeasuredHeight();
                h.c(TAG, "onMeasure 高度为0 调用getMeasuredHeight mDevWidth:" + this.J);
            }
            h.b(TAG, "onMeasure pre mDevWidth " + this.K + " mDevHeight:" + this.J + " mCurDisplayMode:" + this.T + " mCurIsLandScape:" + this.i);
            if (this.K == 0 && this.J == 0) {
                this.K = (int) u();
                h.d(TAG, "onMeasure 宽度和高度都为0 宽度取屏幕宽度mDevWidth:" + this.K);
            }
            if (this.T == a.b && !this.h) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (this.J == 0 || ((layoutParams != null && layoutParams.height == -2) || (layoutParams != null && layoutParams.height == -1))) {
                    this.J = (int) ((((double) this.K) * this.M) / this.L);
                    h.b(TAG, "onMeasure mDevHeight为0并且设置WRAP_CONTENT 拿视频宽高算高度mDevHeight:" + this.J);
                }
                h.b(TAG, "onMeasure after mDevWidth " + this.K + " * mDevHeight *****" + this.J);
                g();
                return;
            }
            if (this.T == a.a && !this.h) {
                e();
            } else if (this.T == a.d && !this.h) {
                f();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void safedk_MTGMediaView_setNativeAd_99bf2456f9af583ca7a3bba6753f9690(Campaign p0) {
        try {
            if (p0 == null) {
                h.d(TAG, "setNativeAd campaign is null return");
                return;
            }
            if (this.H != null && this.H == p0) {
                h.b(TAG, "setNativeAd has init return");
                return;
            }
            this.e = true;
            this.f = true;
            this.g = true;
            this.h = false;
            this.i = false;
            this.j = false;
            this.n = false;
            t();
            this.H = (CampaignEx) p0;
            if (this.H.getMediaViewHolder() == null) {
                CampaignEx.a aVar = new CampaignEx.a();
                aVar.l = this.H.getAdvImpList();
                this.H.setMediaViewHolder(aVar);
                h.b(TAG, "setNativeAd mediaViewHolder appname:" + this.H.getAppName());
            }
            this.S = com.mintegral.msdk.videocommon.download.c.getInstance().a(k(), this.H.getId());
            h.d(TAG, "setNativeAd cid" + this.H.getId() + " appname:" + this.H.getAppName());
            if (this.m) {
                h.b(TAG, "setNativeAd setDisplay appname:" + this.H.getAppName());
                b();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void safedk_MTGMediaView_setOnMediaViewListener_834c1c9be5c314bf584b25d28ef2f9f5(OnMTGMediaViewListener p0) {
        this.U = p0;
    }

    public void safedk_MTGMediaView_setIsAllowFullScreen_a0c066777cb4e63c9536e6a217c030ae(boolean p0) {
        this.d = p0;
    }

    public void safedk_MTGMediaView_setAllowVideoRefresh_2c873d1300ac864d3bbf0c026336a581(boolean p0) {
        this.a = p0;
    }

    public void safedk_MTGMediaView_setAllowLoopPlay_e4c7455f5c02729b54d48a5d7af8a2e0(boolean p0) {
        this.b = p0;
    }

    public void safedk_MTGMediaView_setAllowScreenChange_65535fd4322b312f8ef9014dabc82a99(boolean p0) {
        this.c = p0;
    }

    public void safedk_MTGMediaView_destory_0adc10dde9fb1868b4ff95f0bd1d8df5() {
    }

    private void safedk_MTGMediaView_b_0f1c2f48043ed61e1bf6a6fd647eb53b() {
        try {
            this.T = a(true);
            h.d(TAG, "setDisplay mCurDisplayMode:" + this.T);
            changeNoticeURL();
            if (this.T != a.c) {
                if (this.T != a.a) {
                    if (this.T == a.b) {
                        c();
                    } else if (this.T == a.d) {
                        i();
                        d();
                    }
                } else {
                    try {
                        l.a((ImageView) this.v);
                        this.v.setVisibility(0);
                        this.u.setVisibility(8);
                        this.p.setVisibility(8);
                        this.r.setVisibility(8);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    try {
                        if (this.H != null) {
                            String imageUrl = this.H.getImageUrl();
                            if (!t.a(imageUrl) && getContext() != null) {
                                h.b(TAG, "fillBigimage startOrPlayVideo");
                                com.mintegral.msdk.base.common.c.b.a(getContext()).a(imageUrl, new com.mintegral.msdk.base.common.c.c() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.10
                                    @Override // com.mintegral.msdk.base.common.c.c
                                    public final void onFailedLoad(String str, String str2) {
                                        h.c(MTGMediaView.TAG, "load image fail in mtgmediaview");
                                    }

                                    @Override // com.mintegral.msdk.base.common.c.c
                                    public final void onSuccessLoad(Bitmap bitmap, String str) {
                                        h.b(MTGMediaView.TAG, "fillBigimage onSuccessLoad mCurDisplayMode:" + MTGMediaView.k(MTGMediaView.this));
                                        if (MTGMediaView.l(MTGMediaView.this) != null && MTGMediaView.k(MTGMediaView.this) == a.a) {
                                            if (bitmap != null) {
                                                h.b(MTGMediaView.TAG, "setimgeBitmap=======");
                                                MTGMediaView.a(MTGMediaView.this, bitmap.getWidth());
                                                MTGMediaView.b(MTGMediaView.this, bitmap.getHeight());
                                                MTGMediaView.l(MTGMediaView.this).setImageBitmap(bitmap);
                                            }
                                            MTGMediaView.l(MTGMediaView.this).setOnClickListener(new com.mintegral.msdk.widget.a() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.10.1
                                                @Override // com.mintegral.msdk.widget.a
                                                protected final void a() {
                                                    MTGMediaView.j(MTGMediaView.this);
                                                }
                                            });
                                        }
                                    }
                                });
                            }
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            } else {
                try {
                    this.u.setVisibility(0);
                    this.p.setVisibility(8);
                    this.v.setVisibility(8);
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
                if (this.H != null) {
                    this.H.getNativead();
                }
            }
            this.m = true;
        } catch (Throwable th4) {
            h.c(TAG, th4.getMessage(), th4);
        }
    }

    private void safedk_MTGMediaView_e_a653ada42fb09d9b9b96e8b38c2f143b() {
        try {
            if (this.T == a.a && this.K != 0 && this.O != 0 && this.N != 0) {
                int i = (this.K * this.O) / this.N;
                if (this.v != null && i != 0) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.v.getLayoutParams();
                    layoutParams.width = this.K;
                    layoutParams.height = i;
                    this.v.setLayoutParams(layoutParams);
                    h.d(TAG, "initBitImageViewWHByDevWh onMeasure mdevWidth:" + this.K + " mDevHeight:" + this.J + " finalHeigt:" + i);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void safedk_MTGMediaView_f_aca6a27a20000d79d3811fe6acd4ece3() {
        try {
            if (this.T == a.d) {
                if (this.K != 0 && this.O != 0 && this.N != 0) {
                    int i = (this.K * this.O) / this.N;
                    if (this.r != null && i != 0) {
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.r.getLayoutParams();
                        layoutParams.width = this.K;
                        layoutParams.height = i;
                        layoutParams.addRule(13);
                        this.r.setLayoutParams(layoutParams);
                        h.d(TAG, "initGifImageViewWHByDevWh onMeasure mdevWidth:" + this.K + " mDevHeight:" + this.J + " finalHeigt:" + i + this.H.getAppName());
                    }
                } else if (this.K != 0 && this.r != null) {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.r.getLayoutParams();
                    layoutParams2.width = this.K;
                    layoutParams2.height = (this.K * 627) / 1200;
                    layoutParams2.addRule(13);
                    this.r.setLayoutParams(layoutParams2);
                    h.d(TAG, "initGifImageViewWHByDevWh onMeasure mdevWidth:" + this.K + " mDevHeight:" + this.J + this.H.getAppName());
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void safedk_MTGMediaView_g_1e24fe4cea9183cfd53830fb5ec497d9() {
        try {
            if (this.T == a.b && this.p != null) {
                int iU = (int) u();
                int iK = l.k(getContext());
                if (!this.h) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.p.getLayoutParams();
                    layoutParams.width = this.K;
                    layoutParams.height = this.J;
                    layoutParams.addRule(13);
                    this.p.setLayoutParams(layoutParams);
                } else {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.z.getLayoutParams();
                    layoutParams2.width = iU;
                    layoutParams2.height = iK;
                    layoutParams2.addRule(13);
                    this.z.setLayoutParams(layoutParams2);
                }
                if (!this.h) {
                    a(this.o, this.K, this.J);
                } else {
                    a(this.o, iU, iK);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void safedk_MTGMediaView_h_ae39c5a93426c90d68db76a3f4bde5e4() {
        try {
            this.p.setVisibility(0);
            this.v.setVisibility(8);
            this.u.setVisibility(8);
            this.r.setVisibility(8);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void safedk_MTGMediaView_i_a3dd0b1bc7a5f575604e9a92e15b2a0a() {
        try {
            if (this.H != null) {
                String gifUrl = this.H.getGifUrl();
                if (!t.a(gifUrl) && getContext() != null) {
                    h.b(TAG, "fillGifimage");
                    MintegralNetworkBridge.webviewLoadDataWithBaseURL(this.s, null, "<!DOCTYPE html><html lang=\"en\"><head>  <meta charset=\"UTF-8\">  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"><meta http-equiv=\"X-UA-Compatible\" content=\"ie=edge\">  <title>Document</title>  <style>  *{    margin: 0;    padding: 0;  }  html, body{    width: 100%;    height: 100%;  }  body{    background-image: url('gifUrl');    background-position: center;    background-size: contain;    background-repeat: no-repeat;  }  </style></head><body></body></html>".replace("gifUrl", gifUrl), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
                    this.s.setInterceptTouch(true);
                    this.r.setOnClickListener(new com.mintegral.msdk.widget.a() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.11
                        @Override // com.mintegral.msdk.widget.a
                        protected final void a() {
                            MTGMediaView.j(MTGMediaView.this);
                            h.b(MTGMediaView.TAG, "CLICK WEBVIEW LAYOUT ");
                        }
                    });
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private String safedk_MTGMediaView_k_254e9ee8d65390cdc08397280d48f473() {
        try {
            if (this.H != null && t.b(this.H.getCampaignUnitId())) {
                return this.H.getCampaignUnitId();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return null;
    }

    private a safedk_MTGMediaView_a_1e732cae13646b6be007d4babc77b78a(boolean p0) {
        a aVar = null;
        try {
            if (this.H == null) {
                return null;
            }
            h.b(TAG, "initCurDisplayMode appname:" + this.H.getAppName());
            if (t.a(this.H.getVideoUrlEncode())) {
                if (t.b(this.H.getImageUrl())) {
                    aVar = a.a;
                    h.b(TAG, "没有视频 只有大图 显示大图");
                }
                if (t.b(this.H.getGifUrl())) {
                    h.b(TAG, "没有视频 有gif图 显示gif图");
                    if (t.a(this.H.getImageUrl())) {
                        h.b(TAG, "没有视频 没有大图 有gif图 显示gif图");
                        aVar = a.d;
                    }
                    this.s.setWebViewClient(new f(this));
                    i();
                    return aVar;
                }
                return aVar;
            }
            if (Build.VERSION.SDK_INT >= 14 && this.g && this.S != null) {
                if (t.b(this.H.getVideoUrlEncode()) && t.a(this.H.getImageUrl())) {
                    a aVar2 = a.b;
                    h.b(TAG, "只有视频 没有大图 显示视频");
                    return aVar2;
                }
                if (!t.b(this.H.getVideoUrlEncode()) || !t.b(this.H.getImageUrl())) {
                    return null;
                }
                h.b(TAG, "有视频 又有大图 进入判断逻辑");
                int iB = 100;
                if (o() != null) {
                    iB = o().b();
                }
                h.b(TAG, "readyRate:" + iB);
                if (k.a(this.S, iB)) {
                    a aVar3 = a.b;
                    h.b(TAG, "满足readyrate 显示视频");
                    return aVar3;
                }
                a aVar4 = a.a;
                h.b(TAG, "没有满足readyrate 暂时显示大图 判断是否监听下载");
                if (p0) {
                    if (this.a) {
                        h.b(TAG, "可以监听下载 下载满足readyrate之后 显示大图");
                        this.S.b(new e(this));
                        return aVar4;
                    }
                    h.b(TAG, "开发者禁止监听下载 一直显示大图");
                    return aVar4;
                }
                return aVar4;
            }
            h.d(TAG, "版本小于4.0或者没有开启硬件加速 显示大图 isHard:" + this.g + " downloadtask:" + (this.S != null));
            return a.a;
        } catch (Throwable th) {
            th.printStackTrace();
            h.b(TAG, "默认显示大图");
            return a.a;
        }
    }

    private void safedk_MTGMediaView_l_f097f141300e5c4df98da76ebcf06414() {
        try {
            if (this.H == null) {
                h.b(TAG, "campaign is null addPlayerView return");
            }
            h.b(TAG, "specSize addPlayerView");
            if (this.o != null && this.o.getParent() != null) {
                ((ViewGroup) this.o.getParent()).removeView(this.o);
            }
            h();
            this.o = new MediaViewPlayerView(getContext());
            this.o.setAllowLoopPlay(this.b);
            this.o.initPlayerViewData(m(), this.H, p(), this, this.S, k());
            this.o.setOnMediaViewPlayerViewListener(new b(this));
            RelativeLayout relativeLayout = this.p;
            MediaViewPlayerView mediaViewPlayerView = this.o;
            if (mediaViewPlayerView != null) {
                relativeLayout.addView(mediaViewPlayerView, -1, -1);
            }
            try {
                if (this.o == null) {
                    h.b(TAG, "setPlayerViewListener playerview is null return");
                } else {
                    this.o.setOnClickListener(new com.mintegral.msdk.widget.a() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.9
                        @Override // com.mintegral.msdk.widget.a
                        protected final void a() {
                            try {
                                if (!MTGMediaView.c(MTGMediaView.this)) {
                                    MTGMediaView.d(MTGMediaView.this);
                                }
                                if (MTGMediaView.e(MTGMediaView.this) && !MTGMediaView.c(MTGMediaView.this) && (MTGMediaView.f(MTGMediaView.this) == null || MTGMediaView.f(MTGMediaView.this).getParent() == null)) {
                                    if (MTGMediaView.g(MTGMediaView.this).halfLoadingViewisVisible() || !MTGMediaView.g(MTGMediaView.this).isPlaying()) {
                                        h.b(MTGMediaView.TAG, "is loading or no playing return;");
                                        return;
                                    } else {
                                        MTGMediaView.h(MTGMediaView.this);
                                        return;
                                    }
                                }
                                if (MTGMediaView.c(MTGMediaView.this)) {
                                    h.b(MTGMediaView.TAG, "fullScreenShowUI");
                                    MTGMediaView.i(MTGMediaView.this);
                                } else {
                                    MTGMediaView.j(MTGMediaView.this);
                                    h.d(MTGMediaView.TAG, "不允许全屏 跳gp");
                                }
                            } catch (Throwable th) {
                                h.c(MTGMediaView.TAG, th.getMessage(), th);
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0082 A[Catch: Exception -> 0x00a6, TryCatch #0 {Exception -> 0x00a6, blocks: (B:3:0x0001, B:6:0x0006, B:8:0x0020, B:10:0x003d, B:12:0x004e, B:14:0x0061, B:15:0x0082, B:17:0x008e), top: B:22:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x008e A[Catch: Exception -> 0x00a6, TRY_LEAVE, TryCatch #0 {Exception -> 0x00a6, blocks: (B:3:0x0001, B:6:0x0006, B:8:0x0020, B:10:0x003d, B:12:0x004e, B:14:0x0061, B:15:0x0082, B:17:0x008e), top: B:22:0x0001 }] */
    private String safedk_MTGMediaView_m_995017ef0d11f1bbe9c71709648e8af9() {
        String videoUrlEncode;
        String str = null;
        try {
            if (this.H != null) {
                h.b(TAG, "getPlayUrl curDisplay:" + this.T);
                if (this.S != null) {
                    int iH = this.S.h();
                    h.b(TAG, "downloadState:" + iH);
                    if (iH == 5) {
                        String strC = this.S.c();
                        if (MintegralFilesBridge.fileExists(new File(strC)) && this.S.d() == l.a(new File(strC))) {
                            h.b(TAG, "本地已下载完 拿本地播放地址：" + strC + " state：" + iH);
                            str = strC;
                        } else {
                            videoUrlEncode = this.H.getVideoUrlEncode();
                            if (t.b(videoUrlEncode)) {
                                h.b(TAG, "本地尚未下载完 拿网络地址：" + videoUrlEncode);
                                str = videoUrlEncode;
                            }
                        }
                    } else {
                        videoUrlEncode = this.H.getVideoUrlEncode();
                        if (t.b(videoUrlEncode)) {
                            h.b(TAG, "本地尚未下载完 拿网络地址：" + videoUrlEncode);
                            str = videoUrlEncode;
                        }
                    }
                } else {
                    videoUrlEncode = this.H.getVideoUrlEncode();
                    if (t.b(videoUrlEncode)) {
                        h.b(TAG, "本地尚未下载完 拿网络地址：" + videoUrlEncode);
                        str = videoUrlEncode;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return str;
    }

    private void safedk_MTGMediaView_n_f40de1468026e8a4dfa469e617465d5f() {
        try {
            if (this.I != null) {
                this.I.cancel();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private boolean safedk_MTGMediaView_a_029467a28488287c764d71ccab1d9dbd(View p0) {
        if (p0 == null) {
            return false;
        }
        try {
            if (p0.getVisibility() != 0) {
                return false;
            }
            Rect rect = new Rect();
            if (!p0.getLocalVisibleRect(rect)) {
                return false;
            }
            long jWidth = rect.width() * rect.height();
            long height = p0.getHeight() * p0.getWidth();
            return height > 0 && l.n(getContext()) && this.e && jWidth >= ((long) (((float) height) * 0.5f)) && isShown();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    private com.mintegral.msdk.b.d safedk_MTGMediaView_o_0628cad2bdf2bb67cf1402fd18c0892c() {
        com.mintegral.msdk.b.d dVarB;
        try {
            if (this.H == null || t.a(this.H.getCampaignUnitId())) {
                dVarB = null;
            } else {
                String campaignUnitId = this.H.getCampaignUnitId();
                String strK = com.mintegral.msdk.base.controller.a.d().k();
                if (t.a(campaignUnitId) || t.a(strK)) {
                    dVarB = com.mintegral.msdk.b.d.b(campaignUnitId);
                } else {
                    com.mintegral.msdk.b.b.a();
                    dVarB = com.mintegral.msdk.b.b.c(strK, campaignUnitId);
                    if (dVarB == null) {
                        dVarB = com.mintegral.msdk.b.d.b(campaignUnitId);
                    }
                }
            }
            return dVarB;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private boolean safedk_MTGMediaView_p_d34ef3b9e1b0923c361ecb70d31cdbee() {
        boolean z = false;
        try {
            com.mintegral.msdk.b.d dVarO = o();
            if (dVarO != null) {
                int i = dVarO.i();
                h.b(TAG, "========autoPlayType：" + i);
                if (i == 1) {
                    if (l.a(getContext())) {
                        h.b(TAG, "========wifi下自动播放");
                        z = true;
                    } else {
                        h.b(TAG, "========wifi下自动播放 但目前不是wifi环境 现在为点击播放");
                    }
                } else if (i == 2) {
                    h.b(TAG, "========点击播放");
                } else if (i == 3) {
                    h.b(TAG, "========有网自动播放");
                    if (l.b(getContext())) {
                        z = true;
                    }
                } else if (l.a(getContext())) {
                    h.b(TAG, "========else wifi下自动播放");
                    z = true;
                } else {
                    h.b(TAG, "========else wifi下自动播放 但目前不是wifi环境 现在为点击播放");
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return z;
    }

    public void safedk_MTGMediaView_onPlayStarted_2c2b1b2a66482821e0fb0589af380477(int p0) {
    }

    public void safedk_MTGMediaView_onPlayCompleted_7e272ab452ae4f865d26e7f8dbf65846() {
    }

    public void safedk_MTGMediaView_onPlayError_6b2aa00c2bfa7d6523c3c4fca61ad861(String p0) {
        try {
            h.b("error", p0);
            if (this.H != null && this.H.getMediaViewHolder() != null && !this.H.getMediaViewHolder().d && !TextUtils.isEmpty(this.H.getCampaignUnitId()) && this.H.getNativeVideoTracking() != null && this.H.getNativeVideoTracking().k() != null) {
                this.H.getMediaViewHolder().d = true;
                com.mintegral.msdk.click.a.a(getContext(), this.H, this.H.getCampaignUnitId(), this.H.getNativeVideoTracking().k(), false);
            }
            try {
                u uVarA = u.a(i.a(getContext()));
                n nVar = null;
                if (!TextUtils.isEmpty(this.H.getNoticeUrl())) {
                    int iN = com.mintegral.msdk.base.utils.c.n(getContext());
                    nVar = new n("2000021", iN, this.H.getNoticeUrl(), p0, com.mintegral.msdk.base.utils.c.a(getContext(), iN));
                } else if (!TextUtils.isEmpty(this.H.getClickURL())) {
                    int iN2 = com.mintegral.msdk.base.utils.c.n(getContext());
                    nVar = new n("2000021", iN2, this.H.getClickURL(), p0, com.mintegral.msdk.base.utils.c.a(getContext(), iN2));
                }
                if (nVar != null) {
                    nVar.h(this.H.getId());
                    nVar.b(this.H.getVideoUrlEncode());
                    nVar.j(p0);
                    nVar.f(this.H.getRequestIdNotice());
                    nVar.g(k());
                    uVarA.a(nVar);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            com.mintegral.msdk.mtgnative.c.b.a(this.H.getCampaignUnitId(), this.H);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void safedk_MTGMediaView_onPlayProgressMS_c370dbfc7c993e6999d91d5da7e94583(int p0, int p1) {
    }

    public void safedk_MTGMediaView_OnBufferingStart_ed50396e487b8207a4688b43c41d00ce(String p0) {
        h.b("bufferMsg", p0);
    }

    public void safedk_MTGMediaView_OnBufferingEnd_2c795201292b0a1a4f6ecc01227f567d() {
        h.b("bufferend", "bufferend");
    }

    public void safedk_MTGMediaView_onPlaySetDataSourceError_c16a7355c79cd882273d0abc7b884d3b(String p0) {
        h.b("errorstr", p0);
    }

    /* JADX INFO: renamed from: com.mintegral.msdk.nativex.view.MTGMediaView$8, reason: invalid class name */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView$8;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView$8;-><clinit>()V");
                safedk_MTGMediaView$8_clinit_abcae6ae67c5e90a52820d00a18d96ce();
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView$8;-><clinit>()V");
            }
        }

        static void safedk_MTGMediaView$8_clinit_abcae6ae67c5e90a52820d00a18d96ce() {
            a = new int[BaseView.a.a().length];
            try {
                a[BaseView.a.b - 1] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[BaseView.a.a - 1] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    private View safedk_MTGMediaView_q_fae5b88c85c28eb95f43a683b4e01649() {
        try {
            this.aa = new RelativeLayout(getContext());
            this.aa.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            this.ab = new ImageView(getContext());
            this.ab.setScaleType(ImageView.ScaleType.FIT_XY);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(l.a(getContext(), 30.0f), l.a(getContext(), 30.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(10);
            layoutParams.topMargin = l.a(getContext(), 8.0f);
            layoutParams.rightMargin = l.a(getContext(), 8.0f);
            this.ab.setLayoutParams(layoutParams);
            this.ab.setBackgroundResource(q.a(getContext(), "mintegral_nativex_close", "drawable"));
            this.ab.setOnClickListener(new View.OnClickListener() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.15
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MTGMediaView.this.exitFullScreen();
                }
            });
            this.t.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            RelativeLayout relativeLayout = this.aa;
            WindVaneWebViewForNV windVaneWebViewForNV = this.t;
            if (windVaneWebViewForNV != null) {
                relativeLayout.addView(windVaneWebViewForNV);
            }
            RelativeLayout relativeLayout2 = this.aa;
            ImageView imageView = this.ab;
            if (imageView != null) {
                relativeLayout2.addView(imageView);
            }
            return this.aa;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void safedk_MTGMediaView_exitFullScreen_a1479e74c900e0b30e5fe1e3c299e823() {
        try {
            r();
            h.b(TAG, "=========webview close mAllowLoopPlay:" + this.b);
            if (this.b) {
                h.b(TAG, "播放结束 调用onClickPlayButton");
                this.o.onClickPlayButton();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void safedk_MTGMediaView_showEndCardWebViewCloseBtn_ddc63e00ed65a4ab0b90f26f512079b3() {
        if (this.ab != null && this.ab.getVisibility() != 0) {
            this.ab.setVisibility(0);
        }
    }

    public void safedk_MTGMediaView_hideEndCardWebViewCloseBtn_422158976c29a908e0b3f31d9557aa75() {
        if (this.ab != null && this.ab.getVisibility() == 0) {
            this.ab.setVisibility(8);
        }
    }

    private void safedk_MTGMediaView_r_31e9f0ce4ca8011062610a67c6ce3c85() {
        try {
            FrameLayout frameLayout = (FrameLayout) getRootView().findViewById(R.id.content);
            FrameLayout frameLayout2 = (FrameLayout) getRootView().findViewById(100);
            RelativeLayout relativeLayout = (RelativeLayout) getRootView().findViewById(101);
            RelativeLayout relativeLayout2 = (RelativeLayout) getRootView().findViewById(103);
            RelativeLayout relativeLayout3 = (relativeLayout2 != null || relativeLayout == null) ? relativeLayout2 : (RelativeLayout) relativeLayout.findViewById(103);
            RelativeLayout relativeLayout4 = (RelativeLayout) getRootView().findViewById(q.a(getContext(), "mintegral_full_rl_playcontainer", "id"));
            RelativeLayout relativeLayout5 = (relativeLayout4 != null || relativeLayout3 == null) ? relativeLayout4 : (RelativeLayout) relativeLayout3.findViewById(q.a(getContext(), "mintegral_full_rl_playcontainer", "id"));
            RelativeLayout relativeLayout6 = (RelativeLayout) getRootView().findViewById(q.a(getContext(), "mintegral_full_player_parent", "id"));
            RelativeLayout relativeLayout7 = (relativeLayout6 != null || relativeLayout5 == null) ? relativeLayout6 : (RelativeLayout) relativeLayout5.findViewById(q.a(getContext(), "mintegral_full_player_parent", "id"));
            ProgressBar progressBar = (ProgressBar) getRootView().findViewById(q.a(getContext(), "mintegral_full_pb_loading", "id"));
            RelativeLayout relativeLayout8 = (RelativeLayout) getRootView().findViewById(q.a(getContext(), "mintegral_full_rl_install", "id"));
            LinearLayout linearLayout = (LinearLayout) getRootView().findViewById(q.a(getContext(), "mintegral_full_ll_pro_dur", "id"));
            ViewGroup viewGroup = frameLayout2 != null ? (ViewGroup) frameLayout2.getParent() : null;
            if (relativeLayout3 != null) {
                relativeLayout3.removeView(linearLayout);
            } else if (linearLayout != null && linearLayout.getParent() != null) {
                ((ViewGroup) linearLayout.getParent()).removeView(linearLayout);
            }
            if (this.aa != null) {
                if (relativeLayout3 != null) {
                    relativeLayout3.removeView(this.aa);
                } else if (this.aa.getParent() != null) {
                    ((ViewGroup) this.aa.getParent()).removeView(this.aa);
                }
                this.t.setBackListener(null);
                this.t.setObject(null);
                this.t = null;
                this.aa = null;
            }
            if (relativeLayout3 != null) {
                relativeLayout3.removeView(relativeLayout8);
            } else if (relativeLayout8 != null && relativeLayout8.getParent() != null) {
                ((ViewGroup) relativeLayout8.getParent()).removeView(relativeLayout8);
            }
            if (relativeLayout3 != null) {
                relativeLayout3.removeView(progressBar);
            } else if (progressBar != null && progressBar.getParent() != null) {
                ((ViewGroup) progressBar.getParent()).removeView(progressBar);
            }
            if (relativeLayout7 != null) {
                relativeLayout7.removeView(this.o);
            }
            if (relativeLayout5 != null) {
                relativeLayout5.removeView(relativeLayout7);
            } else if (relativeLayout7 != null && relativeLayout7.getParent() != null) {
                ((ViewGroup) relativeLayout7.getParent()).removeView(relativeLayout7);
            }
            if (relativeLayout3 != null) {
                relativeLayout3.removeView(relativeLayout5);
            } else if (relativeLayout5 != null && relativeLayout5.getParent() != null) {
                ((ViewGroup) relativeLayout5.getParent()).removeView(relativeLayout5);
            } else if (this.y != null) {
                this.y.removeView(this.z);
            }
            if (relativeLayout != null) {
                relativeLayout.removeView(relativeLayout3);
            } else if (relativeLayout3 != null && relativeLayout3.getParent() != null) {
                ((ViewGroup) relativeLayout3.getParent()).removeView(relativeLayout3);
            } else if (this.x != null) {
                ((ViewGroup) this.x).removeView(this.y);
                ((ViewGroup) this.x.getParent()).removeView(this.x);
            }
            if (frameLayout != null) {
                if (relativeLayout != null) {
                    frameLayout.removeView(relativeLayout);
                } else {
                    frameLayout.removeView(this.x);
                    if (this.x.getParent() != null) {
                        ((ViewGroup) this.x.getParent()).removeView(this.x);
                        this.x.setVisibility(8);
                    }
                }
            }
            setVisibility(0);
            requestLayout();
            if (viewGroup != null) {
                if (this.o.getParent() != null && this.o.getParent() != viewGroup) {
                    ((ViewGroup) this.o.getParent()).removeView(this.o);
                }
                MediaViewPlayerView mediaViewPlayerView = this.o;
                int i = this.F;
                if (mediaViewPlayerView != null) {
                    viewGroup.addView(mediaViewPlayerView, i);
                }
                viewGroup.removeView(frameLayout2);
                viewGroup.invalidate();
            }
            try {
                if (this.U != null) {
                    this.U.onExitFullscreen();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.h = false;
            if (this.o != null) {
                this.o.setExitFullScreen();
                this.o.closeSound();
                this.o.gonePauseView();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    private boolean safedk_MTGMediaView_s_e45b46fb4cc71d8da389f4c45567edaf() {
        try {
            this.z = this.y.getMintegralFullPlayContainer();
            this.E = this.y.getMintegralFullPlayerParent();
            this.A = this.y.getMintegralFullClose();
            this.B = this.y.getMintegralFullIvClose();
            this.C = this.y.getMintegralFullTvInstall();
            this.D = this.y.getMintegralFullPb();
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    private void safedk_MTGMediaView_t_3bfc792d8badfa81ad8b73aed04528e3() {
        try {
            this.i = l.j(getContext()) >= l.k(getContext());
            this.j = this.i;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private float safedk_MTGMediaView_u_2fa51210936b7bfef78f1e217e185f9c() {
        try {
            float fJ = l.j(getContext());
            if (this.i) {
                return fJ + l.l(getContext());
            }
            return fJ;
        } catch (Throwable th) {
            th.printStackTrace();
            return 0.0f;
        }
    }

    private float safedk_MTGMediaView_v_4e3ebe521eee2f33edbf3324ca72e485() {
        try {
            float fK = l.k(getContext());
            if (!this.i) {
                return fK + l.l(getContext());
            }
            return fK;
        } catch (Throwable th) {
            th.printStackTrace();
            return 0.0f;
        }
    }

    private void safedk_MTGMediaView_a_250cf74cf69a3f3b9bb5bf615a21290e(View p0, float p1, float p2) {
        boolean z = false;
        double d2 = 0.0d;
        try {
            if (p0 == null) {
                h.b(TAG, "setPlayViewParamsByVidoWH view is null");
                return;
            }
            if (this.L > 0.0d && this.M > 0.0d) {
                double d3 = this.L / this.M;
                if (p1 > 0.0f && p2 > 0.0f) {
                    d2 = p1 / p2;
                }
                double dA = l.a(Double.valueOf(d3));
                double dA2 = l.a(Double.valueOf(d2));
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.p.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) p0.getLayoutParams();
                if (((getContext().getResources().getConfiguration().screenLayout & 15) >= 3) && this.i) {
                    z = true;
                }
                if (dA > dA2) {
                    double d4 = (((double) p1) * this.M) / this.L;
                    h.b(TAG, " setPlayView 宽铺满 playerViewHeight:" + d4 + " onMeasure mDevWidth " + this.K + " * mDevHeight *****" + this.J);
                    layoutParams2.width = -1;
                    layoutParams2.height = z ? -1 : (int) d4;
                    layoutParams2.addRule(13);
                    layoutParams.width = this.K;
                    layoutParams.height = (int) d4;
                    layoutParams.addRule(13);
                } else if (dA < dA2) {
                    double d5 = ((double) p2) * d3;
                    layoutParams2.width = z ? -1 : (int) d5;
                    layoutParams2.height = -1;
                    layoutParams2.addRule(13);
                    layoutParams.width = (int) d5;
                    layoutParams.height = this.J;
                    layoutParams.addRule(13);
                    h.b(TAG, "setPlayView 高铺满 playerViewWidth:" + d5 + " mDevWidth " + this.K + " * mDevHeight *****" + this.J);
                } else {
                    layoutParams2.width = -1;
                    layoutParams2.height = -1;
                    layoutParams.width = this.K;
                    layoutParams.height = this.J;
                    layoutParams.addRule(13);
                    h.b(TAG, "setPlayView 铺满父布局  videoWHDivide_final：" + dA + "  screenWHDivide_final：" + dA2);
                }
                if (!this.h) {
                    this.p.setLayoutParams(layoutParams);
                }
                p0.setLayoutParams(layoutParams2);
                return;
            }
            try {
                if (p0 == null) {
                    h.b(TAG, "setPlayViewParamsDefault view is null");
                } else if (this.i) {
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) p0.getLayoutParams();
                    layoutParams3.width = -1;
                    layoutParams3.height = -1;
                    p0.setLayoutParams(layoutParams3);
                } else {
                    RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) p0.getLayoutParams();
                    float fU = u();
                    layoutParams4.width = -1;
                    layoutParams4.height = (((int) fU) * 9) / 16;
                    layoutParams4.addRule(13);
                    p0.setLayoutParams(layoutParams4);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void safedk_MTGMediaView_w_222c127a1dbe0c629893616b7eede962() {
        try {
            if (this.A != null || this.ab != null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(l.a(getContext(), 30.0f), l.a(getContext(), 30.0f));
                layoutParams.addRule(11);
                layoutParams.addRule(10);
                layoutParams.topMargin = l.a(getContext(), 8.0f);
                layoutParams.rightMargin = l.a(getContext(), 8.0f);
                if (this.A != null) {
                    this.A.setLayoutParams(layoutParams);
                }
                if (this.ab != null) {
                    this.ab.setLayoutParams(layoutParams);
                }
                updateViewManger(false);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void safedk_MTGMediaView_x_65b72130ce447e350a31274fa8f359d3() {
        try {
            if (this.A != null || this.ab != null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(l.a(getContext(), 30.0f), l.a(getContext(), 30.0f));
                layoutParams.addRule(11);
                layoutParams.addRule(10);
                if (this.V == 0 && l.m(getContext())) {
                    layoutParams.rightMargin = l.l(getContext()) + l.a(getContext(), 8.0f);
                } else {
                    layoutParams.rightMargin = l.a(getContext(), 8.0f);
                }
                layoutParams.topMargin = l.a(getContext(), 8.0f);
                if (this.A != null) {
                    this.A.setLayoutParams(layoutParams);
                }
                if (this.ab != null) {
                    this.ab.setLayoutParams(layoutParams);
                }
                updateViewManger(true);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void safedk_MTGMediaView_updateViewManger_16ed417cfaf8fb691de8be0d344d3d96(boolean p0) {
        com.mintegral.msdk.nativex.view.mtgfullview.b bVarA = com.mintegral.msdk.nativex.view.mtgfullview.b.a(getContext());
        if (bVarA != null) {
            try {
                com.mintegral.msdk.nativex.view.mtgfullview.b.a(this.y);
                bVarA.a(p0, !this.o.isComplete(), this.y);
                bVarA.a(p0, this.y, this.V);
            } catch (NullPointerException e2) {
                e2.printStackTrace();
                return;
            }
        }
        if ((this.y instanceof MIntegralTopFullView) && bVarA != null) {
            com.mintegral.msdk.nativex.view.mtgfullview.b.a(p0 ? false : true, this.y);
        }
    }

    private void safedk_MTGMediaView_a_26f687a1e8187ed35ee70f3d80534bf5(int p0, int p1) {
        CampaignEx.a mediaViewHolder;
        int i;
        int i2 = 0;
        try {
            if (this.H != null && (mediaViewHolder = this.H.getMediaViewHolder()) != null && !mediaViewHolder.i && p1 != 0) {
                List<Map<Integer, String>> listE = this.H.getNativeVideoTracking().e();
                int i3 = ((p0 + 1) * 100) / p1;
                if (listE != null) {
                    while (i2 < listE.size()) {
                        Map<Integer, String> map = listE.get(i2);
                        if (map != null && map.size() > 0) {
                            Iterator<Map.Entry<Integer, String>> it = map.entrySet().iterator();
                            while (it.hasNext()) {
                                Map.Entry<Integer, String> next = it.next();
                                int iIntValue = next.getKey().intValue();
                                String value = next.getValue();
                                if (iIntValue > i3 || TextUtils.isEmpty(value)) {
                                    i = i2;
                                } else {
                                    com.mintegral.msdk.click.a.a(getContext(), this.H, this.H.getCampaignUnitId(), new String[]{value}, true);
                                    it.remove();
                                    listE.remove(i2);
                                    i = i2 - 1;
                                }
                                i2 = i;
                            }
                        }
                        i2++;
                    }
                    if (listE.size() <= 0) {
                        mediaViewHolder.i = true;
                    }
                }
            }
        } catch (Throwable th) {
            h.d("", "reportPlayPercentageData error");
        }
    }

    private void safedk_MTGMediaView_y_716210e2c11ced4540f1cfcea2937544() {
        int i;
        try {
            if (this.H != null && this.H.getNativeVideoTracking() != null) {
                String[] strArrD = this.H.getNativeVideoTracking().d();
                if (this.i) {
                    i = k;
                } else {
                    i = l;
                }
                for (String str : strArrD) {
                    if (!TextUtils.isEmpty(str)) {
                        com.mintegral.msdk.click.a.a(getContext(), this.H, this.H.getCampaignUnitId(), str + "&orienation=" + i, false, false);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    public void safedk_MTGMediaView_changeNoticeURL_ca2e3ed1843ac5e3b9bd5994f09112d7() {
        String string;
        if (this.H != null) {
            String noticeUrl = this.H.getNoticeUrl();
            if (!TextUtils.isEmpty(noticeUrl)) {
                if (noticeUrl.contains("is_video")) {
                    if (this.T == a.b) {
                        if (noticeUrl.contains("is_video=2")) {
                            string = noticeUrl.replace("is_video=2", "is_video=1");
                        } else {
                            string = noticeUrl;
                        }
                    } else if (this.T == a.a && noticeUrl.contains("is_video=1")) {
                        string = noticeUrl.replace("is_video=1", "is_video=2");
                    } else {
                        string = noticeUrl;
                    }
                } else {
                    String str = "";
                    if (this.T == a.b) {
                        str = "1";
                    } else if (this.T == a.a) {
                        str = "2";
                    }
                    StringBuilder sb = new StringBuilder(noticeUrl);
                    if (noticeUrl.contains("?")) {
                        sb.append("&is_video=").append(str);
                    } else {
                        sb.append("?is_video=").append(str);
                    }
                    string = sb.toString();
                }
                this.H.setNoticeUrl(string);
            }
        }
    }

    public String safedk_MTGMediaView_getAddNVT2ToNoticeURL_37ed13cdf64afb5cfa8343997a9571eb() {
        if (this.H == null) {
            return null;
        }
        String noticeUrl = this.H.getNoticeUrl();
        if (!TextUtils.isEmpty(noticeUrl) && !noticeUrl.contains(CampaignEx.JSON_KEY_NV_T2)) {
            StringBuilder sb = new StringBuilder(noticeUrl);
            sb.append("&nv_t2=").append(this.H.getNvT2());
            return sb.toString();
        }
        return noticeUrl;
    }

    public boolean safedk_MTGMediaView_canShowVideo_339f6e8204b2f20229000aa7021d6d6b() {
        a aVarA = a(false);
        return aVarA == a.b || aVarA == a.c;
    }

    /* JADX INFO: loaded from: classes.dex */
    private class d implements SensorEventListener {
        private d() {
        }

        /* synthetic */ d(MTGMediaView mTGMediaView, byte b) {
            this();
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            int iRound;
            try {
                float[] fArr = sensorEvent.values;
                float f = -fArr[0];
                float f2 = -fArr[1];
                float f3 = -fArr[2];
                if (((f * f) + (f2 * f2)) * 4.0f >= f3 * f3) {
                    iRound = 90 - Math.round(((float) Math.atan2(-f2, f)) * 57.29578f);
                    while (iRound >= 360) {
                        iRound -= 360;
                    }
                    while (iRound < 0) {
                        iRound += 360;
                    }
                } else {
                    iRound = -1;
                }
                final float fD = MTGMediaView.D(MTGMediaView.this);
                final int iK = l.k(MTGMediaView.this.getContext());
                if ((iRound > 45 && iRound < 135) || (iRound > 225 && iRound < 315)) {
                    MTGMediaView.r(MTGMediaView.this).postDelayed(new Runnable() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.d.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (fD >= iK && !MTGMediaView.E(MTGMediaView.this)) {
                                    h.d(MTGMediaView.TAG, "--------------");
                                    MTGMediaView.a(MTGMediaView.this, true);
                                    MTGMediaView.b(MTGMediaView.this, true);
                                    com.mintegral.msdk.nativex.view.mtgfullview.b.a(MTGMediaView.this.getContext());
                                    com.mintegral.msdk.nativex.view.mtgfullview.b.a(MTGMediaView.w(MTGMediaView.this), MTGMediaView.z(MTGMediaView.this));
                                    MTGMediaView.F(MTGMediaView.this);
                                    MTGMediaView.G(MTGMediaView.this);
                                    MTGMediaView.H(MTGMediaView.this);
                                    MTGMediaView.I(MTGMediaView.this);
                                    if (MTGMediaView.y(MTGMediaView.this) != null) {
                                        h.a(MTGMediaView.TAG, "=====orientation----");
                                        MTGMediaView.y(MTGMediaView.this).orientation(MTGMediaView.z(MTGMediaView.this));
                                    }
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }, 200L);
                    return;
                }
                if ((iRound > 135 && iRound < 225) || ((iRound > 315 && iRound < 360) || ((iRound >= 0 && iRound <= 45) || iRound == -1))) {
                    MTGMediaView.r(MTGMediaView.this).postDelayed(new Runnable() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.d.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (fD <= iK && MTGMediaView.E(MTGMediaView.this)) {
                                    h.d(MTGMediaView.TAG, "|||||||||||||||||");
                                    MTGMediaView.a(MTGMediaView.this, false);
                                    MTGMediaView.b(MTGMediaView.this, false);
                                    com.mintegral.msdk.nativex.view.mtgfullview.b.a(MTGMediaView.this.getContext());
                                    com.mintegral.msdk.nativex.view.mtgfullview.b.a(MTGMediaView.w(MTGMediaView.this), MTGMediaView.z(MTGMediaView.this));
                                    MTGMediaView.J(MTGMediaView.this);
                                    MTGMediaView.G(MTGMediaView.this);
                                    MTGMediaView.H(MTGMediaView.this);
                                    MTGMediaView.I(MTGMediaView.this);
                                    if (MTGMediaView.y(MTGMediaView.this) != null) {
                                        h.a(MTGMediaView.TAG, "=====orientation|||||");
                                        MTGMediaView.y(MTGMediaView.this).orientation(MTGMediaView.z(MTGMediaView.this));
                                    }
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }, 200L);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private WindVaneWebViewForNV safedk_MTGMediaView_z_ee7cf11d43f5b9d98c0eff180e2e1a6c() {
        try {
            h.d(TAG, "getEndCardWebview hadStarLoad:" + this.Z + "-endCardWebview:" + this.t);
            if (this.t != null && this.Z) {
                return this.t;
            }
            if (!this.Z) {
                A();
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void safedk_MTGMediaView_A_e5b5d5a3243a183c70c8bdd8343721a5() {
        try {
            int nvT2 = this.H.getNvT2();
            if (this.t == null) {
                this.t = new WindVaneWebViewForNV(getContext());
                this.t.setObject(this);
                this.t.setBackListener(new com.mintegral.msdk.nativex.listener.b() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.6
                    @Override // com.mintegral.msdk.nativex.listener.b
                    public final void a() {
                        MTGMediaView.this.exitFullScreen();
                    }
                });
                this.t.setWebViewListener(new com.mintegral.msdk.mtgjscommon.b.a() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.7
                    @Override // com.mintegral.msdk.mtgjscommon.b.a, com.mintegral.msdk.mtgjscommon.windvane.c
                    public final void a(WebView webView, String str) {
                        super.a(webView, str);
                        MTGMediaView.c(MTGMediaView.this, true);
                    }

                    @Override // com.mintegral.msdk.mtgjscommon.b.a, com.mintegral.msdk.mtgjscommon.windvane.c
                    public final void a(WebView webView, int i, String str, String str2) {
                        super.a(webView, i, str, str2);
                        MTGMediaView.c(MTGMediaView.this, false);
                    }
                });
            }
            if (nvT2 == 3) {
                String str = this.H.getendcard_url();
                if (!TextUtils.isEmpty(str)) {
                    this.H.getMediaViewHolder();
                    if (str.contains(".zip") && str.contains("md5filename")) {
                        String strA = com.mintegral.msdk.videocommon.download.g.a().a(str);
                        if (t.b(strA)) {
                            this.Z = true;
                            MintegralNetworkBridge.webviewLoadUrl(this.t, strA);
                            return;
                        }
                        return;
                    }
                    String strA2 = com.mintegral.msdk.videocommon.download.h.a().a(str);
                    if (t.b(strA2)) {
                        h.a(TAG, "load html...");
                        this.Z = true;
                        MintegralNetworkBridge.webviewLoadDataWithBaseURL(this.t, str, strA2, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
                        return;
                    }
                    return;
                }
                return;
            }
            if (nvT2 == 4) {
                this.Z = true;
                if (this.H != null) {
                    BrowserView.MTGDownloadListener mTGDownloadListener = new BrowserView.MTGDownloadListener(this.H);
                    mTGDownloadListener.setTitle(this.H.getAppName());
                    this.t.setDownloadListener(mTGDownloadListener);
                    this.t.setFilter(new c((byte) 0));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class f extends WebViewClient {
        MTGMediaView a;

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded("com.mintegral.msdk", view, url);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGMediaView$f;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            MintegralNetworkBridge.webViewOnPageFinished(webView, str);
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGMediaView$f;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            safedk_MTGMediaView$f_onPageFinished_99605f477080756bf9f8f8b601209794(webView, str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGMediaView$f;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            return CreativeInfoManager.onWebViewResponse("com.mintegral.msdk", url, super.shouldInterceptRequest(view, url));
        }

        public f(MTGMediaView mTGMediaView) {
            this.a = mTGMediaView;
        }

        public void safedk_MTGMediaView$f_onPageFinished_99605f477080756bf9f8f8b601209794(WebView p0, String p1) {
            super.onPageFinished(p0, p1);
            try {
                if (this.a != null && MTGMediaView.k(this.a) != null && MTGMediaView.k(this.a) == a.a) {
                    h.b(MTGMediaView.TAG, "onPageFinished laod完成 图片-->gif mCurDisplayMode:" + MTGMediaView.k(this.a) + " setDiplay");
                    MTGMediaView.K(this.a);
                    MTGMediaView.a(this.a, a.d);
                    this.a.changeNoticeURL();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class e implements com.mintegral.msdk.videocommon.listener.a {
        MTGMediaView a;

        public e(MTGMediaView mTGMediaView) {
            this.a = mTGMediaView;
        }

        @Override // com.mintegral.msdk.videocommon.listener.a
        public final void a(String str) {
            MTGMediaView.r(this.a).post(new Runnable() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.e.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (e.this.a != null && MTGMediaView.k(e.this.a) != null && MTGMediaView.k(e.this.a) == a.a) {
                            h.b(MTGMediaView.TAG, "onDownLoadDone 满足readyrate 图片-->视频 mCurDisplayMode:" + MTGMediaView.k(e.this.a) + " setDiplay");
                            MTGMediaView.L(e.this.a);
                            MTGMediaView.a(e.this.a, a.b);
                            e.this.a.changeNoticeURL();
                        }
                    } catch (Throwable th) {
                        h.c(MTGMediaView.TAG, th.getMessage(), th);
                    }
                }
            });
        }

        @Override // com.mintegral.msdk.videocommon.listener.a
        public final void a(String str, String str2) {
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class b implements com.mintegral.msdk.nativex.listener.a {
        MTGMediaView a;

        public b(MTGMediaView mTGMediaView) {
            this.a = mTGMediaView;
        }

        @Override // com.mintegral.msdk.nativex.listener.a
        public final void a() {
            if (this.a != null) {
                MTGMediaView.M(this.a);
            }
        }

        @Override // com.mintegral.msdk.nativex.listener.a
        public final void b() {
            if (this.a != null) {
                MTGMediaView.N(this.a);
            }
        }

        @Override // com.mintegral.msdk.nativex.listener.a
        public final void c() {
            if (this.a != null) {
                MTGMediaView.O(this.a);
            }
        }

        @Override // com.mintegral.msdk.nativex.listener.a
        public final void d() {
            if (this.a != null) {
                MTGMediaView.P(this.a);
            }
        }
    }

    public int safedk_MTGMediaView_handleViewStyleResult$21377bb9_7f05937846d6af6aa329f00b86e00939() {
        switch (this.H.getNvT2()) {
            case 1:
                j();
                return 0;
            case 2:
                return BaseView.a.b;
            case 3:
                return BaseView.a.b;
            case 4:
                return BaseView.a.b;
            case 5:
            default:
                return 0;
            case 6:
                return BaseView.a.a;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class c implements com.mintegral.msdk.mtgjscommon.base.a {
        private c() {
        }

        /* synthetic */ c(byte b) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0019, code lost:
        
            r0 = false;
         */
        @Override // com.mintegral.msdk.mtgjscommon.base.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean a(java.lang.String r4) {
            /*
                r3 = this;
                r0 = 1
                r1 = 0
                boolean r2 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L2e
                if (r2 != 0) goto L32
                boolean r2 = com.mintegral.msdk.base.utils.k.a.a(r4)     // Catch: java.lang.Exception -> L2e
                if (r2 == 0) goto L1a
                com.mintegral.msdk.base.controller.a r2 = com.mintegral.msdk.base.controller.a.d()     // Catch: java.lang.Exception -> L2e
                android.content.Context r2 = r2.i()     // Catch: java.lang.Exception -> L2e
                com.mintegral.msdk.base.utils.k.a(r2, r4)     // Catch: java.lang.Exception -> L2e
            L19:
                return r0
            L1a:
                boolean r2 = android.webkit.URLUtil.isNetworkUrl(r4)     // Catch: java.lang.Exception -> L2e
                if (r2 == 0) goto L22
                r0 = r1
                goto L19
            L22:
                com.mintegral.msdk.base.controller.a r2 = com.mintegral.msdk.base.controller.a.d()     // Catch: java.lang.Exception -> L2e
                android.content.Context r2 = r2.i()     // Catch: java.lang.Exception -> L2e
                com.mintegral.msdk.base.utils.k.b(r2, r4)     // Catch: java.lang.Exception -> L2e
                goto L19
            L2e:
                r0 = move-exception
                r0.printStackTrace()
            L32:
                r0 = r1
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mintegral.msdk.nativex.view.MTGMediaView.c.a(java.lang.String):boolean");
        }
    }

    private void safedk_MTGMediaView_a_30692f1b6fd13c793787fd671c294f73() {
        try {
            this.G = new Handler() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.1
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    if (message != null) {
                        try {
                            switch (message.what) {
                                case 1:
                                    MTGMediaView.a(MTGMediaView.this);
                                    break;
                                case 3:
                                    Object obj = message.obj;
                                    if (obj != null && (obj instanceof View)) {
                                        if (MTGMediaView.a(MTGMediaView.this, (View) obj)) {
                                            MTGMediaView.b(MTGMediaView.this);
                                        }
                                    }
                                    break;
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            };
            h.d(TAG, "initView");
            int iA = q.a(getContext(), "mintegral_nativex_mtgmediaview", TtmlNode.TAG_LAYOUT);
            if (iA == -1) {
                h.d(TAG, "can not find mediaview resource");
            } else {
                View viewInflate = LayoutInflater.from(getContext()).inflate(iA, (ViewGroup) null);
                this.q = (RelativeLayout) viewInflate.findViewById(q.a(getContext(), "mintegral_rl_mediaview_root", "id"));
                this.p = (RelativeLayout) viewInflate.findViewById(q.a(getContext(), "mintegral_ll_playerview_container", "id"));
                this.v = (MyImageView) viewInflate.findViewById(q.a(getContext(), "mintegral_my_big_img", "id"));
                this.u = (RelativeLayout) viewInflate.findViewById(q.a(getContext(), "mintegral_fb_mediaview_layout", "id"));
                this.w = (ProgressBar) viewInflate.findViewById(q.a(getContext(), "mintegral_native_pb", "id"));
                this.r = (RelativeLayout) viewInflate.findViewById(q.a(getContext(), "mintegral_nativex_webview_layout", "id"));
                this.s = (WindVaneWebViewForNV) viewInflate.findViewById(q.a(getContext(), "mintegral_nativex_webview_layout_webview", "id"));
                this.q.setClickable(true);
                if (viewInflate != null) {
                    addView(viewInflate, -1, -1);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void safedk_MTGMediaView_c_9bfcd65610e1debc7251e674e7724ad7() {
        try {
            if (this.H == null || t.a(this.H.getVideoResolution())) {
                h.b(TAG, "campaign is null initVideoWH return");
            } else {
                String videoResolution = this.H.getVideoResolution();
                h.d(TAG, "videoResolution:" + videoResolution);
                String[] strArrSplit = videoResolution.split("x");
                if (strArrSplit != null && strArrSplit.length == 2) {
                    String str = strArrSplit[0];
                    String str2 = strArrSplit[1];
                    double dC = l.c(str);
                    double dC2 = l.c(str2);
                    if (dC > 0.0d && dC2 > 0.0d) {
                        this.L = dC;
                        this.M = dC2;
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        h();
    }

    private void safedk_MTGMediaView_d_e0d6078ec3622dd177bf29b6591ac9da() {
        try {
            this.p.setVisibility(8);
            this.v.setVisibility(8);
            this.u.setVisibility(8);
            this.r.setVisibility(0);
            this.s.setVisibility(0);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void safedk_MTGMediaView_j_90453a511ee44081249fda1976458401() {
        try {
            try {
                if (this.U != null) {
                    this.U.onVideoAdClicked(this.H);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (this.H == null || t.a(k())) {
                return;
            }
            if (!this.H.isReportClick()) {
                this.H.setReportClick(true);
                if (this.H != null && this.H.getNativeVideoTracking() != null && this.H.getNativeVideoTracking().h() != null) {
                    com.mintegral.msdk.click.a.a(getContext(), this.H, this.H.getCampaignUnitId(), this.H.getNativeVideoTracking().h(), false);
                }
            }
            com.mintegral.msdk.click.a aVar = new com.mintegral.msdk.click.a(getContext(), k());
            aVar.a(new NativeListener.NativeTrackingListener() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.12
                @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                public final void onStartRedirection(Campaign campaign, String str) {
                    try {
                        MTGMediaView.m(MTGMediaView.this);
                        MTGMediaView.n(MTGMediaView.this);
                        MTGMediaView.a(MTGMediaView.this, campaign, str);
                        h.d(MTGMediaView.TAG, "=====showloading");
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }

                @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                public final void onShowLoading(Campaign campaign) {
                }

                @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                public final void onRedirectionFailed(Campaign campaign, String str) {
                    try {
                        MTGMediaView.o(MTGMediaView.this);
                        MTGMediaView.p(MTGMediaView.this);
                        MTGMediaView.b(MTGMediaView.this, campaign, str);
                        h.d(MTGMediaView.TAG, "=====hideloading");
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }

                @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                public final boolean onInterceptDefaultLoadingDialog() {
                    return true;
                }

                @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                public final void onFinishRedirection(Campaign campaign, String str) {
                    try {
                        MTGMediaView.o(MTGMediaView.this);
                        MTGMediaView.p(MTGMediaView.this);
                        MTGMediaView.c(MTGMediaView.this, campaign, str);
                        h.d(MTGMediaView.TAG, "=====hideloading");
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }

                @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                public final void onDownloadStart(Campaign campaign) {
                }

                @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                public final void onDownloadProgress(int i) {
                }

                @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                public final void onDownloadFinish(Campaign campaign) {
                }

                @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                public final void onDismissLoading(Campaign campaign) {
                }
            });
            aVar.b(this.H);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public void safedk_MTGMediaView_onPlayProgress_f0e57d82c84d66bd38044177d4fb0da6(int p0, int p1) {
        CampaignEx.a mediaViewHolder;
        try {
            if (this.H != null && (mediaViewHolder = this.H.getMediaViewHolder()) != null && !mediaViewHolder.h && mediaViewHolder.l != null && mediaViewHolder.l.size() > 0) {
                Map<Integer, String> map = mediaViewHolder.l;
                h.b(TAG, "reportAdvImp pre advImpMap.size:" + map.size());
                Iterator<Map.Entry<Integer, String>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<Integer, String> next = it.next();
                    Integer key = next.getKey();
                    String value = next.getValue();
                    if (p0 >= key.intValue() && !TextUtils.isEmpty(value)) {
                        com.mintegral.msdk.click.a.a(getContext(), this.H, this.H.getCampaignUnitId(), value, false, false);
                        it.remove();
                        h.b(TAG, "reportAdvImp remove value:" + value);
                    }
                }
                h.b(TAG, "reportAdvImp advImpMap after size:" + map.size());
                if (map.size() <= 0) {
                    mediaViewHolder.h = true;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        a(p0, p1);
    }

    static void safedk_MTGMediaView_a_57f1210378b01c59e61e378627b01c21(MTGMediaView p0) {
        try {
            if (p0.getVisibility() == 0) {
                boolean zA = p0.a((View) p0);
                if (zA) {
                    int iA = 0;
                    com.mintegral.msdk.b.d dVarO = p0.o();
                    if (dVarO != null) {
                        iA = dVarO.a();
                    }
                    Message messageObtainMessage = p0.G.obtainMessage();
                    messageObtainMessage.what = 3;
                    messageObtainMessage.obj = p0;
                    p0.G.sendMessageDelayed(messageObtainMessage, iA * 1000);
                }
                if (p0.T == a.b) {
                    if (zA) {
                        if (p0.o == null) {
                            h.b(TAG, "onpreDraw addPlayerView");
                            p0.l();
                            return;
                        }
                        if (p0.H != p0.o.getCampaign()) {
                            p0.o.release();
                            p0.l();
                            if (p0.getParent() != null) {
                                ((View) p0.getParent()).invalidate();
                            }
                            p0.requestLayout();
                            h.b(TAG, "playerview realese and addplayerview");
                            return;
                        }
                        try {
                            if (p0.o != null && p0.o.hasPrepare() && !p0.o.isPlaying() && !p0.o.isComplete() && p0.o.hasPrepare()) {
                                p0.o.startOrPlayVideo();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th.printStackTrace();
                            return;
                        }
                    }
                    try {
                        if (p0.o != null && p0.o.hasPrepare() && p0.o.isPlaying()) {
                            h.b(TAG, "isPlaying pasue======");
                            try {
                                if (p0.o != null) {
                                    p0.o.pause();
                                    return;
                                }
                                return;
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                                return;
                            }
                            th.printStackTrace();
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                        return;
                    }
                    th.printStackTrace();
                }
            }
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
    }

    static void safedk_MTGMediaView_b_8f2efa975a39b2dc800b119dd555ff7c(MTGMediaView p0) {
        if (p0.H == null || p0.H.getMediaViewHolder() == null) {
            return;
        }
        CampaignEx.a mediaViewHolder = p0.H.getMediaViewHolder();
        if (mediaViewHolder.a || p0.T != a.b || !t.b(p0.H.getImpressionURL())) {
            return;
        }
        mediaViewHolder.a = true;
        String impressionURL = p0.H.getImpressionURL();
        if (!impressionURL.contains("is_video=1")) {
            StringBuilder sb = new StringBuilder(impressionURL);
            if (impressionURL.contains("?")) {
                sb.append("&is_video=1");
            } else {
                sb.append("?is_video=1");
            }
            impressionURL = sb.toString();
        }
        h.b(TAG, "change impressionurl:" + impressionURL);
        com.mintegral.msdk.click.a.a(p0.getContext(), p0.H, p0.H.getCampaignUnitId(), impressionURL, false, true);
    }

    static void safedk_MTGMediaView_d_b0d267b12ad02e09cb5837178921e365(MTGMediaView p0) {
        CampaignEx.a mediaViewHolder;
        if (p0.H == null || (mediaViewHolder = p0.H.getMediaViewHolder()) == null || mediaViewHolder.g || p0.H.getNativeVideoTracking() == null || p0.H.getNativeVideoTracking().o() == null) {
            return;
        }
        mediaViewHolder.g = true;
        com.mintegral.msdk.click.a.a(p0.getContext(), p0.H, p0.H.getCampaignUnitId(), p0.H.getNativeVideoTracking().o(), false);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0111 A[Catch: Exception -> 0x003b, TryCatch #1 {Exception -> 0x003b, blocks: (B:3:0x0002, B:5:0x0008, B:9:0x0019, B:11:0x001f, B:13:0x0033, B:19:0x0044, B:21:0x004a, B:22:0x0052, B:24:0x006f, B:28:0x0083, B:30:0x00af, B:32:0x00b7, B:35:0x00bf, B:37:0x00e0, B:38:0x00e3, B:40:0x010a, B:43:0x0114, B:44:0x0120, B:45:0x0123, B:47:0x0159, B:48:0x016e, B:50:0x0174, B:51:0x0177, B:53:0x0199, B:54:0x019c, B:56:0x01db, B:58:0x01df, B:59:0x01e4, B:61:0x01f7, B:63:0x01ff, B:65:0x0209, B:67:0x0215, B:69:0x021d, B:71:0x0229, B:72:0x0235, B:80:0x024d, B:75:0x0241, B:78:0x0247, B:42:0x0111, B:34:0x00bb, B:7:0x0010, B:55:0x01a8, B:25:0x007a, B:27:0x007e), top: B:84:0x0002, inners: #0, #2, #3 }] */
    static void safedk_MTGMediaView_h_007fd45d9ed7b949a814b33a06296f9a(MTGMediaView p0) {
        int i = 0;
        try {
            if (p0.getRootView() == null || !(p0.getRootView() instanceof ViewGroup)) {
                h.b(TAG, "rootView is null");
                return;
            }
            int iHandleViewStyleResult$21377bb9 = p0.handleViewStyleResult$21377bb9();
            if (iHandleViewStyleResult$21377bb9 != 0) {
                p0.y = (BaseView) com.mintegral.msdk.nativex.view.mtgfullview.a.a(p0.getContext()).a(iHandleViewStyleResult$21377bb9);
                if (p0.y == null) {
                    h.b(TAG, "mFullScreenViewUI is null");
                    return;
                }
                if (!p0.s()) {
                    h.d(TAG, "fullViewFailed return");
                    return;
                }
                com.mintegral.msdk.nativex.view.mtgfullview.b.a(p0.getContext()).a(p0.y.style$161ffeb8, p0.H, p0.y);
                p0.h = true;
                p0.n = false;
                if (p0.o != null) {
                    p0.o.setEnterFullScreen();
                    p0.o.setIsActivePause(false);
                }
                try {
                    if (p0.U != null) {
                        p0.U.onEnterFullscreen();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                FrameLayout frameLayout = (FrameLayout) p0.getRootView().findViewById(R.id.content);
                RelativeLayout relativeLayout = new RelativeLayout(p0.getContext());
                p0.x = relativeLayout;
                p0.x.setClickable(true);
                ViewGroup viewGroup = (ViewGroup) p0.o.getParent();
                int childCount = viewGroup.getChildCount();
                while (i < childCount && viewGroup.getChildAt(i) != p0.o) {
                    i++;
                }
                p0.F = i;
                FrameLayout frameLayout2 = new FrameLayout(p0.getContext());
                frameLayout2.setId(100);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(p0.getWidth(), p0.getHeight());
                if (frameLayout2 != null) {
                    viewGroup.addView(frameLayout2, i, layoutParams);
                }
                viewGroup.removeView(p0.o);
                ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                relativeLayout.setId(101);
                new RelativeLayout.LayoutParams(-1, -1);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
                RelativeLayout relativeLayout2 = p0.E;
                MediaViewPlayerView mediaViewPlayerView = p0.o;
                if (mediaViewPlayerView != null) {
                    relativeLayout2.addView(mediaViewPlayerView, layoutParams3);
                    if (relativeLayout != null) {
                        frameLayout.addView(relativeLayout, layoutParams2);
                    }
                } else {
                    frameLayout.addView(relativeLayout, layoutParams2);
                }
                int i2 = -16777216;
                switch (AnonymousClass8.a[p0.y.style$161ffeb8 - 1]) {
                    case 2:
                        i2 = -1;
                        break;
                }
                relativeLayout.setBackgroundColor(i2);
                p0.y.setId(103);
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -1);
                int[] iArr = new int[2];
                frameLayout.getLocationInWindow(iArr);
                p0.V = iArr[1];
                h.b(TAG, "mFullViewStartY:" + p0.V);
                if (p0.V == 0) {
                    h.b(TAG, "addfullview 增加状态栏高度 沉浸式时contentview的高度和屏幕高度一样");
                    layoutParams4.setMargins(0, l.e(p0.getContext()), 0, 0);
                }
                BaseView baseView = p0.y;
                if (baseView != null) {
                    relativeLayout.addView(baseView, layoutParams4);
                }
                try {
                    p0.t();
                    p0.a(p0.z, p0.u(), p0.v());
                    com.mintegral.msdk.nativex.view.mtgfullview.b.a(p0.getContext());
                    com.mintegral.msdk.nativex.view.mtgfullview.b.a(p0.y, p0.i);
                    if (p0.i) {
                        p0.x();
                    } else {
                        p0.w();
                    }
                    p0.G.postDelayed(new Runnable() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.5
                        @Override // java.lang.Runnable
                        public final void run() {
                            MTGMediaView.B(MTGMediaView.this);
                            if (MTGMediaView.c(MTGMediaView.this)) {
                                MTGMediaView.C(MTGMediaView.this);
                            }
                        }
                    }, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                try {
                    p0.x.setFocusableInTouchMode(true);
                    p0.x.requestFocus();
                    p0.x.setOnKeyListener(new View.OnKeyListener() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.16
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                            try {
                                if (keyEvent.getKeyCode() == 4) {
                                    MTGMediaView.A(MTGMediaView.this);
                                    return true;
                                }
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                            return false;
                        }
                    });
                    p0.x.setOnClickListener(new View.OnClickListener() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            MTGMediaView.i(MTGMediaView.this);
                        }
                    });
                    p0.A.setOnClickListener(new View.OnClickListener() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            MTGMediaView.A(MTGMediaView.this);
                        }
                    });
                    p0.C.setOnClickListener(new com.mintegral.msdk.widget.a() { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.4
                        @Override // com.mintegral.msdk.widget.a
                        protected final void a() {
                            try {
                                h.b(MTGMediaView.TAG, "点击安装 click");
                                MTGMediaView.j(MTGMediaView.this);
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                    });
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                if (p0.o != null) {
                    p0.o.openSound();
                }
                p0.o.setMediaViewPlayListener(new MediaViewPlayerView.a(p0.o) { // from class: com.mintegral.msdk.nativex.view.MTGMediaView.14
                    @Override // com.mintegral.msdk.nativex.view.MediaViewPlayerView.a
                    public final void a() {
                        int nvT2 = MTGMediaView.s(MTGMediaView.this).getNvT2();
                        if (MTGMediaView.c(MTGMediaView.this) && (nvT2 == 3 || nvT2 == 4)) {
                            WindVaneWebViewForNV windVaneWebViewForNVT = MTGMediaView.t(MTGMediaView.this);
                            if (windVaneWebViewForNVT != null) {
                                View viewU = MTGMediaView.u(MTGMediaView.this);
                                if (viewU == null) {
                                    super.a();
                                    return;
                                }
                                if (nvT2 == 3 && MTGMediaView.v(MTGMediaView.this)) {
                                    com.mintegral.msdk.nativex.view.mtgfullview.b.a(MTGMediaView.this.getContext());
                                    com.mintegral.msdk.nativex.view.mtgfullview.b.a(viewU, MTGMediaView.w(MTGMediaView.this));
                                    Context context = MTGMediaView.this.getContext();
                                    CampaignEx campaignExS = MTGMediaView.s(MTGMediaView.this);
                                    String campaignUnitId = MTGMediaView.s(MTGMediaView.this).getCampaignUnitId();
                                    if (campaignExS != null) {
                                        try {
                                            if (campaignExS.getNativeVideoTracking() != null && campaignExS.getNativeVideoTracking().m() != null) {
                                                for (String str : campaignExS.getNativeVideoTracking().m()) {
                                                    if (!TextUtils.isEmpty(str)) {
                                                        com.mintegral.msdk.click.a.a(context, campaignExS, campaignUnitId, str, false, true);
                                                    }
                                                }
                                            }
                                        } catch (Exception e4) {
                                            e4.printStackTrace();
                                        }
                                    }
                                } else if (nvT2 == 4) {
                                    com.mintegral.msdk.nativex.view.mtgfullview.b.a(MTGMediaView.this.getContext());
                                    com.mintegral.msdk.nativex.view.mtgfullview.b.a(viewU, MTGMediaView.w(MTGMediaView.this));
                                    String clickURL = MTGMediaView.s(MTGMediaView.this).getClickURL();
                                    if (!TextUtils.isEmpty(clickURL)) {
                                        com.mintegral.msdk.click.a.a(MTGMediaView.this.getContext(), MTGMediaView.s(MTGMediaView.this), MTGMediaView.x(MTGMediaView.this), MTGMediaView.this.getAddNVT2ToNoticeURL(), true, false);
                                        MintegralNetworkBridge.webviewLoadUrl(MTGMediaView.y(MTGMediaView.this), clickURL);
                                    }
                                } else {
                                    super.a();
                                    return;
                                }
                                windVaneWebViewForNVT.webViewShow();
                                windVaneWebViewForNVT.orientation(MTGMediaView.z(MTGMediaView.this));
                                return;
                            }
                            super.a();
                            return;
                        }
                        super.a();
                    }
                });
                p0.A();
                if (p0.H != null && p0.H.getMediaViewHolder() != null && !p0.H.getMediaViewHolder().k && !TextUtils.isEmpty(p0.H.getCampaignUnitId()) && p0.H.getNativeVideoTracking() != null && p0.H.getNativeVideoTracking().d() != null) {
                    p0.H.getMediaViewHolder().k = true;
                    p0.y();
                }
                h.b(TAG, "mediaview add to full screen");
            }
        } catch (Exception e4) {
            if (MIntegralConstans.DEBUG) {
                e4.printStackTrace();
            }
        }
    }

    static void safedk_MTGMediaView_i_a51d6d6c89b6c3e2d6c068f0a67368c5(MTGMediaView p0) {
        try {
            if (p0.o == null) {
                h.b(TAG, "playerview is null return");
            } else {
                p0.o.onClickPlayerView();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    static void safedk_MTGMediaView_m_c9227a14c0c91814eed69cc547d582d7(MTGMediaView p0) {
        try {
            if (p0.w != null) {
                p0.w.setVisibility(0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    static void safedk_MTGMediaView_n_9c6e29516592dd161872dd52cd20cf53(MTGMediaView p0) {
        try {
            if (p0.D != null) {
                p0.D.setVisibility(0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    static void safedk_MTGMediaView_a_919a1943d376b731fd6d744067018d7a(MTGMediaView p0, Campaign p1, String p2) {
        try {
            if (p0.U != null) {
                p0.U.onStartRedirection(p1, p2);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    static void safedk_MTGMediaView_o_588b8d0c73bee1179ad89cc3a4493660(MTGMediaView p0) {
        try {
            if (p0.w != null) {
                p0.w.setVisibility(8);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    static void safedk_MTGMediaView_p_1e956a5b97fe1cf374dddff09f2e3abc(MTGMediaView p0) {
        try {
            if (p0.D != null) {
                p0.D.setVisibility(8);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    static void safedk_MTGMediaView_b_1519968ffc3dd6abce4d970512669cc1(MTGMediaView p0, Campaign p1, String p2) {
        try {
            if (p0.U != null) {
                p0.U.onRedirectionFailed(p1, p2);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    static void safedk_MTGMediaView_c_910512c360f858d4db93b4c503ca33f3(MTGMediaView p0, Campaign p1, String p2) {
        try {
            if (p0.U != null) {
                p0.U.onFinishRedirection(p1, p2);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    static void safedk_MTGMediaView_M_5c357511b22525bda847296cb8938d40(MTGMediaView p0) {
        CampaignEx.a mediaViewHolder;
        if (p0.H == null || (mediaViewHolder = p0.H.getMediaViewHolder()) == null || mediaViewHolder.b || p0.H.getNativeVideoTracking() == null || p0.H.getNativeVideoTracking().f() == null) {
            return;
        }
        mediaViewHolder.b = true;
        com.mintegral.msdk.click.a.a(p0.getContext(), p0.H, p0.H.getCampaignUnitId(), p0.H.getNativeVideoTracking().f(), false);
    }

    static void safedk_MTGMediaView_N_875cbd083efd0c138680e270e8f53196(MTGMediaView p0) {
        CampaignEx.a mediaViewHolder;
        if (p0.H == null || (mediaViewHolder = p0.H.getMediaViewHolder()) == null || mediaViewHolder.c || p0.H.getNativeVideoTracking() == null || p0.H.getNativeVideoTracking().g() == null) {
            return;
        }
        mediaViewHolder.c = true;
        com.mintegral.msdk.click.a.a(p0.getContext(), p0.H, p0.H.getCampaignUnitId(), p0.H.getNativeVideoTracking().g(), false);
    }

    static void safedk_MTGMediaView_O_74b8f09458b7ac9f409a7fdb757e28df(MTGMediaView p0) {
        CampaignEx.a mediaViewHolder;
        if (p0.H == null || (mediaViewHolder = p0.H.getMediaViewHolder()) == null || mediaViewHolder.e || p0.H.getNativeVideoTracking() == null || p0.H.getNativeVideoTracking().i() == null) {
            return;
        }
        mediaViewHolder.e = true;
        com.mintegral.msdk.click.a.a(p0.getContext(), p0.H, p0.H.getCampaignUnitId(), p0.H.getNativeVideoTracking().i(), false);
    }

    static void safedk_MTGMediaView_P_85c71ba43641d3437f8b72becc5df10d(MTGMediaView p0) {
        CampaignEx.a mediaViewHolder;
        if (p0.H == null || (mediaViewHolder = p0.H.getMediaViewHolder()) == null || mediaViewHolder.f || p0.H.getNativeVideoTracking() == null || p0.H.getNativeVideoTracking().j() == null) {
            return;
        }
        mediaViewHolder.f = true;
        com.mintegral.msdk.click.a.a(p0.getContext(), p0.H, p0.H.getCampaignUnitId(), p0.H.getNativeVideoTracking().j(), false);
    }
}
