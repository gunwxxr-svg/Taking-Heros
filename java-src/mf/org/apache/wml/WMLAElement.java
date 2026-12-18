package mf.org.apache.wml;

/* JADX INFO: loaded from: classes4.dex */
public interface WMLAElement extends WMLElement {
    String getHref();

    @Override // mf.org.apache.wml.WMLElement
    String getId();

    String getTitle();

    String getXmlLang();

    void setHref(String str);

    @Override // mf.org.apache.wml.WMLElement
    void setId(String str);

    void setTitle(String str);

    void setXmlLang(String str);
}
