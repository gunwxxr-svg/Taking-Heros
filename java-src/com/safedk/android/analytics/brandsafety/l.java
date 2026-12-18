package com.safedk.android.analytics.brandsafety;

/* JADX INFO: loaded from: classes.dex */
public class l extends a {
    private static final float c = 1.1f;
    private static final float d = 1.3f;
    private static final String e = l.class.getSimpleName();

    public l(int i, long j, String str) {
        super(i, j, BrandSafetyUtils.AdType.MEDIUMRECTANGLE, str);
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public String e() {
        return e;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public boolean a(float f, float f2) {
        float f3 = f2 > 0.0f ? f / f2 : 0.0f;
        return f3 >= c && f3 <= d;
    }
}
