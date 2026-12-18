package com.outfit7.video.publish;

import android.app.Activity;
import android.content.ContentValues;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.Analytics;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.util.Util;
import java.io.File;
import java.io.IOException;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes5.dex */
public class PublishToRingtone {
    public static final String TAG = PublishToRingtone.class.getName();
    private static PublishToRingtone instance;

    public static PublishToRingtone getInstance() {
        if (instance == null) {
            instance = new PublishToRingtone();
        }
        return instance;
    }

    private PublishToRingtone() {
    }

    public void setAsRingtone(Activity activity) throws Exception {
        File source = TalkingFriendsApplication.getSdCardRingtoneFile();
        Logger.debug(TAG, "Converted ringtone file=" + source.getAbsolutePath());
        File dir = new File(Environment.getExternalStorageDirectory(), "TalkingFriends");
        File proposedfile = new File(dir, source.getName());
        int nextNum = Util.findNextNumberForFile(proposedfile);
        File file = Util.ensureFileWithNextNumber(proposedfile);
        Logger.debug(TAG, "New ringtone file=" + file.getAbsolutePath());
        try {
            Util.copyFile(source, file);
            Logger.debug(TAG, "Stored ringtone file=" + file.getAbsolutePath());
            String artist = TalkingFriendsApplication.getAppName();
            String title = TalkingFriendsApplication.appNameCompactShort;
            if (nextNum > 1) {
                title = title + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + nextNum;
            }
            ContentValues values = new ContentValues();
            values.put("_data", file.getAbsolutePath());
            values.put("title", title);
            values.put("_size", Long.valueOf(file.length()));
            values.put("mime_type", "audio/mp3");
            values.put("artist", artist);
            values.put("album", "Talking Friends");
            values.put("is_ringtone", (Boolean) true);
            values.put("is_notification", (Boolean) true);
            values.put("is_alarm", (Boolean) true);
            values.put("is_music", (Boolean) true);
            Uri uri = MediaStore.Audio.Media.getContentUriForPath(file.getAbsolutePath());
            Uri newUri = activity.getContentResolver().insert(uri, values);
            if (newUri == null) {
                String msg = "Cannot insert new audio to database with URI=" + uri;
                Logger.error(TAG, msg);
                throw new Exception(msg);
            }
            Logger.debug(TAG, "Ringtone database URI=" + newUri.toString());
            RingtoneManager.setActualDefaultRingtoneUri(activity, 1, newUri);
            Analytics.logEvent("ShareMenuCompleted", "video", "ringtone");
        } catch (IOException e) {
            Logger.error(TAG, "Cannot copy source=" + source.getAbsolutePath() + " to destination=" + file.getAbsolutePath(), (Throwable) e);
            throw e;
        }
    }
}
