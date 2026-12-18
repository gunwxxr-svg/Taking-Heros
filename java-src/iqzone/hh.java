package iqzone;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import mf.org.apache.xml.serialize.Method;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* JADX INFO: compiled from: PostitialConfigurationParser.java */
/* JADX INFO: loaded from: classes4.dex */
public class hh extends DefaultHandler {
    private static final Logger a = null;
    private String b;
    private String c;
    private String d;
    private boolean e;
    private final Set<fq> f = new HashSet();
    private int g = -1;
    private int h;
    private int i;
    private boolean j;
    private String k;
    private String l;
    private boolean m;
    private String n;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hh;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hh;-><clinit>()V");
            safedk_hh_clinit_05d3a109d36edfb96490b994560f27c1();
            startTimeStats.stopMeasure("Liqzone/hh;-><clinit>()V");
        }
    }

    static void safedk_hh_clinit_05d3a109d36edfb96490b994560f27c1() {
        a = LoggerFactory.getLogger(hh.class);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String uri, String localName, String qName, Attributes atts) throws SAXException {
        int priority;
        String elementName = a(localName, qName);
        if (elementName.equals(CampaignEx.JSON_KEY_AD_R)) {
            if (atts.getValue("cf") != null) {
                this.n = atts.getValue("cf");
                return;
            }
            this.c = atts.getValue("s");
            this.d = atts.getValue("i");
            this.l = atts.getValue("hs");
            this.b = atts.getValue("pcfv");
            return;
        }
        if (elementName.equals("cv")) {
            String name = atts.getValue("n");
            if (name.equalsIgnoreCase("AppTermination")) {
                this.g = Integer.parseInt(atts.getValue("id"));
                return;
            }
            if (name.equalsIgnoreCase("BackButton")) {
                this.g = Integer.parseInt(atts.getValue("id"));
                return;
            }
            if (name.equalsIgnoreCase("PostitialApp")) {
                this.e = Integer.parseInt(atts.getValue(com.my.target.i.N)) == 1;
                this.h = Integer.parseInt(atts.getValue("m"));
                this.i = Integer.parseInt(atts.getValue("v"));
                this.k = atts.getValue("pa");
                this.m = Integer.parseInt(atts.getValue("rme")) == 1;
                String eventsDisabledString = atts.getValue("le");
                if (eventsDisabledString != null) {
                    if (eventsDisabledString.equals("1")) {
                        this.j = false;
                        return;
                    } else {
                        this.j = true;
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (elementName.equals(TtmlNode.TAG_P) && this.g >= 0) {
            int refreshInterval = Integer.parseInt(atts.getValue("ris"));
            int termTypeID = Integer.parseInt(atts.getValue(BigQueryEvent.Builder.ParamKeys.SID));
            int sourceID = Integer.parseInt(atts.getValue("id"));
            int firstPercentage = Integer.parseInt(atts.getValue(Method.FOP));
            int subsequentPercentage = Integer.parseInt(atts.getValue("sop"));
            String accountID = atts.getValue("c");
            String at = atts.getValue("at");
            int groupID = Integer.parseInt(atts.getValue("gid"));
            int groupWeight = Integer.parseInt(atts.getValue("gw"));
            String pAttrib = atts.getValue(TtmlNode.TAG_P);
            a.debug("priority pAttrib = " + pAttrib);
            if (pAttrib == null || pAttrib == "") {
                priority = 1;
            } else {
                priority = Integer.parseInt(pAttrib);
            }
            List<Integer> adTypePriority = new ArrayList<>();
            if (at != null && !at.trim().equals("")) {
                String[] split = at.split(",");
                for (String item : split) {
                    adTypePriority.add(Integer.valueOf(Integer.parseInt(item)));
                    a.debug("priority integer.parseint = " + Integer.parseInt(item));
                }
            }
            this.f.add(new fq(termTypeID, sourceID, accountID, priority, refreshInterval, adTypePriority, this.g, firstPercentage, subsequentPercentage, this.m, groupID, groupWeight));
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] acData, int iStart, int iLength) throws SAXException {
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
        String elementName = a(localName, qName);
        if (elementName.equals("cv")) {
            this.g = -1;
        }
    }

    public j a() {
        a.info("Producing Postitial Configuration:");
        a.info("i:" + this.d);
        a.info("version: " + this.b);
        a.info("s: " + this.c);
        return this.n != null ? new j(this.n) : new j(this.b, this.h, this.i, this.e, this.c, "", this.d, this.f, this.j, this.k, this.l, this.m);
    }
}
