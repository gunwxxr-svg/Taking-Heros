package com.my.target.core.parsers;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.my.target.ae;
import com.my.target.af;
import com.my.target.be;
import com.my.target.bh;
import com.my.target.common.models.ImageData;
import com.my.target.fg;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeAppwallAdBannerParser.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    @NonNull
    private final be l;

    @NonNull
    private final fg section;

    public static h a(@NonNull fg fgVar, @NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        return new h(fgVar, aeVar, bVar, context);
    }

    private h(@NonNull fg fgVar, @NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        this.section = fgVar;
        this.l = be.a(fgVar, aeVar, bVar, context);
    }

    public final void a(@NonNull JSONObject jSONObject, @NonNull com.my.target.core.models.banners.i iVar) {
        this.l.a(jSONObject, iVar, (af) null);
        iVar.setHasNotification(jSONObject.optBoolean("hasNotification", iVar.isHasNotification()));
        iVar.setBanner(jSONObject.optBoolean(IronSourceConstants.BANNER_AD_UNIT, iVar.isBanner()));
        iVar.setRequireCategoryHighlight(jSONObject.optBoolean("RequireCategoryHighlight", iVar.isRequireCategoryHighlight()));
        iVar.setItemHighlight(jSONObject.optBoolean("ItemHighlight", iVar.isItemHighlight()));
        iVar.setMain(jSONObject.optBoolean("Main", iVar.isMain()));
        iVar.setRequireWifi(jSONObject.optBoolean("RequireWifi", iVar.isRequireWifi()));
        iVar.setSubItem(jSONObject.optBoolean("subitem", iVar.isSubItem()));
        iVar.setBubbleId(jSONObject.optString("bubble_id", iVar.getBubbleId()));
        iVar.setLabelType(jSONObject.optString("labelType", iVar.getLabelType()));
        iVar.setStatus(jSONObject.optString("status", iVar.getStatus()));
        iVar.setPaidType(jSONObject.optString("paidType", iVar.getPaidType()));
        iVar.setMrgsId(jSONObject.optInt("mrgs_id"));
        iVar.setCoins(jSONObject.optInt("coins"));
        iVar.setCoinsIconBgColor(bh.a(jSONObject, "coins_icon_bgcolor", iVar.getCoinsIconBgColor()));
        iVar.setCoinsIconTextColor(bh.a(jSONObject, "coins_icon_textcolor", iVar.getCoinsIconTextColor()));
        String strOptString = jSONObject.optString("icon_hd");
        if (!TextUtils.isEmpty(strOptString)) {
            iVar.setIcon(ImageData.newImageData(strOptString));
        }
        String strOptString2 = jSONObject.optString("coins_icon_hd");
        if (!TextUtils.isEmpty(strOptString2)) {
            iVar.setCoinsIcon(ImageData.newImageData(strOptString2));
        }
        String strOptString3 = jSONObject.optString("cross_notif_icon_hd");
        if (!TextUtils.isEmpty(strOptString3)) {
            iVar.setCrossNotifIcon(ImageData.newImageData(strOptString3));
        }
        String strH = this.section.h();
        if (!TextUtils.isEmpty(strH)) {
            iVar.setBubbleIcon(ImageData.newImageData(strH));
        }
        String strJ = this.section.j();
        if (!TextUtils.isEmpty(strJ)) {
            iVar.setGotoAppIcon(ImageData.newImageData(strJ));
        }
        String strI = this.section.i();
        if (!TextUtils.isEmpty(strI)) {
            iVar.setLabelIcon(ImageData.newImageData(strI));
        }
        String status = iVar.getStatus();
        if (status != null) {
            String strG = this.section.g(status);
            if (!TextUtils.isEmpty(strG)) {
                iVar.setStatusIcon(ImageData.newImageData(strG));
            }
        }
        String strK = this.section.k();
        if (iVar.isItemHighlight() && !TextUtils.isEmpty(strK)) {
            iVar.setItemHighlightIcon(ImageData.newImageData(strK));
        }
    }
}
