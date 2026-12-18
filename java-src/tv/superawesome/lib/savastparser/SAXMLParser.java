package tv.superawesome.lib.savastparser;

import com.facebook.ads.AudienceNetworkActivity;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes4.dex */
public class SAXMLParser {

    /* JADX INFO: loaded from: classes2.dex */
    public interface SAXMLIterator {
        void saDidFindXMLElement(Element element);
    }

    public static Document parseXML(String xml) throws ParserConfigurationException, SAXException, IOException, NullPointerException {
        if (xml == null) {
            throw new NullPointerException();
        }
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document doc = db.parse(new InputSource(new ByteArrayInputStream(xml.getBytes(AudienceNetworkActivity.WEBVIEW_ENCODING))));
        doc.getDocumentElement().normalize();
        return doc;
    }

    public static void searchSiblingsAndChildrenOf(Node node, String name, List<Element> list) {
        if (node != null && name != null) {
            NodeList subnodes = new NodeList() { // from class: tv.superawesome.lib.savastparser.SAXMLParser.1
                @Override // org.w3c.dom.NodeList
                public Node item(int index) {
                    return null;
                }

                @Override // org.w3c.dom.NodeList
                public int getLength() {
                    return 0;
                }
            };
            if (node.getNodeType() == 1) {
                subnodes = ((Element) node).getElementsByTagName(name);
            }
            if (node.getNodeType() == 9) {
                subnodes = ((Document) node).getElementsByTagName(name);
            }
            for (int i = 0; i < subnodes.getLength(); i++) {
                if (subnodes.item(i).getNodeType() == 1) {
                    Element e = (Element) subnodes.item(i);
                    if (e.getTagName().equals(name)) {
                        list.add(e);
                    }
                    if (e.getFirstChild() != null) {
                        searchSiblingsAndChildrenOf(e.getFirstChild(), name, list);
                    }
                }
            }
        }
    }

    public static List<Element> searchSiblingsAndChildrenOf(Node node, String name) {
        List<Element> list = new ArrayList<>();
        searchSiblingsAndChildrenOf(node, name, list);
        return list;
    }

    public static void searchSiblingsAndChildrenOf(Node node, String name, SAXMLIterator block) {
        List<Element> list = searchSiblingsAndChildrenOf(node, name);
        for (Element aList : list) {
            block.saDidFindXMLElement(aList);
        }
    }

    public static Element findFirstInstanceInSiblingsAndChildrenOf(Node node, String name) {
        List<Element> list = searchSiblingsAndChildrenOf(node, name);
        if (list.size() >= 1) {
            return list.get(0);
        }
        return null;
    }

    public static boolean checkSiblingsAndChildrenOf(Node node, String name) {
        List<Element> list = searchSiblingsAndChildrenOf(node, name);
        return list.size() > 0;
    }
}
