package mf.org.apache.xerces.dom;

/* JADX INFO: loaded from: classes4.dex */
public class DeferredDocumentTypeImpl extends DocumentTypeImpl implements DeferredNode {
    static final long serialVersionUID = -2172579663227313509L;
    protected transient int fNodeIndex;

    DeferredDocumentTypeImpl(DeferredDocumentImpl ownerDocument, int nodeIndex) {
        super(ownerDocument, null);
        this.fNodeIndex = nodeIndex;
        needsSyncData(true);
        needsSyncChildren(true);
    }

    @Override // mf.org.apache.xerces.dom.DeferredNode
    public int getNodeIndex() {
        return this.fNodeIndex;
    }

    @Override // mf.org.apache.xerces.dom.NodeImpl
    protected void synchronizeData() {
        needsSyncData(false);
        DeferredDocumentImpl ownerDocument = (DeferredDocumentImpl) this.ownerDocument;
        this.name = ownerDocument.getNodeName(this.fNodeIndex);
        this.publicID = ownerDocument.getNodeValue(this.fNodeIndex);
        this.systemID = ownerDocument.getNodeURI(this.fNodeIndex);
        int extraDataIndex = ownerDocument.getNodeExtra(this.fNodeIndex);
        this.internalSubset = ownerDocument.getNodeValue(extraDataIndex);
    }

    @Override // mf.org.apache.xerces.dom.ParentNode
    protected void synchronizeChildren() {
        boolean orig = ownerDocument().getMutationEvents();
        ownerDocument().setMutationEvents(false);
        needsSyncChildren(false);
        DeferredDocumentImpl ownerDocument = (DeferredDocumentImpl) this.ownerDocument;
        this.entities = new NamedNodeMapImpl(this);
        this.notations = new NamedNodeMapImpl(this);
        this.elements = new NamedNodeMapImpl(this);
        DeferredNode last = null;
        for (int index = ownerDocument.getLastChild(this.fNodeIndex); index != -1; index = ownerDocument.getPrevSibling(index)) {
            DeferredNode node = ownerDocument.getNodeObject(index);
            int type = node.getNodeType();
            switch (type) {
                case 1:
                    if (((DocumentImpl) getOwnerDocument()).allowGrammarAccess) {
                        insertBefore(node, last);
                        last = node;
                    }
                    break;
                case 6:
                    this.entities.setNamedItem(node);
                    continue;
                    break;
                case 12:
                    this.notations.setNamedItem(node);
                    continue;
                    break;
                case 21:
                    this.elements.setNamedItem(node);
                    continue;
                    break;
            }
            System.out.println("DeferredDocumentTypeImpl#synchronizeInfo: node.getNodeType() = " + ((int) node.getNodeType()) + ", class = " + node.getClass().getName());
        }
        ownerDocument().setMutationEvents(orig);
        setReadOnly(true, false);
    }
}
