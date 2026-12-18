package iqzone;

import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* JADX INFO: compiled from: LogEventParser.java */
/* JADX INFO: loaded from: classes4.dex */
public class hg extends DefaultHandler {
    private static final Logger a = null;
    private String b;
    private String c;
    private String d;
    private boolean e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hg;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hg;-><clinit>()V");
            safedk_hg_clinit_bd6bea93aa307870c9fe23ff77c9fe30();
            startTimeStats.stopMeasure("Liqzone/hg;-><clinit>()V");
        }
    }

    static void safedk_hg_clinit_bd6bea93aa307870c9fe23ff77c9fe30() {
        a = LoggerFactory.getLogger(hg.class);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String uri, String localName, String qName, Attributes atts) throws SAXException {
        String elementName = a(localName, qName);
        a.debug("response elem: " + elementName);
        a.debug("response elem2: " + localName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + qName);
        if (elementName.equals(CampaignEx.JSON_KEY_AD_R)) {
            this.b = atts.getValue("s");
            this.c = atts.getValue("i");
            if (this.b == null || this.c == null) {
                throw new SAXException("<LogEventParser><1>, Invalid Response");
            }
            return;
        }
        if (elementName.equals("pc")) {
            this.d = atts.getValue("cf");
            this.e = true;
        }
    }

    public static String a(String localName, String qName) {
        String qTrimmed = qName != null ? qName.trim() : "";
        String localTrimmed = localName != null ? localName.trim() : "";
        if (localTrimmed.length() > 0) {
            String elementName = localTrimmed;
            return elementName;
        }
        String elementName2 = qTrimmed;
        return elementName2;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String uri, String localName, String qName) throws SAXException {
    }

    public i a() {
        a.info("i:" + this.c);
        a.info("s: " + this.b);
        return new i(this.b, "", this.c);
    }

    public String b() {
        return this.d;
    }

    public boolean c() {
        return this.e;
    }
}
