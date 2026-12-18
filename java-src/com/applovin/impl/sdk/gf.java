package com.applovin.impl.sdk;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
class gf extends TimerTask {
    final /* synthetic */ ge a;

    gf(ge geVar) {
        this.a = geVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        try {
            try {
                this.a.e.run();
                synchronized (this.a.g) {
                    this.a.b = null;
                }
            } catch (Throwable th) {
                if (this.a.a != null) {
                    this.a.a.getLogger().e("Timer", "Encountered error while executing timed task", th);
                }
                synchronized (this.a.g) {
                    this.a.b = null;
                }
            }
        } catch (Throwable th2) {
            synchronized (this.a.g) {
                this.a.b = null;
                throw th2;
            }
        }
    }
}
