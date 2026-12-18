package tv.superawesome.lib.saevents.events;

import android.content.Context;
import com.ironsource.mediationsdk.utils.GeneralPropertiesWorker;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.warren.ui.VungleActivity;
import java.util.concurrent.Executor;
import org.json.JSONObject;
import tv.superawesome.lib.sajsonparser.SAJsonParser;
import tv.superawesome.lib.samodelspace.saad.SAAd;
import tv.superawesome.lib.samodelspace.saad.SACreativeFormat;
import tv.superawesome.lib.sasession.session.ISASession;

/* JADX INFO: loaded from: classes2.dex */
public class SAClickEvent extends SAServerEvent {
    public SAClickEvent(Context context, SAAd ad, ISASession session) {
        super(context, ad, session);
    }

    public SAClickEvent(Context context, SAAd ad, ISASession session, Executor executor, int timeout, boolean isDebug) {
        super(context, ad, session, executor, timeout, isDebug);
    }

    @Override // tv.superawesome.lib.saevents.events.SAServerEvent
    public String getEndpoint() {
        if (this.ad == null || this.ad.creative == null) {
            return "";
        }
        return this.ad.creative.format == SACreativeFormat.video ? "/video/click" : "/click";
    }

    @Override // tv.superawesome.lib.saevents.events.SAServerEvent
    public JSONObject getQuery() {
        try {
            return SAJsonParser.newObject(VungleActivity.PLACEMENT_EXTRA, Integer.valueOf(this.ad.placementId), TJAdUnitConstants.String.BUNDLE, this.session.getPackageName(), "creative", Integer.valueOf(this.ad.creative.id), "line_item", Integer.valueOf(this.ad.lineItemId), "ct", Integer.valueOf(this.session.getConnectionType().ordinal()), GeneralPropertiesWorker.SDK_VERSION, this.session.getVersion(), "rnd", Integer.valueOf(this.session.getCachebuster()));
        } catch (Exception e) {
            return new JSONObject();
        }
    }
}
