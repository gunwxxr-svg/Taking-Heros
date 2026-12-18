package com.google.android.gms.internal.measurement;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.analytics.CampaignTrackingReceiver;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.Wrappers;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.outfit7.funnetworks.grid.GridManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzbi extends zzau {
    private boolean started;
    private final zzbf zzxl;
    private final zzcr zzxm;
    private final zzcq zzxn;
    private final zzba zzxo;
    private long zzxp;
    private final zzbz zzxq;
    private final zzbz zzxr;
    private final zzdc zzxs;
    private long zzxt;
    private boolean zzxu;

    protected zzbi(zzaw zzawVar, zzay zzayVar) {
        super(zzawVar);
        Preconditions.checkNotNull(zzayVar);
        this.zzxp = Long.MIN_VALUE;
        this.zzxn = new zzcq(zzawVar);
        this.zzxl = new zzbf(zzawVar);
        this.zzxm = new zzcr(zzawVar);
        this.zzxo = new zzba(zzawVar);
        this.zzxs = new zzdc(zzbx());
        this.zzxq = new zzbj(this, zzawVar);
        this.zzxr = new zzbk(this, zzawVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzau
    protected final void zzag() {
        this.zzxl.zzq();
        this.zzxm.zzq();
        this.zzxo.zzq();
    }

    final void start() {
        zzcl();
        Preconditions.checkState(!this.started, "Analytics backend already started");
        this.started = true;
        zzca().zza(new zzbl(this));
    }

    private final boolean zzx(String str) {
        return Wrappers.packageManager(getContext()).checkCallingOrSelfPermission(str) == 0;
    }

    protected final void zzdg() {
        zzcl();
        com.google.android.gms.analytics.zzk.zzaf();
        Context context = zzbw().getContext();
        if (!zzcw.zza(context)) {
            zzt("AnalyticsReceiver is not registered or is disabled. Register the receiver for reliable dispatching on non-Google Play devices. See http://goo.gl/8Rd3yj for instructions.");
        } else if (!zzcx.zze(context)) {
            zzu("AnalyticsService is not registered or is disabled. Analytics service at risk of not starting. See http://goo.gl/8Rd3yj for instructions.");
        }
        if (!CampaignTrackingReceiver.zza(context)) {
            zzt("CampaignTrackingReceiver is not registered, not exported or is disabled. Installation campaign tracking is not possible. See http://goo.gl/8Rd3yj for instructions.");
        }
        zzcf().zzff();
        if (!zzx("android.permission.ACCESS_NETWORK_STATE")) {
            zzu("Missing required android.permission.ACCESS_NETWORK_STATE. Google Analytics disabled. See http://goo.gl/8Rd3yj for instructions");
            zzdq();
        }
        if (!zzx("android.permission.INTERNET")) {
            zzu("Missing required android.permission.INTERNET. Google Analytics disabled. See http://goo.gl/8Rd3yj for instructions");
            zzdq();
        }
        if (zzcx.zze(getContext())) {
            zzq("AnalyticsService registered in the app manifest and enabled");
        } else {
            zzt("AnalyticsService not registered in the app manifest. Hits might not be delivered reliably. See http://goo.gl/8Rd3yj for instructions.");
        }
        if (!this.zzxu && !this.zzxl.isEmpty()) {
            zzdj();
        }
        zzdm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzdh() {
        zzb((zzcd) new zzbm(this));
    }

    final void zzbv() {
        com.google.android.gms.analytics.zzk.zzaf();
        this.zzxt = zzbx().currentTimeMillis();
    }

    protected final void onServiceConnected() {
        com.google.android.gms.analytics.zzk.zzaf();
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        if (!zzbx.zzdx()) {
            zzt("Service client disabled. Can't dispatch local hits to device AnalyticsService");
        }
        if (!this.zzxo.isConnected()) {
            zzq("Service not connected");
            return;
        }
        if (!this.zzxl.isEmpty()) {
            zzq("Dispatching local hits to device AnalyticsService");
            while (true) {
                try {
                    List<zzck> listZzd = this.zzxl.zzd(zzbx.zzeb());
                    if (listZzd.isEmpty()) {
                        zzdm();
                        return;
                    }
                    while (!listZzd.isEmpty()) {
                        zzck zzckVar = listZzd.get(0);
                        if (!this.zzxo.zzb(zzckVar)) {
                            zzdm();
                            return;
                        }
                        listZzd.remove(zzckVar);
                        try {
                            this.zzxl.zze(zzckVar.zzeq());
                        } catch (SQLiteException e) {
                            zze("Failed to remove hit that was send for delivery", e);
                            zzdo();
                            return;
                        }
                    }
                } catch (SQLiteException e2) {
                    zze("Failed to read hits from store", e2);
                    zzdo();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzdi() {
        try {
            this.zzxl.zzdb();
            zzdm();
        } catch (SQLiteException e) {
            zzd("Failed to delete stale hits", e);
        }
        this.zzxr.zzh(GridManager.GRID_CHECK_INTERVAL_MILLIS);
    }

    protected final void zzb(zzaz zzazVar) {
        com.google.android.gms.analytics.zzk.zzaf();
        zzb("Sending first hit to property", zzazVar.zzct());
        if (!zzcf().zzfg().zzj(zzbx.zzeh())) {
            String strZzfj = zzcf().zzfj();
            if (!TextUtils.isEmpty(strZzfj)) {
                zzy zzyVarZza = zzdg.zza(zzby(), strZzfj);
                zzb("Found relevant installation campaign", zzyVarZza);
                zza(zzazVar, zzyVarZza);
            }
        }
    }

    public final void zzg(long j) {
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        if (j < 0) {
            j = 0;
        }
        this.zzxp = j;
        zzdm();
    }

    private final void zzdj() {
        if (!this.zzxu && zzbx.zzdx() && !this.zzxo.isConnected()) {
            if (this.zzxs.zzj(zzcf.zzaaj.get().longValue())) {
                this.zzxs.start();
                zzq("Connecting to service");
                if (this.zzxo.connect()) {
                    zzq("Connected to service");
                    this.zzxs.clear();
                    onServiceConnected();
                }
            }
        }
    }

    public final long zza(zzaz zzazVar, boolean z) {
        Preconditions.checkNotNull(zzazVar);
        zzcl();
        com.google.android.gms.analytics.zzk.zzaf();
        try {
            this.zzxl.beginTransaction();
            zzbf zzbfVar = this.zzxl;
            long jZzcs = zzazVar.zzcs();
            String strZzbd = zzazVar.zzbd();
            Preconditions.checkNotEmpty(strZzbd);
            zzbfVar.zzcl();
            com.google.android.gms.analytics.zzk.zzaf();
            int iDelete = zzbfVar.getWritableDatabase().delete("properties", "app_uid=? AND cid<>?", new String[]{String.valueOf(jZzcs), strZzbd});
            if (iDelete > 0) {
                zzbfVar.zza("Deleted property records", Integer.valueOf(iDelete));
            }
            long jZza = this.zzxl.zza(zzazVar.zzcs(), zzazVar.zzbd(), zzazVar.zzct());
            zzazVar.zzb(1 + jZza);
            zzbf zzbfVar2 = this.zzxl;
            Preconditions.checkNotNull(zzazVar);
            zzbfVar2.zzcl();
            com.google.android.gms.analytics.zzk.zzaf();
            SQLiteDatabase writableDatabase = zzbfVar2.getWritableDatabase();
            Map<String, String> mapZzcw = zzazVar.zzcw();
            Preconditions.checkNotNull(mapZzcw);
            Uri.Builder builder = new Uri.Builder();
            for (Map.Entry<String, String> entry : mapZzcw.entrySet()) {
                builder.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            String encodedQuery = builder.build().getEncodedQuery();
            String str = encodedQuery == null ? "" : encodedQuery;
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_uid", Long.valueOf(zzazVar.zzcs()));
            contentValues.put("cid", zzazVar.zzbd());
            contentValues.put("tid", zzazVar.zzct());
            contentValues.put("adid", Integer.valueOf(zzazVar.zzcu() ? 1 : 0));
            contentValues.put("hits_count", Long.valueOf(zzazVar.zzcv()));
            contentValues.put("params", str);
            try {
                if (writableDatabase.insertWithOnConflict("properties", null, contentValues, 5) == -1) {
                    zzbfVar2.zzu("Failed to insert/update a property (got -1)");
                }
            } catch (SQLiteException e) {
                zzbfVar2.zze("Error storing a property", e);
            }
            this.zzxl.setTransactionSuccessful();
            return jZza;
        } catch (SQLiteException e2) {
            zze("Failed to update Analytics property", e2);
            return -1L;
        } finally {
            try {
                this.zzxl.endTransaction();
            } catch (SQLiteException e3) {
                zze("Failed to end transaction", e3);
            }
        }
    }

    public final void zza(zzck zzckVar) throws Throwable {
        Pair<String, Long> pairZzfm;
        Preconditions.checkNotNull(zzckVar);
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        if (this.zzxu) {
            zzr("Hit delivery not possible. Missing network permissions. See http://goo.gl/8Rd3yj for instructions");
        } else {
            zza("Delivering hit", zzckVar);
        }
        if (TextUtils.isEmpty(zzckVar.zzev()) && (pairZzfm = zzcf().zzfk().zzfm()) != null) {
            Long l = (Long) pairZzfm.second;
            String str = (String) pairZzfm.first;
            String strValueOf = String.valueOf(l);
            String string = new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(str).length()).append(strValueOf).append(":").append(str).toString();
            HashMap map = new HashMap(zzckVar.zzcw());
            map.put("_m", string);
            zzckVar = new zzck(this, map, zzckVar.zzer(), zzckVar.zzet(), zzckVar.zzeq(), zzckVar.zzep(), zzckVar.zzes());
        }
        zzdj();
        if (this.zzxo.zzb(zzckVar)) {
            zzr("Hit sent to the device AnalyticsService for delivery");
            return;
        }
        try {
            this.zzxl.zzc(zzckVar);
            zzdm();
        } catch (SQLiteException e) {
            zze("Delivery failed to save hit to a database", e);
            zzby().zza(zzckVar, "deliver: failed to insert hit to database");
        }
    }

    public final void zzbr() {
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        zzq("Delete all hits from local store");
        try {
            zzbf zzbfVar = this.zzxl;
            com.google.android.gms.analytics.zzk.zzaf();
            zzbfVar.zzcl();
            zzbfVar.getWritableDatabase().delete("hits2", null, null);
            zzbf zzbfVar2 = this.zzxl;
            com.google.android.gms.analytics.zzk.zzaf();
            zzbfVar2.zzcl();
            zzbfVar2.getWritableDatabase().delete("properties", null, null);
            zzdm();
        } catch (SQLiteException e) {
            zzd("Failed to delete hits from store", e);
        }
        zzdj();
        if (this.zzxo.zzcx()) {
            zzq("Device service unavailable. Can't clear hits stored on the device service.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0180 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0151 A[Catch: all -> 0x01cf, TryCatch #11 {all -> 0x01cf, blocks: (B:14:0x0040, B:15:0x0048, B:17:0x0054, B:22:0x0071, B:23:0x007e, B:24:0x0082, B:26:0x0088, B:28:0x0096, B:39:0x00e1, B:41:0x00e9, B:42:0x00ee, B:44:0x00f4, B:46:0x0103, B:47:0x0113, B:50:0x0129, B:56:0x0149, B:58:0x0151, B:59:0x015c, B:61:0x0162, B:63:0x0171, B:72:0x0198, B:65:0x017a, B:34:0x00c2), top: B:108:0x0040, inners: #0, #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0162 A[Catch: all -> 0x01cf, LOOP:3: B:59:0x015c->B:61:0x0162, LOOP_END, TRY_LEAVE, TryCatch #11 {all -> 0x01cf, blocks: (B:14:0x0040, B:15:0x0048, B:17:0x0054, B:22:0x0071, B:23:0x007e, B:24:0x0082, B:26:0x0088, B:28:0x0096, B:39:0x00e1, B:41:0x00e9, B:42:0x00ee, B:44:0x00f4, B:46:0x0103, B:47:0x0113, B:50:0x0129, B:56:0x0149, B:58:0x0151, B:59:0x015c, B:61:0x0162, B:63:0x0171, B:72:0x0198, B:65:0x017a, B:34:0x00c2), top: B:108:0x0040, inners: #0, #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x017a A[Catch: all -> 0x01cf, PHI: r0
      0x017a: PHI (r0v25 long) = (r0v24 long), (r0v36 long) binds: [B:57:0x014f, B:64:0x0179] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x01cf, blocks: (B:14:0x0040, B:15:0x0048, B:17:0x0054, B:22:0x0071, B:23:0x007e, B:24:0x0082, B:26:0x0088, B:28:0x0096, B:39:0x00e1, B:41:0x00e9, B:42:0x00ee, B:44:0x00f4, B:46:0x0103, B:47:0x0113, B:50:0x0129, B:56:0x0149, B:58:0x0151, B:59:0x015c, B:61:0x0162, B:63:0x0171, B:72:0x0198, B:65:0x017a, B:34:0x00c2), top: B:108:0x0040, inners: #0, #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final boolean zzdk() {
        long j;
        Iterator<Long> it;
        long jMax;
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        zzq("Dispatching a batch of local hits");
        boolean z = !this.zzxo.isConnected();
        boolean z2 = this.zzxm.zzfb() ? false : true;
        if (z && z2) {
            zzq("No network or service available. Will retry later");
        } else {
            long jMax2 = Math.max(zzbx.zzeb(), zzbx.zzec());
            ArrayList arrayList = new ArrayList();
            long jMax3 = 0;
            loop0: while (true) {
                try {
                    this.zzxl.beginTransaction();
                    arrayList.clear();
                    try {
                        List<zzck> listZzd = this.zzxl.zzd(jMax2);
                        if (listZzd.isEmpty()) {
                            zzq("Store is empty, nothing to dispatch");
                            zzdo();
                            try {
                                this.zzxl.setTransactionSuccessful();
                                this.zzxl.endTransaction();
                                break;
                            } catch (SQLiteException e) {
                                zze("Failed to commit local dispatch transaction", e);
                                zzdo();
                                break;
                            }
                        }
                        zza("Hits loaded from store. count", Integer.valueOf(listZzd.size()));
                        Iterator<zzck> it2 = listZzd.iterator();
                        while (it2.hasNext()) {
                            if (it2.next().zzeq() == jMax3) {
                                zzd("Database contains successfully uploaded hit", Long.valueOf(jMax3), Integer.valueOf(listZzd.size()));
                                zzdo();
                                try {
                                    this.zzxl.setTransactionSuccessful();
                                    this.zzxl.endTransaction();
                                    break loop0;
                                } catch (SQLiteException e2) {
                                    zze("Failed to commit local dispatch transaction", e2);
                                    zzdo();
                                    break loop0;
                                }
                            }
                        }
                        if (this.zzxo.isConnected()) {
                            zzq("Service connected, sending hits to the service");
                            while (!listZzd.isEmpty()) {
                                zzck zzckVar = listZzd.get(0);
                                if (!this.zzxo.zzb(zzckVar)) {
                                    break;
                                }
                                jMax3 = Math.max(jMax3, zzckVar.zzeq());
                                listZzd.remove(zzckVar);
                                zzb("Hit sent do device AnalyticsService for delivery", zzckVar);
                                try {
                                    this.zzxl.zze(zzckVar.zzeq());
                                    arrayList.add(Long.valueOf(zzckVar.zzeq()));
                                } catch (SQLiteException e3) {
                                    zze("Failed to remove hit that was send for delivery", e3);
                                    zzdo();
                                    try {
                                        this.zzxl.setTransactionSuccessful();
                                        this.zzxl.endTransaction();
                                    } catch (SQLiteException e4) {
                                        zze("Failed to commit local dispatch transaction", e4);
                                        zzdo();
                                    }
                                }
                            }
                            j = jMax3;
                            if (this.zzxm.zzfb()) {
                                List<Long> listZzb = this.zzxm.zzb(listZzd);
                                it = listZzb.iterator();
                                jMax = j;
                                while (it.hasNext()) {
                                    jMax = Math.max(jMax, it.next().longValue());
                                }
                                try {
                                    this.zzxl.zza(listZzb);
                                    arrayList.addAll(listZzb);
                                    j = jMax;
                                    if (arrayList.isEmpty()) {
                                        try {
                                            this.zzxl.setTransactionSuccessful();
                                            this.zzxl.endTransaction();
                                            break;
                                        } catch (SQLiteException e5) {
                                            zze("Failed to commit local dispatch transaction", e5);
                                            zzdo();
                                        }
                                    } else {
                                        try {
                                            this.zzxl.setTransactionSuccessful();
                                            this.zzxl.endTransaction();
                                            jMax3 = j;
                                        } catch (SQLiteException e6) {
                                            zze("Failed to commit local dispatch transaction", e6);
                                            zzdo();
                                        }
                                    }
                                } catch (SQLiteException e7) {
                                    zze("Failed to remove successfully uploaded hits", e7);
                                    zzdo();
                                    try {
                                        this.zzxl.setTransactionSuccessful();
                                        this.zzxl.endTransaction();
                                    } catch (SQLiteException e8) {
                                        zze("Failed to commit local dispatch transaction", e8);
                                        zzdo();
                                    }
                                }
                            } else {
                                if (arrayList.isEmpty()) {
                                    this.zzxl.setTransactionSuccessful();
                                    this.zzxl.endTransaction();
                                    break;
                                }
                                this.zzxl.setTransactionSuccessful();
                                this.zzxl.endTransaction();
                                jMax3 = j;
                            }
                        } else {
                            j = jMax3;
                            if (this.zzxm.zzfb()) {
                                List<Long> listZzb2 = this.zzxm.zzb(listZzd);
                                it = listZzb2.iterator();
                                jMax = j;
                                while (it.hasNext()) {
                                    jMax = Math.max(jMax, it.next().longValue());
                                }
                                this.zzxl.zza(listZzb2);
                                arrayList.addAll(listZzb2);
                                j = jMax;
                                if (arrayList.isEmpty()) {
                                    this.zzxl.setTransactionSuccessful();
                                    this.zzxl.endTransaction();
                                    break;
                                }
                                this.zzxl.setTransactionSuccessful();
                                this.zzxl.endTransaction();
                                jMax3 = j;
                            } else {
                                if (arrayList.isEmpty()) {
                                    this.zzxl.setTransactionSuccessful();
                                    this.zzxl.endTransaction();
                                    break;
                                }
                                this.zzxl.setTransactionSuccessful();
                                this.zzxl.endTransaction();
                                jMax3 = j;
                            }
                        }
                    } catch (SQLiteException e9) {
                        zzd("Failed to read hits from persisted store", e9);
                        zzdo();
                        try {
                            this.zzxl.setTransactionSuccessful();
                            this.zzxl.endTransaction();
                        } catch (SQLiteException e10) {
                            zze("Failed to commit local dispatch transaction", e10);
                            zzdo();
                        }
                    }
                } catch (Throwable th) {
                    try {
                        this.zzxl.setTransactionSuccessful();
                        this.zzxl.endTransaction();
                        throw th;
                    } catch (SQLiteException e11) {
                        zze("Failed to commit local dispatch transaction", e11);
                        zzdo();
                    }
                }
            }
        }
        return false;
    }

    public final void zzb(zzcd zzcdVar) {
        long j = this.zzxt;
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        long jAbs = -1;
        long jZzfh = zzcf().zzfh();
        if (jZzfh != 0) {
            jAbs = Math.abs(zzbx().currentTimeMillis() - jZzfh);
        }
        zzb("Dispatching local hits. Elapsed time since last dispatch (ms)", Long.valueOf(jAbs));
        zzdj();
        try {
            zzdk();
            zzcf().zzfi();
            zzdm();
            if (zzcdVar != null) {
                zzcdVar.zza(null);
            }
            if (this.zzxt != j) {
                this.zzxn.zzfa();
            }
        } catch (Exception e) {
            zze("Local dispatch failed", e);
            zzcf().zzfi();
            zzdm();
            if (zzcdVar != null) {
                zzcdVar.zza(e);
            }
        }
    }

    public final void zzdl() {
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        zzr("Sync dispatching local hits");
        long j = this.zzxt;
        zzdj();
        try {
            zzdk();
            zzcf().zzfi();
            zzdm();
            if (this.zzxt != j) {
                this.zzxn.zzfa();
            }
        } catch (Exception e) {
            zze("Sync local dispatch failed", e);
            zzdm();
        }
    }

    private final long zzdc() {
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        try {
            return this.zzxl.zzdc();
        } catch (SQLiteException e) {
            zze("Failed to get min/max hit times from local store", e);
            return 0L;
        }
    }

    public final void zzdm() {
        boolean zIsConnected;
        long jMin;
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        if (!(!this.zzxu && zzdp() > 0)) {
            this.zzxn.unregister();
            zzdo();
            return;
        }
        if (this.zzxl.isEmpty()) {
            this.zzxn.unregister();
            zzdo();
            return;
        }
        if (zzcf.zzaae.get().booleanValue()) {
            zIsConnected = true;
        } else {
            this.zzxn.zzey();
            zIsConnected = this.zzxn.isConnected();
        }
        if (zIsConnected) {
            zzdn();
            long jZzdp = zzdp();
            long jZzfh = zzcf().zzfh();
            if (jZzfh != 0) {
                jMin = jZzdp - Math.abs(zzbx().currentTimeMillis() - jZzfh);
                if (jMin <= 0) {
                    jMin = Math.min(zzbx.zzdz(), jZzdp);
                }
            } else {
                jMin = Math.min(zzbx.zzdz(), jZzdp);
            }
            zza("Dispatch scheduled (ms)", Long.valueOf(jMin));
            if (this.zzxq.zzej()) {
                this.zzxq.zzi(Math.max(1L, jMin + this.zzxq.zzei()));
                return;
            } else {
                this.zzxq.zzh(jMin);
                return;
            }
        }
        zzdo();
        zzdn();
    }

    private final void zzdn() {
        zzcc zzccVarZzcd = zzcd();
        if (zzccVarZzcd.zzem() && !zzccVarZzcd.zzej()) {
            long jZzdc = zzdc();
            if (jZzdc != 0 && Math.abs(zzbx().currentTimeMillis() - jZzdc) <= zzcf.zzzi.get().longValue()) {
                zza("Dispatch alarm scheduled (ms)", Long.valueOf(zzbx.zzea()));
                zzccVarZzcd.zzen();
            }
        }
    }

    private final void zzdo() {
        if (this.zzxq.zzej()) {
            zzq("All hits dispatched or no network/service. Going to power save mode");
        }
        this.zzxq.cancel();
        zzcc zzccVarZzcd = zzcd();
        if (zzccVarZzcd.zzej()) {
            zzccVarZzcd.cancel();
        }
    }

    private final long zzdp() {
        if (this.zzxp != Long.MIN_VALUE) {
            return this.zzxp;
        }
        long jLongValue = zzcf.zzzd.get().longValue();
        zzdh zzdhVarZzce = zzce();
        zzdhVarZzce.zzcl();
        if (zzdhVarZzce.zzacr) {
            zzdh zzdhVarZzce2 = zzce();
            zzdhVarZzce2.zzcl();
            return ((long) zzdhVarZzce2.zzaat) * 1000;
        }
        return jLongValue;
    }

    public final void zzy(String str) {
        Preconditions.checkNotEmpty(str);
        com.google.android.gms.analytics.zzk.zzaf();
        zzy zzyVarZza = zzdg.zza(zzby(), str);
        if (zzyVarZza == null) {
            zzd("Parsing failed. Ignoring invalid campaign data", str);
            return;
        }
        String strZzfj = zzcf().zzfj();
        if (str.equals(strZzfj)) {
            zzt("Ignoring duplicate install campaign");
            return;
        }
        if (!TextUtils.isEmpty(strZzfj)) {
            zzd("Ignoring multiple install campaigns. original, new", strZzfj, str);
            return;
        }
        zzcf().zzac(str);
        if (zzcf().zzfg().zzj(zzbx.zzeh())) {
            zzd("Campaign received too late, ignoring", zzyVarZza);
            return;
        }
        zzb("Received installation campaign", zzyVarZza);
        Iterator<zzaz> it = this.zzxl.zzf(0L).iterator();
        while (it.hasNext()) {
            zza(it.next(), zzyVarZza);
        }
    }

    private final void zza(zzaz zzazVar, zzy zzyVar) {
        Preconditions.checkNotNull(zzazVar);
        Preconditions.checkNotNull(zzyVar);
        com.google.android.gms.analytics.zza zzaVar = new com.google.android.gms.analytics.zza(zzbw());
        zzaVar.zza(zzazVar.zzct());
        zzaVar.enableAdvertisingIdCollection(zzazVar.zzcu());
        com.google.android.gms.analytics.zzg zzgVarZzm = zzaVar.zzm();
        zzag zzagVar = (zzag) zzgVarZzm.zzb(zzag.class);
        zzagVar.zzl("data");
        zzagVar.zzb(true);
        zzgVarZzm.zza(zzyVar);
        zzab zzabVar = (zzab) zzgVarZzm.zzb(zzab.class);
        zzx zzxVar = (zzx) zzgVarZzm.zzb(zzx.class);
        for (Map.Entry<String, String> entry : zzazVar.zzcw().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if ("an".equals(key)) {
                zzxVar.setAppName(value);
            } else if ("av".equals(key)) {
                zzxVar.setAppVersion(value);
            } else if ("aid".equals(key)) {
                zzxVar.setAppId(value);
            } else if ("aiid".equals(key)) {
                zzxVar.setAppInstallerId(value);
            } else if (ApiHelperImpl.PARAM_UID.equals(key)) {
                zzagVar.setUserId(value);
            } else {
                zzabVar.set(key, value);
            }
        }
        zzb("Sending installation campaign to", zzazVar.zzct(), zzyVar);
        zzgVarZzm.zza(zzcf().zzff());
        zzgVarZzm.zzw();
    }

    private final void zzdq() {
        zzcl();
        com.google.android.gms.analytics.zzk.zzaf();
        this.zzxu = true;
        this.zzxo.disconnect();
        zzdm();
    }
}
