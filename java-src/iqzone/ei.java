package iqzone;

import android.content.Context;
import android.view.Display;
import android.view.WindowManager;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: VastManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class ei {
    private static final Logger a = null;
    private static int b;
    private static final List<String> c = null;
    private static final List<String> d = null;
    private static final List<String> e = null;
    private static final List<String> f = null;
    private double g;
    private int h;
    private Context i;
    private int j;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ei;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ei;-><clinit>()V");
            safedk_ei_clinit_74190f4da4f1040dad4483952a0a6daa();
            startTimeStats.stopMeasure("Liqzone/ei;-><clinit>()V");
        }
    }

    static void safedk_ei_clinit_74190f4da4f1040dad4483952a0a6daa() {
        a = LoggerFactory.getLogger(ei.class);
        b = 10;
        c = Arrays.asList("video/mp4", "video/3gpp");
        d = Arrays.asList("audio/mp3");
        e = Arrays.asList("image/jpeg", "image/png", "image/bmp", "image/gif");
        f = Arrays.asList("image/jpeg", "image/png", "image/bmp", "image/gif");
    }

    public ei(Context context, Map<String, String> properties) {
        this.i = context;
        if (properties.get("MAX_TIMES_TO_FOLLOW_VAST_REDIRECT") != null) {
            b = Integer.parseInt(properties.get("MAX_TIMES_TO_FOLLOW_VAST_REDIRECT"));
        }
        a(context);
    }

    public el a(String vastXml) throws Throwable {
        List<em> extracted = a(vastXml);
        a.debug("Extracted " + extracted.size());
        el vastVideoConfiguration = a(extracted);
        return vastVideoConfiguration;
    }

    private void a(Context context) {
        Display display = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        int x = display.getWidth();
        int y = display.getHeight();
        int screenWidth = Math.max(x, y);
        int screenHeight = Math.min(x, y);
        this.g = ((double) screenWidth) / ((double) screenHeight);
        this.h = screenWidth * screenHeight;
    }

    private el a(List<em> xmlManagers) {
        a.debug("createVastVideoConfigurationFromXml 1");
        el vastVideoConfiguration = new el();
        a.debug("createVastVideoConfigurationFromXml 2");
        List<em.b> mediaXmlManagers = new ArrayList<>();
        a.debug("createVastVideoConfigurationFromXml 3");
        List<em.a> companionXmlManagers = new ArrayList<>();
        a.debug("createVastVideoConfigurationFromXml 4");
        for (em xmlManager : xmlManagers) {
            vastVideoConfiguration.a(xmlManager.b());
            a.debug("createVastVideoConfigurationFromXml 5");
            vastVideoConfiguration.c(xmlManager.d());
            a.debug("createVastVideoConfigurationFromXml 6");
            vastVideoConfiguration.b(xmlManager.c());
            a.debug("createVastVideoConfigurationFromXml 7");
            vastVideoConfiguration.d(xmlManager.e());
            a.debug("createVastVideoConfigurationFromXml 8");
            vastVideoConfiguration.e(xmlManager.f());
            a.debug("createVastVideoConfigurationFromXml 9");
            vastVideoConfiguration.f(xmlManager.h());
            a.debug("createVastVideoConfigurationFromXml 10");
            if (vastVideoConfiguration.g() == null) {
                a.debug("createVastVideoConfigurationFromXml 11");
                vastVideoConfiguration.a(xmlManager.g());
            }
            a.debug("createVastVideoConfigurationFromXml 12");
            mediaXmlManagers.addAll(xmlManager.i());
            companionXmlManagers.addAll(xmlManager.j());
        }
        a.debug("createVastVideoConfigurationFromXml 13");
        vastVideoConfiguration.b(b(mediaXmlManagers));
        a.debug("createVastVideoConfigurationFromXml 14");
        vastVideoConfiguration.c(d(mediaXmlManagers));
        a.debug("createVastVideoConfigurationFromXml 15");
        vastVideoConfiguration.d(c(mediaXmlManagers));
        a.debug("createVastVideoConfigurationFromXml 16");
        vastVideoConfiguration.a(e(companionXmlManagers));
        a.debug("createVastVideoConfigurationFromXml 17");
        return vastVideoConfiguration;
    }

    private String b(List<em.b> managers) {
        a.debug("getting best media file URL " + managers.size());
        List<em.b> mediaXmlManagers = new ArrayList<>(managers);
        double bestMediaFitness = Double.POSITIVE_INFINITY;
        String bestMediaFileUrl = null;
        Iterator<em.b> xmlManagerIterator = mediaXmlManagers.iterator();
        while (xmlManagerIterator.hasNext()) {
            em.b mediaXmlManager = xmlManagerIterator.next();
            String mediaType = mediaXmlManager.c();
            String mediaUrl = mediaXmlManager.d();
            a.debug("mediaURL " + mediaUrl);
            if (!c.contains(mediaType) || mediaUrl == null) {
                xmlManagerIterator.remove();
            } else {
                Integer mediaWidth = mediaXmlManager.a();
                Integer mediaHeight = mediaXmlManager.b();
                if (mediaWidth != null && mediaWidth.intValue() > 0 && mediaHeight != null && mediaHeight.intValue() > 0) {
                    double mediaFitness = a(mediaWidth.intValue(), mediaHeight.intValue());
                    if (mediaFitness < bestMediaFitness) {
                        bestMediaFitness = mediaFitness;
                        bestMediaFileUrl = mediaUrl;
                    }
                }
            }
        }
        if (bestMediaFileUrl == null && !mediaXmlManagers.isEmpty()) {
            bestMediaFileUrl = mediaXmlManagers.get(0).d();
        }
        a.debug("best mediaFile " + bestMediaFileUrl);
        return bestMediaFileUrl;
    }

    private String c(List<em.b> managers) {
        a.debug("getting best media file URL " + managers.size());
        List<em.b> mediaXmlManagers = new ArrayList<>(managers);
        double bestMediaFitness = Double.POSITIVE_INFINITY;
        String bestMediaFileUrl = null;
        Iterator<em.b> xmlManagerIterator = mediaXmlManagers.iterator();
        while (xmlManagerIterator.hasNext()) {
            em.b mediaXmlManager = xmlManagerIterator.next();
            String mediaType = mediaXmlManager.c();
            String mediaUrl = mediaXmlManager.d();
            a.debug("mediaURL " + mediaUrl);
            if (!e.contains(mediaType) || mediaUrl == null) {
                xmlManagerIterator.remove();
            } else {
                Integer mediaWidth = mediaXmlManager.a();
                Integer mediaHeight = mediaXmlManager.b();
                if (mediaWidth != null && mediaWidth.intValue() > 0 && mediaHeight != null && mediaHeight.intValue() > 0) {
                    double mediaFitness = a(mediaWidth.intValue(), mediaHeight.intValue());
                    if (mediaFitness < bestMediaFitness) {
                        bestMediaFitness = mediaFitness;
                        bestMediaFileUrl = mediaUrl;
                    }
                }
            }
        }
        if (bestMediaFileUrl == null && !mediaXmlManagers.isEmpty()) {
            bestMediaFileUrl = mediaXmlManagers.get(0).d();
        }
        a.debug("best mediaFile " + bestMediaFileUrl);
        return bestMediaFileUrl;
    }

    private String d(List<em.b> managers) {
        a.debug("getting best media file URL " + managers.size());
        List<em.b> mediaXmlManagers = new ArrayList<>(managers);
        String bestMediaFileUrl = null;
        Iterator<em.b> xmlManagerIterator = mediaXmlManagers.iterator();
        while (xmlManagerIterator.hasNext()) {
            em.b mediaXmlManager = xmlManagerIterator.next();
            String mediaType = mediaXmlManager.c();
            String mediaUrl = mediaXmlManager.d();
            a.debug("mediaURL " + mediaUrl);
            if (!d.contains(mediaType) || mediaUrl == null) {
                xmlManagerIterator.remove();
            }
        }
        if (0 == 0 && !mediaXmlManagers.isEmpty()) {
            bestMediaFileUrl = mediaXmlManagers.get(0).d();
        }
        a.debug("best mediaFile " + bestMediaFileUrl);
        return bestMediaFileUrl;
    }

    private eg e(List<em.a> managers) {
        List<em.a> companionXmlManagers = new ArrayList<>(managers);
        double bestCompanionFitness = Double.POSITIVE_INFINITY;
        em.a bestCompanionXmlManager = null;
        Iterator<em.a> xmlManagerIterator = companionXmlManagers.iterator();
        while (xmlManagerIterator.hasNext()) {
            em.a companionXmlManager = xmlManagerIterator.next();
            String imageType = companionXmlManager.c();
            String imageUrl = companionXmlManager.d();
            if (!f.contains(imageType) || imageUrl == null) {
                xmlManagerIterator.remove();
            } else {
                Integer imageWidth = companionXmlManager.a();
                Integer imageHeight = companionXmlManager.b();
                if (imageWidth != null && imageWidth.intValue() > 0 && imageHeight != null && imageHeight.intValue() > 0) {
                    double companionFitness = a(imageWidth.intValue(), imageHeight.intValue());
                    if (companionFitness < bestCompanionFitness) {
                        bestCompanionFitness = companionFitness;
                        bestCompanionXmlManager = companionXmlManager;
                    }
                }
            }
        }
        if (bestCompanionXmlManager == null && !companionXmlManagers.isEmpty()) {
            em.a bestCompanionXmlManager2 = companionXmlManagers.get(0);
            bestCompanionXmlManager = bestCompanionXmlManager2;
        }
        if (bestCompanionXmlManager != null) {
            return new eg(bestCompanionXmlManager.a(), bestCompanionXmlManager.b(), bestCompanionXmlManager.d(), bestCompanionXmlManager.e(), new ArrayList(bestCompanionXmlManager.f()));
        }
        return null;
    }

    private double a(int width, int height) {
        double mediaAspectRatio = ((double) width) / ((double) height);
        int mediaArea = width * height;
        double aspectRatioRatio = mediaAspectRatio / this.g;
        double areaRatio = ((double) mediaArea) / ((double) this.h);
        return (40.0d * Math.abs(Math.log(aspectRatioRatio))) + (60.0d * Math.abs(Math.log(areaRatio)));
    }

    private List<em> a(String... strings) throws Throwable {
        List<em> vastXmlManagers = null;
        if (strings == null) {
            return null;
        }
        try {
            if (strings.length <= 0) {
                return null;
            }
            String vastXml = strings[0];
            List<em> vastXmlManagers2 = new ArrayList<>();
            while (vastXml != null) {
                try {
                    if (vastXml.length() <= 0) {
                        break;
                    }
                    em xmlManager = new em();
                    xmlManager.a(vastXml);
                    vastXmlManagers2.add(xmlManager);
                    vastXml = b(xmlManager.a());
                    a.debug("vasturl vastadbodyxml in aggregator = " + vastXml);
                } catch (Exception e2) {
                    e = e2;
                    vastXmlManagers = vastXmlManagers2;
                }
            }
            return vastXmlManagers2;
        } catch (Exception e3) {
            e = e3;
        }
        a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
        return vastXmlManagers;
    }

    private String b(String redirectUrl) throws Throwable {
        String strA = null;
        a.debug("redirectUrl = " + redirectUrl);
        ee.a(redirectUrl);
        if (redirectUrl != null) {
            a.debug("redirectUrl got past null check");
            if (this.j < b) {
                this.j++;
                HttpURLConnection urlConnection = null;
                InputStream inputStream = null;
                try {
                    urlConnection = ak.a(redirectUrl, this.i);
                    InputStream inputStream2 = new BufferedInputStream(IQzoneNetworkBridge.urlConnectionGetInputStream(urlConnection));
                    try {
                        strA = ak.a(inputStream2);
                        ak.a((Closeable) inputStream2);
                        if (urlConnection != null) {
                            IQzoneNetworkBridge.httpUrlConnectionDisconnect(urlConnection);
                        }
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        ak.a((Closeable) inputStream);
                        if (urlConnection != null) {
                            IQzoneNetworkBridge.httpUrlConnectionDisconnect(urlConnection);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        return strA;
    }
}
