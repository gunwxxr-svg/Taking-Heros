package com.google.obf;

import com.ironsource.sdk.constants.Constants;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public final class gb {
    public static final ew<Class> a = new ew<Class>() { // from class: com.google.obf.gb.1
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, Class cls) throws IOException {
            if (cls != null) {
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
            }
            ggVar.f();
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Class read(ge geVar) throws IOException {
            if (geVar.f() == gf.NULL) {
                geVar.j();
                return null;
            }
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }
    };
    public static final ex b = a(Class.class, a);
    public static final ew<BitSet> c = new ew<BitSet>() { // from class: com.google.obf.gb.12
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BitSet read(ge geVar) throws IOException {
            boolean zI;
            if (geVar.f() == gf.NULL) {
                geVar.j();
                return null;
            }
            BitSet bitSet = new BitSet();
            geVar.a();
            gf gfVarF = geVar.f();
            int i2 = 0;
            while (gfVarF != gf.END_ARRAY) {
                switch (AnonymousClass30.a[gfVarF.ordinal()]) {
                    case 1:
                        zI = geVar.m() != 0;
                        break;
                    case 2:
                        zI = geVar.i();
                        break;
                    case 3:
                        String strH = geVar.h();
                        try {
                            zI = Integer.parseInt(strH) != 0;
                        } catch (NumberFormatException e2) {
                            throw new eu("Error: Expecting: bitset number value (1, 0), Found: " + strH);
                        }
                        break;
                    default:
                        throw new eu("Invalid bitset value type: " + gfVarF);
                }
                if (zI) {
                    bitSet.set(i2);
                }
                i2++;
                gfVarF = geVar.f();
            }
            geVar.b();
            return bitSet;
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, BitSet bitSet) throws IOException {
            if (bitSet == null) {
                ggVar.f();
                return;
            }
            ggVar.b();
            for (int i2 = 0; i2 < bitSet.length(); i2++) {
                ggVar.a(bitSet.get(i2) ? 1 : 0);
            }
            ggVar.c();
        }
    };
    public static final ex d = a(BitSet.class, c);
    public static final ew<Boolean> e = new ew<Boolean>() { // from class: com.google.obf.gb.23
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean read(ge geVar) throws IOException {
            if (geVar.f() != gf.NULL) {
                return geVar.f() == gf.STRING ? Boolean.valueOf(Boolean.parseBoolean(geVar.h())) : Boolean.valueOf(geVar.i());
            }
            geVar.j();
            return null;
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, Boolean bool) throws IOException {
            ggVar.a(bool);
        }
    };
    public static final ew<Boolean> f = new ew<Boolean>() { // from class: com.google.obf.gb.31
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean read(ge geVar) throws IOException {
            if (geVar.f() != gf.NULL) {
                return Boolean.valueOf(geVar.h());
            }
            geVar.j();
            return null;
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, Boolean bool) throws IOException {
            ggVar.b(bool == null ? "null" : bool.toString());
        }
    };
    public static final ex g = a(Boolean.TYPE, Boolean.class, e);
    public static final ew<Number> h = new ew<Number>() { // from class: com.google.obf.gb.32
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(ge geVar) throws IOException {
            if (geVar.f() == gf.NULL) {
                geVar.j();
                return null;
            }
            try {
                return Byte.valueOf((byte) geVar.m());
            } catch (NumberFormatException e2) {
                throw new eu(e2);
            }
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, Number number) throws IOException {
            ggVar.a(number);
        }
    };
    public static final ex i = a(Byte.TYPE, Byte.class, h);
    public static final ew<Number> j = new ew<Number>() { // from class: com.google.obf.gb.33
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(ge geVar) throws IOException {
            if (geVar.f() == gf.NULL) {
                geVar.j();
                return null;
            }
            try {
                return Short.valueOf((short) geVar.m());
            } catch (NumberFormatException e2) {
                throw new eu(e2);
            }
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, Number number) throws IOException {
            ggVar.a(number);
        }
    };
    public static final ex k = a(Short.TYPE, Short.class, j);
    public static final ew<Number> l = new ew<Number>() { // from class: com.google.obf.gb.34
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(ge geVar) throws IOException {
            if (geVar.f() == gf.NULL) {
                geVar.j();
                return null;
            }
            try {
                return Integer.valueOf(geVar.m());
            } catch (NumberFormatException e2) {
                throw new eu(e2);
            }
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, Number number) throws IOException {
            ggVar.a(number);
        }
    };
    public static final ex m = a(Integer.TYPE, Integer.class, l);
    public static final ew<AtomicInteger> n = new ew<AtomicInteger>() { // from class: com.google.obf.gb.35
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtomicInteger read(ge geVar) throws IOException {
            try {
                return new AtomicInteger(geVar.m());
            } catch (NumberFormatException e2) {
                throw new eu(e2);
            }
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, AtomicInteger atomicInteger) throws IOException {
            ggVar.a(atomicInteger.get());
        }
    }.nullSafe();
    public static final ex o = a(AtomicInteger.class, n);
    public static final ew<AtomicBoolean> p = new ew<AtomicBoolean>() { // from class: com.google.obf.gb.36
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean read(ge geVar) throws IOException {
            return new AtomicBoolean(geVar.i());
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, AtomicBoolean atomicBoolean) throws IOException {
            ggVar.a(atomicBoolean.get());
        }
    }.nullSafe();
    public static final ex q = a(AtomicBoolean.class, p);
    public static final ew<AtomicIntegerArray> r = new ew<AtomicIntegerArray>() { // from class: com.google.obf.gb.2
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray read(ge geVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            geVar.a();
            while (geVar.e()) {
                try {
                    arrayList.add(Integer.valueOf(geVar.m()));
                } catch (NumberFormatException e2) {
                    throw new eu(e2);
                }
            }
            geVar.b();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i2 = 0; i2 < size; i2++) {
                atomicIntegerArray.set(i2, ((Integer) arrayList.get(i2)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            ggVar.b();
            int length = atomicIntegerArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                ggVar.a(atomicIntegerArray.get(i2));
            }
            ggVar.c();
        }
    }.nullSafe();
    public static final ex s = a(AtomicIntegerArray.class, r);
    public static final ew<Number> t = new ew<Number>() { // from class: com.google.obf.gb.3
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(ge geVar) throws IOException {
            if (geVar.f() == gf.NULL) {
                geVar.j();
                return null;
            }
            try {
                return Long.valueOf(geVar.l());
            } catch (NumberFormatException e2) {
                throw new eu(e2);
            }
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, Number number) throws IOException {
            ggVar.a(number);
        }
    };
    public static final ew<Number> u = new ew<Number>() { // from class: com.google.obf.gb.4
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(ge geVar) throws IOException {
            if (geVar.f() != gf.NULL) {
                return Float.valueOf((float) geVar.k());
            }
            geVar.j();
            return null;
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, Number number) throws IOException {
            ggVar.a(number);
        }
    };
    public static final ew<Number> v = new ew<Number>() { // from class: com.google.obf.gb.5
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(ge geVar) throws IOException {
            if (geVar.f() != gf.NULL) {
                return Double.valueOf(geVar.k());
            }
            geVar.j();
            return null;
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, Number number) throws IOException {
            ggVar.a(number);
        }
    };
    public static final ew<Number> w = new ew<Number>() { // from class: com.google.obf.gb.6
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(ge geVar) throws IOException {
            gf gfVarF = geVar.f();
            switch (gfVarF) {
                case NUMBER:
                    return new fi(geVar.h());
                case BOOLEAN:
                case STRING:
                default:
                    throw new eu("Expecting number, got: " + gfVarF);
                case NULL:
                    geVar.j();
                    return null;
            }
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, Number number) throws IOException {
            ggVar.a(number);
        }
    };
    public static final ex x = a(Number.class, w);
    public static final ew<Character> y = new ew<Character>() { // from class: com.google.obf.gb.7
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Character read(ge geVar) throws IOException {
            if (geVar.f() == gf.NULL) {
                geVar.j();
                return null;
            }
            String strH = geVar.h();
            if (strH.length() != 1) {
                throw new eu("Expecting character, got: " + strH);
            }
            return Character.valueOf(strH.charAt(0));
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, Character ch) throws IOException {
            ggVar.b(ch == null ? null : String.valueOf(ch));
        }
    };
    public static final ex z = a(Character.TYPE, Character.class, y);
    public static final ew<String> A = new ew<String>() { // from class: com.google.obf.gb.8
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String read(ge geVar) throws IOException {
            gf gfVarF = geVar.f();
            if (gfVarF != gf.NULL) {
                return gfVarF == gf.BOOLEAN ? Boolean.toString(geVar.i()) : geVar.h();
            }
            geVar.j();
            return null;
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, String str) throws IOException {
            ggVar.b(str);
        }
    };
    public static final ew<BigDecimal> B = new ew<BigDecimal>() { // from class: com.google.obf.gb.9
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BigDecimal read(ge geVar) throws IOException {
            if (geVar.f() == gf.NULL) {
                geVar.j();
                return null;
            }
            try {
                return new BigDecimal(geVar.h());
            } catch (NumberFormatException e2) {
                throw new eu(e2);
            }
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, BigDecimal bigDecimal) throws IOException {
            ggVar.a(bigDecimal);
        }
    };
    public static final ew<BigInteger> C = new ew<BigInteger>() { // from class: com.google.obf.gb.10
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BigInteger read(ge geVar) throws IOException {
            if (geVar.f() == gf.NULL) {
                geVar.j();
                return null;
            }
            try {
                return new BigInteger(geVar.h());
            } catch (NumberFormatException e2) {
                throw new eu(e2);
            }
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, BigInteger bigInteger) throws IOException {
            ggVar.a(bigInteger);
        }
    };
    public static final ex D = a(String.class, A);
    public static final ew<StringBuilder> E = new ew<StringBuilder>() { // from class: com.google.obf.gb.11
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StringBuilder read(ge geVar) throws IOException {
            if (geVar.f() != gf.NULL) {
                return new StringBuilder(geVar.h());
            }
            geVar.j();
            return null;
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, StringBuilder sb) throws IOException {
            ggVar.b(sb == null ? null : sb.toString());
        }
    };
    public static final ex F = a(StringBuilder.class, E);
    public static final ew<StringBuffer> G = new ew<StringBuffer>() { // from class: com.google.obf.gb.13
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StringBuffer read(ge geVar) throws IOException {
            if (geVar.f() != gf.NULL) {
                return new StringBuffer(geVar.h());
            }
            geVar.j();
            return null;
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, StringBuffer stringBuffer) throws IOException {
            ggVar.b(stringBuffer == null ? null : stringBuffer.toString());
        }
    };
    public static final ex H = a(StringBuffer.class, G);
    public static final ew<URL> I = new ew<URL>() { // from class: com.google.obf.gb.14
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public URL read(ge geVar) throws IOException {
            if (geVar.f() == gf.NULL) {
                geVar.j();
                return null;
            }
            String strH = geVar.h();
            if ("null".equals(strH)) {
                return null;
            }
            return new URL(strH);
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, URL url) throws IOException {
            ggVar.b(url == null ? null : url.toExternalForm());
        }
    };
    public static final ex J = a(URL.class, I);
    public static final ew<URI> K = new ew<URI>() { // from class: com.google.obf.gb.15
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public URI read(ge geVar) throws IOException {
            if (geVar.f() == gf.NULL) {
                geVar.j();
                return null;
            }
            try {
                String strH = geVar.h();
                if ("null".equals(strH)) {
                    return null;
                }
                return new URI(strH);
            } catch (URISyntaxException e2) {
                throw new en(e2);
            }
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, URI uri) throws IOException {
            ggVar.b(uri == null ? null : uri.toASCIIString());
        }
    };
    public static final ex L = a(URI.class, K);
    public static final ew<InetAddress> M = new ew<InetAddress>() { // from class: com.google.obf.gb.16
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InetAddress read(ge geVar) throws IOException {
            if (geVar.f() != gf.NULL) {
                return InetAddress.getByName(geVar.h());
            }
            geVar.j();
            return null;
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, InetAddress inetAddress) throws IOException {
            ggVar.b(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    };
    public static final ex N = b(InetAddress.class, M);
    public static final ew<UUID> O = new ew<UUID>() { // from class: com.google.obf.gb.17
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UUID read(ge geVar) throws IOException {
            if (geVar.f() != gf.NULL) {
                return UUID.fromString(geVar.h());
            }
            geVar.j();
            return null;
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, UUID uuid) throws IOException {
            ggVar.b(uuid == null ? null : uuid.toString());
        }
    };
    public static final ex P = a(UUID.class, O);
    public static final ew<Currency> Q = new ew<Currency>() { // from class: com.google.obf.gb.18
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Currency read(ge geVar) throws IOException {
            return Currency.getInstance(geVar.h());
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, Currency currency) throws IOException {
            ggVar.b(currency.getCurrencyCode());
        }
    }.nullSafe();
    public static final ex R = a(Currency.class, Q);
    public static final ex S = new ex() { // from class: com.google.obf.gb.19
        @Override // com.google.obf.ex
        public <T> ew<T> a(eg egVar, gd<T> gdVar) {
            if (gdVar.a() != Timestamp.class) {
                return null;
            }
            final ew<T> ewVarA = egVar.a((Class) Date.class);
            return (ew<T>) new ew<Timestamp>() { // from class: com.google.obf.gb.19.1
                @Override // com.google.obf.ew
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Timestamp read(ge geVar) throws IOException {
                    Date date = (Date) ewVarA.read(geVar);
                    if (date != null) {
                        return new Timestamp(date.getTime());
                    }
                    return null;
                }

                @Override // com.google.obf.ew
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void write(gg ggVar, Timestamp timestamp) throws IOException {
                    ewVarA.write(ggVar, timestamp);
                }
            };
        }
    };
    public static final ew<Calendar> T = new ew<Calendar>() { // from class: com.google.obf.gb.20
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Calendar read(ge geVar) throws IOException {
            if (geVar.f() == gf.NULL) {
                geVar.j();
                return null;
            }
            geVar.c();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (geVar.f() != gf.END_OBJECT) {
                String strG = geVar.g();
                int iM = geVar.m();
                if ("year".equals(strG)) {
                    i7 = iM;
                } else if (com.appnext.base.b.c.js.equals(strG)) {
                    i6 = iM;
                } else if ("dayOfMonth".equals(strG)) {
                    i5 = iM;
                } else if ("hourOfDay".equals(strG)) {
                    i4 = iM;
                } else if (com.appnext.base.b.c.jp.equals(strG)) {
                    i3 = iM;
                } else if (com.appnext.base.b.c.jo.equals(strG)) {
                    i2 = iM;
                }
            }
            geVar.d();
            return new GregorianCalendar(i7, i6, i5, i4, i3, i2);
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, Calendar calendar) throws IOException {
            if (calendar == null) {
                ggVar.f();
                return;
            }
            ggVar.d();
            ggVar.a("year");
            ggVar.a(calendar.get(1));
            ggVar.a(com.appnext.base.b.c.js);
            ggVar.a(calendar.get(2));
            ggVar.a("dayOfMonth");
            ggVar.a(calendar.get(5));
            ggVar.a("hourOfDay");
            ggVar.a(calendar.get(11));
            ggVar.a(com.appnext.base.b.c.jp);
            ggVar.a(calendar.get(12));
            ggVar.a(com.appnext.base.b.c.jo);
            ggVar.a(calendar.get(13));
            ggVar.e();
        }
    };
    public static final ex U = b(Calendar.class, GregorianCalendar.class, T);
    public static final ew<Locale> V = new ew<Locale>() { // from class: com.google.obf.gb.21
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Locale read(ge geVar) throws IOException {
            if (geVar.f() == gf.NULL) {
                geVar.j();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(geVar.h(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, Locale locale) throws IOException {
            ggVar.b(locale == null ? null : locale.toString());
        }
    };
    public static final ex W = a(Locale.class, V);
    public static final ew<em> X = new ew<em>() { // from class: com.google.obf.gb.22
        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public em read(ge geVar) throws IOException {
            switch (AnonymousClass30.a[geVar.f().ordinal()]) {
                case 1:
                    return new er(new fi(geVar.h()));
                case 2:
                    return new er(Boolean.valueOf(geVar.i()));
                case 3:
                    return new er(geVar.h());
                case 4:
                    geVar.j();
                    return eo.a;
                case 5:
                    ej ejVar = new ej();
                    geVar.a();
                    while (geVar.e()) {
                        ejVar.a(read(geVar));
                    }
                    geVar.b();
                    return ejVar;
                case 6:
                    ep epVar = new ep();
                    geVar.c();
                    while (geVar.e()) {
                        epVar.a(geVar.g(), read(geVar));
                    }
                    geVar.d();
                    return epVar;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, em emVar) throws IOException {
            if (emVar == null || emVar.j()) {
                ggVar.f();
                return;
            }
            if (emVar.i()) {
                er erVarM = emVar.m();
                if (erVarM.p()) {
                    ggVar.a(erVarM.a());
                    return;
                } else if (erVarM.o()) {
                    ggVar.a(erVarM.f());
                    return;
                } else {
                    ggVar.b(erVarM.b());
                    return;
                }
            }
            if (emVar.g()) {
                ggVar.b();
                Iterator<em> it = emVar.l().iterator();
                while (it.hasNext()) {
                    write(ggVar, it.next());
                }
                ggVar.c();
                return;
            }
            if (emVar.h()) {
                ggVar.d();
                for (Map.Entry<String, em> entry : emVar.k().o()) {
                    ggVar.a(entry.getKey());
                    write(ggVar, entry.getValue());
                }
                ggVar.e();
                return;
            }
            throw new IllegalArgumentException("Couldn't write " + emVar.getClass());
        }
    };
    public static final ex Y = b(em.class, X);
    public static final ex Z = new ex() { // from class: com.google.obf.gb.24
        @Override // com.google.obf.ex
        public <T> ew<T> a(eg egVar, gd<T> gdVar) {
            Class<? super T> clsA = gdVar.a();
            if (!Enum.class.isAssignableFrom(clsA) || clsA == Enum.class) {
                return null;
            }
            if (!clsA.isEnum()) {
                clsA = clsA.getSuperclass();
            }
            return new a(clsA);
        }
    };

    public static <TT> ex a(final gd<TT> gdVar, final ew<TT> ewVar) {
        return new ex() { // from class: com.google.obf.gb.25
            @Override // com.google.obf.ex
            public <T> ew<T> a(eg egVar, gd<T> gdVar2) {
                if (gdVar2.equals(gdVar)) {
                    return ewVar;
                }
                return null;
            }
        };
    }

    public static <TT> ex a(final Class<TT> cls, final ew<TT> ewVar) {
        return new ex() { // from class: com.google.obf.gb.26
            @Override // com.google.obf.ex
            public <T> ew<T> a(eg egVar, gd<T> gdVar) {
                if (gdVar.a() == cls) {
                    return ewVar;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + ",adapter=" + ewVar + Constants.RequestParameters.RIGHT_BRACKETS;
            }
        };
    }

    public static <TT> ex a(final Class<TT> cls, final Class<TT> cls2, final ew<? super TT> ewVar) {
        return new ex() { // from class: com.google.obf.gb.27
            @Override // com.google.obf.ex
            public <T> ew<T> a(eg egVar, gd<T> gdVar) {
                Class<? super T> clsA = gdVar.a();
                if (clsA == cls || clsA == cls2) {
                    return ewVar;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls2.getName() + "+" + cls.getName() + ",adapter=" + ewVar + Constants.RequestParameters.RIGHT_BRACKETS;
            }
        };
    }

    public static <TT> ex b(final Class<TT> cls, final Class<? extends TT> cls2, final ew<? super TT> ewVar) {
        return new ex() { // from class: com.google.obf.gb.28
            @Override // com.google.obf.ex
            public <T> ew<T> a(eg egVar, gd<T> gdVar) {
                Class<? super T> clsA = gdVar.a();
                if (clsA == cls || clsA == cls2) {
                    return ewVar;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + "+" + cls2.getName() + ",adapter=" + ewVar + Constants.RequestParameters.RIGHT_BRACKETS;
            }
        };
    }

    public static <T1> ex b(final Class<T1> cls, final ew<T1> ewVar) {
        return new ex() { // from class: com.google.obf.gb.29
            @Override // com.google.obf.ex
            public <T2> ew<T2> a(eg egVar, gd<T2> gdVar) {
                final Class<? super T2> clsA = gdVar.a();
                if (cls.isAssignableFrom(clsA)) {
                    return (ew<T2>) new ew<T1>() { // from class: com.google.obf.gb.29.1
                        @Override // com.google.obf.ew
                        public void write(gg ggVar, T1 t1) throws IOException {
                            ewVar.write(ggVar, t1);
                        }

                        @Override // com.google.obf.ew
                        public T1 read(ge geVar) throws IOException {
                            T1 t1 = (T1) ewVar.read(geVar);
                            if (t1 != null && !clsA.isInstance(t1)) {
                                throw new eu("Expected a " + clsA.getName() + " but was " + t1.getClass().getName());
                            }
                            return t1;
                        }
                    };
                }
                return null;
            }

            public String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + ewVar + Constants.RequestParameters.RIGHT_BRACKETS;
            }
        };
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes.dex */
    private static final class a<T extends Enum<T>> extends ew<T> {
        private final Map<String, T> a = new HashMap();
        private final Map<T, String> b = new HashMap();

        public a(Class<T> cls) {
            try {
                for (T t : cls.getEnumConstants()) {
                    String strName = t.name();
                    fa faVar = (fa) cls.getField(strName).getAnnotation(fa.class);
                    if (faVar != null) {
                        strName = faVar.a();
                        String[] strArrB = faVar.b();
                        for (String str : strArrB) {
                            this.a.put(str, t);
                        }
                    }
                    String str2 = strName;
                    this.a.put(str2, t);
                    this.b.put(t, str2);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError(e);
            }
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public T read(ge geVar) throws IOException {
            if (geVar.f() != gf.NULL) {
                return this.a.get(geVar.h());
            }
            geVar.j();
            return null;
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, T t) throws IOException {
            ggVar.b(t == null ? null : this.b.get(t));
        }
    }
}
