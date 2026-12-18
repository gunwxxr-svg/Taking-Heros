package com.squareup.picasso;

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

/* JADX INFO: loaded from: classes4.dex */
class MediaStoreRequestHandler extends ContentStreamRequestHandler {
    private static final String[] CONTENT_ORIENTATION = null;

    static {
        Logger.d("Picasso|SafeDK: Execution> Lcom/squareup/picasso/MediaStoreRequestHandler;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.squareup.picasso")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.squareup.picasso", "Lcom/squareup/picasso/MediaStoreRequestHandler;-><clinit>()V");
            safedk_MediaStoreRequestHandler_clinit_92c67be75753c27148149088b971a36d();
            startTimeStats.stopMeasure("Lcom/squareup/picasso/MediaStoreRequestHandler;-><clinit>()V");
        }
    }

    static void safedk_MediaStoreRequestHandler_clinit_92c67be75753c27148149088b971a36d() {
        CONTENT_ORIENTATION = new String[]{"orientation"};
    }

    MediaStoreRequestHandler(Context context) {
        super(context);
    }

    @Override // com.squareup.picasso.ContentStreamRequestHandler, com.squareup.picasso.RequestHandler
    public boolean canHandleRequest(Request data) {
        Uri uri = data.uri;
        return AppLovinEventTypes.USER_VIEWED_CONTENT.equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    @Override // com.squareup.picasso.ContentStreamRequestHandler, com.squareup.picasso.RequestHandler
    public RequestHandler.Result load(Request request, int networkPolicy) throws IOException {
        Bitmap bitmap;
        ContentResolver contentResolver = this.context.getContentResolver();
        int exifOrientation = getExifOrientation(contentResolver, request.uri);
        String mimeType = contentResolver.getType(request.uri);
        boolean isVideo = mimeType != null && mimeType.startsWith("video/");
        if (request.hasSize()) {
            PicassoKind picassoKind = getPicassoKind(request.targetWidth, request.targetHeight);
            if (!isVideo && picassoKind == PicassoKind.FULL) {
                return new RequestHandler.Result(null, getInputStream(request), Picasso.LoadedFrom.DISK, exifOrientation);
            }
            long id = ContentUris.parseId(request.uri);
            BitmapFactory.Options options = createBitmapOptions(request);
            options.inJustDecodeBounds = true;
            calculateInSampleSize(request.targetWidth, request.targetHeight, picassoKind.width, picassoKind.height, options, request);
            if (isVideo) {
                int kind = picassoKind == PicassoKind.FULL ? 1 : picassoKind.androidKind;
                bitmap = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, id, kind, options);
            } else {
                bitmap = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, id, picassoKind.androidKind, options);
            }
            if (bitmap != null) {
                return new RequestHandler.Result(bitmap, null, Picasso.LoadedFrom.DISK, exifOrientation);
            }
        }
        return new RequestHandler.Result(null, getInputStream(request), Picasso.LoadedFrom.DISK, exifOrientation);
    }

    static PicassoKind getPicassoKind(int targetWidth, int targetHeight) {
        if (targetWidth <= PicassoKind.MICRO.width && targetHeight <= PicassoKind.MICRO.height) {
            return PicassoKind.MICRO;
        }
        if (targetWidth <= PicassoKind.MINI.width && targetHeight <= PicassoKind.MINI.height) {
            return PicassoKind.MINI;
        }
        return PicassoKind.FULL;
    }

    static int getExifOrientation(ContentResolver contentResolver, Uri uri) {
        Cursor cursor = null;
        try {
            cursor = contentResolver.query(uri, CONTENT_ORIENTATION, null, null, null);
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
    /* JADX INFO: loaded from: classes3.dex */
    static final class PicassoKind {
        private static final /* synthetic */ PicassoKind[] $VALUES = null;
        public static final PicassoKind FULL = null;
        public static final PicassoKind MICRO = null;
        public static final PicassoKind MINI = null;
        final int androidKind;
        final int height;
        final int width;

        static {
            Logger.d("Picasso|SafeDK: Execution> Lcom/squareup/picasso/MediaStoreRequestHandler$PicassoKind;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.squareup.picasso", "Lcom/squareup/picasso/MediaStoreRequestHandler$PicassoKind;-><clinit>()V");
            safedk_MediaStoreRequestHandler$PicassoKind_clinit_46e97745f770b80f270c78eb46020f66();
            startTimeStats.stopMeasure("Lcom/squareup/picasso/MediaStoreRequestHandler$PicassoKind;-><clinit>()V");
        }

        public static PicassoKind valueOf(String name) {
            return (PicassoKind) Enum.valueOf(PicassoKind.class, name);
        }

        public static PicassoKind[] values() {
            return (PicassoKind[]) $VALUES.clone();
        }

        static void safedk_MediaStoreRequestHandler$PicassoKind_clinit_46e97745f770b80f270c78eb46020f66() {
            MICRO = new PicassoKind("MICRO", 0, 3, 96, 96);
            MINI = new PicassoKind("MINI", 1, 1, 512, 384);
            FULL = new PicassoKind("FULL", 2, 2, -1, -1);
            $VALUES = new PicassoKind[]{MICRO, MINI, FULL};
        }

        private PicassoKind(String str, int i, int androidKind, int width, int height) {
            super(str, i);
            this.androidKind = androidKind;
            this.width = width;
            this.height = height;
        }
    }
}
