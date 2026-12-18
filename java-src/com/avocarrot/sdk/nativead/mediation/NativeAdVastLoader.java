package com.avocarrot.sdk.nativead.mediation;

import android.content.Context;
import android.support.annotation.Keep;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.avocarrot.sdk.consts.AdType;
import com.avocarrot.sdk.nativead.model.AdData;
import com.avocarrot.sdk.nativead.utils.MediaStorage;
import com.avocarrot.sdk.nativeassets.model.NativeAdData;
import com.avocarrot.sdk.network.Loader;
import com.avocarrot.sdk.network.LoaderSingleThreadDispatcher;
import com.avocarrot.sdk.vast.domain.VastModel;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class NativeAdVastLoader {

    @NonNull
    private final Context context;

    @NonNull
    private final LoaderSingleThreadDispatcher loader = new LoaderSingleThreadDispatcher("Avocarrot_Loader_NativeAdMedia");

    @NonNull
    private final MediaStorage mediaStorage;

    public interface Listener {
        void onVastFailedToLoad(@NonNull IOException iOException);

        void onVastLoaded(@NonNull AdData adData);
    }

    public NativeAdVastLoader(@NonNull Context context) {
        this.context = context;
        this.mediaStorage = new MediaStorage(context, AdType.NATIVE.ttlMillis());
    }

    public void load(@NonNull final AdData adData, @NonNull final Listener listener) {
        if (adData.vastTag != null && !TextUtils.isEmpty(adData.vastTag.xml)) {
            this.loader.enqueue(new VastLoadable(this.context, this.mediaStorage, adData.vastTag.xml), new VastCallback() { // from class: com.avocarrot.sdk.nativead.mediation.NativeAdVastLoader.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                }

                @Override // com.avocarrot.sdk.nativead.mediation.NativeAdVastLoader.VastCallback
                void onVastLoaded(@NonNull final VastModel vast) {
                    AdData newAdData = adData.newBuilder().setVastTag(new NativeAdData.Setter<AdData.VastTag.Builder>() { // from class: com.avocarrot.sdk.nativead.mediation.NativeAdVastLoader.1.1
                        public AdData.VastTag.Builder set(@NonNull AdData.VastTag.Builder builder) {
                            return builder.setVast(vast);
                        }
                    }).build();
                    listener.onVastLoaded(newAdData);
                }

                @Override // com.avocarrot.sdk.nativead.mediation.NativeAdVastLoader.VastCallback
                void onFailed(@NonNull IOException e) {
                    listener.onVastFailedToLoad(e);
                }
            });
        } else {
            listener.onVastFailedToLoad(new IOException("coreAdData doesn't contains VAST xml"));
        }
    }

    public void cancel() {
        this.loader.cancel();
    }

    @Keep
    private static abstract class VastCallback implements Loader.Callback {
        abstract void onFailed(@NonNull IOException iOException);

        abstract void onVastLoaded(@NonNull VastModel vastModel);

        private VastCallback() {
        }

        public final void onLoadCompleted(@NonNull Loader.Loadable loadable) {
            VastModel vast = ((VastLoadable) loadable).getResult();
            if (vast == null) {
                onFailed(new IOException("Vast is null"));
            } else {
                onVastLoaded(vast);
            }
        }

        public final void onLoadCanceled(@NonNull Loader.Loadable loadable) {
            onFailed(new IOException("Load canceled"));
        }

        public final void onLoadError(@NonNull Loader.Loadable loadable, @NonNull IOException exception) {
            onFailed(exception);
        }
    }
}
