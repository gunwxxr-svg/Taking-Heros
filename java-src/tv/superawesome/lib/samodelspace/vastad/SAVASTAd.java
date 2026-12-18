package tv.superawesome.lib.samodelspace.vastad;

import android.os.Parcel;
import android.os.Parcelable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import tv.superawesome.lib.sajsonparser.SABaseObject;
import tv.superawesome.lib.sajsonparser.SAJsonParser;
import tv.superawesome.lib.sajsonparser.SAJsonToList;
import tv.superawesome.lib.sajsonparser.SAListToJson;

/* JADX INFO: loaded from: classes4.dex */
public class SAVASTAd extends SABaseObject implements Parcelable {
    public static final Parcelable.Creator<SAVASTAd> CREATOR = null;
    public List<SAVASTEvent> events;
    public List<SAVASTMedia> media;
    public String redirect;
    public SAVASTAdType type;
    public String url;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/samodelspace/vastad/SAVASTAd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/samodelspace/vastad/SAVASTAd;-><clinit>()V");
            safedk_SAVASTAd_clinit_16e757888579fb8b2c3828c388ee875f();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/samodelspace/vastad/SAVASTAd;-><clinit>()V");
        }
    }

    public SAVASTAd() {
        this.redirect = null;
        this.type = SAVASTAdType.Invalid;
        this.url = null;
        this.media = new ArrayList();
        this.events = new ArrayList();
    }

    public SAVASTAd(String json) {
        this.redirect = null;
        this.type = SAVASTAdType.Invalid;
        this.url = null;
        this.media = new ArrayList();
        this.events = new ArrayList();
        JSONObject jsonObject = SAJsonParser.newObject(json);
        readFromJson(jsonObject);
    }

    public SAVASTAd(JSONObject jsonObject) {
        this.redirect = null;
        this.type = SAVASTAdType.Invalid;
        this.url = null;
        this.media = new ArrayList();
        this.events = new ArrayList();
        readFromJson(jsonObject);
    }

    protected SAVASTAd(Parcel in) {
        this.redirect = null;
        this.type = SAVASTAdType.Invalid;
        this.url = null;
        this.media = new ArrayList();
        this.events = new ArrayList();
        this.redirect = in.readString();
        this.url = in.readString();
        this.media = in.createTypedArrayList(SAVASTMedia.CREATOR);
        this.events = in.createTypedArrayList(SAVASTEvent.CREATOR);
        this.type = (SAVASTAdType) in.readParcelable(SAVASTAdType.class.getClassLoader());
    }

    public void sumAd(SAVASTAd toBeAdded) {
        this.url = toBeAdded.url != null ? toBeAdded.url : this.url;
        this.events.addAll(toBeAdded.events);
        this.media.addAll(toBeAdded.media);
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public boolean isValid() {
        return (this.url == null || this.type == SAVASTAdType.Invalid || this.media.size() < 1) ? false : true;
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public void readFromJson(JSONObject jsonObject) {
        this.redirect = SAJsonParser.getString(jsonObject, "redirect", null);
        this.url = SAJsonParser.getString(jsonObject, "url", null);
        this.type = SAVASTAdType.fromValue(SAJsonParser.getInt(jsonObject, "type", 0));
        this.media = SAJsonParser.getListFromJsonArray(jsonObject, "media", new SAJsonToList<SAVASTMedia, JSONObject>() { // from class: tv.superawesome.lib.samodelspace.vastad.SAVASTAd.1
            @Override // tv.superawesome.lib.sajsonparser.SAJsonToList
            public SAVASTMedia traverseItem(JSONObject jsonObject2) {
                return new SAVASTMedia(jsonObject2);
            }
        });
        this.events = SAJsonParser.getListFromJsonArray(jsonObject, "events", new SAJsonToList<SAVASTEvent, JSONObject>() { // from class: tv.superawesome.lib.samodelspace.vastad.SAVASTAd.2
            @Override // tv.superawesome.lib.sajsonparser.SAJsonToList
            public SAVASTEvent traverseItem(JSONObject jsonObject2) {
                return new SAVASTEvent(jsonObject2);
            }
        });
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public JSONObject writeToJson() {
        return SAJsonParser.newObject("redirect", this.redirect, "url", this.url, "type", Integer.valueOf(this.type.ordinal()), "media", SAJsonParser.getJsonArrayFromList(this.media, new SAListToJson<JSONObject, SAVASTMedia>() { // from class: tv.superawesome.lib.samodelspace.vastad.SAVASTAd.3
            @Override // tv.superawesome.lib.sajsonparser.SAListToJson
            public JSONObject traverseItem(SAVASTMedia savastMedia) {
                return savastMedia.writeToJson();
            }
        }), "events", SAJsonParser.getJsonArrayFromList(this.events, new SAListToJson<JSONObject, SAVASTEvent>() { // from class: tv.superawesome.lib.samodelspace.vastad.SAVASTAd.4
            @Override // tv.superawesome.lib.sajsonparser.SAListToJson
            public JSONObject traverseItem(SAVASTEvent saTracking) {
                return saTracking.writeToJson();
            }
        }));
    }

    static void safedk_SAVASTAd_clinit_16e757888579fb8b2c3828c388ee875f() {
        CREATOR = new Parcelable.Creator<SAVASTAd>() { // from class: tv.superawesome.lib.samodelspace.vastad.SAVASTAd.5
            @Override // android.os.Parcelable.Creator
            public SAVASTAd createFromParcel(Parcel in) {
                return new SAVASTAd(in);
            }

            @Override // android.os.Parcelable.Creator
            public SAVASTAd[] newArray(int size) {
                return new SAVASTAd[size];
            }
        };
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.redirect);
        dest.writeString(this.url);
        dest.writeTypedList(this.events);
        dest.writeTypedList(this.media);
        dest.writeParcelable(this.type, flags);
    }
}
