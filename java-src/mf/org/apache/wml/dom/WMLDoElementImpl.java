package mf.org.apache.wml.dom;

import com.google.android.gms.plus.PlusShare;
import mf.org.apache.wml.WMLDoElement;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: loaded from: classes2.dex */
public class WMLDoElementImpl extends WMLElementImpl implements WMLDoElement {
    private static final long serialVersionUID = 7755861458464251322L;

    public WMLDoElementImpl(WMLDocumentImpl owner, String tagName) {
        super(owner, tagName);
    }

    @Override // mf.org.apache.wml.WMLDoElement
    public void setOptional(String newValue) {
        setAttribute(SchemaSymbols.ATTVAL_OPTIONAL, newValue);
    }

    @Override // mf.org.apache.wml.WMLDoElement
    public String getOptional() {
        return getAttribute(SchemaSymbols.ATTVAL_OPTIONAL);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setClassName(String newValue) {
        setAttribute("class", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getClassName() {
        return getAttribute("class");
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLAElement
    public void setXmlLang(String newValue) {
        setAttribute("xml:lang", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLAElement
    public String getXmlLang() {
        return getAttribute("xml:lang");
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public void setId(String newValue) {
        setAttribute("id", newValue);
    }

    @Override // mf.org.apache.wml.dom.WMLElementImpl, mf.org.apache.wml.WMLElement
    public String getId() {
        return getAttribute("id");
    }

    @Override // mf.org.apache.wml.WMLDoElement
    public void setLabel(String newValue) {
        setAttribute(PlusShare.KEY_CALL_TO_ACTION_LABEL, newValue);
    }

    @Override // mf.org.apache.wml.WMLDoElement
    public String getLabel() {
        return getAttribute(PlusShare.KEY_CALL_TO_ACTION_LABEL);
    }

    @Override // mf.org.apache.wml.WMLDoElement
    public void setType(String newValue) {
        setAttribute("type", newValue);
    }

    @Override // mf.org.apache.wml.WMLDoElement
    public String getType() {
        return getAttribute("type");
    }

    @Override // mf.org.apache.wml.WMLDoElement
    public void setName(String newValue) {
        setAttribute("name", newValue);
    }

    @Override // mf.org.apache.wml.WMLDoElement
    public String getName() {
        return getAttribute("name");
    }
}
