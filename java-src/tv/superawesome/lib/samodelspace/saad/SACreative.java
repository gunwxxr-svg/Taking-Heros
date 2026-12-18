package tv.superawesome.lib.samodelspace.saad;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import tv.superawesome.lib.sajsonparser.SABaseObject;
import tv.superawesome.lib.sajsonparser.SAJsonParser;
import tv.superawesome.lib.sajsonparser.SAJsonToList;
import tv.superawesome.lib.sajsonparser.SAListToJson;
import tv.superawesome.lib.samodelspace.referral.SAReferral;

/* JADX INFO: loaded from: classes2.dex */
public class SACreative extends SABaseObject implements Parcelable {
    public static final Parcelable.Creator<SACreative> CREATOR = null;
    public boolean approved;
    public boolean bumper;
    public String bundle;
    public String clickCounterUrl;
    public String clickUrl;
    public int cpm;
    public SADetails details;
    public SACreativeFormat format;
    public int id;
    public String impressionUrl;
    public String installUrl;
    public boolean live;
    public String name;
    public List<String> osTarget;
    public String payload;
    public SAReferral referral;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/samodelspace/saad/SACreative;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/samodelspace/saad/SACreative;-><clinit>()V");
            safedk_SACreative_clinit_4e6787b4d8d04e94e4e326e3d37937f8();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/samodelspace/saad/SACreative;-><clinit>()V");
        }
    }

    public SACreative() {
        this.id = 0;
        this.name = null;
        this.cpm = 0;
        this.format = SACreativeFormat.invalid;
        this.live = true;
        this.approved = true;
        this.bumper = false;
        this.payload = null;
        this.clickUrl = null;
        this.clickCounterUrl = null;
        this.impressionUrl = null;
        this.installUrl = null;
        this.osTarget = new ArrayList();
        this.bundle = null;
        this.referral = new SAReferral();
        this.details = new SADetails();
    }

    public SACreative(String json) {
        this.id = 0;
        this.name = null;
        this.cpm = 0;
        this.format = SACreativeFormat.invalid;
        this.live = true;
        this.approved = true;
        this.bumper = false;
        this.payload = null;
        this.clickUrl = null;
        this.clickCounterUrl = null;
        this.impressionUrl = null;
        this.installUrl = null;
        this.osTarget = new ArrayList();
        this.bundle = null;
        this.referral = new SAReferral();
        this.details = new SADetails();
        JSONObject jsonObject = SAJsonParser.newObject(json);
        readFromJson(jsonObject);
    }

    public SACreative(JSONObject jsonObject) {
        this.id = 0;
        this.name = null;
        this.cpm = 0;
        this.format = SACreativeFormat.invalid;
        this.live = true;
        this.approved = true;
        this.bumper = false;
        this.payload = null;
        this.clickUrl = null;
        this.clickCounterUrl = null;
        this.impressionUrl = null;
        this.installUrl = null;
        this.osTarget = new ArrayList();
        this.bundle = null;
        this.referral = new SAReferral();
        this.details = new SADetails();
        readFromJson(jsonObject);
    }

    protected SACreative(Parcel in) {
        this.id = 0;
        this.name = null;
        this.cpm = 0;
        this.format = SACreativeFormat.invalid;
        this.live = true;
        this.approved = true;
        this.bumper = false;
        this.payload = null;
        this.clickUrl = null;
        this.clickCounterUrl = null;
        this.impressionUrl = null;
        this.installUrl = null;
        this.osTarget = new ArrayList();
        this.bundle = null;
        this.referral = new SAReferral();
        this.details = new SADetails();
        this.id = in.readInt();
        this.name = in.readString();
        this.cpm = in.readInt();
        this.format = (SACreativeFormat) in.readParcelable(SACreativeFormat.class.getClassLoader());
        this.live = in.readByte() != 0;
        this.approved = in.readByte() != 0;
        this.bumper = in.readByte() != 0;
        this.payload = in.readString();
        this.clickUrl = in.readString();
        this.clickCounterUrl = in.readString();
        this.impressionUrl = in.readString();
        this.installUrl = in.readString();
        this.osTarget = in.createStringArrayList();
        this.bundle = in.readString();
        this.referral = (SAReferral) in.readParcelable(SAReferral.class.getClassLoader());
        this.details = (SADetails) in.readParcelable(SADetails.class.getClassLoader());
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public boolean isValid() {
        return true;
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public void readFromJson(JSONObject jsonObject) {
        this.id = SAJsonParser.getInt(jsonObject, "id", this.id);
        this.name = SAJsonParser.getString(jsonObject, "name", this.name);
        this.cpm = SAJsonParser.getInt(jsonObject, "cpm", this.cpm);
        String formatString = SAJsonParser.getString(jsonObject, "format", null);
        this.format = SACreativeFormat.fromString(formatString);
        this.live = SAJsonParser.getBoolean(jsonObject, "live", this.live);
        this.approved = SAJsonParser.getBoolean(jsonObject, "approved", this.approved);
        this.bumper = SAJsonParser.getBoolean(jsonObject, "bumper", this.bumper);
        this.payload = SAJsonParser.getString(jsonObject, "customPayload", this.payload);
        this.clickUrl = SAJsonParser.getString(jsonObject, "click_url", this.clickUrl);
        if (this.clickUrl == null) {
            this.clickUrl = SAJsonParser.getString(jsonObject, BrandSafetyEvent.e);
        }
        this.impressionUrl = SAJsonParser.getString(jsonObject, CampaignEx.JSON_KEY_IMPRESSION_URL, this.impressionUrl);
        if (this.impressionUrl == null) {
            this.impressionUrl = SAJsonParser.getString(jsonObject, "impressionUrl");
        }
        this.installUrl = SAJsonParser.getString(jsonObject, "install_url", this.installUrl);
        if (this.installUrl == null) {
            this.installUrl = SAJsonParser.getString(jsonObject, "installUrl");
        }
        this.clickCounterUrl = SAJsonParser.getString(jsonObject, "clickCounterUrl", this.clickCounterUrl);
        this.bundle = SAJsonParser.getString(jsonObject, Constants.RequestParameters.PACKAGE_NAME, this.bundle);
        this.osTarget = SAJsonParser.getListFromJsonArray(jsonObject, "osTarget", new SAJsonToList<String, String>() { // from class: tv.superawesome.lib.samodelspace.saad.SACreative.1
            @Override // tv.superawesome.lib.sajsonparser.SAJsonToList
            public String traverseItem(String target) {
                return target;
            }
        });
        JSONObject detailsJson = SAJsonParser.getJsonObject(jsonObject, "details", new JSONObject());
        this.details = new SADetails(detailsJson);
        switch (AnonymousClass4.$SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[this.format.ordinal()]) {
            case 1:
                try {
                    URL url = new URL(this.details.image);
                    this.details.base = url.getProtocol() + "://" + url.getAuthority();
                } catch (MalformedURLException e) {
                }
                break;
            case 2:
                try {
                    URL url2 = new URL(this.details.url);
                    this.details.base = url2.getProtocol() + "://" + url2.getAuthority();
                } catch (MalformedURLException e2) {
                }
                break;
            case 3:
                this.details.base = "https://ads.superawesome.tv";
                break;
            case 4:
                try {
                    URL url3 = new URL(this.details.video);
                    this.details.base = url3.getProtocol() + "://" + url3.getAuthority();
                } catch (MalformedURLException e3) {
                }
                break;
        }
        JSONObject referralJson = SAJsonParser.getJsonObject(jsonObject, "referral", new JSONObject());
        this.referral = new SAReferral(referralJson);
    }

    /* JADX INFO: renamed from: tv.superawesome.lib.samodelspace.saad.SACreative$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat = null;

        static {
            Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/samodelspace/saad/SACreative$4;-><clinit>()V");
            if (DexBridge.isSDKEnabled("tv.superawesome")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/samodelspace/saad/SACreative$4;-><clinit>()V");
                safedk_SACreative$4_clinit_ef42fed8981ab8bc63f99df1af5d5910();
                startTimeStats.stopMeasure("Ltv/superawesome/lib/samodelspace/saad/SACreative$4;-><clinit>()V");
            }
        }

        static void safedk_SACreative$4_clinit_ef42fed8981ab8bc63f99df1af5d5910() {
            $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat = new int[SACreativeFormat.values().length];
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.image.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.rich.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.tag.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.video.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.appwall.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.invalid.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public JSONObject writeToJson() {
        return SAJsonParser.newObject("id", Integer.valueOf(this.id), "name", this.name, "cpm", Integer.valueOf(this.cpm), "format", this.format.toString(), "live", Boolean.valueOf(this.live), "approved", Boolean.valueOf(this.approved), "bumper", Boolean.valueOf(this.bumper), "customPayload", this.payload, "click_url", this.clickUrl, "clickCounterUrl", this.clickCounterUrl, CampaignEx.JSON_KEY_IMPRESSION_URL, this.impressionUrl, "installUrl", this.installUrl, "osTarget", SAJsonParser.getJsonArrayFromList(this.osTarget, new SAListToJson<String, String>() { // from class: tv.superawesome.lib.samodelspace.saad.SACreative.2
            @Override // tv.superawesome.lib.sajsonparser.SAListToJson
            public String traverseItem(String s) {
                return s;
            }
        }), Constants.RequestParameters.PACKAGE_NAME, this.bundle, "details", this.details.writeToJson(), "referral", this.referral.writeToJson());
    }

    static void safedk_SACreative_clinit_4e6787b4d8d04e94e4e326e3d37937f8() {
        CREATOR = new Parcelable.Creator<SACreative>() { // from class: tv.superawesome.lib.samodelspace.saad.SACreative.3
            @Override // android.os.Parcelable.Creator
            public SACreative createFromParcel(Parcel in) {
                return new SACreative(in);
            }

            @Override // android.os.Parcelable.Creator
            public SACreative[] newArray(int size) {
                return new SACreative[size];
            }
        };
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeString(this.name);
        dest.writeInt(this.cpm);
        dest.writeParcelable(this.format, flags);
        dest.writeByte((byte) (this.live ? 1 : 0));
        dest.writeByte((byte) (this.approved ? 1 : 0));
        dest.writeByte((byte) (this.bumper ? 1 : 0));
        dest.writeString(this.payload);
        dest.writeString(this.clickUrl);
        dest.writeString(this.clickCounterUrl);
        dest.writeString(this.impressionUrl);
        dest.writeString(this.installUrl);
        dest.writeStringList(this.osTarget);
        dest.writeString(this.bundle);
        dest.writeParcelable(this.details, flags);
        dest.writeParcelable(this.referral, flags);
    }
}
