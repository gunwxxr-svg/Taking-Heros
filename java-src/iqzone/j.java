package iqzone;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: PostitialConfigurationResponse.java */
/* JADX INFO: loaded from: classes5.dex */
public class j extends g {
    private final String a;
    private final int b;
    private final int c;
    private final boolean d;
    private final Set<fq> e;
    private final boolean f;
    private final String g;
    private final String h;
    private final String i;
    private boolean j;

    public j(String configVersion, int maxAdsPerDay, int interval, boolean enabled, String s, String m, String i, Set<fq> terminationTypes, boolean eventsDisabled, String assets, String homeScreens, boolean kitkatRMEnable) {
        super(s, m, i);
        this.e = new HashSet();
        this.i = null;
        if (configVersion == null) {
            throw new NullPointerException("<PostitialconfigurationResponse><1>, PCFV cannot be null");
        }
        this.j = kitkatRMEnable;
        this.b = maxAdsPerDay;
        this.c = interval;
        this.d = enabled;
        this.a = configVersion;
        this.e.addAll(terminationTypes);
        this.f = eventsDisabled;
        this.g = assets;
        this.h = homeScreens;
    }

    public String b() {
        return this.i;
    }

    public j(String cf) {
        super("", "", "");
        this.e = new HashSet();
        this.i = cf;
        this.j = false;
        this.b = 0;
        this.c = 0;
        this.d = false;
        this.a = "";
        this.f = false;
        this.g = "";
        this.h = "";
    }

    public String c() {
        return this.g;
    }

    public String d() {
        return this.h;
    }

    public String e() {
        return this.a;
    }

    public boolean f() {
        return this.f;
    }

    public int g() {
        return this.b;
    }

    public int h() {
        return this.c;
    }

    public boolean i() {
        return this.d;
    }

    public boolean j() {
        return this.j;
    }

    public Set<fq> k() {
        return new HashSet(this.e);
    }
}
