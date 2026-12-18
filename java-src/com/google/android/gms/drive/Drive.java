package com.google.android.gms.drive;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.drive.zzaf;
import com.google.android.gms.internal.drive.zzaw;
import com.google.android.gms.internal.drive.zzbb;
import com.google.android.gms.internal.drive.zzbr;
import com.google.android.gms.internal.drive.zzcb;
import com.google.android.gms.internal.drive.zzch;
import com.google.android.gms.internal.drive.zzeb;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class Drive {

    @Deprecated
    public static final Api<Api.ApiOptions.NoOptions> API = null;
    private static final Api.AbstractClientBuilder<zzaw, Api.ApiOptions.NoOptions> CLIENT_BUILDER = null;
    public static final Api.ClientKey<zzaw> CLIENT_KEY = null;

    @Deprecated
    public static final DriveApi DriveApi = null;

    @Deprecated
    public static final DrivePreferencesApi DrivePreferencesApi = null;
    private static final Api<zzb> INTERNAL_API = null;
    public static final Scope SCOPE_APPFOLDER = null;
    public static final Scope SCOPE_FILE = null;
    private static final Api.AbstractClientBuilder<zzaw, zzb> zzq = null;
    private static final Api.AbstractClientBuilder<zzaw, zza> zzr = null;
    private static final Scope zzs = null;
    private static final Scope zzt = null;
    public static final Api<zza> zzu = null;

    @Deprecated
    private static final zzj zzv = null;
    private static final zzl zzw = null;

    /* JADX INFO: loaded from: classes3.dex */
    public static class zza implements Api.ApiOptions.HasGoogleSignInAccountOptions {
        private final Bundle zzx = new Bundle();
        private final GoogleSignInAccount zzy;

        public zza(@NonNull GoogleSignInAccount googleSignInAccount) {
            this.zzy = googleSignInAccount;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            zza zzaVar = (zza) obj;
            if (!Objects.equal(this.zzy, zzaVar.getGoogleSignInAccount())) {
                return false;
            }
            String string = this.zzx.getString("method_trace_filename");
            String string2 = zzaVar.zzx.getString("method_trace_filename");
            return ((string == null && string2 == null) || !(string == null || string2 == null || !string.equals(string2))) && this.zzx.getBoolean("bypass_initial_sync") == zzaVar.zzx.getBoolean("bypass_initial_sync") && this.zzx.getInt("proxy_type") == zzaVar.zzx.getInt("proxy_type");
        }

        @Override // com.google.android.gms.common.api.Api.ApiOptions.HasGoogleSignInAccountOptions
        public final GoogleSignInAccount getGoogleSignInAccount() {
            return this.zzy;
        }

        public final int hashCode() {
            return Objects.hashCode(this.zzy, this.zzx.getString("method_trace_filename", ""), Integer.valueOf(this.zzx.getInt("proxy_type")), Boolean.valueOf(this.zzx.getBoolean("bypass_initial_sync")));
        }

        public final Bundle zzg() {
            return this.zzx;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class zzb implements Api.ApiOptions.Optional {
    }

    static {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/Drive;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/Drive;-><clinit>()V");
        safedk_Drive_clinit_d5977ed91dab7dbd5192ae160385d965();
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/Drive;-><clinit>()V");
    }

    private Drive() {
    }

    public static DriveClient getDriveClient(@NonNull Activity activity, @NonNull GoogleSignInAccount googleSignInAccount) {
        zza(googleSignInAccount);
        return new zzbb(activity, new zza(googleSignInAccount));
    }

    public static DriveClient getDriveClient(@NonNull Context context, @NonNull GoogleSignInAccount googleSignInAccount) {
        zza(googleSignInAccount);
        return new zzbb(context, new zza(googleSignInAccount));
    }

    public static DriveResourceClient getDriveResourceClient(@NonNull Activity activity, @NonNull GoogleSignInAccount googleSignInAccount) {
        zza(googleSignInAccount);
        return new zzch(activity, new zza(googleSignInAccount));
    }

    public static DriveResourceClient getDriveResourceClient(@NonNull Context context, @NonNull GoogleSignInAccount googleSignInAccount) {
        zza(googleSignInAccount);
        return new zzch(context, new zza(googleSignInAccount));
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [com.google.android.gms.drive.zzj, com.google.android.gms.internal.drive.zzbr] */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.google.android.gms.drive.zzl, com.google.android.gms.internal.drive.zzeb] */
    static void safedk_Drive_clinit_d5977ed91dab7dbd5192ae160385d965() {
        CLIENT_KEY = new Api.ClientKey<>();
        CLIENT_BUILDER = new zze();
        zzq = new zzf();
        zzr = new zzg();
        SCOPE_FILE = new Scope(Scopes.DRIVE_FILE);
        SCOPE_APPFOLDER = new Scope(Scopes.DRIVE_APPFOLDER);
        zzs = new Scope(Scopes.DRIVE_FULL);
        zzt = new Scope(Scopes.DRIVE_APPS);
        API = new Api<>("Drive.API", CLIENT_BUILDER, CLIENT_KEY);
        INTERNAL_API = new Api<>("Drive.INTERNAL_API", zzq, CLIENT_KEY);
        zzu = new Api<>("Drive.API_CONNECTIONLESS", zzr, CLIENT_KEY);
        DriveApi = new zzaf();
        zzv = new zzbr();
        zzw = new zzeb();
        DrivePreferencesApi = new zzcb();
    }

    private static void zza(GoogleSignInAccount googleSignInAccount) {
        Preconditions.checkNotNull(googleSignInAccount);
        Set<Scope> requestedScopes = googleSignInAccount.getRequestedScopes();
        Preconditions.checkArgument(requestedScopes.contains(SCOPE_FILE) || requestedScopes.contains(SCOPE_APPFOLDER) || requestedScopes.contains(zzs) || requestedScopes.contains(zzt), "You must request a Drive scope in order to interact with the Drive API.");
    }
}
