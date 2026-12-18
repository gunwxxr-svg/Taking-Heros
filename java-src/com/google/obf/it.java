package com.google.obf;

import java.util.Arrays;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class it implements ec {
    @Override // com.google.obf.ec
    public boolean a(ed edVar) {
        is isVar = (is) edVar.a().getAnnotation(is.class);
        return isVar != null && Arrays.asList(isVar.b()).contains(edVar.b());
    }

    @Override // com.google.obf.ec
    public boolean a(Class<?> cls) {
        return false;
    }
}
