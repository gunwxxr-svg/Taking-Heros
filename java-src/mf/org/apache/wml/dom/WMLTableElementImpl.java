package mf.org.apache.wml.dom;

import mf.org.apache.wml.WMLTableElement;

/* JADX INFO: loaded from: classes5.dex */
public class WMLTableElementImpl extends WMLElementImpl implements WMLTableElement {
    private static final long serialVersionUID = 7676208849347355339L;

    public WMLTableElementImpl(WMLDocumentImpl owner, String tagName) {
        super(owner, tagName);
    }

    @Override // mf.org.apache.wml.WMLTableElement
    public void setColumns(int newValue) {
        setAttribute("columns", newValue);
    }

    @Override // mf.org.apache.wml.WMLTableElement
    public int getColumns() {
        return getAttribute("columns", 0);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setClassName(String newValue) {
        setAttribute("class", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getClassName() {
        return getAttribute("class");
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLAElement
    public void setXmlLang(String newValue) {
        setAttribute("xml:lang", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLAElement
    public String getXmlLang() {
        return getAttribute("xml:lang");
    }

    @Override // mf.org.apache.wml.WMLTableElement
    public void setAlign(String newValue) {
        setAttribute("align", newValue);
    }

    @Override // mf.org.apache.wml.WMLTableElement
    public String getAlign() {
        return getAttribute("align");
    }

    @Override // mf.org.apache.wml.WMLTableElement
    public void setTitle(String newValue) {
        setAttribute("title", newValue);
    }

    @Override // mf.org.apache.wml.WMLTableElement
    public String getTitle() {
        return getAttribute("title");
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setId(String newValue) {
        setAttribute("id", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getId() {
        return getAttribute("id");
    }
}
