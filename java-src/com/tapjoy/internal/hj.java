package com.tapjoy.internal;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
final class hj implements he.a {
    hj() {
    }

    @Override // com.tapjoy.internal.he.a
    public final Bitmap a(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // com.tapjoy.internal.he.a
    public final byte[] a(int i) {
        return new byte[i];
    }

    @Override // com.tapjoy.internal.he.a
    public final int[] b(int i) {
        return new int[i];
    }
}
