package mf.org.apache.html.dom;

import java.io.Serializable;
import mf.org.w3c.dom.Element;
import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.html.HTMLAnchorElement;
import mf.org.w3c.dom.html.HTMLAppletElement;
import mf.org.w3c.dom.html.HTMLAreaElement;
import mf.org.w3c.dom.html.HTMLCollection;
import mf.org.w3c.dom.html.HTMLElement;
import mf.org.w3c.dom.html.HTMLFormElement;
import mf.org.w3c.dom.html.HTMLImageElement;
import mf.org.w3c.dom.html.HTMLObjectElement;
import mf.org.w3c.dom.html.HTMLOptionElement;
import mf.org.w3c.dom.html.HTMLTableCellElement;
import mf.org.w3c.dom.html.HTMLTableRowElement;
import mf.org.w3c.dom.html.HTMLTableSectionElement;

/* JADX INFO: loaded from: classes.dex */
class HTMLCollectionImpl implements HTMLCollection, Serializable {
    static final short ANCHOR = 1;
    static final short APPLET = 4;
    static final short AREA = -1;
    static final short CELL = -3;
    static final short ELEMENT = 8;
    static final short FORM = 2;
    static final short IMAGE = 3;
    static final short LINK = 5;
    static final short OPTION = 6;
    static final short ROW = 7;
    static final short TBODY = -2;
    private static final long serialVersionUID = 9112122196669185082L;
    private short _lookingFor;
    private Element _topLevel;

    HTMLCollectionImpl(HTMLElement topLevel, short lookingFor) {
        if (topLevel == null) {
            throw new NullPointerException("HTM011 Argument 'topLevel' is null.");
        }
        this._topLevel = topLevel;
        this._lookingFor = lookingFor;
    }

    @Override // mf.org.w3c.dom.html.HTMLCollection
    public final int getLength() {
        return getLength(this._topLevel);
    }

    @Override // mf.org.w3c.dom.html.HTMLCollection
    public final Node item(int index) {
        if (index < 0) {
            throw new IllegalArgumentException("HTM012 Argument 'index' is negative.");
        }
        return item(this._topLevel, new CollectionIndex(index));
    }

    @Override // mf.org.w3c.dom.html.HTMLCollection
    public final Node namedItem(String name) {
        if (name == null) {
            throw new NullPointerException("HTM013 Argument 'name' is null.");
        }
        return namedItem(this._topLevel, name);
    }

    private int getLength(Element topLevel) {
        int length;
        synchronized (topLevel) {
            length = 0;
            for (Node node = topLevel.getFirstChild(); node != null; node = node.getNextSibling()) {
                if (node instanceof Element) {
                    if (collectionMatch((Element) node, null)) {
                        length++;
                    } else if (recurse()) {
                        length += getLength((Element) node);
                    }
                }
            }
        }
        return length;
    }

    private Node item(Element topLevel, CollectionIndex index) {
        Node result;
        synchronized (topLevel) {
            for (Node node = topLevel.getFirstChild(); node != null; node = node.getNextSibling()) {
                if (node instanceof Element) {
                    if (collectionMatch((Element) node, null)) {
                        if (!index.isZero()) {
                            index.decrement();
                        } else {
                            return node;
                        }
                    } else if (recurse() && (result = item((Element) node, index)) != null) {
                        return result;
                    }
                }
            }
            return null;
        }
    }

    private Node namedItem(Element topLevel, String name) {
        Node result;
        synchronized (topLevel) {
            Node node = topLevel.getFirstChild();
            while (node != null) {
                if (node instanceof Element) {
                    if (collectionMatch((Element) node, name)) {
                        return node;
                    }
                    if (recurse() && (result = namedItem((Element) node, name)) != null) {
                        return result;
                    }
                }
                node = node.getNextSibling();
            }
            return node;
        }
    }

    protected boolean recurse() {
        return this._lookingFor > 0;
    }

    protected boolean collectionMatch(Element elem, String name) throws Throwable {
        boolean z;
        synchronized (elem) {
            boolean match = false;
            try {
                switch (this._lookingFor) {
                    case -3:
                        match = elem instanceof HTMLTableCellElement;
                        break;
                    case -2:
                        match = (elem instanceof HTMLTableSectionElement) && elem.getTagName().equals("TBODY");
                        break;
                    case -1:
                        match = elem instanceof HTMLAreaElement;
                        break;
                    case 1:
                        match = (elem instanceof HTMLAnchorElement) && elem.getAttribute("name").length() > 0;
                        break;
                    case 2:
                        match = elem instanceof HTMLFormElement;
                        break;
                    case 3:
                        match = elem instanceof HTMLImageElement;
                        break;
                    case 4:
                        match = (elem instanceof HTMLAppletElement) || ((elem instanceof HTMLObjectElement) && ("application/java".equals(elem.getAttribute("codetype")) || elem.getAttribute("classid").startsWith("java:")));
                        break;
                    case 5:
                        match = ((elem instanceof HTMLAnchorElement) || (elem instanceof HTMLAreaElement)) && elem.getAttribute("href").length() > 0;
                        break;
                    case 6:
                        match = elem instanceof HTMLOptionElement;
                        break;
                    case 7:
                        match = elem instanceof HTMLTableRowElement;
                        break;
                    case 8:
                        match = elem instanceof HTMLFormControl;
                        break;
                }
                if (!match || name == null) {
                    z = match;
                } else {
                    if ((elem instanceof HTMLAnchorElement) && name.equals(elem.getAttribute("name"))) {
                        return true;
                    }
                    boolean match2 = name.equals(elem.getAttribute("id"));
                    z = match2;
                }
                try {
                    return z;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }
}
