package com.google.android.gms.drive;

import com.google.android.gms.common.internal.Objects;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class TransferPreferencesBuilder {
    public static final TransferPreferences DEFAULT_PREFERENCES = null;
    private int zzbj;
    private boolean zzbk;
    private int zzbl;

    /* JADX INFO: loaded from: classes.dex */
    static class zza implements TransferPreferences {
        private final int zzbj;
        private final boolean zzbk;
        private final int zzbl;

        zza(int i, boolean z, int i2) {
            this.zzbj = i;
            this.zzbk = z;
            this.zzbl = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return zzaVar.zzbj == this.zzbj && zzaVar.zzbk == this.zzbk && zzaVar.zzbl == this.zzbl;
        }

        @Override // com.google.android.gms.drive.TransferPreferences
        public final int getBatteryUsagePreference() {
            return this.zzbl;
        }

        @Override // com.google.android.gms.drive.TransferPreferences
        public final int getNetworkPreference() {
            return this.zzbj;
        }

        public final int hashCode() {
            return Objects.hashCode(Integer.valueOf(this.zzbj), Boolean.valueOf(this.zzbk), Integer.valueOf(this.zzbl));
        }

        @Override // com.google.android.gms.drive.TransferPreferences
        public final boolean isRoamingAllowed() {
            return this.zzbk;
        }

        public final String toString() {
            return String.format("NetworkPreference: %s, IsRoamingAllowed %s, BatteryUsagePreference %s", Integer.valueOf(this.zzbj), Boolean.valueOf(this.zzbk), Integer.valueOf(this.zzbl));
        }
    }

    static {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/TransferPreferencesBuilder;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/TransferPreferencesBuilder;-><clinit>()V");
        safedk_TransferPreferencesBuilder_clinit_8e05eb9b7d2c5ef458b7bcf17cd7006f();
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/TransferPreferencesBuilder;-><clinit>()V");
    }

    public TransferPreferencesBuilder() {
        this(DEFAULT_PREFERENCES);
    }

    public TransferPreferencesBuilder(FileUploadPreferences fileUploadPreferences) {
        this.zzbj = fileUploadPreferences.getNetworkTypePreference();
        this.zzbk = fileUploadPreferences.isRoamingAllowed();
        this.zzbl = fileUploadPreferences.getBatteryUsagePreference();
    }

    public TransferPreferencesBuilder(TransferPreferences transferPreferences) {
        this.zzbj = transferPreferences.getNetworkPreference();
        this.zzbk = transferPreferences.isRoamingAllowed();
        this.zzbl = transferPreferences.getBatteryUsagePreference();
    }

    static void safedk_TransferPreferencesBuilder_clinit_8e05eb9b7d2c5ef458b7bcf17cd7006f() {
        DEFAULT_PREFERENCES = new zza(1, true, 256);
    }

    public TransferPreferences build() {
        return new zza(this.zzbj, this.zzbk, this.zzbl);
    }

    public TransferPreferencesBuilder setBatteryUsagePreference(int i) {
        this.zzbl = i;
        return this;
    }

    public TransferPreferencesBuilder setIsRoamingAllowed(boolean z) {
        this.zzbk = z;
        return this;
    }

    public TransferPreferencesBuilder setNetworkPreference(int i) {
        this.zzbj = i;
        return this;
    }
}
