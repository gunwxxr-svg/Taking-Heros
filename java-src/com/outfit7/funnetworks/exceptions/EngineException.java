package com.outfit7.funnetworks.exceptions;

import com.outfit7.funnetworks.util.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class EngineException extends RuntimeException {
    private static final long serialVersionUID = 1;
    private static final String TAG = EngineException.class.getSimpleName();
    private static final Pattern p = Pattern.compile("(.*)\\.(.*)\\s*\\(.*\\).*/([^/]*).*\\.cs\\s*:\\s*([0-9]+)\\s*\\)\\s*");
    private static final Pattern unknownFilePattern = Pattern.compile("(.*)\\.(.*)\\s*\\(.*");

    public static EngineException getEngineException(String msg, String stackTrace) {
        String[] lines = stackTrace.split("\r\n|\r|\n");
        StackTraceElement[] stackTraceElements = new StackTraceElement[lines.length];
        for (int i = 0; i < stackTraceElements.length; i++) {
            Matcher m = p.matcher(lines[i]);
            boolean find = m.find();
            String cls = "UnparsedCls";
            String method = "UnparsedMethod";
            String file = "UnparsedFile";
            String line = "-99";
            if (find) {
                try {
                    cls = m.group(1);
                    method = m.group(2);
                    file = m.group(3);
                    line = m.group(4);
                } catch (IllegalStateException e) {
                    Logger.warning(TAG, "Failed parsing error stacktrace", (Throwable) e);
                }
            } else {
                Matcher m2 = unknownFilePattern.matcher(lines[i]);
                boolean find2 = m2.find();
                if (find2) {
                    try {
                        cls = m2.group(1);
                        method = m2.group(2);
                    } catch (IllegalStateException e2) {
                        Logger.warning(TAG, "Failed parsing error stacktrace", (Throwable) e2);
                    }
                }
            }
            stackTraceElements[i] = new StackTraceElement(cls, method, file, Integer.parseInt(line));
        }
        return new EngineException(msg + ";stackTrace=" + stackTrace, stackTraceElements);
    }

    private EngineException(String msg, StackTraceElement[] stElements) {
        super(msg);
        setStackTrace(stElements);
    }
}
