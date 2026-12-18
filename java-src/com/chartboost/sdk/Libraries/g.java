package com.chartboost.sdk.Libraries;

import com.safedk.android.internal.partials.ChartboostFilesBridge;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final File e;
    public final File f;
    public final File g;

    g(File file) {
        this.a = new File(file, ".chartboost");
        if (!ChartboostFilesBridge.fileExists(this.a)) {
            ChartboostFilesBridge.fileMkdirs(this.a);
        }
        this.b = a(this.a, "css");
        this.c = a(this.a, "html");
        this.d = a(this.a, "images");
        this.e = a(this.a, "js");
        this.f = a(this.a, "templates");
        this.g = a(this.a, "videos");
    }

    private static File a(File file, String str) {
        File file2 = new File(file, str);
        if (!ChartboostFilesBridge.fileExists(file2)) {
            ChartboostFilesBridge.fileMkdir(file2);
        }
        return file2;
    }
}
