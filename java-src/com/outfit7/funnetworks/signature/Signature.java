package com.outfit7.funnetworks.signature;

import android.content.Context;
import android.text.TextUtils;
import com.outfit7.funnetworks.util.Util;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import org.codehaus.jackson.annotate.JsonAutoDetect;
import org.codehaus.jackson.annotate.JsonMethod;
import org.codehaus.jackson.map.ObjectMapper;

/* JADX INFO: loaded from: classes3.dex */
public class Signature {
    private static final String CONFIG_FILE_NAME = "signature.json";
    private static volatile Signatures signatures;
    private static final Object writeLock = new Object();

    public static ObjectMapper safedk_ObjectMapper_init_7a138a1b3d4f9aefe95a1c15bcc899fe() {
        Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;-><init>()V");
        ObjectMapper objectMapper = new ObjectMapper();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;-><init>()V");
        return objectMapper;
    }

    public static Object safedk_ObjectMapper_readValue_4aea0c7897738a7a13332ecb72735828(ObjectMapper p0, InputStream p1, Class p2) throws IOException {
        Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/io/InputStream;Ljava/lang/Class;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (Signatures) DexBridge.generateEmptyObject("Lcom/outfit7/funnetworks/signature/Signatures;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/io/InputStream;Ljava/lang/Class;)Ljava/lang/Object;");
        Object value = p0.readValue(p1, (Class<Object>) p2);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/io/InputStream;Ljava/lang/Class;)Ljava/lang/Object;");
        return value;
    }

    public static ObjectMapper safedk_ObjectMapper_setVisibility_19f4463a9026b852bb70c6f7bcece956(ObjectMapper p0, JsonMethod p1, JsonAutoDetect.Visibility p2) {
        Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->setVisibility(Lorg/codehaus/jackson/annotate/JsonMethod;Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;)Lorg/codehaus/jackson/map/ObjectMapper;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (ObjectMapper) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/ObjectMapper;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->setVisibility(Lorg/codehaus/jackson/annotate/JsonMethod;Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;)Lorg/codehaus/jackson/map/ObjectMapper;");
        ObjectMapper visibility = p0.setVisibility(p1, p2);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->setVisibility(Lorg/codehaus/jackson/annotate/JsonMethod;Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;)Lorg/codehaus/jackson/map/ObjectMapper;");
        return visibility;
    }

    public static JsonAutoDetect.Visibility safedk_getSField_JsonAutoDetect$Visibility_ANY_385e468291009967470ec340f5f0818d() {
        Logger.d("FasterXMLJackson|SafeDK: SField> Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;->ANY:Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (JsonAutoDetect.Visibility) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;->ANY:Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;");
        JsonAutoDetect.Visibility visibility = JsonAutoDetect.Visibility.ANY;
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;->ANY:Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;");
        return visibility;
    }

    public static JsonMethod safedk_getSField_JsonMethod_FIELD_a631b4decfd26f03cae77e198d197389() {
        Logger.d("FasterXMLJackson|SafeDK: SField> Lorg/codehaus/jackson/annotate/JsonMethod;->FIELD:Lorg/codehaus/jackson/annotate/JsonMethod;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (JsonMethod) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/annotate/JsonMethod;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/annotate/JsonMethod;->FIELD:Lorg/codehaus/jackson/annotate/JsonMethod;");
        JsonMethod jsonMethod = JsonMethod.FIELD;
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/annotate/JsonMethod;->FIELD:Lorg/codehaus/jackson/annotate/JsonMethod;");
        return jsonMethod;
    }

    private static synchronized Signatures getSignatures(Context context) {
        Signatures signatures2;
        synchronized (Signature.class) {
            if (signatures != null) {
                signatures2 = signatures;
            } else {
                synchronized (writeLock) {
                    if (signatures != null) {
                        signatures2 = signatures;
                    } else {
                        try {
                            ObjectMapper mapper = safedk_ObjectMapper_setVisibility_19f4463a9026b852bb70c6f7bcece956(safedk_ObjectMapper_init_7a138a1b3d4f9aefe95a1c15bcc899fe(), safedk_getSField_JsonMethod_FIELD_a631b4decfd26f03cae77e198d197389(), safedk_getSField_JsonAutoDetect$Visibility_ANY_385e468291009967470ec340f5f0818d());
                            Signatures newSignatures = (Signatures) safedk_ObjectMapper_readValue_4aea0c7897738a7a13332ecb72735828(mapper, context.getAssets().open(CONFIG_FILE_NAME), Signatures.class);
                            boolean generalSignatureNonEmpty = !TextUtils.isEmpty(newSignatures.getSignatureMagic());
                            boolean specificSignaturesNonEmpty = (TextUtils.isEmpty(newSignatures.getExceptionSignatureMagic()) || TextUtils.isEmpty(newSignatures.getIapSignatureMagic()) || TextUtils.isEmpty(newSignatures.getPlayerIdSignatureMagic()) || TextUtils.isEmpty(newSignatures.getPushSignatureMagic()) || TextUtils.isEmpty(newSignatures.getEventSignatureMagic())) ? false : true;
                            if (!generalSignatureNonEmpty && !specificSignaturesNonEmpty) {
                                throw new IllegalArgumentException("Ether 'signatureMagic' or all the ['eventSignatureMagic', 'exceptionSignatureMagic', 'iapSignatureMagic', 'playerIdSignatureMagic', 'pushSignatureMagic'] should be defined in 'assets/signatures.json'");
                            }
                            signatures = newSignatures;
                            signatures2 = signatures;
                        } catch (IOException e) {
                            throw new IllegalStateException(String.format("Failed reading signature file: '%s'", CONFIG_FILE_NAME), e);
                        }
                    }
                }
            }
        }
        return signatures2;
    }

    public static String getSignatureMagic(SignatureType signatureType, Context context) {
        Signatures config = getSignatures(context);
        if (!TextUtils.isEmpty(config.getSignatureMagic())) {
            return config.getSignatureMagic();
        }
        switch (signatureType) {
            case IAP:
                return config.getIapSignatureMagic();
            case EVENT:
                return config.getEventSignatureMagic();
            case EXCEPTION:
                return config.getExceptionSignatureMagic();
            case PLAYER_ID:
                return config.getPlayerIdSignatureMagic();
            case PUSH_NOTIFICATION:
                return config.getPushSignatureMagic();
            default:
                return null;
        }
    }

    public static String getSignature(SignatureType signatureType, long timeStamp, Context context) {
        return getSignature(signatureType, Util.getUDID(context, true), timeStamp, context);
    }

    public static String getSignature(SignatureType signatureType, String uid, long timeStamp, Context context) {
        return uid + timeStamp + getSignatureMagic(signatureType, context);
    }
}
