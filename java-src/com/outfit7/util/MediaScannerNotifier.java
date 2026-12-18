package com.outfit7.util;

import android.app.Activity;
import android.media.MediaScannerConnection;
import android.net.Uri;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class MediaScannerNotifier implements MediaScannerConnection.MediaScannerConnectionClient {
    protected MediaScannerConnection connection;
    protected File path;
    protected Uri uri;

    public MediaScannerNotifier(Activity activity, File path) {
        this.path = path;
        this.connection = new MediaScannerConnection(activity, this);
    }

    @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
    public void onMediaScannerConnected() {
        this.connection.scanFile(this.path.getAbsolutePath(), null);
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public void onScanCompleted(String path, Uri uri) {
        this.uri = uri;
        this.connection.disconnect();
    }

    public void startMediaScan() {
        this.connection.connect();
    }

    public MediaScannerConnection getConnection() {
        return this.connection;
    }

    public File getPath() {
        return this.path;
    }

    public Uri getUri() {
        return this.uri;
    }

    public void setPath(File path) {
        this.path = path;
    }
}
