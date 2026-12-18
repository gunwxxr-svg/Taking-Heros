package com.tapjoy.mraid.view;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.v4.view.PointerIconCompat;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.URLUtil;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import com.facebook.ads.AudienceNetworkActivity;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.internal.partials.TapJoyCameraBridge;
import com.safedk.android.internal.partials.TapJoyFilesBridge;
import com.safedk.android.internal.partials.TapJoyNetworkBridge;
import com.safedk.android.internal.partials.TapJoyThreadBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyCache;
import com.tapjoy.TapjoyCachedAssetData;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.TapjoyHttpURLResponse;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyURLConnection;
import com.tapjoy.TapjoyUtil;
import com.tapjoy.mraid.controller.Abstract;
import com.tapjoy.mraid.controller.Utility;
import com.tapjoy.mraid.listener.MraidViewListener;
import com.tapjoy.mraid.listener.Player;
import com.tapjoy.mraid.util.MraidPlayer;
import com.tapjoy.mraid.util.Utils;
import java.io.FileNotFoundException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class MraidView extends BasicWebView implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final String ACTION_KEY = "action";
    public static final String DIMENSIONS = "expand_dimensions";
    public static final String EXPAND_URL = "expand_url";
    public static final int MRAID_ID = 102;
    public static final String PLAYER_PROPERTIES = "player_properties";
    private static int[] c;
    private static final String[] d = null;
    private static MraidPlayer s;
    private VideoView A;
    private WebChromeClient.CustomViewCallback B;
    private ProgressBar C;
    private Handler D;
    private boolean E;
    WebViewClient a;
    WebChromeClient b;
    private customCloseState e;
    private boolean f;
    private boolean g;
    private Utility h;
    private float i;
    private int j;
    private boolean k;
    private int l;
    private int m;
    private int n;
    private int o;
    private PLACEMENT_TYPE p;
    private VIEW_STATE q;
    private MraidViewListener r;
    private int t;
    private int u;
    private Thread v;
    private boolean w;
    private int x;
    private Context y;
    private RelativeLayout z;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;-><clinit>()V");
            safedk_MraidView_clinit_8478c70f32ece9b52b3011cd4f931f8d();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MraidView(Context context) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MraidView(Context context, AttributeSet set) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, set, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MraidView(Context context, MraidViewListener listener) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;-><init>(Landroid/content/Context;Lcom/tapjoy/mraid/listener/MraidViewListener;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, listener, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;-><init>(Landroid/content/Context;Lcom/tapjoy/mraid/listener/MraidViewListener;)V");
    }

    static /* synthetic */ float a(MraidView mraidView) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;)F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;)F");
        float fSafedk_MraidView_a_ff10660f8a8dfbad74757c2f8bad554f = safedk_MraidView_a_ff10660f8a8dfbad74757c2f8bad554f(mraidView);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;)F");
        return fSafedk_MraidView_a_ff10660f8a8dfbad74757c2f8bad554f;
    }

    static /* synthetic */ int a(MraidView mraidView, int i) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;I)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;I)I");
        int iSafedk_MraidView_a_7637e05ed825a5bc4371f8df6d9494bf = safedk_MraidView_a_7637e05ed825a5bc4371f8df6d9494bf(mraidView, i);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;I)I");
        return iSafedk_MraidView_a_7637e05ed825a5bc4371f8df6d9494bf;
    }

    static /* synthetic */ WebChromeClient.CustomViewCallback a(MraidView mraidView, WebChromeClient.CustomViewCallback customViewCallback) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Landroid/webkit/WebChromeClient$CustomViewCallback;)Landroid/webkit/WebChromeClient$CustomViewCallback;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (WebChromeClient.CustomViewCallback) DexBridge.generateEmptyObject("Landroid/webkit/WebChromeClient$CustomViewCallback;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Landroid/webkit/WebChromeClient$CustomViewCallback;)Landroid/webkit/WebChromeClient$CustomViewCallback;");
        WebChromeClient.CustomViewCallback customViewCallbackSafedk_MraidView_a_80630338918f7ed553375207b1f2b837 = safedk_MraidView_a_80630338918f7ed553375207b1f2b837(mraidView, customViewCallback);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Landroid/webkit/WebChromeClient$CustomViewCallback;)Landroid/webkit/WebChromeClient$CustomViewCallback;");
        return customViewCallbackSafedk_MraidView_a_80630338918f7ed553375207b1f2b837;
    }

    static /* synthetic */ WebResourceResponse a(TapjoyCachedAssetData tapjoyCachedAssetData) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/TapjoyCachedAssetData;)Landroid/webkit/WebResourceResponse;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (WebResourceResponse) DexBridge.generateEmptyObject("Landroid/webkit/WebResourceResponse;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/TapjoyCachedAssetData;)Landroid/webkit/WebResourceResponse;");
        WebResourceResponse webResourceResponseSafedk_MraidView_a_e6c917cf727a2f3c0c904e88157131a3 = safedk_MraidView_a_e6c917cf727a2f3c0c904e88157131a3(tapjoyCachedAssetData);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/TapjoyCachedAssetData;)Landroid/webkit/WebResourceResponse;");
        return webResourceResponseSafedk_MraidView_a_e6c917cf727a2f3c0c904e88157131a3;
    }

    static /* synthetic */ ProgressBar a(MraidView mraidView, ProgressBar progressBar) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Landroid/widget/ProgressBar;)Landroid/widget/ProgressBar;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return new ProgressBar(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Landroid/widget/ProgressBar;)Landroid/widget/ProgressBar;");
        ProgressBar progressBarSafedk_MraidView_a_65892b28a7f1c66507df792973b5bdc5 = safedk_MraidView_a_65892b28a7f1c66507df792973b5bdc5(mraidView, progressBar);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Landroid/widget/ProgressBar;)Landroid/widget/ProgressBar;");
        return progressBarSafedk_MraidView_a_65892b28a7f1c66507df792973b5bdc5;
    }

    static /* synthetic */ RelativeLayout a(MraidView mraidView, RelativeLayout relativeLayout) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Landroid/widget/RelativeLayout;)Landroid/widget/RelativeLayout;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return new RelativeLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Landroid/widget/RelativeLayout;)Landroid/widget/RelativeLayout;");
        RelativeLayout relativeLayoutSafedk_MraidView_a_f3adc8f05151d961efbcb693619d98c5 = safedk_MraidView_a_f3adc8f05151d961efbcb693619d98c5(mraidView, relativeLayout);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Landroid/widget/RelativeLayout;)Landroid/widget/RelativeLayout;");
        return relativeLayoutSafedk_MraidView_a_f3adc8f05151d961efbcb693619d98c5;
    }

    static /* synthetic */ VideoView a(MraidView mraidView, VideoView videoView) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Landroid/widget/VideoView;)Landroid/widget/VideoView;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return new VideoView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Landroid/widget/VideoView;)Landroid/widget/VideoView;");
        VideoView videoViewSafedk_MraidView_a_9131cb3eba63461dc97199f65f5e8aa5 = safedk_MraidView_a_9131cb3eba63461dc97199f65f5e8aa5(mraidView, videoView);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Landroid/widget/VideoView;)Landroid/widget/VideoView;");
        return videoViewSafedk_MraidView_a_9131cb3eba63461dc97199f65f5e8aa5;
    }

    static /* synthetic */ VIEW_STATE a(MraidView mraidView, VIEW_STATE view_state) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;)Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (VIEW_STATE) DexBridge.generateEmptyObject("Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;)Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;");
        VIEW_STATE view_stateSafedk_MraidView_a_b69bfcaf468803874a1f69a8316b014f = safedk_MraidView_a_b69bfcaf468803874a1f69a8316b014f(mraidView, view_state);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;)Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;");
        return view_stateSafedk_MraidView_a_b69bfcaf468803874a1f69a8316b014f;
    }

    static /* synthetic */ void a(MraidView mraidView, String str) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Ljava/lang/String;)V");
            safedk_MraidView_a_95721e54760a7a04c350c4874abbe5e1(mraidView, str);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->a(Lcom/tapjoy/mraid/view/MraidView;Ljava/lang/String;)V");
        }
    }

    private static boolean a(String str) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->a(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->a(Ljava/lang/String;)Z");
        boolean zSafedk_MraidView_a_94d98dbb894fc0d46e3703d5e13323c7 = safedk_MraidView_a_94d98dbb894fc0d46e3703d5e13323c7(str);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->a(Ljava/lang/String;)Z");
        return zSafedk_MraidView_a_94d98dbb894fc0d46e3703d5e13323c7;
    }

    static /* synthetic */ int b(MraidView mraidView, int i) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->b(Lcom/tapjoy/mraid/view/MraidView;I)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->b(Lcom/tapjoy/mraid/view/MraidView;I)I");
        int iSafedk_MraidView_b_eba1aca563e438540c6dbd762e44da66 = safedk_MraidView_b_eba1aca563e438540c6dbd762e44da66(mraidView, i);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->b(Lcom/tapjoy/mraid/view/MraidView;I)I");
        return iSafedk_MraidView_b_eba1aca563e438540c6dbd762e44da66;
    }

    private static WebResourceResponse b(TapjoyCachedAssetData tapjoyCachedAssetData) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->b(Lcom/tapjoy/TapjoyCachedAssetData;)Landroid/webkit/WebResourceResponse;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (WebResourceResponse) DexBridge.generateEmptyObject("Landroid/webkit/WebResourceResponse;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->b(Lcom/tapjoy/TapjoyCachedAssetData;)Landroid/webkit/WebResourceResponse;");
        WebResourceResponse webResourceResponseSafedk_MraidView_b_91b3fdf0b7b7921aee6d53da0fdee7b0 = safedk_MraidView_b_91b3fdf0b7b7921aee6d53da0fdee7b0(tapjoyCachedAssetData);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->b(Lcom/tapjoy/TapjoyCachedAssetData;)Landroid/webkit/WebResourceResponse;");
        return webResourceResponseSafedk_MraidView_b_91b3fdf0b7b7921aee6d53da0fdee7b0;
    }

    static /* synthetic */ PLACEMENT_TYPE b(MraidView mraidView) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->b(Lcom/tapjoy/mraid/view/MraidView;)Lcom/tapjoy/mraid/view/MraidView$PLACEMENT_TYPE;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (PLACEMENT_TYPE) DexBridge.generateEmptyObject("Lcom/tapjoy/mraid/view/MraidView$PLACEMENT_TYPE;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->b(Lcom/tapjoy/mraid/view/MraidView;)Lcom/tapjoy/mraid/view/MraidView$PLACEMENT_TYPE;");
        PLACEMENT_TYPE placement_typeSafedk_MraidView_b_c1b711926584a71d7d7ca297ead2b8fb = safedk_MraidView_b_c1b711926584a71d7d7ca297ead2b8fb(mraidView);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->b(Lcom/tapjoy/mraid/view/MraidView;)Lcom/tapjoy/mraid/view/MraidView$PLACEMENT_TYPE;");
        return placement_typeSafedk_MraidView_b_c1b711926584a71d7d7ca297ead2b8fb;
    }

    static /* synthetic */ void b(MraidView mraidView, String str) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->b(Lcom/tapjoy/mraid/view/MraidView;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->b(Lcom/tapjoy/mraid/view/MraidView;Ljava/lang/String;)V");
            safedk_MraidView_b_ae95bc8076870814da47749bd283fe2a(mraidView, str);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->b(Lcom/tapjoy/mraid/view/MraidView;Ljava/lang/String;)V");
        }
    }

    static /* synthetic */ customCloseState c(MraidView mraidView) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->c(Lcom/tapjoy/mraid/view/MraidView;)Lcom/tapjoy/mraid/view/MraidView$customCloseState;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (customCloseState) DexBridge.generateEmptyObject("Lcom/tapjoy/mraid/view/MraidView$customCloseState;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->c(Lcom/tapjoy/mraid/view/MraidView;)Lcom/tapjoy/mraid/view/MraidView$customCloseState;");
        customCloseState customclosestateSafedk_MraidView_c_a812774fb79174195684aa3b4e76eec8 = safedk_MraidView_c_a812774fb79174195684aa3b4e76eec8(mraidView);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->c(Lcom/tapjoy/mraid/view/MraidView;)Lcom/tapjoy/mraid/view/MraidView$customCloseState;");
        return customclosestateSafedk_MraidView_c_a812774fb79174195684aa3b4e76eec8;
    }

    static /* synthetic */ void c(MraidView mraidView, String str) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->c(Lcom/tapjoy/mraid/view/MraidView;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->c(Lcom/tapjoy/mraid/view/MraidView;Ljava/lang/String;)V");
            safedk_MraidView_c_2b2fcf6e4e451da7f0645b06a3c95350(mraidView, str);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->c(Lcom/tapjoy/mraid/view/MraidView;Ljava/lang/String;)V");
        }
    }

    static /* synthetic */ MraidViewListener d(MraidView mraidView) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->d(Lcom/tapjoy/mraid/view/MraidView;)Lcom/tapjoy/mraid/listener/MraidViewListener;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->d(Lcom/tapjoy/mraid/view/MraidView;)Lcom/tapjoy/mraid/listener/MraidViewListener;");
        MraidViewListener mraidViewListenerSafedk_MraidView_d_4af5cf7e4f2d80bbc1325fa18ba5ece2 = safedk_MraidView_d_4af5cf7e4f2d80bbc1325fa18ba5ece2(mraidView);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->d(Lcom/tapjoy/mraid/view/MraidView;)Lcom/tapjoy/mraid/listener/MraidViewListener;");
        return mraidViewListenerSafedk_MraidView_d_4af5cf7e4f2d80bbc1325fa18ba5ece2;
    }

    static /* synthetic */ VIEW_STATE e(MraidView mraidView) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->e(Lcom/tapjoy/mraid/view/MraidView;)Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (VIEW_STATE) DexBridge.generateEmptyObject("Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->e(Lcom/tapjoy/mraid/view/MraidView;)Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;");
        VIEW_STATE view_stateSafedk_MraidView_e_84e4ff24d708c6a2105c05da22178e3e = safedk_MraidView_e_84e4ff24d708c6a2105c05da22178e3e(mraidView);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->e(Lcom/tapjoy/mraid/view/MraidView;)Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;");
        return view_stateSafedk_MraidView_e_84e4ff24d708c6a2105c05da22178e3e;
    }

    static /* synthetic */ void f(MraidView mraidView) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->f(Lcom/tapjoy/mraid/view/MraidView;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->f(Lcom/tapjoy/mraid/view/MraidView;)V");
            safedk_MraidView_f_c315a15cbb545c9df431693e7affa8c1(mraidView);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->f(Lcom/tapjoy/mraid/view/MraidView;)V");
        }
    }

    static /* synthetic */ Utility g(MraidView mraidView) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->g(Lcom/tapjoy/mraid/view/MraidView;)Lcom/tapjoy/mraid/controller/Utility;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (Utility) DexBridge.generateEmptyObject("Lcom/tapjoy/mraid/controller/Utility;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->g(Lcom/tapjoy/mraid/view/MraidView;)Lcom/tapjoy/mraid/controller/Utility;");
        Utility utilitySafedk_MraidView_g_20d8b8b96872f8d3c8e696f9404c88b2 = safedk_MraidView_g_20d8b8b96872f8d3c8e696f9404c88b2(mraidView);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->g(Lcom/tapjoy/mraid/view/MraidView;)Lcom/tapjoy/mraid/controller/Utility;");
        return utilitySafedk_MraidView_g_20d8b8b96872f8d3c8e696f9404c88b2;
    }

    private int getContentViewHeight() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->getContentViewHeight()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->getContentViewHeight()I");
        int iSafedk_MraidView_getContentViewHeight_7df71b312e455eb0b87432505ebd3db1 = safedk_MraidView_getContentViewHeight_7df71b312e455eb0b87432505ebd3db1();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->getContentViewHeight()I");
        return iSafedk_MraidView_getContentViewHeight_7df71b312e455eb0b87432505ebd3db1;
    }

    static /* synthetic */ Context h(MraidView mraidView) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->h(Lcom/tapjoy/mraid/view/MraidView;)Landroid/content/Context;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (Context) DexBridge.generateEmptyObject("Landroid/content/Context;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->h(Lcom/tapjoy/mraid/view/MraidView;)Landroid/content/Context;");
        Context contextSafedk_MraidView_h_c0e915f41bd349b0962827b7efa2de7e = safedk_MraidView_h_c0e915f41bd349b0962827b7efa2de7e(mraidView);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->h(Lcom/tapjoy/mraid/view/MraidView;)Landroid/content/Context;");
        return contextSafedk_MraidView_h_c0e915f41bd349b0962827b7efa2de7e;
    }

    static /* synthetic */ VideoView i(MraidView mraidView) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->i(Lcom/tapjoy/mraid/view/MraidView;)Landroid/widget/VideoView;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return new VideoView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->i(Lcom/tapjoy/mraid/view/MraidView;)Landroid/widget/VideoView;");
        VideoView videoViewSafedk_MraidView_i_9b71b6a5bf79d3ffbcdcf6f8c2097284 = safedk_MraidView_i_9b71b6a5bf79d3ffbcdcf6f8c2097284(mraidView);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->i(Lcom/tapjoy/mraid/view/MraidView;)Landroid/widget/VideoView;");
        return videoViewSafedk_MraidView_i_9b71b6a5bf79d3ffbcdcf6f8c2097284;
    }

    static /* synthetic */ RelativeLayout j(MraidView mraidView) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->j(Lcom/tapjoy/mraid/view/MraidView;)Landroid/widget/RelativeLayout;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return new RelativeLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->j(Lcom/tapjoy/mraid/view/MraidView;)Landroid/widget/RelativeLayout;");
        RelativeLayout relativeLayoutSafedk_MraidView_j_da3b6691aec1e890f7c6897831d1f369 = safedk_MraidView_j_da3b6691aec1e890f7c6897831d1f369(mraidView);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->j(Lcom/tapjoy/mraid/view/MraidView;)Landroid/widget/RelativeLayout;");
        return relativeLayoutSafedk_MraidView_j_da3b6691aec1e890f7c6897831d1f369;
    }

    static /* synthetic */ ProgressBar k(MraidView mraidView) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->k(Lcom/tapjoy/mraid/view/MraidView;)Landroid/widget/ProgressBar;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return new ProgressBar(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->k(Lcom/tapjoy/mraid/view/MraidView;)Landroid/widget/ProgressBar;");
        ProgressBar progressBarSafedk_MraidView_k_a253d15e06278293c31e8843c09bcf6c = safedk_MraidView_k_a253d15e06278293c31e8843c09bcf6c(mraidView);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->k(Lcom/tapjoy/mraid/view/MraidView;)Landroid/widget/ProgressBar;");
        return progressBarSafedk_MraidView_k_a253d15e06278293c31e8843c09bcf6c;
    }

    static /* synthetic */ boolean l(MraidView mraidView) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->l(Lcom/tapjoy/mraid/view/MraidView;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->l(Lcom/tapjoy/mraid/view/MraidView;)Z");
        boolean zSafedk_MraidView_l_a26c480ceb467acd0d41cef77d275879 = safedk_MraidView_l_a26c480ceb467acd0d41cef77d275879(mraidView);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->l(Lcom/tapjoy/mraid/view/MraidView;)Z");
        return zSafedk_MraidView_l_a26c480ceb467acd0d41cef77d275879;
    }

    static /* synthetic */ void m(MraidView mraidView) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->m(Lcom/tapjoy/mraid/view/MraidView;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->m(Lcom/tapjoy/mraid/view/MraidView;)V");
            safedk_MraidView_m_cd9d231680f690efa739fc8e8b9861e3(mraidView);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->m(Lcom/tapjoy/mraid/view/MraidView;)V");
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.b.m);
        TapJoyCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtras_42642d73f7d46c78fd467aa967dca426(Intent p0, Bundle p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtras(p1);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    private void safedk_webview_MraidView_webviewLoadDataWithBaseURL_558df8468e7a3606a3ca6ea19e01a100(String p1, String p2, String p3, String p4, String p5) {
        Logger.d("TapJoyNetwork|SafeDK: Partial-Network> Lcom/tapjoy/mraid/view/MraidView;->safedk_webview_MraidView_webviewLoadDataWithBaseURL_558df8468e7a3606a3ca6ea19e01a100(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled(com.safedk.android.utils.b.m)) {
            CreativeInfoManager.a(p2, toString(), com.safedk.android.utils.b.m);
            super.loadDataWithBaseURL(p1, p2, p3, p4, p5);
        }
    }

    private void safedk_webview_MraidView_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(String p1) {
        Logger.d("TapJoyNetwork|SafeDK: Partial-Network> Lcom/tapjoy/mraid/view/MraidView;->safedk_webview_MraidView_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(Ljava/lang/String;)V");
        if (NetworkBridge.isNetworkEnabled(com.safedk.android.utils.b.m)) {
            NetworkBridge.logWebviewLoadURLRequest(this, p1);
            super.loadUrl(p1);
        }
    }

    public void addJavascriptObject(Object obj, String name) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->addJavascriptObject(Ljava/lang/Object;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->addJavascriptObject(Ljava/lang/Object;Ljava/lang/String;)V");
            safedk_MraidView_addJavascriptObject_79081806f0cbdddfb07814baceb47af6(obj, name);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->addJavascriptObject(Ljava/lang/Object;Ljava/lang/String;)V");
        }
    }

    @Override // android.webkit.WebView
    public void clearView() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->clearView()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.clearView();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->clearView()V");
        safedk_MraidView_clearView_5af4b53b92c05d6cd6474c420b6bc110();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->clearView()V");
    }

    public void close() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->close()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->close()V");
            safedk_MraidView_close_c26477cadd06757e20d85e6aad4ccc7d();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->close()V");
        }
    }

    public void createCloseImageButton() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->createCloseImageButton()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->createCloseImageButton()V");
            safedk_MraidView_createCloseImageButton_5f2a107ef0d54e0f4ed0088eecf9e159();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->createCloseImageButton()V");
        }
    }

    @Override // com.tapjoy.mraid.view.BasicWebView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(com.safedk.android.utils.b.m);
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    public customCloseState getCloseButtonState() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->getCloseButtonState()Lcom/tapjoy/mraid/view/MraidView$customCloseState;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (customCloseState) DexBridge.generateEmptyObject("Lcom/tapjoy/mraid/view/MraidView$customCloseState;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->getCloseButtonState()Lcom/tapjoy/mraid/view/MraidView$customCloseState;");
        customCloseState customclosestateSafedk_MraidView_getCloseButtonState_94f916cac06798d8afc328fd9fccebf5 = safedk_MraidView_getCloseButtonState_94f916cac06798d8afc328fd9fccebf5();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->getCloseButtonState()Lcom/tapjoy/mraid/view/MraidView$customCloseState;");
        return customclosestateSafedk_MraidView_getCloseButtonState_94f916cac06798d8afc328fd9fccebf5;
    }

    public ConnectivityManager getConnectivityManager() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->getConnectivityManager()Landroid/net/ConnectivityManager;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (ConnectivityManager) DexBridge.generateEmptyObject("Landroid/net/ConnectivityManager;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->getConnectivityManager()Landroid/net/ConnectivityManager;");
        ConnectivityManager connectivityManagerSafedk_MraidView_getConnectivityManager_2db9296d3899373b65fb2c4db14baf0a = safedk_MraidView_getConnectivityManager_2db9296d3899373b65fb2c4db14baf0a();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->getConnectivityManager()Landroid/net/ConnectivityManager;");
        return connectivityManagerSafedk_MraidView_getConnectivityManager_2db9296d3899373b65fb2c4db14baf0a;
    }

    public PLACEMENT_TYPE getPlacementType() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->getPlacementType()Lcom/tapjoy/mraid/view/MraidView$PLACEMENT_TYPE;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (PLACEMENT_TYPE) DexBridge.generateEmptyObject("Lcom/tapjoy/mraid/view/MraidView$PLACEMENT_TYPE;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->getPlacementType()Lcom/tapjoy/mraid/view/MraidView$PLACEMENT_TYPE;");
        PLACEMENT_TYPE placement_typeSafedk_MraidView_getPlacementType_2b6dc2c7357e05fec8e8ec01e0ca3d99 = safedk_MraidView_getPlacementType_2b6dc2c7357e05fec8e8ec01e0ca3d99();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->getPlacementType()Lcom/tapjoy/mraid/view/MraidView$PLACEMENT_TYPE;");
        return placement_typeSafedk_MraidView_getPlacementType_2b6dc2c7357e05fec8e8ec01e0ca3d99;
    }

    MraidPlayer getPlayer() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->getPlayer()Lcom/tapjoy/mraid/util/MraidPlayer;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (MraidPlayer) DexBridge.generateEmptyObject("Lcom/tapjoy/mraid/util/MraidPlayer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->getPlayer()Lcom/tapjoy/mraid/util/MraidPlayer;");
        MraidPlayer mraidPlayerSafedk_MraidView_getPlayer_c3eb9d53684f08b1b552173d207f1eb6 = safedk_MraidView_getPlayer_c3eb9d53684f08b1b552173d207f1eb6();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->getPlayer()Lcom/tapjoy/mraid/util/MraidPlayer;");
        return mraidPlayerSafedk_MraidView_getPlayer_c3eb9d53684f08b1b552173d207f1eb6;
    }

    public String getSize() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->getSize()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->getSize()Ljava/lang/String;");
        String strSafedk_MraidView_getSize_c43558d3ae4c6885b7532550a756af92 = safedk_MraidView_getSize_c43558d3ae4c6885b7532550a756af92();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->getSize()Ljava/lang/String;");
        return strSafedk_MraidView_getSize_c43558d3ae4c6885b7532550a756af92;
    }

    public String getState() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->getState()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->getState()Ljava/lang/String;");
        String strSafedk_MraidView_getState_53f4a9acf35f22ab58adec7d1c258325 = safedk_MraidView_getState_53f4a9acf35f22ab58adec7d1c258325();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->getState()Ljava/lang/String;");
        return strSafedk_MraidView_getState_53f4a9acf35f22ab58adec7d1c258325;
    }

    public VIEW_STATE getViewState() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->getViewState()Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (VIEW_STATE) DexBridge.generateEmptyObject("Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->getViewState()Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;");
        VIEW_STATE view_stateSafedk_MraidView_getViewState_f162ccd5144f785a649cd909f2e1f352 = safedk_MraidView_getViewState_f162ccd5144f785a649cd909f2e1f352();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->getViewState()Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;");
        return view_stateSafedk_MraidView_getViewState_f162ccd5144f785a649cd909f2e1f352;
    }

    public boolean hasMraidTag(String html) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->hasMraidTag(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->hasMraidTag(Ljava/lang/String;)Z");
        boolean zSafedk_MraidView_hasMraidTag_610970a6da6f77a2f99b6ad1b6da10a3 = safedk_MraidView_hasMraidTag_610970a6da6f77a2f99b6ad1b6da10a3(html);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->hasMraidTag(Ljava/lang/String;)Z");
        return zSafedk_MraidView_hasMraidTag_610970a6da6f77a2f99b6ad1b6da10a3;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void initialize() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->initialize()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->initialize()V");
            safedk_MraidView_initialize_b21ddbbd37bcd42c8d73a1c09814e4bc();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->initialize()V");
        }
    }

    public void injectMraidJavaScript(String str) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->injectMraidJavaScript(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->injectMraidJavaScript(Ljava/lang/String;)V");
            safedk_MraidView_injectMraidJavaScript_82887b987156132a323a6247bcd6472d(str);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->injectMraidJavaScript(Ljava/lang/String;)V");
        }
    }

    public boolean isMraid() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->isMraid()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->isMraid()Z");
        boolean zSafedk_MraidView_isMraid_8430d48fdbc4f63b2adec483370e9b1b = safedk_MraidView_isMraid_8430d48fdbc4f63b2adec483370e9b1b();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->isMraid()Z");
        return zSafedk_MraidView_isMraid_8430d48fdbc4f63b2adec483370e9b1b;
    }

    public boolean isPageFinished() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->isPageFinished()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->isPageFinished()Z");
        boolean zSafedk_MraidView_isPageFinished_946abfd80584cce2fc297f7d810da206 = safedk_MraidView_isPageFinished_946abfd80584cce2fc297f7d810da206();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->isPageFinished()Z");
        return zSafedk_MraidView_isPageFinished_946abfd80584cce2fc297f7d810da206;
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String baseUrl, String data, String mimeType, String encoding, String historyUrl) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->loadDataWithBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->loadDataWithBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
            safedk_MraidView_loadDataWithBaseURL_18a68bef39641bff3c3124bf8f7a987b(baseUrl, data, mimeType, encoding, historyUrl);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->loadDataWithBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String url) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->loadUrl(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->loadUrl(Ljava/lang/String;)V");
            safedk_MraidView_loadUrl_7b44dca287a0fd4b1f7ddeb2da7b1f27(url);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->loadUrl(Ljava/lang/String;)V");
        }
    }

    public void loadUrlStandard(String url) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->loadUrlStandard(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->loadUrlStandard(Ljava/lang/String;)V");
            safedk_MraidView_loadUrlStandard_c843dac89d4c7bdcb8cd5b9714b550e6(url);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->loadUrlStandard(Ljava/lang/String;)V");
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->onAttachedToWindow()V");
        safedk_MraidView_onAttachedToWindow_aca2849cae132bdd743302ab4c55f758();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->onAttachedToWindow()V");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->onDetachedFromWindow()V");
        safedk_MraidView_onDetachedFromWindow_52082b1afa89a990d79fbd8f073d0156();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->onDetachedFromWindow()V");
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->onGlobalLayout()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->onGlobalLayout()V");
            safedk_MraidView_onGlobalLayout_691722b23fd524f6b0df2651029f5441();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->onGlobalLayout()V");
        }
    }

    @Override // com.tapjoy.mraid.view.BasicWebView, android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void open(String url, boolean back, boolean forward, boolean refresh) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->open(Ljava/lang/String;ZZZ)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->open(Ljava/lang/String;ZZZ)V");
            safedk_MraidView_open_b4e995384da43733ce483dc0ab5d23ba(url, back, forward, refresh);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->open(Ljava/lang/String;ZZZ)V");
        }
    }

    public void openMap(String POI, boolean fullscreen) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->openMap(Ljava/lang/String;Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->openMap(Ljava/lang/String;Z)V");
            safedk_MraidView_openMap_d405b1defbd3f61c328c815c3552f0d2(POI, fullscreen);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->openMap(Ljava/lang/String;Z)V");
        }
    }

    public void playAudio(String url, boolean autoPlay, boolean controls, boolean loop, boolean position, String startStyle, String stopStyle) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->playAudio(Ljava/lang/String;ZZZZLjava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->playAudio(Ljava/lang/String;ZZZZLjava/lang/String;Ljava/lang/String;)V");
            safedk_MraidView_playAudio_0acef4b2686e669f3f5be3e9263f3045(url, autoPlay, controls, loop, position, startStyle, stopStyle);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->playAudio(Ljava/lang/String;ZZZZLjava/lang/String;Ljava/lang/String;)V");
        }
    }

    public void playAudioImpl(Bundle data) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->playAudioImpl(Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->playAudioImpl(Landroid/os/Bundle;)V");
            safedk_MraidView_playAudioImpl_0de8fcd4cb4f7ca492d94552802907d8(data);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->playAudioImpl(Landroid/os/Bundle;)V");
        }
    }

    public void playVideo(String url, boolean audioMuted, boolean autoPlay, boolean controls, boolean loop, Abstract.Dimensions d2, String startStyle, String stopStyle) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->playVideo(Ljava/lang/String;ZZZZLcom/tapjoy/mraid/controller/Abstract$Dimensions;Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->playVideo(Ljava/lang/String;ZZZZLcom/tapjoy/mraid/controller/Abstract$Dimensions;Ljava/lang/String;Ljava/lang/String;)V");
            safedk_MraidView_playVideo_fa877f809f98e85faa274464fbcb26fe(url, audioMuted, autoPlay, controls, loop, d2, startStyle, stopStyle);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->playVideo(Ljava/lang/String;ZZZZLcom/tapjoy/mraid/controller/Abstract$Dimensions;Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public void playVideoImpl(Bundle data) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->playVideoImpl(Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->playVideoImpl(Landroid/os/Bundle;)V");
            safedk_MraidView_playVideoImpl_86795e5a54a15492f22f293f335216b8(data);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->playVideoImpl(Landroid/os/Bundle;)V");
        }
    }

    public void raiseError(String strMsg, String action) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->raiseError(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->raiseError(Ljava/lang/String;Ljava/lang/String;)V");
            safedk_MraidView_raiseError_6d1ed3a4da4168b63b982eb7cdc51e46(strMsg, action);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->raiseError(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public void removeCloseImageButton() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->removeCloseImageButton()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->removeCloseImageButton()V");
            safedk_MraidView_removeCloseImageButton_7918fa8dd03029bb8356789eefa10487();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->removeCloseImageButton()V");
        }
    }

    public void removeListener() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->removeListener()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->removeListener()V");
            safedk_MraidView_removeListener_dfffab775883a05157d54778574a0115();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->removeListener()V");
        }
    }

    public void reset() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->reset()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->reset()V");
            safedk_MraidView_reset_0ebc0a7137d5b7a52bcb89279c10683b();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->reset()V");
        }
    }

    public void resizeOrientation(int width, int height, String customClosePosition, boolean allowOffScreen) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->resizeOrientation(IILjava/lang/String;Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->resizeOrientation(IILjava/lang/String;Z)V");
            safedk_MraidView_resizeOrientation_99a56886e5f08acfc0d2530964ea3785(width, height, customClosePosition, allowOffScreen);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->resizeOrientation(IILjava/lang/String;Z)V");
        }
    }

    @Override // android.webkit.WebView
    public WebBackForwardList restoreState(Bundle savedInstanceState) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->restoreState(Landroid/os/Bundle;)Landroid/webkit/WebBackForwardList;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.restoreState(savedInstanceState);
            return (WebBackForwardList) DexBridge.generateEmptyObject("Landroid/webkit/WebBackForwardList;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->restoreState(Landroid/os/Bundle;)Landroid/webkit/WebBackForwardList;");
        WebBackForwardList webBackForwardListSafedk_MraidView_restoreState_7cdc64a481fea6599642b43a4e538751 = safedk_MraidView_restoreState_7cdc64a481fea6599642b43a4e538751(savedInstanceState);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->restoreState(Landroid/os/Bundle;)Landroid/webkit/WebBackForwardList;");
        return webBackForwardListSafedk_MraidView_restoreState_7cdc64a481fea6599642b43a4e538751;
    }

    @Override // android.webkit.WebView
    public WebBackForwardList saveState(Bundle outState) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->saveState(Landroid/os/Bundle;)Landroid/webkit/WebBackForwardList;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.saveState(outState);
            return (WebBackForwardList) DexBridge.generateEmptyObject("Landroid/webkit/WebBackForwardList;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->saveState(Landroid/os/Bundle;)Landroid/webkit/WebBackForwardList;");
        WebBackForwardList webBackForwardListSafedk_MraidView_saveState_3b83ecf2d8e0004ad9cf7cc9d7617815 = safedk_MraidView_saveState_3b83ecf2d8e0004ad9cf7cc9d7617815(outState);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->saveState(Landroid/os/Bundle;)Landroid/webkit/WebBackForwardList;");
        return webBackForwardListSafedk_MraidView_saveState_3b83ecf2d8e0004ad9cf7cc9d7617815;
    }

    public void setContext(Context context) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->setContext(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->setContext(Landroid/content/Context;)V");
            safedk_MraidView_setContext_343fd95e511fcc0f2e0e0e6d3c1f7ced(context);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->setContext(Landroid/content/Context;)V");
        }
    }

    public void setListener(MraidViewListener listener) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->setListener(Lcom/tapjoy/mraid/listener/MraidViewListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->setListener(Lcom/tapjoy/mraid/listener/MraidViewListener;)V");
            safedk_MraidView_setListener_cd0dc27e2c07f313e8d3b4ff4f1dc369(listener);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->setListener(Lcom/tapjoy/mraid/listener/MraidViewListener;)V");
        }
    }

    public void setMaxSize(int w, int h) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->setMaxSize(II)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->setMaxSize(II)V");
            safedk_MraidView_setMaxSize_c3a9aa8c7acfed75f48e04cb5a6d3c01(w, h);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->setMaxSize(II)V");
        }
    }

    public void setOrientationProperties(boolean allowOrientationChange, String forceOrientation) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->setOrientationProperties(ZLjava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->setOrientationProperties(ZLjava/lang/String;)V");
            safedk_MraidView_setOrientationProperties_fd3ded39e38fee4841d47ab255cdc10d(allowOrientationChange, forceOrientation);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->setOrientationProperties(ZLjava/lang/String;)V");
        }
    }

    public void setPlacementType(PLACEMENT_TYPE type) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->setPlacementType(Lcom/tapjoy/mraid/view/MraidView$PLACEMENT_TYPE;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->setPlacementType(Lcom/tapjoy/mraid/view/MraidView$PLACEMENT_TYPE;)V");
            safedk_MraidView_setPlacementType_7afcb83edd578e9f9a32d23fae81b5cc(type);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->setPlacementType(Lcom/tapjoy/mraid/view/MraidView$PLACEMENT_TYPE;)V");
        }
    }

    public void show() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->show()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->show()V");
            safedk_MraidView_show_ad3648aa8e4ec235276a64851fd87111();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->show()V");
        }
    }

    public void showCloseImageButton() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->showCloseImageButton()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->showCloseImageButton()V");
            safedk_MraidView_showCloseImageButton_ddafdc27ce17b901fa48d1f0d56c0ace();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->showCloseImageButton()V");
        }
    }

    public boolean videoPlaying() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->videoPlaying()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->videoPlaying()Z");
        boolean zSafedk_MraidView_videoPlaying_fcdd09c17a18cf9f2b46655e6f38a275 = safedk_MraidView_videoPlaying_fcdd09c17a18cf9f2b46655e6f38a275();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->videoPlaying()Z");
        return zSafedk_MraidView_videoPlaying_fcdd09c17a18cf9f2b46655e6f38a275;
    }

    public void videoViewCleanup() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;->videoViewCleanup()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView;->videoViewCleanup()V");
            safedk_MraidView_videoViewCleanup_37ac74f5cf86efb92d1662e22f36ca54();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView;->videoViewCleanup()V");
        }
    }

    static ProgressBar safedk_MraidView_a_65892b28a7f1c66507df792973b5bdc5(MraidView p0, ProgressBar p1) {
        p0.C = p1;
        return p1;
    }

    static int safedk_MraidView_a_7637e05ed825a5bc4371f8df6d9494bf(MraidView p0, int p1) {
        p0.l = p1;
        return p1;
    }

    static WebChromeClient.CustomViewCallback safedk_MraidView_a_80630338918f7ed553375207b1f2b837(MraidView p0, WebChromeClient.CustomViewCallback p1) {
        p0.B = p1;
        return p1;
    }

    static VideoView safedk_MraidView_a_9131cb3eba63461dc97199f65f5e8aa5(MraidView p0, VideoView p1) {
        p0.A = p1;
        return p1;
    }

    static void safedk_MraidView_a_95721e54760a7a04c350c4874abbe5e1(MraidView p0, String p1) {
        super.evaluateJavascript(p1, null);
    }

    static VIEW_STATE safedk_MraidView_a_b69bfcaf468803874a1f69a8316b014f(MraidView p0, VIEW_STATE p1) {
        p0.q = p1;
        return p1;
    }

    static WebResourceResponse safedk_MraidView_a_e6c917cf727a2f3c0c904e88157131a3(TapjoyCachedAssetData p0) {
        return b(p0);
    }

    static RelativeLayout safedk_MraidView_a_f3adc8f05151d961efbcb693619d98c5(MraidView p0, RelativeLayout p1) {
        p0.z = p1;
        return p1;
    }

    static float safedk_MraidView_a_ff10660f8a8dfbad74757c2f8bad554f(MraidView p0) {
        return p0.i;
    }

    static void safedk_MraidView_b_ae95bc8076870814da47749bd283fe2a(MraidView p0, String p1) {
        p0.safedk_webview_MraidView_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(p1);
    }

    static PLACEMENT_TYPE safedk_MraidView_b_c1b711926584a71d7d7ca297ead2b8fb(MraidView p0) {
        return p0.p;
    }

    static int safedk_MraidView_b_eba1aca563e438540c6dbd762e44da66(MraidView p0, int p1) {
        p0.m = p1;
        return p1;
    }

    static customCloseState safedk_MraidView_c_a812774fb79174195684aa3b4e76eec8(MraidView p0) {
        return p0.e;
    }

    static MraidViewListener safedk_MraidView_d_4af5cf7e4f2d80bbc1325fa18ba5ece2(MraidView p0) {
        return p0.r;
    }

    static VIEW_STATE safedk_MraidView_e_84e4ff24d708c6a2105c05da22178e3e(MraidView p0) {
        return p0.q;
    }

    static Utility safedk_MraidView_g_20d8b8b96872f8d3c8e696f9404c88b2(MraidView p0) {
        return p0.h;
    }

    static Context safedk_MraidView_h_c0e915f41bd349b0962827b7efa2de7e(MraidView p0) {
        return p0.y;
    }

    static VideoView safedk_MraidView_i_9b71b6a5bf79d3ffbcdcf6f8c2097284(MraidView p0) {
        return p0.A;
    }

    static RelativeLayout safedk_MraidView_j_da3b6691aec1e890f7c6897831d1f369(MraidView p0) {
        return p0.z;
    }

    static ProgressBar safedk_MraidView_k_a253d15e06278293c31e8843c09bcf6c(MraidView p0) {
        return p0.C;
    }

    static boolean safedk_MraidView_l_a26c480ceb467acd0d41cef77d275879(MraidView p0) {
        return p0.w;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class VIEW_STATE {
        public static final VIEW_STATE DEFAULT = null;
        public static final VIEW_STATE LEFT_BEHIND = null;
        public static final VIEW_STATE OPENED = null;
        private static final /* synthetic */ VIEW_STATE[] a = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;-><clinit>()V");
            safedk_MraidView$VIEW_STATE_clinit_09fe26a5fe7103c36ba38b231efed377();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView$VIEW_STATE;-><clinit>()V");
        }

        private VIEW_STATE(String str, int i) {
            super(str, i);
        }

        public static VIEW_STATE valueOf(String name) {
            return (VIEW_STATE) Enum.valueOf(VIEW_STATE.class, name);
        }

        public static VIEW_STATE[] values() {
            return (VIEW_STATE[]) a.clone();
        }

        static void safedk_MraidView$VIEW_STATE_clinit_09fe26a5fe7103c36ba38b231efed377() {
            DEFAULT = new VIEW_STATE(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
            LEFT_BEHIND = new VIEW_STATE("LEFT_BEHIND", 1);
            OPENED = new VIEW_STATE("OPENED", 2);
            a = new VIEW_STATE[]{DEFAULT, LEFT_BEHIND, OPENED};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class PLACEMENT_TYPE {
        public static final PLACEMENT_TYPE INLINE = null;
        public static final PLACEMENT_TYPE INTERSTITIAL = null;
        private static final /* synthetic */ PLACEMENT_TYPE[] a = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView$PLACEMENT_TYPE;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView$PLACEMENT_TYPE;-><clinit>()V");
            safedk_MraidView$PLACEMENT_TYPE_clinit_1f8002ad99016a44094d7f5d3ade0522();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView$PLACEMENT_TYPE;-><clinit>()V");
        }

        private PLACEMENT_TYPE(String str, int i) {
            super(str, i);
        }

        public static PLACEMENT_TYPE valueOf(String name) {
            return (PLACEMENT_TYPE) Enum.valueOf(PLACEMENT_TYPE.class, name);
        }

        public static PLACEMENT_TYPE[] values() {
            return (PLACEMENT_TYPE[]) a.clone();
        }

        static void safedk_MraidView$PLACEMENT_TYPE_clinit_1f8002ad99016a44094d7f5d3ade0522() {
            INLINE = new PLACEMENT_TYPE("INLINE", 0);
            INTERSTITIAL = new PLACEMENT_TYPE("INTERSTITIAL", 1);
            a = new PLACEMENT_TYPE[]{INLINE, INTERSTITIAL};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class customCloseState {
        public static final customCloseState HIDDEN = null;
        public static final customCloseState OPEN = null;
        public static final customCloseState UNKNOWN = null;
        private static final /* synthetic */ customCloseState[] a = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView$customCloseState;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView$customCloseState;-><clinit>()V");
            safedk_MraidView$customCloseState_clinit_81259b05d72de93b7bf519c49262e40d();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView$customCloseState;-><clinit>()V");
        }

        private customCloseState(String str, int i) {
            super(str, i);
        }

        public static customCloseState valueOf(String name) {
            return (customCloseState) Enum.valueOf(customCloseState.class, name);
        }

        public static customCloseState[] values() {
            return (customCloseState[]) a.clone();
        }

        static void safedk_MraidView$customCloseState_clinit_81259b05d72de93b7bf519c49262e40d() {
            HIDDEN = new customCloseState("HIDDEN", 0);
            OPEN = new customCloseState("OPEN", 1);
            UNKNOWN = new customCloseState("UNKNOWN", 2);
            a = new customCloseState[]{HIDDEN, OPEN, UNKNOWN};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Action {
        public static final Action PLAY_AUDIO = null;
        public static final Action PLAY_VIDEO = null;
        private static final /* synthetic */ Action[] a = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView$Action;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView$Action;-><clinit>()V");
            safedk_MraidView$Action_clinit_54f4603ee0f2aebe02cf51ed5e370dc3();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView$Action;-><clinit>()V");
        }

        private Action(String str, int i) {
            super(str, i);
        }

        public static Action valueOf(String name) {
            return (Action) Enum.valueOf(Action.class, name);
        }

        public static Action[] values() {
            return (Action[]) a.clone();
        }

        static void safedk_MraidView$Action_clinit_54f4603ee0f2aebe02cf51ed5e370dc3() {
            PLAY_AUDIO = new Action("PLAY_AUDIO", 0);
            PLAY_VIDEO = new Action("PLAY_VIDEO", 1);
            a = new Action[]{PLAY_AUDIO, PLAY_VIDEO};
        }
    }

    static void safedk_MraidView_clinit_8478c70f32ece9b52b3011cd4f931f8d() {
        c = new int[]{R.attr.maxWidth, R.attr.maxHeight};
        d = new String[]{".mp4", ".3gp", ".mpg"};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MraidView(Context p1, MraidViewListener p2, StartTimeStats p3) {
        super(p1);
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;-><init>(Landroid/content/Context;Lcom/tapjoy/mraid/listener/MraidViewListener;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/mraid/view/MraidView;-><init>(Landroid/content/Context;Lcom/tapjoy/mraid/listener/MraidViewListener;)V")) {
            return;
        }
        super(p1);
        this.e = customCloseState.UNKNOWN;
        this.f = false;
        this.q = VIEW_STATE.DEFAULT;
        this.t = 0;
        this.u = 0;
        this.v = null;
        this.w = false;
        this.D = new Handler() { // from class: com.tapjoy.mraid.view.MraidView.2
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                Bundle data = msg.getData();
                switch (msg.what) {
                    case 1001:
                        switch (AnonymousClass6.a[MraidView.e(MraidView.this).ordinal()]) {
                            case 1:
                                if (MraidView.b(MraidView.this) != PLACEMENT_TYPE.INLINE) {
                                    MraidView.f(MraidView.this);
                                }
                                break;
                        }
                        break;
                    case PointerIconCompat.TYPE_HELP /* 1003 */:
                        MraidView.this.injectMraidJavaScript("window.mraidview.fireChangeEvent({ state: 'default' });");
                        MraidView.this.setVisibility(0);
                        break;
                    case PointerIconCompat.TYPE_CELL /* 1006 */:
                        MraidView.a(MraidView.this, VIEW_STATE.LEFT_BEHIND);
                        break;
                    case PointerIconCompat.TYPE_CROSSHAIR /* 1007 */:
                        MraidView.this.playVideoImpl(data);
                        break;
                    case PointerIconCompat.TYPE_TEXT /* 1008 */:
                        MraidView.this.playAudioImpl(data);
                        break;
                    case PointerIconCompat.TYPE_VERTICAL_TEXT /* 1009 */:
                        MraidView.this.injectMraidJavaScript("window.mraidview.fireErrorEvent(\"" + data.getString("message") + "\", \"" + data.getString("action") + "\")");
                        break;
                    case PointerIconCompat.TYPE_ALIAS /* 1010 */:
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) MraidView.this.getLayoutParams();
                        if (marginLayoutParams != null) {
                            MraidView.this.removeCloseImageButton();
                            marginLayoutParams.height = data.getInt("resize_height", marginLayoutParams.height);
                            marginLayoutParams.width = data.getInt("resize_width", marginLayoutParams.width);
                            String str = "window.mraidview.fireChangeEvent({ state: '" + MraidView.this.getState() + "', size: { width: " + ((int) (marginLayoutParams.width / MraidView.a(MraidView.this))) + ", height: " + ((int) (marginLayoutParams.height / MraidView.a(MraidView.this))) + "}});";
                            TapjoyLog.d("MRAIDView", "resize: injection: " + str);
                            MraidView.this.injectMraidJavaScript(str);
                            MraidView.this.requestLayout();
                            MraidView.c(MraidView.this, data.getString("resize_customClosePostition"));
                            if (MraidView.b(MraidView.this) != PLACEMENT_TYPE.INLINE && MraidView.c(MraidView.this) == customCloseState.OPEN) {
                                MraidView.this.showCloseImageButton();
                            }
                        }
                        if (MraidView.d(MraidView.this) != null) {
                            MraidView.d(MraidView.this).onResize();
                        }
                        break;
                }
                super.handleMessage(msg);
            }
        };
        this.a = new WebViewClient() { // from class: com.tapjoy.mraid.view.MraidView.3
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p4) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p4 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p4, com.safedk.android.utils.b.m);
                TapJoyCameraBridge.activityStartActivity(p0, p4);
            }

            public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p4) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p4);
            }

            public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p4) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p4);
            }

            public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p4) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p4);
            }

            @Override // android.webkit.WebViewClient
            public final void onLoadResource(WebView view, String url) {
                Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView$3;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                    super.onLoadResource(view, url);
                    return;
                }
                CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.b.m, view, url);
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView$3;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
                safedk_MraidView$3_onLoadResource_4b6360d016bf1cc0f9c0d4da2bc17f68(view, url);
                startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView$3;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView view, String url) {
                Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView$3;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                TapJoyNetworkBridge.webViewOnPageFinished(view, url);
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView$3;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                safedk_MraidView$3_onPageFinished_3d1c088b7f3962c956287cca5b167c50(view, url);
                startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView$3;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            }

            @Override // android.webkit.WebViewClient
            public final WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView$3;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                    return (WebResourceResponse) DexBridge.generateEmptyObject("Landroid/webkit/WebResourceResponse;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView$3;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                WebResourceResponse webResourceResponseSafedk_MraidView$3_shouldInterceptRequest_d9afe417be7a690abce3b0454980afaf = safedk_MraidView$3_shouldInterceptRequest_d9afe417be7a690abce3b0454980afaf(view, url);
                startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView$3;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                return CreativeInfoManager.onWebViewResponse(com.safedk.android.utils.b.m, url, webResourceResponseSafedk_MraidView$3_shouldInterceptRequest_d9afe417be7a690abce3b0454980afaf);
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView view, String url, Bitmap favicon) {
                if (MraidView.d(MraidView.this) != null) {
                    MraidView.d(MraidView.this).onPageStarted(view, url, favicon);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                if (MraidView.d(MraidView.this) != null) {
                    MraidView.d(MraidView.this).onReceivedError(view, errorCode, description, failingUrl);
                }
                TapjoyLog.d("MRAIDView", "error:" + description);
                super.onReceivedError(view, errorCode, description, failingUrl);
            }

            public void safedk_MraidView$3_onPageFinished_3d1c088b7f3962c956287cca5b167c50(WebView p0, String p4) {
                if (MraidView.d(MraidView.this) != null) {
                    MraidView.d(MraidView.this).onPageFinished(p0, p4);
                }
                MraidView.a(MraidView.this, (int) (MraidView.this.getHeight() / MraidView.a(MraidView.this)));
                MraidView.b(MraidView.this, (int) (MraidView.this.getWidth() / MraidView.a(MraidView.this)));
                MraidView.g(MraidView.this).init(MraidView.a(MraidView.this));
                MraidView.this.createCloseImageButton();
                if (MraidView.b(MraidView.this) == PLACEMENT_TYPE.INLINE) {
                    MraidView.this.removeCloseImageButton();
                }
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView view, String url) {
                boolean zShouldOverrideUrlLoading = true;
                TapjoyLog.d("MRAIDView", "shouldOverrideUrlLoading: " + url);
                if (MraidView.d(MraidView.this) != null && MraidView.d(MraidView.this).shouldOverrideUrlLoading(view, url)) {
                    return true;
                }
                Uri uri = Uri.parse(url);
                try {
                    if (url.startsWith("mraid")) {
                        zShouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
                    } else if (url.startsWith("tel:")) {
                        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(url));
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(MraidView.this.getContext(), intent);
                    } else if (url.startsWith("mailto:")) {
                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(url));
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent2, 268435456);
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(MraidView.this.getContext(), intent2);
                    } else {
                        Intent intent3 = new Intent();
                        safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent3, "android.intent.action.VIEW");
                        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent3, uri);
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent3, 268435456);
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(MraidView.this.getContext(), intent3);
                    }
                    return zShouldOverrideUrlLoading;
                } catch (Exception e) {
                    try {
                        Intent intent4 = new Intent();
                        safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent4, "android.intent.action.VIEW");
                        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent4, uri);
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent4, 268435456);
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(MraidView.this.getContext(), intent4);
                        return zShouldOverrideUrlLoading;
                    } catch (Exception e2) {
                        return false;
                    }
                }
            }

            public WebResourceResponse safedk_MraidView$3_shouldInterceptRequest_d9afe417be7a690abce3b0454980afaf(WebView p0, String p4) {
                if (TapjoyCache.getInstance() != null) {
                    TapjoyCachedAssetData cachedDataForURL = TapjoyCache.getInstance().getCachedDataForURL(p4);
                    if (cachedDataForURL == null) {
                        TapjoyLog.d("MRAIDView", "No cached data for " + p4);
                    } else {
                        WebResourceResponse webResourceResponseA = MraidView.a(cachedDataForURL);
                        if (webResourceResponseA != null) {
                            TapjoyLog.d("MRAIDView", "Reading request for " + p4 + " from cache -- localPath: " + cachedDataForURL.getLocalFilePath());
                            return webResourceResponseA;
                        }
                    }
                }
                return super.shouldInterceptRequest(p0, p4);
            }

            public void safedk_MraidView$3_onLoadResource_4b6360d016bf1cc0f9c0d4da2bc17f68(WebView p0, String p4) {
            }
        };
        this.b = new WebChromeClient() { // from class: com.tapjoy.mraid.view.MraidView.4
            @Override // android.webkit.WebChromeClient
            public final boolean onJsAlert(WebView view, String url, String message, JsResult result) {
                TapjoyLog.d("MRAIDView", message);
                return false;
            }

            @Override // android.webkit.WebChromeClient
            public final void onCloseWindow(WebView w) {
                super.onCloseWindow(w);
                MraidView.f(MraidView.this);
            }

            @Override // android.webkit.WebChromeClient
            public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
                TapjoyLog.d("MRAIDView", "-- onShowCustomView --");
                super.onShowCustomView(view, callback);
                MraidView.a(MraidView.this, callback);
                if (view instanceof FrameLayout) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if ((frameLayout.getFocusedChild() instanceof VideoView) && (MraidView.h(MraidView.this) instanceof Activity)) {
                        Activity activity = (Activity) MraidView.h(MraidView.this);
                        MraidView.a(MraidView.this, (VideoView) frameLayout.getFocusedChild());
                        frameLayout.removeView(MraidView.i(MraidView.this));
                        if (MraidView.j(MraidView.this) == null) {
                            MraidView.a(MraidView.this, new RelativeLayout(MraidView.h(MraidView.this)));
                            MraidView.j(MraidView.this).setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                            MraidView.j(MraidView.this).setBackgroundColor(-16777216);
                        }
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        layoutParams.addRule(13);
                        MraidView.i(MraidView.this).setLayoutParams(layoutParams);
                        MraidView.a(MraidView.this, new ProgressBar(MraidView.h(MraidView.this), null, R.attr.progressBarStyleLarge));
                        MraidView.k(MraidView.this).setVisibility(0);
                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                        layoutParams2.addRule(13);
                        MraidView.k(MraidView.this).setLayoutParams(layoutParams2);
                        RelativeLayout relativeLayoutJ = MraidView.j(MraidView.this);
                        VideoView videoViewI = MraidView.i(MraidView.this);
                        if (videoViewI != null) {
                            relativeLayoutJ.addView(videoViewI);
                        }
                        RelativeLayout relativeLayoutJ2 = MraidView.j(MraidView.this);
                        ProgressBar progressBarK = MraidView.k(MraidView.this);
                        if (progressBarK != null) {
                            relativeLayoutJ2.addView(progressBarK);
                        }
                        activity.getWindow().addContentView(MraidView.j(MraidView.this), new ViewGroup.LayoutParams(-1, -1));
                        TapJoyThreadBridge.threadStart(new Thread(MraidView.this.new c()));
                        MraidView.this.setVisibility(8);
                        MraidView.i(MraidView.this).setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.tapjoy.mraid.view.MraidView.4.1
                            @Override // android.media.MediaPlayer.OnPreparedListener
                            public final void onPrepared(MediaPlayer mp) {
                                TapjoyLog.i("MRAIDView", "** ON PREPARED **");
                                TapjoyLog.i("MRAIDView", "isPlaying: " + mp.isPlaying());
                                if (!mp.isPlaying()) {
                                    mp.start();
                                }
                            }
                        });
                        MraidView.i(MraidView.this).setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.tapjoy.mraid.view.MraidView.4.2
                            @Override // android.media.MediaPlayer.OnCompletionListener
                            public final void onCompletion(MediaPlayer mp) {
                                TapjoyLog.i("MRAIDView", "** ON COMPLETION **");
                                MraidView.this.videoViewCleanup();
                            }
                        });
                        MraidView.i(MraidView.this).setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.tapjoy.mraid.view.MraidView.4.3
                            @Override // android.media.MediaPlayer.OnErrorListener
                            public final boolean onError(MediaPlayer mp, int what, int extra) {
                                TapjoyLog.i("MRAIDView", "** ON ERROR **");
                                MraidView.this.videoViewCleanup();
                                return false;
                            }
                        });
                        MraidView.i(MraidView.this).start();
                    }
                }
            }

            @Override // android.webkit.WebChromeClient
            public final void onHideCustomView() {
                super.onHideCustomView();
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                return MraidView.d(MraidView.this) != null ? MraidView.d(MraidView.this).onConsoleMessage(consoleMessage) : super.onConsoleMessage(consoleMessage);
            }
        };
        setListener(p2);
        this.y = p1;
        initialize();
    }

    public void safedk_MraidView_setListener_cd0dc27e2c07f313e8d3b4ff4f1dc369(MraidViewListener p0) {
        this.r = p0;
    }

    public void safedk_MraidView_removeListener_dfffab775883a05157d54778574a0115() {
        this.r = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MraidView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/mraid/view/MraidView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.e = customCloseState.UNKNOWN;
        this.f = false;
        this.q = VIEW_STATE.DEFAULT;
        this.t = 0;
        this.u = 0;
        this.v = null;
        this.w = false;
        this.D = new Handler() { // from class: com.tapjoy.mraid.view.MraidView.2
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                Bundle data = msg.getData();
                switch (msg.what) {
                    case 1001:
                        switch (AnonymousClass6.a[MraidView.e(MraidView.this).ordinal()]) {
                            case 1:
                                if (MraidView.b(MraidView.this) != PLACEMENT_TYPE.INLINE) {
                                    MraidView.f(MraidView.this);
                                }
                                break;
                        }
                        break;
                    case PointerIconCompat.TYPE_HELP /* 1003 */:
                        MraidView.this.injectMraidJavaScript("window.mraidview.fireChangeEvent({ state: 'default' });");
                        MraidView.this.setVisibility(0);
                        break;
                    case PointerIconCompat.TYPE_CELL /* 1006 */:
                        MraidView.a(MraidView.this, VIEW_STATE.LEFT_BEHIND);
                        break;
                    case PointerIconCompat.TYPE_CROSSHAIR /* 1007 */:
                        MraidView.this.playVideoImpl(data);
                        break;
                    case PointerIconCompat.TYPE_TEXT /* 1008 */:
                        MraidView.this.playAudioImpl(data);
                        break;
                    case PointerIconCompat.TYPE_VERTICAL_TEXT /* 1009 */:
                        MraidView.this.injectMraidJavaScript("window.mraidview.fireErrorEvent(\"" + data.getString("message") + "\", \"" + data.getString("action") + "\")");
                        break;
                    case PointerIconCompat.TYPE_ALIAS /* 1010 */:
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) MraidView.this.getLayoutParams();
                        if (marginLayoutParams != null) {
                            MraidView.this.removeCloseImageButton();
                            marginLayoutParams.height = data.getInt("resize_height", marginLayoutParams.height);
                            marginLayoutParams.width = data.getInt("resize_width", marginLayoutParams.width);
                            String str = "window.mraidview.fireChangeEvent({ state: '" + MraidView.this.getState() + "', size: { width: " + ((int) (marginLayoutParams.width / MraidView.a(MraidView.this))) + ", height: " + ((int) (marginLayoutParams.height / MraidView.a(MraidView.this))) + "}});";
                            TapjoyLog.d("MRAIDView", "resize: injection: " + str);
                            MraidView.this.injectMraidJavaScript(str);
                            MraidView.this.requestLayout();
                            MraidView.c(MraidView.this, data.getString("resize_customClosePostition"));
                            if (MraidView.b(MraidView.this) != PLACEMENT_TYPE.INLINE && MraidView.c(MraidView.this) == customCloseState.OPEN) {
                                MraidView.this.showCloseImageButton();
                            }
                        }
                        if (MraidView.d(MraidView.this) != null) {
                            MraidView.d(MraidView.this).onResize();
                        }
                        break;
                }
                super.handleMessage(msg);
            }
        };
        this.a = new WebViewClient() { // from class: com.tapjoy.mraid.view.MraidView.3
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p4) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p4 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p4, com.safedk.android.utils.b.m);
                TapJoyCameraBridge.activityStartActivity(p0, p4);
            }

            public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p4) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p4);
            }

            public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p4) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p4);
            }

            public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p4) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p4);
            }

            @Override // android.webkit.WebViewClient
            public final void onLoadResource(WebView view, String url) {
                Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView$3;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                    super.onLoadResource(view, url);
                    return;
                }
                CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.b.m, view, url);
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView$3;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
                safedk_MraidView$3_onLoadResource_4b6360d016bf1cc0f9c0d4da2bc17f68(view, url);
                startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView$3;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView view, String url) {
                Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView$3;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                TapJoyNetworkBridge.webViewOnPageFinished(view, url);
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView$3;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                safedk_MraidView$3_onPageFinished_3d1c088b7f3962c956287cca5b167c50(view, url);
                startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView$3;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            }

            @Override // android.webkit.WebViewClient
            public final WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView$3;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                    return (WebResourceResponse) DexBridge.generateEmptyObject("Landroid/webkit/WebResourceResponse;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView$3;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                WebResourceResponse webResourceResponseSafedk_MraidView$3_shouldInterceptRequest_d9afe417be7a690abce3b0454980afaf = safedk_MraidView$3_shouldInterceptRequest_d9afe417be7a690abce3b0454980afaf(view, url);
                startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView$3;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                return CreativeInfoManager.onWebViewResponse(com.safedk.android.utils.b.m, url, webResourceResponseSafedk_MraidView$3_shouldInterceptRequest_d9afe417be7a690abce3b0454980afaf);
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView view, String url, Bitmap favicon) {
                if (MraidView.d(MraidView.this) != null) {
                    MraidView.d(MraidView.this).onPageStarted(view, url, favicon);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                if (MraidView.d(MraidView.this) != null) {
                    MraidView.d(MraidView.this).onReceivedError(view, errorCode, description, failingUrl);
                }
                TapjoyLog.d("MRAIDView", "error:" + description);
                super.onReceivedError(view, errorCode, description, failingUrl);
            }

            public void safedk_MraidView$3_onPageFinished_3d1c088b7f3962c956287cca5b167c50(WebView p0, String p4) {
                if (MraidView.d(MraidView.this) != null) {
                    MraidView.d(MraidView.this).onPageFinished(p0, p4);
                }
                MraidView.a(MraidView.this, (int) (MraidView.this.getHeight() / MraidView.a(MraidView.this)));
                MraidView.b(MraidView.this, (int) (MraidView.this.getWidth() / MraidView.a(MraidView.this)));
                MraidView.g(MraidView.this).init(MraidView.a(MraidView.this));
                MraidView.this.createCloseImageButton();
                if (MraidView.b(MraidView.this) == PLACEMENT_TYPE.INLINE) {
                    MraidView.this.removeCloseImageButton();
                }
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView view, String url) {
                boolean zShouldOverrideUrlLoading = true;
                TapjoyLog.d("MRAIDView", "shouldOverrideUrlLoading: " + url);
                if (MraidView.d(MraidView.this) != null && MraidView.d(MraidView.this).shouldOverrideUrlLoading(view, url)) {
                    return true;
                }
                Uri uri = Uri.parse(url);
                try {
                    if (url.startsWith("mraid")) {
                        zShouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
                    } else if (url.startsWith("tel:")) {
                        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(url));
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(MraidView.this.getContext(), intent);
                    } else if (url.startsWith("mailto:")) {
                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(url));
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent2, 268435456);
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(MraidView.this.getContext(), intent2);
                    } else {
                        Intent intent3 = new Intent();
                        safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent3, "android.intent.action.VIEW");
                        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent3, uri);
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent3, 268435456);
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(MraidView.this.getContext(), intent3);
                    }
                    return zShouldOverrideUrlLoading;
                } catch (Exception e) {
                    try {
                        Intent intent4 = new Intent();
                        safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent4, "android.intent.action.VIEW");
                        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent4, uri);
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent4, 268435456);
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(MraidView.this.getContext(), intent4);
                        return zShouldOverrideUrlLoading;
                    } catch (Exception e2) {
                        return false;
                    }
                }
            }

            public WebResourceResponse safedk_MraidView$3_shouldInterceptRequest_d9afe417be7a690abce3b0454980afaf(WebView p0, String p4) {
                if (TapjoyCache.getInstance() != null) {
                    TapjoyCachedAssetData cachedDataForURL = TapjoyCache.getInstance().getCachedDataForURL(p4);
                    if (cachedDataForURL == null) {
                        TapjoyLog.d("MRAIDView", "No cached data for " + p4);
                    } else {
                        WebResourceResponse webResourceResponseA = MraidView.a(cachedDataForURL);
                        if (webResourceResponseA != null) {
                            TapjoyLog.d("MRAIDView", "Reading request for " + p4 + " from cache -- localPath: " + cachedDataForURL.getLocalFilePath());
                            return webResourceResponseA;
                        }
                    }
                }
                return super.shouldInterceptRequest(p0, p4);
            }

            public void safedk_MraidView$3_onLoadResource_4b6360d016bf1cc0f9c0d4da2bc17f68(WebView p0, String p4) {
            }
        };
        this.b = new WebChromeClient() { // from class: com.tapjoy.mraid.view.MraidView.4
            @Override // android.webkit.WebChromeClient
            public final boolean onJsAlert(WebView view, String url, String message, JsResult result) {
                TapjoyLog.d("MRAIDView", message);
                return false;
            }

            @Override // android.webkit.WebChromeClient
            public final void onCloseWindow(WebView w) {
                super.onCloseWindow(w);
                MraidView.f(MraidView.this);
            }

            @Override // android.webkit.WebChromeClient
            public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
                TapjoyLog.d("MRAIDView", "-- onShowCustomView --");
                super.onShowCustomView(view, callback);
                MraidView.a(MraidView.this, callback);
                if (view instanceof FrameLayout) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if ((frameLayout.getFocusedChild() instanceof VideoView) && (MraidView.h(MraidView.this) instanceof Activity)) {
                        Activity activity = (Activity) MraidView.h(MraidView.this);
                        MraidView.a(MraidView.this, (VideoView) frameLayout.getFocusedChild());
                        frameLayout.removeView(MraidView.i(MraidView.this));
                        if (MraidView.j(MraidView.this) == null) {
                            MraidView.a(MraidView.this, new RelativeLayout(MraidView.h(MraidView.this)));
                            MraidView.j(MraidView.this).setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                            MraidView.j(MraidView.this).setBackgroundColor(-16777216);
                        }
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        layoutParams.addRule(13);
                        MraidView.i(MraidView.this).setLayoutParams(layoutParams);
                        MraidView.a(MraidView.this, new ProgressBar(MraidView.h(MraidView.this), null, R.attr.progressBarStyleLarge));
                        MraidView.k(MraidView.this).setVisibility(0);
                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                        layoutParams2.addRule(13);
                        MraidView.k(MraidView.this).setLayoutParams(layoutParams2);
                        RelativeLayout relativeLayoutJ = MraidView.j(MraidView.this);
                        VideoView videoViewI = MraidView.i(MraidView.this);
                        if (videoViewI != null) {
                            relativeLayoutJ.addView(videoViewI);
                        }
                        RelativeLayout relativeLayoutJ2 = MraidView.j(MraidView.this);
                        ProgressBar progressBarK = MraidView.k(MraidView.this);
                        if (progressBarK != null) {
                            relativeLayoutJ2.addView(progressBarK);
                        }
                        activity.getWindow().addContentView(MraidView.j(MraidView.this), new ViewGroup.LayoutParams(-1, -1));
                        TapJoyThreadBridge.threadStart(new Thread(MraidView.this.new c()));
                        MraidView.this.setVisibility(8);
                        MraidView.i(MraidView.this).setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.tapjoy.mraid.view.MraidView.4.1
                            @Override // android.media.MediaPlayer.OnPreparedListener
                            public final void onPrepared(MediaPlayer mp) {
                                TapjoyLog.i("MRAIDView", "** ON PREPARED **");
                                TapjoyLog.i("MRAIDView", "isPlaying: " + mp.isPlaying());
                                if (!mp.isPlaying()) {
                                    mp.start();
                                }
                            }
                        });
                        MraidView.i(MraidView.this).setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.tapjoy.mraid.view.MraidView.4.2
                            @Override // android.media.MediaPlayer.OnCompletionListener
                            public final void onCompletion(MediaPlayer mp) {
                                TapjoyLog.i("MRAIDView", "** ON COMPLETION **");
                                MraidView.this.videoViewCleanup();
                            }
                        });
                        MraidView.i(MraidView.this).setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.tapjoy.mraid.view.MraidView.4.3
                            @Override // android.media.MediaPlayer.OnErrorListener
                            public final boolean onError(MediaPlayer mp, int what, int extra) {
                                TapjoyLog.i("MRAIDView", "** ON ERROR **");
                                MraidView.this.videoViewCleanup();
                                return false;
                            }
                        });
                        MraidView.i(MraidView.this).start();
                    }
                }
            }

            @Override // android.webkit.WebChromeClient
            public final void onHideCustomView() {
                super.onHideCustomView();
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                return MraidView.d(MraidView.this) != null ? MraidView.d(MraidView.this).onConsoleMessage(consoleMessage) : super.onConsoleMessage(consoleMessage);
            }
        };
        this.y = p1;
        initialize();
    }

    public void safedk_MraidView_setPlacementType_7afcb83edd578e9f9a32d23fae81b5cc(PLACEMENT_TYPE p0) {
        if (p0.equals(PLACEMENT_TYPE.INLINE) || p0.equals(PLACEMENT_TYPE.INTERSTITIAL)) {
            this.p = p0;
        } else {
            TapjoyLog.d("MRAIDView", "Incorrect placement type.");
        }
        if (p0.equals(PLACEMENT_TYPE.INLINE)) {
            if (this.v == null || !this.v.isAlive()) {
                this.v = new Thread(new b());
                TapJoyThreadBridge.threadStart(this.v);
            }
        }
    }

    public PLACEMENT_TYPE safedk_MraidView_getPlacementType_2b6dc2c7357e05fec8e8ec01e0ca3d99() {
        return this.p;
    }

    public void safedk_MraidView_createCloseImageButton_5f2a107ef0d54e0f4ed0088eecf9e159() {
        injectMraidJavaScript("window.mraidview.createCss();");
        TapjoyLog.d("MRAIDView", "Creating close button.");
    }

    public void safedk_MraidView_removeCloseImageButton_7918fa8dd03029bb8356789eefa10487() {
        injectMraidJavaScript("document.getElementById(\"closeButton\").style.visibility=\"hidden\";");
        TapjoyLog.d("MRAIDView", "Removing close button.");
        this.e = customCloseState.HIDDEN;
    }

    public void safedk_MraidView_showCloseImageButton_ddafdc27ce17b901fa48d1f0d56c0ace() {
        injectMraidJavaScript("document.getElementById(\"closeButton\").style.visibility=\"visible\";");
        TapjoyLog.d("MRAIDView", "Showing close button.");
        this.e = customCloseState.OPEN;
    }

    public customCloseState safedk_MraidView_getCloseButtonState_94f916cac06798d8afc328fd9fccebf5() {
        return this.e;
    }

    public boolean safedk_MraidView_isMraid_8430d48fdbc4f63b2adec483370e9b1b() {
        return this.f;
    }

    public void safedk_MraidView_setMaxSize_c3a9aa8c7acfed75f48e04cb5a6d3c01(int p0, int p1) {
        this.h.setMaxSize(p0, p1);
    }

    public void safedk_MraidView_injectMraidJavaScript_82887b987156132a323a6247bcd6472d(String p0) {
        if (p0 != null && this.f) {
            loadUrl("javascript:" + p0);
        }
    }

    public void safedk_MraidView_loadUrl_7b44dca287a0fd4b1f7ddeb2da7b1f27(final String p0) {
        ((Activity) this.y).runOnUiThread(new Runnable() { // from class: com.tapjoy.mraid.view.MraidView.1
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = 0;
                if (URLUtil.isValidUrl(p0)) {
                    if (p0.startsWith("javascript:")) {
                        if (Build.VERSION.SDK_INT >= 19) {
                            try {
                                MraidView.a(MraidView.this, p0.replaceFirst("javascript:", ""));
                                return;
                            } catch (Exception e) {
                                TapjoyLog.e("MRAIDView", "Exception in evaluateJavascript. Device not supported. " + e.toString());
                                return;
                            }
                        }
                        MraidView.b(MraidView.this, p0);
                        return;
                    }
                    TapJoyThreadBridge.asyncTaskExecute(new a(MraidView.this, b2), p0);
                    return;
                }
                MraidView.this.loadDataWithBaseURL(null, "<!DOCTYPE html PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\" \"http://www.w3.org/TR/html4/loose.dtd\"><html><head><meta http-equiv=\"Content-Type\" content=\"text/html; charset=ISO-8859-1\"><title>Connection not Established</title></head><h2>Connection Not Properly Established</h2><body></body></html>", AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
            }
        });
    }

    public void safedk_MraidView_loadUrlStandard_c843dac89d4c7bdcb8cd5b9714b550e6(String p0) {
        safedk_webview_MraidView_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(p0);
    }

    public boolean safedk_MraidView_hasMraidTag_610970a6da6f77a2f99b6ad1b6da10a3(String p0) {
        return Pattern.compile("<\\s*script[^>]+mraid\\.js").matcher(p0).find();
    }

    public void safedk_MraidView_loadDataWithBaseURL_18a68bef39641bff3c3124bf8f7a987b(String p0, String p1, String p2, String p3, String p4) {
        if (p1 != null) {
            StringBuffer stringBuffer = new StringBuffer();
            int iIndexOf = p1.indexOf("<html>");
            this.f = false;
            int iIndexOf2 = p1.indexOf("mraid.js");
            if (iIndexOf2 > 0 && hasMraidTag(p1)) {
                this.f = true;
                int i = iIndexOf2;
                while (true) {
                    if (i < 0) {
                        i = iIndexOf2;
                        break;
                    } else if (p1.substring(i, i + 7).equals("<script")) {
                        break;
                    } else {
                        i--;
                    }
                }
                for (int i2 = 0; i2 < p1.length(); i2++) {
                    if (p1.substring(iIndexOf2 + i2, iIndexOf2 + i2 + 2).equalsIgnoreCase("/>")) {
                        iIndexOf2 = iIndexOf2 + i2 + 2;
                        break;
                    } else {
                        if (p1.substring(iIndexOf2 + i2, iIndexOf2 + i2 + 9).equalsIgnoreCase("</script>")) {
                            iIndexOf2 = iIndexOf2 + i2 + 9;
                            break;
                        }
                    }
                }
                if (iIndexOf < 0) {
                    TapjoyLog.d("MRAIDView", "wrapping fragment");
                    stringBuffer.append("<html>");
                    stringBuffer.append("<head>");
                    stringBuffer.append("<meta name='viewport' content='user-scalable=no initial-scale=1.0' />");
                    stringBuffer.append("<title>Advertisement</title>");
                    stringBuffer.append("</head>");
                    stringBuffer.append("<body style=\"margin:0; padding:0; overflow:hidden; background-color:transparent;\">");
                    stringBuffer.append("<div align=\"center\"> ");
                    stringBuffer.append(p1.substring(0, i));
                    stringBuffer.append("<script type=text/javascript>");
                    String strCopyTextFromJarIntoString = (String) TapjoyUtil.getResource("mraid.js");
                    if (strCopyTextFromJarIntoString == null) {
                        strCopyTextFromJarIntoString = TapjoyUtil.copyTextFromJarIntoString("js/mraid.js", getContext());
                    }
                    stringBuffer.append(strCopyTextFromJarIntoString);
                    stringBuffer.append("</script>");
                    stringBuffer.append(p1.substring(iIndexOf2));
                } else {
                    int iIndexOf3 = p1.indexOf("<head>");
                    if (iIndexOf3 != -1) {
                        String strCopyTextFromJarIntoString2 = (String) TapjoyUtil.getResource("mraid.js");
                        if (strCopyTextFromJarIntoString2 == null) {
                            strCopyTextFromJarIntoString2 = TapjoyUtil.copyTextFromJarIntoString("js/mraid.js", getContext());
                        }
                        stringBuffer.append(p1.substring(0, iIndexOf3 + 6));
                        stringBuffer.append("<script type='text/javascript'>");
                        stringBuffer.append(strCopyTextFromJarIntoString2);
                        stringBuffer.append("</script>");
                        stringBuffer.append(p1.substring(iIndexOf3 + 6));
                    }
                }
                TapjoyLog.d("MRAIDView", "injected js/mraid.js");
            } else {
                stringBuffer.append(p1);
            }
            safedk_webview_MraidView_webviewLoadDataWithBaseURL_558df8468e7a3606a3ca6ea19e01a100(p0, stringBuffer.toString(), p2, p3, p4);
        }
    }

    public void safedk_MraidView_clearView_5af4b53b92c05d6cd6474c420b6bc110() {
        reset();
        super.clearView();
    }

    public void safedk_MraidView_reset_0ebc0a7137d5b7a52bcb89279c10683b() {
        invalidate();
        this.h.deleteOldAds();
        this.h.stopAllListeners();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (this.E) {
            layoutParams.height = this.n;
            layoutParams.width = this.o;
        }
        setVisibility(0);
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MraidView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/mraid/view/MraidView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.e = customCloseState.UNKNOWN;
        this.f = false;
        this.q = VIEW_STATE.DEFAULT;
        this.t = 0;
        this.u = 0;
        this.v = null;
        this.w = false;
        this.D = new Handler() { // from class: com.tapjoy.mraid.view.MraidView.2
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                Bundle data = msg.getData();
                switch (msg.what) {
                    case 1001:
                        switch (AnonymousClass6.a[MraidView.e(MraidView.this).ordinal()]) {
                            case 1:
                                if (MraidView.b(MraidView.this) != PLACEMENT_TYPE.INLINE) {
                                    MraidView.f(MraidView.this);
                                }
                                break;
                        }
                        break;
                    case PointerIconCompat.TYPE_HELP /* 1003 */:
                        MraidView.this.injectMraidJavaScript("window.mraidview.fireChangeEvent({ state: 'default' });");
                        MraidView.this.setVisibility(0);
                        break;
                    case PointerIconCompat.TYPE_CELL /* 1006 */:
                        MraidView.a(MraidView.this, VIEW_STATE.LEFT_BEHIND);
                        break;
                    case PointerIconCompat.TYPE_CROSSHAIR /* 1007 */:
                        MraidView.this.playVideoImpl(data);
                        break;
                    case PointerIconCompat.TYPE_TEXT /* 1008 */:
                        MraidView.this.playAudioImpl(data);
                        break;
                    case PointerIconCompat.TYPE_VERTICAL_TEXT /* 1009 */:
                        MraidView.this.injectMraidJavaScript("window.mraidview.fireErrorEvent(\"" + data.getString("message") + "\", \"" + data.getString("action") + "\")");
                        break;
                    case PointerIconCompat.TYPE_ALIAS /* 1010 */:
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) MraidView.this.getLayoutParams();
                        if (marginLayoutParams != null) {
                            MraidView.this.removeCloseImageButton();
                            marginLayoutParams.height = data.getInt("resize_height", marginLayoutParams.height);
                            marginLayoutParams.width = data.getInt("resize_width", marginLayoutParams.width);
                            String str = "window.mraidview.fireChangeEvent({ state: '" + MraidView.this.getState() + "', size: { width: " + ((int) (marginLayoutParams.width / MraidView.a(MraidView.this))) + ", height: " + ((int) (marginLayoutParams.height / MraidView.a(MraidView.this))) + "}});";
                            TapjoyLog.d("MRAIDView", "resize: injection: " + str);
                            MraidView.this.injectMraidJavaScript(str);
                            MraidView.this.requestLayout();
                            MraidView.c(MraidView.this, data.getString("resize_customClosePostition"));
                            if (MraidView.b(MraidView.this) != PLACEMENT_TYPE.INLINE && MraidView.c(MraidView.this) == customCloseState.OPEN) {
                                MraidView.this.showCloseImageButton();
                            }
                        }
                        if (MraidView.d(MraidView.this) != null) {
                            MraidView.d(MraidView.this).onResize();
                        }
                        break;
                }
                super.handleMessage(msg);
            }
        };
        this.a = new WebViewClient() { // from class: com.tapjoy.mraid.view.MraidView.3
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p4) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p4 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p4, com.safedk.android.utils.b.m);
                TapJoyCameraBridge.activityStartActivity(p0, p4);
            }

            public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p4) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p4);
            }

            public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p4) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p4);
            }

            public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p4) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p4);
            }

            @Override // android.webkit.WebViewClient
            public final void onLoadResource(WebView view, String url) {
                Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView$3;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                    super.onLoadResource(view, url);
                    return;
                }
                CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.b.m, view, url);
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView$3;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
                safedk_MraidView$3_onLoadResource_4b6360d016bf1cc0f9c0d4da2bc17f68(view, url);
                startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView$3;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView view, String url) {
                Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView$3;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                TapJoyNetworkBridge.webViewOnPageFinished(view, url);
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView$3;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                safedk_MraidView$3_onPageFinished_3d1c088b7f3962c956287cca5b167c50(view, url);
                startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView$3;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            }

            @Override // android.webkit.WebViewClient
            public final WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView$3;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                    return (WebResourceResponse) DexBridge.generateEmptyObject("Landroid/webkit/WebResourceResponse;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView$3;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                WebResourceResponse webResourceResponseSafedk_MraidView$3_shouldInterceptRequest_d9afe417be7a690abce3b0454980afaf = safedk_MraidView$3_shouldInterceptRequest_d9afe417be7a690abce3b0454980afaf(view, url);
                startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView$3;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                return CreativeInfoManager.onWebViewResponse(com.safedk.android.utils.b.m, url, webResourceResponseSafedk_MraidView$3_shouldInterceptRequest_d9afe417be7a690abce3b0454980afaf);
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView view, String url, Bitmap favicon) {
                if (MraidView.d(MraidView.this) != null) {
                    MraidView.d(MraidView.this).onPageStarted(view, url, favicon);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                if (MraidView.d(MraidView.this) != null) {
                    MraidView.d(MraidView.this).onReceivedError(view, errorCode, description, failingUrl);
                }
                TapjoyLog.d("MRAIDView", "error:" + description);
                super.onReceivedError(view, errorCode, description, failingUrl);
            }

            public void safedk_MraidView$3_onPageFinished_3d1c088b7f3962c956287cca5b167c50(WebView p0, String p4) {
                if (MraidView.d(MraidView.this) != null) {
                    MraidView.d(MraidView.this).onPageFinished(p0, p4);
                }
                MraidView.a(MraidView.this, (int) (MraidView.this.getHeight() / MraidView.a(MraidView.this)));
                MraidView.b(MraidView.this, (int) (MraidView.this.getWidth() / MraidView.a(MraidView.this)));
                MraidView.g(MraidView.this).init(MraidView.a(MraidView.this));
                MraidView.this.createCloseImageButton();
                if (MraidView.b(MraidView.this) == PLACEMENT_TYPE.INLINE) {
                    MraidView.this.removeCloseImageButton();
                }
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView view, String url) {
                boolean zShouldOverrideUrlLoading = true;
                TapjoyLog.d("MRAIDView", "shouldOverrideUrlLoading: " + url);
                if (MraidView.d(MraidView.this) != null && MraidView.d(MraidView.this).shouldOverrideUrlLoading(view, url)) {
                    return true;
                }
                Uri uri = Uri.parse(url);
                try {
                    if (url.startsWith("mraid")) {
                        zShouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
                    } else if (url.startsWith("tel:")) {
                        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(url));
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(MraidView.this.getContext(), intent);
                    } else if (url.startsWith("mailto:")) {
                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(url));
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent2, 268435456);
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(MraidView.this.getContext(), intent2);
                    } else {
                        Intent intent3 = new Intent();
                        safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent3, "android.intent.action.VIEW");
                        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent3, uri);
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent3, 268435456);
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(MraidView.this.getContext(), intent3);
                    }
                    return zShouldOverrideUrlLoading;
                } catch (Exception e) {
                    try {
                        Intent intent4 = new Intent();
                        safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent4, "android.intent.action.VIEW");
                        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent4, uri);
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent4, 268435456);
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(MraidView.this.getContext(), intent4);
                        return zShouldOverrideUrlLoading;
                    } catch (Exception e2) {
                        return false;
                    }
                }
            }

            public WebResourceResponse safedk_MraidView$3_shouldInterceptRequest_d9afe417be7a690abce3b0454980afaf(WebView p0, String p4) {
                if (TapjoyCache.getInstance() != null) {
                    TapjoyCachedAssetData cachedDataForURL = TapjoyCache.getInstance().getCachedDataForURL(p4);
                    if (cachedDataForURL == null) {
                        TapjoyLog.d("MRAIDView", "No cached data for " + p4);
                    } else {
                        WebResourceResponse webResourceResponseA = MraidView.a(cachedDataForURL);
                        if (webResourceResponseA != null) {
                            TapjoyLog.d("MRAIDView", "Reading request for " + p4 + " from cache -- localPath: " + cachedDataForURL.getLocalFilePath());
                            return webResourceResponseA;
                        }
                    }
                }
                return super.shouldInterceptRequest(p0, p4);
            }

            public void safedk_MraidView$3_onLoadResource_4b6360d016bf1cc0f9c0d4da2bc17f68(WebView p0, String p4) {
            }
        };
        this.b = new WebChromeClient() { // from class: com.tapjoy.mraid.view.MraidView.4
            @Override // android.webkit.WebChromeClient
            public final boolean onJsAlert(WebView view, String url, String message, JsResult result) {
                TapjoyLog.d("MRAIDView", message);
                return false;
            }

            @Override // android.webkit.WebChromeClient
            public final void onCloseWindow(WebView w) {
                super.onCloseWindow(w);
                MraidView.f(MraidView.this);
            }

            @Override // android.webkit.WebChromeClient
            public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
                TapjoyLog.d("MRAIDView", "-- onShowCustomView --");
                super.onShowCustomView(view, callback);
                MraidView.a(MraidView.this, callback);
                if (view instanceof FrameLayout) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if ((frameLayout.getFocusedChild() instanceof VideoView) && (MraidView.h(MraidView.this) instanceof Activity)) {
                        Activity activity = (Activity) MraidView.h(MraidView.this);
                        MraidView.a(MraidView.this, (VideoView) frameLayout.getFocusedChild());
                        frameLayout.removeView(MraidView.i(MraidView.this));
                        if (MraidView.j(MraidView.this) == null) {
                            MraidView.a(MraidView.this, new RelativeLayout(MraidView.h(MraidView.this)));
                            MraidView.j(MraidView.this).setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                            MraidView.j(MraidView.this).setBackgroundColor(-16777216);
                        }
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        layoutParams.addRule(13);
                        MraidView.i(MraidView.this).setLayoutParams(layoutParams);
                        MraidView.a(MraidView.this, new ProgressBar(MraidView.h(MraidView.this), null, R.attr.progressBarStyleLarge));
                        MraidView.k(MraidView.this).setVisibility(0);
                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                        layoutParams2.addRule(13);
                        MraidView.k(MraidView.this).setLayoutParams(layoutParams2);
                        RelativeLayout relativeLayoutJ = MraidView.j(MraidView.this);
                        VideoView videoViewI = MraidView.i(MraidView.this);
                        if (videoViewI != null) {
                            relativeLayoutJ.addView(videoViewI);
                        }
                        RelativeLayout relativeLayoutJ2 = MraidView.j(MraidView.this);
                        ProgressBar progressBarK = MraidView.k(MraidView.this);
                        if (progressBarK != null) {
                            relativeLayoutJ2.addView(progressBarK);
                        }
                        activity.getWindow().addContentView(MraidView.j(MraidView.this), new ViewGroup.LayoutParams(-1, -1));
                        TapJoyThreadBridge.threadStart(new Thread(MraidView.this.new c()));
                        MraidView.this.setVisibility(8);
                        MraidView.i(MraidView.this).setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.tapjoy.mraid.view.MraidView.4.1
                            @Override // android.media.MediaPlayer.OnPreparedListener
                            public final void onPrepared(MediaPlayer mp) {
                                TapjoyLog.i("MRAIDView", "** ON PREPARED **");
                                TapjoyLog.i("MRAIDView", "isPlaying: " + mp.isPlaying());
                                if (!mp.isPlaying()) {
                                    mp.start();
                                }
                            }
                        });
                        MraidView.i(MraidView.this).setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.tapjoy.mraid.view.MraidView.4.2
                            @Override // android.media.MediaPlayer.OnCompletionListener
                            public final void onCompletion(MediaPlayer mp) {
                                TapjoyLog.i("MRAIDView", "** ON COMPLETION **");
                                MraidView.this.videoViewCleanup();
                            }
                        });
                        MraidView.i(MraidView.this).setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.tapjoy.mraid.view.MraidView.4.3
                            @Override // android.media.MediaPlayer.OnErrorListener
                            public final boolean onError(MediaPlayer mp, int what, int extra) {
                                TapjoyLog.i("MRAIDView", "** ON ERROR **");
                                MraidView.this.videoViewCleanup();
                                return false;
                            }
                        });
                        MraidView.i(MraidView.this).start();
                    }
                }
            }

            @Override // android.webkit.WebChromeClient
            public final void onHideCustomView() {
                super.onHideCustomView();
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                return MraidView.d(MraidView.this) != null ? MraidView.d(MraidView.this).onConsoleMessage(consoleMessage) : super.onConsoleMessage(consoleMessage);
            }
        };
        initialize();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(p2, c);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize > 0 && dimensionPixelSize2 > 0) {
            this.h.setMaxSize(dimensionPixelSize, dimensionPixelSize2);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: com.tapjoy.mraid.view.MraidView$6, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/MraidView$6;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/mraid/view/MraidView$6;-><clinit>()V");
                safedk_MraidView$6_clinit_b5a00526c1a5a97f78e9c788aff735fd();
                startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/MraidView$6;-><clinit>()V");
            }
        }

        static void safedk_MraidView$6_clinit_b5a00526c1a5a97f78e9c788aff735fd() {
            a = new int[VIEW_STATE.values().length];
            try {
                a[VIEW_STATE.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
        }
    }

    private static WebResourceResponse safedk_MraidView_b_91b3fdf0b7b7921aee6d53da0fdee7b0(TapjoyCachedAssetData p0) {
        if (p0 == null) {
            return null;
        }
        try {
            return new WebResourceResponse(p0.getMimeType(), "UTF-8", TapJoyFilesBridge.fileInputStreamCtor(p0.getLocalFilePath()));
        } catch (FileNotFoundException e) {
            return null;
        }
    }

    public boolean safedk_MraidView_videoPlaying_fcdd09c17a18cf9f2b46655e6f38a275() {
        return this.A != null;
    }

    public void safedk_MraidView_videoViewCleanup_37ac74f5cf86efb92d1662e22f36ca54() {
        if (this.z != null) {
            ((ViewGroup) this.z.getParent()).removeView(this.z);
            this.z.setVisibility(8);
            this.z = null;
        }
        try {
            if (this.A != null) {
                this.A.stopPlayback();
            }
            if (this.B != null) {
                this.B.onCustomViewHidden();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.A = null;
        this.B = null;
        if (this != null) {
            setVisibility(0);
        }
        loadUrl("javascript:try{Tapjoy.AdUnit.dispatchEvent('videoend')}catch(e){}");
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void safedk_MraidView_initialize_b21ddbbd37bcd42c8d73a1c09814e4bc() {
        setPlacementType(PLACEMENT_TYPE.INTERSTITIAL);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        this.i = displayMetrics.density;
        this.g = false;
        this.h = new Utility(this, getContext());
        addJavascriptInterface(this.h, "MRAIDUtilityControllerBridge");
        setWebViewClient(this.a);
        setWebChromeClient(this.b);
        this.j = getContentViewHeight();
        if (getViewTreeObserver() != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this);
        }
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        this.t = windowManager.getDefaultDisplay().getWidth();
        this.u = windowManager.getDefaultDisplay().getHeight();
        if (getContext() instanceof Activity) {
            this.x = ((Activity) getContext()).getRequestedOrientation();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            while (!MraidView.l(MraidView.this)) {
                try {
                    Thread.sleep(250L);
                    MraidView.m(MraidView.this);
                } catch (Exception e) {
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = 0;
            while (MraidView.i(MraidView.this) != null && !MraidView.i(MraidView.this).isPlaying()) {
                try {
                    Thread.sleep(50L);
                    i += 50;
                    if (i >= 10000) {
                        break;
                    }
                } catch (Exception e) {
                }
            }
            ((Activity) MraidView.h(MraidView.this)).runOnUiThread(new Runnable() { // from class: com.tapjoy.mraid.view.MraidView.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (MraidView.k(MraidView.this) != null) {
                        MraidView.k(MraidView.this).setVisibility(8);
                    }
                    TapJoyThreadBridge.threadStart(new Thread(c.this.new a()));
                }
            });
        }

        class a implements Runnable {
            private boolean b = false;

            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                while (MraidView.i(MraidView.this) != null) {
                    try {
                        Thread.sleep(100L);
                        if (this.b != MraidView.i(MraidView.this).isPlaying()) {
                            this.b = MraidView.i(MraidView.this).isPlaying();
                            MraidView.this.loadUrl("javascript:try{Tapjoy.AdUnit.dispatchEvent('" + (this.b ? "videoplay" : "videopause") + "')}catch(e){}");
                        }
                    } catch (Exception e) {
                    }
                }
            }
        }
    }

    public void safedk_MraidView_addJavascriptObject_79081806f0cbdddfb07814baceb47af6(Object p0, String p1) {
        addJavascriptInterface(p0, p1);
    }

    private int safedk_MraidView_getContentViewHeight_7df71b312e455eb0b87432505ebd3db1() {
        View viewFindViewById = getRootView().findViewById(R.id.content);
        if (viewFindViewById != null) {
            return viewFindViewById.getHeight();
        }
        return -1;
    }

    public VIEW_STATE safedk_MraidView_getViewState_f162ccd5144f785a649cd909f2e1f352() {
        return this.q;
    }

    public String safedk_MraidView_getState_53f4a9acf35f22ab58adec7d1c258325() {
        return this.q.toString().toLowerCase();
    }

    public void safedk_MraidView_resizeOrientation_99a56886e5f08acfc0d2530964ea3785(int p0, int p1, String p2, boolean p3) {
        this.t = p0;
        this.u = p1;
        TapjoyLog.d("MRAIDView", "resizeOrientation to dimensions: " + p0 + "x" + p1);
        Message messageObtainMessage = this.D.obtainMessage(PointerIconCompat.TYPE_ALIAS);
        Bundle bundle = new Bundle();
        bundle.putInt("resize_width", p0);
        bundle.putInt("resize_height", p1);
        bundle.putBoolean("resize_allowOffScreen", p3);
        bundle.putString("resize_customClosePostition", p2);
        messageObtainMessage.setData(bundle);
        this.D.sendMessage(messageObtainMessage);
    }

    public void safedk_MraidView_close_c26477cadd06757e20d85e6aad4ccc7d() {
        this.D.sendEmptyMessage(1001);
    }

    public void safedk_MraidView_show_ad3648aa8e4ec235276a64851fd87111() {
        this.D.sendEmptyMessage(PointerIconCompat.TYPE_HELP);
    }

    public ConnectivityManager safedk_MraidView_getConnectivityManager_2db9296d3899373b65fb2c4db14baf0a() {
        return (ConnectivityManager) getContext().getSystemService("connectivity");
    }

    public void safedk_MraidView_open_b4e995384da43733ce483dc0ab5d23ba(String p0, boolean p1, boolean p2, boolean p3) {
        boolean z;
        String str = null;
        if (a(p0)) {
            str = p0;
            z = true;
        } else {
            TapjoyHttpURLResponse redirectFromURL = new TapjoyURLConnection().getRedirectFromURL(p0);
            TapjoyLog.i("MRAIDView", "redirect: " + redirectFromURL.redirectURL + ", " + redirectFromURL.statusCode);
            if (redirectFromURL == null || redirectFromURL.redirectURL == null || redirectFromURL.redirectURL.length() <= 0 || !a(redirectFromURL.redirectURL)) {
                z = false;
            } else {
                str = redirectFromURL.redirectURL;
                z = true;
            }
        }
        if (!z) {
            TapjoyLog.d("MRAIDView", "Mraid Browser open:" + p0);
            Intent intent = new Intent(getContext(), (Class<?>) Browser.class);
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "extra_url", p0);
            safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, Browser.SHOW_BACK_EXTRA, p1);
            safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, Browser.SHOW_FORWARD_EXTRA, p2);
            safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, Browser.SHOW_REFRESH_EXTRA, p3);
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getContext(), intent);
            return;
        }
        Abstract.Dimensions dimensions = new Abstract.Dimensions();
        dimensions.x = 0;
        dimensions.y = 0;
        dimensions.width = getWidth();
        dimensions.height = getHeight();
        playVideo(str, false, true, true, false, dimensions, "fullscreen", Abstract.EXIT);
    }

    private static boolean safedk_MraidView_a_94d98dbb894fc0d46e3703d5e13323c7(String p0) {
        for (String str : d) {
            if (p0.endsWith(str)) {
                return true;
            }
        }
        return false;
    }

    public void safedk_MraidView_setOrientationProperties_fd3ded39e38fee4841d47ab255cdc10d(boolean p0, String p1) {
        int i;
        if (p0) {
            i = -1;
        } else {
            i = p1.equals("landscape") ? 0 : 1;
        }
        ((Activity) getContext()).setRequestedOrientation(i);
    }

    public void safedk_MraidView_openMap_d405b1defbd3f61c328c815c3552f0d2(String p0, boolean p1) {
        TapjoyLog.d("MRAIDView", "Opening Map Url " + p0);
        String p2 = Utils.convert(p0.trim());
        if (p1) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(p2));
                safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getContext(), intent);
            } catch (ActivityNotFoundException e) {
                e.printStackTrace();
            }
        }
    }

    public void safedk_MraidView_playAudioImpl_0de8fcd4cb4f7ca492d94552802907d8(Bundle p0) {
        Abstract.PlayerProperties playerProperties = (Abstract.PlayerProperties) p0.getParcelable(PLAYER_PROPERTIES);
        String string = p0.getString(EXPAND_URL);
        MraidPlayer player = getPlayer();
        player.setPlayData(playerProperties, string);
        player.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (player != null) {
            viewGroup.addView(player);
        }
        player.playAudio();
    }

    public void safedk_MraidView_playAudio_0acef4b2686e669f3f5be3e9263f3045(String p0, boolean p1, boolean p2, boolean p3, boolean p4, String p5, String p6) {
        Abstract.PlayerProperties playerProperties = new Abstract.PlayerProperties();
        playerProperties.setProperties(false, p1, p2, p4, p3, p5, p6);
        Bundle bundle = new Bundle();
        bundle.putString("action", Action.PLAY_AUDIO.toString());
        bundle.putString(EXPAND_URL, p0);
        bundle.putParcelable(PLAYER_PROPERTIES, playerProperties);
        if (playerProperties.isFullScreen()) {
            try {
                Intent intent = new Intent(getContext(), (Class<?>) ActionHandler.class);
                safedk_Intent_putExtras_42642d73f7d46c78fd467aa967dca426(intent, bundle);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getContext(), intent);
                return;
            } catch (ActivityNotFoundException e) {
                e.printStackTrace();
                return;
            }
        }
        Message messageObtainMessage = this.D.obtainMessage(PointerIconCompat.TYPE_TEXT);
        messageObtainMessage.setData(bundle);
        this.D.sendMessage(messageObtainMessage);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0065  */
    public void safedk_MraidView_playVideoImpl_86795e5a54a15492f22f293f335216b8(Bundle p0) {
        Abstract.PlayerProperties playerProperties = (Abstract.PlayerProperties) p0.getParcelable(PLAYER_PROPERTIES);
        Abstract.Dimensions dimensions = (Abstract.Dimensions) p0.getParcelable(DIMENSIONS);
        String string = p0.getString(EXPAND_URL);
        MraidPlayer player = getPlayer();
        player.setPlayData(playerProperties, string);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensions.width, dimensions.height);
        layoutParams.topMargin = dimensions.x;
        layoutParams.leftMargin = dimensions.y;
        player.setLayoutParams(layoutParams);
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setId(101);
        frameLayout.setPadding(dimensions.x, dimensions.y, 0, 0);
        FrameLayout frameLayout2 = (FrameLayout) getRootView().findViewById(R.id.content);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        if (frameLayout != null) {
            frameLayout2.addView(frameLayout, layoutParams2);
            if (player != null) {
                frameLayout.addView(player);
            }
        } else {
            frameLayout.addView(player);
        }
        setVisibility(4);
        player.setListener(new Player() { // from class: com.tapjoy.mraid.view.MraidView.5
            @Override // com.tapjoy.mraid.listener.Player
            public final void onPrepared() {
            }

            @Override // com.tapjoy.mraid.listener.Player
            public final void onError() {
                onComplete();
            }

            @Override // com.tapjoy.mraid.listener.Player
            public final void onComplete() {
                FrameLayout frameLayout3 = (FrameLayout) MraidView.this.getRootView().findViewById(101);
                ((ViewGroup) frameLayout3.getParent()).removeView(frameLayout3);
                MraidView.this.setVisibility(0);
            }
        });
        player.playVideo();
    }

    public void safedk_MraidView_playVideo_fa877f809f98e85faa274464fbcb26fe(String p0, boolean p1, boolean p2, boolean p3, boolean p4, Abstract.Dimensions p5, String p6, String p7) {
        Message messageObtainMessage = this.D.obtainMessage(PointerIconCompat.TYPE_CROSSHAIR);
        Abstract.PlayerProperties playerProperties = new Abstract.PlayerProperties();
        playerProperties.setProperties(p1, p2, p3, false, p4, p6, p7);
        Bundle bundle = new Bundle();
        bundle.putString(EXPAND_URL, p0);
        bundle.putString("action", Action.PLAY_VIDEO.toString());
        bundle.putParcelable(PLAYER_PROPERTIES, playerProperties);
        if (p5 != null) {
            bundle.putParcelable(DIMENSIONS, p5);
        }
        if (playerProperties.isFullScreen()) {
            try {
                Intent intent = new Intent(getContext(), (Class<?>) ActionHandler.class);
                safedk_Intent_putExtras_42642d73f7d46c78fd467aa967dca426(intent, bundle);
                safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getContext(), intent);
                return;
            } catch (ActivityNotFoundException e) {
                e.printStackTrace();
                return;
            }
        }
        if (p5 != null) {
            messageObtainMessage.setData(bundle);
            this.D.sendMessage(messageObtainMessage);
        }
    }

    public boolean safedk_MraidView_isPageFinished_946abfd80584cce2fc297f7d810da206() {
        return this.g;
    }

    public void safedk_MraidView_onGlobalLayout_691722b23fd524f6b0df2651029f5441() {
        boolean z = this.k;
        if (!this.k && this.j >= 0 && getContentViewHeight() >= 0 && this.j != getContentViewHeight()) {
            z = true;
            injectMraidJavaScript("window.mraidview.fireChangeEvent({ keyboardState: true});");
        }
        if (this.k && this.j >= 0 && getContentViewHeight() >= 0 && this.j == getContentViewHeight()) {
            z = false;
            injectMraidJavaScript("window.mraidview.fireChangeEvent({ keyboardState: false});");
        }
        if (this.j < 0) {
            this.j = getContentViewHeight();
        }
        this.k = z;
    }

    public String safedk_MraidView_getSize_c43558d3ae4c6885b7532550a756af92() {
        return "{ width: " + ((int) Math.ceil(getWidth() / this.i)) + ", height: " + ((int) Math.ceil(getHeight() / this.i)) + "}";
    }

    protected void safedk_MraidView_onAttachedToWindow_aca2849cae132bdd743302ab4c55f758() {
        if (!this.E) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            this.n = layoutParams.height;
            this.o = layoutParams.width;
            this.E = true;
        }
        this.w = false;
        if (this.v == null || !this.v.isAlive()) {
            this.v = new Thread(new b());
            TapJoyThreadBridge.threadStart(this.v);
        }
        super.onAttachedToWindow();
    }

    public WebBackForwardList safedk_MraidView_saveState_3b83ecf2d8e0004ad9cf7cc9d7617815(Bundle p0) {
        return super.saveState(p0);
    }

    public WebBackForwardList safedk_MraidView_restoreState_7cdc64a481fea6599642b43a4e538751(Bundle p0) {
        return super.restoreState(p0);
    }

    public void safedk_MraidView_raiseError_6d1ed3a4da4168b63b982eb7cdc51e46(String p0, String p1) {
        Message messageObtainMessage = this.D.obtainMessage(PointerIconCompat.TYPE_VERTICAL_TEXT);
        Bundle bundle = new Bundle();
        bundle.putString("message", p0);
        bundle.putString("action", p1);
        messageObtainMessage.setData(bundle);
        this.D.sendMessage(messageObtainMessage);
    }

    protected void safedk_MraidView_onDetachedFromWindow_52082b1afa89a990d79fbd8f073d0156() {
        this.w = true;
        this.h.stopAllListeners();
        try {
            if (this.A != null) {
                this.A.stopPlayback();
            }
            if (this.B != null) {
                this.B.onCustomViewHidden();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onDetachedFromWindow();
    }

    MraidPlayer safedk_MraidView_getPlayer_c3eb9d53684f08b1b552173d207f1eb6() {
        if (s != null) {
            s.releasePlayer();
        }
        MraidPlayer mraidPlayer = new MraidPlayer(getContext());
        s = mraidPlayer;
        return mraidPlayer;
    }

    /* JADX INFO: loaded from: classes3.dex */
    class a extends AsyncTask {
        TapjoyHttpURLResponse a;
        TapjoyURLConnection b;
        String c;

        private a() {
        }

        /* synthetic */ a(MraidView mraidView, byte b) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(String... strArr) {
            this.c = strArr[0];
            try {
                this.b = new TapjoyURLConnection();
                this.a = this.b.getResponseFromURL(this.c);
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override // android.os.AsyncTask
        protected final /* synthetic */ void onPostExecute(Object obj) {
            try {
                if (this.a.statusCode == 0 || this.a.response == null) {
                    TapjoyLog.e("MRAIDView", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.NETWORK_ERROR, "Connection not properly established"));
                    if (MraidView.d(MraidView.this) != null) {
                        MraidView.d(MraidView.this).onReceivedError(MraidView.this, 0, "Connection not properly established", this.c);
                    }
                } else if (this.a.statusCode == 302 && this.a.redirectURL != null && this.a.redirectURL.length() > 0) {
                    TapjoyLog.i("MRAIDView", "302 redirectURL detected: " + this.a.redirectURL);
                    MraidView.this.loadUrlStandard(this.a.redirectURL);
                } else {
                    MraidView.this.loadDataWithBaseURL(this.c, this.a.response, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, this.c);
                }
            } catch (Exception e) {
                TapjoyLog.w("MRAIDView", "error in loadURL " + e);
                e.printStackTrace();
            }
        }
    }

    public void safedk_MraidView_setContext_343fd95e511fcc0f2e0e0e6d3c1f7ced(Context p0) {
        this.y = p0;
    }

    static void safedk_MraidView_c_2b2fcf6e4e451da7f0645b06a3c95350(MraidView p0, String p1) {
        if (p1 != null) {
            String str = null;
            if (p1.equals(Constants.ForceClosePosition.TOP_RIGHT)) {
                str = "document.getElementById(\"closeButton\").style.right = 1;document.getElementById(\"closeButton\").style.top = 1;document.getElementById(\"closeButton\").style.bottom = mraid.getSize().height -36;document.getElementById(\"closeButton\").style.left = mraid.getSize().width -36";
            } else if (p1.equals("top-center")) {
                str = "document.getElementById(\"closeButton\").style.right = mraid.getSize().width/2 - 18;document.getElementById(\"closeButton\").style.top = 1;document.getElementById(\"closeButton\").style.bottom = mraid.getSize().height -36;document.getElementById(\"closeButton\").style.left = mraid.getSize().width/2 -18";
            } else if (p1.equals(Constants.ForceClosePosition.TOP_LEFT)) {
                str = "document.getElementById(\"closeButton\").style.right = mraid.getSize().width -36;document.getElementById(\"closeButton\").style.top = 1;document.getElementById(\"closeButton\").style.bottom = mraid.getSize().height -36;document.getElementById(\"closeButton\").style.left = 1";
            } else if (p1.equals(TtmlNode.CENTER)) {
                str = "document.getElementById(\"closeButton\").style.right = mraid.getSize().width/2 - 18;document.getElementById(\"closeButton\").style.top = mraid.getSize().height/2 -18;document.getElementById(\"closeButton\").style.bottom = mraid.getSize().height/2 -18;document.getElementById(\"closeButton\").style.left = mraid.getSize().width/2 -18";
            } else if (p1.equals(Constants.ForceClosePosition.BOTTOM_RIGHT)) {
                str = "document.getElementById(\"closeButton\").style.right = 1;document.getElementById(\"closeButton\").style.top = mraid.getSize().height -36;document.getElementById(\"closeButton\").style.bottom = 1;document.getElementById(\"closeButton\").style.left = mraid.getSize().width -36";
            } else if (p1.equals(Constants.ForceClosePosition.BOTTOM_LEFT)) {
                str = "document.getElementById(\"closeButton\").style.left = 1;document.getElementById(\"closeButton\").style.bottom = 1;document.getElementById(\"closeButton\").style.right = mraid.getSize().width -36;document.getElementById(\"closeButton\").style.top = mraid.getSize().height-36;";
            } else if (p1.equals("bottom-center")) {
                str = "document.getElementById(\"closeButton\").style.bottom = 1;document.getElementById(\"closeButton\").style.right = mraid.getSize().width -36document.getElementById(\"closeButton\").style.right = mraid.getSize().width/2 -18;document.getElementById(\"closeButton\").style.top = mraid.getSize().height-36;";
            }
            if (str != null) {
                p0.injectMraidJavaScript(str);
            } else {
                TapjoyLog.d("MRAIDView", "Reposition of close button failed.");
            }
        }
    }

    static void safedk_MraidView_f_c315a15cbb545c9df431693e7affa8c1(MraidView p0) {
        try {
            if (p0.r != null) {
                p0.r.onClose();
            }
            ((ViewGroup) p0.getParent()).removeView(p0);
        } catch (Exception e) {
        }
    }

    static void safedk_MraidView_m_cd9d231680f690efa739fc8e8b9861e3(MraidView p0) {
        WindowManager windowManager = (WindowManager) p0.getContext().getSystemService("window");
        int width = windowManager.getDefaultDisplay().getWidth();
        int height = windowManager.getDefaultDisplay().getHeight();
        if ((width == p0.t && height == p0.u) || p0.getPlacementType() != PLACEMENT_TYPE.INTERSTITIAL) {
            return;
        }
        p0.resizeOrientation(width, height, Constants.ForceClosePosition.TOP_RIGHT, true);
    }
}
