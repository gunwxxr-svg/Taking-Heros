package com.outfit7.util;

import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes4.dex */
public class RunWithLock {
    private Lock lock;

    public static RunWithLock lock(Lock lock) {
        return new RunWithLock(lock);
    }

    private RunWithLock(Lock lock) {
        this.lock = lock;
    }

    public void exec(Runnable r) {
        this.lock.lock();
        try {
            r.run();
        } finally {
            this.lock.unlock();
        }
    }
}
