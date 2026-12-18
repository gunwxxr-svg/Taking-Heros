package com.inmobi.ads;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: NativeAdTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class ae {
    static final Map<Context, t> a = null;
    private static final String b = null;
    private static final Map<Context, ca> c = null;
    private static final Map<View, a> d = null;
    private static final t.a e = null;
    private static final ca.a f = null;
    private boolean g;
    private int h;

    /* JADX INFO: compiled from: NativeAdTracker.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void a(View view, boolean z);
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ae;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ae;-><clinit>()V");
            safedk_ae_clinit_52c8665049f5d76036912ff7651a7c7e();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ae;-><clinit>()V");
        }
    }

    static void safedk_ae_clinit_52c8665049f5d76036912ff7651a7c7e() {
        b = ae.class.getSimpleName();
        a = new WeakHashMap();
        c = new WeakHashMap();
        d = new HashMap();
        e = new t.a() { // from class: com.inmobi.ads.ae.1
            @Override // com.inmobi.ads.t.a
            public final void a(View view, Object obj) {
                ((ad) obj).a(view);
            }
        };
        f = new ca.a() { // from class: com.inmobi.ads.ae.2
            private final Rect a = new Rect();

            @Override // com.inmobi.ads.ca.a
            public final boolean a(@Nullable View view, @Nullable View view2, int i, @NonNull Object obj) {
                ar mediaPlayer;
                if ((obj instanceof ad) && !((ad) obj).i) {
                    if ((view2 instanceof NativeVideoView) && (mediaPlayer = ((NativeVideoView) view2).getMediaPlayer()) != null && 3 != mediaPlayer.a) {
                        return false;
                    }
                    if (view2 == null || view == null || !view2.isShown() || view.getParent() == null) {
                        return false;
                    }
                    if (!view2.getGlobalVisibleRect(this.a)) {
                        return false;
                    }
                    long jHeight = ((long) this.a.height()) * ((long) this.a.width());
                    long width = ((long) view.getWidth()) * ((long) view.getHeight());
                    return width > 0 && jHeight * 100 >= width * ((long) i);
                }
                return false;
            }
        };
    }

    ae(int i) {
        this.h = i;
    }

    final void a(@NonNull Context context, @NonNull ad adVar) {
        t tVar = a.get(context);
        if (tVar != null) {
            tVar.a(adVar);
            if (!(!tVar.a.isEmpty())) {
                a(context);
            }
        }
    }

    final void a(@NonNull Context context) {
        t tVarRemove = a.remove(context);
        if (tVarRemove != null) {
            tVarRemove.c();
        }
        if ((context instanceof Activity) && Build.VERSION.SDK_INT >= 15 && a.isEmpty() && this.g) {
            this.g = false;
        }
    }

    final void a(@NonNull Context context, View view, @NonNull ad adVar) {
        ca caVar = c.get(context);
        if (caVar != null) {
            caVar.a(adVar);
            if (!(!caVar.b.isEmpty())) {
                ca caVarRemove = c.remove(context);
                if (caVarRemove != null) {
                    caVarRemove.e();
                }
                if ((context instanceof Activity) && Build.VERSION.SDK_INT >= 15 && c.isEmpty() && this.g) {
                    this.g = false;
                }
            }
        }
        d.remove(view);
    }

    static void b(Context context) {
        t tVar = a.get(context);
        if (tVar != null) {
            tVar.b();
        }
    }

    static void c(Context context) {
        t tVar = a.get(context);
        if (tVar != null) {
            tVar.a();
        }
    }

    final void a(@NonNull Context context, @NonNull View view, @NonNull ad adVar, @NonNull b.k kVar) {
        t tVar = a.get(context);
        if (tVar == null) {
            if (context instanceof Activity) {
                t tVar2 = new t(kVar, new p(f, (Activity) context), e);
                if (Build.VERSION.SDK_INT < 15 || this.g) {
                    tVar = tVar2;
                } else {
                    this.g = true;
                    tVar = tVar2;
                }
            } else {
                tVar = new t(kVar, new bh(f, kVar), e);
            }
            a.put(context, tVar);
        }
        switch (this.h) {
            case 0:
                tVar.a(view, adVar, kVar.f, kVar.g);
                break;
            default:
                tVar.a(view, adVar, kVar.a, kVar.b);
                break;
        }
    }

    final void a(@NonNull Context context, @NonNull View view, @NonNull ad adVar, @NonNull a aVar, @NonNull b.k kVar) {
        ca bhVar = c.get(context);
        if (bhVar == null) {
            if (context instanceof Activity) {
                bhVar = new p(f, (Activity) context);
            } else {
                bhVar = new bh(f, kVar);
            }
            bhVar.c = new ca.c() { // from class: com.inmobi.ads.ae.3
                @Override // com.inmobi.ads.ca.c
                public final void a(List<View> list, List<View> list2) {
                    for (View view2 : list) {
                        a aVar2 = (a) ae.d.get(view2);
                        if (aVar2 != null) {
                            aVar2.a(view2, true);
                        }
                    }
                    for (View view3 : list2) {
                        a aVar3 = (a) ae.d.get(view3);
                        if (aVar3 != null) {
                            aVar3.a(view3, false);
                        }
                    }
                }
            };
            c.put(context, bhVar);
            if ((context instanceof Activity) && Build.VERSION.SDK_INT >= 15 && !this.g) {
                this.g = true;
            }
        }
        d.put(view, aVar);
        switch (this.h) {
            case 0:
                bhVar.a(view, adVar, kVar.h);
                break;
            default:
                bhVar.a(view, adVar, kVar.e);
                break;
        }
    }
}
