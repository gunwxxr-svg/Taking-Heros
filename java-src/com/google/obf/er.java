package com.google.obf;

import java.math.BigInteger;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class er extends em {
    private static final Class<?>[] a = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};
    private Object b;

    public er(Boolean bool) {
        a(bool);
    }

    public er(Number number) {
        a(number);
    }

    public er(String str) {
        a(str);
    }

    void a(Object obj) {
        if (obj instanceof Character) {
            this.b = String.valueOf(((Character) obj).charValue());
        } else {
            fd.a((obj instanceof Number) || b(obj));
            this.b = obj;
        }
    }

    public boolean o() {
        return this.b instanceof Boolean;
    }

    @Override // com.google.obf.em
    Boolean n() {
        return (Boolean) this.b;
    }

    @Override // com.google.obf.em
    public boolean f() {
        return o() ? n().booleanValue() : Boolean.parseBoolean(b());
    }

    public boolean p() {
        return this.b instanceof Number;
    }

    @Override // com.google.obf.em
    public Number a() {
        return this.b instanceof String ? new fi((String) this.b) : (Number) this.b;
    }

    public boolean q() {
        return this.b instanceof String;
    }

    @Override // com.google.obf.em
    public String b() {
        if (p()) {
            return a().toString();
        }
        if (o()) {
            return n().toString();
        }
        return (String) this.b;
    }

    @Override // com.google.obf.em
    public double c() {
        return p() ? a().doubleValue() : Double.parseDouble(b());
    }

    @Override // com.google.obf.em
    public long d() {
        return p() ? a().longValue() : Long.parseLong(b());
    }

    @Override // com.google.obf.em
    public int e() {
        return p() ? a().intValue() : Integer.parseInt(b());
    }

    private static boolean b(Object obj) {
        if (obj instanceof String) {
            return true;
        }
        Class<?> cls = obj.getClass();
        for (Class<?> cls2 : a) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.b == null) {
            return 31;
        }
        if (a(this)) {
            long jLongValue = a().longValue();
            return (int) (jLongValue ^ (jLongValue >>> 32));
        }
        if (this.b instanceof Number) {
            long jDoubleToLongBits = Double.doubleToLongBits(a().doubleValue());
            return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
        }
        return this.b.hashCode();
    }

    public boolean equals(Object obj) {
        boolean z = false;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        er erVar = (er) obj;
        if (this.b == null) {
            return erVar.b == null;
        }
        if (a(this) && a(erVar)) {
            return a().longValue() == erVar.a().longValue();
        }
        if ((this.b instanceof Number) && (erVar.b instanceof Number)) {
            double dDoubleValue = a().doubleValue();
            double dDoubleValue2 = erVar.a().doubleValue();
            if (dDoubleValue == dDoubleValue2 || (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2))) {
                z = true;
            }
            return z;
        }
        return this.b.equals(erVar.b);
    }

    private static boolean a(er erVar) {
        if (!(erVar.b instanceof Number)) {
            return false;
        }
        Number number = (Number) erVar.b;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }
}
