package iqzone;

import com.google.android.gms.games.GamesStatusCodes;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: IPAddressUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class hk {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hk;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hk;-><clinit>()V");
            safedk_hk_clinit_966b66cbe98db76ad18d6457ecc49d32();
            startTimeStats.stopMeasure("Liqzone/hk;-><clinit>()V");
        }
    }

    static void safedk_hk_clinit_966b66cbe98db76ad18d6457ecc49d32() {
        a = LoggerFactory.getLogger(jd.class);
    }

    public static String a() throws lp {
        String ip = b("http://checkip.amazonaws.com/");
        a.debug("ip =" + ip);
        if (ip != null) {
            return ip.trim();
        }
        String ip2 = b("http://icanhazip.com/");
        a.debug("ip1 =" + ip2);
        if (ip2 != null) {
            return ip2.trim();
        }
        String ip3 = b("http://curlmyip.com/");
        a.debug("ip2 =" + ip3);
        if (ip3 != null) {
            return ip3.trim();
        }
        String ip4 = b("http://www.trackip.net/ip");
        a.debug("ip3 =" + ip4);
        if (ip4 != null) {
            return ip4.trim();
        }
        return "";
    }

    private static String b(String url) throws lp {
        try {
            Map<String, String> headers = new HashMap<>();
            headers.put("Connection", "close");
            String returnVal = ni.a(new URL(url), headers, GamesStatusCodes.STATUS_SNAPSHOT_NOT_FOUND);
            if (a(returnVal)) {
                return returnVal;
            }
            return null;
        } catch (nc e) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
        } catch (MalformedURLException e2) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
        } catch (IOException e3) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e3);
        }
    }

    public static boolean a(String ip) {
        a.debug("validating IP " + ip);
        if (ip == null) {
            return false;
        }
        Pattern pattern = Pattern.compile("^([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])$");
        Matcher matcher = pattern.matcher(ip.trim());
        a.debug("matches " + matcher.matches());
        return matcher.matches();
    }
}
