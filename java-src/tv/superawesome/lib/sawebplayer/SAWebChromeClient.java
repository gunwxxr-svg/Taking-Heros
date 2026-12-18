package tv.superawesome.lib.sawebplayer;

import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;

/* JADX INFO: loaded from: classes4.dex */
class SAWebChromeClient extends WebChromeClient {
    private Listener listener;

    interface Listener {
        boolean onConsoleMessage(String str);
    }

    SAWebChromeClient(Listener listener) {
        this.listener = listener;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        return this.listener.onConsoleMessage(consoleMessage.message());
    }

    void setListener(Listener listener) {
        this.listener = listener;
    }
}
