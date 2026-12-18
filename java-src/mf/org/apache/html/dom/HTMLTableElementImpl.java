package mf.org.apache.html.dom;

import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.html.HTMLCollection;
import mf.org.w3c.dom.html.HTMLElement;
import mf.org.w3c.dom.html.HTMLTableCaptionElement;
import mf.org.w3c.dom.html.HTMLTableElement;
import mf.org.w3c.dom.html.HTMLTableRowElement;
import mf.org.w3c.dom.html.HTMLTableSectionElement;

/* JADX INFO: loaded from: classes2.dex */
public class HTMLTableElementImpl extends HTMLElementImpl implements HTMLTableElement {
    private static final long serialVersionUID = -1824053099870917532L;
    private HTMLCollectionImpl _bodies;
    private HTMLCollectionImpl _rows;

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public synchronized HTMLTableCaptionElement getCaption() {
        HTMLTableCaptionElement hTMLTableCaptionElement;
        for (Node child = getFirstChild(); child != null; child = child.getNextSibling()) {
            if ((child instanceof HTMLTableCaptionElement) && child.getNodeName().equals("CAPTION")) {
                hTMLTableCaptionElement = (HTMLTableCaptionElement) child;
            }
        }
        hTMLTableCaptionElement = null;
        return hTMLTableCaptionElement;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public synchronized void setCaption(HTMLTableCaptionElement caption) {
        if (caption != null) {
            if (!caption.getTagName().equals("CAPTION")) {
                throw new IllegalArgumentException("HTM016 Argument 'caption' is not an element of type <CAPTION>.");
            }
        }
        deleteCaption();
        if (caption != null) {
            appendChild(caption);
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public synchronized HTMLElement createCaption() {
        HTMLElement hTMLElement;
        HTMLElement section = getCaption();
        if (section != null) {
            hTMLElement = section;
        } else {
            HTMLElement section2 = new HTMLTableCaptionElementImpl((HTMLDocumentImpl) getOwnerDocument(), "CAPTION");
            appendChild(section2);
            hTMLElement = section2;
        }
        return hTMLElement;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public synchronized void deleteCaption() {
        Node old = getCaption();
        if (old != null) {
            removeChild(old);
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public synchronized HTMLTableSectionElement getTHead() {
        HTMLTableSectionElement hTMLTableSectionElement;
        for (Node child = getFirstChild(); child != null; child = child.getNextSibling()) {
            if ((child instanceof HTMLTableSectionElement) && child.getNodeName().equals("THEAD")) {
                hTMLTableSectionElement = (HTMLTableSectionElement) child;
            }
        }
        hTMLTableSectionElement = null;
        return hTMLTableSectionElement;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public synchronized void setTHead(HTMLTableSectionElement tHead) {
        if (tHead != null) {
            if (!tHead.getTagName().equals("THEAD")) {
                throw new IllegalArgumentException("HTM017 Argument 'tHead' is not an element of type <THEAD>.");
            }
        }
        deleteTHead();
        if (tHead != null) {
            appendChild(tHead);
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public synchronized HTMLElement createTHead() {
        HTMLElement hTMLElement;
        HTMLElement section = getTHead();
        if (section != null) {
            hTMLElement = section;
        } else {
            HTMLElement section2 = new HTMLTableSectionElementImpl((HTMLDocumentImpl) getOwnerDocument(), "THEAD");
            appendChild(section2);
            hTMLElement = section2;
        }
        return hTMLElement;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public synchronized void deleteTHead() {
        Node old = getTHead();
        if (old != null) {
            removeChild(old);
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public synchronized HTMLTableSectionElement getTFoot() {
        HTMLTableSectionElement hTMLTableSectionElement;
        for (Node child = getFirstChild(); child != null; child = child.getNextSibling()) {
            if ((child instanceof HTMLTableSectionElement) && child.getNodeName().equals("TFOOT")) {
                hTMLTableSectionElement = (HTMLTableSectionElement) child;
            }
        }
        hTMLTableSectionElement = null;
        return hTMLTableSectionElement;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public synchronized void setTFoot(HTMLTableSectionElement tFoot) {
        if (tFoot != null) {
            if (!tFoot.getTagName().equals("TFOOT")) {
                throw new IllegalArgumentException("HTM018 Argument 'tFoot' is not an element of type <TFOOT>.");
            }
        }
        deleteTFoot();
        if (tFoot != null) {
            appendChild(tFoot);
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public synchronized HTMLElement createTFoot() {
        HTMLElement hTMLElement;
        HTMLElement section = getTFoot();
        if (section != null) {
            hTMLElement = section;
        } else {
            HTMLElement section2 = new HTMLTableSectionElementImpl((HTMLDocumentImpl) getOwnerDocument(), "TFOOT");
            appendChild(section2);
            hTMLElement = section2;
        }
        return hTMLElement;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public synchronized void deleteTFoot() {
        Node old = getTFoot();
        if (old != null) {
            removeChild(old);
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public HTMLCollection getRows() {
        if (this._rows == null) {
            this._rows = new HTMLCollectionImpl(this, (short) 7);
        }
        return this._rows;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public HTMLCollection getTBodies() {
        if (this._bodies == null) {
            this._bodies = new HTMLCollectionImpl(this, (short) -2);
        }
        return this._bodies;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public String getAlign() {
        return capitalize(getAttribute("align"));
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public void setAlign(String align) {
        setAttribute("align", align);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public String getBgColor() {
        return getAttribute("bgcolor");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public void setBgColor(String bgColor) {
        setAttribute("bgcolor", bgColor);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public String getBorder() {
        return getAttribute("border");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public void setBorder(String border) {
        setAttribute("border", border);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public String getCellPadding() {
        return getAttribute("cellpadding");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public void setCellPadding(String cellPadding) {
        setAttribute("cellpadding", cellPadding);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public String getCellSpacing() {
        return getAttribute("cellspacing");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public void setCellSpacing(String cellSpacing) {
        setAttribute("cellspacing", cellSpacing);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public String getFrame() {
        return capitalize(getAttribute("frame"));
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public void setFrame(String frame) {
        setAttribute("frame", frame);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public String getRules() {
        return capitalize(getAttribute("rules"));
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public void setRules(String rules) {
        setAttribute("rules", rules);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public String getSummary() {
        return getAttribute("summary");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public void setSummary(String summary) {
        setAttribute("summary", summary);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public String getWidth() {
        return getAttribute("width");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public void setWidth(String width) {
        setAttribute("width", width);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public HTMLElement insertRow(int index) {
        HTMLTableRowElementImpl newRow = new HTMLTableRowElementImpl((HTMLDocumentImpl) getOwnerDocument(), "TR");
        insertRowX(index, newRow);
        return newRow;
    }

    void insertRowX(int index, HTMLTableRowElementImpl newRow) {
        Node lastSection = null;
        for (Node child = getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child instanceof HTMLTableRowElement) {
                if (index == 0) {
                    insertBefore(newRow, child);
                    return;
                }
            } else if (child instanceof HTMLTableSectionElementImpl) {
                lastSection = child;
                index = ((HTMLTableSectionElementImpl) child).insertRowX(index, newRow);
                if (index < 0) {
                    return;
                }
            } else {
                continue;
            }
        }
        if (lastSection != null) {
            lastSection.appendChild(newRow);
        } else {
            appendChild(newRow);
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLTableElement
    public synchronized void deleteRow(int index) {
        for (Node child = getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child instanceof HTMLTableRowElement) {
                if (index == 0) {
                    removeChild(child);
                    break;
                }
                index--;
            } else {
                if ((child instanceof HTMLTableSectionElementImpl) && (index = ((HTMLTableSectionElementImpl) child).deleteRowX(index)) < 0) {
                    break;
                }
            }
        }
    }

    @Override // mf.org.apache.xerces.dom.ElementImpl, mf.org.apache.xerces.dom.ParentNode, mf.org.apache.xerces.dom.ChildNode, mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.Node
    public Node cloneNode(boolean deep) {
        HTMLTableElementImpl clonedNode = (HTMLTableElementImpl) super.cloneNode(deep);
        clonedNode._rows = null;
        clonedNode._bodies = null;
        return clonedNode;
    }

    public HTMLTableElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
