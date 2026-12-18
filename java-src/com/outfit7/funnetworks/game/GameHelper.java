package com.outfit7.funnetworks.game;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultCallbacks;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.games.Games;
import com.google.android.gms.games.GamesActivityResultCodes;
import com.google.android.gms.games.multiplayer.Invitation;
import com.google.android.gms.games.multiplayer.Multiplayer;
import com.google.android.gms.games.multiplayer.turnbased.TurnBasedMatch;
import com.google.android.gms.games.request.GameRequest;
import com.google.android.gms.games.request.Requests;
import com.google.android.gms.plus.Account;
import com.google.android.gms.plus.Plus;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.special.SpecialsBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes5.dex */
public class GameHelper implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    public static final int CLIENT_ALL = 7;
    public static final int CLIENT_APPSTATE = 4;
    public static final int CLIENT_GAMES = 1;
    public static final int CLIENT_NONE = 0;
    public static final int CLIENT_PLUS = 2;
    static final int DEFAULT_MAX_SIGN_IN_ATTEMPTS = 3;
    static final int RC_RESOLVE = 9001;
    static final int RC_UNUSED = 9002;
    static final String TAG = "GameHelper";
    Activity mActivity;
    Context mAppContext;
    Invitation mInvitation;
    int mRequestedClients;
    ArrayList<GameRequest> mRequests;
    TurnBasedMatch mTurnBasedMatch;
    private boolean mSetupDone = false;
    private boolean mConnecting = false;
    boolean mExpectingResolution = false;
    boolean mSignInCancelled = false;
    GoogleApiClient.Builder mGoogleApiClientBuilder = null;
    Games.GamesOptions mGamesApiOptions = safedk_Games$GamesOptions$Builder_build_c8c9f91cab49046de9eb7f2ef3cbec73(safedk_Games$GamesOptions_builder_04a89768f979679c7d39e1620e5e7103());
    Plus.PlusOptions mPlusApiOptions = null;
    Api.ApiOptions.NoOptions mAppStateApiOptions = null;
    GoogleApiClient mGoogleApiClient = null;
    boolean mConnectOnStart = true;
    boolean mUserInitiatedSignIn = false;
    ConnectionResult mConnectionResult = null;
    SignInFailureReason mSignInFailureReason = null;
    boolean mShowErrorDialogs = true;
    GameHelperListener mListener = null;
    int mMaxAutoSignInAttempts = 3;
    private final String GAMEHELPER_SHARED_PREFS = "GAMEHELPER_SHARED_PREFS";
    private final String KEY_SIGN_IN_CANCELLATIONS = "KEY_SIGN_IN_CANCELLATIONS";
    Handler mHandler = new Handler();

    /* JADX INFO: loaded from: classes2.dex */
    public interface GameHelperListener {
        void onSignInFailed();

        void onSignInSucceeded();
    }

    public static void safedk_Account_clearDefaultAccount_3ab03fc3853825e2af228a28e818f46a(Account p0, GoogleApiClient p1) {
        Logger.d("GooglePlus|SafeDK: Call> Lcom/google/android/gms/plus/Account;->clearDefaultAccount(Lcom/google/android/gms/common/api/GoogleApiClient;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/Account;->clearDefaultAccount(Lcom/google/android/gms/common/api/GoogleApiClient;)V");
            p0.clearDefaultAccount(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/plus/Account;->clearDefaultAccount(Lcom/google/android/gms/common/api/GoogleApiClient;)V");
        }
    }

    public static Games.GamesOptions safedk_Games$GamesOptions$Builder_build_c8c9f91cab49046de9eb7f2ef3cbec73(Games.GamesOptions.Builder p0) {
        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/Games$GamesOptions$Builder;->build()Lcom/google/android/gms/games/Games$GamesOptions;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/Games$GamesOptions$Builder;->build()Lcom/google/android/gms/games/Games$GamesOptions;");
        Games.GamesOptions gamesOptionsBuild = p0.build();
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/Games$GamesOptions$Builder;->build()Lcom/google/android/gms/games/Games$GamesOptions;");
        return gamesOptionsBuild;
    }

    public static Games.GamesOptions.Builder safedk_Games$GamesOptions_builder_04a89768f979679c7d39e1620e5e7103() {
        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/Games$GamesOptions;->builder()Lcom/google/android/gms/games/Games$GamesOptions$Builder;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/Games$GamesOptions;->builder()Lcom/google/android/gms/games/Games$GamesOptions$Builder;");
        Games.GamesOptions.Builder builder = Games.GamesOptions.builder();
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/Games$GamesOptions;->builder()Lcom/google/android/gms/games/Games$GamesOptions$Builder;");
        return builder;
    }

    public static PendingResult safedk_Games_signOut_f4b70cf67b090b6714f4672d57249a51(GoogleApiClient p0) {
        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/Games;->signOut(Lcom/google/android/gms/common/api/GoogleApiClient;)Lcom/google/android/gms/common/api/PendingResult;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/Games;->signOut(Lcom/google/android/gms/common/api/GoogleApiClient;)Lcom/google/android/gms/common/api/PendingResult;");
        PendingResult<Status> pendingResultSignOut = Games.signOut(p0);
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/Games;->signOut(Lcom/google/android/gms/common/api/GoogleApiClient;)Lcom/google/android/gms/common/api/PendingResult;");
        return pendingResultSignOut;
    }

    public static GoogleApiClient safedk_GoogleApiClient$Builder_build_2b289535861af168c5dbfc4efb0273c1(GoogleApiClient.Builder p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/GoogleApiClient$Builder;->build()Lcom/google/android/gms/common/api/GoogleApiClient;");
        if (p0 == null) {
            return null;
        }
        return p0.build();
    }

    public static void safedk_GoogleApiClient_connect_e94ed8f7f48bbfa4f36b34877974cb2f(GoogleApiClient p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/GoogleApiClient;->connect()V");
        if (p0 == null) {
            return;
        }
        p0.connect();
    }

    public static void safedk_GoogleApiClient_disconnect_3b70e12cc8a4812bfff70a9936b1fc91(GoogleApiClient p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/GoogleApiClient;->disconnect()V");
        if (p0 == null) {
            return;
        }
        p0.disconnect();
    }

    public static boolean safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(GoogleApiClient p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/GoogleApiClient;->isConnected()Z");
        if (p0 == null) {
            return false;
        }
        return p0.isConnected();
    }

    public static void safedk_GoogleApiClient_reconnect_3e6485c2100a923ea7ea178607cac04a(GoogleApiClient p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/GoogleApiClient;->reconnect()V");
        if (p0 == null) {
            return;
        }
        p0.reconnect();
    }

    public static String safedk_Invitation_getInvitationId_4b14d72cc8ec540e38d1763425d5d1f0(Invitation p0) {
        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/multiplayer/Invitation;->getInvitationId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/multiplayer/Invitation;->getInvitationId()Ljava/lang/String;");
        String invitationId = p0.getInvitationId();
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/multiplayer/Invitation;->getInvitationId()Ljava/lang/String;");
        return invitationId;
    }

    public static void safedk_PendingResult_setResultCallback_0a980a96f2fd77f4ec07da893c8b27b5(PendingResult p0, ResultCallback p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/PendingResult;->setResultCallback(Lcom/google/android/gms/common/api/ResultCallback;)V");
        if (p0 == null) {
            return;
        }
        p0.setResultCallback(p1);
    }

    public static ArrayList safedk_Requests_getGameRequestsFromBundle_a701b7949df63efd2665fc03f602728e(Requests p0, Bundle p1) {
        Logger.d("PlayGamesServices|SafeDK: Call> Lcom/google/android/gms/games/request/Requests;->getGameRequestsFromBundle(Landroid/os/Bundle;)Ljava/util/ArrayList;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            return (ArrayList) DexBridge.generateEmptyObject("Ljava/util/ArrayList;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/request/Requests;->getGameRequestsFromBundle(Landroid/os/Bundle;)Ljava/util/ArrayList;");
        ArrayList<GameRequest> gameRequestsFromBundle = p0.getGameRequestsFromBundle(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/request/Requests;->getGameRequestsFromBundle(Landroid/os/Bundle;)Ljava/util/ArrayList;");
        return gameRequestsFromBundle;
    }

    public static Account safedk_getSField_Account_AccountApi_7e0d549c68ea80e89b5cf851c6bcdb22() {
        Logger.d("GooglePlus|SafeDK: SField> Lcom/google/android/gms/plus/Plus;->AccountApi:Lcom/google/android/gms/plus/Account;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/Plus;->AccountApi:Lcom/google/android/gms/plus/Account;");
        Account account = Plus.AccountApi;
        startTimeStats.stopMeasure("Lcom/google/android/gms/plus/Plus;->AccountApi:Lcom/google/android/gms/plus/Account;");
        return account;
    }

    public static Requests safedk_getSField_Requests_Requests_8dac1482e01971514fce3433f62d0ff7() {
        Logger.d("PlayGamesServices|SafeDK: SField> Lcom/google/android/gms/games/Games;->Requests:Lcom/google/android/gms/games/request/Requests;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/Games;->Requests:Lcom/google/android/gms/games/request/Requests;");
        Requests requests = Games.Requests;
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/Games;->Requests:Lcom/google/android/gms/games/request/Requests;");
        return requests;
    }

    public static Scope safedk_getSField_Scope_SCOPE_GAMES_d36b2a2ed5b46f6da34eef920f313ace() {
        Logger.d("PlayGamesServices|SafeDK: SField> Lcom/google/android/gms/games/Games;->SCOPE_GAMES:Lcom/google/android/gms/common/api/Scope;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.games")) {
            return (Scope) DexBridge.generateEmptyObject("Lcom/google/android/gms/common/api/Scope;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/Games;->SCOPE_GAMES:Lcom/google/android/gms/common/api/Scope;");
        Scope scope = Games.SCOPE_GAMES;
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/Games;->SCOPE_GAMES:Lcom/google/android/gms/common/api/Scope;");
        return scope;
    }

    public static Scope safedk_getSField_Scope_SCOPE_PLUS_LOGIN_7600abfc7d126b7c66cd4c90a74239e9() {
        Logger.d("GooglePlus|SafeDK: SField> Lcom/google/android/gms/plus/Plus;->SCOPE_PLUS_LOGIN:Lcom/google/android/gms/common/api/Scope;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.plus")) {
            return (Scope) DexBridge.generateEmptyObject("Lcom/google/android/gms/common/api/Scope;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/Plus;->SCOPE_PLUS_LOGIN:Lcom/google/android/gms/common/api/Scope;");
        Scope scope = Plus.SCOPE_PLUS_LOGIN;
        startTimeStats.stopMeasure("Lcom/google/android/gms/plus/Plus;->SCOPE_PLUS_LOGIN:Lcom/google/android/gms/common/api/Scope;");
        return scope;
    }

    public GameHelper(Activity activity, int clientsToUse) {
        this.mActivity = null;
        this.mAppContext = null;
        this.mRequestedClients = 0;
        this.mActivity = activity;
        this.mAppContext = activity.getApplicationContext();
        this.mRequestedClients = clientsToUse;
    }

    public void setMaxAutoSignInAttempts(int max) {
        this.mMaxAutoSignInAttempts = max;
    }

    void assertConfigured(String operation) {
        if (!this.mSetupDone) {
            String error = "GameHelper error: Operation attempted without setup: " + operation + ". The setup() method must be called before attempting any other operation.";
            logError(error);
            throw new IllegalStateException(error);
        }
    }

    private void doApiOptionsPreCheck() {
        if (this.mGoogleApiClientBuilder != null) {
            logError("GameHelper: you cannot call set*ApiOptions after the client builder has been created. Call it before calling createApiClientBuilder() or setup().");
            throw new IllegalStateException("GameHelper: you cannot call set*ApiOptions after the client builder has been created. Call it before calling createApiClientBuilder() or setup().");
        }
    }

    public void setGamesApiOptions(Games.GamesOptions options) {
        doApiOptionsPreCheck();
        this.mGamesApiOptions = options;
    }

    public void setAppStateApiOptions(Api.ApiOptions.NoOptions options) {
        doApiOptionsPreCheck();
        this.mAppStateApiOptions = options;
    }

    public void setPlusApiOptions(Plus.PlusOptions options) {
        doApiOptionsPreCheck();
        this.mPlusApiOptions = options;
    }

    public GoogleApiClient.Builder createApiClientBuilder() {
        if (this.mSetupDone) {
            logError("GameHelper: you called GameHelper.createApiClientBuilder() after calling setup. You can only get a client builder BEFORE performing setup.");
            throw new IllegalStateException("GameHelper: you called GameHelper.createApiClientBuilder() after calling setup. You can only get a client builder BEFORE performing setup.");
        }
        GoogleApiClient.Builder builder = new GoogleApiClient.Builder(this.mActivity, this, this);
        if ((this.mRequestedClients & 1) != 0) {
            SpecialsBridge.googleApiClientBuilder_addApi(builder, Games.API, this.mGamesApiOptions);
            SpecialsBridge.googleApiClientBuilder_addScope(builder, safedk_getSField_Scope_SCOPE_GAMES_d36b2a2ed5b46f6da34eef920f313ace());
        }
        if ((this.mRequestedClients & 2) != 0) {
            SpecialsBridge.googleApiClientBuilder_addApi(builder, Plus.API, this.mPlusApiOptions);
            SpecialsBridge.googleApiClientBuilder_addScope(builder, safedk_getSField_Scope_SCOPE_PLUS_LOGIN_7600abfc7d126b7c66cd4c90a74239e9());
        }
        this.mGoogleApiClientBuilder = builder;
        return builder;
    }

    public void setup(GameHelperListener listener) {
        if (this.mSetupDone) {
            logError("GameHelper: you cannot call GameHelper.setup() more than once!");
            throw new IllegalStateException("GameHelper: you cannot call GameHelper.setup() more than once!");
        }
        this.mListener = listener;
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Setup: requested clients: %s", (Object) Integer.valueOf(this.mRequestedClients));
        if (this.mGoogleApiClientBuilder == null) {
            createApiClientBuilder();
        }
        this.mGoogleApiClient = safedk_GoogleApiClient$Builder_build_2b289535861af168c5dbfc4efb0273c1(this.mGoogleApiClientBuilder);
        this.mGoogleApiClientBuilder = null;
        this.mSetupDone = true;
    }

    public GoogleApiClient getApiClient() {
        if (this.mGoogleApiClient == null) {
            throw new IllegalStateException("No GoogleApiClient. Did you call setup()?");
        }
        return this.mGoogleApiClient;
    }

    public boolean isSignedIn() {
        return this.mGoogleApiClient != null && safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(this.mGoogleApiClient);
    }

    public boolean isConnecting() {
        return this.mConnecting;
    }

    public boolean hasSignInError() {
        return this.mSignInFailureReason != null;
    }

    public SignInFailureReason getSignInError() {
        return this.mSignInFailureReason;
    }

    public void setShowErrorDialogs(boolean show) {
        this.mShowErrorDialogs = show;
    }

    public void onStart(Activity act) {
        this.mActivity = act;
        this.mAppContext = act.getApplicationContext();
        com.outfit7.funnetworks.util.Logger.debug(TAG, "onStart");
        assertConfigured("onStart");
        if (this.mConnectOnStart) {
            if (safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(this.mGoogleApiClient)) {
                com.outfit7.funnetworks.util.Logger.warning(TAG, "GameHelper: client was already connected on onStart()");
                return;
            }
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Connecting client");
            this.mConnecting = true;
            safedk_GoogleApiClient_connect_e94ed8f7f48bbfa4f36b34877974cb2f(this.mGoogleApiClient);
            return;
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Not attempting to connect becase mConnectOnStart=false");
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Instead, reporting a sign-in failure");
        this.mHandler.postDelayed(new Runnable() { // from class: com.outfit7.funnetworks.game.GameHelper.1
            @Override // java.lang.Runnable
            public void run() {
                GameHelper.this.notifyListener(false);
            }
        }, 1000L);
    }

    public void onStop() {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "onStop");
        assertConfigured("onStop");
        if (safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(this.mGoogleApiClient)) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Disconnecting client due to onStop");
            safedk_GoogleApiClient_disconnect_3b70e12cc8a4812bfff70a9936b1fc91(this.mGoogleApiClient);
        } else {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Client already disconnected when we got onStop");
        }
        this.mConnecting = false;
        this.mActivity = null;
    }

    public String getInvitationId() {
        if (!safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(this.mGoogleApiClient)) {
            com.outfit7.funnetworks.util.Logger.warning(TAG, "Warning: getInvitationId() should only be called when signed in, that is, after getting onSignInSuceeded()");
        }
        if (this.mInvitation == null) {
            return null;
        }
        return safedk_Invitation_getInvitationId_4b14d72cc8ec540e38d1763425d5d1f0(this.mInvitation);
    }

    public Invitation getInvitation() {
        if (!safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(this.mGoogleApiClient)) {
            com.outfit7.funnetworks.util.Logger.warning(TAG, "Warning: getInvitation() should only be called when signed in, that is, after getting onSignInSuceeded()");
        }
        return this.mInvitation;
    }

    public boolean hasInvitation() {
        return this.mInvitation != null;
    }

    public boolean hasTurnBasedMatch() {
        return this.mTurnBasedMatch != null;
    }

    public boolean hasRequests() {
        return this.mRequests != null;
    }

    public void clearInvitation() {
        this.mInvitation = null;
    }

    public void clearTurnBasedMatch() {
        this.mTurnBasedMatch = null;
    }

    public void clearRequests() {
        this.mRequests = null;
    }

    public TurnBasedMatch getTurnBasedMatch() {
        if (!safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(this.mGoogleApiClient)) {
            com.outfit7.funnetworks.util.Logger.warning(TAG, "Warning: getTurnBasedMatch() should only be called when signed in, that is, after getting onSignInSuceeded()");
        }
        return this.mTurnBasedMatch;
    }

    public ArrayList<GameRequest> getRequests() {
        if (!safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(this.mGoogleApiClient)) {
            com.outfit7.funnetworks.util.Logger.warning(TAG, "Warning: getRequests() should only be called when signed in, that is, after getting onSignInSuceeded()");
        }
        return this.mRequests;
    }

    public void signOut() {
        if (!safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(this.mGoogleApiClient)) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "signOut: was already disconnected, ignoring");
            return;
        }
        if ((this.mRequestedClients & 2) != 0) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Clearing default account on PlusClient");
            safedk_Account_clearDefaultAccount_3ab03fc3853825e2af228a28e818f46a(safedk_getSField_Account_AccountApi_7e0d549c68ea80e89b5cf851c6bcdb22(), this.mGoogleApiClient);
        }
        boolean isGames = (this.mRequestedClients & 1) != 0;
        if (isGames) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Signing out from the Google API Client");
            safedk_PendingResult_setResultCallback_0a980a96f2fd77f4ec07da893c8b27b5(safedk_Games_signOut_f4b70cf67b090b6714f4672d57249a51(this.mGoogleApiClient), new ResultCallbacks<Status>() { // from class: com.outfit7.funnetworks.game.GameHelper.2
                public static String safedk_Status_getStatusMessage_1a34e1954f41accc0a211a147b8f7bc1(Status p0) {
                    Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/Status;->getStatusMessage()Ljava/lang/String;");
                    return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStatusMessage();
                }

                @Override // com.google.android.gms.common.api.ResultCallbacks
                public void onSuccess(@NonNull Status status) {
                    com.outfit7.funnetworks.util.Logger.debug(GameHelper.TAG, "Sign out from Google Games successful: ", (Object) safedk_Status_getStatusMessage_1a34e1954f41accc0a211a147b8f7bc1(status));
                    GameHelper.this.disconnect();
                    GameHelper.this.notifyListener(false);
                }

                @Override // com.google.android.gms.common.api.ResultCallbacks
                public void onFailure(@NonNull Status status) {
                    com.outfit7.funnetworks.util.Logger.debug(GameHelper.TAG, "Sign out from Google Games failed: ", (Object) safedk_Status_getStatusMessage_1a34e1954f41accc0a211a147b8f7bc1(status));
                    GameHelper.this.disconnect();
                }
            });
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Disconnecting client");
        this.mConnectOnStart = false;
        this.mConnecting = false;
        if (!isGames) {
            safedk_GoogleApiClient_disconnect_3b70e12cc8a4812bfff70a9936b1fc91(this.mGoogleApiClient);
        }
    }

    public void onActivityResult(int requestCode, int responseCode, Intent intent) {
        String responseCodeString = null;
        if (com.outfit7.funnetworks.util.Logger.isDebugEnabled()) {
            responseCodeString = GameHelperUtils.activityResponseCodeToString(responseCode);
            com.outfit7.funnetworks.util.Logger.debug(TAG, "onActivityResult: req=%s, resp=%s", requestCode == 9001 ? "RC_RESOLVE" : Integer.valueOf(requestCode), responseCodeString);
        }
        if (requestCode != 9001) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "onActivityResult: request code not meant for us. Ignoring");
            return;
        }
        this.mExpectingResolution = false;
        if (!this.mConnecting) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "onActivityResult: ignoring because we are not connecting");
            return;
        }
        if (responseCode == -1) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "onAR: Resolution was RESULT_OK, so connecting current client again");
            connect();
            return;
        }
        if (responseCode == 10001) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "onAR: Resolution was RECONNECT_REQUIRED, so reconnecting");
            connect();
            return;
        }
        if (responseCode == 0) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "onAR: Got a cancellation result, so disconnecting");
            this.mSignInCancelled = true;
            this.mConnectOnStart = false;
            this.mUserInitiatedSignIn = false;
            this.mSignInFailureReason = null;
            this.mConnecting = false;
            safedk_GoogleApiClient_disconnect_3b70e12cc8a4812bfff70a9936b1fc91(this.mGoogleApiClient);
            int prevCancellations = getSignInCancellations();
            int newCancellations = incrementSignInCancellations();
            com.outfit7.funnetworks.util.Logger.debug(TAG, "onAR: # of cancellations %s --> %s, max %s", Integer.valueOf(prevCancellations), Integer.valueOf(newCancellations), Integer.valueOf(this.mMaxAutoSignInAttempts));
            notifyListener(false);
            return;
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "onAR: responseCode=%s, so giving up", (Object) responseCodeString);
        giveUp(new SignInFailureReason(this.mConnectionResult != null ? this.mConnectionResult.getErrorCode() : 8, responseCode));
    }

    void notifyListener(boolean success) {
        String str;
        if (com.outfit7.funnetworks.util.Logger.isDebugEnabled()) {
            if (success) {
                str = "SUCCESS";
            } else {
                str = this.mSignInFailureReason != null ? "FAILURE (error)" : "FAILURE (no error)";
            }
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Notifying LISTENER of sign-in %s", (Object) str);
        }
        if (this.mListener != null) {
            if (success) {
                this.mListener.onSignInSucceeded();
            } else {
                this.mListener.onSignInFailed();
            }
        }
    }

    public void beginUserInitiatedSignIn() {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "beginUserInitiatedSignIn: resetting attempt count");
        resetSignInCancellations();
        this.mSignInCancelled = false;
        this.mConnectOnStart = true;
        if (safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(this.mGoogleApiClient)) {
            logWarn("beginUserInitiatedSignIn() called when already connected. Calling listener directly to notify of success.");
            notifyListener(true);
            return;
        }
        if (this.mConnecting) {
            logWarn("beginUserInitiatedSignIn() called when already connecting. Be patient! You can only call this method after you get an onSignInSucceeded() or onSignInFailed() callback. Suggestion: disable the sign-in button on startup and also when it's clicked, and re-enable when you get the callback.");
            return;
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Starting USER-INITIATED sign-in flow");
        this.mUserInitiatedSignIn = true;
        if (this.mConnectionResult != null) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "beginUserInitiatedSignIn: continuing pending sign-in flow");
            this.mConnecting = true;
            resolveConnectionResult();
        } else {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "beginUserInitiatedSignIn: starting new sign-in flow");
            this.mConnecting = true;
            connect();
        }
    }

    void connect() {
        if (safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(this.mGoogleApiClient)) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Already connected");
            return;
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Starting connection");
        this.mConnecting = true;
        this.mInvitation = null;
        this.mTurnBasedMatch = null;
        safedk_GoogleApiClient_connect_e94ed8f7f48bbfa4f36b34877974cb2f(this.mGoogleApiClient);
    }

    public void reconnectClient() {
        if (!safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(this.mGoogleApiClient)) {
            com.outfit7.funnetworks.util.Logger.warning(TAG, "reconnectClient() called when client is not connected");
            connect();
        } else {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Reconnecting client");
            safedk_GoogleApiClient_reconnect_3e6485c2100a923ea7ea178607cac04a(this.mGoogleApiClient);
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnected(Bundle connectionHint) {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "onConnected: connected!");
        if (connectionHint != null) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "onConnected: connection hint provided. Checking for invite");
            Invitation inv = (Invitation) connectionHint.getParcelable(Multiplayer.EXTRA_INVITATION);
            if (inv != null && safedk_Invitation_getInvitationId_4b14d72cc8ec540e38d1763425d5d1f0(inv) != null) {
                com.outfit7.funnetworks.util.Logger.debug(TAG, "onConnected: connection hint has a room invite!");
                this.mInvitation = inv;
                if (com.outfit7.funnetworks.util.Logger.isDebugEnabled()) {
                    com.outfit7.funnetworks.util.Logger.debug(TAG, "Invitation ID: %s", (Object) safedk_Invitation_getInvitationId_4b14d72cc8ec540e38d1763425d5d1f0(this.mInvitation));
                }
            }
            this.mRequests = safedk_Requests_getGameRequestsFromBundle_a701b7949df63efd2665fc03f602728e(safedk_getSField_Requests_Requests_8dac1482e01971514fce3433f62d0ff7(), connectionHint);
            if (!this.mRequests.isEmpty()) {
                com.outfit7.funnetworks.util.Logger.debug(TAG, "onConnected: connection hint has %s request(s)", (Object) Integer.valueOf(this.mRequests.size()));
            }
            com.outfit7.funnetworks.util.Logger.debug(TAG, "onConnected: connection hint provided. Checking for TBMP game");
            this.mTurnBasedMatch = (TurnBasedMatch) connectionHint.getParcelable(Multiplayer.EXTRA_TURN_BASED_MATCH);
        }
        succeedSignIn();
    }

    void succeedSignIn() {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "succeedSignIn");
        this.mSignInFailureReason = null;
        this.mConnectOnStart = true;
        this.mUserInitiatedSignIn = false;
        this.mConnecting = false;
        notifyListener(true);
    }

    int getSignInCancellations() {
        SharedPreferences sp = this.mAppContext.getSharedPreferences("GAMEHELPER_SHARED_PREFS", 0);
        return sp.getInt("KEY_SIGN_IN_CANCELLATIONS", 0);
    }

    int incrementSignInCancellations() {
        int cancellations = getSignInCancellations();
        SharedPreferences.Editor editor = this.mAppContext.getSharedPreferences("GAMEHELPER_SHARED_PREFS", 0).edit();
        editor.putInt("KEY_SIGN_IN_CANCELLATIONS", cancellations + 1);
        editor.apply();
        return cancellations + 1;
    }

    void resetSignInCancellations() {
        SharedPreferences.Editor editor = this.mAppContext.getSharedPreferences("GAMEHELPER_SHARED_PREFS", 0).edit();
        editor.putInt("KEY_SIGN_IN_CANCELLATIONS", 0);
        editor.apply();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
    public void onConnectionFailed(ConnectionResult result) {
        boolean shouldResolve;
        com.outfit7.funnetworks.util.Logger.debug(TAG, "onConnectionFailed");
        this.mConnectionResult = result;
        if (com.outfit7.funnetworks.util.Logger.isDebugEnabled()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Connection failure:");
            com.outfit7.funnetworks.util.Logger.debug(TAG, "   - code: %s", (Object) GameHelperUtils.errorCodeToString(this.mConnectionResult.getErrorCode()));
            com.outfit7.funnetworks.util.Logger.debug(TAG, "   - resolvable: %s", (Object) Boolean.valueOf(this.mConnectionResult.hasResolution()));
            com.outfit7.funnetworks.util.Logger.debug(TAG, "   - details: %s", (Object) this.mConnectionResult);
        }
        int cancellations = getSignInCancellations();
        if (this.mUserInitiatedSignIn) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "onConnectionFailed: WILL resolve because user initiated sign-in");
            shouldResolve = true;
        } else if (this.mSignInCancelled) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "onConnectionFailed WILL NOT resolve (user already cancelled once)");
            shouldResolve = false;
        } else if (cancellations < this.mMaxAutoSignInAttempts) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "onConnectionFailed: WILL resolve because we have below the max# of attempts, %s < %s", Integer.valueOf(cancellations), Integer.valueOf(this.mMaxAutoSignInAttempts));
            shouldResolve = true;
        } else {
            shouldResolve = false;
            com.outfit7.funnetworks.util.Logger.debug(TAG, "onConnectionFailed: Will NOT resolve; not user-initiated and max attempts reached: %s >= %s", Integer.valueOf(cancellations), Integer.valueOf(this.mMaxAutoSignInAttempts));
        }
        if (!shouldResolve) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "onConnectionFailed: since we won't resolve, failing now");
            this.mConnectionResult = result;
            this.mConnecting = false;
            notifyListener(false);
            return;
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "onConnectionFailed: resolving problem...");
        resolveConnectionResult();
    }

    void resolveConnectionResult() {
        if (this.mExpectingResolution) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "We're already expecting the result of a previous resolution");
            return;
        }
        if (this.mActivity == null) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "Ignoring attempt to resolve connection result without an active Activity");
            return;
        }
        com.outfit7.funnetworks.util.Logger.debug("resolveConnectionResult: trying to resolve result: %s", this.mConnectionResult);
        if (this.mConnectionResult.hasResolution()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Result has resolution. Starting it");
            try {
                this.mExpectingResolution = true;
                this.mConnectionResult.startResolutionForResult(this.mActivity, 9001);
                return;
            } catch (IntentSender.SendIntentException e) {
                com.outfit7.funnetworks.util.Logger.debug(TAG, "SendIntentException, so connecting again");
                connect();
                return;
            }
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "resolveConnectionResult: result has no resolution. Giving up");
        giveUp(new SignInFailureReason(this.mConnectionResult.getErrorCode()));
    }

    public void disconnect() {
        if (safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(this.mGoogleApiClient)) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Disconnecting client");
            safedk_GoogleApiClient_disconnect_3b70e12cc8a4812bfff70a9936b1fc91(this.mGoogleApiClient);
        } else {
            com.outfit7.funnetworks.util.Logger.warning(TAG, "disconnect() called when client was already disconnected");
        }
    }

    void giveUp(SignInFailureReason reason) {
        this.mConnectOnStart = false;
        disconnect();
        this.mSignInFailureReason = reason;
        if (reason.mActivityResultCode == 10004) {
            GameHelperUtils.printMisconfiguredDebugInfo(this.mAppContext);
        }
        showFailureDialog();
        this.mConnecting = false;
        notifyListener(false);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnectionSuspended(int cause) {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "onConnectionSuspended, cause=%s", (Object) Integer.valueOf(cause));
        disconnect();
        this.mSignInFailureReason = null;
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Making extraordinary call to onSignInFailed callback");
        this.mConnecting = false;
        notifyListener(false);
    }

    public void showFailureDialog() {
        if (this.mSignInFailureReason != null) {
            int errorCode = this.mSignInFailureReason.getServiceErrorCode();
            int actResp = this.mSignInFailureReason.getActivityResultCode();
            if (this.mShowErrorDialogs) {
                showFailureDialog(this.mActivity, actResp, errorCode);
            } else {
                com.outfit7.funnetworks.util.Logger.debug(TAG, "Not showing error dialog because mShowErrorDialogs==false. Error was: %s", (Object) this.mSignInFailureReason);
            }
        }
    }

    public static void showFailureDialog(Activity activity, int actResp, int errorCode) {
        Dialog errorDialog;
        if (activity == null) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "*** No Activity. Can't show failure dialog!");
            return;
        }
        switch (actResp) {
            case GamesActivityResultCodes.RESULT_SIGN_IN_FAILED /* 10002 */:
                errorDialog = makeSimpleDialog(activity, GameHelperUtils.getString(activity, 1));
                break;
            case GamesActivityResultCodes.RESULT_LICENSE_FAILED /* 10003 */:
                errorDialog = makeSimpleDialog(activity, GameHelperUtils.getString(activity, 3));
                break;
            case GamesActivityResultCodes.RESULT_APP_MISCONFIGURED /* 10004 */:
                errorDialog = makeSimpleDialog(activity, GameHelperUtils.getString(activity, 2));
                break;
            default:
                errorDialog = GooglePlayServicesUtil.getErrorDialog(errorCode, activity, 9002, null);
                if (errorDialog == null) {
                    com.outfit7.funnetworks.util.Logger.error(TAG, "No standard error dialog available. Making fallback dialog");
                    errorDialog = makeSimpleDialog(activity, GameHelperUtils.getString(activity, 0) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + GameHelperUtils.errorCodeToString(errorCode));
                }
                break;
        }
        errorDialog.show();
    }

    static Dialog makeSimpleDialog(Activity activity, String text) {
        return new AlertDialog.Builder(activity).setMessage(text).setNeutralButton(R.string.ok, (DialogInterface.OnClickListener) null).create();
    }

    static Dialog makeSimpleDialog(Activity activity, String title, String text) {
        return new AlertDialog.Builder(activity).setMessage(text).setTitle(title).setNeutralButton(R.string.ok, (DialogInterface.OnClickListener) null).create();
    }

    public Dialog makeSimpleDialog(String text) {
        if (this.mActivity != null) {
            return makeSimpleDialog(this.mActivity, text);
        }
        logError("*** makeSimpleDialog failed: no current Activity!");
        return null;
    }

    public Dialog makeSimpleDialog(String title, String text) {
        if (this.mActivity != null) {
            return makeSimpleDialog(this.mActivity, title, text);
        }
        logError("*** makeSimpleDialog failed: no current Activity!");
        return null;
    }

    void logWarn(String message) {
        com.outfit7.funnetworks.util.Logger.warning(TAG, "!!! GameHelper WARNING: %s", (Object) message);
    }

    void logError(String message) {
        com.outfit7.funnetworks.util.Logger.error(TAG, "*** GameHelper ERROR: %s", (Object) message);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class SignInFailureReason {
        public static final int NO_ACTIVITY_RESULT_CODE = -100;
        int mActivityResultCode;
        int mServiceErrorCode;

        public int getServiceErrorCode() {
            return this.mServiceErrorCode;
        }

        public int getActivityResultCode() {
            return this.mActivityResultCode;
        }

        public SignInFailureReason(int serviceErrorCode, int activityResultCode) {
            this.mServiceErrorCode = 0;
            this.mActivityResultCode = -100;
            this.mServiceErrorCode = serviceErrorCode;
            this.mActivityResultCode = activityResultCode;
        }

        public SignInFailureReason(int serviceErrorCode) {
            this(serviceErrorCode, -100);
        }

        public String toString() {
            return "SignInFailureReason(serviceErrorCode:" + GameHelperUtils.errorCodeToString(this.mServiceErrorCode) + (this.mActivityResultCode == -100 ? ")" : ",activityResultCode:" + GameHelperUtils.activityResponseCodeToString(this.mActivityResultCode) + ")");
        }
    }

    public void setConnectOnStart(boolean connectOnStart) {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Forcing mConnectOnStart=%s", (Object) Boolean.valueOf(connectOnStart));
        this.mConnectOnStart = connectOnStart;
    }
}
