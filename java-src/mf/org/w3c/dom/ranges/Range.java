package mf.org.w3c.dom.ranges;

import mf.org.w3c.dom.DOMException;
import mf.org.w3c.dom.DocumentFragment;
import mf.org.w3c.dom.Node;

/* JADX INFO: loaded from: classes2.dex */
public interface Range {
    public static final short END_TO_END = 2;
    public static final short END_TO_START = 3;
    public static final short START_TO_END = 1;
    public static final short START_TO_START = 0;

    DocumentFragment cloneContents() throws DOMException;

    Range cloneRange() throws DOMException;

    void collapse(boolean z) throws DOMException;

    short compareBoundaryPoints(short s, Range range) throws DOMException;

    void deleteContents() throws DOMException;

    void detach() throws DOMException;

    DocumentFragment extractContents() throws DOMException;

    boolean getCollapsed() throws DOMException;

    Node getCommonAncestorContainer() throws DOMException;

    Node getEndContainer() throws DOMException;

    int getEndOffset() throws DOMException;

    Node getStartContainer() throws DOMException;

    int getStartOffset() throws DOMException;

    void insertNode(Node node) throws DOMException, RangeException;

    void selectNode(Node node) throws DOMException, RangeException;

    void selectNodeContents(Node node) throws DOMException, RangeException;

    void setEnd(Node node, int i) throws DOMException, RangeException;

    void setEndAfter(Node node) throws DOMException, RangeException;

    void setEndBefore(Node node) throws DOMException, RangeException;

    void setStart(Node node, int i) throws DOMException, RangeException;

    void setStartAfter(Node node) throws DOMException, RangeException;

    void setStartBefore(Node node) throws DOMException, RangeException;

    void surroundContents(Node node) throws DOMException, RangeException;

    String toString() throws DOMException;
}
