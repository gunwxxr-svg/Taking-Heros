package mf.org.apache.xerces.impl.xs.traversers;

/* JADX INFO: compiled from: XSAttributeChecker.java */
/* JADX INFO: loaded from: classes5.dex */
class OneAttr {
    public Object dfltValue;
    public int dvIndex;
    public String name;
    public int valueIndex;

    public OneAttr(String name, int dvIndex, int valueIndex, Object dfltValue) {
        this.name = name;
        this.dvIndex = dvIndex;
        this.valueIndex = valueIndex;
        this.dfltValue = dfltValue;
    }
}
