package tv.superawesome.lib.savideoplayer;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import tv.superawesome.lib.sautils.SAImageUtils;

/* JADX INFO: loaded from: classes2.dex */
public class SAMediaController extends RelativeLayout {
    private static final String CHRONO_INIT_TXT = "Ad: 0";
    private static final String FIND_OUT_MORE_TXT = "Find out more »";
    public ImageView chronoBg;
    public TextView chronograph;
    private Context context;
    private ImageView mask;
    private float scale;
    private boolean shouldShowSmallClickButton;
    public Button showMore;

    /* JADX WARN: Illegal instructions before constructor call */
    public SAMediaController(Context context) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAMediaController;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAMediaController;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SAMediaController(Context context, AttributeSet attrs) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAMediaController;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAMediaController;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SAMediaController(Context context, AttributeSet attrs, int defStyleAttr) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAMediaController;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAMediaController;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    public void initialize() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAMediaController;->initialize()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAMediaController;->initialize()V");
            safedk_SAMediaController_initialize_5aa68622e1a3d45b3f38f1bfe00a6263();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAMediaController;->initialize()V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setChronographText(String text) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAMediaController;->setChronographText(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAMediaController;->setChronographText(Ljava/lang/String;)V");
            safedk_SAMediaController_setChronographText_2f4847b40cf4fd8779ba676f360fe17e(text);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAMediaController;->setChronographText(Ljava/lang/String;)V");
        }
    }

    public void setClickListener(SAVideoPlayerClickInterface listener) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAMediaController;->setClickListener(Ltv/superawesome/lib/savideoplayer/SAVideoPlayerClickInterface;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAMediaController;->setClickListener(Ltv/superawesome/lib/savideoplayer/SAVideoPlayerClickInterface;)V");
            safedk_SAMediaController_setClickListener_15aed4e3d5362ed465ab56f257aadcaa(listener);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAMediaController;->setClickListener(Ltv/superawesome/lib/savideoplayer/SAVideoPlayerClickInterface;)V");
        }
    }

    public void setShouldShowSmallClickButton(boolean value) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAMediaController;->setShouldShowSmallClickButton(Z)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAMediaController;->setShouldShowSmallClickButton(Z)V");
            safedk_SAMediaController_setShouldShowSmallClickButton_a9bdd13967cd819ff43141d20e3403c2(value);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAMediaController;->setShouldShowSmallClickButton(Z)V");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private SAMediaController(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null, 0);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAMediaController;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/savideoplayer/SAMediaController;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private SAMediaController(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAMediaController;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/savideoplayer/SAMediaController;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SAMediaController(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAMediaController;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/savideoplayer/SAMediaController;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.shouldShowSmallClickButton = false;
        this.context = null;
        this.scale = 0.0f;
        this.context = p1;
        DisplayMetrics metrics = new DisplayMetrics();
        Display display = ((Activity) p1).getWindowManager().getDefaultDisplay();
        display.getMetrics(metrics);
        this.scale = metrics.densityDpi / 160.0f;
    }

    public void safedk_SAMediaController_initialize_5aa68622e1a3d45b3f38f1bfe00a6263() {
        this.mask = new ImageView(this.context);
        this.mask.setImageBitmap(SAImageUtils.createVideoGradientBitmap());
        this.mask.setScaleType(ImageView.ScaleType.FIT_XY);
        RelativeLayout.LayoutParams maskLay = new RelativeLayout.LayoutParams(-1, (int) (31.0f * this.scale));
        maskLay.addRule(12);
        View view = this.mask;
        if (view != null) {
            addView(view, maskLay);
        }
        this.chronoBg = new ImageView(this.context);
        this.chronoBg.setImageBitmap(SAImageUtils.createBitmap(100, 52, -1, 10.0f));
        this.chronoBg.setScaleType(ImageView.ScaleType.FIT_XY);
        this.chronoBg.setAlpha(0.3f);
        RelativeLayout.LayoutParams chronoBgParams = new RelativeLayout.LayoutParams((int) (50.0f * this.scale), (int) (this.scale * 26.0f));
        chronoBgParams.addRule(12);
        chronoBgParams.setMargins((int) (this.scale * 5.0f), 0, 0, (int) (this.scale * 5.0f));
        View view2 = this.chronoBg;
        if (view2 != null) {
            addView(view2, chronoBgParams);
        }
        this.chronograph = new TextView(this.context);
        this.chronograph.setText(CHRONO_INIT_TXT);
        this.chronograph.setTextColor(-1);
        this.chronograph.setTextSize(11.0f);
        this.chronograph.setGravity(17);
        RelativeLayout.LayoutParams chronoLay = new RelativeLayout.LayoutParams((int) (50.0f * this.scale), (int) (this.scale * 26.0f));
        chronoLay.addRule(12);
        chronoLay.setMargins((int) (this.scale * 5.0f), 0, 0, (int) (this.scale * 5.0f));
        View view3 = this.chronograph;
        if (view3 != null) {
            addView(view3, chronoLay);
        }
        if (this.shouldShowSmallClickButton) {
            this.showMore = new Button(this.context);
            this.showMore.setTransformationMethod(null);
            this.showMore.setText(FIND_OUT_MORE_TXT);
            this.showMore.setTextColor(-1);
            this.showMore.setTextSize(12.0f);
            this.showMore.setBackgroundColor(0);
            this.showMore.setGravity(16);
            this.showMore.setPadding((int) (65.0f * this.scale), 0, 0, 0);
            RelativeLayout.LayoutParams showLay = new RelativeLayout.LayoutParams((int) (200.0f * this.scale), (int) (this.scale * 26.0f));
            showLay.addRule(12);
            showLay.setMargins(0, 0, 0, (int) (this.scale * 5.0f));
            View view4 = this.showMore;
            if (view4 != null) {
                addView(view4, showLay);
                return;
            }
            return;
        }
        this.showMore = new Button(this.context);
        this.showMore.setTransformationMethod(null);
        this.showMore.setBackgroundColor(0);
        ViewGroup.LayoutParams showLay2 = new RelativeLayout.LayoutParams(-1, -1);
        View view5 = this.showMore;
        if (view5 != null) {
            addView(view5, showLay2);
        }
    }

    public void safedk_SAMediaController_setShouldShowSmallClickButton_a9bdd13967cd819ff43141d20e3403c2(boolean p0) {
        this.shouldShowSmallClickButton = p0;
    }

    public void safedk_SAMediaController_setChronographText_2f4847b40cf4fd8779ba676f360fe17e(String p0) {
        if (this.chronograph != null) {
            this.chronograph.setText(p0);
        }
    }

    public void safedk_SAMediaController_setClickListener_15aed4e3d5362ed465ab56f257aadcaa(SAVideoPlayerClickInterface p0) {
        this.showMore.setOnClickListener(p0);
    }
}
