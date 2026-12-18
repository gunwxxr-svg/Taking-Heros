package okhttp3.hyprmx.internal.http;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import okhttp3.hyprmx.internal.Util;

/* JADX INFO: loaded from: classes3.dex */
public final class HttpDate {
    public static final long MAX_DATE = 253402300799999L;
    private static final ThreadLocal<DateFormat> a = null;
    private static final String[] b = null;
    private static final DateFormat[] c = null;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http/HttpDate;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/http/HttpDate;-><clinit>()V");
            safedk_HttpDate_clinit_e292f5bbcd23b71c6dc95d58fd139eb5();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/http/HttpDate;-><clinit>()V");
        }
    }

    static void safedk_HttpDate_clinit_e292f5bbcd23b71c6dc95d58fd139eb5() {
        a = new ThreadLocal<DateFormat>() { // from class: okhttp3.hyprmx.internal.http.HttpDate.1
            @Override // java.lang.ThreadLocal
            protected final /* synthetic */ DateFormat initialValue() {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(Util.UTC);
                return simpleDateFormat;
            }
        };
        b = new String[]{"EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};
        c = new DateFormat[15];
    }

    public static Date parse(String value) {
        if (value.length() == 0) {
            return null;
        }
        ParsePosition parsePosition = new ParsePosition(0);
        Date date = a.get().parse(value, parsePosition);
        if (parsePosition.getIndex() != value.length()) {
            synchronized (b) {
                int length = b.length;
                for (int i = 0; i < length; i++) {
                    DateFormat simpleDateFormat = c[i];
                    if (simpleDateFormat == null) {
                        simpleDateFormat = new SimpleDateFormat(b[i], Locale.US);
                        simpleDateFormat.setTimeZone(Util.UTC);
                        c[i] = simpleDateFormat;
                    }
                    parsePosition.setIndex(0);
                    Date date2 = simpleDateFormat.parse(value, parsePosition);
                    if (parsePosition.getIndex() != 0) {
                        return date2;
                    }
                }
                return null;
            }
        }
        return date;
    }

    public static String format(Date value) {
        return a.get().format(value);
    }

    private HttpDate() {
    }
}
