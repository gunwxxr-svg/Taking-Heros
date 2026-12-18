package com.hyprmx.android.sdk.api.data;

import com.hyprmx.android.sdk.utility.Utils;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Requirement {
    private static final String FIELD_FEATURE = "Feature";
    private static final String FIELD_NAME = "Name";
    private static final String FIELD_PACKAGE = "Package";
    private static final String FIELD_TITLE = "Title";
    private static final String FIELD_TYPE = "Type";
    private static final String FIELD_VALUES = "Values";
    private static final String FIELD_VERSION = "Version";
    public final String feature;
    public final String hint;
    public final Integer max;
    public final Integer min;
    public final String name;
    public final String thePackage;
    public final String title;
    public final Type type;
    public final List<Value> values;
    public final double version;

    public static Requirement fromJson(String jsonString) throws JSONException {
        Integer num;
        Integer num2;
        String str;
        JSONObject jSONObject = new JSONObject(jsonString);
        String strOptString = Utils.optString(jSONObject, "Name");
        String strOptString2 = Utils.optString(jSONObject, FIELD_TITLE);
        Type typeValueOf = Type.valueOf(Utils.optString(jSONObject, FIELD_TYPE));
        String strOptString3 = Utils.optString(jSONObject, FIELD_PACKAGE);
        String strOptString4 = Utils.optString(jSONObject, FIELD_FEATURE);
        double dOptDouble = jSONObject.optDouble(FIELD_VERSION);
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(FIELD_VALUES);
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(Value.fromJson(jSONArrayOptJSONArray.get(i).toString()));
            }
        }
        if (typeValueOf == Type.Date && strOptString != null && strOptString.equals("dob") && strOptString2 != null && strOptString2.equals("Birthdate")) {
            typeValueOf = Type.NaturalNumber;
            strOptString = IronSourceSegment.AGE;
            strOptString2 = "Age";
            str = "Enter your age";
            num = 117;
            num2 = 1;
        } else {
            num = null;
            num2 = null;
            str = null;
        }
        return new Requirement(strOptString, strOptString2, strOptString3, strOptString4, typeValueOf, dOptDouble, arrayList, str, num2, num);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class Type {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type Date = null;
        public static final Type NaturalNumber = null;
        public static final Type SingleSelectSet = null;

        static {
            Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/api/data/Requirement$Type;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/api/data/Requirement$Type;-><clinit>()V");
            safedk_Requirement$Type_clinit_dd2674c9401c1096b3429283c9a50543();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/api/data/Requirement$Type;-><clinit>()V");
        }

        private Type(String str, int i) {
            super(str, i);
        }

        public static Type valueOf(String name) {
            return (Type) Enum.valueOf(Type.class, name);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static void safedk_Requirement$Type_clinit_dd2674c9401c1096b3429283c9a50543() {
            Date = new Type("Date", 0);
            SingleSelectSet = new Type("SingleSelectSet", 1);
            NaturalNumber = new Type("NaturalNumber", 2);
            $VALUES = new Type[]{Date, SingleSelectSet, NaturalNumber};
        }
    }

    public Requirement(String name, String title, String thePackage, String feature, Type type, double version, List<Value> valueList, String hint, Integer min, Integer max) {
        this.name = name;
        this.title = title;
        this.thePackage = thePackage;
        this.feature = feature;
        this.type = type;
        this.version = version;
        this.values = valueList;
        this.hint = hint;
        this.min = min;
        this.max = max;
    }
}
