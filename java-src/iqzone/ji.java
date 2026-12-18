package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.cert.CertPathValidatorException;
import java.util.HashMap;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xml.sax.SAXException;

/* JADX INFO: compiled from: SecureIQZoneServiceDAOImpl.java */
/* JADX INFO: loaded from: classes4.dex */
public class ji implements jg {
    private static final Logger a = null;
    private final mt<jg.a, HttpURLConnection> b;
    private final SAXParserFactory c = SAXParserFactory.newInstance();
    private final kw<Void, j> d;
    private mt<jg.a, HttpURLConnection> e;
    private mw<String> f;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ji;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ji;-><clinit>()V");
            safedk_ji_clinit_f85c3ab23cb4dcb127f91ac617ca2afb();
            startTimeStats.stopMeasure("Liqzone/ji;-><clinit>()V");
        }
    }

    static void safedk_ji_clinit_f85c3ab23cb4dcb127f91ac617ca2afb() {
        a = LoggerFactory.getLogger(ji.class);
    }

    public ji(mt<jg.a, HttpURLConnection> connectionProviderSecure, mt<jg.a, HttpURLConnection> connectionProvider, kw<Void, j> updateCallback, mw<String> adID) {
        this.f = adID;
        this.d = updateCallback;
        this.b = connectionProvider;
        this.e = connectionProviderSecure;
    }

    private InputStream a(f soap, jg.a methodName) throws jl, lp {
        HttpURLConnection connection = this.e.a(methodName);
        try {
            return a(soap, methodName, connection);
        } catch (jj e) {
            if (this.e != this.b) {
                this.e = this.b;
                HttpURLConnection notSecureConnection = this.e.a(methodName);
                return a(soap, methodName, notSecureConnection);
            }
            a.debug("this should never happen because we shouldn't be using a secure connection after one failrue");
            throw new jl("can't do requests, fatal");
        }
    }

    private InputStream a(f soap, jg.a methodName, final HttpURLConnection connection) throws jl {
        try {
            String body = soap.a();
            a.debug("request body22: " + body);
            connection.setRequestProperty("Content-Length", String.valueOf(body.length()));
            InputStream requestIn = new BufferedInputStream(new ByteArrayInputStream(body.getBytes("UTF-8")));
            OutputStream postOut = IQzoneNetworkBridge.urlConnectionGetOutputStream(connection);
            try {
                ng.a(requestIn, postOut);
                postOut.flush();
                postOut.close();
                requestIn.close();
                if (200 != IQzoneNetworkBridge.httpUrlConnectionGetResponseCode(connection)) {
                    a.error("connection response code = " + IQzoneNetworkBridge.httpUrlConnectionGetResponseCode(connection));
                    throw new jl("<SecureIQZoneServiceDAOImpl><1>, connection not OK");
                }
                InputStream toWrap = IQzoneNetworkBridge.urlConnectionGetInputStream(connection);
                return new lh(toWrap) { // from class: iqzone.ji.1
                    @Override // iqzone.lh, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                    public void close() throws IOException {
                        super.close();
                        IQzoneNetworkBridge.httpUrlConnectionDisconnect(connection);
                    }
                };
            } catch (Throwable th) {
                postOut.close();
                requestIn.close();
                throw th;
            }
        } catch (IOException e) {
            if (e.getMessage().contains("java.security.cert.CertPathValidatorException") || (e.getCause() instanceof CertPathValidatorException)) {
                throw new jj("invalid cert");
            }
            a.error("<SecureIQZoneServiceDAOImpl><2>, IOException in getResponse " + e.getMessage(), (Throwable) e);
            throw new jl("<SecureIQZoneServiceDAOImpl><3>, IOException");
        }
    }

    public static j a(String cf) throws ParserConfigurationException, SAXException, jl, IOException {
        a.debug("INGESTING CF " + cf);
        try {
            ni.b streamResponse = ni.d(new URL(cf), new HashMap());
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser saxParser = factory.newSAXParser();
            hh parser = new hh();
            try {
                saxParser.parse(streamResponse.a(), parser);
                return parser.a();
            } finally {
                streamResponse.a().close();
            }
        } catch (nc e) {
            a.error("<SecureIQZoneServiceDAOImpl><54>, ParserConfigurationException " + e.getMessage(), (Throwable) e);
            throw new jl("<SecureIQZoneServiceDAOImpl><55>, ParserConfigException");
        }
    }

    @Override // iqzone.jg
    public j a(e request) throws jl {
        f soap = new f("GetPostitialConfiguration", request.a(), request.b(), request.c(), request.d(), this.f.b(), request.e());
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser saxParser = factory.newSAXParser();
            hh parser = new hh();
            InputStream responseIn = a(soap, jg.a.b);
            if (responseIn == null) {
                throw new jl("<SecureIQZoneServiceDAOImpl><53>, responseIn was null");
            }
            try {
                saxParser.parse(responseIn, parser);
                responseIn.close();
                j config = parser.a();
                return config.b() == null ? config : a(config.b());
            } catch (Throwable th) {
                responseIn.close();
                throw th;
            }
        } catch (lp e) {
            a.error("<SecureIQZoneServiceDAOImpl><60>, ResourceException" + e.getMessage(), (Throwable) e);
            throw new jl("<SecureIQZoneServiceDAOImpl><61>, ResourceException");
        } catch (IOException e2) {
            a.error("<SecureIQZoneServiceDAOImpl><56>, IOException " + e2.getMessage(), (Throwable) e2);
            throw new jl("<SecureIQZoneServiceDAOImpl><57>, IOException");
        } catch (ParserConfigurationException e3) {
            a.error("<SecureIQZoneServiceDAOImpl><54>, ParserConfigurationException " + e3.getMessage(), (Throwable) e3);
            throw new jl("<SecureIQZoneServiceDAOImpl><55>, ParserConfigException");
        } catch (SAXException sax) {
            a.error("<SecureIQZoneServiceDAOImpl><58>, SAXException " + sax.getMessage(), (Throwable) sax);
            throw new jk("<SecureIQZoneServiceDAOImpl><59>, SAXException");
        }
    }

    @Override // iqzone.jg
    public i a(d request) throws jl {
        f soap = new f("LogEvent", request.a(), request.b(), request.c(), request.d(), request.g(), this.f.b(), request.e());
        soap.a(request);
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser saxParser = factory.newSAXParser();
            hg parser = new hg();
            InputStream responseIn = a(soap, jg.a.e);
            if (responseIn == null) {
                throw new jl("<SecureIQZoneServiceDAOImpl><89>, responseIn was null");
            }
            try {
                saxParser.parse(responseIn, parser);
                responseIn.close();
                if (parser.c()) {
                    if (parser.b() == null) {
                        this.d.a(null);
                    } else {
                        j ingested = a(parser.b());
                        this.d.a(ingested);
                    }
                    a.debug("has update");
                }
                return parser.a();
            } catch (Throwable th) {
                responseIn.close();
                throw th;
            }
        } catch (lp e) {
            a.error("<SecureIQZoneServiceDAOImpl><96>, ResourceException" + e.getMessage(), (Throwable) e);
            throw new jl("<SecureIQZoneServiceDAOImpl><97>, ResourceException");
        } catch (IOException e2) {
            a.error("<SecureIQZoneServiceDAOImpl><92>, IOException " + e2.getMessage(), (Throwable) e2);
            throw new jl("<SecureIQZoneServiceDAOImpl><93>, IOException");
        } catch (ParserConfigurationException e3) {
            a.error("<SecureIQZoneServiceDAOImpl><90>, ParserConfigurationException " + e3.getMessage(), (Throwable) e3);
            throw new jl("<SecureIQZoneServiceDAOImpl><91>, ParserConfigException");
        } catch (SAXException sax) {
            a.error("<SecureIQZoneServiceDAOImpl><94>, SAXException " + sax.getMessage(), (Throwable) sax);
            throw new jk("<SecureIQZoneServiceDAOImpl><95>, SAXException");
        }
    }

    public h a(c request) throws jl {
        f soap = new f("LogError", request.a(), request.b(), request.c(), request.d(), request.f(), this.f.b(), request.e());
        soap.a(request);
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser saxParser = factory.newSAXParser();
            hf parser = new hf();
            InputStream responseIn = a(soap, jg.a.f);
            if (responseIn == null) {
                throw new jl("<SecureIQZoneServiceDAOImpl><98>, responseIn was null");
            }
            try {
                saxParser.parse(responseIn, parser);
                responseIn.close();
                if (parser.c()) {
                    if (parser.b() == null) {
                        this.d.a(null);
                    } else {
                        j ingested = a(parser.b());
                        this.d.a(ingested);
                    }
                    a.debug("has update");
                }
                return parser.a();
            } catch (Throwable th) {
                responseIn.close();
                throw th;
            }
        } catch (lp e) {
            a.error("<SecureIQZoneServiceDAOImpl><105>, ResourceException" + e.getMessage(), (Throwable) e);
            throw new jl("<SecureIQZoneServiceDAOImpl><106>, ResourceException");
        } catch (IOException e2) {
            a.error("<SecureIQZoneServiceDAOImpl><101>, IOException " + e2.getMessage(), (Throwable) e2);
            throw new jl("<SecureIQZoneServiceDAOImpl><102>, IOException");
        } catch (ParserConfigurationException e3) {
            a.error("<SecureIQZoneServiceDAOImpl><99>, ParserConfigurationException " + e3.getMessage(), (Throwable) e3);
            throw new jl("<SecureIQZoneServiceDAOImpl><100>, ParserConfigException");
        } catch (SAXException sax) {
            a.error("<SecureIQZoneServiceDAOImpl><103>, SAXException " + sax.getMessage(), (Throwable) sax);
            throw new jk("<SecureIQZoneServiceDAOImpl><104>, SAXException");
        }
    }
}
