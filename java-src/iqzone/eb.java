package iqzone;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Handler;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: CustomVidTrackingUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class eb {
    private static final Logger b = null;
    public final nj a;
    private final Executor c;
    private final ec d;
    private Context e;
    private boolean f = false;
    private boolean g = false;
    private boolean h = false;
    private boolean i = false;
    private Handler j = new Handler();

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/eb;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/eb;-><clinit>()V");
            safedk_eb_clinit_61eb7b52084b8ad775ad549610c465f0();
            startTimeStats.stopMeasure("Liqzone/eb;-><clinit>()V");
        }
    }

    static void safedk_eb_clinit_61eb7b52084b8ad775ad549610c465f0() {
        b = LoggerFactory.getLogger(eb.class);
    }

    public eb(nj video, final ec config, Context context, Executor bulkThreads) {
        this.c = new lf(bulkThreads);
        this.a = video;
        this.d = config;
        this.e = context;
        video.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: iqzone.eb.1
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mp) {
                eb.this.i = true;
                eb.a(config.e(), eb.this.c);
                eb.b.debug("TrackingURLcomplete");
            }
        });
    }

    public void a() {
        this.j.post(new Runnable() { // from class: iqzone.eb.2
            @Override // java.lang.Runnable
            public void run() {
                int videoLength = eb.this.a.getDuration();
                int currentPosition = eb.this.a.getCurrentPosition();
                double percentComplete = (((double) currentPosition) / ((double) videoLength)) * 100.0d;
                if (percentComplete >= 25.0d && !eb.this.f) {
                    eb.this.f = true;
                    eb.a(eb.this.d.b(), eb.this.c);
                    eb.b.debug("TrackingURL25");
                }
                if (percentComplete >= 50.0d && !eb.this.g) {
                    eb.this.g = true;
                    eb.a(eb.this.d.c(), eb.this.c);
                    eb.b.debug("TrackingURL50");
                }
                if (percentComplete >= 75.0d && !eb.this.h) {
                    eb.this.h = true;
                    eb.a(eb.this.d.d(), eb.this.c);
                    eb.b.debug("TrackingURL75");
                }
                if (!eb.this.i) {
                    eb.this.j.postDelayed(this, 50L);
                }
            }
        });
    }

    public boolean b() {
        return this.i;
    }

    public void c() {
        a(this.d.f(), this.c);
        b.debug("TrackingURLimp");
    }

    public static String a(String url) throws IOException, nc {
        if (url == null) {
            throw new IllegalArgumentException("Url must not be null.");
        }
        String responseXML = ni.a(new URL(url), new HashMap());
        return responseXML;
    }

    public static void a(final String url, Executor threads) {
        if (url != null) {
            IQzoneThreadBridge.executorExecute(threads, new Runnable() { // from class: iqzone.eb.3
                @Override // java.lang.Runnable
                public void run() {
                    eb.b.debug("ping " + url);
                    try {
                        String response = eb.a(url);
                        eb.b.debug("ping response " + response);
                    } catch (Exception e) {
                        eb.b.error("FAILED TRACKING " + url, (Throwable) e);
                    }
                }
            });
        }
    }
}
