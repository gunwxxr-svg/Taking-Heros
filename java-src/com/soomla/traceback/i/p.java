package com.soomla.traceback.i;

import android.content.Context;
import android.text.TextUtils;
import com.soomla.traceback.ConnectorAdListener;
import com.soomla.traceback.IAgent;
import com.soomla.traceback.ISoomlaConnector;
import com.soomla.traceback.JsCallback;
import com.soomla.traceback.JsContext;
import com.soomla.traceback.OnValueReceivedListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p implements ISoomlaConnector {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private IAgent f1566;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private Context f1567;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private String f1568;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private JsContext f1569;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private List<ConnectorAdListener> f1570 = new ArrayList();

    protected p(Context context, IAgent iAgent) {
        this.f1567 = context.getApplicationContext();
        this.f1566 = iAgent;
    }

    @Override // com.soomla.traceback.ISoomlaConnector
    public Context getContext() {
        return this.f1567;
    }

    @Override // com.soomla.traceback.ISoomlaConnector
    public IAgent getAgent() {
        return this.f1566;
    }

    @Override // com.soomla.traceback.ISoomlaConnector
    public void addAdListener(ConnectorAdListener connectorAdListener) {
        this.f1570.add(connectorAdListener);
    }

    @Override // com.soomla.traceback.ISoomlaConnector
    public void loadWebViewJs(String str, String str2, String str3) {
        m1206(str);
        m1206(getAgent().getWebViewJs(str2, str3, new OnValueReceivedListener() { // from class: com.soomla.traceback.i.p.1
            @Override // com.soomla.traceback.OnValueReceivedListener
            public final void onValueReceived(String str4, String str5) {
                p.this.m1206(str5);
                p.m1205(p.this);
            }
        }));
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected final synchronized String m1207() {
        return this.f1568;
    }

    @Override // com.soomla.traceback.ISoomlaConnector
    public void loadUtilsJs(String str, String str2, String str3) {
        m1203(str);
        m1203(getAgent().getUtilsJs(str2, str3, new OnValueReceivedListener() { // from class: com.soomla.traceback.i.p.2
            @Override // com.soomla.traceback.OnValueReceivedListener
            public final void onValueReceived(String str4, String str5) {
                p.this.m1203(str5);
            }
        }));
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected final void m1208(JsCallback jsCallback, String str, Object... objArr) {
        m1202().callFunction(jsCallback, str, objArr);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private synchronized JsContext m1202() {
        return this.f1569;
    }

    @Override // com.soomla.traceback.IConnector
    public void shutdown() {
        for (ConnectorAdListener connectorAdListener : this.f1570) {
            connectorAdListener.unregisterFromAllEvents();
            connectorAdListener.destroy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public synchronized void m1206(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f1568 = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public synchronized void m1203(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f1569 = getAgent().createJsContext(str);
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1205(p pVar) {
        Iterator<ConnectorAdListener> it = pVar.f1570.iterator();
        while (it.hasNext()) {
            it.next().setupListeners();
        }
    }
}
