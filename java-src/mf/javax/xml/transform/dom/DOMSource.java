package mf.javax.xml.transform.dom;

import mf.javax.xml.transform.Source;
import mf.org.w3c.dom.Node;

/* JADX INFO: loaded from: classes.dex */
public class DOMSource implements Source {
    public static final String FEATURE = "http://javax.xml.transform.dom.DOMSource/feature";
    private Node node;
    private String systemID;

    public DOMSource() {
    }

    public DOMSource(Node n) {
        setNode(n);
    }

    public DOMSource(Node node, String systemID) {
        setNode(node);
        setSystemId(systemID);
    }

    public void setNode(Node node) {
        this.node = node;
    }

    public Node getNode() {
        return this.node;
    }

    @Override // mf.javax.xml.transform.Source
    public void setSystemId(String systemID) {
        this.systemID = systemID;
    }

    @Override // mf.javax.xml.transform.Source
    public String getSystemId() {
        return this.systemID;
    }
}
