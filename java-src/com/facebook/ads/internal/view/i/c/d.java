package com.facebook.ads.internal.view.i.c;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.TargetApi;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.view.View;
import com.facebook.ads.internal.view.i.b.u;
import com.facebook.ads.internal.view.i.b.v;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(12)
public class d implements com.facebook.ads.internal.view.i.a.b {
    private final com.facebook.ads.internal.view.i.b.j a;
    private final com.facebook.ads.internal.view.i.b.l b;
    private final com.facebook.ads.internal.view.i.b.d c;
    private final v d;
    private final Handler e;
    private final boolean f;
    private final boolean g;
    private View h;

    @Nullable
    private a i;

    @Nullable
    private com.facebook.ads.internal.view.i.a j;
    private boolean k;

    /* JADX INFO: renamed from: com.facebook.ads.internal.view.i.c.d$4, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class AnonymousClass4 extends v {
        AnonymousClass4() {
        }

        @Override // com.facebook.ads.internal.o.f
        public void a(u uVar) {
            if (d.this.j != null && uVar.a().getAction() == 0) {
                d.this.e.removeCallbacksAndMessages(null);
                d.this.a(new AnimatorListenerAdapter() { // from class: com.facebook.ads.internal.view.i.c.d.4.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        d.this.e.postDelayed(new Runnable() { // from class: com.facebook.ads.internal.view.i.c.d.4.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (d.this.g || !d.this.k) {
                                    return;
                                }
                                d.d(d.this);
                            }
                        }, 2000L);
                    }
                });
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] d = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/d$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/d$a;-><clinit>()V");
            safedk_d$a_clinit_627e1322a2339e825144f063e1e81c03();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/d$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_d$a_clinit_627e1322a2339e825144f063e1e81c03() {
            a = new a("VISIBLE", 0);
            b = new a("INVSIBLE", 1);
            c = new a("FADE_OUT_ON_PLAY", 2);
            d = new a[]{a, b, c};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) d.clone();
        }
    }

    public d(View view, a aVar) {
        this(view, aVar, false);
    }

    public d(View view, a aVar, boolean z) {
        this(view, aVar, z, false);
    }

    public d(View view, @Nullable a aVar, boolean z, boolean z2) {
        this.a = new com.facebook.ads.internal.view.i.b.j() { // from class: com.facebook.ads.internal.view.i.c.d.1
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.i iVar) {
                d.this.a(1, 0);
            }
        };
        this.b = new com.facebook.ads.internal.view.i.b.l() { // from class: com.facebook.ads.internal.view.i.c.d.2
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.k kVar) {
                if (d.this.k) {
                    if (d.this.i != a.c && !d.this.f) {
                        d.this.a(0, 8);
                    } else {
                        d.this.i = null;
                        d.d(d.this);
                    }
                }
            }
        };
        this.c = new com.facebook.ads.internal.view.i.b.d() { // from class: com.facebook.ads.internal.view.i.c.d.3
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.c cVar) {
                if (d.this.i != a.b) {
                    d.this.h.setAlpha(1.0f);
                    d.this.h.setVisibility(0);
                }
            }
        };
        this.d = new AnonymousClass4();
        this.k = true;
        this.e = new Handler();
        this.f = z;
        this.g = z2;
        a(view, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2) {
        this.e.removeCallbacksAndMessages(null);
        this.h.clearAnimation();
        this.h.setAlpha(i);
        this.h.setVisibility(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AnimatorListenerAdapter animatorListenerAdapter) {
        this.h.setVisibility(0);
        this.h.animate().alpha(1.0f).setDuration(500L).setListener(animatorListenerAdapter);
    }

    static /* synthetic */ void d(d dVar) {
        dVar.h.animate().alpha(0.0f).setDuration(500L).setListener(new AnimatorListenerAdapter() { // from class: com.facebook.ads.internal.view.i.c.d.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                d.this.h.setVisibility(8);
            }
        });
    }

    public void a(View view, a aVar) {
        this.i = aVar;
        this.h = view;
        this.h.clearAnimation();
        if (aVar == a.b) {
            this.h.setAlpha(0.0f);
            this.h.setVisibility(8);
        } else {
            this.h.setAlpha(1.0f);
            this.h.setVisibility(0);
        }
    }

    @Override // com.facebook.ads.internal.view.i.a.b
    public void a(com.facebook.ads.internal.view.i.a aVar) {
        this.j = aVar;
        aVar.getEventBus().a(this.a, this.b, this.d, this.c);
    }

    public boolean a() {
        return this.k;
    }

    public void b() {
        this.k = false;
        a((AnimatorListenerAdapter) null);
    }

    @Override // com.facebook.ads.internal.view.i.a.b
    public void b(com.facebook.ads.internal.view.i.a aVar) {
        a(1, 0);
        aVar.getEventBus().b(this.c, this.d, this.b, this.a);
        this.j = null;
    }
}
