package com.moat.analytics.mobile.sup;

import android.support.annotation.VisibleForTesting;
import com.moat.analytics.mobile.sup.base.asserts.Asserts;
import com.moat.analytics.mobile.sup.base.functional.Optional;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class r<T> implements InvocationHandler {

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static final Object[] f624 = null;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private T f625;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final Class<T> f626;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final b<T> f627;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f628;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private final LinkedList<r<T>.d> f629;

    /* JADX INFO: loaded from: classes2.dex */
    interface b<T> {
        /* JADX INFO: renamed from: ˏ */
        Optional<T> mo393() throws l;
    }

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/r;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/r;-><clinit>()V");
            safedk_r_clinit_a6217d0d8bb2470d2036ef34edbc88c0();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/r;-><clinit>()V");
        }
    }

    static void safedk_r_clinit_a6217d0d8bb2470d2036ef34edbc88c0() {
        f624 = new Object[0];
    }

    /* JADX INFO: loaded from: classes2.dex */
    class d {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private final LinkedList<Object> f632;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private final Method f633;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private final WeakReference[] f634;

        /* synthetic */ d(r rVar, Method method, Object[] objArr, byte b) {
            this(method, objArr);
        }

        private d(Method method, Object... objArr) {
            this.f632 = new LinkedList<>();
            objArr = objArr == null ? r.f624 : objArr;
            WeakReference[] weakReferenceArr = new WeakReference[objArr.length];
            int length = objArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                Object obj = objArr[i];
                if ((obj instanceof Map) || (obj instanceof Integer) || (obj instanceof Double)) {
                    this.f632.add(obj);
                }
                weakReferenceArr[i2] = new WeakReference(obj);
                i++;
                i2++;
            }
            this.f634 = weakReferenceArr;
            this.f633 = method;
        }
    }

    @VisibleForTesting
    private r(b<T> bVar, Class<T> cls) throws l {
        Asserts.checkNotNull(bVar);
        Asserts.checkNotNull(cls);
        this.f627 = bVar;
        this.f626 = cls;
        this.f629 = new LinkedList<>();
        p.m522().m529(new p.e() { // from class: com.moat.analytics.mobile.sup.r.1
            @Override // com.moat.analytics.mobile.sup.p.e
            /* JADX INFO: renamed from: ॱ */
            public final void mo482() throws l {
                r.this.m536();
            }
        });
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static <T> T m537(b<T> bVar, Class<T> cls) throws l {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new r(bVar, cls));
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static Object m538(Method method) {
        try {
            if (Boolean.TYPE.equals(method.getReturnType())) {
                return Boolean.TRUE;
            }
        } catch (Exception e) {
            l.m495(e);
        }
        return null;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        try {
            Class<?> declaringClass = method.getDeclaringClass();
            p pVarM522 = p.m522();
            if (Object.class.equals(declaringClass)) {
                String name = method.getName();
                if ("getClass".equals(name)) {
                    return this.f626;
                }
                if ("toString".equals(name)) {
                    Object objInvoke = method.invoke(this, objArr);
                    return String.valueOf(objInvoke).replace(r.class.getName(), this.f626.getName());
                }
                return method.invoke(this, objArr);
            }
            if (this.f628 && this.f625 == null) {
                this.f629.clear();
                return m538(method);
            }
            if (pVarM522.f599 == p.a.f611) {
                m536();
                if (this.f625 != null) {
                    return method.invoke(this.f625, objArr);
                }
            }
            if (pVarM522.f599 == p.a.f612 && (!this.f628 || this.f625 != null)) {
                if (this.f629.size() >= 15) {
                    this.f629.remove(5);
                }
                this.f629.add(new d(this, method, objArr, (byte) 0));
            }
            return m538(method);
        } catch (Exception e) {
            l.m495(e);
            return m538(method);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public void m536() throws l {
        if (!this.f628) {
            try {
                this.f625 = this.f627.mo393().orElse(null);
            } catch (Exception e) {
                a.AnonymousClass5.m410("OnOffTrackerProxy", this, "Could not create instance", e);
                l.m495(e);
            }
            this.f628 = true;
        }
        if (this.f625 != null) {
            for (r<T>.d dVar : this.f629) {
                try {
                    Object[] objArr = new Object[((d) dVar).f634.length];
                    WeakReference[] weakReferenceArr = ((d) dVar).f634;
                    int length = weakReferenceArr.length;
                    int i = 0;
                    int i2 = 0;
                    while (i < length) {
                        objArr[i2] = weakReferenceArr[i].get();
                        i++;
                        i2++;
                    }
                    ((d) dVar).f633.invoke(this.f625, objArr);
                } catch (Exception e2) {
                    l.m495(e2);
                }
            }
            this.f629.clear();
        }
    }
}
