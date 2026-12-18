package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AdvancedWebView.java */
/* JADX INFO: loaded from: classes3.dex */
public class fc extends WebView {
    private static final Logger a = null;
    private fg b;
    private Field c;
    private Object d;
    private Handler e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fc;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/fc;-><clinit>()V");
            safedk_fc_clinit_7bf19b4fa66a0e97503e400b1aeb9a39();
            startTimeStats.stopMeasure("Liqzone/fc;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public fc(Context context, Executor bulkThreads) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fc;-><init>(Landroid/content/Context;Ljava/util/concurrent/Executor;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, bulkThreads, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/fc;-><init>(Landroid/content/Context;Ljava/util/concurrent/Executor;)V");
    }

    static /* synthetic */ Handler a(fc x0, Handler x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fc;->a(Liqzone/fc;Landroid/os/Handler;)Landroid/os/Handler;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (Handler) DexBridge.generateEmptyObject("Landroid/os/Handler;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/fc;->a(Liqzone/fc;Landroid/os/Handler;)Landroid/os/Handler;");
        Handler handlerSafedk_fc_a_65346fe3551dfd4027c7daf9185e8566 = safedk_fc_a_65346fe3551dfd4027c7daf9185e8566(x0, x1);
        startTimeStats.stopMeasure("Liqzone/fc;->a(Liqzone/fc;Landroid/os/Handler;)Landroid/os/Handler;");
        return handlerSafedk_fc_a_65346fe3551dfd4027c7daf9185e8566;
    }

    static /* synthetic */ fg a(fc x0, fg x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fc;->a(Liqzone/fc;Liqzone/fg;)Liqzone/fg;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/fc;->a(Liqzone/fc;Liqzone/fg;)Liqzone/fg;");
        fg fgVarSafedk_fc_a_c6017f5a83747ac0425bed76fdacde29 = safedk_fc_a_c6017f5a83747ac0425bed76fdacde29(x0, x1);
        startTimeStats.stopMeasure("Liqzone/fc;->a(Liqzone/fc;Liqzone/fg;)Liqzone/fg;");
        return fgVarSafedk_fc_a_c6017f5a83747ac0425bed76fdacde29;
    }

    static /* synthetic */ Object a(fc x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fc;->a(Liqzone/fc;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return DexBridge.generateEmptyObject("Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/fc;->a(Liqzone/fc;)Ljava/lang/Object;");
        Object objSafedk_fc_a_1ebef310f90376f34484898f4d286688 = safedk_fc_a_1ebef310f90376f34484898f4d286688(x0);
        startTimeStats.stopMeasure("Liqzone/fc;->a(Liqzone/fc;)Ljava/lang/Object;");
        return objSafedk_fc_a_1ebef310f90376f34484898f4d286688;
    }

    static /* synthetic */ Object a(fc x0, Object x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fc;->a(Liqzone/fc;Ljava/lang/Object;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return DexBridge.generateEmptyObject("Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/fc;->a(Liqzone/fc;Ljava/lang/Object;)Ljava/lang/Object;");
        Object objSafedk_fc_a_d7ce8685e899a419a41d89201ce37a6b = safedk_fc_a_d7ce8685e899a419a41d89201ce37a6b(x0, x1);
        startTimeStats.stopMeasure("Liqzone/fc;->a(Liqzone/fc;Ljava/lang/Object;)Ljava/lang/Object;");
        return objSafedk_fc_a_d7ce8685e899a419a41d89201ce37a6b;
    }

    static /* synthetic */ Field a(fc x0, Field x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fc;->a(Liqzone/fc;Ljava/lang/reflect/Field;)Ljava/lang/reflect/Field;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (Field) DexBridge.generateEmptyObject("Ljava/lang/reflect/Field;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/fc;->a(Liqzone/fc;Ljava/lang/reflect/Field;)Ljava/lang/reflect/Field;");
        Field fieldSafedk_fc_a_7f1ea7b6d284a47da67227485c37fa26 = safedk_fc_a_7f1ea7b6d284a47da67227485c37fa26(x0, x1);
        startTimeStats.stopMeasure("Liqzone/fc;->a(Liqzone/fc;Ljava/lang/reflect/Field;)Ljava/lang/reflect/Field;");
        return fieldSafedk_fc_a_7f1ea7b6d284a47da67227485c37fa26;
    }

    static /* synthetic */ Map a(Class x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fc;->a(Ljava/lang/Class;)Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/fc;->a(Ljava/lang/Class;)Ljava/util/Map;");
        Map mapSafedk_fc_a_d74ee7d4fef7e4cd004b1616450c4351 = safedk_fc_a_d74ee7d4fef7e4cd004b1616450c4351(x0);
        startTimeStats.stopMeasure("Liqzone/fc;->a(Ljava/lang/Class;)Ljava/util/Map;");
        return mapSafedk_fc_a_d74ee7d4fef7e4cd004b1616450c4351;
    }

    static /* synthetic */ Logger a() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fc;->a()Lorg/slf4j/Logger;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/fc;->a()Lorg/slf4j/Logger;");
        Logger loggerSafedk_fc_a_006d516fd3d8c1dfe3e7f6b2e02d6c8c = safedk_fc_a_006d516fd3d8c1dfe3e7f6b2e02d6c8c();
        startTimeStats.stopMeasure("Liqzone/fc;->a()Lorg/slf4j/Logger;");
        return loggerSafedk_fc_a_006d516fd3d8c1dfe3e7f6b2e02d6c8c;
    }

    public static void a(String className, Object objectSwapContexts, Context context, HashSet<Class<?>> hashSet) throws IllegalAccessException, IllegalArgumentException {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fc;->a(Ljava/lang/String;Ljava/lang/Object;Landroid/content/Context;Ljava/util/HashSet;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/fc;->a(Ljava/lang/String;Ljava/lang/Object;Landroid/content/Context;Ljava/util/HashSet;)V");
            safedk_fc_a_e14652166df5a1380a1b82b94345f13a(className, objectSwapContexts, context, hashSet);
            startTimeStats.stopMeasure("Liqzone/fc;->a(Ljava/lang/String;Ljava/lang/Object;Landroid/content/Context;Ljava/util/HashSet;)V");
        }
    }

    static /* synthetic */ Field b(fc x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fc;->b(Liqzone/fc;)Ljava/lang/reflect/Field;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (Field) DexBridge.generateEmptyObject("Ljava/lang/reflect/Field;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/fc;->b(Liqzone/fc;)Ljava/lang/reflect/Field;");
        Field fieldSafedk_fc_b_86cfa4beaba46325414987e392dc2b5d = safedk_fc_b_86cfa4beaba46325414987e392dc2b5d(x0);
        startTimeStats.stopMeasure("Liqzone/fc;->b(Liqzone/fc;)Ljava/lang/reflect/Field;");
        return fieldSafedk_fc_b_86cfa4beaba46325414987e392dc2b5d;
    }

    private static Map<String, Field> b(Class<?> cls) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fc;->b(Ljava/lang/Class;)Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/fc;->b(Ljava/lang/Class;)Ljava/util/Map;");
        Map<String, Field> mapSafedk_fc_b_5f4eecbf3e7f980ba3dcdd0fe03ed9e1 = safedk_fc_b_5f4eecbf3e7f980ba3dcdd0fe03ed9e1(cls);
        startTimeStats.stopMeasure("Liqzone/fc;->b(Ljava/lang/Class;)Ljava/util/Map;");
        return mapSafedk_fc_b_5f4eecbf3e7f980ba3dcdd0fe03ed9e1;
    }

    static /* synthetic */ fg c(fc x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fc;->c(Liqzone/fc;)Liqzone/fg;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/fc;->c(Liqzone/fc;)Liqzone/fg;");
        fg fgVarSafedk_fc_c_357176cec8f15d8ccc370e93c3365f3c = safedk_fc_c_357176cec8f15d8ccc370e93c3365f3c(x0);
        startTimeStats.stopMeasure("Liqzone/fc;->c(Liqzone/fc;)Liqzone/fg;");
        return fgVarSafedk_fc_c_357176cec8f15d8ccc370e93c3365f3c;
    }

    static /* synthetic */ Handler d(fc x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fc;->d(Liqzone/fc;)Landroid/os/Handler;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (Handler) DexBridge.generateEmptyObject("Landroid/os/Handler;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/fc;->d(Liqzone/fc;)Landroid/os/Handler;");
        Handler handlerSafedk_fc_d_a668581e03aebdd9dc7e993f49747a6b = safedk_fc_d_a668581e03aebdd9dc7e993f49747a6b(x0);
        startTimeStats.stopMeasure("Liqzone/fc;->d(Liqzone/fc;)Landroid/os/Handler;");
        return handlerSafedk_fc_d_a668581e03aebdd9dc7e993f49747a6b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.IQzone");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setActivity(Activity activity) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fc;->setActivity(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/fc;->setActivity(Landroid/app/Activity;)V");
            safedk_fc_setActivity_7310511c82e1ca9caf190c1a4eab56a6(activity);
            startTimeStats.stopMeasure("Liqzone/fc;->setActivity(Landroid/app/Activity;)V");
        }
    }

    static Logger safedk_fc_a_006d516fd3d8c1dfe3e7f6b2e02d6c8c() {
        return a;
    }

    static Object safedk_fc_a_1ebef310f90376f34484898f4d286688(fc p0) {
        return p0.d;
    }

    static Handler safedk_fc_a_65346fe3551dfd4027c7daf9185e8566(fc p0, Handler p1) {
        p0.e = p1;
        return p1;
    }

    static Field safedk_fc_a_7f1ea7b6d284a47da67227485c37fa26(fc p0, Field p1) {
        p0.c = p1;
        return p1;
    }

    static fg safedk_fc_a_c6017f5a83747ac0425bed76fdacde29(fc p0, fg p1) {
        p0.b = p1;
        return p1;
    }

    static Map safedk_fc_a_d74ee7d4fef7e4cd004b1616450c4351(Class p0) {
        return b((Class<?>) p0);
    }

    static Object safedk_fc_a_d7ce8685e899a419a41d89201ce37a6b(fc p0, Object p1) {
        p0.d = p1;
        return p1;
    }

    static Field safedk_fc_b_86cfa4beaba46325414987e392dc2b5d(fc p0) {
        return p0.c;
    }

    static fg safedk_fc_c_357176cec8f15d8ccc370e93c3365f3c(fc p0) {
        return p0.b;
    }

    static Handler safedk_fc_d_a668581e03aebdd9dc7e993f49747a6b(fc p0) {
        return p0.e;
    }

    static void safedk_fc_clinit_7bf19b4fa66a0e97503e400b1aeb9a39() {
        a = LoggerFactory.getLogger(fc.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private fc(Context p1, final Executor p2, StartTimeStats p3) {
        super(p1);
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fc;-><init>(Landroid/content/Context;Ljava/util/concurrent/Executor;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/fc;-><init>(Landroid/content/Context;Ljava/util/concurrent/Executor;)V")) {
            return;
        }
        super(p1);
        if (!(p1 instanceof Activity)) {
            setFocusable(true);
            setOnTouchListener(new View.OnTouchListener() { // from class: iqzone.fc.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v, MotionEvent event) {
                    switch (event.getAction()) {
                        case 0:
                        case 1:
                            if (!v.hasFocus()) {
                                v.requestFocus();
                            }
                            break;
                    }
                    return false;
                }
            });
            if (Build.VERSION.SDK_INT < 19) {
                Runnable runnable = new Runnable() { // from class: iqzone.fc.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Map<String, Field> allWebViewMap = fc.a(WebView.class);
                            for (Field field : allWebViewMap.values()) {
                                if (field.getName().equals("mPrivateHandler")) {
                                    fc.a(fc.this, field);
                                    fc.a(fc.this, fc.this);
                                } else if (field.getName().equals("mProvider")) {
                                    field.setAccessible(true);
                                    fc.a(fc.this, field.get(fc.this));
                                    fc.a(fc.this, fc.a(fc.a(fc.this).getClass()).get("mPrivateHandler"));
                                } else {
                                    continue;
                                }
                                Map<String, Field> allMap = fc.a(fc.a(fc.this).getClass());
                                List<Field> allFields = new ArrayList<>(allMap.values());
                                Collections.sort(allFields, new Comparator<Field>() { // from class: iqzone.fc.2.1
                                    @Override // java.util.Comparator
                                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                    public int compare(Field o1, Field o2) {
                                        return o1.getName().compareTo(o2.getName());
                                    }
                                });
                                Field coreViewField = allMap.get("mWebViewCore");
                                if (coreViewField != null) {
                                    coreViewField.setAccessible(true);
                                    fe coreWrapper = new fe(coreViewField.get(fc.a(fc.this)));
                                    fc.a(fc.this, (fg) new fh(fc.this.getContext(), coreWrapper, p2));
                                    fc.b(fc.this).setAccessible(true);
                                    fc.a(fc.this, (Handler) fc.b(fc.this).get(fc.a(fc.this)));
                                    Handler newHandler = new af() { // from class: iqzone.fc.2.2
                                        @Override // iqzone.af, android.os.Handler
                                        public void dispatchMessage(Message msg) {
                                            try {
                                                if (msg.getCallback() != null && msg.getCallback().getClass().getName().endsWith("InvokeListBox")) {
                                                    Runnable callback = msg.getCallback();
                                                    List<fd> containers = new ArrayList<>();
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    Field multipleField = callback.getClass().getDeclaredField("mMultiple");
                                                                    multipleField.setAccessible(true);
                                                                    boolean isMultiple = multipleField.getBoolean(callback);
                                                                    Field containersField = callback.getClass().getDeclaredField("mContainers");
                                                                    containersField.setAccessible(true);
                                                                    Object[] originalContainers = (Object[]) containersField.get(callback);
                                                                    int length = originalContainers.length;
                                                                    int i = 0;
                                                                    while (true) {
                                                                        int i2 = i;
                                                                        if (i2 < length) {
                                                                            Object origContainer = originalContainers[i2];
                                                                            Field stringField = origContainer.getClass().getDeclaredField("mString");
                                                                            Field enabledIntField = origContainer.getClass().getDeclaredField("mEnabled");
                                                                            Field idIntField = origContainer.getClass().getDeclaredField("mId");
                                                                            stringField.setAccessible(true);
                                                                            enabledIntField.setAccessible(true);
                                                                            idIntField.setAccessible(true);
                                                                            String string = (String) stringField.get(origContainer);
                                                                            int enabled = ((Integer) enabledIntField.get(origContainer)).intValue();
                                                                            int id = ((Integer) idIntField.get(origContainer)).intValue();
                                                                            containers.add(new fd(string, enabled, id));
                                                                            i = i2 + 1;
                                                                        } else {
                                                                            fc.c(fc.this).a(containers, isMultiple);
                                                                            fc.c(fc.this).a();
                                                                            return;
                                                                        }
                                                                    }
                                                                } catch (IllegalAccessException e) {
                                                                    fc.a().error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
                                                                    return;
                                                                }
                                                            } catch (IllegalArgumentException e2) {
                                                                fc.a().error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
                                                                return;
                                                            }
                                                        } catch (NoSuchFieldException e3) {
                                                            fc.a().error(HttpFunctions.ERROR_PREFIX, (Throwable) e3);
                                                            return;
                                                        }
                                                    } catch (SecurityException e4) {
                                                        fc.a().error(HttpFunctions.ERROR_PREFIX, (Throwable) e4);
                                                        return;
                                                    }
                                                } else {
                                                    try {
                                                        fc.d(fc.this).dispatchMessage(msg);
                                                        return;
                                                    } catch (Throwable t) {
                                                        fc.a().error("ERROR", t);
                                                        return;
                                                    }
                                                }
                                            } catch (Throwable t2) {
                                                fc.a().error(HttpFunctions.ERROR_PREFIX, t2);
                                            }
                                            fc.a().error(HttpFunctions.ERROR_PREFIX, t2);
                                        }
                                    };
                                    fc.b(fc.this).set(fc.a(fc.this), newHandler);
                                    return;
                                }
                            }
                        } catch (Throwable t) {
                            fc.a().error("ERROR", t);
                        }
                    }
                };
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    runnable.run();
                } else {
                    Handler handler = new af(Looper.getMainLooper());
                    handler.post(runnable);
                }
            }
        }
    }

    private static Map<String, Field> safedk_fc_b_5f4eecbf3e7f980ba3dcdd0fe03ed9e1(Class<?> clazz) {
        Map<String, Field> returnVals = new HashMap<>();
        Field[] declared = clazz.getDeclaredFields();
        for (Field field : declared) {
            returnVals.put(field.getName(), field);
        }
        if (clazz.getSuperclass() != null) {
            Class<?> superClass = clazz.getSuperclass();
            Map<String, Field> supers = b(superClass);
            for (Map.Entry<String, Field> entry : supers.entrySet()) {
                if (!returnVals.containsKey(entry.getKey())) {
                    returnVals.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return returnVals;
    }

    public void safedk_fc_setActivity_7310511c82e1ca9caf190c1a4eab56a6(Activity p0) {
        try {
            a("CallbackProxy", this, p0, new HashSet());
        } catch (Throwable e) {
            a.error("ERROR", e);
        }
        a.debug("1");
        try {
            Map<String, Field> allWebViewMap = b((Class<?>) WebView.class);
            Field contextField = allWebViewMap.get("mContext");
            if (contextField != null) {
                contextField.setAccessible(true);
                contextField.set(this, p0);
                if (this.c != null && this.d != null && this.e != null) {
                    this.c.set(this.d, this.e);
                }
            }
            for (Field field : allWebViewMap.values()) {
                Object classic = null;
                if (field.getName().equals("mProvider")) {
                    field.setAccessible(true);
                    classic = field.get(this);
                } else if (field.getName().equals("mPrivateHandler")) {
                    classic = this;
                }
                if (classic != null) {
                    Map<String, Field> allClassicMap = b(classic.getClass());
                    Field contextField2 = allClassicMap.get("mContext");
                    if (contextField2 != null) {
                        contextField2.setAccessible(true);
                        contextField2.set(classic, p0);
                        if (this.d != null && this.e != null) {
                            this.c.set(this.d, this.e);
                        }
                    }
                    Field coreViewField = allClassicMap.get("mWebViewCore");
                    if (coreViewField == null) {
                        break;
                    }
                    coreViewField.setAccessible(true);
                    Object classicCore = coreViewField.get(classic);
                    if (classicCore == null) {
                        break;
                    }
                    Map<String, Field> allCoreMap = b(classicCore.getClass());
                    Field coreContextField = allCoreMap.get("mContext");
                    if (coreContextField == null) {
                        break;
                    }
                    coreContextField.setAccessible(true);
                    coreContextField.set(classicCore, p0);
                    break;
                }
            }
            a.debug(Values.VAST_VERSION);
        } catch (Throwable e2) {
            a.error("ERROR", e2);
        }
    }

    public static void safedk_fc_a_e14652166df5a1380a1b82b94345f13a(String p0, Object p1, Context p2, HashSet<Class<?>> done) throws IllegalAccessException, IllegalArgumentException {
        Class<?> thisClass = p1.getClass();
        a.debug("setting context 1 " + thisClass.getCanonicalName());
        done.add(thisClass);
        Map<String, Field> allFields = b(thisClass);
        for (Field field : allFields.values()) {
            a.debug("field " + field.getName());
            field.setAccessible(true);
            Object val = field.get(p1);
            if (p0 == null || (val != null && val.getClass() != null && !done.contains(val.getClass()))) {
                if (p0 == null || val.getClass().toString().contains(p0)) {
                    if (val instanceof Context) {
                        a.debug("setting context " + field.getName());
                        field.set(p1, p2);
                    } else if (p0 != null) {
                        a(null, val, p2, done);
                    }
                } else {
                    a(p0, val, p2, done);
                }
            }
        }
    }
}
