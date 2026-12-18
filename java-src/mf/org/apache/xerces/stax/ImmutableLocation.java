package mf.org.apache.xerces.stax;

import mf.javax.xml.stream.Location;

/* JADX INFO: loaded from: classes4.dex */
public class ImmutableLocation implements Location {
    private final int fCharacterOffset;
    private final int fColumnNumber;
    private final int fLineNumber;
    private final String fPublicId;
    private final String fSystemId;

    public ImmutableLocation(Location location) {
        this(location.getCharacterOffset(), location.getColumnNumber(), location.getLineNumber(), location.getPublicId(), location.getSystemId());
    }

    public ImmutableLocation(int characterOffset, int columnNumber, int lineNumber, String publicId, String systemId) {
        this.fCharacterOffset = characterOffset;
        this.fColumnNumber = columnNumber;
        this.fLineNumber = lineNumber;
        this.fPublicId = publicId;
        this.fSystemId = systemId;
    }

    @Override // mf.javax.xml.stream.Location
    public int getCharacterOffset() {
        return this.fCharacterOffset;
    }

    @Override // mf.javax.xml.stream.Location
    public int getColumnNumber() {
        return this.fColumnNumber;
    }

    @Override // mf.javax.xml.stream.Location
    public int getLineNumber() {
        return this.fLineNumber;
    }

    @Override // mf.javax.xml.stream.Location
    public String getPublicId() {
        return this.fPublicId;
    }

    @Override // mf.javax.xml.stream.Location
    public String getSystemId() {
        return this.fSystemId;
    }
}
