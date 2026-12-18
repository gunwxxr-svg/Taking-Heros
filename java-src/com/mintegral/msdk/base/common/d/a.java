package com.mintegral.msdk.base.common.d;

import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.text.TextUtils;
import com.facebook.ads.AudienceNetworkActivity;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.b.q;
import com.mintegral.msdk.base.b.s;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.entity.l;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.mintegral.msdk.base.utils.c;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.out.Campaign;
import com.mintegral.msdk.out.Frame;
import com.mintegral.msdk.out.MTGConfiguration;
import com.mintegral.msdk.rover.e;
import com.mintegral.msdk.rover.f;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.File;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ReportController.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static final String a = null;
    private Context b;
    private int c;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/d/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/d/a;-><clinit>()V");
            safedk_a_clinit_71c1186495b0ecd15f2a26aea1879002();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/d/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_71c1186495b0ecd15f2a26aea1879002() {
        a = a.class.getSimpleName();
    }

    public a(Context context, int i) {
        this.c = 0;
        this.b = context;
        this.c = i;
    }

    public a(Context context) {
        this.c = 0;
        this.b = context;
    }

    public final void a(int i, String str) {
        new com.mintegral.msdk.base.common.d.c.a(this.b, 0).b(com.mintegral.msdk.base.common.a.f, b.a("event", b.a((Campaign) null, i, "request"), this.b, str), new com.mintegral.msdk.base.common.d.c.b() { // from class: com.mintegral.msdk.base.common.d.a.1
            @Override // com.mintegral.msdk.base.common.d.c.b
            public final void a(String str2) {
                h.b(a.a, "report success");
            }

            @Override // com.mintegral.msdk.base.common.d.c.b
            public final void b(String str2) {
            }
        });
    }

    public final void a(Campaign campaign, String str) {
        new com.mintegral.msdk.base.common.d.c.a(this.b, 0).b(com.mintegral.msdk.base.common.a.f, b.a("event", b.a(campaign, 6, "click"), this.b, str), new com.mintegral.msdk.base.common.d.c.b() { // from class: com.mintegral.msdk.base.common.d.a.7
            @Override // com.mintegral.msdk.base.common.d.c.b
            public final void a(String str2) {
                h.b(a.a, "report success");
            }

            @Override // com.mintegral.msdk.base.common.d.c.b
            public final void b(String str2) {
            }
        });
    }

    public final void a(Campaign campaign, int i, String str) {
        new com.mintegral.msdk.base.common.d.c.a(this.b, 0).b(com.mintegral.msdk.base.common.a.f, b.a("event", b.a(campaign, i, "impression"), this.b, str), new com.mintegral.msdk.base.common.d.c.b() { // from class: com.mintegral.msdk.base.common.d.a.8
            @Override // com.mintegral.msdk.base.common.d.c.b
            public final void a(String str2) {
                h.b(a.a, "report success");
            }

            @Override // com.mintegral.msdk.base.common.d.c.b
            public final void b(String str2) {
            }
        });
    }

    public final void a(final l lVar, final Boolean bool) {
        if (lVar != null) {
            if (lVar.c().equals(Values.GET)) {
                com.mintegral.msdk.base.common.d.c.a aVar = new com.mintegral.msdk.base.common.d.c.a(this.b, this.c);
                aVar.c();
                aVar.a(lVar.b(), (com.mintegral.msdk.base.common.net.l) null, new com.mintegral.msdk.base.common.d.c.b() { // from class: com.mintegral.msdk.base.common.d.a.9
                    @Override // com.mintegral.msdk.base.common.d.c.b
                    public final void a(String str) {
                        h.b(a.a, "report success");
                        q.a(i.a(a.this.b)).a(lVar.b());
                        if (bool.booleanValue() && q.a(i.a(a.this.b)).d() > 20) {
                            com.mintegral.msdk.base.controller.b.a().b();
                        }
                    }

                    @Override // com.mintegral.msdk.base.common.d.c.b
                    public final void b(String str) {
                    }
                });
            } else if (lVar.c().equals(Values.POST)) {
                com.mintegral.msdk.base.common.d.c.a aVar2 = new com.mintegral.msdk.base.common.d.c.a(this.b, this.c);
                aVar2.c();
                if (!TextUtils.isEmpty(lVar.d())) {
                    aVar2.b(lVar.b(), b.a(lVar.d(), this.b, lVar.a()), new com.mintegral.msdk.base.common.d.c.b() { // from class: com.mintegral.msdk.base.common.d.a.10
                        @Override // com.mintegral.msdk.base.common.d.c.b
                        public final void a(String str) {
                            h.b(a.a, "report success");
                            q.a(i.a(a.this.b)).a(lVar.d(), lVar.b());
                            if (bool.booleanValue() && q.a(i.a(a.this.b)).d() > 20) {
                                com.mintegral.msdk.base.controller.b.a().b();
                            }
                        }

                        @Override // com.mintegral.msdk.base.common.d.c.b
                        public final void b(String str) {
                        }
                    });
                }
            }
        }
    }

    public final void a(final l lVar) {
        com.mintegral.msdk.base.common.d.c.a aVar = new com.mintegral.msdk.base.common.d.c.a(this.b, this.c);
        aVar.c();
        aVar.b(com.mintegral.msdk.base.common.a.f, b.a(this.b, lVar), new com.mintegral.msdk.base.common.d.c.b() { // from class: com.mintegral.msdk.base.common.d.a.11
            @Override // com.mintegral.msdk.base.common.d.c.b
            public final void a(String str) {
                h.b(a.a, "report success");
                try {
                    if (lVar != null) {
                        s.a(i.a(a.this.b)).a(String.valueOf(lVar.e()));
                    }
                } catch (Exception e) {
                }
            }

            @Override // com.mintegral.msdk.base.common.d.c.b
            public final void b(String str) {
            }
        });
    }

    public final void a(String str) {
        c(str);
    }

    private void c(String str) {
        try {
            com.mintegral.msdk.base.common.d.c.a aVar = new com.mintegral.msdk.base.common.d.c.a(this.b, this.c);
            aVar.c();
            aVar.b(com.mintegral.msdk.base.common.a.f, b.a(str, this.b, ""), new com.mintegral.msdk.base.common.d.c.b() { // from class: com.mintegral.msdk.base.common.d.a.12
                @Override // com.mintegral.msdk.base.common.d.c.b
                public final void a(String str2) {
                    h.b(a.a, "reportPB success data:" + str2);
                }

                @Override // com.mintegral.msdk.base.common.d.c.b
                public final void b(String str2) {
                    h.b(a.a, "reportPB onFailed msg:" + str2);
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void b(String str) {
        c(str);
    }

    public final void a(String str, String str2, String str3, String str4) {
        try {
            com.mintegral.msdk.base.common.d.c.a aVar = new com.mintegral.msdk.base.common.d.c.a(this.b, this.c);
            aVar.c();
            aVar.b(com.mintegral.msdk.base.common.a.f, b.a("click_type=" + URLEncoder.encode(str, AudienceNetworkActivity.WEBVIEW_ENCODING) + "&cid=" + URLEncoder.encode(str2, AudienceNetworkActivity.WEBVIEW_ENCODING) + "&unit_id=" + URLEncoder.encode(str3, AudienceNetworkActivity.WEBVIEW_ENCODING) + "&key=" + URLEncoder.encode("2000027", AudienceNetworkActivity.WEBVIEW_ENCODING) + "&http_url=" + URLEncoder.encode(str4, AudienceNetworkActivity.WEBVIEW_ENCODING), this.b, str3), new com.mintegral.msdk.base.common.d.c.b() { // from class: com.mintegral.msdk.base.common.d.a.2
                @Override // com.mintegral.msdk.base.common.d.c.b
                public final void a(String str5) {
                    h.a("", "SSL REPORT SUCCESS");
                }

                @Override // com.mintegral.msdk.base.common.d.c.b
                public final void b(String str5) {
                    h.a("", "SSL REPORT FAILED");
                }
            });
        } catch (Exception e) {
            h.d(a, "ssl  error report failed");
        }
    }

    public final void a(String str, final File file) {
        com.mintegral.msdk.base.common.d.c.a aVar = new com.mintegral.msdk.base.common.d.c.a(this.b, this.c);
        aVar.c();
        aVar.b(com.mintegral.msdk.base.common.a.f, b.a(this.b, str), new com.mintegral.msdk.base.common.d.c.b() { // from class: com.mintegral.msdk.base.common.d.a.3
            @Override // com.mintegral.msdk.base.common.d.c.b
            public final void a(String str2) {
                h.b(a.a, "report success exception");
                if (file != null) {
                    MintegralFilesBridge.fileDelete(file);
                }
            }

            @Override // com.mintegral.msdk.base.common.d.c.b
            public final void b(String str2) {
                h.b(a.a, "report failed exception");
            }
        });
    }

    public final void a(final String str, String str2, String str3, Frame frame) {
        com.mintegral.msdk.base.common.d.c.a aVar = new com.mintegral.msdk.base.common.d.c.a(this.b, this.c);
        aVar.c();
        com.mintegral.msdk.base.common.net.l lVarA = b.a(str2, this.b, str3);
        if (frame != null) {
            lVarA.a("session_id", frame.getSessionId());
            lVarA.a("parent_session_id", frame.getParentSessionId());
        }
        aVar.b(com.mintegral.msdk.base.common.a.f, lVarA, new com.mintegral.msdk.base.common.d.c.b() { // from class: com.mintegral.msdk.base.common.d.a.4
            @Override // com.mintegral.msdk.base.common.d.c.b
            public final void a(String str4) {
                h.b(a.a, "report success");
                if (!"net_time_stats".equals(str)) {
                    if ("click_duration".equals(str)) {
                        com.mintegral.msdk.base.controller.b.a().b();
                    } else if ("load_duration".equals(str)) {
                        com.mintegral.msdk.base.controller.b.a().b();
                        com.mintegral.msdk.base.controller.b.a().b();
                    }
                }
            }

            @Override // com.mintegral.msdk.base.common.d.c.b
            public final void b(String str4) {
                h.b(a.a, "report success");
            }
        });
    }

    public final void a(com.mintegral.msdk.base.entity.a aVar, String str) {
        com.mintegral.msdk.base.common.d.c.a aVar2 = new com.mintegral.msdk.base.common.d.c.a(this.b, this.c);
        aVar2.c();
        StringBuilder sb = new StringBuilder();
        String strK = aVar.k();
        if (!TextUtils.isEmpty(strK)) {
            byte[] bytes = strK.getBytes();
            if (aVar.k().getBytes().length > 200) {
                byte[] bArr = new byte[200];
                for (int i = 0; i < 200; i++) {
                    bArr[i] = bytes[i];
                }
                strK = new String(bArr);
            }
        }
        com.mintegral.msdk.base.controller.authoritycontroller.a.a();
        if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
            sb.append("rid=" + aVar.n()).append("&network_type=" + aVar.a()).append("&network_str=" + aVar.b()).append("&click_type=" + aVar.g()).append("&type=" + aVar.j()).append("&cid=" + aVar.l()).append("&click_duration=" + aVar.m()).append("&key=2000012").append("&unit_id=" + aVar.c()).append("&last_url=" + strK).append("&code=" + aVar.i()).append("&exception=" + aVar.h()).append("&landing_type=" + aVar.d()).append("&link_type=" + aVar.e()).append("&unit_id=" + aVar.c()).append("&last_url=" + strK).append("&click_time=" + aVar.f() + "\n");
        } else {
            sb.append("rid=" + aVar.n()).append("&click_type=" + aVar.g()).append("&type=" + aVar.j()).append("&cid=" + aVar.l()).append("&click_duration=" + aVar.m()).append("&key=2000012").append("&unit_id=" + aVar.c()).append("&last_url=" + strK).append("&code=" + aVar.i()).append("&exception=" + aVar.h()).append("&landing_type=" + aVar.d()).append("&link_type=" + aVar.e()).append("&unit_id=" + aVar.c()).append("&last_url=" + strK).append("&click_time=" + aVar.f() + "\n");
        }
        String string = sb.toString();
        if (!TextUtils.isEmpty(string)) {
            aVar2.b(com.mintegral.msdk.base.common.a.f, b.a(string, this.b, str), new com.mintegral.msdk.base.common.d.c.b() { // from class: com.mintegral.msdk.base.common.d.a.5
                @Override // com.mintegral.msdk.base.common.d.c.b
                public final void a(String str2) {
                    h.b(a.a, "report success");
                }

                @Override // com.mintegral.msdk.base.common.d.c.b
                public final void b(String str2) {
                }
            });
        }
    }

    public static List<String> a(CampaignEx campaignEx) {
        ArrayList arrayList = new ArrayList();
        if (campaignEx == null) {
            return arrayList;
        }
        String ad_url_list = campaignEx.getAd_url_list();
        if (TextUtils.isEmpty(ad_url_list)) {
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONArray(ad_url_list);
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= jSONArray.length()) {
                    break;
                }
                arrayList.add((String) jSONArray.get(i2));
                i = i2 + 1;
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public final void a(CampaignEx campaignEx, List<e> list, f fVar) {
        com.mintegral.msdk.base.common.d.c.a aVar = new com.mintegral.msdk.base.common.d.c.a(this.b, this.c);
        aVar.c();
        aVar.b(com.mintegral.msdk.rover.a.b + b(), b.a(campaignEx, list), fVar);
    }

    private String b() {
        Location locationH;
        StringBuffer stringBuffer = new StringBuffer("?");
        stringBuffer.append("platform=").append(URLEncoder.encode("1")).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("os_version=").append(URLEncoder.encode(Build.VERSION.RELEASE)).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("package_name=").append(URLEncoder.encode(c.l(this.b))).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("app_version_name=").append(URLEncoder.encode(c.i(this.b))).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("app_version_code=").append(URLEncoder.encode(new StringBuilder().append(c.h(this.b)).toString())).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("screen_size=").append(URLEncoder.encode(c.j(this.b) + "x" + c.k(this.b))).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("orientation=").append(URLEncoder.encode(new StringBuilder().append(c.f(this.b)).toString())).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("gaid=").append(URLEncoder.encode(c.k())).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("brand=").append(URLEncoder.encode(c.e())).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("mnc=").append(URLEncoder.encode(c.b())).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("mcc=").append(URLEncoder.encode(c.a())).append(Constants.RequestParameters.AMPERSAND);
        int iN = c.n(this.b);
        stringBuffer.append("network_type=").append(URLEncoder.encode(String.valueOf(iN))).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("network_str").append(URLEncoder.encode(c.a(this.b, iN))).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("language=").append(URLEncoder.encode(c.e(this.b))).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("timezone=").append(URLEncoder.encode(c.h())).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("useragent=").append(URLEncoder.encode(c.f())).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("sdk_version=").append(URLEncoder.encode(MTGConfiguration.SDK_VERSION)).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("gp_version=").append(URLEncoder.encode(c.o(this.b))).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("sign=").append(URLEncoder.encode(CommonMD5.getMD5(com.mintegral.msdk.base.controller.a.d().k() + com.mintegral.msdk.base.controller.a.d().l()))).append(Constants.RequestParameters.AMPERSAND);
        stringBuffer.append("app_id=").append(URLEncoder.encode(com.mintegral.msdk.base.controller.a.d().k())).append(Constants.RequestParameters.AMPERSAND);
        com.mintegral.msdk.b.b.a();
        com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
        if (aVarB != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (aVarB.am() == 1) {
                    if (c.b(this.b) != null) {
                        jSONObject.put("imei", c.b(this.b));
                    }
                    if (c.g(this.b) != null) {
                        jSONObject.put("mac", c.g(this.b));
                    }
                }
                if (aVarB.ao() == 1 && c.c(this.b) != null) {
                    jSONObject.put("android_id", c.c(this.b));
                }
                if (aVarB.aH() == 1 && (locationH = com.mintegral.msdk.base.controller.a.d().h()) != null) {
                    String string = new StringBuilder().append(locationH.getLatitude()).toString();
                    String string2 = new StringBuilder().append(locationH.getLongitude()).toString();
                    String string3 = new StringBuilder().append(locationH.getTime()).toString();
                    String string4 = new StringBuilder().append(locationH.getAccuracy()).toString();
                    String provider = locationH.getProvider();
                    jSONObject.put(com.appnext.base.b.i.ki, string);
                    jSONObject.put("lng", string2);
                    jSONObject.put("gpst", string3);
                    jSONObject.put("gps_accuracy", string4);
                    jSONObject.put("gps_type", provider);
                }
                if (!TextUtils.isEmpty(jSONObject.toString())) {
                    String strB = com.mintegral.msdk.base.utils.a.b(jSONObject.toString());
                    if (!TextUtils.isEmpty(strB)) {
                        stringBuffer.append("dvi=").append(strB).append(Constants.RequestParameters.AMPERSAND);
                    } else {
                        stringBuffer.append("dvi=&");
                    }
                } else {
                    stringBuffer.append("dvi=&");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            stringBuffer.append("dvi=&");
        }
        stringBuffer.append("unit_id=0");
        return stringBuffer.toString();
    }

    public final void a() {
        try {
            if (b.a()) {
                com.mintegral.msdk.base.common.d.c.a aVar = new com.mintegral.msdk.base.common.d.c.a(this.b);
                aVar.c();
                String strK = com.mintegral.msdk.base.controller.a.d().k();
                com.mintegral.msdk.b.b.a();
                com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(strK);
                if (aVarB == null) {
                    com.mintegral.msdk.b.b.a();
                    aVarB = com.mintegral.msdk.b.b.b();
                }
                String str = "key=2000053&Appid=" + strK + "&uptips2=" + aVarB.l() + "&info_status=" + com.mintegral.msdk.base.controller.authoritycontroller.a.a().d() + "&iseu=" + aVarB.o();
                String strK2 = c.k();
                if (!TextUtils.isEmpty(strK2)) {
                    str = str + "&gaid=" + strK2;
                }
                h.a(a, "reportPrivateAuthorityStatus  data:" + str);
                aVar.b(com.mintegral.msdk.base.common.a.f, b.a(str, this.b, ""), new com.mintegral.msdk.base.common.d.c.b() { // from class: com.mintegral.msdk.base.common.d.a.6
                    @Override // com.mintegral.msdk.base.common.d.c.b
                    public final void a(String str2) {
                        h.a("", "PrivateAuthorityStatus onSuccess ");
                    }

                    @Override // com.mintegral.msdk.base.common.d.c.b
                    public final void b(String str2) {
                        h.a("", "PrivateAuthorityStatus onFailed:" + str2);
                    }
                });
                b.b();
            }
        } catch (Throwable th) {
            h.d(a, "PrivateAuthorityStatus onFailed");
        }
    }
}
