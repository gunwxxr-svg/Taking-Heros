package iqzone;

import android.util.SparseBooleanArray;
import com.google.android.gms.drive.MetadataChangeSet;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: CoreWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
public class fe {
    private static final Logger a = null;
    private final Object b;
    private final Class<? extends Object> c;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fe;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/fe;-><clinit>()V");
            safedk_fe_clinit_e9faf96614dc1d52632386978773c098();
            startTimeStats.stopMeasure("Liqzone/fe;-><clinit>()V");
        }
    }

    static void safedk_fe_clinit_e9faf96614dc1d52632386978773c098() {
        a = LoggerFactory.getLogger(fe.class);
    }

    public fe(Object core) {
        this.b = core;
        this.c = core.getClass();
    }

    public void a(int count, SparseBooleanArray booleanArray) {
        try {
            Method method = this.c.getDeclaredMethod("sendMessage", Integer.TYPE, Integer.TYPE, Integer.TYPE, Object.class);
            method.setAccessible(true);
            method.invoke(this.b, 123, Integer.valueOf(count), 0, booleanArray);
        } catch (IllegalAccessException e) {
            a.error("ERROR", (Throwable) e);
        } catch (IllegalArgumentException e2) {
            a.error("ERROR", (Throwable) e2);
        } catch (NoSuchMethodException e3) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e3);
        } catch (SecurityException e4) {
            a.error("ERROR", (Throwable) e4);
        } catch (InvocationTargetException e5) {
            a.error("ERROR", (Throwable) e5);
        }
    }

    public void a(int id) {
        a.debug("send ok " + this.c.getName());
        for (Method method : this.c.getDeclaredMethods()) {
            a.debug("method " + method.getName());
        }
        try {
            Method method2 = this.c.getDeclaredMethod("sendMessage", Integer.TYPE, Integer.TYPE, Integer.TYPE);
            method2.setAccessible(true);
            method2.invoke(this.b, Integer.valueOf(MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES), Integer.valueOf(id), 0);
        } catch (IllegalAccessException e) {
            a.error("ERROR", (Throwable) e);
        } catch (IllegalArgumentException e2) {
            a.error("ERROR", (Throwable) e2);
        } catch (NoSuchMethodException e3) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e3);
        } catch (SecurityException e4) {
            a.error("ERROR", (Throwable) e4);
        } catch (InvocationTargetException e5) {
            a.error("ERROR", (Throwable) e5);
        }
    }

    public void a() {
        try {
            Method method = this.c.getDeclaredMethod("sendMessage", Integer.TYPE, Integer.TYPE, Integer.TYPE);
            method.setAccessible(true);
            method.invoke(this.b, Integer.valueOf(MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES), -2, 0);
        } catch (IllegalAccessException e) {
            a.error("ERROR", (Throwable) e);
        } catch (IllegalArgumentException e2) {
            a.error("ERROR", (Throwable) e2);
        } catch (NoSuchMethodException e3) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e3);
        } catch (SecurityException e4) {
            a.error("ERROR", (Throwable) e4);
        } catch (InvocationTargetException e5) {
            a.error("ERROR", (Throwable) e5);
        }
    }
}
