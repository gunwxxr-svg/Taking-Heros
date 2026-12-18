package tv.superawesome.lib.saevents.events;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class SAURLEvent extends SAServerEvent {
    protected String vastUrl;

    public SAURLEvent(Context context, String vastUrl) {
        this(context, vastUrl, Executors.newSingleThreadExecutor(), 15000, false);
    }

    public SAURLEvent(Context context, String vastUrl, Executor executor, int timeout, boolean isDebug) {
        super(context, null, null, executor, timeout, isDebug);
        this.vastUrl = null;
        this.vastUrl = vastUrl;
    }

    @Override // tv.superawesome.lib.saevents.events.SAServerEvent
    public String getUrl() {
        return this.vastUrl;
    }

    @Override // tv.superawesome.lib.saevents.events.SAServerEvent
    public String getEndpoint() {
        return "";
    }
}
