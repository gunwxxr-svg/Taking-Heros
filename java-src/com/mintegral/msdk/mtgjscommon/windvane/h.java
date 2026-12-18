package com.mintegral.msdk.mtgjscommon.windvane;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: WindVaneJsBridge.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements Handler.Callback, b {
    protected Pattern a;
    protected String b;
    protected Context d;
    protected WindVaneWebView e;
    protected final int c = 1;
    protected Handler f = new Handler(Looper.getMainLooper(), this);

    public h(Context context) {
        this.d = context;
    }

    @Override // com.mintegral.msdk.mtgjscommon.windvane.b
    public final void a(WindVaneWebView windVaneWebView) {
        this.e = windVaneWebView;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    @Override // com.mintegral.msdk.mtgjscommon.windvane.b
    public final void b(String str) {
        a aVar;
        if (!TextUtils.isEmpty(str)) {
            if (str != null) {
                Matcher matcher = this.a.matcher(str);
                if (matcher.matches()) {
                    aVar = new a();
                    int iGroupCount = matcher.groupCount();
                    if (iGroupCount >= 5) {
                        aVar.f = matcher.group(5);
                    }
                    if (iGroupCount >= 3) {
                        aVar.d = matcher.group(1);
                        aVar.g = matcher.group(2);
                        aVar.e = matcher.group(3);
                    } else {
                        aVar = null;
                    }
                } else {
                    aVar = null;
                }
            } else {
                aVar = null;
            }
            if (aVar != null) {
                aVar.a = this.e;
                Object jsObject = aVar.a != null ? aVar.a.getJsObject(aVar.d) : null;
                if (jsObject != null) {
                    try {
                        com.mintegral.msdk.mtgjscommon.a.a.d dVarA = com.mintegral.msdk.mtgjscommon.a.a.a(this.d.getClassLoader(), jsObject.getClass().getName()).a(aVar.e, Object.class, String.class);
                        if (jsObject != null && (jsObject instanceof i)) {
                            aVar.b = jsObject;
                            aVar.c = dVarA;
                            aVar.b = jsObject;
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 1;
                            messageObtain.obj = aVar;
                            this.f.sendMessage(messageObtain);
                        }
                    } catch (com.mintegral.msdk.mtgjscommon.a.a.b.C0120a e) {
                        e.printStackTrace();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        a aVar = (a) message.obj;
        if (aVar == null) {
            return false;
        }
        try {
            switch (message.what) {
                case 1:
                    Object obj = aVar.b;
                    com.mintegral.msdk.mtgjscommon.a.a.d dVar = aVar.c;
                    Object[] objArr = new Object[2];
                    objArr[0] = aVar;
                    objArr[1] = TextUtils.isEmpty(aVar.f) ? "{}" : aVar.f;
                    dVar.a(obj, objArr);
                    return true;
                default:
                    return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        e.printStackTrace();
        return false;
    }

    @Override // com.mintegral.msdk.mtgjscommon.windvane.b
    public final boolean a(String str) {
        if (!j.a(str)) {
            return false;
        }
        this.a = j.b(str);
        this.b = str;
        return true;
    }
}
