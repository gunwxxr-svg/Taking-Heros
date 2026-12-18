package o7.org.nexage.sourcekit.mraid;

/* JADX INFO: loaded from: classes3.dex */
public interface MRAIDViewListener {
    void loadCancelled();

    void mraidViewClose(MRAIDView mRAIDView);

    void mraidViewExpand(MRAIDView mRAIDView);

    void mraidViewLoaded(MRAIDView mRAIDView, String str);

    boolean mraidViewResize(MRAIDView mRAIDView, int i, int i2, int i3, int i4);
}
