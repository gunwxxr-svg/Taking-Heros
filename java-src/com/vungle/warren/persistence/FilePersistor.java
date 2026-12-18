package com.vungle.warren.persistence;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.VungleFilesBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.vungle.warren.utility.FileUtility;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes4.dex */
public class FilePersistor implements Persistor {
    private static final String TAG = null;
    static final String VUNGLE = "vungle";
    private static final String V_PREFIX = "V";
    private Integer currentVersion;
    private File filesDir;

    /* JADX INFO: loaded from: classes2.dex */
    private interface TransformationReader {
        @NonNull
        byte[] readBytes(@NonNull File file);
    }

    static {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/persistence/FilePersistor;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/persistence/FilePersistor;-><clinit>()V");
            safedk_FilePersistor_clinit_f3fbbed2c00d3a1f2ed9965302d0a1f3();
            startTimeStats.stopMeasure("Lcom/vungle/warren/persistence/FilePersistor;-><clinit>()V");
        }
    }

    static void safedk_FilePersistor_clinit_f3fbbed2c00d3a1f2ed9965302d0a1f3() {
        TAG = FilePersistor.class.getSimpleName();
    }

    public FilePersistor(File filesDir) {
        this.filesDir = new File(filesDir, "vungle");
    }

    @Override // com.vungle.warren.persistence.Persistor
    public File getStorageDirectory() throws IllegalStateException {
        File vungleDir = makeWorkingDir();
        return vungleDir;
    }

    @NonNull
    private File makeWorkingDir() {
        checkInitialized();
        File vungleDir = new File(this.filesDir, V_PREFIX + this.currentVersion);
        if (!VungleFilesBridge.fileExists(vungleDir)) {
            VungleFilesBridge.fileMkdirs(vungleDir);
        }
        return vungleDir;
    }

    private void checkInitialized() {
        if (this.filesDir == null || this.currentVersion == null) {
            throw new IllegalStateException("Working dir is null");
        }
    }

    @Override // com.vungle.warren.persistence.Persistor
    public void init(int currentVersion, Persistor.MigrationCallback migrationCallback) throws Throwable {
        this.currentVersion = Integer.valueOf(currentVersion);
        checkInitialized();
        Version version = (Version) find(Version.ID, Version.class);
        if (version != null && version.getVersion() == currentVersion) {
            scanAndDeleteNonRelevant();
            return;
        }
        int oldVersion = version == null ? 0 : version.getVersion();
        if (oldVersion > currentVersion) {
            Log.e(TAG, "downgrade is not supported performing destructive migration, old version = " + oldVersion + " current = " + currentVersion);
            migrationCallback.onDowngrade(oldVersion, currentVersion);
        } else {
            migrationCallback.onUpgrade(oldVersion, currentVersion);
        }
        save(new Version(currentVersion, "upgrade/new", System.currentTimeMillis()));
        scanAndDeleteNonRelevant();
    }

    private void scanAndDeleteNonRelevant() {
        final File dir = makeWorkingDir();
        File[] filesToDelete = VungleFilesBridge.fileListFiles(this.filesDir, new FileFilter() { // from class: com.vungle.warren.persistence.FilePersistor.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return !VungleFilesBridge.fileGetName(dir).equals(VungleFilesBridge.fileGetName(file));
            }
        });
        if (filesToDelete == null) {
            Log.d(TAG, "nothing was found for deletion during scanning");
            return;
        }
        for (File file : filesToDelete) {
            try {
                FileUtility.delete(file);
            } catch (IOException e) {
                Log.d(TAG, "error deletion during scanning " + e.getLocalizedMessage());
            }
        }
    }

    @Override // com.vungle.warren.persistence.Persistor
    public boolean save(Memorable m) throws Throwable {
        Log.d(TAG, " Saving " + m);
        File dir = getStorageDirectory();
        if (dir == null || !dir.isDirectory()) {
            return false;
        }
        FileOutputStream fos = null;
        try {
            try {
                File out = new File(getStorageDirectory(), m.getId() + "." + m.getClass().getSimpleName());
                if (VungleFilesBridge.fileExists(out) && !VungleFilesBridge.fileDelete(out)) {
                    throw new IOException("Failed to delete previous version of memorable file!");
                }
                if (!VungleFilesBridge.fileCreateNewFile(out)) {
                    throw new IOException("Failed to create file for memorable!");
                }
                FileOutputStream fos2 = VungleFilesBridge.fileOutputStreamCtor(out);
                try {
                    VungleFilesBridge.fileOutputStreamWrite(fos2, m.toByteArray());
                    FileUtility.closeQuietly(fos2);
                    return true;
                } catch (FileNotFoundException e) {
                    e = e;
                    fos = fos2;
                    e.printStackTrace();
                    FileUtility.closeQuietly(fos);
                    return false;
                } catch (IOException e2) {
                    e = e2;
                    fos = fos2;
                    e.printStackTrace();
                    FileUtility.closeQuietly(fos);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fos = fos2;
                    FileUtility.closeQuietly(fos);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e3) {
            e = e3;
        } catch (IOException e4) {
            e = e4;
        }
    }

    @Override // com.vungle.warren.persistence.Persistor
    public boolean save(@NonNull List<Memorable> memorables) {
        if (memorables == null) {
            return false;
        }
        boolean ret = true;
        for (Memorable memorable : memorables) {
            ret &= save(memorable);
        }
        return ret;
    }

    @Override // com.vungle.warren.persistence.Persistor
    @NonNull
    public <T extends Memorable> List<T> extractAll(@NonNull Class<T> clazz) {
        return extractAll(clazz, null);
    }

    @NonNull
    private <T extends Memorable> List<T> extractAll(@NonNull final Class<T> clazz, @Nullable final FilenameFilter fileFilter) {
        File dir = getStorageDirectory();
        if (dir == null || !dir.isDirectory() || !VungleFilesBridge.fileExists(dir)) {
            return Collections.emptyList();
        }
        FilenameFilter placementFiles = new FilenameFilter() { // from class: com.vungle.warren.persistence.FilePersistor.2
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String s) {
                boolean accept = fileFilter == null ? true : fileFilter.accept(file, s);
                return accept && s.endsWith(clazz.getSimpleName());
            }
        };
        File[] data = VungleFilesBridge.fileListFiles(dir, placementFiles);
        if (data == null || data.length == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (File file : data) {
            if (file != null && VungleFilesBridge.fileExists(file)) {
                try {
                    Memorable memorableExtractFrom = extractFrom(file, clazz);
                    if (memorableExtractFrom != null) {
                        arrayList.add(memorableExtractFrom);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    @Override // com.vungle.warren.persistence.Persistor
    @Nullable
    public <T extends Memorable> T extractFrom(@NonNull File file, @NonNull Class<T> clazz) throws IOException {
        try {
            byte[] bytes = FileUtility.extractBytes(file);
            if (bytes.length == 0) {
                return null;
            }
            return clazz.getDeclaredConstructor(byte[].class).newInstance(bytes);
        } catch (FileNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.vungle.warren.persistence.Persistor
    public <T extends Memorable> T find(@NonNull String str, @NonNull Class<T> cls) {
        if (!str.contains(".")) {
            str = str + "." + cls.getSimpleName();
        }
        File file = new File(getStorageDirectory() + "/" + str);
        if (!VungleFilesBridge.fileExists(file)) {
            return null;
        }
        try {
            return (T) extractFrom(file, cls);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.vungle.warren.persistence.Persistor
    @NonNull
    public <T extends Memorable> List<T> findAll(@NonNull Set<String> keys, Class<T> clazz) {
        if (keys == null || keys.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (String key : keys) {
            Memorable memorableFind = find(key, clazz);
            if (memorableFind != null) {
                arrayList.add(memorableFind);
            }
        }
        return arrayList;
    }

    @Override // com.vungle.warren.persistence.Persistor
    public boolean delete(Memorable m) {
        Log.d(TAG, " Delete " + m);
        File f = new File(getStorageDirectory() + File.separator + m.getId() + "." + m.getClass().getSimpleName());
        return VungleFilesBridge.fileExists(f) && VungleFilesBridge.fileDelete(f);
    }

    @Override // com.vungle.warren.persistence.Persistor
    public void clearCache() {
        File dir = this.filesDir;
        if (VungleFilesBridge.fileExists(dir)) {
            try {
                FileUtility.delete(dir);
            } catch (IOException e) {
                Log.e(TAG, "Failed to delete cached files. Reason: " + e.getLocalizedMessage());
            }
        }
        makeWorkingDir();
    }

    @Override // com.vungle.warren.persistence.Persistor
    public <T extends Memorable> void migrateData(int oldVersion, int newVersion, @NonNull final Class<T> clazz, @NonNull Persistor.Transformation<T> transformation) {
        if (oldVersion < 1) {
            TransformationReader reader = new TransformationReader() { // from class: com.vungle.warren.persistence.FilePersistor.3
                @Override // com.vungle.warren.persistence.FilePersistor.TransformationReader
                public byte[] readBytes(@NonNull File file) {
                    byte[] bytes = null;
                    try {
                        bytes = FileUtility.extractBytes(file);
                    } catch (IOException e) {
                        Log.e(FilePersistor.TAG, "Failed restore " + VungleFilesBridge.fileGetName(file) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e.getLocalizedMessage());
                    }
                    return (bytes == null || bytes.length <= 1) ? new byte[0] : Arrays.copyOfRange(bytes, 1, bytes.length);
                }
            };
            File dir = this.filesDir;
            FilenameFilter filenameFilter = new FilenameFilter() { // from class: com.vungle.warren.persistence.FilePersistor.4
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String s) {
                    return s.endsWith(clazz.getSimpleName());
                }
            };
            File[] files = VungleFilesBridge.fileListFiles(dir, filenameFilter);
            if (files == null) {
                Log.e(TAG, "Cannot read files during migration for " + clazz.getSimpleName());
                return;
            }
            for (File modelFile : files) {
                try {
                    byte[] data = reader.readBytes(modelFile);
                    FileUtility.delete(modelFile);
                    if (data.length != 0) {
                        try {
                            T obj = transformation.transform(oldVersion, newVersion, data);
                            if (obj != null) {
                                save(obj);
                            }
                        } catch (Throwable th) {
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static class Version implements Memorable {
        public static final String ID = "Data";
        private final String reason;
        private final long timestamp;
        private final int versionInt;

        public Version(int versionInt, @NonNull String reason, long timestamp) {
            this.versionInt = versionInt;
            this.reason = reason;
            this.timestamp = timestamp;
        }

        public Version(byte[] bytes) {
            ByteBuffer buffy = ByteBuffer.wrap(bytes);
            this.versionInt = buffy.getInt();
            this.reason = MemoryUtils.extractString(buffy);
            this.timestamp = buffy.getLong();
        }

        @Override // com.vungle.warren.persistence.Memorable
        public byte[] toByteArray() {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            try {
                out.write(MemoryUtils.toBytes(this.versionInt));
                MemoryUtils.write(this.reason, out);
                MemoryUtils.write(Long.valueOf(this.timestamp), out);
                return out.toByteArray();
            } catch (IOException e) {
                Log.e("Version#toByteArray()", "Failed to write " + this + " to a byte array");
                return new byte[0];
            }
        }

        @Override // com.vungle.warren.persistence.Memorable
        @NonNull
        public String getId() {
            return ID;
        }

        public int getVersion() {
            return this.versionInt;
        }
    }
}
