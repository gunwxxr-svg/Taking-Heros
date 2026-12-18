package mf.org.apache.xerces.impl.xs.opti;

import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: classes5.dex */
public class NodeImpl extends DefaultNode {
    boolean hidden;
    String localpart;
    short nodeType;
    String prefix;
    String rawname;
    String uri;

    public NodeImpl() {
    }

    public NodeImpl(String prefix, String localpart, String rawname, String uri, short nodeType) {
        this.prefix = prefix;
        this.localpart = localpart;
        this.rawname = rawname;
        this.uri = uri;
        this.nodeType = nodeType;
    }

    @Override // mf.org.apache.xerces.impl.xs.opti.DefaultNode, mf.org.w3c.dom.Node
    public String getNodeName() {
        return this.rawname;
    }

    @Override // mf.org.apache.xerces.impl.xs.opti.DefaultNode, mf.org.w3c.dom.Node
    public String getNamespaceURI() {
        return this.uri;
    }

    @Override // mf.org.apache.xerces.impl.xs.opti.DefaultNode, mf.org.w3c.dom.Node
    public String getPrefix() {
        return this.prefix;
    }

    @Override // mf.org.apache.xerces.impl.xs.opti.DefaultNode, mf.org.w3c.dom.Node
    public String getLocalName() {
        return this.localpart;
    }

    @Override // mf.org.apache.xerces.impl.xs.opti.DefaultNode, mf.org.w3c.dom.Node
    public short getNodeType() {
        return this.nodeType;
    }

    public void setReadOnly(boolean hide, boolean deep) {
        this.hidden = hide;
    }

    public boolean getReadOnly() {
        return this.hidden;
    }

    public String toString() {
        return Constants.RequestParameters.LEFT_BRACKETS + getNodeName() + ": " + getNodeValue() + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
