package com.smaato.soma.internal;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.LocationManager;
import android.webkit.WebView;
import com.my.target.i;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.AdDownloaderInterface;
import com.smaato.soma.AdType;
import com.smaato.soma.BaseView;
import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.bannerutilities.AbstractBannerPackage;
import com.smaato.soma.bannerutilities.ImageBanner;
import com.smaato.soma.bannerutilities.RichMediaBanner;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.internal.requests.AdDownloader;
import com.smaato.soma.internal.requests.HttpConnector;
import com.smaato.soma.internal.requests.HttpConnectorInterface;
import com.smaato.soma.internal.requests.settings.LocationCollector;
import com.smaato.soma.internal.views.CustomWebView;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultFactory {
    private static DefaultFactory mDefaultFactory;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/DefaultFactory;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/DefaultFactory;-><clinit>()V");
            safedk_DefaultFactory_clinit_bbb1d1f350cff5d722ac87281db94322();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/DefaultFactory;-><clinit>()V");
        }
    }

    static void safedk_DefaultFactory_clinit_bbb1d1f350cff5d722ac87281db94322() {
        mDefaultFactory = null;
    }

    public static DefaultFactory getDefaultFactory() {
        if (mDefaultFactory == null) {
            mDefaultFactory = new DefaultFactory();
        }
        return mDefaultFactory;
    }

    public static void setDefaultFactory(DefaultFactory factory) {
        mDefaultFactory = factory;
    }

    public AdDownloaderInterface createAdDownloader(Context context, BaseView baseView) {
        return new AdDownloader(context, createHttpConnector(), createLocationCollector(context), baseView);
    }

    public HttpConnectorInterface createHttpConnector() {
        return new HttpConnector();
    }

    public LocationCollector createLocationCollector(Context context) {
        return new LocationCollector(context.getApplicationContext(), (LocationManager) context.getSystemService(i.LOCATION), createLocationCollectorGeocoderWrapper(context));
    }

    private LocationCollector.GeocoderWrapper createLocationCollectorGeocoderWrapper(final Context context) {
        return new LocationCollector.GeocoderWrapper() { // from class: com.smaato.soma.internal.DefaultFactory.1
            final Geocoder geocoder;

            {
                this.geocoder = new Geocoder(context, new Locale(Values.LANGUAGE, Values.COUNTRY));
            }

            @Override // com.smaato.soma.internal.requests.settings.LocationCollector.GeocoderWrapper
            public List<Address> getFromLocation(double latitude, double longitude, int maxResults) throws IOException {
                return this.geocoder.getFromLocation(latitude, longitude, maxResults);
            }
        };
    }

    /* JADX INFO: renamed from: com.smaato.soma.internal.DefaultFactory$4, reason: invalid class name */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$smaato$soma$AdType = null;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/DefaultFactory$4;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/DefaultFactory$4;-><clinit>()V");
                safedk_DefaultFactory$4_clinit_6008a4516feda206cb1296a39157143b();
                startTimeStats.stopMeasure("Lcom/smaato/soma/internal/DefaultFactory$4;-><clinit>()V");
            }
        }

        static void safedk_DefaultFactory$4_clinit_6008a4516feda206cb1296a39157143b() {
            $SwitchMap$com$smaato$soma$AdType = new int[AdType.values().length];
            try {
                $SwitchMap$com$smaato$soma$AdType[AdType.RICHMEDIA.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$smaato$soma$AdType[AdType.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$smaato$soma$AdType[AdType.MEDIATION.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    public AbstractBannerPackage createBannerPackage(AdType adType) {
        switch (AnonymousClass4.$SwitchMap$com$smaato$soma$AdType[adType.ordinal()]) {
            case 1:
                return new RichMediaBanner();
            case 2:
                return new ImageBanner();
            case 3:
                return new AbstractBannerPackage() { // from class: com.smaato.soma.internal.DefaultFactory.2
                    @Override // com.smaato.soma.bannerutilities.AbstractBannerPackage
                    protected String createPage(ReceivedBannerInterface receivedBanner, int width, int height, boolean isFullScreen) {
                        return null;
                    }
                };
            default:
                return new AbstractBannerPackage() { // from class: com.smaato.soma.internal.DefaultFactory.3
                    @Override // com.smaato.soma.bannerutilities.AbstractBannerPackage
                    protected String createPage(ReceivedBannerInterface receivedBanner, int width, int height, boolean isFullScreen) {
                        return "";
                    }
                };
        }
    }

    public WebView createWebView(Context context, ReceivedBannerInterface banner, BaseView bannerView) {
        return new CustomWebView(context, banner, bannerView);
    }
}
