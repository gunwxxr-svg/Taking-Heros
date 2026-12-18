package com.applovin.impl.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ek {
    private static SharedPreferences b;
    private final AppLovinSdkImpl a;
    private final SharedPreferences c;

    ek(AppLovinSdkImpl appLovinSdkImpl) {
        this.a = appLovinSdkImpl;
        this.c = appLovinSdkImpl.getApplicationContext().getSharedPreferences("com.applovin.sdk.preferences." + appLovinSdkImpl.getSdkKey(), 0);
    }

    private static SharedPreferences a(Context context) {
        if (b == null) {
            b = context.getSharedPreferences("com.applovin.sdk.shared", 0);
        }
        return b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [T] */
    private static <T> T a(String str, T t, Class cls, SharedPreferences sharedPreferences, AppLovinSdkImpl appLovinSdkImpl) {
        Object stringSet;
        try {
            if (!sharedPreferences.contains(str)) {
                return t;
            }
            if (Boolean.class.equals(cls)) {
                stringSet = t != 0 ? Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) t).booleanValue())) : Boolean.valueOf(sharedPreferences.getBoolean(str, false));
            } else if (Float.class.equals(cls)) {
                stringSet = t != 0 ? Float.valueOf(sharedPreferences.getFloat(str, ((Float) t).floatValue())) : Float.valueOf(sharedPreferences.getFloat(str, 0.0f));
            } else if (Integer.class.equals(cls)) {
                stringSet = t != 0 ? Integer.valueOf(sharedPreferences.getInt(str, ((Integer) t).intValue())) : Integer.valueOf(sharedPreferences.getInt(str, 0));
            } else if (Long.class.equals(cls)) {
                stringSet = t != 0 ? Long.valueOf(sharedPreferences.getLong(str, ((Long) t).longValue())) : Long.valueOf(sharedPreferences.getLong(str, 0L));
            } else if (String.class.equals(cls)) {
                stringSet = sharedPreferences.getString(str, (String) t);
            } else if (!Set.class.isAssignableFrom(cls)) {
                stringSet = t;
            } else if (ae.b()) {
                stringSet = sharedPreferences.getStringSet(str, (Set) t);
            } else {
                if (appLovinSdkImpl != null) {
                    appLovinSdkImpl.getLogger().e("SharedPreferencesManager", "Attempting to get string set on older Android version for key: " + str);
                }
                stringSet = t;
            }
            if (stringSet == null) {
                return t;
            }
            t = (T) cls.cast(stringSet);
            return t;
        } catch (Throwable th) {
            if (appLovinSdkImpl == null) {
                return (T) t;
            }
            appLovinSdkImpl.getLogger().e("SharedPreferencesManager", "Error getting value for key: " + str, th);
            return (T) t;
        }
    }

    private static void a(SharedPreferences.Editor editor, AppLovinSdkImpl appLovinSdkImpl) {
        if (appLovinSdkImpl == null || !((Boolean) appLovinSdkImpl.get(ee.dg)).booleanValue()) {
            editor.commit();
        } else {
            editor.apply();
        }
    }

    static <T> void a(ej<T> ejVar, T t, Context context) {
        a(ejVar.a(), t, a(context), (AppLovinSdkImpl) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void a(String str, T t, SharedPreferences sharedPreferences, AppLovinSdkImpl appLovinSdkImpl) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        boolean z = true;
        if (t instanceof Boolean) {
            editorEdit.putBoolean(str, ((Boolean) t).booleanValue());
        } else if (t instanceof Float) {
            editorEdit.putFloat(str, ((Float) t).floatValue());
        } else if (t instanceof Integer) {
            editorEdit.putInt(str, ((Integer) t).intValue());
        } else if (t instanceof Long) {
            editorEdit.putLong(str, ((Long) t).longValue());
        } else if (t instanceof String) {
            editorEdit.putString(str, (String) t);
        } else if (!(t instanceof Set)) {
            if (appLovinSdkImpl != null) {
                appLovinSdkImpl.getLogger().e("SharedPreferencesManager", "Unable to put default value of invalid type: " + t);
            }
            z = false;
        } else if (ae.b()) {
            editorEdit.putStringSet(str, (Set) t);
        } else {
            if (appLovinSdkImpl != null) {
                appLovinSdkImpl.getLogger().e("SharedPreferencesManager", "Attempting to put string set on older Android version for key: " + str + " and value: " + t);
            }
            z = false;
        }
        if (z) {
            a(editorEdit, appLovinSdkImpl);
        }
    }

    static <T> T b(ej<T> ejVar, T t, Context context) {
        return (T) a(ejVar.a(), t, ejVar.b(), a(context), null);
    }

    <T> T a(String str, T t, Class cls, SharedPreferences sharedPreferences) {
        return (T) a(str, t, cls, sharedPreferences, this.a);
    }

    void a(SharedPreferences sharedPreferences) {
        a(sharedPreferences.edit().clear(), this.a);
    }

    <T> void a(ej<T> ejVar) {
        a(this.c.edit().remove(ejVar.a()), this.a);
    }

    <T> void a(ej<T> ejVar, T t) {
        a(ejVar, t, this.c);
    }

    <T> void a(ej<T> ejVar, T t, SharedPreferences sharedPreferences) {
        a(ejVar.a(), t, sharedPreferences);
    }

    <T> void a(String str, T t, SharedPreferences sharedPreferences) {
        a(str, t, sharedPreferences, this.a);
    }

    <T> T b(ej<T> ejVar, T t) {
        return (T) b(ejVar, t, this.c);
    }

    <T> T b(ej<T> ejVar, T t, SharedPreferences sharedPreferences) {
        return (T) a(ejVar.a(), t, ejVar.b(), sharedPreferences);
    }
}
