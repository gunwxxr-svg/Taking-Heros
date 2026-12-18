package iqzone;

import android.app.Activity;
import android.content.Context;
import com.adcolony.sdk.AdColonyInterstitial;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AdColonySessionizer.java */
/* JADX INFO: loaded from: classes3.dex */
public class at {
    private static final Logger a = null;
    private final String b;
    private final String c;
    private final String d;
    private final boolean e;
    private final boolean f;
    private final Context g;
    private as h;
    private Activity i;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/at;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/at;-><clinit>()V");
            safedk_at_clinit_757477230aa0669f80d8f77de697b63c();
            startTimeStats.stopMeasure("Liqzone/at;-><clinit>()V");
        }
    }

    static void safedk_at_clinit_757477230aa0669f80d8f77de697b63c() {
        a = LoggerFactory.getLogger(at.class);
    }

    public synchronized AdColonyInterstitial a() {
        return this.h != null ? this.h.c() : null;
    }

    public at(Context appContext, String zoneID, String zoneIDs, String appID, boolean gdprApplies, boolean consentAvailable) {
        this.e = gdprApplies;
        this.f = consentAvailable;
        this.g = appContext;
        this.b = zoneID;
        this.d = zoneIDs;
        this.c = appID;
    }

    public synchronized void b() {
        if (this.h == null) {
            this.h = new as(this.g, this.b, this.d, this.c, this.f, this.e, new kw<Void, Void>() { // from class: iqzone.at.1
                @Override // iqzone.kw
                public Void a(Void aVoid) {
                    at.a.debug("INIT FAILED DISABLING");
                    at.this.c();
                    return null;
                }
            });
            if (this.i != null) {
                this.h.a(this.i);
            }
        }
    }

    public synchronized void c() {
        if (this.h != null) {
            this.h.a();
            this.h = null;
        }
    }

    public synchronized void a(Activity activity) {
        this.i = activity;
        if (this.h != null) {
            this.h.a(activity);
        }
    }

    public synchronized void d() {
        this.i = null;
        if (this.h != null) {
            this.h.a((Activity) null);
        }
    }

    public synchronized boolean a(boolean realEvent) {
        return this.h != null ? this.h.a(realEvent) : false;
    }

    public boolean e() {
        if (this.h != null) {
            return this.h.b();
        }
        return false;
    }
}
