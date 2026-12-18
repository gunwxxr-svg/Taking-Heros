package o7.org.nexage.sourcekit.util;

import com.outfit7.funnetworks.util.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.io.StringWriter;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import mf.javax.xml.transform.OutputKeys;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: classes5.dex */
public class XmlTools {
    private static final String TAG = Logger.createTag(XmlTools.class);

    public static void logXmlDocument(Document doc) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "logXmlDocument");
            try {
                TransformerFactory tf = TransformerFactory.newInstance();
                Transformer transformer = tf.newTransformer();
                transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "no");
                transformer.setOutputProperty("method", "xml");
                transformer.setOutputProperty(OutputKeys.INDENT, "yes");
                transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
                transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", Values.VAST_VERSION);
                StringWriter sw = new StringWriter();
                transformer.transform(new DOMSource(doc), new StreamResult(sw));
                Logger.debug(TAG, "%s", (Object) sw);
            } catch (Exception e) {
                Logger.error(TAG, e.getMessage(), (Throwable) e);
            }
        }
    }

    public static String xmlDocumentToString(Document doc) {
        Logger.debug(TAG, "xmlDocumentToString");
        try {
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "no");
            transformer.setOutputProperty("method", "xml");
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", Values.VAST_VERSION);
            StringWriter sw = new StringWriter();
            transformer.transform(new DOMSource(doc), new StreamResult(sw));
            String xml = sw.toString();
            return xml;
        } catch (Exception e) {
            Logger.error(TAG, e.getMessage(), (Throwable) e);
            return null;
        }
    }

    public static String xmlDocumentToString(Node node) {
        Logger.debug(TAG, "xmlDocumentToString");
        try {
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
            transformer.setOutputProperty("method", "xml");
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", Values.VAST_VERSION);
            StringWriter sw = new StringWriter();
            transformer.transform(new DOMSource(node), new StreamResult(sw));
            String xml = sw.toString();
            return xml;
        } catch (Exception e) {
            Logger.error(TAG, e.getMessage(), (Throwable) e);
            return null;
        }
    }

    public static Document stringToDocument(String doc) {
        Logger.debug(TAG, "stringToDocument");
        try {
            DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            InputSource is = new InputSource();
            is.setCharacterStream(new StringReader(doc));
            Document document = db.parse(is);
            return document;
        } catch (Exception e) {
            Logger.error(TAG, e.getMessage(), (Throwable) e);
            return null;
        }
    }

    public static String stringFromStream(InputStream inputStream) throws IOException {
        Logger.debug(TAG, "stringFromStream");
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        while (true) {
            int length = inputStream.read(buffer);
            if (length != -1) {
                baos.write(buffer, 0, length);
            } else {
                byte[] bytes = baos.toByteArray();
                return new String(bytes, "UTF-8");
            }
        }
    }

    public static String getElementValue(Node node) {
        NodeList childNodes = node.getChildNodes();
        String value = null;
        for (int childIndex = 0; childIndex < childNodes.getLength(); childIndex++) {
            Node child = childNodes.item(childIndex);
            CharacterData cd = (CharacterData) child;
            value = cd.getData().trim();
            if (value.length() != 0) {
                Logger.verbose(TAG, "getElementValue: %s", (Object) value);
                return value;
            }
        }
        return value;
    }
}
