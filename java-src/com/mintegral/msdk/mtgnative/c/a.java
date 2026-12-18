package com.mintegral.msdk.mtgnative.c;

import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import com.mintegral.msdk.base.utils.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ImpressionTracker.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private WeakReference<ViewTreeObserver> a;
    private List<View> b;
    private ViewTreeObserver.OnPreDrawListener c;
    private InterfaceC0121a d;
    private Handler e;
    private boolean f;

    /* JADX INFO: renamed from: com.mintegral.msdk.mtgnative.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ImpressionTracker.java */
    /* JADX INFO: loaded from: classes4.dex */
    public interface InterfaceC0121a {
        void a(ArrayList<View> arrayList);
    }

    public a(List<View> list, InterfaceC0121a interfaceC0121a, Handler handler) {
        this.c = null;
        this.d = interfaceC0121a;
        this.e = handler;
        this.b = list;
        try {
            b();
        } catch (Throwable th) {
            h.c("ImpressionTracker", th.getMessage(), th);
        }
        try {
            this.c = new ViewTreeObserver.OnPreDrawListener() { // from class: com.mintegral.msdk.mtgnative.c.a.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    a.this.b();
                    return true;
                }
            };
        } catch (Throwable th2) {
            h.c("ImpressionTracker", th2.getMessage(), th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (!this.f) {
            if (this.e != null) {
                this.e.postDelayed(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.a.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.b(a.this);
                    }
                }, 100L);
            }
            this.f = true;
        }
    }

    public final void a(View view) {
        View viewA;
        View viewA2 = null;
        if (view != null) {
            viewA2 = f.a(view.getContext(), view);
        } else if (this.b != null && this.b.size() > 0) {
            int i = 0;
            while (i < this.b.size()) {
                View view2 = this.b.get(i);
                if (view2 != null) {
                    viewA = f.a(view2.getContext(), view2);
                    if (viewA != null) {
                        viewA2 = viewA;
                        break;
                    }
                } else {
                    viewA = viewA2;
                }
                i++;
                viewA2 = viewA;
            }
        }
        if (viewA2 != null) {
            ViewTreeObserver viewTreeObserver = viewA2.getViewTreeObserver();
            if (viewTreeObserver == null || viewTreeObserver.isAlive()) {
                this.a = new WeakReference<>(viewTreeObserver);
                if (this.c != null) {
                    viewTreeObserver.addOnPreDrawListener(this.c);
                }
            }
        }
    }

    public final void a() {
        try {
            this.f = false;
            if (this.a != null && this.a.get() != null) {
                ViewTreeObserver viewTreeObserver = this.a.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this.c);
                }
                this.a.clear();
            }
            this.d = null;
            this.c = null;
            if (this.b != null) {
                this.b.clear();
            }
            this.b = null;
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0070  */
    static /* synthetic */ void b(a aVar) {
        boolean z;
        try {
            aVar.f = false;
            if (aVar.b != null && aVar.b.size() > 0) {
                ArrayList<View> arrayList = new ArrayList<>();
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < aVar.b.size(); i++) {
                    View view = aVar.b.get(i);
                    if (view == null || view.getVisibility() != 0) {
                        z = false;
                    } else {
                        Rect rect = new Rect();
                        if (view.getGlobalVisibleRect(rect)) {
                            long jWidth = rect.width() * rect.height();
                            long height = view.getHeight() * view.getWidth();
                            if (height <= 0 || jWidth <= height * 0.4d) {
                                z = false;
                            } else {
                                z = true;
                            }
                        } else {
                            z = false;
                        }
                    }
                    if (z) {
                        arrayList.add(view);
                    } else {
                        arrayList2.add(view);
                    }
                }
                if (aVar.d != null) {
                    aVar.d.a(arrayList);
                }
                if (arrayList.size() > 0) {
                    aVar.a();
                }
                arrayList.clear();
                arrayList2.clear();
            }
        } catch (Exception e) {
        }
    }
}
