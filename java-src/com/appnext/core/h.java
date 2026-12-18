package com.appnext.core;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: loaded from: classes3.dex */
    public static class a {
        private final Object lQ;
        private final String lR;
        private Class<?> lS;
        private List<Class<?>> lT = new ArrayList();
        private List<Object> lU = new ArrayList();
        private boolean lV;
        private boolean lW;

        public a(Object obj, String str) {
            this.lQ = obj;
            this.lR = str;
            this.lS = obj != null ? obj.getClass() : null;
        }

        public <T> a a(Class<T> cls, T t) {
            this.lT.add(cls);
            this.lU.add(t);
            return this;
        }

        public a de() {
            this.lV = true;
            return this;
        }

        public a b(Class<?> cls) {
            this.lW = true;
            this.lS = cls;
            return this;
        }

        public Object df() throws Exception {
            Method methodA = h.a(this.lS, this.lR, (Class[]) this.lT.toArray(new Class[this.lT.size()]));
            if (this.lV) {
                methodA.setAccessible(true);
            }
            Object[] array = this.lU.toArray();
            return this.lW ? methodA.invoke(null, array) : methodA.invoke(this.lQ, array);
        }
    }

    public static Method a(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException {
        while (cls != null) {
            try {
                return cls.getDeclaredMethod(str, clsArr);
            } catch (NoSuchMethodException e) {
                cls = cls.getSuperclass();
            }
        }
        throw new NoSuchMethodException();
    }

    public static boolean aQ(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Throwable th) {
            return false;
        }
    }
}
