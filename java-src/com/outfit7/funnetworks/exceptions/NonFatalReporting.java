package com.outfit7.funnetworks.exceptions;

import android.content.Context;
import android.content.SharedPreferences;
import com.outfit7.funnetworks.AppConfig;
import com.outfit7.funnetworks.grid.GridManager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class NonFatalReporting {
    private static WeakReference<Context> mContext;
    private static WeakReference<TopExceptionHandler> mTopExceptionHandler;

    private static Context getContext() {
        if (mContext != null) {
            return mContext.get();
        }
        return null;
    }

    public static void setContext(Context context) {
        mContext = new WeakReference<>(context);
    }

    private static TopExceptionHandler getTopExceptionHandler() {
        if (mTopExceptionHandler != null) {
            return mTopExceptionHandler.get();
        }
        return null;
    }

    public static void setTopExceptionHandler(TopExceptionHandler topExceptionHandler) {
        mTopExceptionHandler = new WeakReference<>(topExceptionHandler);
    }

    public static void postNonFatalException(Throwable exception) {
        postNonFatalException(exception, null);
    }

    public static void postNonFatalException(Throwable exception, HashMap<String, String> extraErrorData) {
        TopExceptionHandler topExceptionHandler = getTopExceptionHandler();
        Context context = getContext();
        if (topExceptionHandler != null && context != null) {
            StringBuilder builder = new StringBuilder();
            if (extraErrorData != null) {
                for (Map.Entry<String, String> entry : extraErrorData.entrySet()) {
                    builder.append(entry.getKey());
                    builder.append(": ");
                    builder.append(entry.getValue());
                    builder.append(",\n");
                }
                builder.append("\n");
            }
            builder.append(topExceptionHandler.getStackTraceAsString(true, exception));
            ErrorObject errorObject = new ErrorObject(context, builder.toString().split("\\r?\\n"), topExceptionHandler.appId, topExceptionHandler.pid);
            topExceptionHandler.saveErrorObject(errorObject);
            postNonFatalException(errorObject.ts);
        }
    }

    private static void postNonFatalException(long timeStamp) {
        TopExceptionHandler topExceptionHandler;
        Context context = getContext();
        if (context != null) {
            SharedPreferences prefs = context.getSharedPreferences("prefs", 0);
            String sendNonFatal = prefs.getString(GridManager.SEND_NON_FATAL_REPORT_ENABLED, "true");
            if ((sendNonFatal.equals("true") || !AppConfig.RC) && (topExceptionHandler = getTopExceptionHandler()) != null) {
                topExceptionHandler.startSendingService("exception.errorObject", timeStamp, "non_fatal");
            }
        }
    }
}
