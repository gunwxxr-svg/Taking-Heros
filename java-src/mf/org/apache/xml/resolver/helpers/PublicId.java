package mf.org.apache.xml.resolver.helpers;

import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PublicId {
    protected PublicId() {
    }

    public static String normalize(String publicId) {
        String normal = publicId.replace('\t', ' ');
        String normal2 = normal.replace('\r', ' ').replace('\n', ' ').trim();
        while (true) {
            int pos = normal2.indexOf("  ");
            if (pos >= 0) {
                normal2 = String.valueOf(normal2.substring(0, pos)) + normal2.substring(pos + 1);
            } else {
                return normal2;
            }
        }
    }

    public static String encodeURN(String publicId) {
        String urn = normalize(publicId);
        return "urn:publicid:" + stringReplace(stringReplace(stringReplace(stringReplace(stringReplace(stringReplace(stringReplace(stringReplace(stringReplace(stringReplace(stringReplace(urn, "%", "%25"), ";", "%3B"), "'", "%27"), "?", "%3F"), "#", "%23"), "+", "%2B"), MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "+"), "::", ";"), ":", "%3A"), "//", ":"), "/", "%2F");
    }

    public static String decodeURN(String urn) {
        if (urn.startsWith("urn:publicid:")) {
            String publicId = urn.substring(13);
            return stringReplace(stringReplace(stringReplace(stringReplace(stringReplace(stringReplace(stringReplace(stringReplace(stringReplace(stringReplace(stringReplace(publicId, "%2F", "/"), ":", "//"), "%3A", ":"), ";", "::"), "+", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR), "%2B", "+"), "%23", "#"), "%3F", "?"), "%27", "'"), "%3B", ";"), "%25", "%");
        }
        return urn;
    }

    private static String stringReplace(String str, String oldStr, String newStr) {
        String result = "";
        int pos = str.indexOf(oldStr);
        while (pos >= 0) {
            result = String.valueOf(String.valueOf(result) + str.substring(0, pos)) + newStr;
            str = str.substring(pos + 1);
            pos = str.indexOf(oldStr);
        }
        return String.valueOf(result) + str;
    }
}
