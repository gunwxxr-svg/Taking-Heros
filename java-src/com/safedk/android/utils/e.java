package com.safedk.android.utils;

import com.safedk.android.analytics.events.ActiveUserEvent;
import com.safedk.android.analytics.events.base.StatsEvent;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private static final String a = e.class.getSimpleName();

    public static int a(Set<StatsEvent> set, long j, long j2) {
        long jB = g.b(j);
        long jA = g.a(j2);
        int i = 0;
        while (jB < jA) {
            try {
                set.add(new ActiveUserEvent(jB));
                jB += 60;
                i++;
            } catch (Throwable th) {
                Logger.e(a, "failed during generation of user events");
            }
        }
        if (i > 0) {
            Logger.d(a, "created #" + i + " ActiveUserEvent");
        }
        return i;
    }
}
