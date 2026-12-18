package mf.org.apache.xerces.impl.xs.opti;

import com.ironsource.sdk.constants.Constants;
import mf.org.w3c.dom.Attr;
import mf.org.w3c.dom.DOMException;
import mf.org.w3c.dom.Document;
import mf.org.w3c.dom.Element;
import mf.org.w3c.dom.TypeInfo;

/* JADX INFO: loaded from: classes2.dex */
public class AttrImpl extends NodeImpl implements Attr {
    Element element;
    String value;

    public AttrImpl() {
        this.nodeType = (short) 2;
    }

    public AttrImpl(Element element, String prefix, String localpart, String rawname, String uri, String value) {
        super(prefix, localpart, rawname, uri, (short) 2);
        this.element = element;
        this.value = value;
    }

    @Override // mf.org.w3c.dom.Attr
    public String getName() {
        return this.rawname;
    }

    @Override // mf.org.w3c.dom.Attr
    public boolean getSpecified() {
        return true;
    }

    @Override // mf.org.w3c.dom.Attr
    public String getValue() {
        return this.value;
    }

    @Override // mf.org.apache.xerces.impl.xs.opti.DefaultNode, mf.org.w3c.dom.Node
    public String getNodeValue() {
        return getValue();
    }

    @Override // mf.org.w3c.dom.Attr
    public Element getOwnerElement() {
        return this.element;
    }

    @Override // mf.org.apache.xerces.impl.xs.opti.DefaultNode, mf.org.w3c.dom.Node
    public Document getOwnerDocument() {
        return this.element.getOwnerDocument();
    }

    @Override // mf.org.w3c.dom.Attr
    public void setValue(String value) throws DOMException {
        this.value = value;
    }

    @Override // mf.org.w3c.dom.Attr
    public boolean isId() {
        return false;
    }

    @Override // mf.org.w3c.dom.Attr
    public TypeInfo getSchemaTypeInfo() {
        return null;
    }

    @Override // mf.org.apache.xerces.impl.xs.opti.NodeImpl
    public String toString() {
        return String.valueOf(getName()) + Constants.RequestParameters.EQUAL + "\"" + getValue() + "\"";
    }
}
