package com.inmobi.rendering;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.CalendarContract;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.chartboost.sdk.CBLocation;
import com.facebook.ads.AudienceNetworkActivity;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.inmobi.ads.AdContainer;
import com.inmobi.ads.NativeTracker;
import com.inmobi.ads.NativeVideoWrapper;
import com.inmobi.ads.ba;
import com.inmobi.ads.bb;
import com.inmobi.ads.bm;
import com.inmobi.ads.bn;
import com.inmobi.ads.bw;
import com.inmobi.ads.bx;
import com.inmobi.ads.m;
import com.inmobi.ads.q;
import com.inmobi.ads.z;
import com.inmobi.rendering.mraid.MraidMediaProcessor;
import com.inmobi.rendering.mraid.d;
import com.inmobi.rendering.mraid.e;
import com.inmobi.rendering.mraid.f;
import com.inmobi.rendering.mraid.g;
import com.inmobi.rendering.mraid.h;
import com.inmobi.rendering.mraid.i;
import com.inmobi.signals.o;
import com.integralads.avid.library.inmobi.session.AbstractAvidAdSession;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.mopub.common.Constants;
import com.mopub.mraid.MraidNativeCommandHandler;
import com.my.target.ab;
import com.outfit7.funnetworks.util.RESTClient;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.events.NetworkStatsEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiNetworkBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import com.tapjoy.TJAdUnitConstants;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.util.ResourceUtils;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"SetJavaScriptEnabled", "ViewConstructor", "ClickableViewAccessibility"})
public final class RenderView extends WebView implements AdContainer, b {
    public static final a a = null;
    private static final String x = null;
    private boolean A;
    private WeakReference<ViewGroup> B;
    private c C;
    private com.inmobi.ads.b D;
    private List<String> E;
    private boolean F;
    private com.inmobi.rendering.mraid.b G;
    private h H;
    private g I;
    private JSONObject J;
    private JSONObject K;
    private boolean L;
    private boolean M;
    private final Object N;
    private final Object O;
    private boolean P;
    private View Q;
    private WebChromeClient.CustomViewCallback R;
    private int S;
    private boolean T;
    private String U;
    private AdContainer V;
    private m W;

    @Nullable
    private Set<bm> aa;
    private bw ab;
    private final AdContainer.a ac;
    private final WebViewClient ad;
    private final WebChromeClient ae;
    WeakReference<Activity> b;
    a c;
    String d;
    AdContainer.RenderingProperties e;
    com.inmobi.rendering.mraid.c f;
    f g;
    MraidMediaProcessor h;
    i i;
    public boolean j;
    boolean k;
    boolean l;
    public boolean m;
    boolean n;
    boolean o;
    boolean p;
    boolean q;
    String r;
    public AtomicBoolean s;
    boolean t;
    com.inmobi.rendering.a u;
    public boolean v;
    final com.inmobi.ads.cache.f w;
    private RenderView y;

    @Nullable
    private WeakReference<Activity> z;

    public interface a {
        void a(RenderView renderView);

        void a(HashMap<Object, Object> map);

        void b(RenderView renderView);

        void b(String str, String str2, Map<String, Object> map);

        void b(HashMap<Object, Object> map);

        void c(RenderView renderView);

        void d(RenderView renderView);

        void s();

        void u();

        void w();

        void x();
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;-><clinit>()V");
            safedk_RenderView_clinit_5ecbb0716d11d38df7f1c76fd9b58fc7();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RenderView(Context context, AdContainer.RenderingProperties renderingProperties, @Nullable Set<bm> set, @Nullable String str) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;-><init>(Landroid/content/Context;Lcom/inmobi/ads/AdContainer$RenderingProperties;Ljava/util/Set;Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, renderingProperties, set, str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;-><init>(Landroid/content/Context;Lcom/inmobi/ads/AdContainer$RenderingProperties;Ljava/util/Set;Ljava/lang/String;)V");
    }

