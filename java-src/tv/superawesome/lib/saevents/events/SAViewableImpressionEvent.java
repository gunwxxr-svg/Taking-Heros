package tv.superawesome.lib.saevents.events;

import android.content.Context;
import com.ironsource.mediationsdk.utils.GeneralPropertiesWorker;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.warren.ui.VungleActivity;
import java.util.concurrent.Executor;
import org.json.JSONObject;
import tv.superawesome.lib.sajsonparser.SAJsonParser;
import tv.superawesome.lib.samodelspace.saad.SAAd;
import tv.superawesome.lib.sasession.session.ISASession;
import tv.superawesome.lib.sautils.SAUtils;

/* JADX INFO: loaded from: classes3.dex */
public class SAViewableImpressionEvent extends SAServerEvent {
    public SAViewableImpressionEvent(Context context, SAAd ad, ISASession session) {
        super(context, ad, session);
    }

    public SAViewableImpressionEvent(Context context, SAAd ad, ISASession session, Executor executor, int timeout, boolean isDebug) {
        super(context, ad, session, executor, timeout, isDebug);
    }

    @Override // tv.superawesome.lib.saevents.events.SAServerEvent
    public String getEndpoint() {
        return "/event";
    }

    @Override // tv.superawesome.lib.saevents.events.SAServerEvent
    public JSONObject getQuery() {
        try {
            return SAJsonParser.newObject(GeneralPropertiesWorker.SDK_VERSION, this.session.getVersion(), "ct", Integer.valueOf(this.session.getConnectionType().ordinal()), TJAdUnitConstants.String.BUNDLE, this.session.getPackageName(), "rnd", Integer.valueOf(this.session.getCachebuster()), "data", SAUtils.encodeDictAsJsonDict(SAJsonParser.newObject(VungleActivity.PLACEMENT_EXTRA, Integer.valueOf(this.ad.placementId), "line_item", Integer.valueOf(this.ad.lineItemId), "creative", Integer.valueOf(this.ad.creative.id), "type", "viewable_impression")));
        } catch (Exception e) {
            return new JSONObject();
        }
    }
}
