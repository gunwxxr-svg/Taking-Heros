package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.text.TextUtils;
import android.util.Xml;
import com.facebook.ads.AudienceNetworkActivity;
import com.ironsource.sdk.constants.Constants;
import com.my.target.ag;
import com.my.target.common.models.AudioData;
import com.my.target.common.models.VideoData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: VastParser.java */
/* JADX INFO: loaded from: classes4.dex */
public class bi<T extends ag> {
    private static final String[] fw = null;
    private static final String[] fx = null;

    @NonNull
    private final b adConfig;

    @NonNull
    private final Context bJ;

    @Nullable
    private String ctaText;

    @NonNull
    private final ae eo;
    private boolean fA;

    @Nullable
    private ae fB;

    @NonNull
    private final ArrayList<aq> bP = new ArrayList<>();

    @NonNull
    private final ArrayList<ap> bS = new ArrayList<>();

    @NonNull
    private final ArrayList<ai> fy = new ArrayList<>();

    @NonNull
    private final ArrayList<aq> bO = new ArrayList<>();

    @NonNull
    private final ArrayList<aj<T>> fz = new ArrayList<>();

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bi;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bi;-><clinit>()V");
            safedk_bi_clinit_32b5b5f86fac1618367ffe0551e60bc1();
            startTimeStats.stopMeasure("Lcom/my/target/bi;-><clinit>()V");
        }
    }

    static void safedk_bi_clinit_32b5b5f86fac1618367ffe0551e60bc1() {
        fw = new String[]{"video/mp4", "application/vnd.apple.mpegurl", "application/x-mpegurl"};
        fx = new String[]{bj.fZ};
    }

    @NonNull
    public static <T extends ag> bi<T> a(@NonNull b bVar, @NonNull ae aeVar, @NonNull Context context) {
        return new bi<>(bVar, aeVar, context);
    }

    private static void a(@NonNull XmlPullParser xmlPullParser) {
        if (e(xmlPullParser) == 2) {
            int i = 1;
            while (i != 0) {
                switch (b(xmlPullParser)) {
                    case 2:
                        i++;
                        break;
                    case 3:
                        i--;
                        break;
                }
            }
        }
    }

    private static int b(@NonNull XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.next();
        } catch (IOException e) {
            g.a(e.getMessage());
            return Integer.MIN_VALUE;
        } catch (XmlPullParserException e2) {
            g.a(e2.getMessage());
            return Integer.MIN_VALUE;
        }
    }

    @NonNull
    private static String c(@NonNull XmlPullParser xmlPullParser) {
        String text = "";
        if (b(xmlPullParser) == 4) {
            text = xmlPullParser.getText();
            d(xmlPullParser);
        } else {
            g.a("No text: " + xmlPullParser.getName());
        }
        return text.trim();
    }

    @Nullable
    private static String a(@NonNull String str, @NonNull XmlPullParser xmlPullParser) {
        return xmlPullParser.getAttributeValue(null, str);
    }

    @NonNull
    private static String E(@NonNull String str) {
        return str.replaceAll("&amp;", Constants.RequestParameters.AMPERSAND).replaceAll("&lt;", "<").replaceAll("&gt;", ">").trim();
    }

    private static int d(@NonNull XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.nextTag();
        } catch (IOException e) {
            g.a(e.getMessage());
            return Integer.MIN_VALUE;
        } catch (XmlPullParserException e2) {
            g.a(e2.getMessage());
            return Integer.MIN_VALUE;
        }
    }

    private static int e(@NonNull XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.getEventType();
        } catch (XmlPullParserException e) {
            g.a(e.getMessage());
            return Integer.MIN_VALUE;
        }
    }

    private bi(@NonNull b bVar, @NonNull ae aeVar, @NonNull Context context) {
        this.adConfig = bVar;
        this.eo = aeVar;
        this.bJ = context;
    }

    @NonNull
    public ArrayList<aj<T>> as() {
        return this.fz;
    }

    @NonNull
    public ArrayList<aq> F() {
        return this.bP;
    }

    public void F(@NonNull String str) {
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        try {
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            au();
            for (int iE = e(xmlPullParserNewPullParser); iE != 1 && iE != Integer.MIN_VALUE; iE = b(xmlPullParserNewPullParser)) {
                if (iE == 2 && bj.fE.equalsIgnoreCase(xmlPullParserNewPullParser.getName())) {
                    f(xmlPullParserNewPullParser);
                }
            }
        } catch (XmlPullParserException e) {
            g.a("Unable to parse VAST: " + e.getMessage());
        }
    }

    @Nullable
    public ae at() {
        return this.fB;
    }

    private void G(@NonNull String str) {
        try {
            this.ctaText = URLDecoder.decode(str, AudienceNetworkActivity.WEBVIEW_ENCODING);
            g.a("VAST linkTxt decoded text = " + this.ctaText);
        } catch (UnsupportedEncodingException e) {
            g.a("Unable to decode linkTxt extension: '" + str + "'");
        }
    }

    private void a(@Nullable String str, @NonNull String str2, @Nullable String str3) {
        az.y(str2).z(str3).h(this.adConfig.getSlotId()).B(str).A(this.eo.getUrl()).e(this.bJ);
    }

    private void au() {
        ArrayList<ap> arrayListI = this.eo.I();
        if (arrayListI != null) {
            this.bS.addAll(arrayListI);
        }
        ArrayList<aq> arrayListF = this.eo.F();
        if (arrayListF != null) {
            this.bP.addAll(arrayListF);
        }
        ArrayList<aq> arrayListE = this.eo.E();
        if (arrayListE != null) {
            this.bO.addAll(arrayListE);
        }
        ArrayList<ai> companionBanners = this.eo.getCompanionBanners();
        if (companionBanners != null) {
            this.fy.addAll(companionBanners);
        }
    }

    private void av() {
        for (aj<T> ajVar : this.fz) {
            if (!TextUtils.isEmpty(this.ctaText)) {
                ajVar.setCtaText(this.ctaText);
            } else if (!TextUtils.isEmpty(this.eo.getCtaText())) {
                ajVar.setCtaText(this.eo.getCtaText());
            }
            for (ap apVar : this.bS) {
                a(apVar.aa() / 100.0f, apVar.getUrl(), ajVar);
            }
            Iterator<aq> it = this.bO.iterator();
            while (it.hasNext()) {
                ajVar.getStatHolder().b(it.next());
            }
            Iterator<ai> it2 = this.fy.iterator();
            while (it2.hasNext()) {
                ajVar.addCompanion(it2.next());
            }
        }
    }

    private void f(@NonNull XmlPullParser xmlPullParser) {
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2 && bj.fG.equals(xmlPullParser.getName())) {
                g(xmlPullParser);
            }
        }
    }

    private void g(@NonNull XmlPullParser xmlPullParser) {
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if (bj.fI.equals(name)) {
                    this.fA = true;
                    g.a("VAST file contains wrapped ad information.");
                    int iG = this.eo.G();
                    if (iG < 5) {
                        a(xmlPullParser, iG);
                    } else {
                        g.a("got VAST wrapper, but max redirects limit exceeded");
                        a(xmlPullParser);
                    }
                } else if (bj.fH.equals(name)) {
                    this.fA = false;
                    g.a("VAST file contains inline ad information.");
                    h(xmlPullParser);
                } else {
                    a(xmlPullParser);
                }
            }
        }
    }

    private void a(@NonNull XmlPullParser xmlPullParser, int i) {
        String strC = null;
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if (bj.fJ.equals(name)) {
                    j(xmlPullParser);
                } else if (bj.fK.equals(name)) {
                    k(xmlPullParser);
                } else if (bj.fX.equals(name)) {
                    i(xmlPullParser);
                } else if (bj.fF.equals(name)) {
                    strC = c(xmlPullParser);
                } else {
                    a(xmlPullParser);
                }
            }
        }
        if (strC != null) {
            this.fB = ae.m(strC);
            this.fB.a(i + 1);
            this.fB.c(this.bO);
            this.fB.g(this.bS);
            this.fB.d(this.bP);
            this.fB.setCtaText(this.ctaText != null ? this.ctaText : this.eo.getCtaText());
            this.fB.b(this.fy);
            this.eo.b(this.fB);
            return;
        }
        g.a("got VAST wrapper, but no vastAdTagUri");
    }

    private void h(@NonNull XmlPullParser xmlPullParser) {
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if (bj.fJ.equals(name)) {
                    j(xmlPullParser);
                } else if (name != null && name.equals(bj.fK)) {
                    k(xmlPullParser);
                } else if (name != null && name.equals(bj.fX)) {
                    i(xmlPullParser);
                } else {
                    a(xmlPullParser);
                }
            }
        }
        av();
    }

    private void i(@NonNull XmlPullParser xmlPullParser) {
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                if (bj.fY.equals(xmlPullParser.getName())) {
                    String strA = a("type", xmlPullParser);
                    for (String str : fx) {
                        if (str.equals(strA)) {
                            a(xmlPullParser, strA);
                        } else {
                            a(xmlPullParser);
                        }
                    }
                } else {
                    a(xmlPullParser);
                }
            }
        }
    }

    private void a(@NonNull XmlPullParser xmlPullParser, String str) {
        if (bj.fZ.equals(str)) {
            String strC = c(xmlPullParser);
            G(strC);
            g.a("VAST linkTxt raw text: " + strC);
        }
    }

    private void j(@NonNull XmlPullParser xmlPullParser) {
        String strC = c(xmlPullParser);
        if (!TextUtils.isEmpty(strC)) {
            this.bP.add(aq.b("impression", strC));
            g.a("Impression tracker url for wrapper: " + strC);
        }
    }

    private void k(@NonNull XmlPullParser xmlPullParser) {
        aj<T> ajVar;
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                if (bj.fL.equals(xmlPullParser.getName())) {
                    String strA = a("id", xmlPullParser);
                    if (this.fA) {
                        ajVar = null;
                    } else {
                        aj<T> ajVarNewBanner = aj.newBanner();
                        if (strA == null) {
                            strA = "";
                        }
                        ajVarNewBanner.setId(strA);
                        ajVar = ajVarNewBanner;
                    }
                    a(xmlPullParser, (aj) ajVar);
                    if (ajVar != null) {
                        if (ajVar.getDuration() > 0.0f) {
                            if (ajVar.getMediaData() != null) {
                                this.fz.add(ajVar);
                            } else {
                                a(ajVar.getId(), az.a.dZ, "VAST has no valid mediaData");
                            }
                        } else {
                            a(ajVar.getId(), az.a.dZ, "VAST has no valid Duration");
                        }
                    }
                } else {
                    a(xmlPullParser);
                }
            }
        }
    }

    private void a(@NonNull XmlPullParser xmlPullParser, @Nullable aj ajVar) {
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if (bj.fM.equals(name)) {
                    a(xmlPullParser, ajVar, a(bj.ga, xmlPullParser));
                } else if (name != null && name.equals(bj.gx)) {
                    String strA = a("required", xmlPullParser);
                    if (strA != null && !bj.gw.equals(strA) && !bj.gv.equals(strA) && !"none".equals(strA)) {
                        a(ajVar != null ? ajVar.getId() : null, az.a.dY, "Wrong companion required attribute:" + strA);
                        strA = null;
                    }
                    a(xmlPullParser, ajVar != null ? ajVar.getId() : null, strA);
                } else {
                    a(xmlPullParser);
                }
            }
        }
    }

    private void a(@NonNull XmlPullParser xmlPullParser, @Nullable String str, @Nullable String str2) {
        while (d(xmlPullParser) == 2) {
            b(xmlPullParser, str, str2);
        }
    }

    private void b(@NonNull XmlPullParser xmlPullParser, @Nullable String str, @Nullable String str2) {
        if (e(xmlPullParser) == 2) {
            String name = xmlPullParser.getName();
            if (name != null && name.equals(bj.gy)) {
                String strA = a("width", xmlPullParser);
                String strA2 = a("height", xmlPullParser);
                String strA3 = a("id", xmlPullParser);
                ai aiVarNewBanner = ai.newBanner();
                if (strA3 == null) {
                    strA3 = "";
                }
                aiVarNewBanner.setId(strA3);
                try {
                    aiVarNewBanner.setWidth(Integer.parseInt(strA));
                    aiVarNewBanner.setHeight(Integer.parseInt(strA2));
                } catch (NumberFormatException e) {
                    a(str, az.a.dY, "Unable  to convert required companion attributes, width = " + strA + " height = " + strA2);
                }
                aiVarNewBanner.setRequired(str2);
                String strA4 = a(bj.gz, xmlPullParser);
                String strA5 = a(bj.gA, xmlPullParser);
                try {
                    if (!TextUtils.isEmpty(strA4)) {
                        aiVarNewBanner.setAssetWidth(Integer.parseInt(strA4));
                    }
                    if (!TextUtils.isEmpty(strA5)) {
                        aiVarNewBanner.setAssetHeight(Integer.parseInt(strA5));
                    }
                } catch (NumberFormatException e2) {
                    g.a("wrong VAST asset dimensions: " + e2.getMessage());
                }
                String strA6 = a(bj.gB, xmlPullParser);
                String strA7 = a(bj.gC, xmlPullParser);
                try {
                    if (!TextUtils.isEmpty(strA6)) {
                        aiVarNewBanner.setExpandedWidth(Integer.parseInt(strA6));
                    }
                    if (!TextUtils.isEmpty(strA7)) {
                        aiVarNewBanner.setExpandedHeight(Integer.parseInt(strA7));
                    }
                } catch (NumberFormatException e3) {
                    g.a("wrong VAST expanded dimensions " + e3.getMessage());
                }
                aiVarNewBanner.setAdSlotID(a(bj.adSlotID, xmlPullParser));
                aiVarNewBanner.setApiFramework(a(bj.apiFramework, xmlPullParser));
                this.fy.add(aiVarNewBanner);
                while (d(xmlPullParser) == 2) {
                    String name2 = xmlPullParser.getName();
                    if ("StaticResource".equals(name2)) {
                        aiVarNewBanner.setStaticResource(c(xmlPullParser));
                    } else if ("HTMLResource".equals(name2)) {
                        aiVarNewBanner.setHtmlResource(c(xmlPullParser));
                    } else if ("IFrameResource".equals(name2)) {
                        aiVarNewBanner.setIframeResource(c(xmlPullParser));
                    } else if (bj.fV.equals(name2)) {
                        String strC = c(xmlPullParser);
                        if (!TextUtils.isEmpty(strC)) {
                            aiVarNewBanner.setTrackingLink(E(strC));
                        }
                    } else if (bj.fW.equals(name2)) {
                        String strC2 = c(xmlPullParser);
                        if (!TextUtils.isEmpty(strC2)) {
                            aiVarNewBanner.getStatHolder().c("click", strC2);
                        }
                    } else if (bj.fO.equals(name2)) {
                        a(xmlPullParser, aiVarNewBanner);
                    } else {
                        a(xmlPullParser);
                    }
                }
                return;
            }
            a(xmlPullParser);
        }
    }

    @VisibleForTesting
    float H(@NonNull String str) {
        long j = 0;
        int length = str.length();
        if (str.contains(".")) {
            length = str.indexOf(".");
            j = Long.parseLong(str.substring(str.indexOf(".") + 1));
        }
        return Long.valueOf((((Long.parseLong(str.substring(str.lastIndexOf(":") + 1, length)) * 1000) + j) + ((Long.parseLong(str.substring(str.indexOf(":") + 1, str.lastIndexOf(":"))) * 60) * 1000)) + (((Long.parseLong(str.substring(0, str.indexOf(":"))) * 60) * 60) * 1000)).longValue() / 1000.0f;
    }

    private boolean b(@NonNull XmlPullParser xmlPullParser, @NonNull aj ajVar) {
        float fH;
        try {
            fH = H(c(xmlPullParser));
        } catch (Exception e) {
            fH = 0.0f;
        }
        if (fH <= 0.0f) {
            return false;
        }
        ajVar.setDuration(fH);
        return true;
    }

    private void c(@NonNull XmlPullParser xmlPullParser, @Nullable aj ajVar) {
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if (bj.fT.equals(name)) {
                    if (ajVar != null) {
                        String strC = c(xmlPullParser);
                        if (!TextUtils.isEmpty(strC)) {
                            ajVar.setTrackingLink(E(strC));
                        }
                    }
                } else if (bj.fU.equals(name)) {
                    String strC2 = c(xmlPullParser);
                    if (!TextUtils.isEmpty(strC2)) {
                        this.bO.add(aq.b("click", strC2));
                    }
                } else {
                    a(xmlPullParser);
                }
            }
        }
    }

    private void d(@NonNull XmlPullParser xmlPullParser, @NonNull aj ajVar) {
        if (b.a.m.equals(this.adConfig.getFormat()) || "fullscreen".equals(this.adConfig.getFormat())) {
            f(xmlPullParser, ajVar);
        } else if (b.a.n.equals(this.adConfig.getFormat())) {
            e(xmlPullParser, ajVar);
        }
    }

    private void e(@NonNull XmlPullParser xmlPullParser, @NonNull aj<AudioData> ajVar) {
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                if (bj.fR.equals(xmlPullParser.getName())) {
                    String strA = a("type", xmlPullParser);
                    String strA2 = a("bitrate", xmlPullParser);
                    String strE = E(c(xmlPullParser));
                    AudioData audioData = null;
                    if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strE) && strA.toLowerCase(Locale.ROOT).trim().startsWith("audio")) {
                        int i = 0;
                        if (strA2 != null) {
                            try {
                                i = Integer.parseInt(strA2);
                            } catch (NumberFormatException e) {
                            }
                        }
                        AudioData audioDataNewAudioData = AudioData.newAudioData(strE);
                        audioDataNewAudioData.setBitrate(i);
                        audioData = audioDataNewAudioData;
                    }
                    if (audioData == null) {
                        g.a("Skipping unsupported VAST file (mimetype=" + strA + ",url=" + strE);
                    } else {
                        ajVar.setMediaData(audioData);
                    }
                } else {
                    a(xmlPullParser);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x00df A[EDGE_INSN: B:44:0x00df->B:27:0x007a BREAK  A[LOOP:1: B:14:0x0052->B:35:0x00be]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x007c A[SYNTHETIC] */
    private void f(@NonNull XmlPullParser xmlPullParser, @NonNull aj<VideoData> ajVar) {
        VideoData videoDataNewVideoData;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList = new ArrayList();
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                if (bj.fR.equals(xmlPullParser.getName())) {
                    String strA = a("type", xmlPullParser);
                    String strA2 = a("bitrate", xmlPullParser);
                    String strA3 = a("width", xmlPullParser);
                    String strA4 = a("height", xmlPullParser);
                    String strE = E(c(xmlPullParser));
                    if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strE)) {
                        videoDataNewVideoData = null;
                        break;
                    }
                    String[] strArr = fw;
                    int length = strArr.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 < length) {
                            if (!strArr[i6].equals(strA)) {
                                i6++;
                            } else {
                                if (strA3 != null) {
                                    try {
                                        i2 = Integer.parseInt(strA3);
                                    } catch (NumberFormatException e) {
                                        i = 0;
                                        i2 = 0;
                                        i3 = 0;
                                        i4 = i;
                                        if (i2 <= 0) {
                                            videoDataNewVideoData = null;
                                            break;
                                        } else {
                                            videoDataNewVideoData = null;
                                            break;
                                        }
                                        if (videoDataNewVideoData == null) {
                                            g.a("Skipping unsupported VAST file (mimeType=" + strA + ",width=" + strA3 + ",height=" + strA4 + ",url=" + strE);
                                        } else {
                                            arrayList.add(videoDataNewVideoData);
                                        }
                                    }
                                } else {
                                    i2 = 0;
                                }
                                if (strA4 != null) {
                                    try {
                                        i4 = Integer.parseInt(strA4);
                                    } catch (NumberFormatException e2) {
                                        i = 0;
                                        i3 = 0;
                                        i4 = i;
                                        if (i2 <= 0) {
                                            videoDataNewVideoData = null;
                                            break;
                                        } else {
                                            videoDataNewVideoData = null;
                                            break;
                                        }
                                        if (videoDataNewVideoData == null) {
                                            g.a("Skipping unsupported VAST file (mimeType=" + strA + ",width=" + strA3 + ",height=" + strA4 + ",url=" + strE);
                                        } else {
                                            arrayList.add(videoDataNewVideoData);
                                        }
                                    }
                                } else {
                                    i4 = 0;
                                }
                                if (strA2 != null) {
                                    try {
                                        i5 = Integer.parseInt(strA2);
                                    } catch (NumberFormatException e3) {
                                        i = i4;
                                        i3 = 0;
                                        i4 = i;
                                    }
                                } else {
                                    i5 = 0;
                                }
                                i3 = i5;
                                if (i2 <= 0 && i4 > 0) {
                                    videoDataNewVideoData = VideoData.newVideoData(strE, i2, i4);
                                    videoDataNewVideoData.setBitrate(i3);
                                    break;
                                }
                                break;
                            }
                        }
                        videoDataNewVideoData = null;
                        break;
                    }
                    if (videoDataNewVideoData == null) {
                        g.a("Skipping unsupported VAST file (mimeType=" + strA + ",width=" + strA3 + ",height=" + strA4 + ",url=" + strE);
                    } else {
                        arrayList.add(videoDataNewVideoData);
                    }
                } else {
                    a(xmlPullParser);
                }
            }
        }
        ajVar.setMediaData(VideoData.chooseBest(arrayList, this.adConfig.getVideoQuality()));
    }

    private void a(@NonNull XmlPullParser xmlPullParser, @Nullable ah ahVar) {
        while (d(xmlPullParser) == 2) {
            if (e(xmlPullParser) == 2) {
                if (bj.fP.equals(xmlPullParser.getName())) {
                    String strA = a("event", xmlPullParser);
                    String strA2 = a("offset", xmlPullParser);
                    if (strA != null) {
                        if ("progress".equals(strA) && !TextUtils.isEmpty(strA2)) {
                            b(strA2, c(xmlPullParser), ahVar);
                        } else {
                            c(strA, c(xmlPullParser), ahVar);
                        }
                    }
                    g.a("Added VAST tracking \"" + strA + "\"");
                } else {
                    a(xmlPullParser);
                }
            }
        }
    }

    private void a(@NonNull String str, @NonNull String str2, @Nullable ah ahVar) {
        if (ahVar != null) {
            ahVar.getStatHolder().c(str, str2);
        } else {
            this.bO.add(aq.b(str, str2));
        }
    }

    private void b(@NonNull String str, @NonNull String str2, @Nullable ah ahVar) {
        float fH;
        try {
            fH = H(str);
        } catch (Exception e) {
            fH = 0.0f;
        }
        if (fH >= 0.0f) {
            ap apVarV = ap.v(str2);
            apVarV.c(fH);
            if (ahVar != null) {
                ahVar.getStatHolder().a(apVarV);
                return;
            } else {
                this.bO.add(apVarV);
                return;
            }
        }
        g.a("Unable to parse progress stat with value " + str);
    }

    private void a(float f, @NonNull String str, @Nullable ah ahVar) {
        ap apVarV = ap.v(str);
        if (ahVar != null) {
            apVarV.c(ahVar.getDuration() * f);
            ahVar.getStatHolder().a(apVarV);
        } else {
            apVarV.d(100.0f * f);
            this.bS.add(apVarV);
        }
    }

    private void c(@NonNull String str, @NonNull String str2, @Nullable ah ahVar) {
        if ("start".equalsIgnoreCase(str)) {
            a(aq.a.dn, str2, ahVar);
            return;
        }
        if ("firstQuartile".equalsIgnoreCase(str)) {
            a(0.25f, str2, ahVar);
            return;
        }
        if ("midpoint".equalsIgnoreCase(str)) {
            a(0.5f, str2, ahVar);
            return;
        }
        if ("thirdQuartile".equalsIgnoreCase(str)) {
            a(0.75f, str2, ahVar);
            return;
        }
        if ("complete".equalsIgnoreCase(str)) {
            a(1.0f, str2, ahVar);
            return;
        }
        if ("creativeView".equalsIgnoreCase(str)) {
            a(aq.a.dn, str2, ahVar);
            return;
        }
        if ("mute".equalsIgnoreCase(str)) {
            a(aq.a.dw, str2, ahVar);
            return;
        }
        if ("unmute".equalsIgnoreCase(str)) {
            a(aq.a.dv, str2, ahVar);
            return;
        }
        if ("pause".equalsIgnoreCase(str)) {
            a(aq.a.f674do, str2, ahVar);
            return;
        }
        if ("resume".equalsIgnoreCase(str)) {
            a(aq.a.dp, str2, ahVar);
            return;
        }
        if ("fullscreen".equalsIgnoreCase(str)) {
            a(aq.a.ds, str2, ahVar);
            return;
        }
        if (bj.gm.equalsIgnoreCase(str)) {
            a(aq.a.dt, str2, ahVar);
            return;
        }
        if ("skip".equalsIgnoreCase(str)) {
            a(aq.a.dr, str2, ahVar);
            return;
        }
        if ("error".equalsIgnoreCase(str)) {
            a("error", str2, ahVar);
        } else if (bj.fU.equalsIgnoreCase(str)) {
            a("click", str2, ahVar);
        } else if ("close".equalsIgnoreCase(str)) {
            a(aq.a.dr, str2, ahVar);
        }
    }

    @VisibleForTesting
    void a(@NonNull aj ajVar, @Nullable String str) {
        float fH = -1.0f;
        if (str != null) {
            if (str.contains("%")) {
                int i = Integer.parseInt(str.substring(0, str.length() - 1));
                g.a("Linear skipoffset is " + str + " [%]");
                fH = i * (ajVar.getDuration() / 100.0f);
            } else if (str.contains(":")) {
                try {
                    fH = H(str);
                } catch (Exception e) {
                    a(ajVar.getId(), az.a.dY, "Failed to convert ISO time skipoffset string " + str);
                }
            }
        }
        if (fH > 0.0f) {
            ajVar.setAllowCloseDelay(fH);
        }
    }

    private void a(@NonNull XmlPullParser xmlPullParser, @Nullable aj ajVar, @Nullable String str) {
        while (d(xmlPullParser) == 2) {
            String name = xmlPullParser.getName();
            if (e(xmlPullParser) == 2) {
                if (bj.fN.equals(name)) {
                    if (ajVar == null) {
                        continue;
                    } else if (b(xmlPullParser, ajVar)) {
                        a(ajVar, str);
                    } else {
                        return;
                    }
                } else if (bj.fO.equals(name)) {
                    a(xmlPullParser, (ah) ajVar);
                } else if (bj.fQ.equals(name)) {
                    if (ajVar != null) {
                        d(xmlPullParser, ajVar);
                        if (ajVar.getMediaData() == null) {
                            g.a("Unable to find valid mediafile!");
                            return;
                        }
                    } else {
                        continue;
                    }
                } else if (bj.fS.equals(name)) {
                    c(xmlPullParser, ajVar);
                } else {
                    a(xmlPullParser);
                }
            }
        }
    }
}
