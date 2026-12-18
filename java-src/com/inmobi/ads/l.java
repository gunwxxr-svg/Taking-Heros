package com.inmobi.ads;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.support.annotation.Nullable;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: AnimationManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class l {
    private static final String c = null;
    List<a> a = new ArrayList();
    boolean b = false;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/l;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/l;-><clinit>()V");
            safedk_l_clinit_7990c2c5073d2075a6aeafea285967ef();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/l;-><clinit>()V");
        }
    }

    static void safedk_l_clinit_7990c2c5073d2075a6aeafea285967ef() {
        c = l.class.getSimpleName();
    }

    /* JADX INFO: compiled from: AnimationManager.java */
    /* JADX INFO: loaded from: classes4.dex */
    class a {
        Animator a;
        long b;
        boolean c;

        a(Animator animator) {
            this.a = animator;
        }
    }

    final List<a> a(final View view, ag agVar) {
        LinkedList linkedList = new LinkedList();
        try {
            float fC = NativeViewFactory.c(agVar.c.c.x);
            float fC2 = NativeViewFactory.c(agVar.c.d.x);
            if (fC != fC2) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((int) fC, (int) fC2);
                final NativeContainerLayout.a aVar = (NativeContainerLayout.a) view.getLayoutParams();
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.inmobi.ads.l.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        aVar.a = ((Float) valueAnimator.getAnimatedValue()).intValue();
                        view.setLayoutParams(aVar);
                        view.requestLayout();
                    }
                });
                linkedList.add(a(valueAnimatorOfFloat, agVar));
            }
            float fC3 = NativeViewFactory.c(agVar.c.c.y);
            float fC4 = NativeViewFactory.c(agVar.c.d.y);
            if (fC3 != fC4) {
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat((int) fC3, (int) fC4);
                final NativeContainerLayout.a aVar2 = (NativeContainerLayout.a) view.getLayoutParams();
                valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.inmobi.ads.l.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        aVar2.b = ((Float) valueAnimator.getAnimatedValue()).intValue();
                        view.setLayoutParams(aVar2);
                        view.requestLayout();
                    }
                });
                linkedList.add(a(valueAnimatorOfFloat2, agVar));
            }
            float fC5 = NativeViewFactory.c(agVar.c.a.x);
            float fC6 = NativeViewFactory.c(agVar.c.b.x);
            if (fC5 != fC6) {
                linkedList.add(a(a(view, "scaleX", fC5, fC6), agVar));
            }
            float fC7 = NativeViewFactory.c(agVar.c.a.y);
            float fC8 = NativeViewFactory.c(agVar.c.b.y);
            if (fC7 != fC8) {
                linkedList.add(a(a(view, "scaleY", fC7, fC8), agVar));
            }
        } catch (Exception e) {
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        return linkedList;
    }

    private static Animator a(View view, String str, float f, float f2) {
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        return ObjectAnimator.ofFloat(view, str, f2 / f);
    }

    final void a(@Nullable List<a> list) {
        if (list != null) {
            for (a aVar : list) {
                if (!aVar.c) {
                    ValueAnimator valueAnimator = (ValueAnimator) aVar.a;
                    valueAnimator.setCurrentPlayTime(aVar.b);
                    valueAnimator.start();
                }
                if (!this.a.contains(aVar)) {
                    this.a.add(aVar);
                }
            }
        }
    }

    private a a(Animator animator, ag agVar) {
        animator.setDuration(0L);
        animator.setStartDelay(0L);
        ax axVarG = agVar.c.g();
        if (axVarG != null) {
            ax.a aVar = axVarG.a;
            ax.a aVar2 = axVarG.b;
            if (aVar2 != null) {
                animator.setDuration(aVar2.a() * 1000);
            }
            if (aVar != null) {
                animator.setStartDelay(aVar.a() * 1000);
            }
        }
        return new a(animator);
    }
}
