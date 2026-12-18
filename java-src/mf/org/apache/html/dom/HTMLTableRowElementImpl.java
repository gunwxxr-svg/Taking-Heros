package mf.org.apache.html.dom;

import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.NodeList;
import mf.org.w3c.dom.html.HTMLCollection;
import mf.org.w3c.dom.html.HTMLElement;
import mf.org.w3c.dom.html.HTMLTableCellElement;
import mf.org.w3c.dom.html.HTMLTableElement;
import mf.org.w3c.dom.html.HTMLTableRowElement;
import mf.org.w3c.dom.html.HTMLTableSectionElement;

/* JADX INFO: loaded from: classes3.dex */
public class HTMLTableRowElementImpl extends HTMLElementImpl implements HTMLTableRowElement {
    private static final long serialVersionUID = 5409562635656244263L;
    HTMLCollection _cells;

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public int getRowIndex() {
        Node parent = getParentNode();
        if (parent instanceof HTMLTableSectionElement) {
            parent = parent.getParentNode();
        }
        if (parent instanceof HTMLTableElement) {
            return getRowIndex(parent);
        }
        return -1;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public void setRowIndex(int rowIndex) {
        Node parent = getParentNode();
        if (parent instanceof HTMLTableSectionElement) {
            parent = parent.getParentNode();
        }
        if (parent instanceof HTMLTableElement) {
            ((HTMLTableElementImpl) parent).insertRowX(rowIndex, this);
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public int getSectionRowIndex() {
        Node parent = getParentNode();
        if (parent instanceof HTMLTableSectionElement) {
            return getRowIndex(parent);
        }
        return -1;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public void setSectionRowIndex(int sectionRowIndex) {
        Node parent = getParentNode();
        if (parent instanceof HTMLTableSectionElement) {
            ((HTMLTableSectionElementImpl) parent).insertRowX(sectionRowIndex, this);
        }
    }

    int getRowIndex(Node parent) {
        NodeList rows = ((HTMLElement) parent).getElementsByTagName("TR");
        for (int i = 0; i < rows.getLength(); i++) {
            if (rows.item(i) == this) {
                return i;
            }
        }
        return -1;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public HTMLCollection getCells() {
        if (this._cells == null) {
            this._cells = new HTMLCollectionImpl(this, (short) -3);
        }
        return this._cells;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public void setCells(HTMLCollection cells) {
        for (Node child = getFirstChild(); child != null; child = child.getNextSibling()) {
            removeChild(child);
        }
        int i = 0;
        Node child2 = cells.item(0);
        while (child2 != null) {
            appendChild(child2);
            i++;
            child2 = cells.item(i);
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public HTMLElement insertCell(int index) {
        HTMLElement newCell = new HTMLTableCellElementImpl((HTMLDocumentImpl) getOwnerDocument(), "TD");
        for (Node child = getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child instanceof HTMLTableCellElement) {
                if (index == 0) {
                    insertBefore(newCell, child);
                    return newCell;
                }
                index--;
            }
        }
        appendChild(newCell);
        return newCell;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public void deleteCell(int index) {
        for (Node child = getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child instanceof HTMLTableCellElement) {
                if (index == 0) {
                    removeChild(child);
                    return;
                }
                index--;
            }
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public String getAlign() {
        return capitalize(getAttribute("align"));
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public void setAlign(String align) {
        setAttribute("align", align);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public String getBgColor() {
        return getAttribute("bgcolor");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public void setBgColor(String bgColor) {
        setAttribute("bgcolor", bgColor);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public String getCh() {
        String ch = getAttribute("char");
        if (ch != null && ch.length() > 1) {
            return ch.substring(0, 1);
        }
        return ch;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public void setCh(String ch) {
        if (ch != null && ch.length() > 1) {
            ch = ch.substring(0, 1);
        }
        setAttribute("char", ch);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public String getChOff() {
        return getAttribute("charoff");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public void setChOff(String chOff) {
        setAttribute("charoff", chOff);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public String getVAlign() {
        return capitalize(getAttribute("valign"));
    }

    @Override // mf.org.w3c.dom.html.HTMLTableRowElement
    public void setVAlign(String vAlign) {
        setAttribute("valign", vAlign);
    }

    @Override // mf.org.apache.xerces.dom.ElementImpl, mf.org.apache.xerces.dom.ParentNode, mf.org.apache.xerces.dom.ChildNode, mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.Node
    public Node cloneNode(boolean deep) {
        HTMLTableRowElementImpl clonedNode = (HTMLTableRowElementImpl) super.cloneNode(deep);
        clonedNode._cells = null;
        return clonedNode;
    }

    public HTMLTableRowElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
