package iqzone;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: compiled from: XmlUtils.java */
/* JADX INFO: loaded from: classes3.dex */
class en {

    /* JADX INFO: compiled from: XmlUtils.java */
    public interface a<T> {
        T b(Node node);
    }

    static Node a(Node node, String nodeName) {
        return a(node, nodeName, (String) null, (List<String>) null);
    }

    static Node a(Node node, String nodeName, String attributeName, List<String> attributeValues) {
        List<Node> nodes;
        if (node == null || nodeName == null || (nodes = b(node, nodeName, attributeName, attributeValues)) == null || nodes.isEmpty()) {
            return null;
        }
        return nodes.get(0);
    }

    static List<Node> b(Node node, String nodeName, String attributeName, List<String> attributeValues) {
        if (node == null || nodeName == null) {
            return null;
        }
        List<Node> nodes = new ArrayList<>();
        NodeList nodeList = node.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); i++) {
            Node childNode = nodeList.item(i);
            if (childNode.getNodeName().equals(nodeName) && a(childNode, attributeName, attributeValues)) {
                nodes.add(childNode);
            }
        }
        return nodes;
    }

    static boolean a(Node node, String attributeName, List<String> attributeValues) {
        Node attrNode;
        if (attributeName == null || attributeValues == null) {
            return true;
        }
        NamedNodeMap attrMap = node.getAttributes();
        return (attrMap == null || (attrNode = attrMap.getNamedItem(attributeName)) == null || !attributeValues.contains(attrNode.getNodeValue())) ? false : true;
    }

    static String a(Node node) {
        if (node == null || node.getFirstChild() == null || node.getFirstChild().getNodeValue() == null) {
            return null;
        }
        return node.getFirstChild().getNodeValue().trim();
    }

    static Integer b(Node node, String attributeName) {
        if (node == null || attributeName == null) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(c(node, attributeName)));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    static String c(Node node, String attributeName) {
        if (node == null || attributeName == null) {
            return null;
        }
        NamedNodeMap attrMap = node.getAttributes();
        Node attrNode = attrMap.getNamedItem(attributeName);
        if (attrNode != null) {
            return attrNode.getNodeValue();
        }
        return null;
    }

    static <T> List<T> a(Document vastDoc, String elementName, String attributeName, String attributeValue, a<T> nodeProcessor) {
        NodeList nodes;
        T processed;
        ArrayList<T> results = new ArrayList<>();
        if (vastDoc != null && (nodes = vastDoc.getElementsByTagName(elementName)) != null) {
            List<String> attributeValues = attributeValue == null ? null : Arrays.asList(attributeValue);
            for (int i = 0; i < nodes.getLength(); i++) {
                Node node = nodes.item(i);
                if (node != null && a(node, attributeName, attributeValues) && (processed = nodeProcessor.b(node)) != null) {
                    results.add(processed);
                }
            }
        }
        return results;
    }

    static List<String> a(Document vastDoc, String elementName) {
        return a(vastDoc, elementName, (String) null, (String) null);
    }

    static List<String> a(Document vastDoc, String elementName, String attributeName, String attributeValue) {
        return a(vastDoc, elementName, attributeName, attributeValue, new a<String>() { // from class: iqzone.en.1
            @Override // iqzone.en.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b(Node node) {
                return en.a(node);
            }
        });
    }

    static List<Node> b(Document vastDoc, String elementName, String attributeName, String attributeValue) {
        return a(vastDoc, elementName, attributeName, attributeValue, new a<Node>() { // from class: iqzone.en.2
            @Override // iqzone.en.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Node b(Node node) {
                return node;
            }
        });
    }
}
