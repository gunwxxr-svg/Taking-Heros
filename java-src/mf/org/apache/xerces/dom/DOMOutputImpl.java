package mf.org.apache.xerces.dom;

import java.io.OutputStream;
import java.io.Writer;
import mf.org.w3c.dom.ls.LSOutput;

/* JADX INFO: loaded from: classes2.dex */
public class DOMOutputImpl implements LSOutput {
    protected Writer fCharStream = null;
    protected OutputStream fByteStream = null;
    protected String fSystemId = null;
    protected String fEncoding = null;

    @Override // mf.org.w3c.dom.ls.LSOutput
    public Writer getCharacterStream() {
        return this.fCharStream;
    }

    @Override // mf.org.w3c.dom.ls.LSOutput
    public void setCharacterStream(Writer characterStream) {
        this.fCharStream = characterStream;
    }

    @Override // mf.org.w3c.dom.ls.LSOutput
    public OutputStream getByteStream() {
        return this.fByteStream;
    }

    @Override // mf.org.w3c.dom.ls.LSOutput
    public void setByteStream(OutputStream byteStream) {
        this.fByteStream = byteStream;
    }

    @Override // mf.org.w3c.dom.ls.LSOutput
    public String getSystemId() {
        return this.fSystemId;
    }

    @Override // mf.org.w3c.dom.ls.LSOutput
    public void setSystemId(String systemId) {
        this.fSystemId = systemId;
    }

    @Override // mf.org.w3c.dom.ls.LSOutput
    public String getEncoding() {
        return this.fEncoding;
    }

    @Override // mf.org.w3c.dom.ls.LSOutput
    public void setEncoding(String encoding) {
        this.fEncoding = encoding;
    }
}
