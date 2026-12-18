package com.mintegral.msdk.video.js.bridge;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.mtgjscommon.windvane.WindVaneWebView;
import com.mintegral.msdk.mtgjscommon.windvane.a;
import com.mintegral.msdk.mtgjscommon.windvane.g;
import com.mintegral.msdk.mtgjscommon.windvane.i;
import com.mintegral.msdk.video.js.a.b;
import com.my.target.m;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class BaseVideoBridge extends i implements IVideoBridge {
    protected b a;

    @Override // com.mintegral.msdk.mtgjscommon.windvane.i
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        super.initialize(context, windVaneWebView);
        if (this.mContext instanceof b) {
            this.a = (b) this.mContext;
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IVideoBridge
    public void init(Object obj, String str) {
        h.b("JS-Video-Brigde", m.at);
        try {
            if (this.a != null) {
                String strC = this.a.getJSCommon().c();
                if (!TextUtils.isEmpty(strC)) {
                    strC = Base64.encodeToString(strC.getBytes(), 2);
                }
                g.a();
                g.a(obj, strC);
                this.a.getJSCommon().b();
                return;
            }
            if (obj != null) {
                a aVar = (a) obj;
                if (aVar.a.getObject() instanceof com.mintegral.msdk.video.js.b.h) {
                    String strEncodeToString = Base64.encodeToString(((com.mintegral.msdk.video.js.b.h) aVar.a.getObject()).c().getBytes(), 2);
                    g.a();
                    g.a(obj, strEncodeToString);
                }
            }
        } catch (Throwable th) {
            h.c("JS-Video-Brigde", "init error", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IVideoBridge
    public void click(Object obj, String str) {
        h.b("JS-Video-Brigde", "install");
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                this.a.getJSCommon().b(jSONObject.optInt("type"), jSONObject.optString("pt"));
            }
        } catch (Throwable th) {
            h.c("JS-Video-Brigde", "install error", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IVideoBridge
    public void statistics(Object obj, String str) {
        h.b("JS-Video-Brigde", "statistics,params:" + str);
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                this.a.getJSCommon().a(jSONObject.optInt("type"), jSONObject.optString("data"));
            }
        } catch (Throwable th) {
            h.c("JS-Video-Brigde", "statistics error", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IVideoBridge
    public void triggerCloseBtn(Object obj, String str) {
        h.b("JS-Video-Brigde", "triggerCloseBtn");
        try {
            if (this.a != null && !TextUtils.isEmpty(str) && new JSONObject(str).optString("state").equals("click")) {
                this.a.getJSVideoModule().closeVideoOperate(1, -1);
                g.a();
                g.a(obj, a(0));
            }
        } catch (Throwable th) {
            h.c("JS-Video-Brigde", "triggerCloseBtn error", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IVideoBridge
    public void showVideoLocation(Object obj, String str) {
        h.b("Test", "showVideoLocation in basevideobridge ff = " + (this.a != null));
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("margin_top", 0);
                int iOptInt2 = jSONObject.optInt("margin_left", 0);
                int iOptInt3 = jSONObject.optInt("view_width", 0);
                int iOptInt4 = jSONObject.optInt("view_height", 0);
                h.b("JS-Video-Brigde", "showVideoLocation,margin_top:" + iOptInt + ",marginLeft:" + iOptInt2 + ",viewWidth:" + iOptInt3 + ",viewHeight:" + iOptInt4);
                this.a.getJSVideoModule().showVideoLocation(iOptInt, iOptInt2, iOptInt3, iOptInt4);
                this.a.getJSCommon().f();
            }
        } catch (Throwable th) {
            h.c("JS-Video-Brigde", "showVideoLocation error", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IVideoBridge
    public void soundOperate(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("mute");
                int iOptInt2 = jSONObject.optInt("view_visible");
                String strOptString = jSONObject.optString("pt", "");
                h.b("JS-Video-Brigde", "soundOperate,mute:" + iOptInt + ",viewVisible:" + iOptInt2 + ",pt:" + strOptString);
                if (TextUtils.isEmpty(strOptString)) {
                    this.a.getJSVideoModule().soundOperate(iOptInt, iOptInt2);
                } else {
                    this.a.getJSVideoModule().soundOperate(iOptInt, iOptInt2, strOptString);
                }
                g.a();
                g.a(obj, a(0));
            }
        } catch (Throwable th) {
            h.c("JS-Video-Brigde", "soundOperate error", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IVideoBridge
    public void videoOperate(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                int iOptInt = new JSONObject(str).optInt("pause_or_resume");
                h.b("JS-Video-Brigde", "videoOperate,pauseOrResume:" + iOptInt);
                this.a.getJSVideoModule().videoOperate(iOptInt);
                g.a();
                g.a(obj, a(0));
            }
        } catch (Throwable th) {
            h.c("JS-Video-Brigde", "videoOperate error", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IVideoBridge
    public void closeVideoOperte(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("close");
                int iOptInt2 = jSONObject.optInt("view_visible");
                h.b("JS-Video-Brigde", "closeVideoOperte,close:" + iOptInt + ",viewVisible:" + iOptInt2);
                this.a.getJSVideoModule().closeVideoOperate(iOptInt, iOptInt2);
                g.a();
                g.a(obj, a(0));
            }
        } catch (Throwable th) {
            h.c("JS-Video-Brigde", "closeOperte error", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IVideoBridge
    public void progressOperate(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("progress");
                int iOptInt2 = jSONObject.optInt("view_visible");
                h.b("JS-Video-Brigde", "progressOperate,progress:" + iOptInt + ",viewVisible:" + iOptInt2);
                this.a.getJSVideoModule().progressOperate(iOptInt, iOptInt2);
                g.a();
                g.a(obj, a(0));
            }
        } catch (Throwable th) {
            h.c("JS-Video-Brigde", "progressOperate error", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IVideoBridge
    public void getCurrentProgress(Object obj, String str) {
        try {
            if (this.a != null) {
                String currentProgress = this.a.getJSVideoModule().getCurrentProgress();
                h.b("JS-Video-Brigde", "getCurrentProgress:" + currentProgress);
                if (!TextUtils.isEmpty(currentProgress)) {
                    currentProgress = Base64.encodeToString(currentProgress.getBytes(), 2);
                }
                g.a();
                g.a(obj, currentProgress);
            }
        } catch (Throwable th) {
            h.c("JS-Video-Brigde", "getCurrentProgress error", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IVideoBridge
    public void showVideoClickView(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                int iOptInt = new JSONObject(str).optInt("type");
                h.b("JS-Video-Brigde", "showVideoClickView,type:" + iOptInt);
                this.a.getJSContainerModule().showVideoClickView(iOptInt);
            }
        } catch (Throwable th) {
            h.c("JS-Video-Brigde", "showVideoClickView error", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IVideoBridge
    public void setScaleFitXY(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                int iOptInt = new JSONObject(str).optInt("fitxy");
                h.b("JS-Video-Brigde", "setScaleFitXY,type:" + iOptInt);
                this.a.getJSVideoModule().setScaleFitXY(iOptInt);
            }
        } catch (Throwable th) {
            h.c("JS-Video-Brigde", "showVideoClickView error", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IVideoBridge
    public void toggleCloseBtn(Object obj, String str) {
        int i = 2;
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                int iOptInt = new JSONObject(str).optInt("state");
                h.b("JS-Video-Brigde", "toggleCloseBtn,result:" + iOptInt);
                if (iOptInt != 1) {
                    i = iOptInt == 2 ? 1 : 0;
                }
                this.a.getJSVideoModule().closeVideoOperate(0, i);
            }
        } catch (Throwable th) {
            h.c("JS-Video-Brigde", "toggleCloseBtn", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IVideoBridge
    public void handlerH5Exception(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                h.b("JS-Video-Brigde", "handlerH5Exception,params:" + str);
                this.a.getJSCommon().c(jSONObject.optInt("code", -999), jSONObject.optString("message", "h5 error"));
            }
        } catch (Throwable th) {
            h.c("JS-Video-Brigde", "toggleCloseBtn", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IVideoBridge
    public void isSystemResume(Object obj, String str) {
        try {
            if (this.a != null) {
                h.b("JS-Video-Brigde", "isSystemResume,params:" + str);
                int iE = this.a.getActivityProxy().e();
                g.a();
                g.a(obj, a(iE));
            }
        } catch (Throwable th) {
            h.c("JS-Video-Brigde", "toggleCloseBtn", th);
        }
    }

    @Override // com.mintegral.msdk.video.js.bridge.IVideoBridge
    public void readyStatus(Object obj, String str) {
        try {
            if (this.a != null) {
                h.b("JS-Video-Brigde", "readyStatus,isReady:" + str);
                this.a.getJSContainerModule().readyStatus(new JSONObject(str).optInt("isReady", 1));
            } else if (obj != null) {
                a aVar = (a) obj;
                if (aVar.a.getObject() instanceof com.mintegral.msdk.video.js.b.h) {
                    ((com.mintegral.msdk.video.js.b.h) aVar.a.getObject()).b(new JSONObject(str).optInt("isReady", 1));
                    if (aVar.a instanceof WindVaneWebView) {
                        WindVaneWebView windVaneWebView = aVar.a;
                        if (windVaneWebView.getWebViewListener() != null) {
                            windVaneWebView.getWebViewListener().d();
                        }
                    }
                }
            }
        } catch (Throwable th) {
            h.c("JS-Video-Brigde", "readyStatus", th);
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
            h.d("JS-Video-Brigde", "code to string is error");
            return "";
        }
    }
}
