package com.facebook.ads.internal.c;

import android.content.Context;
import android.support.annotation.Nullable;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public final Context a;
    public final String b;

    @Nullable
    public RewardedVideoAdListener c;

    @Nullable
    public String d;

    @Nullable
    public RewardData e;

    @Nullable
    public String f;
    public boolean g;
    public int h = -1;
    public long i = -1;

    @Nullable
    private RewardedVideoAd j;
    private WeakReference<RewardedVideoAd> k;

    public j(Context context, String str, @Nullable RewardedVideoAd rewardedVideoAd) {
        this.a = context;
        this.b = str;
        this.j = rewardedVideoAd;
        this.k = new WeakReference<>(rewardedVideoAd);
    }

    @Nullable
    RewardedVideoAd a() {
        return this.j != null ? this.j : this.k.get();
    }

    public void a(@Nullable RewardedVideoAd rewardedVideoAd) {
        if (rewardedVideoAd != null || com.facebook.ads.internal.r.a.Z(this.a)) {
            this.j = rewardedVideoAd;
        }
    }
}
