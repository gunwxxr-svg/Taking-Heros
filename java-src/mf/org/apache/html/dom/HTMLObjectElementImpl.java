package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLObjectElement;

/* JADX INFO: loaded from: classes2.dex */
public class HTMLObjectElementImpl extends HTMLElementImpl implements HTMLObjectElement, HTMLFormControl {
    private static final long serialVersionUID = 2276953229932965067L;

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public String getCode() {
        return getAttribute("code");
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setCode(String code) {
        setAttribute("code", code);
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public String getAlign() {
        return capitalize(getAttribute("align"));
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setAlign(String align) {
        setAttribute("align", align);
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public String getArchive() {
        return getAttribute("archive");
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setArchive(String archive) {
        setAttribute("archive", archive);
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public String getBorder() {
        return getAttribute("border");
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setBorder(String border) {
        setAttribute("border", border);
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public String getCodeBase() {
        return getAttribute("codebase");
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setCodeBase(String codeBase) {
        setAttribute("codebase", codeBase);
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public String getCodeType() {
        return getAttribute("codetype");
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setCodeType(String codeType) {
        setAttribute("codetype", codeType);
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public String getData() {
        return getAttribute("data");
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setData(String data) {
        setAttribute("data", data);
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public boolean getDeclare() {
        return getBinary("declare");
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setDeclare(boolean declare) {
        setAttribute("declare", declare);
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public String getHeight() {
        return getAttribute("height");
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setHeight(String height) {
        setAttribute("height", height);
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public String getHspace() {
        return getAttribute("hspace");
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setHspace(String hspace) {
        setAttribute("hspace", hspace);
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public String getName() {
        return getAttribute("name");
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setName(String name) {
        setAttribute("name", name);
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public String getStandby() {
        return getAttribute("standby");
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setStandby(String standby) {
        setAttribute("standby", standby);
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public int getTabIndex() {
        try {
            return Integer.parseInt(getAttribute("tabindex"));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setTabIndex(int tabIndex) {
        setAttribute("tabindex", String.valueOf(tabIndex));
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public String getType() {
        return getAttribute("type");
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setType(String type) {
        setAttribute("type", type);
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public String getUseMap() {
        return getAttribute("useMap");
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setUseMap(String useMap) {
        setAttribute("useMap", useMap);
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public String getVspace() {
        return getAttribute("vspace");
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setVspace(String vspace) {
        setAttribute("vspace", vspace);
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public String getWidth() {
        return getAttribute("width");
    }

    @Override // mf.org.w3c.dom.html.HTMLObjectElement
    public void setWidth(String width) {
        setAttribute("width", width);
    }

    public HTMLObjectElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
