package com.outfit7.funnetworks.grid;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.push.PushNotifications;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import com.tapjoy.TJAdUnitConstants;
import java.io.File;
import java.io.FilenameFilter;
import java.net.URL;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class GridSetup {
    private static GridSetup instance;
    private boolean canShowGridButton = false;
    protected GridChecker checker;
    private Drawable gridButton;
    private String gridButtonPath;
    protected GridManager gridManager;
    private int nDownloads;
    protected SharedPreferences settings;

    public GridSetup(GridManager gridManager) throws Throwable {
        instance = this;
        this.gridManager = gridManager;
        this.settings = this.gridManager.activity.getSharedPreferences("prefs", 0);
        int gridDataVersion = this.settings.getInt("gridDataVersion", 1);
        if (this.settings.getLong("lastGridDownload", 0L) != 0 && gridDataVersion != Util.getVersionCode(this.gridManager.activity)) {
            Logger.debug(GridManager.TAG_GRID, "Old Grid data version %s detected. Clearing...", (Object) Integer.valueOf(gridDataVersion));
            SharedPreferences settings = gridManager.activity.getSharedPreferences("prefs", 0);
            if (!settings.contains("bsb_pid")) {
                PushNotifications.reRegister(gridManager.activity, true);
            }
            clearGrid();
        }
    }

    public void clearGrid() throws Throwable {
        SharedPreferences.Editor editor = this.settings.edit();
        if (this.settings.contains("updateUrl")) {
            editor.remove("updateUrl");
        }
        editor.putBoolean("shown", true);
        editor.putLong("lastGridDownload", 0L);
        editor.putLong("videoGalleryTs", 0L);
        editor.remove(GridManager.PREFS_JSON_GTS);
        editor.apply();
        Util.removeData(this.gridManager.activity, "gridData");
        Util.removeData(this.gridManager.activity, GridManager.FILE_JSON_RESPONSE_UNITY);
    }

    public String getShowGridBtnName() {
        if (this.settings.getLong("lastGridDownload", 0L) == 0) {
            return null;
        }
        String showGridBtnName = null;
        if (this.settings.contains(TJAdUnitConstants.String.BUTTONS)) {
            try {
                JSONArray buttons = new JSONArray(this.settings.getString(TJAdUnitConstants.String.BUTTONS, null));
                int gridPage = this.settings.getInt("gridPage", 0) + 1;
                if (gridPage > buttons.length()) {
                    gridPage = ((gridPage - 1) % buttons.length()) + 1;
                }
                showGridBtnName = buttons.getString(gridPage - 1);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (showGridBtnName != null) {
            return showGridBtnName.replace("60.png", this.gridManager.activity.getString(R.string.grid_button_size) + ".png");
        }
        return showGridBtnName;
    }

    public void showGridButton() {
        try {
            String showGridBtnName = getShowGridBtnName();
            URL aURL = showGridBtnName != null ? new URL(showGridBtnName) : null;
            if (showGridBtnName != null) {
                this.gridButton = Util.loadImage(this.gridManager.activity, aURL);
                if (this.gridButton == null) {
                    if (Util.downloadToFile(this.gridManager.activity, aURL) != null) {
                        this.gridButton = Util.loadImage(this.gridManager.activity, aURL);
                    } else {
                        File[] list = this.gridManager.activity.getFilesDir().listFiles(new FilenameFilter() { // from class: com.outfit7.funnetworks.grid.GridSetup.1
                            @Override // java.io.FilenameFilter
                            public boolean accept(File dir, String filename) {
                                return filename.startsWith("F_button");
                            }
                        });
                        if (list != null && list.length > 0) {
                            aURL = Util.createURL(list[0].getName());
                            this.gridButton = Util.loadImage(this.gridManager.activity, aURL);
                        }
                    }
                }
            }
            final ImageView extrabtn = (ImageView) this.gridManager.activity.findViewById(this.gridManager.gridButtonId);
            final URL aURL2 = aURL;
            this.gridManager.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.funnetworks.grid.GridSetup.2
                @Override // java.lang.Runnable
                public void run() {
                    if (extrabtn != null) {
                        extrabtn.setImageDrawable(GridSetup.this.gridButton);
                    }
                    GridSetup.this.canShowGridButton = GridSetup.this.gridButton != null;
                    GridSetup.this.gridButtonPath = (!GridSetup.this.canShowGridButton || aURL2 == null) ? null : GridSetup.this.gridManager.activity.getFileStreamPath(Util.createFileName(aURL2)).getAbsolutePath();
                    GridManager.OnGridReadyCallback onGridReadyCallback = GridSetup.this.gridManager.getOnGridReadyCallback();
                    if (onGridReadyCallback != null) {
                        onGridReadyCallback.onGridReady();
                    }
                }
            });
        } catch (Exception e) {
            Logger.warning(GridManager.TAG, e.getMessage(), (Throwable) e);
        }
    }

    public synchronized void checkGrid(boolean gotPushNotification, String pid, boolean force) {
        if (!downloadRunning() && this.checker == null) {
            long lastGridDownload = this.settings.getLong("lastGridDownload", 0L);
            boolean forceCheckBecauseOfBetterConnectivity = false;
            boolean lastConnectivityWasWifi = this.settings.getBoolean("lastConnectivityWasWifi", true);
            if (this.settings.getBoolean("shown", true) && !lastConnectivityWasWifi && Util.isWifi(this.gridManager.activity)) {
                forceCheckBecauseOfBetterConnectivity = true;
            }
            long nextGridTsDefault = lastGridDownload + GridManager.GRID_CHECK_INTERVAL_MILLIS;
            String nextGridTs = this.settings.getString("nextGridTs", nextGridTsDefault + "");
            Logger.debug(GridManager.TAG_GRID, "nextGridTs = %s", (Object) nextGridTs);
            long nextGridTsLong = nextGridTsDefault;
            try {
                nextGridTsLong = Long.parseLong(nextGridTs);
            } catch (Exception e) {
                e.printStackTrace();
            }
            long now = System.currentTimeMillis();
            if (now < Math.min(nextGridTsLong, nextGridTsDefault) && !gotPushNotification && !force && !forceCheckBecauseOfBetterConnectivity && lastGridDownload != 0) {
                this.checker = new GridChecker(this, false, gotPushNotification, pid);
            } else {
                this.checker = new GridChecker(this, true, gotPushNotification, pid);
                downloadStarted();
            }
            this.checker.start();
        }
    }

    public synchronized void downloadStarted() {
        Logger.debug("==1050==", "downloadStarted");
        this.nDownloads++;
    }

    public synchronized void downloadFinished() {
        Logger.debug("==1050==", "downloadFinished");
        this.nDownloads--;
    }

    public synchronized boolean downloadRunning() {
        boolean downloadRunning;
        downloadRunning = this.nDownloads > 0;
        Logger.debug("==1050==", "downloadRunning = %s", (Object) Boolean.valueOf(downloadRunning));
        return downloadRunning;
    }

    public static boolean gridDownloadRunning() {
        return instance != null && instance.downloadRunning();
    }

    public boolean isCanShowGridButton() {
        return this.canShowGridButton && GridManager.getGridHtmlUrl(this.gridManager.activity) != null;
    }

    public Drawable getGridButtonDrawable() {
        return this.gridButton;
    }

    public String getGridButtonPath() {
        return this.gridButtonPath;
    }
}
