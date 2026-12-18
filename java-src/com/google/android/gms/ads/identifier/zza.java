package com.google.android.gms.ads.identifier;

import android.net.Uri;
import android.util.Log;
import com.safedk.android.internal.partials.GoogleMobileAdsAdMobNetworkBridge;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zza extends Thread {
    private final /* synthetic */ Map zzl;

    zza(AdvertisingIdClient advertisingIdClient, Map map) {
        this.zzl = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        new zzc();
        Map map = this.zzl;
        Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        for (String str : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str, (String) map.get(str));
        }
        String string = builderBuildUpon.build().toString();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) GoogleMobileAdsAdMobNetworkBridge.urlOpenConnection(new URL(string));
            try {
                int iHttpUrlConnectionGetResponseCode = GoogleMobileAdsAdMobNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                if (iHttpUrlConnectionGetResponseCode < 200 || iHttpUrlConnectionGetResponseCode >= 300) {
                    Log.w("HttpUrlPinger", new StringBuilder(String.valueOf(string).length() + 65).append("Received non-success response code ").append(iHttpUrlConnectionGetResponseCode).append(" from pinging URL: ").append(string).toString());
                }
            } finally {
                GoogleMobileAdsAdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
            }
        } catch (IOException e) {
            e = e;
            String message = e.getMessage();
            Log.w("HttpUrlPinger", new StringBuilder(String.valueOf(string).length() + 27 + String.valueOf(message).length()).append("Error while pinging URL: ").append(string).append(". ").append(message).toString(), e);
        } catch (IndexOutOfBoundsException e2) {
            String message2 = e2.getMessage();
            Log.w("HttpUrlPinger", new StringBuilder(String.valueOf(string).length() + 32 + String.valueOf(message2).length()).append("Error while parsing ping URL: ").append(string).append(". ").append(message2).toString(), e2);
        } catch (RuntimeException e3) {
            e = e3;
            String message3 = e.getMessage();
            Log.w("HttpUrlPinger", new StringBuilder(String.valueOf(string).length() + 27 + String.valueOf(message3).length()).append("Error while pinging URL: ").append(string).append(". ").append(message3).toString(), e);
        }
    }
}
