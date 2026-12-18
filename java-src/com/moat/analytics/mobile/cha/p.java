package com.moat.analytics.mobile.cha;

import android.support.annotation.VisibleForTesting;
import com.moat.analytics.mobile.cha.base.asserts.Asserts;
import com.moat.analytics.mobile.cha.base.functional.Optional;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class p<T> implements InvocationHandler {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static final Object[] f147 = null;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final c<T> f148;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f149;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private final LinkedList<p<T>.d> f150;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private final Class<T> f151;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private T f152;

    interface c<T> {
        /* JADX INFO: renamed from: ˋ */
        Optional<T> mo29() throws o;
    }

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/p;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/p;-><clinit>()V");
            safedk_p_clinit_716eed408232055b8bd7b68b29372de1();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/p;-><clinit>()V");
        }
    }

    static void safedk_p_clinit_716eed408232055b8bd7b68b29372de1() {
        f147 = new Object[0];
    }

    class d {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private final WeakReference[] f154;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private final Method f155;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private final LinkedList<Object> f156;

        /* synthetic */ d(p pVar, Method method, Object[] objArr, byte b) {
            this(method, objArr);
        }

        private d(Method method, Object... objArr) {
            this.f156 = new LinkedList<>();
            objArr = objArr == null ? p.f147 : objArr;
            WeakReference[] weakReferenceArr = new WeakReference[objArr.length];
            int length = objArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                Object obj = objArr[i];
                if ((obj instanceof Map) || (obj instanceof Integer) || (obj instanceof Double)) {
                    this.f156.add(obj);
                }
                weakReferenceArr[i2] = new WeakReference(obj);
                i++;
                i2++;
            }
            this.f154 = weakReferenceArr;
            this.f155 = method;
        }
    }

    @VisibleForTesting
    private p(c<T> cVar, Class<T> cls) throws o {
        Asserts.checkNotNull(cVar);
        Asserts.checkNotNull(cls);
        this.f148 = cVar;
        this.f151 = cls;
        this.f150 = new LinkedList<>();
        t.m187().m192(new t.b() { // from class: com.moat.analytics.mobile.cha.p.1
            @Override // com.moat.analytics.mobile.cha.t.b
            /* JADX INFO: renamed from: ˎ */
            public final void mo72() throws o {
                p.this.m157();
            }
        });
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static <T> T m156(c<T> cVar, Class<T> cls) throws o {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new p(cVar, cls));
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static Boolean m155(Method method) {
        try {
            if (Boolean.TYPE.equals(method.getReturnType())) {
                return true;
            }
        } catch (Exception e) {
            o.m153(e);
        }
        return null;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        try {
            Class<?> declaringClass = method.getDeclaringClass();
            t tVarM187 = t.m187();
            if (Object.class.equals(declaringClass)) {
                String name = method.getName();
                if ("getClass".equals(name)) {
                    return this.f151;
                }
                if ("toString".equals(name)) {
                    Object objInvoke = method.invoke(this, objArr);
                    return String.valueOf(objInvoke).replace(p.class.getName(), this.f151.getName());
                }
                return method.invoke(this, objArr);
            }
            if (this.f149 && this.f152 == null) {
                this.f150.clear();
                return m155(method);
            }
            if (tVarM187.f185 == t.a.f196) {
                m157();
                if (this.f152 != null) {
                    return method.invoke(this.f152, objArr);
                }
            }
            if (tVarM187.f185 == t.a.f197 && (!this.f149 || this.f152 != null)) {
                if (this.f150.size() >= 15) {
                    this.f150.remove(5);
                }
                this.f150.add(new d(this, method, objArr, (byte) 0));
            }
            return m155(method);
        } catch (Exception e) {
            o.m153(e);
            return m155(method);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public void m157() throws o {
        if (!this.f149) {
            try {
                this.f152 = this.f148.mo29().orElse(null);
            } catch (Exception e) {
                a.m35("OnOffTrackerProxy", this, "Could not create instance", e);
                o.m153(e);
            }
            this.f149 = true;
        }
        if (this.f152 != null) {
            for (p<T>.d dVar : this.f150) {
                try {
                    Object[] objArr = new Object[((d) dVar).f154.length];
                    WeakReference[] weakReferenceArr = ((d) dVar).f154;
                    int length = weakReferenceArr.length;
                    int i = 0;
                    int i2 = 0;
                    while (i < length) {
                        objArr[i2] = weakReferenceArr[i].get();
                        i++;
                        i2++;
                    }
                    ((d) dVar).f155.invoke(this.f152, objArr);
                } catch (Exception e2) {
                    o.m153(e2);
                }
            }
            this.f150.clear();
        }
    }
}
