package com.my.target.nativeads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import com.my.target.b;
import com.my.target.c;
import com.my.target.co;
import com.my.target.common.BaseAd;
import com.my.target.core.models.banners.a;
import com.my.target.cs;
import com.my.target.g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class NativeAdLoader extends BaseAd {

    @Nullable
    private c<cs> adFactory;

    @NonNull
    private final Context appContext;

    @Nullable
    private OnLoad onLoad;

    /* JADX INFO: loaded from: classes3.dex */
    public interface OnLoad {
        void onLoad(@NonNull List<NativeAd> list);
    }

    @NonNull
    public static NativeAdLoader newLoader(int slotId, int bannersCount, @NonNull Context context) {
        return new NativeAdLoader(slotId, bannersCount, context);
    }

    private NativeAdLoader(int slotId, int bannersCount, @NonNull Context context) {
        super(slotId, b.a.k);
        if (bannersCount <= 0) {
            bannersCount = 1;
            g.a("NativeAdLoader: invalid bannersCount < 1, bannersCount set to 1");
        }
        this.adConfig.setBannersCount(bannersCount);
        this.appContext = context.getApplicationContext();
        g.c("NativeAdLoader created. Version: 5.1.0");
    }

    @UiThread
    @NonNull
    public final NativeAdLoader setOnLoad(@Nullable OnLoad onLoad) {
        this.onLoad = onLoad;
        return this;
    }

    public final void setAutoLoadVideo(boolean autoLoadVideo) {
        this.adConfig.setAutoLoadVideo(autoLoadVideo);
    }

    public final void setAutoLoadImages(boolean autoLoadImages) {
        this.adConfig.setAutoLoadImages(autoLoadImages);
    }

    public final boolean isAutoLoadImages() {
        return this.adConfig.isAutoLoadImages();
    }

    public final boolean isAutoLoadVideo() {
        return this.adConfig.isAutoLoadVideo();
    }

    @UiThread
    @NonNull
    public final NativeAdLoader load() {
        final c<cs> cVarNewFactory = co.newFactory(this.adConfig);
        this.adFactory = cVarNewFactory;
        cVarNewFactory.a(new co.b() { // from class: com.my.target.nativeads.NativeAdLoader.1
            @Override // com.my.target.c.b
            /* JADX INFO: renamed from: onResult, reason: merged with bridge method [inline-methods] */
            public void b(@Nullable cs result, @Nullable String error) {
                if (cVarNewFactory == NativeAdLoader.this.adFactory) {
                    NativeAdLoader.this.adFactory = null;
                    NativeAdLoader.this.handleResult(result, error);
                }
            }
        }).a(this.appContext);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(@Nullable cs result, @Nullable String str) {
        if (this.onLoad != null) {
            List<a> listR = result == null ? null : result.R();
            if (listR == null || listR.size() <= 0) {
                this.onLoad.onLoad(new ArrayList());
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (a aVar : listR) {
                NativeAd nativeAd = new NativeAd(this.adConfig.getSlotId(), this.appContext);
                nativeAd.setAutoLoadImages(this.adConfig.isAutoLoadImages());
                nativeAd.setAutoLoadVideo(this.adConfig.isAutoLoadVideo());
                nativeAd.setTrackingLocationEnabled(this.adConfig.isTrackingLocationEnabled());
                nativeAd.setTrackingEnvironmentEnabled(this.adConfig.isTrackingEnvironmentEnabled());
                nativeAd.setBanner(aVar);
                arrayList.add(nativeAd);
            }
            this.onLoad.onLoad(arrayList);
        }
    }
}
