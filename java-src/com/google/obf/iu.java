package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class iu implements ex {
    @Override // com.google.obf.ex
    public <T> ew<T> a(eg egVar, gd<T> gdVar) {
        Class clsA = gdVar.a();
        is isVar = (is) clsA.getAnnotation(is.class);
        if (isVar == null || clsA == isVar.a()) {
            return null;
        }
        return egVar.a(isVar.a());
    }
}
