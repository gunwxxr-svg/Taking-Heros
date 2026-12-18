package iqzone;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.google.android.bee7.repackaged.exoplayer.C;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Locale;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: Overlay.java */
/* JADX INFO: loaded from: classes3.dex */
public class ev {
    private static final Logger a = null;
    private final WindowManager b;
    private final Handler d;
    private final Context e;
    private final OrientationEventListener f;
    private final RelativeLayout g;
    private volatile b h;
    private volatile int i;
    private final kx j;
    private final a c = new a();
    private eu k = eu.c;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ev;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ev;-><clinit>()V");
            safedk_ev_clinit_0d61f0508de93cc3c8cfc46fbfa864ab();
            startTimeStats.stopMeasure("Liqzone/ev;-><clinit>()V");
        }
    }

    static void safedk_ev_clinit_0d61f0508de93cc3c8cfc46fbfa864ab() {
        a = LoggerFactory.getLogger(ev.class);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: Overlay.java */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class b {
        public static final b a = null;
        public static final b b = null;
        public static final b c = null;
        public static final b d = null;
        private static final /* synthetic */ b[] e = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ev$b;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ev$b;-><clinit>()V");
            safedk_ev$b_clinit_8717e5d18e08ae024dffc47a4e12bd8b();
            startTimeStats.stopMeasure("Liqzone/ev$b;-><clinit>()V");
        }

        private b(String str, int i) {
            super(str, i);
        }

        static void safedk_ev$b_clinit_8717e5d18e08ae024dffc47a4e12bd8b() {
            a = new b("TOUCHABLE_NOT_TRANSPARENT", 0);
            b = new b("TOUCHABLE_NOT_TRANSPARENT_BEHIND", 1);
            c = new b("NOT_TOUCHABLE_CLEAR", 2);
            d = new b("NOT_TOUCHABLE_NOT_TRANSPARENT_BEHIND", 3);
            e = new b[]{a, b, c, d};
        }

        public static b valueOf(String name) {
            return (b) Enum.valueOf(b.class, name);
        }

        public static b[] values() {
            return (b[]) e.clone();
        }
    }

    public static boolean a(WindowManager windowManager) {
        int[] dimensions = b(windowManager);
        DisplayMetrics dm = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(dm);
        double x = Math.pow(dimensions[0] / dm.xdpi, 2.0d);
        double y = Math.pow(dimensions[1] / dm.ydpi, 2.0d);
        double screenInches = Math.sqrt(x + y);
        boolean returnVal = screenInches >= 7.0d;
        a.debug("istablet = " + returnVal);
        return returnVal;
    }

    private static int[] b(WindowManager windowManager) {
        Display display = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getMetrics(displayMetrics);
        int[] returnVal = {displayMetrics.widthPixels, displayMetrics.heightPixels};
        if (Build.VERSION.SDK_INT >= 14 && Build.VERSION.SDK_INT < 17) {
            try {
                returnVal[0] = ((Integer) Display.class.getMethod("getRawWidth", new Class[0]).invoke(display, new Object[0])).intValue();
                returnVal[1] = ((Integer) Display.class.getMethod("getRawHeight", new Class[0]).invoke(display, new Object[0])).intValue();
            } catch (Exception ignored) {
                a.warn("ignoring this: ", (Throwable) ignored);
            }
        }
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                Point realSize = new Point();
                Display.class.getMethod("getRealSize", Point.class).invoke(display, realSize);
                returnVal[0] = realSize.x;
                returnVal[1] = realSize.y;
            } catch (Exception ignored2) {
                a.warn("ignoring this: ", (Throwable) ignored2);
            }
        }
        return returnVal;
    }

    public int a() {
        int resourceId = this.e.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (resourceId <= 0) {
            return 0;
        }
        int result = this.e.getResources().getDimensionPixelSize(resourceId);
        return result;
    }

    @SuppressLint({"NewApi"})
    public ev(final Context context, View view, final b type, final boolean ignoreLock, Executor bulkThreads) {
        this.j = new kx(new kw<Object, Object>() { // from class: iqzone.ev.1
            @Override // iqzone.kw
            public Object a(Object value) {
                ev.this.d.post(new Runnable() { // from class: iqzone.ev.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (ev.this.c.c()) {
                            WindowManager.LayoutParams params = ev.this.a(ev.this.c);
                            params.flags |= 8;
                            try {
                                if (b.b != type) {
                                    ev.a.debug("update ");
                                    ev.this.g.setBackgroundColor(-16777216);
                                    ev.a.debug("update " + params.screenOrientation);
                                    ev.this.b.updateViewLayout(ev.this.g, params);
                                }
                            } catch (Throwable t) {
                                ev.a.warn("<Overlay><20>, warning:", t);
                            }
                        }
                    }
                });
                return false;
            }
        }, bulkThreads, 500L);
        a.debug("overlay created " + this);
        for (StackTraceElement elem : Thread.currentThread().getStackTrace()) {
            a.debug("elem: " + elem);
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new RuntimeException("<Overlay><1>, You must create the overlay in the main thread.");
        }
        this.h = type;
        this.d = new ku();
        this.e = context;
        this.g = new RelativeLayout(context);
        this.b = (WindowManager) context.getSystemService("window");
        this.g.setPadding(0, a(), 0, 0);
        RelativeLayout relativeLayout = this.g;
        if (view != null) {
            relativeLayout.addView(view, -1, -1);
        }
        this.i = this.b.getDefaultDisplay().getRotation();
        final String phoneModel = Build.MODEL.toLowerCase(Locale.getDefault());
        this.f = new OrientationEventListener(context) { // from class: iqzone.ev.2
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int orientation) {
                int landscapeUpperBound;
                int landscapeLowerBound;
                int revLandscapeUpperBound;
                int revLandscapeLowerBound;
                int portraitUpperBound;
                int portraitLowerBound;
                int revPortraitUpperBound;
                int revPortraitLowerBound;
                int newOrientation;
                if (orientation == -1) {
                }
                boolean orientationLocked = false;
                try {
                    orientationLocked = Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation") == 0;
                    if (!ignoreLock && orientationLocked) {
                        return;
                    }
                } catch (Settings.SettingNotFoundException e) {
                    ev.a.error("<Overlay><2>, SETTING NOT FOUND:", (Throwable) e);
                }
                if (ev.a(ev.this.b) && (orientation = orientation - 90) < 0) {
                    orientation += 360;
                }
                if (ev.this.k != eu.a) {
                    if (ev.this.k == eu.b) {
                        landscapeUpperBound = 330;
                        landscapeLowerBound = 200;
                        revLandscapeUpperBound = GridNativeAdView.MIN_CELL_SIZE_IN_DP;
                        revLandscapeLowerBound = 70;
                        portraitUpperBound = Integer.MIN_VALUE;
                        portraitLowerBound = Integer.MIN_VALUE;
                        revPortraitUpperBound = Integer.MIN_VALUE;
                        revPortraitLowerBound = Integer.MIN_VALUE;
                    } else {
                        landscapeUpperBound = com.safedk.android.internal.c.a;
                        landscapeLowerBound = PsExtractor.VIDEO_STREAM_MASK;
                        revLandscapeUpperBound = 120;
                        revLandscapeLowerBound = 60;
                        portraitUpperBound = 30;
                        portraitLowerBound = 330;
                        revPortraitUpperBound = 210;
                        revPortraitLowerBound = 150;
                    }
                } else {
                    landscapeUpperBound = Integer.MIN_VALUE;
                    landscapeLowerBound = Integer.MIN_VALUE;
                    revLandscapeUpperBound = Integer.MIN_VALUE;
                    revLandscapeLowerBound = Integer.MIN_VALUE;
                    portraitUpperBound = 80;
                    portraitLowerBound = 350;
                    revPortraitUpperBound = 260;
                    revPortraitLowerBound = 170;
                }
                if ((orientation >= portraitLowerBound || orientation <= portraitUpperBound) && portraitUpperBound != Integer.MIN_VALUE) {
                    newOrientation = 1;
                } else if (orientation >= revLandscapeLowerBound && orientation < revLandscapeUpperBound) {
                    if (phoneModel.toLowerCase().equals("kfthwi")) {
                        newOrientation = 0;
                        ev.a.debug("kindle model code hit");
                    } else {
                        newOrientation = 8;
                    }
                } else if (orientation >= revPortraitLowerBound && orientation < revPortraitUpperBound) {
                    ev.a.debug("orientationLocked " + orientationLocked);
                    if ((Build.VERSION.SDK_INT >= 14 || ev.a(ev.this.b)) && !orientationLocked) {
                        ev.a.debug("rev port detected");
                        newOrientation = 9;
                    } else {
                        ev.a.debug("rev previous orientation");
                        newOrientation = ev.this.i;
                    }
                } else if (orientation < landscapeLowerBound || orientation >= landscapeUpperBound) {
                    newOrientation = ev.this.i;
                } else if (!phoneModel.toLowerCase().equals("gt-p3113")) {
                    if (ev.a(ev.this.b)) {
                        newOrientation = 6;
                    } else if (phoneModel.toLowerCase().equals("kfthwi")) {
                        newOrientation = 8;
                        ev.a.debug("kindle model code hit");
                    } else if (Build.VERSION.SDK_INT == 10 || Build.VERSION.SDK_INT == 9) {
                        ev.a.debug("gingerbread sensor landscape");
                        newOrientation = 6;
                    } else {
                        newOrientation = 0;
                    }
                } else {
                    newOrientation = 0;
                    ev.a.debug("galaxy tablet landscape flip");
                }
                if (ev.this.i != newOrientation) {
                    ev.this.i = newOrientation;
                    ev.this.j.a();
                }
            }
        };
    }

    public void a(int x) {
        this.c.c(x);
        f();
    }

    public void b(int y) {
        this.c.d(y);
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WindowManager.LayoutParams a(a states) {
        WindowManager.LayoutParams params = new WindowManager.LayoutParams();
        if (this.h == b.b) {
            params.type = 2002;
        } else if (this.h == b.c) {
            params.type = 2013;
            params.alpha = 1.0f;
        } else if (this.h == b.d) {
            params.type = 2013;
            params.alpha = 0.0f;
        } else {
            params.type = 2002;
        }
        params.width = states.b();
        params.height = states.a();
        params.screenOrientation = this.i;
        params.x = -1;
        params.y = -1;
        if (this.h == b.c || this.h == b.d) {
            params.flags = params.flags | 8 | 16;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            params.flags |= Integer.MIN_VALUE;
        } else if (Build.VERSION.SDK_INT >= 19) {
            params.flags |= C.SAMPLE_FLAG_DECODE_ONLY;
            params.flags |= 67108864;
        }
        return params;
    }

    public void b() {
        a((kw<Void, Boolean>) null, (kw<Void, Void>) null);
    }

    public void a(kw<Void, Boolean> onDone, kw<Void, Void> onHidden) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new RuntimeException("<Overlay><3>, You can only show an overlay from the main thread");
        }
        a.debug("doing show 1 " + System.currentTimeMillis());
        if (!this.c.c()) {
            this.f.enable();
            this.c.a(true);
            a.debug("doing show 2 " + System.currentTimeMillis());
            WindowManager.LayoutParams params = a(this.c);
            try {
                this.g.setBackgroundColor(-16777216);
                a.debug("show " + params.screenOrientation);
                this.b.addView(this.g, params);
                this.g.setTag(onHidden);
                if (onDone != null) {
                    onDone.a(true);
                    return;
                }
                return;
            } catch (Throwable t) {
                a.error("<Overlay><4>, ERROR:", t);
                this.c.a(false);
                if (onDone != null) {
                    onDone.a(false);
                    return;
                }
                return;
            }
        }
        if (onDone != null) {
            onDone.a(true);
        }
    }

    private void f() {
        if (this.c.c()) {
            Runnable runnable = new Runnable() { // from class: iqzone.ev.3
                @Override // java.lang.Runnable
                public void run() {
                    WindowManager.LayoutParams params = ev.this.a(ev.this.c);
                    try {
                        ev.this.g.setBackgroundColor(-16777216);
                        ev.a.debug("update method " + params.screenOrientation);
                        ev.this.b.updateViewLayout(ev.this.g, params);
                        ev.this.d();
                    } catch (Throwable t) {
                        ev.a.warn("<Overlay><31>, warning:", t);
                    }
                }
            };
            if (Looper.getMainLooper() != Looper.myLooper()) {
                new ku(Looper.getMainLooper()).post(runnable);
            } else {
                runnable.run();
            }
        }
    }

    public void c() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new RuntimeException("<Overlay><6>, You can only hide an overlay from the main thread");
        }
        this.c.a(false);
        this.f.disable();
        if (this.g != null) {
            try {
                a.debug("hide");
                this.b.removeViewImmediate(this.g);
                Object tag = this.g.getTag();
                if (tag instanceof kw) {
                    kw<Void, Void> onHidden = (kw) tag;
                    this.g.setTag(null);
                    onHidden.a(null);
                }
            } catch (Throwable t) {
                a.warn("<Overlay><33>, warning:", t);
            }
        }
    }

    public void c(int height) {
        this.c.a(height);
        f();
    }

    public void d(int width) {
        this.c.b(width);
        f();
    }

    /* JADX INFO: compiled from: Overlay.java */
    /* JADX INFO: loaded from: classes2.dex */
    static class a {
        private volatile int a;
        private volatile int b;
        private volatile int c;
        private volatile int d;
        private volatile boolean e;

        private a() {
        }

        public int a() {
            return this.a;
        }

        public void a(int height) {
            this.a = height;
        }

        public int b() {
            return this.b;
        }

        public void b(int width) {
            this.b = width;
        }

        public void c(int x) {
            this.c = x;
        }

        public void d(int y) {
            this.d = y;
        }

        public boolean c() {
            return this.e;
        }

        public void a(boolean shown) {
            this.e = shown;
        }
    }

    public void d() {
    }
}
