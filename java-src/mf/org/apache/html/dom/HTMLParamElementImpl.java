package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLParamElement;

/* JADX INFO: loaded from: classes4.dex */
public class HTMLParamElementImpl extends HTMLElementImpl implements HTMLParamElement {
    private static final long serialVersionUID = -8513050483880341412L;

    @Override // mf.org.w3c.dom.html.HTMLParamElement
    public String getName() {
        return getAttribute("name");
    }

    @Override // mf.org.w3c.dom.html.HTMLParamElement
    public void setName(String name) {
        setAttribute("name", name);
    }

    @Override // mf.org.w3c.dom.html.HTMLParamElement
    public String getType() {
        return getAttribute("type");
    }

    @Override // mf.org.w3c.dom.html.HTMLParamElement
    public void setType(String type) {
        setAttribute("type", type);
    }

    @Override // mf.org.w3c.dom.html.HTMLParamElement
    public String getValue() {
        return getAttribute("value");
    }

    @Override // mf.org.w3c.dom.html.HTMLParamElement
    public void setValue(String value) {
        setAttribute("value", value);
    }

    @Override // mf.org.w3c.dom.html.HTMLParamElement
    public String getValueType() {
        return capitalize(getAttribute("valuetype"));
    }

    @Override // mf.org.w3c.dom.html.HTMLParamElement
    public void setValueType(String valueType) {
        setAttribute("valuetype", valueType);
    }

    public HTMLParamElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
