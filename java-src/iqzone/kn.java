package iqzone;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: RequestHandler.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class kn {
    public abstract a a(kl klVar, int i) throws IOException;

    public abstract boolean a(kl klVar);

    /* JADX INFO: compiled from: RequestHandler.java */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a {
        private final ki.d a;
        private final Bitmap b;
        private final InputStream c;
        private final int d;

        public a(Bitmap bitmap, ki.d loadedFrom) {
            this((Bitmap) kt.a(bitmap, "bitmap == null"), null, loadedFrom, 0);
        }

        public a(InputStream stream, ki.d loadedFrom) {
            this(null, (InputStream) kt.a(stream, "stream == null"), loadedFrom, 0);
        }

        a(Bitmap bitmap, InputStream stream, ki.d loadedFrom, int exifOrientation) {
            if (!((stream != null) ^ (bitmap != null))) {
                throw new AssertionError();
            }
            this.b = bitmap;
            this.c = stream;
            this.a = (ki.d) kt.a(loadedFrom, "loadedFrom == null");
            this.d = exifOrientation;
        }

        public Bitmap a() {
            return this.b;
        }

        public InputStream b() {
            return this.c;
        }

        public ki.d c() {
            return this.a;
        }

        int d() {
            return this.d;
        }
    }

    int a() {
        return 0;
    }

    boolean a(boolean airplaneMode, NetworkInfo info) {
        return false;
    }

    boolean b() {
        return false;
    }

    static BitmapFactory.Options c(kl data) {
        boolean justBounds = data.d();
        boolean hasConfig = data.q != null;
        BitmapFactory.Options options = null;
        if (justBounds || hasConfig) {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = justBounds;
            if (hasConfig) {
                options.inPreferredConfig = data.q;
            }
        }
        return options;
    }

    static boolean a(BitmapFactory.Options options) {
        return options != null && options.inJustDecodeBounds;
    }

    static void a(int reqWidth, int reqHeight, BitmapFactory.Options options, kl request) {
        a(reqWidth, reqHeight, options.outWidth, options.outHeight, options, request);
    }

    static void a(int reqWidth, int reqHeight, int width, int height, BitmapFactory.Options options, kl request) {
        int sampleSize = 1;
        if (height > reqHeight || width > reqWidth) {
            if (reqHeight == 0) {
                sampleSize = (int) Math.floor(width / reqWidth);
            } else if (reqWidth == 0) {
                sampleSize = (int) Math.floor(height / reqHeight);
            } else {
                int heightRatio = (int) Math.floor(height / reqHeight);
                int widthRatio = (int) Math.floor(width / reqWidth);
                sampleSize = request.k ? Math.max(heightRatio, widthRatio) : Math.min(heightRatio, widthRatio);
            }
        }
        options.inSampleSize = sampleSize;
        options.inJustDecodeBounds = false;
    }
}
