package mf.org.apache.xerces.dom;

/* JADX INFO: loaded from: classes2.dex */
public class DeferredProcessingInstructionImpl extends ProcessingInstructionImpl implements DeferredNode {
    static final long serialVersionUID = -4643577954293565388L;
    protected transient int fNodeIndex;

    DeferredProcessingInstructionImpl(DeferredDocumentImpl ownerDocument, int nodeIndex) {
        super(ownerDocument, null, null);
        this.fNodeIndex = nodeIndex;
        needsSyncData(true);
    }

    @Override // mf.org.apache.xerces.dom.DeferredNode
    public int getNodeIndex() {
        return this.fNodeIndex;
    }

    @Override // mf.org.apache.xerces.dom.NodeImpl
    protected void synchronizeData() {
        needsSyncData(false);
        DeferredDocumentImpl ownerDocument = (DeferredDocumentImpl) ownerDocument();
        this.target = ownerDocument.getNodeName(this.fNodeIndex);
        this.data = ownerDocument.getNodeValueString(this.fNodeIndex);
    }
}