    static /* synthetic */ View a(RenderView renderView, View view) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;Landroid/view/View;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;Landroid/view/View;)Landroid/view/View;");
        View viewSafedk_RenderView_a_a0c814fb825eb1e63ae210d54e31cb64 = safedk_RenderView_a_a0c814fb825eb1e63ae210d54e31cb64(renderView, view);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;Landroid/view/View;)Landroid/view/View;");
        return viewSafedk_RenderView_a_a0c814fb825eb1e63ae210d54e31cb64;
    }

    static /* synthetic */ WebChromeClient.CustomViewCallback a(RenderView renderView, WebChromeClient.CustomViewCallback customViewCallback) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;Landroid/webkit/WebChromeClient$CustomViewCallback;)Landroid/webkit/WebChromeClient$CustomViewCallback;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (WebChromeClient.CustomViewCallback) DexBridge.generateEmptyObject("Landroid/webkit/WebChromeClient$CustomViewCallback;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;Landroid/webkit/WebChromeClient$CustomViewCallback;)Landroid/webkit/WebChromeClient$CustomViewCallback;");
        WebChromeClient.CustomViewCallback customViewCallbackSafedk_RenderView_a_16a5650245ea41807ef491d0eade86fb = safedk_RenderView_a_16a5650245ea41807ef491d0eade86fb(renderView, customViewCallback);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;Landroid/webkit/WebChromeClient$CustomViewCallback;)Landroid/webkit/WebChromeClient$CustomViewCallback;");
        return customViewCallbackSafedk_RenderView_a_16a5650245ea41807ef491d0eade86fb;
    }

    static /* synthetic */ AtomicBoolean a(RenderView renderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (AtomicBoolean) DexBridge.generateEmptyObject("Ljava/util/concurrent/atomic/AtomicBoolean;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        AtomicBoolean atomicBooleanSafedk_RenderView_a_30ccdb4c2d988f8e7e38c5f9866f9059 = safedk_RenderView_a_30ccdb4c2d988f8e7e38c5f9866f9059(renderView);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        return atomicBooleanSafedk_RenderView_a_30ccdb4c2d988f8e7e38c5f9866f9059;
    }

    static /* synthetic */ void a(RenderView renderView, String str) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;Ljava/lang/String;)V");
            safedk_RenderView_a_de8c369f1389c76e186b79321c2a0461(renderView, str);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;Ljava/lang/String;)V");
        }
    }

    static /* synthetic */ boolean a(RenderView renderView, JsResult jsResult) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;Landroid/webkit/JsResult;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;Landroid/webkit/JsResult;)Z");
        boolean zSafedk_RenderView_a_e946252cd64be080dfd4291a5ab29507 = safedk_RenderView_a_e946252cd64be080dfd4291a5ab29507(renderView, jsResult);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;Landroid/webkit/JsResult;)Z");
        return zSafedk_RenderView_a_e946252cd64be080dfd4291a5ab29507;
    }

    static /* synthetic */ boolean a(RenderView renderView, boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;Z)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;Z)Z");
        boolean zSafedk_RenderView_a_b43880e59d5dbc0aaacd0b1a8746f7f0 = safedk_RenderView_a_b43880e59d5dbc0aaacd0b1a8746f7f0(renderView, z);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView;Z)Z");
        return zSafedk_RenderView_a_b43880e59d5dbc0aaacd0b1a8746f7f0;
    }

    static /* synthetic */ a b(RenderView renderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->b(Lcom/inmobi/rendering/RenderView;)Lcom/inmobi/rendering/RenderView$a;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->b(Lcom/inmobi/rendering/RenderView;)Lcom/inmobi/rendering/RenderView$a;");
        a aVarSafedk_RenderView_b_753da81e67cda82bc2ae9637b46b0933 = safedk_RenderView_b_753da81e67cda82bc2ae9637b46b0933(renderView);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->b(Lcom/inmobi/rendering/RenderView;)Lcom/inmobi/rendering/RenderView$a;");
        return aVarSafedk_RenderView_b_753da81e67cda82bc2ae9637b46b0933;
    }

    static /* synthetic */ void b(RenderView renderView, String str) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->b(Lcom/inmobi/rendering/RenderView;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->b(Lcom/inmobi/rendering/RenderView;Ljava/lang/String;)V");
            safedk_RenderView_b_dfd2a82a8a36ec0688559fea90c6169e(renderView, str);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->b(Lcom/inmobi/rendering/RenderView;Ljava/lang/String;)V");
        }
    }

    static /* synthetic */ AdContainer.RenderingProperties c(RenderView renderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->c(Lcom/inmobi/rendering/RenderView;)Lcom/inmobi/ads/AdContainer$RenderingProperties;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->c(Lcom/inmobi/rendering/RenderView;)Lcom/inmobi/ads/AdContainer$RenderingProperties;");
        AdContainer.RenderingProperties renderingPropertiesSafedk_RenderView_c_5a84702b7105a32044b4849ee7ff7309 = safedk_RenderView_c_5a84702b7105a32044b4849ee7ff7309(renderView);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->c(Lcom/inmobi/rendering/RenderView;)Lcom/inmobi/ads/AdContainer$RenderingProperties;");
        return renderingPropertiesSafedk_RenderView_c_5a84702b7105a32044b4849ee7ff7309;
    }

    private void c(boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->c(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->c(Z)V");
            safedk_RenderView_c_3a7ecb3b4c2066fb70b301ea17a7c8db(z);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->c(Z)V");
        }
    }

    static /* synthetic */ RenderView d(RenderView renderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->d(Lcom/inmobi/rendering/RenderView;)Lcom/inmobi/rendering/RenderView;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (RenderView) DexBridge.generateEmptyObject("Lcom/inmobi/rendering/RenderView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->d(Lcom/inmobi/rendering/RenderView;)Lcom/inmobi/rendering/RenderView;");
        RenderView renderViewSafedk_RenderView_d_524dd6818af300de7f102d44227ab2c4 = safedk_RenderView_d_524dd6818af300de7f102d44227ab2c4(renderView);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->d(Lcom/inmobi/rendering/RenderView;)Lcom/inmobi/rendering/RenderView;");
        return renderViewSafedk_RenderView_d_524dd6818af300de7f102d44227ab2c4;
    }

    public static void d() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->d()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->d()V");
            safedk_RenderView_d_2f50dbac2bc1b69b0facb7c4b7f25b50();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->d()V");
        }
    }

    private void d(boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->d(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->d(Z)V");
            safedk_RenderView_d_f77497134a7842c02f6773c6e8340c37(z);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->d(Z)V");
        }
    }

    private static String e(String str) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->e(Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->e(Ljava/lang/String;)Ljava/lang/String;");
        String strSafedk_RenderView_e_f37ef8d1077ddf99c91cd6386ff6d647 = safedk_RenderView_e_f37ef8d1077ddf99c91cd6386ff6d647(str);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->e(Ljava/lang/String;)Ljava/lang/String;");
        return strSafedk_RenderView_e_f37ef8d1077ddf99c91cd6386ff6d647;
    }

    static void e() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->e()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->e()V");
            safedk_RenderView_e_9d2ea5a558d292820ed36c77183e43bc();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->e()V");
        }
    }

    static /* synthetic */ boolean e(RenderView renderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->e(Lcom/inmobi/rendering/RenderView;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->e(Lcom/inmobi/rendering/RenderView;)Z");
        boolean zSafedk_RenderView_e_c842a17de589a5ae0690b2b75036f7ff = safedk_RenderView_e_c842a17de589a5ae0690b2b75036f7ff(renderView);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->e(Lcom/inmobi/rendering/RenderView;)Z");
        return zSafedk_RenderView_e_c842a17de589a5ae0690b2b75036f7ff;
    }

    static /* synthetic */ String f(RenderView renderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->f(Lcom/inmobi/rendering/RenderView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->f(Lcom/inmobi/rendering/RenderView;)Ljava/lang/String;");
        String strSafedk_RenderView_f_addaba357149291cef8e246e618d9e87 = safedk_RenderView_f_addaba357149291cef8e246e618d9e87(renderView);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->f(Lcom/inmobi/rendering/RenderView;)Ljava/lang/String;");
        return strSafedk_RenderView_f_addaba357149291cef8e246e618d9e87;
    }

    static void f() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->f()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->f()V");
            safedk_RenderView_f_c1c440cc5bee25545841e2f689f698e2();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->f()V");
        }
    }

    static /* synthetic */ String g() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->g()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->g()Ljava/lang/String;");
        String strSafedk_RenderView_g_e002925b7dd6d92d472cef311021177a = safedk_RenderView_g_e002925b7dd6d92d472cef311021177a();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->g()Ljava/lang/String;");
        return strSafedk_RenderView_g_e002925b7dd6d92d472cef311021177a;
    }

    static /* synthetic */ boolean g(RenderView renderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->g(Lcom/inmobi/rendering/RenderView;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->g(Lcom/inmobi/rendering/RenderView;)Z");
        boolean zSafedk_RenderView_g_913590d2ae9509b62f1bd704299dca39 = safedk_RenderView_g_913590d2ae9509b62f1bd704299dca39(renderView);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->g(Lcom/inmobi/rendering/RenderView;)Z");
        return zSafedk_RenderView_g_913590d2ae9509b62f1bd704299dca39;
    }

    private void h() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->h()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->h()V");
            safedk_RenderView_h_4d3f63f6eb8513fac3a401a0eab0976e();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->h()V");
        }
    }

    static /* synthetic */ boolean h(RenderView renderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->h(Lcom/inmobi/rendering/RenderView;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->h(Lcom/inmobi/rendering/RenderView;)Z");
        boolean zSafedk_RenderView_h_1a3be3f72a75144f299690357e6000f6 = safedk_RenderView_h_1a3be3f72a75144f299690357e6000f6(renderView);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->h(Lcom/inmobi/rendering/RenderView;)Z");
        return zSafedk_RenderView_h_1a3be3f72a75144f299690357e6000f6;
    }

    private void i() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->i()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->i()V");
            safedk_RenderView_i_22a74ee714876032ca8969bd6b9aae2e();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->i()V");
        }
    }

    static /* synthetic */ void i(RenderView renderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->i(Lcom/inmobi/rendering/RenderView;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->i(Lcom/inmobi/rendering/RenderView;)V");
            safedk_RenderView_i_9b9339d5cfbf309adf4d0a6c57f80c99(renderView);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->i(Lcom/inmobi/rendering/RenderView;)V");
        }
    }

    static /* synthetic */ List j(RenderView renderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->j(Lcom/inmobi/rendering/RenderView;)Ljava/util/List;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->j(Lcom/inmobi/rendering/RenderView;)Ljava/util/List;");
        List listSafedk_RenderView_j_53cf2767abfc6e819603d90c51f38faf = safedk_RenderView_j_53cf2767abfc6e819603d90c51f38faf(renderView);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->j(Lcom/inmobi/rendering/RenderView;)Ljava/util/List;");
        return listSafedk_RenderView_j_53cf2767abfc6e819603d90c51f38faf;
    }

    static /* synthetic */ boolean k(RenderView renderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->k(Lcom/inmobi/rendering/RenderView;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->k(Lcom/inmobi/rendering/RenderView;)Z");
        boolean zSafedk_RenderView_k_38898571aa11953a7be4ac91cb59e91a = safedk_RenderView_k_38898571aa11953a7be4ac91cb59e91a(renderView);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->k(Lcom/inmobi/rendering/RenderView;)Z");
        return zSafedk_RenderView_k_38898571aa11953a7be4ac91cb59e91a;
    }

    static /* synthetic */ void l(RenderView renderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->l(Lcom/inmobi/rendering/RenderView;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->l(Lcom/inmobi/rendering/RenderView;)V");
            safedk_RenderView_l_0186f1520ebcc4ed8270eded786a717f(renderView);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->l(Lcom/inmobi/rendering/RenderView;)V");
        }
    }

    static /* synthetic */ WeakReference m(RenderView renderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->m(Lcom/inmobi/rendering/RenderView;)Ljava/lang/ref/WeakReference;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (WeakReference) DexBridge.generateEmptyObject("Ljava/lang/ref/WeakReference;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->m(Lcom/inmobi/rendering/RenderView;)Ljava/lang/ref/WeakReference;");
        WeakReference weakReferenceSafedk_RenderView_m_aeb872987fb2bbbd10c022bb21f02d39 = safedk_RenderView_m_aeb872987fb2bbbd10c022bb21f02d39(renderView);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->m(Lcom/inmobi/rendering/RenderView;)Ljava/lang/ref/WeakReference;");
        return weakReferenceSafedk_RenderView_m_aeb872987fb2bbbd10c022bb21f02d39;
    }

    static /* synthetic */ View n(RenderView renderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->n(Lcom/inmobi/rendering/RenderView;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->n(Lcom/inmobi/rendering/RenderView;)Landroid/view/View;");
        View viewSafedk_RenderView_n_c14f706b99ed3a404c4ceb2f058c6ac0 = safedk_RenderView_n_c14f706b99ed3a404c4ceb2f058c6ac0(renderView);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->n(Lcom/inmobi/rendering/RenderView;)Landroid/view/View;");
        return viewSafedk_RenderView_n_c14f706b99ed3a404c4ceb2f058c6ac0;
    }

    static /* synthetic */ WebChromeClient.CustomViewCallback o(RenderView renderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->o(Lcom/inmobi/rendering/RenderView;)Landroid/webkit/WebChromeClient$CustomViewCallback;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (WebChromeClient.CustomViewCallback) DexBridge.generateEmptyObject("Landroid/webkit/WebChromeClient$CustomViewCallback;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->o(Lcom/inmobi/rendering/RenderView;)Landroid/webkit/WebChromeClient$CustomViewCallback;");
        WebChromeClient.CustomViewCallback customViewCallbackSafedk_RenderView_o_0f2cadd638ded9d69403ca7479cdec35 = safedk_RenderView_o_0f2cadd638ded9d69403ca7479cdec35(renderView);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->o(Lcom/inmobi/rendering/RenderView;)Landroid/webkit/WebChromeClient$CustomViewCallback;");
        return customViewCallbackSafedk_RenderView_o_0f2cadd638ded9d69403ca7479cdec35;
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    public static Intent safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setType(p1);
    }

    @Override // com.inmobi.ads.AdContainer
    public final void a() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->a()V");
            safedk_RenderView_a_84597478bb4498e607912ac6d1356b92();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->a()V");
        }
    }

    @Override // com.inmobi.ads.AdContainer
    public final void a(int i, Map<String, String> map) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->a(ILjava/util/Map;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->a(ILjava/util/Map;)V");
            safedk_RenderView_a_cffe952b7f204b18b49160e2486486e9(i, map);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->a(ILjava/util/Map;)V");
        }
    }

    @SuppressLint({"AddJavascriptInterface"})
    @TargetApi(19)
    public final void a(a aVar, @NonNull com.inmobi.ads.b bVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView$a;Lcom/inmobi/ads/b;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView$a;Lcom/inmobi/ads/b;)V");
            safedk_RenderView_a_c5f3b7f66ec79156237a246a003e1fe5(aVar, bVar);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->a(Lcom/inmobi/rendering/RenderView$a;Lcom/inmobi/ads/b;)V");
        }
    }

    public final void a(String str) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->a(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->a(Ljava/lang/String;)V");
            safedk_RenderView_a_6df21d62b390e8f0625947446da53330(str);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->a(Ljava/lang/String;)V");
        }
    }

    public final void a(String str, String str2) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->a(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->a(Ljava/lang/String;Ljava/lang/String;)V");
            safedk_RenderView_a_4629b2e0a58fa019b9d77056067c8ae3(str, str2);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->a(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    @Override // com.inmobi.rendering.b
    public final void a(String str, String str2, String str3) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
            safedk_RenderView_a_2af7eb903bac1bf2d3831a526da5769b(str, str2, str3);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public final void a(String str, String str2, String str3, @Nullable String str4) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
            safedk_RenderView_a_37ef458892c7f2cb98def037cb12aee8(str, str2, str3, str4);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public final void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
            safedk_RenderView_a_8c7c12f9dba5aabbadaac8c0036bd1dc(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public final void a(boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->a(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->a(Z)V");
            safedk_RenderView_a_4bdd6f5e697fc519cb7629bdb847124f(z);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->a(Z)V");
        }
    }

    @Override // com.inmobi.ads.AdContainer
    public final void b() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->b()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->b()V");
            safedk_RenderView_b_b853f2e44b11c2da6879bd97b6f19da5();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->b()V");
        }
    }

    public final void b(String str) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->b(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->b(Ljava/lang/String;)V");
            safedk_RenderView_b_c4a905edd8f64f9867715e20f7579a9c(str);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->b(Ljava/lang/String;)V");
        }
    }

    public final void b(String str, String str2, String str3) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
            safedk_RenderView_b_bdff81cb6de37c6d57168152a9fdf6a6(str, str2, str3);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public final void b(boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->b(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->b(Z)V");
            safedk_RenderView_b_58f0b91d0e1b7bc6a89470adf7c01b7f(z);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->b(Z)V");
        }
    }

    public final void c(String str) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->c(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->c(Ljava/lang/String;)V");
            safedk_RenderView_c_cde05d5a05c81f33d29bcd66cb4f35b1(str);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->c(Ljava/lang/String;)V");
        }
    }

    public final void c(String str, String str2, String str3) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
            safedk_RenderView_c_3c79842c51a0fce24f3cb99e92f5081d(str, str2, str3);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    @Override // com.inmobi.ads.AdContainer
    public final boolean c() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->c()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->c()Z");
        boolean zSafedk_RenderView_c_faca507302643868271bcc32f5eb2346 = safedk_RenderView_c_faca507302643868271bcc32f5eb2346();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->c()Z");
        return zSafedk_RenderView_c_faca507302643868271bcc32f5eb2346;
    }

    @TargetApi(16)
    public final boolean d(String str) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->d(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->d(Ljava/lang/String;)Z");
        boolean zSafedk_RenderView_d_0be7cd67d767ea747cd4916b77cc8f07 = safedk_RenderView_d_0be7cd67d767ea747cd4916b77cc8f07(str);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->d(Ljava/lang/String;)Z");
        return zSafedk_RenderView_d_0be7cd67d767ea747cd4916b77cc8f07;
    }

    @Override // android.webkit.WebView, com.inmobi.ads.AdContainer
    @TargetApi(11)
    public final void destroy() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->destroy()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.destroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->destroy()V");
        safedk_RenderView_destroy_fb59eb50ae1780f67389e45cf32d1905();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->destroy()V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(com.safedk.android.utils.b.l);
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    @NonNull
    public final com.inmobi.ads.b getAdConfig() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getAdConfig()Lcom/inmobi/ads/b;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (com.inmobi.ads.b) DexBridge.generateEmptyObject("Lcom/inmobi/ads/b;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getAdConfig()Lcom/inmobi/ads/b;");
        com.inmobi.ads.b bVarSafedk_RenderView_getAdConfig_8020a96e91c44b0a4059eab9dafbcbf5 = safedk_RenderView_getAdConfig_8020a96e91c44b0a4059eab9dafbcbf5();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getAdConfig()Lcom/inmobi/ads/b;");
        return bVarSafedk_RenderView_getAdConfig_8020a96e91c44b0a4059eab9dafbcbf5;
    }

    @Override // com.inmobi.ads.AdContainer
    public final m getApkDownloader() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getApkDownloader()Lcom/inmobi/ads/m;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getApkDownloader()Lcom/inmobi/ads/m;");
        m mVarSafedk_RenderView_getApkDownloader_1917e05f45e4b830985a915eee8571ce = safedk_RenderView_getApkDownloader_1917e05f45e4b830985a915eee8571ce();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getApkDownloader()Lcom/inmobi/ads/m;");
        return mVarSafedk_RenderView_getApkDownloader_1917e05f45e4b830985a915eee8571ce;
    }

    public final Context getContainerContext() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getContainerContext()Landroid/content/Context;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (Context) DexBridge.generateEmptyObject("Landroid/content/Context;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getContainerContext()Landroid/content/Context;");
        Context contextSafedk_RenderView_getContainerContext_6e243beb7c1f06da5f68b95a4920eac0 = safedk_RenderView_getContainerContext_6e243beb7c1f06da5f68b95a4920eac0();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getContainerContext()Landroid/content/Context;");
        return contextSafedk_RenderView_getContainerContext_6e243beb7c1f06da5f68b95a4920eac0;
    }

    public final String getCurrentPosition() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getCurrentPosition()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getCurrentPosition()Ljava/lang/String;");
        String strSafedk_RenderView_getCurrentPosition_e50430be1b9fc687082f5afc2f2effc9 = safedk_RenderView_getCurrentPosition_e50430be1b9fc687082f5afc2f2effc9();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getCurrentPosition()Ljava/lang/String;");
        return strSafedk_RenderView_getCurrentPosition_e50430be1b9fc687082f5afc2f2effc9;
    }

    public final Object getCurrentPositionMonitor() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getCurrentPositionMonitor()Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return DexBridge.generateEmptyObject("Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getCurrentPositionMonitor()Ljava/lang/Object;");
        Object objSafedk_RenderView_getCurrentPositionMonitor_b01829486d647644261540fee9440509 = safedk_RenderView_getCurrentPositionMonitor_b01829486d647644261540fee9440509();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getCurrentPositionMonitor()Ljava/lang/Object;");
        return objSafedk_RenderView_getCurrentPositionMonitor_b01829486d647644261540fee9440509;
    }

    @Override // com.inmobi.ads.AdContainer
    public final Object getDataModel() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getDataModel()Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return DexBridge.generateEmptyObject("Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getDataModel()Ljava/lang/Object;");
        Object objSafedk_RenderView_getDataModel_075835b61c3598749cc715c23eab16da = safedk_RenderView_getDataModel_075835b61c3598749cc715c23eab16da();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getDataModel()Ljava/lang/Object;");
        return objSafedk_RenderView_getDataModel_075835b61c3598749cc715c23eab16da;
    }

    public final String getDefaultPosition() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getDefaultPosition()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getDefaultPosition()Ljava/lang/String;");
        String strSafedk_RenderView_getDefaultPosition_5c1b72f89c6f5e075c0243dd2c45eea7 = safedk_RenderView_getDefaultPosition_5c1b72f89c6f5e075c0243dd2c45eea7();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getDefaultPosition()Ljava/lang/String;");
        return strSafedk_RenderView_getDefaultPosition_5c1b72f89c6f5e075c0243dd2c45eea7;
    }

    public final Object getDefaultPositionMonitor() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getDefaultPositionMonitor()Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return DexBridge.generateEmptyObject("Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getDefaultPositionMonitor()Ljava/lang/Object;");
        Object objSafedk_RenderView_getDefaultPositionMonitor_dd8a28910c624a17393413705d162b9c = safedk_RenderView_getDefaultPositionMonitor_dd8a28910c624a17393413705d162b9c();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getDefaultPositionMonitor()Ljava/lang/Object;");
        return objSafedk_RenderView_getDefaultPositionMonitor_dd8a28910c624a17393413705d162b9c;
    }

    final int getDownloadProgress() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getDownloadProgress()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getDownloadProgress()I");
        int iSafedk_RenderView_getDownloadProgress_2524214f0bc581e19646b2760961fa9f = safedk_RenderView_getDownloadProgress_2524214f0bc581e19646b2760961fa9f();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getDownloadProgress()I");
        return iSafedk_RenderView_getDownloadProgress_2524214f0bc581e19646b2760961fa9f;
    }

    final int getDownloadStatus() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getDownloadStatus()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getDownloadStatus()I");
        int iSafedk_RenderView_getDownloadStatus_88f9adb754bfc07c632889da91dd0d7b = safedk_RenderView_getDownloadStatus_88f9adb754bfc07c632889da91dd0d7b();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getDownloadStatus()I");
        return iSafedk_RenderView_getDownloadStatus_88f9adb754bfc07c632889da91dd0d7b;
    }

    public final com.inmobi.rendering.mraid.b getExpandProperties() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getExpandProperties()Lcom/inmobi/rendering/mraid/b;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getExpandProperties()Lcom/inmobi/rendering/mraid/b;");
        com.inmobi.rendering.mraid.b bVarSafedk_RenderView_getExpandProperties_b1a4e25ac741743ad50a45e5f24138fe = safedk_RenderView_getExpandProperties_b1a4e25ac741743ad50a45e5f24138fe();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getExpandProperties()Lcom/inmobi/rendering/mraid/b;");
        return bVarSafedk_RenderView_getExpandProperties_b1a4e25ac741743ad50a45e5f24138fe;
    }

    public final Activity getFullScreenActivity() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getFullScreenActivity()Landroid/app/Activity;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (Activity) DexBridge.generateEmptyObject("Landroid/app/Activity;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getFullScreenActivity()Landroid/app/Activity;");
        Activity activitySafedk_RenderView_getFullScreenActivity_a83db40a3ed3a7c958024934f9e58e86 = safedk_RenderView_getFullScreenActivity_a83db40a3ed3a7c958024934f9e58e86();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getFullScreenActivity()Landroid/app/Activity;");
        return activitySafedk_RenderView_getFullScreenActivity_a83db40a3ed3a7c958024934f9e58e86;
    }

    @Override // com.inmobi.ads.AdContainer
    public final AdContainer.a getFullScreenEventsListener() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getFullScreenEventsListener()Lcom/inmobi/ads/AdContainer$a;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getFullScreenEventsListener()Lcom/inmobi/ads/AdContainer$a;");
        AdContainer.a aVarSafedk_RenderView_getFullScreenEventsListener_43d39633645fabe35aa797f8d45b67cf = safedk_RenderView_getFullScreenEventsListener_43d39633645fabe35aa797f8d45b67cf();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getFullScreenEventsListener()Lcom/inmobi/ads/AdContainer$a;");
        return aVarSafedk_RenderView_getFullScreenEventsListener_43d39633645fabe35aa797f8d45b67cf;
    }

    public final String getImpressionId() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getImpressionId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getImpressionId()Ljava/lang/String;");
        String strSafedk_RenderView_getImpressionId_bf6d7e59d1e7ebacb04bb14082e71755 = safedk_RenderView_getImpressionId_bf6d7e59d1e7ebacb04bb14082e71755();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getImpressionId()Ljava/lang/String;");
        return strSafedk_RenderView_getImpressionId_bf6d7e59d1e7ebacb04bb14082e71755;
    }

    public final a getListener() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getListener()Lcom/inmobi/rendering/RenderView$a;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getListener()Lcom/inmobi/rendering/RenderView$a;");
        a aVarSafedk_RenderView_getListener_bee8a6d033e6cc3e21da8e214cee63b1 = safedk_RenderView_getListener_bee8a6d033e6cc3e21da8e214cee63b1();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getListener()Lcom/inmobi/rendering/RenderView$a;");
        return aVarSafedk_RenderView_getListener_bee8a6d033e6cc3e21da8e214cee63b1;
    }

    @Override // com.inmobi.ads.AdContainer
    public final String getMarkupType() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getMarkupType()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getMarkupType()Ljava/lang/String;");
        String strSafedk_RenderView_getMarkupType_b0e395827e6c06da445e9cc5f4c5f0ae = safedk_RenderView_getMarkupType_b0e395827e6c06da445e9cc5f4c5f0ae();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getMarkupType()Ljava/lang/String;");
        return strSafedk_RenderView_getMarkupType_b0e395827e6c06da445e9cc5f4c5f0ae;
    }

    public final MraidMediaProcessor getMediaProcessor() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getMediaProcessor()Lcom/inmobi/rendering/mraid/MraidMediaProcessor;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getMediaProcessor()Lcom/inmobi/rendering/mraid/MraidMediaProcessor;");
        MraidMediaProcessor mraidMediaProcessorSafedk_RenderView_getMediaProcessor_c273d1f2507f5a12794031dd4a7198ef = safedk_RenderView_getMediaProcessor_c273d1f2507f5a12794031dd4a7198ef();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getMediaProcessor()Lcom/inmobi/rendering/mraid/MraidMediaProcessor;");
        return mraidMediaProcessorSafedk_RenderView_getMediaProcessor_c273d1f2507f5a12794031dd4a7198ef;
    }

    public final com.inmobi.ads.b.f getMraidConfig() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getMraidConfig()Lcom/inmobi/ads/b$f;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getMraidConfig()Lcom/inmobi/ads/b$f;");
        com.inmobi.ads.b.f fVarSafedk_RenderView_getMraidConfig_34ec2177d3697b5f8fd31c2c45ff673f = safedk_RenderView_getMraidConfig_34ec2177d3697b5f8fd31c2c45ff673f();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getMraidConfig()Lcom/inmobi/ads/b$f;");
        return fVarSafedk_RenderView_getMraidConfig_34ec2177d3697b5f8fd31c2c45ff673f;
    }

    public final String getMraidJsString() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getMraidJsString()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getMraidJsString()Ljava/lang/String;");
        String strSafedk_RenderView_getMraidJsString_84a153b1feebe02dab739dee924908c6 = safedk_RenderView_getMraidJsString_84a153b1feebe02dab739dee924908c6();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getMraidJsString()Ljava/lang/String;");
        return strSafedk_RenderView_getMraidJsString_84a153b1feebe02dab739dee924908c6;
    }

    public final g getOrientationProperties() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getOrientationProperties()Lcom/inmobi/rendering/mraid/g;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getOrientationProperties()Lcom/inmobi/rendering/mraid/g;");
        g gVarSafedk_RenderView_getOrientationProperties_61be286d2b63ed4de25b99d5e08b75a1 = safedk_RenderView_getOrientationProperties_61be286d2b63ed4de25b99d5e08b75a1();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getOrientationProperties()Lcom/inmobi/rendering/mraid/g;");
        return gVarSafedk_RenderView_getOrientationProperties_61be286d2b63ed4de25b99d5e08b75a1;
    }

    public final RenderView getOriginalRenderView() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getOriginalRenderView()Lcom/inmobi/rendering/RenderView;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (RenderView) DexBridge.generateEmptyObject("Lcom/inmobi/rendering/RenderView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getOriginalRenderView()Lcom/inmobi/rendering/RenderView;");
        RenderView renderViewSafedk_RenderView_getOriginalRenderView_39dd601bdef210cb93b94bfd759c44a6 = safedk_RenderView_getOriginalRenderView_39dd601bdef210cb93b94bfd759c44a6();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getOriginalRenderView()Lcom/inmobi/rendering/RenderView;");
        return renderViewSafedk_RenderView_getOriginalRenderView_39dd601bdef210cb93b94bfd759c44a6;
    }

    public final Activity getPubActivity() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getPubActivity()Landroid/app/Activity;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (Activity) DexBridge.generateEmptyObject("Landroid/app/Activity;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getPubActivity()Landroid/app/Activity;");
        Activity activitySafedk_RenderView_getPubActivity_85fbf9883b19465fda87eebe9e09c10e = safedk_RenderView_getPubActivity_85fbf9883b19465fda87eebe9e09c10e();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getPubActivity()Landroid/app/Activity;");
        return activitySafedk_RenderView_getPubActivity_85fbf9883b19465fda87eebe9e09c10e;
    }

    public final AdContainer getReferenceContainer() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getReferenceContainer()Lcom/inmobi/ads/AdContainer;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getReferenceContainer()Lcom/inmobi/ads/AdContainer;");
        AdContainer adContainerSafedk_RenderView_getReferenceContainer_94df2fde1c68418f38fa8593628826bf = safedk_RenderView_getReferenceContainer_94df2fde1c68418f38fa8593628826bf();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getReferenceContainer()Lcom/inmobi/ads/AdContainer;");
        return adContainerSafedk_RenderView_getReferenceContainer_94df2fde1c68418f38fa8593628826bf;
    }

    public final com.inmobi.ads.b.h getRenderingConfig() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getRenderingConfig()Lcom/inmobi/ads/b$h;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getRenderingConfig()Lcom/inmobi/ads/b$h;");
        com.inmobi.ads.b.h hVarSafedk_RenderView_getRenderingConfig_32524a375dd2a319123ef21b90f5a76a = safedk_RenderView_getRenderingConfig_32524a375dd2a319123ef21b90f5a76a();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getRenderingConfig()Lcom/inmobi/ads/b$h;");
        return hVarSafedk_RenderView_getRenderingConfig_32524a375dd2a319123ef21b90f5a76a;
    }

    @Override // com.inmobi.ads.AdContainer
    public final AdContainer.RenderingProperties getRenderingProperties() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getRenderingProperties()Lcom/inmobi/ads/AdContainer$RenderingProperties;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getRenderingProperties()Lcom/inmobi/ads/AdContainer$RenderingProperties;");
        AdContainer.RenderingProperties renderingPropertiesSafedk_RenderView_getRenderingProperties_3d897eb1f8a16bc3acaff372a5f4c589 = safedk_RenderView_getRenderingProperties_3d897eb1f8a16bc3acaff372a5f4c589();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getRenderingProperties()Lcom/inmobi/ads/AdContainer$RenderingProperties;");
        return renderingPropertiesSafedk_RenderView_getRenderingProperties_3d897eb1f8a16bc3acaff372a5f4c589;
    }

    public final h getResizeProperties() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getResizeProperties()Lcom/inmobi/rendering/mraid/h;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getResizeProperties()Lcom/inmobi/rendering/mraid/h;");
        h hVarSafedk_RenderView_getResizeProperties_fac9697610608a08864cb2bd24444f04 = safedk_RenderView_getResizeProperties_fac9697610608a08864cb2bd24444f04();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getResizeProperties()Lcom/inmobi/rendering/mraid/h;");
        return hVarSafedk_RenderView_getResizeProperties_fac9697610608a08864cb2bd24444f04;
    }

    public final String getState() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getState()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getState()Ljava/lang/String;");
        String strSafedk_RenderView_getState_8cf90852bf54bc22adfcbe3af4bf4172 = safedk_RenderView_getState_8cf90852bf54bc22adfcbe3af4bf4172();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getState()Ljava/lang/String;");
        return strSafedk_RenderView_getState_8cf90852bf54bc22adfcbe3af4bf4172;
    }

    @Override // com.inmobi.ads.AdContainer
    @Nullable
    public final View getVideoContainerView() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getVideoContainerView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getVideoContainerView()Landroid/view/View;");
        View viewSafedk_RenderView_getVideoContainerView_9bdc82003bc6515f43917a815f7f89cf = safedk_RenderView_getVideoContainerView_9bdc82003bc6515f43917a815f7f89cf();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getVideoContainerView()Landroid/view/View;");
        return viewSafedk_RenderView_getVideoContainerView_9bdc82003bc6515f43917a815f7f89cf;
    }

    public final String getViewState() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getViewState()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getViewState()Ljava/lang/String;");
        String strSafedk_RenderView_getViewState_982f4f0cd1950a4b632a6860c73d4e09 = safedk_RenderView_getViewState_982f4f0cd1950a4b632a6860c73d4e09();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getViewState()Ljava/lang/String;");
        return strSafedk_RenderView_getViewState_982f4f0cd1950a4b632a6860c73d4e09;
    }

    @Override // com.inmobi.ads.AdContainer
    @NonNull
    @SuppressLint({"SwitchIntDef"})
    public final bw getViewableAd() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->getViewableAd()Lcom/inmobi/ads/bw;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->getViewableAd()Lcom/inmobi/ads/bw;");
        bw bwVarSafedk_RenderView_getViewableAd_f453c61df0993d3ce45f63a96bf806fa = safedk_RenderView_getViewableAd_f453c61df0993d3ce45f63a96bf806fa();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->getViewableAd()Lcom/inmobi/ads/bw;");
        return bwVarSafedk_RenderView_getViewableAd_f453c61df0993d3ce45f63a96bf806fa;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->onAttachedToWindow()V");
        safedk_RenderView_onAttachedToWindow_d0bb9344b0a8da0c3ad8bdcc7c5fb273();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->onAttachedToWindow()V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->onDetachedFromWindow()V");
        safedk_RenderView_onDetachedFromWindow_0d4975a30cfb7e8d9caa52900a02eabe();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->onDetachedFromWindow()V");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onInterceptTouchEvent(motionEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_RenderView_onInterceptTouchEvent_7d7c8b11c0c1048c2e0c40860bf75ad2 = safedk_RenderView_onInterceptTouchEvent_7d7c8b11c0c1048c2e0c40860bf75ad2(motionEvent);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_RenderView_onInterceptTouchEvent_7d7c8b11c0c1048c2e0c40860bf75ad2;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public final void onScreenStateChanged(int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->onScreenStateChanged(I)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onScreenStateChanged(i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->onScreenStateChanged(I)V");
        safedk_RenderView_onScreenStateChanged_39c1bbd9c10bfdfa4dceb1dd2b72f153(i);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->onScreenStateChanged(I)V");
    }

    @Override // android.webkit.WebView, android.view.View
    protected final void onSizeChanged(int i, int i2, int i3, int i4) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->onSizeChanged(IIII)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onSizeChanged(i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->onSizeChanged(IIII)V");
        safedk_RenderView_onSizeChanged_4f98ff7d2ccd2715d26628079eb67d9b(i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->onSizeChanged(IIII)V");
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->onWindowFocusChanged(Z)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onWindowFocusChanged(z);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->onWindowFocusChanged(Z)V");
        safedk_RenderView_onWindowFocusChanged_748f8a8be3b2f80c8ef436faf4950d1f(z);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->onWindowFocusChanged(Z)V");
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onWindowVisibilityChanged(int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->onWindowVisibilityChanged(I)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onWindowVisibilityChanged(i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->onWindowVisibilityChanged(I)V");
        safedk_RenderView_onWindowVisibilityChanged_a3ae84002341c8aa97e5c605c354f5c0(i);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->onWindowVisibilityChanged(I)V");
    }

    public final void setAdActiveFlag(boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setAdActiveFlag(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setAdActiveFlag(Z)V");
            safedk_RenderView_setAdActiveFlag_ed365793f07404980b6f7890368c7d9e(z);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setAdActiveFlag(Z)V");
        }
    }

    public final void setAndUpdateViewState(String str) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setAndUpdateViewState(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setAndUpdateViewState(Ljava/lang/String;)V");
            safedk_RenderView_setAndUpdateViewState_e5da06bb57ed1b6f0193f75b2fcd4aa9(str);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setAndUpdateViewState(Ljava/lang/String;)V");
        }
    }

    public final void setBlobProvider(com.inmobi.rendering.a aVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setBlobProvider(Lcom/inmobi/rendering/a;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setBlobProvider(Lcom/inmobi/rendering/a;)V");
            safedk_RenderView_setBlobProvider_d2141aa1f2258eb8af2fb9373f5194de(aVar);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setBlobProvider(Lcom/inmobi/rendering/a;)V");
        }
    }

    final void setCloseEndCardTracker(String str) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setCloseEndCardTracker(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setCloseEndCardTracker(Ljava/lang/String;)V");
            safedk_RenderView_setCloseEndCardTracker_622d917a50ce4d94c823993197ced4e6(str);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setCloseEndCardTracker(Ljava/lang/String;)V");
        }
    }

    public final void setCloseRegionDisabled(boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setCloseRegionDisabled(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setCloseRegionDisabled(Z)V");
            safedk_RenderView_setCloseRegionDisabled_540ca78e4bb2e5dc6f43deb24deacae9(z);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setCloseRegionDisabled(Z)V");
        }
    }

    public final void setCurrentPosition() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setCurrentPosition()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setCurrentPosition()V");
            safedk_RenderView_setCurrentPosition_66c118c3bdf6e702bf8e91cd8f6098a8();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setCurrentPosition()V");
        }
    }

    public final void setCurrentPositionLock() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setCurrentPositionLock()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setCurrentPositionLock()V");
            safedk_RenderView_setCurrentPositionLock_f5ddb6f901bdfd3f26af923f839c9a53();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setCurrentPositionLock()V");
        }
    }

    public final void setDefaultPosition() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setDefaultPosition()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setDefaultPosition()V");
            safedk_RenderView_setDefaultPosition_94b597681d8291085bf32f79e7e10ec3();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setDefaultPosition()V");
        }
    }

    public final void setDefaultPositionLock() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setDefaultPositionLock()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setDefaultPositionLock()V");
            safedk_RenderView_setDefaultPositionLock_c2379777bd93f17f36c18e076fbe0757();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setDefaultPositionLock()V");
        }
    }

    public final void setDisableBackButton(boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setDisableBackButton(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setDisableBackButton(Z)V");
            safedk_RenderView_setDisableBackButton_23910b4f1f27577c968df34ac81a3192(z);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setDisableBackButton(Z)V");
        }
    }

    public final void setExitAnimation(int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setExitAnimation(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setExitAnimation(I)V");
            safedk_RenderView_setExitAnimation_6d14691d5480c7e9837fee57065f2566(i);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setExitAnimation(I)V");
        }
    }

    public final void setExpandProperties(com.inmobi.rendering.mraid.b bVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setExpandProperties(Lcom/inmobi/rendering/mraid/b;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setExpandProperties(Lcom/inmobi/rendering/mraid/b;)V");
            safedk_RenderView_setExpandProperties_48cfbf6e4abf950963232861aed9eea9(bVar);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setExpandProperties(Lcom/inmobi/rendering/mraid/b;)V");
        }
    }

    @Override // com.inmobi.ads.AdContainer
    public final void setFullScreenActivityContext(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setFullScreenActivityContext(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setFullScreenActivityContext(Landroid/app/Activity;)V");
            safedk_RenderView_setFullScreenActivityContext_cd0355eda7202f1e89230d2686cfb454(activity);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setFullScreenActivityContext(Landroid/app/Activity;)V");
        }
    }

    final void setIsInAppBrowser(boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setIsInAppBrowser(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setIsInAppBrowser(Z)V");
            safedk_RenderView_setIsInAppBrowser_341fd0c87a43a2c4f42c30c01cf8fdc5(z);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setIsInAppBrowser(Z)V");
        }
    }

    public final void setIsPreload(boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setIsPreload(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setIsPreload(Z)V");
            safedk_RenderView_setIsPreload_b28837b765a2ebfef07929b28beedb3a(z);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setIsPreload(Z)V");
        }
    }

    public final void setOrientationProperties(g gVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setOrientationProperties(Lcom/inmobi/rendering/mraid/g;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setOrientationProperties(Lcom/inmobi/rendering/mraid/g;)V");
            safedk_RenderView_setOrientationProperties_8f00e178d3f686c4dcbeec02ad52eda4(gVar);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setOrientationProperties(Lcom/inmobi/rendering/mraid/g;)V");
        }
    }

    public final void setOriginalRenderView(RenderView renderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setOriginalRenderView(Lcom/inmobi/rendering/RenderView;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setOriginalRenderView(Lcom/inmobi/rendering/RenderView;)V");
            safedk_RenderView_setOriginalRenderView_f81489fabcd287f4f6c88df3781db28a(renderView);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setOriginalRenderView(Lcom/inmobi/rendering/RenderView;)V");
        }
    }

    public final void setReferenceContainer(AdContainer adContainer) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setReferenceContainer(Lcom/inmobi/ads/AdContainer;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setReferenceContainer(Lcom/inmobi/ads/AdContainer;)V");
            safedk_RenderView_setReferenceContainer_ed35e354a0b057a04c1624501e27a269(adContainer);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setReferenceContainer(Lcom/inmobi/ads/AdContainer;)V");
        }
    }

    public final void setRenderViewEventListener(a aVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setRenderViewEventListener(Lcom/inmobi/rendering/RenderView$a;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setRenderViewEventListener(Lcom/inmobi/rendering/RenderView$a;)V");
            safedk_RenderView_setRenderViewEventListener_77020b559ed4dd8d5a23aca3cc859e09(aVar);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setRenderViewEventListener(Lcom/inmobi/rendering/RenderView$a;)V");
        }
    }

    @Override // com.inmobi.ads.AdContainer
    public final void setRequestedScreenOrientation() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setRequestedScreenOrientation()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setRequestedScreenOrientation()V");
            safedk_RenderView_setRequestedScreenOrientation_23c7bcbe6d22beb2296a6ef3cef19caf();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setRequestedScreenOrientation()V");
        }
    }

    public final void setResizeProperties(h hVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setResizeProperties(Lcom/inmobi/rendering/mraid/h;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setResizeProperties(Lcom/inmobi/rendering/mraid/h;)V");
            safedk_RenderView_setResizeProperties_a769b43bda9079b225f27c8007095ae1(hVar);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setResizeProperties(Lcom/inmobi/rendering/mraid/h;)V");
        }
    }

    public final void setScrollable(boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setScrollable(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setScrollable(Z)V");
            safedk_RenderView_setScrollable_40874f8176053037611615d05bd3bf9f(z);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setScrollable(Z)V");
        }
    }

    public final void setUseCustomClose(boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->setUseCustomClose(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->setUseCustomClose(Z)V");
            safedk_RenderView_setUseCustomClose_4e933dfb3cf368dedeaf6d3972b9022f(z);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->setUseCustomClose(Z)V");
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;->stopLoading()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.stopLoading();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView;->stopLoading()V");
        safedk_RenderView_stopLoading_9e949c44a056cd6eb5ea67508bf07611();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView;->stopLoading()V");
    }

    static WebChromeClient.CustomViewCallback safedk_RenderView_a_16a5650245ea41807ef491d0eade86fb(RenderView p0, WebChromeClient.CustomViewCallback p1) {
        p0.R = p1;
        return p1;
    }

    static AtomicBoolean safedk_RenderView_a_30ccdb4c2d988f8e7e38c5f9866f9059(RenderView p0) {
        return p0.s;
    }

    static View safedk_RenderView_a_a0c814fb825eb1e63ae210d54e31cb64(RenderView p0, View p1) {
        p0.Q = p1;
        return p1;
    }

    static boolean safedk_RenderView_a_b43880e59d5dbc0aaacd0b1a8746f7f0(RenderView p0, boolean p1) {
        p0.M = p1;
        return p1;
    }

    static a safedk_RenderView_b_753da81e67cda82bc2ae9637b46b0933(RenderView p0) {
        return p0.c;
    }

    static AdContainer.RenderingProperties safedk_RenderView_c_5a84702b7105a32044b4849ee7ff7309(RenderView p0) {
        return p0.e;
    }

    static RenderView safedk_RenderView_d_524dd6818af300de7f102d44227ab2c4(RenderView p0) {
        return p0.y;
    }

    static boolean safedk_RenderView_e_c842a17de589a5ae0690b2b75036f7ff(RenderView p0) {
        p0.t = false;
        return false;
    }

    static String safedk_RenderView_f_addaba357149291cef8e246e618d9e87(RenderView p0) {
        return p0.d;
    }

    static boolean safedk_RenderView_g_913590d2ae9509b62f1bd704299dca39(RenderView p0) {
        return p0.j;
    }

    static String safedk_RenderView_g_e002925b7dd6d92d472cef311021177a() {
        return x;
    }

    static boolean safedk_RenderView_h_1a3be3f72a75144f299690357e6000f6(RenderView p0) {
        return p0.A;
    }

    static List safedk_RenderView_j_53cf2767abfc6e819603d90c51f38faf(RenderView p0) {
        return p0.E;
    }

    static boolean safedk_RenderView_k_38898571aa11953a7be4ac91cb59e91a(RenderView p0) {
        return p0.M;
    }

    static WeakReference safedk_RenderView_m_aeb872987fb2bbbd10c022bb21f02d39(RenderView p0) {
        return p0.b;
    }

    static View safedk_RenderView_n_c14f706b99ed3a404c4ceb2f058c6ac0(RenderView p0) {
        return p0.Q;
    }

    static WebChromeClient.CustomViewCallback safedk_RenderView_o_0f2cadd638ded9d69403ca7479cdec35(RenderView p0) {
        return p0.R;
    }

    static void safedk_RenderView_clinit_5ecbb0716d11d38df7f1c76fd9b58fc7() {
        a = new a() { // from class: com.inmobi.rendering.RenderView.1
            @Override // com.inmobi.rendering.RenderView.a
            public final void s() {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void u() {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void a(RenderView renderView) {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void b(RenderView renderView) {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void w() {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void c(RenderView renderView) {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void d(RenderView renderView) {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void a(HashMap<Object, Object> map) {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void b(HashMap<Object, Object> map) {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void x() {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void b(String str, String str2, Map<String, Object> map) {
            }
        };
        x = RenderView.class.getSimpleName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private RenderView(Context p1, AdContainer.RenderingProperties p2, Set p3, String p4, StartTimeStats p5) {
        super(p1.getApplicationContext());
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView;-><init>(Landroid/content/Context;Lcom/inmobi/ads/AdContainer$RenderingProperties;Ljava/util/Set;Ljava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/rendering/RenderView;-><init>(Landroid/content/Context;Lcom/inmobi/ads/AdContainer$RenderingProperties;Ljava/util/Set;Ljava/lang/String;)V")) {
            return;
        }
        super(p1.getApplicationContext());
        this.A = false;
        this.d = CBLocation.LOCATION_DEFAULT;
        this.E = new ArrayList();
        this.k = true;
        this.l = true;
        this.m = false;
        this.L = true;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = null;
        this.M = false;
        this.s = new AtomicBoolean(false);
        this.N = new Object();
        this.O = new Object();
        this.P = true;
        this.S = -1;
        this.T = false;
        this.ac = new AdContainer.a() { // from class: com.inmobi.rendering.RenderView.4
            @Override // com.inmobi.ads.AdContainer.a
            public final void a() {
                RenderView.g();
                if (RenderView.b(RenderView.this) != null) {
                    RenderView.b(RenderView.this).w();
                }
            }

            @Override // com.inmobi.ads.AdContainer.a
            public final void a(Object obj) {
                RenderView.g();
                if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE == RenderView.c(RenderView.this).a) {
                    if (RenderView.d(RenderView.this) != null) {
                        RenderView.d(RenderView.this).setAndUpdateViewState("Expanded");
                    } else {
                        RenderView.this.setAndUpdateViewState("Expanded");
                    }
                    RenderView.e(RenderView.this);
                }
                if (RenderView.b(RenderView.this) != null) {
                    RenderView.b(RenderView.this).c(RenderView.this);
                }
            }

            @Override // com.inmobi.ads.AdContainer.a
            public final void b(Object obj) {
                RenderView.g();
                if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE == RenderView.c(RenderView.this).a) {
                    RenderView.this.setAndUpdateViewState(CBLocation.LOCATION_DEFAULT);
                    if (RenderView.d(RenderView.this) != null) {
                        RenderView.d(RenderView.this).setAndUpdateViewState(CBLocation.LOCATION_DEFAULT);
                    }
                } else if (CBLocation.LOCATION_DEFAULT.equals(RenderView.f(RenderView.this))) {
                    RenderView.this.setAndUpdateViewState("Hidden");
                }
                if (RenderView.b(RenderView.this) != null) {
                    RenderView.b(RenderView.this).d(RenderView.this);
                }
            }
        };
        this.ad = new WebViewClient() { // from class: com.inmobi.rendering.RenderView.5
            @Override // android.webkit.WebViewClient
            public final void onLoadResource(WebView webView, String str) {
                Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView$5;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                    super.onLoadResource(webView, str);
                    return;
                }
                CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.b.l, webView, str);
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView$5;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
                safedk_RenderView$5_onLoadResource_d8dcff909644a3cb826576cc421fee87(webView, str);
                startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView$5;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
                Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/RenderView$5;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                inMobiNetworkBridge.webViewOnPageFinished(webView, str);
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/RenderView$5;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                safedk_RenderView$5_onPageFinished_eae81d474ce3a5040aef07ab73ab85d7(webView, str);
                startTimeStats.stopMeasure("Lcom/inmobi/rendering/RenderView$5;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return CreativeInfoManager.onWebViewResponse(com.safedk.android.utils.b.l, url, super.shouldInterceptRequest(view, url));
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                if (Build.VERSION.SDK_INT < 21) {
                    return false;
                }
                String string = webResourceRequest.getUrl().toString();
                RenderView.g();
                new StringBuilder("Placement type: ").append(RenderView.c(RenderView.this).a).append(" url:").append(string);
                if (RenderView.g(RenderView.this)) {
                    inMobiNetworkBridge.webviewLoadUrl(webView, string);
                    return true;
                }
                if (!RenderView.h(RenderView.this) && !"about:blank".equals(string)) {
                    RenderView.i(RenderView.this);
                }
                if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN == RenderView.c(RenderView.this).a) {
                    if (RenderView.h(RenderView.this) && com.inmobi.commons.core.utilities.b.a(string)) {
                        RenderView.g();
                        return false;
                    }
                    RenderView.g();
                    if (com.inmobi.commons.core.utilities.b.a(RenderView.this.getContainerContext(), string, null) == null) {
                        return true;
                    }
                    RenderView.this.getListener().x();
                    return true;
                }
                RenderView.g();
                if (com.inmobi.commons.core.utilities.b.a(RenderView.this.getContainerContext(), string, null) == null) {
                    return true;
                }
                RenderView.this.getListener().x();
                return true;
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                RenderView.g();
                new StringBuilder("Placement type: ").append(RenderView.c(RenderView.this).a).append(" url:").append(str);
                if (RenderView.g(RenderView.this)) {
                    inMobiNetworkBridge.webviewLoadUrl(webView, str);
                    return true;
                }
                if (!RenderView.h(RenderView.this) && !"about:blank".equals(str)) {
                    RenderView.i(RenderView.this);
                }
                if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN == RenderView.c(RenderView.this).a) {
                    if (RenderView.h(RenderView.this) && com.inmobi.commons.core.utilities.b.a(str)) {
                        RenderView.g();
                        return false;
                    }
                    RenderView.g();
                    if (com.inmobi.commons.core.utilities.b.a(RenderView.this.getContainerContext(), str, null) == null) {
                        return true;
                    }
                    RenderView.this.getListener().x();
                    return true;
                }
                RenderView.g();
                if (com.inmobi.commons.core.utilities.b.a(RenderView.this.getContainerContext(), str, null) == null) {
                    return true;
                }
                RenderView.this.getListener().x();
                return true;
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                RenderView.g();
                RenderView.a(RenderView.this, false);
                RenderView.this.setAndUpdateViewState("Loading");
            }

            public void safedk_RenderView$5_onPageFinished_eae81d474ce3a5040aef07ab73ab85d7(WebView p0, String p6) {
                RenderView.g();
                if (RenderView.j(RenderView.this).contains(p6) && !RenderView.k(RenderView.this)) {
                    RenderView.a(RenderView.this, true);
                    RenderView.g();
                    RenderView.this.c(RenderView.this.getMraidJsString());
                }
                if ("Loading".equals(RenderView.f(RenderView.this))) {
                    RenderView.b(RenderView.this).a(RenderView.this);
                    RenderView.l(RenderView.this);
                    if (RenderView.d(RenderView.this) != null) {
                        RenderView.this.setAndUpdateViewState("Expanded");
                    } else {
                        RenderView.this.setAndUpdateViewState(CBLocation.LOCATION_DEFAULT);
                    }
                }
            }

            public void safedk_RenderView$5_onLoadResource_d8dcff909644a3cb826576cc421fee87(WebView p0, String p6) {
                RenderView.g();
                String url = RenderView.this.getUrl();
                if (p6 != null && url != null && p6.contains("/mraid.js") && !url.equals("about:blank") && !url.startsWith(ResourceUtils.FILE_URL_PREFIX)) {
                    if (!RenderView.j(RenderView.this).contains(url)) {
                        RenderView.j(RenderView.this).add(url);
                    }
                    if (!RenderView.k(RenderView.this)) {
                        RenderView.a(RenderView.this, true);
                        RenderView.g();
                        RenderView.this.c(RenderView.this.getMraidJsString());
                    }
                }
            }

            @Override // android.webkit.WebViewClient
            @TargetApi(22)
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
                RenderView.g();
                new StringBuilder("Loading error. Error code:").append(i).append(" Error msg:").append(str).append(" Failing url:").append(str2);
            }

            @Override // android.webkit.WebViewClient
            @TargetApi(23)
            public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                RenderView.g();
                new StringBuilder("Loading error. Error code:").append(webResourceError.getErrorCode()).append(" Error msg:").append((Object) webResourceError.getDescription()).append(" Failing url:").append(webResourceRequest.getUrl());
            }
        };
        this.ae = new WebChromeClient() { // from class: com.inmobi.rendering.RenderView.6
            @Override // android.webkit.WebChromeClient
            public final boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
                RenderView.g();
                new StringBuilder("jsAlert called with: ").append(str2).append(str);
                if (RenderView.a(RenderView.this, jsResult)) {
                    Activity fullScreenActivity = RenderView.this.getFullScreenActivity();
                    if (fullScreenActivity != null) {
                        new AlertDialog.Builder(fullScreenActivity).setMessage(str2).setTitle(str).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.inmobi.rendering.RenderView.6.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                jsResult.confirm();
                            }
                        }).setCancelable(false).create().show();
                        return true;
                    }
                    jsResult.cancel();
                    return true;
                }
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onJsConfirm(WebView webView, String str, String str2, final JsResult jsResult) {
                RenderView.g();
                new StringBuilder("jsConfirm called with: ").append(str2).append(str);
                if (RenderView.a(RenderView.this, jsResult)) {
                    Activity fullScreenActivity = RenderView.this.getFullScreenActivity();
                    if (fullScreenActivity != null) {
                        new AlertDialog.Builder(fullScreenActivity).setMessage(str2).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.inmobi.rendering.RenderView.6.3
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                jsResult.confirm();
                            }
                        }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.inmobi.rendering.RenderView.6.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                jsResult.cancel();
                            }
                        }).create().show();
                        return true;
                    }
                    jsResult.cancel();
                    return true;
                }
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                RenderView.g();
                new StringBuilder("jsPrompt called with: ").append(str2).append(str);
                if (!RenderView.a(RenderView.this, jsPromptResult)) {
                    return true;
                }
                if (RenderView.this.getFullScreenActivity() == null) {
                    jsPromptResult.cancel();
                    return true;
                }
                return false;
            }

            @Override // android.webkit.WebChromeClient
            public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                if (RenderView.m(RenderView.this) != null && RenderView.m(RenderView.this).get() != null) {
                    RenderView.a(RenderView.this, view);
                    RenderView.a(RenderView.this, customViewCallback);
                    RenderView.n(RenderView.this).setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.rendering.RenderView.6.4
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view2, MotionEvent motionEvent) {
                            return true;
                        }
                    });
                    FrameLayout frameLayout = (FrameLayout) ((Activity) RenderView.m(RenderView.this).get()).findViewById(R.id.content);
                    RenderView.n(RenderView.this).setBackgroundColor(-16777216);
                    View viewN = RenderView.n(RenderView.this);
                    AbsoluteLayout.LayoutParams layoutParams = new AbsoluteLayout.LayoutParams(-1, -1, 0, 0);
                    if (viewN != null) {
                        frameLayout.addView(viewN, layoutParams);
                    }
                    RenderView.n(RenderView.this).requestFocus();
                    View viewN2 = RenderView.n(RenderView.this);
                    viewN2.setOnKeyListener(new View.OnKeyListener() { // from class: com.inmobi.rendering.RenderView.6.5
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                            if (4 != keyEvent.getKeyCode() || keyEvent.getAction() != 0) {
                                return false;
                            }
                            RenderView.g();
                            a();
                            return true;
                        }
                    });
                    viewN2.setFocusable(true);
                    viewN2.setFocusableInTouchMode(true);
                    viewN2.requestFocus();
                }
            }

            @Override // android.webkit.WebChromeClient
            public final void onHideCustomView() {
                a();
                super.onHideCustomView();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a() {
                if (RenderView.n(RenderView.this) != null) {
                    if (RenderView.o(RenderView.this) != null) {
                        RenderView.o(RenderView.this).onCustomViewHidden();
                        RenderView.a(RenderView.this, (WebChromeClient.CustomViewCallback) null);
                    }
                    if (RenderView.n(RenderView.this) != null && RenderView.n(RenderView.this).getParent() != null) {
                        ((ViewGroup) RenderView.n(RenderView.this).getParent()).removeView(RenderView.n(RenderView.this));
                        RenderView.a(RenderView.this, (View) null);
                    }
                }
            }

            @Override // android.webkit.WebChromeClient
            public final void onGeolocationPermissionsShowPrompt(final String str, final GeolocationPermissions.Callback callback) {
                if (RenderView.m(RenderView.this) != null && RenderView.m(RenderView.this).get() != null) {
                    new AlertDialog.Builder((Context) RenderView.m(RenderView.this).get()).setTitle("Location Permission").setMessage("Allow location access").setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.inmobi.rendering.RenderView.6.7
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            callback.invoke(str, true, false);
                        }
                    }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.inmobi.rendering.RenderView.6.6
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            callback.invoke(str, false, false);
                        }
                    }).create().show();
                }
                super.onGeolocationPermissionsShowPrompt(str, callback);
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                new StringBuilder().append(consoleMessage.message()).append(" -- From line ").append(consoleMessage.lineNumber()).append(" of ").append(consoleMessage.sourceId());
                RenderView.g();
                return true;
            }
        };
        this.w = new com.inmobi.ads.cache.f() { // from class: com.inmobi.rendering.RenderView.7
            @Override // com.inmobi.ads.cache.f
            public final void a(com.inmobi.ads.cache.b bVar) {
                if (bVar.g != null && bVar.a.size() > 0) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("url", bVar.a.get(0).d);
                        jSONObject.put("reason", bVar.a.get(0).l);
                    } catch (JSONException e) {
                    }
                    String str = "sendSaveContentResult(\"saveContent_" + bVar.h + "\", 'failed', \"" + jSONObject.toString().replace("\"", "\\\"") + "\");";
                    RenderView.g();
                    RenderView.this.a(bVar.g, str);
                }
            }

            @Override // com.inmobi.ads.cache.f
            public final void b(com.inmobi.ads.cache.b bVar) {
                if (bVar.g != null && bVar.a.size() > 0) {
                    String str = "sendSaveContentResult(\"saveContent_" + bVar.h + "\", 'success', \"" + bVar.a.get(0).k + "\");";
                    RenderView.g();
                    RenderView.this.a(bVar.g, str);
                }
            }
        };
        if (p1 instanceof Activity) {
            this.z = new WeakReference<>((Activity) p1);
        }
        this.y = null;
        this.e = p2;
        this.t = false;
        this.aa = p3;
        this.U = p4;
        setReferenceContainer(this);
        this.V = this;
        this.W = new m();
    }

    public void safedk_RenderView_setIsPreload_b28837b765a2ebfef07929b28beedb3a(boolean p0) {
        this.v = p0;
    }

    public void safedk_RenderView_setBlobProvider_d2141aa1f2258eb8af2fb9373f5194de(com.inmobi.rendering.a p0) {
        this.u = p0;
    }

    public String safedk_RenderView_getImpressionId_bf6d7e59d1e7ebacb04bb14082e71755() {
        return this.U;
    }

    public void safedk_RenderView_setOriginalRenderView_f81489fabcd287f4f6c88df3781db28a(RenderView p0) {
        this.y = p0;
    }

    public RenderView safedk_RenderView_getOriginalRenderView_39dd601bdef210cb93b94bfd759c44a6() {
        return this.y;
    }

    public Object safedk_RenderView_getDataModel_075835b61c3598749cc715c23eab16da() {
        return null;
    }

    public AdContainer.a safedk_RenderView_getFullScreenEventsListener_43d39633645fabe35aa797f8d45b67cf() {
        return this.ac;
    }

    public AdContainer.RenderingProperties safedk_RenderView_getRenderingProperties_3d897eb1f8a16bc3acaff372a5f4c589() {
        return this.e;
    }

    public String safedk_RenderView_getState_8cf90852bf54bc22adfcbe3af4bf4172() {
        return this.d;
    }

    public Object safedk_RenderView_getDefaultPositionMonitor_dd8a28910c624a17393413705d162b9c() {
        return this.N;
    }

    public Object safedk_RenderView_getCurrentPositionMonitor_b01829486d647644261540fee9440509() {
        return this.O;
    }

    public void safedk_RenderView_setDefaultPositionLock_c2379777bd93f17f36c18e076fbe0757() {
        this.k = true;
    }

    public void safedk_RenderView_setCurrentPositionLock_f5ddb6f901bdfd3f26af923f839c9a53() {
        this.l = true;
    }

    public Context safedk_RenderView_getContainerContext_6e243beb7c1f06da5f68b95a4920eac0() {
        return (this.b == null || this.b.get() == null) ? getContext() : this.b.get();
    }

    public void safedk_RenderView_setDefaultPosition_94b597681d8291085bf32f79e7e10ec3() {
        int[] iArr = new int[2];
        this.J = new JSONObject();
        if (this.B == null) {
            this.B = new WeakReference<>((ViewGroup) getParent());
        }
        if (this.B.get() != null) {
            this.B.get().getLocationOnScreen(iArr);
            try {
                this.J.put("x", com.inmobi.commons.core.utilities.b.c.b(iArr[0]));
                this.J.put("y", com.inmobi.commons.core.utilities.b.c.b(iArr[1]));
                int iB = com.inmobi.commons.core.utilities.b.c.b(this.B.get().getWidth());
                int iB2 = com.inmobi.commons.core.utilities.b.c.b(this.B.get().getHeight());
                this.J.put("width", iB);
                this.J.put("height", iB2);
            } catch (JSONException e) {
            }
        } else {
            try {
                this.J.put("x", 0);
                this.J.put("y", 0);
                this.J.put("width", 0);
                this.J.put("height", 0);
            } catch (JSONException e2) {
            }
        }
        synchronized (this.N) {
            this.k = false;
            this.N.notifyAll();
        }
    }

    public String safedk_RenderView_getDefaultPosition_5c1b72f89c6f5e075c0243dd2c45eea7() {
        return this.J == null ? "" : this.J.toString();
    }

    public void safedk_RenderView_setCurrentPosition_66c118c3bdf6e702bf8e91cd8f6098a8() {
        this.K = new JSONObject();
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        try {
            this.K.put("x", com.inmobi.commons.core.utilities.b.c.b(iArr[0]));
            this.K.put("y", com.inmobi.commons.core.utilities.b.c.b(iArr[1]));
            int iB = com.inmobi.commons.core.utilities.b.c.b(getWidth());
            int iB2 = com.inmobi.commons.core.utilities.b.c.b(getHeight());
            this.K.put("width", iB);
            this.K.put("height", iB2);
        } catch (JSONException e) {
        }
        synchronized (this.O) {
            this.l = false;
            this.O.notifyAll();
        }
    }

    public String safedk_RenderView_getCurrentPosition_e50430be1b9fc687082f5afc2f2effc9() {
        return this.K == null ? "" : this.K.toString();
    }

    public void safedk_RenderView_setFullScreenActivityContext_cd0355eda7202f1e89230d2686cfb454(Activity p0) {
        this.b = new WeakReference<>(p0);
        if (this.I != null) {
            setOrientationProperties(this.I);
        }
    }

    public Activity safedk_RenderView_getFullScreenActivity_a83db40a3ed3a7c958024934f9e58e86() {
        if (this.b == null) {
            return null;
        }
        return this.b.get();
    }

    public Activity safedk_RenderView_getPubActivity_85fbf9883b19465fda87eebe9e09c10e() {
        if (this.z == null) {
            return null;
        }
        return this.z.get();
    }

    public com.inmobi.ads.b.h safedk_RenderView_getRenderingConfig_32524a375dd2a319123ef21b90f5a76a() {
        return this.D.m;
    }

    public com.inmobi.ads.b.f safedk_RenderView_getMraidConfig_34ec2177d3697b5f8fd31c2c45ff673f() {
        return this.D.n;
    }

    protected void safedk_RenderView_onSizeChanged_4f98ff7d2ccd2715d26628079eb67d9b(int p0, int p1, int p2, int p3) {
        super.onSizeChanged(p0, p1, p2, p3);
        new StringBuilder("onSizeChanged (").append(p0).append(", ").append(p1).append(")");
        if (p0 != 0 && p1 != 0) {
            c("window.mraidview.broadcastEvent('sizeChange'," + com.inmobi.commons.core.utilities.b.c.b(p0) + "," + com.inmobi.commons.core.utilities.b.c.b(p1) + ");");
        }
    }

    public void safedk_RenderView_onWindowVisibilityChanged_a3ae84002341c8aa97e5c605c354f5c0(int p0) {
        super.onWindowVisibilityChanged(p0);
        boolean z = p0 == 0;
        if (this.o != z) {
            d(z);
        }
    }

    public void safedk_RenderView_onWindowFocusChanged_748f8a8be3b2f80c8ef436faf4950d1f(boolean p0) {
        super.onWindowFocusChanged(p0);
        this.T = !p0;
        c(p0);
    }

    public void safedk_RenderView_onScreenStateChanged_39c1bbd9c10bfdfa4dceb1dd2b72f153(int p0) {
        super.onScreenStateChanged(p0);
        if (p0 == 0) {
            c(false);
        } else if (!this.T) {
            c(true);
        }
    }

    private void safedk_RenderView_c_3a7ecb3b4c2066fb70b301ea17a7c8db(boolean p0) {
        if (this.o != p0) {
            if (Build.VERSION.SDK_INT <= 23 || getFullScreenActivity() == null || !getFullScreenActivity().isInMultiWindowMode()) {
                d(p0);
            }
        }
    }

    private void safedk_RenderView_d_f77497134a7842c02f6773c6e8340c37(boolean p0) {
        if (!this.t) {
            this.o = p0;
            if (!p0) {
                this.i.a(getContainerContext());
            } else {
                this.c.b(this);
            }
            c("window.mraidview.broadcastEvent('viewableChange'," + this.o + ");");
        }
    }

    public void safedk_RenderView_onAttachedToWindow_d0bb9344b0a8da0c3ad8bdcc7c5fb273() {
        super.onAttachedToWindow();
        this.F = isHardwareAccelerated();
        if (this.B == null) {
            this.B = new WeakReference<>((ViewGroup) getParent());
        }
    }

    public boolean safedk_RenderView_onInterceptTouchEvent_7d7c8b11c0c1048c2e0c40860bf75ad2(MotionEvent p0) {
        new StringBuilder("Touch event received, action:").append(p0.getAction());
        c("window.mraidview.onUserInteraction();");
        return super.onInterceptTouchEvent(p0);
    }

    public void safedk_RenderView_onDetachedFromWindow_0d4975a30cfb7e8d9caa52900a02eabe() {
        this.E.clear();
        getMediaProcessor().b();
        getMediaProcessor().c();
        getMediaProcessor().e();
        this.i.a(getContainerContext());
        try {
            super.onDetachedFromWindow();
        } catch (IllegalArgumentException e) {
            new StringBuilder("Detaching WebView from window encountered an error (").append(e.getMessage()).append(")");
            try {
                HashMap map = new HashMap();
                map.put("type", "IllegalArgumentException");
                map.put("message", e.getMessage());
                com.inmobi.commons.core.e.b.a();
                com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "ExceptionCaught", map);
            } catch (Exception e2) {
                new StringBuilder("Error in submitting telemetey event : (").append(e2.getMessage()).append(")");
            }
        }
    }

    @SuppressLint({"AddJavascriptInterface"})
    @TargetApi(19)
    public void safedk_RenderView_a_c5f3b7f66ec79156237a246a003e1fe5(a p0, com.inmobi.ads.b p1) {
        this.D = p1;
        this.c = p0;
        this.B = new WeakReference<>((ViewGroup) getParent());
        if ("row".contains("staging") && Build.VERSION.SDK_INT >= 19) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        if (getRenderingConfig() != null) {
            setBackgroundColor(getRenderingConfig().f);
        }
        if (getMraidConfig() != null) {
            if ((System.currentTimeMillis() / 1000) - new d().a.b("last_updated_ts", 0L) > getMraidConfig().a) {
                final e eVar = new e(getMraidConfig().d, getMraidConfig().b, getMraidConfig().c);
                if (eVar.a != null) {
                    eVar.b = new com.inmobi.commons.core.network.c(Values.GET, eVar.a);
                    HashMap map = new HashMap();
                    map.put("Accept-Encoding", RESTClient.GZIP);
                    eVar.b.a(map);
                    inMobiThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.inmobi.rendering.mraid.e.1
                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            byte[] bArr;
                            int i = 0;
                            while (i <= e.this.d) {
                                String unused = e.c;
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                com.inmobi.commons.core.network.d dVarA = new com.inmobi.commons.core.network.e(e.this.b).a();
                                try {
                                    o.a().a(e.this.b.e());
                                    o.a().b(dVarA.c());
                                    o.a().c(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                } catch (Exception e) {
                                    String unused2 = e.c;
                                    new StringBuilder("Error in setting request-response data size. ").append(e.getMessage());
                                }
                                if (dVarA.a()) {
                                    String unused3 = e.c;
                                    i++;
                                    if (i <= e.this.d) {
                                        try {
                                            Thread.sleep(e.this.e * 1000);
                                        } catch (InterruptedException e2) {
                                            String unused4 = e.c;
                                        }
                                    } else {
                                        return;
                                    }
                                } else {
                                    d dVar = new d();
                                    List<String> list = dVarA.d.get("Content-Encoding");
                                    if (list != null && list.get(0).equals(RESTClient.GZIP)) {
                                        String unused5 = e.c;
                                        if (dVarA.a == null || dVarA.a.length == 0) {
                                            bArr = new byte[0];
                                        } else {
                                            bArr = new byte[dVarA.a.length];
                                            System.arraycopy(dVarA.a, 0, bArr, 0, dVarA.a.length);
                                        }
                                        byte[] bArrA = com.inmobi.commons.core.utilities.d.a(bArr);
                                        if (bArrA != null) {
                                            try {
                                                dVar.a(new String(bArrA, "UTF-8"));
                                                String unused6 = e.c;
                                                try {
                                                    HashMap map2 = new HashMap();
                                                    map2.put("url", e.this.a);
                                                    map2.put(NetworkStatsEvent.b, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                                                    map2.put("payloadSize", Long.valueOf(dVarA.c() + e.this.b.e()));
                                                    com.inmobi.commons.core.e.b.a();
                                                    com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "MraidFetchLatency", map2);
                                                } catch (Exception e3) {
                                                    String unused7 = e.c;
                                                    new StringBuilder("Error in submitting telemetry event : (").append(e3.getMessage()).append(")");
                                                }
                                                return;
                                            } catch (UnsupportedEncodingException e4) {
                                                String unused8 = e.c;
                                                String unused9 = e.c;
                                                e4.getMessage();
                                                return;
                                            }
                                        }
                                        return;
                                    }
                                    dVar.a(dVarA.b());
                                    String unused10 = e.c;
                                    try {
                                        HashMap map3 = new HashMap();
                                        map3.put("url", e.this.a);
                                        map3.put(NetworkStatsEvent.b, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                                        map3.put("payloadSize", Long.valueOf(dVarA.c() + e.this.b.e()));
                                        com.inmobi.commons.core.e.b.a();
                                        com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "MraidFetchLatency", map3);
                                        return;
                                    } catch (Exception e5) {
                                        String unused11 = e.c;
                                        new StringBuilder("Error in submitting telemetry event : (").append(e5.getMessage()).append(")");
                                        return;
                                    }
                                }
                            }
                        }
                    }));
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 16) {
            setImportantForAccessibility(2);
        }
        setScrollable(false);
        if (Build.VERSION.SDK_INT >= 17) {
            getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        getSettings().setJavaScriptEnabled(true);
        getSettings().setGeolocationEnabled(true);
        setWebViewClient(this.ad);
        setWebChromeClient(this.ae);
        this.C = new c(this, this.e);
        addJavascriptInterface(this.C, "sdkController");
        this.f = new com.inmobi.rendering.mraid.c(this);
        this.g = new f(this);
        this.h = new MraidMediaProcessor(this);
        this.i = new i(this);
        this.G = new com.inmobi.rendering.mraid.b();
        this.H = new h();
        this.I = new g();
    }

    public void safedk_RenderView_setScrollable_40874f8176053037611615d05bd3bf9f(boolean p0) {
        setScrollContainer(p0);
        setVerticalScrollBarEnabled(p0);
        setHorizontalScrollBarEnabled(p0);
    }

    void safedk_RenderView_setIsInAppBrowser_341fd0c87a43a2c4f42c30c01cf8fdc5(boolean p0) {
        this.A = p0;
    }

    public boolean safedk_RenderView_c_faca507302643868271bcc32f5eb2346() {
        return this.s.get();
    }

    @TargetApi(11)
    public void safedk_RenderView_destroy_fb59eb50ae1780f67389e45cf32d1905() {
        if (!this.s.get()) {
            if (!this.L) {
                this.L = true;
                return;
            }
            this.s.set(true);
            this.t = true;
            this.S = -1;
            removeJavascriptInterface("sdkController");
            if (this.b != null) {
                this.b.clear();
            }
            if (this.B != null) {
                this.B.clear();
            }
            if (this.ab != null) {
                this.ab.d();
                this.ab.e();
            }
            this.V = null;
            ViewParent parent = getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this);
                removeAllViews();
            }
            super.destroy();
        }
    }

    public void safedk_RenderView_a_cffe952b7f204b18b49160e2486486e9(int p0, Map<String, String> map) {
        switch (p0) {
            case 2:
                c("inmobi.recordEvent(120,null);");
                break;
        }
    }

    public void safedk_RenderView_setRequestedScreenOrientation_23c7bcbe6d22beb2296a6ef3cef19caf() {
        if (getFullScreenActivity() != null && this.I != null) {
            setOrientationProperties(this.I);
        }
    }

    @Nullable
    public View safedk_RenderView_getVideoContainerView_9bdc82003bc6515f43917a815f7f89cf() {
        return null;
    }

    public void safedk_RenderView_setReferenceContainer_ed35e354a0b057a04c1624501e27a269(AdContainer p0) {
        this.V = p0;
    }

    public AdContainer safedk_RenderView_getReferenceContainer_94df2fde1c68418f38fa8593628826bf() {
        return this.V;
    }

    @NonNull
    public com.inmobi.ads.b safedk_RenderView_getAdConfig_8020a96e91c44b0a4059eab9dafbcbf5() {
        return this.D;
    }

    public m safedk_RenderView_getApkDownloader_1917e05f45e4b830985a915eee8571ce() {
        return this.W;
    }

    @NonNull
    @SuppressLint({"SwitchIntDef"})
    public bw safedk_RenderView_getViewableAd_f453c61df0993d3ce45f63a96bf806fa() {
        if (this.ab == null) {
            this.ab = new bx(this);
            Activity pubActivity = getFullScreenActivity() == null ? getPubActivity() : getFullScreenActivity();
            if (this.aa != null) {
                if (pubActivity != null) {
                    try {
                        for (bm bmVar : this.aa) {
                            switch (bmVar.a) {
                                case 1:
                                    this.ab = new z(this, pubActivity, this.ab, bmVar.b);
                                    break;
                                case 3:
                                    AbstractAvidAdSession abstractAvidAdSession = (AbstractAvidAdSession) bmVar.b.get("avidAdSession");
                                    boolean z = bmVar.b.containsKey("deferred") && ((Boolean) bmVar.b.get("deferred")).booleanValue();
                                    if (abstractAvidAdSession != null) {
                                        this.ab = new q(this, pubActivity, this.ab, abstractAvidAdSession, z);
                                    }
                                    break;
                            }
                        }
                    } catch (Exception e) {
                        new StringBuilder("Exception occurred while creating the HTML viewable ad : ").append(e.getMessage());
                    }
                } else {
                    HashMap map = new HashMap();
                    map.put("type", getMarkupType());
                    if (getImpressionId() != null) {
                        map.put("impId", getImpressionId());
                    }
                    com.inmobi.commons.core.e.b.a();
                    com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "TrackersForService", map);
                }
            }
        }
        return this.ab;
    }

    public String safedk_RenderView_getMarkupType_b0e395827e6c06da445e9cc5f4c5f0ae() {
        return "html";
    }

    public void safedk_RenderView_a_6df21d62b390e8f0625947446da53330(String p0) {
        this.t = false;
        if (!this.s.get()) {
            inMobiNetworkBridge.webviewLoadDataWithBaseURL(this, "", p0, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
        }
    }

    public void safedk_RenderView_b_c4a905edd8f64f9867715e20f7579a9c(String p0) {
        this.t = false;
        if (!this.s.get()) {
            inMobiNetworkBridge.webviewLoadUrl(this, p0);
        }
    }

    public void safedk_RenderView_stopLoading_9e949c44a056cd6eb5ea67508bf07611() {
        if (!this.s.get()) {
            super.stopLoading();
        }
    }

    public void safedk_RenderView_b_bdff81cb6de37c6d57168152a9fdf6a6(String p0, String p1, String p2) {
        a(p0, "broadcastEvent('error',\"" + p1 + "\", \"" + p2 + "\")");
    }

    public void safedk_RenderView_a_4629b2e0a58fa019b9d77056067c8ae3(String p0, String p1) {
        c(p0 + "." + p1);
    }

    public void safedk_RenderView_c_cde05d5a05c81f33d29bcd66cb4f35b1(final String p0) {
        if (getContainerContext() != null) {
            new Handler(getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.rendering.RenderView.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (!RenderView.a(RenderView.this).get()) {
                            String str = "javascript:try{" + p0 + "}catch(e){}";
                            RenderView.g();
                            if (Build.VERSION.SDK_INT < 19) {
                                RenderView.a(RenderView.this, str);
                            } else {
                                RenderView.b(RenderView.this, str);
                            }
                        }
                    } catch (Exception e) {
                        RenderView.g();
                        new StringBuilder("SDK encountered an unexpected error injecting JavaScript in the Ad container; ").append(e.getMessage());
                    }
                }
            });
        }
    }

    public void safedk_RenderView_setUseCustomClose_4e933dfb3cf368dedeaf6d3972b9022f(boolean p0) {
        this.m = p0;
    }

    public void safedk_RenderView_setCloseRegionDisabled_540ca78e4bb2e5dc6f43deb24deacae9(boolean p0) {
        this.p = p0;
    }

    public void safedk_RenderView_setDisableBackButton_23910b4f1f27577c968df34ac81a3192(boolean p0) {
        this.q = p0;
    }

    public void safedk_RenderView_a_4bdd6f5e697fc519cb7629bdb847124f(boolean p0) {
        CustomView customView;
        setCloseRegionDisabled(p0);
        View rootView = getRootView();
        if (rootView != null && (customView = (CustomView) rootView.findViewById(65531)) != null) {
            customView.setVisibility(this.p ? 8 : 0);
        }
    }

    public void safedk_RenderView_b_58f0b91d0e1b7bc6a89470adf7c01b7f(boolean p0) {
        CustomView customView;
        setUseCustomClose(p0);
        if (getRootView() != null && (customView = (CustomView) getRootView().findViewById(65532)) != null) {
            customView.setVisibility(this.m ? 8 : 0);
        }
    }

    public void safedk_RenderView_b_b853f2e44b11c2da6879bd97b6f19da5() {
        MraidMediaProcessor mraidMediaProcessor = this.h;
        if (mraidMediaProcessor.b != null) {
            mraidMediaProcessor.b.a();
            mraidMediaProcessor.b = null;
        }
        if (!"Expanded".equals(this.d)) {
            if (!"Resized".equals(this.d)) {
                if (CBLocation.LOCATION_DEFAULT.equals(this.d)) {
                    setAndUpdateViewState("Hidden");
                    if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN == this.e.a) {
                        h();
                    } else {
                        ((ViewGroup) getParent()).removeAllViews();
                    }
                }
            } else if (!CBLocation.LOCATION_DEFAULT.equals(this.d)) {
                this.t = true;
                f fVar = this.g;
                ViewGroup viewGroup = (ViewGroup) fVar.a.getParent();
                View viewFindViewById = viewGroup.getRootView().findViewById(65534);
                View viewFindViewById2 = fVar.b.getRootView().findViewById(65535);
                ((ViewGroup) viewFindViewById.getParent()).removeView(viewFindViewById);
                ((ViewGroup) viewFindViewById2.getParent()).removeView(viewFindViewById2);
                viewGroup.removeView(fVar.a);
                ViewGroup viewGroup2 = fVar.b;
                RenderView renderView = fVar.a;
                int i = fVar.c;
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(fVar.b.getWidth(), fVar.b.getHeight());
                if (renderView != null) {
                    viewGroup2.addView(renderView, i, layoutParams);
                }
                fVar.a.i();
                setAndUpdateViewState(CBLocation.LOCATION_DEFAULT);
                this.c.d(this);
                this.t = false;
            }
        } else {
            if (!CBLocation.LOCATION_DEFAULT.equals(this.d)) {
                this.t = true;
                com.inmobi.rendering.mraid.c cVar = this.f;
                if (cVar.a.getOriginalRenderView() == null) {
                    View viewFindViewById3 = cVar.c.getRootView().findViewById(65535);
                    ((ViewGroup) cVar.a.getParent()).removeView(cVar.a);
                    ((ViewGroup) viewFindViewById3.getParent()).removeView(viewFindViewById3);
                    ViewGroup viewGroup3 = cVar.c;
                    RenderView renderView2 = cVar.a;
                    int i2 = cVar.d;
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(cVar.c.getWidth(), cVar.c.getHeight());
                    if (renderView2 != null) {
                        viewGroup3.addView(renderView2, i2, layoutParams2);
                    }
                    cVar.a.i();
                }
                h();
                this.t = false;
            }
            this.L = false;
        }
        this.E.clear();
        this.n = false;
    }

    private void safedk_RenderView_h_4d3f63f6eb8513fac3a401a0eab0976e() {
        InMobiAdActivity.a((Object) this);
        Activity fullScreenActivity = getFullScreenActivity();
        if (fullScreenActivity == null) {
            if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE == this.e.a) {
                setAndUpdateViewState(CBLocation.LOCATION_DEFAULT);
                if (this.y != null) {
                    this.y.setAndUpdateViewState(CBLocation.LOCATION_DEFAULT);
                }
            } else if (CBLocation.LOCATION_DEFAULT.equals(this.d)) {
                setAndUpdateViewState("Hidden");
            }
            if (this.c != null) {
                this.c.d(this);
                return;
            }
            return;
        }
        ((InMobiAdActivity) fullScreenActivity).a = true;
        fullScreenActivity.finish();
        if (this.S != -1) {
            fullScreenActivity.overridePendingTransition(0, this.S);
        }
    }

    public void safedk_RenderView_setExitAnimation_6d14691d5480c7e9837fee57065f2566(int p0) {
        this.S = p0;
    }

    private static String safedk_RenderView_e_f37ef8d1077ddf99c91cd6386ff6d647(String p0) {
        try {
            return URLEncoder.encode(p0, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            return p0;
        }
    }

    public void safedk_RenderView_a_37ef458892c7f2cb98def037cb12aee8(String p0, String p1, String p2, String p3) {
        p3 = null;
        while (true) {
            try {
                com.inmobi.commons.core.utilities.b.b(getContainerContext(), p3);
                HashMap map = new HashMap();
                map.put(TJAdUnitConstants.String.COMMAND, "openExternal");
                map.put("scheme", bn.a(p1));
                this.c.b(CampaignUnit.JSON_KEY_ADS, "CreativeInvokedAction", map);
                getListener().x();
                a(p1, "broadcastEvent('" + p0 + "Successful','" + p3 + "');");
                return;
            } catch (ActivityNotFoundException e) {
                b(p1, "No app can handle the URI (" + e(p3) + ")", p0);
                new StringBuilder("Error message in processing openExternal: ").append(e.getMessage());
                if (p3 == null) {
                    return;
                }
            } catch (URISyntaxException e2) {
                b(p1, "Cannot resolve URI (" + e(p3) + ")", p0);
                new StringBuilder("Error message in processing openExternal: ").append(e2.getMessage());
                if (p3 == null) {
                    return;
                }
            }
        }
    }

    public void safedk_RenderView_c_3c79842c51a0fce24f3cb99e92f5081d(String p0, String p1, String p2) {
        if (p2 == null || (p2.startsWith(Constants.HTTP) && !URLUtil.isValidUrl(p2))) {
            new StringBuilder().append(p0).append(" called with invalid url (").append(p2).append(")");
            b(p1, "Invalid URL", p0);
            return;
        }
        if (p2.startsWith(Constants.HTTP) && !p2.contains("play.google.com") && !p2.contains("market.android.com") && !p2.contains("market%3A%2F%2F")) {
            InMobiAdActivity.a(this);
            Intent intent = new Intent(getContainerContext(), (Class<?>) InMobiAdActivity.class);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 100);
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "com.inmobi.rendering.InMobiAdActivity.IN_APP_BROWSER_URL", p2);
            com.inmobi.commons.a.a.a(getContainerContext(), intent);
            a(p1, "broadcastEvent('" + p0 + "Successful','" + p2 + "');");
            HashMap map = new HashMap();
            map.put(TJAdUnitConstants.String.COMMAND, "openEmbedded");
            map.put("scheme", bn.a(p1));
            this.c.b(CampaignUnit.JSON_KEY_ADS, "CreativeInvokedAction", map);
            return;
        }
        a(p0, p1, p2, null);
    }

    public void safedk_RenderView_setRenderViewEventListener_77020b559ed4dd8d5a23aca3cc859e09(a p0) {
        this.c = p0;
    }

    public a safedk_RenderView_getListener_bee8a6d033e6cc3e21da8e214cee63b1() {
        if (this.c != null) {
            return this.c;
        }
        a aVar = new a() { // from class: com.inmobi.rendering.RenderView.3
            @Override // com.inmobi.rendering.RenderView.a
            public final void s() {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void u() {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void a(RenderView renderView) {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void b(RenderView renderView) {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void w() {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void c(RenderView renderView) {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void d(RenderView renderView) {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void a(HashMap<Object, Object> map) {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void b(HashMap<Object, Object> map) {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void x() {
            }

            @Override // com.inmobi.rendering.RenderView.a
            public final void b(String str, String str2, Map<String, Object> map) {
            }
        };
        this.c = aVar;
        return aVar;
    }

    public String safedk_RenderView_getViewState_982f4f0cd1950a4b632a6860c73d4e09() {
        return this.d;
    }

    public MraidMediaProcessor safedk_RenderView_getMediaProcessor_c273d1f2507f5a12794031dd4a7198ef() {
        return this.h;
    }

    public com.inmobi.rendering.mraid.b safedk_RenderView_getExpandProperties_b1a4e25ac741743ad50a45e5f24138fe() {
        return this.G;
    }

    public h safedk_RenderView_getResizeProperties_fac9697610608a08864cb2bd24444f04() {
        return this.H;
    }

    public void safedk_RenderView_setResizeProperties_a769b43bda9079b225f27c8007095ae1(h p0) {
        this.H = p0;
    }

    public void safedk_RenderView_setAndUpdateViewState_e5da06bb57ed1b6f0193f75b2fcd4aa9(String p0) {
        this.d = p0;
        new StringBuilder("set state:").append(this.d);
        c("window.mraidview.broadcastEvent('stateChange','" + this.d.toLowerCase(Locale.ENGLISH) + "');");
    }

    private void safedk_RenderView_i_22a74ee714876032ca8969bd6b9aae2e() {
        setVisibility(0);
        requestLayout();
    }

    public void safedk_RenderView_setAdActiveFlag_ed365793f07404980b6f7890368c7d9e(boolean p0) {
        this.n = p0;
    }

    public g safedk_RenderView_getOrientationProperties_61be286d2b63ed4de25b99d5e08b75a1() {
        return this.I;
    }

    public void safedk_RenderView_setOrientationProperties_8f00e178d3f686c4dcbeec02ad52eda4(g p0) {
        this.I = p0;
        if (this.b != null && this.b.get() != null && !p0.a) {
            switch (p0.b) {
                case "landscape":
                    if (com.inmobi.commons.core.utilities.b.c.b() == 3 || com.inmobi.commons.core.utilities.b.c.b() == 4) {
                        if (3 == com.inmobi.commons.core.utilities.b.c.b()) {
                            this.b.get().setRequestedOrientation(0);
                        } else {
                            this.b.get().setRequestedOrientation(8);
                        }
                        break;
                    } else {
                        if (p0.c.equals(TtmlNode.LEFT)) {
                            this.b.get().setRequestedOrientation(8);
                        } else if (p0.c.equals(TtmlNode.RIGHT)) {
                            this.b.get().setRequestedOrientation(0);
                        }
                        break;
                    }
                    break;
                case "portrait":
                    if (com.inmobi.commons.core.utilities.b.c.b() == 2) {
                        this.b.get().setRequestedOrientation(9);
                        break;
                    } else {
                        this.b.get().setRequestedOrientation(1);
                        break;
                    }
                    break;
                default:
                    if (com.inmobi.commons.core.utilities.b.c.b() == 2) {
                        this.b.get().setRequestedOrientation(9);
                        break;
                    } else {
                        if (com.inmobi.commons.core.utilities.b.c.b() == 4) {
                            this.b.get().setRequestedOrientation(8);
                        } else if (com.inmobi.commons.core.utilities.b.c.b() == 3) {
                            this.b.get().setRequestedOrientation(0);
                        } else {
                            this.b.get().setRequestedOrientation(1);
                        }
                        break;
                    }
                    break;
            }
        }
    }

    public String safedk_RenderView_getMraidJsString_84a153b1feebe02dab739dee924908c6() {
        String strC = new d().a.c("mraid_js_string");
        if (strC == null) {
            return "var imIsObjValid=function(a){return\"undefined\"!=typeof a&&null!=a?!0:!1},EventListeners=function(a){this.event=a;this.count=0;var b=[];this.add=function(a){b.push(a);++this.count};this.remove=function(a){var e=!1,d=this;b=b.filter(function(b){if(b=b===a)--d.count,e=!0;return!b});return e};this.removeAll=function(){b=[];this.count=0};this.broadcast=function(a){b.forEach(function(e){try{e.apply({},a)}catch(d){}})};this.toString=function(){var c=[a,\":\"];b.forEach(function(a){c.push(\"|\",String(a),\"|\")});\nreturn c.join(\"\")}},InmobiObj=function(){this.listeners=[];this.addEventListener=function(a,b){try{if(imIsObjValid(b)&&imIsObjValid(a)){var c=this.listeners;c[a]||(c[a]=new EventListeners);c[a].add(b);\"micIntensityChange\"==a&&window.imraidview.startListeningMicIntensity();\"deviceMuted\"==a&&window.imraidview.startListeningDeviceMuteEvents();\"deviceVolumeChange\"==a&&window.imraidview.startListeningDeviceVolumeChange();\"volumeChange\"==a&&window.imraidview.startListeningVolumeChange();\"headphones\"==a&&\nwindow.imraidview.startListeningHeadphonePluggedEvents();\"backButtonPressed\"==a&&window.imraidview.startListeningForBackButtonPressedEvent();\"downloadStatusChanged\"==a&&window.imraidview.registerDownloaderCallbacks()}}catch(e){this.log(e)}};this.removeEventListener=function(a,b){if(imIsObjValid(a)){var c=this.listeners;imIsObjValid(c[a])&&(imIsObjValid(b)?c[a].remove(b):c[a].removeAll());\"micIntensityChange\"==a&&0==c[a].count&&window.imraidview.stopListeningMicIntensity();\"deviceMuted\"==a&&0==c[a].count&&\nwindow.imraidview.stopListeningDeviceMuteEvents();\"deviceVolumeChange\"==a&&0==c[a].count&&window.imraidview.stopListeningDeviceVolumeChange();\"volumeChange\"==a&&0==c[a].count&&window.imraidview.stopListeningVolumeChange();\"headphones\"==a&&0==c[a].count&&window.imraidview.stopListeningHeadphonePluggedEvents();\"backButtonPressed\"==a&&0==c[a].count&&window.imraidview.stopListeningForBackButtonPressedEvent();\"downloadStatusChanged\"==a&&0==c[a].count&&window.imraidview.unregisterDownloaderCallbacks()}};\nthis.broadcastEvent=function(a){if(imIsObjValid(a)){for(var b=Array(arguments.length),c=0;c<arguments.length;c++)b[c]=arguments[c];c=b.shift();try{this.listeners[c]&&this.listeners[c].broadcast(b)}catch(e){}}};this.sendSaveContentResult=function(a){if(imIsObjValid(a)){for(var b=Array(arguments.length),c=0;c<arguments.length;c++)if(2==c){var e=arguments[c],e=JSON.parse(e);b[c]=e}else b[c]=arguments[c];e=b[1];\"success\"!=e&&(c=b[0].substring(b[0].indexOf(\"_\")+1),imraid.saveContentIDMap[c]&&delete imraid.saveContentIDMap[c]);\nwindow.imraid.broadcastEvent(b[0],b[1],b[2])}}},__im__iosNativeMessageHandler=void 0;window.webkit&&(window.webkit.messageHandlers&&window.webkit.messageHandlers.nativeMessageHandler)&&(__im__iosNativeMessageHandler=window.webkit.messageHandlers.nativeMessageHandler);\nvar __im__iosNativeCall={nativeCallInFlight:!1,nativeCallQueue:[],executeNativeCall:function(a){this.nativeCallInFlight?this.nativeCallQueue.push(a):(this.nativeCallInFlight=!0,imIsObjValid(__im__iosNativeMessageHandler)?__im__iosNativeMessageHandler.postMessage(a):window.location=a)},nativeCallComplete:function(a){0==this.nativeCallQueue.length?this.nativeCallInFlight=!1:(a=this.nativeCallQueue.shift(),imIsObjValid(__im__iosNativeMessageHandler)?__im__iosNativeMessageHandler.postMessage(a):window.location=\na)}},IOSNativeCall=function(){this.urlScheme=\"\";this.executeNativeCall=function(a){if(imIsObjValid(__im__iosNativeMessageHandler)){e={};e.command=a;e.scheme=this.urlScheme;for(var b={},c=1;c<arguments.length;c+=2)d=arguments[c+1],null!=d&&(b[arguments[c]]=\"\"+d);e.params=b}else for(var e=this.urlScheme+\"://\"+a,d,b=!0,c=1;c<arguments.length;c+=2)d=arguments[c+1],null!=d&&(b?(e+=\"?\",b=!1):e+=\"&\",e+=arguments[c]+\"=\"+escape(d));__im__iosNativeCall.executeNativeCall(e);return\"OK\"};this.nativeCallComplete=\nfunction(a){__im__iosNativeCall.nativeCallComplete(a);return\"OK\"};this.updateKV=function(a,b){this[a]=b;var c=this.broadcastMap[a];c&&this.broadcastEvent(c,b)}};\n(function(){var a=window.mraidview={};a.orientationProperties={allowOrientationChange:!0,forceOrientation:\"none\",direction:\"right\"};var b=[],c=!1;a.detectAndBlockFraud=function(e){a.isPossibleFraud()&&a.fireRedirectFraudBeacon(e);return!1};a.popupBlocked=function(e){a.firePopupBlockedBeacon(e)};a.zeroPad=function(a){var d=\"\";10>a&&(d+=\"0\");return d+a};a.supports=function(a){console.log(\"bridge: supports (MRAID)\");if(\"string\"!=typeof a)window.mraid.broadcastEvent(\"error\",\"Supports method expects string parameter\",\n\"supports\");else return\"false\"!=sdkController.supports(\"window.mraidview\",a)};a.useCustomClose=function(a){try{sdkController.useCustomClose(\"window.mraidview\",a)}catch(d){imraidview.showAlert(\"use CustomClose: \"+d)}};a.close=function(){try{sdkController.close(\"window.mraidview\")}catch(a){imraidview.showAlert(\"close: \"+a)}};a.stackCommands=function(a,d){c?b.push(a):(eval(a),d&&(c=!0))};a.expand=function(a){try{\"undefined\"==typeof a&&(a=null),sdkController.expand(\"window.mraidview\",a)}catch(d){imraidview.showAlert(\"executeNativeExpand: \"+\nd+\", URL = \"+a)}};a.setExpandProperties=function(e){try{e?this.props=e:e=null;if(\"undefined\"!=typeof e.lockOrientation&&null!=e.lockOrientation&&\"undefined\"!=typeof e.orientation&&null!=e.orientation){var d={};d.allowOrientationChange=!e.lockOrientation;d.forceOrientation=e.orientation;a.setOrientationProperties(d)}sdkController.setExpandProperties(\"window.mraidview\",a.stringify(e))}catch(b){imraidview.showAlert(\"executeNativesetExpandProperties: \"+b+\", props = \"+e)}};a.getExpandProperties=function(){try{return eval(\"(\"+\nsdkController.getExpandProperties(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getExpandProperties: \"+a)}};a.setOrientationProperties=function(e){try{e?(\"undefined\"!=typeof e.allowOrientationChange&&(a.orientationProperties.allowOrientationChange=e.allowOrientationChange),\"undefined\"!=typeof e.forceOrientation&&(a.orientationProperties.forceOrientation=e.forceOrientation)):e=null,sdkController.setOrientationProperties(\"window.mraidview\",a.stringify(a.orientationProperties))}catch(d){imraidview.showAlert(\"setOrientationProperties: \"+\nd+\", props = \"+e)}};a.getOrientationProperties=function(){return{forceOrientation:a.orientationProperties.forceOrientation,allowOrientationChange:a.orientationProperties.allowOrientationChange}};a.resizeProps=null;a.setResizeProperties=function(e){var d,b;try{d=parseInt(e.width);b=parseInt(e.height);if(isNaN(d)||isNaN(b)||1>d||1>b)throw\"Invalid\";e.width=d;e.height=b;a.resizeProps=e;sdkController.setResizeProperties(\"window.mraidview\",a.stringify(e))}catch(c){window.mraid.broadcastEvent(\"error\",\"Invalid properties.\",\n\"setResizeProperties\")}};a.getResizeProperties=function(){try{return eval(\"(\"+sdkController.getResizeProperties(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getResizeProperties: \"+a)}};a.open=function(a){\"undefined\"==typeof a&&(a=null);try{sdkController.open(\"window.mraidview\",a)}catch(d){imraidview.showAlert(\"open: \"+d)}};a.getScreenSize=function(){try{return eval(\"(\"+sdkController.getScreenSize(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getScreenSize: \"+a)}};a.getMaxSize=\nfunction(){try{return eval(\"(\"+sdkController.getMaxSize(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getMaxSize: \"+a)}};a.getCurrentPosition=function(){try{return eval(\"(\"+sdkController.getCurrentPosition(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getCurrentPosition: \"+a)}};a.getDefaultPosition=function(){try{return eval(\"(\"+sdkController.getDefaultPosition(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getDefaultPosition: \"+a)}};a.getState=function(){try{return String(sdkController.getState(\"window.mraidview\"))}catch(a){imraidview.showAlert(\"getState: \"+\na)}};a.isViewable=function(){try{return sdkController.isViewable(\"window.mraidview\")}catch(a){imraidview.showAlert(\"isViewable: \"+a)}};a.getPlacementType=function(){return sdkController.getPlacementType(\"window.mraidview\")};a.close=function(){try{sdkController.close(\"window.mraidview\")}catch(a){imraidview.showAlert(\"close: \"+a)}};\"function\"!=typeof String.prototype.startsWith&&(String.prototype.startsWith=function(a){return 0==this.indexOf(a)});a.playVideo=function(a){var d=\"\";null!=a&&(d=a);try{sdkController.playVideo(\"window.mraidview\",\nd)}catch(b){imraidview.showAlert(\"playVideo: \"+b)}};a.stringify=function(e){if(\"undefined\"===typeof JSON){var d=\"\",b;if(\"undefined\"==typeof e.length)return a.stringifyArg(e);for(b=0;b<e.length;b++)0<b&&(d+=\",\"),d+=a.stringifyArg(e[b]);return d+\"]\"}return JSON.stringify(e)};a.stringifyArg=function(a){var d,b,c;b=typeof a;d=\"\";if(\"number\"===b||\"boolean\"===b)d+=args;else if(a instanceof Array)d=d+\"[\"+a+\"]\";else if(a instanceof Object){b=!0;d+=\"{\";for(c in a)null!==a[c]&&(b||(d+=\",\"),d=d+'\"'+c+'\":',b=\ntypeof a[c],d=\"number\"===b||\"boolean\"===b?d+a[c]:\"function\"===typeof a[c]?d+'\"\"':a[c]instanceof Object?d+this.stringify(args[i][c]):d+'\"'+a[c]+'\"',b=!1);d+=\"}\"}else a=a.replace(/\\\\/g,\"\\\\\\\\\"),a=a.replace(/\"/g,'\\\\\"'),d=d+'\"'+a+'\"';imraidview.showAlert(\"json:\"+d);return d};getPID=function(a){var d=\"\";null!=a&&(\"undefined\"!=typeof a.id&&null!=a.id)&&(d=a.id);return d};a.resize=function(){if(null==a.resizeProps)window.mraid.broadcastEvent(\"error\",\"Valid resize dimensions must be provided before calling resize\",\n\"resize\");else try{sdkController.resize(\"window.mraidview\")}catch(b){imraidview.showAlert(\"resize called in bridge\")}};a.createCalendarEvent=function(a){var d={};\"object\"!=typeof a&&window.mraid.broadcastEvent(\"error\",\"createCalendarEvent method expects parameter\",\"createCalendarEvent\");if(\"string\"!=typeof a.start||\"string\"!=typeof a.end)window.mraid.broadcastEvent(\"error\",\"createCalendarEvent method expects string parameters for start and end dates\",\"createCalendarEvent\");else{\"string\"!=typeof a.id&&\n(a.id=\"\");\"string\"!=typeof a.location&&(a.location=\"\");\"string\"!=typeof a.description&&(a.description=\"\");\"string\"!=typeof a.summary&&(a.summary=\"\");\"string\"==typeof a.status&&(\"pending\"==a.status||\"tentative\"==a.status||\"confirmed\"==a.status||\"cancelled\"==a.status)||(a.status=\"\");\"string\"==typeof a.transparency&&(\"opaque\"==a.transparency||\"transparent\"==a.transparency)||(a.transparency=\"\");if(null==a.recurrence||\"\"==a.recurrence)d={};else{\"string\"==typeof a.summary&&(d.frequency=a.recurrence.frequency);\nnull!=a.recurrence.interval&&(d.interval=a.recurrence.interval);\"string\"==typeof a.summary&&(d.expires=a.recurrence.expires);null!=a.recurrence.exceptionDates&&(d.exceptionDates=a.recurrence.exceptionDates);if(null!=a.recurrence.daysInWeek){var b=formatDaysInWeek(a.recurrence.daysInWeek);null!=b?d.daysInWeek=b:imraidview.showAlert(\"daysInWeek invalid format \")}d.daysInMonth=a.recurrence.daysInMonth;d.daysInYear=a.recurrence.daysInYear;d.weeksInMonth=a.recurrence.weeksInMonth;d.monthsInYear=a.recurrence.monthsInYear}\"string\"!=\ntypeof a.reminder&&(a.reminder=\"\");try{sdkController.createCalendarEvent(\"window.mraidview\",a.id,a.start,a.end,a.location,a.description,a.summary,a.status,a.transparency,JSON.stringify(d),a.reminder)}catch(c){sdkController.createCalendarEvent(\"window.mraidview\",a.start,a.end,a.location,a.description)}}};formatDaysInWeek=function(a){try{if(0!=a.length){for(var d=0;d<a.length;d++)switch(a[d]){case 0:a[d]=\"SU\";break;case 1:a[d]=\"MO\";break;case 2:a[d]=\"TU\";break;case 3:a[d]=\"WE\";break;case 4:a[d]=\"TH\";\nbreak;case 5:a[d]=\"FR\";break;case 6:a[d]=\"SA\";break;default:return null}return a}}catch(b){}return null};a.storePicture=function(b){console.log(\"bridge: storePicture\");if(\"string\"!=typeof b)window.mraid.broadcastEvent(\"error\",\"storePicture method expects url as string parameter\",\"storePicture\");else{if(a.supports(\"storePicture\"))return!window.confirm(\"Do you want to download the file?\")?(window.mraid.broadcastEvent(\"error\",\"Store picture on \"+b+\" was cancelled by user.\",\"storePicture\"),!1):sdkController.storePicture(\"window.mraidview\",\nb);window.mraid.broadcastEvent(\"error\",\"Store picture on \"+b+\" was cancelled because it is unsupported in this device/app.\",\"storePicture\")}};a.fireMediaTrackingEvent=function(a,d){};a.fireMediaErrorEvent=function(a,d){};a.fireMediaTimeUpdateEvent=function(a,d,b){};a.fireMediaCloseEvent=function(a,d,b){};a.fireMediaVolumeChangeEvent=function(a,d,b){};a.broadcastEvent=function(){window.mraid.broadcastEvent.apply(window.mraid,arguments)}})();\n(function(){var a=window.mraid=new InmobiObj,b=window.mraidview,c=!1;b.isAdShownToUser=!1;b.onUserInteraction=function(){c=!0};b.isPossibleFraud=function(){return a.supports(\"redirectFraudDetection\")&&(!b.isAdShownToUser||!c)};b.fireRedirectFraudBeacon=function(a){if(\"undefined\"!=typeof inmobi&&inmobi.recordEvent){var d={};d.trigger=a;d.isAdShown=b.isAdShownToUser.toString();inmobi.recordEvent(135,d)}};b.firePopupBlockedBeacon=function(a){if(\"undefined\"!=typeof inmobi&&inmobi.recordEvent){var d={};\nd.trigger=a;inmobi.recordEvent(136,d)}};window.onbeforeunload=function(){b.detectAndBlockFraud(\"redirect\")};a.addEventListener(\"viewableChange\",function(a){a&&!b.isAdShownToUser&&(b.isAdShownToUser=!0)});a.useCustomClose=b.useCustomClose;a.close=b.close;a.getExpandProperties=b.getExpandProperties;a.setExpandProperties=function(c){\"undefined\"!=typeof c&&(\"useCustomClose\"in c&&\"undefined\"!=typeof a.getState()&&\"expanded\"!=a.getState())&&a.useCustomClose(c.useCustomClose);b.setExpandProperties(c)};a.getResizeProperties=\nb.getResizeProperties;a.setResizeProperties=b.setResizeProperties;a.getOrientationProperties=b.getOrientationProperties;a.setOrientationProperties=b.setOrientationProperties;a.expand=b.expand;a.getMaxSize=b.getMaxSize;a.getState=b.getState;a.isViewable=b.isViewable;a.createCalendarEvent=function(a){b.detectAndBlockFraud(\"mraid.createCalendarEvent\")||b.createCalendarEvent(a)};a.open=function(c){b.detectAndBlockFraud(\"mraid.open\")||(\"string\"!=typeof c?a.broadcastEvent(\"error\",\"URL is required.\",\"open\"):\nb.open(c))};a.resize=b.resize;a.getVersion=function(){return\"2.0\"};a.getPlacementType=b.getPlacementType;a.playVideo=function(a){b.playVideo(a)};a.getScreenSize=b.getScreenSize;a.getCurrentPosition=b.getCurrentPosition;a.getDefaultPosition=b.getDefaultPosition;a.supports=function(a){return b.supports(a)};a.storePicture=function(c){\"string\"!=typeof c?a.broadcastEvent(\"error\",\"Request must specify a valid URL\",\"storePicture\"):b.storePicture(c)}})();\n(function(){var a=window.imraidview={},b,c=!0;a.setOrientationProperties=function(d){try{d?(\"undefined\"!=typeof d.allowOrientationChange&&(mraidview.orientationProperties.allowOrientationChange=d.allowOrientationChange),\"undefined\"!=typeof d.forceOrientation&&(mraidview.orientationProperties.forceOrientation=d.forceOrientation),\"undefined\"!=typeof d.direction&&(mraidview.orientationProperties.direction=d.direction)):d=null,sdkController.setOrientationProperties(\"window.imraidview\",mraidview.stringify(mraidview.orientationProperties))}catch(b){a.showAlert(\"setOrientationProperties: \"+\nb+\", props = \"+d)}};a.getOrientationProperties=function(){return mraidview.orientationProperties};a.getWindowOrientation=function(){var a=window.orientation;0>a&&(a+=360);window.innerWidth!==this.previousWidth&&0==a&&window.innerWidth>window.innerHeight&&(a=90);return a};var e=function(){window.setTimeout(function(){if(c||a.getWindowOrientation()!==b)c=!1,b=a.getWindowOrientation(),sdkController.onOrientationChange(\"window.imraidview\"),imraid.broadcastEvent(\"orientationChange\",b)},200)};a.registerOrientationListener=\nfunction(){b=a.getWindowOrientation();window.addEventListener(\"resize\",e,!1);window.addEventListener(\"orientationchange\",e,!1)};a.unRegisterOrientationListener=function(){window.removeEventListener(\"resize\",e,!1);window.removeEventListener(\"orientationchange\",e,!1)};window.imraidview.registerOrientationListener();a.firePostStatusEvent=function(a){window.imraid.broadcastEvent(\"postStatus\",a)};a.fireMediaTrackingEvent=function(a,b){var c={};c.name=a;var e=\"inmobi_media_\"+a;\"undefined\"!=typeof b&&(null!=\nb&&\"\"!=b)&&(e=e+\"_\"+b);window.imraid.broadcastEvent(e,c)};a.fireMediaErrorEvent=function(a,b){var c={name:\"error\"};c.code=b;var e=\"inmobi_media_\"+c.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(e=e+\"_\"+a);window.imraid.broadcastEvent(e,c)};a.fireMediaTimeUpdateEvent=function(a,b,c){var e={name:\"timeupdate\",target:{}};e.target.currentTime=b;e.target.duration=c;b=\"inmobi_media_\"+e.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,e)};a.saveContent=function(a,\nb,c){window.imraid.addEventListener(\"saveContent_\"+a,c);sdkController.saveContent(\"window.imraidview\",a,b)};a.cancelSaveContent=function(a){sdkController.cancelSaveContent(\"window.imraidview\",a)};a.disableCloseRegion=function(a){sdkController.disableCloseRegion(\"window.imraidview\",a)};a.fireGalleryImageSelectedEvent=function(a,b,c){var e=new Image;e.src=\"data:image/jpeg;base64,\"+a;e.width=b;e.height=c;window.imraid.broadcastEvent(\"galleryImageSelected\",e)};a.fireCameraPictureCatpturedEvent=function(a,\nb,c){var e=new Image;e.src=\"data:image/jpeg;base64,\"+a;e.width=b;e.height=c;window.imraid.broadcastEvent(\"cameraPictureCaptured\",e)};a.fireMediaCloseEvent=function(a,b,c){var e={name:\"close\"};e.viaUserInteraction=b;e.target={};e.target.currentTime=c;b=\"inmobi_media_\"+e.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,e)};a.fireMediaVolumeChangeEvent=function(a,b,c){var e={name:\"volumechange\",target:{}};e.target.volume=b;e.target.muted=c;b=\"inmobi_media_\"+e.name;\n\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,e)};a.fireDeviceMuteChangeEvent=function(a){window.imraid.broadcastEvent(\"deviceMuted\",a)};a.fireDeviceVolumeChangeEvent=function(a){window.imraid.broadcastEvent(\"deviceVolumeChange\",a)};a.fireHeadphonePluggedEvent=function(a){window.imraid.broadcastEvent(\"headphones\",a)};a.showAlert=function(a){sdkController.showAlert(\"window.imraidview\",a)};a.openExternal=function(b,c){try{600<=getSdkVersionInt()?sdkController.openExternal(\"window.imraidview\",\nb,c):sdkController.openExternal(\"window.imraidview\",b)}catch(e){a.showAlert(\"openExternal: \"+e)}};a.log=function(b){try{sdkController.log(\"window.imraidview\",b)}catch(c){a.showAlert(\"log: \"+c)}};a.getPlatform=function(){return\"android\"};a.asyncPing=function(b){try{sdkController.asyncPing(\"window.imraidview\",b)}catch(c){a.showAlert(\"asyncPing: \"+c)}};a.startListeningDeviceMuteEvents=function(){sdkController.registerDeviceMuteEventListener(\"window.imraidview\")};a.stopListeningDeviceMuteEvents=function(){sdkController.unregisterDeviceMuteEventListener(\"window.imraidview\")};\na.startListeningDeviceVolumeChange=function(){sdkController.registerDeviceVolumeChangeEventListener(\"window.imraidview\")};a.stopListeningDeviceVolumeChange=function(){sdkController.unregisterDeviceVolumeChangeEventListener(\"window.imraidview\")};a.startListeningHeadphonePluggedEvents=function(){sdkController.registerHeadphonePluggedEventListener(\"window.imraidview\")};a.stopListeningHeadphonePluggedEvents=function(){sdkController.unregisterHeadphonePluggedEventListener(\"window.imraidview\")};getSdkVersionInt=\nfunction(){for(var b=a.getSdkVersion().split(\".\"),c=b.length,e=\"\",f=0;f<c;f++)e+=b[f];return parseInt(e)};a.getSdkVersion=function(){return window._im_imaiview.getSdkVersion()};a.supports=function(a){console.log(\"bridge: supports (IMRAID)\");if(\"string\"!=typeof a)window.imraid.broadcastEvent(\"error\",\"Supports method expects string parameter\",\"supports\");else return\"false\"!=sdkController.supports(\"window.imraidview\",a)};a.postToSocial=function(a,b,c,e){a=parseInt(a);isNaN(a)?window.imraid.broadcastEvent(\"error\",\n\"socialType must be an integer\",\"postToSocial\"):(\"string\"!=typeof b&&(b=\"\"),\"string\"!=typeof c&&(c=\"\"),\"string\"!=typeof e&&(e=\"\"),sdkController.postToSocial(\"window.imraidview\",a,b,c,e))};a.incentCompleted=function(a){if(\"object\"!=typeof a||null==a)sdkController.incentCompleted(\"window.imraidview\",null);else try{sdkController.incentCompleted(\"window.imraidview\",JSON.stringify(a))}catch(b){sdkController.incentCompleted(\"window.imraidview\",null)}};a.getOrientation=function(){try{return String(sdkController.getOrientation(\"window.imraidview\"))}catch(b){a.showAlert(\"getOrientation: \"+\nb)}};a.acceptAction=function(b){try{sdkController.acceptAction(\"window.imraidview\",mraidview.stringify(b))}catch(c){a.showAlert(\"acceptAction: \"+c+\", params = \"+b)}};a.rejectAction=function(b){try{sdkController.rejectAction(\"window.imraidview\",mraidview.stringify(b))}catch(c){a.showAlert(\"rejectAction: \"+c+\", params = \"+b)}};a.updateToPassbook=function(b){window.imraid.broadcastEvent(\"error\",\"Method not supported\",\"updateToPassbook\");a.log(\"Method not supported\")};a.isDeviceMuted=function(){return\"false\"!=\nsdkController.isDeviceMuted(\"window.imraidview\")};a.getDeviceVolume=function(){return 603>=getSdkVersionInt()?-1:sdkController.getDeviceVolume(\"window.imraidview\")};a.isHeadPhonesPlugged=function(){return\"false\"!=sdkController.isHeadphonePlugged(\"window.imraidview\")};a.sendSaveContentResult=function(){window.imraid.sendSaveContentResult.apply(window.imraid,arguments)};a.broadcastEvent=function(){window.imraid.broadcastEvent.apply(window.imraid,arguments)};a.disableBackButton=function(a){void 0==a||\n\"boolean\"!=typeof a?console.log(\"disableBackButton called with invalid params\"):sdkController.disableBackButton(\"window.imraidview\",a)};a.isBackButtonDisabled=function(){return sdkController.isBackButtonDisabled(\"window.imraidview\")};a.startListeningForBackButtonPressedEvent=function(){sdkController.registerBackButtonPressedEventListener(\"window.imraidview\")};a.stopListeningForBackButtonPressedEvent=function(){sdkController.unregisterBackButtonPressedEventListener(\"window.imraidview\")};a.hideStatusBar=\nfunction(){};a.setOpaqueBackground=function(){};a.startDownloader=function(a,b,c){682<=getSdkVersionInt()&&sdkController.startDownloader(\"window.imraidview\",a,b,c)};a.registerDownloaderCallbacks=function(){682<=getSdkVersionInt()&&sdkController.registerDownloaderCallbacks(\"window.imraidview\")};a.unregisterDownloaderCallbacks=function(){682<=getSdkVersionInt()&&sdkController.unregisterDownloaderCallbacks(\"window.imraidview\")};a.getDownloadProgress=function(){return 682<=getSdkVersionInt()?sdkController.getDownloadProgress(\"window.imraidview\"):\n-1};a.getDownloadStatus=function(){return 682<=getSdkVersionInt()?sdkController.getDownloadStatus(\"window.imraidview\"):-1};a.fireEvent=function(a){700<=getSdkVersionInt()&&(\"fireSkip\"===a?sdkController.fireSkip(\"window.imraidview\"):\"fireComplete\"===a?sdkController.fireComplete(\"window.imraidview\"):\"showEndCard\"===a&&sdkController.showEndCard(\"window.imraidview\"))};a.saveBlob=function(a){700<=getSdkVersionInt()&&sdkController.saveBlob(\"window.imraidview\",a)};a.getBlob=function(a,b){700<=getSdkVersionInt()&&\nsdkController.getBlob(a,b)};a.setCloseEndCardTracker=function(a){700<=getSdkVersionInt()&&sdkController.setCloseEndCardTracker(\"window.imraidview\",a)}})();\n(function(){var a=window.imraid=new InmobiObj,b=window.imraidview;a.getOrientation=b.getOrientation;a.setOrientationProperties=b.setOrientationProperties;a.getOrientationProperties=b.getOrientationProperties;a.saveContentIDMap={};a.saveContent=function(c,e,d){var k=arguments.length,h,f=null;if(3>k){if(\"function\"===typeof arguments[k-1])h=arguments[k-1];else return;f={reason:1}}else a.saveContentIDMap[c]&&(h=arguments[2],f={reason:11,url:arguments[1]});\"function\"!==!h&&(f?(window.imraid.addEventListener(\"saveContent_failed_\"+\nc,h),window.imraid.sendSaveContentResult(\"saveContent_failed_\"+c,\"failed\",JSON.stringify(f))):(a.removeEventListener(\"saveContent_\"+c),a.saveContentIDMap[c]=!0,b.saveContent(c,e,d)))};a.cancelSaveContent=function(a){b.cancelSaveContent(a)};a.asyncPing=function(c){\"string\"!=typeof c?a.broadcastEvent(\"error\",\"URL is required.\",\"asyncPing\"):b.asyncPing(c)};a.disableCloseRegion=b.disableCloseRegion;a.getSdkVersion=b.getSdkVersion;a.log=function(c){\"undefined\"==typeof c?a.broadcastEvent(\"error\",\"message is required.\",\n\"log\"):\"string\"==typeof c?b.log(c):b.log(JSON.stringify(c))};a.getInMobiAIVersion=function(){return\"2.0\"};a.getVendorName=function(){return\"inmobi\"};a.openExternal=function(a,e){mraidview.detectAndBlockFraud(\"imraid.openExternal\")||b.openExternal(a,e)};a.updateToPassbook=function(c){mraidview.detectAndBlockFraud(\"imraid.updateToPassbook\")||(\"string\"!=typeof c?a.broadcastEvent(\"error\",\"Request must specify a valid URL\",\"updateToPassbook\"):b.updateToPassbook(c))};a.postToSocial=function(a,e,d,k){mraidview.detectAndBlockFraud(\"imraid.postToSocial\")||\nb.postToSocial(a,e,d,k)};a.getPlatform=b.getPlatform;a.incentCompleted=b.incentCompleted;a.loadSKStore=b.loadSKStore;a.showSKStore=function(a){mraidview.detectAndBlockFraud(\"imraid.showSKStore\")||b.showSKStore(a)};a.supports=function(a){return b.supports(a)};a.isDeviceMuted=function(){return!imIsObjValid(a.listeners.deviceMuted)?-1:b.isDeviceMuted()};a.isHeadPhonesPlugged=function(){return!imIsObjValid(a.listeners.headphones)?!1:b.isHeadPhonesPlugged()};a.getDeviceVolume=function(){return b.getDeviceVolume()};\na.setDeviceVolume=function(a){b.setDeviceVolume(a)};a.hideStatusBar=function(){b.hideStatusBar()};a.setOpaqueBackground=function(){b.setOpaqueBackground()};a.disableBackButton=b.disableBackButton;a.isBackButtonDisabled=b.isBackButtonDisabled;a.startDownloader=b.startDownloader;a.getDownloadProgress=b.getDownloadProgress;a.getDownloadStatus=b.getDownloadStatus;a.fireEvent=b.fireEvent;a.saveBlob=b.saveBlob;a.getBlob=b.getBlob;a.setCloseEndCardTracker=b.setCloseEndCardTracker})();\n(function(){var a=window._im_imaiview={ios:{}};window.imaiview=a;a.broadcastEvent=function(){for(var a=Array(arguments.length),c=0;c<arguments.length;c++)a[c]=arguments[c];c=a.shift();try{window.mraid.broadcastEvent(c,a)}catch(e){}};a.getPlatform=function(){return\"android\"};a.getPlatformVersion=function(){return sdkController.getPlatformVersion(\"window.imaiview\")};a.log=function(a){sdkController.log(\"window.imaiview\",a)};a.openEmbedded=function(a){sdkController.openEmbedded(\"window.imaiview\",a)};\na.openExternal=function(a,c){600<=getSdkVersionInt()?sdkController.openExternal(\"window.imaiview\",a,c):sdkController.openExternal(\"window.imaiview\",a)};a.ping=function(a,c){sdkController.ping(\"window.imaiview\",a,c)};a.pingInWebView=function(a,c){sdkController.pingInWebView(\"window.imaiview\",a,c)};a.getSdkVersion=function(){try{var a=sdkController.getSdkVersion(\"window.imaiview\");if(\"string\"==typeof a&&null!=a)return a}catch(c){return\"3.7.0\"}};a.onUserInteraction=function(a){if(\"object\"!=typeof a||\nnull==a)sdkController.onUserInteraction(\"window.imaiview\",null);else try{sdkController.onUserInteraction(\"window.imaiview\",JSON.stringify(a))}catch(c){sdkController.onUserInteraction(\"window.imaiview\",null)}};a.fireAdReady=function(){sdkController.fireAdReady(\"window.imaiview\")};a.fireAdFailed=function(){sdkController.fireAdFailed(\"window.imaiview\")};a.broadcastEvent=function(){window.imai.broadcastEvent.apply(window.imai,arguments)}})();\n(function(){var a=window._im_imaiview;window._im_imai=new InmobiObj;window._im_imai.ios=new InmobiObj;var b=window._im_imai;window.imai=window._im_imai;b.matchString=function(a,b){if(\"string\"!=typeof a||null==a||null==b)return-1;var d=-1;try{d=a.indexOf(b)}catch(k){}return d};b.isHttpUrl=function(a){return\"string\"!=typeof a||null==a?!1:0==b.matchString(a,\"http://\")?!0:0==b.matchString(a,\"https://\")?!0:!1};b.appendTapParams=function(a,e,d){if(!imIsObjValid(e)||!imIsObjValid(d))return a;b.isHttpUrl(a)&&\n(a=-1==b.matchString(a,\"?\")?a+(\"?u-tap-o=\"+e+\",\"+d):a+(\"&u-tap-o=\"+e+\",\"+d));return a};b.performAdClick=function(a,e){e=e||event;if(imIsObjValid(a)){var d=a.clickConfig,k=a.landingConfig;if(!imIsObjValid(d)&&!imIsObjValid(k))b.log(\"click/landing config are invalid, Nothing to process .\"),this.broadcastEvent(\"error\",\"click/landing config are invalid, Nothing to process .\");else{var h=null,f=null,g=null,m=null,n=null,l=null,q=null,p=null;if(imIsObjValid(e))try{m=e.changedTouches[0].pageX,n=e.changedTouches[0].pageY}catch(r){n=\nm=0}imIsObjValid(k)?imIsObjValid(d)?(l=k.url,q=k.fallbackUrl,p=k.urlType,h=d.url,f=d.pingWV,g=d.fr):(l=k.url,p=k.urlType):(l=d.url,p=d.urlType);d=b.getPlatform();try{if(\"boolean\"!=typeof g&&\"number\"!=typeof g||null==g)g=!0;if(0>g||1<g)g=!0;if(\"boolean\"!=typeof f&&\"number\"!=typeof f||null==f)f=!0;if(0>f||1<f)f=!0;if(\"number\"!=typeof p||null==p)p=0;h=b.appendTapParams(h,m,n);imIsObjValid(h)?!0==f?b.pingInWebView(h,g):b.ping(h,g):b.log(\"clickurl provided is null.\");if(imIsObjValid(l))switch(imIsObjValid(h)||\n(l=b.appendTapParams(l,m,n)),p){case 1:b.openEmbedded(l);break;case 2:\"ios\"==d?b.ios.openItunesProductView(l):this.broadcastEvent(\"error\",\"Cannot process openItunesProductView for os\"+d);break;default:b.openExternal(l,q)}else b.log(\"Landing url provided is null.\")}catch(s){}}}else b.log(\" invalid config, nothing to process .\"),this.broadcastEvent(\"error\",\"invalid config, nothing to process .\")};b.performActionClick=function(a,e){e=e||event;if(imIsObjValid(a)){var d=a.clickConfig,k=a.landingConfig;\nif(!imIsObjValid(d)&&!imIsObjValid(k))b.log(\"click/landing config are invalid, Nothing to process .\"),this.broadcastEvent(\"error\",\"click/landing config are invalid, Nothing to process .\");else{var h=null,f=null,g=null,m=null,n=null;if(imIsObjValid(e))try{m=e.changedTouches[0].pageX,n=e.changedTouches[0].pageY}catch(l){n=m=0}imIsObjValid(d)&&(h=d.url,f=d.pingWV,g=d.fr);try{if(\"boolean\"!=typeof g&&\"number\"!=typeof g||null==g)g=!0;if(0>g||1<g)g=!0;if(\"boolean\"!=typeof f&&\"number\"!=typeof f||null==f)f=\n!0;if(0>f||1<f)f=!0;h=b.appendTapParams(h,m,n);imIsObjValid(h)?!0==f?b.pingInWebView(h,g):b.ping(h,g):b.log(\"clickurl provided is null.\");b.onUserInteraction(k)}catch(q){}}}else b.log(\" invalid config, nothing to process .\"),this.broadcastEvent(\"error\",\"invalid config, nothing to process .\")};b.getVersion=function(){return\"1.0\"};b.getPlatform=a.getPlatform;b.getPlatformVersion=a.getPlatformVersion;b.log=a.log;b.openEmbedded=function(b){mraidview.detectAndBlockFraud(\"imai.openEmbedded\")||a.openEmbedded(b)};\nb.openExternal=function(b,e){mraidview.detectAndBlockFraud(\"imai.openExternal\")||a.openExternal(b,e)};b.ping=a.ping;b.pingInWebView=a.pingInWebView;b.onUserInteraction=a.onUserInteraction;b.getSdkVersion=a.getSdkVersion;b.loadSKStore=a.loadSKStore;b.showSKStore=function(b){mraidview.detectAndBlockFraud(\"imai.showSKStore\")||a.showSKStore(b)};b.ios.openItunesProductView=function(b){mraidview.detectAndBlockFraud(\"imai.ios.openItunesProductView\")||a.ios.openItunesProductView(b)};b.fireAdReady=a.fireAdReady;\nb.fireAdFailed=a.fireAdFailed})();";
        }
        return strC;
    }

    public void safedk_RenderView_a_8c7c12f9dba5aabbadaac8c0036bd1dc(final String p0, String p1, final String p2, String p3, String p4, String p5, String p6, final String p7, String p8, String p9, final String p10) {
        final i iVar = this.i;
        final Context containerContext = getContainerContext();
        final int iA = com.inmobi.rendering.mraid.a.a(containerContext);
        GregorianCalendar gregorianCalendarB = com.inmobi.rendering.mraid.a.b(p2);
        if (gregorianCalendarB != null) {
            new StringBuilder("Event start: ").append(gregorianCalendarB.get(1)).append("-").append(gregorianCalendarB.get(2)).append("-").append(gregorianCalendarB.get(5));
            GregorianCalendar gregorianCalendarB2 = com.inmobi.rendering.mraid.a.b(p3);
            if (gregorianCalendarB2 == null) {
                return;
            }
            new StringBuilder("Event end: ").append(gregorianCalendarB2.get(1)).append("-").append(gregorianCalendarB2.get(2)).append("-").append(gregorianCalendarB2.get(5));
            Intent intentSafedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0 = safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(new Intent("android.intent.action.INSERT"), CalendarContract.Events.CONTENT_URI), "calendar_id", p1), "beginTime", gregorianCalendarB.getTimeInMillis()), "endTime", gregorianCalendarB2.getTimeInMillis()), "allDay", false), "title", p5), "eventLocation", p4), "description", p6);
            if (p8.equals("transparent")) {
                safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intentSafedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0, "availability", 1);
            } else if (p8.equals("opaque")) {
                safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intentSafedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0, "availability", 0);
            }
            String strA = i.a(p9);
            if (strA.length() != 0) {
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intentSafedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0, "rrule", strA);
            }
            int iA2 = InMobiAdActivity.a(intentSafedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0, new InMobiAdActivity.a() { // from class: com.inmobi.rendering.mraid.i.1
                @Override // com.inmobi.rendering.InMobiAdActivity.a
                public final void a() {
                    int timeInMillis;
                    String unused = i.b;
                    if (iA == com.inmobi.rendering.mraid.a.a(containerContext)) {
                        String unused2 = i.b;
                        return;
                    }
                    ContentValues contentValues = new ContentValues();
                    switch (p7) {
                        case "tentative":
                            contentValues.put("eventStatus", (Integer) 0);
                            break;
                        case "confirmed":
                            contentValues.put("eventStatus", (Integer) 1);
                            break;
                        case "cancelled":
                            contentValues.put("eventStatus", (Integer) 2);
                            break;
                    }
                    ContentResolver contentResolver = containerContext.getContentResolver();
                    contentResolver.update(ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, com.inmobi.rendering.mraid.a.a(containerContext)), contentValues, null, null);
                    if (p10 != null && !"".equals(p10)) {
                        try {
                            if (p10.startsWith("+")) {
                                timeInMillis = Integer.parseInt(p10.substring(1)) / 60000;
                            } else {
                                timeInMillis = Integer.parseInt(p10) / 60000;
                            }
                        } catch (NumberFormatException e) {
                            GregorianCalendar gregorianCalendarB3 = com.inmobi.rendering.mraid.a.b(p10);
                            if (gregorianCalendarB3 == null) {
                                String unused3 = i.b;
                                new StringBuilder("Invalid reminder date provided. date string: ").append(p10);
                                return;
                            } else {
                                timeInMillis = ((int) (gregorianCalendarB3.getTimeInMillis() - com.inmobi.rendering.mraid.a.b(p2).getTimeInMillis())) / 60000;
                                if (timeInMillis > 0) {
                                    i.this.a.b(p0, "Reminder format is incorrect. Reminder can be set only before the event starts", ab.bx);
                                    return;
                                }
                            }
                        }
                        int i = -timeInMillis;
                        contentResolver.delete(CalendarContract.Reminders.CONTENT_URI, "event_id=?", new String[]{new StringBuilder().append(com.inmobi.rendering.mraid.a.a(containerContext)).toString()});
                        if (i < 0) {
                            i.this.a.b(p0, "Reminder format is incorrect. Reminder can be set only before the event starts", ab.bx);
                            return;
                        }
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("event_id", Integer.valueOf(com.inmobi.rendering.mraid.a.a(containerContext)));
                        contentValues2.put("method", (Integer) 1);
                        contentValues2.put("minutes", Integer.valueOf(i));
                        contentResolver.insert(CalendarContract.Reminders.CONTENT_URI, contentValues2);
                    }
                }
            });
            Intent intent = new Intent(containerContext, (Class<?>) InMobiAdActivity.class);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 103);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "id", iA2);
            com.inmobi.commons.a.a.a(containerContext, intent);
        }
    }

    public static void safedk_RenderView_d_2f50dbac2bc1b69b0facb7c4b7f25b50() {
    }

    public void safedk_RenderView_a_84597478bb4498e607912ac6d1356b92() {
        this.P = false;
        try {
            getClass().getMethod("setLayerType", Integer.TYPE, Paint.class).invoke(this, 1, null);
        } catch (IllegalAccessException e) {
        } catch (IllegalArgumentException e2) {
        } catch (NoSuchMethodException e3) {
        } catch (InvocationTargetException e4) {
        }
    }

    @TargetApi(16)
    public boolean safedk_RenderView_d_0be7cd67d767ea747cd4916b77cc8f07(String p0) {
        switch (p0) {
            case "redirectFraudDetection":
            case "postToSocial":
            case "playVideo":
            case "saveContent":
                return true;
            case "inlineVideo":
            case "html5video":
                return this.F && this.P;
            case "calendar":
                Intent intent = new Intent("android.intent.action.VIEW");
                safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(intent, MraidNativeCommandHandler.ANDROID_CALENDAR_CONTENT_TYPE);
                return getContainerContext().getPackageManager().resolveActivity(intent, 65536) != null && com.inmobi.commons.a.a.b(com.inmobi.commons.a.a.b(), "android.permission.WRITE_CALENDAR") && com.inmobi.commons.a.a.b(com.inmobi.commons.a.a.b(), "android.permission.READ_CALENDAR");
            default:
                return false;
        }
    }

    int safedk_RenderView_getDownloadProgress_2524214f0bc581e19646b2760961fa9f() {
        getReferenceContainer().getApkDownloader();
        return 0;
    }

    int safedk_RenderView_getDownloadStatus_88f9adb754bfc07c632889da91dd0d7b() {
        getReferenceContainer().getApkDownloader();
        return -2;
    }

    static void safedk_RenderView_e_9d2ea5a558d292820ed36c77183e43bc() {
    }

    static void safedk_RenderView_f_c1c440cc5bee25545841e2f689f698e2() {
    }

    public void safedk_RenderView_a_2af7eb903bac1bf2d3831a526da5769b(String p0, String p1, String p2) {
        a(p0, p1 + "(" + p2 + ");");
    }

    void safedk_RenderView_setCloseEndCardTracker_622d917a50ce4d94c823993197ced4e6(String p0) {
        NativeVideoWrapper nativeVideoWrapper;
        bb bbVar;
        AdContainer referenceContainer = getReferenceContainer();
        if (!(referenceContainer instanceof ba) || (nativeVideoWrapper = (NativeVideoWrapper) ((ba) referenceContainer).getVideoContainerView()) == null || (bbVar = (bb) nativeVideoWrapper.getVideoView().getTag()) == null || bbVar.b() == null || bbVar.b().f() == null) {
            return;
        }
        bbVar.b().f().a(new NativeTracker(p0, 0, NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_END_CARD_CLOSE, null));
    }

    public void safedk_RenderView_setExpandProperties_48cfbf6e4abf950963232861aed9eea9(com.inmobi.rendering.mraid.b p0) {
        if (p0.b) {
            setUseCustomClose(p0.a);
        }
        this.G = p0;
    }

    static void safedk_RenderView_a_de8c369f1389c76e186b79321c2a0461(RenderView p0, String p1) {
        inMobiNetworkBridge.webviewLoadUrl(p0, p1);
    }

    static void safedk_RenderView_b_dfd2a82a8a36ec0688559fea90c6169e(RenderView p0, String p1) {
        p0.evaluateJavascript(p1, null);
    }

    static void safedk_RenderView_i_9b9339d5cfbf309adf4d0a6c57f80c99(RenderView p0) {
        p0.c("window.mraidview.detectAndBlockFraud('redirect')");
    }

    static void safedk_RenderView_l_0186f1520ebcc4ed8270eded786a717f(RenderView p0) {
        p0.c("window.imaiview.broadcastEvent('ready');");
        p0.c("window.mraidview.broadcastEvent('ready');");
    }

    static boolean safedk_RenderView_a_e946252cd64be080dfd4291a5ab29507(RenderView p0, JsResult p1) {
        com.inmobi.ads.b.h renderingConfig = p0.getRenderingConfig();
        if (renderingConfig != null && renderingConfig.k) {
            return true;
        }
        p1.cancel();
        p0.c("window.mraidview.popupBlocked('popupBlocked')");
        return false;
    }
}
