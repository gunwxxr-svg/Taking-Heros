package com.facebook.ads;

import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.facebook.ads.internal.adapters.i;
import com.facebook.ads.internal.m.d;
import com.facebook.ads.internal.protocol.e;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class NativeAd extends NativeAdBase {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class AdCreativeType {
        public static final AdCreativeType CAROUSEL = null;
        public static final AdCreativeType IMAGE = null;
        public static final AdCreativeType UNKNOWN = null;
        public static final AdCreativeType VIDEO = null;
        private static final /* synthetic */ AdCreativeType[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAd$AdCreativeType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAd$AdCreativeType;-><clinit>()V");
            safedk_NativeAd$AdCreativeType_clinit_3801b209fa11aa7e4ea370747fc310c0();
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAd$AdCreativeType;-><clinit>()V");
        }

        private AdCreativeType(String str, int i) {
            super(str, i);
        }

        static void safedk_NativeAd$AdCreativeType_clinit_3801b209fa11aa7e4ea370747fc310c0() {
            IMAGE = new AdCreativeType("IMAGE", 0);
            VIDEO = new AdCreativeType("VIDEO", 1);
            CAROUSEL = new AdCreativeType("CAROUSEL", 2);
            UNKNOWN = new AdCreativeType("UNKNOWN", 3);
            a = new AdCreativeType[]{IMAGE, VIDEO, CAROUSEL, UNKNOWN};
        }

        public static AdCreativeType valueOf(String str) {
            return (AdCreativeType) Enum.valueOf(AdCreativeType.class, str);
        }

        public static AdCreativeType[] values() {
            return (AdCreativeType[]) a.clone();
        }
    }

    protected NativeAd(Context context, i iVar, d dVar) {
        super(context, iVar, dVar);
        a(e.j);
    }

    public NativeAd(Context context, String str) {
        super(context, str);
        a(e.j);
    }

    NativeAd(NativeAdBase nativeAdBase) {
        super(nativeAdBase);
    }

    NativeAd(com.facebook.ads.internal.t.e eVar) {
        super(eVar);
    }

    String a() {
        return f().r();
    }

    void a(NativeAdView.Type type) {
        f().a(type.a());
    }

    String b() {
        return f().s();
    }

    VideoAutoplayBehavior c() {
        return VideoAutoplayBehavior.fromInternalAutoplayBehavior(f().t());
    }

    List<NativeAd> d() {
        if (f().u() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<com.facebook.ads.internal.t.e> it = f().u().iterator();
        while (it.hasNext()) {
            arrayList.add(new NativeAd(it.next()));
        }
        return arrayList;
    }

    NativeAdView.Type e() {
        if (f().x() == null) {
            return null;
        }
        return NativeAdView.Type.a(f().x());
    }

    public AdCreativeType getAdCreativeType() {
        if (!TextUtils.isEmpty(f().r())) {
            return AdCreativeType.VIDEO;
        }
        if (f().u() == null || f().u().isEmpty()) {
            return (f().j() == null || TextUtils.isEmpty(f().j().a())) ? AdCreativeType.UNKNOWN : AdCreativeType.IMAGE;
        }
        return AdCreativeType.CAROUSEL;
    }

    public void registerViewForInteraction(View view, MediaView mediaView) {
        registerViewForInteraction(view, mediaView, (AdIconView) null);
    }

    public void registerViewForInteraction(View view, MediaView mediaView, @Nullable ImageView imageView) {
        registerViewForInteraction(view, mediaView, imageView, (List<View>) null);
    }

    public void registerViewForInteraction(View view, MediaView mediaView, @Nullable ImageView imageView, @Nullable List<View> list) {
        if (imageView != null) {
            com.facebook.ads.internal.t.e.a(f().i(), imageView);
        }
        registerViewForInteraction(view, mediaView, (AdIconView) null, list);
    }

    public void registerViewForInteraction(View view, MediaView mediaView, @Nullable AdIconView adIconView) {
        registerViewForInteraction(view, mediaView, adIconView, (List<View>) null);
    }

    public void registerViewForInteraction(View view, MediaView mediaView, @Nullable MediaView mediaView2, @Nullable List<View> list) {
        if (mediaView != null) {
            mediaView.setNativeAd(this);
        }
        if (mediaView2 != null) {
            mediaView2.a((NativeAdBase) this, false);
        }
        if (list != null) {
            f().a(view, mediaView, list);
        } else {
            f().a(view, mediaView);
        }
    }

    public void registerViewForInteraction(View view, MediaView mediaView, @Nullable List<View> list) {
        registerViewForInteraction(view, mediaView, (AdIconView) null, list);
    }
}
