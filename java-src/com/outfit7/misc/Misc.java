package com.outfit7.misc;

/* JADX INFO: loaded from: classes3.dex */
public class Misc {
    public static int getCPUFamily() {
        return MiscJNI.getCPUFamily();
    }

    public static int getCPUFeatures() {
        return MiscJNI.getCPUFeatures();
    }
}
