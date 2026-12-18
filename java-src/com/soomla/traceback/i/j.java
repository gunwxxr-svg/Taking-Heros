package com.soomla.traceback.i;

import android.app.Activity;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.View;
import android.webkit.WebView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SoomlaThreadBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.EventExpander;
import com.soomla.traceback.FieldDefinition;
import com.soomla.traceback.FieldDefinitionBuilder;
import com.soomla.traceback.FieldGetter;
import com.soomla.traceback.FrameListener;
import com.soomla.traceback.IAgent;
import com.soomla.traceback.JsContext;
import com.soomla.traceback.ObjectField;
import com.soomla.traceback.ObjectFieldChecker;
import com.soomla.traceback.OnValueReceivedListener;
import com.soomla.traceback.ViewFilter;
import java.lang.reflect.Field;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class j implements IAgent {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int f1453;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static byte[] f1454;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f1455;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f1456;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static int f1457;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static int f1458;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private m f1459;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private HandlerThread f1460 = new HandlerThread(m1116(0, (byte) -30, -924121230, -101449090, -98).intern());

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Handler f1461;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private Handler f1462;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/j;-><clinit>()V");
            safedk_j_clinit_4a8ebd9640d0a77d3c5b3bff704c8f8c();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/j;-><clinit>()V");
        }
    }

    static void safedk_j_clinit_4a8ebd9640d0a77d3c5b3bff704c8f8c() {
        f1455 = 0;
        f1458 = 1;
        f1456 = 101449090;
        f1453 = 113;
        f1454 = new byte[]{-31, 30, 17, -24, -10, 0, -31, 25, -13, 28, 21, -30, 29, -50, 0};
        f1457 = 924121297;
    }

    j(m mVar) {
        this.f1459 = mVar;
        SoomlaThreadBridge.threadStart(this.f1460);
        this.f1462 = new Handler(this.f1460.getLooper());
        this.f1461 = new Handler(Looper.getMainLooper());
    }

    @Override // com.soomla.traceback.IAgent
    public final void setupActivityListener(JSONObject jSONObject) {
        int i = f1455 + 95;
        f1458 = i % 128;
        if (i % 2 == 0) {
        }
        s.m1210().m1226(jSONObject);
        int i2 = f1458 + 27;
        f1455 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final void setupActivityListener(JSONObject jSONObject, EventExpander eventExpander) {
        int i = f1455 + 37;
        f1458 = i % 128;
        if (i % 2 == 0) {
        }
        s.m1210().m1223(jSONObject, eventExpander);
        int i2 = f1458 + 17;
        f1455 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final void removeActivityListener(JSONObject jSONObject) {
        int i = f1455 + 5;
        f1458 = i % 128;
        switch (i % 2 == 0 ? (char) 18 : (char) 14) {
            case 18:
                s.m1210().m1213(jSONObject);
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                s.m1210().m1213(jSONObject);
                break;
        }
        int i2 = f1455 + 109;
        f1458 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final void setupDialogListener(JSONObject jSONObject) {
        int i = f1458 + 5;
        f1455 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                s.m1210().m1217(jSONObject);
                break;
            default:
                s.m1210().m1217(jSONObject);
                int i2 = 15 / 0;
                break;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final void removeDialogListener(JSONObject jSONObject) {
        int i = f1455 + 65;
        f1458 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                s.m1210().m1231(jSONObject);
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                s.m1210().m1231(jSONObject);
                break;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final void setupViewListeners(JSONObject jSONObject) {
        Object obj = null;
        int i = f1455 + 15;
        f1458 = i % 128;
        switch (i % 2 == 0 ? '#' : 'N') {
            case '#':
                s.m1210().m1222(jSONObject);
                super.hashCode();
                break;
            default:
                s.m1210().m1222(jSONObject);
                break;
        }
        int i2 = f1458 + 1;
        f1455 = i2 % 128;
        switch (i2 % 2 != 0 ? '2' : 'Z') {
            case 'Z':
                break;
            default:
                super.hashCode();
                break;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final void setupViewListeners(JSONObject jSONObject, ViewFilter viewFilter) {
        int i = f1458 + 115;
        f1455 = i % 128;
        switch (i % 2 != 0 ? ';' : (char) 31) {
            case 31:
                s.m1210().m1227(jSONObject, viewFilter);
                break;
            default:
                s.m1210().m1227(jSONObject, viewFilter);
                int i2 = 98 / 0;
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.soomla.traceback.IAgent
    public final void removeViewListeners(JSONObject jSONObject) {
        Object obj = null;
        Object[] objArr = 0;
        int i = f1455 + 63;
        f1458 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                s.m1210().m1211(jSONObject);
                super.hashCode();
                break;
            default:
                s.m1210().m1211(jSONObject);
                break;
        }
        int i2 = f1455 + 3;
        f1458 = i2 % 128;
        switch (i2 % 2 == 0 ? 'R' : '%') {
            case '%':
                break;
            default:
                int length = (objArr == true ? 1 : 0).length;
                break;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final void setupFrameListener(FrameListener frameListener) {
        int i = f1458 + 17;
        f1455 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                s.m1210().m1216(frameListener);
                break;
            default:
                s.m1210().m1216(frameListener);
                Object obj = null;
                super.hashCode();
                break;
        }
        int i2 = f1455 + 9;
        f1458 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final void removeFrameListener(FrameListener frameListener) {
        int i = f1458 + 41;
        f1455 = i % 128;
        switch (i % 2 != 0 ? '?' : (char) 1) {
            case '?':
                s.m1210().m1221(frameListener);
                int i2 = 31 / 0;
                break;
            default:
                s.m1210().m1221(frameListener);
                break;
        }
        int i3 = f1458 + 103;
        f1455 = i3 % 128;
        if (i3 % 2 != 0) {
        }
    }

    @Override // com.soomla.traceback.IAgent
    @Deprecated
    public final Activity getCurrentActivity() {
        int i = f1455 + 17;
        f1458 = i % 128;
        switch (i % 2 == 0 ? '\f' : '!') {
            case '!':
                return this.f1459.mo1156();
            default:
                Activity activityMo1156 = this.f1459.mo1156();
                Object[] objArr = null;
                int length = objArr.length;
                return activityMo1156;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final JSONObject copyJSONObject(JSONObject jSONObject) {
        int i = f1455 + 97;
        f1458 = i % 128;
        switch (i % 2 == 0 ? 'S' : 'K') {
            case 'S':
                break;
        }
        return br.m1009(jSONObject, false);
    }

    @Override // com.soomla.traceback.IAgent
    public final JSONObject copyJSONObject(JSONObject jSONObject, boolean z) {
        int i = f1458 + 7;
        f1455 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                return br.m1009(jSONObject, z);
            default:
                JSONObject jSONObjectM1009 = br.m1009(jSONObject, z);
                Object obj = null;
                super.hashCode();
                return jSONObjectM1009;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final void copyJSONEntries(JSONObject jSONObject, JSONObject jSONObject2) {
        int i = f1455 + 29;
        f1458 = i % 128;
        switch (i % 2 == 0 ? (char) 26 : (char) 30) {
            case 30:
                br.m1008(jSONObject, jSONObject2, false);
                break;
            default:
                br.m1008(jSONObject, jSONObject2, false);
                break;
        }
        int i2 = f1458 + 45;
        f1455 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final void copyJSONEntries(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        int i = f1458 + 101;
        f1455 = i % 128;
        switch (i % 2 != 0 ? (char) 2 : ':') {
            case ':':
                br.m1008(jSONObject, jSONObject2, z);
                break;
            default:
                br.m1008(jSONObject, jSONObject2, z);
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final Field[] getFields(Object obj) {
        int i = f1455 + 67;
        f1458 = i % 128;
        if (i % 2 == 0) {
        }
        Field[] fieldArrM1088 = bt.m1088(obj, false);
        int i2 = f1455 + 17;
        f1458 = i2 % 128;
        switch (i2 % 2 == 0 ? 'F' : 'P') {
            case 'F':
                int i3 = 76 / 0;
            default:
                return fieldArrM1088;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final Field[] getFields(Object obj, boolean z) {
        int i = f1458 + 121;
        f1455 = i % 128;
        if (i % 2 != 0) {
        }
        Field[] fieldArrM1088 = bt.m1088(obj, z);
        int i2 = f1455 + 99;
        f1458 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return fieldArrM1088;
    }

    @Override // com.soomla.traceback.IAgent
    public final String extractPackageNameFromString(String str) {
        int i = f1458 + 21;
        f1455 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                return bt.m1053(str);
            default:
                String strM1053 = bt.m1053(str);
                Object[] objArr = null;
                int length = objArr.length;
                return strM1053;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final String getFirstString(Object obj, String str) {
        int i = f1458 + 41;
        f1455 = i % 128;
        if (i % 2 != 0) {
        }
        String strM1074 = bt.m1074(obj, str);
        int i2 = f1458 + 15;
        f1455 = i2 % 128;
        switch (i2 % 2 != 0 ? 'Z' : (char) 23) {
            case 'Z':
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return strM1074;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final String getFirstString(Class cls, String str) {
        int i = f1455 + 73;
        f1458 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                String strM1061 = bt.m1061(cls, str);
                Object obj = null;
                super.hashCode();
                return strM1061;
            default:
                return bt.m1061(cls, str);
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final Field getFirstFieldWithPrefix(Class cls, String str) {
        int i = f1458 + 75;
        f1455 = i % 128;
        if (i % 2 != 0) {
        }
        Field fieldM1084 = bt.m1084(cls, str);
        int i2 = f1458 + 43;
        f1455 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return fieldM1084;
    }

    @Override // com.soomla.traceback.IAgent
    public final <T> Field getFirstFieldOfType(Object obj, Class<T> cls) {
        int i = f1458 + 35;
        f1455 = i % 128;
        if (i % 2 != 0) {
        }
        Field firstFieldOfType = getFirstFieldOfType((Class) obj.getClass(), (Class) cls, true);
        int i2 = f1455 + 107;
        f1458 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return firstFieldOfType;
    }

    @Override // com.soomla.traceback.IAgent
    public final <T> Field getFirstFieldOfType(Class cls, Class<T> cls2) {
        int i = f1458 + 19;
        f1455 = i % 128;
        if (i % 2 != 0) {
        }
        Field firstFieldOfType = getFirstFieldOfType(cls, (Class) cls2, true);
        int i2 = f1455 + 99;
        f1458 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                int i3 = 94 / 0;
            case 0:
                return firstFieldOfType;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final <T> Field getFirstFieldOfType(Class cls, Class<T> cls2, boolean z) {
        int i = f1458 + 39;
        f1455 = i % 128;
        switch (i % 2 != 0 ? ';' : '7') {
            case ';':
                return bt.m1065(cls, cls2, 1, z, 0, 0, false, 1);
            default:
                return bt.m1065(cls, cls2, 0, z, 0, 0, false, 0);
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final <T> Field getFirstFieldOfType(Class cls, Class<T> cls2, int i, int i2) {
        Field fieldM1065;
        int i3 = f1458 + 75;
        f1455 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                fieldM1065 = bt.m1065(cls, cls2, 0, true, i, i2, false, 0);
                break;
            default:
                fieldM1065 = bt.m1065(cls, cls2, 1, false, i, i2, false, 0);
                break;
        }
        int i4 = f1455 + 65;
        f1458 = i4 % 128;
        switch (i4 % 2 == 0 ? ')' : 'a') {
            case ')':
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return fieldM1065;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final <T> Field getFirstFieldOfType(Class cls, Class<T> cls2, boolean z, int i, int i2) {
        int i3 = f1458 + 43;
        f1455 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        Field fieldM1065 = bt.m1065(cls, cls2, 0, z, i, i2, false, 0);
        int i4 = f1458 + 29;
        f1455 = i4 % 128;
        switch (i4 % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 0:
                return fieldM1065;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final <T> Field getFirstFieldOfType(Class cls, Class<T> cls2, int i) {
        int i2 = f1458 + 123;
        f1455 = i2 % 128;
        switch (i2 % 2 != 0 ? '^' : 'O') {
            case 'O':
                break;
        }
        return getFirstFieldOfType(cls, (Class) cls2, i, true);
    }

    @Override // com.soomla.traceback.IAgent
    public final <T> Field getFirstFieldOfType(Class cls, Class<T> cls2, int i, boolean z) {
        Field fieldM1065;
        int i2 = f1455 + 75;
        f1458 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                fieldM1065 = bt.m1065(cls, cls2, i, z, 0, 0, false, 0);
                break;
            default:
                fieldM1065 = bt.m1065(cls, cls2, i, z, 1, 1, false, 1);
                break;
        }
        int i3 = f1458 + 13;
        f1455 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                Object obj = null;
                super.hashCode();
            default:
                return fieldM1065;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final <T> Field getFirstFieldOfType(Class cls, Class<T> cls2, int i, int i2, int i3) {
        Field fieldM1065;
        int i4 = f1455 + 1;
        f1458 = i4 % 128;
        switch (i4 % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                fieldM1065 = bt.m1065(cls, cls2, i, true, i2, i3, false, 0);
                break;
            default:
                fieldM1065 = bt.m1065(cls, cls2, i, false, i2, i3, false, 0);
                break;
        }
        int i5 = f1458 + 7;
        f1455 = i5 % 128;
        switch (i5 % 2 != 0 ? '.' : '>') {
            case '.':
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return fieldM1065;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final <T> Field getFirstFieldOfType(Class cls, Class<T> cls2, int i, boolean z, int i2, int i3) {
        int i4 = f1458 + 37;
        f1455 = i4 % 128;
        if (i4 % 2 != 0) {
        }
        Field fieldM1065 = bt.m1065(cls, cls2, i, z, i2, i3, false, 0);
        int i5 = f1455 + 7;
        f1458 = i5 % 128;
        if (i5 % 2 == 0) {
        }
        return fieldM1065;
    }

    @Override // com.soomla.traceback.IAgent
    public final <T> Field getFirstFieldOfType(Class cls, Class<T> cls2, int i, boolean z, int i2, int i3, boolean z2, int i4) {
        int i5 = f1458 + 45;
        f1455 = i5 % 128;
        if (i5 % 2 != 0) {
        }
        Field fieldM1065 = bt.m1065(cls, cls2, i, z, i2, i3, z2, i4);
        int i6 = f1455 + 101;
        f1458 = i6 % 128;
        if (i6 % 2 == 0) {
        }
        return fieldM1065;
    }

    @Override // com.soomla.traceback.IAgent
    public final <T> Field getField(Class cls, FieldDefinition fieldDefinition) {
        Field fieldM1063;
        Object obj = null;
        int i = f1458 + 69;
        f1455 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                fieldM1063 = bt.m1063(cls, fieldDefinition);
                break;
            default:
                fieldM1063 = bt.m1063(cls, fieldDefinition);
                super.hashCode();
                break;
        }
        int i2 = f1455 + 77;
        f1458 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                super.hashCode();
            case 1:
                return fieldM1063;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final List<Field> getFields(Class cls, FieldDefinition fieldDefinition) {
        int i = f1455 + 121;
        f1458 = i % 128;
        if (i % 2 == 0) {
        }
        List<Field> listM1086 = bt.m1086(cls, fieldDefinition);
        int i2 = f1458 + 109;
        f1455 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return listM1086;
    }

    @Override // com.soomla.traceback.IAgent
    public final FieldDefinitionBuilder createFieldDefBuilder() {
        int i = f1455 + 65;
        f1458 = i % 128;
        if (i % 2 == 0) {
        }
        FieldDefinitionBuilder fieldDefinitionBuilderM1079 = bt.m1079();
        int i2 = f1455 + 81;
        f1458 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return fieldDefinitionBuilderM1079;
    }

    @Override // com.soomla.traceback.IAgent
    public final Field[] combineFields(Field[] fieldArr, Field[] fieldArr2) {
        int i = f1458 + 73;
        f1455 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                return bt.m1049(fieldArr, fieldArr2);
            default:
                Field[] fieldArrM1049 = bt.m1049(fieldArr, fieldArr2);
                Object obj = null;
                super.hashCode();
                return fieldArrM1049;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final long currentTimeInMilis() {
        int i = f1458 + 101;
        f1455 = i % 128;
        switch (i % 2 != 0 ? 'L' : '\b') {
            case '\b':
                return bt.m1070();
            default:
                long jM1070 = bt.m1070();
                Object obj = null;
                super.hashCode();
                return jM1070;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final JSONObject getLastTouch() {
        int i = f1455 + 43;
        f1458 = i % 128;
        if (i % 2 == 0) {
        }
        JSONObject jSONObjectM1230 = s.m1210().m1230();
        int i2 = f1455 + 1;
        f1458 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 21 : '?') {
            case 21:
                int i3 = 65 / 0;
            default:
                return jSONObjectM1230;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final String getQueryParameter(String str, String str2) {
        int i = f1458 + 119;
        f1455 = i % 128;
        if (i % 2 != 0) {
        }
        String strM1082 = bt.m1082(str, str2);
        int i2 = f1455 + 103;
        f1458 = i2 % 128;
        switch (i2 % 2 == 0 ? '4' : '$') {
            case '4':
                int i3 = 98 / 0;
            default:
                return strM1082;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final List<String> getAllUrlsFromHtml(String str, String str2) {
        List<String> listM1041;
        int i = f1458 + 57;
        f1455 = i % 128;
        switch (i % 2 != 0 ? 'N' : 'J') {
            case 'J':
                listM1041 = bt.m1041(str, str2);
                break;
            default:
                listM1041 = bt.m1041(str, str2);
                int i2 = 75 / 0;
                break;
        }
        int i3 = f1458 + 27;
        f1455 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        return listM1041;
    }

    @Override // com.soomla.traceback.IAgent
    public final int versionCompare(String str, String str2) {
        int i = f1458 + 107;
        f1455 = i % 128;
        if (i % 2 != 0) {
        }
        int iM1060 = bt.m1060(str, str2);
        int i2 = f1455 + 91;
        f1458 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return iM1060;
    }

    @Override // com.soomla.traceback.IAgent
    public final <T> ObjectField<T> createObjectField(Field field, Object obj) {
        int i = f1455 + 79;
        f1458 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                int i2 = 33 / 0;
                break;
        }
        return s.m1210().m1219(field, obj);
    }

    @Override // com.soomla.traceback.IAgent
    public final <T> ObjectField<T> getObjectField(Object obj, ObjectFieldChecker objectFieldChecker, FieldGetter fieldGetter, List<String> list, int i) {
        int i2 = f1458 + 97;
        f1455 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        ObjectField<T> objectField = getObjectField(obj, objectFieldChecker, fieldGetter, list, i, true);
        int i3 = f1458 + 123;
        f1455 = i3 % 128;
        switch (i3 % 2 != 0 ? '$' : '-') {
            case '$':
                Object obj2 = null;
                super.hashCode();
            default:
                return objectField;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final <T> ObjectField<T> getObjectField(Object obj, ObjectFieldChecker objectFieldChecker, FieldGetter fieldGetter, List<String> list, int i, boolean z) {
        int i2 = f1455 + 101;
        f1458 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        ObjectField<T> objectFieldM1215 = s.m1210().m1215(obj, objectFieldChecker, fieldGetter, list, i, z);
        int i3 = f1458 + 119;
        f1455 = i3 % 128;
        switch (i3 % 2 != 0 ? 'S' : (char) 7) {
            case 'S':
                Object obj2 = null;
                super.hashCode();
            default:
                return objectFieldM1215;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final boolean isViewVisible(View view) {
        boolean zM1046;
        int i = f1458 + 19;
        f1455 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                zM1046 = bt.m1046(view);
                break;
            default:
                zM1046 = bt.m1046(view);
                int i2 = 19 / 0;
                break;
        }
        int i3 = f1455 + 63;
        f1458 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                int i4 = 67 / 0;
            case 1:
                return zM1046;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final View.OnClickListener getOnClickListener(View view) {
        int i = f1455 + 35;
        f1458 = i % 128;
        if (i % 2 == 0) {
        }
        View.OnClickListener onClickListenerM1051 = bt.m1051(view);
        int i2 = f1455 + 55;
        f1458 = i2 % 128;
        switch (i2 % 2 == 0 ? 'U' : 'G') {
            default:
                int i3 = 51 / 0;
            case 'G':
                return onClickListenerM1051;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final View.OnTouchListener getOnTouchListener(View view) {
        int i = f1458 + 55;
        f1455 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                return bt.m1078(view);
            default:
                View.OnTouchListener onTouchListenerM1078 = bt.m1078(view);
                Object[] objArr = null;
                int length = objArr.length;
                return onTouchListenerM1078;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final void replaceOnClickListener(View view, View.OnClickListener onClickListener) {
        int i = f1458 + 97;
        f1455 = i % 128;
        if (i % 2 != 0) {
        }
        bt.m1068(view, onClickListener);
        int i2 = f1458 + 47;
        f1455 = i2 % 128;
        switch (i2 % 2 != 0 ? 'B' : '&') {
            case '&':
                break;
            default:
                int i3 = 85 / 0;
                break;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final void replaceOnTouchListener(View view, View.OnTouchListener onTouchListener) {
        int i = f1458 + 3;
        f1455 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                bt.m1077(view, onTouchListener);
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                bt.m1077(view, onTouchListener);
                break;
        }
        int i2 = f1455 + 33;
        f1458 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                int i3 = 89 / 0;
                break;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final void replaceOnMediaCompletionListener(View view, MediaPlayer.OnCompletionListener onCompletionListener) {
        int i = f1455 + 11;
        f1458 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                bt.m1056(view, onCompletionListener);
                break;
            default:
                bt.m1056(view, onCompletionListener);
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final void replaceOnMediaCompletionListener(MediaPlayer mediaPlayer, MediaPlayer.OnCompletionListener onCompletionListener) {
        int i = f1455 + 115;
        f1458 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                bt.m1043(mediaPlayer, onCompletionListener);
                break;
            default:
                bt.m1043(mediaPlayer, onCompletionListener);
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final void replaceOnMediaPreparedListener(View view, MediaPlayer.OnPreparedListener onPreparedListener) {
        int i = f1458 + 75;
        f1455 = i % 128;
        if (i % 2 != 0) {
        }
        bt.m1044(view, onPreparedListener);
        int i2 = f1458 + 59;
        f1455 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final boolean isProde() {
        boolean zM574;
        int i = f1458 + 107;
        f1455 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                zM574 = Prode.m574();
                break;
            default:
                zM574 = Prode.m574();
                int i2 = 66 / 0;
                break;
        }
        int i3 = f1458 + 55;
        f1455 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        return zM574;
    }

    @Override // com.soomla.traceback.IAgent
    public final void sendErrorForIntegration(String str, String str2, String str3, Throwable th) {
        Object[] objArr = null;
        int i = f1455 + 1;
        f1458 = i % 128;
        switch (i % 2 == 0 ? (char) 25 : '$') {
            case '$':
                sendErrorForIntegration(str, str2, str3, th, null);
                break;
            default:
                sendErrorForIntegration(str, str2, str3, th, null);
                int length = objArr.length;
                break;
        }
        int i2 = f1455 + 95;
        f1458 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final void sendErrorForIntegration(String str, String str2, String str3, Throwable th, JSONObject jSONObject) {
        int i = f1458 + 61;
        f1455 = i % 128;
        switch (i % 2 != 0 ? '4' : '1') {
            case '1':
                bo.m980(str, str2, str3, th, jSONObject);
                break;
            default:
                bo.m980(str, str2, str3, th, jSONObject);
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f1458 + 57;
        f1455 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final String getUtilsJs(String str, String str2, OnValueReceivedListener onValueReceivedListener) {
        int i = f1455 + 103;
        f1458 = i % 128;
        if (i % 2 == 0) {
        }
        String strM1220 = s.m1210().m1220(str, str2, onValueReceivedListener);
        int i2 = f1455 + 75;
        f1458 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                Object obj = null;
                super.hashCode();
            default:
                return strM1220;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final String getWebViewJs(String str, String str2, OnValueReceivedListener onValueReceivedListener) {
        String strM1224;
        int i = f1455 + 125;
        f1458 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 6) {
            case 6:
                strM1224 = s.m1210().m1224(str, str2, onValueReceivedListener);
                break;
            default:
                strM1224 = s.m1210().m1224(str, str2, onValueReceivedListener);
                Object obj = null;
                super.hashCode();
                break;
        }
        int i2 = f1455 + 69;
        f1458 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return strM1224;
    }

    @Override // com.soomla.traceback.IAgent
    public final JsContext createJsContext(String str) {
        int i = f1455 + 39;
        f1458 = i % 128;
        if (i % 2 == 0) {
        }
        JsContext jsContextM1214 = s.m1210().m1214(str);
        int i2 = f1455 + 85;
        f1458 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return jsContextM1214;
    }

    @Override // com.soomla.traceback.IAgent
    public final void removeImpExtraEnrtiesFromJson(JSONObject jSONObject) {
        int i = f1455 + 53;
        f1458 = i % 128;
        switch (i % 2 == 0 ? (char) 2 : '\t') {
            case 2:
                bt.m1069(jSONObject);
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                bt.m1069(jSONObject);
                break;
        }
        int i2 = f1455 + 75;
        f1458 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final JSONObject getImpExtra(JSONObject jSONObject) {
        int i = f1458 + 105;
        f1455 = i % 128;
        switch (i % 2 != 0 ? 'Y' : '?') {
            case 'Y':
                int i2 = 55 / 0;
                break;
        }
        return bt.m1054(jSONObject);
    }

    @Override // com.soomla.traceback.IAgent
    public final boolean hasImpExtra(JSONObject jSONObject) {
        int i = f1458 + 3;
        f1455 = i % 128;
        if (i % 2 != 0) {
        }
        boolean zM1047 = bt.m1047(jSONObject);
        int i2 = f1458 + 1;
        f1455 = i2 % 128;
        switch (i2 % 2 != 0 ? '\r' : '/') {
            default:
                Object obj = null;
                super.hashCode();
            case '/':
                return zM1047;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final Handler getConnectorHandler() {
        int i = f1458 + 23;
        f1455 = i % 128;
        if (i % 2 != 0) {
        }
        Handler handler = this.f1462;
        int i2 = f1455 + 53;
        f1458 = i2 % 128;
        switch (i2 % 2 == 0 ? 'I' : '/') {
            default:
                int i3 = 61 / 0;
            case '/':
                return handler;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final Handler getMainHandler() {
        Handler handler;
        int i = f1455 + 23;
        f1458 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                handler = this.f1461;
                break;
            default:
                handler = this.f1461;
                int i2 = 94 / 0;
                break;
        }
        int i3 = f1455 + 45;
        f1458 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 0:
                return handler;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final <T> T getObject(Class cls, Object obj, FieldDefinition fieldDefinition, T t) throws Exception {
        int i = f1455 + 47;
        f1458 = i % 128;
        if (i % 2 == 0) {
        }
        Field field = getField(cls, fieldDefinition);
        switch (field != null ? (char) 0 : (char) 1) {
            default:
                int i2 = f1455 + 75;
                f1458 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                t = (T) field.get(obj);
                int i3 = f1458 + 17;
                f1455 = i3 % 128;
                if (i3 % 2 != 0) {
                }
            case 1:
                return t;
        }
    }

    @Override // com.soomla.traceback.IAgent
    public final WebView getAdWebViewFromActivity(Activity activity, int i, String str) {
        int i2 = f1455 + 55;
        f1458 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        s.m1210();
        WebView webViewM1296 = v.m1296(activity, i, str);
        int i3 = f1455 + 29;
        f1458 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        return webViewM1296;
    }

    @Override // com.soomla.traceback.IAgent
    public final <E extends View> E getView(View view, Class<E> cls, boolean z) {
        E e;
        int i = f1455 + 115;
        f1458 = i % 128;
        switch (i % 2 == 0 ? '5' : '/') {
            case '5':
                s.m1210();
                e = (E) v.m1263(view, cls, z);
                Object obj = null;
                super.hashCode();
                break;
            default:
                s.m1210();
                e = (E) v.m1263(view, cls, z);
                break;
        }
        int i2 = f1458 + 47;
        f1455 = i2 % 128;
        switch (i2 % 2 != 0 ? '%' : '&') {
            default:
                int i3 = 74 / 0;
            case '&':
                return e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f A[PHI: r0
      0x003f: PHI (r0v24 int) = (r0v13 int), (r0v27 int) binds: [B:32:0x0086, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x0088 A[PHI: r0
      0x0088: PHI (r0v14 int) = (r0v13 int), (r0v27 int) binds: [B:32:0x0086, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x0094  */
    /* JADX WARN: Code duplicated, block: B:37:0x0098  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m1116(short s, byte b, int i, int i2, int i3) {
        boolean z;
        int i4;
        int i5;
        int i6;
        char c;
        int i7;
        short[] sArr = null;
        StringBuilder sb = new StringBuilder();
        int i8 = i3 + f1453;
        switch (i8 == -1 ? (char) 0 : (char) 1) {
            case 0:
                int i9 = f1458 + 31;
                f1455 = i9 % 128;
                if (i9 % 2 != 0) {
                }
                z = true;
                break;
            default:
                z = false;
                break;
        }
        if (z) {
            switch (f1454 != null ? (char) 0 : (char) 1) {
                case 0:
                    i4 = (byte) (f1454[f1456 + i2] + f1453);
                    break;
                default:
                    i4 = (short) (sArr[f1456 + i2] + f1453);
                    break;
            }
        } else {
            i4 = i8;
        }
        if (i4 > 0) {
            int i10 = f1458 + 43;
            f1455 = i10 % 128;
            if (i10 % 2 != 0) {
                i5 = ((i2 - i4) / 3) + f1456;
                if (!z) {
                    i6 = f1458 + 21;
                    f1455 = i6 % 128;
                    if (i6 % 2 != 0) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    switch (c) {
                        case 1:
                            i7 = 0;
                            break;
                        default:
                            i7 = 0;
                            break;
                    }
                } else {
                    i7 = 1;
                }
            } else {
                i5 = ((i2 + i4) - 2) + f1456;
                if (!z) {
                    i6 = f1458 + 21;
                    f1455 = i6 % 128;
                    if (i6 % 2 != 0) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    switch (c) {
                        case 1:
                            i7 = 0;
                            break;
                        default:
                            i7 = 0;
                            break;
                    }
                } else {
                    i7 = 1;
                }
            }
            int i11 = i5 + i7;
            char c2 = (char) (f1457 + i);
            sb.append(c2);
            int i12 = i11;
            int i13 = 1;
            while (i13 < i4) {
                switch (f1454 != null ? (char) 0 : (char) 1) {
                    case 0:
                        i12--;
                        c2 = (char) (c2 + (((byte) (f1454[i12] + s)) ^ b));
                        break;
                    default:
                        i12--;
                        c2 = (char) (c2 + (((short) (sArr[i12] + s)) ^ b));
                        break;
                }
                sb.append(c2);
                i13++;
                int i14 = f1455 + 45;
                f1458 = i14 % 128;
                if (i14 % 2 == 0) {
                }
            }
        }
        return sb.toString();
    }
}
