package tv.superawesome.lib.samodelspace.vastad;

import android.os.Parcel;
import android.os.Parcelable;
import com.my.target.bj;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public class SAVASTAdType implements Parcelable {
    private static final /* synthetic */ SAVASTAdType[] $VALUES = null;
    public static final Parcelable.Creator<SAVASTAdType> CREATOR = null;
    public static final SAVASTAdType InLine = null;
    public static final SAVASTAdType Invalid = null;
    public static final SAVASTAdType Wrapper = null;
    private final int value;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/samodelspace/vastad/SAVASTAdType;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/samodelspace/vastad/SAVASTAdType;-><clinit>()V");
        safedk_SAVASTAdType_clinit_9837614daf47be781fcdbb018099dae3();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/samodelspace/vastad/SAVASTAdType;-><clinit>()V");
    }

    public static SAVASTAdType valueOf(String name) {
        return (SAVASTAdType) Enum.valueOf(SAVASTAdType.class, name);
    }

    public static SAVASTAdType[] values() {
        return (SAVASTAdType[]) $VALUES.clone();
    }

    static void safedk_SAVASTAdType_clinit_9837614daf47be781fcdbb018099dae3() {
        int i = 2;
        int i2 = 1;
        int i3 = 0;
        Invalid = new SAVASTAdType("Invalid", i3, i3) { // from class: tv.superawesome.lib.samodelspace.vastad.SAVASTAdType.1
            @Override // java.lang.Enum
            public String toString() {
                return "Invalid";
            }
        };
        InLine = new SAVASTAdType(bj.fH, i2, i2) { // from class: tv.superawesome.lib.samodelspace.vastad.SAVASTAdType.2
            @Override // java.lang.Enum
            public String toString() {
                return bj.fH;
            }
        };
        Wrapper = new SAVASTAdType(bj.fI, i, i) { // from class: tv.superawesome.lib.samodelspace.vastad.SAVASTAdType.3
            @Override // java.lang.Enum
            public String toString() {
                return bj.fI;
            }
        };
        $VALUES = new SAVASTAdType[]{Invalid, InLine, Wrapper};
        CREATOR = new Parcelable.Creator<SAVASTAdType>() { // from class: tv.superawesome.lib.samodelspace.vastad.SAVASTAdType.4
            @Override // android.os.Parcelable.Creator
            public SAVASTAdType createFromParcel(Parcel source) {
                return SAVASTAdType.values()[source.readInt()];
            }

            @Override // android.os.Parcelable.Creator
            public SAVASTAdType[] newArray(int size) {
                return new SAVASTAdType[size];
            }
        };
    }

    private SAVASTAdType(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static SAVASTAdType fromValue(int type) {
        if (type == 2) {
            return Wrapper;
        }
        return type == 1 ? InLine : Invalid;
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
