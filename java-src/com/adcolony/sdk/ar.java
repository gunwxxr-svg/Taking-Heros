package com.adcolony.sdk;

import android.app.Activity;
import android.os.StatFs;
import com.safedk.android.internal.partials.AdColonyFilesBridge;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
class ar {
    private String a;
    private String b;
    private String c;
    private String d;
    private File e;
    private File f;
    private File g;

    ar() {
    }

    boolean a() {
        new aa.a().a("Configuring storage").a(aa.d);
        l lVarA = a.a();
        this.a = c() + "/adc3/";
        this.b = this.a + "media/";
        this.e = new File(this.b);
        if (!this.e.isDirectory()) {
            AdColonyFilesBridge.fileDelete(this.e);
            AdColonyFilesBridge.fileMkdirs(this.e);
        }
        if (!this.e.isDirectory()) {
            lVarA.a(true);
            return false;
        }
        if (a(this.b) < 2.097152E7d) {
            new aa.a().a("Not enough memory available at media path, disabling AdColony.").a(aa.e);
            lVarA.a(true);
            return false;
        }
        this.c = c() + "/adc3/data/";
        this.f = new File(this.c);
        if (!this.f.isDirectory()) {
            AdColonyFilesBridge.fileDelete(this.f);
        }
        AdColonyFilesBridge.fileMkdirs(this.f);
        this.d = this.a + "tmp/";
        this.g = new File(this.d);
        if (!this.g.isDirectory()) {
            AdColonyFilesBridge.fileDelete(this.g);
            AdColonyFilesBridge.fileMkdirs(this.g);
        }
        return true;
    }

    boolean b() {
        if (this.e == null || this.f == null || this.g == null) {
            return false;
        }
        if (!this.e.isDirectory()) {
            AdColonyFilesBridge.fileDelete(this.e);
        }
        if (!this.f.isDirectory()) {
            AdColonyFilesBridge.fileDelete(this.f);
        }
        if (!this.g.isDirectory()) {
            AdColonyFilesBridge.fileDelete(this.g);
        }
        AdColonyFilesBridge.fileMkdirs(this.e);
        AdColonyFilesBridge.fileMkdirs(this.f);
        AdColonyFilesBridge.fileMkdirs(this.g);
        return true;
    }

    String c() {
        Activity activityC = a.c();
        return activityC == null ? "" : activityC.getFilesDir().getAbsolutePath();
    }

    double a(String str) {
        try {
            StatFs statFs = new StatFs(str);
            return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
        } catch (RuntimeException e) {
            return 0.0d;
        }
    }

    String d() {
        return this.b;
    }

    String e() {
        return this.c;
    }

    String f() {
        return this.d;
    }

    String g() {
        return this.a;
    }
}
