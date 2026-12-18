package iqzone;

/* JADX INFO: compiled from: PostitialConfigurationRequest.java */
/* JADX INFO: loaded from: classes5.dex */
public class e extends b {
    private final String a;

    public e(String applicationID, int devicePlatformID, String clientVersion, String deviceID, String requestVersion) {
        super(applicationID, devicePlatformID, clientVersion, deviceID);
        this.a = requestVersion;
    }

    public String e() {
        return this.a;
    }
}
