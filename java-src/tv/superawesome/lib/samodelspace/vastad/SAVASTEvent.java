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
public class SAVASTEvent extends SABaseObject implements Parcelable {
    public static final Parcelable.Creator<SAVASTEvent> CREATOR = null;
    public String URL;
    public String event;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/samodelspace/vastad/SAVASTEvent;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/samodelspace/vastad/SAVASTEvent;-><clinit>()V");
            safedk_SAVASTEvent_clinit_775cfb7265ecbfe0f8e5f4290d45f0a5();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/samodelspace/vastad/SAVASTEvent;-><clinit>()V");
        }
    }

    public SAVASTEvent() {
        this.event = null;
        this.URL = null;
    }

    public SAVASTEvent(String json) {
        this.event = null;
        this.URL = null;
        JSONObject jsonObject = SAJsonParser.newObject(json);
        readFromJson(jsonObject);
    }

    public SAVASTEvent(JSONObject jsonObject) {
        this.event = null;
        this.URL = null;
        readFromJson(jsonObject);
    }

    protected SAVASTEvent(Parcel in) {
        this.event = null;
        this.URL = null;
        this.event = in.readString();
        this.URL = in.readString();
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public boolean isValid() {
        return true;
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public void readFromJson(JSONObject jsonObject) {
        this.event = SAJsonParser.getString(jsonObject, "event", this.event);
        this.URL = SAJsonParser.getString(jsonObject, "URL", this.URL);
    }

    @Override // tv.superawesome.lib.sajsonparser.SABaseObject, tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public JSONObject writeToJson() {
        return SAJsonParser.newObject("event", this.event, "URL", this.URL);
    }

    static void safedk_SAVASTEvent_clinit_775cfb7265ecbfe0f8e5f4290d45f0a5() {
        CREATOR = new Parcelable.Creator<SAVASTEvent>() { // from class: tv.superawesome.lib.samodelspace.vastad.SAVASTEvent.1
            @Override // android.os.Parcelable.Creator
            public SAVASTEvent createFromParcel(Parcel in) {
                return new SAVASTEvent(in);
            }

            @Override // android.os.Parcelable.Creator
            public SAVASTEvent[] newArray(int size) {
                return new SAVASTEvent[size];
            }
        };
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.event);
        dest.writeString(this.URL);
    }
}
