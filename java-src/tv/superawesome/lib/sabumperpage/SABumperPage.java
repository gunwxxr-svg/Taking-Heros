package tv.superawesome.lib.sabumperpage;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SuperAwesomeCameraBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class SABumperPage extends Activity {
    private static final int BIG_LOGO_ID = 18878482;
    private static final int BIG_TEXT_ID = 2172753;
    private static final int MAX_TIMER = 3;
    private static final int SMALL_LOGO_ID = 2171169;
    private static final int SMALL_TEXT_ID = 2171217;
    private static Drawable appIcon = null;
    private static String appName = null;
    private static final String bigTextString = "Bye! You’re now leaving ";
    private static final String defaultBigTextString = "Bye! You’re now leaving this app.";
    private static Interface listener = null;
    private static final String smallTextString = "A new site will open in %ld seconds. Remember to stay safe online and don’t share your username or password with anyone!";
    private Handler handler;
    private Runnable runnable;

    public interface Interface {
        void didEndBumper();
    }

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sabumperpage/SABumperPage;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sabumperpage/SABumperPage;-><clinit>()V");
            safedk_SABumperPage_clinit_fd44b8dc2bda895d5fee859b4ac51f33();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sabumperpage/SABumperPage;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SABumperPage() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sabumperpage/SABumperPage;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sabumperpage/SABumperPage;-><init>()V");
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "tv.superawesome");
        SuperAwesomeCameraBridge.activityStartActivity(p0, p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("tv.superawesome");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sabumperpage/SABumperPage;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sabumperpage/SABumperPage;->onCreate(Landroid/os/Bundle;)V");
            safedk_SABumperPage_onCreate_a143a265dba53eb70bcef40ba60e600f(savedInstanceState);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sabumperpage/SABumperPage;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    private SABumperPage(StartTimeStats p1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sabumperpage/SABumperPage;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sabumperpage/SABumperPage;-><init>()V")) {
            this.handler = null;
            this.runnable = null;
        }
    }

    static void safedk_SABumperPage_clinit_fd44b8dc2bda895d5fee859b4ac51f33() {
        appName = null;
        appIcon = null;
        listener = new Interface() { // from class: tv.superawesome.lib.sabumperpage.SABumperPage.1
            @Override // tv.superawesome.lib.sabumperpage.SABumperPage.Interface
            public void didEndBumper() {
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0223  */
    /* JADX WARN: Code duplicated, block: B:9:0x021c  */
    protected void safedk_SABumperPage_onCreate_a143a265dba53eb70bcef40ba60e600f(Bundle p0) {
        super.onCreate(p0);
        getWindow().setFlags(32, 32);
        getWindow().setFlags(262144, 262144);
        float density = getResources().getDisplayMetrics().density;
        SABumperPageBackground sABumperPageBackground = new SABumperPageBackground(this);
        sABumperPageBackground.setLayoutParams(new ActionBar.LayoutParams(-1, -1));
        sABumperPageBackground.setBackground(new BitmapDrawable(getResources(), SABumperPageImageUtils.backgroundImage()));
        Drawable fullDrawable = appIcon;
        ImageView bigLogo = new ImageView(this);
        bigLogo.setId(BIG_LOGO_ID);
        bigLogo.setImageDrawable(fullDrawable);
        RelativeLayout.LayoutParams bigLogoLayout = new RelativeLayout.LayoutParams(-1, (int) (40.0f * density));
        bigLogoLayout.setMargins((int) (12.0f * density), (int) (12.0f * density), (int) (12.0f * density), (int) (12.0f * density));
        bigLogo.setLayoutParams(bigLogoLayout);
        ImageView smallLogo = new ImageView(this);
        smallLogo.setId(SMALL_LOGO_ID);
        smallLogo.setImageDrawable(new BitmapDrawable(getResources(), SABumperPageImageUtils.poweredByImage()));
        smallLogo.setBaselineAlignBottom(true);
        RelativeLayout.LayoutParams smallLogoLayout = new RelativeLayout.LayoutParams(-1, (int) (24.0f * density));
        smallLogoLayout.setMargins((int) (12.0f * density), (int) (12.0f * density), (int) (12.0f * density), (int) (12.0f * density));
        smallLogoLayout.addRule(12);
        smallLogo.setLayoutParams(smallLogoLayout);
        final TextView smallText = new TextView(this);
        smallText.setId(SMALL_TEXT_ID);
        smallText.setText(smallTextString.replace("%ld", "3"));
        smallText.setTextColor(-1);
        smallText.setTextSize(12.0f);
        smallText.setGravity(17);
        RelativeLayout.LayoutParams smallTextLayout = new RelativeLayout.LayoutParams(-1, -2);
        smallTextLayout.setMargins((int) (24.0f * density), 0, (int) (24.0f * density), (int) (10.0f * density));
        smallTextLayout.addRule(2, SMALL_LOGO_ID);
        smallText.setLayoutParams(smallTextLayout);
        String fullText = appName != null ? bigTextString + appName : defaultBigTextString;
        TextView bigText = new TextView(this);
        bigText.setId(BIG_TEXT_ID);
        bigText.setText(fullText);
        bigText.setTextColor(-1);
        bigText.setTextSize(14.0f);
        bigText.setTypeface(null, 1);
        bigText.setGravity(17);
        RelativeLayout.LayoutParams bigTextLayout = new RelativeLayout.LayoutParams(-1, -2);
        bigTextLayout.setMargins((int) (24.0f * density), 0, (int) (24.0f * density), (int) (10.0f * density));
        bigTextLayout.addRule(2, SMALL_TEXT_ID);
        bigText.setLayoutParams(bigTextLayout);
        if (bigLogo != null) {
            sABumperPageBackground.addView(bigLogo);
            if (smallLogo != null) {
                sABumperPageBackground.addView(smallLogo);
                if (smallText != null) {
                    sABumperPageBackground.addView(smallText);
                    if (bigText != null) {
                    }
                }
            } else {
                sABumperPageBackground.addView(smallText);
                if (bigText != null) {
                }
            }
            setContentView(sABumperPageBackground);
            final int[] countdown = {3};
            this.handler = new Handler();
            this.runnable = new Runnable() { // from class: tv.superawesome.lib.sabumperpage.SABumperPage.2
                @Override // java.lang.Runnable
                public void run() {
                    if (countdown[0] <= 0) {
                        if (SABumperPage.listener != null) {
                            SABumperPage.listener.didEndBumper();
                        }
                        SABumperPage.this.finish();
                    } else {
                        int[] iArr = countdown;
                        iArr[0] = iArr[0] - 1;
                        smallText.setText(SABumperPage.smallTextString.replace("%ld", "" + countdown[0]));
                        SABumperPage.this.handler.postDelayed(SABumperPage.this.runnable, 1000L);
                    }
                }
            };
            this.handler.postDelayed(this.runnable, 1000L);
        }
        sABumperPageBackground.addView(smallLogo);
        if (smallText != null) {
            sABumperPageBackground.addView(smallText);
            if (bigText != null) {
            }
        }
        setContentView(sABumperPageBackground);
        final int[] countdown2 = {3};
        this.handler = new Handler();
        this.runnable = new Runnable() { // from class: tv.superawesome.lib.sabumperpage.SABumperPage.2
            @Override // java.lang.Runnable
            public void run() {
                if (countdown2[0] <= 0) {
                    if (SABumperPage.listener != null) {
                        SABumperPage.listener.didEndBumper();
                    }
                    SABumperPage.this.finish();
                } else {
                    int[] iArr = countdown2;
                    iArr[0] = iArr[0] - 1;
                    smallText.setText(SABumperPage.smallTextString.replace("%ld", "" + countdown2[0]));
                    SABumperPage.this.handler.postDelayed(SABumperPage.this.runnable, 1000L);
                }
            }
        };
        this.handler.postDelayed(this.runnable, 1000L);
        sABumperPageBackground.addView(bigText);
        setContentView(sABumperPageBackground);
        final int[] countdown3 = {3};
        this.handler = new Handler();
        this.runnable = new Runnable() { // from class: tv.superawesome.lib.sabumperpage.SABumperPage.2
            @Override // java.lang.Runnable
            public void run() {
                if (countdown3[0] <= 0) {
                    if (SABumperPage.listener != null) {
                        SABumperPage.listener.didEndBumper();
                    }
                    SABumperPage.this.finish();
                } else {
                    int[] iArr = countdown3;
                    iArr[0] = iArr[0] - 1;
                    smallText.setText(SABumperPage.smallTextString.replace("%ld", "" + countdown3[0]));
                    SABumperPage.this.handler.postDelayed(SABumperPage.this.runnable, 1000L);
                }
            }
        };
        this.handler.postDelayed(this.runnable, 1000L);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.handler != null && this.runnable != null) {
            this.handler.removeCallbacks(this.runnable);
        }
        super.onBackPressed();
    }

    public static void play(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) SABumperPage.class);
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, intent);
    }

    public static void overrideName(String name) {
        appName = name;
    }

    public static void overrideLogo(Drawable drawable) {
        appIcon = drawable;
    }

    public static void setListener(Interface lis) {
        listener = lis;
    }
}
