package com.outfit7.ffmpeg;

/* JADX INFO: loaded from: classes4.dex */
public class JFFMPEG {
    public static int main_ffmpeg(int argc, String[] argv) {
        return JFFMPEGJNI.main_ffmpeg(argc, argv);
    }

    public static void test_ffmpeg(String animFilesPath, String destFile) {
        JFFMPEGJNI.test_ffmpeg(animFilesPath, destFile);
    }

    public static int getFrameNumber() {
        return JFFMPEGJNI.getFrameNumber();
    }

    public static int createSymbolicLink(String srcFile, String dstFile) {
        return JFFMPEGJNI.createSymbolicLink(srcFile, dstFile);
    }

    public static int createLink(String srcFile, String dstFile) {
        return JFFMPEGJNI.createLink(srcFile, dstFile);
    }

    public static void quit() {
        JFFMPEGJNI.quit();
    }

    public static void addImage(int idx, byte[] img) {
        JFFMPEGJNI.addImage(idx, img);
    }

    public static void setIsRunning(int _isRunning) {
        JFFMPEGJNI.setIsRunning(_isRunning);
    }

    public static int getIsRunning() {
        return JFFMPEGJNI.getIsRunning();
    }

    public static int getCPUFamily() {
        return JFFMPEGJNI.getCPUFamily();
    }

    public static int getCPUFeatures() {
        return JFFMPEGJNI.getCPUFeatures();
    }
}
