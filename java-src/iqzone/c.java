package iqzone;

/* JADX INFO: compiled from: LogErrorRequest.java */
/* JADX INFO: loaded from: classes5.dex */
public class c extends b {
    private final String a;
    private final String b;
    private final int c;
    private final String d;
    private final String e;

    public c(String currentVersion, String applicationID, int devicePlatformID, String clientVersion, String deviceID, String message, int logLevel, String stackTrace, String requestVersion) {
        super(applicationID, devicePlatformID, clientVersion, deviceID);
        this.a = currentVersion;
        this.b = message;
        this.c = logLevel;
        this.d = stackTrace;
        this.e = requestVersion;
    }

    public String e() {
        return this.e;
    }

    public String f() {
        return this.a;
    }

    public String g() {
        return this.b;
    }

    public int h() {
        return this.c;
    }

    public String i() {
        return this.d;
    }
}
