package o7.org.nexage.sourcekit.util;

import android.text.TextUtils;
import com.outfit7.funnetworks.util.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public class HttpTools {
    private static final int MAX_REDIRECTS = 10;
    private static final String TAG = Logger.createTag(HttpTools.class);

    /* JADX WARN: Type inference failed for: r0v2, types: [o7.org.nexage.sourcekit.util.HttpTools$1] */
    public static void httpGetURL(final String url) {
        if (!TextUtils.isEmpty(url)) {
            new Thread() { // from class: o7.org.nexage.sourcekit.util.HttpTools.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    HttpURLConnection conn = null;
                    try {
                        Logger.verbose(HttpTools.TAG, "connection to URL:%s", (Object) url);
                        URL httpUrl = new URL(url);
                        HttpURLConnection.setFollowRedirects(true);
                        conn = (HttpURLConnection) httpUrl.openConnection();
                        conn.setConnectTimeout(5000);
                        conn.setRequestProperty("Connection", "close");
                        conn.setRequestMethod(Values.GET);
                        int code = conn.getResponseCode();
                        Logger.verbose(HttpTools.TAG, "response code:%s, for URL:", Integer.valueOf(code), url);
                    } catch (Exception e) {
                        Logger.warning(HttpTools.TAG, "%s: %s", url, e.getMessage(), e);
                    } finally {
                        if (conn != null) {
                            try {
                                conn.disconnect();
                            } catch (Exception e2) {
                            }
                        }
                    }
                }
            }.start();
        } else {
            Logger.warning(TAG, "url is null or empty");
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [o7.org.nexage.sourcekit.util.HttpTools$2] */
    public static void mixedProtocolHttpGetURL(final String url) {
        if (!TextUtils.isEmpty(url)) {
            new Thread() { // from class: o7.org.nexage.sourcekit.util.HttpTools.2
                /* JADX WARN: Code duplicated, block: B:37:0x009e A[EXC_TOP_SPLITTER, FINALLY_INSNS, SYNTHETIC] */
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    HttpURLConnection conn = null;
                    try {
                        Logger.verbose(HttpTools.TAG, "connection to URL:%s", (Object) url);
                        String nextUrl = url;
                        int redirectCounter = 0;
                        while (true) {
                            URL httpUrl = new URL(nextUrl);
                            conn = (HttpURLConnection) httpUrl.openConnection();
                            conn.setConnectTimeout(5000);
                            conn.setRequestProperty("Connection", "close");
                            conn.setRequestMethod(Values.GET);
                            conn.setInstanceFollowRedirects(false);
                            int code = conn.getResponseCode();
                            Logger.verbose(HttpTools.TAG, "response code:%s, for URL:%s", Integer.valueOf(code), url);
                            if (code == 301 || code == 302) {
                                redirectCounter++;
                                if (redirectCounter > 10) {
                                    throw new IllegalStateException("Too many redirects when firing http urls.");
                                }
                                String location = conn.getHeaderField("Location");
                                URL base = new URL(nextUrl);
                                URL next = new URL(base, location);
                                nextUrl = next.toExternalForm();
                            } else {
                                if (conn != null) {
                                    try {
                                        return;
                                    } catch (Exception e) {
                                        return;
                                    }
                                }
                                return;
                            }
                            if (conn != null) {
                                try {
                                    conn.disconnect();
                                } catch (Exception e2) {
                                }
                            }
                        }
                    } catch (Exception e3) {
                        Logger.warning(HttpTools.TAG, "%s: %s", url, e3.getMessage(), e3);
                    } finally {
                        if (conn != null) {
                            conn.disconnect();
                        }
                    }
                }
            }.start();
        } else {
            Logger.warning(TAG, "url is null or empty");
        }
    }
}
