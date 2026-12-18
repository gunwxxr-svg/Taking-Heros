package com.integralads.avid.library.adcolony.session.internal;

import android.content.Context;
import android.webkit.WebView;
import com.integralads.avid.library.adcolony.session.ExternalAvidAdSessionContext;

/* JADX INFO: loaded from: classes4.dex */
public abstract class InternalAvidHtmlAdSession extends InternalAvidAdSession<WebView> {
    public InternalAvidHtmlAdSession(Context context, String avidAdSessionId, ExternalAvidAdSessionContext avidAdSessionContext) {
        super(context, avidAdSessionId, avidAdSessionContext);
    }

    @Override // com.integralads.avid.library.adcolony.session.internal.InternalAvidAdSession
    public WebView getWebView() {
        return getView();
    }

    @Override // com.integralads.avid.library.adcolony.session.internal.InternalAvidAdSession
    protected void onViewRegistered() {
        super.onViewRegistered();
        updateWebViewManager();
    }

    @Override // com.integralads.avid.library.adcolony.session.internal.InternalAvidAdSession
    protected void onViewUnregistered() {
        super.onViewUnregistered();
        updateWebViewManager();
    }
}
