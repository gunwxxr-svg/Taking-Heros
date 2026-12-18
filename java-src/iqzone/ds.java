package iqzone;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: DynamicResizingHolder.java */
/* JADX INFO: loaded from: classes3.dex */
public class ds extends RelativeLayout {
    private static final Logger a = null;
    private final int b;
    private final int c;
    private final View d;
    private final kw<Void, Void> e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ds;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ds;-><clinit>()V");
            safedk_ds_clinit_53a927558d45e2cfdae87aaf6f4df67b();
            startTimeStats.stopMeasure("Liqzone/ds;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ds(Context context, int width, int height, View internal, kw<Void, Void> kwVar) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ds;-><init>(Landroid/content/Context;IILandroid/view/View;Liqzone/kw;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, width, height, internal, kwVar, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/ds;-><init>(Landroid/content/Context;IILandroid/view/View;Liqzone/kw;)V");
    }

    private Rect a(Rect itemSize, Rect parentSize) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ds;->a(Landroid/graphics/Rect;Landroid/graphics/Rect;)Landroid/graphics/Rect;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (Rect) DexBridge.generateEmptyObject("Landroid/graphics/Rect;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/ds;->a(Landroid/graphics/Rect;Landroid/graphics/Rect;)Landroid/graphics/Rect;");
        Rect rectSafedk_ds_a_f77bb780a10742af1e30c408a310e82b = safedk_ds_a_f77bb780a10742af1e30c408a310e82b(itemSize, parentSize);
        startTimeStats.stopMeasure("Liqzone/ds;->a(Landroid/graphics/Rect;Landroid/graphics/Rect;)Landroid/graphics/Rect;");
        return rectSafedk_ds_a_f77bb780a10742af1e30c408a310e82b;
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
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ds;->onSizeChanged(IIII)V");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            super.onSizeChanged(w, h, oldw, oldh);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/ds;->onSizeChanged(IIII)V");
        safedk_ds_onSizeChanged_d879eec11456f18397b03221463f7a3a(w, h, oldw, oldh);
        startTimeStats.stopMeasure("Liqzone/ds;->onSizeChanged(IIII)V");
    }

    static void safedk_ds_clinit_53a927558d45e2cfdae87aaf6f4df67b() {
        a = LoggerFactory.getLogger(ds.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ds(Context p1, int p2, int p3, View p4, kw p5, StartTimeStats p6) {
        super(p1);
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ds;-><init>(Landroid/content/Context;IILandroid/view/View;Liqzone/kw;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/ds;-><init>(Landroid/content/Context;IILandroid/view/View;Liqzone/kw;)V")) {
            return;
        }
        super(p1);
        this.e = p5;
        this.b = p2;
        this.c = p3;
        this.d = p4;
    }

    protected void safedk_ds_onSizeChanged_d879eec11456f18397b03221463f7a3a(int p0, int p1, int p2, int p3) {
        super.onSizeChanged(p0, p1, p2, p3);
        if (this.d.getParent() == null) {
            a.debug("size changed " + p0 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + p1);
            a.debug("item size " + this.b + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.c);
            Rect parentSize = new Rect();
            parentSize.set(0, 0, p0, p1);
            Rect itemSize = new Rect();
            itemSize.set(0, 0, this.b, this.c);
            Rect filled = a(itemSize, parentSize);
            a.debug("filled " + filled.width() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + filled.height());
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(filled.width(), filled.height());
            params.addRule(13);
            View view = this.d;
            if (view != null) {
                addView(view, params);
            }
            this.e.a(null);
        }
    }

    private Rect safedk_ds_a_f77bb780a10742af1e30c408a310e82b(Rect p0, Rect p1) {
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
