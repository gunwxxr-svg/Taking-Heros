package mf.org.apache.html.dom;

import com.mopub.common.AdType;
import mf.org.w3c.dom.html.HTMLBRElement;

/* JADX INFO: loaded from: classes.dex */
public class HTMLBRElementImpl extends HTMLElementImpl implements HTMLBRElement {
    private static final long serialVersionUID = 311960206282154750L;

    @Override // mf.org.w3c.dom.html.HTMLBRElement
    public String getClear() {
        return capitalize(getAttribute(AdType.CLEAR));
    }

    @Override // mf.org.w3c.dom.html.HTMLBRElement
    public void setClear(String clear) {
        setAttribute(AdType.CLEAR, clear);
    }

    public HTMLBRElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
