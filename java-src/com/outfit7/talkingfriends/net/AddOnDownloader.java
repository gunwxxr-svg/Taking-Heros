package com.outfit7.talkingfriends.net;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.res.AssetManager;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.util.AndroidException;
import android.widget.RemoteViews;
import com.outfit7.engine.animation.AnimatingThread;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.addon.AddOn;
import com.outfit7.talkingfriends.addon.StoreInventory;
import com.outfit7.talkingfriends.animations.DefaultSpeechAnimation;
import com.outfit7.talkingfriends.event.EventListener;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes4.dex */
public class AddOnDownloader implements EventListener {
    public static final String DOT_SD = ".sd";
    protected static final long NOTIFICATION_UPDATE_TIMEOUT = 2000;
    private static final String TAG = AddOnDownloader.class.getName();
    private String addons_installed;
    private String appName;
    private Thread dispatcherThread;
    private String getting_addons;
    private int iconRID;
    protected long lastNotificationUpdateTime;
    protected MainProxy main;
    private Notification notification;
    private int notificationID;
    private NotificationManager notificationManager;
    private int notificationProgressBarMax;
    private StoreInventory storeInventory;
    private int whiteIconRID;
    private boolean alreadyDownloading = false;
    private boolean isPaused = false;
    private String currentlyDownloadingID = null;
    private int sizeEstimateFactor = 10;
    private boolean notificationsEnabled = true;
    private Set<String> undeletableAnimationFolders = new HashSet();
    private LinkedList<AddOnDownloaderQueueItem> queue = new LinkedList<>();

    /* JADX INFO: loaded from: classes2.dex */
    public enum State {
        NOT_INSTALLED,
        INSTALLED,
        INSTALLED_BUT_UPDATABLE
    }

    public AddOnDownloader(MainProxy main, StoreInventory storeInventory, String appName, int iconRID, int whiteIconRID, int notificationID) {
        this.main = main;
        this.storeInventory = storeInventory;
        this.appName = appName;
        this.iconRID = iconRID;
        this.whiteIconRID = whiteIconRID;
        this.notificationID = notificationID;
        this.getting_addons = main.getString(R.string.getting_addons);
        this.addons_installed = main.getString(R.string.addons_installed);
        main.getEventBus().addListener(-1, this);
        main.getEventBus().addListener(-2, this);
        main.getEventBus().addListener(-7, this);
    }

    public void setMsgStrings(String getting_addons, String addons_installed) {
        this.getting_addons = getting_addons;
        this.addons_installed = addons_installed;
    }

    public void setSizeEstimateFactor(int sizeEstimateFactor) {
        this.sizeEstimateFactor = sizeEstimateFactor;
    }

    public void setNotificationsEnabled(boolean enabled) {
        this.notificationsEnabled = enabled;
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        switch (eventId) {
            case -7:
            case -2:
                this.isPaused = true;
                break;
            case -1:
                this.isPaused = false;
                break;
        }
    }

    public File getFolder(boolean justAnimations) {
        return justAnimations ? new File(TalkingFriendsApplication.getSdCardAssetsDir(), AnimatingThread.PATH_TO_ANIMATIONS) : TalkingFriendsApplication.getSdCardAssetsDir();
    }

    public State isAddOnInstalled(AddOn addOn) {
        File marker = getMarker(addOn, null);
        if (marker.exists()) {
            Logger.debug(TAG, addOn.getId() + " is already installed!");
            return State.INSTALLED;
        }
        int oldHeight = getOldHeight(addOn, addOn.getAnimationUrls());
        if (oldHeight > 0) {
            addOn.setOldHeight(oldHeight);
            Logger.debug(TAG, addOn.getId() + " is already installed with old height of " + oldHeight);
            return State.INSTALLED;
        }
        if (getOldVersion(addOn, false) > 0) {
            return State.INSTALLED_BUT_UPDATABLE;
        }
        if (getOldVersion(addOn, true) > 0) {
            addOn.setOldHeight(0);
            return State.INSTALLED_BUT_UPDATABLE;
        }
        return State.NOT_INSTALLED;
    }

