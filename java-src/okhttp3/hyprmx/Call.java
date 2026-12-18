package okhttp3.hyprmx;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface Call extends Cloneable {

    /* JADX INFO: loaded from: classes2.dex */
    public interface Factory {
        Call newCall(Request request);
    }

    void cancel();

    /* JADX INFO: renamed from: clone */
    Call mo2011clone();

    void enqueue(Callback callback);

    Response execute() throws IOException;

    boolean isCanceled();

    boolean isExecuted();

    Request request();
}
