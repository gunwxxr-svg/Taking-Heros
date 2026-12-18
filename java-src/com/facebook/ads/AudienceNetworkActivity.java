package com.facebook.ads;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.content.LocalBroadcastManager;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.facebook.ads.internal.adapters.b.k;
import com.facebook.ads.internal.adapters.b.q;
import com.facebook.ads.internal.adapters.g;
import com.facebook.ads.internal.ipc.RemoteANActivity;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.view.e.a.e;
import com.facebook.ads.internal.view.f;
import com.facebook.ads.internal.view.h;
import com.facebook.ads.internal.view.i.b.aa;
import com.facebook.ads.internal.view.l;
import com.facebook.ads.internal.view.m;
import com.facebook.ads.internal.view.n;
import com.facebook.ads.internal.view.r;
import com.facebook.ads.internal.view.s;
import com.facebook.ads.internal.view.z;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AudienceNetworkActivity extends Activity {

    @Deprecated
    public static final String AD_ICON_URL = "adIconUrl";

    @Deprecated
    public static final String AD_SUBTITLE = "adSubtitle";

    @Deprecated
    public static final String AD_TITLE = "adTitle";
    public static final String AUDIENCE_NETWORK_UNIQUE_ID_EXTRA = "uniqueId";
    public static final String AUTOPLAY = "autoplay";
    public static final String BROWSER_URL = "browserURL";
    public static final String CLIENT_TOKEN = "clientToken";

    @Deprecated
    public static final String CONTEXT_SWITCH_BEHAVIOR = "contextSwitchBehavior";

    @Deprecated
    public static final String END_CARD_ACTIVATION_COMMAND = "facebookRewardedVideoEndCardActivationCommand";

    @Deprecated
    public static final String END_CARD_MARKUP = "facebookRewardedVideoEndCardMarkup";
    public static final String HANDLER_TIME = "handlerTime";
    public static final String PLACEMENT_ID = "placementId";
    public static final String PREDEFINED_ORIENTATION_KEY = "predefinedOrientationKey";
    public static final String REQUEST_TIME = "requestTime";
    public static final String REWARD_SERVER_URL = "rewardServerURL";
    public static final String SKIP_DELAY_SECONDS_KEY = "skipAfterSeconds";
    public static final String USE_CACHE = "useCache";
    public static final String VIDEO_LOGGER = "videoLogger";
    public static final String VIDEO_MPD = "videoMPD";
    public static final String VIDEO_SEEK_TIME = "videoSeekTime";
    public static final String VIDEO_URL = "videoURL";
    public static final String VIEW_TYPE = "viewType";

    @Deprecated
    public static final String WEBVIEW_ENCODING = "utf-8";

    @Deprecated
    public static final String WEBVIEW_MIME_TYPE = "text/html";
    private final List<BackButtonInterceptor> a;
    private RelativeLayout b;
    private int c;
    private String d;
    private com.facebook.ads.internal.settings.a.EnumC0051a e;
    private long f;
    private long g;
    private int h;
    private com.facebook.ads.internal.view.a i;
    private com.facebook.ads.internal.view.a.c j;
    private com.facebook.ads.internal.view.c.c k;

    /* JADX INFO: renamed from: com.facebook.ads.AudienceNetworkActivity$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AudienceNetworkActivity$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AudienceNetworkActivity$1;-><clinit>()V");
                safedk_AudienceNetworkActivity$1_clinit_602a5f3add830480e693735006dc663a();
                startTimeStats.stopMeasure("Lcom/facebook/ads/AudienceNetworkActivity$1;-><clinit>()V");
            }
        }

        static void safedk_AudienceNetworkActivity$1_clinit_602a5f3add830480e693735006dc663a() {
            a = new int[com.facebook.ads.internal.settings.a.EnumC0051a.values().length];
            try {
                a[com.facebook.ads.internal.settings.a.EnumC0051a.g.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[com.facebook.ads.internal.settings.a.EnumC0051a.h.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[com.facebook.ads.internal.settings.a.EnumC0051a.i.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[com.facebook.ads.internal.settings.a.EnumC0051a.j.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[com.facebook.ads.internal.settings.a.EnumC0051a.a.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                a[com.facebook.ads.internal.settings.a.EnumC0051a.k.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                a[com.facebook.ads.internal.settings.a.EnumC0051a.b.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                a[com.facebook.ads.internal.settings.a.EnumC0051a.c.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                a[com.facebook.ads.internal.settings.a.EnumC0051a.d.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                a[com.facebook.ads.internal.settings.a.EnumC0051a.e.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                a[com.facebook.ads.internal.settings.a.EnumC0051a.f.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface BackButtonInterceptor {
        boolean interceptBackButton();
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class a implements com.facebook.ads.internal.view.a.InterfaceC0055a {
        final WeakReference<AudienceNetworkActivity> a;

        private a(AudienceNetworkActivity audienceNetworkActivity) {
            this.a = new WeakReference<>(audienceNetworkActivity);
        }

        /* synthetic */ a(AudienceNetworkActivity audienceNetworkActivity, AnonymousClass1 anonymousClass1) {
            this(audienceNetworkActivity);
        }

        @Override // com.facebook.ads.internal.view.a.InterfaceC0055a
        public void a(View view) {
            if (this.a.get() != null) {
                RelativeLayout relativeLayout = this.a.get().b;
                if (view != null) {
                    relativeLayout.addView(view);
                }
            }
        }

        @Override // com.facebook.ads.internal.view.a.InterfaceC0055a
        public void a(View view, int i) {
            if (this.a.get() != null) {
                RelativeLayout relativeLayout = this.a.get().b;
                if (view != null) {
                    relativeLayout.addView(view, i);
                }
            }
        }

        @Override // com.facebook.ads.internal.view.a.InterfaceC0055a
        public void a(String str) {
            if (this.a.get() != null) {
                this.a.get().a(str);
            }
        }

        @Override // com.facebook.ads.internal.view.a.InterfaceC0055a
        public void a(String str, com.facebook.ads.internal.o.d dVar) {
            if (this.a.get() != null) {
                AudienceNetworkActivity.a(this.a.get(), str, dVar);
            }
        }

        @Override // com.facebook.ads.internal.view.a.InterfaceC0055a
        public void a(String str, boolean z, @Nullable com.facebook.ads.internal.view.a.b bVar) {
            if (this.a.get() != null) {
                AudienceNetworkActivity.a(this.a.get(), str, z, bVar);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class b {
        private final AudienceNetworkActivity a;
        private final Intent b;
        private final com.facebook.ads.internal.s.c c;

        private b(AudienceNetworkActivity audienceNetworkActivity, Intent intent, com.facebook.ads.internal.s.c cVar) {
            this.a = audienceNetworkActivity;
            this.b = intent;
            this.c = cVar;
        }

        /* synthetic */ b(AudienceNetworkActivity audienceNetworkActivity, Intent intent, com.facebook.ads.internal.s.c cVar, AnonymousClass1 anonymousClass1) {
            this(audienceNetworkActivity, intent, cVar);
        }

        static /* synthetic */ com.facebook.ads.internal.view.a a(b bVar) {
            return new s(bVar.a, bVar.c, new com.facebook.ads.internal.view.i.a(bVar.a), new d(bVar.a, null), (q) safedk_Intent_getSerializableExtra_765bd45f284bc23785a5dfe05ca8213b(bVar.b, "rewardedVideoAdDataBundle"));
        }

        static /* synthetic */ com.facebook.ads.internal.view.a a(b bVar, RelativeLayout relativeLayout) {
            z zVar = new z(bVar.a, bVar.c, new a(bVar.a, null));
            zVar.a(relativeLayout);
            zVar.a(safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(bVar.b, "video_time_polling_interval", 200));
            return zVar;
        }

        private boolean a() {
            return safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(this.b, AudienceNetworkActivity.USE_CACHE, false);
        }

        private k b() {
            return (k) safedk_Intent_getSerializableExtra_721d7ee505fd995e13ad377a12eb4938(this.b, "ad_data_bundle");
        }

        static /* synthetic */ com.facebook.ads.internal.view.a b(b bVar) {
            return new r(bVar.a, bVar.c, new d(bVar.a, null), (q) safedk_Intent_getSerializableExtra_765bd45f284bc23785a5dfe05ca8213b(bVar.b, "rewardedVideoAdDataBundle"));
        }

        static /* synthetic */ com.facebook.ads.internal.view.a c(b bVar) {
            return new f(bVar.a, (com.facebook.ads.internal.adapters.b.f) safedk_Intent_getSerializableExtra_160691a7600f4cc26255dae3a208cc87(bVar.b, "rewardedVideoAdDataBundle"), bVar.c, new d(bVar.a, null));
        }

        static /* synthetic */ com.facebook.ads.internal.view.a d(b bVar) {
            return new h(bVar.a, bVar.c, new a(bVar.a, null));
        }

        static /* synthetic */ com.facebook.ads.internal.view.a e(b bVar) {
            return new com.facebook.ads.internal.view.b(bVar.a, bVar.c, new a(bVar.a, null));
        }

        static /* synthetic */ com.facebook.ads.internal.view.a f(b bVar) {
            AnonymousClass1 anonymousClass1 = null;
            com.facebook.ads.internal.view.a aVarA = g.a(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(bVar.b, AudienceNetworkActivity.AUDIENCE_NETWORK_UNIQUE_ID_EXTRA));
            if (aVarA == null) {
                return null;
            }
            aVarA.setListener(new a(bVar.a, anonymousClass1));
            return aVarA;
        }

        static /* synthetic */ com.facebook.ads.internal.view.a g(b bVar) {
            return new n(bVar.a, bVar.c, bVar.b(), bVar.a() ? new com.facebook.ads.internal.h.b(bVar.a) : null, new a(bVar.a, null));
        }

        static /* synthetic */ com.facebook.ads.internal.view.a h(b bVar) {
            return new l(bVar.a, bVar.b(), bVar.c, new a(bVar.a, null));
        }

        static /* synthetic */ com.facebook.ads.internal.view.a i(b bVar) {
            return new e(bVar.a, bVar.c, bVar.a() ? new com.facebook.ads.internal.h.b(bVar.a) : null, new a(bVar.a, null));
        }

        static /* synthetic */ com.facebook.ads.internal.view.a j(b bVar) {
            return new m(bVar.a, bVar.c, bVar.b(), new a(bVar.a, null));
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

        public static Serializable safedk_Intent_getSerializableExtra_160691a7600f4cc26255dae3a208cc87(Intent p0, String p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;");
            return p0 == null ? (Serializable) DexBridge.generateEmptyObject("Ljava/io/Serializable;") : p0.getSerializableExtra(p1);
        }

        public static Serializable safedk_Intent_getSerializableExtra_721d7ee505fd995e13ad377a12eb4938(Intent p0, String p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;");
            return p0 == null ? (Serializable) DexBridge.generateEmptyObject("Ljava/io/Serializable;") : p0.getSerializableExtra(p1);
        }

        public static Serializable safedk_Intent_getSerializableExtra_765bd45f284bc23785a5dfe05ca8213b(Intent p0, String p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;");
            return p0 == null ? (Serializable) DexBridge.generateEmptyObject("Ljava/io/Serializable;") : p0.getSerializableExtra(p1);
        }

        public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
            return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class c implements View.OnLongClickListener {
        private c() {
        }

        /* synthetic */ c(AudienceNetworkActivity audienceNetworkActivity, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (AudienceNetworkActivity.this.k != null && AudienceNetworkActivity.this.b != null) {
                AudienceNetworkActivity.this.k.setBounds(0, 0, AudienceNetworkActivity.this.b.getWidth(), AudienceNetworkActivity.this.b.getHeight());
                AudienceNetworkActivity.this.k.a(AudienceNetworkActivity.this.k.a() ? false : true);
            }
            return true;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class d extends a {
        private d(AudienceNetworkActivity audienceNetworkActivity) {
            super(audienceNetworkActivity, null);
        }

        /* synthetic */ d(AudienceNetworkActivity audienceNetworkActivity, AnonymousClass1 anonymousClass1) {
            this(audienceNetworkActivity);
        }

        public static Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(Intent p0, String p1, Serializable p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
        }

        @Override // com.facebook.ads.AudienceNetworkActivity.a, com.facebook.ads.internal.view.a.InterfaceC0055a
        public void a(String str) {
            if (this.a.get() == null) {
                return;
            }
            this.a.get().a(str);
            String strA = aa.c.a();
            String strA2 = aa.d.a();
            if (str.equals(strA) || str.equals(strA2)) {
                this.a.get().finish();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.facebook.ads.AudienceNetworkActivity.a, com.facebook.ads.internal.view.a.InterfaceC0055a
        public void a(String str, com.facebook.ads.internal.o.d dVar) {
            AnonymousClass1 anonymousClass1 = null;
            super.a(str, dVar);
            if (this.a.get() == null) {
                return;
            }
            AudienceNetworkActivity audienceNetworkActivity = this.a.get();
            if (str.equals(aa.k.a())) {
                Intent intent = new Intent();
                safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, "rewardedVideoAdDataBundle", ((f.a) dVar).a());
                com.facebook.ads.internal.view.a aVarA = b.a(new b(audienceNetworkActivity, intent, com.facebook.ads.internal.s.d.a(audienceNetworkActivity), anonymousClass1));
                if (audienceNetworkActivity.j != null) {
                    audienceNetworkActivity.j.b();
                }
                audienceNetworkActivity.j = null;
                x.a((ViewGroup) aVarA);
                audienceNetworkActivity.i = aVarA;
                aVarA.a(audienceNetworkActivity.getIntent(), null, audienceNetworkActivity);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AudienceNetworkActivity() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AudienceNetworkActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AudienceNetworkActivity;-><init>()V");
    }

    private AudienceNetworkActivity(StartTimeStats p1) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AudienceNetworkActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/AudienceNetworkActivity;-><init>()V")) {
            this.a = new ArrayList();
            this.c = -1;
        }
    }

    static /* synthetic */ void a(AudienceNetworkActivity audienceNetworkActivity, String str, com.facebook.ads.internal.o.d dVar) {
        Intent intent = new Intent(str + ":" + audienceNetworkActivity.d);
        safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, "event", dVar);
        safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(LocalBroadcastManager.getInstance(audienceNetworkActivity), intent);
    }

    static /* synthetic */ void a(AudienceNetworkActivity audienceNetworkActivity, String str, boolean z, com.facebook.ads.internal.view.a.b bVar) {
        if (audienceNetworkActivity.j == null) {
            audienceNetworkActivity.j = com.facebook.ads.internal.view.a.d.a(audienceNetworkActivity.getApplicationContext(), com.facebook.ads.internal.s.d.a(audienceNetworkActivity), str, audienceNetworkActivity.i, new a(audienceNetworkActivity, null));
            audienceNetworkActivity.j.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }
        audienceNetworkActivity.j.a(z);
        audienceNetworkActivity.j.setAdReportingFlowListener(bVar);
        x.b(audienceNetworkActivity.j);
        x.a((ViewGroup) audienceNetworkActivity.b);
        RelativeLayout relativeLayout = audienceNetworkActivity.b;
        com.facebook.ads.internal.view.a.c cVar = audienceNetworkActivity.j;
        if (cVar != null) {
            relativeLayout.addView(cVar);
        }
        audienceNetworkActivity.j.a();
    }

    private void a(Exception exc) {
        finish();
        com.facebook.ads.internal.w.h.a.b(this, "an_activity", com.facebook.ads.internal.w.h.b.aa, exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if ("com.facebook.ads.adreporting.FINISH_AD_REPORTING_FLOW".equals(str)) {
            finish();
        } else {
            safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(LocalBroadcastManager.getInstance(this), new Intent(str + ":" + this.d));
        }
    }

    private boolean a() {
        return this.e == com.facebook.ads.internal.settings.a.EnumC0051a.h || this.e == com.facebook.ads.internal.settings.a.EnumC0051a.i || this.e == com.facebook.ads.internal.settings.a.EnumC0051a.j;
    }

    public static Class getAdActivity() {
        return AdInternalSettings.d ? RemoteANActivity.class : AudienceNetworkActivity.class;
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    public static long safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J");
        if (p0 == null) {
            return 0L;
        }
        return p0.getLongExtra(p1, p2);
    }

    public static Serializable safedk_Intent_getSerializableExtra_a912b1cb4f649e6d21684ee15f94e63f(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;");
        return p0 == null ? (Serializable) DexBridge.generateEmptyObject("Ljava/io/Serializable;") : p0.getSerializableExtra(p1);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(Intent p0, String p1, Serializable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static boolean safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(LocalBroadcastManager p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/support/v4/content/LocalBroadcastManager;->sendBroadcast(Landroid/content/Intent;)Z");
        if (p1 == null) {
            return false;
        }
        return p0.sendBroadcast(p1);
    }

    public void addBackButtonInterceptor(BackButtonInterceptor backButtonInterceptor) {
        this.a.add(backButtonInterceptor);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.facebook.ads");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void finish() {
        if (isFinishing()) {
            return;
        }
        if (a()) {
            a(aa.g.a());
        } else {
            a("com.facebook.ads.interstitial.dismissed");
        }
        super.finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.g += jCurrentTimeMillis - this.f;
            this.f = jCurrentTimeMillis;
            if (this.g > this.h) {
                boolean z = false;
                Iterator<BackButtonInterceptor> it = this.a.iterator();
                while (it.hasNext()) {
                    z = it.next().interceptBackButton() ? true : z;
                }
                if (z) {
                    return;
                }
                super.onBackPressed();
            }
        } catch (Exception e) {
            a(e);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        try {
            if (this.i instanceof com.facebook.ads.internal.adapters.h) {
                ((com.facebook.ads.internal.adapters.h) this.i).a(configuration);
            } else if (this.i instanceof s) {
                ((s) this.i).onConfigurationChanged(configuration);
            }
        } catch (Exception e) {
            a(e);
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AudienceNetworkActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AudienceNetworkActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_AudienceNetworkActivity_onCreate_f0c121ca86344bc8fc2066aa2d5ff402(bundle);
            startTimeStats.stopMeasure("Lcom/facebook/ads/AudienceNetworkActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AudienceNetworkActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AudienceNetworkActivity;->onDestroy()V");
        safedk_AudienceNetworkActivity_onDestroy_e0285a527d3603186d13394c33a1d9e9();
        startTimeStats.stopMeasure("Lcom/facebook/ads/AudienceNetworkActivity;->onDestroy()V");
    }

    @Override // android.app.Activity
    public void onPause() {
        try {
            this.g += System.currentTimeMillis() - this.f;
            if (this.i != null) {
                this.i.a_(false);
            }
        } catch (Exception e) {
            a(e);
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        try {
            this.f = System.currentTimeMillis();
            if (this.i != null) {
                this.i.b(false);
            }
        } catch (Exception e) {
            a(e);
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        try {
            if (this.i != null) {
                this.i.a(bundle);
            }
            bundle.putInt(PREDEFINED_ORIENTATION_KEY, this.c);
            bundle.putString(AUDIENCE_NETWORK_UNIQUE_ID_EXTRA, this.d);
            bundle.putSerializable(VIEW_TYPE, this.e);
        } catch (Exception e) {
            a(e);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        try {
            if (this.c != -1) {
                try {
                    setRequestedOrientation(this.c);
                } catch (IllegalStateException e) {
                }
            }
        } catch (Exception e2) {
            a(e2);
        }
    }

    public void removeBackButtonInterceptor(BackButtonInterceptor backButtonInterceptor) {
        this.a.remove(backButtonInterceptor);
    }

    public void safedk_AudienceNetworkActivity_onCreate_f0c121ca86344bc8fc2066aa2d5ff402(Bundle p0) {
        com.facebook.ads.internal.view.a aVarJ;
        super.onCreate(p0);
        try {
            com.facebook.ads.internal.w.b.c.a();
            requestWindowFeature(1);
            getWindow().setFlags(1024, 1024);
            this.b = new RelativeLayout(this);
            x.a((View) this.b, -16777216);
            setContentView(this.b, new RelativeLayout.LayoutParams(-1, -1));
            Intent intent = getIntent();
            if (p0 != null) {
                this.c = p0.getInt(PREDEFINED_ORIENTATION_KEY, -1);
                this.d = p0.getString(AUDIENCE_NETWORK_UNIQUE_ID_EXTRA);
                this.e = (com.facebook.ads.internal.settings.a.EnumC0051a) p0.getSerializable(VIEW_TYPE);
            } else {
                this.c = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, PREDEFINED_ORIENTATION_KEY, -1);
                this.d = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, AUDIENCE_NETWORK_UNIQUE_ID_EXTRA);
                this.e = (com.facebook.ads.internal.settings.a.EnumC0051a) safedk_Intent_getSerializableExtra_a912b1cb4f649e6d21684ee15f94e63f(intent, VIEW_TYPE);
                this.h = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, SKIP_DELAY_SECONDS_KEY, 0) * 1000;
            }
            b bVar = new b(this, getIntent(), com.facebook.ads.internal.s.d.a(this), null);
            if (this.e != null) {
                switch (AnonymousClass1.a[this.e.ordinal()]) {
                    case 1:
                        aVarJ = b.a(bVar, this.b);
                        break;
                    case 2:
                        aVarJ = b.a(bVar);
                        break;
                    case 3:
                        aVarJ = b.b(bVar);
                        break;
                    case 4:
                        aVarJ = b.c(bVar);
                        break;
                    case 5:
                        aVarJ = b.d(bVar);
                        break;
                    case 6:
                        aVarJ = b.e(bVar);
                        break;
                    case 7:
                        aVarJ = b.f(bVar);
                        break;
                    case 8:
                        aVarJ = b.g(bVar);
                        break;
                    case 9:
                        aVarJ = b.h(bVar);
                        break;
                    case 10:
                        aVarJ = b.i(bVar);
                        break;
                    case 11:
                        aVarJ = b.j(bVar);
                        break;
                    default:
                        aVarJ = null;
                        break;
                }
            } else {
                aVarJ = null;
            }
            this.i = aVarJ;
            if (this.i == null) {
                com.facebook.ads.internal.o.b.a(com.facebook.ads.internal.o.a.a(null, "Unable to infer viewType from intent or savedInstanceState"));
                a("com.facebook.ads.interstitial.error");
                finish();
                return;
            }
            this.i.a(intent, p0, this);
            a("com.facebook.ads.interstitial.displayed");
            this.f = System.currentTimeMillis();
            boolean z = this.e == com.facebook.ads.internal.settings.a.EnumC0051a.a;
            if (!com.facebook.ads.internal.r.a.b(this) || this.e == com.facebook.ads.internal.settings.a.EnumC0051a.k) {
                return;
            }
            this.k = new com.facebook.ads.internal.view.c.c();
            this.k.a(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "placementId"));
            this.k.b(getPackageName());
            long jSafedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f = safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(intent, REQUEST_TIME, 0L);
            if (jSafedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f != 0) {
                this.k.a(jSafedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f);
            }
            TextView textView = new TextView(this);
            textView.setText("Debug");
            textView.setTextColor(-1);
            x.a(textView, Color.argb(GridNativeAdView.MIN_CELL_SIZE_IN_DP, 0, 0, 0));
            textView.setPadding(5, 5, 5, 5);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(12, -1);
            layoutParams.addRule(11, -1);
            textView.setLayoutParams(layoutParams);
            c cVar = new c(this, null);
            textView.setOnLongClickListener(cVar);
            if (z) {
                RelativeLayout relativeLayout = this.b;
                if (textView != null) {
                    relativeLayout.addView(textView);
                }
            } else {
                this.b.setOnLongClickListener(cVar);
            }
            this.b.getOverlay().add(this.k);
        } catch (Exception e) {
            a(e);
        }
    }

    protected void safedk_AudienceNetworkActivity_onDestroy_e0285a527d3603186d13394c33a1d9e9() {
        try {
            if (a()) {
                a(aa.j.a());
            } else {
                a("com.facebook.ads.interstitial.activity_destroyed");
            }
            if (this.b != null) {
                this.b.removeAllViews();
            }
            if (this.i != null) {
                g.a(this.i);
                this.i.onDestroy();
                this.i = null;
            }
            if (this.k != null && com.facebook.ads.internal.r.a.b(this)) {
                this.k.b();
            }
            if (this.j != null) {
                this.j.b();
            }
        } catch (Exception e) {
            a(e);
        }
        super.onDestroy();
    }
}
