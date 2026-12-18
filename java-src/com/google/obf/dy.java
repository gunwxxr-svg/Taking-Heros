package com.google.obf;

import android.os.HandlerThread;
import android.os.Process;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class dy extends HandlerThread {
    private final int a;

    public dy(String str, int i) {
        super(str);
        this.a = i;
    }

    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(this.a);
        super.run();
    }
}
