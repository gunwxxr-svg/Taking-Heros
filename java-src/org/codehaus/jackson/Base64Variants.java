package org.codehaus.jackson;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class Base64Variants {
    public static final Base64Variant MIME = null;
    public static final Base64Variant MIME_NO_LINEFEEDS = null;
    public static final Base64Variant MODIFIED_FOR_URL = null;
    public static final Base64Variant PEM = null;
    static final String STD_BASE64_ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/Base64Variants;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/Base64Variants;-><clinit>()V");
            safedk_Base64Variants_clinit_4e4f0c667513a92d11fd301c4e625ab8();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/Base64Variants;-><clinit>()V");
        }
    }

    static void safedk_Base64Variants_clinit_4e4f0c667513a92d11fd301c4e625ab8() {
        MIME = new Base64Variant("MIME", STD_BASE64_ALPHABET, true, '=', 76);
        MIME_NO_LINEFEEDS = new Base64Variant(MIME, "MIME-NO-LINEFEEDS", Integer.MAX_VALUE);
        PEM = new Base64Variant(MIME, "PEM", true, '=', 64);
        StringBuffer sb = new StringBuffer(STD_BASE64_ALPHABET);
        sb.setCharAt(sb.indexOf("+"), '-');
        sb.setCharAt(sb.indexOf("/"), '_');
        MODIFIED_FOR_URL = new Base64Variant("MODIFIED-FOR-URL", sb.toString(), false, (char) 0, Integer.MAX_VALUE);
    }

    public static Base64Variant getDefaultVariant() {
        return MIME_NO_LINEFEEDS;
    }
}
