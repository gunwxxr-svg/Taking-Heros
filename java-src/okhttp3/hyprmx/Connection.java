package okhttp3.hyprmx;

import java.net.Socket;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface Connection {
    @Nullable
    Handshake handshake();

    Protocol protocol();

    Route route();

    Socket socket();
}
