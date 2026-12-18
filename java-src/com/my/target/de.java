package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.my.target.common.models.ImageData;
import java.net.URLDecoder;
import org.json.JSONObject;

/* JADX INFO: compiled from: StandardAdBannerParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class de {

    @NonNull
    private final b adConfig;

    @NonNull
    private final Context context;

    @NonNull
    private final dh h;

    @NonNull
    private final ae i;

    @NonNull
    private final be j;

    @NonNull
    public static de a(@NonNull dh dhVar, @NonNull ae aeVar, @NonNull b bVar, @NonNull Context context) {
        return new de(dhVar, aeVar, bVar, context);
    }

    private de(@NonNull dh dhVar, @NonNull ae aeVar, @NonNull b bVar, @NonNull Context context) {
        this.h = dhVar;
        this.i = aeVar;
        this.adConfig = bVar;
        this.context = context;
        this.j = be.a(dhVar, aeVar, bVar, context);
    }

    public final boolean a(@NonNull JSONObject jSONObject, @NonNull com.my.target.core.models.banners.c cVar) {
        this.j.a(jSONObject, cVar, (af) null);
        String type = cVar.getType();
        if (ah.a.cG.equals(type)) {
            cVar.setIcon(cVar.getImage());
            cVar.setImage(null);
            String strOptString = jSONObject.optString("mainImageLink", "");
            int iOptInt = jSONObject.optInt("mainImageWidth", 0);
            int iOptInt2 = jSONObject.optInt("mainImageHeight", 0);
            if (!TextUtils.isEmpty(strOptString)) {
                cVar.setImage(ImageData.newImageData(strOptString, iOptInt, iOptInt2));
            }
        } else if ("html".equals(type)) {
            String strOptString2 = jSONObject.optString("source", null);
            if (strOptString2 == null) {
                az.y(az.a.dZ).z("Banner with type 'html' has no source field").B(cVar.getId()).A(this.i.getUrl()).h(this.adConfig.getSlotId()).e(this.context);
                return false;
            }
            if (!this.j.a(URLDecoder.decode(strOptString2), jSONObject)) {
                return false;
            }
        } else if (ah.a.cH.equals(type)) {
            if (cVar.getImage() == null) {
                az.y(az.a.dZ).z("Banner with type 'banner' has no image").B(cVar.getId()).A(this.i.getUrl()).h(this.adConfig.getSlotId()).e(this.context);
                return false;
            }
        } else {
            g.a("Unknown banner type: '" + type + "'");
            return false;
        }
        if (cVar.getTimeout() <= 0) {
            cVar.setTimeout(this.h.x());
        }
        return true;
    }
}
