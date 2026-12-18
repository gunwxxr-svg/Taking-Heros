package com.my.target.core.parsers;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.my.target.ae;
import com.my.target.af;
import com.my.target.aj;
import com.my.target.az;
import com.my.target.be;
import com.my.target.bg;
import com.my.target.common.models.VideoData;
import com.my.target.cs;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeAdBannerParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    @NonNull
    private final cs R;

    @NonNull
    private final ae S;

    @NonNull
    private final be T;

    @Nullable
    private String U;

    @NonNull
    private final com.my.target.b adConfig;

    @NonNull
    private final Context context;

    @NonNull
    public static a a(@NonNull cs csVar, @NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        return new a(csVar, aeVar, bVar, context);
    }

    private a(@NonNull cs csVar, @NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        this.R = csVar;
        this.S = aeVar;
        this.adConfig = bVar;
        this.context = context;
        this.T = be.a(csVar, aeVar, bVar, context);
    }

    public final void a(@NonNull JSONObject jSONObject, @NonNull com.my.target.core.models.banners.a aVar) {
        JSONObject jSONObjectOptJSONObject;
        this.T.a(jSONObject, aVar, (af) null);
        this.U = aVar.getId();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cards");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    com.my.target.core.models.banners.b bVarNewCard = com.my.target.core.models.banners.b.newCard(aVar);
                    this.T.a(jSONObjectOptJSONObject2, bVarNewCard, aVar.getClickArea());
                    if (TextUtils.isEmpty(bVarNewCard.getTrackingLink())) {
                        a(az.a.dZ, "no tracking link in nativeAdCard");
                        bVarNewCard = null;
                    } else if (bVarNewCard.getImage() == null) {
                        a(az.a.dZ, "no image in nativeAdCard");
                        bVarNewCard = null;
                    } else {
                        bVarNewCard.setId(jSONObjectOptJSONObject2.optString("cardID", bVarNewCard.getId()));
                    }
                    if (bVarNewCard != null) {
                        aVar.addNativeAdCard(bVarNewCard);
                    }
                }
            }
        }
        if (aVar.getNativeAdCards().isEmpty() && (jSONObjectOptJSONObject = jSONObject.optJSONObject("video")) != null) {
            aj<VideoData> ajVarNewVideoBanner = aj.newVideoBanner();
            ajVarNewVideoBanner.setId(aVar.getId());
            if (bg.b(this.R, this.S, this.adConfig, this.context).a(jSONObjectOptJSONObject, ajVarNewVideoBanner, this.R.getVideoSettings())) {
                aVar.setVideoBanner(ajVarNewVideoBanner);
            }
        }
    }

    private void a(String str, String str2) {
        az.y(str).z(str2).h(this.adConfig.getSlotId()).B(this.U).A(this.S.getUrl()).e(this.context);
    }
}
