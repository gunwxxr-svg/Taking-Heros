package o7.org.nexage.sourcekit;

/* JADX INFO: loaded from: classes4.dex */
public class VideoType {
    public static final int TYPE_ALL = 0;
    public static final int TYPE_ONLY_VAST = 1;
    public static final int TYPE_ONLY_VPAID = 2;
    private int videoTypeSetup;

    public VideoType(int videoTypeSetup) {
        this.videoTypeSetup = videoTypeSetup;
    }

    public void setVideoTypeSetup(int videoTypeSetup) {
        this.videoTypeSetup = videoTypeSetup;
    }

    public boolean vpaidRestricted() {
        return this.videoTypeSetup == 1;
    }

    public boolean vastRestricted() {
        return this.videoTypeSetup == 2;
    }
}
