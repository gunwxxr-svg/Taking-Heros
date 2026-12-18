package com.outfit7.engine.animation;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.outfit7.engine.Engine;
import com.outfit7.engine.JEngine;
import com.outfit7.funnetworks.util.UnscaledBitmapLoader;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.util.Util;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class BitmapProxy {
    public int actualHeight;
    public AnimatingThread animation;
    public Bitmap bm;
    public boolean canCache;
    public boolean canDisplayAuxAnims;
    public boolean canRecycle;
    public Matrix customMatrix;
    private String filename;
    public int h;
    private String imageDir;
    private int index;
    public boolean isRecordable;
    public float rPost;
    public float rPre;
    public boolean shouldSyncWithMain;
    public long timestamp;
    public int w;
    public int x;
    public int xPre;
    public int y;
    public int yPre;
    public int z;

    public BitmapProxy(String filename) {
        this.index = -1;
        this.canRecycle = true;
        this.isRecordable = true;
        this.rPre = 1.0f;
        this.rPost = 1.0f;
        this.canDisplayAuxAnims = true;
        this.filename = filename;
    }

    public BitmapProxy(String imageDir, int index) {
        this.index = -1;
        this.canRecycle = true;
        this.isRecordable = true;
        this.rPre = 1.0f;
        this.rPost = 1.0f;
        this.canDisplayAuxAnims = true;
        this.imageDir = imageDir;
        this.index = index;
    }

    public void setBitmap(Bitmap bm) {
        this.bm = bm;
    }

    public Bitmap getBitmap() {
        try {
            return loadBitmap(TalkingFriendsApplication.getMainActivity());
        } catch (IOException e) {
            return null;
        }
    }

    public Bitmap loadBitmap(Context context, Bitmap bmp) throws IOException {
        if (this.bm != null && !this.bm.isRecycled()) {
            return this.bm;
        }
        if (this.index < 0) {
            return loadBitmap(context);
        }
        TalkingFriendsApplication.getMainActivity();
        synchronized (BitmapProxy.class) {
            System.currentTimeMillis();
            int rc = JEngine.decodeFrame(this.imageDir, this.index);
            System.currentTimeMillis();
            if (rc != 0) {
                bmp = null;
            } else {
                Engine.pixelBuffer.rewind();
                bmp.copyPixelsFromBuffer(Engine.pixelBuffer);
            }
        }
        return bmp;
    }

    public Bitmap loadBitmap(Context context) throws IOException {
        return loadBitmap(context, false);
    }

    public Bitmap loadBitmap(Context context, boolean loadAlways) throws IOException {
        if (this.bm != null && !this.bm.isRecycled() && (!loadAlways || this.canCache)) {
            return this.bm;
        }
        if (this.index >= 0 && Engine.pixelBuffer != null) {
            TalkingFriendsApplication.getMainActivity();
            Bitmap bmp = Bitmap.createBitmap(Engine.imageWidth, Engine.imageHeight, Bitmap.Config.RGB_565);
            loadBitmap(context, bmp);
            return bmp;
        }
        byte[] bytes = readBitmap(context);
        Bitmap bitmap = UnscaledBitmapLoader.decodeByteArray(bytes);
        if (this.canCache && !loadAlways) {
            this.bm = bitmap;
        }
        return bitmap;
    }

    public byte[] readBitmap(Context context) throws IOException {
        File assetDir = TalkingFriendsApplication.getSdCardAssetsDir(context);
        InputStream is = null;
        try {
            is = Util.getAssetInputStream(assetDir, context.getAssets(), this.filename);
            byte[] img = new byte[is.available()];
            is.read(img);
            return img;
        } finally {
            if (is != null) {
                is.close();
            }
        }
    }

    public String getFilename() {
        return this.filename;
    }
}
