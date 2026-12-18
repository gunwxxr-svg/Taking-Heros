package iqzone;

import java.util.LinkedList;

/* JADX INFO: compiled from: ListConverter.java */
/* JADX INFO: loaded from: classes3.dex */
public class ih implements lt<LinkedList<Long>, byte[]> {
    @Override // iqzone.lt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] b(LinkedList<Long> old) throws lp {
        String joined = nh.a(old, ",");
        return joined.getBytes();
    }

    @Override // iqzone.lt
    public LinkedList<Long> a(byte[] newVal) throws lp {
        if (newVal == null || newVal.length == 0) {
            return new LinkedList<>();
        }
        String joined = new String(newVal);
        if (joined.trim().equals("")) {
            return new LinkedList<>();
        }
        String[] split = joined.split(",");
        LinkedList<Long> returnVal = new LinkedList<>();
        for (String splitItem : split) {
            returnVal.add(Long.valueOf(Long.parseLong(splitItem)));
        }
        return returnVal;
    }
}
