package mf.org.apache.html.dom;

import com.google.android.gms.plus.PlusShare;
import mf.org.w3c.dom.html.HTMLOptGroupElement;

/* JADX INFO: loaded from: classes4.dex */
public class HTMLOptGroupElementImpl extends HTMLElementImpl implements HTMLOptGroupElement {
    private static final long serialVersionUID = -8807098641226171501L;

    @Override // mf.org.w3c.dom.html.HTMLOptGroupElement
    public boolean getDisabled() {
        return getBinary("disabled");
    }

    @Override // mf.org.w3c.dom.html.HTMLOptGroupElement
    public void setDisabled(boolean disabled) {
        setAttribute("disabled", disabled);
    }

    @Override // mf.org.w3c.dom.html.HTMLOptGroupElement
    public String getLabel() {
        return capitalize(getAttribute(PlusShare.KEY_CALL_TO_ACTION_LABEL));
    }

    @Override // mf.org.w3c.dom.html.HTMLOptGroupElement
    public void setLabel(String label) {
        setAttribute(PlusShare.KEY_CALL_TO_ACTION_LABEL, label);
    }

    public HTMLOptGroupElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
