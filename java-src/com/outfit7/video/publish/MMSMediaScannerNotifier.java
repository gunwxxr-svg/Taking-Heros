package com.outfit7.video.publish;

import android.app.Activity;
import android.media.MediaScannerConnection;
import android.net.Uri;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.ActionUtils;
import com.outfit7.talkingfriends.Analytics;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.gui.view.sharinglist.SharingListObject;
import com.outfit7.util.MediaScannerNotifier;
import java.io.File;

/* JADX INFO: compiled from: PublishViaMMS.java */
/* JADX INFO: loaded from: classes4.dex */
final class MMSMediaScannerNotifier extends MediaScannerNotifier {
    private Activity activity;
    private MediaScannerConnection mConnection;
    private File mPath;

    public MMSMediaScannerNotifier(File path, Activity activity) {
        super(activity, path);
        this.activity = activity;
        this.mPath = path;
        this.mConnection = new MediaScannerConnection(activity, this);
        this.mConnection.connect();
    }

    @Override // com.outfit7.util.MediaScannerNotifier, android.media.MediaScannerConnection.MediaScannerConnectionClient
    public void onMediaScannerConnected() {
        this.mConnection.scanFile(this.mPath.getAbsolutePath(), null);
    }

    @Override // com.outfit7.util.MediaScannerNotifier, android.media.MediaScannerConnection.OnScanCompletedListener
    public void onScanCompleted(String path, Uri uri) {
        this.mConnection.disconnect();
        String subject = GridManager.getPromoSharingText(this.activity, "video", SharingListObject.HARDCODED_MMS, new Object[0]);
        Analytics.logEvent("ShareMenuCompleted", PublishViaMMS.flurrySharedParameter, "mms");
        String chooserTitle = this.activity.getResources().getString(R.string.publish_menu_mms_intent);
        ActionUtils.sendViaVideoMessage(this.activity, subject, uri, PublishViaMMS.mimeType, chooserTitle, 7);
    }
}
