package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.util.VisibleForTesting;
import com.mintegral.msdk.base.utils.CommonMD5;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class zzak extends zzau {
    private static boolean zzvk;
    private AdvertisingIdClient.Info zzvl;
    private final zzdc zzvm;
    private String zzvn;
    private boolean zzvo;
    private final Object zzvp;

    zzak(zzaw zzawVar) {
        super(zzawVar);
        this.zzvo = false;
        this.zzvp = new Object();
        this.zzvm = new zzdc(zzawVar.zzbx());
    }

    @Override // com.google.android.gms.internal.measurement.zzau
    protected final void zzag() {
    }

    public final boolean zzbg() {
        zzcl();
        AdvertisingIdClient.Info infoZzbo = zzbo();
        return (infoZzbo == null || infoZzbo.isLimitAdTrackingEnabled()) ? false : true;
    }

    public final String zzbn() {
        zzcl();
        AdvertisingIdClient.Info infoZzbo = zzbo();
        String id = infoZzbo != null ? infoZzbo.getId() : null;
        if (TextUtils.isEmpty(id)) {
            return null;
        }
        return id;
    }

    private final synchronized AdvertisingIdClient.Info zzbo() {
        if (this.zzvm.zzj(1000L)) {
            this.zzvm.start();
            AdvertisingIdClient.Info infoZzbp = zzbp();
            if (zza(this.zzvl, infoZzbp)) {
                this.zzvl = infoZzbp;
            } else {
                zzu("Failed to reset client id on adid change. Not using adid");
                this.zzvl = new AdvertisingIdClient.Info("", false);
            }
        }
        return this.zzvl;
    }

    private final boolean zza(AdvertisingIdClient.Info info, AdvertisingIdClient.Info info2) {
        String strZzds;
        String id = info2 == null ? null : info2.getId();
        if (TextUtils.isEmpty(id)) {
            return true;
        }
        String strZzdr = zzcg().zzdr();
        synchronized (this.zzvp) {
            if (!this.zzvo) {
                this.zzvn = zzbq();
                this.zzvo = true;
            } else if (TextUtils.isEmpty(this.zzvn)) {
                String id2 = info != null ? info.getId() : null;
                if (id2 == null) {
                    String strValueOf = String.valueOf(id);
                    String strValueOf2 = String.valueOf(strZzdr);
                    return zzp(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
                }
                String strValueOf3 = String.valueOf(id2);
                String strValueOf4 = String.valueOf(strZzdr);
                this.zzvn = zzo(strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3));
            }
            String strValueOf5 = String.valueOf(id);
            String strValueOf6 = String.valueOf(strZzdr);
            String strZzo = zzo(strValueOf6.length() != 0 ? strValueOf5.concat(strValueOf6) : new String(strValueOf5));
            if (TextUtils.isEmpty(strZzo)) {
                return false;
            }
            if (strZzo.equals(this.zzvn)) {
                return true;
            }
            if (TextUtils.isEmpty(this.zzvn)) {
                strZzds = strZzdr;
            } else {
                zzq("Resetting the client id because Advertising Id changed.");
                strZzds = zzcg().zzds();
                zza("New client Id", strZzds);
            }
            String strValueOf7 = String.valueOf(id);
            String strValueOf8 = String.valueOf(strZzds);
            return zzp(strValueOf8.length() != 0 ? strValueOf7.concat(strValueOf8) : new String(strValueOf7));
        }
    }

    private final AdvertisingIdClient.Info zzbp() {
        try {
            return AdvertisingIdClient.getAdvertisingIdInfo(getContext());
        } catch (IllegalStateException e) {
            zzt("IllegalStateException getting Ad Id Info. If you would like to see Audience reports, please ensure that you have added '<meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />' to your application manifest file. See http://goo.gl/naFqQk for details.");
            return null;
        } catch (Exception e2) {
            if (zzvk) {
                return null;
            }
            zzvk = true;
            zzd("Error getting advertiser id", e2);
            return null;
        }
    }

    private static String zzo(String str) {
        MessageDigest messageDigest = zzdg.getMessageDigest(CommonMD5.TAG);
        if (messageDigest == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigest.digest(str.getBytes())));
    }

    private final boolean zzp(String str) {
        try {
            String strZzo = zzo(str);
            zzq("Storing hashed adid.");
            FileOutputStream fileOutputStreamOpenFileOutput = getContext().openFileOutput("gaClientIdData", 0);
            fileOutputStreamOpenFileOutput.write(strZzo.getBytes());
            fileOutputStreamOpenFileOutput.close();
            this.zzvn = strZzo;
            return true;
        } catch (IOException e) {
            zze("Error creating hash file", e);
            return false;
        }
    }

    private final String zzbq() {
        IOException e;
        String str = null;
        try {
            FileInputStream fileInputStreamOpenFileInput = getContext().openFileInput("gaClientIdData");
            byte[] bArr = new byte[128];
            int i = fileInputStreamOpenFileInput.read(bArr, 0, 128);
            if (fileInputStreamOpenFileInput.available() > 0) {
                zzt("Hash file seems corrupted, deleting it.");
                fileInputStreamOpenFileInput.close();
                getContext().deleteFile("gaClientIdData");
            } else if (i <= 0) {
                zzq("Hash file is empty.");
                fileInputStreamOpenFileInput.close();
            } else {
                String str2 = new String(bArr, 0, i);
                try {
                    fileInputStreamOpenFileInput.close();
                    str = str2;
                } catch (FileNotFoundException e2) {
                    str = str2;
                } catch (IOException e3) {
                    e = e3;
                    str = str2;
                    zzd("Error reading Hash file, deleting it", e);
                    getContext().deleteFile("gaClientIdData");
                    return str;
                }
            }
        } catch (FileNotFoundException e4) {
        } catch (IOException e5) {
            e = e5;
        }
        return str;
    }
}
