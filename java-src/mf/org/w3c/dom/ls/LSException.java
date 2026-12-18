package mf.org.w3c.dom.ls;

/* JADX INFO: loaded from: classes4.dex */
public class LSException extends RuntimeException {
    public static final short PARSE_ERR = 81;
    public static final short SERIALIZE_ERR = 82;
    public short code;

    public LSException(short code, String message) {
        super(message);
        this.code = code;
    }
}
