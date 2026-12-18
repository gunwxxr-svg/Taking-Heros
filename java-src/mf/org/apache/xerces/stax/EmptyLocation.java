package mf.org.apache.xerces.stax;

import mf.javax.xml.stream.Location;

/* JADX INFO: loaded from: classes4.dex */
public final class EmptyLocation implements Location {
    private static final EmptyLocation EMPTY_LOCATION_INSTANCE = new EmptyLocation();

    private EmptyLocation() {
    }

    public static EmptyLocation getInstance() {
        return EMPTY_LOCATION_INSTANCE;
    }

    @Override // mf.javax.xml.stream.Location
    public int getLineNumber() {
        return -1;
    }

    @Override // mf.javax.xml.stream.Location
    public int getColumnNumber() {
        return -1;
    }

    @Override // mf.javax.xml.stream.Location
    public int getCharacterOffset() {
        return -1;
    }

    @Override // mf.javax.xml.stream.Location
    public String getPublicId() {
        return null;
    }

    @Override // mf.javax.xml.stream.Location
    public String getSystemId() {
        return null;
    }
}
