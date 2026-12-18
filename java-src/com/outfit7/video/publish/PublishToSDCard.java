package com.outfit7.video.publish;

import android.app.Activity;
import android.os.Environment;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.util.MediaScannerNotifier;
import com.outfit7.util.Util;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class PublishToSDCard {
    public static final String TAG = PublishToSDCard.class.getName();
    private static PublishToSDCard instance;

    private PublishToSDCard() {
    }

    public static PublishToSDCard getInstance() {
        if (instance == null) {
            instance = new PublishToSDCard();
        }
        return instance;
    }

    public boolean saveFileToSDCard(Activity activity, File file) {
        return saveFileToSDCard(activity, file, null);
    }

    public boolean saveFileToSDCard(Activity activity, File file, MediaScannerNotifier mediaScannerNotifier) {
        File folder = new File(Environment.getExternalStorageDirectory(), "TalkingFriends");
        File proposedfile = new File(folder, file.getName());
        File target = Util.ensureFileWithNextNumber(proposedfile);
        try {
            Util.copyFile(file, target);
            if (mediaScannerNotifier == null) {
                new MediaScannerNotifier(activity, target).startMediaScan();
            } else {
                mediaScannerNotifier.setPath(target);
                mediaScannerNotifier.startMediaScan();
            }
            return true;
        } catch (IOException e) {
            Logger.warning(e.getMessage() + ", path: " + target);
            e.printStackTrace();
            return false;
        }
    }

    public boolean saveVideoToSDCard(Activity activity) {
        File file = TalkingFriendsApplication.getSdCardVideoFile(false);
        return saveFileToSDCard(activity, file);
    }

    public boolean saveImageToSDCard(Activity activity, File file, MediaScannerNotifier mediaScannerNotifier) {
        return saveFileToSDCard(activity, file, mediaScannerNotifier);
    }
}
