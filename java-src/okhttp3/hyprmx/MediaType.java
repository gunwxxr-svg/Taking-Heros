package okhttp3.hyprmx;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class MediaType {
    private static final Pattern a = null;
    private static final Pattern b = null;
    private final String c;
    private final String d;
    private final String e;

    @Nullable
    private final String f;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/MediaType;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/MediaType;-><clinit>()V");
            safedk_MediaType_clinit_9160ee38b3b13b51051f6b5c7e417f61();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/MediaType;-><clinit>()V");
        }
    }

    static void safedk_MediaType_clinit_9160ee38b3b13b51051f6b5c7e417f61() {
        a = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
        b = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    }

    private MediaType(String mediaType, String type, String subtype, @Nullable String charset) {
        this.c = mediaType;
        this.d = type;
        this.e = subtype;
        this.f = charset;
    }

    @Nullable
    public static MediaType parse(String string) {
        String strGroup;
        Matcher matcher = a.matcher(string);
        if (!matcher.lookingAt()) {
            return null;
        }
        String lowerCase = matcher.group(1).toLowerCase(Locale.US);
        String lowerCase2 = matcher.group(2).toLowerCase(Locale.US);
        Matcher matcher2 = b.matcher(string);
        int iEnd = matcher.end();
        String str = null;
        while (iEnd < string.length()) {
            matcher2.region(iEnd, string.length());
            if (!matcher2.lookingAt()) {
                return null;
            }
            String strGroup2 = matcher2.group(1);
            if (strGroup2 == null || !strGroup2.equalsIgnoreCase("charset")) {
                strGroup = str;
            } else {
                strGroup = matcher2.group(2);
                if (strGroup != null) {
                    if (strGroup.startsWith("'") && strGroup.endsWith("'") && strGroup.length() > 2) {
                        strGroup = strGroup.substring(1, strGroup.length() - 1);
                    }
                } else {
                    strGroup = matcher2.group(3);
                }
                if (str != null && !strGroup.equalsIgnoreCase(str)) {
                    return null;
                }
            }
            iEnd = matcher2.end();
            str = strGroup;
        }
        return new MediaType(string, lowerCase, lowerCase2, str);
    }

    public final String type() {
        return this.d;
    }

    public final String subtype() {
        return this.e;
    }

    @Nullable
    public final Charset charset() {
        return charset(null);
    }

    @Nullable
    public final Charset charset(@Nullable Charset defaultValue) {
        try {
            return this.f != null ? Charset.forName(this.f) : defaultValue;
        } catch (IllegalArgumentException e) {
            return defaultValue;
        }
    }

    public final String toString() {
        return this.c;
    }

    public final boolean equals(@Nullable Object other) {
        return (other instanceof MediaType) && ((MediaType) other).c.equals(this.c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }
}
