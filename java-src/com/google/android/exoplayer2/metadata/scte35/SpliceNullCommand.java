package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class SpliceNullCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceNullCommand> CREATOR = null;

    static {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/metadata/scte35/SpliceNullCommand;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/metadata/scte35/SpliceNullCommand;-><clinit>()V");
            safedk_SpliceNullCommand_clinit_41f0de00ea897d66a9a6d4fb93ed072c();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/metadata/scte35/SpliceNullCommand;-><clinit>()V");
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
    }

    static void safedk_SpliceNullCommand_clinit_41f0de00ea897d66a9a6d4fb93ed072c() {
        CREATOR = new Parcelable.Creator<SpliceNullCommand>() { // from class: com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SpliceNullCommand createFromParcel(Parcel in) {
                return new SpliceNullCommand();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SpliceNullCommand[] newArray(int size) {
                return new SpliceNullCommand[size];
            }
        };
    }
}
