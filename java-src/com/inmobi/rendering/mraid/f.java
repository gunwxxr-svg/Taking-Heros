package com.inmobi.rendering.mraid;

import android.R;
import android.support.v4.view.GravityCompat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.inmobi.rendering.CustomView;
import com.inmobi.rendering.RenderView;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: MraidResizeProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    private static final String d = null;
    public RenderView a;
    public ViewGroup b;
    public int c;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/f;-><clinit>()V");
            safedk_f_clinit_a7025ed3ac9a99141578292b888590b7();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/f;-><clinit>()V");
        }
    }

    static void safedk_f_clinit_a7025ed3ac9a99141578292b888590b7() {
        d = f.class.getSimpleName();
    }

    public f(RenderView renderView) {
        this.a = renderView;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x015e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0165  */
    /* JADX WARN: Code duplicated, block: B:49:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:51:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:54:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:60:0x01e2  */
    public final void a() {
        int i;
        int i2;
        int[] iArr;
        if (this.b == null) {
            this.b = (ViewGroup) this.a.getParent();
            this.c = this.b.indexOfChild(this.a);
        }
        h resizeProperties = this.a.getResizeProperties();
        FrameLayout frameLayout = new FrameLayout(this.a.getContainerContext());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(this.a.getWidth(), this.a.getHeight());
        frameLayout.setId(65535);
        ViewGroup viewGroup = this.b;
        int i3 = this.c;
        if (frameLayout != null) {
            viewGroup.addView(frameLayout, i3, layoutParams);
        }
        this.b.removeView(this.a);
        float f = com.inmobi.commons.core.utilities.b.c.a().c;
        int i4 = (int) ((resizeProperties.b * f) + 0.5f);
        int i5 = (int) ((f * resizeProperties.c) + 0.5f);
        FrameLayout frameLayout2 = (FrameLayout) this.b.getRootView().findViewById(R.id.content);
        FrameLayout frameLayout3 = new FrameLayout(this.a.getContainerContext());
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        RelativeLayout relativeLayout = new RelativeLayout(this.a.getContainerContext());
        ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i4, i5);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(i4, i5);
        frameLayout3.setId(65534);
        if (this.a.getParent() != null) {
            ((ViewGroup) this.a.getParent()).removeAllViews();
        }
        RenderView renderView = this.a;
        if (renderView != null) {
            relativeLayout.addView(renderView, layoutParams4);
        }
        String str = resizeProperties.a;
        float f2 = com.inmobi.commons.core.utilities.b.c.a().c;
        CustomView customView = new CustomView(this.a.getContainerContext(), f2, 1);
        customView.setId(65531);
        customView.setOnClickListener(new View.OnClickListener() { // from class: com.inmobi.rendering.mraid.f.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.this.a.b();
            }
        });
        if (str == null || str.length() == 0) {
            str = Constants.ForceClosePosition.TOP_RIGHT;
        } else if (!str.equals(Constants.ForceClosePosition.TOP_LEFT) && !str.equals(Constants.ForceClosePosition.TOP_RIGHT) && !str.equals(Constants.ForceClosePosition.BOTTOM_LEFT) && !str.equals(Constants.ForceClosePosition.BOTTOM_RIGHT) && !str.equals("top-center") && !str.equals("bottom-center") && !str.equals(TtmlNode.CENTER)) {
            str = Constants.ForceClosePosition.TOP_RIGHT;
        }
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams((int) (50.0f * f2), (int) (f2 * 50.0f));
        if (str.equals(Constants.ForceClosePosition.TOP_RIGHT) || str.equals(Constants.ForceClosePosition.BOTTOM_RIGHT)) {
            layoutParams5.addRule(11);
        }
        if (str.equals(Constants.ForceClosePosition.BOTTOM_RIGHT) || str.equals(Constants.ForceClosePosition.BOTTOM_LEFT) || str.equals("bottom-center")) {
            layoutParams5.addRule(12);
            layoutParams5.addRule(4);
        }
        if (str.equals("bottom-center") || str.equals("top-center") || str.equals(TtmlNode.CENTER)) {
            layoutParams5.addRule(13);
        }
        if (!str.equals("top-center")) {
            relativeLayout.addView(customView, layoutParams5);
            if (relativeLayout != null) {
                frameLayout3.addView(relativeLayout, layoutParams3);
                if (frameLayout3 != null) {
                }
            }
            float f3 = com.inmobi.commons.core.utilities.b.c.a().c;
            i = (int) ((resizeProperties.b * f3) + 0.5f);
            i2 = (int) ((resizeProperties.c * f3) + 0.5f);
            int i6 = (int) ((resizeProperties.d * f3) + 0.5f);
            int i7 = (int) ((f3 * resizeProperties.e) + 0.5f);
            iArr = new int[2];
            int[] iArr2 = new int[2];
            this.b.getLocationOnScreen(iArr);
            frameLayout2.getLocationOnScreen(iArr2);
            iArr[1] = iArr[1] - iArr2[1];
            iArr[0] = iArr[0] - iArr2[0];
            iArr[0] = i6 + iArr[0];
            iArr[1] = i7 + iArr[1];
            if (!resizeProperties.f) {
                if (i > frameLayout2.getWidth() - iArr[0]) {
                    iArr[0] = frameLayout2.getWidth() - i;
                }
                if (i2 > frameLayout2.getHeight() - iArr[1]) {
                    iArr[1] = frameLayout2.getHeight() - i2;
                }
                if (iArr[0] < 0) {
                    iArr[0] = 0;
                }
                if (iArr[1] < 0) {
                    iArr[1] = 0;
                }
            }
            FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(i, i2);
            layoutParams6.leftMargin = iArr[0];
            layoutParams6.topMargin = iArr[1];
            layoutParams6.gravity = GravityCompat.START;
            frameLayout3.setLayoutParams(layoutParams6);
            frameLayout3.setBackgroundColor(0);
        }
        layoutParams5.addRule(10);
        if (customView == null) {
            frameLayout3.addView(relativeLayout, layoutParams3);
            if (frameLayout3 != null) {
            }
        } else {
            relativeLayout.addView(customView, layoutParams5);
            if (relativeLayout != null) {
                frameLayout3.addView(relativeLayout, layoutParams3);
                if (frameLayout3 != null) {
                }
            }
        }
        float f4 = com.inmobi.commons.core.utilities.b.c.a().c;
        i = (int) ((resizeProperties.b * f4) + 0.5f);
        i2 = (int) ((resizeProperties.c * f4) + 0.5f);
        int i8 = (int) ((resizeProperties.d * f4) + 0.5f);
        int i9 = (int) ((f4 * resizeProperties.e) + 0.5f);
        iArr = new int[2];
        int[] iArr3 = new int[2];
        this.b.getLocationOnScreen(iArr);
        frameLayout2.getLocationOnScreen(iArr3);
        iArr[1] = iArr[1] - iArr3[1];
        iArr[0] = iArr[0] - iArr3[0];
        iArr[0] = i8 + iArr[0];
        iArr[1] = i9 + iArr[1];
        if (!resizeProperties.f) {
            if (i > frameLayout2.getWidth() - iArr[0]) {
                iArr[0] = frameLayout2.getWidth() - i;
            }
            if (i2 > frameLayout2.getHeight() - iArr[1]) {
                iArr[1] = frameLayout2.getHeight() - i2;
            }
            if (iArr[0] < 0) {
                iArr[0] = 0;
            }
            if (iArr[1] < 0) {
                iArr[1] = 0;
            }
        }
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(i, i2);
        layoutParams7.leftMargin = iArr[0];
        layoutParams7.topMargin = iArr[1];
        layoutParams7.gravity = GravityCompat.START;
        frameLayout3.setLayoutParams(layoutParams7);
        frameLayout3.setBackgroundColor(0);
        frameLayout2.addView(frameLayout3, layoutParams2);
        float f5 = com.inmobi.commons.core.utilities.b.c.a().c;
        i = (int) ((resizeProperties.b * f5) + 0.5f);
        i2 = (int) ((resizeProperties.c * f5) + 0.5f);
        int i10 = (int) ((resizeProperties.d * f5) + 0.5f);
        int i11 = (int) ((f5 * resizeProperties.e) + 0.5f);
        iArr = new int[2];
        int[] iArr4 = new int[2];
        this.b.getLocationOnScreen(iArr);
        frameLayout2.getLocationOnScreen(iArr4);
        iArr[1] = iArr[1] - iArr4[1];
        iArr[0] = iArr[0] - iArr4[0];
        iArr[0] = i10 + iArr[0];
        iArr[1] = i11 + iArr[1];
        if (!resizeProperties.f) {
            if (i > frameLayout2.getWidth() - iArr[0]) {
                iArr[0] = frameLayout2.getWidth() - i;
            }
            if (i2 > frameLayout2.getHeight() - iArr[1]) {
                iArr[1] = frameLayout2.getHeight() - i2;
            }
            if (iArr[0] < 0) {
                iArr[0] = 0;
            }
            if (iArr[1] < 0) {
                iArr[1] = 0;
            }
        }
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(i, i2);
        layoutParams8.leftMargin = iArr[0];
        layoutParams8.topMargin = iArr[1];
        layoutParams8.gravity = GravityCompat.START;
        frameLayout3.setLayoutParams(layoutParams8);
        frameLayout3.setBackgroundColor(0);
    }
}
