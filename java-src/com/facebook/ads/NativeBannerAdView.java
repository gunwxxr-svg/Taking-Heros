package com.facebook.ads;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.ads.internal.t.k;
import com.facebook.ads.internal.w.b.l;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class NativeBannerAdView {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Type {
        public static final Type HEIGHT_100 = null;
        public static final Type HEIGHT_120 = null;
        public static final Type HEIGHT_50 = null;
        private static final /* synthetic */ Type[] b = null;
        private final k a;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeBannerAdView$Type;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeBannerAdView$Type;-><clinit>()V");
            safedk_NativeBannerAdView$Type_clinit_2fac67b4ebbbb5e1408ff52d146e72d2();
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeBannerAdView$Type;-><clinit>()V");
        }

        private Type(String str, int i, k kVar) {
            super(str, i);
            this.a = kVar;
        }

        static Type a(k kVar) {
            if (kVar == k.e) {
                return HEIGHT_50;
            }
            if (kVar == k.a) {
                return HEIGHT_100;
            }
            if (kVar == k.b) {
                return HEIGHT_120;
            }
            return null;
        }

        static void safedk_NativeBannerAdView$Type_clinit_2fac67b4ebbbb5e1408ff52d146e72d2() {
            HEIGHT_50 = new Type("HEIGHT_50", 0, k.e);
            HEIGHT_100 = new Type("HEIGHT_100", 1, k.a);
            HEIGHT_120 = new Type("HEIGHT_120", 2, k.b);
            b = new Type[]{HEIGHT_50, HEIGHT_100, HEIGHT_120};
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) b.clone();
        }

        k a() {
            return this.a;
        }

        public int getHeight() {
            return this.a.b();
        }

        public int getValue() {
            return this.a.b();
        }

        public int getWidth() {
            return this.a.a();
        }
    }

    public static View render(Context context, NativeBannerAd nativeBannerAd, Type type) {
        return render(context, nativeBannerAd, type, null);
    }

    public static View render(Context context, NativeBannerAd nativeBannerAd, Type type, NativeAdViewAttributes nativeAdViewAttributes) {
        l.a(context, "context must be not null");
        l.a(nativeBannerAd, "nativeBannerAd must be not null");
        l.a(type, "type must be not null");
        NativeAdViewAttributes adViewAttributes = nativeBannerAd.isNativeConfigEnabled() ? nativeBannerAd.getAdViewAttributes() : nativeAdViewAttributes;
        if (adViewAttributes == null) {
            adViewAttributes = new NativeAdViewAttributes();
        }
        nativeBannerAd.a(type);
        BannerTemplateLayout bannerTemplateLayout = new BannerTemplateLayout(context, nativeBannerAd, adViewAttributes.a());
        bannerTemplateLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) (x.b * type.getHeight())));
        return bannerTemplateLayout;
    }
}
