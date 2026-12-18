package com.applovin.impl.sdk;

import android.graphics.Color;
import android.net.Uri;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.tapjoy.TapjoyConstants;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ar extends s {
    private final AtomicBoolean f;

    public ar(JSONObject jSONObject, JSONObject jSONObject2, m mVar, AppLovinSdkImpl appLovinSdkImpl) {
        super(jSONObject, jSONObject2, mVar, appLovinSdkImpl);
        this.f = new AtomicBoolean();
    }

    private float a(AppLovinAdType appLovinAdType, float f, boolean z) {
        if (appLovinAdType.equals(AppLovinAdType.INCENTIVIZED)) {
            return 0.5f;
        }
        return (appLovinAdType.equals(AppLovinAdType.REGULAR) && z && f == -1.0f) ? 0.5f : 0.0f;
    }

    private com.applovin.impl.adview.al a(boolean z) {
        return z ? com.applovin.impl.adview.al.b : com.applovin.impl.adview.al.a;
    }

    public com.applovin.impl.adview.al A() {
        int iA = by.a(this.a, "skip_style", -1, (AppLovinSdk) this.c);
        return iA == -1 ? z() : a(iA);
    }

    public String B() {
        return by.a(this.a, "video_end_url", "", this.c);
    }

    public boolean C() {
        return by.a(this.a, "dismiss_on_skip", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
    }

    public String D() {
        JSONObject jSONObjectA = by.a(this.a, "video_button_properties", (JSONObject) null, this.c);
        return jSONObjectA != null ? by.a(jSONObjectA, "video_button_html", "", this.c) : "";
    }

    public com.applovin.impl.adview.co E() {
        return new com.applovin.impl.adview.co(by.a(this.a, "video_button_properties", (JSONObject) null, this.c), this.c);
    }

    public boolean F() {
        return by.a(this.a, "video_clickable", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
    }

    public boolean G() {
        return by.a(this.a, "accelerate_hardware", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
    }

    public boolean H() {
        return by.a(this.a, "hide_close_on_exit_graphic", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
    }

    public boolean I() {
        return by.a(this.a, "hide_close_on_exit", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
    }

    public boolean J() {
        return by.a(this.a, "lock_current_orientation", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
    }

    public int K() {
        return by.a(this.a, "countdown_length", 0, (AppLovinSdk) this.c);
    }

    public int L() {
        int color = Color.parseColor("#C8FFFFFF");
        String strA = by.a(this.a, "countdown_color", (String) null, this.c);
        if (!gh.isValidString(strA)) {
            return color;
        }
        try {
            return Color.parseColor(strA);
        } catch (Throwable th) {
            this.c.getLogger().e("DirectAd", "Unable to parse countdown color", th);
            return color;
        }
    }

    public int M() {
        String strA = by.a(this.a, "video_background_color", (String) null, this.c);
        if (!gh.isValidString(strA)) {
            return -16777216;
        }
        try {
            return Color.parseColor(strA);
        } catch (Throwable th) {
            return -16777216;
        }
    }

    public int N() {
        int i = f() ? -16777216 : -1157627904;
        String strA = by.a(this.a, "graphic_background_color", (String) null, this.c);
        if (!gh.isValidString(strA)) {
            return i;
        }
        try {
            return Color.parseColor(strA);
        } catch (Throwable th) {
            return i;
        }
    }

    public as O() {
        String strA = by.a(this.a, "poststitial_dismiss_type", (String) null, this.c);
        if (gh.isValidString(strA)) {
            if (TapjoyConstants.TJC_FULLSCREEN_AD_DISMISS_URL.equalsIgnoreCase(strA)) {
                return as.b;
            }
            if ("no_dismiss".equalsIgnoreCase(strA)) {
                return as.c;
            }
        }
        return as.a;
    }

    public List<String> P() {
        String strA = by.a(this.a, "resource_cache_prefix", (String) null, this.c);
        return strA != null ? ad.a(strA) : this.c.getAsList(ee.M);
    }

    public String Q() {
        return by.a(this.a, "cache_prefix", (String) null, this.c);
    }

    public boolean R() {
        return by.a(this.a, "progress_bar_enabled", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
    }

    public int S() {
        String strA = by.a(this.a, "progress_bar_color", "#C8FFFFFF", this.c);
        if (!gh.isValidString(strA)) {
            return 0;
        }
        try {
            return Color.parseColor(strA);
        } catch (Throwable th) {
            return 0;
        }
    }

    public int T() {
        return gh.a(this.a);
    }

    public int U() {
        return by.a(this.a, "poststitial_shown_forward_delay_millis", -1, (AppLovinSdk) this.c);
    }

    public int V() {
        return by.a(this.a, "close_button_size", ((Integer) this.c.get(ee.aR)).intValue(), (AppLovinSdk) this.c);
    }

    public int W() {
        return by.a(this.a, "close_button_top_margin", ((Integer) this.c.get(ee.aS)).intValue(), (AppLovinSdk) this.c);
    }

    public int X() {
        return by.a(this.a, "close_button_horizontal_margin", ((Integer) this.c.get(ee.aT)).intValue(), (AppLovinSdk) this.c);
    }

    public boolean Y() {
        return by.a(this.a, "lhs_close_button", (Boolean) this.c.get(ee.bB), this.c).booleanValue();
    }

    public boolean Z() {
        return by.a(this.a, "lhs_skip_button", (Boolean) this.c.get(ee.bC), this.c).booleanValue();
    }

    protected com.applovin.impl.adview.al a(int i) {
        if (i == 1) {
            return com.applovin.impl.adview.al.b;
        }
        return i == 2 ? com.applovin.impl.adview.al.c : com.applovin.impl.adview.al.a;
    }

    public String a(int i, String str, boolean z) {
        String strB = B();
        return AppLovinSdkUtils.isValidString(strB) ? gh.a(str, Uri.parse(strB.replace("{CLCODE}", n())).buildUpon().appendQueryParameter(NativeAdImpl.QUERY_PARAM_VIDEO_PERCENT_VIEWED, Integer.toString(i)).appendQueryParameter("vid_ts", Long.toString(System.currentTimeMillis())).appendQueryParameter("uvs", Boolean.toString(z)).build().toString()) : "";
    }

    public boolean aa() {
        return by.a(this.a, "stop_video_player_after_poststitial_render", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
    }

    public boolean ab() {
        return by.a(this.a, "unhide_adview_on_render", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
    }

    public long ac() {
        long jA = by.a(this.a, "report_reward_duration", -1L, (AppLovinSdk) this.c);
        if (jA >= 0) {
            return TimeUnit.SECONDS.toMillis(jA);
        }
        return -1L;
    }

    public int ad() {
        return by.a(this.a, "report_reward_percent", -1, (AppLovinSdk) this.c);
    }

    public boolean ae() {
        return by.a(this.a, "report_reward_percent_include_close_delay", (Boolean) true, (AppLovinSdk) this.c).booleanValue();
    }

    public AtomicBoolean af() {
        return this.f;
    }

    public boolean ag() {
        return by.a(this.a, "render_poststitial_on_attach", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
    }

    public boolean ah() {
        return by.a(this.a, "playback_requires_user_action", (Boolean) true, (AppLovinSdk) this.c).booleanValue();
    }

    public boolean ai() {
        return by.a(this.a, "sanitize_webview", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
    }

    public String aj() {
        String strA = by.a(this.a, "base_url", "/", this.c);
        if ("null".equalsIgnoreCase(strA)) {
            return null;
        }
        return strA;
    }

    public boolean ak() {
        return by.a(this.a, "web_contents_debugging_enabled", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
    }

    public gi al() {
        JSONObject jSONObjectA = by.a(this.a, "web_view_settings", (JSONObject) null, this.c);
        if (jSONObjectA != null) {
            return new gi(jSONObjectA, this.c);
        }
        return null;
    }

    public List<String> am() {
        return ad.a(by.a(this.a, "wls", "", this.c));
    }

    public List<String> an() {
        return ad.a(by.a(this.a, "wlh", (String) null, this.c));
    }

    public boolean ao() {
        return by.a(this.a, "tvv", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
    }

    public Uri ap() {
        String strA = by.a(this.a, "mute_image", (String) null, this.c);
        if (!AppLovinSdkUtils.isValidString(strA)) {
            return null;
        }
        try {
            return Uri.parse(strA);
        } catch (Throwable th) {
            return null;
        }
    }

    public Uri aq() {
        String strA = by.a(this.a, "unmute_image", "", this.c);
        if (!AppLovinSdkUtils.isValidString(strA)) {
            return null;
        }
        try {
            return Uri.parse(strA);
        } catch (Throwable th) {
            return null;
        }
    }

    public String b(String str) {
        String strA = by.a(this.a, "click_tracking_url", "", this.c);
        return AppLovinSdkUtils.isValidString(strA) ? gh.a(str, strA.replace("{CLCODE}", n())) : "";
    }

    public void b(Uri uri) {
        try {
            synchronized (this.e) {
                this.a.put("mute_image", uri);
            }
        } catch (Throwable th) {
        }
    }

    public boolean b() {
        this.c.getLogger().e("DirectAd", "Attempting to invoke isVideoStream() from base ad class");
        return false;
    }

    public void c(Uri uri) {
        try {
            synchronized (this.e) {
                this.a.put("unmute_image", uri);
            }
        } catch (Throwable th) {
        }
    }

    public Uri d() {
        this.c.getLogger().e("DirectAd", "Attempting to invoke getVideoUri() from base ad class");
        return null;
    }

    @Override // com.applovin.impl.sdk.s
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.applovin.impl.sdk.s
    public /* bridge */ /* synthetic */ boolean f() {
        return super.f();
    }

    public Uri g() {
        this.c.getLogger().e("DirectAd", "Attempting to invoke getClickDestinationUri() from base ad class");
        return null;
    }

    @Override // com.applovin.impl.sdk.s, com.applovin.sdk.AppLovinAd
    public /* bridge */ /* synthetic */ long getAdIdNumber() {
        return super.getAdIdNumber();
    }

    @Override // com.applovin.impl.sdk.s, com.applovin.sdk.AppLovinAd
    public /* bridge */ /* synthetic */ String getAdValue(String str) {
        return super.getAdValue(str);
    }

    @Override // com.applovin.impl.sdk.s, com.applovin.sdk.AppLovinAd
    public /* bridge */ /* synthetic */ AppLovinAdSize getSize() {
        return super.getSize();
    }

    @Override // com.applovin.impl.sdk.s, com.applovin.sdk.AppLovinAd
    public /* bridge */ /* synthetic */ AppLovinAdType getType() {
        return super.getType();
    }

    @Override // com.applovin.impl.sdk.s, com.applovin.sdk.AppLovinAd
    public /* bridge */ /* synthetic */ String getZoneId() {
        return super.getZoneId();
    }

    @Override // com.applovin.impl.sdk.s
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.applovin.impl.sdk.s, com.applovin.sdk.AppLovinAd
    public /* bridge */ /* synthetic */ boolean isVideoAd() {
        return super.isVideoAd();
    }

    @Override // com.applovin.impl.sdk.s
    public /* bridge */ /* synthetic */ long l() {
        return super.l();
    }

    @Override // com.applovin.impl.sdk.s
    public /* bridge */ /* synthetic */ q m() {
        return super.m();
    }

    @Override // com.applovin.impl.sdk.s
    public /* bridge */ /* synthetic */ String n() {
        return super.n();
    }

    @Override // com.applovin.impl.sdk.s
    public /* bridge */ /* synthetic */ p t() {
        return super.t();
    }

    @Override // com.applovin.impl.sdk.s
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public at w() {
        String upperCase = by.a(this.a, "ad_target", at.a.toString(), this.c).toUpperCase(Locale.ENGLISH);
        if ("ACTIVITY_PORTRAIT".equalsIgnoreCase(upperCase)) {
            return at.b;
        }
        return "ACTIVITY_LANDSCAPE".equalsIgnoreCase(upperCase) ? at.c : at.a;
    }

    public float x() {
        return by.a(this.a, "close_delay", 0.0f, (AppLovinSdk) this.c);
    }

    public float y() {
        return by.a(this.a, "close_delay_graphic", a(getType(), x(), f()), this.c);
    }

    public com.applovin.impl.adview.al z() {
        int iA = by.a(this.a, "close_style", -1, (AppLovinSdk) this.c);
        return iA == -1 ? a(f()) : a(iA);
    }
}
