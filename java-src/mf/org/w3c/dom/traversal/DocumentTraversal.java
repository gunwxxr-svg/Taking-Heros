package mf.org.w3c.dom.traversal;

import mf.org.w3c.dom.DOMException;
import mf.org.w3c.dom.Node;

/* JADX INFO: loaded from: classes2.dex */
public interface DocumentTraversal {
    NodeIterator createNodeIterator(Node node, int i, NodeFilter nodeFilter, boolean z) throws DOMException;

    TreeWalker createTreeWalker(Node node, int i, NodeFilter nodeFilter, boolean z) throws DOMException;
}
