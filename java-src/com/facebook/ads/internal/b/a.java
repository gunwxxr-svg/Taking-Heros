package com.facebook.ads.internal.b;

import android.content.Context;
import android.support.annotation.Nullable;
import com.facebook.ads.AdSettings;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.w.b.m;
import com.facebook.ads.internal.w.b.q;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes.dex */
public class a {
    final String a;
    final com.facebook.ads.internal.protocol.e b;
    final com.facebook.ads.internal.protocol.d c;
    final EnumSet<CacheFlag> d;
    String e;
    boolean f;
    int g;

    @Nullable
    com.facebook.ads.internal.t.d h;
    private final AdPlacementType i;
    private final int j;

    public a(String str, com.facebook.ads.internal.protocol.e eVar, AdPlacementType adPlacementType, com.facebook.ads.internal.protocol.d dVar, int i) {
        this(str, eVar, adPlacementType, dVar, i, safedk_EnumSet_of_f9bc8673cfca143c1e99b27f110d6954(CacheFlag.NONE));
    }

    public a(String str, com.facebook.ads.internal.protocol.e eVar, AdPlacementType adPlacementType, com.facebook.ads.internal.protocol.d dVar, int i, EnumSet<CacheFlag> enumSet) {
        this.a = str;
        this.i = adPlacementType;
        this.c = dVar;
        this.j = i;
        this.d = enumSet;
        this.b = eVar;
        this.g = -1;
    }

    public static EnumSet safedk_EnumSet_of_f9bc8673cfca143c1e99b27f110d6954(Enum p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;");
        return p0 == null ? (EnumSet) DexBridge.generateEmptyObject("Ljava/util/EnumSet;") : EnumSet.of(p0);
    }

    AdPlacementType a() {
        if (this.i != null) {
            return this.i;
        }
        if (this.c == null) {
            return AdPlacementType.NATIVE;
        }
        return this.c == com.facebook.ads.internal.protocol.d.b ? AdPlacementType.INTERSTITIAL : AdPlacementType.BANNER;
    }

    com.facebook.ads.internal.u.b a(Context context, com.facebook.ads.internal.protocol.g gVar) {
        return new com.facebook.ads.internal.u.b(context, new com.facebook.ads.internal.n.d(context, false), this.a, this.c != null ? new m(this.c.b(), this.c.a()) : null, this.b, AdSettings.getTestAdType() != AdSettings.TestAdType.DEFAULT ? AdSettings.getTestAdType().getAdTypeString() : null, this.j, AdSettings.isTestMode(context), AdSettings.isChildDirected(), gVar, q.a(com.facebook.ads.internal.r.a.G(context)), this.e);
    }

    public void a(int i) {
        this.g = i;
    }

    public void a(@Nullable com.facebook.ads.internal.t.d dVar) {
        this.h = dVar;
    }

    public void a(String str) {
        this.e = str;
    }

    public void a(boolean z) {
        this.f = z;
    }
}
