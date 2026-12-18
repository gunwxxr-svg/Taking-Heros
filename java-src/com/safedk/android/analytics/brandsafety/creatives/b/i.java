package com.safedk.android.analytics.brandsafety.creatives.b;

import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;

/* JADX INFO: loaded from: classes.dex */
public class i extends c {
    public i(String str, String str2, String str3, String str4) {
        super(BrandSafetyUtils.AdType.INTERSTITIAL, com.safedk.android.utils.b.b, str, str2, str3, str4);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.b.c
    public boolean b() {
        return TextUtils.isEmpty(i()) || TextUtils.isEmpty(h());
    }
}
