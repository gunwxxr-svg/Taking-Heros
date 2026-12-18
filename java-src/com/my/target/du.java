package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.common.models.ImageData;
import java.util.ArrayList;

/* JADX INFO: compiled from: InterstitialSliderAdResultProcessor.java */
/* JADX INFO: loaded from: classes4.dex */
public final class du extends e<dw> {
    @Override // com.my.target.e
    @Nullable
    public final /* synthetic */ ak a(@NonNull ak akVar, @NonNull b bVar, @NonNull Context context) {
        dw dwVar = (dw) akVar;
        ArrayList arrayList = new ArrayList();
        for (com.my.target.core.models.banners.g gVar : dwVar.R()) {
            if (gVar.getPortraitImages().size() > 0) {
                ImageData imageData = gVar.getPortraitImages().get(0);
                arrayList.add(imageData);
                gVar.setOptimalPortraitImage(imageData);
            }
            if (gVar.getLandscapeImages().size() > 0) {
                ImageData imageData2 = gVar.getLandscapeImages().get(0);
                arrayList.add(imageData2);
                gVar.setOptimalLandscapeImage(imageData2);
            }
        }
        if (arrayList.size() > 0) {
            if (dwVar.getCloseIcon() != null) {
                arrayList.add(dwVar.getCloseIcon());
            }
            ch.a(arrayList).v(context);
            for (com.my.target.core.models.banners.g gVar2 : dwVar.R()) {
                ImageData optimalLandscapeImage = gVar2.getOptimalLandscapeImage();
                if (optimalLandscapeImage == null || optimalLandscapeImage.getBitmap() == null) {
                    ImageData optimalPortraitImage = gVar2.getOptimalPortraitImage();
                    if (optimalPortraitImage == null || optimalPortraitImage.getBitmap() == null) {
                        dwVar.d(gVar2);
                    }
                }
            }
            if (dwVar.getBannersCount() > 0) {
                return dwVar;
            }
        }
        return null;
    }

    @NonNull
    public static du f() {
        return new du();
    }

    private du() {
    }
}
