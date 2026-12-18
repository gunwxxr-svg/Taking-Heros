package com.inmobi.rendering;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.inmobi.ads.AdContainer;
import com.inmobi.ads.NativeVideoView;
import com.inmobi.ads.NativeVideoWrapper;
import com.inmobi.ads.ad;
import com.inmobi.ads.ak;
import com.inmobi.ads.ba;
import com.inmobi.ads.bb;
import com.inmobi.ads.bw;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiCameraBridge;
import com.safedk.android.internal.partials.inMobiNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ClickableViewAccessibility"})
@TargetApi(15)
public class InMobiAdActivity extends Activity {

    @SuppressLint({"UseSparseArrays"})
    public static Map<Integer, a> b;

    @SuppressLint({"UseSparseArrays"})
    public static Map<Integer, Intent> c;
    public static Integer d;

    @SuppressLint({"UseSparseArrays"})
    public static Map<Integer, b> e;
    public static Integer f;
    private static final String g = null;
    private static SparseArray<AdContainer> h;
    private static RenderView i;
    private static RenderView.a j;
    public boolean a;
    private AdContainer k;
    private RenderView l;
    private CustomView m;
    private CustomView n;
    private NativeVideoView o;
    private int p;
    private int q;
    private boolean r;
    private boolean s;

    /* JADX INFO: loaded from: classes5.dex */
    public interface a {
        void a();
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface b {
        void a(int[] iArr);
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/InMobiAdActivity;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/InMobiAdActivity;-><clinit>()V");
            safedk_InMobiAdActivity_clinit_8e5648ef1677864f9a493ddb83c3eeea();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/InMobiAdActivity;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InMobiAdActivity() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/InMobiAdActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/InMobiAdActivity;-><init>()V");
    }

    public static void safedk_InMobiAdActivity_startActivityForResult_f9b7f5f739f8df778f141808bd688547(Activity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/inmobi/rendering/InMobiAdActivity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.b.l);
        inMobiCameraBridge.activityStartActivityForResult(p0, p1, p2);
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

    public static String[] safedk_Intent_getStringArrayExtra_9817543439f9e58be2bf9cf43f4c5d66(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringArrayExtra(Ljava/lang/String;)[Ljava/lang/String;");
        return p0 == null ? (String[]) DexBridge.generateEmptyObject("[Ljava/lang/String;") : p0.getStringArrayExtra(p1);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static boolean safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z");
        if (p0 == null) {
            return false;
        }
        return p0.hasExtra(p1);
    }

    public static Intent safedk_Intent_putExtra_79a417990f9665d4b09e93cd56efbd11(Intent p0, String p1, String[] p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(com.safedk.android.utils.b.l);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    @TargetApi(23)
    protected void onCreate(Bundle bundle) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/InMobiAdActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/InMobiAdActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_InMobiAdActivity_onCreate_8a6a7f918f9fdd65dad71d7796c1dda1(bundle);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/InMobiAdActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/InMobiAdActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/InMobiAdActivity;->onDestroy()V");
        safedk_InMobiAdActivity_onDestroy_655d18001ad39c458e0adfd27baabfd8();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/InMobiAdActivity;->onDestroy()V");
    }

    private InMobiAdActivity(StartTimeStats p1) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/InMobiAdActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/rendering/InMobiAdActivity;-><init>()V")) {
            this.a = false;
            this.r = false;
            this.s = false;
        }
    }

    static /* synthetic */ boolean c(InMobiAdActivity inMobiAdActivity) {
        inMobiAdActivity.a = true;
        return true;
    }

    static void safedk_InMobiAdActivity_clinit_8e5648ef1677864f9a493ddb83c3eeea() {
        g = InMobiAdActivity.class.getSimpleName();
        h = new SparseArray<>();
        b = new HashMap();
        c = new HashMap();
        d = 0;
        e = new HashMap();
        f = 0;
    }

