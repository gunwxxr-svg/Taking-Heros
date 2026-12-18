package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Iterator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: CreateSOAPRequestBody.java */
/* JADX INFO: loaded from: classes5.dex */
public class f {
    private static final Logger a = null;
    private final String b;
    private String c;
    private String d = "";

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/f;-><clinit>()V");
            safedk_f_clinit_510483d9307211a94a6c87259dd9fabe();
            startTimeStats.stopMeasure("Liqzone/f;-><clinit>()V");
        }
    }

    static void safedk_f_clinit_510483d9307211a94a6c87259dd9fabe() {
        a = LoggerFactory.getLogger(f.class);
    }

    public f(String methodName, String applicationID, int devicePlatformID, String clientVersion, String deviceID, String pcfv, String adID, String requestVersion) {
        this.b = methodName;
        this.c = String.format("<r xmlns=\"http://svc.picdial.com/WebServices/%sInput\" k=\"%s\" pcfv=\"%s\" pi=\"%d\" cv=\"%s\" i=\"%s\" cp=\"Android\" aid=\"%s\" ver=\"%s\"", methodName, applicationID, pcfv, Integer.valueOf(devicePlatformID), clientVersion, deviceID, adID, requestVersion);
    }

    public f(String methodName, String applicationID, int devicePlatformID, String clientVersion, String deviceID, String adID, String requestVersion) {
        this.b = methodName;
        this.c = String.format("<r xmlns=\"http://svc.picdial.com/WebServices/%sInput\" k=\"%s\" pi=\"%d\" cv=\"%s\" i=\"%s\" cp=\"Android\" aid=\"%s\" ver=\"%s\"", methodName, applicationID, Integer.valueOf(devicePlatformID), clientVersion, deviceID, adID, requestVersion);
    }

    public void a(d request) {
        a.info("log event setElement " + request.f().size());
        Iterator<d.b> itr = request.f().listIterator();
        int x = 0;
        this.d += ">";
        while (itr.hasNext()) {
            a.info("itr next");
            this.d += "<e ";
            Iterator<d.a> emItr = request.f().get(x).d().listIterator();
            d.b nextEvent = itr.next();
            this.d += String.format("s=\"%d\" d=\"%s\" t=\"%d\" mcv=\"%s\" mpi=\"%d\" >", Integer.valueOf(nextEvent.a()), nextEvent.b(), Integer.valueOf(nextEvent.c()), nextEvent.e(), Integer.valueOf(nextEvent.f()));
            while (emItr.hasNext()) {
                a.info("emItr next");
                d.a nextEventEm = emItr.next();
                this.d += String.format("<em n=\"%s\" v=\"%s\" />", nextEventEm.a(), nextEventEm.b());
            }
            x++;
            this.d += " </e>";
        }
        a.info("extraElement " + this.d);
    }

    public void a(c request) {
        this.d += String.format(" m=\"%s\" l=\"%d\" st=\"%s\" >", request.g(), Integer.valueOf(request.h()), request.i());
    }

    public String a() {
        try {
            if (this.d != "") {
                String xmlString = "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\">" + String.format("<soap:Body><%s xmlns=\"http://svc.picdial.com/WebServices/\">", this.b) + this.c + this.d + "</r>" + String.format("</%s></soap:Body></soap:Envelope>", this.b);
                return xmlString;
            }
            String xmlString2 = "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\">" + String.format("<soap:Body><%s xmlns=\"http://svc.picdial.com/WebServices/\">", this.b) + this.c + "/>" + String.format("</%s></soap:Body></soap:Envelope>", this.b);
            return xmlString2;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException();
        }
    }
}
