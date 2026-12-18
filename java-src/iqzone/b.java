package iqzone;

/* JADX INFO: compiled from: GeneralRequest.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    private final String a;
    private final int b;
    private final String c;
    private final String d;

    public b(String applicationID, int devicePlatformID, String clientVersion, String deviceID) {
        if (applicationID == null) {
            throw new NullPointerException("<GeneralRequest><1>, S cannot be null");
        }
        this.a = applicationID;
        this.b = devicePlatformID;
        this.c = clientVersion;
        this.d = deviceID;
    }

    public String a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }
}
