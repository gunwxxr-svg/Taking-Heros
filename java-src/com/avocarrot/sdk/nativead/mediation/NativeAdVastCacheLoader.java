package com.avocarrot.sdk.nativead.mediation;

import android.content.Context;
import android.support.annotation.Keep;
import android.support.annotation.NonNull;
import com.avocarrot.sdk.consts.AdType;
import com.avocarrot.sdk.nativead.network.MediaStorageLoadable;
import com.avocarrot.sdk.nativead.utils.MediaStorage;
import com.avocarrot.sdk.network.Loader;
import com.avocarrot.sdk.network.LoaderStaticThreadDispatcher;
import com.avocarrot.sdk.vast.VastMediaLoadingEventSubscriber;
import com.avocarrot.sdk.vast.domain.VastMediaModel;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class NativeAdVastCacheLoader {

    @NonNull
    private final Context context;

    @NonNull
    private final LoaderStaticThreadDispatcher mediaLoader = new LoaderStaticThreadDispatcher("Avocarrot_Loader_NativeAdMediaCache");

    @NonNull
    private final MediaStorage mediaStorage;

    public NativeAdVastCacheLoader(@NonNull Context context) {
        this.context = context;
        this.mediaStorage = new MediaStorage(context, AdType.NATIVE.ttlMillis());
    }

    public void load(@NonNull final VastMediaModel mediaModel) {
        MediaStorageLoadable loadable = new MediaStorageLoadable(this.mediaStorage, mediaModel.mediaUrl);
        this.mediaLoader.enqueue(mediaModel.mediaUrl, loadable, new MediaStorageCallback() { // from class: com.avocarrot.sdk.nativead.mediation.NativeAdVastCacheLoader.1
            @Override // com.avocarrot.sdk.nativead.mediation.NativeAdVastCacheLoader.MediaStorageCallback
            protected void onMediaLoaded(@NonNull String cacheUrl) {
                VastMediaLoadingEventSubscriber.sendLoaded(NativeAdVastCacheLoader.this.context, mediaModel.mediaUrl, cacheUrl);
            }

            @Override // com.avocarrot.sdk.nativead.mediation.NativeAdVastCacheLoader.MediaStorageCallback
            public void onFailed(@NonNull String message) {
                VastMediaLoadingEventSubscriber.sendError(NativeAdVastCacheLoader.this.context, mediaModel.mediaUrl, message);
            }
        });
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Keep
    static abstract class MediaStorageCallback implements Loader.Callback {
        protected abstract void onFailed(@NonNull String str);

        protected abstract void onMediaLoaded(@NonNull String str);

        MediaStorageCallback() {
        }

        public final void onLoadCompleted(@NonNull Loader.Loadable loadable) {
            String url = ((MediaStorageLoadable) loadable).getResult();
            if (url == null) {
                onFailed("Vast media url is null");
            } else {
                onMediaLoaded(url);
            }
        }

        public final void onLoadCanceled(@NonNull Loader.Loadable loadable) {
            onFailed("Load canceled");
        }

        public final void onLoadError(@NonNull Loader.Loadable loadable, @NonNull IOException exception) {
            onFailed(exception.getMessage());
        }
    }
}
