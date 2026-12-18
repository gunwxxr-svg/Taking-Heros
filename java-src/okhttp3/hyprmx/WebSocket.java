package okhttp3.hyprmx;

import javax.annotation.Nullable;
import okio.hyprmx.ByteString;

/* JADX INFO: loaded from: classes.dex */
public interface WebSocket {

    /* JADX INFO: loaded from: classes4.dex */
    public interface Factory {
        WebSocket newWebSocket(Request request, WebSocketListener webSocketListener);
    }

    void cancel();

    boolean close(int i, @Nullable String str);

    long queueSize();

    Request request();

    boolean send(String str);

    boolean send(ByteString byteString);
}
