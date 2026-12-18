package o7.org.nexage.sourcekit.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.outfit7.funnetworks.util.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class NetworkTools {
    private static final String TAG = Logger.createTag(HttpTools.class);

    public static boolean connectedToInternet(Context context) {
        Logger.debug(TAG, "Testing connectivity:");
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo wifiNetwork = cm.getNetworkInfo(1);
        if (wifiNetwork != null && wifiNetwork.isConnected()) {
            Logger.debug(TAG, "Connected to Internet");
            return true;
        }
        NetworkInfo mobileNetwork = cm.getNetworkInfo(0);
        if (mobileNetwork != null && mobileNetwork.isConnected()) {
            Logger.debug(TAG, "Connected to Internet");
            return true;
        }
        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        if (activeNetwork != null && activeNetwork.isConnected()) {
            Logger.debug(TAG, "Connected to Internet");
            return true;
        }
        Logger.debug(TAG, "No Internet connection");
        return false;
    }
}
