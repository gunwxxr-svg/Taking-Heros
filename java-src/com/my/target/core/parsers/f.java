package com.my.target.core.parsers;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.my.target.ae;
import com.my.target.af;
import com.my.target.be;
import com.my.target.common.models.ImageData;
import com.my.target.dw;
import org.json.JSONObject;

/* JADX INFO: compiled from: InterstitialSliderAdBannerParser.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    @NonNull
    private final be A;

    @NonNull
    private final d B;

    @NonNull
    private final dw n;

    @NonNull
    public static f a(@NonNull dw dwVar, @NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        return new f(dwVar, aeVar, bVar, context);
    }

    private f(@NonNull dw dwVar, @NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        this.n = dwVar;
        this.A = be.a(dwVar, aeVar, bVar, context);
        this.B = d.a(aeVar, bVar, context);
    }

    public final boolean a(@NonNull JSONObject jSONObject, @NonNull com.my.target.core.models.banners.g gVar) {
        this.A.a(jSONObject, gVar, (af) null);
        gVar.setAllowClose(true);
        String strOptString = jSONObject.optString("close_icon_hd");
        if (!TextUtils.isEmpty(strOptString)) {
            gVar.setCloseIcon(ImageData.newImageData(strOptString));
        } else {
            gVar.setCloseIcon(this.n.getCloseIcon());
        }
        return this.B.b(jSONObject, gVar);
    }
}