    private int getOldVersion(AddOn addOn, boolean oldHeight) {
        int curVersion = 1;
        try {
            curVersion = Integer.parseInt(addOn.getAnimationUrls().replace(".zip", ""));
        } catch (Exception e) {
        }
        int version = curVersion;
        if (version > 1) {
            for (int version2 = version; version2 >= 1; version2--) {
                if (!oldHeight) {
                    if (getMarker(addOn, version2 + ".zip").exists()) {
                        Logger.debug(TAG, addOn.getId() + " is already installed, but is version " + version2 + " instead of " + curVersion);
                        return version2;
                    }
                } else {
                    int height = getOldHeight(addOn, version2 + ".zip");
                    if (height > 0) {
                        Logger.debug(TAG, addOn.getId() + " is already installed with old height of " + height + ", but is version " + version2 + " instead of " + curVersion);
                        return version2;
                    }
                }
            }
        }
        return 0;
    }

    private int getOldHeight(final AddOn addOn, final String animationUrls) {
        int height = 0;
        FilenameFilter filenameFilter = new FilenameFilter() { // from class: com.outfit7.talkingfriends.net.AddOnDownloader.1
            @Override // java.io.FilenameFilter
            public boolean accept(File dir, String filename) {
                return filename.startsWith(new StringBuilder().append(addOn.getId()).append(".").toString()) && filename.endsWith(new StringBuilder().append(".a.").append(animationUrls).append(AddOnDownloader.DOT_SD).toString());
            }
        };
        String[] list = getFolder(addOn.getVopt() == null).list(filenameFilter);
        if (list == null || list.length == 0) {
            Logger.debug(TAG, addOn.getId() + " doesn't exist in any height");
        } else {
            for (String str : list) {
                try {
                    int curHeight = Integer.parseInt(str.replace(addOn.getId() + ".", "").replace(".a." + animationUrls + DOT_SD, ""));
                    if (curHeight > height) {
                        height = curHeight;
                    }
                } catch (Exception e) {
                }
            }
        }
        return height;
    }

    public File getMarker(AddOn addOn, String animationUrls) {
        String animURL = this.storeInventory.getAnimationUrl(addOn, animationUrls);
        String animFile = animURL.substring(animURL.lastIndexOf("/") + 1);
        return new File(getFolder(addOn.getVopt() == null), animFile + DOT_SD);
    }

    public boolean haveMarker(AddOn addOn, String animationUrls) {
        String animURL = this.storeInventory.getAnimationUrl(addOn, animationUrls);
        String animFile = animURL.substring(animURL.lastIndexOf("/") + 1);
        AssetManager am = this.main.getAssets();
        try {
            InputStream is = am.open(AnimatingThread.PATH_TO_ANIMATIONS + animFile + DOT_SD);
            try {
                is.close();
                return true;
            } catch (IOException e) {
                return true;
            } catch (Throwable th) {
                return true;
            }
        } catch (IOException e2) {
            return getMarker(addOn, animationUrls).exists();
        }
    }

    public boolean delete(AddOn addOn) {
        int oldHeight;
        File marker = getMarker(addOn, null);
        if (!marker.exists() && (oldHeight = getOldHeight(addOn, addOn.getAnimationUrls())) > 0) {
            marker = new File(getMarker(addOn, null).getAbsolutePath().replace("." + this.storeInventory.getHeight() + ".a.", "." + oldHeight + ".a."));
        }
        if (marker.exists()) {
            File animFolder = getFolder(addOn.getVopt() == null);
            File[] folders = animFolder.listFiles();
            for (File folder : folders) {
                if (folder.isDirectory() && !hasUndeletableAddons(folder)) {
                    File addOnDir = new File(folder, addOn.getId());
                    if (addOnDir.exists()) {
                        File[] frames = addOnDir.listFiles();
                        for (File frame : frames) {
                            frame.delete();
                        }
                        addOnDir.delete();
                    }
                }
            }
            marker.delete();
            Logger.debug(TAG, addOn.getId() + " marker deleted!");
            return true;
        }
        Logger.debug(TAG, addOn.getId() + " marker did not exist. Nothing deleted!");
        return false;
    }

    private boolean hasUndeletableAddons(File folder) {
        if (folder == null) {
            return false;
        }
        String folderName = folder.getName();
        return this.undeletableAnimationFolders.contains(folderName);
    }

    public void addUndeletableAnimationFolder(File folder) {
        Preconditions.checkArgument(folder != null && folder.exists() && folder.isDirectory(), "The specified undeletable folder is not a directory.");
        this.undeletableAnimationFolders.add(folder.getName());
    }

