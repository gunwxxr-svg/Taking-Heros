package iqzone;

/* JADX INFO: compiled from: LongStringConverter.java */
/* JADX INFO: loaded from: classes4.dex */
public class ly implements lt<Long, String> {
    @Override // iqzone.lt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String b(Long old) throws lp {
        return old.toString();
    }

    @Override // iqzone.lt
    public Long a(String newVal) throws lp {
        return Long.valueOf(Long.parseLong(newVal));
    }
}
