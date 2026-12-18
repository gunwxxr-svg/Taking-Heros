package com.applovin.impl.adview;

/* JADX INFO: loaded from: classes.dex */
class an implements Runnable {
    final /* synthetic */ ap a;
    final /* synthetic */ int b;
    final /* synthetic */ am c;

    an(am amVar, ap apVar, int i) {
        this.c = amVar;
        this.a = apVar;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        ao aoVarC = this.a.c();
        if (!aoVarC.b()) {
            this.c.a.d("CountdownManager", "Ending countdown for " + this.a.a());
            return;
        }
        if (this.c.d.get() != this.b) {
            this.c.a.w("CountdownManager", "Killing duplicate countdown from previous generation: " + this.a.a());
            return;
        }
        try {
            aoVarC.a();
        } catch (Throwable th) {
            this.c.a.e("CountdownManager", "Encountered error on countdown step for: " + this.a.a(), th);
        }
        this.c.a(this.a, this.b);
    }
}
