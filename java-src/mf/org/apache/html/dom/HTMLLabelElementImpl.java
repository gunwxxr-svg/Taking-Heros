package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLLabelElement;

/* JADX INFO: loaded from: classes2.dex */
public class HTMLLabelElementImpl extends HTMLElementImpl implements HTMLLabelElement, HTMLFormControl {
    private static final long serialVersionUID = 5774388295313199380L;

    @Override // mf.org.w3c.dom.html.HTMLLabelElement
    public String getAccessKey() {
        String accessKey = getAttribute("accesskey");
        if (accessKey != null && accessKey.length() > 1) {
            return accessKey.substring(0, 1);
        }
        return accessKey;
    }

    @Override // mf.org.w3c.dom.html.HTMLLabelElement
    public void setAccessKey(String accessKey) {
        if (accessKey != null && accessKey.length() > 1) {
            accessKey = accessKey.substring(0, 1);
        }
        setAttribute("accesskey", accessKey);
    }

    @Override // mf.org.w3c.dom.html.HTMLLabelElement
    public String getHtmlFor() {
        return getAttribute("for");
    }

    @Override // mf.org.w3c.dom.html.HTMLLabelElement
    public void setHtmlFor(String htmlFor) {
        setAttribute("for", htmlFor);
    }

    public HTMLLabelElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
