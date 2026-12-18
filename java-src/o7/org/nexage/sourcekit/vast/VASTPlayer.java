package o7.org.nexage.sourcekit.vast;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.outfit7.funnetworks.util.Logger;
import com.safedk.android.internal.DexBridge;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.net.URL;
import o7.org.nexage.sourcekit.VideoType;
import o7.org.nexage.sourcekit.util.DefaultMediaPicker;
import o7.org.nexage.sourcekit.util.NetworkTools;
import o7.org.nexage.sourcekit.vast.activity.O7VASTActivity;
import o7.org.nexage.sourcekit.vast.model.VASTModel;
import o7.org.nexage.sourcekit.vast.processor.VASTProcessor;

/* JADX INFO: loaded from: classes2.dex */
public class VASTPlayer {
    public static final int ERROR_EXCEEDED_WRAPPER_LIMIT = 6;
    public static final int ERROR_NONE = 0;
    public static final int ERROR_NO_NETWORK = 1;
    public static final int ERROR_POST_VALIDATION = 5;
    public static final int ERROR_SCHEMA_VALIDATION = 4;
    public static final int ERROR_VIDEO_PLAYBACK = 7;
    public static final int ERROR_XML_OPEN_OR_READ = 2;
    public static final int ERROR_XML_PARSE = 3;
    private static final String TAG = Logger.createTag(VASTPlayer.class);
    public static final String VERSION = "1.3";
    private boolean closeUponCompletion;
    private Context context;
    private boolean isVpaid;
    public VASTPlayerListener listener;
    private VASTModel vastModel;
    private VideoType videoType;

    public interface VASTPlayerListener {
        void vastClick();

        void vastComplete();

        void vastDismiss();

        void vastError(int i);

        void vastReady();
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(Intent p0, String p1, Serializable p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public VASTPlayer(Context context, VASTPlayerListener listener) {
        this(context, listener, null);
    }

    public VASTPlayer(Context context, VASTPlayerListener listener, VideoType videoType) {
        this.closeUponCompletion = true;
        this.context = context;
        this.listener = listener;
        this.videoType = videoType;
    }

    public void loadVideoWithUrl(final String urlString) {
        Logger.debug(TAG, "loadVideoWithUrl %s", (Object) urlString);
        this.vastModel = null;
        if (NetworkTools.connectedToInternet(this.context)) {
            new Thread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.VASTPlayer.1
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    BufferedReader in = null;
                    try {
                        try {
                            URL url = new URL(urlString);
                            BufferedReader in2 = new BufferedReader(new InputStreamReader(url.openStream()));
                            try {
                                StringBuffer sb = new StringBuffer();
                                while (true) {
                                    String line = in2.readLine();
                                    if (line == null) {
                                        break;
                                    } else {
                                        sb.append(line).append(System.getProperty("line.separator"));
                                    }
                                }
                                if (in2 != null) {
                                    try {
                                        in2.close();
                                    } catch (IOException e) {
                                    }
                                }
                                VASTPlayer.this.loadVideoWithData(sb.toString());
                            } catch (Exception e2) {
                                e = e2;
                                in = in2;
                                VASTPlayer.this.sendError(2);
                                Logger.error(VASTPlayer.TAG, e.getMessage(), (Throwable) e);
                                if (in != null) {
                                    try {
                                        in.close();
                                    } catch (IOException e3) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                in = in2;
                                if (in != null) {
                                    try {
                                        in.close();
                                    } catch (IOException e4) {
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception e5) {
                            e = e5;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }).start();
        } else {
            sendError(1);
        }
    }

    public void setIsVpaid(boolean isVpaid) {
        this.isVpaid = isVpaid;
    }

    public void loadVideoWithData(final String xmlData) {
        Logger.verbose(TAG, "loadVideoWithData\n%s", (Object) xmlData);
        this.vastModel = null;
        if (NetworkTools.connectedToInternet(this.context)) {
            new Thread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.VASTPlayer.2
                @Override // java.lang.Runnable
                public void run() {
                    DefaultMediaPicker mediaPicker = new DefaultMediaPicker(VASTPlayer.this.context);
                    VASTProcessor processor = new VASTProcessor(mediaPicker);
                    int error = processor.process(xmlData, VASTPlayer.this.videoType);
                    if (error != 0) {
                        VASTPlayer.this.sendError(error);
                        return;
                    }
                    VASTPlayer.this.vastModel = processor.getModel();
                    VASTPlayer.this.sendReady();
                }
            }).start();
        } else {
            sendError(1);
        }
    }

    public void play() {
        Logger.debug(TAG, "play");
        if (this.vastModel != null) {
            if (NetworkTools.connectedToInternet(this.context)) {
                Intent vastPlayerIntent = new Intent(this.context, (Class<?>) O7VASTActivity.class);
                safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(vastPlayerIntent, "com.nexage.android.vast.player.vastModel", this.vastModel);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, vastPlayerIntent);
                return;
            }
            sendError(1);
            return;
        }
        Logger.warning(TAG, "vastModel is null; nothing to play");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendReady() {
        Logger.debug(TAG, "sendReady");
        if (this.listener != null) {
            ((Activity) this.context).runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.VASTPlayer.3
                @Override // java.lang.Runnable
                public void run() {
                    VASTPlayer.this.listener.vastReady();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendError(final int error) {
        Logger.debug(TAG, "sendError");
        if (this.listener != null) {
            ((Activity) this.context).runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.VASTPlayer.4
                @Override // java.lang.Runnable
                public void run() {
                    VASTPlayer.this.listener.vastError(error);
                }
            });
        }
    }

    public VASTModel getVastModel() {
        return this.vastModel;
    }

    public void setCloseUponCompletion(boolean close) {
        this.closeUponCompletion = close;
    }

    public boolean closeUponCompletion() {
        return this.closeUponCompletion;
    }
}
