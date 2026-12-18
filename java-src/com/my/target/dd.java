package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.common.models.ImageData;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;

/* JADX INFO: compiled from: StandardAdResultProcessor.java */
/* JADX INFO: loaded from: classes4.dex */
public final class dd extends e<dh> {
    @Override // com.my.target.e
    @Nullable
    public final /* synthetic */ ak a(@NonNull ak akVar, @NonNull b bVar, @NonNull Context context) {
        ImageData image;
        dh dhVar = (dh) akVar;
        if (!TapjoyConstants.TJC_PLUGIN_NATIVE.equals(dhVar.w().g())) {
            return dhVar;
        }
        ArrayList arrayList = new ArrayList();
        for (com.my.target.core.models.banners.c cVar : dhVar.R()) {
            ImageData icon = cVar.getIcon();
            if (icon != null) {
                arrayList.add(icon);
            }
            ImageData image2 = cVar.getImage();
            if (image2 != null) {
                arrayList.add(image2);
            }
        }
        if (arrayList.size() > 0) {
            ch.a(arrayList).v(context);
        }
        for (com.my.target.core.models.banners.c cVar2 : dhVar.R()) {
            if (ah.a.cH.equals(cVar2.getType()) && ((image = cVar2.getImage()) == null || image.getBitmap() == null)) {
                dhVar.b(cVar2);
            }
        }
        if (dhVar.getBannersCount() == 0) {
            return null;
        }
        return dhVar;
    }

    @NonNull
    public static dd e() {
        return new dd();
    }

    private dd() {
    }
}
