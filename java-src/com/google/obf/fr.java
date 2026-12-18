package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class fr implements ex {
    private final ff a;

    public fr(ff ffVar) {
        this.a = ffVar;
    }

    @Override // com.google.obf.ex
    public <T> ew<T> a(eg egVar, gd<T> gdVar) {
        ez ezVar = (ez) gdVar.a().getAnnotation(ez.class);
        if (ezVar == null) {
            return null;
        }
        return (ew<T>) a(this.a, egVar, gdVar, ezVar);
    }

    ew<?> a(ff ffVar, eg egVar, gd<?> gdVar, ez ezVar) {
        ew<?> fzVar;
        Object objA = ffVar.a(gd.b(ezVar.a())).a();
        if (objA instanceof ew) {
            fzVar = (ew) objA;
        } else if (objA instanceof ex) {
            fzVar = ((ex) objA).a(egVar, gdVar);
        } else if ((objA instanceof et) || (objA instanceof el)) {
            fzVar = new fz<>(objA instanceof et ? (et) objA : null, objA instanceof el ? (el) objA : null, egVar, gdVar, null);
        } else {
            throw new IllegalArgumentException("@JsonAdapter value must be TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer reference.");
        }
        if (fzVar != null) {
            return fzVar.nullSafe();
        }
        return fzVar;
    }
}
