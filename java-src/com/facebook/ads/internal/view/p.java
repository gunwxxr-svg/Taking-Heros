package com.facebook.ads.internal.view;

import android.annotation.TargetApi;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.util.Log;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.InterstitialAdActivity;
import com.facebook.ads.NativeAd;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkCameraBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class p extends com.facebook.ads.internal.view.i.a {
    private static final String b = null;
    private final String c;
    private final com.facebook.ads.internal.view.i.b.l d;
    private final com.facebook.ads.internal.view.i.b.j e;
    private final com.facebook.ads.internal.view.i.b.d f;
    private final com.facebook.ads.internal.adapters.v g;
    private com.facebook.ads.internal.s.c h;

    @Nullable
    private com.facebook.ads.internal.view.i.b i;

    @Nullable
    private Uri j;

    @Nullable
    private String k;

    @Nullable
    private String l;

    @Nullable
    private String m;

    @Nullable
    private q n;

    @Nullable
    private NativeAd o;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;-><clinit>()V");
            safedk_p_clinit_3ae6fdfb36c9bf8c651696ac276e6284();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p(Context context, AttributeSet attributeSet) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p(Context context, AttributeSet attributeSet, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @TargetApi(21)
    public p(Context context, AttributeSet attributeSet, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private p(Context p1, AttributeSet p2, int p3, int p4, StartTimeStats p5) {
        super(p1, p2, p3, p4);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/p;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V")) {
            return;
        }
        super(p1, p2, p3, p4);
        this.c = UUID.randomUUID().toString();
        this.d = new com.facebook.ads.internal.view.i.b.l() { // from class: com.facebook.ads.internal.view.p.1
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.k kVar) {
                if (p.a(p.this) == null) {
                    return;
                }
                p.a(p.this).c();
            }
        };
        this.e = new com.facebook.ads.internal.view.i.b.j() { // from class: com.facebook.ads.internal.view.p.2
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.i iVar) {
                if (p.a(p.this) == null) {
                    return;
                }
                p.a(p.this).b();
            }
        };
        this.f = new com.facebook.ads.internal.view.i.b.d() { // from class: com.facebook.ads.internal.view.p.3
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.c cVar) {
                if (p.a(p.this) == null) {
                    return;
                }
                p.a(p.this).h();
            }
        };
        this.g = new com.facebook.ads.internal.adapters.v(this, p1);
        t();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private p(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/p;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.c = UUID.randomUUID().toString();
        this.d = new com.facebook.ads.internal.view.i.b.l() { // from class: com.facebook.ads.internal.view.p.1
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.k kVar) {
                if (p.a(p.this) == null) {
                    return;
                }
                p.a(p.this).c();
            }
        };
        this.e = new com.facebook.ads.internal.view.i.b.j() { // from class: com.facebook.ads.internal.view.p.2
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.i iVar) {
                if (p.a(p.this) == null) {
                    return;
                }
                p.a(p.this).b();
            }
        };
        this.f = new com.facebook.ads.internal.view.i.b.d() { // from class: com.facebook.ads.internal.view.p.3
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.c cVar) {
                if (p.a(p.this) == null) {
                    return;
                }
                p.a(p.this).h();
            }
        };
        this.g = new com.facebook.ads.internal.adapters.v(this, p1);
        t();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private p(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/p;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.c = UUID.randomUUID().toString();
        this.d = new com.facebook.ads.internal.view.i.b.l() { // from class: com.facebook.ads.internal.view.p.1
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.k kVar) {
                if (p.a(p.this) == null) {
                    return;
                }
                p.a(p.this).c();
            }
        };
        this.e = new com.facebook.ads.internal.view.i.b.j() { // from class: com.facebook.ads.internal.view.p.2
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.i iVar) {
                if (p.a(p.this) == null) {
                    return;
                }
                p.a(p.this).b();
            }
        };
        this.f = new com.facebook.ads.internal.view.i.b.d() { // from class: com.facebook.ads.internal.view.p.3
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.c cVar) {
                if (p.a(p.this) == null) {
                    return;
                }
                p.a(p.this).h();
            }
        };
        this.g = new com.facebook.ads.internal.adapters.v(this, p1);
        t();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private p(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/p;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.c = UUID.randomUUID().toString();
        this.d = new com.facebook.ads.internal.view.i.b.l() { // from class: com.facebook.ads.internal.view.p.1
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.k kVar) {
                if (p.a(p.this) == null) {
                    return;
                }
                p.a(p.this).c();
            }
        };
        this.e = new com.facebook.ads.internal.view.i.b.j() { // from class: com.facebook.ads.internal.view.p.2
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.i iVar) {
                if (p.a(p.this) == null) {
                    return;
                }
                p.a(p.this).b();
            }
        };
        this.f = new com.facebook.ads.internal.view.i.b.d() { // from class: com.facebook.ads.internal.view.p.3
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.c cVar) {
                if (p.a(p.this) == null) {
                    return;
                }
                p.a(p.this).h();
            }
        };
        this.g = new com.facebook.ads.internal.adapters.v(this, p1);
        t();
    }

    static /* synthetic */ q a(p pVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->a(Lcom/facebook/ads/internal/view/p;)Lcom/facebook/ads/internal/view/q;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->a(Lcom/facebook/ads/internal/view/p;)Lcom/facebook/ads/internal/view/q;");
        q qVarSafedk_p_a_e6de6bafafafdafb7da8831a884fb239 = safedk_p_a_e6de6bafafafdafb7da8831a884fb239(pVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->a(Lcom/facebook/ads/internal/view/p;)Lcom/facebook/ads/internal/view/q;");
        return qVarSafedk_p_a_e6de6bafafafdafb7da8831a884fb239;
    }

    private void a(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->a(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->a(Ljava/lang/String;)V");
            safedk_p_a_6ec8fb4cd2da25cd7d9cc3cf8c4e4ad1(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->a(Ljava/lang/String;)V");
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.facebook.ads");
        FacebookAudienceNetworkCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(Intent p0, String p1, Serializable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_ed7a6e28fc095d8fed7a098bf1269073(Intent p0, String p1, Bundle p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setClass_ad8a2c6583f11f7c1749a5a7abcfe09c(Intent p0, Context p1, Class p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setClass(p1, p2);
    }

    private void safedk_p_a_6ec8fb4cd2da25cd7d9cc3cf8c4e4ad1(String p0) {
        com.facebook.ads.internal.w.h.a.b(getContext(), "parsing", com.facebook.ads.internal.w.h.b.M, new com.facebook.ads.internal.protocol.b(AdErrorType.PARSER_FAILURE, p0));
        if (AdInternalSettings.isDebugBuild()) {
            Log.w(b, p0);
        }
    }

    static q safedk_p_a_e6de6bafafafdafb7da8831a884fb239(p p0) {
        return p0.n;
    }

    static void safedk_p_clinit_3ae6fdfb36c9bf8c651696ac276e6284() {
        b = p.class.getSimpleName();
    }

    private void safedk_p_t_35a05aeba0ed0112350360665b33b9ae() {
        getEventBus().a(this.d, this.e, this.f);
    }

    private void t() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->t()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->t()V");
            safedk_p_t_35a05aeba0ed0112350360665b33b9ae();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->t()V");
        }
    }

    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->a()V");
            safedk_p_a_8975f2909a6df7a263aff57fb573209d();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->a()V");
        }
    }

    public void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->b()V");
            safedk_p_b_10bd76165a105cb63b449924f953bc66();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->b()V");
        }
    }

    @Nullable
    public q getListener() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->getListener()Lcom/facebook/ads/internal/view/q;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->getListener()Lcom/facebook/ads/internal/view/q;");
        q qVarSafedk_p_getListener_dd0e34fb31aac964901772eba61f1344 = safedk_p_getListener_dd0e34fb31aac964901772eba61f1344();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->getListener()Lcom/facebook/ads/internal/view/q;");
        return qVarSafedk_p_getListener_dd0e34fb31aac964901772eba61f1344;
    }

    public String getUniqueId() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->getUniqueId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->getUniqueId()Ljava/lang/String;");
        String strSafedk_p_getUniqueId_3bd53ebb80412006b9a8b6792d22fd88 = safedk_p_getUniqueId_3bd53ebb80412006b9a8b6792d22fd88();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->getUniqueId()Ljava/lang/String;");
        return strSafedk_p_getUniqueId_3bd53ebb80412006b9a8b6792d22fd88;
    }

    @Override // com.facebook.ads.internal.view.i.a, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->onAttachedToWindow()V");
        safedk_p_onAttachedToWindow_a2f12d0fe2ac9303c31510f2e0a3a747();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->onAttachedToWindow()V");
    }

    @Override // com.facebook.ads.internal.view.i.a, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->onDetachedFromWindow()V");
        safedk_p_onDetachedFromWindow_f6f7ec7a20da1414bdc7985697a64f37();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->onDetachedFromWindow()V");
    }

    @Override // com.facebook.ads.internal.view.i.a, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_p_a_8975f2909a6df7a263aff57fb573209d() {
        Context context = getContext();
        Intent intent = new Intent(context, (Class<?>) AudienceNetworkActivity.getAdActivity());
        if (this.i == null) {
            a("Must setClientToken first");
        } else if (this.j == null && this.l == null) {
            a("Must setVideoURI or setVideoMPD first");
        } else {
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "useNativeCtaButton", this.m);
            safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, AudienceNetworkActivity.VIEW_TYPE, com.facebook.ads.internal.settings.a.EnumC0051a.g);
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, AudienceNetworkActivity.VIDEO_URL, this.j.toString());
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, AudienceNetworkActivity.CLIENT_TOKEN, this.k == null ? "" : this.k);
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, AudienceNetworkActivity.VIDEO_MPD, this.l);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, AudienceNetworkActivity.PREDEFINED_ORIENTATION_KEY, 13);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, AudienceNetworkActivity.VIDEO_SEEK_TIME, getCurrentPositionInMillis());
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, AudienceNetworkActivity.AUDIENCE_NETWORK_UNIQUE_ID_EXTRA, this.c);
            safedk_Intent_putExtra_ed7a6e28fc095d8fed7a098bf1269073(intent, AudienceNetworkActivity.VIDEO_LOGGER, this.i.g());
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "video_time_polling_interval", getVideoProgressReportIntervalMs());
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
        }
        try {
            a(false);
            setVisibility(8);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        } catch (ActivityNotFoundException e) {
            try {
                safedk_Intent_setClass_ad8a2c6583f11f7c1749a5a7abcfe09c(intent, context, InterstitialAdActivity.class);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            } catch (Exception e2) {
                com.facebook.ads.internal.o.b.a(com.facebook.ads.internal.o.a.a(e2, "Error occurred while loading fullscreen video activity."));
            }
        } catch (Exception e3) {
            com.facebook.ads.internal.o.b.a(com.facebook.ads.internal.o.a.a(e3, "Error occurred while loading fullscreen video activity."));
        }
    }

    public void safedk_p_b_10bd76165a105cb63b449924f953bc66() {
        if (this.o != null) {
            this.o.onCtaBroadcast();
        }
    }

    @Nullable
    public q safedk_p_getListener_dd0e34fb31aac964901772eba61f1344() {
        return this.n;
    }

    public String safedk_p_getUniqueId_3bd53ebb80412006b9a8b6792d22fd88() {
        return this.c;
    }

    protected void safedk_p_onAttachedToWindow_a2f12d0fe2ac9303c31510f2e0a3a747() {
        super.onAttachedToWindow();
        this.g.a();
    }

    protected void safedk_p_onDetachedFromWindow_f6f7ec7a20da1414bdc7985697a64f37() {
        this.g.b();
        super.onDetachedFromWindow();
    }

    public void safedk_p_setAdEventManager_8b4121db29eceb83bad9594896afab44(com.facebook.ads.internal.s.c p0) {
        this.h = p0;
    }

    public void safedk_p_setClientToken_aed8b0de1b7595732c7466da8d690f22(String p0) {
        if (this.i != null) {
            this.i.a();
        }
        this.k = p0;
        this.i = p0 != null ? new com.facebook.ads.internal.view.i.b(getContext(), this.h, this, p0) : null;
    }

    public void safedk_p_setEnableBackgroundVideo_2a2ed649a7d6d607f24ec09521abe46f(boolean p0) {
        this.a.setBackgroundPlaybackEnabled(p0);
    }

    public void safedk_p_setListener_fdc4aa2c8206f9823f3051ed7cb4c328(q p0) {
        this.n = p0;
    }

    public void safedk_p_setNativeAd_0b61a1e4e86a9d89c4f7f318f7b9f29f(NativeAd p0) {
        this.o = p0;
    }

    public void safedk_p_setVideoCTA_1e0d11aa4a7fc2ae638cab695cccb4a4(String p0) {
        this.m = p0;
    }

    public void safedk_p_setVideoMPD_683d8b8bcd324040b2d3e15f759db671(String p0) {
        if (p0 != null && this.i == null) {
            a("Must setClientToken first");
        } else {
            this.l = p0;
            super.setVideoMPD(p0);
        }
    }

    public void safedk_p_setVideoURI_0c42be3a797755160111954ac3b2bdab(Uri p0) {
        if (p0 != null && this.i == null) {
            a("Must setClientToken first");
        } else {
            this.j = p0;
            super.setVideoURI(p0);
        }
    }

    public void setAdEventManager(com.facebook.ads.internal.s.c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->setAdEventManager(Lcom/facebook/ads/internal/s/c;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->setAdEventManager(Lcom/facebook/ads/internal/s/c;)V");
            safedk_p_setAdEventManager_8b4121db29eceb83bad9594896afab44(cVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->setAdEventManager(Lcom/facebook/ads/internal/s/c;)V");
        }
    }

    public void setClientToken(@Nullable String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->setClientToken(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->setClientToken(Ljava/lang/String;)V");
            safedk_p_setClientToken_aed8b0de1b7595732c7466da8d690f22(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->setClientToken(Ljava/lang/String;)V");
        }
    }

    public void setEnableBackgroundVideo(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->setEnableBackgroundVideo(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->setEnableBackgroundVideo(Z)V");
            safedk_p_setEnableBackgroundVideo_2a2ed649a7d6d607f24ec09521abe46f(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->setEnableBackgroundVideo(Z)V");
        }
    }

    public void setListener(@Nullable q qVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->setListener(Lcom/facebook/ads/internal/view/q;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->setListener(Lcom/facebook/ads/internal/view/q;)V");
            safedk_p_setListener_fdc4aa2c8206f9823f3051ed7cb4c328(qVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->setListener(Lcom/facebook/ads/internal/view/q;)V");
        }
    }

    public void setNativeAd(@Nullable NativeAd nativeAd) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
            safedk_p_setNativeAd_0b61a1e4e86a9d89c4f7f318f7b9f29f(nativeAd);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
        }
    }

    public void setVideoCTA(@Nullable String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->setVideoCTA(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->setVideoCTA(Ljava/lang/String;)V");
            safedk_p_setVideoCTA_1e0d11aa4a7fc2ae638cab695cccb4a4(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->setVideoCTA(Ljava/lang/String;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.a
    public void setVideoMPD(@Nullable String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->setVideoMPD(Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setVideoMPD(str);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->setVideoMPD(Ljava/lang/String;)V");
        safedk_p_setVideoMPD_683d8b8bcd324040b2d3e15f759db671(str);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->setVideoMPD(Ljava/lang/String;)V");
    }

    @Override // com.facebook.ads.internal.view.i.a
    public void setVideoURI(@Nullable Uri uri) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/p;->setVideoURI(Landroid/net/Uri;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setVideoURI(uri);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/p;->setVideoURI(Landroid/net/Uri;)V");
        safedk_p_setVideoURI_0c42be3a797755160111954ac3b2bdab(uri);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/p;->setVideoURI(Landroid/net/Uri;)V");
    }
}
