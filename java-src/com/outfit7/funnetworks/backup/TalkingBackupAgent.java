package com.outfit7.funnetworks.backup;

import android.app.backup.BackupAgentHelper;
import android.app.backup.BackupDataInput;
import android.app.backup.BackupDataOutput;
import android.app.backup.BackupManager;
import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.List;
import org.codehaus.jackson.annotate.JsonAutoDetect;
import org.codehaus.jackson.annotate.JsonMethod;
import org.codehaus.jackson.map.InjectableValues;
import org.codehaus.jackson.map.ObjectMapper;

/* JADX INFO: loaded from: classes.dex */
public class TalkingBackupAgent extends BackupAgentHelper {
    private static final String BACKUP_FILE_ENDING = "_backup.json";
    private static final String BACKUP_ROOT_FOLDER = "backup";
    public static final String STORE_BACKUP_PREFERENCE_KEY = "storeBackup";
    private static final String TAG = TalkingBackupAgent.class.getSimpleName();
    private static ObjectMapper mapper = safedk_ObjectMapper_enableDefaultTyping_e6a76050687aedebdc5db336aac25faa(safedk_ObjectMapper_setVisibility_19f4463a9026b852bb70c6f7bcece956(safedk_ObjectMapper_init_7a138a1b3d4f9aefe95a1c15bcc899fe(), safedk_getSField_JsonMethod_FIELD_a631b4decfd26f03cae77e198d197389(), safedk_getSField_JsonAutoDetect$Visibility_ANY_385e468291009967470ec340f5f0818d()), safedk_getSField_ObjectMapper$DefaultTyping_NON_FINAL_c9d2401b793744c19abe2d8908f40dc4());

    public static InjectableValues.Std safedk_InjectableValues$Std_addValue_b295770f626c63cc37893bca667ee73b(InjectableValues.Std p0, Class p1, Object p2) {
        Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/InjectableValues$Std;->addValue(Ljava/lang/Class;Ljava/lang/Object;)Lorg/codehaus/jackson/map/InjectableValues$Std;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (InjectableValues.Std) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/InjectableValues$Std;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/InjectableValues$Std;->addValue(Ljava/lang/Class;Ljava/lang/Object;)Lorg/codehaus/jackson/map/InjectableValues$Std;");
        InjectableValues.Std stdAddValue = p0.addValue((Class<?>) p1, p2);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/InjectableValues$Std;->addValue(Ljava/lang/Class;Ljava/lang/Object;)Lorg/codehaus/jackson/map/InjectableValues$Std;");
        return stdAddValue;
    }

    public static InjectableValues.Std safedk_InjectableValues$Std_init_3e479752d96897ace6e3f7f4fb738e51() {
        Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/InjectableValues$Std;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/InjectableValues$Std;-><init>()V");
        InjectableValues.Std std = new InjectableValues.Std();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/InjectableValues$Std;-><init>()V");
        return std;
    }

    public static ObjectMapper safedk_ObjectMapper_enableDefaultTyping_e6a76050687aedebdc5db336aac25faa(ObjectMapper p0, ObjectMapper.DefaultTyping p1) {
        Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->enableDefaultTyping(Lorg/codehaus/jackson/map/ObjectMapper$DefaultTyping;)Lorg/codehaus/jackson/map/ObjectMapper;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (ObjectMapper) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/ObjectMapper;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->enableDefaultTyping(Lorg/codehaus/jackson/map/ObjectMapper$DefaultTyping;)Lorg/codehaus/jackson/map/ObjectMapper;");
        ObjectMapper objectMapperEnableDefaultTyping = p0.enableDefaultTyping(p1);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->enableDefaultTyping(Lorg/codehaus/jackson/map/ObjectMapper$DefaultTyping;)Lorg/codehaus/jackson/map/ObjectMapper;");
        return objectMapperEnableDefaultTyping;
    }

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

