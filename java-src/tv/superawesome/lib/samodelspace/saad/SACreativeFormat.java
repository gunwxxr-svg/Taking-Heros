package tv.superawesome.lib.samodelspace.saad;

import android.os.Parcel;
import android.os.Parcelable;
import com.my.target.b;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public class SACreativeFormat implements Parcelable {
    private static final /* synthetic */ SACreativeFormat[] $VALUES = null;
    public static final Parcelable.Creator<SACreativeFormat> CREATOR = null;
    public static final SACreativeFormat appwall = null;
    public static final SACreativeFormat image = null;
    public static final SACreativeFormat invalid = null;
    public static final SACreativeFormat rich = null;
    public static final SACreativeFormat tag = null;
    public static final SACreativeFormat video = null;
    private final int value;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/samodelspace/saad/SACreativeFormat;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/samodelspace/saad/SACreativeFormat;-><clinit>()V");
        safedk_SACreativeFormat_clinit_44dcd2455a6f5e1832ec05c2b4d77b54();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/samodelspace/saad/SACreativeFormat;-><clinit>()V");
    }

    public static SACreativeFormat valueOf(String name) {
        return (SACreativeFormat) Enum.valueOf(SACreativeFormat.class, name);
    }

    public static SACreativeFormat[] values() {
        return (SACreativeFormat[]) $VALUES.clone();
    }

    static void safedk_SACreativeFormat_clinit_44dcd2455a6f5e1832ec05c2b4d77b54() {
        int i = 4;
        int i2 = 3;
        int i3 = 2;
        int i4 = 1;
        int i5 = 0;
        invalid = new SACreativeFormat("invalid", i5, i5) { // from class: tv.superawesome.lib.samodelspace.saad.SACreativeFormat.1
            @Override // java.lang.Enum
            public String toString() {
                return "invalid";
            }
        };
        image = new SACreativeFormat("image", i4, i4) { // from class: tv.superawesome.lib.samodelspace.saad.SACreativeFormat.2
            @Override // java.lang.Enum
            public String toString() {
                return "image_with_link";
            }
        };
        video = new SACreativeFormat("video", i3, i3) { // from class: tv.superawesome.lib.samodelspace.saad.SACreativeFormat.3
            @Override // java.lang.Enum
            public String toString() {
                return "video";
            }
        };
        rich = new SACreativeFormat("rich", i2, i2) { // from class: tv.superawesome.lib.samodelspace.saad.SACreativeFormat.4
            @Override // java.lang.Enum
            public String toString() {
                return "rich_media";
            }
        };
        tag = new SACreativeFormat("tag", i, i) { // from class: tv.superawesome.lib.samodelspace.saad.SACreativeFormat.5
            @Override // java.lang.Enum
            public String toString() {
                return "tag";
            }
        };
        appwall = new SACreativeFormat(b.a.l, 5, 5) { // from class: tv.superawesome.lib.samodelspace.saad.SACreativeFormat.6
            @Override // java.lang.Enum
            public String toString() {
                return b.a.l;
            }
        };
        $VALUES = new SACreativeFormat[]{invalid, image, video, rich, tag, appwall};
        CREATOR = new Parcelable.Creator<SACreativeFormat>() { // from class: tv.superawesome.lib.samodelspace.saad.SACreativeFormat.7
            @Override // android.os.Parcelable.Creator
            public SACreativeFormat createFromParcel(Parcel source) {
                return SACreativeFormat.values()[source.readInt()];
            }

            @Override // android.os.Parcelable.Creator
            public SACreativeFormat[] newArray(int size) {
                return new SACreativeFormat[size];
            }
        };
    }

    private SACreativeFormat(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static SACreativeFormat fromValue(int format) {
        if (format == 5) {
            return appwall;
        }
        if (format == 4) {
            return tag;
        }
        if (format == 3) {
            return rich;
        }
        if (format == 2) {
            return video;
        }
        return format == 1 ? image : invalid;
    }

    public static SACreativeFormat fromString(String value) {
        if (value == null) {
            return invalid;
        }
        if (value.equals("image_with_link")) {
            return image;
        }
        if (value.equals("video")) {
            return video;
        }
        if (value.contains("rich_media")) {
            return rich;
        }
        if (value.contains("tag")) {
            return tag;
        }
        if (!value.contains("gamewall") && !value.contains(b.a.l)) {
            return invalid;
        }
        return appwall;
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
