package mf.org.apache.xerces.dom;

import mf.org.w3c.dom.CDATASection;

/* JADX INFO: loaded from: classes4.dex */
public class CDATASectionImpl extends TextImpl implements CDATASection {
    static final long serialVersionUID = 2372071297878177780L;

    public CDATASectionImpl(CoreDocumentImpl ownerDoc, String data) {
        super(ownerDoc, data);
    }

    @Override // mf.org.apache.xerces.dom.TextImpl, mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.Node
    public short getNodeType() {
        return (short) 4;
    }

    @Override // mf.org.apache.xerces.dom.TextImpl, mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.Node
    public String getNodeName() {
        return "#cdata-section";
    }
}