    public static Object safedk_ObjectMapper_readValue_3960a2c696dbb2c8059a0b9a1080d6d8(ObjectMapper p0, InputStream p1, Class p2) throws IOException {
        Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/io/InputStream;Ljava/lang/Class;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (BackupObject) DexBridge.generateEmptyObject("Lcom/outfit7/funnetworks/backup/BackupObject;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/io/InputStream;Ljava/lang/Class;)Ljava/lang/Object;");
        Object value = p0.readValue(p1, (Class<Object>) p2);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/io/InputStream;Ljava/lang/Class;)Ljava/lang/Object;");
        return value;
    }

    public static ObjectMapper safedk_ObjectMapper_setInjectableValues_0ea4dd43c9ec82de2e5e95121f447bbc(ObjectMapper p0, InjectableValues p1) {
        Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->setInjectableValues(Lorg/codehaus/jackson/map/InjectableValues;)Lorg/codehaus/jackson/map/ObjectMapper;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (ObjectMapper) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/ObjectMapper;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->setInjectableValues(Lorg/codehaus/jackson/map/InjectableValues;)Lorg/codehaus/jackson/map/ObjectMapper;");
        ObjectMapper injectableValues = p0.setInjectableValues(p1);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->setInjectableValues(Lorg/codehaus/jackson/map/InjectableValues;)Lorg/codehaus/jackson/map/ObjectMapper;");
        return injectableValues;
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

    public static ObjectMapper.DefaultTyping safedk_getSField_ObjectMapper$DefaultTyping_NON_FINAL_c9d2401b793744c19abe2d8908f40dc4() {
        Logger.d("FasterXMLJackson|SafeDK: SField> Lorg/codehaus/jackson/map/ObjectMapper$DefaultTyping;->NON_FINAL:Lorg/codehaus/jackson/map/ObjectMapper$DefaultTyping;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (ObjectMapper.DefaultTyping) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/ObjectMapper$DefaultTyping;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper$DefaultTyping;->NON_FINAL:Lorg/codehaus/jackson/map/ObjectMapper$DefaultTyping;");
        ObjectMapper.DefaultTyping defaultTyping = ObjectMapper.DefaultTyping.NON_FINAL;
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper$DefaultTyping;->NON_FINAL:Lorg/codehaus/jackson/map/ObjectMapper$DefaultTyping;");
        return defaultTyping;
    }

    @Override // android.app.backup.BackupAgent
    public void onCreate() {
        com.outfit7.funnetworks.util.Logger.verbose(TAG, "Initializing backup helpers");
        for (BackupObject backupObject : getBackupObjectList()) {
            String key = backupObject.getKey();
            com.outfit7.funnetworks.util.Logger.verbose(TAG, "Adding helper '%s' for '%s'", key, backupObject);
            addHelper(key, backupObject.createBackupHelper(getApplicationContext()));
        }
    }

    public void superOnRestore(BackupDataInput data, int appVersionCode, ParcelFileDescriptor newState) throws IOException {
        super.onRestore(data, appVersionCode, newState);
    }

    @Override // android.app.backup.BackupAgentHelper, android.app.backup.BackupAgent
    public void onRestore(BackupDataInput data, int appVersionCode, ParcelFileDescriptor newState) throws IOException {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Restoring...");
        superOnRestore(data, appVersionCode, newState);
        com.outfit7.funnetworks.util.Logger.verbose("==UID==", "Save restore flag ('storeBackup') to shared preferences");
        getApplicationContext().getSharedPreferences("prefs", 0).edit().putBoolean(STORE_BACKUP_PREFERENCE_KEY, true).apply();
    }

    @Override // android.app.backup.BackupAgentHelper, android.app.backup.BackupAgent
    public void onBackup(ParcelFileDescriptor oldState, BackupDataOutput data, ParcelFileDescriptor newState) throws IOException {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Backing up...");
        super.onBackup(oldState, data, newState);
    }

    public List<BackupObject> getBackupObjectList() {
        InjectableValues.Std injectableValues = safedk_InjectableValues$Std_init_3e479752d96897ace6e3f7f4fb738e51();
        safedk_InjectableValues$Std_addValue_b295770f626c63cc37893bca667ee73b(injectableValues, Context.class, getApplicationContext());
        safedk_ObjectMapper_setInjectableValues_0ea4dd43c9ec82de2e5e95121f447bbc(mapper, injectableValues);
        List<BackupObject> backupObjects = new LinkedList<>();
        try {
            for (String backupFileName : getApplicationContext().getAssets().list(BACKUP_ROOT_FOLDER)) {
                if (backupFileName.endsWith(BACKUP_FILE_ENDING)) {
                    try {
                        BackupObject backupObject = (BackupObject) safedk_ObjectMapper_readValue_3960a2c696dbb2c8059a0b9a1080d6d8(mapper, getApplicationContext().getAssets().open("backup/" + backupFileName), BackupObject.class);
                        backupObjects.add(backupObject);
                    } catch (IOException e) {
                        com.outfit7.funnetworks.util.Logger.error(TAG, "Unable to get stored backup objects from file '%s'", backupFileName, e);
                    }
                }
            }
        } catch (IOException e2) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "Unable to get backup json file definitions in asset folder '%s'", BACKUP_ROOT_FOLDER, e2);
        }
        return backupObjects;
    }

    public static void dataChanged(Context context) {
        new BackupManager(context).dataChanged();
    }
}
