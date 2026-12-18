package com.outfit7.misc;

/* JADX INFO: loaded from: classes2.dex */
public class MiscJNI {
    public static final native int getCPUFamily();

    public static final native int getCPUFeatures();

    static {
        try {
            System.loadLibrary("misc001");
        } catch (UnsatisfiedLinkError e) {
        }
    }
}
