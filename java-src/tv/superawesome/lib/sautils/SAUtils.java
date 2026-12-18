package tv.superawesome.lib.sautils;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.partials.SuperAwesomeNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class SAUtils {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static class SASystemSize {
        private static final /* synthetic */ SASystemSize[] $VALUES = null;
        public static final SASystemSize phone = null;
        public static final SASystemSize tablet = null;
        public static final SASystemSize undefined = null;

        static {
            Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sautils/SAUtils$SASystemSize;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sautils/SAUtils$SASystemSize;-><clinit>()V");
            safedk_SAUtils$SASystemSize_clinit_0f83858d012b0f1675959c6d4787f62f();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sautils/SAUtils$SASystemSize;-><clinit>()V");
        }

        private SASystemSize(String str, int i) {
            super(str, i);
        }

        public static SASystemSize valueOf(String name) {
            return (SASystemSize) Enum.valueOf(SASystemSize.class, name);
        }

        public static SASystemSize[] values() {
            return (SASystemSize[]) $VALUES.clone();
        }

        static void safedk_SAUtils$SASystemSize_clinit_0f83858d012b0f1675959c6d4787f62f() {
            undefined = new SASystemSize("undefined", 0) { // from class: tv.superawesome.lib.sautils.SAUtils.SASystemSize.1
                @Override // java.lang.Enum
                public String toString() {
                    return "undefined";
                }
            };
            phone = new SASystemSize("phone", 1) { // from class: tv.superawesome.lib.sautils.SAUtils.SASystemSize.2
                @Override // java.lang.Enum
                public String toString() {
                    return "phone";
                }
            };
            tablet = new SASystemSize("tablet", 2) { // from class: tv.superawesome.lib.sautils.SAUtils.SASystemSize.3
                @Override // java.lang.Enum
                public String toString() {
                    return "tablet";
                }
            };
            $VALUES = new SASystemSize[]{undefined, phone, tablet};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static class SAConnectionType {
        private static final /* synthetic */ SAConnectionType[] $VALUES = null;
        public static final SAConnectionType cellular_2g = null;
        public static final SAConnectionType cellular_3g = null;
        public static final SAConnectionType cellular_4g = null;
        public static final SAConnectionType cellular_unknown = null;
        public static final SAConnectionType ethernet = null;
        public static final SAConnectionType unknown = null;
        public static final SAConnectionType wifi = null;

        static {
            Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sautils/SAUtils$SAConnectionType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sautils/SAUtils$SAConnectionType;-><clinit>()V");
            safedk_SAUtils$SAConnectionType_clinit_ba59624e6ac6377231f8932cfdc192de();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sautils/SAUtils$SAConnectionType;-><clinit>()V");
        }

        private SAConnectionType(String str, int i) {
            super(str, i);
        }

        public static SAConnectionType valueOf(String name) {
            return (SAConnectionType) Enum.valueOf(SAConnectionType.class, name);
        }

        public static SAConnectionType[] values() {
            return (SAConnectionType[]) $VALUES.clone();
        }

        static void safedk_SAUtils$SAConnectionType_clinit_ba59624e6ac6377231f8932cfdc192de() {
            unknown = new SAConnectionType("unknown", 0) { // from class: tv.superawesome.lib.sautils.SAUtils.SAConnectionType.1
                @Override // java.lang.Enum
                public String toString() {
                    return "unknown";
                }
            };
            ethernet = new SAConnectionType("ethernet", 1) { // from class: tv.superawesome.lib.sautils.SAUtils.SAConnectionType.2
                @Override // java.lang.Enum
                public String toString() {
                    return "ethernet";
                }
            };
            wifi = new SAConnectionType("wifi", 2) { // from class: tv.superawesome.lib.sautils.SAUtils.SAConnectionType.3
                @Override // java.lang.Enum
                public String toString() {
                    return "wifi";
                }
            };
            cellular_unknown = new SAConnectionType("cellular_unknown", 3) { // from class: tv.superawesome.lib.sautils.SAUtils.SAConnectionType.4
                @Override // java.lang.Enum
                public String toString() {
                    return "cellular_unknown ";
                }
            };
            cellular_2g = new SAConnectionType("cellular_2g", 4) { // from class: tv.superawesome.lib.sautils.SAUtils.SAConnectionType.5
                @Override // java.lang.Enum
                public String toString() {
                    return "cellular_2g";
                }
            };
            cellular_3g = new SAConnectionType("cellular_3g", 5) { // from class: tv.superawesome.lib.sautils.SAUtils.SAConnectionType.6
                @Override // java.lang.Enum
                public String toString() {
                    return "cellular_3g";
                }
            };
            cellular_4g = new SAConnectionType("cellular_4g", 6) { // from class: tv.superawesome.lib.sautils.SAUtils.SAConnectionType.7
                @Override // java.lang.Enum
                public String toString() {
                    return "cellular_4g";
                }
            };
            $VALUES = new SAConnectionType[]{unknown, ethernet, wifi, cellular_unknown, cellular_2g, cellular_3g, cellular_4g};
        }
    }

    public static class SASize {
        public int height;
        public int width;

        SASize(int w, int h) {
            this.width = 0;
            this.height = 0;
            this.width = w;
            this.height = h;
        }
    }

    public static Rect mapSourceSizeIntoBoundingSize(float sourceW, float sourceH, float boundingW, float boundingH) {
        float H;
        float W;
        float Y;
        float X;
        if (boundingW == 1.0f || boundingW == 0.0f) {
            boundingW = sourceW;
        }
        if (boundingH == 1.0f || boundingH == 0.0f) {
            boundingH = sourceH;
        }
        float oldR = boundingW / boundingH;
        float newR = sourceW / sourceH;
        if (oldR > newR) {
            W = sourceW;
            H = W / oldR;
            X = 0.0f;
            Y = (sourceH - H) / 2.0f;
        } else {
            H = sourceH;
            W = H * oldR;
            Y = 0.0f;
            X = (sourceW - W) / 2.0f;
        }
        return new Rect((int) X, (int) Y, (int) W, (int) H);
    }

    public static boolean isTargetRectInFrameRect(Rect target, Rect frame) {
        float x11 = frame.left;
        float y11 = frame.top;
        float x12 = frame.left + frame.right;
        float y12 = frame.top + frame.bottom;
        float x21 = target.left;
        float y21 = target.top;
        float x22 = target.left + target.right;
        float y22 = target.top + target.bottom;
        float overlap_x = Math.max(0.0f, Math.min(x12, x22)) - Math.max(x11, x21);
        float overlap_y = Math.max(0.0f, Math.min(y12, y22)) - Math.max(y11, y21);
        float overlap = overlap_x * overlap_y;
        float barea = target.right * target.bottom;
        float threshold = barea / 2.0f;
        return overlap > threshold;
    }

    public static int randomNumberBetween(int min, int max) {
        Random rand = new Random();
        return rand.nextInt((max - min) + 1) + min;
    }

    public static String generateUniqueKey() {
        int length = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXZY0123456789".length();
        String s = "";
        for (int i = 0; i < 32; i++) {
            int index = randomNumberBetween(0, length - 1);
            s = s + "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXZY0123456789".charAt(index);
        }
        return s;
    }

    public static List removeAllButFirstElement(List original) {
        if (original == null || original.size() < 1) {
            return original;
        }
        List finalList = new ArrayList();
        finalList.add(original.get(0));
        return finalList;
    }

    public static float getScaleFactor(Activity activity) {
        DisplayMetrics metrics = new DisplayMetrics();
        Display display = activity.getWindowManager().getDefaultDisplay();
        display.getMetrics(metrics);
        return metrics.densityDpi / 160.0f;
    }

    public static SASize getRealScreenSize(Activity activity, boolean rotate) {
        new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay();
        View decorView = activity.getWindow().getDecorView();
        return !rotate ? new SASize(decorView.getWidth(), decorView.getHeight()) : new SASize(decorView.getHeight(), decorView.getWidth());
    }

    public static SASystemSize getSystemSize() {
        DisplayMetrics dm = Resources.getSystem().getDisplayMetrics();
        int width = dm.widthPixels;
        int height = dm.heightPixels;
        int dens = dm.densityDpi;
        double wi = ((double) width) / ((double) dens);
        double hi = ((double) height) / ((double) dens);
        double x = Math.pow(wi, 2.0d);
        double y = Math.pow(hi, 2.0d);
        double screenInches = Math.sqrt(x + y);
        return screenInches < 6.0d ? SASystemSize.phone : SASystemSize.tablet;
    }

    public static String getVerboseSystemDetails() {
        return "android_" + getSystemSize().toString();
    }

    public static String getAppLabel(Context context) {
        PackageManager packageManager;
        String defaultAppLabel = "Unknown";
        if (context == null || (packageManager = context.getPackageManager()) == null) {
            return "Unknown";
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getApplicationInfo().packageName, 0);
            String name = (String) (applicationInfo != null ? packageManager.getApplicationLabel(applicationInfo) : "Unknown");
            defaultAppLabel = URLEncoder.encode(name, "UTF-8");
            return defaultAppLabel;
        } catch (PackageManager.NameNotFoundException e) {
            return defaultAppLabel;
        } catch (UnsupportedEncodingException e2) {
            return defaultAppLabel;
        }
    }

    public static boolean isClassAvailable(String className) {
        try {
            Class.forName(className);
            return true;
        } catch (ClassNotFoundException | NullPointerException e) {
            return false;
        }
    }

    public static SAConnectionType getNetworkConnectivity(Context context) {
        if (context == null) {
            return SAConnectionType.unknown;
        }
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo info = SuperAwesomeNetworkBridge.connectivityManagerGetActiveNetworkInfo(cm);
        if (info == null || !SuperAwesomeNetworkBridge.networkInfoIsConnected(info)) {
            return SAConnectionType.unknown;
        }
        if (info.getType() == 1) {
            return SAConnectionType.wifi;
        }
        if (info.getType() == 0) {
            int networkType = info.getSubtype();
            switch (networkType) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return SAConnectionType.cellular_2g;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return SAConnectionType.cellular_3g;
                case 13:
                    return SAConnectionType.cellular_4g;
                default:
                    return SAConnectionType.unknown;
            }
        }
        return SAConnectionType.unknown;
    }

    public static String getUserAgent(Context context) {
        if (Build.VERSION.SDK_INT >= 17) {
            if (context != null) {
                try {
                    return WebSettings.getDefaultUserAgent(context);
                } catch (Exception e) {
                    return System.getProperty("http.agent");
                }
            }
            return System.getProperty("http.agent");
        }
        if (context != null) {
            return new WebView(context).getSettings().getUserAgentString();
        }
        return System.getProperty("http.agent");
    }

    public static int getCacheBuster() {
        return randomNumberBetween(1000000, 1500000);
    }

    public static String formGetQueryFromDict(JSONObject dict) {
        String queryString = "";
        if (dict == null) {
            return "";
        }
        ArrayList<String> queryArray = new ArrayList<>();
        Iterator<String> keys = dict.keys();
        while (keys.hasNext()) {
            String key = keys.next();
            Object valObj = dict.opt(key);
            String val = valObj != null ? valObj.toString().replace("\"", "") : "";
            queryArray.add(key + Constants.RequestParameters.EQUAL + val + Constants.RequestParameters.AMPERSAND);
        }
        for (String queryObj : queryArray) {
            queryString = queryString + queryObj;
        }
        return queryString.length() > 1 ? queryString.substring(0, queryString.length() - 1) : queryString;
    }

    public static String encodeDictAsJsonDict(JSONObject dict) {
        return (dict == null || dict.length() == 0) ? "%7B%7D" : encodeURL(dict.toString());
    }

    public static String encodeURL(String urlStr) {
        if (urlStr == null || urlStr.equals("")) {
            return "";
        }
        try {
            return URLEncoder.encode(urlStr, "UTF-8");
        } catch (UnsupportedEncodingException | NullPointerException e) {
            return "";
        }
    }

    public static String findBaseURLFromResourceURL(String resourceURL) {
        if (resourceURL == null || !isValidURL(resourceURL)) {
            return null;
        }
        String workString = resourceURL.replace("\\", "");
        String[] components = workString.split("/");
        String result = "";
        for (int i = 0; i < components.length - 1; i++) {
            result = result + components[i] + "/";
        }
        if (!isValidURL(result)) {
            result = null;
        }
        return result;
    }

    public static boolean isJSONEmpty(JSONObject dict) {
        return dict == null || dict.length() == 0 || dict.toString().equals("{}");
    }

    public static boolean isValidURL(String url) {
        Pattern pattern = Pattern.compile("https?:\\/\\/(www\\.)?[-a-zA-Z0-9@:%._\\+~#=]{2,256}\\.[a-z]{2,6}\\b([-a-zA-Z0-9@:%_\\+.~#?&//=]*)", 2);
        return (url == null || url.equals("http://") || url.equals("https://") || !pattern.matcher(url).matches()) ? false : true;
    }

    public static boolean isValidEmail(CharSequence target) {
        Pattern pattern = Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$", 2);
        return (target == null || target.toString().isEmpty() || !pattern.matcher(target).matches()) ? false : true;
    }
}
