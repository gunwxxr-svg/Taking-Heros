package okhttp3.hyprmx;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import javax.annotation.Nullable;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.http.HttpDate;

/* JADX INFO: loaded from: classes.dex */
public final class Headers {
    private final String[] a;

    Headers(Builder builder) {
        this.a = (String[]) builder.a.toArray(new String[builder.a.size()]);
    }

    private Headers(String[] namesAndValues) {
        this.a = namesAndValues;
    }

    @Nullable
    public final String get(String name) {
        String[] strArr = this.a;
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (name.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    @Nullable
    public final Date getDate(String name) {
        String str = get(name);
        if (str != null) {
            return HttpDate.parse(str);
        }
        return null;
    }

    public final int size() {
        return this.a.length / 2;
    }

    public final String name(int index) {
        return this.a[index * 2];
    }

    public final String value(int index) {
        return this.a[(index * 2) + 1];
    }

    public final Set<String> names() {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i = 0; i < size; i++) {
            treeSet.add(name(i));
        }
        return Collections.unmodifiableSet(treeSet);
    }

    public final List<String> values(String name) {
        ArrayList arrayList = null;
        int size = size();
        for (int i = 0; i < size; i++) {
            if (name.equalsIgnoreCase(name(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(value(i));
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    public final long byteCount() {
        long length = this.a.length * 2;
        int length2 = this.a.length;
        for (int i = 0; i < length2; i++) {
            length += (long) this.a[i].length();
        }
        return length;
    }

    public final Builder newBuilder() {
        Builder builder = new Builder();
        Collections.addAll(builder.a, this.a);
        return builder;
    }

    public final boolean equals(@Nullable Object other) {
        return (other instanceof Headers) && Arrays.equals(((Headers) other).a, this.a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            sb.append(name(i)).append(": ").append(value(i)).append("\n");
        }
        return sb.toString();
    }

    public final Map<String, List<String>> toMultimap() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i = 0; i < size; i++) {
            String lowerCase = name(i).toLowerCase(Locale.US);
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(value(i));
        }
        return treeMap;
    }

    public static Headers of(String... namesAndValues) {
        if (namesAndValues == null) {
            throw new NullPointerException("namesAndValues == null");
        }
        if (namesAndValues.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] namesAndValues2 = (String[]) namesAndValues.clone();
        for (int i = 0; i < namesAndValues2.length; i++) {
            if (namesAndValues2[i] == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            namesAndValues2[i] = namesAndValues2[i].trim();
        }
        for (int i2 = 0; i2 < namesAndValues2.length; i2 += 2) {
            String str = namesAndValues2[i2];
            String str2 = namesAndValues2[i2 + 1];
            if (str.length() == 0 || str.indexOf(0) != -1 || str2.indexOf(0) != -1) {
                throw new IllegalArgumentException("Unexpected header: " + str + ": " + str2);
            }
        }
        return new Headers(namesAndValues2);
    }

    public static Headers of(Map<String, String> headers) {
        if (headers == null) {
            throw new NullPointerException("headers == null");
        }
        String[] strArr = new String[headers.size() * 2];
        int i = 0;
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            String strTrim = entry.getKey().trim();
            String strTrim2 = entry.getValue().trim();
            if (strTrim.length() == 0 || strTrim.indexOf(0) != -1 || strTrim2.indexOf(0) != -1) {
                throw new IllegalArgumentException("Unexpected header: " + strTrim + ": " + strTrim2);
            }
            strArr[i] = strTrim;
            strArr[i + 1] = strTrim2;
            i += 2;
        }
        return new Headers(strArr);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder {
        final List<String> a = new ArrayList(20);

        final Builder a(String str) {
            int iIndexOf = str.indexOf(":", 1);
            if (iIndexOf != -1) {
                return a(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
            }
            if (str.startsWith(":")) {
                return a("", str.substring(1));
            }
            return a("", str);
        }

        public final Builder add(String line) {
            int iIndexOf = line.indexOf(":");
            if (iIndexOf == -1) {
                throw new IllegalArgumentException("Unexpected header: " + line);
            }
            return add(line.substring(0, iIndexOf).trim(), line.substring(iIndexOf + 1));
        }

        public final Builder add(String name, String value) {
            b(name, value);
            return a(name, value);
        }

        final Builder a(String str, String str2) {
            this.a.add(str);
            this.a.add(str2.trim());
            return this;
        }

        public final Builder removeAll(String name) {
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 < this.a.size()) {
                    if (name.equalsIgnoreCase(this.a.get(i2))) {
                        this.a.remove(i2);
                        this.a.remove(i2);
                        i2 -= 2;
                    }
                    i = i2 + 2;
                } else {
                    return this;
                }
            }
        }

        public final Builder set(String name, String value) {
            b(name, value);
            removeAll(name);
            a(name, value);
            return this;
        }

        private static void b(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt <= ' ' || cCharAt >= 127) {
                    throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
                }
            }
            if (str2 == null) {
                throw new NullPointerException("value for name " + str + " == null");
            }
            int length2 = str2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                char cCharAt2 = str2.charAt(i2);
                if ((cCharAt2 <= 31 && cCharAt2 != '\t') || cCharAt2 >= 127) {
                    throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i2), str, str2));
                }
            }
        }

        public final String get(String name) {
            for (int size = this.a.size() - 2; size >= 0; size -= 2) {
                if (name.equalsIgnoreCase(this.a.get(size))) {
                    return this.a.get(size + 1);
                }
            }
            return null;
        }

        public final Headers build() {
            return new Headers(this);
        }
    }
}
