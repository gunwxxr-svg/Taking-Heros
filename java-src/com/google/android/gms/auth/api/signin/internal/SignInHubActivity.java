package com.google.android.gms.auth.api.signin.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.LoaderManager;
import android.support.v4.content.Loader;
import android.util.Log;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInApi;
import com.google.android.gms.auth.api.signin.GoogleSignInStatusCodes;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.GoogleAccountLoginCameraBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
@KeepName
public class SignInHubActivity extends FragmentActivity {
    private static boolean zzbt;
    private boolean zzbu;
    private SignInConfiguration zzbv;
    private boolean zzbw;
    private int zzbx;
    private Intent zzby;

    private class zzc implements LoaderManager.LoaderCallbacks<Void> {
        private zzc() {
        }

        @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
        public final Loader<Void> onCreateLoader(int i, Bundle bundle) {
            return new zze(SignInHubActivity.this, GoogleApiClient.getAllClients());
        }

        @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
        public final void onLoaderReset(Loader<Void> loader) {
        }

        @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
        public final /* synthetic */ void onLoadFinished(Loader<Void> loader, Void r5) {
            SignInHubActivity.this.setResult(SignInHubActivity.this.zzbx, SignInHubActivity.this.zzby);
            SignInHubActivity.this.finish();
        }
    }

    static {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/signin/internal/SignInHubActivity;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.auth", "Lcom/google/android/gms/auth/api/signin/internal/SignInHubActivity;-><clinit>()V");
        safedk_SignInHubActivity_clinit_f2dd114983f658c2e6af600938f4d970();
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/signin/internal/SignInHubActivity;-><clinit>()V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SignInHubActivity() {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/signin/internal/SignInHubActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/signin/internal/SignInHubActivity;-><init>()V");
    }

    private SignInHubActivity(StartTimeStats p1) {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/signin/internal/SignInHubActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.auth|Lcom/google/android/gms/auth/api/signin/internal/SignInHubActivity;-><init>()V")) {
            this.zzbu = false;
        }
    }

    public static void safedk_SignInHubActivity_startActivityForResult_27441d1ec3511ba3f5b858c1b8191e90(Activity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/auth/api/signin/internal/SignInHubActivity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.google.android.gms.auth");
        GoogleAccountLoginCameraBridge.activityStartActivityForResult(p0, p1, p2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.google.android.gms.auth");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/signin/internal/SignInHubActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.auth")) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.auth", "Lcom/google/android/gms/auth/api/signin/internal/SignInHubActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_SignInHubActivity_onCreate_d47c781594b5e719d4176f556b2344aa(bundle);
            startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/signin/internal/SignInHubActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    protected void safedk_SignInHubActivity_onCreate_d47c781594b5e719d4176f556b2344aa(Bundle p0) {
        super.onCreate(p0);
        Intent intent = getIntent();
        String action = intent.getAction();
        if ("com.google.android.gms.auth.NO_IMPL".equals(action)) {
            zzc(GoogleSignInStatusCodes.SIGN_IN_FAILED);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            String strValueOf = String.valueOf(intent.getAction());
            Log.e("AuthSignInClient", strValueOf.length() != 0 ? "Unknown action: ".concat(strValueOf) : new String("Unknown action: "));
            finish();
            return;
        }
        this.zzbv = (SignInConfiguration) intent.getBundleExtra("config").getParcelable("config");
        if (this.zzbv == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        if (p0 == null) {
            if (zzbt) {
                setResult(0);
                zzc(GoogleSignInStatusCodes.SIGN_IN_CURRENTLY_IN_PROGRESS);
                return;
            }
            zzbt = true;
            Intent intent2 = new Intent(action);
            if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
                intent2.setPackage("com.google.android.gms");
            } else {
                intent2.setPackage(getPackageName());
            }
            intent2.putExtra("config", this.zzbv);
            try {
                safedk_SignInHubActivity_startActivityForResult_27441d1ec3511ba3f5b858c1b8191e90(this, intent2, 40962);
                return;
            } catch (ActivityNotFoundException e) {
                this.zzbu = true;
                Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
                zzc(17);
                return;
            }
        }
        this.zzbw = p0.getBoolean("signingInGoogleApiClients");
        if (this.zzbw) {
            this.zzbx = p0.getInt("signInResultCode");
            this.zzby = (Intent) p0.getParcelable("signInResultData");
            zzn();
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.zzbw);
        if (this.zzbw) {
            bundle.putInt("signInResultCode", this.zzbx);
            bundle.putParcelable("signInResultData", this.zzby);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        if (!this.zzbu) {
            setResult(0);
            switch (i) {
                case 40962:
                    if (intent != null) {
                        SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra(GoogleSignInApi.EXTRA_SIGN_IN_ACCOUNT);
                        if (signInAccount != null && signInAccount.getGoogleSignInAccount() != null) {
                            GoogleSignInAccount googleSignInAccount = signInAccount.getGoogleSignInAccount();
                            zzp.zzd(this).zzc(this.zzbv.zzm(), googleSignInAccount);
                            intent.removeExtra(GoogleSignInApi.EXTRA_SIGN_IN_ACCOUNT);
                            intent.putExtra("googleSignInAccount", googleSignInAccount);
                            this.zzbw = true;
                            this.zzbx = i2;
                            this.zzby = intent;
                            zzn();
                        } else if (intent.hasExtra(IronSourceConstants.ERROR_CODE_KEY)) {
                            int intExtra = intent.getIntExtra(IronSourceConstants.ERROR_CODE_KEY, 8);
                            if (intExtra == 13) {
                                intExtra = GoogleSignInStatusCodes.SIGN_IN_CANCELLED;
                            }
                            zzc(intExtra);
                        }
                    }
                    zzc(8);
                    break;
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    private final void zzn() {
        getSupportLoaderManager().initLoader(0, null, new zzc());
        zzbt = false;
    }

    private final void zzc(int i) {
        Status status = new Status(i);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        zzbt = false;
    }

    static void safedk_SignInHubActivity_clinit_f2dd114983f658c2e6af600938f4d970() {
        zzbt = false;
    }
}
