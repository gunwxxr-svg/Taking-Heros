package com.facebook.ads.internal.w.b;

import android.annotation.TargetApi;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.AutoTransition;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class x {
    public static final DisplayMetrics a = null;
    public static final float b = 0.0f;
    private static final AtomicInteger c = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/b/x;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/b/x;-><clinit>()V");
            safedk_x_clinit_27cc0bcfb371748e08092cb6f9f8a956();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/b/x;-><clinit>()V");
        }
    }

    public static int a() {
        int i;
        int i2;
        do {
            i = c.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!c.compareAndSet(i, i2));
        return i;
    }

    public static int a(int i) {
        return (int) TypedValue.applyDimension(2, i, a);
    }

    public static void a(View view) {
        if (Build.VERSION.SDK_INT >= 17) {
            view.setId(View.generateViewId());
        } else {
            view.setId(a());
        }
    }

    public static void a(View view, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(new ColorDrawable(i));
        } else {
            view.setBackgroundDrawable(new ColorDrawable(i));
        }
    }

    public static void a(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    public static void a(final View view, final View view2, final int i, final int i2) {
        if (view2 == null || view == null) {
            return;
        }
        view.post(new Runnable() { // from class: com.facebook.ads.internal.w.b.x.1
            @Override // java.lang.Runnable
            public void run() {
                Rect rect = new Rect();
                view2.getHitRect(rect);
                View view3 = (View) view2.getParent();
                Rect rect2 = new Rect();
                view3.getGlobalVisibleRect(rect2);
                Rect rect3 = new Rect();
                view.getGlobalVisibleRect(rect3);
                int i3 = rect2.left - rect3.left;
                int i4 = rect2.top - rect3.top;
                rect.left += i3 - i;
                rect.top += i4 - i2;
                rect.right += i3 + i;
                rect.bottom = i4 + i2 + rect.bottom;
                view.setTouchDelegate(new TouchDelegate(rect, view2));
            }
        });
    }

    public static void a(ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT > 19) {
            a(viewGroup, 200);
        }
    }

    public static void a(ViewGroup viewGroup, int i) {
        if (Build.VERSION.SDK_INT > 19) {
            a(viewGroup, new AutoTransition(), i);
        }
    }

    public static void a(ViewGroup viewGroup, Transition transition) {
        if (Build.VERSION.SDK_INT > 19) {
            a(viewGroup, transition, 200);
        }
    }

    @TargetApi(19)
    private static void a(ViewGroup viewGroup, Transition transition, int i) {
        transition.setDuration(i);
        transition.setInterpolator(new AccelerateDecelerateInterpolator());
        TransitionManager.beginDelayedTransition(viewGroup, transition);
    }

    public static void a(TextView textView, boolean z, int i) {
        Typeface typefaceCreate;
        if (z) {
            typefaceCreate = Build.VERSION.SDK_INT >= 21 ? Typeface.create("sans-serif-medium", 0) : Typeface.create(Typeface.SANS_SERIF, 1);
        } else {
            typefaceCreate = Typeface.create(Typeface.SANS_SERIF, 0);
        }
        textView.setTypeface(typefaceCreate);
        textView.setTextSize(2, i);
    }

    public static void a(View... viewArr) {
        for (View view : viewArr) {
            b(view);
        }
    }

    public static void b(View view) {
        ViewGroup viewGroup;
        if (view == null || (viewGroup = (ViewGroup) view.getParent()) == null) {
            return;
        }
        viewGroup.removeView(view);
    }

    public static void c(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || !(parent instanceof ViewGroup)) {
            return;
        }
        a((ViewGroup) parent);
    }

    static void safedk_x_clinit_27cc0bcfb371748e08092cb6f9f8a956() {
        a = Resources.getSystem().getDisplayMetrics();
        b = a.density;
        c = new AtomicInteger(1);
    }
}
