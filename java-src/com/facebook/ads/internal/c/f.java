package com.facebook.ads.internal.c;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import android.support.v4.view.InputDeviceCompat;
import android.support.v4.view.PointerIconCompat;
import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdExtendedListener;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.w.b.v;
import com.google.android.gms.dynamite.ProviderConstants;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes2.dex */
@UiThread
public class f extends b {
    private final g e;

    @Nullable
    private d f;

    public f(g gVar) {
        super(gVar.a.getApplicationContext());
        this.e = gVar;
    }

    private void h() {
        a(PointerIconCompat.TYPE_NO_DROP, null);
        this.b.b();
        this.e.a(null);
    }

    @Override // com.facebook.ads.internal.c.b
    Message a() {
        Message messageObtain = Message.obtain((Handler) null, PointerIconCompat.TYPE_ALIAS);
        messageObtain.getData().putString("STR_PLACEMENT_KEY", this.e.b);
        messageObtain.getData().putString("STR_AD_ID_KEY", this.c);
        messageObtain.getData().putString("STR_BID_PAYLOAD_KEY", this.e.f);
        messageObtain.getData().putString("STR_EXTRA_HINTS_KEY", this.e.d);
        messageObtain.getData().putSerializable("SRL_INT_CACHE_FLAGS_KEY", this.e.e);
        messageObtain.getData().putBundle("BUNDLE_SETTINGS_KEY", AdInternalSettings.a);
        return messageObtain;
    }

    @Override // com.facebook.ads.internal.c.b
    public void a(Message message) {
        InterstitialAd interstitialAdA = this.e.a();
        if (interstitialAdA == null) {
            com.facebook.ads.internal.w.h.a.b(this.a, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.n, new Exception("Ad object is null"));
        }
        switch (message.what) {
            case 10:
            case 1023:
                this.d.a(a.EnumC0044a.g);
                if (this.b.b) {
                    h();
                }
                Bundle bundle = message.getData().getBundle("BUNDLE_EXTRAS_KEY");
                if (bundle != null) {
                    int i = bundle.getInt("INT_ERROR_CODE_KEY");
                    String string = bundle.getString("STR_ERROR_MESSAGE_KEY");
                    if (this.e.c != null) {
                        this.e.c.onError(interstitialAdA, new AdError(i, string));
                    } else {
                        Log.e(AudienceNetworkAds.TAG, string);
                    }
                } else {
                    com.facebook.ads.internal.w.h.a.b(this.a, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.m, new Exception("Missing bundle for message: " + message));
                }
                this.e.a(null);
                return;
            case PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW /* 1015 */:
                this.b.a("Received load confirmation.");
                break;
            case PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW /* 1016 */:
                this.b.a("Received show confirmation.");
                break;
            case PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW /* 1017 */:
                this.b.a("Received destroy confirmation.");
                break;
            case PointerIconCompat.TYPE_GRAB /* 1020 */:
                this.d.a(a.EnumC0044a.c);
                Bundle bundle2 = message.getData().getBundle("BUNDLE_EXTRAS_KEY");
                if (bundle2 != null) {
                    this.e.g = bundle2.getLong("LONG_INVALIDATION_TIME_KEY");
                } else {
                    com.facebook.ads.internal.w.h.a.b(this.a, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.m, new Exception("Missing bundle for message: " + message));
                }
                this.e.a(null);
                break;
            case 1022:
                this.d.a(a.EnumC0044a.e);
                if (this.b.b) {
                    h();
                }
                break;
        }
        if (this.e.c != null) {
            switch (message.what) {
                case PointerIconCompat.TYPE_GRAB /* 1020 */:
                    this.e.c.onAdLoaded(interstitialAdA);
                    break;
                case PointerIconCompat.TYPE_GRABBING /* 1021 */:
                    this.e.c.onInterstitialDisplayed(interstitialAdA);
                    break;
                case 1022:
                    this.e.c.onInterstitialDismissed(interstitialAdA);
                    break;
                case 1024:
                    this.e.c.onAdClicked(interstitialAdA);
                    break;
                case InputDeviceCompat.SOURCE_GAMEPAD /* 1025 */:
                    this.e.c.onLoggingImpression(interstitialAdA);
                    break;
                case 1026:
                    if (this.e.c instanceof InterstitialAdExtendedListener) {
                        ((InterstitialAdExtendedListener) this.e.c).onInterstitialActivityDestroyed();
                    }
                    break;
            }
        }
    }

    public void a(InterstitialAd interstitialAd, EnumSet<CacheFlag> enumSet, String str) {
        com.facebook.ads.internal.protocol.a aVarA = com.facebook.ads.internal.b.e.a(this.a, 0, 1);
        if (aVarA != null) {
            a(10, AdErrorType.MISSING_DEPENDENCIES_ERROR, aVarA.b());
            return;
        }
        if (this.d.a(a.EnumC0044a.b, "load()")) {
            return;
        }
        this.e.a(interstitialAd);
        if (this.f != null) {
            this.f.a(enumSet, str);
            return;
        }
        this.e.e = enumSet;
        this.e.f = str;
        if (!a(this.e.a)) {
            c();
        } else if (this.b.b) {
            b();
        } else {
            this.b.c = true;
            this.b.a();
        }
    }

    public boolean a(InterstitialAd interstitialAd) {
        if (this.d.a(a.EnumC0044a.d, "show()")) {
            return false;
        }
        this.e.a(interstitialAd);
        if (this.b.b) {
            a(PointerIconCompat.TYPE_COPY, null);
            return true;
        }
        if (this.f != null) {
            return this.f.e();
        }
        this.f = new d(this.e, this, this.c);
        this.f.e();
        return false;
    }

    @Override // com.facebook.ads.internal.c.b
    public void c() {
        this.f = new d(this.e, this, this.c);
        this.f.a(this.e.e, this.e.f);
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
        return this.e.g > 0 && v.a() > this.e.g;
    }
}
