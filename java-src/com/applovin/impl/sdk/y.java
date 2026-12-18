package com.applovin.impl.sdk;

/* JADX INFO: loaded from: classes2.dex */
class y extends eb {
    final /* synthetic */ AppLovinAdServiceImpl a;
    private final p b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private y(AppLovinAdServiceImpl appLovinAdServiceImpl, p pVar) {
        super("UpdateAdTask", appLovinAdServiceImpl.a);
        this.a = appLovinAdServiceImpl;
        this.b = pVar;
    }

    /* synthetic */ y(AppLovinAdServiceImpl appLovinAdServiceImpl, p pVar, t tVar) {
        this(appLovinAdServiceImpl, pVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.e.d("AppLovinAdService", "Attempt update for spec: " + this.b);
        x xVarA = this.a.a(this.b);
        synchronized (xVarA.a) {
            boolean zI = this.b.i();
            boolean zA = this.a.a();
            boolean z = !xVarA.e.isEmpty();
            boolean z2 = System.currentTimeMillis() > xVarA.c;
            this.e.d("AppLovinAdService", "Update ad states - isRefreshEnabled=" + zI + " hasUpdateListeners=" + z + " isCurrentAdExpired=" + z2 + " isDeviceOn=" + zA + " isWaitingForAd=" + xVarA.d);
            if (zI && z && z2 && zA && !xVarA.d) {
                this.e.d("AppLovinAdService", "Performing ad update...");
                xVarA.d = true;
                this.a.a(this.b, new w(this.a, xVarA, null));
            } else {
                this.e.d("AppLovinAdService", "Ad update skipped");
            }
        }
    }
}
