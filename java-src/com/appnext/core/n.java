package com.appnext.core;

import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class n {
    private static int mi;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/n;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/core/n;-><clinit>()V");
            safedk_n_clinit_5646dc4b985ccd0ffee26e23160f8c00();
            startTimeStats.stopMeasure("Lcom/appnext/core/n;-><clinit>()V");
        }
    }

    static void safedk_n_clinit_5646dc4b985ccd0ffee26e23160f8c00() {
        mi = 2;
    }

    public static void h(int i) {
        if (i >= 0 && i <= 2) {
            mi = i;
        }
    }

    public static int dh() {
        return mi;
    }

    public static Object a(Class<?> cls, JSONObject jSONObject) {
        Field[] declaredFields;
        try {
            Object objNewInstance = cls.newInstance();
            if (mi == 0) {
                declaredFields = cls.getFields();
            } else {
                declaredFields = cls.getDeclaredFields();
            }
            for (Field field : declaredFields) {
                if (mi == 2 && Modifier.isPrivate(field.getModifiers())) {
                    field.setAccessible(true);
                }
                try {
                    if (jSONObject.has(field.getName())) {
                        String simpleName = field.getType().getSimpleName();
                        if (simpleName.equalsIgnoreCase(SchemaSymbols.ATTVAL_BOOLEAN)) {
                            field.setBoolean(objNewInstance, jSONObject.getBoolean(field.getName()));
                        } else if (simpleName.equalsIgnoreCase(SchemaSymbols.ATTVAL_INT)) {
                            field.setInt(objNewInstance, jSONObject.getInt(field.getName()));
                        } else if (simpleName.equalsIgnoreCase(SchemaSymbols.ATTVAL_DOUBLE)) {
                            field.setDouble(objNewInstance, jSONObject.getDouble(field.getName()));
                        } else if (simpleName.equalsIgnoreCase(SchemaSymbols.ATTVAL_FLOAT)) {
                            field.setFloat(objNewInstance, (float) jSONObject.getDouble(field.getName()));
                        } else if (simpleName.equalsIgnoreCase(SchemaSymbols.ATTVAL_STRING)) {
                            field.set(objNewInstance, jSONObject.getString(field.getName()));
                        } else if (field.getType().isArray()) {
                            field.set(objNewInstance, Array.newInstance(field.getType().getComponentType(), jSONObject.getJSONArray(field.getName()).length()));
                            a(field.get(objNewInstance), jSONObject.getJSONArray(field.getName()));
                        } else {
                            field.set(objNewInstance, a(field.getType(), jSONObject.getJSONObject(field.getName())));
                        }
                    }
                } catch (IllegalAccessException e) {
                } catch (IllegalArgumentException e2) {
                } catch (Throwable th) {
                }
                if (mi == 2 && Modifier.isPrivate(field.getModifiers())) {
                    field.setAccessible(false);
                }
            }
            return objNewInstance;
        } catch (IllegalAccessException e3) {
            return null;
        } catch (InstantiationException e4) {
            return null;
        }
    }

    public static void a(Object obj, JSONArray jSONArray) throws IllegalAccessException, JSONException, IllegalArgumentException, NegativeArraySizeException {
        Class<?> cls = obj.getClass();
        String simpleName = cls.getComponentType().getSimpleName();
        for (int i = 0; i < jSONArray.length(); i++) {
            if (cls.getComponentType().isArray()) {
                Array.set(obj, i, Array.newInstance(cls.getComponentType().getComponentType(), jSONArray.getJSONArray(i).length()));
                a(Array.get(obj, i), jSONArray.getJSONArray(i));
            } else if (!cls.getComponentType().isPrimitive() && !simpleName.equalsIgnoreCase(SchemaSymbols.ATTVAL_STRING)) {
                Array.set(obj, i, a(cls.getComponentType(), jSONArray.getJSONObject(i)));
            } else {
                Array.set(obj, i, jSONArray.get(i));
            }
        }
    }

    public static JSONObject b(Object obj) {
        Field[] declaredFields;
        JSONObject jSONObject = new JSONObject();
        Class<?> cls = obj.getClass();
        if (mi == 0) {
            declaredFields = cls.getFields();
        } else {
            declaredFields = cls.getDeclaredFields();
        }
        for (Field field : declaredFields) {
            if (mi == 2 && Modifier.isPrivate(field.getModifiers())) {
                field.setAccessible(true);
            }
            try {
                String name = field.getName();
                String simpleName = field.getType().getSimpleName();
                if (field.get(obj) != null) {
                    if (simpleName.equalsIgnoreCase(SchemaSymbols.ATTVAL_BOOLEAN)) {
                        jSONObject.put(name, field.getBoolean(obj));
                    } else if (simpleName.equalsIgnoreCase(SchemaSymbols.ATTVAL_INT)) {
                        jSONObject.put(name, field.getInt(obj));
                    } else if (simpleName.equalsIgnoreCase(SchemaSymbols.ATTVAL_DOUBLE)) {
                        jSONObject.put(name, field.getDouble(obj));
                    } else if (simpleName.equalsIgnoreCase(SchemaSymbols.ATTVAL_FLOAT)) {
                        jSONObject.put(name, field.getFloat(obj));
                    } else if (simpleName.equalsIgnoreCase(SchemaSymbols.ATTVAL_LONG)) {
                        jSONObject.put(name, field.getLong(obj));
                    } else if (simpleName.equalsIgnoreCase(SchemaSymbols.ATTVAL_STRING)) {
                        jSONObject.put(name, (String) field.get(obj));
                    } else if (simpleName.endsWith(Constants.RequestParameters.RIGHT_BRACKETS)) {
                        jSONObject.put(name, c(field.get(obj)));
                    } else {
                        jSONObject.put(name, b(field.get(obj)));
                    }
                }
            } catch (IllegalAccessException e) {
            } catch (IllegalArgumentException e2) {
            } catch (Throwable th) {
            }
            if (mi == 2 && Modifier.isPrivate(field.getModifiers())) {
                field.setAccessible(false);
            }
        }
        return jSONObject;
    }

    public static JSONArray c(Object obj) throws JSONException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < Array.getLength(obj); i++) {
            if (Array.get(obj, i).getClass().isArray()) {
                jSONArray.put(i, c(Array.get(obj, i)));
            } else {
                jSONArray.put(i, Array.get(obj, i));
            }
        }
        return jSONArray;
    }
}
