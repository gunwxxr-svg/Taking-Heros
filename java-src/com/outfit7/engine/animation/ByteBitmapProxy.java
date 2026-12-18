package com.outfit7.engine.animation;

import android.content.Context;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public class ByteBitmapProxy extends BitmapProxy {
    private final byte[] bytes;

    public ByteBitmapProxy(String name, byte[] bytes) {
        super(name);
        Preconditions.checkNotNull(bytes, "bytes must not be null");
        this.bytes = bytes;
    }

    @Override // com.outfit7.engine.animation.BitmapProxy
    public byte[] readBitmap(Context context) {
        return this.bytes;
    }
}
