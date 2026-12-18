package iqzone;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: VastTrackingUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class ek {
    private static final Logger b = null;
    public final nj a;
    private final Executor c;
    private final el d;
    private final MediaPlayer e;
    private Context f;
    private boolean g = false;
    private Handler h = new af(Looper.getMainLooper());

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ek;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ek;-><clinit>()V");
            safedk_ek_clinit_0f658cf76175c535a5a4dff3259c54b0();
            startTimeStats.stopMeasure("Liqzone/ek;-><clinit>()V");
        }
    }

    static void safedk_ek_clinit_0f658cf76175c535a5a4dff3259c54b0() {
        b = LoggerFactory.getLogger(ek.class);
    }

    public ek(nj video, MediaPlayer mediaPlayer, el vast, Context context, Executor bulkThreads) {
        this.e = mediaPlayer;
        this.c = new lb(new lf(bulkThreads));
        this.a = video;
        this.d = vast;
        this.f = context;
        if (video != null) {
            video.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: iqzone.ek.1
                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mp) {
                    ek.this.a();
                }
            });
        }
        if (mediaPlayer != null) {
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: iqzone.ek.2
                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mp) {
                    ek.this.a();
                }
            });
        }
    }

    public void a() {
        this.g = true;
        a(this.d.d(), this.c);
    }

    public void b() {
        if (this.e != null) {
            this.h.post(new Runnable() { // from class: iqzone.ek.3
                @Override // java.lang.Runnable
                public void run() {
                    int videoLength = ek.this.e.getDuration();
                    int currentPosition = ek.this.e.getCurrentPosition();
                    ek.b.debug("check " + videoLength + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + currentPosition);
                    if (videoLength > 0) {
                        List<ej> trackersToTrack = ek.this.a(currentPosition, videoLength);
                        if (!trackersToTrack.isEmpty()) {
                            List<String> trackUrls = new ArrayList<>();
                            for (ej tracker : trackersToTrack) {
                                trackUrls.add(tracker.b());
                                tracker.c();
                            }
                            ek.a(trackUrls, ek.this.c);
                        }
                        if (videoLength == currentPosition) {
                            ek.b.debug("leng equal");
                            ek.this.a();
                        }
                    }
                }
            });
        }
        if (this.a != null) {
            this.h.post(new Runnable() { // from class: iqzone.ek.4
                @Override // java.lang.Runnable
                public void run() {
                    int videoLength = ek.this.a.getDuration();
                    int currentPosition = ek.this.a.getCurrentPosition();
                    if (videoLength > 0) {
                        List<ej> trackersToTrack = ek.this.a(currentPosition, videoLength);
                        if (!trackersToTrack.isEmpty()) {
                            List<String> trackUrls = new ArrayList<>();
                            for (ej tracker : trackersToTrack) {
                                trackUrls.add(tracker.b());
                                tracker.c();
                            }
                            ek.a(trackUrls, ek.this.c);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<ej> a(int currentPositionMillis, int videoLengthMillis) {
        if (ee.a.a(videoLengthMillis > 0)) {
            float progressFraction = currentPositionMillis / videoLengthMillis;
            List<ej> untriggeredTrackers = new ArrayList<>();
            ArrayList<ef> absoluteTrackers = this.d.b();
            ef absoluteTest = new ef("", currentPositionMillis);
            int absoluteTrackerCount = absoluteTrackers.size();
            for (int i = 0; i < absoluteTrackerCount; i++) {
                ef tracker = absoluteTrackers.get(i);
                if (tracker.compareTo(absoluteTest) > 0) {
                    break;
                }
                if (!tracker.d()) {
                    untriggeredTrackers.add(tracker);
                }
            }
            ArrayList<eh> fractionalTrackers = this.d.c();
            eh fractionalTest = new eh("", progressFraction);
            int fractionalTrackerCount = fractionalTrackers.size();
            for (int i2 = 0; i2 < fractionalTrackerCount; i2++) {
                eh tracker2 = fractionalTrackers.get(i2);
                if (tracker2.compareTo(fractionalTest) <= 0) {
                    if (!tracker2.d()) {
                        untriggeredTrackers.add(tracker2);
                    }
                } else {
                    return untriggeredTrackers;
                }
            }
            return untriggeredTrackers;
        }
        return Collections.emptyList();
    }

    public boolean c() {
        return this.g;
    }

    public static String a(String url) throws IOException, nc {
        if (url == null) {
            throw new IllegalArgumentException("Url must not be null.");
        }
        String responseXML = ni.a(new URL(url), new HashMap());
        return responseXML;
    }

    public static void a(List<String> urls, Executor threads) {
        if (urls != null) {
            b.debug("tracking " + urls.size());
            for (final String url : urls) {
                IQzoneThreadBridge.executorExecute(threads, new Runnable() { // from class: iqzone.ek.5
                    @Override // java.lang.Runnable
                    public void run() {
                        ek.b.debug("ping " + url);
                        try {
                            String response = ek.a(url);
                            ek.b.debug("ping response " + response);
                        } catch (Exception e) {
                            ek.b.error("FAILED TRACKING " + url, (Throwable) e);
                        }
                    }
                });
            }
        }
    }
}
