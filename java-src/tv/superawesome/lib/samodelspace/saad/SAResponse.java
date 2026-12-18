package tv.superawesome.lib.samodelspace.saad;

import android.os.Parcel;
import android.os.Parcelable;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.superawesome.lib.sajsonparser.SABaseObject;
import tv.superawesome.lib.sajsonparser.SAJsonParser;
import tv.superawesome.lib.sajsonparser.SAJsonToList;
import tv.superawesome.lib.sajsonparser.SAListToJson;

/* JADX INFO: loaded from: classes2.dex */
public class SAResponse extends SABaseObject implements Parcelable {
    public static final Parcelable.Creator<SAResponse> CREATOR = null;
    public List<SAAd> ads;
    public SACreativeFormat format;
    public int placementId;
    public int status;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/samodelspace/saad/SAResponse;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/samodelspace/saad/SAResponse;-><clinit>()V");
            safedk_SAResponse_clinit_41d631118d5f0bd1b2d00c44d3435e08();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/samodelspace/saad/SAResponse;-><clinit>()V");
        }
    }

    public SAResponse() {
        this.placementId = 0;
        this.status = 0;
        this.format = SACreativeFormat.invalid;
        this.ads = new ArrayList();
    }

    public SAResponse(String json) {
        this.placementId = 0;
        this.status = 0;
        this.format = SACreativeFormat.invalid;
        this.ads = new ArrayList();
        JSONObject jsonObject = SAJsonParser.newObject(json);
        readFromJson(jsonObject);
    }

    public SAResponse(JSONObject jsonObject) {
        this.placementId = 0;
        this.status = 0;
        this.format = SACreativeFormat.invalid;
        this.ads = new ArrayList();
        readFromJson(jsonObject);
    }

    protected SAResponse(Parcel in) {
        this.placementId = 0;
        this.status = 0;
        this.format = SACreativeFormat.invalid;
        this.ads = new ArrayList();
        this.status = in.readInt();
        this.ads = in.createTypedArrayList(SAAd.CREATOR);
        this.placementId = in.readInt();
        this.format = (SACreativeFormat) in.readParcelable(SACreativeFormat.class.getClassLoader());
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public boolean isValid() {
        boolean allAdsValid = true;
        for (SAAd ad : this.ads) {
            if (!ad.isValid()) {
                allAdsValid = false;
                break;
            }
        }
        return this.ads.size() >= 1 && allAdsValid;
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public void readFromJson(JSONObject jsonObject) {
        this.status = SAJsonParser.getInt(jsonObject, "status", this.status);
        this.placementId = SAJsonParser.getInt(jsonObject, "placementId", this.placementId);
        this.format = SACreativeFormat.fromValue(SAJsonParser.getInt(jsonObject, "format", this.format.ordinal()));
        JSONArray adsArray = SAJsonParser.getJsonArray(jsonObject, CampaignUnit.JSON_KEY_ADS, new JSONArray());
        this.ads = SAJsonParser.getListFromJsonArray(adsArray, new SAJsonToList<SAAd, JSONObject>() { // from class: tv.superawesome.lib.samodelspace.saad.SAResponse.1
            @Override // tv.superawesome.lib.sajsonparser.SAJsonToList
            public SAAd traverseItem(JSONObject jsonObject2) {
                return new SAAd(jsonObject2);
            }
        });
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public JSONObject writeToJson() {
        return SAJsonParser.newObject("status", Integer.valueOf(this.status), "placementId", Integer.valueOf(this.placementId), "format", Integer.valueOf(this.format.ordinal()), CampaignUnit.JSON_KEY_ADS, SAJsonParser.getJsonArrayFromList(this.ads, new SAListToJson<JSONObject, SAAd>() { // from class: tv.superawesome.lib.samodelspace.saad.SAResponse.2
            @Override // tv.superawesome.lib.sajsonparser.SAListToJson
            public JSONObject traverseItem(SAAd saAd) {
                return saAd.writeToJson();
            }
        }));
    }

    static void safedk_SAResponse_clinit_41d631118d5f0bd1b2d00c44d3435e08() {
        CREATOR = new Parcelable.Creator<SAResponse>() { // from class: tv.superawesome.lib.samodelspace.saad.SAResponse.3
            @Override // android.os.Parcelable.Creator
            public SAResponse createFromParcel(Parcel in) {
                return new SAResponse(in);
            }

            @Override // android.os.Parcelable.Creator
            public SAResponse[] newArray(int size) {
                return new SAResponse[size];
            }
        };
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.status);
        dest.writeInt(this.placementId);
        dest.writeTypedList(this.ads);
        dest.writeParcelable(this.format, flags);
    }
}
