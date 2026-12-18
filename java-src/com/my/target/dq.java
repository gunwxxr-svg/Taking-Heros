package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.common.models.VideoData;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: InterstitialAdResponseParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class dq extends d<dv> {
    @Override // com.my.target.d
    @Nullable
    public final /* synthetic */ ak a(@NonNull String str, @NonNull ae aeVar, @Nullable ak akVar, @NonNull b bVar, @NonNull Context context) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        com.my.target.core.models.banners.g gVar;
        boolean zA = false;
        dv dvVarI = (dv) akVar;
        if (d.isVast(str)) {
            bi biVarA = bi.a(bVar, aeVar, context);
            biVarA.F(str);
            if (!biVarA.as().isEmpty()) {
                if (dvVarI == null) {
                    dvVarI = dv.i();
                }
                dvVarI.setStyle(1);
                aj<VideoData> ajVar = (aj) biVarA.as().get(0);
                com.my.target.core.models.banners.h hVarNewBanner = com.my.target.core.models.banners.h.newBanner();
                hVarNewBanner.setCtaText(ajVar.getCtaText());
                hVarNewBanner.setVideoBanner(ajVar);
                hVarNewBanner.setStyle(1);
                hVarNewBanner.setAllowClose(dvVarI.getVideoSettings().isAllowClose());
                hVarNewBanner.setTrackingLink(ajVar.getTrackingLink());
                Iterator<aq> it = ajVar.getStatHolder().w("click").iterator();
                while (it.hasNext()) {
                    hVarNewBanner.getStatHolder().b(it.next());
                }
                dvVarI.e(biVarA.F());
                dvVarI.a(hVarNewBanner);
            }
        } else {
            JSONObject jSONObjectA = a(str, context);
            if (jSONObjectA != null && (jSONObjectOptJSONObject = jSONObjectA.optJSONObject(bVar.getFormat())) != null) {
                if (dvVarI == null) {
                    dvVarI = dv.i();
                }
                com.my.target.core.parsers.e.b(aeVar, bVar, context).a(jSONObjectOptJSONObject, dvVarI);
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("banners");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                    String strOptString = jSONObjectOptJSONObject2.optString("type", "");
                    com.my.target.core.parsers.c cVarA = com.my.target.core.parsers.c.a(dvVarI, aeVar, bVar, context);
                    com.my.target.core.models.banners.f fVarNewBanner = null;
                    switch (strOptString) {
                        case "additionalData":
                            ae aeVarC = bd.a(aeVar, bVar, context).c(jSONObjectOptJSONObject2);
                            if (aeVarC != null) {
                                aeVar.b(aeVarC);
                            }
                            gVar = null;
                            break;
                        case "fullscreen":
                        case "banner":
                            com.my.target.core.models.banners.g gVarNewBanner = com.my.target.core.models.banners.g.newBanner();
                            zA = cVarA.a(jSONObjectOptJSONObject2, gVarNewBanner);
                            gVar = gVarNewBanner;
                            break;
                        case "promo":
                            com.my.target.core.models.banners.h hVarNewBanner2 = com.my.target.core.models.banners.h.newBanner();
                            zA = cVarA.a(jSONObjectOptJSONObject2, hVarNewBanner2);
                            gVar = hVarNewBanner2;
                            break;
                        case "html":
                            fVarNewBanner = com.my.target.core.models.banners.f.newBanner();
                            boolean zA2 = cVarA.a(jSONObjectOptJSONObject2, fVarNewBanner, jSONObjectA.optString("mraid.js"));
                            if (jSONObjectA.has("html_wrapper")) {
                                dvVarI.setHtml(jSONObjectA.optString("html_wrapper"));
                                jSONObjectA.remove("html_wrapper");
                                dvVarI.setRawData(jSONObjectA);
                                zA = zA2;
                                gVar = fVarNewBanner;
                                break;
                            } else {
                                az.y(az.a.dZ).z("Section has no HTML_WRAPPER field required for HTML banner").h(bVar.getSlotId()).B(fVarNewBanner.getId()).A(aeVar.getUrl()).e(context);
                                break;
                            }
                        default:
                            gVar = fVarNewBanner;
                            break;
                    }
                    if (zA) {
                        dvVarI.a(gVar);
                    }
                }
            }
        }
        return dvVarI;
    }

    @NonNull
    public static d<dv> newParser() {
        return new dq();
    }

    private dq() {
    }
}
