package mf.org.apache.xerces.stax.events;

import java.io.IOException;
import java.io.Writer;
import mf.javax.xml.stream.Location;
import mf.javax.xml.stream.XMLStreamException;
import mf.javax.xml.stream.events.StartDocument;

/* JADX INFO: loaded from: classes3.dex */
public final class StartDocumentImpl extends XMLEventImpl implements StartDocument {
    private final String fCharEncoding;
    private final boolean fEncodingSet;
    private final boolean fIsStandalone;
    private final boolean fStandaloneSet;
    private final String fVersion;

    public StartDocumentImpl(String charEncoding, boolean encodingSet, boolean isStandalone, boolean standaloneSet, String version, Location location) {
        super(7, location);
        this.fCharEncoding = charEncoding;
        this.fEncodingSet = encodingSet;
        this.fIsStandalone = isStandalone;
        this.fStandaloneSet = standaloneSet;
        this.fVersion = version;
    }

    @Override // mf.javax.xml.stream.events.StartDocument
    public String getSystemId() {
        return getLocation().getSystemId();
    }

    @Override // mf.javax.xml.stream.events.StartDocument
    public String getCharacterEncodingScheme() {
        return this.fCharEncoding;
    }

    @Override // mf.javax.xml.stream.events.StartDocument
    public boolean encodingSet() {
        return this.fEncodingSet;
    }

    @Override // mf.javax.xml.stream.events.StartDocument
    public boolean isStandalone() {
        return this.fIsStandalone;
    }

    @Override // mf.javax.xml.stream.events.StartDocument
    public boolean standaloneSet() {
        return this.fStandaloneSet;
    }

    @Override // mf.javax.xml.stream.events.StartDocument
    public String getVersion() {
        return this.fVersion;
    }

    @Override // mf.javax.xml.stream.events.XMLEvent
    public void writeAsEncodedUnicode(Writer writer) throws XMLStreamException {
        try {
            writer.write("<?xml version=\"");
            writer.write((this.fVersion == null || this.fVersion.length() <= 0) ? "1.0" : this.fVersion);
            writer.write(34);
            if (encodingSet()) {
                writer.write(" encoding=\"");
                writer.write(this.fCharEncoding);
                writer.write(34);
            }
            if (standaloneSet()) {
                writer.write(" standalone=\"");
                writer.write(this.fIsStandalone ? "yes" : "no");
                writer.write(34);
            }
            writer.write("?>");
        } catch (IOException ioe) {
            throw new XMLStreamException(ioe);
        }
    }
}
