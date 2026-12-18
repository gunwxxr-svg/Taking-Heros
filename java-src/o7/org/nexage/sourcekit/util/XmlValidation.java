package o7.org.nexage.sourcekit.util;

import com.outfit7.funnetworks.util.Logger;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import mf.javax.xml.transform.Source;
import mf.javax.xml.transform.stream.StreamSource;
import mf.javax.xml.validation.Schema;
import mf.javax.xml.validation.SchemaFactory;
import mf.javax.xml.validation.Validator;
import mf.org.apache.xerces.jaxp.validation.XMLSchemaFactory;

/* JADX INFO: loaded from: classes3.dex */
public class XmlValidation {
    private static final String TAG = Logger.createTag(XmlTools.class);

    public static boolean validate(InputStream schemaStream, String xml) {
        Logger.info(TAG, "Beginning XSD validation");
        SchemaFactory factory = new XMLSchemaFactory();
        Source schemaSource = new StreamSource(schemaStream);
        Source xmlSource = new StreamSource(new ByteArrayInputStream(xml.getBytes()));
        try {
            Schema schema = factory.newSchema(schemaSource);
            Validator validator = schema.newValidator();
            validator.validate(xmlSource);
            Logger.info(TAG, "Completed XSD validation...");
            return true;
        } catch (Exception e) {
            Logger.error(TAG, e.getMessage(), (Throwable) e);
            return false;
        }
    }
}
