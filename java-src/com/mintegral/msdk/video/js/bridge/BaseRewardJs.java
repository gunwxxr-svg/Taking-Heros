package com.mintegral.msdk.video.js.bridge;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.mtgjscommon.windvane.WindVaneWebView;
import com.mintegral.msdk.mtgjscommon.windvane.g;
import com.mintegral.msdk.mtgjscommon.windvane.i;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class BaseRewardJs extends i implements IRewardBridge {
    protected IRewardBridge a;

    @Override // com.mintegral.msdk.mtgjscommon.windvane.i
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        boolean zIsInstance;
        super.initialize(context, windVaneWebView);
        try {
            zIsInstance = Class.forName("com.mintegral.msdk.video.js.a.b").isInstance(this.mContext);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            zIsInstance = false;
        }
        try {
            if (zIsInstance) {
                Class<?> cls = Class.forName("com.mintegral.msdk.video.js.bridge.BaseRewardJsH5");
                this.a = (IRewardBridge) cls.newInstance();
                cls.getMethod("initialize", Context.class, WindVaneWebView.class).invoke(this.a, context, windVaneWebView);
            } else if (windVaneWebView.getObject() != null && (windVaneWebView.getObject() instanceof IRewardBridge)) {
                this.a = (IRewardBridge) windVaneWebView.getObject();
            }
        } catch (Exception e2) {
            if (MIntegralConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IRewardBridge
    public void getEndScreenInfo(Object obj, String str) {
        try {
            h.d("JS-Reward-Brigde", "getEndScreenInfo");
            if (this.a != null) {
                this.a.getEndScreenInfo(obj, str);
            }
        } catch (Throwable th) {
            h.c("JS-Reward-Brigde", "getEndScreenInfo", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IRewardBridge
    public void install(Object obj, String str) {
        try {
            if (this.a != null) {
                this.a.install(obj, str);
            }
        } catch (Throwable th) {
            h.c("JS-Reward-Brigde", "install", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IRewardBridge
    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                this.a.toggleCloseBtn(obj, str);
            }
        } catch (Throwable th) {
            h.c("JS-Reward-Brigde", "toggleCloseBtn", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IRewardBridge
    public void triggerCloseBtn(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                this.a.triggerCloseBtn(obj, str);
            }
        } catch (Throwable th) {
            h.c("JS-Reward-Brigde", "triggerCloseBtn", th);
            g.a();
            g.a(obj, a());
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IRewardBridge
    public void setOrientation(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                this.a.setOrientation(obj, str);
            }
        } catch (Throwable th) {
            h.c("JS-Reward-Brigde", "setOrientation", th);
        }
    }

    private static String a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", -1);
            String string = jSONObject.toString();
            if (TextUtils.isEmpty(string)) {
                return "";
            }
            return Base64.encodeToString(string.getBytes(), 2);
        } catch (Throwable th) {
            h.d("JS-Reward-Brigde", "code to string is error");
            return "";
        }
    }
}
