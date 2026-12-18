package mf.org.apache.html.dom;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import mf.org.w3c.dom.html.HTMLTableColElement;

/* JADX INFO: loaded from: classes3.dex */
public class HTMLTableColElementImpl extends HTMLElementImpl implements HTMLTableColElement {
    private static final long serialVersionUID = -6189626162811911792L;

    @Override // mf.org.w3c.dom.html.HTMLTableColElement
    public String getAlign() {
        return capitalize(getAttribute("align"));
    }

    @Override // mf.org.w3c.dom.html.HTMLTableColElement
    public void setAlign(String align) {
        setAttribute("align", align);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableColElement
    public String getCh() {
        String ch = getAttribute("char");
        if (ch != null && ch.length() > 1) {
            return ch.substring(0, 1);
        }
        return ch;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableColElement
    public void setCh(String ch) {
        if (ch != null && ch.length() > 1) {
            ch = ch.substring(0, 1);
        }
        setAttribute("char", ch);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableColElement
    public String getChOff() {
        return getAttribute("charoff");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableColElement
    public void setChOff(String chOff) {
        setAttribute("charoff", chOff);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableColElement
    public int getSpan() {
        return getInteger(getAttribute(TtmlNode.TAG_SPAN));
    }

    @Override // mf.org.w3c.dom.html.HTMLTableColElement
    public void setSpan(int span) {
        setAttribute(TtmlNode.TAG_SPAN, String.valueOf(span));
    }

    @Override // mf.org.w3c.dom.html.HTMLTableColElement
    public String getVAlign() {
        return capitalize(getAttribute("valign"));
    }

    @Override // mf.org.w3c.dom.html.HTMLTableColElement
    public void setVAlign(String vAlign) {
        setAttribute("valign", vAlign);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableColElement
    public String getWidth() {
        return getAttribute("width");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableColElement
    public void setWidth(String width) {
        setAttribute("width", width);
    }

    public HTMLTableColElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
