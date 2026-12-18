package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: NativeAdResultProcessor.java */
/* JADX INFO: loaded from: classes4.dex */
public final class cq extends e<cs> {
    @Override // com.my.target.e
    @Nullable
    public final /* synthetic */ ak a(@NonNull ak akVar, @NonNull b bVar, @NonNull Context context) {
        VideoData videoData;
        cs csVar = (cs) akVar;
        List<com.my.target.core.models.banners.a> listR = csVar.R();
        ArrayList arrayList = new ArrayList();
        for (com.my.target.core.models.banners.a aVar : listR) {
            aj<VideoData> videoBanner = aVar.getVideoBanner();
            if (videoBanner != null && (videoData = (VideoData) videoBanner.getMediaData()) != null && bVar.isAutoLoadVideo() && videoData.isCacheable()) {
                videoData.setData(ay.an().f(videoData.getUrl(), context));
            }
            ImageData image = aVar.getImage();
            if (image != null) {
                image.useCache(true);
                arrayList.add(image);
            }
            ImageData icon = aVar.getIcon();
            if (icon != null) {
                icon.useCache(true);
                arrayList.add(icon);
            }
            Iterator<com.my.target.core.models.banners.b> it = aVar.getNativeAdCards().iterator();
            while (it.hasNext()) {
                ImageData image2 = it.next().getImage();
                if (image2 != null) {
                    image2.useCache(true);
                    arrayList.add(image2);
                }
            }
        }
        if (bVar.isAutoLoadImages() && arrayList.size() > 0) {
            ch.a(arrayList).v(context);
        }
        return csVar;
    }

    @NonNull
    public static cq e() {
        return new cq();
    }

    private cq() {
    }
}
