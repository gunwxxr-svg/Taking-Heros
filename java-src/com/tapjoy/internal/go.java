package com.tapjoy.internal;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class go {
    final ga a;
    ScheduledFuture c;
    final AtomicBoolean b = new AtomicBoolean();
    private final Runnable d = new Runnable() { // from class: com.tapjoy.internal.go.1
        @Override // java.lang.Runnable
        public final void run() {
            if (go.this.b.compareAndSet(true, false)) {
                fy.a("The session ended");
                ga gaVar = go.this.a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - gaVar.c;
                ge geVar = gaVar.a;
                synchronized (geVar) {
                    long jA = geVar.c.i.a() + jElapsedRealtime;
                    geVar.c.i.a(jA);
                    geVar.b.i = Long.valueOf(jA);
                }
                dy.a aVarA = gaVar.a(eb.APP, BigQueryCommonEventParams.GroupId.Session);
                aVarA.i = Long.valueOf(jElapsedRealtime);
                gaVar.a(aVarA);
                gaVar.c = 0L;
                ge geVar2 = gaVar.a;
                long jLongValue = aVarA.e.longValue();
                synchronized (geVar2) {
                    SharedPreferences.Editor editorA = geVar2.c.a();
                    geVar2.c.j.a(editorA, jLongValue);
                    geVar2.c.k.a(editorA, jElapsedRealtime);
                    editorA.commit();
                    geVar2.b.j = Long.valueOf(jLongValue);
                    geVar2.b.k = Long.valueOf(jElapsedRealtime);
                }
                final fz fzVar = gaVar.b;
                if (fzVar.b != null) {
                    fzVar.a();
                    new ho() { // from class: com.tapjoy.internal.fz.1
                        AnonymousClass1() {
                        }

                        @Override // com.tapjoy.internal.ho
                        public final boolean a() {
                            return !fz.this.a.c();
                        }
                    }.run();
                }
                fzVar.a.flush();
                ev.d.notifyObservers();
            }
        }
    };
    private final Runnable e = new Runnable() { // from class: com.tapjoy.internal.go.2
        @Override // java.lang.Runnable
        public final void run() {
        }
    };

    go(ga gaVar) {
        this.a = gaVar;
    }

    public final void a() {
        if (this.b.get()) {
            if (!Boolean.FALSE.booleanValue()) {
                this.d.run();
            } else {
                if (this.c != null && !this.c.cancel(false)) {
                    return;
                }
                this.c = gp.a.schedule(this.d, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS, TimeUnit.MILLISECONDS);
            }
        }
    }
}
