package okhttp3;

import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public interface WebSocket {

    /* JADX INFO: loaded from: classes3.dex */
    public interface Factory {
        WebSocket newWebSocket(Request request, WebSocketListener webSocketListener);
    }

    void cancel();

    boolean close(int i, String str);

    long queueSize();

    Request request();

    boolean send(String str);

    boolean send(ByteString byteString);
}
