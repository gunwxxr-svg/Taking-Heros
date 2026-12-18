package com.outfit7.promo.news.creative.image;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.IOException;
import org.springframework.util.Assert;
import org.springframework.util.FileCopyUtils;

/* JADX INFO: loaded from: classes3.dex */
public class PromoCreativeImageCache {
    protected String TAG = getClass().getSimpleName();
    private final String filePath;

    public static void safedk_Assert_hasText_e42be4b4dbee5cec1dc9f077abc3d2be(String p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
            Assert.hasText(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public static byte[] safedk_FileCopyUtils_copyToByteArray_1f63d51aee2c768fe5f946d0c41d39b3(File p0) throws IOException {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/FileCopyUtils;->copyToByteArray(Ljava/io/File;)[B");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (byte[]) DexBridge.generateEmptyObject("[B");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/FileCopyUtils;->copyToByteArray(Ljava/io/File;)[B");
        byte[] bArrCopyToByteArray = FileCopyUtils.copyToByteArray(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/FileCopyUtils;->copyToByteArray(Ljava/io/File;)[B");
        return bArrCopyToByteArray;
    }

    public static void safedk_FileCopyUtils_copy_031fc0da17ccd83dc8bcd9900c20d228(byte[] p0, File p1) throws IOException {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/FileCopyUtils;->copy([BLjava/io/File;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/FileCopyUtils;->copy([BLjava/io/File;)V");
            FileCopyUtils.copy(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/FileCopyUtils;->copy([BLjava/io/File;)V");
        }
    }

    public PromoCreativeImageCache(String filePath) {
        safedk_Assert_hasText_e42be4b4dbee5cec1dc9f077abc3d2be(filePath, "filePath must not be empty");
        this.filePath = filePath;
    }

    public byte[] readData() throws IOException {
        byte[] file;
        synchronized (this) {
            file = readFile(this.filePath);
        }
        return file;
    }

    private byte[] readFile(String filePath) throws IOException {
        if (!new File(filePath).exists()) {
            com.outfit7.funnetworks.util.Logger.verbose(this.TAG, "No file: " + filePath);
            return null;
        }
        com.outfit7.funnetworks.util.Logger.verbose(this.TAG, "Reading data from file: " + filePath);
        return safedk_FileCopyUtils_copyToByteArray_1f63d51aee2c768fe5f946d0c41d39b3(new File(filePath));
    }

    public void writeData(byte[] content) throws IOException {
        synchronized (this) {
            String directory = new File(this.filePath).getParent();
            new File(directory).mkdirs();
            writeFile(this.filePath, content);
        }
    }

    private void writeFile(String filePath, byte[] data) throws IOException {
        com.outfit7.funnetworks.util.Logger.verbose(this.TAG, String.format("Writing data (%d B) to file %s", Integer.valueOf(data.length), filePath));
        safedk_FileCopyUtils_copy_031fc0da17ccd83dc8bcd9900c20d228(data, new File(filePath));
    }

    public String getFilePath() {
        return this.filePath;
    }
}
