package iqzone;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: JSONArray.java */
/* JADX INFO: loaded from: classes4.dex */
public class nk {
    private final ArrayList<Object> a;

    public nk() {
        this.a = new ArrayList<>();
    }

    /* JADX WARN: Switch 'out' block B:9:0x001d for B:13:0x0033 already processed. Defaulting to fallback option. */
    public nk(no x) throws nl {
        this();
        if (x.d() != '[') {
            throw x.a("A JSONArray text must start with '['");
        }
        if (x.d() != ']') {
            x.a();
            while (true) {
                if (x.d() == ',') {
                    x.a();
                    this.a.add(nm.a);
                } else {
                    x.a();
                    this.a.add(x.e());
                }
                switch (x.d()) {
                    case ',':
                        if (x.d() != ']') {
                            x.a();
                        } else {
                            return;
                        }
                        break;
                    case ']':
                        return;
                    default:
                        throw x.a("Expected a ',' or ']'");
                }
            }
        }
    }

    public nk(Collection<Object> collection) {
        this.a = new ArrayList<>();
        if (collection != null) {
            Iterator<Object> iter = collection.iterator();
            while (iter.hasNext()) {
                this.a.add(nm.b(iter.next()));
            }
        }
    }

    public nk(Object array) throws nl {
        this();
        if (array.getClass().isArray()) {
            int length = Array.getLength(array);
            for (int i = 0; i < length; i++) {
                a(nm.b(Array.get(array, i)));
            }
            return;
        }
        throw new nl("JSONArray initial value should be a string or collection or array.");
    }

    public Object a(int index) throws nl {
        Object object = f(index);
        if (object == null) {
            throw new nl("JSONArray[" + index + "] not found.");
        }
        return object;
    }

    public int b(int index) throws nl {
        Object object = a(index);
        try {
            return object instanceof Number ? ((Number) object).intValue() : Integer.parseInt((String) object);
        } catch (Exception e) {
            throw new nl("JSONArray[" + index + "] is not a number.");
        }
    }

    public nk c(int index) throws nl {
        Object object = a(index);
        if (object instanceof nk) {
            return (nk) object;
        }
        throw new nl("JSONArray[" + index + "] is not a JSONArray.");
    }

    public nm d(int index) throws nl {
        Object object = a(index);
        if (object instanceof nm) {
            return (nm) object;
        }
        throw new nl("JSONArray[" + index + "] is not a JSONObject.");
    }

    public String e(int index) throws nl {
        Object object = a(index);
        if (object instanceof String) {
            return (String) object;
        }
        throw new nl("JSONArray[" + index + "] not a string.");
    }

    public int a() {
        return this.a.size();
    }

    public Object f(int index) {
        if (index < 0 || index >= a()) {
            return null;
        }
        return this.a.get(index);
    }

    public nk g(int value) {
        a(new Integer(value));
        return this;
    }

    public nk a(Object value) {
        this.a.add(value);
        return this;
    }

    public String toString() {
        try {
            return h(0);
        } catch (Exception e) {
            return null;
        }
    }

    public String h(int indentFactor) throws nl {
        String string;
        StringWriter sw = new StringWriter();
        synchronized (sw.getBuffer()) {
            string = a(sw, indentFactor, 0).toString();
        }
        return string;
    }

    Writer a(Writer writer, int indentFactor, int indent) throws nl {
        boolean commanate = false;
        try {
            int length = a();
            writer.write(91);
            if (length == 1) {
                nm.a(writer, this.a.get(0), indentFactor, indent);
            } else if (length != 0) {
                int newindent = indent + indentFactor;
                for (int i = 0; i < length; i++) {
                    if (commanate) {
                        writer.write(44);
                    }
                    if (indentFactor > 0) {
                        writer.write(10);
                    }
                    nm.a(writer, newindent);
                    nm.a(writer, this.a.get(i), indentFactor, newindent);
                    commanate = true;
                }
                if (indentFactor > 0) {
                    writer.write(10);
                }
                nm.a(writer, indent);
            }
            writer.write(93);
            return writer;
        } catch (IOException e) {
            throw new nl(e);
        }
    }
}
