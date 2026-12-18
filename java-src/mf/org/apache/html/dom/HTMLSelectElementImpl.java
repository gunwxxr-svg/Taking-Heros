package mf.org.apache.html.dom;

import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.NodeList;
import mf.org.w3c.dom.html.HTMLCollection;
import mf.org.w3c.dom.html.HTMLElement;
import mf.org.w3c.dom.html.HTMLOptionElement;
import mf.org.w3c.dom.html.HTMLSelectElement;

/* JADX INFO: loaded from: classes3.dex */
public class HTMLSelectElementImpl extends HTMLElementImpl implements HTMLSelectElement, HTMLFormControl {
    private static final long serialVersionUID = -6998282711006968187L;
    private HTMLCollection _options;

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public String getType() {
        return getAttribute("type");
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public String getValue() {
        return getAttribute("value");
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public void setValue(String value) {
        setAttribute("value", value);
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public int getSelectedIndex() {
        NodeList options = getElementsByTagName("OPTION");
        for (int i = 0; i < options.getLength(); i++) {
            if (((HTMLOptionElement) options.item(i)).getSelected()) {
                return i;
            }
        }
        return -1;
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public void setSelectedIndex(int selectedIndex) {
        NodeList options = getElementsByTagName("OPTION");
        int i = 0;
        while (i < options.getLength()) {
            ((HTMLOptionElementImpl) options.item(i)).setSelected(i == selectedIndex);
            i++;
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public HTMLCollection getOptions() {
        if (this._options == null) {
            this._options = new HTMLCollectionImpl(this, (short) 6);
        }
        return this._options;
    }

    @Override // mf.org.apache.xerces.dom.ParentNode, mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.NodeList, mf.org.w3c.dom.html.HTMLFormElement
    public int getLength() {
        return getOptions().getLength();
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public boolean getDisabled() {
        return getBinary("disabled");
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public void setDisabled(boolean disabled) {
        setAttribute("disabled", disabled);
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public boolean getMultiple() {
        return getBinary("multiple");
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public void setMultiple(boolean multiple) {
        setAttribute("multiple", multiple);
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public String getName() {
        return getAttribute("name");
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public void setName(String name) {
        setAttribute("name", name);
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public int getSize() {
        return getInteger(getAttribute("size"));
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public void setSize(int size) {
        setAttribute("size", String.valueOf(size));
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public int getTabIndex() {
        return getInteger(getAttribute("tabindex"));
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public void setTabIndex(int tabIndex) {
        setAttribute("tabindex", String.valueOf(tabIndex));
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public void add(HTMLElement element, HTMLElement before) {
        insertBefore(element, before);
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public void remove(int index) {
        NodeList options = getElementsByTagName("OPTION");
        Node removed = options.item(index);
        if (removed != null) {
            removed.getParentNode().removeChild(removed);
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public void blur() {
    }

    @Override // mf.org.w3c.dom.html.HTMLSelectElement
    public void focus() {
    }

    @Override // mf.org.apache.xerces.dom.ParentNode, mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.Node
    public NodeList getChildNodes() {
        return getChildNodesUnoptimized();
    }

    @Override // mf.org.apache.xerces.dom.ElementImpl, mf.org.apache.xerces.dom.ParentNode, mf.org.apache.xerces.dom.ChildNode, mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.Node
    public Node cloneNode(boolean deep) {
        HTMLSelectElementImpl clonedNode = (HTMLSelectElementImpl) super.cloneNode(deep);
        clonedNode._options = null;
        return clonedNode;
    }

    public HTMLSelectElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
