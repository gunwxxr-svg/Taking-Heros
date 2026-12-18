package tv.superawesome.lib.sabumperpage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class SABumperPageBackground extends RelativeLayout {
    /* JADX WARN: Illegal instructions before constructor call */
    public SABumperPageBackground(Context context) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sabumperpage/SABumperPageBackground;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sabumperpage/SABumperPageBackground;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SABumperPageBackground(Context context, AttributeSet attrs) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sabumperpage/SABumperPageBackground;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sabumperpage/SABumperPageBackground;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SABumperPageBackground(Context context, AttributeSet attrs, int defStyleAttr) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sabumperpage/SABumperPageBackground;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sabumperpage/SABumperPageBackground;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sabumperpage/SABumperPageBackground;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sabumperpage/SABumperPageBackground;->onMeasure(II)V");
            safedk_SABumperPageBackground_onMeasure_d417853b577aa2acdcb5ab683bbf942c(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sabumperpage/SABumperPageBackground;->onMeasure(II)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SABumperPageBackground(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sabumperpage/SABumperPageBackground;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sabumperpage/SABumperPageBackground;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SABumperPageBackground(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sabumperpage/SABumperPageBackground;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sabumperpage/SABumperPageBackground;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SABumperPageBackground(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sabumperpage/SABumperPageBackground;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sabumperpage/SABumperPageBackground;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3);
        }
    }

    protected void safedk_SABumperPageBackground_onMeasure_d417853b577aa2acdcb5ab683bbf942c(int p0, int p1) {
        int size;
        int widthMode = View.MeasureSpec.getMode(p0);
        int widthSize = View.MeasureSpec.getSize(p0);
        int heightMode = View.MeasureSpec.getMode(p1);
        int heightSize = View.MeasureSpec.getSize(p1);
        if (widthMode == 1073741824 && widthSize > 0) {
            size = widthSize;
        } else {
            size = ((heightMode != 1073741824 || heightSize <= 0) && widthSize < heightSize) ? widthSize : heightSize;
        }
        int finalMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        super.onMeasure(finalMeasureSpec, finalMeasureSpec);
    }
}
