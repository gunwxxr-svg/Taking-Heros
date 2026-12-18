package tv.superawesome.lib.samodelspace.saad;

import android.os.Parcel;
import android.os.Parcelable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.d;
import org.json.JSONObject;
import tv.superawesome.lib.sajsonparser.SABaseObject;
import tv.superawesome.lib.sajsonparser.SAJsonParser;
import tv.superawesome.lib.samodelspace.referral.SAReferral;

/* JADX INFO: loaded from: classes3.dex */
public class SAAd extends SABaseObject implements Parcelable {
    public static final Parcelable.Creator<SAAd> CREATOR = null;
    public int advertiserId;
    public int appId;
    public int campaignId;
    public SACampaignType campaignType;
    public int configuration;
    public SACreative creative;
    public String device;
    public int error;
    public boolean isFallback;
    public boolean isFill;
    public boolean isHouse;
    public boolean isPadlockVisible;
    public boolean isSafeAdApproved;
    public boolean isTest;
    public int lineItemId;
    public long loadTime;
    public double moat;
    public int placementId;
    public int publisherId;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/samodelspace/saad/SAAd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/samodelspace/saad/SAAd;-><clinit>()V");
            safedk_SAAd_clinit_e4534b7117f30ce23669da4f17db0f76();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/samodelspace/saad/SAAd;-><clinit>()V");
        }
    }

    public SAAd() {
        this.error = 0;
        this.advertiserId = 0;
        this.publisherId = 0;
        this.appId = 0;
        this.lineItemId = 0;
        this.campaignId = 0;
        this.placementId = 0;
        this.configuration = 0;
        this.campaignType = SACampaignType.CPM;
        this.moat = 0.2d;
        this.isTest = false;
        this.isFallback = false;
        this.isFill = false;
        this.isHouse = false;
        this.isSafeAdApproved = false;
        this.isPadlockVisible = false;
        this.device = null;
        this.creative = new SACreative();
        this.loadTime = 0L;
        this.loadTime = System.currentTimeMillis() / 1000;
    }

    public SAAd(String json) {
        this();
        JSONObject jsonObject = SAJsonParser.newObject(json);
        readFromJson(jsonObject);
    }

    public SAAd(JSONObject jsonObject) {
        this();
        readFromJson(jsonObject);
    }

    public SAAd(int placementId, int configuration, String json) {
        this();
        this.placementId = placementId;
        this.configuration = configuration;
        JSONObject jsonObject = SAJsonParser.newObject(json);
        readFromJson(jsonObject);
    }

    public SAAd(int placementId, int configuration, JSONObject jsonObject) {
        this();
        this.placementId = placementId;
        this.configuration = configuration;
        readFromJson(jsonObject);
    }

    protected SAAd(Parcel in) {
        this.error = 0;
        this.advertiserId = 0;
        this.publisherId = 0;
        this.appId = 0;
        this.lineItemId = 0;
        this.campaignId = 0;
        this.placementId = 0;
        this.configuration = 0;
        this.campaignType = SACampaignType.CPM;
        this.moat = 0.2d;
        this.isTest = false;
        this.isFallback = false;
        this.isFill = false;
        this.isHouse = false;
        this.isSafeAdApproved = false;
        this.isPadlockVisible = false;
        this.device = null;
        this.creative = new SACreative();
        this.loadTime = 0L;
        this.error = in.readInt();
        this.advertiserId = in.readInt();
        this.publisherId = in.readInt();
        this.appId = in.readInt();
        this.lineItemId = in.readInt();
        this.campaignId = in.readInt();
        this.placementId = in.readInt();
        this.configuration = in.readInt();
        this.moat = in.readDouble();
        this.campaignType = (SACampaignType) in.readParcelable(SACampaignType.class.getClassLoader());
        this.isTest = in.readByte() != 0;
        this.isFallback = in.readByte() != 0;
        this.isFill = in.readByte() != 0;
        this.isHouse = in.readByte() != 0;
        this.isSafeAdApproved = in.readByte() != 0;
        this.isPadlockVisible = in.readByte() != 0;
        this.device = in.readString();
        this.creative = (SACreative) in.readParcelable(SACreative.class.getClassLoader());
        this.loadTime = in.readLong();
    }

    /* JADX INFO: renamed from: tv.superawesome.lib.samodelspace.saad.SAAd$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat = null;

        static {
            Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/samodelspace/saad/SAAd$2;-><clinit>()V");
            if (DexBridge.isSDKEnabled("tv.superawesome")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/samodelspace/saad/SAAd$2;-><clinit>()V");
                safedk_SAAd$2_clinit_3a4c5384e8c58fa826b8d72cf00e7961();
                startTimeStats.stopMeasure("Ltv/superawesome/lib/samodelspace/saad/SAAd$2;-><clinit>()V");
            }
        }

        static void safedk_SAAd$2_clinit_3a4c5384e8c58fa826b8d72cf00e7961() {
            $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat = new int[SACreativeFormat.values().length];
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.invalid.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.image.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.rich.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.video.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.tag.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.appwall.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public boolean isValid() {
        switch (AnonymousClass2.$SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[this.creative.format.ordinal()]) {
            case 1:
                return false;
            case 2:
                return (this.creative.details.image == null || this.creative.details.media.html == null) ? false : true;
            case 3:
                return (this.creative.details.url == null || this.creative.details.media.html == null) ? false : true;
            case 4:
                return (this.creative.details.vast == null || this.creative.details.media.url == null || this.creative.details.media.path == null || !this.creative.details.media.isDownloaded) ? false : true;
            case 5:
                return (this.creative.details.tag == null || this.creative.details.media.html == null) ? false : true;
            case 6:
                return (this.creative.details.image == null || this.creative.details.media.url == null || this.creative.details.media.path == null || !this.creative.details.media.isDownloaded) ? false : true;
            default:
                return false;
        }
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public void readFromJson(JSONObject jsonObject) {
        this.error = SAJsonParser.getInt(jsonObject, "error", this.error);
        this.advertiserId = SAJsonParser.getInt(jsonObject, "advertiserId", this.advertiserId);
        this.publisherId = SAJsonParser.getInt(jsonObject, "publisherId", this.publisherId);
        this.appId = SAJsonParser.getInt(jsonObject, "app", this.appId);
        int val1 = SAJsonParser.getInt(jsonObject, "moat", ((int) this.moat) * 100);
        double val2 = SAJsonParser.getDouble(jsonObject, "moat", this.moat);
        this.moat = Math.max(val2, val1);
        this.moat = this.moat <= 1.0d ? this.moat : 1.0d;
        this.lineItemId = SAJsonParser.getInt(jsonObject, "line_item_id", this.lineItemId);
        this.campaignId = SAJsonParser.getInt(jsonObject, "campaign_id", this.campaignId);
        this.placementId = SAJsonParser.getInt(jsonObject, "placementId", this.placementId);
        this.configuration = SAJsonParser.getInt(jsonObject, d.c, this.configuration);
        int campaign = SAJsonParser.getInt(jsonObject, "campaign_type", 0);
        this.campaignType = SACampaignType.fromValue(campaign);
        this.isTest = SAJsonParser.getBoolean(jsonObject, "test", this.isTest);
        this.isFallback = SAJsonParser.getBoolean(jsonObject, "is_fallback", this.isFallback);
        this.isFill = SAJsonParser.getBoolean(jsonObject, "is_fill", this.isFill);
        this.isHouse = SAJsonParser.getBoolean(jsonObject, "is_house", this.isHouse);
        this.isSafeAdApproved = SAJsonParser.getBoolean(jsonObject, "safe_ad_approved", this.isSafeAdApproved);
        this.isPadlockVisible = SAJsonParser.getBoolean(jsonObject, "show_padlock", this.isPadlockVisible);
        this.device = SAJsonParser.getString(jsonObject, "device", this.device);
        JSONObject creativeJson = SAJsonParser.getJsonObject(jsonObject, "creative", new JSONObject());
        this.creative = new SACreative(creativeJson);
        this.creative.referral = new SAReferral(this.configuration, this.campaignId, this.lineItemId, this.creative.id, this.placementId);
        this.loadTime = SAJsonParser.getLong(jsonObject, "loadTime", this.loadTime);
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public JSONObject writeToJson() {
        return SAJsonParser.newObject("error", Integer.valueOf(this.error), "advertiserId", Integer.valueOf(this.advertiserId), "publisherId", Integer.valueOf(this.publisherId), "app", Integer.valueOf(this.appId), "moat", Double.valueOf(this.moat), "line_item_id", Integer.valueOf(this.lineItemId), "campaign_id", Integer.valueOf(this.campaignId), "placementId", Integer.valueOf(this.placementId), d.c, Integer.valueOf(this.configuration), "campaign_type", Integer.valueOf(this.campaignType.ordinal()), "test", Boolean.valueOf(this.isTest), "is_fallback", Boolean.valueOf(this.isFallback), "is_fill", Boolean.valueOf(this.isFill), "is_house", Boolean.valueOf(this.isHouse), "safe_ad_approved", Boolean.valueOf(this.isSafeAdApproved), "show_padlock", Boolean.valueOf(this.isPadlockVisible), "creative", this.creative.writeToJson(), "device", this.device, "loadTime", Long.valueOf(this.loadTime));
    }

    static void safedk_SAAd_clinit_e4534b7117f30ce23669da4f17db0f76() {
        CREATOR = new Parcelable.Creator<SAAd>() { // from class: tv.superawesome.lib.samodelspace.saad.SAAd.1
            @Override // android.os.Parcelable.Creator
            public SAAd createFromParcel(Parcel in) {
                return new SAAd(in);
            }

            @Override // android.os.Parcelable.Creator
            public SAAd[] newArray(int size) {
                return new SAAd[size];
            }
        };
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.error);
        dest.writeInt(this.advertiserId);
        dest.writeInt(this.publisherId);
        dest.writeInt(this.appId);
        dest.writeInt(this.lineItemId);
        dest.writeInt(this.campaignId);
        dest.writeInt(this.placementId);
        dest.writeInt(this.configuration);
        dest.writeDouble(this.moat);
        dest.writeParcelable(this.campaignType, flags);
        dest.writeByte((byte) (this.isTest ? 1 : 0));
        dest.writeByte((byte) (this.isFallback ? 1 : 0));
        dest.writeByte((byte) (this.isFill ? 1 : 0));
        dest.writeByte((byte) (this.isHouse ? 1 : 0));
        dest.writeByte((byte) (this.isSafeAdApproved ? 1 : 0));
        dest.writeByte((byte) (this.isPadlockVisible ? 1 : 0));
        dest.writeString(this.device);
        dest.writeParcelable(this.creative, flags);
        dest.writeLong(this.loadTime);
    }
}
