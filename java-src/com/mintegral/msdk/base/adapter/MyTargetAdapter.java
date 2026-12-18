package com.mintegral.msdk.base.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import com.mintegral.msdk.base.common.e.d;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.l;
import com.mintegral.msdk.out.Adapter;
import com.mintegral.msdk.out.AdapterListener;
import com.mintegral.msdk.out.Campaign;
import com.mintegral.msdk.out.Frame;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import ru.mail.android.mytarget.nativeads.NativePromoAd;
import ru.mail.android.mytarget.nativeads.banners.NativePromoBanner;
import ru.mail.android.mytarget.nativeads.views.ContentStreamAdView;

/* JADX INFO: loaded from: classes4.dex */
public class MyTargetAdapter implements Adapter {
    public static final String a = null;
    public List<CampaignEx> b;
    private AdapterListener c;
    private Context d;
    private String e;
    private NativePromoAd f;
    private MyTagerPromadListener g;
    private CampaignEx h;
    private int i;
    private d j;
    private long k;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/adapter/MyTargetAdapter;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/adapter/MyTargetAdapter;-><clinit>()V");
            safedk_MyTargetAdapter_clinit_8e2b7435655273ee880b450da3a3e807();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/adapter/MyTargetAdapter;-><clinit>()V");
        }
    }

    static void safedk_MyTargetAdapter_clinit_8e2b7435655273ee880b450da3a3e807() {
        a = MyTargetAdapter.class.getSimpleName();
    }

    public final void a(d dVar) {
        this.j = dVar;
    }

    @Override // com.mintegral.msdk.out.Adapter
    public boolean init(Object... objArr) {
        if (c()) {
            try {
                this.g = new MyTagerPromadListener();
                this.d = (Context) objArr[0];
                this.e = (String) objArr[1];
                return !TextUtils.isEmpty(this.e);
            } catch (Exception e) {
                return false;
            }
        }
        h.b(a, "Try to load ad mytarget server not found.");
        return false;
    }

    @Override // com.mintegral.msdk.out.Adapter
    public void registerView(Campaign campaign, View view) {
        if (c()) {
            this.h = (CampaignEx) campaign;
            if (this.h.getNativead() instanceof NativePromoAd) {
                NativePromoAd nativePromoAd = (NativePromoAd) this.h.getNativead();
                if (view instanceof ContentStreamAdView) {
                    nativePromoAd.registerView((ContentStreamAdView) view);
                }
            }
        }
    }

    @Override // com.mintegral.msdk.out.Adapter
    public void registerView(Campaign campaign, View view, List<View> list) {
        registerView(campaign, view);
    }

    private static boolean c() {
        try {
            Class.forName("ru.mail.android.mytarget.nativeads.NativePromoAd");
            Class.forName("ru.mail.android.mytarget.nativeads.views.ContentStreamAdView");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    public final AdapterListener a() {
        return this.c;
    }

    public final void b() {
        this.c = null;
    }

    /* JADX INFO: loaded from: classes.dex */
    class MyTagerPromadListener implements NativePromoAd.NativePromoAdListener {
        MyTagerPromadListener() {
        }

        public void onClick(NativePromoAd nativePromoAd) {
            if (MyTargetAdapter.this.a() != null) {
                MyTargetAdapter.this.a().onAdClicked(MyTargetAdapter.this.h);
            }
        }

        public void onLoad(NativePromoAd nativePromoAd) {
            if (nativePromoAd != null) {
                if (MyTargetAdapter.this.j != null) {
                    MyTargetAdapter.this.j.a(new StringBuilder().append(System.currentTimeMillis() - MyTargetAdapter.this.k).toString());
                    MyTargetAdapter.this.j.a();
                }
                new CampaignEx();
                NativePromoBanner nativePromoBanner = (NativePromoBanner) nativePromoAd.getBanner();
                if (nativePromoBanner.getImage() == null || nativePromoBanner.getImage().getUrl() == null || nativePromoBanner.getIcon() == null || nativePromoBanner.getIcon().getUrl() == null || nativePromoBanner.getTitle() == null || nativePromoBanner.getDescription() == null || nativePromoBanner.getCtaText() == null) {
                    if (MyTargetAdapter.this.a() != null) {
                        MyTargetAdapter.this.a().onError("MyTarget data is err");
                        return;
                    }
                    return;
                }
                String url = nativePromoBanner.getImage().getUrl();
                String url2 = nativePromoBanner.getIcon().getUrl();
                String title = nativePromoBanner.getTitle();
                String description = nativePromoBanner.getDescription();
                String ctaText = nativePromoBanner.getCtaText();
                float rating = nativePromoBanner.getRating();
                ArrayList arrayList = new ArrayList();
                MyTargetAdapter.this.b = new ArrayList();
                CampaignEx campaignEx = new CampaignEx();
                campaignEx.setImageUrl(url);
                campaignEx.setIconUrl(url2);
                campaignEx.setAppName(title);
                campaignEx.setAppDesc(description);
                campaignEx.setType(7);
                campaignEx.setNativead(nativePromoAd);
                campaignEx.setTemplate(2);
                campaignEx.setRating(rating);
                campaignEx.setAdCall(ctaText);
                Drawable drawableA = l.a(nativePromoBanner.getImage().getBitmap());
                Drawable drawableA2 = l.a(nativePromoBanner.getIcon().getBitmap());
                if (drawableA != null) {
                    campaignEx.setBigDrawable(drawableA);
                }
                if (drawableA2 != null) {
                    campaignEx.setIconDrawable(drawableA2);
                }
                MyTargetAdapter.this.b.add(campaignEx);
                arrayList.add(campaignEx);
                if (MyTargetAdapter.this.a() != null && MyTargetAdapter.this.i == 0) {
                    MyTargetAdapter.this.a().onAdLoaded(arrayList);
                    return;
                }
                if (MyTargetAdapter.this.a() != null && MyTargetAdapter.this.i == 1) {
                    Frame frame = new Frame();
                    frame.setCampaigns(MyTargetAdapter.this.b);
                    frame.setTemplate(2);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(frame);
                    MyTargetAdapter.this.a().onFrameAdLoaded(arrayList2);
                }
            }
        }

        public void onNoAd(String str, NativePromoAd nativePromoAd) {
            if (MyTargetAdapter.this.a() != null) {
                MyTargetAdapter.this.a().onError("mytarget load error msg:" + str);
            }
        }
    }

    @Override // com.mintegral.msdk.out.Adapter
    public void unregisterView(Campaign campaign, View view) {
    }

    @Override // com.mintegral.msdk.out.Adapter
    public void unregisterView(Campaign campaign, View view, List<View> list) {
        if (c()) {
            this.h = (CampaignEx) campaign;
            if (this.h.getNativead() instanceof NativePromoAd) {
                ((NativePromoAd) this.h.getNativead()).unregisterView();
            }
        }
    }

    @Override // com.mintegral.msdk.out.Adapter
    public boolean loadAd(AdapterListener adapterListener) {
        this.c = adapterListener;
        try {
            h.d("mytarada", "====mytarget---try+mytarada");
            Class.forName("ru.mail.android.mytarget.nativeads.NativePromoAd");
            Class.forName("ru.mail.android.mytarget.nativeads.views.ContentStreamAdView");
            h.d("mytarada", "====mytarget+++try+mytarada");
            h.d("mytarada", "====mytarget+mytarada");
            this.f = new NativePromoAd(Integer.parseInt(this.e), this.d);
            this.f.setAutoLoadImages(true);
            if (this.j != null) {
                this.k = System.currentTimeMillis();
                this.j.b(1);
                this.j.a(7);
            }
            this.f.load();
            this.f.setListener(this.g);
            h.d("mytarada", "====mytarget+========mytarada");
            return true;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            h.d("mytarada", "====mytarget---catch+mytarada");
            if (this.c != null) {
                this.c.onError("ClassNotFound: added to your project?");
            }
            return false;
        }
    }
}
