package com.tapjoy.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class hq extends RelativeLayout {
    private gt a;
    private a b;
    private af c;
    private int d;
    private int e;
    private hc f;
    private ArrayList g;
    private ArrayList h;

    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        void a();

        void a(hb hbVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public hq(Context context, gt gtVar, a aVar) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hq;-><init>(Landroid/content/Context;Lcom/tapjoy/internal/gt;Lcom/tapjoy/internal/hq$a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, gtVar, aVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hq;-><init>(Landroid/content/Context;Lcom/tapjoy/internal/gt;Lcom/tapjoy/internal/hq$a;)V");
    }

    static /* synthetic */ a a(hq hqVar) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hq;->a(Lcom/tapjoy/internal/hq;)Lcom/tapjoy/internal/hq$a;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hq;->a(Lcom/tapjoy/internal/hq;)Lcom/tapjoy/internal/hq$a;");
        a aVarSafedk_hq_a_8573ebe7292a47a6741c5be263f1ac6b = safedk_hq_a_8573ebe7292a47a6741c5be263f1ac6b(hqVar);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hq;->a(Lcom/tapjoy/internal/hq;)Lcom/tapjoy/internal/hq$a;");
        return aVarSafedk_hq_a_8573ebe7292a47a6741c5be263f1ac6b;
    }

    private void a() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hq;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hq;->a()V");
            safedk_hq_a_540fa5b8f11acde9d162e6db6f835d21();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hq;->a()V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hq;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hq;->onDetachedFromWindow()V");
        safedk_hq_onDetachedFromWindow_342369ae754f247526cfd056c2425483();
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hq;->onDetachedFromWindow()V");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hq;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hq;->onMeasure(II)V");
            safedk_hq_onMeasure_b21fdf55f44eb299bcffd37f720c5823(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hq;->onMeasure(II)V");
        }
    }

    @Override // android.view.View
    protected final void onVisibilityChanged(View changedView, int visibility) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hq;->onVisibilityChanged(Landroid/view/View;I)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.onVisibilityChanged(changedView, visibility);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hq;->onVisibilityChanged(Landroid/view/View;I)V");
        safedk_hq_onVisibilityChanged_5c9d536c59487907f4d34ac3a02682e9(changedView, visibility);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hq;->onVisibilityChanged(Landroid/view/View;I)V");
    }

    static a safedk_hq_a_8573ebe7292a47a6741c5be263f1ac6b(hq p0) {
        return p0.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private hq(Context p1, gt p2, a p3, StartTimeStats p4) {
        super(p1);
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hq;-><init>(Landroid/content/Context;Lcom/tapjoy/internal/gt;Lcom/tapjoy/internal/hq$a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/internal/hq;-><init>(Landroid/content/Context;Lcom/tapjoy/internal/gt;Lcom/tapjoy/internal/hq$a;)V")) {
            return;
        }
        super(p1);
        this.c = af.a;
        this.d = 0;
        this.e = 0;
        this.f = null;
        this.g = null;
        this.h = null;
        this.a = p2;
        this.b = p3;
    }

    protected void safedk_hq_onDetachedFromWindow_342369ae754f247526cfd056c2425483() {
        super.onDetachedFromWindow();
        this.b.a();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    protected void safedk_hq_onMeasure_b21fdf55f44eb299bcffd37f720c5823(int p0, int p1) {
        float f;
        int size = View.MeasureSpec.getSize(p0);
        int size2 = View.MeasureSpec.getSize(p1);
        if (size >= size2) {
            if (this.c != af.c) {
                this.c = af.c;
                a();
            }
        } else if (this.c != af.b) {
            this.c = af.b;
            a();
        }
        if (this.d != size || this.e != size2) {
            this.d = size;
            this.e = size2;
            float f2 = 0.0f;
            float f3 = 0.0f;
            float f4 = size;
            float f5 = size2;
            if (this.f == null || this.f.b == null) {
                f = f5;
            } else {
                float f6 = ((this.f.b.y * f4) / this.f.b.x) / f5;
                if (f6 < 1.0f) {
                    float f7 = (this.f.b.y * f4) / this.f.b.x;
                    f = f7;
                    f3 = (f5 - f7) / 2.0f;
                } else if (f6 > 1.0f) {
                    float f8 = (this.f.b.x * f5) / this.f.b.y;
                    f2 = (f4 - f8) / 2.0f;
                    f = f5;
                    f4 = f8;
                } else {
                    f = f5;
                }
            }
            for (View view : ah.a(this)) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
                hb hbVar = (hb) view.getTag();
                float fA = hbVar.a.a(f4, f);
                float fA2 = hbVar.b.a(f4, f);
                float fA3 = hbVar.c.a(f4, f);
                float fA4 = hbVar.d.a(f4, f);
                int i = hbVar.e;
                int i2 = hbVar.f;
                if (i == 14) {
                    i = 9;
                    fA += (f4 - fA3) / 2.0f;
                }
                if (i2 == 15) {
                    i2 = 10;
                    fA2 += (f - fA4) / 2.0f;
                }
                layoutParams.addRule(i, -1);
                layoutParams.addRule(i2, -1);
                layoutParams.width = Math.round(fA3);
                layoutParams.height = Math.round(fA4);
                if (i == 9) {
                    layoutParams.leftMargin = Math.round(f2 + fA);
                } else if (i == 11) {
                    layoutParams.rightMargin = Math.round(f2 + fA);
                }
                if (i2 == 10) {
                    layoutParams.topMargin = Math.round(f3 + fA2);
                } else if (i2 == 12) {
                    layoutParams.bottomMargin = Math.round(f3 + fA2);
                }
            }
        }
        super.onMeasure(p0, p1);
    }

    protected void safedk_hq_onVisibilityChanged_5c9d536c59487907f4d34ac3a02682e9(View p0, int p1) {
        super.onVisibilityChanged(p0, p1);
        if (p1 == 0) {
            if (this.h != null) {
                Iterator it = this.h.iterator();
                while (it.hasNext()) {
                    hi hiVar = (hi) ((WeakReference) it.next()).get();
                    if (hiVar != null) {
                        hiVar.setVisibility(4);
                        hiVar.b();
                    }
                }
            }
            if (this.g != null) {
                Iterator it2 = this.g.iterator();
                while (it2.hasNext()) {
                    hi hiVar2 = (hi) ((WeakReference) it2.next()).get();
                    if (hiVar2 != null) {
                        hiVar2.setVisibility(0);
                        hiVar2.a();
                    }
                }
                return;
            }
            return;
        }
        if (this.g != null) {
            Iterator it3 = this.g.iterator();
            while (it3.hasNext()) {
                hi hiVar3 = (hi) ((WeakReference) it3.next()).get();
                if (hiVar3 != null) {
                    hiVar3.b();
                }
            }
        }
        if (this.h != null) {
            Iterator it4 = this.h.iterator();
            while (it4.hasNext()) {
                hi hiVar4 = (hi) ((WeakReference) it4.next()).get();
                if (hiVar4 != null) {
                    hiVar4.b();
                }
            }
        }
    }

    private void safedk_hq_a_540fa5b8f11acde9d162e6db6f835d21() {
        final hi hiVar;
        final hi hiVar2;
        hc hcVar = null;
        for (hc hcVar2 : this.a.a) {
            if (hcVar2.a == this.c) {
                hcVar = hcVar2;
                break;
            } else {
                if (hcVar2.a != af.a) {
                    hcVar2 = hcVar;
                }
                hcVar = hcVar2;
            }
        }
        removeAllViews();
        if (this.g != null) {
            Iterator it = this.g.iterator();
            while (it.hasNext()) {
                hi hiVar3 = (hi) ((WeakReference) it.next()).get();
                if (hiVar3 != null) {
                    hiVar3.c();
                }
            }
            this.g.clear();
        }
        if (this.h != null) {
            Iterator it2 = this.h.iterator();
            while (it2.hasNext()) {
                hi hiVar4 = (hi) ((WeakReference) it2.next()).get();
                if (hiVar4 != null) {
                    hiVar4.c();
                }
            }
            this.h.clear();
        }
        if (hcVar == null) {
            return;
        }
        this.f = hcVar;
        Context context = getContext();
        for (final hb hbVar : hcVar.c) {
            final RelativeLayout relativeLayout = new RelativeLayout(context);
            if (hbVar.l.c != null) {
                hiVar = new hi(context);
                hiVar.setScaleType(ImageView.ScaleType.FIT_XY);
                hiVar.a(hbVar.l.d, hbVar.l.c);
                if (this.g == null) {
                    this.g = new ArrayList();
                }
                this.g.add(new WeakReference(hiVar));
            } else {
                hiVar = null;
            }
            if (hbVar.m == null || hbVar.m.c == null) {
                hiVar2 = null;
            } else {
                hiVar2 = new hi(context);
                hiVar2.setScaleType(ImageView.ScaleType.FIT_XY);
                hiVar2.a(hbVar.m.d, hbVar.m.c);
                if (this.h == null) {
                    this.h = new ArrayList();
                }
                this.h.add(new WeakReference(hiVar2));
            }
            ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            Bitmap bitmap = hbVar.l.b;
            Bitmap bitmap2 = hbVar.m != null ? hbVar.m.b : null;
            final BitmapDrawable bitmapDrawable = bitmap != null ? new BitmapDrawable((Resources) null, bitmap) : null;
            final BitmapDrawable bitmapDrawable2 = bitmap2 != null ? new BitmapDrawable((Resources) null, bitmap2) : null;
            if (bitmapDrawable != null) {
                ag.a(relativeLayout, bitmapDrawable);
            }
            if (hiVar != null) {
                if (hiVar != null) {
                    relativeLayout.addView(hiVar, layoutParams2);
                }
                hiVar.a();
            }
            if (hiVar2 != null) {
                if (hiVar2 != null) {
                    relativeLayout.addView(hiVar2, layoutParams2);
                }
                hiVar2.setVisibility(4);
            }
            relativeLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.tapjoy.internal.hq.1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View v, MotionEvent event) {
                    boolean z = true;
                    if (event.getAction() == 0) {
                        if (hiVar2 != null || bitmapDrawable2 != null) {
                            if (hiVar != null) {
                                hiVar.b();
                                hiVar.setVisibility(4);
                            }
                            ag.a(v, null);
                        }
                        if (bitmapDrawable2 != null) {
                            ag.a(v, bitmapDrawable2);
                        } else if (hiVar2 != null) {
                            hiVar2.setVisibility(0);
                            hiVar2.a();
                        }
                    } else if (event.getAction() == 1) {
                        float x = event.getX();
                        float y = event.getY();
                        if (x >= 0.0f && x < v.getWidth() && y >= 0.0f && y < v.getHeight()) {
                            z = false;
                        }
                        if (z) {
                            if (bitmapDrawable != null) {
                                ag.a(v, bitmapDrawable);
                            } else if (bitmapDrawable2 != null) {
                                ag.a(v, null);
                            }
                        }
                        if (hiVar2 != null) {
                            hiVar2.b();
                            hiVar2.setVisibility(4);
                        }
                        if ((hiVar2 != null || bitmapDrawable2 != null) && hiVar != null && z) {
                            hiVar.setVisibility(0);
                            hiVar.a();
                        }
                    }
                    return false;
                }
            });
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.tapjoy.internal.hq.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View v) {
                    if (hiVar2 != null) {
                        hiVar2.b();
                        relativeLayout.removeView(hiVar2);
                    }
                    if (hiVar != null) {
                        hiVar.b();
                        relativeLayout.removeView(hiVar);
                    }
                    hq.a(hq.this).a(hbVar);
                }
            });
            relativeLayout.setTag(hbVar);
            if (relativeLayout != null) {
                addView(relativeLayout, layoutParams);
            }
        }
    }
}
