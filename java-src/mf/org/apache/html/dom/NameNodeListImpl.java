package mf.org.apache.html.dom;

import com.outfit7.talkingfriends.InterstitialTransitionScene;
import mf.org.apache.xerces.dom.DeepNodeListImpl;
import mf.org.apache.xerces.dom.ElementImpl;
import mf.org.apache.xerces.dom.NodeImpl;
import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes4.dex */
public class NameNodeListImpl extends DeepNodeListImpl implements NodeList {
    public NameNodeListImpl(NodeImpl rootNode, String tagName) {
        super(rootNode, tagName);
    }

    @Override // mf.org.apache.xerces.dom.DeepNodeListImpl
    protected Node nextMatchingElementAfter(Node current) {
        Node next;
        while (current != null) {
            if (current.hasChildNodes()) {
                current = current.getFirstChild();
            } else if (current != this.rootNode && (next = current.getNextSibling()) != null) {
                current = next;
            } else {
                Node next2 = null;
                while (current != this.rootNode && (next2 = current.getNextSibling()) == null) {
                    current = current.getParentNode();
                }
                current = next2;
            }
            if (current != this.rootNode && current != null && current.getNodeType() == 1) {
                String name = ((ElementImpl) current).getAttribute("name");
                if (name.equals(InterstitialTransitionScene.SCENE_WILDCARD) || name.equals(this.tagName)) {
                    return current;
                }
            }
        }
        return null;
    }
}
