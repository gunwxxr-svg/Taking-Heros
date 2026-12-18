package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: UrlResolver.java */
/* JADX INFO: loaded from: classes4.dex */
public class cn {
    private static final String[] kz = null;

    @Nullable
    private a kA;

    @NonNull
    private final String url;

    /* JADX INFO: compiled from: UrlResolver.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void M(@Nullable String str);
    }

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cn;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cn;-><clinit>()V");
            safedk_cn_clinit_e5e1cc770c7ff7bcb7c9b60b019db5f7();
            startTimeStats.stopMeasure("Lcom/my/target/cn;-><clinit>()V");
        }
    }

    static void safedk_cn_clinit_e5e1cc770c7ff7bcb7c9b60b019db5f7() {
        kz = new String[]{"http://play.google.com", "https://play.google.com", "http://market.android.com", "https://market.android.com", "market://", "samsungapps://"};
    }

    public static boolean S(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : kz) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean T(@NonNull String str) {
        return str.startsWith("samsungapps://");
    }

    @NonNull
    public static cn U(@NonNull String str) {
        return new cn(str);
    }

    private cn(@NonNull String str) {
        this.url = str;
    }

    @NonNull
    public cn a(@Nullable a aVar) {
        this.kA = aVar;
        return this;
    }

    public void y(@NonNull Context context) {
        final Context applicationContext = context.getApplicationContext();
        h.b(new Runnable() { // from class: com.my.target.cn.1
            @Override // java.lang.Runnable
            public void run() {
                final String strF = ax.am().f(cn.this.url, applicationContext);
                if (cn.this.kA != null) {
                    h.c(new Runnable() { // from class: com.my.target.cn.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (cn.this.kA != null) {
                                cn.this.kA.M(strF);
                                cn.this.kA = null;
                            }
                        }
                    });
                }
            }
        });
    }
}
