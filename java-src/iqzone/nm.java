package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: JSONObject.java */
/* JADX INFO: loaded from: classes4.dex */
public class nm {
    public static final Object a = null;
    private final Map<String, Object> b;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/nm;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nm;-><clinit>()V");
            safedk_nm_clinit_b67ef9b7a188a5102185285703cb7dd4();
            startTimeStats.stopMeasure("Liqzone/nm;-><clinit>()V");
        }
    }

    /* JADX INFO: compiled from: JSONObject.java */
    static final class a {
        private a() {
        }

        protected final Object clone() {
            return this;
        }

        public boolean equals(Object object) {
            return object == null || object == this;
        }

        public String toString() {
            return "null";
        }
    }

    static void safedk_nm_clinit_b67ef9b7a188a5102185285703cb7dd4() {
        a = new a();
    }

    public nm() {
        this.b = new HashMap();
    }

    /* JADX WARN: Switch 'out' block B:7:0x0015 for B:16:0x0048 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:7:0x0015 for B:8:0x0019 already processed. Defaulting to fallback option. */
    public nm(no x) throws nl {
        this();
        if (x.d() != '{') {
            throw x.a("A JSONObject text must begin with '{'");
        }
        while (true) {
            char c = x.d();
            switch (c) {
                case 0:
                    throw x.a("A JSONObject text must end with '}'");
                case '}':
                    return;
                default:
                    x.a();
                    String key = x.e().toString();
                    char c2 = x.d();
                    if (c2 != ':') {
                        throw x.a("Expected a ':' after a key");
                    }
                    b(key, x.e());
                    switch (x.d()) {
                        case ',':
                        case ';':
                            if (x.d() != '}') {
                                x.a();
                            } else {
                                return;
                            }
                            break;
                        case '}':
                            return;
                        default:
                            throw x.a("Expected a ',' or '}'");
                    }
                    break;
            }
        }
    }

    public nm(Map<String, Object> map) {
        this.b = new HashMap();
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    this.b.put(entry.getKey(), b(value));
                }
            }
        }
    }

    public nm(Object bean) {
        this();
        c(bean);
    }

    public nm(String source) throws nl {
        this(new no(source));
    }

    public Object a(String key) throws nl {
        if (key == null) {
            throw new nl("Null key.");
        }
        Object object = i(key);
        if (object == null) {
            throw new nl("JSONObject[" + j(key) + "] not found.");
        }
        return object;
    }

    public boolean b(String key) throws nl {
        Object object = a(key);
        if (object.equals(Boolean.FALSE) || ((object instanceof String) && ((String) object).equalsIgnoreCase("false"))) {
            return false;
        }
        if (object.equals(Boolean.TRUE) || ((object instanceof String) && ((String) object).equalsIgnoreCase("true"))) {
            return true;
        }
        throw new nl("JSONObject[" + j(key) + "] is not a Boolean.");
    }

    public int c(String key) throws nl {
        Object object = a(key);
        try {
            return object instanceof Number ? ((Number) object).intValue() : Integer.parseInt((String) object);
        } catch (Exception e) {
            throw new nl("JSONObject[" + j(key) + "] is not an int.");
        }
    }

    public nk d(String key) throws nl {
        Object object = a(key);
        if (object instanceof nk) {
            return (nk) object;
        }
        throw new nl("JSONObject[" + j(key) + "] is not a JSONArray.");
    }

    public nm e(String key) throws nl {
        Object object = a(key);
        if (object instanceof nm) {
            return (nm) object;
        }
        throw new nl("JSONObject[" + j(key) + "] is not a JSONObject.");
    }

    public long f(String key) throws nl {
        Object object = a(key);
        try {
            return object instanceof Number ? ((Number) object).longValue() : Long.parseLong((String) object);
        } catch (Exception e) {
            throw new nl("JSONObject[" + j(key) + "] is not a long.");
        }
    }

    public String g(String key) throws nl {
        Object object = a(key);
        if (object instanceof String) {
            return (String) object;
        }
        throw new nl("JSONObject[" + j(key) + "] not a string.");
    }

    public boolean h(String key) {
        return this.b.containsKey(key);
    }

    public Iterator<String> a() {
        return b().iterator();
    }

    public Set<String> b() {
        return this.b.keySet();
    }

    public int c() {
        return this.b.size();
    }

    public static String a(Number number) throws nl {
        if (number == null) {
            throw new nl("Null pointer");
        }
        a((Object) number);
        String string = number.toString();
        if (string.indexOf(46) > 0 && string.indexOf(101) < 0 && string.indexOf(69) < 0) {
            while (string.endsWith("0")) {
                string = string.substring(0, string.length() - 1);
            }
            if (string.endsWith(".")) {
                return string.substring(0, string.length() - 1);
            }
            return string;
        }
        return string;
    }

    public Object i(String key) {
        if (key == null) {
            return null;
        }
        return this.b.get(key);
    }

    private void c(Object bean) {
        Class<?> klass = bean.getClass();
        boolean includeSuperClass = klass.getClassLoader() != null;
        Method[] methods = includeSuperClass ? klass.getMethods() : klass.getDeclaredMethods();
        for (Method method : methods) {
            try {
                if (Modifier.isPublic(method.getModifiers())) {
                    String name = method.getName();
                    String key = "";
                    if (name.startsWith("get")) {
                        if ("getClass".equals(name) || "getDeclaringClass".equals(name)) {
                            key = "";
                        } else {
                            key = name.substring(3);
                        }
                    } else if (name.startsWith("is")) {
                        key = name.substring(2);
                    }
                    if (key.length() > 0 && Character.isUpperCase(key.charAt(0)) && method.getParameterTypes().length == 0) {
                        if (key.length() == 1) {
                            key = key.toLowerCase();
                        } else if (!Character.isUpperCase(key.charAt(1))) {
                            key = key.substring(0, 1).toLowerCase() + key.substring(1);
                        }
                        Object result = method.invoke(bean, (Object[]) null);
                        if (result != null) {
                            this.b.put(key, b(result));
                        }
                    }
                }
            } catch (Exception e) {
            }
        }
    }

    public nm a(String key, boolean value) throws nl {
        a(key, value ? Boolean.TRUE : Boolean.FALSE);
        return this;
    }

    public nm a(String key, int value) throws nl {
        a(key, new Integer(value));
        return this;
    }

    public nm a(String key, long value) throws nl {
        a(key, new Long(value));
        return this;
    }

    public nm a(String key, Object value) throws nl {
        if (key == null) {
            throw new NullPointerException("Null key.");
        }
        if (value != null) {
            a(value);
            this.b.put(key, value);
        } else {
            k(key);
        }
        return this;
    }

    public nm b(String key, Object value) throws nl {
        if (key != null && value != null) {
            if (i(key) != null) {
                throw new nl("Duplicate key \"" + key + "\"");
            }
            a(key, value);
        }
        return this;
    }

    public static String j(String string) {
        String string2;
        StringWriter sw = new StringWriter();
        synchronized (sw.getBuffer()) {
            try {
                string2 = a(string, (Writer) sw).toString();
            } catch (IOException e) {
                string2 = "";
            }
        }
        return string2;
    }

    public static Writer a(String string, Writer w) throws IOException {
        if (string == null || string.length() == 0) {
            w.write("\"\"");
        } else {
            char c = 0;
            int len = string.length();
            w.write(34);
            for (int i = 0; i < len; i++) {
                char b = c;
                c = string.charAt(i);
                switch (c) {
                    case '\b':
                        w.write("\\b");
                        break;
                    case '\t':
                        w.write("\\t");
                        break;
                    case '\n':
                        w.write("\\n");
                        break;
                    case '\f':
                        w.write("\\f");
                        break;
                    case '\r':
                        w.write("\\r");
                        break;
                    case '\"':
                    case '\\':
                        w.write(92);
                        w.write(c);
                        break;
                    case '/':
                        if (b == '<') {
                            w.write(92);
                        }
                        w.write(c);
                        break;
                    default:
                        if (c < ' ' || ((c >= 128 && c < 160) || (c >= 8192 && c < 8448))) {
                            w.write("\\u");
                            String hhhh = Integer.toHexString(c);
                            w.write("0000", 0, 4 - hhhh.length());
                            w.write(hhhh);
                        } else {
                            w.write(c);
                        }
                        break;
                }
            }
            w.write(34);
        }
        return w;
    }

    public Object k(String key) {
        return this.b.remove(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static Object l(String str) {
        if (!str.equals("")) {
            if (str.equalsIgnoreCase("true")) {
                return Boolean.TRUE;
            }
            if (str.equalsIgnoreCase("false")) {
                return Boolean.FALSE;
            }
            if (str.equalsIgnoreCase("null")) {
                return a;
            }
            char cCharAt = str.charAt(0);
            if ((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '-') {
                try {
                    if (str.indexOf(46) > -1 || str.indexOf(101) > -1 || str.indexOf(69) > -1) {
                        Double dValueOf = Double.valueOf((String) str);
                        str = str;
                        if (!dValueOf.isInfinite()) {
                            str = str;
                            if (!dValueOf.isNaN()) {
                                str = dValueOf;
                            }
                        }
                    } else {
                        Long l = new Long((String) str);
                        boolean zEquals = str.equals(l.toString());
                        str = str;
                        if (zEquals) {
                            str = l.longValue() == ((long) l.intValue()) ? Integer.valueOf(l.intValue()) : l;
                        }
                    }
                    return str;
                } catch (Exception e) {
                    return str;
                }
            }
            return str;
        }
        return str;
    }

    public static void a(Object o) throws nl {
        if (o != null) {
            if (o instanceof Double) {
                if (((Double) o).isInfinite() || ((Double) o).isNaN()) {
                    throw new nl("JSON does not allow non-finite numbers.");
                }
            } else if (o instanceof Float) {
                if (((Float) o).isInfinite() || ((Float) o).isNaN()) {
                    throw new nl("JSON does not allow non-finite numbers.");
                }
            }
        }
    }

    public String toString() {
        try {
            return a(0);
        } catch (Exception e) {
            return null;
        }
    }

    public String a(int indentFactor) throws nl {
        String string;
        StringWriter w = new StringWriter();
        synchronized (w.getBuffer()) {
            string = a(w, indentFactor, 0).toString();
        }
        return string;
    }

    public static Object b(Object object) {
        try {
            if (object == null) {
                return a;
            }
            if (!(object instanceof nm) && !(object instanceof nk) && !a.equals(object) && !(object instanceof nn) && !(object instanceof Byte) && !(object instanceof Character) && !(object instanceof Short) && !(object instanceof Integer) && !(object instanceof Long) && !(object instanceof Boolean) && !(object instanceof Float) && !(object instanceof Double) && !(object instanceof String)) {
                if (object instanceof Collection) {
                    Collection<Object> coll = (Collection) object;
                    return new nk(coll);
                }
                if (object.getClass().isArray()) {
                    return new nk(object);
                }
                if (object instanceof Map) {
                    Map<String, Object> map = (Map) object;
                    return new nm(map);
                }
                Package objectPackage = object.getClass().getPackage();
                String objectPackageName = objectPackage != null ? objectPackage.getName() : "";
                if (objectPackageName.startsWith("java.") || objectPackageName.startsWith("javax.") || object.getClass().getClassLoader() == null) {
                    return object.toString();
                }
                return new nm(object);
            }
            return object;
        } catch (Exception e) {
            return null;
        }
    }

    static final Writer a(Writer writer, Object value, int indentFactor, int indent) throws IOException, nl {
        if (value == null || value.equals(null)) {
            writer.write("null");
        } else if (value instanceof nm) {
            ((nm) value).a(writer, indentFactor, indent);
        } else if (value instanceof nk) {
            ((nk) value).a(writer, indentFactor, indent);
        } else if (value instanceof Map) {
            Map<String, Object> map = (Map) value;
            new nm(map).a(writer, indentFactor, indent);
        } else if (value instanceof Collection) {
            Collection<Object> coll = (Collection) value;
            new nk(coll).a(writer, indentFactor, indent);
        } else if (value.getClass().isArray()) {
            new nk(value).a(writer, indentFactor, indent);
        } else if (value instanceof Number) {
            writer.write(a((Number) value));
        } else if (value instanceof Boolean) {
            writer.write(value.toString());
        } else if (value instanceof nn) {
            try {
                String o = ((nn) value).a();
                writer.write(o != null ? o.toString() : j(value.toString()));
            } catch (Exception e) {
                throw new nl(e);
            }
        } else {
            a(value.toString(), writer);
        }
        return writer;
    }

    static final void a(Writer writer, int indent) throws IOException {
        for (int i = 0; i < indent; i++) {
            writer.write(32);
        }
    }

    Writer a(Writer writer, int indentFactor, int indent) throws nl {
        boolean commanate = false;
        try {
            int length = c();
            Iterator<String> keys = a();
            writer.write(123);
            if (length == 1) {
                Object key = keys.next();
                writer.write(j(key.toString()));
                writer.write(58);
                if (indentFactor > 0) {
                    writer.write(32);
                }
                a(writer, this.b.get(key), indentFactor, indent);
            } else if (length != 0) {
                int newindent = indent + indentFactor;
                while (keys.hasNext()) {
                    Object key2 = keys.next();
                    if (commanate) {
                        writer.write(44);
                    }
                    if (indentFactor > 0) {
                        writer.write(10);
                    }
                    a(writer, newindent);
                    writer.write(j(key2.toString()));
                    writer.write(58);
                    if (indentFactor > 0) {
                        writer.write(32);
                    }
                    a(writer, this.b.get(key2), indentFactor, newindent);
                    commanate = true;
                }
                if (indentFactor > 0) {
                    writer.write(10);
                }
                a(writer, indent);
            }
            writer.write(125);
            return writer;
        } catch (IOException exception) {
            throw new nl(exception);
        }
    }
}
