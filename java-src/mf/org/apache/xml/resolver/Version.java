package mf.org.apache.xml.resolver;

import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes3.dex */
public class Version {
    public static String getVersion() {
        return String.valueOf(getProduct()) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getVersionNum();
    }

    public static String getProduct() {
        return "XmlResolver";
    }

    public static String getVersionNum() {
        return "1.2";
    }

    public static void main(String[] argv) {
        System.out.println(getVersion());
    }
}
