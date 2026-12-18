package mf.javax.xml.stream.events;

import mf.javax.xml.namespace.QName;

/* JADX INFO: loaded from: classes2.dex */
public interface Attribute extends XMLEvent {
    String getDTDType();

    QName getName();

    String getValue();

    boolean isSpecified();
}
