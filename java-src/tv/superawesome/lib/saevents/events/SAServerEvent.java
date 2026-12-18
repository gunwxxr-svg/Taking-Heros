package tv.superawesome.lib.saevents.events;

import android.content.Context;
import android.util.Log;
import com.smaato.soma.bannerutilities.constant.Values;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.json.JSONObject;
import tv.superawesome.lib.sajsonparser.SAJsonParser;
import tv.superawesome.lib.samodelspace.saad.SAAd;
import tv.superawesome.lib.sanetwork.request.SANetwork;
import tv.superawesome.lib.sanetwork.request.SANetworkInterface;
import tv.superawesome.lib.sasession.session.ISASession;
import tv.superawesome.lib.sautils.SAUtils;

/* JADX INFO: loaded from: classes.dex */
public class SAServerEvent {
    protected SAAd ad;
    protected Context context;
    private boolean isDebug;
    private SANetwork network;
    protected ISASession session;

    /* JADX INFO: loaded from: classes2.dex */
    public interface Listener {
        void didTriggerEvent(boolean z);
    }

    public SAServerEvent(Context context, SAAd ad, ISASession session) {
        this(context, ad, session, Executors.newSingleThreadExecutor(), 15000, false);
    }

    public SAServerEvent(Context context, SAAd ad, ISASession session, Executor executor, int timeout, boolean isDebug) {
        this.context = null;
        this.ad = null;
        this.session = null;
        this.network = null;
        this.isDebug = false;
        this.context = context;
        this.ad = ad;
        this.session = session;
        this.isDebug = isDebug;
        this.network = new SANetwork(executor, timeout);
    }

    public String getUrl() {
        try {
            return this.session.getBaseUrl();
        } catch (Exception e) {
            return null;
        }
    }

    public String getEndpoint() {
        return "";
    }

    public JSONObject getHeader() {
        return this.session != null ? SAJsonParser.newObject("Content-Type", "application/json", Values.USER_AGENT, this.session.getUserAgent()) : SAJsonParser.newObject("Content-Type", "application/json");
    }

    public JSONObject getQuery() {
        return new JSONObject();
    }

    public void triggerEvent(final Listener listener) {
        this.network.sendGET(getUrl() + getEndpoint(), getQuery(), getHeader(), new SANetworkInterface() { // from class: tv.superawesome.lib.saevents.events.SAServerEvent.1
            @Override // tv.superawesome.lib.sanetwork.request.SANetworkInterface
            public void saDidGetResponse(int status, String payload, boolean success) {
                if (!SAServerEvent.this.isDebug) {
                    String url = SAServerEvent.this.getUrl() + SAServerEvent.this.getEndpoint() + "?" + SAUtils.formGetQueryFromDict(SAServerEvent.this.getQuery());
                    Log.d("SuperAwesome", success + " | " + status + " | " + url);
                }
                if ((status == 200 || status == 302) && success) {
                    if (listener != null) {
                        listener.didTriggerEvent(true);
                    }
                } else if (listener != null) {
                    listener.didTriggerEvent(false);
                }
            }
        });
    }
}
