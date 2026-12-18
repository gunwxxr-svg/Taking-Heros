package com.mintegral.msdk.video.js.bridge;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.mtgjscommon.windvane.WindVaneWebView;
import com.mintegral.msdk.mtgjscommon.windvane.g;
import com.mintegral.msdk.video.js.a.b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class BaseRewardJsH5 implements IRewardBridge {
    protected b a;

    /* JADX WARN: Multi-variable type inference failed */
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        if (context instanceof b) {
            this.a = (b) context;
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IRewardBridge
    public void getEndScreenInfo(Object obj, String str) {
        String strEncodeToString;
        try {
            if (this.a != null) {
                h.a("JS-Reward-Brigde", "getEndScreenInfo");
                String strA = this.a.getIJSRewardVideoV1().a();
                if (!TextUtils.isEmpty(strA)) {
                    strEncodeToString = Base64.encodeToString(strA.getBytes(), 2);
                } else {
                    strEncodeToString = "";
                }
                g.a();
                g.a(obj, strEncodeToString);
            }
        } catch (Throwable th) {
            h.c("JS-Reward-Brigde", "getEndScreenInfo", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IRewardBridge
    public void install(Object obj, String str) {
        try {
            if (this.a != null) {
                h.a("JS-Reward-Brigde", "install:" + str);
                if (this.a.getJSContainerModule().endCardShowing()) {
                    this.a.getJSCommon().b(3, str);
                } else {
                    this.a.getJSCommon().b(1, str);
                }
            }
        } catch (Throwable th) {
            h.c("JS-Reward-Brigde", "install", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IRewardBridge
    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                int iOptInt = new JSONObject(str).optInt("state");
                h.a("JS-Reward-Brigde", "toggleCloseBtn,state:" + str);
                this.a.getIJSRewardVideoV1().toggleCloseBtn(iOptInt);
            }
        } catch (Throwable th) {
            h.c("JS-Reward-Brigde", "toggleCloseBtn", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IRewardBridge
    public void triggerCloseBtn(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                this.a.getIJSRewardVideoV1().a(new JSONObject(str).optString("state"));
                h.a("JS-Reward-Brigde", "triggerCloseBtn,state:" + str);
                g.a();
                g.a(obj, a(0));
            }
        } catch (Throwable th) {
            h.c("JS-Reward-Brigde", "triggerCloseBtn", th);
            g.a();
            g.a(obj, a(-1));
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IRewardBridge
    public void setOrientation(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                String strOptString = new JSONObject(str).optString("state");
                h.a("JS-Reward-Brigde", "setOrientation,state:" + str);
                this.a.getIJSRewardVideoV1().b(strOptString);
            }
        } catch (Throwable th) {
            h.c("JS-Reward-Brigde", "setOrientation", th);
        }
    }

    private static String a(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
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
