package tv.superawesome.lib.samodelspace.referral;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;
import tv.superawesome.lib.sajsonparser.SABaseObject;
import tv.superawesome.lib.sajsonparser.SAJsonParser;
import tv.superawesome.lib.sautils.SAUtils;

/* JADX INFO: loaded from: classes5.dex */
public class SAReferral extends SABaseObject implements Parcelable {
    private static final int CPI_DEF_VAL = -1;
    public static final Parcelable.Creator<SAReferral> CREATOR = null;
    public int campaignId;
    public int configuration;
    public int creativeId;
    public int lineItemId;
    public int placementId;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/samodelspace/referral/SAReferral;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/samodelspace/referral/SAReferral;-><clinit>()V");
            safedk_SAReferral_clinit_19cc3b54e274e9c1251dfde69186135a();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/samodelspace/referral/SAReferral;-><clinit>()V");
        }
    }

    public SAReferral() {
        this.configuration = -1;
        this.campaignId = -1;
        this.lineItemId = -1;
        this.creativeId = -1;
        this.placementId = -1;
    }

    public SAReferral(int configuration, int campaignId, int lineItemId, int creativeId, int placementId) {
        this.configuration = -1;
        this.campaignId = -1;
        this.lineItemId = -1;
        this.creativeId = -1;
        this.placementId = -1;
        this.configuration = configuration;
        this.campaignId = campaignId;
        this.lineItemId = lineItemId;
        this.creativeId = creativeId;
        this.placementId = placementId;
    }

    public SAReferral(String json) {
        this.configuration = -1;
        this.campaignId = -1;
        this.lineItemId = -1;
        this.creativeId = -1;
        this.placementId = -1;
        JSONObject jsonObject = SAJsonParser.newObject(json);
        readFromJson(jsonObject);
    }

    public SAReferral(JSONObject jsonObject) {
        this.configuration = -1;
        this.campaignId = -1;
        this.lineItemId = -1;
        this.creativeId = -1;
        this.placementId = -1;
        readFromJson(jsonObject);
    }

    protected SAReferral(Parcel in) {
        this.configuration = -1;
        this.campaignId = -1;
        this.lineItemId = -1;
        this.creativeId = -1;
        this.placementId = -1;
        this.configuration = in.readInt();
        this.campaignId = in.readInt();
        this.lineItemId = in.readInt();
        this.creativeId = in.readInt();
        this.placementId = in.readInt();
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public boolean isValid() {
        return this.placementId > -1 && this.campaignId > -1 && this.lineItemId > -1 && this.creativeId > -1;
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public void readFromJson(JSONObject jsonObject) {
        this.configuration = SAJsonParser.getInt(jsonObject, "utm_source", this.configuration);
        this.campaignId = SAJsonParser.getInt(jsonObject, "utm_campaign", this.campaignId);
        this.lineItemId = SAJsonParser.getInt(jsonObject, "utm_term", this.lineItemId);
        this.creativeId = SAJsonParser.getInt(jsonObject, "utm_content", this.creativeId);
        this.placementId = SAJsonParser.getInt(jsonObject, "utm_medium", this.placementId);
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public JSONObject writeToJson() {
        return SAJsonParser.newObject("utm_source", Integer.valueOf(this.configuration), "utm_campaign", Integer.valueOf(this.campaignId), "utm_term", Integer.valueOf(this.lineItemId), "utm_content", Integer.valueOf(this.creativeId), "utm_medium", Integer.valueOf(this.placementId));
    }

    public String writeToReferralQuery() {
        return SAUtils.formGetQueryFromDict(writeToJson()).replace(Constants.RequestParameters.AMPERSAND, "%26").replace(Constants.RequestParameters.EQUAL, "%3D");
    }

    static void safedk_SAReferral_clinit_19cc3b54e274e9c1251dfde69186135a() {
        CREATOR = new Parcelable.Creator<SAReferral>() { // from class: tv.superawesome.lib.samodelspace.referral.SAReferral.1
            @Override // android.os.Parcelable.Creator
            public SAReferral createFromParcel(Parcel in) {
                return new SAReferral(in);
            }

            @Override // android.os.Parcelable.Creator
            public SAReferral[] newArray(int size) {
                return new SAReferral[size];
            }
        };
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.configuration);
        dest.writeInt(this.campaignId);
        dest.writeInt(this.lineItemId);
        dest.writeInt(this.creativeId);
        dest.writeInt(this.placementId);
    }
}
