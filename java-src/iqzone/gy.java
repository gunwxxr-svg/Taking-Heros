package iqzone;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.mediationsdk.utils.ServerResponseWrapper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.tonyodev.fetch.FetchConst;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: SchemaParser.java */
/* JADX INFO: loaded from: classes4.dex */
public class gy {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/gy;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/gy;-><clinit>()V");
            safedk_gy_clinit_0efc00267e9bdf9fab3146f0176fa5ee();
            startTimeStats.stopMeasure("Liqzone/gy;-><clinit>()V");
        }
    }

    static void safedk_gy_clinit_0efc00267e9bdf9fab3146f0176fa5ee() {
        a = LoggerFactory.getLogger(gy.class);
    }

    public Map<v, fy> a(InputStream schemaIn) {
        nm adTypeObject;
        fy parsed;
        nf stopWatch = new nf();
        stopWatch.a();
        Set<Map.Entry<v, fy>> entries = new HashSet<>();
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        a.debug("SchemaParser.parse 1: " + stopWatch.c());
        try {
            try {
                ng.a(schemaIn, out);
                a.debug("SchemaParser.parse 2: " + stopWatch.c());
                schemaIn.close();
                String fullSchemaString = new String(out.toByteArray(), "UTF-8");
                a.debug("SchemaParser.parse 3: " + stopWatch.c());
                a.debug("SchemaParser.parse 4: " + stopWatch.c());
                a.info("Full schema " + fullSchemaString);
                Map<String, String> stripped = new HashMap<>();
                for (int stripID = 0; stripID < 50; stripID++) {
                    a.debug("SchemaParser.parse 5: " + stopWatch.c());
                    String regex = "<stripped" + stripID + ">[\\s\\S]*?<\\/stripped" + stripID + ">";
                    Pattern pattern = Pattern.compile(regex);
                    Matcher matcher = pattern.matcher(fullSchemaString);
                    a.debug("SchemaParser.parse 6: " + stopWatch.c());
                    if (matcher.find()) {
                        a.debug("SchemaParser.parse 7: " + stopWatch.c());
                        int start = matcher.start();
                        int end = matcher.end();
                        String extracted = fullSchemaString.substring(start, end);
                        fullSchemaString = fullSchemaString.replace(extracted, "");
                        String extracted2 = extracted.replace("<stripped" + stripID + ">", "").replace("</stripped" + stripID + ">", "");
                        a.info("stripped" + stripID + ":" + extracted2);
                        stripped.put("strip" + stripID, extracted2);
                        a.debug("SchemaParser.parse 8: " + stopWatch.c());
                    }
                }
                a.debug("SchemaParser.parse 9: " + stopWatch.c());
                nm topObject = new nm(new no(fullSchemaString));
                List<v> allSpecs = new ArrayList<>();
                allSpecs.add(v.a);
                allSpecs.add(v.b);
                allSpecs.add(v.c);
                allSpecs.add(v.d);
                allSpecs.add(v.e);
                allSpecs.add(v.f);
                allSpecs.add(v.g);
                allSpecs.add(v.h);
                allSpecs.add(v.i);
                allSpecs.add(v.j);
                allSpecs.add(v.k);
                allSpecs.add(v.l);
                allSpecs.add(v.m);
                allSpecs.add(v.n);
                allSpecs.add(v.o);
                allSpecs.add(v.p);
                allSpecs.add(v.q);
                allSpecs.add(v.r);
                allSpecs.add(v.s);
                allSpecs.add(v.t);
                a.debug("SchemaParser.parse 10: " + stopWatch.c());
                for (String key : topObject.b()) {
                    try {
                        int keyInt = Integer.parseInt(key);
                        v spec = a(keyInt);
                        if (spec != null) {
                            a.debug("SchemaParser.parse 11: " + stopWatch.c());
                            a.debug("SchemaParser.parse 12: " + stopWatch.c());
                            a.debug("SchemaParser.parse 13: " + stopWatch.c());
                            a.debug("SchemaParser.parse 14: " + stopWatch.c());
                            a.debug("SchemaParser.parse 15: " + stopWatch.c());
                            nm tempAdTypeObject = topObject.e(key);
                            a.debug("SchemaParser.parse 16: " + stopWatch.c());
                            if (tempAdTypeObject.h("redirect")) {
                                String redirect = tempAdTypeObject.g("redirect");
                                adTypeObject = topObject.e(redirect);
                                a.debug("SchemaParser.parse 17: " + stopWatch.c());
                            } else {
                                adTypeObject = tempAdTypeObject;
                            }
                            a.debug("SchemaParser.parse 18: " + stopWatch.c());
                            a.debug("AdTypeObject " + adTypeObject);
                            int engine = adTypeObject.c("request-engine");
                            a.debug("SchemaParser.parse 19: " + stopWatch.c());
                            switch (engine) {
                                case 1:
                                    a.debug("derpderp SOLICIT_REQUEST_ENGINE ");
                                    parsed = b(adTypeObject, stripped);
                                    break;
                                case 2:
                                    a.debug("derpderp OAUTH_SOLICIT_REQUEST_ENGINE ");
                                    parsed = c(adTypeObject, stripped);
                                    break;
                                case 3:
                                    a.debug("derpderp JS_SOLICIT_REQUEST_ENGINE ");
                                    parsed = a(adTypeObject, stripped);
                                    break;
                                case 4:
                                    a.debug("derpderp REDIRECT_SOLICIT_REQUEST_ENGINE ");
                                    parsed = b(adTypeObject, stripped);
                                    break;
                                default:
                                    parsed = null;
                                    break;
                            }
                            a.debug("SchemaParser.parse 20: " + stopWatch.c());
                            if (parsed != null) {
                                entries.add(new AbstractMap.SimpleEntry<>(spec, parsed));
                            }
                        }
                    } catch (NumberFormatException nfe) {
                        a.error("ERROR", (Throwable) nfe);
                    }
                }
                a.debug("SchemaParser.parse 21: " + stopWatch.c());
                a.debug("DERPDERPDERP RETURN PARSED SCHEMAS");
                return new a(entries);
            } catch (IOException e) {
                a.error("failed to parse");
                return new a(new HashSet());
            }
        } catch (Throwable th) {
            schemaIn.close();
            throw th;
        }
    }

    private gb a(nm adTypeObject, Map<String, String> stripped) {
        int engine = adTypeObject.c("request-engine");
        int renderEngine = adTypeObject.c("render-engine");
        nm request = adTypeObject.e("request");
        fz requestObject = a(request, adTypeObject);
        nm response = adTypeObject.e(ServerResponseWrapper.RESPONSE_FIELD);
        a(response);
        a.debug("DERPDERPDERP PARSEJSREDIRECTSCHEMA");
        return new gb(engine, renderEngine, requestObject, stripped);
    }

    private gb b(nm adTypeObject, Map<String, String> stripped) {
        int engine = adTypeObject.c("request-engine");
        int renderEngine = adTypeObject.c("render-engine");
        nm request = adTypeObject.e("request");
        fz requestObject = a(request, adTypeObject);
        return new gb(engine, renderEngine, requestObject, stripped);
    }

    private fw c(nm adTypeObject, Map<String, String> stripped) {
        int engine = adTypeObject.c("request-engine");
        int renderEngine = adTypeObject.c("render-engine");
        nm request = adTypeObject.e("request");
        fz requestObject = a(request, adTypeObject);
        nm response = adTypeObject.e(ServerResponseWrapper.RESPONSE_FIELD);
        a(response);
        nm oAuthRequest = adTypeObject.e("oauth-request");
        fz oAuthRequestObject = a(oAuthRequest, adTypeObject);
        nm oAuthResponse = adTypeObject.e("oauth-response");
        a(oAuthResponse);
        return new fw(engine, renderEngine, requestObject, oAuthRequestObject, stripped);
    }

    private fz a(nm request, nm adTypeObject) {
        String URL = request.g("url");
        String body = request.g(TtmlNode.TAG_BODY);
        Map<String, String> parsedRequestProps = new HashMap<>();
        Map<String, String> parsedHeaders = new HashMap<>();
        String method = request.g("method");
        if (body.startsWith("JSON:")) {
            String bodyElem = body.substring("JSON:".length(), body.length());
            nm bodyOb = adTypeObject.e(bodyElem);
            a.debug("bodyOb: " + bodyOb.toString());
            body = bodyOb.toString();
        }
        nk headers = request.d("headers");
        for (int headerIndex = 0; headerIndex < headers.a(); headerIndex++) {
            nk header = headers.c(headerIndex);
            String headerKey = header.e(0);
            String headerValue = header.e(1);
            parsedHeaders.put(headerKey, headerValue);
        }
        if (request.h("properties")) {
            nk headers2 = request.d("properties");
            for (int headerIndex2 = 0; headerIndex2 < headers2.a(); headerIndex2++) {
                nk header2 = headers2.c(headerIndex2);
                String headerKey2 = header2.e(0);
                String headerValue2 = header2.e(1);
                parsedRequestProps.put(headerKey2, headerValue2);
            }
        }
        return new fz(URL, body, method, parsedRequestProps, parsedHeaders);
    }

    private ga a(nm response) {
        String expressionTrimFront;
        String expressionTrueValue;
        String expressionTrimEnd;
        int endOffset;
        int startOffset;
        Map<String, fx> parsedExpressions = new HashMap<>();
        nk expressions = response.d("expressions");
        for (int expressionIndex = 0; expressionIndex < expressions.a(); expressionIndex++) {
            nm expression = expressions.d(expressionIndex);
            String defaultValue = expression.g("default");
            String expressionKey = expression.g("key");
            String expressionValue = expression.g("expression");
            if (expression.h("expressionStart")) {
                expressionTrimFront = expression.g("expressionStart");
            } else {
                expressionTrimFront = "";
            }
            if (expression.h("expressionTrueValue")) {
                expressionTrueValue = expression.g("expressionTrueValue");
            } else {
                expressionTrueValue = "";
            }
            if (expression.h("expressionEnd")) {
                expressionTrimEnd = expression.g("expressionEnd");
            } else {
                expressionTrimEnd = "";
            }
            if (expression.h("endOffset")) {
                endOffset = expression.c("endOffset");
            } else {
                endOffset = 0;
            }
            if (expression.h("startOffset")) {
                startOffset = expression.c("startOffset");
            } else {
                startOffset = 0;
            }
            parsedExpressions.put(expressionKey, new fx(expressionValue, defaultValue, expressionTrimFront, expressionTrimEnd, endOffset, startOffset, expressionTrueValue));
        }
        return new ga(parsedExpressions);
    }

    public static v a(int rawType) {
        switch (rawType) {
            case 1:
                v returnVal = v.a;
                return returnVal;
            case 2:
                v returnVal2 = v.b;
                return returnVal2;
            case 3:
                v returnVal3 = v.g;
                return returnVal3;
            case 4:
                v returnVal4 = v.c;
                return returnVal4;
            case 5:
                v returnVal5 = v.f;
                return returnVal5;
            case 6:
                v returnVal6 = v.e;
                return returnVal6;
            case 7:
                v returnVal7 = v.d;
                return returnVal7;
            case 8:
                v returnVal8 = v.h;
                return returnVal8;
            case 9:
                v returnVal9 = v.i;
                return returnVal9;
            case 10:
                v returnVal10 = v.j;
                return returnVal10;
            case 11:
                v returnVal11 = v.k;
                return returnVal11;
            case 12:
                v returnVal12 = v.l;
                return returnVal12;
            case 13:
                v returnVal13 = v.m;
                return returnVal13;
            case 14:
                v returnVal14 = v.n;
                return returnVal14;
            case 15:
                v returnVal15 = v.o;
                return returnVal15;
            case 16:
                v returnVal16 = v.p;
                return returnVal16;
            case 17:
                v returnVal17 = v.q;
                return returnVal17;
            case 18:
                v returnVal18 = v.r;
                return returnVal18;
            case 19:
                v returnVal19 = v.s;
                return returnVal19;
            case FetchConst.STATUS_QUEUED /* 900 */:
                v returnVal20 = v.t;
                return returnVal20;
            default:
                return null;
        }
    }

    /* JADX INFO: compiled from: SchemaParser.java */
    /* JADX INFO: loaded from: classes2.dex */
    static class a extends AbstractMap<v, fy> implements Serializable {
        private final Set<Map.Entry<v, fy>> a;

        public a(Set<Map.Entry<v, fy>> entries) {
            this.a = entries;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<v, fy>> entrySet() {
            return this.a;
        }
    }
}
