package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLButtonElement;

/* JADX INFO: loaded from: classes3.dex */
public class HTMLButtonElementImpl extends HTMLElementImpl implements HTMLButtonElement, HTMLFormControl {
    private static final long serialVersionUID = -753685852948076730L;

    @Override // mf.org.w3c.dom.html.HTMLButtonElement
    public String getAccessKey() {
        String accessKey = getAttribute("accesskey");
        if (accessKey != null && accessKey.length() > 1) {
            return accessKey.substring(0, 1);
        }
        return accessKey;
    }

    @Override // mf.org.w3c.dom.html.HTMLButtonElement
    public void setAccessKey(String accessKey) {
        if (accessKey != null && accessKey.length() > 1) {
            accessKey = accessKey.substring(0, 1);
        }
        setAttribute("accesskey", accessKey);
    }

    @Override // mf.org.w3c.dom.html.HTMLButtonElement
    public boolean getDisabled() {
        return getBinary("disabled");
    }

    @Override // mf.org.w3c.dom.html.HTMLButtonElement
    public void setDisabled(boolean disabled) {
        setAttribute("disabled", disabled);
    }

    @Override // mf.org.w3c.dom.html.HTMLButtonElement
    public String getName() {
        return getAttribute("name");
    }

    @Override // mf.org.w3c.dom.html.HTMLButtonElement
    public void setName(String name) {
        setAttribute("name", name);
    }

    @Override // mf.org.w3c.dom.html.HTMLButtonElement
    public int getTabIndex() {
        try {
            return Integer.parseInt(getAttribute("tabindex"));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLButtonElement
    public void setTabIndex(int tabIndex) {
        setAttribute("tabindex", String.valueOf(tabIndex));
    }

    @Override // mf.org.w3c.dom.html.HTMLButtonElement
    public String getType() {
        return capitalize(getAttribute("type"));
    }

    @Override // mf.org.w3c.dom.html.HTMLButtonElement
    public String getValue() {
        return getAttribute("value");
    }

    @Override // mf.org.w3c.dom.html.HTMLButtonElement
    public void setValue(String value) {
        setAttribute("value", value);
    }

    public HTMLButtonElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
