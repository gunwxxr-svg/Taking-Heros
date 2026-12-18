package com.mintegral.msdk.video.js.b;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.b.u;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.entity.n;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSCommon.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends b {
    private Activity g;
    private CampaignEx h;
    private int i;

    public h(Activity activity, CampaignEx campaignEx) {
        this.g = activity;
        this.h = campaignEx;
    }

    public final int g() {
        return this.i;
    }

    public final void b(int i) {
        this.i = i;
    }

    @Override // com.mintegral.msdk.video.js.b.b, com.mintegral.msdk.video.js.b
    public final String c() {
        JSONObject jSONObject = new JSONObject();
        a aVar = new a(com.mintegral.msdk.base.controller.a.d().i());
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("playVideoMute", this.f);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put("device", aVar.a());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(CampaignEx.campaignToJsonObject(this.h));
            jSONObject.put("campaignList", jSONArray);
            String strK = null;
            if (this.c != null) {
                strK = this.c.K();
            }
            if (!TextUtils.isEmpty(strK)) {
                jSONObject.put("unitSetting", new JSONObject(strK));
            }
            this.e.a();
            this.a = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject.toString();
    }

    @Override // com.mintegral.msdk.video.js.b.b, com.mintegral.msdk.video.js.c
    public final void b(int i, String str) {
        super.b(i, str);
        try {
            switch (i) {
                case 1:
                    this.e.b();
                    h().a(this.e);
                    h().b(this.h);
                    com.mintegral.msdk.video.module.b.a.d(com.mintegral.msdk.base.controller.a.d().i(), this.h);
                    break;
                case 3:
                    if (this.c.k() == -1) {
                        a(new b.C0128b(this, this.e));
                    }
                    b(1, str);
                    break;
            }
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c("js", th.getMessage(), th);
        }
    }

    @Override // com.mintegral.msdk.video.js.b.b, com.mintegral.msdk.video.js.c
    public final void c(int i, String str) {
        super.c(i, str);
        try {
            this.e.a(i, str);
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c("js", th.getMessage(), th);
        }
    }

    @Override // com.mintegral.msdk.video.js.b.b, com.mintegral.msdk.video.js.b
    public final void a(int i, String str) {
        super.a(i, str);
        switch (i) {
            case 2:
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String strOptString = jSONObject.optString("event", "event");
                    String strOptString2 = jSONObject.optString("template", "-1");
                    String strOptString3 = jSONObject.optString(TtmlNode.TAG_LAYOUT, "-1");
                    String strOptString4 = jSONObject.optString(MIntegralConstans.PROPERTIES_UNIT_ID, this.b);
                    int iN = com.mintegral.msdk.base.utils.c.n(this.g.getApplication());
                    u.a(com.mintegral.msdk.base.b.i.a(this.g.getApplication())).a(new n("2000039", strOptString, strOptString2, strOptString3, strOptString4, this.h.getId(), iN, com.mintegral.msdk.base.utils.c.a(this.g.getApplication(), iN)));
                } catch (Throwable th) {
                    com.mintegral.msdk.base.utils.h.c("js", th.getMessage(), th);
                    return;
                }
                break;
        }
    }

    @Override // com.mintegral.msdk.video.js.b.b, com.mintegral.msdk.video.js.b
    public final void f() {
        super.f();
        if (this.e != null) {
            this.e.c();
        }
    }

    @Override // com.mintegral.msdk.video.js.b.b, com.mintegral.msdk.video.js.b
    public final void d() {
        super.d();
        try {
            this.g.finish();
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c("js", th.getMessage(), th);
        }
    }

    private com.mintegral.msdk.click.a h() {
        if (this.d == null) {
            this.d = new com.mintegral.msdk.click.a(this.g.getApplicationContext(), this.b);
        }
        return this.d;
    }

    /* JADX INFO: compiled from: JSCommon.java */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class a {
        public String d;
        public String e;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;
        public String m;
        public String n;
        public String c = "android";
        public String a = com.mintegral.msdk.base.utils.c.d();
        public String b = com.mintegral.msdk.base.utils.c.i();
        public String f = com.mintegral.msdk.base.utils.c.k();

        public a(Context context) {
            this.d = com.mintegral.msdk.base.utils.c.b(context);
            this.e = com.mintegral.msdk.base.utils.c.c(context);
            int iN = com.mintegral.msdk.base.utils.c.n(context);
            this.g = String.valueOf(iN);
            this.h = com.mintegral.msdk.base.utils.c.a(context, iN);
            this.i = com.mintegral.msdk.base.utils.c.m(context);
            this.j = com.mintegral.msdk.base.controller.a.d().l();
            this.k = com.mintegral.msdk.base.controller.a.d().k();
            this.l = new StringBuilder().append(com.mintegral.msdk.base.utils.l.i(context)).toString();
            this.m = new StringBuilder().append(com.mintegral.msdk.base.utils.l.h(context)).toString();
            if (context.getResources().getConfiguration().orientation == 2) {
                this.n = "landscape";
            } else {
                this.n = "portrait";
            }
        }

        public final JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("device", this.a);
                    jSONObject.put("system_version", this.b);
                    jSONObject.put("network_type", this.g);
                    jSONObject.put("network_type_str", this.h);
                    jSONObject.put("device_ua", this.i);
                }
                jSONObject.put("plantform", this.c);
                com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITYIMEIMAC)) {
                    jSONObject.put("device_imei", this.d);
                }
                com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_ANDROID_ID)) {
                    jSONObject.put("android_id", this.e);
                }
                com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_DEVICE_ID)) {
                    jSONObject.put("google_ad_id", this.f);
                }
                jSONObject.put("appkey", this.j);
                jSONObject.put("appId", this.k);
                jSONObject.put("screen_width", this.l);
                jSONObject.put("screen_height", this.m);
                jSONObject.put("orientation", this.n);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return jSONObject;
        }
    }
}
