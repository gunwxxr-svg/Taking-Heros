package com.vungle.warren.tasks.runnable;

import android.support.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PriorityRunnable implements Comparable, Runnable {
    public abstract Integer getPriority();

    @Override // java.lang.Comparable
    public int compareTo(@NonNull Object o) {
        if (!(o instanceof PriorityRunnable)) {
            return -1;
        }
        Integer current = getPriority();
        Integer incoming = ((PriorityRunnable) o).getPriority();
        return incoming.compareTo(current);
    }
}
