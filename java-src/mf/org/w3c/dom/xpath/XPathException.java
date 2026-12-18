package mf.org.w3c.dom.xpath;

/* JADX INFO: loaded from: classes2.dex */
public class XPathException extends RuntimeException {
    public static final short INVALID_EXPRESSION_ERR = 51;
    public static final short TYPE_ERR = 52;
    public short code;

    public XPathException(short code, String message) {
        super(message);
        this.code = code;
    }
}
