package com.moat.analytics.mobile.sup;

import android.support.annotation.NonNull;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.moat.analytics.mobile.sup.base.functional.Optional;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class k extends MoatFactory {
    k() throws l {
        if (!((i) i.getInstance()).m480()) {
            String string = new StringBuilder().append("Failed to initialize MoatFactory").append(", SDK was not started").toString();
            a.AnonymousClass5.m408(3, "Factory", this, string);
            a.AnonymousClass5.m407("[ERROR] ", string);
            throw new l("Failed to initialize MoatFactory");
        }
    }

    @Override // com.moat.analytics.mobile.sup.MoatFactory
    public final WebAdTracker createWebAdTracker(@NonNull WebView webView) {
        try {
            final WeakReference weakReference = new WeakReference(webView);
            return (WebAdTracker) r.m537(new r.b<WebAdTracker>() { // from class: com.moat.analytics.mobile.sup.k.4
                @Override // com.moat.analytics.mobile.sup.r.b
                /* JADX INFO: renamed from: ˏ */
                public final Optional<WebAdTracker> mo393() {
                    WebView webView2 = (WebView) weakReference.get();
                    String string = new StringBuilder("Attempting to create WebAdTracker for ").append(a.AnonymousClass5.m406(webView2)).toString();
                    a.AnonymousClass5.m408(3, "Factory", this, string);
                    a.AnonymousClass5.m407("[INFO] ", string);
                    return Optional.of(new x(webView2));
                }
            }, WebAdTracker.class);
        } catch (Exception e) {
            l.m495(e);
            return new NoOp.a();
        }
    }

    @Override // com.moat.analytics.mobile.sup.MoatFactory
    public final WebAdTracker createWebAdTracker(@NonNull ViewGroup viewGroup) {
        try {
            final WeakReference weakReference = new WeakReference(viewGroup);
            return (WebAdTracker) r.m537(new r.b<WebAdTracker>() { // from class: com.moat.analytics.mobile.sup.k.5
                @Override // com.moat.analytics.mobile.sup.r.b
                /* JADX INFO: renamed from: ˏ */
                public final Optional<WebAdTracker> mo393() throws l {
                    ViewGroup viewGroup2 = (ViewGroup) weakReference.get();
                    String string = new StringBuilder("Attempting to create WebAdTracker for adContainer ").append(a.AnonymousClass5.m406(viewGroup2)).toString();
                    a.AnonymousClass5.m408(3, "Factory", this, string);
                    a.AnonymousClass5.m407("[INFO] ", string);
                    return Optional.of(new x(viewGroup2));
                }
            }, WebAdTracker.class);
        } catch (Exception e) {
            l.m495(e);
            return new NoOp.a();
        }
    }

    @Override // com.moat.analytics.mobile.sup.MoatFactory
    public final NativeDisplayTracker createNativeDisplayTracker(@NonNull View view, @NonNull final Map<String, String> map) {
        try {
            final WeakReference weakReference = new WeakReference(view);
            return (NativeDisplayTracker) r.m537(new r.b<NativeDisplayTracker>() { // from class: com.moat.analytics.mobile.sup.k.3
                @Override // com.moat.analytics.mobile.sup.r.b
                /* JADX INFO: renamed from: ˏ */
                public final Optional<NativeDisplayTracker> mo393() {
                    View view2 = (View) weakReference.get();
                    String string = new StringBuilder("Attempting to create NativeDisplayTracker for ").append(a.AnonymousClass5.m406(view2)).toString();
                    a.AnonymousClass5.m408(3, "Factory", this, string);
                    a.AnonymousClass5.m407("[INFO] ", string);
                    return Optional.of(new q(view2, map));
                }
            }, NativeDisplayTracker.class);
        } catch (Exception e) {
            l.m495(e);
            return new NoOp.e();
        }
    }

    @Override // com.moat.analytics.mobile.sup.MoatFactory
    public final NativeVideoTracker createNativeVideoTracker(final String str) {
        try {
            return (NativeVideoTracker) r.m537(new r.b<NativeVideoTracker>() { // from class: com.moat.analytics.mobile.sup.k.2
                @Override // com.moat.analytics.mobile.sup.r.b
                /* JADX INFO: renamed from: ˏ */
                public final Optional<NativeVideoTracker> mo393() {
                    a.AnonymousClass5.m408(3, "Factory", this, "Attempting to create NativeVideoTracker");
                    a.AnonymousClass5.m407("[INFO] ", "Attempting to create NativeVideoTracker");
                    return Optional.of(new t(str));
                }
            }, NativeVideoTracker.class);
        } catch (Exception e) {
            l.m495(e);
            return new NoOp.b();
        }
    }

    @Override // com.moat.analytics.mobile.sup.MoatFactory
    public final <T> T createCustomTracker(o<T> oVar) {
        try {
            return oVar.create();
        } catch (Exception e) {
            l.m495(e);
            return oVar.createNoOp();
        }
    }
}
