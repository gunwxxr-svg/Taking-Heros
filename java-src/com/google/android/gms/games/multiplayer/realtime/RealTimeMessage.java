package com.google.android.gms.games.multiplayer.realtime;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class RealTimeMessage implements Parcelable {
    public static final Parcelable.Creator<RealTimeMessage> CREATOR = null;
    public static final int RELIABLE = 1;
    public static final int UNRELIABLE = 0;
    private final String zzoo;
    private final byte[] zzop;
    private final int zzoq;

    static {
        Logger.d("PlayGamesServices|SafeDK: Execution> Lcom/google/android/gms/games/multiplayer/realtime/RealTimeMessage;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/multiplayer/realtime/RealTimeMessage;-><clinit>()V");
        safedk_RealTimeMessage_clinit_a90ad8b8c505ce9b77c6fc73d9d7ffec();
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/multiplayer/realtime/RealTimeMessage;-><clinit>()V");
    }

    private RealTimeMessage(Parcel parcel) {
        this(parcel.readString(), parcel.createByteArray(), parcel.readInt());
    }

    /* synthetic */ RealTimeMessage(Parcel parcel, zza zzaVar) {
        this(parcel);
    }

    private RealTimeMessage(String str, byte[] bArr, int i) {
        this.zzoo = (String) Preconditions.checkNotNull(str);
        this.zzop = (byte[]) ((byte[]) Preconditions.checkNotNull(bArr)).clone();
        this.zzoq = i;
    }

    static void safedk_RealTimeMessage_clinit_a90ad8b8c505ce9b77c6fc73d9d7ffec() {
        CREATOR = new zza();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final byte[] getMessageData() {
        return this.zzop;
    }

    public final String getSenderParticipantId() {
        return this.zzoo;
    }

    public final boolean isReliable() {
        return this.zzoq == 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.zzoo);
        parcel.writeByteArray(this.zzop);
        parcel.writeInt(this.zzoq);
    }
}
