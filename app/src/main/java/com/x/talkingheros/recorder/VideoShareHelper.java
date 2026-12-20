package com.x.talkingheros.recorder;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.media.MediaMetadataRetriever;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;

import com.x.talkingheros.R;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

/**
 * Shared utility for sharing recorded MP4 clips, saving to system Movies/Talking Heros,
 * and reading accurate video duration without duplicating logic across Recorder & Gallery UIs.
 */
public final class VideoShareHelper {

    private VideoShareHelper() {}

    public static void shareVideo(@NonNull Context context, @NonNull File videoFile) {
        if (!videoFile.exists()) return;
        Uri uri = FileProvider.getUriForFile(
                context,
                context.getPackageName() + ".fileprovider",
                videoFile
        );
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("video/mp4");
        intent.putExtra(Intent.EXTRA_STREAM, uri);
        intent.putExtra(Intent.EXTRA_TEXT, context.getString(R.string.share_video_text));
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        context.startActivity(Intent.createChooser(intent, context.getString(R.string.share_video_title)));
    }

    public static boolean saveToDeviceGallery(@NonNull Context context, @NonNull File srcFile) {
        if (!srcFile.exists()) return false;
        ContentResolver resolver = context.getContentResolver();
        ContentValues values = new ContentValues();
        values.put(MediaStore.Video.Media.DISPLAY_NAME, srcFile.getName());
        values.put(MediaStore.Video.Media.MIME_TYPE, "video/mp4");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            values.put(MediaStore.Video.Media.RELATIVE_PATH, Environment.DIRECTORY_MOVIES + "/Talking Heros");
            values.put(MediaStore.Video.Media.IS_PENDING, 1);
        }

        Uri itemUri = resolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, values);
        if (itemUri == null) {
            Toast.makeText(context, R.string.recording_failed, Toast.LENGTH_SHORT).show();
            return false;
        }

        try (FileInputStream in = new FileInputStream(srcFile);
             OutputStream out = resolver.openOutputStream(itemUri)) {
            if (out == null) return false;
            byte[] buf = new byte[16384];
            int r;
            while ((r = in.read(buf)) != -1) {
                out.write(buf, 0, r);
            }
            out.flush();
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                values.clear();
                values.put(MediaStore.Video.Media.IS_PENDING, 0);
                resolver.update(itemUri, values, null, null);
            } else {
                MediaScannerConnection.scanFile(context, new String[]{srcFile.getAbsolutePath()}, new String[]{"video/mp4"}, null);
            }
            Toast.makeText(context, R.string.saved_to_device_movies, Toast.LENGTH_SHORT).show();
            return true;
        } catch (IOException e) {
            resolver.delete(itemUri, null, null);
            Toast.makeText(context, R.string.recording_failed, Toast.LENGTH_SHORT).show();
            return false;
        }
    }

    public static long readDurationMs(@NonNull File videoFile) {
        MediaMetadataRetriever mmr = new MediaMetadataRetriever();
        try {
            mmr.setDataSource(videoFile.getAbsolutePath());
            String durStr = mmr.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION);
            return durStr != null ? Math.max(0L, Long.parseLong(durStr)) : 0L;
        } catch (Throwable ignored) {
            return 0L;
        } finally {
            try {
                mmr.release();
            } catch (Throwable ignored) {
            }
        }
    }
}
