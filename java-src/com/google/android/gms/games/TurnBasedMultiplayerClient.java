package com.google.android.gms.games;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.IntRange;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.common.internal.PendingResultUtil;
import com.google.android.gms.games.multiplayer.ParticipantResult;
import com.google.android.gms.games.multiplayer.turnbased.LoadMatchesResponse;
import com.google.android.gms.games.multiplayer.turnbased.TurnBasedMatch;
import com.google.android.gms.games.multiplayer.turnbased.TurnBasedMatchConfig;
import com.google.android.gms.games.multiplayer.turnbased.TurnBasedMatchUpdateCallback;
import com.google.android.gms.games.multiplayer.turnbased.TurnBasedMultiplayer;
import com.google.android.gms.tasks.Task;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class TurnBasedMultiplayerClient extends com.google.android.gms.internal.games.zzu {
    private static final com.google.android.gms.games.internal.zzp<TurnBasedMatch> zzel = null;
    private static final PendingResultUtil.ResultConverter<TurnBasedMultiplayer.LoadMatchesResult, LoadMatchesResponse> zzem = null;
    private static final com.google.android.gms.games.internal.zzq<TurnBasedMultiplayer.LoadMatchesResult> zzen = null;
    private static final PendingResultUtil.ResultConverter<TurnBasedMultiplayer.LoadMatchResult, TurnBasedMatch> zzeo = null;
    private static final PendingResultUtil.ResultConverter<TurnBasedMultiplayer.CancelMatchResult, String> zzep = null;
    private static final com.google.android.gms.games.internal.zzr zzeq = null;
    private static final PendingResultUtil.ResultConverter<TurnBasedMultiplayer.LeaveMatchResult, Void> zzer = null;
    private static final PendingResultUtil.ResultConverter<TurnBasedMultiplayer.LeaveMatchResult, TurnBasedMatch> zzes = null;
    private static final com.google.android.gms.games.internal.zzr zzet = null;
    private static final PendingResultUtil.ResultConverter<TurnBasedMultiplayer.UpdateMatchResult, TurnBasedMatch> zzeu = null;
    private static final PendingResultUtil.ResultConverter<TurnBasedMultiplayer.InitiateMatchResult, TurnBasedMatch> zzev = null;

    public static class MatchOutOfDateApiException extends ApiException {
        protected final TurnBasedMatch match;

        /* JADX WARN: Illegal instructions before constructor call */
        MatchOutOfDateApiException(@NonNull Status status, @NonNull TurnBasedMatch turnBasedMatch) {
            Logger.d("PlayGamesServices|SafeDK: Execution> Lcom/google/android/gms/games/TurnBasedMultiplayerClient$MatchOutOfDateApiException;-><init>(Lcom/google/android/gms/common/api/Status;Lcom/google/android/gms/games/multiplayer/turnbased/TurnBasedMatch;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(status, turnBasedMatch, startTimeStats);
            startTimeStats.stopMeasure("Lcom/google/android/gms/games/TurnBasedMultiplayerClient$MatchOutOfDateApiException;-><init>(Lcom/google/android/gms/common/api/Status;Lcom/google/android/gms/games/multiplayer/turnbased/TurnBasedMatch;)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private MatchOutOfDateApiException(Status p1, TurnBasedMatch p2, StartTimeStats p3) {
            super("SafeDK: SDK com.google.android.gms.games has been disabled");
            Logger.d("PlayGamesServices|SafeDK: Execution> Lcom/google/android/gms/games/TurnBasedMultiplayerClient$MatchOutOfDateApiException;-><init>(Lcom/google/android/gms/common/api/Status;Lcom/google/android/gms/games/multiplayer/turnbased/TurnBasedMatch;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.games|Lcom/google/android/gms/games/TurnBasedMultiplayerClient$MatchOutOfDateApiException;-><init>(Lcom/google/android/gms/common/api/Status;Lcom/google/android/gms/games/multiplayer/turnbased/TurnBasedMatch;)V")) {
            } else {
                super(p1);
                this.match = p2;
            }
        }

        public TurnBasedMatch getMatch() {
            Logger.d("PlayGamesServices|SafeDK: Execution> Lcom/google/android/gms/games/TurnBasedMultiplayerClient$MatchOutOfDateApiException;->getMatch()Lcom/google/android/gms/games/multiplayer/turnbased/TurnBasedMatch;");
            if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/TurnBasedMultiplayerClient$MatchOutOfDateApiException;->getMatch()Lcom/google/android/gms/games/multiplayer/turnbased/TurnBasedMatch;");
            TurnBasedMatch turnBasedMatchSafedk_TurnBasedMultiplayerClient$MatchOutOfDateApiException_getMatch_ed1f57afc95c7d76316d4645542c4d2e = safedk_TurnBasedMultiplayerClient$MatchOutOfDateApiException_getMatch_ed1f57afc95c7d76316d4645542c4d2e();
            startTimeStats.stopMeasure("Lcom/google/android/gms/games/TurnBasedMultiplayerClient$MatchOutOfDateApiException;->getMatch()Lcom/google/android/gms/games/multiplayer/turnbased/TurnBasedMatch;");
            return turnBasedMatchSafedk_TurnBasedMultiplayerClient$MatchOutOfDateApiException_getMatch_ed1f57afc95c7d76316d4645542c4d2e;
        }

        public TurnBasedMatch safedk_TurnBasedMultiplayerClient$MatchOutOfDateApiException_getMatch_ed1f57afc95c7d76316d4645542c4d2e() {
            return this.match;
        }
    }

    static {
        Logger.d("PlayGamesServices|SafeDK: Execution> Lcom/google/android/gms/games/TurnBasedMultiplayerClient;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/TurnBasedMultiplayerClient;-><clinit>()V");
        safedk_TurnBasedMultiplayerClient_clinit_c00efea8f5598d1a421f4acfbd2f342e();
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/TurnBasedMultiplayerClient;-><clinit>()V");
    }

    TurnBasedMultiplayerClient(@NonNull Activity activity, @NonNull Games.GamesOptions gamesOptions) {
        super(activity, gamesOptions);
    }

    TurnBasedMultiplayerClient(@NonNull Context context, @NonNull Games.GamesOptions gamesOptions) {
        super(context, gamesOptions);
    }

    static void safedk_TurnBasedMultiplayerClient_clinit_c00efea8f5598d1a421f4acfbd2f342e() {
        zzel = new zzcv();
        zzem = new zzce();
        zzen = new zzcf();
        zzeo = new zzcg();
        zzep = new zzch();
        zzeq = new zzci();
        zzer = new zzcj();
        zzes = new zzck();
        zzet = new zzcl();
        zzeu = new zzcm();
        zzev = new zzcn();
    }

    private static Task<Void> zzd(@NonNull PendingResult<TurnBasedMultiplayer.LeaveMatchResult> pendingResult) {
        return com.google.android.gms.games.internal.zzi.zza(pendingResult, zzeq, zzer, zzes, zzel);
    }

    private static Task<TurnBasedMatch> zze(@NonNull PendingResult<TurnBasedMultiplayer.UpdateMatchResult> pendingResult) {
        return com.google.android.gms.games.internal.zzi.zza(pendingResult, zzet, zzeu, zzeu, zzel);
    }

    public Task<TurnBasedMatch> acceptInvitation(@NonNull String str) {
        return com.google.android.gms.games.internal.zzi.toTask(Games.TurnBasedMultiplayer.acceptInvitation(asGoogleApiClient(), str), zzev);
    }

    public Task<String> cancelMatch(@NonNull String str) {
        return com.google.android.gms.games.internal.zzi.toTask(Games.TurnBasedMultiplayer.cancelMatch(asGoogleApiClient(), str), zzep);
    }

    public Task<TurnBasedMatch> createMatch(@NonNull TurnBasedMatchConfig turnBasedMatchConfig) {
        return com.google.android.gms.games.internal.zzi.toTask(Games.TurnBasedMultiplayer.createMatch(asGoogleApiClient(), turnBasedMatchConfig), zzev);
    }

    public Task<Void> declineInvitation(@NonNull String str) {
        return doWrite(new zzcr(this, str));
    }

    public Task<Void> dismissInvitation(@NonNull String str) {
        return doWrite(new zzcs(this, str));
    }

    public Task<Void> dismissMatch(@NonNull String str) {
        return doWrite(new zzcu(this, str));
    }

    public Task<TurnBasedMatch> finishMatch(@NonNull String str) {
        return zze(Games.TurnBasedMultiplayer.finishMatch(asGoogleApiClient(), str));
    }

    public Task<TurnBasedMatch> finishMatch(@NonNull String str, @Nullable byte[] bArr, @Nullable List<ParticipantResult> list) {
        return zze(Games.TurnBasedMultiplayer.finishMatch(asGoogleApiClient(), str, bArr, list));
    }

    public Task<TurnBasedMatch> finishMatch(@NonNull String str, @Nullable byte[] bArr, @Nullable ParticipantResult... participantResultArr) {
        return zze(Games.TurnBasedMultiplayer.finishMatch(asGoogleApiClient(), str, bArr, participantResultArr));
    }

    public Task<Intent> getInboxIntent() {
        return doRead(new zzcd(this));
    }

    public Task<Integer> getMaxMatchDataSize() {
        return doRead(new zzct(this));
    }

    public Task<Intent> getSelectOpponentsIntent(@IntRange(from = 1) int i, @IntRange(from = 1) int i2) {
        return getSelectOpponentsIntent(i, i2, true);
    }

    public Task<Intent> getSelectOpponentsIntent(@IntRange(from = 1) int i, @IntRange(from = 1) int i2, boolean z) {
        return doRead(new zzcq(this, i, i2, z));
    }

    public Task<Void> leaveMatch(@NonNull String str) {
        return zzd(Games.TurnBasedMultiplayer.leaveMatch(asGoogleApiClient(), str));
    }

    public Task<Void> leaveMatchDuringTurn(@NonNull String str, @Nullable String str2) {
        return zzd(Games.TurnBasedMultiplayer.leaveMatchDuringTurn(asGoogleApiClient(), str, str2));
    }

    public Task<AnnotatedData<TurnBasedMatch>> loadMatch(@NonNull String str) {
        return com.google.android.gms.games.internal.zzi.zza(Games.TurnBasedMultiplayer.loadMatch(asGoogleApiClient(), str), zzeo);
    }

    public Task<AnnotatedData<LoadMatchesResponse>> loadMatchesByStatus(int i, @NonNull int[] iArr) {
        return com.google.android.gms.games.internal.zzi.zza(Games.TurnBasedMultiplayer.loadMatchesByStatus(asGoogleApiClient(), i, iArr), zzem, zzen);
    }

    public Task<AnnotatedData<LoadMatchesResponse>> loadMatchesByStatus(@NonNull int[] iArr) {
        return com.google.android.gms.games.internal.zzi.zza(Games.TurnBasedMultiplayer.loadMatchesByStatus(asGoogleApiClient(), iArr), zzem, zzen);
    }

    public Task<Void> registerTurnBasedMatchUpdateCallback(@NonNull TurnBasedMatchUpdateCallback turnBasedMatchUpdateCallback) {
        ListenerHolder<L> listenerHolderRegisterListener = registerListener(turnBasedMatchUpdateCallback, TurnBasedMatchUpdateCallback.class.getSimpleName());
        return doRegisterEventListener(new zzco(this, listenerHolderRegisterListener, listenerHolderRegisterListener), new zzcp(this, listenerHolderRegisterListener.getListenerKey()));
    }

    public Task<TurnBasedMatch> rematch(@NonNull String str) {
        return com.google.android.gms.games.internal.zzi.toTask(Games.TurnBasedMultiplayer.rematch(asGoogleApiClient(), str), zzev);
    }

    public Task<TurnBasedMatch> takeTurn(@NonNull String str, @Nullable byte[] bArr, @Nullable String str2) {
        return zze(Games.TurnBasedMultiplayer.takeTurn(asGoogleApiClient(), str, bArr, str2));
    }

    public Task<TurnBasedMatch> takeTurn(@NonNull String str, @Nullable byte[] bArr, @Nullable String str2, @Nullable List<ParticipantResult> list) {
        return zze(Games.TurnBasedMultiplayer.takeTurn(asGoogleApiClient(), str, bArr, str2, list));
    }

    public Task<TurnBasedMatch> takeTurn(@NonNull String str, @Nullable byte[] bArr, @Nullable String str2, @Nullable ParticipantResult... participantResultArr) {
        return zze(Games.TurnBasedMultiplayer.takeTurn(asGoogleApiClient(), str, bArr, str2, participantResultArr));
    }

    public Task<Boolean> unregisterTurnBasedMatchUpdateCallback(@NonNull TurnBasedMatchUpdateCallback turnBasedMatchUpdateCallback) {
        return doUnregisterEventListener(ListenerHolders.createListenerKey(turnBasedMatchUpdateCallback, TurnBasedMatchUpdateCallback.class.getSimpleName()));
    }
}
