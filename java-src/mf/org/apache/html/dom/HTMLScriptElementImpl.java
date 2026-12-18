package mf.org.apache.html.dom;

import com.my.target.bg;
import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.Text;
import mf.org.w3c.dom.html.HTMLScriptElement;

/* JADX INFO: loaded from: classes2.dex */
public class HTMLScriptElementImpl extends HTMLElementImpl implements HTMLScriptElement {
    private static final long serialVersionUID = 5090330049085326558L;

    @Override // mf.org.w3c.dom.html.HTMLScriptElement
    public String getText() {
        StringBuffer text = new StringBuffer();
        for (Node child = getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child instanceof Text) {
                text.append(((Text) child).getData());
            }
        }
        return text.toString();
    }

    @Override // mf.org.w3c.dom.html.HTMLScriptElement
    public void setText(String text) {
        Node child = getFirstChild();
        while (child != null) {
            Node next = child.getNextSibling();
            removeChild(child);
            child = next;
        }
        insertBefore(getOwnerDocument().createTextNode(text), getFirstChild());
    }

    @Override // mf.org.w3c.dom.html.HTMLScriptElement
    public String getHtmlFor() {
        return getAttribute("for");
    }

    @Override // mf.org.w3c.dom.html.HTMLScriptElement
    public void setHtmlFor(String htmlFor) {
        setAttribute("for", htmlFor);
    }

    @Override // mf.org.w3c.dom.html.HTMLScriptElement
    public String getEvent() {
        return getAttribute("event");
    }

    @Override // mf.org.w3c.dom.html.HTMLScriptElement
    public void setEvent(String event) {
        setAttribute("event", event);
    }

    @Override // mf.org.w3c.dom.html.HTMLScriptElement
    public String getCharset() {
        return getAttribute("charset");
    }

    @Override // mf.org.w3c.dom.html.HTMLScriptElement
    public void setCharset(String charset) {
        setAttribute("charset", charset);
    }

    @Override // mf.org.w3c.dom.html.HTMLScriptElement
    public boolean getDefer() {
        return getBinary("defer");
    }

    @Override // mf.org.w3c.dom.html.HTMLScriptElement
    public void setDefer(boolean defer) {
        setAttribute("defer", defer);
    }

    @Override // mf.org.w3c.dom.html.HTMLScriptElement
    public String getSrc() {
        return getAttribute(bg.a.fs);
    }

    @Override // mf.org.w3c.dom.html.HTMLScriptElement
    public void setSrc(String src) {
        setAttribute(bg.a.fs, src);
    }

    @Override // mf.org.w3c.dom.html.HTMLScriptElement
    public String getType() {
        return getAttribute("type");
    }

    @Override // mf.org.w3c.dom.html.HTMLScriptElement
    public void setType(String type) {
        setAttribute("type", type);
    }

    public HTMLScriptElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
