package iqzone;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: CloseButtonHider.java */
/* JADX INFO: loaded from: classes4.dex */
public class hb {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hb;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hb;-><clinit>()V");
            safedk_hb_clinit_58d754f44947ccb36ad4bbf19ca86fed();
            startTimeStats.stopMeasure("Liqzone/hb;-><clinit>()V");
        }
    }

    static void safedk_hb_clinit_58d754f44947ccb36ad4bbf19ca86fed() {
        a = LoggerFactory.getLogger(hb.class);
    }

    public static void a(final View view, Map<String, String> properties) {
        try {
            if (!a((ViewGroup) view.getRootView())) {
                return;
            }
        } catch (Exception e) {
            a.debug("close button FAILED EXCEPTION: " + e);
        }
        final nf stopWatch = new nf();
        stopWatch.a();
        try {
            final double videoCloseDuration = Double.valueOf(properties.get("HIDE_VIDEO_CLOSE_NONVAST")).doubleValue();
            if (videoCloseDuration > 0.0d) {
                final Handler handler = new af(Looper.getMainLooper());
                Runnable r = new Runnable() { // from class: iqzone.hb.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            final View closeButton2 = view.getRootView().findViewById(ey.c);
                            closeButton2.setVisibility(4);
                            Runnable durationChecker = new Runnable() { // from class: iqzone.hb.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        if (stopWatch.c() / 1000 > videoCloseDuration) {
                                            closeButton2.setVisibility(0);
                                        } else {
                                            handler.postDelayed(this, 100L);
                                        }
                                    } catch (Exception e2) {
                                        hb.a.error("close button loop failed. ERROR: ", (Throwable) e2);
                                    }
                                }
                            };
                            handler.post(durationChecker);
                        } catch (Exception e2) {
                            hb.a.error("Close Button Retreive/Hide Failed: ERROR: ", (Throwable) e2);
                        }
                    }
                };
                handler.postDelayed(r, 1000L);
            }
        } catch (Exception e2) {
            a.error("Close Button Outer Failed: ERROR: ", (Throwable) e2);
        }
    }

    private static boolean a(ViewGroup parentView) {
        int numChildViews = parentView.getChildCount();
        for (int i = 0; i < numChildViews; i++) {
            View childView = parentView.getChildAt(i);
            if ((childView instanceof ViewGroup) && b((ViewGroup) childView)) {
                return true;
            }
        }
        return false;
    }

    private static boolean b(ViewGroup childView) {
        View closeButton2 = childView.findViewById(ey.c);
        return closeButton2 != null;
    }
}