    public boolean enqueue(AddOnDownloaderQueueItem aodq) {
        boolean z = false;
        Logger.debug(getClass().getSimpleName() + ": enqueuing addon '" + aodq.getAddOn().getDescription() + "'...");
        if (isAddOnInstalled(aodq.getAddOn()) == State.INSTALLED) {
            Logger.warning(getClass().getSimpleName() + ": Addon '" + aodq.getAddOn().getDescription() + "' already installed!");
        } else {
            synchronized (this.queue) {
                for (AddOnDownloaderQueueItem item : this.queue) {
                    if (item.getAddOn().getId().equals(aodq.getAddOn().getId())) {
                        Logger.warning(getClass().getSimpleName() + ": Addon '" + aodq.getAddOn().getDescription() + "' is already in AddOnDownloader queue!");
                    }
                }
                if (this.currentlyDownloadingID != null && this.currentlyDownloadingID.equals(aodq.getAddOn().getId())) {
                    Logger.warning(getClass().getSimpleName() + ": Addon '" + aodq.getAddOn().getDescription() + "' is currently downloading!");
                } else {
                    if (isAddOnInstalled(aodq.getAddOn()) == State.INSTALLED_BUT_UPDATABLE) {
                        Logger.warning(getClass().getSimpleName() + ": Addon '" + aodq.getAddOn().getDescription() + "' is already installed but is old. Deleting its marker!");
                        File markerOld = getMarker(aodq.getAddOn(), getOldVersion(aodq.getAddOn(), false) + ".zip");
                        if (!markerOld.exists()) {
                            String animationUrls = getOldVersion(aodq.getAddOn(), true) + ".zip";
                            int oldHeight = getOldHeight(aodq.getAddOn(), animationUrls);
                            markerOld = new File(getMarker(aodq.getAddOn(), animationUrls).getAbsolutePath().replace("." + this.storeInventory.getHeight() + ".a.", "." + oldHeight + ".a."));
                        }
                        markerOld.delete();
                    }
                    synchronized (this.queue) {
                        this.queue.add(aodq);
                    }
                    downloadNext();
                    z = true;
                }
            }
        }
        return z;
    }

