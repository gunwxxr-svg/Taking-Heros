package com.google.obf;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdPodInfo;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class ia extends RelativeLayout implements View.OnClickListener, hk.e, ho.b {
    private FrameLayout a;
    private List<a> b;
    private final float c;
    private final String d;
    private hk e;
    private boolean f;
    private float g;
    private String h;
    private b i;
    private hx j;
    private hz k;
    private hw l;
    private int m;
    private int n;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a extends hw.a {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private enum b {
        NOT_SKIPPABLE,
        WAITING_TO_SKIP,
        SKIPPABLE
    }

    public ia(Context context, hz hzVar, hk hkVar, String str) {
        this(context, hzVar, hkVar, str, null, null);
    }

    public static int safedk_AdPodInfo_getAdPosition_ad7ee80cadf8ca633c76f254657298fa(AdPodInfo p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdPodInfo;->getAdPosition()I");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdPodInfo;->getAdPosition()I");
        int adPosition = p0.getAdPosition();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdPodInfo;->getAdPosition()I");
        return adPosition;
    }

    public static int safedk_AdPodInfo_getTotalAds_fee65524c030ca0e2b42c0ff1db244ff(AdPodInfo p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdPodInfo;->getTotalAds()I");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdPodInfo;->getTotalAds()I");
        int totalAds = p0.getTotalAds();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdPodInfo;->getTotalAds()I");
        return totalAds;
    }

    public static AdPodInfo safedk_Ad_getAdPodInfo_da092e82fa4d2a1600d6932fcb451ab7(Ad p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/Ad;->getAdPodInfo()Lcom/google/ads/interactivemedia/v3/api/AdPodInfo;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/Ad;->getAdPodInfo()Lcom/google/ads/interactivemedia/v3/api/AdPodInfo;");
        AdPodInfo adPodInfo = p0.getAdPodInfo();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/Ad;->getAdPodInfo()Lcom/google/ads/interactivemedia/v3/api/AdPodInfo;");
        return adPodInfo;
    }

    public static boolean safedk_Ad_isSkippable_34f777cbde4321fbfdc32f49fdead3c0(Ad p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/Ad;->isSkippable()Z");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/Ad;->isSkippable()Z");
        boolean zIsSkippable = p0.isSkippable();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/Ad;->isSkippable()Z");
        return zIsSkippable;
    }

    public static float safedk_VideoProgressUpdate_getCurrentTime_92ec013b63a35d20121b7e5eb30adc6e(VideoProgressUpdate p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->getCurrentTime()F");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->getCurrentTime()F");
        float currentTime = p0.getCurrentTime();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->getCurrentTime()F");
        return currentTime;
    }

    public static float safedk_VideoProgressUpdate_getDuration_e27ab31f74fbc38e704c6f503eda64bc(VideoProgressUpdate p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->getDuration()F");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->getDuration()F");
        float duration = p0.getDuration();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->getDuration()F");
        return duration;
    }

    ia(Context context, hz hzVar, hk hkVar, String str, hw hwVar, hx hxVar) {
        super(context);
        this.b = new ArrayList();
        this.f = false;
        this.e = hkVar;
        this.d = str;
        this.k = hzVar;
        this.l = hwVar;
        this.j = hxVar;
        this.c = getResources().getDisplayMetrics().density;
        d(context);
        if (hzVar.b) {
            c(context);
        }
        a(this.f);
    }

    public View a() {
        return this;
    }

    @Override // com.google.obf.hk.e
    public void a(hj.c cVar, String str) {
        switch (cVar) {
            case adRemainingTime:
                a(str);
                break;
            case learnMore:
                b(str);
                break;
            case preSkipButton:
                this.j.a(str);
                break;
            case skipButton:
                this.j.a(str);
                this.i = b.SKIPPABLE;
                Iterator<a> it = this.b.iterator();
                while (it.hasNext()) {
                    it.next().b();
                }
                break;
        }
    }

    private void c(Context context) {
        a(context);
        this.a = new FrameLayout(context);
        FrameLayout frameLayout = this.a;
        hx hxVar = this.j;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (hxVar != null) {
            frameLayout.addView(hxVar, layoutParams);
        }
        int iA = hy.a(this.k.r, this.c);
        this.a.setPadding(iA, iA, 0, iA);
        this.a.setOnClickListener(this);
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout frameLayout3 = this.a;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        if (frameLayout3 != null) {
            frameLayout2.addView(frameLayout3, layoutParams2);
        }
        frameLayout2.setPadding(0, 0, 0, hy.a(this.k.s, this.c));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(12);
        layoutParams3.addRule(11);
        frameLayout2.setLayoutParams(layoutParams3);
        if (frameLayout2 != null) {
            addView(frameLayout2);
        }
    }

    private void d(Context context) {
        b(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(10);
        View view = this.l;
        if (view != null) {
            addView(view, layoutParams);
        }
        this.l.a(new hw.a() { // from class: com.google.obf.ia.1
            @Override // com.google.obf.hw.a
            public void c() {
                Iterator it = ia.this.b.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).c();
                }
            }
        });
    }

    private void a(String str) {
        if (!this.f) {
            this.l.a(str);
        } else {
            if (!TextUtils.isEmpty(this.h)) {
                hw hwVar = this.l;
                String str2 = this.h;
                hwVar.a(new StringBuilder(String.valueOf(str).length() + 3 + String.valueOf(str2).length()).append(str).append(": ").append(str2).append("»").toString());
                return;
            }
            this.l.a(str);
        }
    }

    private void b(String str) {
        this.l.b(str);
    }

    public void a(a aVar) {
        this.b.add(aVar);
    }

    public void a(Ad ad) {
        this.m = safedk_AdPodInfo_getAdPosition_ad7ee80cadf8ca633c76f254657298fa(safedk_Ad_getAdPodInfo_da092e82fa4d2a1600d6932fcb451ab7(ad));
        this.n = safedk_AdPodInfo_getTotalAds_fee65524c030ca0e2b42c0ff1db244ff(safedk_Ad_getAdPodInfo_da092e82fa4d2a1600d6932fcb451ab7(ad));
        a("");
        if (this.k.m) {
            b(this.k.n);
            this.e.b(new hj(hj.b.i18n, hj.c.learnMore, this.d));
        }
        if (safedk_Ad_isSkippable_34f777cbde4321fbfdc32f49fdead3c0(ad)) {
            this.i = b.WAITING_TO_SKIP;
            this.a.setVisibility(0);
            HashMap map = new HashMap(1);
            map.put("seconds", 5);
            this.e.b(new hj(hj.b.i18n, hj.c.preSkipButton, this.d, map));
        } else {
            this.i = b.NOT_SKIPPABLE;
            if (this.a != null) {
                this.a.setVisibility(4);
            }
        }
        setVisibility(0);
    }

    @Override // com.google.obf.ho.b
    public void a(VideoProgressUpdate videoProgressUpdate) {
        if (videoProgressUpdate != null && safedk_VideoProgressUpdate_getDuration_e27ab31f74fbc38e704c6f503eda64bc(videoProgressUpdate) >= 0.0f) {
            float fSafedk_VideoProgressUpdate_getDuration_e27ab31f74fbc38e704c6f503eda64bc = safedk_VideoProgressUpdate_getDuration_e27ab31f74fbc38e704c6f503eda64bc(videoProgressUpdate) - safedk_VideoProgressUpdate_getCurrentTime_92ec013b63a35d20121b7e5eb30adc6e(videoProgressUpdate);
            boolean z = Math.floor((double) fSafedk_VideoProgressUpdate_getDuration_e27ab31f74fbc38e704c6f503eda64bc) != Math.floor((double) this.g);
            if (z) {
                HashMap map = new HashMap(4);
                map.put("minutes", Integer.valueOf(((int) fSafedk_VideoProgressUpdate_getDuration_e27ab31f74fbc38e704c6f503eda64bc) / 60));
                map.put("seconds", Integer.valueOf(((int) fSafedk_VideoProgressUpdate_getDuration_e27ab31f74fbc38e704c6f503eda64bc) % 60));
                map.put("adPosition", Integer.valueOf(this.m));
                map.put("totalAds", Integer.valueOf(this.n));
                this.e.b(new hj(hj.b.i18n, hj.c.adRemainingTime, this.d, map));
            }
            this.g = fSafedk_VideoProgressUpdate_getDuration_e27ab31f74fbc38e704c6f503eda64bc;
            if (this.i == b.WAITING_TO_SKIP) {
                float fSafedk_VideoProgressUpdate_getCurrentTime_92ec013b63a35d20121b7e5eb30adc6e = 5.0f - safedk_VideoProgressUpdate_getCurrentTime_92ec013b63a35d20121b7e5eb30adc6e(videoProgressUpdate);
                if (fSafedk_VideoProgressUpdate_getCurrentTime_92ec013b63a35d20121b7e5eb30adc6e <= 0.0f) {
                    this.e.b(new hj(hj.b.i18n, hj.c.skipButton, this.d));
                } else if (z) {
                    HashMap map2 = new HashMap(1);
                    map2.put("seconds", Float.valueOf(fSafedk_VideoProgressUpdate_getCurrentTime_92ec013b63a35d20121b7e5eb30adc6e));
                    this.e.b(new hj(hj.b.i18n, hj.c.preSkipButton, this.d, map2));
                }
            }
        }
    }

    public void a(boolean z) {
        this.f = z;
    }

    public void b() {
        setVisibility(4);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.a && this.i == b.SKIPPABLE) {
            Iterator<a> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    protected void a(Context context) {
        this.j = new hx(context, this.k);
    }

    protected void b(Context context) {
        this.l = new hw(context, this.k);
    }
}
