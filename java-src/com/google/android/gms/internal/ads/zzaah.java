package com.google.android.gms.internal.ads;

import o7.org.nexage.sourcekit.mraid.MRAIDNativeFeature;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@zzadh
public final class zzaah {
    private final boolean zzbwr;
    private final boolean zzbws;
    private final boolean zzbwt;
    private final boolean zzbwu;
    private final boolean zzbwv;

    private zzaah(zzaaj zzaajVar) {
        this.zzbwr = zzaajVar.zzbwr;
        this.zzbws = zzaajVar.zzbws;
        this.zzbwt = zzaajVar.zzbwt;
        this.zzbwu = zzaajVar.zzbwu;
        this.zzbwv = zzaajVar.zzbwv;
    }

    public final JSONObject zzng() {
        try {
            return new JSONObject().put(MRAIDNativeFeature.SMS, this.zzbwr).put(MRAIDNativeFeature.TEL, this.zzbws).put(MRAIDNativeFeature.CALENDAR, this.zzbwt).put("storePicture", this.zzbwu).put(MRAIDNativeFeature.INLINE_VIDEO, this.zzbwv);
        } catch (JSONException e) {
            zzakb.zzb("Error occured while obtaining the MRAID capabilities.", e);
            return null;
        }
    }
}
