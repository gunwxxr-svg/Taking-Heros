package com.vungle.warren.persistence;

import android.support.annotation.NonNull;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.VungleFilesBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.vungle.warren.utility.FileUtility;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class GraphicDesigner implements Designer {
    private static final String FOLDER_NAME = "vungle";
    private static final String TAG = null;
    private File cacheDir;

    static {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/persistence/GraphicDesigner;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/persistence/GraphicDesigner;-><clinit>()V");
            safedk_GraphicDesigner_clinit_db99bec42a68f9d5efcd4b07bd1d5f04();
            startTimeStats.stopMeasure("Lcom/vungle/warren/persistence/GraphicDesigner;-><clinit>()V");
        }
    }

    static void safedk_GraphicDesigner_clinit_db99bec42a68f9d5efcd4b07bd1d5f04() {
        TAG = GraphicDesigner.class.getSimpleName();
    }

    public GraphicDesigner(@NonNull File cacheDir) {
        this.cacheDir = cacheDir;
        FileUtility.printDirectoryTree(getCacheDirectory());
    }

    @Override // com.vungle.warren.persistence.Designer
    public boolean hasAssetsFor(String identifier, int numOfAllDownloadedFiles) throws IllegalStateException {
        File[] files = VungleFilesBridge.fileListFiles(getCacheDirectory());
        if (files == null) {
            return false;
        }
        for (File f : files) {
            if (f.isDirectory() && VungleFilesBridge.fileGetName(f).equals(identifier)) {
                return VungleFilesBridge.fileList(f).length >= numOfAllDownloadedFiles;
            }
        }
        return false;
    }

    @Override // com.vungle.warren.persistence.Designer
    public File getAssetDirectory(String identifier) throws IllegalStateException {
        File assetDir = new File(VungleFilesBridge.fileGetPath(getCacheDirectory()) + File.separator + identifier);
        if (!VungleFilesBridge.fileExists(assetDir)) {
            VungleFilesBridge.fileMkdir(assetDir);
        }
        return assetDir;
    }

    @Override // com.vungle.warren.persistence.Designer
    public void deleteAssets(String identifier) throws IllegalStateException, IOException {
        File[] files = VungleFilesBridge.fileListFiles(getCacheDirectory());
        if (files != null) {
            for (File f : files) {
                if (f.isDirectory() && VungleFilesBridge.fileGetName(f).equals(identifier)) {
                    FileUtility.delete(f);
                }
            }
        }
    }

    @Override // com.vungle.warren.persistence.Designer
    public File getCacheDirectory() throws IllegalStateException {
        if (this.cacheDir == null) {
            throw new IllegalStateException("Context has expired, cannot continue.");
        }
        File dir = new File(VungleFilesBridge.fileGetPath(this.cacheDir) + File.separator + "vungle");
        if (!VungleFilesBridge.fileExists(dir)) {
            VungleFilesBridge.fileMkdir(dir);
        }
        return dir;
    }

    @Override // com.vungle.warren.persistence.Designer
    public void clearCache() {
        if (this.cacheDir != null) {
            File dir = new File(VungleFilesBridge.fileGetPath(this.cacheDir) + File.separator + "vungle");
            if (VungleFilesBridge.fileExists(dir)) {
                try {
                    FileUtility.delete(dir);
                } catch (IOException e) {
                    Log.e(TAG, "Failed to delete cached files. Reason: " + e.getLocalizedMessage());
                }
            }
            if (!VungleFilesBridge.fileExists(dir)) {
                VungleFilesBridge.fileMkdir(dir);
            }
        }
    }
}
