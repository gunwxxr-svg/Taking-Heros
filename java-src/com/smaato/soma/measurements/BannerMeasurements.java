package com.smaato.soma.measurements;

import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.BaseView;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.toaster.ToasterLayout;

/* JADX INFO: loaded from: classes.dex */
public class BannerMeasurements {
    private static final int DELAY = 3000;
    private static final int MIN_BANNER_HEIGHT = 50;
    private static final int MIN_BANNER_WIDTH = 320;
    private static final int THREE_SECONDS = 3000;
    private static BannerMeasurements instance;
    private static long lastRequestTime;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/measurements/BannerMeasurements;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/measurements/BannerMeasurements;-><clinit>()V");
            safedk_BannerMeasurements_clinit_455182788275c0889813277a8651e05b();
            startTimeStats.stopMeasure("Lcom/smaato/soma/measurements/BannerMeasurements;-><clinit>()V");
        }
    }

    static void safedk_BannerMeasurements_clinit_455182788275c0889813277a8651e05b() {
        lastRequestTime = 0L;
    }

    private BannerMeasurements() {
    }

    public static final BannerMeasurements getInstance() {
        if (instance == null) {
            instance = new BannerMeasurements();
        }
        return instance;
    }

    @Deprecated
    public final boolean canRequest() {
        return true;
    }

    @Deprecated
    public final void didRequest() {
    }

    public final void didView() {
        lastRequestTime = System.currentTimeMillis();
    }

    public final void didClick() {
        if (System.currentTimeMillis() - lastRequestTime <= RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS) {
            Reporter.getInstance().report(FraudesType.AUTO_CLICK);
        }
    }

    /* JADX INFO: renamed from: com.smaato.soma.measurements.BannerMeasurements$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass1 extends CrashReportTemplate<Void> {
        final /* synthetic */ BaseView val$baseView;

        AnonymousClass1(BaseView baseView) {
            this.val$baseView = baseView;
        }

        @Override // com.smaato.soma.CrashReportTemplate
        public Void process() throws Exception {
            final boolean isOnTop;
            Handler h = new Handler();
            if (!BannerMeasurements.this.isOnScreen(this.val$baseView)) {
                Runnable r = new Runnable() { // from class: com.smaato.soma.measurements.BannerMeasurements.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.measurements.BannerMeasurements.1.1.1
                            @Override // com.smaato.soma.CrashReportTemplate
                            public Void process() throws Exception {
                                if (!BannerMeasurements.this.isOnScreen(AnonymousClass1.this.val$baseView)) {
                                    Reporter.getInstance().report(FraudesType.BANNER_OFF_SCREEN);
                                    return null;
                                }
                                return null;
                            }
                        }.execute();
                    }
                };
                h.postDelayed(r, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
            }
            if (!BannerMeasurements.this.hasCorrectDimension(this.val$baseView)) {
                Runnable r2 = new Runnable() { // from class: com.smaato.soma.measurements.BannerMeasurements.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.measurements.BannerMeasurements.1.2.1
                            @Override // com.smaato.soma.CrashReportTemplate
                            public Void process() throws Exception {
                                if (!BannerMeasurements.this.hasCorrectDimension(AnonymousClass1.this.val$baseView)) {
                                    Reporter.getInstance().report(FraudesType.BANNER_DIMENSION);
                                    return null;
                                }
                                return null;
                            }
                        }.execute();
                    }
                };
                h.postDelayed(r2, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
            }
            if (!(this.val$baseView instanceof ToasterLayout) && !(isOnTop = BannerMeasurements.this.isOnTop(this.val$baseView))) {
                Runnable r3 = new Runnable() { // from class: com.smaato.soma.measurements.BannerMeasurements.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.measurements.BannerMeasurements.1.3.1
                            @Override // com.smaato.soma.CrashReportTemplate
                            public Void process() throws Exception {
                                if (!isOnTop) {
                                    Reporter.getInstance().report(FraudesType.BANNER_OVERLAP);
                                    return null;
                                }
                                return null;
                            }
                        }.execute();
                    }
                };
                h.postDelayed(r3, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
            }
            return null;
        }
    }

    public final void verifyBannerDisplay(BaseView baseView) {
        new AnonymousClass1(baseView).execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isOnTop(BaseView baseView) {
        ViewGroup vg = (ViewGroup) baseView.getParent();
        if (vg == null) {
            return false;
        }
        for (int i = 0; i < vg.getChildCount(); i++) {
            if (vg.getChildAt(i) != baseView && isOverlap(baseView, vg.getChildAt(i))) {
                return false;
            }
        }
        return true;
    }

    private boolean isOverlap(BaseView baseView, View childAt) {
        Rect r1 = new Rect(baseView.getLeft(), baseView.getTop(), baseView.getRight(), baseView.getBottom());
        Rect r2 = new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
        return Rect.intersects(r1, r2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasCorrectDimension(BaseView baseView) {
        return baseView.getWidth() >= 320 || baseView.getHeight() >= 50;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isOnScreen(BaseView baseView) {
        Rect r2 = new Rect(baseView.getLeft(), baseView.getTop(), baseView.getRight(), baseView.getBottom());
        return baseView.getGlobalVisibleRect(r2);
    }
}
