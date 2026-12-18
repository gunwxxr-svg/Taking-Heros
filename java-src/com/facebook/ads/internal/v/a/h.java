package com.facebook.ads.internal.v.a;

import android.os.AsyncTask;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.ThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class h extends AsyncTask<l, Void, n> implements c {
    private static Executor a;
    private a b;
    private b c;
    private Exception d;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/v/a/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/v/a/h;-><clinit>()V");
            safedk_h_clinit_be9855963a231a2fc66a5b1edc74a791();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/v/a/h;-><clinit>()V");
        }
    }

    public h(a aVar, b bVar) {
        this.b = aVar;
        this.c = bVar;
    }

    private AsyncTask safedk_asynctask_h_asyncTaskExecuteOnExecutor_95b012f38bf011e09c3bc5333ee6a876(Executor p1, Object[] p2) {
        Logger.d("FacebookAudienceNetworkThread|SafeDK: Partial-Thread> Lcom/facebook/ads/internal/v/a/h;->safedk_asynctask_h_asyncTaskExecuteOnExecutor_95b012f38bf011e09c3bc5333ee6a876(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;");
        ThreadBridge.sendThreadReport("com.facebook.ads");
        return super.executeOnExecutor(p1, p2);
    }

    static void safedk_h_clinit_be9855963a231a2fc66a5b1edc74a791() {
        a = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public n doInBackground(l... lVarArr) {
        if (lVarArr != null) {
            try {
                if (lVarArr.length > 0) {
                    return this.b.a(lVarArr[0]);
                }
            } catch (Exception e) {
                this.d = e;
                cancel(true);
                return null;
            }
        }
        throw new IllegalArgumentException("DoHttpRequestTask takes exactly one argument of type HttpRequest");
    }

    @Override // com.facebook.ads.internal.v.a.c
    public void a(l lVar) {
        safedk_asynctask_h_asyncTaskExecuteOnExecutor_95b012f38bf011e09c3bc5333ee6a876(a, new l[]{lVar});
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(n nVar) {
        this.c.a(nVar);
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        this.c.a(this.d);
    }
}
