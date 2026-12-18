package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: StandardAdSectionParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class df {

    @NonNull
    private final b adConfig;

    @NonNull
    private final Context context;

    @NonNull
    private final ae i;

    @NonNull
    public static df a(@NonNull ae aeVar, @NonNull b bVar, @NonNull Context context) {
        return new df(aeVar, bVar, context);
    }

    private df(@NonNull ae aeVar, @NonNull b bVar, @NonNull Context context) {
        this.i = aeVar;
        this.adConfig = bVar;
        this.context = context;
    }

    public final void a(@NonNull JSONObject jSONObject, @NonNull dh dhVar) {
        bf.b(this.i, this.adConfig, this.context).a(jSONObject, dhVar);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        int iOptInt = jSONObjectOptJSONObject.optInt("refreshTime", dhVar.x());
        if (iOptInt >= 0) {
            dhVar.i(iOptInt);
        }
        dhVar.g(jSONObjectOptJSONObject.optBoolean("hasAdditionalAds", dhVar.y()));
        dhVar.h(jSONObjectOptJSONObject.optBoolean("loopRotation", dhVar.z()));
        dhVar.setAnimationType(jSONObjectOptJSONObject.optInt("animationType", dhVar.A()));
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("view");
        if (jSONObjectOptJSONObject2 == null) {
            return;
        }
        dg dgVarW = dhVar.w();
        dgVarW.a(jSONObjectOptJSONObject2.optString("type", dgVarW.g()));
        dgVarW.setBackgroundColor(bh.a(jSONObjectOptJSONObject2, "backgroundColor", dgVarW.getBackgroundColor()));
        dgVarW.a(bh.a(jSONObjectOptJSONObject2, "backgroundTouchColor", dgVarW.n()));
        dgVarW.setTitleColor(bh.a(jSONObjectOptJSONObject2, "titleColor", this.adConfig.getFormat().equals(b.a.g) ? -16777216 : -16755546));
        dgVarW.b(bh.a(jSONObjectOptJSONObject2, "ageRestrictionsBackgroundColor", dgVarW.o()));
        dgVarW.c(bh.a(jSONObjectOptJSONObject2, "ageRestrictionsTextColor", dgVarW.p()));
        dgVarW.d(bh.a(jSONObjectOptJSONObject2, "ageRestrictionsBorderColor", dgVarW.q()));
        dgVarW.e(bh.a(jSONObjectOptJSONObject2, "descriptionColor", dgVarW.r()));
        dgVarW.f(bh.a(jSONObjectOptJSONObject2, "domainColor", dgVarW.s()));
        dgVarW.g(bh.a(jSONObjectOptJSONObject2, "votesColor", dgVarW.t()));
        dgVarW.h(bh.a(jSONObjectOptJSONObject2, "disclaimerColor", dgVarW.u()));
        dgVarW.setCtaButtonColor(bh.a(jSONObjectOptJSONObject2, "ctaButtonColor", dgVarW.getCtaButtonColor()));
        dgVarW.setCtaButtonTouchColor(bh.a(jSONObjectOptJSONObject2, "ctaButtonTouchColor", dgVarW.getCtaButtonTouchColor()));
        dgVarW.setCtaButtonTextColor(bh.a(jSONObjectOptJSONObject2, "ctaButtonTextColor", dgVarW.getCtaButtonTextColor()));
        dgVarW.a(jSONObjectOptJSONObject2.optBoolean("titleBold", dgVarW.h()));
        dgVarW.b(jSONObjectOptJSONObject2.optBoolean("descriptionBold", dgVarW.i()));
        dgVarW.c(jSONObjectOptJSONObject2.optBoolean("domainBold", dgVarW.j()));
        dgVarW.d(jSONObjectOptJSONObject2.optBoolean("votesBold", dgVarW.k()));
        dgVarW.e(jSONObjectOptJSONObject2.optBoolean("disclaimerBold", dgVarW.l()));
        dgVarW.f(jSONObjectOptJSONObject2.optBoolean("ctaButtonTextBold", dgVarW.m()));
    }
}
