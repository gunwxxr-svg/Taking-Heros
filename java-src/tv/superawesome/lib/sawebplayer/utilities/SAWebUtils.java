package tv.superawesome.lib.sawebplayer.utilities;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.safedk.android.internal.partials.SuperAwesomeNetworkBridge;
import com.safedk.android.internal.partials.SuperAwesomeThreadBridge;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public class SAWebUtils {

    /* JADX INFO: loaded from: classes.dex */
    public interface Listener {
        void didLoadContent(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String readContentsOfURL(String url) {
        String content = null;
        InputStream is = null;
        try {
            HttpURLConnection conn = (HttpURLConnection) SuperAwesomeNetworkBridge.urlOpenConnection(new URL(url));
            int responseCode = SuperAwesomeNetworkBridge.httpUrlConnectionGetResponseCode(conn);
            if (responseCode == 200) {
                is = SuperAwesomeNetworkBridge.urlConnectionGetInputStream(conn);
                byte[] buf = new byte[1500];
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int count = is.read(buf);
                    if (count == -1) {
                        break;
                    }
                    String data = new String(buf, 0, count);
                    sb.append(data);
                }
                content = sb.toString();
            }
            SuperAwesomeNetworkBridge.httpUrlConnectionDisconnect(conn);
        } catch (IOException e) {
        } finally {
            if (is != null) {
                try {
                    is.close();
                } catch (IOException e2) {
                }
            }
        }
        return content;
    }

    public static float dipToPixels(Context context, float dipValue) {
        DisplayMetrics metrics = context.getResources().getDisplayMetrics();
        return TypedValue.applyDimension(1, dipValue, metrics);
    }

    public static void loadContentsOfURL(final Context context, final String url, final Listener listener) {
        SuperAwesomeThreadBridge.threadStart(new Thread(new Runnable() { // from class: tv.superawesome.lib.sawebplayer.utilities.SAWebUtils.1
            @Override // java.lang.Runnable
            public void run() {
                final String contents = SAWebUtils.readContentsOfURL(url);
                if (!TextUtils.isEmpty(contents)) {
                    ((Activity) context).runOnUiThread(new Runnable() { // from class: tv.superawesome.lib.sawebplayer.utilities.SAWebUtils.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (listener != null) {
                                listener.didLoadContent(contents);
                            }
                        }
                    });
                } else if (listener != null) {
                    listener.didLoadContent(null);
                }
            }
        }));
    }
}
