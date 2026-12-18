package com.outfit7.funnetworks.grid;

import com.outfit7.funnetworks.util.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class GridChecker extends Thread {
    private boolean gotPushNotification;
    protected GridSetup gridSetup;
    private String pid;
    private boolean shouldDownload;

    public GridChecker(GridSetup gridSetup, boolean shouldDownload, boolean gotPushNotification, String pid) {
        super(GridChecker.class.getSimpleName());
        this.gridSetup = gridSetup;
        this.shouldDownload = shouldDownload;
        this.gotPushNotification = gotPushNotification;
        this.pid = pid;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            if (this.shouldDownload) {
                this.gridSetup.gridManager.setupGrid(this.gotPushNotification, this.pid);
            } else {
                if (this.pid != null) {
                    this.gridSetup.showGridButton();
                }
                Runnable r = new Runnable() { // from class: com.outfit7.funnetworks.grid.GridChecker.1
                    @Override // java.lang.Runnable
                    public void run() {
                        GridManager.setupAdProviders(GridChecker.this.gridSetup.gridManager.adProvidersCallback, GridChecker.this.gridSetup.gridManager.activity, false);
                        GridManager.setupVideoAdProviders(GridChecker.this.gridSetup.gridManager.videoAdProvidersCallback, GridChecker.this.gridSetup.gridManager.activity, false);
                    }
                };
                r.run();
                GridManager.periodicAdListDownloadMaybe(r, this.gridSetup.gridManager.activity, this.pid);
            }
            if (this.pid == null) {
                this.gridSetup.showGridButton();
            }
        } catch (Exception e) {
            Logger.warning(GridManager.TAG, e.getMessage(), (Throwable) e);
        } finally {
            this.gridSetup.checker = null;
        }
    }
}
