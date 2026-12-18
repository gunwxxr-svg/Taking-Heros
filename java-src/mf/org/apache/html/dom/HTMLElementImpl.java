package mf.org.apache.html.dom;

import com.my.target.i;
import java.util.Locale;
import mf.org.apache.xerces.dom.ElementImpl;
import mf.org.w3c.dom.Attr;
import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.NodeList;
import mf.org.w3c.dom.html.HTMLElement;
import mf.org.w3c.dom.html.HTMLFormElement;

/* JADX INFO: loaded from: classes3.dex */
public class HTMLElementImpl extends ElementImpl implements HTMLElement {
    private static final long serialVersionUID = 5283925246324423495L;

    public HTMLElementImpl(HTMLDocumentImpl owner, String tagName) {
        super(owner, tagName.toUpperCase(Locale.ENGLISH));
    }

    @Override // mf.org.w3c.dom.html.HTMLElement
    public String getId() {
        return getAttribute("id");
    }

    @Override // mf.org.w3c.dom.html.HTMLElement
    public void setId(String id) {
        setAttribute("id", id);
    }

    @Override // mf.org.w3c.dom.html.HTMLElement
    public String getTitle() {
        return getAttribute("title");
    }

    @Override // mf.org.w3c.dom.html.HTMLElement
    public void setTitle(String title) {
        setAttribute("title", title);
    }

    @Override // mf.org.w3c.dom.html.HTMLElement
    public String getLang() {
        return getAttribute(i.L);
    }

    @Override // mf.org.w3c.dom.html.HTMLElement
    public void setLang(String lang) {
        setAttribute(i.L, lang);
    }

    @Override // mf.org.w3c.dom.html.HTMLElement
    public String getDir() {
        return getAttribute("dir");
    }

    @Override // mf.org.w3c.dom.html.HTMLElement
    public void setDir(String dir) {
        setAttribute("dir", dir);
    }

    @Override // mf.org.w3c.dom.html.HTMLElement
    public String getClassName() {
        return getAttribute("class");
    }

    @Override // mf.org.w3c.dom.html.HTMLElement
    public void setClassName(String className) {
        setAttribute("class", className);
    }

    int getInteger(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    boolean getBinary(String name) {
        return getAttributeNode(name) != null;
    }

    void setAttribute(String name, boolean value) {
        if (value) {
            setAttribute(name, name);
        } else {
            removeAttribute(name);
        }
    }

    @Override // mf.org.apache.xerces.dom.ElementImpl, mf.org.w3c.dom.Element
    public Attr getAttributeNode(String attrName) {
        return super.getAttributeNode(attrName.toLowerCase(Locale.ENGLISH));
    }

    @Override // mf.org.apache.xerces.dom.ElementImpl, mf.org.w3c.dom.Element
    public Attr getAttributeNodeNS(String namespaceURI, String localName) {
        return (namespaceURI == null || namespaceURI.length() <= 0) ? super.getAttributeNode(localName.toLowerCase(Locale.ENGLISH)) : super.getAttributeNodeNS(namespaceURI, localName);
    }

    @Override // mf.org.apache.xerces.dom.ElementImpl, mf.org.w3c.dom.Element
    public String getAttribute(String attrName) {
        return super.getAttribute(attrName.toLowerCase(Locale.ENGLISH));
    }

    @Override // mf.org.apache.xerces.dom.ElementImpl, mf.org.w3c.dom.Element
    public String getAttributeNS(String namespaceURI, String localName) {
        return (namespaceURI == null || namespaceURI.length() <= 0) ? super.getAttribute(localName.toLowerCase(Locale.ENGLISH)) : super.getAttributeNS(namespaceURI, localName);
    }

    @Override // mf.org.apache.xerces.dom.ElementImpl, mf.org.w3c.dom.Element
    public final NodeList getElementsByTagName(String tagName) {
        return super.getElementsByTagName(tagName.toUpperCase(Locale.ENGLISH));
    }

    @Override // mf.org.apache.xerces.dom.ElementImpl, mf.org.w3c.dom.Element
    public final NodeList getElementsByTagNameNS(String namespaceURI, String localName) {
        return (namespaceURI == null || namespaceURI.length() <= 0) ? super.getElementsByTagName(localName.toUpperCase(Locale.ENGLISH)) : super.getElementsByTagNameNS(namespaceURI, localName.toUpperCase(Locale.ENGLISH));
    }

    String capitalize(String value) {
        char[] chars = value.toCharArray();
        if (chars.length > 0) {
            chars[0] = Character.toUpperCase(chars[0]);
            for (int i = 1; i < chars.length; i++) {
                chars[i] = Character.toLowerCase(chars[i]);
            }
            return String.valueOf(chars);
        }
        return value;
    }

    String getCapitalized(String name) {
        String value = getAttribute(name);
        if (value != null) {
            char[] chars = value.toCharArray();
            if (chars.length > 0) {
                chars[0] = Character.toUpperCase(chars[0]);
                for (int i = 1; i < chars.length; i++) {
                    chars[i] = Character.toLowerCase(chars[i]);
                }
                return String.valueOf(chars);
            }
            return value;
        }
        return value;
    }

    public HTMLFormElement getForm() {
        for (Node parent = getParentNode(); parent != null; parent = parent.getParentNode()) {
            if (parent instanceof HTMLFormElement) {
                return (HTMLFormElement) parent;
            }
        }
        return null;
    }
}
