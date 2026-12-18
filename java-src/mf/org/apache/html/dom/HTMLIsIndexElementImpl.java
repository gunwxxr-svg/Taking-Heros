package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLIsIndexElement;

/* JADX INFO: loaded from: classes2.dex */
public class HTMLIsIndexElementImpl extends HTMLElementImpl implements HTMLIsIndexElement {
    private static final long serialVersionUID = 3073521742049689699L;

    @Override // mf.org.w3c.dom.html.HTMLIsIndexElement
    public String getPrompt() {
        return getAttribute("prompt");
    }

    @Override // mf.org.w3c.dom.html.HTMLIsIndexElement
    public void setPrompt(String prompt) {
        setAttribute("prompt", prompt);
    }

    public HTMLIsIndexElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
