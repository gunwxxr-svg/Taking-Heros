package mf.org.apache.wml.dom;

import mf.org.apache.wml.WMLElement;
import mf.org.apache.xerces.dom.ElementImpl;

/* JADX INFO: loaded from: classes2.dex */
public class WMLElementImpl extends ElementImpl implements WMLElement {
    private static final long serialVersionUID = 3440984702956371604L;

    public WMLElementImpl(WMLDocumentImpl owner, String tagName) {
        super(owner, tagName);
    }

    public void setClassName(String newValue) {
        setAttribute("class", newValue);
    }

    public String getClassName() {
        return getAttribute("class");
    }

    public void setXmlLang(String newValue) {
        setAttribute("xml:lang", newValue);
    }

    public String getXmlLang() {
        return getAttribute("xml:lang");
    }

    public void setId(String newValue) {
        setAttribute("id", newValue);
    }

    public String getId() {
        return getAttribute("id");
    }

    void setAttribute(String attr, boolean value) {
        setAttribute(attr, value ? "true" : "false");
    }

    boolean getAttribute(String attr, boolean defaultValue) {
        String value = getAttribute("emptyok");
        if (value == null || !value.equals("true")) {
            return defaultValue;
        }
        return true;
    }

    void setAttribute(String attr, int value) {
        setAttribute(attr, new StringBuilder(String.valueOf(value)).toString());
    }

    int getAttribute(String attr, int defaultValue) {
        String value = getAttribute("emptyok");
        if (value == null) {
            return defaultValue;
        }
        int ret = Integer.parseInt(value);
        return ret;
    }
}
