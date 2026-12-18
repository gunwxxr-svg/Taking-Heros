package iqzone;

import com.google.android.gms.common.util.AndroidUtilsLight;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.codehaus.jackson.JsonFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: ConditionalEngine.java */
/* JADX INFO: loaded from: classes4.dex */
public class gc {
    private static final Logger a = null;
    private final Map<String, String> b;
    private final String c;
    private final String d;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/gc;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/gc;-><clinit>()V");
            safedk_gc_clinit_064cabdbc5d00b73952918e166d2df67();
            startTimeStats.stopMeasure("Liqzone/gc;-><clinit>()V");
        }
    }

    static void safedk_gc_clinit_064cabdbc5d00b73952918e166d2df67() {
        a = LoggerFactory.getLogger(gc.class);
    }

    public gc(String identifiersPropertyName, Map<String, String> toProcess, String delimiter) {
        this.d = delimiter;
        this.b = new HashMap(toProcess);
        this.c = identifiersPropertyName;
    }

    public Map<String, String> a() {
        List<String> identifiers = f(this.b.get(this.c));
        for (String identifier : identifiers) {
            if (!identifier.trim().equals("")) {
                String[] split = identifier.split(":");
                if ("STATEMENT".equals(split[0])) {
                    a(Integer.valueOf(Integer.parseInt(split[1])), this.b);
                } else {
                    b(Integer.valueOf(Integer.parseInt(split[1])), this.b);
                }
            }
        }
        return this.b;
    }

    private static String a(Integer identifier, Map<String, String> toProcess) {
        return "";
    }

    private void b(Integer identifier, Map<String, String> toProcess) {
        String conditionalRaw = gx.a(toProcess.get("EXPRESSION:" + identifier), toProcess);
        String[] splitConditional = conditionalRaw.split(this.d);
        if (splitConditional.length >= 0) {
            if ("IF".equals(splitConditional[0])) {
                v(splitConditional, toProcess);
                return;
            }
            if ("ASSIGN".equals(splitConditional[0])) {
                q(splitConditional, toProcess);
                return;
            }
            if ("ADD".equals(splitConditional[0])) {
                r(splitConditional, toProcess);
                return;
            }
            if ("SUBTRACT".equals(splitConditional[0])) {
                s(splitConditional, toProcess);
                return;
            }
            if ("MULTIPLY".equals(splitConditional[0])) {
                t(splitConditional, toProcess);
                return;
            }
            if ("DIVIDE".equals(splitConditional[0])) {
                u(splitConditional, toProcess);
                return;
            }
            if ("EXTRACT".equals(splitConditional[0])) {
                a(splitConditional[1], splitConditional[2], splitConditional[3], splitConditional[4], splitConditional[5], splitConditional[6], splitConditional[7], Integer.parseInt(splitConditional[8]), Integer.parseInt(splitConditional[9]), toProcess);
                return;
            }
            if ("REPLACE".equals(splitConditional[0])) {
                p(splitConditional, toProcess);
                return;
            }
            if ("RANDOM".equals(splitConditional[0])) {
                o(splitConditional, toProcess);
                return;
            }
            if ("RANDOM_VALUE".equals(splitConditional[0])) {
                i(splitConditional, toProcess);
                return;
            }
            if ("UNESCAPE".equals(splitConditional[0])) {
                n(splitConditional, toProcess);
                return;
            }
            if ("ENCODE_64".equals(splitConditional[0])) {
                k(splitConditional, toProcess);
                return;
            }
            if ("DECODE_64".equals(splitConditional[0])) {
                j(splitConditional, toProcess);
                return;
            }
            if ("ENCODE_URL".equals(splitConditional[0])) {
                l(splitConditional, toProcess);
                return;
            }
            if ("DECODE_URL".equals(splitConditional[0])) {
                m(splitConditional, toProcess);
                return;
            }
            if ("SHA1_HASH".equals(splitConditional[0])) {
                e(splitConditional, toProcess);
                return;
            }
            if ("MD5_HASH_1".equals(splitConditional[0])) {
                f(splitConditional, toProcess);
                return;
            }
            if ("MD5_HASH_2".equals(splitConditional[0])) {
                g(splitConditional, toProcess);
                return;
            }
            if ("MD5_HASH_3".equals(splitConditional[0])) {
                h(splitConditional, toProcess);
                return;
            }
            if ("XOR".equals(splitConditional[0])) {
                d(splitConditional, toProcess);
                return;
            }
            if ("XOR_DECODE".equals(splitConditional[0])) {
                c(splitConditional, toProcess);
            } else if ("CONCATENATE".equals(splitConditional[0])) {
                b(splitConditional, toProcess);
            } else if ("GET_FROM_LIST".equals(splitConditional[0])) {
                a(splitConditional, toProcess);
            }
        }
    }

    private void a(String[] splitConditional, Map<String, String> properties) {
        String key = splitConditional[1];
        String delimiterForNewList = splitConditional[2];
        String listToGetFrom = splitConditional[3];
        String list = properties.get(listToGetFrom);
        if (list.startsWith(Constants.RequestParameters.LEFT_BRACKETS) && list.endsWith(Constants.RequestParameters.RIGHT_BRACKETS)) {
            list = list.substring(1, list.length() - 1);
        }
        String delimeterForExistingList = splitConditional[4];
        String[] listItems = list.split(delimeterForExistingList);
        String itemKey = splitConditional[5];
        String[] itemKeySplit = itemKey.split(":");
        String containsKey = splitConditional[6];
        String containsValue = splitConditional[7];
        String[] containsKeySplit = containsKey.split(":");
        a.debug("getFromList key: " + key);
        a.debug("getFromList list: " + list);
        a.debug("getFromList itemKey: " + itemKey);
        a.debug("getFromList containsKey: " + containsKey);
        a.debug("getFromList containsValue: " + containsValue);
        ArrayList<String> results = new ArrayList<>();
        for (String item : listItems) {
            a.debug("getFromList item: " + item);
            nm jsonObject = null;
            try {
                nm jsonObject2 = new nm(item);
                jsonObject = jsonObject2;
            } catch (Exception e) {
                a.debug("getFromList exception: " + e);
            }
            a.debug("getFromList jsonObject: " + jsonObject);
            if (jsonObject != null) {
                if (containsKey != null && containsValue != null) {
                    a.debug("getFromList containsKey + containsValue NOT null");
                    if (a(containsValue, jsonObject, containsKeySplit, 0)) {
                        a.debug("getFromList containsJSONValue = TRUE");
                        String result = a(jsonObject, itemKeySplit, 0);
                        a.debug("getFromList getJSONValue: " + result);
                        if (result != null) {
                            results.add(result);
                        }
                    }
                } else {
                    String result2 = a(jsonObject, itemKeySplit, 0);
                    a.debug("getFromList getJSONValue: " + result2);
                    if (result2 != null) {
                        results.add(result2);
                    }
                }
            }
        }
        a.debug("getFromList final = " + key + ": " + nh.a(results, delimiterForNewList));
        properties.put(key, nh.a(results, delimiterForNewList));
        a.debug("getFromList PROPERTIES.GET(" + key + ") = " + properties.get(key));
    }

    private String a(nm jsonObjectPassed, String[] keys, int position) {
        String strA = null;
        try {
            a.debug("getJSONValue hit");
            String key = keys[position];
            a.debug("getJSONValue key: " + key);
            if (key != null) {
                Object currentValue = jsonObjectPassed.i(key);
                a.debug("getJSONValue currentValue: " + currentValue);
                if (currentValue != null) {
                    if (position + 1 >= keys.length) {
                        a.debug("getJSONValue value = " + currentValue.toString());
                        strA = currentValue.toString();
                    } else if (currentValue instanceof nm) {
                        a.debug("getJSONValue currentValue instanceof JSONObject");
                        nm jsonObject = (nm) currentValue;
                        strA = a(jsonObject, keys, position + 1);
                    }
                }
            }
        } catch (Exception e) {
            a.debug("getJSONValue exception: " + e);
        }
        return strA;
    }

    private boolean a(String value, nm jsonObjectPassed, String[] keys, int position) {
        boolean zA = false;
        try {
            a.debug("containsJSONValue hit");
            String key = keys[position];
            a.debug("containsJSONValue key: " + key);
            if (key != null) {
                Object currentValue = jsonObjectPassed.i(key);
                a.debug("containsJSONValue currentValue: " + currentValue);
                if (currentValue != null) {
                    if (currentValue.toString().equalsIgnoreCase(value)) {
                        a.debug("containsJSONValue value = " + currentValue.toString());
                        zA = true;
                    } else if (currentValue instanceof nm) {
                        a.debug("containsJSONValue currentValue instanceof JSONObject");
                        nm jsonObject = (nm) currentValue;
                        zA = a(value, jsonObject, keys, position + 1);
                    }
                }
            }
        } catch (Exception e) {
            a.debug("containsJSONValue exception: " + e);
        }
        return zA;
    }

    private void b(String[] splitConditional, Map<String, String> properties) {
        String key = splitConditional[1];
        String item1 = splitConditional[2];
        String item2 = splitConditional[3];
        properties.put(key, item1 + item2);
    }

    private void c(String[] splitConditional, Map<String, String> toProcess) {
        String key = splitConditional[1];
        String xorKeyKey = splitConditional[2];
        String authStringEnc = jn.a(splitConditional[3], xorKeyKey);
        toProcess.put(key, authStringEnc);
    }

    private void d(String[] splitConditional, Map<String, String> toProcess) {
        String key = splitConditional[1];
        String xorKeyKey = splitConditional[2];
        String authStringEnc = new String(jn.a(splitConditional[3].getBytes(), xorKeyKey.getBytes()));
        toProcess.put(key, authStringEnc);
    }

    private void a(boolean listValues, String propertyNameKey, String passedInKey, String passedInValue, int position, String[] splitJSON, Object object, Pattern pattern, Map<String, String> responseProperties) {
        try {
            String containingObject = object.toString();
            a.debug("jsonParseLogic");
            if (object instanceof nm) {
                object = ((nm) object).a(passedInKey);
            } else if (object instanceof nk) {
                nk jsonArray = (nk) object;
                Matcher matcher = pattern.matcher(passedInKey);
                if (matcher.matches()) {
                    int index = Integer.parseInt(passedInKey);
                    object = jsonArray.a(index);
                }
            } else {
                object = null;
                a.debug("mikes Couldn't locate that json");
            }
            if (object != null && passedInValue != null && passedInValue.equalsIgnoreCase(object.toString()) && position < splitJSON.length - 1) {
                a.debug("mikes passedInValue.equalsIgnoreCase: " + object.toString());
                a(listValues, propertyNameKey, a(splitJSON, position + 1), b(splitJSON, position + 1), position + 1, splitJSON, new nm(containingObject), pattern, responseProperties);
                return;
            }
            if (position < splitJSON.length - 1) {
                a.debug("mikes position < splitJSON.length - 1.  position = " + position + ".  object.toString() = " + object.toString());
                a.debug("mikes containingObject = " + containingObject);
                a.debug("mikes passedInKey = " + passedInKey);
                a.debug("mikes passedInValue = " + passedInValue);
                a(listValues, propertyNameKey, a(splitJSON, position + 1), b(splitJSON, position + 1), position + 1, splitJSON, object, pattern, responseProperties);
                return;
            }
            a.debug("mikes DONE.  position = " + position);
            if (listValues && object != null && (object instanceof nk)) {
                a.debug("was array");
                nk array = (nk) object;
                List<String> listValuesCollection = new ArrayList<>();
                for (int i = 0; i < array.a(); i++) {
                    Object jsonObject = array.a(i);
                    a.debug("item " + jsonObject.toString());
                    listValuesCollection.add(jsonObject.toString());
                }
                a.debug("final " + propertyNameKey + nh.a(listValuesCollection, "__DELIMITER__"));
                responseProperties.put(propertyNameKey, nh.a(listValuesCollection, "__DELIMITER__"));
                return;
            }
            responseProperties.put(propertyNameKey, object.toString());
        } catch (nl e) {
            a.debug("mikes ERROR parsing json: " + e);
        }
    }

    private String a(String[] splitJSON, int i) {
        String currentKey = splitJSON[i];
        if (currentKey.contains("!")) {
            String[] keyAndVal = currentKey.split("!");
            return keyAndVal[0];
        }
        return currentKey;
    }

    private String b(String[] splitJSON, int i) {
        String currentKey = splitJSON[i];
        if (!currentKey.contains("!")) {
            return null;
        }
        String[] keyAndVal = currentKey.split("!");
        String currentValue = keyAndVal[1];
        return currentValue;
    }

    private void e(String[] splitConditional, Map<String, String> responseProperties) {
        String key = splitConditional[1];
        String authStringEnc = a(splitConditional[2]);
        responseProperties.put(key, authStringEnc);
    }

    private void f(String[] splitConditional, Map<String, String> responseProperties) {
        String key = splitConditional[1];
        String authStringEnc = c(splitConditional[2]);
        responseProperties.put(key, authStringEnc);
    }

    private void g(String[] splitConditional, Map<String, String> responseProperties) {
        String key = splitConditional[1];
        String authStringEnc = d(splitConditional[2]);
        responseProperties.put(key, authStringEnc);
    }

    private void h(String[] splitConditional, Map<String, String> responseProperties) {
        String key = splitConditional[1];
        String authStringEnc = e(splitConditional[2]);
        responseProperties.put(key, authStringEnc);
    }

    static String a(String input) {
        StringBuffer sb = new StringBuffer();
        try {
            MessageDigest mDigest = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1);
            byte[] result = mDigest.digest(input.getBytes());
            for (byte b : result) {
                sb.append(Integer.toString((b & 255) + 256, 16).substring(1));
            }
        } catch (Exception e) {
            a.error("sha1 hash failed: " + e);
        }
        return sb.toString();
    }

    private void i(String[] splitConditional, Map<String, String> toProcess) {
        int originalPropertyValue = Integer.parseInt(splitConditional[1]);
        String randKey = splitConditional[2];
        double rand = Math.random();
        int randInt = (int) (((double) originalPropertyValue) * rand);
        toProcess.put(randKey, String.valueOf(randInt));
    }

    private void j(String[] splitConditional, Map<String, String> responseProperties) {
        String key = splitConditional[1];
        String value = responseProperties.get(key);
        if (value != null) {
            String authStringEnc = lj.b(value);
            responseProperties.put(key, authStringEnc);
        }
    }

    private void k(String[] splitConditional, Map<String, String> responseProperties) {
        String key = splitConditional[1];
        String value = responseProperties.get(key);
        if (value != null) {
            String authStringEnc = lj.a(value);
            responseProperties.put(key, authStringEnc);
        }
    }

    private void l(String[] splitConditional, Map<String, String> responseProperties) {
        String key = splitConditional[1];
        String value = responseProperties.get(key);
        if (value != null) {
            String encodedString = "";
            try {
                encodedString = URLEncoder.encode(value, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            responseProperties.put(key, encodedString);
        }
    }

    private void m(String[] splitConditional, Map<String, String> responseProperties) {
        String key = splitConditional[1];
        String value = responseProperties.get(key);
        if (value != null) {
            String decodedString = "";
            try {
                decodedString = URLDecoder.decode(value, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            responseProperties.put(key, decodedString);
        }
    }

    private void n(String[] splitConditional, Map<String, String> responseProperties) {
        String key = splitConditional[1];
        String value = responseProperties.get(key);
        if (value != null) {
            String unescaped = b(value);
            responseProperties.put(key, unescaped);
        }
    }

    private void o(String[] splitConditional, Map<String, String> toProcess) {
        int originalPropertyValue = Integer.parseInt(splitConditional[1]);
        double rand = Math.random();
        if (((int) (((double) originalPropertyValue) * rand)) == 1) {
            b(Integer.valueOf(Integer.parseInt(splitConditional[2].split(":")[1])), toProcess);
        } else {
            b(Integer.valueOf(Integer.parseInt(splitConditional[3].split(":")[1])), toProcess);
        }
    }

    private void p(String[] splitConditional, Map<String, String> toProcess) {
        String originalPropertyValue = toProcess.get(splitConditional[1]);
        toProcess.put(splitConditional[1], originalPropertyValue.replaceAll(splitConditional[2], splitConditional[3]));
    }

    private void q(String[] splitConditional, Map<String, String> toProcess) {
        String key = splitConditional[1];
        if (splitConditional[2].contains("STATEMENT:")) {
            String[] splitStatement = splitConditional[2].split(":");
            toProcess.put(key, a(Integer.valueOf(Integer.parseInt(splitStatement[1])), toProcess));
        } else {
            String propertiesReplaced = gx.a(splitConditional[2], toProcess);
            toProcess.put(key, propertiesReplaced);
        }
    }

    private void r(String[] splitConditional, Map<String, String> toProcess) {
        String key = splitConditional[1];
        String value1 = splitConditional[2];
        String value2 = splitConditional[3];
        toProcess.put(key, String.valueOf(Integer.parseInt(value1) + Integer.parseInt(value2)));
    }

    private void s(String[] splitConditional, Map<String, String> toProcess) {
        String key = splitConditional[1];
        String value1 = splitConditional[2];
        String value2 = splitConditional[3];
        toProcess.put(key, String.valueOf(Integer.parseInt(value1) - Integer.parseInt(value2)));
    }

    private void t(String[] splitConditional, Map<String, String> toProcess) {
        String key = splitConditional[1];
        String value1 = splitConditional[2];
        String value2 = splitConditional[3];
        toProcess.put(key, String.valueOf(Integer.parseInt(value1) * Integer.parseInt(value2)));
    }

    private void u(String[] splitConditional, Map<String, String> toProcess) {
        String key = splitConditional[1];
        String value1 = splitConditional[2];
        String value2 = splitConditional[3];
        toProcess.put(key, String.valueOf(Integer.parseInt(value1) / Integer.parseInt(value2)));
    }

    private void v(String[] splitConditional, Map<String, String> toProcess) {
        a.debug("split " + nh.a(splitConditional, ","));
        if (splitConditional[1].contains(">=")) {
            String[] split = splitConditional[1].split(">=");
            if (Float.parseFloat(split[0]) >= Float.parseFloat(split[1])) {
                b(Integer.valueOf(Integer.parseInt(splitConditional[2].split(":")[1])), toProcess);
                return;
            } else {
                b(Integer.valueOf(Integer.parseInt(splitConditional[3].split(":")[1])), toProcess);
                return;
            }
        }
        if (splitConditional[1].contains("<=")) {
            String[] split2 = splitConditional[1].split("<=");
            if (Float.parseFloat(split2[0]) <= Float.parseFloat(split2[1])) {
                b(Integer.valueOf(Integer.parseInt(splitConditional[2].split(":")[1])), toProcess);
                return;
            } else {
                b(Integer.valueOf(Integer.parseInt(splitConditional[3].split(":")[1])), toProcess);
                return;
            }
        }
        if (splitConditional[1].contains(">")) {
            String[] split3 = splitConditional[1].split(">");
            if (Float.parseFloat(split3[0]) > Float.parseFloat(split3[1])) {
                b(Integer.valueOf(Integer.parseInt(splitConditional[2].split(":")[1])), toProcess);
                return;
            } else {
                b(Integer.valueOf(Integer.parseInt(splitConditional[3].split(":")[1])), toProcess);
                return;
            }
        }
        if (splitConditional[1].contains("<")) {
            String[] split4 = splitConditional[1].split("<");
            if (Float.parseFloat(split4[0]) < Float.parseFloat(split4[1])) {
                b(Integer.valueOf(Integer.parseInt(splitConditional[2].split(":")[1])), toProcess);
                return;
            } else {
                b(Integer.valueOf(Integer.parseInt(splitConditional[3].split(":")[1])), toProcess);
                return;
            }
        }
        if (splitConditional[1].contains("==")) {
            String[] split5 = splitConditional[1].split("==");
            Pattern pattern = Pattern.compile("^[-+]?[0-9]*\\.?[0-9]*$");
            Matcher matcher = pattern.matcher(split5[0]);
            Matcher matcher2 = pattern.matcher(split5[1]);
            if (matcher.find() && matcher2.find()) {
                if (Float.parseFloat(split5[0]) == Float.parseFloat(split5[1]) || split5[0].equals(split5[1])) {
                    b(Integer.valueOf(Integer.parseInt(splitConditional[2].split(":")[1])), toProcess);
                    return;
                } else {
                    b(Integer.valueOf(Integer.parseInt(splitConditional[3].split(":")[1])), toProcess);
                    return;
                }
            }
            if (split5[0].equals(split5[1])) {
                b(Integer.valueOf(Integer.parseInt(splitConditional[2].split(":")[1])), toProcess);
                return;
            } else {
                b(Integer.valueOf(Integer.parseInt(splitConditional[3].split(":")[1])), toProcess);
                return;
            }
        }
        if (splitConditional[1].contains("!=")) {
            String[] split6 = splitConditional[1].split("!=");
            Pattern pattern2 = Pattern.compile("^[-+]?[0-9]*\\.?[0-9]*$");
            Matcher matcher3 = pattern2.matcher(split6[0]);
            Matcher matcher4 = pattern2.matcher(split6[1]);
            if (matcher3.find() && matcher4.find()) {
                if (Float.parseFloat(split6[0]) != Float.parseFloat(split6[1]) || !split6[0].equals(split6[1])) {
                    b(Integer.valueOf(Integer.parseInt(splitConditional[2].split(":")[1])), toProcess);
                    return;
                } else {
                    b(Integer.valueOf(Integer.parseInt(splitConditional[3].split(":")[1])), toProcess);
                    return;
                }
            }
            if (!split6[0].equals(split6[1])) {
                b(Integer.valueOf(Integer.parseInt(splitConditional[2].split(":")[1])), toProcess);
            } else {
                b(Integer.valueOf(Integer.parseInt(splitConditional[3].split(":")[1])), toProcess);
            }
        }
    }

    private List<String> f(String rawIdentifiers) {
        List<String> returnVals = new ArrayList<>();
        if (rawIdentifiers != null) {
            String[] split = rawIdentifiers.split(",");
            for (String splitItem : split) {
                returnVals.add(splitItem);
            }
        }
        return returnVals;
    }

    private void a(String key, String expression, String expressionTrimFront, String expressionTrimEnd, String responseString, String defaultValue, String trueValue, int trimStartOffset, int trimEndOffset, Map<String, String> responseProperties) {
        String expressionStripped;
        boolean listValues;
        if (expression.startsWith("__LIST_ALL__")) {
            listValues = true;
            expressionStripped = expression.replace("__LIST_ALL__", "");
        } else {
            expressionStripped = expression;
            listValues = false;
        }
        if (expressionStripped.equals("<WHOLE_STRING>")) {
            responseProperties.put(key, responseString);
            return;
        }
        if (expressionStripped.startsWith("HTML_ELEMENT") && !responseString.trim().equals("")) {
            String matchValue = expressionStripped.split(":")[1];
            Pattern pattern = Pattern.compile(matchValue);
            Matcher matcher = pattern.matcher(responseString);
            if (matcher.find()) {
                int start = matcher.start();
                int end = matcher.end();
                while (start != 0 && responseString.charAt(start) != '<') {
                    start--;
                }
                while (end < responseString.length() - 1 && responseString.charAt(end) != '>') {
                    end++;
                }
                String parsedElement = responseString.substring(start, end + 1);
                responseProperties.put(key, parsedElement);
            }
        } else if (expressionStripped.startsWith(JsonFactory.FORMAT_NAME_JSON) && !responseString.trim().equals("")) {
            try {
                String[] splitJSON = expressionStripped.split(":");
                Pattern pattern2 = Pattern.compile("[0-9]{1,}");
                nm object = new nm(responseString);
                String currentKey = a(splitJSON, 1);
                String currentValue = b(splitJSON, 1);
                a(listValues, key, currentKey, currentValue, 1, splitJSON, object, pattern2, responseProperties);
                return;
            } catch (nl e) {
                a.error("ERROR parsing json:", (Throwable) e);
                return;
            }
        }
        if (expressionStripped.equals("")) {
            responseProperties.put(key, defaultValue);
            return;
        }
        Pattern pattern3 = Pattern.compile(expressionStripped);
        Matcher matcher2 = pattern3.matcher(responseString);
        List<String> listValuesCollection = new ArrayList<>();
        responseProperties.put(key, defaultValue);
        while (matcher2.find()) {
            String extracted = responseString.substring(matcher2.start(), matcher2.end());
            if (!trueValue.equals("")) {
                responseProperties.put(key, trueValue);
            } else {
                if (!expressionTrimFront.equals("")) {
                    Pattern frontPattern = Pattern.compile(expressionTrimFront);
                    Matcher frontMatcher = frontPattern.matcher(extracted);
                    if (frontMatcher.find()) {
                        extracted = extracted.substring(frontMatcher.end() + trimStartOffset, extracted.length());
                    }
                }
                if (!expressionTrimEnd.equals("")) {
                    Pattern endPattern = Pattern.compile(expressionTrimEnd);
                    Matcher endMatcher = endPattern.matcher(extracted);
                    if (endMatcher.find()) {
                        extracted = extracted.substring(0, endMatcher.start() + trimEndOffset);
                    }
                }
                responseProperties.put(key, extracted);
                listValuesCollection.add(extracted);
                if (!listValues) {
                    responseProperties.put(key, extracted);
                    break;
                }
            }
        }
        if (listValues) {
            responseProperties.put(key, nh.a(listValuesCollection, "__DELIMITER__"));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public String b(String st) {
        StringBuilder sb = new StringBuilder(st.length());
        int i = 0;
        while (i < st.length()) {
            char ch = st.charAt(i);
            if (ch == '\\') {
                char nextChar = i == st.length() + (-1) ? '\\' : st.charAt(i + 1);
                if (nextChar >= '0' && nextChar <= '7') {
                    String code = "" + nextChar;
                    i++;
                    if (i < st.length() - 1 && st.charAt(i + 1) >= '0' && st.charAt(i + 1) <= '7') {
                        code = code + st.charAt(i + 1);
                        i++;
                        if (i < st.length() - 1 && st.charAt(i + 1) >= '0' && st.charAt(i + 1) <= '7') {
                            code = code + st.charAt(i + 1);
                            i++;
                        }
                    }
                    sb.append((char) Integer.parseInt(code, 8));
                } else {
                    switch (nextChar) {
                        case '\"':
                            ch = '\"';
                            i++;
                            sb.append(ch);
                            break;
                        case '\'':
                            ch = '\'';
                            i++;
                            sb.append(ch);
                            break;
                        case '\\':
                            ch = '\\';
                            i++;
                            sb.append(ch);
                            break;
                        case 'b':
                            ch = '\b';
                            i++;
                            sb.append(ch);
                            break;
                        case 'f':
                            ch = '\f';
                            i++;
                            sb.append(ch);
                            break;
                        case 'n':
                            ch = '\n';
                            i++;
                            sb.append(ch);
                            break;
                        case 'r':
                            ch = '\r';
                            i++;
                            sb.append(ch);
                            break;
                        case 't':
                            ch = '\t';
                            i++;
                            sb.append(ch);
                            break;
                        case 'u':
                            if (i >= st.length() - 5) {
                                ch = 'u';
                                i++;
                                sb.append(ch);
                            } else {
                                sb.append(Character.toChars(Integer.parseInt("" + st.charAt(i + 2) + st.charAt(i + 3) + st.charAt(i + 4) + st.charAt(i + 5), 16)));
                                i += 5;
                            }
                            break;
                        default:
                            i++;
                            sb.append(ch);
                            break;
                    }
                }
            } else {
                sb.append(ch);
            }
            i++;
        }
        return sb.toString();
    }

    public static final String c(String s) {
        try {
            MessageDigest digest = MessageDigest.getInstance(CommonMD5.TAG);
            digest.update(s.getBytes());
            byte[] messageDigest = digest.digest();
            StringBuilder hexString = new StringBuilder();
            for (byte aMessageDigest : messageDigest) {
                String h = Integer.toHexString(aMessageDigest & 255);
                while (h.length() < 2) {
                    h = "0" + h;
                }
                hexString.append(h);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            a.error("ERROR", (Throwable) e);
            return "";
        }
    }

    public static String d(String md5) {
        try {
            MessageDigest md = MessageDigest.getInstance(CommonMD5.TAG);
            byte[] array = md.digest(md5.getBytes());
            StringBuffer sb = new StringBuffer();
            for (byte b : array) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            a.error("ERROR", (Throwable) e);
            return null;
        }
    }

    public static String e(String s) {
        MessageDigest m = null;
        try {
            m = MessageDigest.getInstance(CommonMD5.TAG);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        m.update(s.getBytes(), 0, s.length());
        String hash = new BigInteger(1, m.digest()).toString(16);
        return hash;
    }
}
