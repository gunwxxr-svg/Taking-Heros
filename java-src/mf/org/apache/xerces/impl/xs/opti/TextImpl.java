package mf.org.apache.xerces.impl.xs.opti;

import mf.org.w3c.dom.DOMException;
import mf.org.w3c.dom.Node;

/* JADX INFO: loaded from: classes2.dex */
public class TextImpl extends DefaultText {
    int fCol;
    String fData;
    int fRow;
    SchemaDOM fSchemaDOM;

    public TextImpl(StringBuffer str, SchemaDOM sDOM, int row, int col) {
        this.fData = null;
        this.fSchemaDOM = null;
        this.fData = str.toString();
        this.fSchemaDOM = sDOM;
        this.fRow = row;
        this.fCol = col;
        this.uri = null;
        this.localpart = null;
        this.prefix = null;
        this.rawname = null;
        this.nodeType = (short) 3;
    }

    @Override // mf.org.apache.xerces.impl.xs.opti.NodeImpl, mf.org.apache.xerces.impl.xs.opti.DefaultNode, mf.org.w3c.dom.Node
    public String getNodeName() {
        return "#text";
    }

    @Override // mf.org.apache.xerces.impl.xs.opti.DefaultNode, mf.org.w3c.dom.Node
    public Node getParentNode() {
        return this.fSchemaDOM.relations[this.fRow][0];
    }

    @Override // mf.org.apache.xerces.impl.xs.opti.DefaultNode, mf.org.w3c.dom.Node
    public Node getPreviousSibling() {
        if (this.fCol == 1) {
            return null;
        }
        return this.fSchemaDOM.relations[this.fRow][this.fCol - 1];
    }

    @Override // mf.org.apache.xerces.impl.xs.opti.DefaultNode, mf.org.w3c.dom.Node
    public Node getNextSibling() {
        if (this.fCol == this.fSchemaDOM.relations[this.fRow].length - 1) {
            return null;
        }
        return this.fSchemaDOM.relations[this.fRow][this.fCol + 1];
    }

    @Override // mf.org.apache.xerces.impl.xs.opti.DefaultText, mf.org.w3c.dom.CharacterData
    public String getData() throws DOMException {
        return this.fData;
    }

    @Override // mf.org.apache.xerces.impl.xs.opti.DefaultText, mf.org.w3c.dom.CharacterData
    public int getLength() {
        if (this.fData == null) {
            return 0;
        }
        return this.fData.length();
    }

    @Override // mf.org.apache.xerces.impl.xs.opti.DefaultText, mf.org.w3c.dom.CharacterData
    public String substringData(int offset, int count) throws DOMException {
        if (this.fData == null) {
            return null;
        }
        if (count < 0 || offset < 0 || offset > this.fData.length()) {
            throw new DOMException((short) 1, "parameter error");
        }
        if (offset + count >= this.fData.length()) {
            return this.fData.substring(offset);
        }
        return this.fData.substring(offset, offset + count);
    }
}
