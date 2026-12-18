package tv.superawesome.lib.samodelspace.saad;

import android.os.Parcel;
import android.os.Parcelable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;
import tv.superawesome.lib.sajsonparser.SABaseObject;
import tv.superawesome.lib.sajsonparser.SAJsonParser;
import tv.superawesome.lib.samodelspace.vastad.SAVASTAd;

/* JADX INFO: loaded from: classes2.dex */
public class SAMedia extends SABaseObject implements Parcelable {
    public static final Parcelable.Creator<SAMedia> CREATOR = null;
    public String html;
    public boolean isDownloaded;
    public String path;
    public String type;
    public String url;
    public SAVASTAd vastAd;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/samodelspace/saad/SAMedia;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/samodelspace/saad/SAMedia;-><clinit>()V");
            safedk_SAMedia_clinit_e1ce0b58499cd731790a3bdbbc78d2e1();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/samodelspace/saad/SAMedia;-><clinit>()V");
        }
    }

    public SAMedia() {
        this.html = null;
        this.path = null;
        this.url = null;
        this.type = null;
        this.isDownloaded = false;
        this.vastAd = new SAVASTAd();
    }

    public SAMedia(String json) {
        this.html = null;
        this.path = null;
        this.url = null;
        this.type = null;
        this.isDownloaded = false;
        this.vastAd = new SAVASTAd();
        JSONObject jsonObject = SAJsonParser.newObject(json);
        readFromJson(jsonObject);
    }

    public SAMedia(JSONObject jsonObject) {
        this.html = null;
        this.path = null;
        this.url = null;
        this.type = null;
        this.isDownloaded = false;
        this.vastAd = new SAVASTAd();
        readFromJson(jsonObject);
    }

    protected SAMedia(Parcel in) {
        this.html = null;
        this.path = null;
        this.url = null;
        this.type = null;
        this.isDownloaded = false;
        this.vastAd = new SAVASTAd();
        this.html = in.readString();
        this.path = in.readString();
        this.url = in.readString();
        this.type = in.readString();
        this.isDownloaded = in.readByte() != 0;
        this.vastAd = (SAVASTAd) in.readParcelable(SAVASTAd.class.getClassLoader());
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public boolean isValid() {
        return true;
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public void readFromJson(JSONObject jsonObject) {
        this.html = SAJsonParser.getString(jsonObject, "html", this.html);
        this.path = SAJsonParser.getString(jsonObject, "path", this.path);
        this.url = SAJsonParser.getString(jsonObject, "url", this.url);
        this.type = SAJsonParser.getString(jsonObject, "type", this.type);
        this.isDownloaded = SAJsonParser.getBoolean(jsonObject, "isDownloaded", this.isDownloaded);
        JSONObject vastJson = SAJsonParser.getJsonObject(jsonObject, "vastAd", new JSONObject());
        this.vastAd = new SAVASTAd(vastJson);
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public JSONObject writeToJson() {
        return SAJsonParser.newObject("html", this.html, "path", this.path, "url", this.url, "type", this.type, "isDownloaded", Boolean.valueOf(this.isDownloaded), "vastAd", this.vastAd.writeToJson());
    }

    static void safedk_SAMedia_clinit_e1ce0b58499cd731790a3bdbbc78d2e1() {
        CREATOR = new Parcelable.Creator<SAMedia>() { // from class: tv.superawesome.lib.samodelspace.saad.SAMedia.1
            @Override // android.os.Parcelable.Creator
            public SAMedia createFromParcel(Parcel in) {
                return new SAMedia(in);
            }

            @Override // android.os.Parcelable.Creator
            public SAMedia[] newArray(int size) {
                return new SAMedia[size];
            }
        };
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.html);
        dest.writeString(this.path);
        dest.writeString(this.url);
        dest.writeString(this.type);
        dest.writeByte((byte) (this.isDownloaded ? 1 : 0));
        dest.writeParcelable(this.vastAd, flags);
    }
}
