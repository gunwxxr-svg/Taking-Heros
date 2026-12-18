package mf.org.apache.wml.dom;

import mf.org.apache.wml.WMLInputElement;

/* JADX INFO: loaded from: classes2.dex */
public class WMLInputElementImpl extends WMLElementImpl implements WMLInputElement {
    private static final long serialVersionUID = 2897319793637966619L;

    public WMLInputElementImpl(WMLDocumentImpl owner, String tagName) {
        super(owner, tagName);
    }

    @Override // mf.org.apache.wml.WMLInputElement
    public void setSize(int newValue) {
        setAttribute("size", newValue);
    }

    @Override // mf.org.apache.wml.WMLInputElement
    public int getSize() {
        return getAttribute("size", 0);
    }

    @Override // mf.org.apache.wml.WMLInputElement
    public void setFormat(String newValue) {
        setAttribute("format", newValue);
    }

    @Override // mf.org.apache.wml.WMLInputElement
    public String getFormat() {
        return getAttribute("format");
    }

    @Override // mf.org.apache.wml.WMLInputElement
    public void setValue(String newValue) {
        setAttribute("value", newValue);
    }

    @Override // mf.org.apache.wml.WMLInputElement
    public String getValue() {
        return getAttribute("value");
    }

    @Override // mf.org.apache.wml.WMLInputElement
    public void setMaxLength(int newValue) {
        setAttribute("maxlength", newValue);
    }

    @Override // mf.org.apache.wml.WMLInputElement
    public int getMaxLength() {
        return getAttribute("maxlength", 0);
    }

    @Override // mf.org.apache.wml.WMLInputElement
    public void setTabIndex(int newValue) {
        setAttribute("tabindex", newValue);
    }

    @Override // mf.org.apache.wml.WMLInputElement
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

    @Override // mf.org.apache.wml.WMLInputElement
    public void setEmptyOk(boolean newValue) {
        setAttribute("emptyok", newValue);
    }

    @Override // mf.org.apache.wml.WMLInputElement
    public boolean getEmptyOk() {
        return getAttribute("emptyok", false);
    }

    @Override // mf.org.apache.wml.WMLInputElement
    public void setTitle(String newValue) {
        setAttribute("title", newValue);
    }

    @Override // mf.org.apache.wml.WMLInputElement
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

    @Override // mf.org.apache.wml.WMLInputElement
    public void setType(String newValue) {
        setAttribute("type", newValue);
    }

    @Override // mf.org.apache.wml.WMLInputElement
    public String getType() {
        return getAttribute("type");
    }

    @Override // mf.org.apache.wml.WMLInputElement
    public void setName(String newValue) {
        setAttribute("name", newValue);
    }

    @Override // mf.org.apache.wml.WMLInputElement
    public String getName() {
        return getAttribute("name");
    }
}
