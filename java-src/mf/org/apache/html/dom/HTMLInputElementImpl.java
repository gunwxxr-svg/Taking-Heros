package mf.org.apache.html.dom;

import com.my.target.bg;
import mf.org.w3c.dom.html.HTMLInputElement;

/* JADX INFO: loaded from: classes5.dex */
public class HTMLInputElementImpl extends HTMLElementImpl implements HTMLInputElement, HTMLFormControl {
    private static final long serialVersionUID = 640139325394332007L;

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public String getDefaultValue() {
        return getAttribute("defaultValue");
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void setDefaultValue(String defaultValue) {
        setAttribute("defaultValue", defaultValue);
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public boolean getDefaultChecked() {
        return getBinary("defaultChecked");
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void setDefaultChecked(boolean defaultChecked) {
        setAttribute("defaultChecked", defaultChecked);
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public String getAccept() {
        return getAttribute("accept");
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void setAccept(String accept) {
        setAttribute("accept", accept);
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public String getAccessKey() {
        String accessKey = getAttribute("accesskey");
        if (accessKey != null && accessKey.length() > 1) {
            return accessKey.substring(0, 1);
        }
        return accessKey;
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void setAccessKey(String accessKey) {
        if (accessKey != null && accessKey.length() > 1) {
            accessKey = accessKey.substring(0, 1);
        }
        setAttribute("accesskey", accessKey);
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public String getAlign() {
        return capitalize(getAttribute("align"));
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void setAlign(String align) {
        setAttribute("align", align);
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public String getAlt() {
        return getAttribute("alt");
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void setAlt(String alt) {
        setAttribute("alt", alt);
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public boolean getChecked() {
        return getBinary("checked");
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void setChecked(boolean checked) {
        setAttribute("checked", checked);
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public boolean getDisabled() {
        return getBinary("disabled");
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void setDisabled(boolean disabled) {
        setAttribute("disabled", disabled);
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public int getMaxLength() {
        return getInteger(getAttribute("maxlength"));
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void setMaxLength(int maxLength) {
        setAttribute("maxlength", String.valueOf(maxLength));
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public String getName() {
        return getAttribute("name");
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void setName(String name) {
        setAttribute("name", name);
    }

    @Override // mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.html.HTMLInputElement
    public boolean getReadOnly() {
        return getBinary("readonly");
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void setReadOnly(boolean readOnly) {
        setAttribute("readonly", readOnly);
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public String getSize() {
        return getAttribute("size");
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void setSize(String size) {
        setAttribute("size", size);
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public String getSrc() {
        return getAttribute(bg.a.fs);
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void setSrc(String src) {
        setAttribute(bg.a.fs, src);
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public int getTabIndex() {
        try {
            return Integer.parseInt(getAttribute("tabindex"));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void setTabIndex(int tabIndex) {
        setAttribute("tabindex", String.valueOf(tabIndex));
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public String getType() {
        return getAttribute("type");
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public String getUseMap() {
        return getAttribute("useMap");
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void setUseMap(String useMap) {
        setAttribute("useMap", useMap);
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public String getValue() {
        return getAttribute("value");
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void setValue(String value) {
        setAttribute("value", value);
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void blur() {
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void focus() {
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void select() {
    }

    @Override // mf.org.w3c.dom.html.HTMLInputElement
    public void click() {
    }

    public HTMLInputElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
