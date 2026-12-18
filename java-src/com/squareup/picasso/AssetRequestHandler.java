package com.squareup.picasso;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
class AssetRequestHandler extends RequestHandler {
    protected static final String ANDROID_ASSET = "android_asset";
    private static final int ASSET_PREFIX_LENGTH = 0;
    private final AssetManager assetManager;

    static {
        Logger.d("Picasso|SafeDK: Execution> Lcom/squareup/picasso/AssetRequestHandler;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.squareup.picasso")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.squareup.picasso", "Lcom/squareup/picasso/AssetRequestHandler;-><clinit>()V");
            safedk_AssetRequestHandler_clinit_2e8610130af87dbcf9e8b999357cd356();
            startTimeStats.stopMeasure("Lcom/squareup/picasso/AssetRequestHandler;-><clinit>()V");
        }
    }

    static void safedk_AssetRequestHandler_clinit_2e8610130af87dbcf9e8b999357cd356() {
        ASSET_PREFIX_LENGTH = "file:///android_asset/".length();
    }

    public AssetRequestHandler(Context context) {
        this.assetManager = context.getAssets();
    }

    @Override // com.squareup.picasso.RequestHandler
    public boolean canHandleRequest(Request data) {
        Uri uri = data.uri;
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && ANDROID_ASSET.equals(uri.getPathSegments().get(0));
    }

    @Override // com.squareup.picasso.RequestHandler
    public RequestHandler.Result load(Request request, int networkPolicy) throws IOException {
        InputStream is = this.assetManager.open(getFilePath(request));
        return new RequestHandler.Result(is, Picasso.LoadedFrom.DISK);
    }

    static String getFilePath(Request request) {
        return request.uri.toString().substring(ASSET_PREFIX_LENGTH);
    }
}
