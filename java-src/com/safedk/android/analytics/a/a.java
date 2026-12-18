package com.safedk.android.analytics.a;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.events.ANREvent;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a extends b {
    private static final String f = "ANRReporter";
    private static final String g = "BEFORE_STACK_TRACE";
    private static final String h = "FOREGROUND_ACTIVITY";

    public a(Context context) {
        super(context);
    }

    public void a(g gVar, StackTraceElement[] stackTraceElementArr, StackTraceElement[] stackTraceElementArr2, String str) {
        try {
            Exception exc = new Exception();
            exc.setStackTrace(stackTraceElementArr2);
            Exception exc2 = new Exception();
            exc2.setStackTrace(stackTraceElementArr);
            Logger.d(f, "ANR cause = " + gVar.b());
            Logger.d(f, "ANR stack trace", exc);
            JSONObject jSONObjectA = a(exc, gVar);
            jSONObjectA.put(g, a("before ANR check stack trace", exc2));
            Activity foregroundActivity = com.safedk.android.internal.b.getInstance().getForegroundActivity();
            if (foregroundActivity != null) {
                jSONObjectA.put(h, foregroundActivity.getClass().getName());
            }
            StatsCollector.b().a(new ANREvent(gVar.b(), jSONObjectA, str));
        } catch (Throwable th) {
            Logger.d(f, "unable to report ANR", th);
            new c().b(th);
        }
    }
}
