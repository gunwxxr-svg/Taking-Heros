package com.hyprmx.android.sdk.utility;

/* JADX INFO: loaded from: classes3.dex */
public class SizeConstraint {
    public final int height = Integer.MAX_VALUE;
    public final int width;

    public static SizeConstraint forWidth(int width) {
        Utils.assertRunningOnMainThread();
        return new SizeConstraint(width);
    }

    private SizeConstraint(int width) {
        this.width = width;
    }
}
