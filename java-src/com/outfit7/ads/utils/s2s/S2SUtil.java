package com.outfit7.ads.utils.s2s;

import android.content.Context;
import com.outfit7.ads.configuration.BaseConfig;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.RESTClient;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class S2SUtil {
    private static final String TAG = Logger.createTag(S2SUtil.class);

    public static File setTemplateFile(Context context, String templateName) throws IOException {
        File dir = new File(context.getFilesDir(), "com.outfit7.s2s");
        dir.mkdirs();
        if (dir.isDirectory()) {
            return new File(dir, templateName);
        }
        throw new IOException("Couldn't create folder " + dir);
    }

    public static void fireURL(final String url, String userAgent, final BaseConfig config) {
        if (url == null) {
            Logger.debug(TAG, "fireURL, not firing, url == null");
        } else {
            new Thread(new Runnable() { // from class: com.outfit7.ads.utils.s2s.S2SUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    Logger.debug(S2SUtil.TAG, "fireURL, url = %s", (Object) url);
                    MyHttpResponse response = null;
                    try {
                        response = RESTClient.getResponse(url.toString(), null, RESTClient.RequestType.GET, FunNetworks.getUserAgent(), new StringBuilder(), Integer.valueOf((int) config.ad.connectionEstablishedTimeoutMilliseconds), null);
                        Logger.debug(S2SUtil.TAG, "statusLine = %s", (Object) Integer.valueOf(response.getResponseCode()));
                    } catch (Exception e) {
                        Logger.debug(S2SUtil.TAG, "", (Throwable) e);
                    } finally {
                        if (response != null) {
                            response.closeConnection();
                        }
                    }
                }
            }).start();
        }
    }

    public static void fireImpressionTrackers(String[] impressionTrackers, String userAgent, BaseConfig config) {
        if (impressionTrackers != null) {
            for (String url : impressionTrackers) {
                fireURL(url, userAgent, config);
            }
        }
    }

    public static void fireClickTrackers(String[] clickTrackers, String userAgent, BaseConfig config) {
        if (clickTrackers != null) {
            for (String url : clickTrackers) {
                fireURL(url, userAgent, config);
            }
        }
    }
}
