package com.integralads.avid.library.adcolony.session.internal.jsbridge;

import android.os.Handler;
import android.webkit.JavascriptInterface;
import com.integralads.avid.library.adcolony.session.internal.InternalAvidAdSessionContext;

/* JADX INFO: loaded from: classes.dex */
public class AvidJavascriptInterface {
    public static final String AVID_OBJECT = "avid";
    private final InternalAvidAdSessionContext a;
    private final Handler b = new Handler();
    private AvidJavascriptInterfaceCallback c;

    /* JADX INFO: loaded from: classes3.dex */
    public interface AvidJavascriptInterfaceCallback {
        void onAvidAdSessionContextInvoked();
    }

    public AvidJavascriptInterface(InternalAvidAdSessionContext avidAdSessionContext) {
        this.a = avidAdSessionContext;
    }

    public AvidJavascriptInterfaceCallback getCallback() {
        return this.c;
    }

    public void setCallback(AvidJavascriptInterfaceCallback callback) {
        this.c = callback;
    }

    @JavascriptInterface
    public String getAvidAdSessionContext() {
        this.b.post(new a());
        return this.a.getStubContext().toString();
    }

    /* JADX INFO: loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AvidJavascriptInterface.this.c != null) {
                AvidJavascriptInterface.this.c.onAvidAdSessionContextInvoked();
                AvidJavascriptInterface.this.c = null;
            }
        }
    }
}
