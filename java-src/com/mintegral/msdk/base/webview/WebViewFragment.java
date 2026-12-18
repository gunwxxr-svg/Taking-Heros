package com.mintegral.msdk.base.webview;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.NotificationCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.mintegral.msdk.base.fragment.BaseFragment;
import com.mintegral.msdk.base.utils.k;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewFragment extends BaseFragment {
    /* JADX WARN: Illegal instructions before constructor call */
    public WebViewFragment() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/WebViewFragment;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/WebViewFragment;-><init>()V");
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/WebViewFragment;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onCreate(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/WebViewFragment;->onCreate(Landroid/os/Bundle;)V");
        safedk_WebViewFragment_onCreate_132e900b24189a738b5844937a8c60c7(bundle);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/WebViewFragment;->onCreate(Landroid/os/Bundle;)V");
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/WebViewFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            View view = new View(getActivity());
            view.setVisibility(8);
            return view;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/WebViewFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        View viewSafedk_WebViewFragment_onCreateView_2b8e5460657e545dcc28288707c3aabd = safedk_WebViewFragment_onCreateView_2b8e5460657e545dcc28288707c3aabd(layoutInflater, viewGroup, bundle);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/WebViewFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        return viewSafedk_WebViewFragment_onCreateView_2b8e5460657e545dcc28288707c3aabd;
    }

    private WebViewFragment(StartTimeStats p1) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/WebViewFragment;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/base/webview/WebViewFragment;-><init>()V")) {
        }
    }

    public void safedk_WebViewFragment_onCreate_132e900b24189a738b5844937a8c60c7(Bundle p0) {
        if (this != null) {
            super.onCreate(p0);
        }
    }

    public View safedk_WebViewFragment_onCreateView_2b8e5460657e545dcc28288707c3aabd(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        BrowserView browserView = new BrowserView(getActivity());
        browserView.loadUrl(safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getActivity().getIntent()).getString(NotificationCompat.CATEGORY_MESSAGE));
        browserView.setListener(new BrowserView.a() { // from class: com.mintegral.msdk.base.webview.WebViewFragment.1
            @Override // com.mintegral.msdk.base.webview.BrowserView.a
            public final void a() {
                WebViewFragment.this.getActivity().finish();
            }

            @Override // com.mintegral.msdk.base.webview.BrowserView.a
            public final void a(String str) {
                if (k.a.a(str) && k.a.a(WebViewFragment.this.getActivity().getApplicationContext(), str)) {
                    WebViewFragment.this.getActivity().finish();
                }
            }

            @Override // com.mintegral.msdk.base.webview.BrowserView.a
            public final boolean b(String str) {
                return false;
            }
        });
        return browserView;
    }
}
