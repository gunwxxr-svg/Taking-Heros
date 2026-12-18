package iqzone;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import com.applovin.sdk.AppLovinEventTypes;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: compiled from: MediaStoreRequestHandler.java */
/* JADX INFO: loaded from: classes3.dex */
class kd extends ju {
    private static final String[] b = null;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/kd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/kd;-><clinit>()V");
            safedk_kd_clinit_a7333e72dfe49a3c07dbdb9813b2a88f();
            startTimeStats.stopMeasure("Liqzone/kd;-><clinit>()V");
        }
    }

    static void safedk_kd_clinit_a7333e72dfe49a3c07dbdb9813b2a88f() {
        b = new String[]{"orientation"};
    }

    kd(Context context) {
        super(context);
    }

    @Override // iqzone.ju, iqzone.kn
    public boolean a(kl data) {
        Uri uri = data.d;
        return AppLovinEventTypes.USER_VIEWED_CONTENT.equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    @Override // iqzone.ju, iqzone.kn
    public kn.a a(kl request, int networkPolicy) throws IOException {
        Bitmap bitmap;
        ContentResolver contentResolver = this.a.getContentResolver();
        int exifOrientation = a(contentResolver, request.d);
        String mimeType = contentResolver.getType(request.d);
        boolean isVideo = mimeType != null && mimeType.startsWith("video/");
        if (request.d()) {
            a picassoKind = a(request.h, request.i);
            if (!isVideo && picassoKind == a.c) {
                return new kn.a(null, b(request), ki.d.b, exifOrientation);
            }
            long id = ContentUris.parseId(request.d);
            BitmapFactory.Options options = c(request);
            options.inJustDecodeBounds = true;
            a(request.h, request.i, picassoKind.e, picassoKind.f, options, request);
            if (isVideo) {
                int kind = picassoKind == a.c ? 1 : picassoKind.d;
                bitmap = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, id, kind, options);
            } else {
                bitmap = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, id, picassoKind.d, options);
            }
            if (bitmap != null) {
                return new kn.a(bitmap, null, ki.d.b, exifOrientation);
            }
        }
        return new kn.a(null, b(request), ki.d.b, exifOrientation);
    }

    static a a(int targetWidth, int targetHeight) {
        if (targetWidth <= a.a.e && targetHeight <= a.a.f) {
            return a.a;
        }
        if (targetWidth <= a.b.e && targetHeight <= a.b.f) {
            return a.b;
        }
        return a.c;
    }

    static int a(ContentResolver contentResolver, Uri uri) {
        Cursor cursor = null;
        try {
            cursor = contentResolver.query(uri, b, null, null, null);
            if (cursor == null || !cursor.moveToFirst()) {
                return 0;
            }
            int i = cursor.getInt(0);
        } catch (RuntimeException e) {
            return 0;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: MediaStoreRequestHandler.java */
    static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] g = null;
        final int d;
        final int e;
        final int f;

        static {
            Logger.d("IQzone|SafeDK: Execution> Liqzone/kd$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/kd$a;-><clinit>()V");
            safedk_kd$a_clinit_4ed0d9f0fb5fefb0e416a10b5eba604f();
            startTimeStats.stopMeasure("Liqzone/kd$a;-><clinit>()V");
        }

        public static a valueOf(String name) {
            return (a) Enum.valueOf(a.class, name);
        }

        public static a[] values() {
            return (a[]) g.clone();
        }

        static void safedk_kd$a_clinit_4ed0d9f0fb5fefb0e416a10b5eba604f() {
            a = new a("MICRO", 0, 3, 96, 96);
            b = new a("MINI", 1, 1, 512, 384);
            c = new a("FULL", 2, 2, -1, -1);
            g = new a[]{a, b, c};
        }

        private a(String str, int i, int androidKind, int width, int height) {
            super(str, i);
            this.d = androidKind;
            this.e = width;
            this.f = height;
        }
    }
}
