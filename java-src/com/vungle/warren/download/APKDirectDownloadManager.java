package com.vungle.warren.download;

import android.R;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresApi;
import android.support.v4.app.NotificationCompat;
import android.support.v4.content.FileProvider;
import android.support.v4.content.PermissionChecker;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.VungleCameraBridge;
import com.safedk.android.internal.partials.VungleFilesBridge;
import com.safedk.android.internal.partials.VungleNetworkBridge;
import com.safedk.android.internal.partials.VungleNotificationsBridge;
import com.safedk.android.internal.partials.VungleThreadBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.vungle.warren.NetworkStateReceiver;
import com.vungle.warren.locale.LocaleString;
import com.vungle.warren.network.APKDirectDownloader;
import com.vungle.warren.network.Downloader;
import com.vungle.warren.ui.VungleWebViewActivity;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class APKDirectDownloadManager {
    private static final String APK_POSTFIX = "apk";
    public static final int DIRECT_DOWNLOAD_FLAG_DISABLED = 0;
    public static final int DIRECT_DOWNLOAD_FLAG_ENABLED = 1;
    public static final int DIRECT_DOWNLOAD_FLAG_NOT_SET = -1;
    private static final String FOLDER_APK = "apk";
    private static final String FOLDER_NAME = "vungle";
    private static final String TAG = "DirectDownloadManager";
    private static APKDirectDownloadManager _instance;
    private WeakReference<Context> context;
    private APKDirectDownloader downloader;
    private NotificationCompat.Builder mBuilder;
    private NotificationManager notifyManager;
    private List<String> pendingDownloadUrl = new ArrayList();
    private List<Integer> notificationList = new ArrayList();
    private List<Integer> pendingNotificationList = new ArrayList();
    private int apkDirectDownloadStatus = -1;
    private boolean isWifiEnabled = false;
    private boolean isNetworkReceiverEnabled = false;

    static {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/download/APKDirectDownloadManager;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/download/APKDirectDownloadManager;-><clinit>()V");
            safedk_APKDirectDownloadManager_clinit_00a16f040325c354e549819ea4f53e29();
            startTimeStats.stopMeasure("Lcom/vungle/warren/download/APKDirectDownloadManager;-><clinit>()V");
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, b.b);
        VungleCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addCategory(p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
    }

    public static Intent safedk_Intent_setClass_ad8a2c6583f11f7c1749a5a7abcfe09c(Intent p0, Context p1, Class p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setClass(p1, p2);
    }

    public static Intent safedk_Intent_setDataAndType_19b1fba41943ebb5d3e869865decade0(Intent p0, Uri p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setDataAndType(p1, p2);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    static void safedk_APKDirectDownloadManager_clinit_00a16f040325c354e549819ea4f53e29() {
        _instance = new APKDirectDownloadManager();
    }

    public static void init(Context context) {
        _instance.context = new WeakReference<>(context);
        _instance.clearDownloadApkCache();
        if (_instance.downloader == null) {
            _instance.downloader = new APKDirectDownloader(_instance.context.get());
        }
    }

    public static boolean isDirectDownloadEnabled(boolean clientFlag, boolean requiresSideLoading) {
        switch (_instance.apkDirectDownloadStatus) {
            case -1:
                if (clientFlag) {
                    return requiresSideLoading;
                }
                return false;
            case 0:
            default:
                return false;
            case 1:
                return requiresSideLoading;
        }
    }

    public static void setDirectDownloadStatus(int status) {
        _instance.apkDirectDownloadStatus = status;
    }

    public static void download(String url) {
        enableNetworkListener(true, getContext());
        if (!TextUtils.isEmpty(url)) {
            APKDirectDownloadManager aPKDirectDownloadManager = _instance;
            if (isApkUrl(url)) {
                try {
                    String identifier = String.valueOf(System.currentTimeMillis());
                    final int notificationId = identifier.hashCode();
                    if (_instance.isWifiEnabled()) {
                        _instance.notificationList.add(Integer.valueOf(notificationId));
                        final File destFile = _instance.getApkDirectory(identifier);
                        _instance.downloader.download(url, destFile, new Downloader.Listener() { // from class: com.vungle.warren.download.APKDirectDownloadManager.1
                            @Override // com.vungle.warren.network.Downloader.Listener
                            public void onComplete(File file) {
                                Log.d(APKDirectDownloadManager.TAG, "download complete :" + file.getAbsolutePath());
                                APKDirectDownloadManager._instance.installApk(destFile);
                                if (!APKDirectDownloadManager.isDownloadTaskRunning()) {
                                    APKDirectDownloadManager.enableNetworkListener(false, APKDirectDownloadManager.getContext());
                                }
                                APKDirectDownloadManager._instance.notificationList.remove(Integer.valueOf(notificationId));
                            }

                            @Override // com.vungle.warren.network.Downloader.Listener
                            public void onProgress(int progress) {
                                Log.d(APKDirectDownloadManager.TAG, "download progress :" + progress);
                                APKDirectDownloadManager._instance.notifyProgress(notificationId, progress);
                            }

                            @Override // com.vungle.warren.network.Downloader.Listener
                            public void onError(Throwable throwable) {
                                Log.d(APKDirectDownloadManager.TAG, "download complete :" + throwable.getMessage());
                                if (APKDirectDownloadManager.isDownloadTaskRunning()) {
                                    APKDirectDownloadManager.enableNetworkListener(false, APKDirectDownloadManager.getContext());
                                }
                                APKDirectDownloadManager._instance.dismissNotification(notificationId);
                            }
                        });
                    } else {
                        _instance.notifyProgress(notificationId, -1);
                        _instance.pendingNotificationList.add(Integer.valueOf(notificationId));
                        _instance.pendingDownloadUrl.add(url);
                    }
                    return;
                } catch (IOException e) {
                    e.printStackTrace();
                    return;
                }
            }
            Intent intent = new Intent();
            safedk_Intent_setClass_ad8a2c6583f11f7c1749a5a7abcfe09c(intent, _instance.context.get(), VungleWebViewActivity.class);
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, VungleWebViewActivity.INTENT_URL, url);
            safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(_instance.context.get(), intent);
        }
    }

    public static boolean isApkUrl(String url) {
        String ext = MimeTypeMap.getFileExtensionFromUrl(url);
        return ext.toLowerCase().endsWith("apk");
    }

    private void clearDownloadApkCache() {
        VungleThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.vungle.warren.download.APKDirectDownloadManager.2
            @Override // java.lang.Runnable
            public void run() {
                File apkCacheFile = APKDirectDownloadManager.this.getCacheDirectory();
                File[] files = VungleFilesBridge.fileListFiles(apkCacheFile);
                if (files != null && files.length != 0) {
                    for (int i = 0; i < files.length; i++) {
                        if (files[i].isFile() && VungleFilesBridge.fileExists(files[i]) && files[i].isFile()) {
                            Log.d(APKDirectDownloadManager.TAG, "Clear cache:" + VungleFilesBridge.fileGetName(files[i]));
                            VungleFilesBridge.fileDelete(files[i]);
                        }
                    }
                }
            }
        }));
    }

    private File getApkDirectory(String identifier) throws IllegalStateException {
        File folderDir = new File(VungleFilesBridge.fileGetPath(getCacheDirectory()) + File.separator);
        if (!VungleFilesBridge.fileExists(folderDir)) {
            VungleFilesBridge.fileMkdir(folderDir);
        }
        File apkFile = new File(VungleFilesBridge.fileGetPath(getCacheDirectory()) + File.separator + identifier + ".apk");
        return apkFile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File getCacheDirectory() throws IllegalStateException {
        if (this.context == null) {
            throw new IllegalStateException("Context has expired, cannot continue.");
        }
        File dir = new File(VungleFilesBridge.fileGetPath(this.context.get().getCacheDir()) + File.separator + "vungle" + File.separator + "apk");
        if (!VungleFilesBridge.fileExists(dir)) {
            VungleFilesBridge.fileMkdir(dir);
        }
        return dir;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void installApk(File apkFile) {
        Intent installApkIntent = new Intent();
        safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(installApkIntent, "android.intent.action.VIEW");
        safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(installApkIntent, "android.intent.category.DEFAULT");
        safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(installApkIntent, 268435456);
        if (Build.VERSION.SDK_INT > 23) {
            safedk_Intent_setDataAndType_19b1fba41943ebb5d3e869865decade0(installApkIntent, FileProvider.getUriForFile(this.context.get(), "com.vungle.download.provider", apkFile), "application/vnd.android.package-archive");
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(installApkIntent, 3);
        } else {
            safedk_Intent_setDataAndType_19b1fba41943ebb5d3e869865decade0(installApkIntent, Uri.fromFile(apkFile), "application/vnd.android.package-archive");
        }
        if (this.context.get().getPackageManager().queryIntentActivities(installApkIntent, 0).size() > 0) {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context.get(), installApkIntent);
        }
        String name = VungleFilesBridge.fileGetName(apkFile);
        String identifier = name.substring(0, name.length() - 4);
        Log.d(TAG, "identifier is" + identifier);
        dismissNotification(identifier.hashCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyProgress(int notifyId, int progress) {
        Log.d(TAG, "notify id is :" + notifyId + " progress:" + progress);
        if (this.notifyManager == null) {
            Context context = this.context.get();
            this.context.get();
            this.notifyManager = (NotificationManager) context.getSystemService("notification");
            this.mBuilder = new NotificationCompat.Builder(this.context.get());
            this.mBuilder.setSmallIcon(R.drawable.stat_sys_download_done);
        }
        if (progress == -1 || !this.isWifiEnabled) {
            this.mBuilder.setContentTitle(LocaleString.getLocaleText(4)).setContentText(LocaleString.getLocaleText(2)).setProgress(0, 0, false);
        } else if (progress >= 0 && progress < 100) {
            this.mBuilder.setContentTitle(LocaleString.getLocaleText(4)).setContentText(LocaleString.getLocaleText(3));
            this.mBuilder.setProgress(100, progress, false);
        } else {
            this.mBuilder.setContentText(LocaleString.getLocaleText(5)).setProgress(0, 0, false);
        }
        VungleNotificationsBridge.notificationManagerNotify(this.notifyManager, notifyId, this.mBuilder.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissNotification(int identifier) {
        if (this.notifyManager != null) {
            VungleNotificationsBridge.notificationManagerCancel(this.notifyManager, identifier);
        }
    }

    private boolean isWifiEnabled() {
        boolean ret = false;
        if (PermissionChecker.checkCallingOrSelfPermission(this.context.get(), "android.permission.ACCESS_NETWORK_STATE") == 0) {
            Context context = this.context.get();
            this.context.get();
            ConnectivityManager cm = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo info = VungleNetworkBridge.connectivityManagerGetActiveNetworkInfo(cm);
            if (info == null) {
                return false;
            }
            switch (info.getType()) {
                case 0:
                case 7:
                case 9:
                    ret = false;
                    break;
                case 1:
                case 6:
                    ret = true;
                    break;
            }
        }
        this.isWifiEnabled = ret;
        return ret;
    }

    public static void handleDownload(Context context) {
        if (context != null) {
            if (_instance == null || !isDownloadTaskRunning() || _instance.apkDirectDownloadStatus == 0) {
                enableNetworkListener(false, context);
                return;
            }
            ConnectivityManager cm = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo activeNetwork = VungleNetworkBridge.connectivityManagerGetActiveNetworkInfo(cm);
            boolean isConnected = activeNetwork != null && VungleNetworkBridge.networkInfoIsConnectedOrConnecting(activeNetwork) && activeNetwork.getType() == 1;
            if (isConnected && !_instance.isWifiEnabled) {
                resumeDownload();
            } else if (_instance.isWifiEnabled) {
                pauseDownload();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void resumeDownload() {
        _instance.isWifiEnabled = true;
        _instance.downloader.resume();
        if (!_instance.pendingNotificationList.isEmpty()) {
            Iterator<Integer> it = _instance.pendingNotificationList.iterator();
            while (it.hasNext()) {
                int notificationId = it.next().intValue();
                _instance.dismissNotification(notificationId);
            }
        }
        if (!_instance.pendingDownloadUrl.isEmpty()) {
            for (String tmpUrl : _instance.pendingDownloadUrl) {
                download(tmpUrl);
            }
            _instance.pendingDownloadUrl.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pauseDownload() {
        _instance.isWifiEnabled = false;
        _instance.downloader.pause();
        Iterator<Integer> it = _instance.notificationList.iterator();
        while (it.hasNext()) {
            int id = it.next().intValue();
            _instance.notifyProgress(id, -1);
        }
    }

    public static void enableNetworkListener(boolean enabled, Context context) {
        if (_instance.isNetworkReceiverEnabled != enabled && context != null) {
            _instance.isNetworkReceiverEnabled = enabled;
            if (Build.VERSION.SDK_INT < 24) {
                if (enabled) {
                    NetworkStateReceiver.enableBroadcastReceiver(context, true);
                    return;
                } else {
                    NetworkStateReceiver.enableBroadcastReceiver(context, false);
                    return;
                }
            }
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.vungle.warren.download.APKDirectDownloadManager.3
                @Override // android.net.ConnectivityManager.NetworkCallback
                @RequiresApi(api = 24)
                public void onAvailable(Network network) {
                    super.onAvailable(network);
                    Log.d(APKDirectDownloadManager.TAG, "onAvailable:" + network);
                    APKDirectDownloadManager.resumeDownload();
                    APKDirectDownloadManager._instance.isWifiEnabled = true;
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                @RequiresApi(api = 24)
                public void onLost(Network network) {
                    super.onLost(network);
                    Log.d(APKDirectDownloadManager.TAG, "onLost:" + network);
                    APKDirectDownloadManager.pauseDownload();
                    APKDirectDownloadManager._instance.isWifiEnabled = false;
                }
            };
            ConnectivityManager connectivityManager = (ConnectivityManager) _instance.context.get().getSystemService("connectivity");
            if (connectivityManager != null) {
                if (enabled) {
                    NetworkRequest.Builder builder = new NetworkRequest.Builder();
                    builder.addTransportType(1).addCapability(12);
                    connectivityManager.registerNetworkCallback(builder.build(), networkCallback);
                    return;
                }
                connectivityManager.unregisterNetworkCallback(networkCallback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static Context getContext() {
        if (_instance == null || _instance.context == null) {
            return null;
        }
        return _instance.context.get();
    }

    public static boolean isDownloadTaskRunning() {
        return !_instance.pendingDownloadUrl.isEmpty() || _instance.downloader.isDownloadTaskRunning();
    }
}
