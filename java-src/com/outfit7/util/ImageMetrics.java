package com.outfit7.util;

import android.app.Activity;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.util.DisplayMetrics;
import com.outfit7.engine.animation.AnimatingThread;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.net.AddOnDownloader;
import com.tonyodev.fetch.FetchService;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class ImageMetrics {
    private static final String TAG = ImageMetrics.class.getName();
    private final Activity activity;
    public float centredScaledRatio;
    public float fixedRatio;
    public Matrix fixedScalingMatrix;
    public int imgHeight;
    public float imgRatio;
    public int imgWidth;
    public int leftMarginDelta;
    public DisplayMetrics metrics;
    public int origHeight;
    public Matrix origScalingMatrix;
    public float origVsFixedRatio;
    public int origWidth;
    private final String sampleImage;
    public final float scaleFactor;
    public float scaledRatio;
    public Matrix scalingMatrix;
    public Matrix standardScalingMatrix;
    public float staticRatio;
    public Matrix staticScalingMatrix;
    public int topMarginDelta;
    public final int fixedWidth = FetchService.ACTION_LOGGING;
    public final int fixedHeight = 480;

    public ImageMetrics(Activity activity, String sampleImage, float scaleFactor) {
        this.activity = activity;
        this.sampleImage = sampleImage;
        this.scaleFactor = scaleFactor;
    }

    public void calcImage() {
        File folder = TalkingFriendsApplication.getSdCardAssetsDir(this.activity);
        File marker = new File(folder, AddOnDownloader.DOT_SD);
        if (marker.exists() || TalkingFriendsApplication.internalAssets) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                InputStream bitmapInputStream = Util.getAssetInputStream(TalkingFriendsApplication.getSdCardAssetsDir(this.activity), this.activity.getAssets(), AnimatingThread.PATH_TO_ANIMATIONS + this.sampleImage);
                try {
                    BitmapFactory.decodeStream(bitmapInputStream, null, options);
                    bitmapInputStream.close();
                    int i = options.outWidth;
                    this.origWidth = i;
                    this.imgWidth = i;
                    int i2 = options.outHeight;
                    this.origHeight = i2;
                    this.imgHeight = i2;
                } catch (Throwable th) {
                    bitmapInputStream.close();
                    throw th;
                }
            } catch (Exception e) {
                Logger.warning(TAG, "Assets not found! (not yet downloaded?)");
            }
        }
    }

    public void calcRatio(int imgWidth, int imgHeight) {
        this.origWidth = imgWidth;
        this.imgWidth = imgWidth;
        this.origHeight = imgHeight;
        this.imgHeight = imgHeight;
        this.metrics = new DisplayMetrics();
        this.activity.getWindowManager().getDefaultDisplay().getMetrics(this.metrics);
        this.scaledRatio = this.metrics.density * this.scaleFactor;
        this.staticRatio = this.origWidth / 320.0f;
        this.staticScalingMatrix = new Matrix();
        this.staticScalingMatrix.preScale(this.staticRatio, this.staticRatio);
        float origRatio = this.origWidth / this.origHeight;
        float devRatio = this.metrics.widthPixels / this.metrics.heightPixels;
        if (devRatio < origRatio) {
            this.centredScaledRatio = this.metrics.heightPixels / this.origHeight;
            this.imgRatio = this.centredScaledRatio;
            this.fixedRatio = this.metrics.heightPixels / 480.0f;
            this.origVsFixedRatio = this.origHeight / 480.0f;
            this.leftMarginDelta = Math.round((this.metrics.widthPixels - (this.centredScaledRatio * this.origWidth)) / 2.0f);
        } else {
            this.centredScaledRatio = this.metrics.widthPixels / this.origWidth;
            this.imgRatio = this.centredScaledRatio;
            this.fixedRatio = this.metrics.widthPixels / 320.0f;
            this.origVsFixedRatio = this.origWidth / 320.0f;
            this.topMarginDelta = Math.round((this.metrics.heightPixels - (this.centredScaledRatio * this.origHeight)) / 2.0f);
        }
        this.scalingMatrix = new Matrix();
        this.scalingMatrix.preScale(this.centredScaledRatio, this.centredScaledRatio);
        this.origScalingMatrix = new Matrix(this.scalingMatrix);
        this.scalingMatrix.postTranslate(this.leftMarginDelta, this.topMarginDelta);
        this.origWidth = FetchService.ACTION_LOGGING;
        this.origHeight = 480;
        if (devRatio < origRatio) {
            this.centredScaledRatio = this.metrics.heightPixels / this.origHeight;
            this.leftMarginDelta = Math.round((this.metrics.widthPixels - (this.centredScaledRatio * this.origWidth)) / 2.0f);
        } else {
            this.centredScaledRatio = this.metrics.widthPixels / this.origWidth;
            this.topMarginDelta = Math.round((this.metrics.heightPixels - (this.centredScaledRatio * this.origHeight)) / 2.0f);
        }
        this.fixedScalingMatrix = new Matrix();
        this.fixedScalingMatrix.preScale(this.centredScaledRatio, this.centredScaledRatio);
        this.fixedScalingMatrix.postTranslate(this.leftMarginDelta, this.topMarginDelta);
        float yScale = imgHeight / this.origHeight;
        float xScale = imgWidth / this.origWidth;
        this.standardScalingMatrix = new Matrix();
        this.standardScalingMatrix.preScale(xScale, yScale);
    }
}
