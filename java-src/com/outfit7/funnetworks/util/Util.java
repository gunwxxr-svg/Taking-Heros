package com.outfit7.funnetworks.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.support.v4.app.ActivityCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.backup.TalkingBackupAgent;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.tracker.EventTracker;
import com.outfit7.talkingtom.BuildConfig;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.channels.FileLock;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.codehaus.jackson.JsonFactory;
import org.codehaus.jackson.JsonNode;
import org.codehaus.jackson.JsonProcessingException;
import org.codehaus.jackson.map.DeserializationConfig;
import org.codehaus.jackson.map.ObjectMapper;
import org.codehaus.jackson.map.ObjectReader;
import org.codehaus.jackson.type.TypeReference;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.util.FileCopyUtils;
import org.springframework.util.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class Util {
    public static final int COMMON_TALKING_ACTIVITY = 102;
    public static final int FLAGS_IMMERSIVE_STICKY = 4098;
    public static final int MAX_VIEW_SIZE = 16777215;
    private static final String PREF_APP_TOKEN = "o7appToken";
    public static final String RESTORED_UID_FILE_NAME = ".uid-restored";
    public static final int SYSTEM_UI_FLAG_IMMERSIVE_STICKY = 4096;
    private static final String UDID_FILE_NAME = ".udid";
    public static final String UID_FILE_NAME = ".uid";
    private static volatile String cachedUID;
    private static Boolean isO7SignedAppCache;
    private static int mRequestFileCounter;
    private static Intent mRequestFileIntent;
    public static Thread mainThread;
    private static Handler resultTimeoutHandler;
    private static final String TAG = Util.class.getName();
    private static final Pattern CPU_BOGOMIPS_PATTERN = Pattern.compile("BogoMIPS[\\s]*:[\\s]*(\\d+\\.\\d+)[\\s]*\n", 2);
    private static final Pattern CPU_VFP_PATTERN = Pattern.compile("features.*vfp", 2);
    private static final Pattern CPU_CORE_PATTERN = Pattern.compile("cpu[0-9]");
    private static final Pattern DIGIT_PATTERN = Pattern.compile("^\\d+$");
    private static final Pattern GENDER_PATTERN = Pattern.compile("^(fe)?(male)$");
    private static final HashMap<String, Typeface> FONTS_HASH_MAP = new HashMap<>();
    private static String APP_TOKEN = null;
    private static final String[] KNOWN_APP_IDS = {"com.outfit7.mytalkingtomfree", "com.outfit7.mytalkingangelafree", "com.outfit7.talkingtomgoldrun", "com.outfit7.mytalkinghank", "com.outfit7.talkingangelacolorsplash", "com.outfit7.jigtyfree", "com.outfit7.talkingtom2free", "com.outfit7.talkingtompool", BuildConfig.APPLICATION_ID, "com.outfit7.talkingangelafree", "com.outfit7.tomsbubbles", "com.outfit7.gingersbirthdayfree", "com.outfit7.tomsjetski", "com.outfit7.talkingben", "com.outfit7.movingeye.swampattack", "com.outfit7.talkinggingerfree", "com.outfit7.talkingtomcamp", "com.outfit7.talkingtomcandyrun", "com.outfit7.talkingtomjetski2", "com.outfit7.mytalkingtom2", "com.outfit7.talkingtomcakejump"};
    private static Map<String, Lock> dataFileLocks = new HashMap();
    private static final ObjectMapper mapper = safedk_ObjectMapper_init_7a138a1b3d4f9aefe95a1c15bcc899fe();
    private static final Map<String, JsonNode> jsonCache = new HashMap<String, JsonNode>() { // from class: com.outfit7.funnetworks.util.Util.2
        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public JsonNode get(Object k) {
            JsonNode json = (JsonNode) super.get(k);
            return json;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public JsonNode put(String k, JsonNode v) {
            JsonNode json = (JsonNode) super.put(k, v);
            return json;
        }
    };

    /* JADX INFO: loaded from: classes2.dex */
    public static class CCResponse implements NonObfuscatable {
        public String clientCountryCode = "";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface IPredicate<T, E> {
        boolean apply(T t, E e);
    }

    public static class ReportingIdResponse implements NonObfuscatable {
        public String reportingId;
    }

    public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static byte[] safedk_FileCopyUtils_copyToByteArray_227a0bf207e574d18c43bd841091c9eb(InputStream p0) throws IOException {
        com.safedk.android.utils.Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/FileCopyUtils;->copyToByteArray(Ljava/io/InputStream;)[B");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (byte[]) DexBridge.generateEmptyObject("[B");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/FileCopyUtils;->copyToByteArray(Ljava/io/InputStream;)[B");
        byte[] bArrCopyToByteArray = FileCopyUtils.copyToByteArray(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/FileCopyUtils;->copyToByteArray(Ljava/io/InputStream;)[B");
        return bArrCopyToByteArray;
    }

    public static void safedk_FileCopyUtils_copy_421d689cbc90bec55482798e54afc296(byte[] p0, OutputStream p1) throws IOException {
        com.safedk.android.utils.Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/FileCopyUtils;->copy([BLjava/io/OutputStream;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/FileCopyUtils;->copy([BLjava/io/OutputStream;)V");
            FileCopyUtils.copy(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/FileCopyUtils;->copy([BLjava/io/OutputStream;)V");
        }
    }

    public static Intent safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(Intent p0, String p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addCategory(p1);
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static Uri safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(Intent p0) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getData()Landroid/net/Uri;");
        return p0 == null ? (Uri) DexBridge.generateEmptyObject("Landroid/net/Uri;") : p0.getData();
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static ActivityInfo safedk_Intent_resolveActivityInfo_e801e114418707a6b373daf3665b1bc2(Intent p0, PackageManager p1, int p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->resolveActivityInfo(Landroid/content/pm/PackageManager;I)Landroid/content/pm/ActivityInfo;");
        return p0 == null ? (ActivityInfo) DexBridge.generateEmptyObject("Landroid/content/pm/ActivityInfo;") : p0.resolveActivityInfo(p1, p2);
    }

    public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
    }

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
    }

    public static Intent safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(Intent p0, String p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setType(p1);
    }

    public static ObjectMapper safedk_ObjectMapper_configure_46bb3d9a2cec5bdb8d7371d5fba4082e(ObjectMapper p0, DeserializationConfig.Feature p1, boolean p2) {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->configure(Lorg/codehaus/jackson/map/DeserializationConfig$Feature;Z)Lorg/codehaus/jackson/map/ObjectMapper;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (ObjectMapper) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/ObjectMapper;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->configure(Lorg/codehaus/jackson/map/DeserializationConfig$Feature;Z)Lorg/codehaus/jackson/map/ObjectMapper;");
        ObjectMapper objectMapperConfigure = p0.configure(p1, p2);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->configure(Lorg/codehaus/jackson/map/DeserializationConfig$Feature;Z)Lorg/codehaus/jackson/map/ObjectMapper;");
        return objectMapperConfigure;
    }

    public static ObjectMapper safedk_ObjectMapper_init_7a138a1b3d4f9aefe95a1c15bcc899fe() {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;-><init>()V");
        ObjectMapper objectMapper = new ObjectMapper();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;-><init>()V");
        return objectMapper;
    }

    public static JsonNode safedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7(ObjectMapper p0, String p1) throws IOException {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->readTree(Ljava/lang/String;)Lorg/codehaus/jackson/JsonNode;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->readTree(Ljava/lang/String;)Lorg/codehaus/jackson/JsonNode;");
        JsonNode tree = p0.readTree(p1);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->readTree(Ljava/lang/String;)Lorg/codehaus/jackson/JsonNode;");
        return tree;
    }

    public static Object safedk_ObjectMapper_readValue_29c584f2aaee3e1fb107b6d0a85f947a(ObjectMapper p0, JsonNode p1, TypeReference p2) throws IOException {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Lorg/codehaus/jackson/JsonNode;Lorg/codehaus/jackson/type/TypeReference;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return DexBridge.generateEmptyObject("Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Lorg/codehaus/jackson/JsonNode;Lorg/codehaus/jackson/type/TypeReference;)Ljava/lang/Object;");
        Object value = p0.readValue(p1, p2);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Lorg/codehaus/jackson/JsonNode;Lorg/codehaus/jackson/type/TypeReference;)Ljava/lang/Object;");
        return value;
    }

    public static Object safedk_ObjectMapper_readValue_557ffc5fa7b594077e311fa22376fc14(ObjectMapper p0, JsonNode p1, Class p2) throws IOException {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Lorg/codehaus/jackson/JsonNode;Ljava/lang/Class;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return DexBridge.generateEmptyObject("Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Lorg/codehaus/jackson/JsonNode;Ljava/lang/Class;)Ljava/lang/Object;");
        Object value = p0.readValue(p1, (Class<Object>) p2);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Lorg/codehaus/jackson/JsonNode;Ljava/lang/Class;)Ljava/lang/Object;");
        return value;
    }

    public static ObjectReader safedk_ObjectMapper_readerForUpdating_6b007266bba7098db9060d028b46fce0(ObjectMapper p0, Object p1) {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->readerForUpdating(Ljava/lang/Object;)Lorg/codehaus/jackson/map/ObjectReader;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (ObjectReader) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/ObjectReader;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->readerForUpdating(Ljava/lang/Object;)Lorg/codehaus/jackson/map/ObjectReader;");
        ObjectReader objectReader = p0.readerForUpdating(p1);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->readerForUpdating(Ljava/lang/Object;)Lorg/codehaus/jackson/map/ObjectReader;");
        return objectReader;
    }

    public static String safedk_ObjectMapper_writeValueAsString_8f4e7c3ebe769d9307f882c004652bf6(ObjectMapper p0, Object p1) throws IOException {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->writeValueAsString(Ljava/lang/Object;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->writeValueAsString(Ljava/lang/Object;)Ljava/lang/String;");
        String strWriteValueAsString = p0.writeValueAsString(p1);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->writeValueAsString(Ljava/lang/Object;)Ljava/lang/String;");
        return strWriteValueAsString;
    }

    public static Object safedk_ObjectReader_readValue_5512ffebf417dcbcaa26c191ed0cabf7(ObjectReader p0, JsonNode p1) throws IOException {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectReader;->readValue(Lorg/codehaus/jackson/JsonNode;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return DexBridge.generateEmptyObject("Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectReader;->readValue(Lorg/codehaus/jackson/JsonNode;)Ljava/lang/Object;");
        Object value = p0.readValue(p1);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectReader;->readValue(Lorg/codehaus/jackson/JsonNode;)Ljava/lang/Object;");
        return value;
    }

    public static String safedk_StringUtils_capitalize_cbbd6baa71edf28cc92619359c15b67f(String p0) {
        com.safedk.android.utils.Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/StringUtils;->capitalize(Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/StringUtils;->capitalize(Ljava/lang/String;)Ljava/lang/String;");
        String strCapitalize = StringUtils.capitalize(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/StringUtils;->capitalize(Ljava/lang/String;)Ljava/lang/String;");
        return strCapitalize;
    }

    public static DeserializationConfig.Feature safedk_getSField_DeserializationConfig$Feature_ACCEPT_SINGLE_VALUE_AS_ARRAY_75cd29d0b9b555b3794898b36032e03e() {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: SField> Lorg/codehaus/jackson/map/DeserializationConfig$Feature;->ACCEPT_SINGLE_VALUE_AS_ARRAY:Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (DeserializationConfig.Feature) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/DeserializationConfig$Feature;->ACCEPT_SINGLE_VALUE_AS_ARRAY:Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        DeserializationConfig.Feature feature = DeserializationConfig.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY;
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/DeserializationConfig$Feature;->ACCEPT_SINGLE_VALUE_AS_ARRAY:Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        return feature;
    }

    public static DeserializationConfig.Feature safedk_getSField_DeserializationConfig$Feature_FAIL_ON_UNKNOWN_PROPERTIES_90baf1fed2b8acd407ddf190cf8e270b() {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: SField> Lorg/codehaus/jackson/map/DeserializationConfig$Feature;->FAIL_ON_UNKNOWN_PROPERTIES:Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (DeserializationConfig.Feature) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/DeserializationConfig$Feature;->FAIL_ON_UNKNOWN_PROPERTIES:Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        DeserializationConfig.Feature feature = DeserializationConfig.Feature.FAIL_ON_UNKNOWN_PROPERTIES;
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/DeserializationConfig$Feature;->FAIL_ON_UNKNOWN_PROPERTIES:Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        return feature;
    }

    static {
        safedk_ObjectMapper_configure_46bb3d9a2cec5bdb8d7371d5fba4082e(mapper, safedk_getSField_DeserializationConfig$Feature_FAIL_ON_UNKNOWN_PROPERTIES_90baf1fed2b8acd407ddf190cf8e270b(), false);
        safedk_ObjectMapper_configure_46bb3d9a2cec5bdb8d7371d5fba4082e(mapper, safedk_getSField_DeserializationConfig$Feature_ACCEPT_SINGLE_VALUE_AS_ARRAY_75cd29d0b9b555b3794898b36032e03e(), true);
        mRequestFileCounter = 0;
        isO7SignedAppCache = null;
    }

    public static int dpToPx(Context c, int dp) {
        return (int) ((((int) (((double) dp) * Double.parseDouble(c.getResources().getString(R.string.scaleFactor)))) * c.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static boolean isAppInstalled(Context activity, String uri) {
        PackageManager pm = activity.getPackageManager();
        try {
            pm.getPackageInfo(uri, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    public static boolean isAppInstalled(Context activity, String uri, String packagePrefix) {
        if (packagePrefix == null || packagePrefix.isEmpty()) {
            return isAppInstalled(activity, uri);
        }
        try {
            PackageManager pm = activity.getPackageManager();
            List<ApplicationInfo> apps = pm.getInstalledApplications(0);
            if (apps == null || apps.isEmpty()) {
                return false;
            }
            for (ApplicationInfo ai : apps) {
                if (ai.packageName != null && ai.packageName.startsWith(packagePrefix)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public static String createFileName(URL url) {
        return "F" + url.getPath().replace('/', '_');
    }

    public static URL createURL(String fileName) {
        try {
            return new URL("http://cdn.outfit7.com/" + fileName.replace("F_", "").replace('_', '/'));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] downloadToCacheBytes(Context context, URL url) {
        return downloadToCacheBytes(context, url, false);
    }

    public static byte[] downloadToCacheBytes(Context context, URL url, boolean external) {
        try {
            URLConnection conn = url.openConnection();
            conn.setReadTimeout(5000);
            conn.connect();
            InputStream is = conn.getInputStream();
            try {
                byte[] bytes = safedk_FileCopyUtils_copyToByteArray_227a0bf207e574d18c43bd841091c9eb(is);
                String fileName = createFileName(url);
                synchronized (context) {
                    FileOutputStream os = getFileOutputStream(context, fileName, external);
                    try {
                        safedk_FileCopyUtils_copy_421d689cbc90bec55482798e54afc296(bytes, os);
                        if (os != null) {
                            os.close();
                        }
                    } catch (Throwable th) {
                        if (os != null) {
                            os.close();
                        }
                        throw th;
                    }
                }
                if (is != null) {
                    is.close();
                    return bytes;
                }
                return bytes;
            } catch (Throwable th2) {
                if (is != null) {
                    is.close();
                }
                throw th2;
            }
        } catch (IOException e) {
            return null;
        }
    }

    public static Bitmap downloadToFile(Context context, URL aURL) {
        return downloadToFile(context, aURL, false);
    }

    public static Bitmap downloadToFile(Context context, URL aURL, boolean external) {
        try {
            URLConnection conn = aURL.openConnection();
            conn.setReadTimeout(5000);
            conn.connect();
            InputStream is = conn.getInputStream();
            try {
                byte[] bytes = safedk_FileCopyUtils_copyToByteArray_227a0bf207e574d18c43bd841091c9eb(is);
                Bitmap bmp = UnscaledBitmapLoader.decodeByteArray(bytes);
                if (bmp != null) {
                    String fileName = createFileName(aURL);
                    try {
                        synchronized (context) {
                            try {
                                FileOutputStream os = getFileOutputStream(context, fileName, external);
                                try {
                                    safedk_FileCopyUtils_copy_421d689cbc90bec55482798e54afc296(bytes, os);
                                    if (os != null) {
                                        os.close();
                                    }
                                } catch (Throwable th) {
                                    if (os != null) {
                                        os.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (Exception e) {
                    }
                    is.close();
                    return bmp;
                }
                is.close();
                return null;
            } catch (Throwable th3) {
                is.close();
                throw th3;
            }
        } catch (Exception e2) {
            return null;
        }
    }

    public static byte[] loadBytesFromCache(Context context, URL url) {
        return loadBytesFromCache(context, url, false);
    }

    public static byte[] loadBytesFromCache(Context context, URL url, boolean external) {
        byte[] bArrSafedk_FileCopyUtils_copyToByteArray_227a0bf207e574d18c43bd841091c9eb;
        try {
            String fileName = createFileName(url);
            synchronized (context) {
                FileInputStream is = getFileInputStream(context, fileName, external);
                try {
                    bArrSafedk_FileCopyUtils_copyToByteArray_227a0bf207e574d18c43bd841091c9eb = safedk_FileCopyUtils_copyToByteArray_227a0bf207e574d18c43bd841091c9eb(is);
                    if (is != null) {
                        is.close();
                    }
                } catch (Throwable th) {
                    if (is != null) {
                        is.close();
                    }
                    throw th;
                }
            }
            return bArrSafedk_FileCopyUtils_copyToByteArray_227a0bf207e574d18c43bd841091c9eb;
        } catch (IOException e) {
            return null;
        }
    }

    public static BitmapDrawable loadImage(Context context, URL aURL) {
        return loadImage(context, aURL, false);
    }

    public static BitmapDrawable loadImage(Context context, URL aURL, boolean external) {
        Bitmap bitmap = loadImageBitmap(context, aURL, external);
        if (bitmap == null) {
            return null;
        }
        return new BitmapDrawable(bitmap);
    }

    public static Bitmap loadImageBitmap(Context context, URL aURL) {
        return loadImageBitmap(context, aURL, false);
    }

    public static Bitmap loadImageBitmap(Context context, URL aURL, boolean external) {
        Bitmap bitmapDecodeStream;
        try {
            String fileName = createFileName(aURL);
            synchronized (context) {
                FileInputStream imageInputStream = getFileInputStream(context, fileName, external);
                try {
                    bitmapDecodeStream = UnscaledBitmapLoader.decodeStream(imageInputStream, null);
                    imageInputStream.close();
                } catch (Throwable th) {
                    imageInputStream.close();
                    throw th;
                }
            }
            return bitmapDecodeStream;
        } catch (Exception e) {
            return null;
        }
    }

    public static FileInputStream getFileInputStream(Context context, String fileName, boolean external) throws IOException {
        if (!external) {
            return context.openFileInput(fileName);
        }
        File file = new File(getExternalFilesDir(context), fileName);
        return new FileInputStream(file);
    }

    public static FileOutputStream getFileOutputStream(Context context, String fileName, boolean external) throws IOException {
        if (!external) {
            return context.openFileOutput(fileName, 0);
        }
        File file = new File(getExternalFilesDir(context), fileName);
        return new FileOutputStream(file);
    }

    public static boolean checkFileExists(Context context, URL url) {
        return checkFileExists(context, url, false);
    }

    public static boolean checkFileExists(Context context, URL url, boolean external) {
        File file;
        boolean z;
        try {
            String fileName = createFileName(url);
            synchronized (context) {
                try {
                    if (external) {
                        file = new File(getExternalFilesDir(context), fileName);
                    } else {
                        file = context.getFileStreamPath(fileName);
                    }
                    z = file.exists() && file.length() > 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean deleteFile(Context context, URL url) {
        return deleteFile(context, url, false);
    }

    public static boolean deleteFile(Context context, URL url, boolean external) {
        boolean zDeleteFile;
        try {
            String fileName = createFileName(url);
            synchronized (context) {
                try {
                    if (external) {
                        File file = new File(getExternalFilesDir(context), fileName);
                        zDeleteFile = file.delete();
                    } else {
                        zDeleteFile = context.deleteFile(fileName);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zDeleteFile;
        } catch (Exception e) {
            return false;
        }
    }

    public static File getExternalFilesDir(Context context) {
        File file = new File(Environment.getExternalStorageDirectory(), "/Android/data/" + context.getPackageName() + "/files/");
        file.mkdirs();
        return file;
    }

    public static void storeReferrer(Context c, String referrer) throws Exception {
        File referrerFile;
        if (checkSdCard()) {
            File referrerFolder = getSdCardApplicationDir(c);
            referrerFolder.mkdirs();
            referrerFile = new File(referrerFolder, ".referrer");
        } else {
            File referrerFolder2 = new File(c.getFilesDir(), "data");
            referrerFolder2.mkdirs();
            referrerFile = new File(referrerFolder2, ".referrer");
        }
        DataOutputStream dos = new DataOutputStream(new FileOutputStream(referrerFile));
        dos.writeBytes(referrer);
        dos.close();
    }

    public static String getReferrer(Context c) {
        File referrerFile;
        try {
            if (checkSdCard()) {
                File referrerFile2 = new File(getSdCardApplicationDir(c), ".referrer");
                try {
                    if (referrerFile2.exists()) {
                        referrerFile = referrerFile2;
                    } else {
                        File referrerFolder = new File(c.getFilesDir(), "data");
                        referrerFile = new File(referrerFolder, ".referrer");
                    }
                } catch (Exception e) {
                    return "";
                }
            } else {
                File referrerFolder2 = new File(c.getFilesDir(), "data");
                File referrerFile3 = new File(referrerFolder2, ".referrer");
                referrerFile = referrerFile3;
            }
            DataInputStream dis = new DataInputStream(new FileInputStream(referrerFile));
            String referrer = dis.readLine();
            dis.close();
            if (referrer == null) {
                return "";
            }
            return referrer;
        } catch (Exception e2) {
        }
    }

    public static boolean hasPhoneRadio(Context c) {
        TelephonyManager tm = (TelephonyManager) c.getSystemService("phone");
        return tm.getPhoneType() != 0;
    }

    public static File getSdCardApplicationDir(Context c) {
        return new File(Environment.getExternalStorageDirectory(), "/Android/data/" + c.getPackageName() + "/");
    }

    public static boolean checkSdCard() {
        String state = Environment.getExternalStorageState();
        if ("mounted".equals(state)) {
            return true;
        }
        if ("mounted_ro".equals(state)) {
        }
        return false;
    }

    public static boolean hideSoftKeyboard(Context activity, View inputView) {
        InputMethodManager imm = (InputMethodManager) activity.getSystemService("input_method");
        return imm.hideSoftInputFromWindow(inputView.getWindowToken(), 0);
    }

    public static boolean showSoftKeyboard(Context activity, View inputView) {
        InputMethodManager imm = (InputMethodManager) activity.getSystemService("input_method");
        return imm.showSoftInput(inputView, 1);
    }

    public static void setFullScreenModeEnabled(Activity activity, boolean enabled) {
        if (enabled) {
            activity.getWindow().addFlags(1024);
            activity.getWindow().clearFlags(2048);
        } else {
            activity.getWindow().addFlags(2048);
            activity.getWindow().clearFlags(1024);
        }
    }

    public static boolean isUiThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static void ensureUiThread() {
        if (!isUiThread()) {
            throw new IllegalStateException("Not running on UI thread");
        }
    }

    public static void ensureNotUiThread() {
        if (isUiThread()) {
            throw new IllegalStateException("Running on UI thread");
        }
    }

    public static boolean isWifi(Context c) {
        ConnectivityManager cm = (ConnectivityManager) c.getSystemService("connectivity");
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        return netInfo != null && netInfo.getType() == 1;
    }

    public static boolean isOnline(Context c) {
        ConnectivityManager cm = (ConnectivityManager) c.getSystemService("connectivity");
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        return netInfo != null && netInfo.isConnectedOrConnecting();
    }

    public static boolean isAppInForeground(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        List<ActivityManager.RunningAppProcessInfo> appProcesses = activityManager.getRunningAppProcesses();
        if (appProcesses == null) {
            return false;
        }
        String packageName = context.getPackageName();
        for (ActivityManager.RunningAppProcessInfo appProcess : appProcesses) {
            if (appProcess.importance == 100 && appProcess.processName.equals(packageName)) {
                return true;
            }
        }
        return false;
    }

    public static String getIas(Context activity, String gridData) {
        String ias = "";
        JSONArray arr = getIasJSONArray(activity);
        for (int i = 0; i < arr.length(); i++) {
            try {
                JSONObject obj = arr.getJSONObject(i);
                String id = obj.getString("id");
                ias = ias + id + ",";
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (!ias.equals("")) {
            return ias.substring(0, ias.length() - 1);
        }
        return ias;
    }

    public static JSONArray getIasJSONArray(Context activity) {
        JSONArray eAs;
        SharedPreferences prefs = getGridSharedPreferences(activity);
        if (prefs.contains("eAs")) {
            try {
                eAs = new JSONArray(prefs.getString("eAs", null));
            } catch (Exception e) {
                e.printStackTrace();
                eAs = new JSONArray();
            }
        } else {
            eAs = new JSONArray();
        }
        JSONArray arr = getO7Ias(activity);
        for (int i = 0; i < eAs.length(); i++) {
            try {
                String app = eAs.getString(i);
                if (isAppInstalled(activity, app)) {
                    try {
                        JSONObject obj = new JSONObject();
                        obj.put("id", app);
                        arr.put(obj);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return arr;
    }

    private static JSONArray getO7Ias(Context context) {
        JSONArray jSONArray = new JSONArray();
        Intent i = new Intent("android.intent.action.MAIN", (Uri) null);
        safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(i, "android.intent.category.LAUNCHER");
        List<ResolveInfo> installedApps = context.getPackageManager().queryIntentActivities(i, 0);
        for (ResolveInfo installedApp : installedApps) {
            String packageName = installedApp.activityInfo.packageName;
            if (packageName.contains("com.outfit7")) {
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 1);
                    JSONObject app = new JSONObject();
                    app.put("id", packageName);
                    String b = "google";
                    if (packageInfo.activities != null) {
                        for (ActivityInfo ai : packageInfo.activities) {
                            if (ai.name != null) {
                                if (ai.name.equals("com.qihoo.gamecenter.sdk.activity.ContainerActivity")) {
                                    b = "sdk360";
                                }
                                if (ai.name.equals("com.tencent.connect.common.AssistActivity")) {
                                    b = "tencent";
                                }
                                if (ai.name.equals("com.duoku.platform.single.ui.DKStartDownloadActivity")) {
                                    b = "baidu";
                                }
                                if (b.equals("google") && ai.name.equals("cn.domob.android.ads.DomobActivity")) {
                                    b = "cdn";
                                }
                                if (ai.name.startsWith("com.outfit7.identify.build.")) {
                                    b = ai.name.replace("com.outfit7.identify.build.", "");
                                    break;
                                }
                            }
                        }
                    }
                    app.put("b", b);
                    jSONArray.put(app);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return jSONArray;
    }

    public static String convToHex(byte[] b) {
        StringBuffer sigHex = new StringBuffer();
        for (byte b2 : b) {
            String hex = Integer.toHexString(b2 & 255);
            if (hex.length() == 1) {
                sigHex.append('0');
            }
            sigHex.append(hex);
        }
        return sigHex.toString();
    }

    public static String SHA1(String text) {
        try {
            return SHA1(text.getBytes("UTF-8"));
        } catch (Exception e) {
            return "";
        }
    }

    public static String SHA1(byte[] bytes) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] sha1Hash = md.digest(bytes);
            return convToHex(sha1Hash);
        } catch (Exception e) {
            return "";
        }
    }

    public static String sha1(String s) {
        try {
            MessageDigest algorithm = MessageDigest.getInstance("SHA-1");
            algorithm.reset();
            algorithm.update(s.getBytes("UTF-8"));
            byte[] messageDigest = algorithm.digest();
            return convToHex(messageDigest);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String getLocalSha1(Activity activity) {
        File[] list;
        File htmlDownloadFolder = new File(getExternalFilesDir(activity), "html/download");
        return (!htmlDownloadFolder.exists() || htmlDownloadFolder.isFile() || (list = htmlDownloadFolder.listFiles(new FilenameFilter() { // from class: com.outfit7.funnetworks.util.Util.1
            @Override // java.io.FilenameFilter
            public boolean accept(File dir, String filename) {
                return filename.endsWith(".zip");
            }
        })) == null || list.length != 1) ? "none" : list[0].getName().replace(".zip", "");
    }

    private static int getCPUFrequencyMax() {
        File f = new File("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");
        if (f.exists() && f.canRead()) {
            try {
                BufferedReader r = new BufferedReader(new FileReader(f));
                try {
                    String s = r.readLine();
                    return Integer.parseInt(s);
                } finally {
                    r.close();
                }
            } catch (Exception e) {
                Logger.debug("==010==", "", (Throwable) e);
            }
        }
        return 0;
    }

    private static int getCPUBogoMIPS() {
        File f = new File("/proc/cpuinfo");
        if (f.exists() && f.canRead()) {
            try {
                Scanner scanner = new Scanner(f);
                String s = scanner.findWithinHorizon(CPU_BOGOMIPS_PATTERN, 1000);
                if (s != null) {
                    MatchResult matchResult = scanner.match();
                    if (matchResult.groupCount() > 0) {
                        return Math.round(Float.parseFloat(matchResult.group(1)));
                    }
                }
            } catch (Exception e) {
                Logger.debug("==010==", "", (Throwable) e);
            }
        }
        return 0;
    }

    public static boolean hasVFPSupport() {
        File f = new File("/proc/cpuinfo");
        if (f.exists() && f.canRead()) {
            try {
                Scanner scanner = new Scanner(f);
                String s = scanner.findWithinHorizon(CPU_VFP_PATTERN, 1000);
                if (s != null) {
                    return true;
                }
            } catch (Exception e) {
                Logger.debug("==010==", "", (Throwable) e);
            }
        }
        return false;
    }

    public static int getCPUSpeed() {
        int cpuMax = (getCPUFrequencyMax() * getNumCores()) / 1000;
        if (cpuMax <= 0) {
            int cpuMax2 = getCPUBogoMIPS();
            if (cpuMax2 <= 0) {
                return -1;
            }
            return cpuMax2;
        }
        return cpuMax;
    }

    public static int getNumCores() {
        try {
            File dir = new File("/sys/devices/system/cpu/");
            File[] files = dir.listFiles(new FileFilter() { // from class: com.outfit7.funnetworks.util.Util.1CpuFilter
                @Override // java.io.FileFilter
                public boolean accept(File pathname) {
                    Matcher m = Util.CPU_CORE_PATTERN.matcher(pathname.getName());
                    return m.matches();
                }
            });
            return files.length;
        } catch (Exception e) {
            return Runtime.getRuntime().availableProcessors();
        }
    }

    private static Lock initLock(String lockName) throws Throwable {
        synchronized (dataFileLocks) {
            try {
                Lock lock = dataFileLocks.get(lockName);
                if (lock == null) {
                    Lock lock2 = new ReentrantLock();
                    try {
                        dataFileLocks.put(lockName, lock2);
                        lock = lock2;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                return lock;
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public static void storeData(Context ctx, String file, String data) throws Throwable {
        File dataFile = new File(ctx.getFilesDir(), file + ".data");
        synchronized (jsonCache) {
            jsonCache.remove(file);
        }
        Lock lock = initLock(file);
        lock.lock();
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(dataFile));
            try {
                bw.write(data, 0, data.length());
                bw.close();
                lock.unlock();
            } catch (Throwable th) {
                bw.close();
                throw th;
            }
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    public static String retrieveData(Context ctx, String file) throws Throwable {
        File dataFile = new File(ctx.getFilesDir(), file + ".data");
        String s = null;
        Lock lock = initLock(file);
        lock.lock();
        try {
            BufferedReader br = new BufferedReader(new FileReader(dataFile));
            try {
                s = br.readLine();
                br.close();
                lock.unlock();
            } catch (Throwable th) {
                br.close();
                throw th;
            }
        } catch (FileNotFoundException e) {
            lock.unlock();
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
        return s;
    }

    public static void removeData(Context ctx, String file) throws Throwable {
        File dataFile = new File(ctx.getFilesDir(), file + ".data");
        synchronized (jsonCache) {
            jsonCache.remove(file);
        }
        Lock lock = initLock(file);
        lock.lock();
        try {
            dataFile.delete();
        } finally {
            lock.unlock();
        }
    }

    public static boolean haveData(Context ctx, String file) throws Throwable {
        File dataFile = new File(ctx.getFilesDir(), file + ".data");
        Lock lock = initLock(file);
        lock.lock();
        try {
            return dataFile.exists();
        } finally {
            lock.unlock();
        }
    }

    public static long lastModifiedData(Context ctx, String file) throws Throwable {
        File dataFile = new File(ctx.getFilesDir(), file + ".data");
        Lock lock = initLock(file);
        lock.lock();
        try {
            return dataFile.lastModified();
        } finally {
            lock.unlock();
        }
    }

    public static String getRuid(Context context) {
        File restoredUidFile = new File(context.getFilesDir(), RESTORED_UID_FILE_NAME);
        if (restoredUidFile.exists()) {
            try {
                DataInputStream dis = new DataInputStream(new FileInputStream(restoredUidFile));
                String ruid = dis.readLine();
                dis.close();
                if (ruid.equals(getUID())) {
                    Logger.verbose("==UID== Restored UID equals cached UID, deleting restored UID");
                    restoredUidFile.delete();
                } else if (ruid != null && ruid.length() > 0) {
                    Logger.verbose("==UID== Found restored UID from cloud: ", ruid);
                    return ruid;
                }
            } catch (Exception e) {
                Logger.verbose("==UID== Restored UID does not exist", e);
            }
        }
        return "";
    }

    public static <T, D> Collection<T> filter(Collection<T> target, D param, IPredicate<T, D> condition) {
        Collection<T> result = new ArrayList<>();
        for (T element : target) {
            if (condition.apply(element, param)) {
                result.add(element);
            }
        }
        return result;
    }

    public static long getVerifiedCurrentTimestamp(Context context) {
        Long gridTime = GridManager.getGts(context);
        return Math.max(System.currentTimeMillis(), gridTime == null ? 0L : gridTime.longValue());
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class Timer {
        private String name;
        private long tmMarked;
        private long tmStart;

        public Timer(String name) {
            this.name = name;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.tmStart = jCurrentTimeMillis;
            this.tmMarked = jCurrentTimeMillis;
            if (Logger.isDebugEnabled()) {
                Object[] objArr = new Object[4];
                objArr[0] = name;
                objArr[1] = Integer.valueOf(hashCode());
                objArr[2] = Util.isUiThread() ? "" : "not ";
                objArr[3] = new Exception();
                Logger.debug("==2002==", "Timer = %s(%s) created, %smain thread", objArr);
            }
        }

        public void mark(String s) {
            long now = System.currentTimeMillis();
            if (Logger.isDebugEnabled()) {
                Logger.debug("==2002==", "Timer                = %s(%s)", this.name, Integer.valueOf(hashCode()));
                Logger.debug("==2002==", "    Mark             = %s", (Object) s);
                Logger.debug("==2002==", "    Since start      = %s", (Object) Long.valueOf(now - this.tmStart));
                Logger.debug("==2002==", "    Since last mark  = %s", (Object) Long.valueOf(now - this.tmMarked));
            }
            this.tmMarked = now;
        }
    }

    public static <T> T JSONToObj(Context context, String str, Class<T> cls) throws Throwable {
        JsonNode jsonNodeSafedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7;
        synchronized (jsonCache) {
            jsonNodeSafedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7 = jsonCache.get(str);
        }
        if (jsonNodeSafedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7 == null) {
            String strRetrieveData = retrieveData(context, str);
            if (strRetrieveData == null || strRetrieveData.length() == 0) {
                strRetrieveData = "{}";
            }
            jsonNodeSafedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7 = safedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7(mapper, strRetrieveData);
            synchronized (jsonCache) {
                jsonCache.put(str, jsonNodeSafedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7);
            }
        }
        return (T) safedk_ObjectMapper_readValue_557ffc5fa7b594077e311fa22376fc14(mapper, jsonNodeSafedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7, cls);
    }

    public static void JSONToExistingObj(Context ctx, String file, Object o) throws Throwable {
        JsonNode json;
        synchronized (jsonCache) {
            json = jsonCache.get(file);
        }
        if (json == null) {
            String data = retrieveData(ctx, file);
            if (data == null || data.length() == 0) {
                data = "{}";
            }
            json = safedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7(mapper, data);
            synchronized (jsonCache) {
                jsonCache.put(file, json);
            }
        }
        safedk_ObjectReader_readValue_5512ffebf417dcbcaa26c191ed0cabf7(safedk_ObjectMapper_readerForUpdating_6b007266bba7098db9060d028b46fce0(mapper, o), json);
    }

    public static <T> T JSONToObjNoJsonProcessingException(Context context, String str, Class<T> cls) throws Throwable {
        JsonNode jsonNodeSafedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7;
        synchronized (jsonCache) {
            jsonNodeSafedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7 = jsonCache.get(str);
        }
        if (jsonNodeSafedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7 == null) {
            String strRetrieveData = retrieveData(context, str);
            if (strRetrieveData == null || strRetrieveData.length() == 0) {
                strRetrieveData = "{}";
            }
            try {
                jsonNodeSafedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7 = safedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7(mapper, strRetrieveData);
            } catch (JsonProcessingException e) {
                Logger.error(JsonFactory.FORMAT_NAME_JSON, "", (Throwable) e);
                jsonNodeSafedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7 = safedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7(mapper, "{}");
            }
            synchronized (jsonCache) {
                jsonCache.put(str, jsonNodeSafedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7);
            }
        }
        return (T) safedk_ObjectMapper_readValue_557ffc5fa7b594077e311fa22376fc14(mapper, jsonNodeSafedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7, cls);
    }

    public static <T> void ObjToJSON(Context ctx, String file, T t) throws Throwable {
        String data = safedk_ObjectMapper_writeValueAsString_8f4e7c3ebe769d9307f882c004652bf6(mapper, t);
        storeData(ctx, file, data);
    }

    public static <T> String ObjToJSONString(T t) throws IOException {
        String data = safedk_ObjectMapper_writeValueAsString_8f4e7c3ebe769d9307f882c004652bf6(mapper, t);
        return data;
    }

    public static <T> T JSONStringToObj(String str, Class<T> cls) throws IOException {
        if (str == null || str.length() == 0) {
            str = "{}";
        }
        return (T) safedk_ObjectMapper_readValue_557ffc5fa7b594077e311fa22376fc14(mapper, safedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7(mapper, str), cls);
    }

    public static <T> T JSONStringToObj(String str, TypeReference<T> typeReference) throws IOException {
        if (str == null || str.length() == 0) {
            str = "{}";
        }
        return (T) safedk_ObjectMapper_readValue_29c584f2aaee3e1fb107b6d0a85f947a(mapper, safedk_ObjectMapper_readTree_953653261b08c55d5d2da49232f6f3f7(mapper, str), typeReference);
    }

    public static boolean userHasFBApp(PackageManager packageManager) {
        Intent intent = new Intent();
        safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, "com.facebook.katana");
        List<ResolveInfo> resolveInfos = packageManager.queryIntentActivities(intent, 0);
        if (resolveInfos != null && !resolveInfos.isEmpty()) {
            return true;
        }
        safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, "com.htc.socialnetwork.facebook");
        List<ResolveInfo> resolveInfos2 = packageManager.queryIntentActivities(intent, 0);
        return (resolveInfos2 == null || resolveInfos2.isEmpty()) ? false : true;
    }

    public static boolean deleteRecursive(String filename) {
        return deleteRecursive(new File(filename));
    }

    public static boolean deleteRecursive(File file) {
        if (!file.exists()) {
            return false;
        }
        if (!file.isDirectory()) {
            return file.delete();
        }
        boolean successfulDelete = true;
        for (File subfile : file.listFiles()) {
            successfulDelete &= deleteRecursive(subfile);
        }
        return successfulDelete && file.delete();
    }

    public static String getCallingMethodSignature() {
        StackTraceElement traceElement = new Throwable().getStackTrace()[2];
        return "[(" + traceElement.getFileName() + ":" + traceElement.getLineNumber() + "): " + traceElement.getMethodName() + "()]";
    }

    public static String getUDID(Context context) {
        return getUID();
    }

    public static String getUDID(Context context, boolean getUid) {
        return getUID();
    }

    public static String loadLocalUID(Context context) throws Throwable {
        File uidFile = new File(context.getFilesDir(), UID_FILE_NAME);
        if (uidFile.exists()) {
            if (Logger.isDebugEnabled()) {
                Logger.debug("==UID==", "Loading UID from local storage: %s", (Object) uidFile.getAbsolutePath());
            }
            DataInputStream dis = null;
            FileLock lock = null;
            try {
                FileInputStream fileInputStream = new FileInputStream(uidFile);
                lock = fileInputStream.getChannel().lock(0L, Long.MAX_VALUE, true);
                DataInputStream dis2 = new DataInputStream(fileInputStream);
                try {
                    String uid = dis2.readLine();
                    if (uid != null && !uid.trim().equals("") && !uid.equals("null")) {
                        if (lock != null) {
                            try {
                                lock.release();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        if (dis2 == null) {
                            return uid;
                        }
                        try {
                            dis2.close();
                            return uid;
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            return uid;
                        }
                    }
                    if (lock != null) {
                        try {
                            lock.release();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    if (dis2 != null) {
                        try {
                            dis2.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                } catch (Exception e5) {
                    dis = dis2;
                    if (lock != null) {
                        try {
                            lock.release();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    if (dis != null) {
                        try {
                            dis.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    dis = dis2;
                    if (lock != null) {
                        try {
                            lock.release();
                        } catch (IOException e8) {
                            e8.printStackTrace();
                        }
                    }
                    if (dis != null) {
                        try {
                            dis.close();
                        } catch (IOException e9) {
                            e9.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e10) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return null;
    }

    public static boolean loadUid(Activity activity) throws Throwable {
        if (isUidAvailable()) {
            return true;
        }
        String localUid = loadLocalUID(activity);
        if (isUidSane(localUid)) {
            setUid(localUid);
            return true;
        }
        pollForUID(activity);
        return false;
    }

    public static String getUID() {
        return cachedUID;
    }

    private static void setUid(String uid) {
        cachedUID = uid;
    }

    public static void saveUID(Context context, String uid) throws Throwable {
        Logger.debug("==UID==", "Writing UID: %s", (Object) uid);
        if (context != null) {
            BufferedWriter writer = null;
            FileLock lock = null;
            try {
                try {
                    File uidFile = new File(context.getFilesDir(), UID_FILE_NAME);
                    if (Logger.isDebugEnabled()) {
                        Logger.debug("==UID==", "Writing uid to: %s", (Object) uidFile.getAbsolutePath());
                    }
                    FileOutputStream outputStream = new FileOutputStream(uidFile);
                    lock = outputStream.getChannel().lock();
                    BufferedWriter writer2 = new BufferedWriter(new FileWriter(uidFile));
                    try {
                        writer2.write(uid);
                        Logger.debug("==UID==", "BackupManager data changed for: %s", (Object) context.getPackageName());
                        writer2.flush();
                        outputStream.flush();
                        outputStream.getFD().sync();
                        Logger.debug("==UID==", "Canceling timeout callback");
                        resultTimeoutHandler.removeCallbacksAndMessages(null);
                        TalkingBackupAgent.dataChanged(context);
                        if (lock != null) {
                            try {
                                lock.release();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        if (writer2 != null) {
                            try {
                                writer2.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        writer = writer2;
                        e.printStackTrace();
                        if (lock != null) {
                            try {
                                lock.release();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        if (writer != null) {
                            try {
                                writer.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        writer = writer2;
                        if (lock != null) {
                            try {
                                lock.release();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                        }
                        if (writer != null) {
                            try {
                                writer.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e8) {
                e = e8;
            }
        } else {
            Logger.debug("==UID==", "context null, not updating local file!");
        }
        setUid(uid);
    }

    public static boolean isStoragePermissionGranted(Activity activity) {
        return Build.VERSION.SDK_INT < 23 || activity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    private static boolean readAndSaveUIDLegacy(Activity activity) throws Throwable {
        Logger.verbose("==UID==", "Looking for legacy UID or UDID files.");
        if (isStoragePermissionGranted(activity)) {
            if (checkSdCard()) {
                File id_folder = new File(Environment.getExternalStorageDirectory(), Constants.JAVASCRIPT_INTERFACE_NAME);
                File uid_file = new File(id_folder, UID_FILE_NAME);
                if (uid_file.exists()) {
                    try {
                        DataInputStream dis = new DataInputStream(new FileInputStream(uid_file));
                        String uid = dis.readLine();
                        dis.close();
                        if (uid != null && !uid.trim().equals("") && !uid.equals("null")) {
                            Logger.verbose("==UID==", "Found legacy UID!");
                            saveUID(activity, uid);
                            return true;
                        }
                    } catch (Exception e) {
                    }
                }
                File udid_file = new File(id_folder, UDID_FILE_NAME);
                if (udid_file.exists()) {
                    try {
                        DataInputStream dis2 = new DataInputStream(new FileInputStream(udid_file));
                        String udid = dis2.readLine();
                        dis2.close();
                        if (udid != null && !udid.trim().equals("") && !udid.equals("null")) {
                            Logger.verbose("==UID==", "Found legacy UDID, encrypting!");
                            saveUID(activity, UserIdConverter.udidToUid(udid, activity));
                            return true;
                        }
                    } catch (Exception e2) {
                    }
                }
            }
        } else {
            Logger.verbose("==UID==", "Storage permission missing.");
        }
        return false;
    }

    public static String[] generateAppIDSet(Context context) {
        Set<String> set = new LinkedHashSet<>();
        JSONArray array = getIasJSONArray(context);
        for (int i = 0; i < array.length(); i++) {
            JSONObject object = array.optJSONObject(i);
            try {
                set.add(object.getString("id"));
            } catch (JSONException e) {
            }
        }
        set.addAll(Arrays.asList(KNOWN_APP_IDS));
        return (String[]) set.toArray(new String[set.size()]);
    }

    public static void pollForUID(Activity activity) throws Throwable {
        String[] setOfIDs = generateAppIDSet(activity);
        if (mRequestFileCounter >= setOfIDs.length) {
            Logger.verbose("==UID==", "Unable to get UID from any installed apps");
            if (!isUidSane(getUID())) {
                Logger.verbose("==UID==", "generating uid ");
                if (!readAndSaveUIDLegacy(activity)) {
                    saveUID(activity, UserIdConverter.udidToUid(generateUDID(activity), activity));
                    return;
                }
                return;
            }
            return;
        }
        if (!activity.getApplication().getPackageName().contains(setOfIDs[mRequestFileCounter])) {
            mRequestFileIntent = new Intent();
            safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(mRequestFileIntent, setOfIDs[mRequestFileCounter] + ".UID");
            safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(mRequestFileIntent, "text/plain");
            Logger.verbose("==UID==", "Checking for intent availability: %s", (Object) safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(mRequestFileIntent));
            try {
                if (safedk_Intent_resolveActivityInfo_e801e114418707a6b373daf3665b1bc2(mRequestFileIntent, activity.getPackageManager(), 131072) != null) {
                    Logger.verbose("==UID==", "Polling app with intent action: %s", (Object) safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(mRequestFileIntent));
                    mRequestFileCounter++;
                    postFinishActivityWithTimeout(2500, activity, 102);
                    safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, mRequestFileIntent, 102);
                    return;
                }
            } catch (Exception e) {
                Logger.warning("==UID==", "Unable to start activity for result for action: '%s.UID'", setOfIDs[mRequestFileCounter], e);
            }
        }
        mRequestFileCounter++;
        pollForUID(activity);
    }

    private static void postFinishActivityWithTimeout(int timeout, final Activity activity, final int requestCode) {
        if (resultTimeoutHandler == null) {
            resultTimeoutHandler = new Handler();
        } else {
            resultTimeoutHandler.removeCallbacksAndMessages(null);
        }
        resultTimeoutHandler.postDelayed(new Runnable() { // from class: com.outfit7.funnetworks.util.Util.3
            @Override // java.lang.Runnable
            public void run() {
                activity.finishActivity(requestCode);
                if (!Util.isUidSane(Util.getUID())) {
                    Util.handleUIDIntent(activity, null);
                }
            }
        }, timeout);
    }

    public static void handleUIDIntent(Activity activity, Intent data) {
        if (data == null) {
            Logger.debug("==UID==", "Did not receive uri, polling again");
            pollForUID(activity);
            return;
        }
        Uri returnUri = safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(data);
        if (Logger.isDebugEnabled()) {
            Logger.debug("==UID==", "Got file uri: %s", (Object) returnUri.getPath());
        }
        try {
            ParcelFileDescriptor mInputPFD = activity.getContentResolver().openFileDescriptor(returnUri, CampaignEx.JSON_KEY_AD_R);
            Logger.verbose("==UID==", "Successfully opened file: %s", (Object) mInputPFD);
            FileDescriptor fd = mInputPFD.getFileDescriptor();
            try {
                DataInputStream dis = new DataInputStream(new FileInputStream(fd));
                Logger.verbose("==UID== Saved new uid from external app!");
                saveUID(activity, dis.readLine());
                dis.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            Logger.error("==UID== ", "File not found", (Throwable) e2);
            pollForUID(activity);
        } catch (SecurityException e3) {
            e3.printStackTrace();
            Logger.error("==UID== ", "Security exception", (Throwable) e3);
            pollForUID(activity);
        }
    }

    private static String generateUDID(Context c) {
        Logger.debug("==UID==", "Generating unique UDID");
        String generatedUdid = c.getSharedPreferences("prefs", 0).getString("generatedUid", null);
        if (generatedUdid != null) {
            Logger.debug("==UID==", "Got UDID from SharedPreferences: %s", (Object) generatedUdid);
            return generatedUdid;
        }
        if (Build.VERSION.SDK_INT < 26 && hasReadPhoneStatePermission(c)) {
            String randomMN = obtainMarshmallowUDID(c);
            Logger.debug("==UID==", "Generated UDID for M or N: %s", (Object) randomMN);
            return randomMN;
        }
        String random = SHA1((Build.FINGERPRINT != null ? Build.FINGERPRINT : "") + System.nanoTime());
        if (random != null && !random.trim().equals("") && !random.equals("null")) {
            Logger.debug("==UID==", "Generated UDID: %s", (Object) random);
            return random;
        }
        String random2 = "OUTFIT7" + System.currentTimeMillis();
        Logger.debug("==UID==", "Returning fallback UDID: %s", (Object) random2);
        return random2;
    }

    public static String obtainMarshmallowUDID(Context c) {
        String serial = Build.SERIAL;
        String android_id = getAndroidId(c);
        if (android_id == null) {
            android_id = "";
        }
        return SHA1(serial + android_id);
    }

    @Deprecated
    public static String getAndroidId(Context context) {
        return Build.VERSION.SDK_INT >= 26 ? "" : Settings.Secure.getString(context.getContentResolver(), "android_id");
    }

    public static String getAppToken(Context context) {
        if (APP_TOKEN != null) {
            return APP_TOKEN;
        }
        APP_TOKEN = getAppSharedPreferences(context).getString(PREF_APP_TOKEN, null);
        if (APP_TOKEN != null) {
            return APP_TOKEN;
        }
        APP_TOKEN = UUID.randomUUID().toString();
        getAppSharedPreferences(context).edit().putString(PREF_APP_TOKEN, APP_TOKEN).apply();
        return APP_TOKEN;
    }

    public static int getVersionCode(Context c) {
        try {
            int versionCode = c.getPackageManager().getPackageInfo(c.getPackageName(), 0).versionCode;
            return versionCode;
        } catch (Exception e) {
            return 1;
        }
    }

    public static String getVersionName(Context c) {
        PackageManager manager = c.getPackageManager();
        try {
            PackageInfo packageInfo = manager.getPackageInfo(c.getPackageName(), 0);
            String versionName = packageInfo.versionName;
            return versionName;
        } catch (Exception e) {
            return "";
        }
    }

    public static String getDeviceName() {
        String manufacturer = Build.MANUFACTURER;
        String model = Build.MODEL;
        return model.startsWith(manufacturer) ? safedk_StringUtils_capitalize_cbbd6baa71edf28cc92619359c15b67f(model) : safedk_StringUtils_capitalize_cbbd6baa71edf28cc92619359c15b67f(manufacturer) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + model;
    }

    public static String getUserAgent(Context instance, String appNameCompact, String marketSpecificUserAgentString) {
        String version;
        try {
            version = instance.getPackageManager().getPackageInfo(instance.getPackageName(), 0).versionName;
            int index = version.indexOf(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            int index2 = version.indexOf(":");
            if (index == -1) {
                index = index2;
            } else if (index2 != -1 && index2 < index) {
                index = index2;
            }
            if (index != -1) {
                version = version.substring(0, index);
            }
        } catch (Exception e) {
            version = "1.0x";
        }
        try {
            return appNameCompact + Constants.JAVASCRIPT_INTERFACE_NAME + marketSpecificUserAgentString + "/" + version;
        } catch (Exception e2) {
            return Constants.JAVASCRIPT_INTERFACE_NAME;
        }
    }

    public static int convertDpToPx(DisplayMetrics displayMetrics, float dip) {
        return Math.round((displayMetrics.densityDpi / 160.0f) * dip);
    }

    public static float convertPxToDp(DisplayMetrics displayMetrics, int pixels) {
        return pixels / (displayMetrics.densityDpi / 160.0f);
    }

    public static boolean checkAndResetGotPushNotification(Context c, String key) {
        SharedPreferences settings = c.getSharedPreferences("prefs", 0);
        boolean gotNotification = settings.getBoolean(key, false);
        if (!gotNotification) {
            return false;
        }
        settings.edit().putBoolean(key, false).apply();
        return true;
    }

    public static Matrix getScaleTypeMatrix(Bitmap sourceBitmap, Bitmap targetBitmap, ImageView.ScaleType scaleType) {
        return getScaleTypeMatrix(sourceBitmap.getWidth(), sourceBitmap.getHeight(), targetBitmap.getWidth(), targetBitmap.getHeight(), scaleType);
    }

    public static Matrix getScaleTypeMatrix(Bitmap sourceBitmap, int outWidth, int outHeight, ImageView.ScaleType scaleType) {
        return getScaleTypeMatrix(sourceBitmap.getWidth(), sourceBitmap.getHeight(), outWidth, outHeight, scaleType);
    }

    public static Matrix getScaleTypeMatrix(int inWidth, int inHeight, int outWidth, int outHeight, ImageView.ScaleType scaleType) {
        float scale;
        float scale2;
        if (inWidth <= 0 || inHeight <= 0 || outWidth <= 0 || outHeight <= 0) {
            throw new RuntimeException("inWidth <= 0 (is '" + inWidth + "'), inHeight <= 0 (is '" + inHeight + "'), outWidth <= 0 (is '" + outWidth + "'), outHeight <= 0 (is '" + outHeight + "')");
        }
        Matrix matrix = new Matrix();
        if (ImageView.ScaleType.MATRIX == scaleType) {
            throw new RuntimeException("ScaleType.MATRIX not supported.");
        }
        if (outWidth != inWidth || outHeight != inHeight) {
            if (ImageView.ScaleType.FIT_XY == scaleType) {
                matrix.setScale(outWidth / inWidth, outHeight / inHeight);
            } else if (ImageView.ScaleType.CENTER == scaleType) {
                matrix.setTranslate((int) (((outWidth - inWidth) * 0.5f) + 0.5f), (int) (((outHeight - inHeight) * 0.5f) + 0.5f));
            } else if (ImageView.ScaleType.CENTER_CROP == scaleType) {
                float dx = 0.0f;
                float dy = 0.0f;
                if (inWidth * outHeight > outWidth * inHeight) {
                    scale2 = outHeight / inHeight;
                    dx = (outWidth - (inWidth * scale2)) * 0.5f;
                } else {
                    scale2 = outWidth / inWidth;
                    dy = (outHeight - (inHeight * scale2)) * 0.5f;
                }
                matrix.setScale(scale2, scale2);
                matrix.postTranslate((int) (dx + 0.5f), (int) (dy + 0.5f));
            } else if (ImageView.ScaleType.CENTER_INSIDE == scaleType) {
                if (inWidth <= outWidth && inHeight <= outHeight) {
                    scale = 1.0f;
                } else {
                    scale = Math.min(outWidth / inWidth, outHeight / inHeight);
                }
                float dx2 = (int) (((outWidth - (inWidth * scale)) * 0.5f) + 0.5f);
                float dy2 = (int) (((outHeight - (inHeight * scale)) * 0.5f) + 0.5f);
                matrix.setScale(scale, scale);
                matrix.postTranslate(dx2, dy2);
            } else {
                RectF tempSrc = new RectF();
                RectF tempDst = new RectF();
                tempSrc.set(0.0f, 0.0f, inWidth, inHeight);
                tempDst.set(0.0f, 0.0f, outWidth, outHeight);
                Matrix.ScaleToFit[] scaleToArray = {Matrix.ScaleToFit.FILL, Matrix.ScaleToFit.START, Matrix.ScaleToFit.CENTER, Matrix.ScaleToFit.END};
                matrix.setRectToRect(tempSrc, tempDst, scaleToArray[scaleType.ordinal() - 1]);
            }
        }
        return matrix;
    }

    public static Bitmap cropBitmapWithMask(Bitmap source, Bitmap mask) {
        return cropBitmapWithMask(source, mask, null);
    }

    public static Bitmap cropBitmapWithMask(Bitmap source, Bitmap mask, Paint paintFlags) {
        return cropBitmapWithMask(source, mask, true, paintFlags, null);
    }

    public static Bitmap cropBitmapWithMask(Bitmap source, Bitmap mask, boolean scaleToMask, Paint paintFlags, ImageView.ScaleType scaleType) {
        Bitmap outBitmap;
        Paint paint;
        if (scaleToMask) {
            outBitmap = Bitmap.createBitmap(mask.getWidth(), mask.getHeight(), Bitmap.Config.ARGB_8888);
        } else {
            outBitmap = Bitmap.createBitmap(source.getWidth(), source.getHeight(), Bitmap.Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(outBitmap);
        if (paintFlags != null) {
            paint = new Paint(paintFlags);
        } else {
            paint = new Paint();
        }
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        if (scaleType != null) {
            if (scaleToMask) {
                Matrix matrix = getScaleTypeMatrix(source, mask, scaleType);
                canvas.drawBitmap(mask, 0.0f, 0.0f, (Paint) null);
                canvas.drawBitmap(source, matrix, paint);
            } else {
                Matrix matrix2 = getScaleTypeMatrix(mask, source, scaleType);
                canvas.drawBitmap(mask, matrix2, null);
                canvas.drawBitmap(source, 0.0f, 0.0f, paint);
            }
        } else {
            canvas.drawBitmap(mask, 0.0f, 0.0f, (Paint) null);
            canvas.drawBitmap(source, 0.0f, 0.0f, paint);
        }
        return outBitmap;
    }

    public static String formatGCNumberString(int GCNumber) {
        if (GCNumber >= 10000000) {
            float num = GCNumber / 1000000.0f;
            String result = String.format("%.1f", Float.valueOf(num)) + "M";
            return result;
        }
        if (GCNumber >= 10000) {
            float num2 = GCNumber / 1000.0f;
            String result2 = String.format("%.1f", Float.valueOf(num2)) + CampaignEx.JSON_KEY_AD_K;
            return result2;
        }
        String result3 = String.valueOf(GCNumber);
        return result3;
    }

    public static void rotateRect(Rect rect, float degrees, float x, float y) {
        Matrix matrix = new Matrix();
        RectF rectF = new RectF(rect);
        matrix.setRotate(degrees, x, y);
        matrix.mapRect(rectF);
        rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
    }

    public static void rotateRectF(RectF rectF, float degrees, float x, float y) {
        Matrix matrix = new Matrix();
        matrix.setRotate(degrees, x, y);
        matrix.mapRect(rectF);
    }

    public static float distanceBetweenPoints(PointF first, PointF second) {
        float x = first.x - second.x;
        float y = first.y - second.y;
        return (float) Math.sqrt((x * x) + (y * y));
    }

    public static boolean intersects(Rect source, Rect target) {
        return source.intersects(target.left, target.top, target.right, target.bottom);
    }

    public static boolean intersects(RectF source, RectF target) {
        return source.intersects(target.left, target.top, target.right, target.bottom);
    }

    public static void showDialog(Activity activity, int title, int message) {
        showDialog(activity, title, message, false);
    }

    public static void showDialog(final Activity activity, final int title, final int message, final boolean finish) {
        activity.runOnUiThread(new Runnable() { // from class: com.outfit7.funnetworks.util.Util.4
            @Override // java.lang.Runnable
            public void run() {
                AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                if (title > 0) {
                    builder.setTitle(title);
                }
                builder.setMessage(message);
                builder.setNeutralButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.outfit7.funnetworks.util.Util.4.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                        if (finish) {
                            activity.finishAffinity();
                        }
                    }
                });
                builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.outfit7.funnetworks.util.Util.4.2
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialog) {
                        if (finish) {
                            activity.finishAffinity();
                        }
                    }
                });
                AlertDialog alert = builder.create();
                try {
                    alert.show();
                } catch (Exception e) {
                }
            }
        });
    }

    public static boolean openURL(String url, Context context) {
        Intent intent = new Intent("android.intent.action.VIEW");
        try {
            safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(url));
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static SharedPreferences getAppSharedPreferences(Context context) {
        return context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
    }

    public static SharedPreferences getGridSharedPreferences(Context context) {
        return context.getSharedPreferences("prefs", 0);
    }

    public static Typeface loadCustomFont(String pathToFont, AssetManager assetManager) {
        if (pathToFont == null || pathToFont.isEmpty()) {
            return null;
        }
        if (FONTS_HASH_MAP.containsKey(pathToFont)) {
            return FONTS_HASH_MAP.get(pathToFont);
        }
        try {
            Typeface typeface = Typeface.createFromAsset(assetManager, pathToFont);
            FONTS_HASH_MAP.put(pathToFont, typeface);
            return typeface;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getIPAddress() {
        try {
            Enumeration<NetworkInterface> en = NetworkInterface.getNetworkInterfaces();
            while (en.hasMoreElements()) {
                NetworkInterface intf = en.nextElement();
                Enumeration<InetAddress> enumIpAddr = intf.getInetAddresses();
                while (enumIpAddr.hasMoreElements()) {
                    InetAddress inetAddress = enumIpAddr.nextElement();
                    if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address)) {
                        return inetAddress.getHostAddress().toString();
                    }
                }
            }
        } catch (SocketException e) {
        }
        return null;
    }

    public static Rect getIconRectBasedOnBackgroundPadding(Drawable background) {
        Rect bounds = new Rect();
        background.getPadding(bounds);
        int iconSize = (background.getIntrinsicHeight() - bounds.top) - bounds.bottom;
        bounds.top = 0;
        bounds.bottom = iconSize;
        bounds.left = 0;
        bounds.right = iconSize;
        return bounds;
    }

    @TargetApi(19)
    public static boolean enableImmersiveMode(boolean enable, View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            if (enable) {
                view.setSystemUiVisibility(view.getSystemUiVisibility() | 4098);
            } else {
                view.setSystemUiVisibility(view.getSystemUiVisibility() & (-4099));
            }
            return true;
        }
        return false;
    }

    @TargetApi(19)
    public static boolean isInImmersiveMode(View view) {
        return Build.VERSION.SDK_INT >= 19 && 4098 == (view.getSystemUiVisibility() & 4098);
    }

    public static void setWindowToFullScreen(Dialog dialog) {
        if (dialog.getWindow() != null) {
            dialog.requestWindowFeature(1);
            dialog.getWindow().setFlags(1024, 1024);
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    public static void resizeWindowOnStart(Window window) {
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }

    public static long getMultiUserID(Context c) {
        if (Build.VERSION.SDK_INT < 17) {
            return 0L;
        }
        UserHandle uh = Process.myUserHandle();
        UserManager um = (UserManager) c.getSystemService("user");
        return um.getSerialNumberForUser(uh);
    }

    public static String getUniqueUserID(Context c) {
        long muid = getMultiUserID(c);
        return getUDID(c, true) + (muid == 0 ? "" : "-" + muid);
    }

    public static void postOnMainThread(Runnable r) {
        new Handler(Looper.getMainLooper()).post(r);
    }

    public static Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int width = drawable.getIntrinsicWidth();
        if (width <= 0) {
            width = 1;
        }
        int height = drawable.getIntrinsicHeight();
        if (height <= 0) {
            height = 1;
        }
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmap;
    }

    public static String textStreamAsString(InputStream is) throws IOException {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"));
            while (true) {
                try {
                    String str = br.readLine();
                    if (str == null) {
                        br.close();
                        return sb.toString();
                    }
                    sb.append(str).append('\n');
                } catch (Throwable th) {
                    br.close();
                    throw th;
                }
            }
        } catch (UnsupportedEncodingException e) {
            throw new IOException(e);
        }
    }

    public static String loadAssetToString(String asset, Context ctx) throws IOException {
        return textStreamAsString(ctx.getResources().getAssets().open(asset));
    }

    public static String loadRawResourceToString(int rid, Context ctx) throws IOException {
        return textStreamAsString(ctx.getResources().openRawResource(rid));
    }

    public static String getCountryCode(Context ctx) {
        CCResponse jsonResponse = null;
        try {
            jsonResponse = (CCResponse) JSONToObj(ctx, GridManager.FILE_JSON_RESPONSE, CCResponse.class);
        } catch (Exception e) {
        }
        if (jsonResponse == null) {
            jsonResponse = new CCResponse();
        }
        return jsonResponse.clientCountryCode;
    }

    public static String getSIMOperator(Context c) {
        TelephonyManager tm = (TelephonyManager) c.getSystemService("phone");
        return tm.getSimOperator();
    }

    public static String getNetworkOperator(Context c) {
        TelephonyManager tm = (TelephonyManager) c.getSystemService("phone");
        return tm.getNetworkOperator();
    }

    public static String getConnTypeName(Context c) {
        ConnectivityManager cm = (ConnectivityManager) c.getSystemService("connectivity");
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        if (netInfo != null) {
            return netInfo.getTypeName();
        }
        return null;
    }

    public static String getConnSubtypeName(Context c) {
        ConnectivityManager cm = (ConnectivityManager) c.getSystemService("connectivity");
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        if (netInfo != null) {
            return netInfo.getSubtypeName();
        }
        return null;
    }

    public static int getConnType(Context c) {
        ConnectivityManager cm = (ConnectivityManager) c.getSystemService("connectivity");
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        if (netInfo != null) {
            return netInfo.getType();
        }
        return -1;
    }

    public static int getConnSubtype(Context c) {
        ConnectivityManager cm = (ConnectivityManager) c.getSystemService("connectivity");
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        if (netInfo != null) {
            return netInfo.getSubtype();
        }
        return -1;
    }

    public static boolean isO7SignedApp(Context c, String packageName) {
        if (isO7SignedAppCache != null) {
            return isO7SignedAppCache.booleanValue();
        }
        isO7SignedAppCache = false;
        try {
            PackageInfo packageInfo = c.getPackageManager().getPackageInfo(packageName, 64);
            String hash = SHA1(packageInfo.signatures[0].toByteArray());
            if (hash.equals("769bdf7ba6c94cfa590137dbfa43515e6ebc0fa1") || hash.equals("3246bde9e58a7e0cdf779a7b403581ba958361c3") || hash.equals("3d652a97a1450eb5faefed4167c72d8f14902e0f") || hash.equals("2167bb1cf0dc1625a6ee9eca7940a830921cb7ff")) {
                isO7SignedAppCache = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isO7SignedAppCache.booleanValue();
    }

    public static void clearIsO7SignedAppCache() {
        isO7SignedAppCache = null;
    }

    public static String getAppId(String appName, boolean free) {
        Set<String> specialCases = new HashSet<>();
        specialCases.add(BuildConfig.APPLICATION_ID);
        specialCases.add("com.outfit7.talkingben");
        specialCases.add("com.outfit7.talkinggina");
        String baseName = appName;
        if (baseName.endsWith("pro")) {
            baseName = baseName.substring(0, baseName.length() - 3);
        }
        if (baseName.endsWith("free")) {
            baseName = baseName.substring(0, baseName.length() - 4);
        }
        String freeApp = baseName;
        String paidApp = baseName;
        if (!specialCases.contains(baseName)) {
            freeApp = baseName + "free";
        } else {
            paidApp = baseName + "pro";
        }
        if (free) {
            return freeApp;
        }
        String freeApp2 = paidApp;
        return freeApp2;
    }

    public static String sanitizeZipEntryName(String name) {
        if (name.contains("..")) {
            return null;
        }
        return name;
    }

    public static boolean isIpad() {
        return false;
    }

    public static void changeLanguage(Context context, Locale locale) {
        System.currentTimeMillis();
        Resources res = context.getApplicationContext().getResources();
        DisplayMetrics dm = res.getDisplayMetrics();
        Configuration conf = res.getConfiguration();
        if (Build.VERSION.SDK_INT < 17) {
            conf.locale = locale;
        } else {
            conf.setLocale(locale);
        }
        res.updateConfiguration(conf, dm);
    }

    public static Locale readLanguage(Context context) throws Exception {
        try {
            File langFile = new File(Environment.getExternalStorageDirectory(), "O7langFile.txt");
            Scanner sc = new Scanner(langFile);
            String languageCode = sc.next();
            Locale locale = new Locale(languageCode);
            locale.getISO3Language();
            return locale;
        } catch (Exception e) {
            throw new Exception(e);
        }
    }

    public static boolean isPhoneRooted() {
        return new File("/system/bin/su").exists() || new File("/system/xbin/su").exists();
    }

    public static boolean isNonARMArchitecture() {
        try {
            String[] args = {"/system/bin/cat", "/proc/cpuinfo"};
            ProcessBuilder cmd = new ProcessBuilder(args);
            Process process = cmd.start();
            InputStream in = process.getInputStream();
            StringBuilder out = new StringBuilder();
            byte[] bytes = new byte[4096];
            for (int numberBytesRead = 0; numberBytesRead != -1; numberBytesRead = in.read(bytes)) {
                out.append(new String(bytes, 0, numberBytesRead));
            }
            in.close();
            String str = out.toString();
            return str.contains("GenuineIntel") || str.contains("placeholder");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static Drawable displayNinePatch(int id, Context context, Rect rect) {
        Bitmap bitmap = BitmapFactory.decodeResource(context.getResources(), id);
        byte[] chunk = bitmap.getNinePatchChunk();
        return NinePatch.isNinePatchChunk(chunk) ? new NinePatchDrawable(context.getResources(), bitmap, chunk, rect, null) : new BitmapDrawable(bitmap);
    }

    public static Drawable displayNinePatch(int id, Context context) {
        Bitmap bitmap = BitmapFactory.decodeResource(context.getResources(), id);
        byte[] chunk = bitmap.getNinePatchChunk();
        return NinePatch.isNinePatchChunk(chunk) ? new NinePatchDrawable(context.getResources(), bitmap, chunk, new Rect(), null) : new BitmapDrawable(bitmap);
    }

    public static void enableImmersiveMode(Activity activity) {
        if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().getDecorView().setSystemUiVisibility(5894);
        }
    }

    public static boolean hasReadPhoneStatePermission(Context c) {
        return ActivityCompat.checkSelfPermission(c, "android.permission.READ_PHONE_STATE") == 0;
    }

    public static boolean zipFiles(String[] files, String zipFile) throws Throwable {
        ZipOutputStream zos = null;
        byte[] buffer = new byte[8192];
        try {
            try {
                ZipOutputStream zos2 = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(zipFile), 8192));
                try {
                    for (String file : files) {
                        Logger.debug("Util", "#Zip: Compressing file: %s", (Object) file);
                        InputStream input = new BufferedInputStream(new FileInputStream(file), 8192);
                        ZipEntry entry = new ZipEntry(file.substring(file.lastIndexOf("/") + 1));
                        zos2.putNextEntry(entry);
                        while (true) {
                            int count = input.read(buffer);
                            if (count > 0) {
                                zos2.write(buffer, 0, count);
                            }
                        }
                        zos2.closeEntry();
                        input.close();
                    }
                    zos2.flush();
                    if (zos2 != null) {
                        try {
                            zos2.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    return true;
                } catch (Exception e2) {
                    e = e2;
                    zos = zos2;
                    e.printStackTrace();
                    Logger.warning("Util", "#Zip: Compression failed", (Throwable) e);
                    if (zos == null) {
                        return false;
                    }
                    try {
                        zos.close();
                        return false;
                    } catch (IOException e3) {
                        e3.printStackTrace();
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    zos = zos2;
                    if (zos != null) {
                        try {
                            zos.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String getCustomPostJSON(Context context) {
        return context.getSharedPreferences("prefs", 0).getString("customPostJSON", "");
    }

    public static void saveCustomPostJSON(Context context, String customPostJSON) {
        context.getSharedPreferences("prefs", 0).edit().putString("customPostJSON", customPostJSON).apply();
    }

    public static String getReportingID(Context ctx) {
        try {
            ReportingIdResponse gridResponse = (ReportingIdResponse) JSONToObj(ctx, GridManager.FILE_JSON_RESPONSE, ReportingIdResponse.class);
            return gridResponse.reportingId;
        } catch (Exception e) {
            return null;
        }
    }

    public static boolean canTrackAnalytics(Context c) {
        SharedPreferences settings = c.getSharedPreferences(c.getPackageName() + "_preferences", 0);
        return !settings.getBoolean("opt_out_analytics", false);
    }

    public static String getO7LanguageCodeParam() {
        return Locale.getDefault().getLanguage() + "-" + Locale.getDefault().getCountry();
    }

    public static boolean checkCameraHardware(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.camera");
    }

    public static void onGamePlayStart(Activity activity) {
        Logger.debug("==070==", "onGamePlayStart");
        if (activity != null && activity.getIntent() != null) {
            Intent intent = activity.getIntent();
            if (safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent) != null && safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent).containsKey("action")) {
                String action = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent).getString("action");
                long actionTs = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent).getLong("actionTs");
                SharedPreferences settings = activity.getSharedPreferences("actionDuplicates", 0);
                if (!settings.contains(action + actionTs) && !TextUtils.isEmpty(action)) {
                    settings.edit().putBoolean(action + actionTs, true).apply();
                    ActionUtils.openByUri(activity, Uri.parse(action));
                }
            }
        }
    }

    public static boolean isDigit(String s) {
        Matcher m = DIGIT_PATTERN.matcher(s);
        return m.matches();
    }

    public static boolean isGender(String s) {
        Matcher m = GENDER_PATTERN.matcher(s);
        return m.matches();
    }

    public static <T> T[] concatArray(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, tArr.length + tArr2.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    public static boolean isUidAvailable() {
        boolean uidSane = isUidSane(getUID());
        Logger.debug("==UID==", "isUidAvailable %s", (Object) Boolean.valueOf(uidSane));
        return uidSane;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isUidSane(String uid) {
        return uid != null && uid.length() > 0;
    }

    public static long getSessionNumber(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(EventTracker.SHARED_PREF_NEW_SESSION_DEVEL, 0);
        long sid = prefs.getLong(EventTracker.PREFS_SESSION_ID_KEY, 0L);
        if (sid > 0) {
            return sid - 1;
        }
        return sid;
    }
}
