package mf.org.apache.html.dom;

import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.html.HTMLTableCellElement;
import mf.org.w3c.dom.html.HTMLTableRowElement;

/* JADX INFO: loaded from: classes4.dex */
public class HTMLTableCellElementImpl extends HTMLElementImpl implements HTMLTableCellElement {
    private static final long serialVersionUID = -2406518157464313922L;

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public int getCellIndex() {
        int index;
        Node parent = getParentNode();
        if (parent instanceof HTMLTableRowElement) {
            Node child = parent.getFirstChild();
            int index2 = 0;
            while (child != null) {
                if (!(child instanceof HTMLTableCellElement)) {
                    index = index2;
                } else {
                    if (child == this) {
                        return index2;
                    }
                    index = index2 + 1;
                }
                child = child.getNextSibling();
                index2 = index;
            }
        }
        return -1;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public void setCellIndex(int cellIndex) {
        Node parent = getParentNode();
        if (parent instanceof HTMLTableRowElement) {
            for (Node child = parent.getFirstChild(); child != null; child = child.getNextSibling()) {
                if (child instanceof HTMLTableCellElement) {
                    if (cellIndex == 0) {
                        if (this != child) {
                            parent.insertBefore(this, child);
                            return;
                        }
                        return;
                    }
                    cellIndex--;
                }
            }
        }
        parent.appendChild(this);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public String getAbbr() {
        return getAttribute("abbr");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public void setAbbr(String abbr) {
        setAttribute("abbr", abbr);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public String getAlign() {
        return capitalize(getAttribute("align"));
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public void setAlign(String align) {
        setAttribute("align", align);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public String getAxis() {
        return getAttribute("axis");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public void setAxis(String axis) {
        setAttribute("axis", axis);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public String getBgColor() {
        return getAttribute("bgcolor");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public void setBgColor(String bgColor) {
        setAttribute("bgcolor", bgColor);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public String getCh() {
        String ch = getAttribute("char");
        if (ch != null && ch.length() > 1) {
            return ch.substring(0, 1);
        }
        return ch;
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public void setCh(String ch) {
        if (ch != null && ch.length() > 1) {
            ch = ch.substring(0, 1);
        }
        setAttribute("char", ch);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public String getChOff() {
        return getAttribute("charoff");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public void setChOff(String chOff) {
        setAttribute("charoff", chOff);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public int getColSpan() {
        return getInteger(getAttribute("colspan"));
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public void setColSpan(int colspan) {
        setAttribute("colspan", String.valueOf(colspan));
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public String getHeaders() {
        return getAttribute("headers");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public void setHeaders(String headers) {
        setAttribute("headers", headers);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public String getHeight() {
        return getAttribute("height");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public void setHeight(String height) {
        setAttribute("height", height);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public boolean getNoWrap() {
        return getBinary("nowrap");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public void setNoWrap(boolean noWrap) {
        setAttribute("nowrap", noWrap);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public int getRowSpan() {
        return getInteger(getAttribute("rowspan"));
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public void setRowSpan(int rowspan) {
        setAttribute("rowspan", String.valueOf(rowspan));
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public String getScope() {
        return getAttribute("scope");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public void setScope(String scope) {
        setAttribute("scope", scope);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public String getVAlign() {
        return capitalize(getAttribute("valign"));
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public void setVAlign(String vAlign) {
        setAttribute("valign", vAlign);
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public String getWidth() {
        return getAttribute("width");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCellElement
    public void setWidth(String width) {
        setAttribute("width", width);
    }

    public HTMLTableCellElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