    private void downloadNext() {
        if (!this.queue.isEmpty() && this.alreadyDownloading) {
            Logger.debug(getClass().getSimpleName() + ": addon downloading queue already started, your addon will be downloaded when it gets it's turn");
            return;
        }
        this.alreadyDownloading = true;
        this.dispatcherThread = new Thread() { // from class: com.outfit7.talkingfriends.net.AddOnDownloader.2
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
            
                if (r7.this$0.notificationsEnabled == false) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
            
                r7.this$0.notificationBarSetup(100, r7.this$0.getting_addons);
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
            
                r1 = r7.this$0.download(r0, false);
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
            
                if (r1 != false) goto L30;
             */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
            
                if (r7.this$0.storeInventory.getHeight() != 1024) goto L31;
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
            
                r0 = r7.this$0.download(r0, true);
             */
            @Override // java.lang.Thread, java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    r7 = this;
                    r6 = 1
                    r5 = 0
                L2:
                    com.outfit7.talkingfriends.net.AddOnDownloader r2 = com.outfit7.talkingfriends.net.AddOnDownloader.this
                    java.util.LinkedList r3 = com.outfit7.talkingfriends.net.AddOnDownloader.access$000(r2)
                    monitor-enter(r3)
                    com.outfit7.talkingfriends.net.AddOnDownloader r2 = com.outfit7.talkingfriends.net.AddOnDownloader.this     // Catch: java.lang.Throwable -> L73
                    java.util.LinkedList r2 = com.outfit7.talkingfriends.net.AddOnDownloader.access$000(r2)     // Catch: java.lang.Throwable -> L73
                    boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L73
                    if (r2 == 0) goto L30
                    monitor-exit(r3)     // Catch: java.lang.Throwable -> L73
                    com.outfit7.talkingfriends.net.AddOnDownloader r2 = com.outfit7.talkingfriends.net.AddOnDownloader.this
                    boolean r2 = com.outfit7.talkingfriends.net.AddOnDownloader.access$100(r2)
                    if (r2 == 0) goto L2f
                    com.outfit7.talkingfriends.net.AddOnDownloader r2 = com.outfit7.talkingfriends.net.AddOnDownloader.this
                    com.outfit7.talkingfriends.net.AddOnDownloader r3 = com.outfit7.talkingfriends.net.AddOnDownloader.this
                    java.lang.String r3 = com.outfit7.talkingfriends.net.AddOnDownloader.access$600(r3)
                    com.outfit7.talkingfriends.net.AddOnDownloader r4 = com.outfit7.talkingfriends.net.AddOnDownloader.this
                    java.lang.String r4 = com.outfit7.talkingfriends.net.AddOnDownloader.access$700(r4)
                    r2.clickToRunNotificationBar(r6, r3, r4)
                L2f:
                    return
                L30:
                    com.outfit7.talkingfriends.net.AddOnDownloader r2 = com.outfit7.talkingfriends.net.AddOnDownloader.this     // Catch: java.lang.Throwable -> L73
                    java.util.LinkedList r2 = com.outfit7.talkingfriends.net.AddOnDownloader.access$000(r2)     // Catch: java.lang.Throwable -> L73
                    java.lang.Object r0 = r2.removeFirst()     // Catch: java.lang.Throwable -> L73
                    com.outfit7.talkingfriends.net.AddOnDownloaderQueueItem r0 = (com.outfit7.talkingfriends.net.AddOnDownloaderQueueItem) r0     // Catch: java.lang.Throwable -> L73
                    monitor-exit(r3)     // Catch: java.lang.Throwable -> L73
                    com.outfit7.talkingfriends.net.AddOnDownloader r2 = com.outfit7.talkingfriends.net.AddOnDownloader.this
                    boolean r2 = com.outfit7.talkingfriends.net.AddOnDownloader.access$100(r2)
                    if (r2 == 0) goto L52
                    com.outfit7.talkingfriends.net.AddOnDownloader r2 = com.outfit7.talkingfriends.net.AddOnDownloader.this
                    r3 = 100
                    com.outfit7.talkingfriends.net.AddOnDownloader r4 = com.outfit7.talkingfriends.net.AddOnDownloader.this
                    java.lang.String r4 = com.outfit7.talkingfriends.net.AddOnDownloader.access$200(r4)
                    r2.notificationBarSetup(r3, r4)
                L52:
                    com.outfit7.talkingfriends.net.AddOnDownloader r2 = com.outfit7.talkingfriends.net.AddOnDownloader.this
                    boolean r1 = com.outfit7.talkingfriends.net.AddOnDownloader.access$300(r2, r0, r5)
                    if (r1 != 0) goto L6d
                    com.outfit7.talkingfriends.net.AddOnDownloader r2 = com.outfit7.talkingfriends.net.AddOnDownloader.this
                    com.outfit7.talkingfriends.addon.StoreInventory r2 = com.outfit7.talkingfriends.net.AddOnDownloader.access$400(r2)
                    int r2 = r2.getHeight()
                    r3 = 1024(0x400, float:1.435E-42)
                    if (r2 != r3) goto L6d
                    com.outfit7.talkingfriends.net.AddOnDownloader r2 = com.outfit7.talkingfriends.net.AddOnDownloader.this
                    com.outfit7.talkingfriends.net.AddOnDownloader.access$300(r2, r0, r6)
                L6d:
                    com.outfit7.talkingfriends.net.AddOnDownloader r2 = com.outfit7.talkingfriends.net.AddOnDownloader.this
                    com.outfit7.talkingfriends.net.AddOnDownloader.access$502(r2, r5)
                    goto L2
                L73:
                    r2 = move-exception
                    monitor-exit(r3)     // Catch: java.lang.Throwable -> L73
                    throw r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.outfit7.talkingfriends.net.AddOnDownloader.AnonymousClass2.run():void");
            }
        };
        this.dispatcherThread.setPriority(1);
        this.dispatcherThread.start();
    }

    private void cancelAll(MyHttpResponse response) {
        synchronized (this.queue) {
            for (AddOnDownloaderQueueItem item : this.queue) {
                item.cancel();
            }
            this.alreadyDownloading = false;
            this.currentlyDownloadingID = null;
            this.queue.clear();
            if (response != null) {
                response.closeConnection();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean download(AddOnDownloaderQueueItem aodq, boolean retry) {
        Logger.verbose(getClass().getSimpleName() + ": downloading addon '" + aodq.getAddOn().getDescription() + "'...");
        this.currentlyDownloadingID = aodq.getAddOn().getId();
        String animURL = this.storeInventory.getAnimationUrl(aodq, (String) null);
        if (retry) {
            animURL = animURL.replace(".1024.a.", ".1023.a.");
        }
        String animFile = animURL.substring(animURL.lastIndexOf("/") + 1);
        File folder = getFolder(aodq.getAddOn().getVopt() == null);
        File marker = getMarker(aodq.getAddOn(), null);
        if (!retry) {
            aodq.onStarted();
        }
        File zip = new File(folder, animFile);
        folder.mkdirs();
        try {
            Map<String, String> headers = new TreeMap<>();
            if (zip.exists()) {
                headers.put("Range", "bytes=" + zip.length() + "-");
            }
            MyHttpResponse response = RESTClient.getResponse(animURL, null, RESTClient.RequestType.GET, FunNetworks.getUserAgent(), new StringBuilder(), null, headers);
            Logger.debug(TAG, "Got code " + response.getResponseCode() + " when getting " + animURL);
            if (response.getResponseCode() != 416) {
                if (response.getResponseCode() != 200 && response.getResponseCode() != 206) {
                    if (this.storeInventory.getHeight() != 1024 || retry) {
                        aodq.onError(new FileNotFoundException());
                        cancelAll(response);
                    }
                    return false;
                }
                double size = (zip.exists() ? zip.length() : 0L) + ((long) response.getContentLength());
                StatFs stat = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
                double sdAvailSize = ((double) stat.getAvailableBlocks()) * ((double) stat.getBlockSize());
                double requiredSpace = (size * ((double) this.sizeEstimateFactor)) - (zip.exists() ? zip.length() : 0L);
                if (sdAvailSize < requiredSpace) {
                    Logger.debug(TAG, "Not enough space for this add-on!");
                    aodq.onError(new AndroidException());
                    cancelAll(response);
                    return false;
                }
                InputStream is = response.getResponse();
                BufferedInputStream bis = new BufferedInputStream(is, 4096);
                FileOutputStream fos = new FileOutputStream(zip, true);
                BufferedOutputStream bos = new BufferedOutputStream(fos, 4096);
                byte[] buffer = new byte[4096];
                int percent = 0;
                long totalBytesRead = zip.exists() ? zip.length() : 0L;
                while (true) {
                    int bytesRead = bis.read(buffer);
                    if (bytesRead != -1) {
                        if (aodq.isFinished()) {
                            this.currentlyDownloadingID = null;
                            response.closeConnection();
                            return true;
                        }
                        bos.write(buffer, 0, bytesRead);
                        totalBytesRead += (long) bytesRead;
                        int currPercent = (int) Math.round((totalBytesRead / size) * 100.0d);
                        if (currPercent > percent) {
                            percent = currPercent;
                            aodq.onProgressChange(percent, false);
                        }
                    } else {
                        bos.close();
                        fos.close();
                        bis.close();
                        is.close();
                        Logger.debug(TAG, "Downloaded " + animFile);
                        break;
                    }
                }
            } else {
                Logger.debug(TAG, "Already downloaded " + animFile + "... extracting...");
            }
            Logger.debug(TAG, "Extracting " + animFile + "...");
            int i = 0;
            int percent2 = 0;
            try {
                ZipFile z = new ZipFile(zip);
                Enumeration<? extends ZipEntry> entries = z.entries();
                int size2 = z.size();
                aodq.onProgressChange(0, true);
                while (entries.hasMoreElements()) {
                    ZipEntry entry = entries.nextElement();
                    String fileName = Util.sanitizeZipEntryName(entry.getName());
                    if (entry.isDirectory() || !fileName.contains(".")) {
                        if (aodq.getAddOn().getVopt() == null) {
                            if (fileName.split("/").length == 2) {
                                File dir = new File(folder, fileName);
                                if (!dir.exists()) {
                                    dir.mkdir();
                                } else {
                                    Logger.debug(TAG, "Cleaning up old folder " + fileName);
                                    File[] files = dir.listFiles();
                                    for (File file : files) {
                                        file.delete();
                                    }
                                }
                            } else {
                                File dir2 = new File(folder, fileName);
                                if (!dir2.exists()) {
                                    dir2.mkdir();
                                }
                            }
                        } else {
                            new File(folder, fileName).mkdir();
                        }
                    } else {
                        InputStream is2 = z.getInputStream(entry);
                        FileOutputStream fos2 = new FileOutputStream(new File(folder, fileName + ((fileName.endsWith(DefaultSpeechAnimation.DOT_JPG) || fileName.endsWith(".png") || fileName.endsWith(".wav")) ? DOT_SD : "")));
                        BufferedOutputStream bos2 = new BufferedOutputStream(fos2, 4096);
                        byte[] buffer2 = new byte[4096];
                        while (true) {
                            int bytesRead2 = is2.read(buffer2);
                            if (bytesRead2 != -1) {
                                if (aodq.isFinished()) {
                                    this.currentlyDownloadingID = null;
                                    response.closeConnection();
                                    return true;
                                }
                                bos2.write(buffer2, 0, bytesRead2);
                            } else {
                                bos2.close();
                                fos2.close();
                                is2.close();
                                i++;
                                int currPercent2 = (int) Math.round((((double) i) / ((double) size2)) * 100.0d);
                                if (currPercent2 <= percent2) {
                                    break;
                                }
                                percent2 = currPercent2;
                                aodq.onProgressChange(percent2, true);
                                break;
                            }
                        }
                    }
                }
                z.close();
                zip.delete();
                marker.createNewFile();
                Logger.debug(TAG, "Extracted " + animFile);
                aodq.onFinished();
                this.currentlyDownloadingID = null;
                response.closeConnection();
                return true;
            } catch (Exception e) {
                Logger.debug(TAG, "Error while extracting " + animFile);
                zip.delete();
                aodq.onError(e);
                cancelAll(response);
                return false;
            }
        } catch (Exception e2) {
            aodq.onError(e2);
            cancelAll(null);
            return false;
        }
    }

    private Notification newNotification(String tickerText) {
        return newNotification(tickerText, false);
    }

    private Notification newNotification(String tickerText, boolean withProgressBar) {
        Notification notification;
        Intent notificationIntent = new Intent(this.main, this.main.getClass());
        PendingIntent contentIntent = PendingIntent.getActivity(this.main, 0, notificationIntent, 0);
        if (withProgressBar) {
            notification = new Notification(android.R.drawable.stat_sys_download, tickerText, System.currentTimeMillis());
        } else {
            notification = new Notification(Build.VERSION.SDK_INT < 21 ? this.iconRID : this.whiteIconRID, tickerText, System.currentTimeMillis());
        }
        notification.contentIntent = contentIntent;
        if (withProgressBar) {
            notification.contentView = new RemoteViews(this.main.getApplicationContext().getPackageName(), R.layout.download_progress);
            notification.contentView.setImageViewResource(R.id.status_icon, this.iconRID);
        }
        if (this.notificationManager == null) {
            this.notificationManager = (NotificationManager) this.main.getSystemService("notification");
        }
        return notification;
    }

    protected void notificationBarSetup(int max, String downloadingText) {
        this.notificationProgressBarMax = max;
        this.notification = newNotification(downloadingText, true);
        this.notification.flags |= 2;
        this.notification.contentView.setTextViewText(R.id.status_text, downloadingText);
        this.notification.contentView.setProgressBar(R.id.status_progress, this.notificationProgressBarMax, 0, false);
        this.notificationManager.notify(this.notificationID, this.notification);
    }

    protected void clickToRunNotificationBar(boolean showNotification, String title, String text) {
        if (!this.isPaused) {
            removeFromNotificationBar();
            return;
        }
        this.notification = newNotification(title);
        if (showNotification) {
            this.notification = new Notification.Builder(this.main).setContentIntent(this.notification.contentIntent).setContentTitle(title).setContentText(text).setSmallIcon(this.whiteIconRID).setAutoCancel(true).setLargeIcon(BitmapFactory.decodeResource(this.main.getResources(), this.iconRID)).build();
            this.notificationManager.notify(this.notificationID, this.notification);
        }
    }

    protected void updateNotificationBar(int currentProgress) {
        if (this.notification == null) {
            Logger.warning("updateNotificationBar(int currentProgress) -- notification==null");
            return;
        }
        this.notification.contentView.setProgressBar(R.id.status_progress, this.notificationProgressBarMax, currentProgress, false);
        this.notification.contentView.setTextViewText(R.id.progress_text, Math.round((100.0d * ((double) currentProgress)) / ((double) this.notificationProgressBarMax)) + "%");
        this.notificationManager.notify(this.notificationID, this.notification);
    }

    public void removeFromNotificationBar() {
        if (this.notificationManager == null) {
            this.notificationManager = (NotificationManager) this.main.getSystemService("notification");
        }
        this.notificationManager.cancel(this.notificationID);
    }

    public void removePersistentNotification() {
        removeFromNotificationBar();
    }

    protected void setNotificationProgressBarMax(int notificationProgressBarMax) {
        this.notificationProgressBarMax = notificationProgressBarMax;
    }

    public String getCurrentlyDownloadingID() {
        return this.currentlyDownloadingID;
    }
}
