package com.google.android.gms.games;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.PendingResultUtil;
import com.google.android.gms.games.snapshot.Snapshot;
import com.google.android.gms.games.snapshot.SnapshotContents;
import com.google.android.gms.games.snapshot.SnapshotMetadata;
import com.google.android.gms.games.snapshot.SnapshotMetadataBuffer;
import com.google.android.gms.games.snapshot.SnapshotMetadataChange;
import com.google.android.gms.games.snapshot.Snapshots;
import com.google.android.gms.tasks.Task;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class SnapshotsClient extends com.google.android.gms.internal.games.zzu {
    public static final int DISPLAY_LIMIT_NONE = -1;
    public static final String EXTRA_SNAPSHOT_METADATA = "com.google.android.gms.games.SNAPSHOT_METADATA";
    public static final String EXTRA_SNAPSHOT_NEW = "com.google.android.gms.games.SNAPSHOT_NEW";
    public static final int RESOLUTION_POLICY_HIGHEST_PROGRESS = 4;
    public static final int RESOLUTION_POLICY_LAST_KNOWN_GOOD = 2;
    public static final int RESOLUTION_POLICY_LONGEST_PLAYTIME = 1;
    public static final int RESOLUTION_POLICY_MANUAL = -1;
    public static final int RESOLUTION_POLICY_MOST_RECENTLY_MODIFIED = 3;
    private static final com.google.android.gms.games.internal.zzp<Snapshots.OpenSnapshotResult> zzdu = null;
    private static final PendingResultUtil.ResultConverter<Snapshots.DeleteSnapshotResult, String> zzdv = null;
    private static final PendingResultUtil.ResultConverter<Snapshots.CommitSnapshotResult, SnapshotMetadata> zzdw = null;
    private static final PendingResultUtil.ResultConverter<Snapshots.OpenSnapshotResult, Snapshots.OpenSnapshotResult> zzdx = null;
    private static final com.google.android.gms.games.internal.zzr zzdy = null;
    private static final PendingResultUtil.ResultConverter<Snapshots.OpenSnapshotResult, DataOrConflict<Snapshot>> zzdz = null;
    private static final PendingResultUtil.ResultConverter<Snapshots.LoadSnapshotsResult, SnapshotMetadataBuffer> zzea = null;

    /* JADX INFO: loaded from: classes4.dex */
    public static class DataOrConflict<T> {
        private final T data;
        private final SnapshotConflict zzeg;

        DataOrConflict(@Nullable T t, @Nullable SnapshotConflict snapshotConflict) {
            this.data = t;
            this.zzeg = snapshotConflict;
        }

        @Nullable
        public SnapshotConflict getConflict() {
            if (isConflict()) {
                return this.zzeg;
            }
            throw new IllegalStateException("getConflict called when there is no conflict.");
        }

        @Nullable
        public T getData() {
            if (isConflict()) {
                throw new IllegalStateException("getData called when there is a conflict.");
            }
            return this.data;
        }

        public boolean isConflict() {
            return this.zzeg != null;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class SnapshotConflict {
        private final Snapshot zzeh;
        private final String zzei;
        private final Snapshot zzej;
        private final SnapshotContents zzek;

        SnapshotConflict(@NonNull Snapshot snapshot, @NonNull String str, @NonNull Snapshot snapshot2, @NonNull SnapshotContents snapshotContents) {
            this.zzeh = snapshot;
            this.zzei = str;
            this.zzej = snapshot2;
            this.zzek = snapshotContents;
        }

        public String getConflictId() {
            return this.zzei;
        }

        public Snapshot getConflictingSnapshot() {
            return this.zzej;
        }

        public SnapshotContents getResolutionSnapshotContents() {
            return this.zzek;
        }

        public Snapshot getSnapshot() {
            return this.zzeh;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class SnapshotContentUnavailableApiException extends ApiException {
        protected final SnapshotMetadata metadata;

        /* JADX WARN: Illegal instructions before constructor call */
        SnapshotContentUnavailableApiException(@NonNull Status status, @NonNull SnapshotMetadata snapshotMetadata) {
            Logger.d("PlayGamesServices|SafeDK: Execution> Lcom/google/android/gms/games/SnapshotsClient$SnapshotContentUnavailableApiException;-><init>(Lcom/google/android/gms/common/api/Status;Lcom/google/android/gms/games/snapshot/SnapshotMetadata;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(status, snapshotMetadata, startTimeStats);
            startTimeStats.stopMeasure("Lcom/google/android/gms/games/SnapshotsClient$SnapshotContentUnavailableApiException;-><init>(Lcom/google/android/gms/common/api/Status;Lcom/google/android/gms/games/snapshot/SnapshotMetadata;)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private SnapshotContentUnavailableApiException(Status p1, SnapshotMetadata p2, StartTimeStats p3) {
            super("SafeDK: SDK com.google.android.gms.games has been disabled");
            Logger.d("PlayGamesServices|SafeDK: Execution> Lcom/google/android/gms/games/SnapshotsClient$SnapshotContentUnavailableApiException;-><init>(Lcom/google/android/gms/common/api/Status;Lcom/google/android/gms/games/snapshot/SnapshotMetadata;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.games|Lcom/google/android/gms/games/SnapshotsClient$SnapshotContentUnavailableApiException;-><init>(Lcom/google/android/gms/common/api/Status;Lcom/google/android/gms/games/snapshot/SnapshotMetadata;)V")) {
            } else {
                super(p1);
                this.metadata = p2;
            }
        }

        public SnapshotMetadata getSnapshotMetadata() {
            Logger.d("PlayGamesServices|SafeDK: Execution> Lcom/google/android/gms/games/SnapshotsClient$SnapshotContentUnavailableApiException;->getSnapshotMetadata()Lcom/google/android/gms/games/snapshot/SnapshotMetadata;");
            if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/SnapshotsClient$SnapshotContentUnavailableApiException;->getSnapshotMetadata()Lcom/google/android/gms/games/snapshot/SnapshotMetadata;");
            SnapshotMetadata snapshotMetadataSafedk_SnapshotsClient$SnapshotContentUnavailableApiException_getSnapshotMetadata_68996620c34b8205dc53e3d6074e0bf3 = safedk_SnapshotsClient$SnapshotContentUnavailableApiException_getSnapshotMetadata_68996620c34b8205dc53e3d6074e0bf3();
            startTimeStats.stopMeasure("Lcom/google/android/gms/games/SnapshotsClient$SnapshotContentUnavailableApiException;->getSnapshotMetadata()Lcom/google/android/gms/games/snapshot/SnapshotMetadata;");
            return snapshotMetadataSafedk_SnapshotsClient$SnapshotContentUnavailableApiException_getSnapshotMetadata_68996620c34b8205dc53e3d6074e0bf3;
        }

        public SnapshotMetadata safedk_SnapshotsClient$SnapshotContentUnavailableApiException_getSnapshotMetadata_68996620c34b8205dc53e3d6074e0bf3() {
            return this.metadata;
        }
    }

    static {
        Logger.d("PlayGamesServices|SafeDK: Execution> Lcom/google/android/gms/games/SnapshotsClient;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/SnapshotsClient;-><clinit>()V");
        safedk_SnapshotsClient_clinit_e70cd11eafd4e2576d00c3dba8ec2a27();
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/SnapshotsClient;-><clinit>()V");
    }

    SnapshotsClient(@NonNull Activity activity, @NonNull Games.GamesOptions gamesOptions) {
        super(activity, gamesOptions);
    }

    SnapshotsClient(@NonNull Context context, @NonNull Games.GamesOptions gamesOptions) {
        super(context, gamesOptions);
    }

    @Nullable
    public static SnapshotMetadata getSnapshotFromBundle(@NonNull Bundle bundle) {
        return Games.Snapshots.getSnapshotFromBundle(bundle);
    }

    static void safedk_SnapshotsClient_clinit_e70cd11eafd4e2576d00c3dba8ec2a27() {
        zzdu = new zzby();
        zzdv = new zzbz();
        zzdw = new zzca();
        zzdx = new zzcb();
        zzdy = new zzcc();
        zzdz = new zzbt();
        zzea = new zzbu();
    }

    private static Task<DataOrConflict<Snapshot>> zzc(@NonNull PendingResult<Snapshots.OpenSnapshotResult> pendingResult) {
        return com.google.android.gms.games.internal.zzi.zza(pendingResult, zzdy, zzdz, zzdx, zzdu);
    }

    public Task<SnapshotMetadata> commitAndClose(@NonNull Snapshot snapshot, @NonNull SnapshotMetadataChange snapshotMetadataChange) {
        return com.google.android.gms.games.internal.zzi.toTask(Games.Snapshots.commitAndClose(asGoogleApiClient(), snapshot, snapshotMetadataChange), zzdw);
    }

    public Task<String> delete(@NonNull SnapshotMetadata snapshotMetadata) {
        return com.google.android.gms.games.internal.zzi.toTask(Games.Snapshots.delete(asGoogleApiClient(), snapshotMetadata), zzdv);
    }

    public Task<Void> discardAndClose(@NonNull Snapshot snapshot) {
        return doWrite(new zzbx(this, snapshot));
    }

    public Task<Integer> getMaxCoverImageSize() {
        return doRead(new zzbv(this));
    }

    public Task<Integer> getMaxDataSize() {
        return doRead(new zzbs(this));
    }

    public Task<Intent> getSelectSnapshotIntent(@NonNull String str, boolean z, boolean z2, int i) {
        return doRead(new zzbw(this, str, z, z2, i));
    }

    public Task<AnnotatedData<SnapshotMetadataBuffer>> load(boolean z) {
        return com.google.android.gms.games.internal.zzi.zzb(Games.Snapshots.load(asGoogleApiClient(), z), zzea);
    }

    public Task<DataOrConflict<Snapshot>> open(@NonNull SnapshotMetadata snapshotMetadata) {
        return zzc(Games.Snapshots.open(asGoogleApiClient(), snapshotMetadata));
    }

    public Task<DataOrConflict<Snapshot>> open(@NonNull SnapshotMetadata snapshotMetadata, int i) {
        return zzc(Games.Snapshots.open(asGoogleApiClient(), snapshotMetadata, i));
    }

    public Task<DataOrConflict<Snapshot>> open(@NonNull String str, boolean z) {
        return zzc(Games.Snapshots.open(asGoogleApiClient(), str, z));
    }

    public Task<DataOrConflict<Snapshot>> open(@NonNull String str, boolean z, int i) {
        return zzc(Games.Snapshots.open(asGoogleApiClient(), str, z, i));
    }

    public Task<DataOrConflict<Snapshot>> resolveConflict(@NonNull String str, @NonNull Snapshot snapshot) {
        return zzc(Games.Snapshots.resolveConflict(asGoogleApiClient(), str, snapshot));
    }

    public Task<DataOrConflict<Snapshot>> resolveConflict(@NonNull String str, @NonNull String str2, @NonNull SnapshotMetadataChange snapshotMetadataChange, @NonNull SnapshotContents snapshotContents) {
        return zzc(Games.Snapshots.resolveConflict(asGoogleApiClient(), str, str2, snapshotMetadataChange, snapshotContents));
    }
}
