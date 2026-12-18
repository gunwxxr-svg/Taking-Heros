package com.outfit7.funnetworks.util;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.tonyodev.fetch.FetchService;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class UnscaledBitmapLoader {

    /* JADX INFO: loaded from: classes4.dex */
    public enum ScreenDPI {
        DENSITY_LDPI(120),
        DENSITY_MDPI(GridNativeAdView.MIN_CELL_SIZE_IN_DP),
        DENSITY_TVDPI(213),
        DENSITY_HDPI(PsExtractor.VIDEO_STREAM_MASK),
        DENSITY_XHDPI(FetchService.ACTION_LOGGING),
        DENSITY_XXHDPI(480),
        DENSITY_XXXHDPI(640);

        private int density;

        ScreenDPI(int density) {
            this.density = density;
        }

        public int getDensity() {
            return this.density;
        }

        public static ScreenDPI parseDensity(String density) {
            if (density.equalsIgnoreCase("ldpi")) {
                return DENSITY_LDPI;
            }
            if (density.equalsIgnoreCase("mdpi")) {
                return DENSITY_MDPI;
            }
            if (density.equalsIgnoreCase("hdpi")) {
                return DENSITY_HDPI;
            }
            if (density.equalsIgnoreCase("xhdpi")) {
                return DENSITY_XHDPI;
            }
            if (density.equalsIgnoreCase("xxhdpi")) {
                return DENSITY_XXHDPI;
            }
            if (density.equalsIgnoreCase("xxxhdpi")) {
                return DENSITY_XXXHDPI;
            }
            throw new RuntimeException("Unable to parse density: " + density);
        }
    }

    public static Bitmap decodeFile(String pathToBitmap) {
        return decodeFile(pathToBitmap, null);
    }

    public static Bitmap decodeFile(String pathToBitmap, int width, int height) {
        return decodeFile(pathToBitmap, null, width, height);
    }

    public static Bitmap decodeFile(String pathToBitmap, BitmapFactory.Options options) {
        return decodeFile(pathToBitmap, options, 0, 0);
    }

    public static Bitmap decodeFile(String pathToBitmap, BitmapFactory.Options options, int width, int height) {
        if (options == null) {
            options = getStandardOptions();
        }
        if (width > 0 && height > 0) {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(pathToBitmap, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = getScale(width, height, options.outWidth, options.outHeight);
        }
        options.inScaled = false;
        return BitmapFactory.decodeFile(pathToBitmap, options);
    }

    public static Bitmap decodeStream(InputStream inputStream, BitmapFactory.Options options) {
        return decodeStream(inputStream, options, 0, 0);
    }

    public static Bitmap decodeStream(InputStream inputStream, BitmapFactory.Options options, int width, int height) {
        InputStream bitmapInputStream;
        if (options == null) {
            try {
                options = getStandardOptions();
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
        if (width > 0 && height > 0) {
            byte[] buffer = new byte[4096];
            ByteArrayOutputStream baos = new ByteArrayOutputStream(4096);
            ByteArrayOutputStream baos2 = new ByteArrayOutputStream(4096);
            options.inJustDecodeBounds = true;
            int bytesRead = inputStream.read(buffer);
            while (bytesRead > 0) {
                baos.write(buffer, 0, bytesRead);
                baos2.write(buffer, 0, bytesRead);
                bytesRead = inputStream.read(buffer);
            }
            baos.flush();
            baos.close();
            baos2.flush();
            baos2.close();
            inputStream.close();
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(baos.toByteArray());
            BitmapFactory.decodeStream(byteArrayInputStream, null, options);
            bitmapInputStream = new ByteArrayInputStream(baos2.toByteArray());
            options.inJustDecodeBounds = false;
            options.inSampleSize = getScale(options.outWidth, options.outHeight, width, height);
        } else {
            bitmapInputStream = inputStream;
        }
        options.inScaled = false;
        Bitmap bitmap = BitmapFactory.decodeStream(bitmapInputStream, null, options);
        return bitmap;
    }

    public static Bitmap decodeResource(Context context, int resId) {
        return decodeResource(context.getResources(), resId);
    }

    public static Bitmap decodeResource(Resources resources, int resId) {
        return decodeResource(resources, resId, null);
    }

    public static Bitmap decodeResource(Resources resources, int resId, BitmapFactory.Options options) {
        return decodeResource(resources, resId, options, 0, 0);
    }

    public static Bitmap decodeResource(Resources resources, int resId, BitmapFactory.Options options, int width, int height) {
        if (options == null) {
            options = getStandardOptions();
        }
        if (width > 0 && height > 0) {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeResource(resources, resId, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = getScale(options.outWidth, options.outHeight, width, height);
        }
        options.inScaled = false;
        return BitmapFactory.decodeResource(resources, resId, options);
    }

    public static Bitmap decodeByteArray(byte[] bytes) {
        return decodeByteArray(bytes, null);
    }

    public static Bitmap decodeByteArray(byte[] bytes, BitmapFactory.Options options) {
        return decodeByteArray(bytes, options, 0, 0);
    }

    public static Bitmap decodeByteArray(byte[] bytes, BitmapFactory.Options options, int width, int height) {
        if (options == null) {
            options = getStandardOptions();
        }
        if (width > 0 && height > 0) {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = getScale(options.outWidth, options.outHeight, width, height);
        }
        options.inScaled = false;
        return BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
    }

    private static int getScalePowerOfTwo(int sourceWidth, int sourceHeight, int targetWidth, int targetHeight) {
        int scale = 1;
        while (targetWidth > 1 && targetHeight > 1 && targetWidth / 2 >= sourceWidth && targetHeight / 2 >= sourceHeight) {
            targetWidth /= 2;
            targetHeight /= 2;
            scale *= 2;
        }
        return scale;
    }

    private static int getScale(int sourceWidth, int sourceHeight, int targetWidth, int targetHeight) {
        return Math.min(sourceWidth / targetWidth, sourceHeight / targetHeight);
    }

    public static BitmapFactory.Options getStandardOptions() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inDither = true;
        return options;
    }

    public static BitmapFactory.Options getStandardOptionsScaledForDPI(ScreenDPI sourceDensity, Resources resources) {
        return getStandardOptionsScaledForDPI(sourceDensity, resources.getDisplayMetrics().densityDpi);
    }

    public static BitmapFactory.Options getStandardOptionsScaledForDPI(ScreenDPI sourceDensity, ScreenDPI targetDensity) {
        return getStandardOptionsScaledForDPI(sourceDensity, targetDensity.getDensity());
    }

    public static BitmapFactory.Options getStandardOptionsScaledForDPI(ScreenDPI sourceDensity, int targetDensity) {
        return getStandardOptionsScaledForDPI(sourceDensity.getDensity(), targetDensity);
    }

    public static BitmapFactory.Options getStandardOptionsScaledForDPI(int sourceDensity, int targetDensity) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = sourceDensity;
        options.inTargetDensity = targetDensity;
        options.inScaled = true;
        options.inInputShareable = true;
        options.inPurgeable = true;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inDither = true;
        return options;
    }

    public static BitmapFactory.Options getUnscaledBitmapSize(Resources resources, int resId) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(resources, resId, options);
        return options;
    }

    public static BitmapFactory.Options getBitmapSize(Resources resources, int resId) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(resources, resId, options);
        options.outWidth = (int) ((((double) options.outWidth) * ((double) options.inTargetDensity)) / ((double) options.inDensity));
        options.outHeight = (int) ((((double) options.outHeight) * ((double) options.inTargetDensity)) / ((double) options.inDensity));
        return options;
    }

    public static BitmapFactory.Options getBitmapSize(String pathToBitmap) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(pathToBitmap, options);
        return options;
    }

    public static BitmapFactory.Options getBitmapSize(InputStream inputStream) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(inputStream, null, options);
        return options;
    }

    public static BitmapFactory.Options getBitmapAssetSize(AssetManager assetManager, String pathToBitmapAsset) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeStream(assetManager.open(pathToBitmapAsset), null, options);
            return options;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
