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
import com.my.target.bh;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import com.my.target.dv;
import java.net.URLDecoder;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: InterstitialAdBannerParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    @NonNull
    private final be A;

    @NonNull
    private final com.my.target.b adConfig;

    @NonNull
    private final Context context;

    @NonNull
    private final dv e;

    @NonNull
    private final ae z;

    @NonNull
    public static c a(@NonNull dv dvVar, @NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        return new c(dvVar, aeVar, bVar, context);
    }

    private c(@NonNull dv dvVar, @NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        this.e = dvVar;
        this.z = aeVar;
        this.adConfig = bVar;
        this.context = context;
        this.A = be.a(dvVar, aeVar, bVar, context);
    }

    public final boolean a(@NonNull JSONObject jSONObject, @NonNull com.my.target.core.models.banners.g gVar) {
        a(jSONObject, (com.my.target.core.models.banners.d) gVar);
        return d.a(this.z, this.adConfig, this.context).b(jSONObject, gVar);
    }

    public final boolean a(@NonNull JSONObject jSONObject, @NonNull com.my.target.core.models.banners.h hVar) {
        JSONObject jSONObjectOptJSONObject;
        a(jSONObject, (com.my.target.core.models.banners.d) hVar);
        hVar.setFooterColor(bh.a(jSONObject, "footerColor", hVar.getFooterColor()));
        hVar.setCtaButtonColor(bh.a(jSONObject, "ctaButtonColor", hVar.getCtaButtonColor()));
        hVar.setCtaButtonTouchColor(bh.a(jSONObject, "ctaButtonTouchColor", hVar.getCtaButtonTouchColor()));
        hVar.setCtaButtonTextColor(bh.a(jSONObject, "ctaButtonTextColor", hVar.getCtaButtonTextColor()));
        hVar.setStyle(jSONObject.optInt("style", this.e.getStyle()));
        String strOptString = jSONObject.optString("play_icon_hd");
        if (!TextUtils.isEmpty(strOptString)) {
            hVar.setPlayIcon(ImageData.newImageData(strOptString));
        } else {
            hVar.setPlayIcon(this.e.getPlayIcon());
        }
        String strOptString2 = jSONObject.optString("store_icon_hd");
        if (!TextUtils.isEmpty(strOptString2)) {
            hVar.setStoreIcon(ImageData.newImageData(strOptString2));
        } else {
            hVar.setStoreIcon(this.e.getStoreIcon());
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cards");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    com.my.target.core.models.banners.e eVarNewCard = com.my.target.core.models.banners.e.newCard(hVar);
                    this.A.a(jSONObjectOptJSONObject2, eVarNewCard, hVar.getClickArea());
                    if (TextUtils.isEmpty(eVarNewCard.getTrackingLink())) {
                        a(az.a.dZ, "no tracking link in interstitialAdCard", hVar.getId());
                        eVarNewCard = null;
                    } else if (eVarNewCard.getImage() == null) {
                        a(az.a.dZ, "no image in interstitialAdCard", hVar.getId());
                        eVarNewCard = null;
                    } else {
                        eVarNewCard.setId(jSONObjectOptJSONObject2.optString("cardID", eVarNewCard.getId()));
                    }
                    if (eVarNewCard != null) {
                        hVar.addInterstitialAdCard(eVarNewCard);
                    }
                }
            }
        }
        if (hVar.getInterstitialAdCards().isEmpty() && (jSONObjectOptJSONObject = jSONObject.optJSONObject("video")) != null) {
            aj<VideoData> ajVarNewVideoBanner = aj.newVideoBanner();
            ajVarNewVideoBanner.setId(hVar.getId());
            if (bg.b(this.e, this.z, this.adConfig, this.context).a(jSONObjectOptJSONObject, ajVarNewVideoBanner, this.e.getVideoSettings())) {
                hVar.setVideoBanner(ajVarNewVideoBanner);
                hVar.setAllowClose(jSONObjectOptJSONObject.optBoolean("allowClose", this.e.getVideoSettings().isAllowClose()));
                if (ajVarNewVideoBanner.isAutoPlay()) {
                    hVar.setAllowCloseDelay((float) jSONObjectOptJSONObject.optDouble("allowCloseDelay", this.e.getVideoSettings().getAllowCloseDelay()));
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean a(@NonNull JSONObject jSONObject, @NonNull com.my.target.core.models.banners.f fVar, @Nullable String str) {
        String strG;
        String strOptString = jSONObject.optString("source", null);
        if (strOptString == null) {
            a(az.a.dZ, "Banner with type 'html' has no source field", fVar.getId());
            return false;
        }
        String strDecode = URLDecoder.decode(strOptString);
        a(jSONObject, fVar);
        if (str == null || (strG = be.g(str, strDecode)) == null) {
            strG = strDecode;
        } else {
            fVar.setMraidSource(strG);
            fVar.setType("mraid");
        }
        return this.A.a(strG, jSONObject);
    }

    private void a(@NonNull JSONObject jSONObject, @NonNull com.my.target.core.models.banners.d dVar) {
        this.A.a(jSONObject, dVar, (af) null);
        dVar.setAllowClose(true);
        dVar.setAllowCloseDelay((float) jSONObject.optDouble("allowCloseDelay", this.e.getAllowCloseDelay()));
        String strOptString = jSONObject.optString("close_icon_hd");
        if (!TextUtils.isEmpty(strOptString)) {
            dVar.setCloseIcon(ImageData.newImageData(strOptString));
        } else {
            dVar.setCloseIcon(this.e.getCloseIcon());
        }
    }

    private void a(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        az.y(str).z(str2).h(this.adConfig.getSlotId()).B(str3).A(this.z.getUrl()).e(this.context);
    }
}
