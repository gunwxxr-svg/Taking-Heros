package com.facebook.ads.internal.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.support.annotation.Nullable;
import android.support.v4.content.LocalBroadcastManager;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.facebook.ads.AdSettings;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkCameraBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class k extends s {
    private final String c = UUID.randomUUID().toString();
    private final AtomicBoolean d = new AtomicBoolean();
    private Context e;
    private t f;
    private String g;
    private String h;
    private long i;
    private com.facebook.ads.internal.adapters.b.a j;
    private u k;
    private com.facebook.ads.internal.settings.a.EnumC0051a l;
    private String m;
    private a n;

    /* JADX INFO: loaded from: classes5.dex */
    private static class a implements com.facebook.ads.internal.adapters.c.a.b {
        final WeakReference<k> a;
        final WeakReference<t> b;
        final AtomicBoolean c;

        a(k kVar, t tVar, AtomicBoolean atomicBoolean) {
            this.a = new WeakReference<>(kVar);
            this.b = new WeakReference<>(tVar);
            this.c = atomicBoolean;
        }

        @Override // com.facebook.ads.internal.adapters.c.a.b
        public void a() {
            this.c.set(true);
            if (this.b.get() == null || this.a.get() == null) {
                return;
            }
            this.b.get().a(this.a.get());
        }

        @Override // com.facebook.ads.internal.adapters.c.a.b
        public void a(AdError adError) {
            if (this.b.get() == null || this.a.get() == null) {
                return;
            }
            this.b.get().a(this.a.get(), adError);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static abstract class b implements com.facebook.ads.internal.h.a {
        final WeakReference<k> d;
        final WeakReference<t> e;
        final com.facebook.ads.internal.h.b f;
        final AtomicBoolean g;
        final boolean h;

        private b(k kVar, t tVar, com.facebook.ads.internal.h.b bVar, AtomicBoolean atomicBoolean, boolean z) {
            this.d = new WeakReference<>(kVar);
            this.e = new WeakReference<>(tVar);
            this.f = bVar;
            this.g = atomicBoolean;
            this.h = z;
        }

        @Override // com.facebook.ads.internal.h.a
        public void a() {
            a(true, this.d.get(), this.e.get());
        }

        abstract void a(boolean z, @Nullable k kVar, @Nullable t tVar);

        @Override // com.facebook.ads.internal.h.a
        public void b() {
            if (this.e.get() == null || this.d.get() == null) {
                return;
            }
            if (this.h) {
                this.e.get().a(this.d.get(), AdError.CACHE_ERROR);
            } else {
                a(false, this.d.get(), this.e.get());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, boolean z, com.facebook.ads.internal.adapters.b.q qVar) {
        this.n = new a(this, this.f, this.d);
        com.facebook.ads.internal.adapters.c.a.a(context, com.facebook.ads.internal.adapters.b.o.a(qVar), z, this.n);
    }

    private void a(com.facebook.ads.internal.h.b bVar, com.facebook.ads.internal.adapters.b.q qVar) {
        bVar.a(qVar.f().b(), com.facebook.ads.internal.view.e.c.a, com.facebook.ads.internal.view.e.c.a);
        bVar.a(qVar.j().a());
        String strG = qVar.j().g();
        Context context = this.e;
        com.facebook.ads.internal.adapters.b.d dVarJ = qVar.j();
        int iMin = com.facebook.ads.internal.r.a.S(context) ? Math.min(x.a.heightPixels, dVarJ.i()) : dVarJ.i();
        Context context2 = this.e;
        com.facebook.ads.internal.adapters.b.d dVarJ2 = qVar.j();
        bVar.a(strG, iMin, com.facebook.ads.internal.r.a.S(context2) ? Math.min(x.a.widthPixels, dVarJ2.h()) : dVarJ2.h());
        Iterator<String> it = qVar.k().d().iterator();
        while (it.hasNext()) {
            bVar.a(it.next(), -1, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(com.facebook.ads.internal.adapters.b.q qVar, boolean z) {
        com.facebook.ads.internal.adapters.b.n nVarJ = qVar.j().j();
        return (nVarJ == null || (z && nVarJ.i())) ? false : true;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.facebook.ads");
        FacebookAudienceNetworkCameraBridge.activityStartActivity(p0, p1);
    }

    public static int safedk_Intent_getFlags_23dfb2233a61b05587d1b30fc400effd(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getFlags()I");
        if (p0 == null) {
            return 0;
        }
        return p0.getFlags();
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

    public static Intent safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    @Override // com.facebook.ads.internal.adapters.s
    public int a() {
        if (this.j == null) {
            return -1;
        }
        if (this.l != com.facebook.ads.internal.settings.a.EnumC0051a.j) {
            return ((com.facebook.ads.internal.adapters.b.q) this.j).j().d();
        }
        int i = 0;
        Iterator<com.facebook.ads.internal.adapters.b.q> it = ((com.facebook.ads.internal.adapters.b.f) this.j).j().iterator();
        while (it.hasNext()) {
            int iD = it.next().j().d();
            if (i >= iD) {
                iD = i;
            }
            i = iD;
        }
        return i;
    }

    public void a(Context context, t tVar, Map<String, Object> map, final boolean z, String str) {
        com.facebook.ads.internal.settings.a.EnumC0051a enumC0051a;
        this.e = context;
        this.f = tVar;
        this.d.set(false);
        this.h = (String) map.get("placementId");
        this.i = ((Long) map.get(AudienceNetworkActivity.REQUEST_TIME)).longValue();
        int iK = ((com.facebook.ads.internal.m.d) map.get("definition")).k();
        this.m = str;
        this.g = this.h != null ? this.h.split("_")[0] : "";
        boolean zEquals = "choose_your_own_ad_rewarded_video".equals(map.get("data_model_type"));
        this.j = com.facebook.ads.internal.adapters.b.a.a(zEquals, (JSONObject) map.get("data"));
        if (zEquals) {
            enumC0051a = com.facebook.ads.internal.settings.a.EnumC0051a.j;
        } else {
            enumC0051a = b((com.facebook.ads.internal.adapters.b.q) this.j, true) ? com.facebook.ads.internal.settings.a.EnumC0051a.i : com.facebook.ads.internal.settings.a.EnumC0051a.h;
        }
        this.l = enumC0051a;
        this.j.b(this.m);
        this.j.a(iK);
        if (this.l == com.facebook.ads.internal.settings.a.EnumC0051a.h && TextUtils.isEmpty(((com.facebook.ads.internal.adapters.b.q) this.j).j().a())) {
            this.f.a(this, AdError.internalError(AdError.INTERNAL_ERROR_2003));
            return;
        }
        this.k = new u(this.c, this, tVar);
        LocalBroadcastManager.getInstance(this.e).registerReceiver(this.k, this.k.a());
        if (this.l == com.facebook.ads.internal.settings.a.EnumC0051a.h) {
            com.facebook.ads.internal.h.b bVar = new com.facebook.ads.internal.h.b(context);
            final com.facebook.ads.internal.adapters.b.q qVar = (com.facebook.ads.internal.adapters.b.q) this.j;
            a(bVar, qVar);
            bVar.a(new b(this, this.f, bVar, this.d, z) { // from class: com.facebook.ads.internal.adapters.k.1
                @Override // com.facebook.ads.internal.adapters.k.b
                void a(boolean z2, @Nullable k kVar, @Nullable t tVar2) {
                    if (kVar == null || tVar2 == null) {
                        return;
                    }
                    this.g.set(true);
                    qVar.c(z2 ? this.f.c(qVar.j().a()) : qVar.j().a());
                    if (k.b((com.facebook.ads.internal.adapters.b.q) k.this.j, false)) {
                        k.this.a(k.this.e, z, qVar);
                    } else {
                        tVar2.a(kVar);
                    }
                }
            });
            return;
        }
        if (this.l == com.facebook.ads.internal.settings.a.EnumC0051a.i) {
            a(context, z, (com.facebook.ads.internal.adapters.b.q) this.j);
            return;
        }
        com.facebook.ads.internal.h.b bVar2 = new com.facebook.ads.internal.h.b(context);
        final com.facebook.ads.internal.adapters.b.f fVar = (com.facebook.ads.internal.adapters.b.f) this.j;
        Iterator<com.facebook.ads.internal.adapters.b.q> it = fVar.j().iterator();
        while (it.hasNext()) {
            a(bVar2, it.next());
        }
        bVar2.a(new b(this, this.f, bVar2, this.d, z) { // from class: com.facebook.ads.internal.adapters.k.2
            /* JADX WARN: Code duplicated, block: B:13:0x003b  */
            /* JADX WARN: Code duplicated, block: B:7:0x001a  */
            /* JADX WARN: Code duplicated, block: B:9:0x0022  */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // com.facebook.ads.internal.adapters.k.b
            void a(boolean r5, @android.support.annotation.Nullable com.facebook.ads.internal.adapters.k r6, @android.support.annotation.Nullable com.facebook.ads.internal.adapters.t r7) {
                /*
                    r4 = this;
                    if (r6 == 0) goto L47
                    if (r7 == 0) goto L47
                    java.util.concurrent.atomic.AtomicBoolean r0 = r4.g
                    r1 = 1
                    r0.set(r1)
                    com.facebook.ads.internal.adapters.b.f r0 = r14
                    java.util.List r0 = r0.j()
                    java.util.Iterator r2 = r0.iterator()
                L14:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L44
                    java.lang.Object r0 = r2.next()
                    com.facebook.ads.internal.adapters.b.q r0 = (com.facebook.ads.internal.adapters.b.q) r0
                    if (r5 == 0) goto L3b
                    com.facebook.ads.internal.h.b r1 = r4.f
                    com.facebook.ads.internal.adapters.b.d r3 = r0.j()
                    java.lang.String r3 = r3.a()
                    java.lang.String r1 = r1.c(r3)
                L30:
                    r0.c(r1)
                    r1 = 0
                    boolean r0 = com.facebook.ads.internal.adapters.k.a(r0, r1)
                    if (r0 == 0) goto L14
                    goto L14
                L3b:
                    com.facebook.ads.internal.adapters.b.d r1 = r0.j()
                    java.lang.String r1 = r1.a()
                    goto L30
                L44:
                    r7.a(r6)
                L47:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.internal.adapters.k.AnonymousClass2.a(boolean, com.facebook.ads.internal.adapters.k, com.facebook.ads.internal.adapters.t):void");
            }
        });
    }

    @Override // com.facebook.ads.internal.adapters.s
    public boolean b() {
        String string;
        if (!this.d.get()) {
            return false;
        }
        if (this.a != null) {
            String urlPrefix = AdSettings.getUrlPrefix();
            Uri uri = Uri.parse((urlPrefix == null || urlPrefix.isEmpty()) ? "https://www.facebook.com/audience_network/server_side_reward" : String.format(Locale.US, "https://www.%s.facebook.com/audience_network/server_side_reward", urlPrefix));
            Uri.Builder builder = new Uri.Builder();
            builder.scheme(uri.getScheme());
            builder.authority(uri.getAuthority());
            builder.path(uri.getPath());
            builder.query(uri.getQuery());
            builder.fragment(uri.getFragment());
            builder.appendQueryParameter("puid", this.a.getUserID());
            builder.appendQueryParameter("pc", this.a.getCurrency());
            builder.appendQueryParameter("ptid", this.c);
            builder.appendQueryParameter("appid", this.g);
            string = builder.build().toString();
        } else {
            string = null;
        }
        this.j.a(string);
        Intent intent = new Intent(this.e, (Class<?>) AudienceNetworkActivity.getAdActivity());
        safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, AudienceNetworkActivity.VIEW_TYPE, this.l);
        safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, "rewardedVideoAdDataBundle", this.j);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, AudienceNetworkActivity.AUDIENCE_NETWORK_UNIQUE_ID_EXTRA, this.c);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, AudienceNetworkActivity.REWARD_SERVER_URL, string);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "placementId", this.h);
        safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, AudienceNetworkActivity.REQUEST_TIME, this.i);
        if (this.b != -1 && Settings.System.getInt(this.e.getContentResolver(), "accelerometer_rotation", 0) != 1) {
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, AudienceNetworkActivity.PREDEFINED_ORIENTATION_KEY, this.b);
        } else if (!com.facebook.ads.internal.r.a.y(this.e)) {
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, AudienceNetworkActivity.PREDEFINED_ORIENTATION_KEY, 6);
        }
        if (!(this.e instanceof Activity)) {
            safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, safedk_Intent_getFlags_23dfb2233a61b05587d1b30fc400effd(intent) | 268435456);
        }
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.e, intent);
        return true;
    }

    @Override // com.facebook.ads.internal.adapters.AdAdapter
    public String getClientToken() {
        return this.j.a();
    }

    @Override // com.facebook.ads.internal.adapters.AdAdapter
    public void onDestroy() {
        if (this.k != null) {
            try {
                LocalBroadcastManager.getInstance(this.e).unregisterReceiver(this.k);
            } catch (Exception e) {
            }
        }
    }
}
