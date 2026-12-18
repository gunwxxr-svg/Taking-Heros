package o7.org.nexage.sourcekit.mraid.nativefeature;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mopub.mraid.MraidNativeCommandHandler;
import com.my.target.i;
import com.outfit7.funnetworks.util.Logger;
import com.safedk.android.internal.DexBridge;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import o7.org.nexage.sourcekit.mraid.MRAIDBrowser;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDLog;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDNativeFeatureManager;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MRAIDNativeFeatureProvider {
    private static final String TAG = Logger.createTag(MRAIDNativeFeatureProvider.class);
    protected int adType;
    private final Context context;
    protected long fingerPrint;
    protected boolean isInDebugMode;
    private final MRAIDNativeFeatureManager nativeFeatureManager;
    protected int payload;
    protected long timestamp;
    protected boolean useExtendedBarcode;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(Intent p0, String p1, Serializable p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(Intent p0, String p1, long p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(Intent p0, String p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setType(p1);
    }

    public MRAIDNativeFeatureProvider(Context context, MRAIDNativeFeatureManager nativeFeatureManager) {
        this.context = context;
        this.nativeFeatureManager = nativeFeatureManager;
    }

    public final void callTel(String url) {
        if (this.nativeFeatureManager.isTelSupported()) {
            Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(url));
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, intent);
        }
    }

    @SuppressLint({"SimpleDateFormat"})
    @TargetApi(14)
    public void createCalendarEvent(String eventJSON) {
        if (this.nativeFeatureManager.isCalendarSupported()) {
            try {
                JSONObject jsonObject = new JSONObject(eventJSON.replace("\\", "").replace("\"{", "{").replace("}\"", "}"));
                String description = jsonObject.optString("description", "Untitled");
                String location = jsonObject.optString(i.LOCATION, "unknown");
                String summary = jsonObject.optString("summary");
                String[] patterns = {"yyyy-MM-dd'T'HH:mmZ", "yyyy-MM-dd'T'HH:mm:ssZ"};
                String[] dateStrings = new String[2];
                dateStrings[0] = jsonObject.getString("start");
                dateStrings[1] = jsonObject.optString(TtmlNode.END);
                long startTime = 0;
                long endTime = 0;
                for (int i = 0; i < dateStrings.length; i++) {
                    if (!TextUtils.isEmpty(dateStrings[i])) {
                        dateStrings[i] = dateStrings[i].replaceAll("([+-]\\d\\d):(\\d\\d)$", "$1$2");
                        for (String pattern : patterns) {
                            try {
                                SimpleDateFormat sdf = new SimpleDateFormat(pattern);
                                if (i == 0) {
                                    startTime = sdf.parse(dateStrings[i]).getTime();
                                    break;
                                } else {
                                    endTime = sdf.parse(dateStrings[i]).getTime();
                                    break;
                                }
                            } catch (ParseException e) {
                            }
                        }
                    }
                }
                Intent intent = safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(new Intent("android.intent.action.INSERT"), MraidNativeCommandHandler.ANDROID_CALENDAR_CONTENT_TYPE);
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "title", description);
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "description", summary);
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "eventLocation", location);
                if (startTime > 0) {
                    safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, "beginTime", startTime);
                }
                if (endTime > 0) {
                    safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, "endTime", endTime);
                }
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, intent);
            } catch (JSONException e2) {
                MRAIDLog.e(TAG, "Error parsing JSON: " + e2.getLocalizedMessage());
            }
        }
    }

    public void playVideo(String url) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, intent);
    }

    public void openBrowser(String url) {
        if (url.startsWith("market:")) {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, new Intent("android.intent.action.VIEW", Uri.parse(url)));
            return;
        }
        if (url.startsWith("http:") || url.startsWith("https:")) {
            Intent intent = new Intent(this.context, (Class<?>) MRAIDBrowser.class);
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "extra_url", url);
            safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, MRAIDBrowser.MANAGER_EXTRA, this.nativeFeatureManager.getSupportedNativeFeatures());
            safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, "fp", this.fingerPrint);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, MRAIDBrowser.ADTYPE, this.adType);
            safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, MRAIDBrowser.TIMESTAMP, this.timestamp);
            safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, MRAIDBrowser.SHOULD_USE_EXTENDED_BARCODE, this.useExtendedBarcode);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, MRAIDBrowser.PAYLOAD, this.payload);
            safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, MRAIDBrowser.DEBUG_MODE, this.isInDebugMode);
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, intent);
        }
    }

    public void storePicture(final String url) {
        if (this.nativeFeatureManager.isStorePictureSupported()) {
            new Thread(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.nativefeature.MRAIDNativeFeatureProvider.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        MRAIDNativeFeatureProvider.this.storePictureInGallery(url);
                    } catch (Exception e) {
                        MRAIDLog.e(MRAIDNativeFeatureProvider.TAG, e.getLocalizedMessage());
                    }
                }
            }).start();
        }
    }

    public void sendSms(String url) {
        if (this.nativeFeatureManager.isSmsSupported()) {
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse(url));
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SimpleDateFormat"})
    public void storePictureInGallery(String url) {
        SimpleDateFormat gmtDateFormat = new SimpleDateFormat("yyyy-MM-dd-HHmmss");
        String s = getAlbumDir() + "/img" + gmtDateFormat.format(new Date()) + ".png";
        MRAIDLog.i(TAG, "Saving image into: " + s);
        File f = new File(s);
        try {
            InputStream is = new URL(url).openStream();
            OutputStream os = new FileOutputStream(f);
            copyStream(is, os);
            MediaScannerConnection.scanFile(this.context, new String[]{f.getAbsolutePath()}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: o7.org.nexage.sourcekit.mraid.nativefeature.MRAIDNativeFeatureProvider.2
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public void onScanCompleted(String path, Uri uri) {
                    MRAIDLog.d("File saves successfully to " + path);
                }
            });
            MRAIDLog.i(TAG, "Saved image successfully");
        } catch (MalformedURLException e) {
            MRAIDLog.e(TAG, "Not able to save image due to invalid URL: " + e.getLocalizedMessage());
        } catch (IOException e2) {
            MRAIDLog.e(TAG, "Unable to save image: " + e2.getLocalizedMessage());
        }
    }

    private void copyStream(InputStream is, OutputStream os) {
        try {
            byte[] bytes = new byte[1024];
            while (true) {
                int count = is.read(bytes, 0, 1024);
                if (count != -1) {
                    os.write(bytes, 0, count);
                } else {
                    return;
                }
            }
        } catch (Exception ex) {
            MRAIDLog.i(TAG, "Error saving picture: " + ex.getLocalizedMessage());
        }
    }

    private File getAlbumDir() {
        File storageDir = null;
        if ("mounted".equals(Environment.getExternalStorageState())) {
            storageDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "NexageAd");
            if (storageDir != null && !storageDir.mkdirs() && !storageDir.exists()) {
                MRAIDLog.i(TAG, "Failed to create camera directory");
                return null;
            }
        } else {
            MRAIDLog.i(TAG, "External storage is not mounted READ/WRITE.");
        }
        return storageDir;
    }
}
