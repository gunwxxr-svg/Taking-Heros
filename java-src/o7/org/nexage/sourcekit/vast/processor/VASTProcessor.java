package o7.org.nexage.sourcekit.vast.processor;

import com.my.target.bj;
import com.outfit7.funnetworks.util.Logger;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.nio.charset.Charset;
import javax.xml.parsers.DocumentBuilderFactory;
import o7.org.nexage.sourcekit.VideoType;
import o7.org.nexage.sourcekit.util.XmlTools;
import o7.org.nexage.sourcekit.util.XmlValidation;
import o7.org.nexage.sourcekit.vast.model.VASTModel;
import o7.org.nexage.sourcekit.vast.model.VAST_DOC_ELEMENTS;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes2.dex */
public final class VASTProcessor {
    private static final boolean IS_VALIDATION_ON = false;
    private static final int MAX_VAST_LEVELS = 5;
    private static final String TAG = Logger.createTag(VASTProcessor.class);
    private boolean isVpaid;
    private VASTMediaPicker mediaPicker;
    private StringBuilder mergedVastDocs = new StringBuilder(500);
    private VASTModel vastModel;

    public void setIsVpaid(boolean isVpaid) {
        this.isVpaid = isVpaid;
    }

    public VASTProcessor(VASTMediaPicker mediaPicker) {
        this.mediaPicker = mediaPicker;
    }

    public VASTModel getModel() {
        return this.vastModel;
    }

    public int process(String xmlData, VideoType videoType) {
        Logger.debug(TAG, "process");
        this.vastModel = null;
        try {
            InputStream is = new ByteArrayInputStream(xmlData.getBytes(Charset.defaultCharset().name()));
            int error = processUri(is, 0);
            try {
                is.close();
            } catch (IOException e) {
            }
            if (error == 0) {
                Document mainDoc = wrapMergedVastDocWithVasts();
                this.vastModel = new VASTModel(mainDoc);
                this.vastModel.setIsVpaid(this.isVpaid);
                if (mainDoc == null) {
                    return 3;
                }
                return !VASTModelPostValidator.validate(this.vastModel, this.mediaPicker, videoType) ? 5 : 0;
            }
            return error;
        } catch (UnsupportedEncodingException e2) {
            Logger.error(TAG, e2.getMessage(), (Throwable) e2);
            return 3;
        }
    }

    private Document wrapMergedVastDocWithVasts() {
        Logger.debug(TAG, "wrapmergedVastDocWithVasts");
        this.mergedVastDocs.insert(0, "<VASTS>");
        this.mergedVastDocs.append("</VASTS>");
        String merged = this.mergedVastDocs.toString();
        Logger.verbose(TAG, "Merged VAST doc:\n%s", (Object) merged);
        Document doc = XmlTools.stringToDocument(merged);
        return doc;
    }

    private int processUri(InputStream is, int depth) {
        Logger.debug(TAG, "processUri");
        if (depth >= 5) {
            Logger.error(TAG, "VAST wrapping exceeded max limit of 5.");
            return 6;
        }
        Document doc = createDoc(is);
        if (doc == null) {
            return 3;
        }
        merge(doc);
        NodeList uriToNextDoc = doc.getElementsByTagName(VAST_DOC_ELEMENTS.vastAdTagURI.getValue());
        if (uriToNextDoc == null || uriToNextDoc.getLength() == 0) {
            return 0;
        }
        Logger.debug(TAG, "Doc is a wrapper");
        Node node = uriToNextDoc.item(0);
        String nextUri = XmlTools.getElementValue(node);
        Logger.debug(TAG, "Wrapper URL: %s", (Object) nextUri);
        try {
            URL nextUrl = new URL(nextUri);
            InputStream nextInputStream = nextUrl.openStream();
            int iProcessUri = processUri(nextInputStream, depth + 1);
            try {
                nextInputStream.close();
                return iProcessUri;
            } catch (IOException e) {
                return iProcessUri;
            }
        } catch (Exception e2) {
            Logger.error(TAG, e2.getMessage(), (Throwable) e2);
            return 2;
        }
    }

    private Document createDoc(InputStream is) {
        Logger.debug(TAG, "About to create doc from InputStream");
        try {
            Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(is);
            doc.getDocumentElement().normalize();
            Logger.debug(TAG, "Doc successfully created");
            return doc;
        } catch (Exception e) {
            Logger.error(TAG, e.getMessage(), (Throwable) e);
            return null;
        }
    }

    private void merge(Document newDoc) {
        Logger.debug(TAG, "About to merge doc into main doc");
        NodeList nl = newDoc.getElementsByTagName(bj.fE);
        Node newDocElement = nl.item(0);
        String doc = XmlTools.xmlDocumentToString(newDocElement);
        this.mergedVastDocs.append(doc);
        Logger.debug(TAG, "Merge successful");
    }

    private boolean validateAgainstSchema(Document doc) {
        Logger.debug(TAG, "About to validate doc against schema");
        InputStream stream = VASTProcessor.class.getResourceAsStream("assets/vast_2_0_1_schema.xsd");
        String xml = XmlTools.xmlDocumentToString(doc);
        boolean isValid = XmlValidation.validate(stream, xml);
        try {
            stream.close();
        } catch (IOException e) {
        }
        return isValid;
    }
}
