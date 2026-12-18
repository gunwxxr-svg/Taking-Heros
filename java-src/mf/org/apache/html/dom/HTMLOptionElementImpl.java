package mf.org.apache.html.dom;

import com.google.android.gms.plus.PlusShare;
import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.NodeList;
import mf.org.w3c.dom.Text;
import mf.org.w3c.dom.html.HTMLElement;
import mf.org.w3c.dom.html.HTMLOptionElement;
import mf.org.w3c.dom.html.HTMLSelectElement;

/* JADX INFO: loaded from: classes3.dex */
public class HTMLOptionElementImpl extends HTMLElementImpl implements HTMLOptionElement {
    private static final long serialVersionUID = -4486774554137530907L;

    @Override // mf.org.w3c.dom.html.HTMLOptionElement
    public boolean getDefaultSelected() {
        return getBinary("default-selected");
    }

    @Override // mf.org.w3c.dom.html.HTMLOptionElement
    public void setDefaultSelected(boolean defaultSelected) {
        setAttribute("default-selected", defaultSelected);
    }

    @Override // mf.org.w3c.dom.html.HTMLOptionElement
    public String getText() {
        StringBuffer text = new StringBuffer();
        for (Node child = getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child instanceof Text) {
                text.append(((Text) child).getData());
            }
        }
        return text.toString();
    }

    public void setText(String text) {
        Node child = getFirstChild();
        while (child != null) {
            Node next = child.getNextSibling();
            removeChild(child);
            child = next;
        }
        insertBefore(getOwnerDocument().createTextNode(text), getFirstChild());
    }

    @Override // mf.org.w3c.dom.html.HTMLOptionElement
    public int getIndex() {
        Node parent = getParentNode();
        while (parent != null && !(parent instanceof HTMLSelectElement)) {
            parent = parent.getParentNode();
        }
        if (parent != null) {
            NodeList options = ((HTMLElement) parent).getElementsByTagName("OPTION");
            for (int i = 0; i < options.getLength(); i++) {
                if (options.item(i) == this) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // mf.org.w3c.dom.html.HTMLOptionElement
    public void setIndex(int index) {
        Node parent = getParentNode();
        while (parent != null && !(parent instanceof HTMLSelectElement)) {
            parent = parent.getParentNode();
        }
        if (parent != null) {
            NodeList options = ((HTMLElement) parent).getElementsByTagName("OPTION");
            if (options.item(index) != this) {
                getParentNode().removeChild(this);
                Node item = options.item(index);
                item.getParentNode().insertBefore(this, item);
            }
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLOptionElement
    public boolean getDisabled() {
        return getBinary("disabled");
    }

    @Override // mf.org.w3c.dom.html.HTMLOptionElement
    public void setDisabled(boolean disabled) {
        setAttribute("disabled", disabled);
    }

    @Override // mf.org.w3c.dom.html.HTMLOptionElement
    public String getLabel() {
        return capitalize(getAttribute(PlusShare.KEY_CALL_TO_ACTION_LABEL));
    }

    @Override // mf.org.w3c.dom.html.HTMLOptionElement
    public void setLabel(String label) {
        setAttribute(PlusShare.KEY_CALL_TO_ACTION_LABEL, label);
    }

    @Override // mf.org.w3c.dom.html.HTMLOptionElement
    public boolean getSelected() {
        return getBinary("selected");
    }

    public void setSelected(boolean selected) {
        setAttribute("selected", selected);
    }

    @Override // mf.org.w3c.dom.html.HTMLOptionElement
    public String getValue() {
        return getAttribute("value");
    }

    @Override // mf.org.w3c.dom.html.HTMLOptionElement
    public void setValue(String value) {
        setAttribute("value", value);
    }

    public HTMLOptionElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
