package com.outfit7.funnetworks.game;

import android.app.Activity;
import android.content.Intent;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.games.Games;
import com.google.android.gms.games.Players;
import com.google.android.gms.games.achievement.Achievements;
import com.google.android.gms.games.leaderboard.LeaderboardScore;
import com.google.android.gms.games.leaderboard.Leaderboards;
import com.outfit7.funnetworks.Analytics;
import com.outfit7.funnetworks.AppleConstantsExtended;
import com.outfit7.talkingfriends.event.ActivityResult;
import com.outfit7.talkingfriends.event.CommonEvents;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.event.EventListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class GoogleGameCenter implements GameCenter, EventListener, GameHelper.GameHelperListener {
    private static final int REQUEST_CODE = 5001;
    private Activity activity;
    private final EventBus eventBus;
    protected GameHelper mHelper;

    public static Intent safedk_Achievements_getAchievementsIntent_8a7534354f10b56ac14072fd26f99bf2(Achievements p0, GoogleApiClient p1) {
        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/achievement/Achievements;->getAchievementsIntent(Lcom/google/android/gms/common/api/GoogleApiClient;)Landroid/content/Intent;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            return (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/achievement/Achievements;->getAchievementsIntent(Lcom/google/android/gms/common/api/GoogleApiClient;)Landroid/content/Intent;");
        Intent achievementsIntent = p0.getAchievementsIntent(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/achievement/Achievements;->getAchievementsIntent(Lcom/google/android/gms/common/api/GoogleApiClient;)Landroid/content/Intent;");
        return achievementsIntent;
    }

    public static void safedk_Achievements_increment_b9d87fcbdec1bd195b4348acf78139c6(Achievements p0, GoogleApiClient p1, String p2, int p3) {
        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/achievement/Achievements;->increment(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;I)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/achievement/Achievements;->increment(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;I)V");
            p0.increment(p1, p2, p3);
            startTimeStats.stopMeasure("Lcom/google/android/gms/games/achievement/Achievements;->increment(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;I)V");
        }
    }

    public static void safedk_Achievements_setSteps_85ce6273f60ef9151c4df3fd1df96448(Achievements p0, GoogleApiClient p1, String p2, int p3) {
        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/achievement/Achievements;->setSteps(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;I)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/achievement/Achievements;->setSteps(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;I)V");
            p0.setSteps(p1, p2, p3);
            startTimeStats.stopMeasure("Lcom/google/android/gms/games/achievement/Achievements;->setSteps(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;I)V");
        }
    }

    public static void safedk_Achievements_unlock_4759a70b8c99e229bb3b42885f004630(Achievements p0, GoogleApiClient p1, String p2) {
        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/achievement/Achievements;->unlock(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/achievement/Achievements;->unlock(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;)V");
            p0.unlock(p1, p2);
            startTimeStats.stopMeasure("Lcom/google/android/gms/games/achievement/Achievements;->unlock(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;)V");
        }
    }

    public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public static boolean safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(GoogleApiClient p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/GoogleApiClient;->isConnected()Z");
        if (p0 == null) {
            return false;
        }
        return p0.isConnected();
    }

    public static Intent safedk_Leaderboards_getAllLeaderboardsIntent_4362ba4c5e54026393c28c0022ead8e9(Leaderboards p0, GoogleApiClient p1) {
        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/leaderboard/Leaderboards;->getAllLeaderboardsIntent(Lcom/google/android/gms/common/api/GoogleApiClient;)Landroid/content/Intent;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            return (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/leaderboard/Leaderboards;->getAllLeaderboardsIntent(Lcom/google/android/gms/common/api/GoogleApiClient;)Landroid/content/Intent;");
        Intent allLeaderboardsIntent = p0.getAllLeaderboardsIntent(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/leaderboard/Leaderboards;->getAllLeaderboardsIntent(Lcom/google/android/gms/common/api/GoogleApiClient;)Landroid/content/Intent;");
        return allLeaderboardsIntent;
    }

    public static Intent safedk_Leaderboards_getLeaderboardIntent_ba72234ee7653eb33f4735558c940c08(Leaderboards p0, GoogleApiClient p1, String p2) {
        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/leaderboard/Leaderboards;->getLeaderboardIntent(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;)Landroid/content/Intent;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            return (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/leaderboard/Leaderboards;->getLeaderboardIntent(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;)Landroid/content/Intent;");
        Intent leaderboardIntent = p0.getLeaderboardIntent(p1, p2);
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/leaderboard/Leaderboards;->getLeaderboardIntent(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;)Landroid/content/Intent;");
        return leaderboardIntent;
    }

    public static PendingResult safedk_Leaderboards_loadCurrentPlayerLeaderboardScore_690e976494423e3459a5672ed510901d(Leaderboards p0, GoogleApiClient p1, String p2, int p3, int p4) {
        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/leaderboard/Leaderboards;->loadCurrentPlayerLeaderboardScore(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;II)Lcom/google/android/gms/common/api/PendingResult;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/leaderboard/Leaderboards;->loadCurrentPlayerLeaderboardScore(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;II)Lcom/google/android/gms/common/api/PendingResult;");
        PendingResult<Leaderboards.LoadPlayerScoreResult> pendingResultLoadCurrentPlayerLeaderboardScore = p0.loadCurrentPlayerLeaderboardScore(p1, p2, p3, p4);
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/leaderboard/Leaderboards;->loadCurrentPlayerLeaderboardScore(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;II)Lcom/google/android/gms/common/api/PendingResult;");
        return pendingResultLoadCurrentPlayerLeaderboardScore;
    }

    public static void safedk_Leaderboards_submitScore_798f526189638c605e2caaf336d8c829(Leaderboards p0, GoogleApiClient p1, String p2, long p3) {
        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/leaderboard/Leaderboards;->submitScore(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;J)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/leaderboard/Leaderboards;->submitScore(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;J)V");
            p0.submitScore(p1, p2, p3);
            startTimeStats.stopMeasure("Lcom/google/android/gms/games/leaderboard/Leaderboards;->submitScore(Lcom/google/android/gms/common/api/GoogleApiClient;Ljava/lang/String;J)V");
        }
    }

    public static void safedk_PendingResult_setResultCallback_0a980a96f2fd77f4ec07da893c8b27b5(PendingResult p0, ResultCallback p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/PendingResult;->setResultCallback(Lcom/google/android/gms/common/api/ResultCallback;)V");
        if (p0 == null) {
            return;
        }
        p0.setResultCallback(p1);
    }

    public static String safedk_Players_getCurrentPlayerId_fa8fc82f2c0fb96699ef9e71915f93c1(Players p0, GoogleApiClient p1) {
        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/Players;->getCurrentPlayerId(Lcom/google/android/gms/common/api/GoogleApiClient;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/Players;->getCurrentPlayerId(Lcom/google/android/gms/common/api/GoogleApiClient;)Ljava/lang/String;");
        String currentPlayerId = p0.getCurrentPlayerId(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/Players;->getCurrentPlayerId(Lcom/google/android/gms/common/api/GoogleApiClient;)Ljava/lang/String;");
        return currentPlayerId;
    }

    public static Achievements safedk_getSField_Achievements_Achievements_c891f0e45e5a9deec8603db540de4e0c() {
        Logger.d("PlayGamesServices|SafeDK: SField> Lcom/google/android/gms/games/Games;->Achievements:Lcom/google/android/gms/games/achievement/Achievements;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/Games;->Achievements:Lcom/google/android/gms/games/achievement/Achievements;");
        Achievements achievements = Games.Achievements;
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/Games;->Achievements:Lcom/google/android/gms/games/achievement/Achievements;");
        return achievements;
    }

    public static Leaderboards safedk_getSField_Leaderboards_Leaderboards_1a739feca1f3784bbdd5610f3b21b88e() {
        Logger.d("PlayGamesServices|SafeDK: SField> Lcom/google/android/gms/games/Games;->Leaderboards:Lcom/google/android/gms/games/leaderboard/Leaderboards;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/Games;->Leaderboards:Lcom/google/android/gms/games/leaderboard/Leaderboards;");
        Leaderboards leaderboards = Games.Leaderboards;
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/Games;->Leaderboards:Lcom/google/android/gms/games/leaderboard/Leaderboards;");
        return leaderboards;
    }

    public static Players safedk_getSField_Players_Players_c61f56967c147f75b9f0aefb63c74501() {
        Logger.d("PlayGamesServices|SafeDK: SField> Lcom/google/android/gms/games/Games;->Players:Lcom/google/android/gms/games/Players;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/Games;->Players:Lcom/google/android/gms/games/Players;");
        Players players = Games.Players;
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/Games;->Players:Lcom/google/android/gms/games/Players;");
        return players;
    }

    public GoogleGameCenter(Activity activity, EventBus eventBus) {
        this.activity = activity;
        this.eventBus = eventBus;
        eventBus.addListener(-5, this);
        eventBus.addListener(-3, this);
        eventBus.addListener(-4, this);
        eventBus.addListener(-9, this);
    }

    public void onCreate() {
        this.mHelper = new GameHelper(this.activity, 1);
        this.mHelper.setMaxAutoSignInAttempts(0);
        this.mHelper.setup(this);
    }

    public void onStart() {
        this.mHelper.onStart(this.activity);
    }

    public void onStop() {
        this.mHelper.onStop();
    }

    public void onActivityResult(int request, int response, Intent data) {
        if (request == REQUEST_CODE && response == 10001) {
            this.mHelper.disconnect();
            onSignInFailed();
        } else {
            this.mHelper.onActivityResult(request, response, data);
        }
    }

    public GoogleApiClient getApiClient() {
        try {
            if (this.mHelper != null) {
                return this.mHelper.getApiClient();
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    public boolean isSignedIn() {
        return this.mHelper.isSignedIn();
    }

    public void beginUserInitiatedSignIn() {
        this.mHelper.beginUserInitiatedSignIn();
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public void signOut() {
        this.mHelper.signOut();
    }

    protected void showAlert(String message) {
        this.mHelper.makeSimpleDialog(message).show();
    }

    protected void showAlert(String title, String message) {
        this.mHelper.makeSimpleDialog(title, message).show();
    }

    protected String getInvitationId() {
        return this.mHelper.getInvitationId();
    }

    protected void reconnectClient() {
        this.mHelper.reconnectClient();
    }

    protected boolean hasSignInError() {
        return this.mHelper.hasSignInError();
    }

    protected GameHelper.SignInFailureReason getSignInError() {
        return this.mHelper.getSignInError();
    }

    @Override // com.outfit7.funnetworks.game.GameHelper.GameHelperListener
    public void onSignInFailed() {
        this.eventBus.fireEvent(-500);
    }

    @Override // com.outfit7.funnetworks.game.GameHelper.GameHelperListener
    public void onSignInSucceeded() {
        this.eventBus.fireEvent(CommonEvents.GAME_SIGN_IN_SUCCEEDED);
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public boolean isConnected() {
        return getApiClient() != null && safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(getApiClient());
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public String getPlayerId() {
        if (!isConnected()) {
            return null;
        }
        try {
            return safedk_Players_getCurrentPlayerId_fa8fc82f2c0fb96699ef9e71915f93c1(safedk_getSField_Players_Players_c61f56967c147f75b9f0aefb63c74501(), this.mHelper.getApiClient());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public boolean signIn() {
        if (isSignedIn()) {
            return false;
        }
        beginUserInitiatedSignIn();
        return true;
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public void unlockAchievement(int resId) {
        String id = this.activity.getResources().getResourceEntryName(resId);
        if (safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(getApiClient())) {
            try {
                safedk_Achievements_unlock_4759a70b8c99e229bb3b42885f004630(safedk_getSField_Achievements_Achievements_c891f0e45e5a9deec8603db540de4e0c(), getApiClient(), this.activity.getString(resId));
                Analytics.logEvent(AppleConstantsExtended.kFlurryEventAchievement, "aid", id, "gcuser", "1");
                return;
            } catch (Exception e) {
                e.printStackTrace();
                Analytics.logEvent(AppleConstantsExtended.kFlurryEventAchievement, "aid", id, "gcuser", "0");
                return;
            }
        }
        Analytics.logEvent(AppleConstantsExtended.kFlurryEventAchievement, "aid", id, "gcuser", "0");
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public void incrementAchievement(int resId, int steps, float percent) {
        if (safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(getApiClient())) {
            try {
                safedk_Achievements_increment_b9d87fcbdec1bd195b4348acf78139c6(safedk_getSField_Achievements_Achievements_c891f0e45e5a9deec8603db540de4e0c(), getApiClient(), this.activity.getString(resId), steps);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public void setAchievementSteps(int resId, int steps, float percent) {
        if (safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(getApiClient())) {
            try {
                safedk_Achievements_setSteps_85ce6273f60ef9151c4df3fd1df96448(safedk_getSField_Achievements_Achievements_c891f0e45e5a9deec8603db540de4e0c(), getApiClient(), this.activity.getString(resId), steps);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public void submitScore(int resId, long score, long altscore) {
        String id = this.activity.getResources().getResourceEntryName(resId);
        if (safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(getApiClient())) {
            try {
                safedk_Leaderboards_submitScore_798f526189638c605e2caaf336d8c829(safedk_getSField_Leaderboards_Leaderboards_1a739feca1f3784bbdd5610f3b21b88e(), getApiClient(), this.activity.getString(resId), score);
                Analytics.logEvent("Leaderboard", "lbid", id, "gcuser", "1");
                return;
            } catch (Exception e) {
                e.printStackTrace();
                Analytics.logEvent("Leaderboard", "lbid", id, "gcuser", "0");
                return;
            }
        }
        Analytics.logEvent("Leaderboard", "lbid", id, "gcuser", "0");
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public void getScore(String id, final GameCenter.GameCenterCallback callback) {
        if (safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(getApiClient())) {
            try {
                safedk_PendingResult_setResultCallback_0a980a96f2fd77f4ec07da893c8b27b5(safedk_Leaderboards_loadCurrentPlayerLeaderboardScore_690e976494423e3459a5672ed510901d(safedk_getSField_Leaderboards_Leaderboards_1a739feca1f3784bbdd5610f3b21b88e(), getApiClient(), id, 2, 0), new ResultCallback<Leaderboards.LoadPlayerScoreResult>() { // from class: com.outfit7.funnetworks.game.GoogleGameCenter.1
                    public static long safedk_LeaderboardScore_getRawScore_56a1832401875660168136c76a587857(LeaderboardScore p0) {
                        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/leaderboard/LeaderboardScore;->getRawScore()J");
                        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
                            return 0L;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/leaderboard/LeaderboardScore;->getRawScore()J");
                        long rawScore = p0.getRawScore();
                        startTimeStats.stopMeasure("Lcom/google/android/gms/games/leaderboard/LeaderboardScore;->getRawScore()J");
                        return rawScore;
                    }

                    public static LeaderboardScore safedk_Leaderboards$LoadPlayerScoreResult_getScore_5b3824f7fb75030038aea1e897e9cf96(Leaderboards.LoadPlayerScoreResult p0) {
                        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/leaderboard/Leaderboards$LoadPlayerScoreResult;->getScore()Lcom/google/android/gms/games/leaderboard/LeaderboardScore;");
                        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/leaderboard/Leaderboards$LoadPlayerScoreResult;->getScore()Lcom/google/android/gms/games/leaderboard/LeaderboardScore;");
                        LeaderboardScore score = p0.getScore();
                        startTimeStats.stopMeasure("Lcom/google/android/gms/games/leaderboard/Leaderboards$LoadPlayerScoreResult;->getScore()Lcom/google/android/gms/games/leaderboard/LeaderboardScore;");
                        return score;
                    }

                    public static Status safedk_Leaderboards$LoadPlayerScoreResult_getStatus_e4e4bbed3d3d91c3b4ed020e7b568f3a(Leaderboards.LoadPlayerScoreResult p0) {
                        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/leaderboard/Leaderboards$LoadPlayerScoreResult;->getStatus()Lcom/google/android/gms/common/api/Status;");
                        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
                            return (Status) DexBridge.generateEmptyObject("Lcom/google/android/gms/common/api/Status;");
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/leaderboard/Leaderboards$LoadPlayerScoreResult;->getStatus()Lcom/google/android/gms/common/api/Status;");
                        Status status = p0.getStatus();
                        startTimeStats.stopMeasure("Lcom/google/android/gms/games/leaderboard/Leaderboards$LoadPlayerScoreResult;->getStatus()Lcom/google/android/gms/common/api/Status;");
                        return status;
                    }

                    public static int safedk_Status_getStatusCode_b57986864221f09332a58accc1e73845(Status p0) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/Status;->getStatusCode()I");
                        if (p0 == null) {
                            return 0;
                        }
                        return p0.getStatusCode();
                    }

                    @Override // com.google.android.gms.common.api.ResultCallback
                    public void onResult(Leaderboards.LoadPlayerScoreResult loadPlayerScoreResult) {
                        if (loadPlayerScoreResult != null && safedk_Status_getStatusCode_b57986864221f09332a58accc1e73845(safedk_Leaderboards$LoadPlayerScoreResult_getStatus_e4e4bbed3d3d91c3b4ed020e7b568f3a(loadPlayerScoreResult)) == 0 && safedk_Leaderboards$LoadPlayerScoreResult_getScore_5b3824f7fb75030038aea1e897e9cf96(loadPlayerScoreResult) != null) {
                            callback.callback(Long.valueOf(safedk_LeaderboardScore_getRawScore_56a1832401875660168136c76a587857(safedk_Leaderboards$LoadPlayerScoreResult_getScore_5b3824f7fb75030038aea1e897e9cf96(loadPlayerScoreResult))));
                        }
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public boolean openAchievements() {
        if (!isSignedIn()) {
            beginUserInitiatedSignIn();
            return true;
        }
        safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(this.activity, safedk_Achievements_getAchievementsIntent_8a7534354f10b56ac14072fd26f99bf2(safedk_getSField_Achievements_Achievements_c891f0e45e5a9deec8603db540de4e0c(), getApiClient()), REQUEST_CODE);
        return false;
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public boolean openLeaderboards(String id) {
        if (!isSignedIn()) {
            beginUserInitiatedSignIn();
            return true;
        }
        safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(this.activity, id == null ? safedk_Leaderboards_getAllLeaderboardsIntent_4362ba4c5e54026393c28c0022ead8e9(safedk_getSField_Leaderboards_Leaderboards_1a739feca1f3784bbdd5610f3b21b88e(), getApiClient()) : safedk_Leaderboards_getLeaderboardIntent_ba72234ee7653eb33f4735558c940c08(safedk_getSField_Leaderboards_Leaderboards_1a739feca1f3784bbdd5610f3b21b88e(), getApiClient(), id), REQUEST_CODE);
        return false;
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        switch (eventId) {
            case -9:
                ActivityResult result = (ActivityResult) eventData;
                onActivityResult(result.getRequestCode(), result.getResultCode(), result.getData());
                return;
            case -8:
            case -7:
            case -6:
            default:
                throw new IllegalStateException("Unknown eventId=" + eventId);
            case -5:
                onCreate();
                return;
            case -4:
                onStop();
                return;
            case -3:
                onStart();
                return;
        }
    }
}
