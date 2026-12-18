package com.outfit7.engine;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class JEngine {
    public static int initDecoder() {
        return JEngineJNI.initDecoder();
    }

    public static int decodeFrame(String anim, int idx) {
        return JEngineJNI.decodeFrame(anim, idx);
    }

    public static void setPixelBuffer(ByteBuffer start) {
        JEngineJNI.setPixelBuffer(start);
    }

    public static void setPixelBufferSize(int size) {
        JEngineJNI.setPixelBufferSize(size);
    }

    public static int getImageWidth() {
        return JEngineJNI.getImageWidth();
    }

    public static int getImageHeight() {
        return JEngineJNI.getImageHeight();
    }

    public static void updateIndex(String anim, int nFrames) {
        JEngineJNI.updateIndex(anim, nFrames);
    }

    public static int getNumFrames(String anim) {
        return JEngineJNI.getNumFrames(anim);
    }

    public static void setVP8Data(byte[] byteArray) {
        JEngineJNI.setVP8Data(byteArray);
    }
}
