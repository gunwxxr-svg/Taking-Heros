package iqzone;

import android.content.Context;
import android.support.annotation.VisibleForTesting;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.p002iqzone.android.nativeads.BaseIQZoneNativeViewBinder;
import com.p002iqzone.android.nativeads.NativeAdAssets;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: IQNativeVideoView.java */
/* JADX INFO: loaded from: classes3.dex */
public class ep {

    @VisibleForTesting
    static final ep h = null;
    private static final Logger i = null;
    View a;
    ViewGroup b;
    TextView c;
    TextView d;
    ImageView e;
    TextView f;
    ImageView g;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ep;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ep;-><clinit>()V");
            safedk_ep_clinit_b005bda30adac7fb679531367d437cc6();
            startTimeStats.stopMeasure("Liqzone/ep;-><clinit>()V");
        }
    }

    static void safedk_ep_clinit_b005bda30adac7fb679531367d437cc6() {
        i = LoggerFactory.getLogger(ep.class);
        h = new ep();
    }

    static ep a(View view, View mainAdView, BaseIQZoneNativeViewBinder nativeVideoBinder, NativeAdAssets nativeAdParams, Runnable privacyClicked) {
        ep nativeVideoView = new ep();
        nativeVideoView.a = view;
        try {
            nativeVideoView.c = (TextView) view.findViewById(nativeVideoBinder.titleId.intValue());
            nativeVideoView.d = (TextView) view.findViewById(nativeVideoBinder.textId.intValue());
            nativeVideoView.f = (TextView) view.findViewById(nativeVideoBinder.callToActionId.intValue());
            nativeVideoView.b = (ViewGroup) view.findViewById(nativeVideoBinder.mainImageId.intValue());
            nativeVideoView.e = (ImageView) view.findViewById(nativeVideoBinder.iconImageId.intValue());
            nativeVideoView.g = (ImageView) view.findViewById(nativeVideoBinder.privacyInformationIconImageId.intValue());
            et.a(nativeVideoView.a(), nativeAdParams.getTitle());
            et.a(nativeVideoView.b(), nativeAdParams.getText());
            et.a(nativeVideoView.c(), nativeAdParams.getCallToActionText());
            ViewGroup viewGroupD = nativeVideoView.d();
            if (mainAdView != null) {
                viewGroupD.addView(mainAdView);
            }
            eq.a(nativeVideoView.e(), nativeAdParams.getIconImageURL(), (eq.a) null);
            et.a(nativeVideoView.f(), nativeAdParams.getPrivacyInformationIconImageURL(), nativeAdParams.getPrivacyInformationIconClickThroughUrl(), privacyClicked);
            return nativeVideoView;
        } catch (ClassCastException exception) {
            i.debug("Could not cast from id in MediaViewBinder to expected View type", (Throwable) exception);
            return h;
        }
    }

    public TextView a() {
        return this.c;
    }

    public TextView b() {
        return this.d;
    }

    public TextView c() {
        return this.f;
    }

    public ViewGroup d() {
        return this.b;
    }

    public ImageView e() {
        return this.e;
    }

    public ImageView f() {
        return this.g;
    }

    public static View a(Context context, View mainAdView, BaseIQZoneNativeViewBinder binder, NativeAdAssets nativeAdParams, Runnable privacyClicked, View view) {
        i.debug("inflating");
        a(view, mainAdView, binder, nativeAdParams, privacyClicked);
        return view;
    }
}
