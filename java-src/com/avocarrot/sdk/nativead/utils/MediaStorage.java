package com.avocarrot.sdk.nativead.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import com.avocarrot.sdk.utils.FileUtils;
import com.avocarrot.sdk.utils.HashUtils;
import com.avocarrot.sdk.utils.IOUtils;
import com.avocarrot.sdk.vast.util.VASTLog;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.internal.partials.AvocarrotFilesBridge;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class MediaStorage {

    @NonNull
    private static final String CACHE_SUB_DIR = "mediaCache";

    @NonNull
    private static final String LAST_MODIFIED_KEY_PREFIX = "avo_core_cache_last_modified_";

    @NonNull
    private final Context context;

    @NonNull
    private final SharedPreferences preferences;

    @NonNull
    private final File storage;
    private final long ttlMillis;

    public MediaStorage(@NonNull Context context, long ttlMillis) {
        this.context = context;
        this.storage = new File(this.context.getCacheDir(), CACHE_SUB_DIR);
        this.preferences = PreferenceManager.getDefaultSharedPreferences(context);
        this.ttlMillis = ttlMillis;
    }

    @VisibleForTesting
    static long getLastModified(@NonNull SharedPreferences preferences, @NonNull String fileName) {
        return preferences.getLong(LAST_MODIFIED_KEY_PREFIX + fileName, 0L);
    }

    @VisibleForTesting
    static void setLastModified(@NonNull SharedPreferences preferences, @NonNull String fileName) {
        SharedPreferences.Editor editor = preferences.edit();
        editor.putLong(LAST_MODIFIED_KEY_PREFIX + fileName, System.currentTimeMillis());
        editor.apply();
    }

    private void clean(@NonNull File parent) {
        File[] files;
        if (AvocarrotFilesBridge.fileExists(parent) && (files = AvocarrotFilesBridge.fileListFiles(parent)) != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    clean(file);
                } else {
                    long lastModified = getLastModified(this.preferences, file.getAbsolutePath());
                    if (System.currentTimeMillis() - lastModified > this.ttlMillis && !AvocarrotFilesBridge.fileDelete(file)) {
                        VASTLog.d("Failed to delete file: " + file.getAbsolutePath());
                    }
                }
            }
        }
    }

    @Nullable
    public String getCacheUrl(@NonNull String url) {
        File file = new File(this.storage, HashUtils.asMD5(url));
        if (!AvocarrotFilesBridge.fileExists(file)) {
            return null;
        }
        setLastModified(this.preferences, file.getAbsolutePath());
        clean(this.storage);
        return file.getAbsolutePath();
    }

    @Nullable
    public String save(@NonNull InputStream stream, @NonNull String url) throws IOException {
        if (AvocarrotFilesBridge.fileExists(this.storage)) {
            if (!this.storage.isDirectory()) {
                throw new IOException(Constants.RequestParameters.LEFT_BRACKETS + this.storage + "] is not a directory");
            }
        } else if (!AvocarrotFilesBridge.fileMkdirs(this.storage) && !this.storage.isDirectory()) {
            throw new IOException(Constants.RequestParameters.LEFT_BRACKETS + this.storage + "] is not a directory");
        }
        String hash = HashUtils.asMD5(url);
        File tempFile = FileUtils.createTempFile(this.storage, hash + ".temp");
        IOUtils.writeTo(tempFile, stream);
        File file = FileUtils.createFile(this.storage, hash);
        FileUtils.renameFile(file, tempFile);
        setLastModified(this.preferences, file.getAbsolutePath());
        clean(this.storage);
        return file.getAbsolutePath();
    }
}
