package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLTextAreaElement;

/* JADX INFO: loaded from: classes2.dex */
public class HTMLTextAreaElementImpl extends HTMLElementImpl implements HTMLTextAreaElement, HTMLFormControl {
    private static final long serialVersionUID = -6737778308542678104L;

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public String getDefaultValue() {
        return getAttribute("default-value");
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public void setDefaultValue(String defaultValue) {
        setAttribute("default-value", defaultValue);
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public String getAccessKey() {
        String accessKey = getAttribute("accesskey");
        if (accessKey != null && accessKey.length() > 1) {
            return accessKey.substring(0, 1);
        }
        return accessKey;
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public void setAccessKey(String accessKey) {
        if (accessKey != null && accessKey.length() > 1) {
            accessKey = accessKey.substring(0, 1);
        }
        setAttribute("accesskey", accessKey);
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public int getCols() {
        return getInteger(getAttribute("cols"));
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public void setCols(int cols) {
        setAttribute("cols", String.valueOf(cols));
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public boolean getDisabled() {
        return getBinary("disabled");
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public void setDisabled(boolean disabled) {
        setAttribute("disabled", disabled);
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public String getName() {
        return getAttribute("name");
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public void setName(String name) {
        setAttribute("name", name);
    }

    @Override // mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.html.HTMLInputElement
    public boolean getReadOnly() {
        return getBinary("readonly");
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public void setReadOnly(boolean readOnly) {
        setAttribute("readonly", readOnly);
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public int getRows() {
        return getInteger(getAttribute("rows"));
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public void setRows(int rows) {
        setAttribute("rows", String.valueOf(rows));
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public int getTabIndex() {
        return getInteger(getAttribute("tabindex"));
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public void setTabIndex(int tabIndex) {
        setAttribute("tabindex", String.valueOf(tabIndex));
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public String getType() {
        return getAttribute("type");
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public String getValue() {
        return getAttribute("value");
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public void setValue(String value) {
        setAttribute("value", value);
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public void blur() {
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public void focus() {
    }

    @Override // mf.org.w3c.dom.html.HTMLTextAreaElement
    public void select() {
    }

    public HTMLTextAreaElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
