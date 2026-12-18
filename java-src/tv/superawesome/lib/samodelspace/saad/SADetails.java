package tv.superawesome.lib.samodelspace.saad;

import android.os.Parcel;
import android.os.Parcelable;
import com.mopub.common.FullAdType;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;
import tv.superawesome.lib.sajsonparser.SABaseObject;
import tv.superawesome.lib.sajsonparser.SAJsonParser;
import tv.superawesome.lib.sautils.SAUtils;

/* JADX INFO: loaded from: classes4.dex */
public class SADetails extends SABaseObject implements Parcelable {
    public static final Parcelable.Creator<SADetails> CREATOR = null;
    public String base;
    public int bitrate;
    public String cdn;
    public int duration;
    public String format;
    public int height;
    public String image;
    public SAMedia media;
    public String name;
    public String tag;
    public String url;
    public int value;
    public String vast;
    public String video;
    public int width;
    public String zip;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/samodelspace/saad/SADetails;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/samodelspace/saad/SADetails;-><clinit>()V");
            safedk_SADetails_clinit_ba7accbbc5bb7355d239bc55e8a569a7();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/samodelspace/saad/SADetails;-><clinit>()V");
        }
    }

    public SADetails() {
        this.width = 0;
        this.height = 0;
        this.name = null;
        this.format = null;
        this.bitrate = 0;
        this.duration = 0;
        this.value = 0;
        this.image = null;
        this.video = null;
        this.tag = null;
        this.zip = null;
        this.url = null;
        this.cdn = null;
        this.base = null;
        this.vast = null;
        this.media = new SAMedia();
    }

    public SADetails(String json) {
        this.width = 0;
        this.height = 0;
        this.name = null;
        this.format = null;
        this.bitrate = 0;
        this.duration = 0;
        this.value = 0;
        this.image = null;
        this.video = null;
        this.tag = null;
        this.zip = null;
        this.url = null;
        this.cdn = null;
        this.base = null;
        this.vast = null;
        this.media = new SAMedia();
        JSONObject jsonObject = SAJsonParser.newObject(json);
        readFromJson(jsonObject);
    }

    public SADetails(JSONObject jsonObject) {
        this.width = 0;
        this.height = 0;
        this.name = null;
        this.format = null;
        this.bitrate = 0;
        this.duration = 0;
        this.value = 0;
        this.image = null;
        this.video = null;
        this.tag = null;
        this.zip = null;
        this.url = null;
        this.cdn = null;
        this.base = null;
        this.vast = null;
        this.media = new SAMedia();
        readFromJson(jsonObject);
    }

    protected SADetails(Parcel in) {
        this.width = 0;
        this.height = 0;
        this.name = null;
        this.format = null;
        this.bitrate = 0;
        this.duration = 0;
        this.value = 0;
        this.image = null;
        this.video = null;
        this.tag = null;
        this.zip = null;
        this.url = null;
        this.cdn = null;
        this.base = null;
        this.vast = null;
        this.media = new SAMedia();
        this.width = in.readInt();
        this.height = in.readInt();
        this.name = in.readString();
        this.format = in.readString();
        this.bitrate = in.readInt();
        this.duration = in.readInt();
        this.value = in.readInt();
        this.image = in.readString();
        this.video = in.readString();
        this.tag = in.readString();
        this.zip = in.readString();
        this.url = in.readString();
        this.cdn = in.readString();
        this.base = in.readString();
        this.vast = in.readString();
        this.media = (SAMedia) in.readParcelable(SAMedia.class.getClassLoader());
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public boolean isValid() {
        return true;
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public void readFromJson(JSONObject jsonObject) {
        this.width = SAJsonParser.getInt(jsonObject, "width", this.width);
        this.height = SAJsonParser.getInt(jsonObject, "height", this.height);
        this.name = SAJsonParser.getString(jsonObject, "name", this.name);
        this.format = SAJsonParser.getString(jsonObject, "placement_format", this.format);
        this.bitrate = SAJsonParser.getInt(jsonObject, "bitrate", this.bitrate);
        this.duration = SAJsonParser.getInt(jsonObject, "duration", this.duration);
        this.value = SAJsonParser.getInt(jsonObject, "value", this.value);
        this.image = SAJsonParser.getString(jsonObject, "image", this.image);
        this.video = SAJsonParser.getString(jsonObject, "video", this.video);
        this.tag = SAJsonParser.getString(jsonObject, "tag", this.tag);
        this.zip = SAJsonParser.getString(jsonObject, "zipFile", this.zip);
        this.url = SAJsonParser.getString(jsonObject, "url", this.url);
        this.vast = SAJsonParser.getString(jsonObject, FullAdType.VAST, this.vast);
        this.cdn = SAJsonParser.getString(jsonObject, "cdn", this.cdn);
        if (this.cdn == null) {
            this.cdn = SAUtils.findBaseURLFromResourceURL(this.image);
        }
        if (this.cdn == null) {
            this.cdn = SAUtils.findBaseURLFromResourceURL(this.video);
        }
        if (this.cdn == null) {
            this.cdn = SAUtils.findBaseURLFromResourceURL(this.url);
        }
        JSONObject mediaJson = SAJsonParser.getJsonObject(jsonObject, "media", new JSONObject());
        this.media = new SAMedia(mediaJson);
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public JSONObject writeToJson() {
        return SAJsonParser.newObject("width", Integer.valueOf(this.width), "height", Integer.valueOf(this.height), "name", this.name, "placement_format", this.format, "bitrate", Integer.valueOf(this.bitrate), "duration", Integer.valueOf(this.duration), "value", Integer.valueOf(this.value), "image", this.image, "video", this.video, "tag", this.tag, "zipFile", this.zip, "url", this.url, "cdn", this.cdn, "base", this.base, FullAdType.VAST, this.vast, "media", this.media.writeToJson());
    }

    static void safedk_SADetails_clinit_ba7accbbc5bb7355d239bc55e8a569a7() {
        CREATOR = new Parcelable.Creator<SADetails>() { // from class: tv.superawesome.lib.samodelspace.saad.SADetails.1
            @Override // android.os.Parcelable.Creator
            public SADetails createFromParcel(Parcel in) {
                return new SADetails(in);
            }

            @Override // android.os.Parcelable.Creator
            public SADetails[] newArray(int size) {
                return new SADetails[size];
            }
        };
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeString(this.name);
        dest.writeString(this.format);
        dest.writeInt(this.bitrate);
        dest.writeInt(this.duration);
        dest.writeInt(this.value);
        dest.writeString(this.image);
        dest.writeString(this.video);
        dest.writeString(this.tag);
        dest.writeString(this.zip);
        dest.writeString(this.url);
        dest.writeString(this.cdn);
        dest.writeString(this.base);
        dest.writeString(this.vast);
        dest.writeParcelable(this.media, flags);
    }
}
