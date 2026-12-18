package com.applovin.impl.sdk;

/* JADX INFO: loaded from: classes2.dex */
class fl implements Runnable {
    final /* synthetic */ fh a;
    private final String b;
    private final eb c;
    private final fi d;

    fl(fh fhVar, eb ebVar, fi fiVar) {
        this.a = fhVar;
        this.b = ebVar.a();
        this.c = ebVar;
        this.d = fiVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ae.a();
            if (!this.a.b.e() || this.c.g) {
                this.a.c.i(this.b, "Task started execution...");
                this.c.run();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                this.a.c.i(this.b, "Task executed successfully in " + jCurrentTimeMillis2 + "ms.");
                ba baVarA = this.a.b.a();
                baVarA.a(this.b + "_count");
                baVarA.a(this.b + "_time", jCurrentTimeMillis2);
            } else {
                this.a.c.i(this.b, "Task re-scheduled...");
                this.a.a(this.c, this.d, 2000L);
            }
        } catch (Throwable th) {
            this.a.c.e(this.b, "Task failed execution in " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms.", th);
        } finally {
            this.a.c.i("TaskManager", this.d + " queue finished task " + this.c.a() + " with queue size " + (this.a.a(this.d) - 1));
        }
    }
}
