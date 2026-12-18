package com.smaato.soma.internal.utilities;

import android.support.annotation.Nullable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import mf.org.apache.xml.serialize.LineSeparator;

/* JADX INFO: loaded from: classes2.dex */
public class StringUtils {
    private static final String UTF8 = "UTF-8";

    public static String urlEncodeUTF8(String toFormat) {
        try {
            return URLEncoder.encode(toFormat, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean isEmpty(@Nullable CharSequence str) {
        return str == null || str.length() == 0;
    }

    public static String removeWhiteSpace(String value) {
        return value.trim().replace(LineSeparator.Macintosh, "").replace("\n", "");
    }
}
