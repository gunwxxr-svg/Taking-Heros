package com.smaato.soma;

import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.utilities.Controller;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CrashReportTemplate<T> {
    public abstract T process() throws Exception;

    public T execute() {
        try {
            return process();
        } catch (Throwable e) {
            Debugger.showLog(new LogMessage("Error", "Crash Detected", 2, DebugCategory.EXCEPTION, e));
            Controller.getInstance().registerProblem();
            if (Debugger.isCrashReportingEnabled()) {
                SentryClient.getInstance().sendCrash(e);
            }
            return null;
        }
    }
}
