package com.smaato.soma.mediation;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public class MediationEventNativeAdapterFactory {
    protected static MediationEventNativeAdapterFactory instance;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/mediation/MediationEventNativeAdapterFactory;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/mediation/MediationEventNativeAdapterFactory;-><clinit>()V");
            safedk_MediationEventNativeAdapterFactory_clinit_b741a6f92632b80b28bae044063a747d();
            startTimeStats.stopMeasure("Lcom/smaato/soma/mediation/MediationEventNativeAdapterFactory;-><clinit>()V");
        }
    }

    static void safedk_MediationEventNativeAdapterFactory_clinit_b741a6f92632b80b28bae044063a747d() {
        instance = new MediationEventNativeAdapterFactory();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static MediationEventNative create(String className) throws Exception {
        if (className == null) {
            return null;
        }
        return instance.internalCreate(Class.forName(className).asSubclass(MediationEventNative.class));
    }

    @Deprecated
    public static void setInstance(MediationEventNativeAdapterFactory customEventNativeFactory) {
        instance = customEventNativeFactory;
    }

    public MediationEventNative internalCreate(Class<? extends MediationEventNative> nativeClass) throws Exception {
        Constructor<?> nativeConstructor = nativeClass.getDeclaredConstructor((Class[]) null);
        nativeConstructor.setAccessible(true);
        return nativeConstructor.newInstance(new Object[0]);
    }
}