    public static int a(AdContainer adContainer) {
        int iHashCode = adContainer.hashCode();
        h.put(iHashCode, adContainer);
        return iHashCode;
    }

    public static void a(@NonNull Object obj) {
        h.remove(obj.hashCode());
    }

    public static void a(RenderView renderView) {
        i = renderView;
    }

    public static void a(RenderView.a aVar) {
        j = aVar;
    }

    public static int a(Intent intent, a aVar) {
        d = Integer.valueOf(d.intValue() + 1);
        b.put(d, aVar);
        c.put(d, intent);
        return d.intValue();
    }

    public static void a(String[] strArr, b bVar) {
        try {
            if (!com.inmobi.commons.a.a.a()) {
                return;
            }
            f = Integer.valueOf(f.intValue() + 1);
            e.put(f, bVar);
            int iIntValue = f.intValue();
            Intent intent = new Intent(com.inmobi.commons.a.a.b(), (Class<?>) InMobiAdActivity.class);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 104);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "id", iIntValue);
            safedk_Intent_putExtra_79a417990f9665d4b09e93cd56efbd11(intent, ApiHelperImpl.PARAM_PERMISSIONS, strArr);
            com.inmobi.commons.a.a.a(com.inmobi.commons.a.a.b(), intent);
        } catch (Exception e2) {
            new StringBuilder("SDK encountered unexpected error while requesting permissions; ").append(e2.getMessage());
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!this.a) {
            if (100 == this.p) {
                if (this.l != null && this.l.getFullScreenEventsListener() != null) {
                    try {
                        if (!this.r) {
                            this.r = true;
                            this.l.getFullScreenEventsListener().a(this.l);
                        }
                    } catch (Exception e2) {
                    }
                }
            } else if (this.q == 200 && 102 == this.p) {
                if (this.k != null && this.k.getFullScreenEventsListener() != null) {
                    try {
                        if (!this.r) {
                            this.r = true;
                            this.k.getFullScreenEventsListener().a(null);
                        }
                    } catch (Exception e3) {
                    }
                }
            } else if (201 == this.q) {
                if ((this.k instanceof ba) && this.o != null) {
                    final bb bbVar = (bb) this.o.getTag();
                    if (bbVar != null && this.s) {
                        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.inmobi.rendering.InMobiAdActivity.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (InMobiAdActivity.this.k.getRenderingProperties().a != AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN || !((Boolean) bbVar.v.get("didCompleteQ4")).booleanValue()) {
                                    InMobiAdActivity.this.o.start();
                                }
                            }
                        }, 50L);
                    }
                    if (this.k.getFullScreenEventsListener() != null) {
                        try {
                            if (!this.r) {
                                this.r = true;
                                this.k.getFullScreenEventsListener().a(bbVar);
                            }
                        } catch (Exception e4) {
                            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e4));
                        }
                    }
                } else if (this.k instanceof ad) {
                    try {
                        if (!this.r) {
                            this.r = true;
                            this.k.getFullScreenEventsListener().a(null);
                        }
                    } catch (Exception e5) {
                        com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e5));
                    }
                }
            }
            this.s = false;
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        if (!this.a && 102 == this.p && this.k != null) {
            bw viewableAd = this.k.getViewableAd();
            if (200 == this.q) {
                if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN == this.k.getRenderingProperties().a) {
                    try {
                        viewableAd.a(this.m, this.n);
                        return;
                    } catch (Exception e2) {
                        new StringBuilder("SDK encountered unexpected error in enabling impression tracking on this ad: ").append(e2.getMessage());
                        if (this.k.getFullScreenEventsListener() != null) {
                            this.k.getFullScreenEventsListener().a();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (201 == this.q) {
                try {
                    com.inmobi.ads.b bVar = new com.inmobi.ads.b();
                    com.inmobi.commons.core.configs.b.a().a(bVar, (com.inmobi.commons.core.configs.b.c) null);
                    if (viewableAd.b() != null) {
                        if (this.k instanceof ba) {
                            bb bbVar = (bb) this.o.getTag();
                            if (bbVar == null) {
                                return;
                            }
                            com.inmobi.ads.b.k kVar = bVar.o;
                            kVar.g = bbVar.G.containsKey("time") ? ((Integer) bbVar.G.get("time")).intValue() : kVar.g;
                            viewableAd.a(new View[0]);
                            return;
                        }
                        if (this.k instanceof ad) {
                            try {
                                viewableAd.a(new View[0]);
                            } catch (Exception e3) {
                                new StringBuilder("SDK encountered unexpected error in enabling impression tracking on this ad: ").append(e3.getMessage());
                                if (this.k.getFullScreenEventsListener() != null) {
                                    this.k.getFullScreenEventsListener().a();
                                }
                            }
                        }
                    }
                } catch (Exception e4) {
                    new StringBuilder("SDK encountered unexpected error in enabling impression tracking on this ad: ").append(e4.getMessage());
                    if (this.k.getFullScreenEventsListener() != null) {
                        this.k.getFullScreenEventsListener().a();
                    }
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e4));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0288 A[Catch: Exception -> 0x02c7, TryCatch #0 {Exception -> 0x02c7, blocks: (B:61:0x01e8, B:63:0x0219, B:65:0x0279, B:67:0x0281, B:70:0x028b, B:72:0x0291, B:73:0x0294, B:75:0x029a, B:76:0x029d, B:69:0x0288, B:77:0x02b7, B:79:0x02c2, B:86:0x02ef, B:88:0x02fd, B:90:0x032f, B:92:0x0335, B:93:0x033c, B:95:0x0342, B:97:0x034c, B:99:0x0363, B:100:0x036a, B:102:0x036e, B:108:0x0390, B:104:0x0379, B:106:0x0386, B:107:0x0389, B:109:0x039a, B:111:0x03a2, B:112:0x03ab), top: B:132:0x01e8 }] */
    @TargetApi(23)
    protected void safedk_InMobiAdActivity_onCreate_8a6a7f918f9fdd65dad71d7796c1dda1(Bundle p0) {
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36;
        String[] strArrSafedk_Intent_getStringArrayExtra_9817543439f9e58be2bf9cf43f4c5d66;
        NativeVideoWrapper nativeVideoWrapper;
        com.inmobi.ads.b bVar;
        super.onCreate(p0);
        if (!com.inmobi.commons.a.a.a()) {
            finish();
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "Session not found, AdActivity will be closed");
            return;
        }
        this.r = false;
        this.p = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 102);
        if (this.p == 100) {
            String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), "com.inmobi.rendering.InMobiAdActivity.IN_APP_BROWSER_URL");
            this.l = new RenderView(this, new AdContainer.RenderingProperties(AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN), null, null);
            RenderView.a listener = RenderView.a;
            if (i != null) {
                listener = i.getListener();
                bVar = i.getAdConfig();
            } else {
                bVar = new com.inmobi.ads.b();
                if (j != null) {
                    listener = j;
                }
            }
            this.l.setIsInAppBrowser(true);
            this.l.a(listener, bVar);
            RelativeLayout relativeLayout = new RelativeLayout(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(10);
            layoutParams.addRule(2, 65533);
            relativeLayout.setBackgroundColor(-1);
            View view = this.l;
            if (view != null) {
                relativeLayout.addView(view, layoutParams);
            }
            float f2 = com.inmobi.commons.core.utilities.b.c.a().c;
            LinearLayout linearLayout = new LinearLayout(this);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, (int) (48.0f * f2));
            linearLayout.setOrientation(0);
            linearLayout.setId(65533);
            linearLayout.setWeightSum(100.0f);
            linearLayout.setBackgroundResource(R.drawable.bottom_bar);
            linearLayout.setBackgroundColor(-7829368);
            layoutParams2.addRule(12);
            if (linearLayout != null) {
                relativeLayout.addView(linearLayout, layoutParams2);
            }
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
            layoutParams3.weight = 25.0f;
            CustomView customView = new CustomView(this, f2, 2);
            customView.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.rendering.InMobiAdActivity.2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        view2.setBackgroundColor(-7829368);
                        InMobiAdActivity.c(InMobiAdActivity.this);
                        InMobiAdActivity.this.finish();
                    } else if (motionEvent.getAction() == 0) {
                        view2.setBackgroundColor(-16711681);
                    }
                    return true;
                }
            });
            if (customView != null) {
                linearLayout.addView(customView, layoutParams3);
            }
            CustomView customView2 = new CustomView(this, f2, 3);
            customView2.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.rendering.InMobiAdActivity.3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        view2.setBackgroundColor(-7829368);
                        InMobiAdActivity.this.l.reload();
                    } else if (motionEvent.getAction() == 0) {
                        view2.setBackgroundColor(-16711681);
                    }
                    return true;
                }
            });
            if (customView2 != null) {
                linearLayout.addView(customView2, layoutParams3);
            }
            CustomView customView3 = new CustomView(this, f2, 4);
            customView3.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.rendering.InMobiAdActivity.4
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        view2.setBackgroundColor(-7829368);
                        if (InMobiAdActivity.this.l.canGoBack()) {
                            InMobiAdActivity.this.l.goBack();
                        } else {
                            InMobiAdActivity.c(InMobiAdActivity.this);
                            InMobiAdActivity.this.finish();
                        }
                    } else if (motionEvent.getAction() == 0) {
                        view2.setBackgroundColor(-16711681);
                    }
                    return true;
                }
            });
            if (customView3 != null) {
                linearLayout.addView(customView3, layoutParams3);
            }
            CustomView customView4 = new CustomView(this, f2, 6);
            customView4.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.rendering.InMobiAdActivity.5
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        view2.setBackgroundColor(-7829368);
                        if (InMobiAdActivity.this.l.canGoForward()) {
                            InMobiAdActivity.this.l.goForward();
                        }
                    } else if (motionEvent.getAction() == 0) {
                        view2.setBackgroundColor(-16711681);
                    }
                    return true;
                }
            });
            if (customView4 != null) {
                linearLayout.addView(customView4, layoutParams3);
            }
            setContentView(relativeLayout);
            inMobiNetworkBridge.webviewLoadUrl(this.l, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
            this.l.setFullScreenActivityContext(this);
            return;
        }
        if (this.p == 102) {
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX")) {
                this.k = h.get(safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", -1));
                if (this.k == null) {
                    finish();
                    return;
                }
                this.q = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", 0);
                if (this.q == 0) {
                    if (this.k.getFullScreenEventsListener() != null) {
                        this.k.getFullScreenEventsListener().a();
                    }
                    finish();
                    return;
                }
                if (safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(getIntent(), "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", false)) {
                    requestWindowFeature(1);
                    getWindow().setFlags(1024, 1024);
                }
                if ((200 == this.q && !"html".equals(this.k.getMarkupType())) || (201 == this.q && !"inmobiJson".equals(this.k.getMarkupType()))) {
                    if (this.k.getFullScreenEventsListener() != null) {
                        this.k.getFullScreenEventsListener().a();
                    }
                    finish();
                    return;
                }
                try {
                    this.k.setFullScreenActivityContext(this);
                    FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
                    RelativeLayout relativeLayout2 = new RelativeLayout(getApplicationContext());
                    relativeLayout2.setId(65534);
                    float f3 = com.inmobi.commons.core.utilities.b.c.a().c;
                    if ("html".equals(this.k.getMarkupType())) {
                        relativeLayout2.setBackgroundColor(0);
                        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -1);
                        layoutParams4.addRule(10);
                        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams((int) (50.0f * f3), (int) (50.0f * f3));
                        layoutParams5.addRule(11);
                        this.m = new CustomView(this, f3, 0);
                        this.m.setId(65532);
                        this.m.setOnClickListener(new View.OnClickListener() { // from class: com.inmobi.rendering.InMobiAdActivity.6
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                InMobiAdActivity.c(InMobiAdActivity.this);
                                try {
                                    InMobiAdActivity.this.k.b();
                                } catch (Exception e2) {
                                    String unused = InMobiAdActivity.g;
                                    new StringBuilder("Encountered unexpected error in processing close request: ").append(e2.getMessage());
                                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error in processing close request");
                                }
                            }
                        });
                        this.n = new CustomView(this, f3, 1);
                        this.n.setId(65531);
                        this.n.setOnClickListener(new View.OnClickListener() { // from class: com.inmobi.rendering.InMobiAdActivity.7
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                InMobiAdActivity.c(InMobiAdActivity.this);
                                try {
                                    InMobiAdActivity.this.k.b();
                                } catch (Exception e2) {
                                    String unused = InMobiAdActivity.g;
                                    new StringBuilder("Encountered unexpected error in processing close request: ").append(e2.getMessage());
                                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error in processing close request");
                                }
                            }
                        });
                        View viewA = this.k.getViewableAd().a();
                        if (viewA != null) {
                            ViewGroup viewGroup = (ViewGroup) viewA.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(viewA);
                                if (viewA != null) {
                                    relativeLayout2.addView(viewA, layoutParams4);
                                }
                            } else {
                                relativeLayout2.addView(viewA, layoutParams4);
                            }
                            CustomView customView5 = this.m;
                            if (customView5 != null) {
                                relativeLayout2.addView(customView5, layoutParams5);
                            }
                            CustomView customView6 = this.n;
                            if (customView6 != null) {
                                relativeLayout2.addView(customView6, layoutParams5);
                            }
                            ((RenderView) this.k).a(((RenderView) this.k).p);
                            ((RenderView) this.k).b(((RenderView) this.k).m);
                        }
                    } else {
                        if (!"inmobiJson".equals(this.k.getMarkupType())) {
                            if (this.k.getFullScreenEventsListener() != null) {
                                this.k.getFullScreenEventsListener().a();
                            }
                            finish();
                            return;
                        }
                        AdContainer.RenderingProperties.PlacementType placementType = this.k.getRenderingProperties().a;
                        relativeLayout2.setBackgroundColor(-16777216);
                        ak akVar = (ak) this.k.getDataModel();
                        Point point = akVar.d.c.a;
                        com.inmobi.commons.core.configs.b.a().a(new com.inmobi.ads.b(), (com.inmobi.commons.core.configs.b.c) null);
                        bw viewableAd = this.k.getViewableAd();
                        View viewB = akVar.c ? viewableAd.b() : null;
                        View viewA2 = viewB == null ? viewableAd.a(null, relativeLayout2, false) : viewB;
                        if ((this.k instanceof ba) && (nativeVideoWrapper = (NativeVideoWrapper) this.k.getVideoContainerView()) != null) {
                            this.o = nativeVideoWrapper.getVideoView();
                            this.o.requestFocus();
                            bb bbVar = (bb) this.o.getTag();
                            if (bbVar.y != null) {
                                bbVar.a((bb) bbVar.y);
                            }
                            if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE == placementType) {
                                bbVar.v.put("placementType", AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE);
                            } else {
                                bbVar.v.put("placementType", AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN);
                            }
                        }
                        if (viewA2 != null) {
                            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(point.x, point.y);
                            if (viewA2 != null) {
                                relativeLayout2.addView(viewA2, layoutParams6);
                            }
                        }
                        this.k.setRequestedScreenOrientation();
                    }
                    ViewGroup.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -1);
                    if (relativeLayout2 != null) {
                        frameLayout.addView(relativeLayout2, layoutParams7);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    this.k.setFullScreenActivityContext(null);
                    if (this.k.getFullScreenEventsListener() != null) {
                        this.k.getFullScreenEventsListener().a();
                    }
                    finish();
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
                    return;
                }
            }
            return;
        }
        if (this.p == 103) {
            int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), "id", -1);
            if (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37 != -1) {
                safedk_InMobiAdActivity_startActivityForResult_f9b7f5f739f8df778f141808bd688547(this, c.get(Integer.valueOf(iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37)), iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37);
                return;
            }
            return;
        }
        if (this.p == 104 && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), "id", -1)) != -1 && (strArrSafedk_Intent_getStringArrayExtra_9817543439f9e58be2bf9cf43f4c5d66 = safedk_Intent_getStringArrayExtra_9817543439f9e58be2bf9cf43f4c5d66(getIntent(), ApiHelperImpl.PARAM_PERMISSIONS)) != null && strArrSafedk_Intent_getStringArrayExtra_9817543439f9e58be2bf9cf43f4c5d66.length > 0 && Build.VERSION.SDK_INT >= 23) {
            com.inmobi.commons.core.utilities.a.b();
            requestPermissions(strArrSafedk_Intent_getStringArrayExtra_9817543439f9e58be2bf9cf43f4c5d66, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36);
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        if (!this.a) {
            this.s = true;
            if (this.o != null) {
                this.o.pause();
            }
        }
    }

    protected void safedk_InMobiAdActivity_onDestroy_655d18001ad39c458e0adfd27baabfd8() {
        bb bbVar;
        if (this.a) {
            if (100 == this.p) {
                if (this.l != null && this.l.getFullScreenEventsListener() != null) {
                    try {
                        this.l.getFullScreenEventsListener().b(this.l);
                        this.l.destroy();
                        this.l = null;
                    } catch (Exception e2) {
                    }
                }
            } else if (102 == this.p && this.k != null && this.k.getFullScreenEventsListener() != null) {
                if (200 == this.q) {
                    try {
                        this.k.getFullScreenEventsListener().b(null);
                    } catch (Exception e3) {
                        new StringBuilder("Encountered unexpected error in onAdScreenDismissed handler: ").append(e3.getMessage());
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error while finishing fullscreen view");
                    }
                } else if (201 == this.q && Build.VERSION.SDK_INT >= 15) {
                    if (this.k instanceof ba) {
                        NativeVideoWrapper nativeVideoWrapper = (NativeVideoWrapper) ((ba) this.k).getVideoContainerView();
                        if (nativeVideoWrapper != null) {
                            try {
                                this.k.getFullScreenEventsListener().b((bb) nativeVideoWrapper.getVideoView().getTag());
                            } catch (Exception e4) {
                                new StringBuilder("Encountered unexpected error in onAdScreenDismissed handler: ").append(e4.getMessage());
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error while finishing fullscreen view");
                                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e4));
                            }
                        }
                    } else if (this.k instanceof ad) {
                        try {
                            this.k.getFullScreenEventsListener().b(null);
                        } catch (Exception e5) {
                            new StringBuilder("Encountered unexpected error in onAdScreenDismissed handler: ").append(e5.getMessage());
                            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error while finishing fullscreen view");
                            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e5));
                        }
                    }
                }
            }
            if (this.k != null) {
                this.k.destroy();
                this.k = null;
            }
        } else if (100 != this.p && 102 == this.p && this.k != null) {
            if (200 == this.q) {
                RenderView renderView = (RenderView) this.k;
                renderView.setFullScreenActivityContext(null);
                try {
                    renderView.b();
                } catch (Exception e6) {
                    new StringBuilder("Encountered unexpected error in processing close request: ").append(e6.getMessage());
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error in processing close request");
                }
            } else if (201 == this.q && Build.VERSION.SDK_INT >= 15) {
                if (this.k instanceof ba) {
                    ba baVar = (ba) this.k;
                    if (this.o != null && (bbVar = (bb) this.o.getTag()) != null) {
                        if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN == baVar.b.a) {
                            this.o.a();
                        }
                        if (this.k.getFullScreenEventsListener() != null) {
                            try {
                                this.k.getFullScreenEventsListener().b(bbVar);
                            } catch (Exception e7) {
                                new StringBuilder("Encountered unexpected error in onAdScreenDismissed handler: ").append(e7.getMessage());
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error while finishing fullscreen view");
                                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e7));
                            }
                        }
                    }
                } else if ((this.k instanceof ad) && this.k.getFullScreenEventsListener() != null) {
                    try {
                        this.k.getFullScreenEventsListener().b(null);
                    } catch (Exception e8) {
                        new StringBuilder("Encountered unexpected error in onAdScreenDismissed handler: ").append(e8.getMessage());
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error while finishing fullscreen view");
                        com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e8));
                    }
                }
            }
            a((Object) this.k);
            this.k.destroy();
            this.k = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.l != null) {
            RenderView renderView = this.l;
            if (!"Resized".equals(renderView.d) || renderView.getResizeProperties() == null) {
                return;
            }
            renderView.g.a();
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        a aVarRemove = b.remove(Integer.valueOf(i2));
        if (aVarRemove != null) {
            c.remove(Integer.valueOf(i2));
            aVarRemove.a();
            this.a = true;
            finish();
        }
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        super.onMultiWindowModeChanged(z);
        if (!z) {
            if (this.l != null) {
                this.l.setOrientationProperties(this.l.getOrientationProperties());
            }
            if (this.k != null) {
                this.k.setRequestedScreenOrientation();
            }
        }
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        super.onMultiWindowModeChanged(z, configuration);
        onMultiWindowModeChanged(z);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        com.inmobi.commons.core.utilities.a.c();
        b bVarRemove = e.remove(Integer.valueOf(i2));
        if (bVarRemove != null) {
            bVarRemove.a(iArr);
        }
        finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.p == 102) {
            if (this.k != null && !this.k.c()) {
                if (200 == this.q) {
                    RenderView renderView = (RenderView) this.k;
                    if (renderView == null) {
                        return;
                    }
                    if (renderView.r != null) {
                        renderView.a(renderView.r, "broadcastEvent('backButtonPressed')");
                    }
                    if (!renderView.q) {
                        this.a = true;
                        try {
                            renderView.b();
                            return;
                        } catch (Exception e2) {
                            new StringBuilder("Encountered unexpected error in processing close request: ").append(e2.getMessage());
                            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error in processing close request");
                            return;
                        }
                    }
                    return;
                }
                if (this.k instanceof ba) {
                    ba baVar = (ba) this.k;
                    if (baVar != null && !baVar.h().b) {
                        this.a = true;
                        if (this.o != null) {
                            bb bbVar = (bb) this.o.getTag();
                            if (bbVar != null) {
                                if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN == baVar.b.a) {
                                    this.o.a();
                                }
                                try {
                                    if (((Boolean) bbVar.v.get("isFullScreen")).booleanValue()) {
                                        bbVar.v.put("seekPosition", Integer.valueOf(this.o.getCurrentPosition()));
                                        if (baVar.i || !((Boolean) bbVar.v.get("didRequestFullScreen")).booleanValue()) {
                                            return;
                                        }
                                        bbVar.v.put("didRequestFullScreen", false);
                                        if (bbVar.y != null) {
                                            bbVar.y.v.put("didRequestFullScreen", false);
                                        }
                                        baVar.b();
                                        bbVar.v.put("isFullScreen", false);
                                        return;
                                    }
                                    return;
                                } catch (Exception e3) {
                                    new StringBuilder("Encountered unexpected error in onVideoClosed handler: ").append(e3.getMessage());
                                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error in closing video");
                                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e3));
                                    return;
                                }
                            }
                            return;
                        }
                        finish();
                        return;
                    }
                    return;
                }
                if (this.k instanceof ad) {
                    ad adVar = (ad) this.k;
                    if (adVar != null) {
                        if (!adVar.h().b) {
                            adVar.b();
                            return;
                        }
                        return;
                    }
                    finish();
                    return;
                }
                return;
            }
            return;
        }
        if (this.p == 100) {
            this.a = true;
            finish();
        }
    }
}
