package iqzone;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: LogEventRequest.java */
/* JADX INFO: loaded from: classes5.dex */
public class d extends iqzone.b {
    private final List<b> a;
    private final String b;
    private final String c;

    public d(String currentVersion, List<b> events, String applicationID, int devicePlatformID, String clientVersion, String deviceID, String requestVersion) {
        super(applicationID, devicePlatformID, clientVersion, deviceID);
        this.a = new ArrayList();
        if (events == null) {
            throw new NullPointerException("<LogEventRequest><1>, Events cannot be null");
        }
        if (events.contains(null)) {
            throw new NullPointerException("<LogEventRequest><2>, Events cannot contain null");
        }
        this.b = currentVersion;
        this.a.addAll(events);
        this.c = requestVersion;
    }

    public String e() {
        return this.c;
    }

    public List<b> f() {
        return new ArrayList(this.a);
    }

    public String g() {
        return this.b;
    }

    /* JADX INFO: compiled from: LogEventRequest.java */
    /* JADX INFO: loaded from: classes3.dex */
    public static class b implements Serializable {
        private static final long serialVersionUID = 7823735927107912282L;
        private final List<a> a = new ArrayList();
        private final int b;
        private final String c;
        private final int d;
        private String e;
        private int f;

        public b(List<a> em, int s, String d, int t, String cv, int pi) {
            this.e = cv;
            this.f = pi;
            this.b = s;
            this.c = d;
            this.d = t;
            if (em == null) {
                throw new NullPointerException("<LogEventRequest><3>, Events cannot be null");
            }
            if (em.contains(null)) {
                throw new NullPointerException("<LogEventRequest><4>, Events cannot contain null");
            }
            this.a.addAll(em);
        }

        public int a() {
            return this.b;
        }

        public String b() {
            return this.c;
        }

        public int c() {
            return this.d;
        }

        public List<a> d() {
            return new ArrayList(this.a);
        }

        public String e() {
            return this.e;
        }

        public int f() {
            return this.f;
        }
    }

    /* JADX INFO: compiled from: LogEventRequest.java */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a implements Serializable {
        private static final long serialVersionUID = -7005991155640609510L;
        private final String a;
        private final String b;

        public a(String n, String v) {
            this.a = n;
            this.b = v;
        }

        public String a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }
    }
}
