package com.facebook.ads;

import android.content.Context;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.ads.internal.t.k;
import com.facebook.ads.internal.w.b.l;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class NativeAdView {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Type {
        public static final Type HEIGHT_300 = null;
        public static final Type HEIGHT_400 = null;
        private static final /* synthetic */ Type[] b = null;
        private final k a;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdView$Type;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdView$Type;-><clinit>()V");
            safedk_NativeAdView$Type_clinit_d6eec4feb688e3ad61ce2b6418a89a87();
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdView$Type;-><clinit>()V");
        }

        private Type(String str, int i, k kVar) {
            super(str, i);
            this.a = kVar;
        }

        static Type a(k kVar) {
            if (kVar == k.c) {
                return HEIGHT_300;
            }
            if (kVar == k.d) {
                return HEIGHT_400;
            }
            return null;
        }

        static void safedk_NativeAdView$Type_clinit_d6eec4feb688e3ad61ce2b6418a89a87() {
            HEIGHT_300 = new Type("HEIGHT_300", 0, k.c);
            HEIGHT_400 = new Type("HEIGHT_400", 1, k.d);
            b = new Type[]{HEIGHT_300, HEIGHT_400};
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

    public static View render(Context context, NativeAd nativeAd, Type type) {
        return render(context, nativeAd, type, null);
    }

    public static View render(Context context, NativeAd nativeAd, Type type, @Nullable NativeAdViewAttributes nativeAdViewAttributes) {
        l.a(context, "context must be not null");
        l.a(nativeAd, "nativeAd must be not null");
        l.a(type, "type must be not null");
        NativeAdViewAttributes adViewAttributes = nativeAd.isNativeConfigEnabled() ? nativeAd.getAdViewAttributes() : nativeAdViewAttributes;
        if (adViewAttributes == null) {
            adViewAttributes = new NativeAdViewAttributes();
        }
        nativeAd.a(type);
        MediumRectTemplateLayout mediumRectTemplateLayout = new MediumRectTemplateLayout(context, nativeAd, adViewAttributes.a());
        mediumRectTemplateLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) (x.b * type.getHeight())));
        return mediumRectTemplateLayout;
    }
}
