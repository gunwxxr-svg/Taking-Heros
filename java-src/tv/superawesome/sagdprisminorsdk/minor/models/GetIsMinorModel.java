package tv.superawesome.sagdprisminorsdk.minor.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;
import tv.superawesome.lib.sajsonparser.SABaseObject;
import tv.superawesome.lib.sajsonparser.SAJsonParser;

/* JADX INFO: loaded from: classes2.dex */
public class GetIsMinorModel extends SABaseObject implements Parcelable {
    public static final Parcelable.Creator<GetIsMinorModel> CREATOR = null;
    public int age;
    public int consentAgeForCountry;
    public String country;
    public boolean isMinor;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sagdprisminorsdk/minor/models/GetIsMinorModel;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sagdprisminorsdk/minor/models/GetIsMinorModel;-><clinit>()V");
            safedk_GetIsMinorModel_clinit_b095bfc0e1b0b78b1b2c6de92dc8eb28();
            startTimeStats.stopMeasure("Ltv/superawesome/sagdprisminorsdk/minor/models/GetIsMinorModel;-><clinit>()V");
        }
    }

    protected GetIsMinorModel(Parcel in) {
        this.country = in.readString();
        this.consentAgeForCountry = in.readInt();
        this.age = in.readInt();
        this.isMinor = in.readByte() != 0;
    }

    public GetIsMinorModel() {
    }

    public GetIsMinorModel(String json) {
        JSONObject jsonObject = SAJsonParser.newObject(json);
        readFromJson(jsonObject);
    }

    static void safedk_GetIsMinorModel_clinit_b095bfc0e1b0b78b1b2c6de92dc8eb28() {
        CREATOR = new Parcelable.Creator<GetIsMinorModel>() { // from class: tv.superawesome.sagdprisminorsdk.minor.models.GetIsMinorModel.1
            @Override // android.os.Parcelable.Creator
            public GetIsMinorModel createFromParcel(Parcel in) {
                return new GetIsMinorModel(in);
            }

            @Override // android.os.Parcelable.Creator
            public GetIsMinorModel[] newArray(int size) {
                return new GetIsMinorModel[size];
            }
        };
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.country);
        dest.writeInt(this.consentAgeForCountry);
        dest.writeInt(this.age);
        dest.writeByte((byte) (this.isMinor ? 1 : 0));
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public void readFromJson(JSONObject jsonObject) {
        this.country = SAJsonParser.getString(jsonObject, "country");
        this.consentAgeForCountry = SAJsonParser.getInt(jsonObject, "consentAgeForCountry");
        this.age = SAJsonParser.getInt(jsonObject, IronSourceSegment.AGE);
        this.isMinor = SAJsonParser.getBoolean(jsonObject, "isMinor");
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public JSONObject writeToJson() {
        return SAJsonParser.newObject("country", this.country, "consentAgeForCountry", Integer.valueOf(this.consentAgeForCountry), IronSourceSegment.AGE, Integer.valueOf(this.age), "isMinor", Boolean.valueOf(this.isMinor));
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public boolean isValid() {
        return true;
    }

    public String getCountry() {
        return this.country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getConsentAgeForCountry() {
        return this.consentAgeForCountry;
    }

    public void setConsentAgeForCountry(int consentAgeForCountry) {
        this.consentAgeForCountry = consentAgeForCountry;
    }

    public boolean isMinor() {
        return this.isMinor;
    }

    public void setMinor(boolean minor) {
        this.isMinor = minor;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
