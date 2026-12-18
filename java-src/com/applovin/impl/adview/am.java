package com.applovin.impl.adview;

import android.os.Handler;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinSdk;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class am {
    private final AppLovinLogger a;
    private final Handler b;
    private final Set<ap> c = new HashSet();
    private final AtomicInteger d = new AtomicInteger();

    public am(Handler handler, AppLovinSdk appLovinSdk) {
        if (handler == null) {
            throw new IllegalArgumentException("No handler specified.");
        }
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        this.b = handler;
        this.a = appLovinSdk.getLogger();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ap apVar, int i) {
        this.b.postDelayed(new an(this, apVar, i), apVar.b());
    }

    public void a() {
        HashSet<ap> hashSet = new HashSet(this.c);
        this.a.d("CountdownManager", "Starting " + hashSet.size() + " countdowns...");
        int iIncrementAndGet = this.d.incrementAndGet();
        for (ap apVar : hashSet) {
            this.a.d("CountdownManager", "Starting countdown: " + apVar.a() + " for generation " + iIncrementAndGet + "...");
            a(apVar, iIncrementAndGet);
        }
    }

    public void a(String str, long j, ao aoVar) {
        if (j <= 0) {
            throw new IllegalArgumentException("Invalid step specified.");
        }
        if (this.b == null) {
            throw new IllegalArgumentException("No handler specified.");
        }
        this.a.d("CountdownManager", "Adding countdown: " + str);
        this.c.add(new ap(str, j, aoVar, null));
    }

    public void b() {
        this.a.d("CountdownManager", "Removing all countdowns...");
        c();
        this.c.clear();
    }

    public void c() {
        this.a.d("CountdownManager", "Stopping countdowns...");
        this.d.incrementAndGet();
        this.b.removeCallbacksAndMessages(null);
    }
}
