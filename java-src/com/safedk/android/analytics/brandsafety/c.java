package com.safedk.android.analytics.brandsafety;

/* JADX INFO: loaded from: classes.dex */
public class c extends a {
    private static final int c = 6;
    private static final int d = 8;
    private static final int e = 12;
    private static final int f = 14;
    private static final String g = c.class.getSimpleName();

    public c(int i, long j, String str) {
        super(i, j, BrandSafetyUtils.AdType.BANNER, str);
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public String e() {
        return g;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public boolean a(float f2, float f3) {
        float f4 = f3 > 0.0f ? f2 / f3 : 0.0f;
        return (f4 >= 6.0f && f4 <= 8.0f) || (f4 >= 12.0f && f4 <= 14.0f);
    }
}
