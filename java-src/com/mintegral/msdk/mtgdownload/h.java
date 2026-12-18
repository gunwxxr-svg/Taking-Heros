package com.mintegral.msdk.mtgdownload;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: NotificationBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {
    protected Context d;
    protected Notification e;
    protected Notification.Builder f;
    protected PendingIntent g;

    public h(Context context) {
        this.d = context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 16) {
            this.f = new Notification.Builder(context);
        } else {
            this.e = new Notification();
        }
    }

    public final void b() {
        if (Build.VERSION.SDK_INT >= 16) {
            try {
                Field declaredField = Notification.Builder.class.getDeclaredField("mActions");
                declaredField.setAccessible(true);
                declaredField.set(this.f, declaredField.get(this.f).getClass().newInstance());
            } catch (Exception e) {
            }
        }
    }

    public final h a(PendingIntent pendingIntent) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f.setContentIntent(pendingIntent);
        } else {
            this.g = pendingIntent;
        }
        return this;
    }

    public final h a(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f.setOngoing(z);
        } else if (z) {
            this.e.flags |= 2;
        } else {
            this.e.flags &= -3;
        }
        return this;
    }

    public final h b(boolean z) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f.setAutoCancel(z);
        } else if (z) {
            this.e.flags |= 16;
        } else {
            this.e.flags &= -17;
        }
        return this;
    }

    public final h c() {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f.setSmallIcon(android.R.drawable.stat_sys_download);
        } else {
            this.e.icon = android.R.drawable.stat_sys_download;
        }
        return this;
    }

    public final h c(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f.setTicker(charSequence);
        } else {
            this.e.tickerText = charSequence;
        }
        return this;
    }

    public final h a(long j) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f.setWhen(j);
        } else {
            this.e.when = j;
        }
        return this;
    }
}
