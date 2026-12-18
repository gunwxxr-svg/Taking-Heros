package com.chartboost.sdk.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Model.CBError;
import com.mopub.common.Constants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.ChartboostCameraBridge;
import com.safedk.android.internal.partials.ChartboostNetworkBridge;
import com.safedk.android.internal.partials.ChartboostThreadBridge;
import com.safedk.android.utils.Logger;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class ak {
    final ai a;
    final Handler b;
    private final Executor c;
    private final ah d;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.b.a);
        ChartboostCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    public ak(Executor executor, ah ahVar, ai aiVar, Handler handler) {
        this.c = executor;
        this.d = ahVar;
        this.a = aiVar;
        this.b = handler;
    }

    public void a(com.chartboost.sdk.Model.c cVar, boolean z, String str, CBError.CBClickError cBClickError, aj ajVar) {
        if (cVar != null) {
            cVar.x = false;
            if (cVar.b()) {
                cVar.l = 4;
            }
        }
        if (!z) {
            if (com.chartboost.sdk.i.c != null) {
                com.chartboost.sdk.i.c.didFailToRecordClick(str, cBClickError);
            }
        } else if (cVar != null && cVar.w != null) {
            this.d.a(cVar.w);
        } else if (ajVar != null) {
            this.d.a(ajVar);
        }
    }

    public void a(final com.chartboost.sdk.Model.c cVar, final String str, final Activity activity, final aj ajVar) {
        try {
            String scheme = new URI(str).getScheme();
            if (scheme == null) {
                a(cVar, false, str, CBError.CBClickError.URI_INVALID, ajVar);
            } else if (!scheme.equals(Constants.HTTP) && !scheme.equals("https")) {
                a(cVar, str, (Context) activity, ajVar);
            } else {
                ChartboostThreadBridge.executorExecute(this.c, new Runnable() { // from class: com.chartboost.sdk.impl.ak.1
                    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        String str2;
                        Throwable th;
                        Exception e;
                        try {
                            String str3 = str;
                            if (ak.this.a.b()) {
                                HttpURLConnection httpURLConnection = null;
                                try {
                                    try {
                                        HttpURLConnection httpURLConnection2 = (HttpURLConnection) ChartboostNetworkBridge.urlOpenConnection(new URL(str));
                                        try {
                                            httpURLConnection2.setInstanceFollowRedirects(false);
                                            httpURLConnection2.setConnectTimeout(10000);
                                            httpURLConnection2.setReadTimeout(10000);
                                            String headerField = httpURLConnection2.getHeaderField("Location");
                                            if (headerField == null) {
                                                headerField = str3;
                                            }
                                            if (httpURLConnection2 != null) {
                                                ChartboostNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
                                                str2 = headerField;
                                            } else {
                                                str2 = headerField;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            httpURLConnection = httpURLConnection2;
                                            CBLogging.a("CBURLOpener", "Exception raised while opening a HTTP Conection", e);
                                            if (httpURLConnection != null) {
                                                ChartboostNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            httpURLConnection = httpURLConnection2;
                                            if (httpURLConnection == null) {
                                                throw th;
                                            }
                                            ChartboostNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                            throw th;
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } else {
                                str2 = str3;
                            }
                            a(str2);
                        } catch (Exception e4) {
                            com.chartboost.sdk.Tracking.a.a(ak.class, "open followTask", e4);
                        }
                    }

                    private void a(final String str2) {
                        Runnable runnable = new Runnable() { // from class: com.chartboost.sdk.impl.ak.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    ak.this.a(cVar, str2, (Context) activity, ajVar);
                                } catch (Exception e) {
                                    com.chartboost.sdk.Tracking.a.a(ak.class, "open openOnUiThread Runnable.run", e);
                                }
                            }
                        };
                        if (activity != null) {
                            activity.runOnUiThread(runnable);
                        } else {
                            ak.this.b.post(runnable);
                        }
                    }
                });
            }
        } catch (URISyntaxException e) {
            a(cVar, false, str, CBError.CBClickError.URI_INVALID, ajVar);
        }
    }

    void a(com.chartboost.sdk.Model.c cVar, String str, Context context, aj ajVar) {
        String str2;
        if (cVar != null && cVar.b()) {
            cVar.l = 5;
        }
        if (context == null) {
            context = com.chartboost.sdk.i.m;
        }
        if (context == null) {
            a(cVar, false, str, CBError.CBClickError.NO_HOST_ACTIVITY, ajVar);
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            if (!(context instanceof Activity)) {
                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
            }
            safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(str));
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            str2 = str;
        } catch (Exception e) {
            if (str.startsWith("market://")) {
                try {
                    str = "http://market.android.com/" + str.substring(9);
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    if (!(context instanceof Activity)) {
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent2, 268435456);
                    }
                    safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent2, Uri.parse(str));
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent2);
                    str2 = str;
                } catch (Exception e2) {
                    CBLogging.a("CBURLOpener", "Exception raised openeing an inavld playstore URL", e2);
                    a(cVar, false, str, CBError.CBClickError.URI_UNRECOGNIZED, ajVar);
                    return;
                }
            } else {
                a(cVar, false, str, CBError.CBClickError.URI_UNRECOGNIZED, ajVar);
                str2 = str;
            }
        }
        a(cVar, true, str2, null, ajVar);
    }

    public boolean a(String str) {
        try {
            Context context = com.chartboost.sdk.i.m;
            Intent intent = new Intent("android.intent.action.VIEW");
            if (!(context instanceof Activity)) {
                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
            }
            safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(str));
            return context.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
        } catch (Exception e) {
            CBLogging.a("CBURLOpener", "Cannot open URL", e);
            com.chartboost.sdk.Tracking.a.a(ak.class, "canOpenURL", e);
            return false;
        }
    }

    public void a(com.chartboost.sdk.Model.c cVar, String str, aj ajVar) {
        a(cVar, str, cVar != null ? cVar.g.a() : null, ajVar);
    }
}
