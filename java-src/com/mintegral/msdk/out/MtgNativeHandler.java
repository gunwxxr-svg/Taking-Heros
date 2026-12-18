package com.mintegral.msdk.out;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.b.f;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.k;
import com.mintegral.msdk.base.utils.t;
import com.mintegral.msdk.mtgnative.c.b;
import com.mintegral.msdk.mtgnative.d.a;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MtgNativeHandler extends MtgCommonHandler {
    public static final int OPERATE_LOAD = 1;
    public static final int OPERATE_LOAD_FRAME = 2;
    public static final String TEMPLATE_ID = "id";
    public static final String TEMPLATE_NUM = "ad_num";
    private static final String g = null;
    private AdListenerProxy c;
    private NativeListener.NativeTrackingListener d;
    private a e;
    private List<NativeListener.Template> f;
    private com.mintegral.msdk.click.a h;
    private Context i;
    private Map<String, Object> j;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/out/MtgNativeHandler;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/MtgNativeHandler;-><clinit>()V");
            safedk_MtgNativeHandler_clinit_1b7b4d0778a61ca5da18eb0afdf8593d();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/MtgNativeHandler;-><clinit>()V");
        }
    }

    static void safedk_MtgNativeHandler_clinit_1b7b4d0778a61ca5da18eb0afdf8593d() {
        g = MtgNativeHandler.class.getName();
    }

    public void setMustBrowser(boolean z) {
        k.a = z;
    }

    public MtgNativeHandler(Context context) {
        this.c = new AdListenerProxy();
        this.i = context;
        if (com.mintegral.msdk.base.controller.a.d().i() == null && context != null) {
            com.mintegral.msdk.base.controller.a.d().a(context);
        }
    }

    public MtgNativeHandler(Map<String, Object> map, Context context) {
        super(map, context);
        this.c = new AdListenerProxy();
        this.i = context;
        this.j = map;
        if (com.mintegral.msdk.base.controller.a.d().i() == null && context != null) {
            com.mintegral.msdk.base.controller.a.d().a(context);
        }
        if (map != null) {
            try {
                if (map.containsKey(MIntegralConstans.PROPERTIES_UNIT_ID) && map.get(MIntegralConstans.PROPERTIES_UNIT_ID) != null && (map.get(MIntegralConstans.PROPERTIES_UNIT_ID) instanceof String) && map.containsKey(MIntegralConstans.NATIVE_VIDEO_WIDTH) && map.get(MIntegralConstans.NATIVE_VIDEO_WIDTH) != null && (map.get(MIntegralConstans.NATIVE_VIDEO_WIDTH) instanceof Integer) && map.containsKey(MIntegralConstans.NATIVE_VIDEO_HEIGHT) && map.get(MIntegralConstans.NATIVE_VIDEO_HEIGHT) != null) {
                    map.get(MIntegralConstans.NATIVE_VIDEO_HEIGHT);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static Map<String, Object> getNativeProperties(String str) {
        HashMap map = new HashMap();
        map.put(MIntegralConstans.PROPERTIES_UNIT_ID, str);
        map.put(MIntegralConstans.PLUGIN_NAME, new String[]{MIntegralConstans.PLUGIN_NATIVE});
        map.put(MIntegralConstans.PROPERTIES_LAYOUT_TYPE, 0);
        return map;
    }

    public void addTemplate(NativeListener.Template template) {
        if (template != null) {
            if (this.f == null) {
                this.f = new ArrayList();
            }
            this.f.add(template);
        }
    }

    public void handleResult(Campaign campaign, String str) {
        if (this.h == null) {
            String str2 = null;
            if (this.j != null) {
                str2 = (String) this.j.get(MIntegralConstans.PROPERTIES_UNIT_ID);
            }
            this.h = new com.mintegral.msdk.click.a(this.i, str2);
        }
        this.h.a(campaign, str);
    }

    public String buildTemplateString() {
        try {
            if (this.f != null && this.f.size() > 0) {
                StringBuffer stringBuffer = new StringBuffer();
                for (NativeListener.Template template : this.f) {
                    stringBuffer.append("{\"id\":").append(template.getId() + ",").append("\"ad_num\":").append(template.getAdNum() + "},");
                }
                return "[{$native_info}]".replace("{$native_info}", stringBuffer.subSequence(0, stringBuffer.lastIndexOf(",")));
            }
        } catch (Exception e) {
        }
        return null;
    }

    public static String getTemplateString(List<NativeListener.Template> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    StringBuffer stringBuffer = new StringBuffer();
                    for (NativeListener.Template template : list) {
                        stringBuffer.append("{\"id\":").append(template.getId() + ",").append("\"ad_num\":").append(template.getAdNum() + "},");
                    }
                    return "[{$native_info}]".replace("{$native_info}", stringBuffer.subSequence(0, stringBuffer.lastIndexOf(",")));
                }
            } catch (Exception e) {
            }
        }
        return null;
    }

    public static String parseKeyWordInfoListStr(List<KeyWordInfo> list) {
        if (list != null && list.size() > 0) {
            try {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < list.size(); i++) {
                    JSONObject jSONObject = new JSONObject();
                    KeyWordInfo keyWordInfo = list.get(i);
                    if (!TextUtils.isEmpty(keyWordInfo.getKeyWordPN()) && !TextUtils.isEmpty(keyWordInfo.getKeyWorkVN())) {
                        jSONObject.put(TtmlNode.TAG_P, keyWordInfo.getKeyWordPN());
                        jSONObject.put("v", keyWordInfo.getKeyWorkVN());
                        com.mintegral.msdk.base.controller.a aVarD = com.mintegral.msdk.base.controller.a.d();
                        if (aVarD != null) {
                            List<String> listM = aVarD.m();
                            if (listM != null) {
                                if (listM.contains(keyWordInfo.getKeyWordPN())) {
                                    jSONObject.put("i", 1);
                                } else {
                                    jSONObject.put("i", 0);
                                }
                            } else {
                                jSONObject.put("i", 2);
                            }
                        }
                        jSONArray.put(jSONObject);
                    }
                }
                return jSONArray.toString();
            } catch (Exception e) {
                e.printStackTrace();
                h.d(g, e.getMessage());
            }
        }
        return null;
    }

    @Override // com.mintegral.msdk.out.MtgCommonHandler
    public boolean load() {
        if (this.a != null && this.a.containsKey(MIntegralConstans.PROPERTIES_UNIT_ID)) {
            b();
            return true;
        }
        h.c("", "no unit id.");
        return true;
    }

    private boolean b() {
        if (this.a != null && this.a.containsKey(MIntegralConstans.PROPERTIES_UNIT_ID)) {
            if (this.f != null && this.f.size() > 0) {
                try {
                    this.a.put(MIntegralConstans.NATIVE_INFO, buildTemplateString());
                } catch (Exception e) {
                    h.c("com.mintegral.msdk", "MTGSDK set template error");
                }
            }
            try {
                this.a.put(MIntegralConstans.PROPERTIES_HANDLER_CONTROLLER, this);
                if (this.e == null) {
                    this.e = new a();
                    this.e.a(this.i, this.a);
                }
                this.e.a();
                return true;
            } catch (Exception e2) {
                e2.printStackTrace();
                return true;
            }
        }
        h.c("", "no unit id.");
        return true;
    }

    public boolean loadFrame() {
        if (this.a != null && this.a.containsKey(MIntegralConstans.PROPERTIES_UNIT_ID)) {
            c();
            return true;
        }
        h.c("", "no unit id.");
        return true;
    }

    private boolean c() {
        if (this.f != null && this.f.size() > 0) {
            try {
                this.a.put(MIntegralConstans.NATIVE_INFO, buildTemplateString());
            } catch (Exception e) {
                h.c("com.mintegral.msdk", "MTGSDK set template error");
            }
        }
        try {
            this.a.put(MIntegralConstans.PROPERTIES_HANDLER_CONTROLLER, this);
            if (this.e == null) {
                this.e = new a();
                this.e.a(this.i, this.a);
            }
            this.e.b();
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return true;
        }
    }

    public void registerView(View view, Campaign campaign) {
        if (this.e == null) {
            this.e = new a();
            if (this.a != null) {
                this.a.put(MIntegralConstans.PROPERTIES_HANDLER_CONTROLLER, this);
            }
            this.e.a(this.i, this.a);
        }
        this.e.a(view, campaign);
    }

    public void registerView(View view, List<View> list, Campaign campaign) throws ClassNotFoundException {
        if (this.e == null) {
            this.e = new a();
            if (this.a != null) {
                this.a.put(MIntegralConstans.PROPERTIES_HANDLER_CONTROLLER, this);
            }
            this.e.a(this.i, this.a);
        }
        this.e.a(view, list, campaign);
    }

    public void unregisterView(View view, Campaign campaign) throws ClassNotFoundException {
        if (this.e == null) {
            this.e = new a();
            if (this.a != null) {
                this.a.put(MIntegralConstans.PROPERTIES_HANDLER_CONTROLLER, this);
            }
            this.e.a(this.i, this.a);
        }
        this.e.b(view, campaign);
    }

    public void unregisterView(View view, List<View> list, Campaign campaign) throws ClassNotFoundException {
        if (this.e == null) {
            this.e = new a();
            if (this.a != null) {
                this.a.put(MIntegralConstans.PROPERTIES_HANDLER_CONTROLLER, this);
            }
            this.e.a(this.i, this.a);
        }
        this.e.b(view, list, campaign);
    }

    @Override // com.mintegral.msdk.out.MtgCommonHandler
    public void release() {
        if (this.e != null) {
            this.e.c();
        }
    }

    public AdListenerProxy getAdListener() {
        return this.c;
    }

    public void setAdListener(NativeListener.NativeAdListener nativeAdListener) {
        this.c = new AdListenerProxy(nativeAdListener);
    }

    public NativeListener.NativeTrackingListener getTrackingListener() {
        return this.d;
    }

    public void setTrackingListener(NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.d = nativeTrackingListener;
    }

    public static class AdListenerProxy implements NativeListener.NativeAdListener {
        private NativeListener.NativeAdListener a;
        private boolean b = false;

        public AdListenerProxy() {
        }

        public AdListenerProxy(NativeListener.NativeAdListener nativeAdListener) {
            this.a = nativeAdListener;
        }

        public boolean isLoaded() {
            return this.b;
        }

        public void startLoading() {
            this.b = true;
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeAdListener
        public void onAdLoaded(List<Campaign> list, int i) {
            this.b = false;
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
            if (this.a != null) {
                if (copyOnWriteArrayList.size() > 0) {
                    this.a.onAdLoaded(copyOnWriteArrayList, i);
                } else {
                    this.a.onAdLoaded(list, i);
                }
            }
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeAdListener
        public void onAdLoadError(String str) {
            this.b = false;
            h.a(MtgNativeHandler.g, "onAdLoadError,message:" + str);
            if (this.a != null) {
                this.a.onAdLoadError(str);
            }
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeAdListener
        public void onAdClick(Campaign campaign) {
            h.a(MtgNativeHandler.g, "onAdClick,campaign:" + campaign);
            if (this.a != null) {
                this.a.onAdClick(campaign);
            }
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeAdListener
        public void onAdFramesLoaded(List<Frame> list) {
            if (this.a != null) {
                this.a.onAdFramesLoaded(list);
            }
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeAdListener
        public void onLoggingImpression(int i) {
            h.a(MtgNativeHandler.g, "onLoggingImpression,adsourceType:" + i);
            if (this.a != null) {
                this.a.onLoggingImpression(i);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class KeyWordInfo {
        String a;
        String b;

        public String getKeyWordPN() {
            return this.a;
        }

        public void setKeyWordPN(String str) {
            this.a = str;
        }

        public String getKeyWorkVN() {
            return this.b;
        }

        public void setKeyWorkVN(String str) {
            this.b = str;
        }

        public KeyWordInfo(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    public void clearVideoCache() {
        try {
            if (this.e != null) {
                try {
                    b.b();
                } catch (Exception e) {
                    h.d("NativeProvider", "clear cache failed");
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void clearCacheByUnitid(String str) {
        try {
            if (!t.a(str)) {
                f.a(i.a(com.mintegral.msdk.base.controller.a.d().i())).b(str);
                com.mintegral.msdk.mtgnative.a.f.a(3).a(str);
                com.mintegral.msdk.mtgnative.a.f.a(6).a(str);
                com.mintegral.msdk.mtgnative.a.f.a(7).a(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
