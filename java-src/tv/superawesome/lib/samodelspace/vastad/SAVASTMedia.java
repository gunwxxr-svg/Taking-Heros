package tv.superawesome.lib.samodelspace.vastad;

import android.os.Parcel;
import android.os.Parcelable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;
import tv.superawesome.lib.sajsonparser.SABaseObject;
import tv.superawesome.lib.sajsonparser.SAJsonParser;

/* JADX INFO: loaded from: classes2.dex */
public class SAVASTMedia extends SABaseObject implements Parcelable {
    public static final Parcelable.Creator<SAVASTMedia> CREATOR = null;
    public int bitrate;
    public int height;
    public String type;
    public String url;
    public int width;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/samodelspace/vastad/SAVASTMedia;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/samodelspace/vastad/SAVASTMedia;-><clinit>()V");
            safedk_SAVASTMedia_clinit_4d8e86f59f08cc63dcb6fa02d9a9ad3d();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/samodelspace/vastad/SAVASTMedia;-><clinit>()V");
        }
    }

    public SAVASTMedia() {
        this.type = null;
        this.url = null;
        this.bitrate = 0;
        this.width = 0;
        this.height = 0;
    }

    public SAVASTMedia(String json) {
        this.type = null;
        this.url = null;
        this.bitrate = 0;
        this.width = 0;
        this.height = 0;
        JSONObject jsonObject = SAJsonParser.newObject(json);
        readFromJson(jsonObject);
    }

    public SAVASTMedia(JSONObject jsonObject) {
        this.type = null;
        this.url = null;
        this.bitrate = 0;
        this.width = 0;
        this.height = 0;
        readFromJson(jsonObject);
    }

    protected SAVASTMedia(Parcel in) {
        this.type = null;
        this.url = null;
        this.bitrate = 0;
        this.width = 0;
        this.height = 0;
        this.type = in.readString();
        this.url = in.readString();
        this.bitrate = in.readInt();
        this.width = in.readInt();
        this.height = in.readInt();
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public boolean isValid() {
        return this.url != null;
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public void readFromJson(JSONObject jsonObject) {
        this.type = SAJsonParser.getString(jsonObject, "type", null);
        this.url = SAJsonParser.getString(jsonObject, "url", null);
        this.bitrate = SAJsonParser.getInt(jsonObject, "bitrate", 0);
        this.width = SAJsonParser.getInt(jsonObject, "width", 0);
        this.height = SAJsonParser.getInt(jsonObject, "height", 0);
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public JSONObject writeToJson() {
        return SAJsonParser.newObject("type", this.type, "url", this.url, "bitrate", Integer.valueOf(this.bitrate), "width", Integer.valueOf(this.width), "height", Integer.valueOf(this.height));
    }

    static void safedk_SAVASTMedia_clinit_4d8e86f59f08cc63dcb6fa02d9a9ad3d() {
        CREATOR = new Parcelable.Creator<SAVASTMedia>() { // from class: tv.superawesome.lib.samodelspace.vastad.SAVASTMedia.1
            @Override // android.os.Parcelable.Creator
            public SAVASTMedia createFromParcel(Parcel in) {
                return new SAVASTMedia(in);
            }

            @Override // android.os.Parcelable.Creator
            public SAVASTMedia[] newArray(int size) {
                return new SAVASTMedia[size];
            }
        };
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.type);
        dest.writeString(this.url);
        dest.writeInt(this.bitrate);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
    }
}
