package mf.org.apache.xml.serialize;

import java.io.OutputStream;
import java.io.Writer;

/* JADX INFO: loaded from: classes4.dex */
public class XHTMLSerializer extends HTMLSerializer {
    public XHTMLSerializer() {
        super(true, new OutputFormat(Method.XHTML, (String) null, false));
    }

    public XHTMLSerializer(OutputFormat format) {
        super(true, format == null ? new OutputFormat(Method.XHTML, (String) null, false) : format);
    }

    public XHTMLSerializer(Writer writer, OutputFormat format) {
        super(true, format == null ? new OutputFormat(Method.XHTML, (String) null, false) : format);
        setOutputCharStream(writer);
    }

    public XHTMLSerializer(OutputStream output, OutputFormat format) {
        super(true, format == null ? new OutputFormat(Method.XHTML, (String) null, false) : format);
        setOutputByteStream(output);
    }

    @Override // mf.org.apache.xml.serialize.HTMLSerializer, mf.org.apache.xml.serialize.BaseMarkupSerializer, mf.org.apache.xml.serialize.Serializer
    public void setOutputFormat(OutputFormat format) {
        if (format == null) {
            format = new OutputFormat(Method.XHTML, (String) null, false);
        }
        super.setOutputFormat(format);
    }
}
