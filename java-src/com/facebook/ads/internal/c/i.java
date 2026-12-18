package com.facebook.ads.internal.c;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdExtendedListener;
import com.facebook.ads.S2SRewardedVideoAdListener;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.w.b.v;
import com.google.android.gms.dynamite.ProviderConstants;

/* JADX INFO: loaded from: classes2.dex */
@UiThread
public class i extends b {
    private final j e;

    @Nullable
    private e f;

    public i(j jVar) {
        super(jVar.a);
        this.e = jVar;
    }

    private void h() {
        a(2002, (Bundle) null);
        this.b.b();
        this.e.a(null);
    }

    @Override // com.facebook.ads.internal.c.b
    Message a() {
        Message messageObtain = Message.obtain((Handler) null, 2000);
        messageObtain.getData().putString("STR_PLACEMENT_KEY", this.e.b);
        messageObtain.getData().putString("STR_AD_ID_KEY", this.c);
        messageObtain.getData().putString("STR_BID_PAYLOAD_KEY", this.e.f);
        messageObtain.getData().putString("STR_EXTRA_HINTS_KEY", this.e.d);
        messageObtain.getData().putBoolean("BOOL_RV_FAIL_ON_CACHE_FAILURE_KEY", this.e.g);
        messageObtain.getData().putSerializable("SRL_RV_REWARD_DATA_KEY", this.e.e);
        messageObtain.getData().putBundle("BUNDLE_SETTINGS_KEY", AdInternalSettings.a);
        return messageObtain;
    }

    @Override // com.facebook.ads.internal.c.b
    public void a(Message message) {
        RewardedVideoAd rewardedVideoAdA = this.e.a();
        if (rewardedVideoAdA == null) {
            com.facebook.ads.internal.w.h.a.b(this.a, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.n, new Exception("Ad object is null"));
        }
        switch (message.what) {
            case 10:
            case 2103:
                this.d.a(a.EnumC0044a.g);
                if (this.b.b) {
                    h();
                }
                Bundle bundle = message.getData().getBundle("BUNDLE_EXTRAS_KEY");
                if (bundle != null) {
                    int i = bundle.getInt("INT_ERROR_CODE_KEY");
                    String string = bundle.getString("STR_ERROR_MESSAGE_KEY");
                    if (this.e.c != null) {
                        this.e.c.onError(rewardedVideoAdA, new AdError(i, string));
                    } else {
                        Log.e(AudienceNetworkAds.TAG, string);
                    }
                } else {
                    com.facebook.ads.internal.w.h.a.b(this.a, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.m, new Exception("Missing bundle for message: " + message));
                }
                this.e.a(null);
                return;
            case 2010:
                this.b.a("Received load confirmation.");
                break;
            case 2011:
                this.b.a("Received show confirmation.");
                break;
            case AdError.BROKEN_MEDIA_ERROR_CODE /* 2100 */:
                this.d.a(a.EnumC0044a.c);
                Bundle bundle2 = message.getData().getBundle("BUNDLE_EXTRAS_KEY");
                if (bundle2 != null) {
                    this.e.i = bundle2.getLong("LONG_INVALIDATION_TIME_KEY");
                    this.e.h = bundle2.getInt("INT_RV_VIDEO_DURATION_KEY");
                } else {
                    com.facebook.ads.internal.w.h.a.b(this.a, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.m, new Exception("Missing bundle for message: " + message));
                }
                this.e.a(null);
                break;
            case 2106:
                this.d.a(a.EnumC0044a.e);
                if (this.b.b) {
                    h();
                }
                this.e.a(null);
                break;
        }
        if (this.e.c != null) {
            switch (message.what) {
                case AdError.BROKEN_MEDIA_ERROR_CODE /* 2100 */:
                    this.e.c.onAdLoaded(rewardedVideoAdA);
                    break;
                case 2104:
                    this.e.c.onAdClicked(rewardedVideoAdA);
                    break;
                case 2105:
                    this.e.c.onLoggingImpression(rewardedVideoAdA);
                    break;
                case 2106:
                    if (this.e.c instanceof RewardedVideoAdExtendedListener) {
                        ((RewardedVideoAdExtendedListener) this.e.c).onRewardedVideoActivityDestroyed();
                    }
                    break;
                case 2107:
                    this.e.c.onRewardedVideoCompleted();
                    break;
                case 2108:
                    if (this.e.c instanceof S2SRewardedVideoAdListener) {
                        ((S2SRewardedVideoAdListener) this.e.c).onRewardServerSuccess();
                    }
                    break;
                case 2109:
                    if (this.e.c instanceof S2SRewardedVideoAdListener) {
                        ((S2SRewardedVideoAdListener) this.e.c).onRewardServerFailed();
                    }
                    break;
                case 2110:
                    this.e.c.onRewardedVideoClosed();
                    break;
            }
        }
    }

    public void a(RewardData rewardData) {
        this.e.e = rewardData;
        if (this.b.b) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("SRL_RV_REWARD_DATA_KEY", rewardData);
            a(AdError.INTERNAL_ERROR_2003, bundle);
        } else if (this.f != null) {
            this.f.a(rewardData);
        }
    }

    public void a(RewardedVideoAd rewardedVideoAd, String str, boolean z) {
        com.facebook.ads.internal.protocol.a aVarA = com.facebook.ads.internal.b.e.a(this.a, 0, 1);
        if (aVarA != null) {
            a(10, AdErrorType.MISSING_DEPENDENCIES_ERROR, aVarA.b());
            return;
        }
        if (this.d.a(a.EnumC0044a.b, "load()")) {
            return;
        }
        this.e.a(rewardedVideoAd);
        if (this.f != null) {
            this.f.a(str, z);
            return;
        }
        this.e.f = str;
        this.e.g = z;
        if (!a(this.e.a)) {
            c();
        } else if (this.b.b) {
            b();
        } else {
            this.b.c = true;
            this.b.a();
        }
    }

    public boolean a(RewardedVideoAd rewardedVideoAd, int i) {
        if (this.d.a(a.EnumC0044a.d, "show()")) {
            return false;
        }
        this.e.a(rewardedVideoAd);
        if (this.b.b) {
            Bundle bundle = new Bundle();
            bundle.putInt("INT_RV_APP_ORIENTATION_KEY", i);
            a(2001, bundle);
            return true;
        }
        if (this.f != null) {
            return this.f.a(i);
        }
        this.f = new e(this.e, this, this.c);
        this.f.a(i);
        return false;
    }

    @Override // com.facebook.ads.internal.c.b
    public void c() {
        this.f = new e(this.e, this, this.c);
        this.f.a(this.e.f, this.e.g);
    }

    @Override // com.facebook.ads.internal.c.b
    public void d() {
        if (this.b.b) {
            h();
        }
        if (this.f != null) {
            this.f.a();
        }
        this.d.a(a.EnumC0044a.f);
    }

    public boolean f() {
        if (this.f != null) {
            return this.f.d();
        }
        return this.d.a == a.EnumC0044a.c;
    }

    public boolean g() {
        if (this.f != null) {
            return this.f.c();
        }
        return this.e.i > 0 && v.a() > this.e.i;
    }
}
