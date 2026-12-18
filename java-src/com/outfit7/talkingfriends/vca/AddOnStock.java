package com.outfit7.talkingfriends.vca;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.LinkedHashSet;
import org.springframework.util.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
public class AddOnStock extends LinkedHashSet<String> {
    public static boolean safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(String p0) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        boolean zHasText = StringUtils.hasText(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        return zHasText;
    }

    public AddOnStock() {
    }

    public AddOnStock(AddOnStock stock) {
        super(stock);
    }

    public AddOnStock(String... stock) {
        super(stock.length);
        for (String string : stock) {
            if (safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(string)) {
                add(string);
            }
        }
    }
}
