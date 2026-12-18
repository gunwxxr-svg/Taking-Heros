package tv.superawesome.lib.samodelspace.saad;

import android.os.Parcel;
import android.os.Parcelable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public class SACampaignType implements Parcelable {
    private static final /* synthetic */ SACampaignType[] $VALUES = null;
    public static final SACampaignType CPI = null;
    public static final SACampaignType CPM = null;
    public static final Parcelable.Creator<SACampaignType> CREATOR = null;
    private final int value;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/samodelspace/saad/SACampaignType;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/samodelspace/saad/SACampaignType;-><clinit>()V");
        safedk_SACampaignType_clinit_990bdf1a60852ce5652bc9a1e9ed649e();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/samodelspace/saad/SACampaignType;-><clinit>()V");
    }

    public static SACampaignType valueOf(String name) {
        return (SACampaignType) Enum.valueOf(SACampaignType.class, name);
    }

    public static SACampaignType[] values() {
        return (SACampaignType[]) $VALUES.clone();
    }

    static void safedk_SACampaignType_clinit_990bdf1a60852ce5652bc9a1e9ed649e() {
        int i = 1;
        int i2 = 0;
        CPM = new SACampaignType("CPM", i2, i2) { // from class: tv.superawesome.lib.samodelspace.saad.SACampaignType.1
            @Override // java.lang.Enum
            public String toString() {
                return "CPM";
            }
        };
        CPI = new SACampaignType("CPI", i, i) { // from class: tv.superawesome.lib.samodelspace.saad.SACampaignType.2
            @Override // java.lang.Enum
            public String toString() {
                return "CPI";
            }
        };
        $VALUES = new SACampaignType[]{CPM, CPI};
        CREATOR = new Parcelable.Creator<SACampaignType>() { // from class: tv.superawesome.lib.samodelspace.saad.SACampaignType.3
            @Override // android.os.Parcelable.Creator
            public SACampaignType createFromParcel(Parcel source) {
                return SACampaignType.values()[source.readInt()];
            }

            @Override // android.os.Parcelable.Creator
            public SACampaignType[] newArray(int size) {
                return new SACampaignType[size];
            }
        };
    }

    private SACampaignType(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static SACampaignType fromValue(int campaign) {
        return campaign == 1 ? CPI : CPM;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(ordinal());
    }
}
