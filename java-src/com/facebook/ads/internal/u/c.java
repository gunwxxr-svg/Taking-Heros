package com.facebook.ads.internal.u;

import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Base64;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.h;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.v.a.m;
import com.facebook.ads.internal.w.b.i;
import com.facebook.ads.internal.w.b.n;
import com.facebook.ads.internal.w.b.u;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    @Nullable
    private static a a;
    private static final n j = null;
    private static final ThreadPoolExecutor k = null;
    private final Context b;
    private final d c = d.a();
    private final com.facebook.ads.internal.r.a d;
    private Map<String, String> e;
    private b f;
    private com.facebook.ads.internal.u.b g;
    private com.facebook.ads.internal.v.a.a h;
    private final String i;

    /* JADX INFO: renamed from: com.facebook.ads.internal.u.c$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/u/c$3;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/u/c$3;-><clinit>()V");
                safedk_c$3_clinit_d16f89c7ab8a1e2572906baf655d0f84();
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/u/c$3;-><clinit>()V");
            }
        }

        static void safedk_c$3_clinit_d16f89c7ab8a1e2572906baf655d0f84() {
            a = new int[e.a.values().length];
            try {
                a[e.a.c.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[e.a.b.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface a {
        C0053c a(c cVar, com.facebook.ads.internal.u.b bVar);

        void a(c cVar, Map<String, String> map);
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface b {
        void a(com.facebook.ads.internal.protocol.a aVar);

        void a(f fVar);
    }

    /* JADX INFO: renamed from: com.facebook.ads.internal.u.c$c, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes.dex */
    public static class C0053c {

        @Nullable
        public final f a;

        @Nullable
        public final com.facebook.ads.internal.protocol.a b;
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/u/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/u/c;-><clinit>()V");
            safedk_c_clinit_f76289bde5b63191f07960c63e3ff0cd();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/u/c;-><clinit>()V");
        }
    }

    public c(Context context) {
        this.b = context.getApplicationContext();
        this.d = com.facebook.ads.internal.r.a.af(this.b);
        String urlPrefix = AdInternalSettings.getUrlPrefix();
        this.i = TextUtils.isEmpty(urlPrefix) ? "https://graph.facebook.com/network_ads_common" : String.format(Locale.US, "https://graph.%s.facebook.com/network_ads_common", urlPrefix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.facebook.ads.internal.protocol.a aVar) {
        if (this.f != null) {
            this.f.a(aVar);
        }
        a();
    }

    private void a(f fVar) {
        if (this.f != null) {
            this.f.a(fVar);
        }
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0042 A[Catch: Exception -> 0x0216, TRY_LEAVE, TryCatch #1 {Exception -> 0x0216, blocks: (B:13:0x002b, B:15:0x003c, B:17:0x0042), top: B:99:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6 A[Catch: Exception -> 0x0213, TRY_LEAVE, TryCatch #2 {Exception -> 0x0213, blocks: (B:29:0x008f, B:31:0x00a0, B:33:0x00a6), top: B:101:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0219  */
    /* JADX WARN: Code duplicated, block: B:97:0x021c  */
    public void a(String str) {
        boolean zFileDelete;
        try {
            e eVarA = this.c.a(str);
            com.facebook.ads.internal.m.c cVarA = eVarA.a();
            if (cVarA != null) {
                this.d.a(cVarA.b());
                if (AdInternalSettings.d) {
                    if (com.facebook.ads.internal.r.a.V(this.b)) {
                        Context context = this.b;
                        zFileDelete = context != null;
                        if (zFileDelete) {
                            try {
                                File file = new File(context.getFilesDir(), "com.facebook.ads.ipc");
                                if (!FacebookAudienceNetworkFilesBridge.fileExists(file)) {
                                    zFileDelete = FacebookAudienceNetworkFilesBridge.fileCreateNewFile(file);
                                }
                                if (zFileDelete) {
                                    e = null;
                                } else {
                                    e = new Exception("Can't create ipc marker.");
                                }
                            } catch (Exception e) {
                                e = e;
                            }
                        } else if (zFileDelete) {
                            e = new Exception("Can't create ipc marker.");
                        } else {
                            e = null;
                        }
                        if (e != null) {
                            com.facebook.ads.internal.w.h.a.a(context, "ipc", com.facebook.ads.internal.w.h.b.ac, e);
                        }
                    } else {
                        Context context2 = this.b;
                        zFileDelete = context2 != null;
                        if (zFileDelete) {
                            try {
                                File file2 = new File(context2.getFilesDir(), "com.facebook.ads.ipc");
                                if (FacebookAudienceNetworkFilesBridge.fileExists(file2)) {
                                    zFileDelete = FacebookAudienceNetworkFilesBridge.fileDelete(file2);
                                }
                                if (zFileDelete) {
                                    e = null;
                                } else {
                                    e = new Exception("Can't delete ipc marker.");
                                }
                            } catch (Exception e2) {
                                e = e2;
                            }
                        } else if (zFileDelete) {
                            e = new Exception("Can't delete ipc marker.");
                        } else {
                            e = null;
                        }
                        if (e != null) {
                            com.facebook.ads.internal.w.h.a.a(context2, "ipc", com.facebook.ads.internal.w.h.b.ac, e);
                        }
                    }
                }
                com.facebook.ads.internal.f.a.a(this.b, cVarA.c());
                com.facebook.ads.internal.u.a.a(cVarA.a().d(), this.g);
                com.facebook.ads.internal.w.g.a.a(this.b, k, cVarA);
            }
            switch (AnonymousClass3.a[eVarA.b().ordinal()]) {
                case 1:
                    if (com.facebook.ads.internal.r.a.z(this.b)) {
                        com.facebook.ads.internal.p.a.a(this.b, c());
                    }
                    f fVar = (f) eVarA;
                    if (cVarA != null) {
                        if (cVarA.a().e()) {
                            com.facebook.ads.internal.u.a.a(str, this.g);
                        }
                        String str2 = this.e != null ? this.e.get("CLIENT_REQUEST_ID") : null;
                        String strC = eVarA.c();
                        if (!TextUtils.isEmpty(strC) && !TextUtils.isEmpty(str2)) {
                            StringBuilder sb = new StringBuilder();
                            for (int i = 0; i < "73q8p304q6q511r89s8os2801s1o9sq1".length(); i++) {
                                char cCharAt = "73q8p304q6q511r89s8os2801s1o9sq1".charAt(i);
                                if ((cCharAt >= 'a' && cCharAt <= 'm') || (cCharAt >= 'A' && cCharAt <= 'M')) {
                                    cCharAt = (char) (cCharAt + '\r');
                                } else if ((cCharAt >= 'n' && cCharAt <= 'z') || (cCharAt >= 'N' && cCharAt <= 'Z')) {
                                    cCharAt = (char) (cCharAt - '\r');
                                }
                                sb.append(cCharAt);
                            }
                            byte[] bytes = (str2 + strC + sb.toString()).getBytes("iso-8859-1");
                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                            messageDigest.update(bytes, 0, bytes.length);
                            if (!eVarA.d().equals(i.a(messageDigest.digest()))) {
                                com.facebook.ads.internal.w.h.a.b(this.b, "network", com.facebook.ads.internal.w.h.b.t, new h());
                            }
                            byte[] bytes2 = (strC + str2 + sb.toString()).getBytes("iso-8859-1");
                            MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-1");
                            messageDigest2.update(bytes2, 0, bytes2.length);
                            com.facebook.ads.internal.k.e.a(new com.facebook.ads.internal.k.a(strC, i.a(messageDigest2.digest())), this.b);
                        }
                        if (!TextUtils.isEmpty(eVarA.e()) && !TextUtils.isEmpty(str2)) {
                            new com.facebook.ads.internal.q.a(this.b, str2, eVarA.e()).a();
                        }
                    }
                    a(fVar);
                    break;
                case 2:
                    g gVar = (g) eVarA;
                    String strF = gVar.f();
                    AdErrorType adErrorTypeAdErrorTypeFromCode = AdErrorType.adErrorTypeFromCode(gVar.g(), AdErrorType.ERROR_MESSAGE);
                    if (strF != null) {
                        str = strF;
                    }
                    a(com.facebook.ads.internal.protocol.a.a(adErrorTypeAdErrorTypeFromCode, str));
                    break;
                default:
                    a(com.facebook.ads.internal.protocol.a.a(AdErrorType.UNKNOWN_RESPONSE, str));
                    break;
            }
        } catch (Exception e3) {
            a(com.facebook.ads.internal.protocol.a.a(AdErrorType.PARSER_FAILURE, e3.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.facebook.ads.internal.v.a.b c() {
        return new com.facebook.ads.internal.v.a.b() { // from class: com.facebook.ads.internal.u.c.2
            void a(m mVar) {
                com.facebook.ads.internal.u.a.b(c.this.g);
                c.this.h = null;
                try {
                    com.facebook.ads.internal.v.a.n nVarA = mVar.a();
                    if (nVarA != null) {
                        String strE = nVarA.e();
                        e eVarA = c.this.c.a(strE);
                        if (eVarA.b() == e.a.b) {
                            g gVar = (g) eVarA;
                            String strF = gVar.f();
                            c.this.a(com.facebook.ads.internal.protocol.a.a(AdErrorType.adErrorTypeFromCode(gVar.g(), AdErrorType.ERROR_MESSAGE), strF == null ? strE : strF));
                            return;
                        }
                    }
                } catch (JSONException e) {
                }
                c.this.a(com.facebook.ads.internal.protocol.a.a(AdErrorType.NETWORK_ERROR, mVar.getMessage()));
            }

            @Override // com.facebook.ads.internal.v.a.b
            public void a(com.facebook.ads.internal.v.a.n nVar) {
                if (nVar != null) {
                    String strE = nVar.e();
                    com.facebook.ads.internal.u.a.b(c.this.g);
                    c.this.h = null;
                    c.this.a(strE);
                }
            }

            @Override // com.facebook.ads.internal.v.a.b
            public void a(Exception exc) {
                if (m.class.equals(exc.getClass())) {
                    a((m) exc);
                } else {
                    c.this.a(com.facebook.ads.internal.protocol.a.a(AdErrorType.NETWORK_ERROR, exc.getMessage()));
                }
            }
        };
    }

    static void safedk_c_clinit_f76289bde5b63191f07960c63e3ff0cd() {
        j = new n();
        k = (ThreadPoolExecutor) Executors.newCachedThreadPool(j);
    }

    public void a() {
        if (this.h != null) {
            this.h.c(1);
            this.h.b(1);
            this.h = null;
        }
    }

    public void a(com.facebook.ads.internal.u.b bVar) {
        a(bVar, false);
    }

    public void a(final com.facebook.ads.internal.u.b bVar, final boolean z) {
        C0053c c0053cA;
        a();
        if (!z && a != null && (c0053cA = a.a(this, bVar)) != null) {
            if (c0053cA.a != null) {
                a(c0053cA.a);
                return;
            } else if (c0053cA.b != null) {
                a(c0053cA.b);
                return;
            }
        }
        if (u.a(this.b) == u.a.b) {
            a(new com.facebook.ads.internal.protocol.a(AdErrorType.NETWORK_ERROR, "No network connection"));
            return;
        }
        this.g = bVar;
        com.facebook.ads.internal.l.a.a(this.b);
        if (!com.facebook.ads.internal.u.a.a(bVar)) {
            k.submit(new Runnable() { // from class: com.facebook.ads.internal.u.c.1
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    com.facebook.ads.internal.g.b.a(c.this.b);
                    com.facebook.ads.internal.n.d.a(c.this.b);
                    if (bVar.f().a()) {
                        try {
                            bVar.f().a(com.facebook.ads.internal.g.b.b);
                        } catch (com.facebook.ads.internal.protocol.b e) {
                            c.this.a(com.facebook.ads.internal.protocol.a.a(e));
                        }
                        c.this.a(bVar.f().b());
                        return;
                    }
                    c.this.e = bVar.g();
                    if (z && c.a != null) {
                        c.a.a(c.this, c.this.e);
                    }
                    try {
                        c.this.e.put("M_BANNER_KEY", new String(Base64.encode((c.this.b.getPackageName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + c.this.b.getPackageManager().getInstallerPackageName(c.this.b.getPackageName())).getBytes(), 2)));
                    } catch (Exception e2) {
                    }
                    try {
                        c.this.h = com.facebook.ads.internal.w.e.d.a(c.this.b, bVar.a() == com.facebook.ads.internal.protocol.e.l || bVar.a() == com.facebook.ads.internal.protocol.e.j || bVar.a() == com.facebook.ads.internal.protocol.e.k || bVar.a() == null);
                        c.this.h.b(c.this.i, c.this.h.a().a(c.this.e), c.this.c());
                    } catch (Exception e3) {
                        c.this.a(com.facebook.ads.internal.protocol.a.a(AdErrorType.AD_REQUEST_FAILED, e3.getMessage()));
                    }
                }
            });
            return;
        }
        String strC = com.facebook.ads.internal.u.a.c(bVar);
        if (strC != null) {
            a(strC);
        } else {
            a(com.facebook.ads.internal.protocol.a.a(AdErrorType.LOAD_TOO_FREQUENTLY, null));
        }
    }

    public void a(b bVar) {
        this.f = bVar;
    }
}
