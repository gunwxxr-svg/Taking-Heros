package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class PrivFrame extends Id3Frame {
    public static final Parcelable.Creator<PrivFrame> CREATOR = null;
    public static final String ID = "PRIV";
    public final String owner;
    public final byte[] privateData;

    static {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;-><clinit>()V");
            safedk_PrivFrame_clinit_227e02dac531eb48ddcb1a19c3e5734d();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;-><clinit>()V");
        }
    }

    public PrivFrame(String owner, byte[] privateData) {
        super("PRIV");
        this.owner = owner;
        this.privateData = privateData;
    }

    PrivFrame(Parcel in) {
        super("PRIV");
        this.owner = in.readString();
        this.privateData = in.createByteArray();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PrivFrame other = (PrivFrame) obj;
        return Util.areEqual(this.owner, other.owner) && Arrays.equals(this.privateData, other.privateData);
    }

    public int hashCode() {
        int result = (this.owner != null ? this.owner.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        return (result * 31) + Arrays.hashCode(this.privateData);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.id + ": owner=" + this.owner;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.owner);
        dest.writeByteArray(this.privateData);
    }

    static void safedk_PrivFrame_clinit_227e02dac531eb48ddcb1a19c3e5734d() {
        CREATOR = new Parcelable.Creator<PrivFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.PrivFrame.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PrivFrame createFromParcel(Parcel in) {
                return new PrivFrame(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PrivFrame[] newArray(int size) {
                return new PrivFrame[size];
            }
        };
    }
}
