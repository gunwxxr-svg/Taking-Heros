package iqzone;

import android.os.Looper;
import com.p002iqzone.android.AdEventsListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.lang.ref.WeakReference;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: WrappedAdEventsListener.java */
/* JADX INFO: loaded from: classes5.dex */
public class r implements AdEventsListener {
    public static final Logger a = null;
    private final WeakReference<AdEventsListener> b;
    private final af c = new af(Looper.getMainLooper());
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/r;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/r;-><clinit>()V");
            safedk_r_clinit_d5b32af42627a34695079906371b05d2();
            startTimeStats.stopMeasure("Liqzone/r;-><clinit>()V");
        }
    }

    static void safedk_r_clinit_d5b32af42627a34695079906371b05d2() {
        a = LoggerFactory.getLogger(r.class);
    }

    public r(AdEventsListener loadedListener) {
        this.b = new WeakReference<>(loadedListener);
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adLoaded() {
        final AdEventsListener loadedListener = this.b.get();
        if (!this.d && !this.f) {
            a.debug("ad loaded ad event callback");
            this.d = true;
            this.c.post(new Runnable() { // from class: iqzone.r.1
                @Override // java.lang.Runnable
                public void run() {
                    r.a.debug("ad loaded ad event callback on post " + loadedListener);
                    try {
                        if (loadedListener != null) {
                            r.a.debug("ad loaded ad event callback on post2");
                            loadedListener.adLoaded();
                        }
                    } catch (Throwable t) {
                        r.a.error("ERROR", t);
                    }
                }
            });
        }
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adImpression() {
        final AdEventsListener loadedListener = this.b.get();
        if (!this.e) {
            a.debug("ad impression ad event callback");
            this.e = true;
            this.c.post(new Runnable() { // from class: iqzone.r.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (loadedListener != null) {
                            loadedListener.adImpression();
                        }
                    } catch (Throwable t) {
                        r.a.error("ERROR", t);
                    }
                }
            });
        }
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adFailedToLoad() {
        final AdEventsListener loadedListener = this.b.get();
        if (!this.f && !this.d) {
            a.debug("ad failed ad event callback");
            this.f = true;
            this.c.post(new Runnable() { // from class: iqzone.r.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (loadedListener != null) {
                            loadedListener.adFailedToLoad();
                        }
                    } catch (Throwable t) {
                        r.a.error("ERROR", t);
                    }
                }
            });
        }
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void videoStarted() {
        final AdEventsListener loadedListener = this.b.get();
        if (!this.g) {
            a.debug("ad started ad event callback");
            this.g = true;
            this.c.post(new Runnable() { // from class: iqzone.r.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (loadedListener != null) {
                            loadedListener.videoStarted();
                        }
                    } catch (Throwable t) {
                        r.a.error("ERROR", t);
                    }
                }
            });
        }
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void videoCompleted(final boolean skipped) {
        final AdEventsListener loadedListener = this.b.get();
        if (!this.h) {
            a.debug("ad video comlete ad event callback " + skipped + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + loadedListener);
            this.h = true;
            this.c.post(new Runnable() { // from class: iqzone.r.5
                @Override // java.lang.Runnable
                public void run() {
                    r.a.debug("posted ad video comlete ad event callback " + skipped + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + loadedListener);
                    try {
                        if (loadedListener != null) {
                            loadedListener.videoCompleted(skipped);
                        }
                    } catch (Throwable t) {
                        r.a.error("ERROR", t);
                    }
                }
            });
        }
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adDismissed() {
        a.debug("ad dismissed fired. ad event callback");
        final AdEventsListener loadedListener = this.b.get();
        if (this.e) {
            this.c.post(new Runnable() { // from class: iqzone.r.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (loadedListener != null) {
                            loadedListener.adDismissed();
                        }
                    } catch (Throwable t) {
                        r.a.error("ERROR", t);
                    }
                }
            });
        }
        if (this.g) {
            this.c.post(new Runnable() { // from class: iqzone.r.7
                @Override // java.lang.Runnable
                public void run() {
                    r.this.videoCompleted(true);
                }
            });
        }
    }
}
