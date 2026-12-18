package com.inmobi.signals.activityrecognition;

import android.app.IntentService;
import android.app.PendingIntent;
import android.content.Intent;
import com.google.android.bee7.repackaged.exoplayer.C;
import com.inmobi.commons.core.utilities.f;
import com.inmobi.signals.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRecognitionManager extends IntentService {
    private static final String a = null;
    private static Object b;
    private static Object c;
    private static Object d;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/activityrecognition/ActivityRecognitionManager;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/activityrecognition/ActivityRecognitionManager;-><clinit>()V");
            safedk_ActivityRecognitionManager_clinit_0eb4147971098af140c9b38c5c7a31a5();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/activityrecognition/ActivityRecognitionManager;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityRecognitionManager() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/activityrecognition/ActivityRecognitionManager;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/signals/activityrecognition/ActivityRecognitionManager;-><init>()V");
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/activityrecognition/ActivityRecognitionManager;->onHandleIntent(Landroid/content/Intent;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            stopSelf();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/activityrecognition/ActivityRecognitionManager;->onHandleIntent(Landroid/content/Intent;)V");
        safedk_ActivityRecognitionManager_onHandleIntent_49acf70ae3e19526302bd9b7e0d1ede9(intent);
        startTimeStats.stopMeasure("Lcom/inmobi/signals/activityrecognition/ActivityRecognitionManager;->onHandleIntent(Landroid/content/Intent;)V");
    }

    static void safedk_ActivityRecognitionManager_clinit_0eb4147971098af140c9b38c5c7a31a5() {
        a = ActivityRecognitionManager.class.getSimpleName();
        b = new Object();
        c = null;
        d = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ActivityRecognitionManager(StartTimeStats p1) {
        super("Activity service");
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/activityrecognition/ActivityRecognitionManager;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/signals/activityrecognition/ActivityRecognitionManager;-><init>()V")) {
            super("Activity service");
        }
    }

    public static void a() {
        byte b2 = 0;
        if (!f.a("signals") || d != null || !com.inmobi.commons.a.a.a()) {
            return;
        }
        Object objA = h.a(com.inmobi.commons.a.a.b(), new a(b2), new a(b2), "com.google.android.gms.location.ActivityRecognition");
        d = objA;
        h.a(objA);
    }

    static void b() {
        if (!f.a("signals") || d == null) {
            return;
        }
        h.b(d);
        synchronized (b) {
            c = null;
        }
        d = null;
    }

    protected void safedk_ActivityRecognitionManager_onHandleIntent_49acf70ae3e19526302bd9b7e0d1ede9(Intent p0) {
        if (d != null) {
            try {
                Class<?> cls = Class.forName("com.google.android.gms.location.ActivityRecognitionResult");
                if (((Boolean) cls.getMethod("hasResult", Intent.class).invoke(null, p0)).booleanValue()) {
                    Object objInvoke = cls.getMethod("extractResult", Intent.class).invoke(null, p0);
                    Method method = cls.getMethod("getMostProbableActivity", null);
                    synchronized (b) {
                        try {
                            c = method.invoke(objInvoke, null);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (ClassNotFoundException e) {
            } catch (IllegalAccessException e2) {
            } catch (NoSuchMethodException e3) {
            } catch (InvocationTargetException e4) {
            }
        }
    }

    public static int c() {
        int i;
        int iIntValue = -1;
        if (c == null) {
            return -1;
        }
        synchronized (b) {
            if (c != null) {
                try {
                    iIntValue = ((Integer) Class.forName("com.google.android.gms.location.DetectedActivity").getMethod("getType", null).invoke(c, null)).intValue();
                    c = null;
                    i = iIntValue;
                } catch (ClassNotFoundException e) {
                    i = iIntValue;
                } catch (IllegalAccessException e2) {
                    i = iIntValue;
                } catch (NoSuchMethodException e3) {
                    i = iIntValue;
                } catch (InvocationTargetException e4) {
                    i = iIntValue;
                } catch (Exception e5) {
                    i = iIntValue;
                }
            } else {
                i = iIntValue;
            }
        }
        return i;
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class a implements InvocationHandler {
        private a() {
        }

        /* synthetic */ a(byte b) {
            this();
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (objArr != null) {
                if (!method.getName().equals("onConnected")) {
                    if (method.getName().equals("onConnectionSuspended")) {
                        return null;
                    }
                } else {
                    if (!com.inmobi.commons.a.a.a()) {
                        return null;
                    }
                    PendingIntent service = PendingIntent.getService(com.inmobi.commons.a.a.b(), 0, new Intent(com.inmobi.commons.a.a.b(), (Class<?>) ActivityRecognitionManager.class), C.SAMPLE_FLAG_DECODE_ONLY);
                    try {
                        Field declaredField = Class.forName("com.google.android.gms.location.ActivityRecognition").getDeclaredField("ActivityRecognitionApi");
                        Class.forName("com.google.android.gms.location.ActivityRecognitionApi").getMethod("requestActivityUpdates", Class.forName("com.google.android.gms.common.api.GoogleApiClient"), Long.TYPE, PendingIntent.class).invoke(declaredField.get(null), ActivityRecognitionManager.d, 1000, service);
                        return null;
                    } catch (ClassNotFoundException e) {
                        String unused = ActivityRecognitionManager.a;
                        return null;
                    } catch (IllegalAccessException e2) {
                        String unused2 = ActivityRecognitionManager.a;
                        return null;
                    } catch (NoSuchFieldException e3) {
                        String unused3 = ActivityRecognitionManager.a;
                        return null;
                    } catch (NoSuchMethodException e4) {
                        String unused4 = ActivityRecognitionManager.a;
                        return null;
                    } catch (InvocationTargetException e5) {
                        String unused5 = ActivityRecognitionManager.a;
                        return null;
                    }
                }
            }
            return method.invoke(this, objArr);
        }
    }
}
