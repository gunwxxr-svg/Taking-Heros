package com.hyprmx.android.sdk.vast;

import android.content.Context;
import android.util.Pair;
import com.hyprmx.android.sdk.api.data.TrackingPixel;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.hyprmx.android.sdk.utility.Utils;
import com.my.target.bj;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.StringReader;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;

/* JADX INFO: loaded from: classes4.dex */
public class VastXMLContent {
    private final c a;
    private final a b;
    public String errorMessage;
    public final String key;
    public final String xmlString;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class b {
        public static final b a = null;
        public static final b b = null;
        public static final b c = null;
        public static final b d = null;
        public static final b e = null;
        public static final b f = null;
        public static final b g = null;
        public static final b h = null;
        public static final b i = null;
        public static final b j = null;
        public static final b k = null;
        private static final /* synthetic */ b[] l = null;

        static {
            Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/vast/VastXMLContent$b;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/vast/VastXMLContent$b;-><clinit>()V");
            safedk_VastXMLContent$b_clinit_8679c5ae947368cd56e2672c88f538ee();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/vast/VastXMLContent$b;-><clinit>()V");
        }

        private b(String str, int i2) {
            super(str, i2);
        }

        public static b valueOf(String name) {
            return (b) Enum.valueOf(b.class, name);
        }

        public static b[] values() {
            return (b[]) l.clone();
        }

        static void safedk_VastXMLContent$b_clinit_8679c5ae947368cd56e2672c88f538ee() {
            a = new b("Inline", 0);
            b = new b(bj.fJ, 1);
            c = new b(bj.fM, 2);
            d = new b(bj.fN, 3);
            e = new b(bj.fP, 4);
            f = new b(bj.fT, 5);
            g = new b(bj.fU, 6);
            h = new b(bj.fR, 7);
            i = new b(bj.fI, 8);
            j = new b(bj.fF, 9);
            k = new b("Invalid", 10);
            l = new b[]{a, b, c, d, e, f, g, h, i, j, k};
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class c {
        int a;
        int b;
        String c;
        String d;
        int e;

        c() {
        }
    }

    protected VastXMLContent(String xmlString, String key, Context context) throws ParserConfigurationException, SAXException, IOException {
        c cVar;
        byte b2 = 0;
        Utils.assertRunningOnMainThread();
        if (xmlString == null || xmlString.length() <= 0) {
            throw new SAXException("XML string is empty");
        }
        this.key = key;
        this.xmlString = xmlString;
        XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
        xMLReader.setContentHandler(new a(this, b2));
        xMLReader.parse(new InputSource(new StringReader(this.xmlString)));
        this.b = (a) xMLReader.getContentHandler();
        for (Pair<String, String> pair : this.b.c) {
            this.b.a.add(new TrackingPixel("progress", (String) pair.first, Integer.valueOf(Math.round((Float.valueOf(((String) pair.second).replace("%", "")).floatValue() / 100.0f) * getVideoDuration()))));
        }
        List<c> list = this.b.b;
        final int iMax = Math.max(HyprMXViewUtilities.displayWidth(context), HyprMXViewUtilities.displayHeight(context));
        final int iMin = Math.min(HyprMXViewUtilities.displayWidth(context), HyprMXViewUtilities.displayHeight(context));
        Utils.assertRunningOnMainThread();
        Collections.sort(list, new Comparator<c>() { // from class: com.hyprmx.android.sdk.vast.VastXMLContent.1
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(c cVar2, c cVar3) {
                c cVar4 = cVar2;
                c cVar5 = cVar3;
                int i = iMax - cVar4.a;
                int i2 = iMin - cVar4.b;
                int i3 = iMax - cVar5.a;
                int i4 = iMin - cVar5.b;
                int iMax2 = Math.max(Math.abs(i), Math.abs(i2));
                int iMax3 = Math.max(Math.abs(i3), Math.abs(i4));
                if (iMax2 == iMax3) {
                    return cVar5.e - cVar4.e;
                }
                return iMax2 - iMax3;
            }
        });
        if (list.size() > 0) {
            cVar = list.get(0);
        } else {
            cVar = null;
        }
        this.a = cVar;
        if (!this.b.l) {
            if (this.a == null) {
                throw new SAXException("No valid media file found.");
            }
            if (this.a.a <= 0) {
                throw new SAXException("Invalid width: " + this.a.a);
            }
            if (this.a.b <= 0) {
                throw new SAXException("Invalid height: " + this.a.b);
            }
        }
    }

    public List<TrackingPixel> getTrackingPixels() {
        Utils.assertRunningOnMainThread();
        return this.b.a;
    }

    public String getVideoURL() {
        Utils.assertRunningOnMainThread();
        if (this.a != null) {
            return this.a.c;
        }
        return null;
    }

    public int getSkipOffset() {
        Utils.assertRunningOnMainThread();
        return this.b.j;
    }

    public String getClickThrough() {
        Utils.assertRunningOnMainThread();
        return this.b.e;
    }

    public boolean isWrapper() {
        Utils.assertRunningOnMainThread();
        return this.b.l;
    }

    public String getVastTagURI() {
        Utils.assertRunningOnMainThread();
        return this.b.h;
    }

    public int getVideoDuration() {
        Utils.assertRunningOnMainThread();
        return this.b.i;
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class a extends DefaultHandler {
        final List<TrackingPixel> a;
        final List<c> b;
        final List<Pair<String, String>> c;
        c d;
        String e;
        String f;
        String g;
        String h;
        int i;
        int j;
        boolean k;
        boolean l;
        b m;
        StringBuffer n;

        private a() {
            this.a = new ArrayList();
            this.b = new ArrayList();
            this.c = new ArrayList();
            this.k = false;
            this.m = b.k;
            this.n = new StringBuffer();
        }

        /* synthetic */ a(VastXMLContent vastXMLContent, byte b) {
            this();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException, NumberFormatException {
            Utils.assertRunningOnMainThread();
            if (a(localName) != b.k) {
                this.m = a(localName);
            } else {
                this.m = a(qName);
            }
            if (this.m == b.c) {
                this.k = true;
                if (attributes.getValue(bj.ga) != null) {
                    this.j = VastXMLContent.a(attributes.getValue(bj.ga));
                    return;
                }
                return;
            }
            if (this.m == b.i) {
                this.l = true;
                return;
            }
            if (this.k) {
                if (this.m == b.e) {
                    this.f = attributes.getValue("event");
                    if (this.f.equals("progress")) {
                        this.g = attributes.getValue("offset");
                        return;
                    }
                    return;
                }
                if (this.m == b.h) {
                    this.d = new c();
                    this.d.a = Integer.parseInt(attributes.getValue("width"));
                    this.d.b = Integer.parseInt(attributes.getValue("height"));
                    this.d.e = Integer.parseInt(attributes.getValue("bitrate"));
                    this.d.d = attributes.getValue("type");
                }
            }
        }

        private static b a(String str) {
            Utils.assertRunningOnMainThread();
            try {
                return b.valueOf(str);
            } catch (Exception e) {
                return b.k;
            }
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void endElement(String uri, String localName, String qName) throws SAXException {
            b bVarA;
            Utils.assertRunningOnMainThread();
            if (a(localName) != b.k) {
                bVarA = a(localName);
            } else {
                bVarA = a(qName);
            }
            if (bVarA == b.c) {
                this.k = false;
            } else {
                String strTrim = this.n.toString().trim();
                if (strTrim.length() > 0) {
                    if (this.k) {
                        if (this.m == b.e && this.f != null && b(strTrim)) {
                            if (this.g != null) {
                                if (this.g.endsWith("%")) {
                                    this.c.add(new Pair<>(strTrim, this.g));
                                } else {
                                    this.a.add(new TrackingPixel(this.f, strTrim, Integer.valueOf(VastXMLContent.a(this.g))));
                                }
                            } else {
                                this.a.add(new TrackingPixel(this.f, strTrim));
                            }
                        } else if (this.m == b.f && b(strTrim)) {
                            this.e = strTrim;
                        } else if (this.m == b.g && b(strTrim)) {
                            this.a.add(new TrackingPixel("click", strTrim));
                        } else if (this.m == b.h && b(strTrim)) {
                            String str = this.d.d;
                            Utils.assertRunningOnMainThread();
                            boolean z = str.equalsIgnoreCase("video/3gpp") || str.equalsIgnoreCase("video/3gp") || str.equalsIgnoreCase("video/m4v") || str.equalsIgnoreCase("video/mp4");
                            if (!z) {
                                VastXMLContent.this.errorMessage = "Video type unsupported. offer_id: " + VastXMLContent.this.key;
                            } else {
                                Utils.assertRunningOnMainThread();
                                if (!strTrim.toLowerCase().endsWith(".flv")) {
                                    this.d.c = strTrim;
                                    this.b.add(this.d);
                                } else {
                                    VastXMLContent.this.errorMessage = "Video url unsupported. offer_id: " + VastXMLContent.this.key;
                                }
                            }
                            this.d = null;
                        } else if (this.m == b.d) {
                            this.i = VastXMLContent.a(strTrim);
                        }
                    } else if (this.m == b.b && b(strTrim)) {
                        this.a.add(new TrackingPixel("impression", strTrim));
                    } else if (this.m == b.j) {
                        this.h = strTrim;
                    }
                }
            }
            this.n.setLength(0);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void characters(char[] ch, int start, int length) throws SAXException {
            String str = new String(ch, start, length);
            if (this.n != null) {
                this.n.append(str);
            }
        }

        private static boolean b(String str) {
            Utils.assertRunningOnMainThread();
            try {
                new URL(str).toURI();
                return true;
            } catch (MalformedURLException | URISyntaxException e) {
                HyprMXLog.e("Malformed url from vast tag with url " + str + "\nError: " + e);
                return false;
            }
        }
    }

    protected static int a(String str) {
        String[] strArrSplit = str.replace("\"", "").split(":");
        return Math.round(Float.parseFloat(strArrSplit[2]) * 1000.0f) + Math.round(Float.parseFloat(strArrSplit[0]) * 60.0f * 60.0f * 1000.0f) + 0 + Math.round(Float.parseFloat(strArrSplit[1]) * 60.0f * 1000.0f);
    }
}
