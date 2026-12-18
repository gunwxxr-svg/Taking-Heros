package com.facebook.ads;

import android.content.Context;
import android.support.annotation.Nullable;
import android.view.View;
import com.facebook.ads.internal.protocol.a;
import com.facebook.ads.internal.t.d;
import com.facebook.ads.internal.t.e;
import com.facebook.ads.internal.t.g;
import com.facebook.ads.internal.t.h;
import com.facebook.ads.internal.t.i;
import com.facebook.ads.internal.w.b.j;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class NativeAdBase implements Ad {
    private final e a;

    /* JADX INFO: loaded from: classes2.dex */
    public static class Image {
        private final g a;

        Image(g gVar) {
            this.a = gVar;
        }

        public Image(String str, int i, int i2) {
            this.a = new g(str, i, i2);
        }

        @Nullable
        public static Image fromJSONObject(JSONObject jSONObject) {
            g gVarA = g.a(jSONObject);
            if (gVarA == null) {
                return null;
            }
            return new Image(gVarA);
        }

        public int getHeight() {
            return this.a.c();
        }

        public int getWidth() {
            return this.a.b();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class MediaCacheFlag {
        public static final MediaCacheFlag ALL = null;
        public static final MediaCacheFlag NONE = null;
        private static final /* synthetic */ MediaCacheFlag[] b = null;
        private final d a;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdBase$MediaCacheFlag;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdBase$MediaCacheFlag;-><clinit>()V");
            safedk_NativeAdBase$MediaCacheFlag_clinit_14a6460bd749dc4a04bdf1d781c94f04();
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdBase$MediaCacheFlag;-><clinit>()V");
        }

        private MediaCacheFlag(String str, int i, d dVar) {
            super(str, i);
            this.a = dVar;
        }

        static void safedk_NativeAdBase$MediaCacheFlag_clinit_14a6460bd749dc4a04bdf1d781c94f04() {
            NONE = new MediaCacheFlag(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 0, d.a);
            ALL = new MediaCacheFlag(NetstatsParserPatterns.TYPE_BOTH_PATTERN, 1, d.b);
            b = new MediaCacheFlag[]{NONE, ALL};
        }

        public static MediaCacheFlag valueOf(String str) {
            return (MediaCacheFlag) Enum.valueOf(MediaCacheFlag.class, str);
        }

        public static MediaCacheFlag[] values() {
            return (MediaCacheFlag[]) b.clone();
        }

        d a() {
            return this.a;
        }

        public long getCacheFlagValue() {
            return this.a.a();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class NativeComponentTag {
        public static final NativeComponentTag AD_BODY = null;
        public static final NativeComponentTag AD_CALL_TO_ACTION = null;
        public static final NativeComponentTag AD_CHOICES_ICON = null;
        public static final NativeComponentTag AD_COVER_IMAGE = null;
        public static final NativeComponentTag AD_ICON = null;
        public static final NativeComponentTag AD_MEDIA = null;
        public static final NativeComponentTag AD_OPTIONS_VIEW = null;
        public static final NativeComponentTag AD_SOCIAL_CONTEXT = null;
        public static final NativeComponentTag AD_SUBTITLE = null;
        public static final NativeComponentTag AD_TITLE = null;
        private static final /* synthetic */ NativeComponentTag[] b = null;
        private final j a;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdBase$NativeComponentTag;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdBase$NativeComponentTag;-><clinit>()V");
            safedk_NativeAdBase$NativeComponentTag_clinit_3e3253f95f4e046a393e9d403d5d9d39();
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdBase$NativeComponentTag;-><clinit>()V");
        }

        private NativeComponentTag(String str, int i, j jVar) {
            super(str, i);
            this.a = jVar;
        }

        static void safedk_NativeAdBase$NativeComponentTag_clinit_3e3253f95f4e046a393e9d403d5d9d39() {
            AD_ICON = new NativeComponentTag("AD_ICON", 0, j.f);
            AD_TITLE = new NativeComponentTag("AD_TITLE", 1, j.g);
            AD_COVER_IMAGE = new NativeComponentTag("AD_COVER_IMAGE", 2, j.h);
            AD_SUBTITLE = new NativeComponentTag("AD_SUBTITLE", 3, j.i);
            AD_BODY = new NativeComponentTag("AD_BODY", 4, j.j);
            AD_CALL_TO_ACTION = new NativeComponentTag("AD_CALL_TO_ACTION", 5, j.k);
            AD_SOCIAL_CONTEXT = new NativeComponentTag("AD_SOCIAL_CONTEXT", 6, j.l);
            AD_CHOICES_ICON = new NativeComponentTag("AD_CHOICES_ICON", 7, j.m);
            AD_OPTIONS_VIEW = new NativeComponentTag("AD_OPTIONS_VIEW", 8, j.o);
            AD_MEDIA = new NativeComponentTag("AD_MEDIA", 9, j.n);
            b = new NativeComponentTag[]{AD_ICON, AD_TITLE, AD_COVER_IMAGE, AD_SUBTITLE, AD_BODY, AD_CALL_TO_ACTION, AD_SOCIAL_CONTEXT, AD_CHOICES_ICON, AD_OPTIONS_VIEW, AD_MEDIA};
        }

        public static void tagView(View view, NativeComponentTag nativeComponentTag) {
            if (view == null || nativeComponentTag == null) {
                return;
            }
            j.a(view, nativeComponentTag.a);
        }

        public static NativeComponentTag valueOf(String str) {
            return (NativeComponentTag) Enum.valueOf(NativeComponentTag.class, str);
        }

        public static NativeComponentTag[] values() {
            return (NativeComponentTag[]) b.clone();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class Rating {
        private final i a;

        public Rating(double d, double d2) {
            this.a = new i(d, d2);
        }

        Rating(i iVar) {
            this.a = iVar;
        }

        @Nullable
        public static Rating fromJSONObject(JSONObject jSONObject) {
            i iVarA = i.a(jSONObject);
            if (iVarA == null) {
                return null;
            }
            return new Rating(iVarA);
        }

        public double getScale() {
            return this.a.b();
        }

        public double getValue() {
            return this.a.a();
        }
    }

    public NativeAdBase(Context context, com.facebook.ads.internal.adapters.i iVar, com.facebook.ads.internal.m.d dVar) {
        this.a = new e(context, iVar, dVar, getViewTraversalPredicate());
    }

    public NativeAdBase(Context context, String str) {
        this.a = new e(context, str, getViewTraversalPredicate());
    }

    NativeAdBase(NativeAdBase nativeAdBase) {
        this.a = new e(nativeAdBase.a);
    }

    NativeAdBase(e eVar) {
        this.a = eVar;
    }

    public static e.c getViewTraversalPredicate() {
        return new e.c() { // from class: com.facebook.ads.NativeAdBase.1
            @Override // com.facebook.ads.internal.t.e.c
            public boolean a(View view) {
                return (view instanceof MediaViewVideoRenderer) || (view instanceof AdChoicesView) || (view instanceof AdOptionsView) || (view instanceof com.facebook.ads.internal.view.j);
            }
        };
    }

    void a(MediaView mediaView) {
        if (mediaView != null) {
            this.a.c(true);
        }
    }

    void a(com.facebook.ads.internal.protocol.e eVar) {
        this.a.a(eVar);
    }

    void a(boolean z) {
        this.a.a(z);
    }

    void b(MediaView mediaView) {
        if (mediaView != null) {
            this.a.d(true);
        }
    }

    @Override // com.facebook.ads.Ad
    public void destroy() {
        this.a.d();
    }

    public void downloadMedia() {
        this.a.c();
    }

    e f() {
        return this.a;
    }

    com.facebook.ads.internal.adapters.i g() {
        return this.a.a();
    }

    public String getAdBodyText() {
        return this.a.l();
    }

    @Nullable
    public String getAdCallToAction() {
        return this.a.a("call_to_action");
    }

    public Image getAdChoicesIcon() {
        if (this.a.o() == null) {
            return null;
        }
        return new Image(this.a.o());
    }

    @Nullable
    public String getAdChoicesImageUrl() {
        if (this.a.o() == null) {
            return null;
        }
        return this.a.o().a();
    }

    public String getAdChoicesLinkUrl() {
        return this.a.p();
    }

    public String getAdChoicesText() {
        return this.a.q();
    }

    public Image getAdCoverImage() {
        if (this.a.j() == null) {
            return null;
        }
        return new Image(this.a.j());
    }

    @Nullable
    public String getAdHeadline() {
        return this.a.a("headline");
    }

    public Image getAdIcon() {
        if (this.a.i() == null) {
            return null;
        }
        return new Image(this.a.i());
    }

    @Nullable
    public String getAdLinkDescription() {
        return this.a.a("link_description");
    }

    @Nullable
    public String getAdSocialContext() {
        return this.a.a("social_context");
    }

    @Deprecated
    public Rating getAdStarRating() {
        if (this.a.m() == null) {
            return null;
        }
        return new Rating(this.a.m());
    }

    @Nullable
    public String getAdTranslation() {
        return this.a.a("ad_translation");
    }

    @Nullable
    public String getAdUntrimmedBodyText() {
        return this.a.a(TtmlNode.TAG_BODY);
    }

    public NativeAdViewAttributes getAdViewAttributes() {
        if (this.a.k() == null) {
            return null;
        }
        return new NativeAdViewAttributes(this.a.k());
    }

    @Nullable
    public String getAdvertiserName() {
        return this.a.a("advertiser_name");
    }

    public String getId() {
        return this.a.n();
    }

    @Override // com.facebook.ads.Ad
    public String getPlacementId() {
        return this.a.e();
    }

    @Nullable
    public String getPromotedTranslation() {
        return this.a.a("promoted_translation");
    }

    @Nullable
    public String getSponsoredTranslation() {
        return this.a.a("sponsored_translation");
    }

    @Nullable
    String h() {
        return this.a.v();
    }

    public boolean hasCallToAction() {
        return this.a.h();
    }

    @Override // com.facebook.ads.Ad
    public boolean isAdInvalidated() {
        return this.a.b();
    }

    public boolean isAdLoaded() {
        return this.a.f();
    }

    public boolean isNativeConfigEnabled() {
        return this.a.g();
    }

    @Override // com.facebook.ads.Ad
    public void loadAd() {
        loadAd(MediaCacheFlag.ALL);
    }

    public void loadAd(MediaCacheFlag mediaCacheFlag) {
        this.a.a(mediaCacheFlag.a(), (String) null);
    }

    @Override // com.facebook.ads.Ad
    public void loadAdFromBid(String str) {
        loadAdFromBid(str, MediaCacheFlag.ALL);
    }

    public void loadAdFromBid(String str, MediaCacheFlag mediaCacheFlag) {
        this.a.a(mediaCacheFlag.a(), str);
    }

    public void onCtaBroadcast() {
        this.a.w();
    }

    public void setAdListener(final NativeAdListener nativeAdListener) {
        if (nativeAdListener == null) {
            return;
        }
        this.a.a(new h() { // from class: com.facebook.ads.NativeAdBase.2
            @Override // com.facebook.ads.internal.t.h
            public void a() {
                nativeAdListener.onMediaDownloaded(NativeAdBase.this);
            }

            @Override // com.facebook.ads.internal.t.b
            public void a(a aVar) {
                nativeAdListener.onError(NativeAdBase.this, AdError.getAdErrorFromWrapper(aVar));
            }

            @Override // com.facebook.ads.internal.t.b
            public void b() {
                nativeAdListener.onAdLoaded(NativeAdBase.this);
            }

            @Override // com.facebook.ads.internal.t.b
            public void c() {
                nativeAdListener.onAdClicked(NativeAdBase.this);
            }

            @Override // com.facebook.ads.internal.t.b
            public void d() {
                nativeAdListener.onLoggingImpression(NativeAdBase.this);
            }
        });
    }

    public void setExtraHints(ExtraHints extraHints) {
        if (extraHints == null) {
            return;
        }
        this.a.b(extraHints.getHints());
    }

    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.a.a(onTouchListener);
    }

    public void unregisterView() {
        this.a.z();
    }
}
