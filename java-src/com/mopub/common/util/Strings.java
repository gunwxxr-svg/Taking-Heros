package com.mopub.common.util;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class Strings {
    private static Pattern absolutePattern;
    private static Pattern percentagePattern;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/util/Strings;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/util/Strings;-><clinit>()V");
            safedk_Strings_clinit_ef465b0395ad6dd02a5f67374af6e759();
            startTimeStats.stopMeasure("Lcom/mopub/common/util/Strings;-><clinit>()V");
        }
    }

    static void safedk_Strings_clinit_ef465b0395ad6dd02a5f67374af6e759() {
        percentagePattern = Pattern.compile("((\\d{1,2})|(100))%");
        absolutePattern = Pattern.compile("\\d{2}:\\d{2}:\\d{2}(.\\d{3})?");
    }

    public static String fromStream(InputStream inputStream) throws IOException {
        int numberBytesRead = 0;
        StringBuilder out = new StringBuilder();
        byte[] bytes = new byte[4096];
        while (numberBytesRead != -1) {
            out.append(new String(bytes, 0, numberBytesRead));
            numberBytesRead = inputStream.read(bytes);
        }
        inputStream.close();
        return out.toString();
    }

    public static boolean isPercentageTracker(String progressValue) {
        return !TextUtils.isEmpty(progressValue) && percentagePattern.matcher(progressValue).matches();
    }

    public static boolean isAbsoluteTracker(String progressValue) {
        return !TextUtils.isEmpty(progressValue) && absolutePattern.matcher(progressValue).matches();
    }

    @Nullable
    public static Integer parseAbsoluteOffset(@Nullable String progressValue) {
        if (progressValue == null) {
            return null;
        }
        String[] split = progressValue.split(":");
        if (split.length == 3) {
            return Integer.valueOf((Integer.parseInt(split[0]) * 60 * 60 * 1000) + (Integer.parseInt(split[1]) * 60 * 1000) + ((int) (Float.parseFloat(split[2]) * 1000.0f)));
        }
        return null;
    }
}
