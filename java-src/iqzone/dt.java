package iqzone;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: DynamicResizingHolderScaled.java */
/* JADX INFO: loaded from: classes3.dex */
public class dt extends RelativeLayout {
    private static final Logger a = null;
    private final int b;
    private final int c;
    private final View d;
    private final kw<Void, Void> e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dt;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dt;-><clinit>()V");
            safedk_dt_clinit_da4e50bf17d499358ae47aca4a4047a3();
            startTimeStats.stopMeasure("Liqzone/dt;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public dt(Context context, int width, int height, View internal, kw<Void, Void> kwVar) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dt;-><init>(Landroid/content/Context;IILandroid/view/View;Liqzone/kw;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, width, height, internal, kwVar, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/dt;-><init>(Landroid/content/Context;IILandroid/view/View;Liqzone/kw;)V");
    }

    private Rect a(Rect itemSize, Rect parentSize) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dt;->a(Landroid/graphics/Rect;Landroid/graphics/Rect;)Landroid/graphics/Rect;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (Rect) DexBridge.generateEmptyObject("Landroid/graphics/Rect;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/dt;->a(Landroid/graphics/Rect;Landroid/graphics/Rect;)Landroid/graphics/Rect;");
        Rect rectSafedk_dt_a_01a464e72baf084c1c442467810e8f59 = safedk_dt_a_01a464e72baf084c1c442467810e8f59(itemSize, parentSize);
        startTimeStats.stopMeasure("Liqzone/dt;->a(Landroid/graphics/Rect;Landroid/graphics/Rect;)Landroid/graphics/Rect;");
        return rectSafedk_dt_a_01a464e72baf084c1c442467810e8f59;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dt;->onSizeChanged(IIII)V");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            super.onSizeChanged(w, h, oldw, oldh);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/dt;->onSizeChanged(IIII)V");
        safedk_dt_onSizeChanged_37044ef49feba238d161d9b19471eaa6(w, h, oldw, oldh);
        startTimeStats.stopMeasure("Liqzone/dt;->onSizeChanged(IIII)V");
    }

    static void safedk_dt_clinit_da4e50bf17d499358ae47aca4a4047a3() {
        a = LoggerFactory.getLogger(dt.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private dt(Context p1, int p2, int p3, View p4, kw p5, StartTimeStats p6) {
        super(p1);
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dt;-><init>(Landroid/content/Context;IILandroid/view/View;Liqzone/kw;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/dt;-><init>(Landroid/content/Context;IILandroid/view/View;Liqzone/kw;)V")) {
            return;
        }
        super(p1);
        a.debug("dynamic " + p4.getParent());
        this.e = p5;
        this.b = p2;
        this.c = p3;
        this.d = p4;
    }

    protected void safedk_dt_onSizeChanged_37044ef49feba238d161d9b19471eaa6(int p0, int p1, int p2, int p3) {
        super.onSizeChanged(p0, p1, p2, p3);
        a.debug("Size changed " + this.d.getParent());
        if (this.d.getParent() == null) {
            a.debug("size changed " + p0 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + p1);
            a.debug("item size " + this.b + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.c);
            Rect parentSize = new Rect();
            parentSize.set(0, 0, p0, p1);
            Rect itemSize = new Rect();
            itemSize.set(0, 0, this.b, this.c);
            Rect filled = a(itemSize, parentSize);
            a.debug("filled " + filled.width() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + filled.height());
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(itemSize.width(), itemSize.height());
            params.addRule(13);
            if (Build.VERSION.SDK_INT >= 11) {
                float scaleX = filled.width() / itemSize.width();
                float scaleY = filled.height() / itemSize.height();
                a.debug("scalingX " + scaleX);
                a.debug("scalingY " + scaleY);
                this.d.setScaleX(scaleX);
                this.d.setScaleY(scaleY);
            }
            View view = this.d;
            if (view != null) {
                addView(view, params);
            }
            this.e.a(null);
        }
    }

    private Rect safedk_dt_a_01a464e72baf084c1c442467810e8f59(Rect p0, Rect p1) {
        int newWidth;
        int newHeight;
        double imageAspect = p0.width() / p0.height();
        double selfAspect = p1.width() / p1.height();
        a.debug("aspects " + imageAspect + " self " + selfAspect);
        if (imageAspect > selfAspect) {
            a.debug("image aspect bigger than self");
            newWidth = (int) (((double) p1.height()) * imageAspect);
            newHeight = p1.height();
        } else {
            a.debug("self aspect bigger");
            newWidth = p1.width();
            newHeight = (int) (((double) p1.width()) * (1.0d / imageAspect));
        }
        Rect returnVal = new Rect();
        returnVal.set(0, 0, newWidth, newHeight);
        if (returnVal.width() > p1.width()) {
            returnVal.set(0, 0, p1.width(), (returnVal.height() * p1.width()) / returnVal.width());
        } else if (returnVal.height() > p1.height()) {
            returnVal.set(0, 0, (returnVal.width() * p1.height()) / returnVal.height(), p1.height());
        }
        return returnVal;
    }
}
