package mf.org.apache.wml.dom;

import mf.org.apache.wml.WMLSelectElement;

/* JADX INFO: loaded from: classes2.dex */
public class WMLSelectElementImpl extends WMLElementImpl implements WMLSelectElement {
    private static final long serialVersionUID = 6489112443257247261L;

    public WMLSelectElementImpl(WMLDocumentImpl owner, String tagName) {
        super(owner, tagName);
    }

    @Override // mf.org.apache.wml.WMLSelectElement
    public void setMultiple(boolean newValue) {
        setAttribute("multiple", newValue);
    }

    @Override // mf.org.apache.wml.WMLSelectElement
    public boolean getMultiple() {
        return getAttribute("multiple", false);
    }

    @Override // mf.org.apache.wml.WMLSelectElement
    public void setValue(String newValue) {
        setAttribute("value", newValue);
    }

    @Override // mf.org.apache.wml.WMLSelectElement
    public String getValue() {
        return getAttribute("value");
    }

    @Override // mf.org.apache.wml.WMLSelectElement
    public void setTabIndex(int newValue) {
        setAttribute("tabindex", newValue);
    }

    @Override // mf.org.apache.wml.WMLSelectElement
    public int getTabIndex() {
        return getAttribute("tabindex", 0);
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

    @Override // mf.org.apache.wml.WMLSelectElement
    public void setTitle(String newValue) {
        setAttribute("title", newValue);
    }

    @Override // mf.org.apache.wml.WMLSelectElement
    public String getTitle() {
        return getAttribute("title");
    }

    @Override // mf.org.apache.wml.WMLSelectElement
    public void setIValue(String newValue) {
        setAttribute("ivalue", newValue);
    }

    @Override // mf.org.apache.wml.WMLSelectElement
    public String getIValue() {
        return getAttribute("ivalue");
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setId(String newValue) {
        setAttribute("id", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getId() {
        return getAttribute("id");
    }

    @Override // mf.org.apache.wml.WMLSelectElement
    public void setIName(String newValue) {
        setAttribute("iname", newValue);
    }

    @Override // mf.org.apache.wml.WMLSelectElement
    public String getIName() {
        return getAttribute("iname");
    }

    @Override // mf.org.apache.wml.WMLSelectElement
    public void setName(String newValue) {
        setAttribute("name", newValue);
    }

    @Override // mf.org.apache.wml.WMLSelectElement
    public String getName() {
        return getAttribute("name");
    }
}
