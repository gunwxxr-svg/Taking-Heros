package com.avocarrot.sdk.nativead.json2view;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Base64;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Locale;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.codehaus.jackson.JsonFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class DynamicProperty {

    @NonNull
    public NAME name;

    @NonNull
    public TYPE type;

    @Nullable
    private Object value;

    DynamicProperty(@NonNull JSONObject jsonObject) {
        try {
            this.name = NAME.valueOf(jsonObject.getString("name").toUpperCase(Locale.getDefault()).trim());
        } catch (Exception e) {
            this.name = NAME.NO_VALID;
        }
        try {
            this.type = TYPE.valueOf(jsonObject.getString("type").toUpperCase(Locale.getDefault()).trim());
        } catch (Exception e2) {
            this.type = TYPE.NO_VALID;
        }
        try {
            this.value = convertValue(jsonObject.get("value"));
        } catch (Exception e3) {
        }
    }

    @Nullable
    static Object getValueInt(@NonNull Class clazz, @NonNull String varName) {
        try {
            Field fieldRequested = clazz.getField(varName);
            if (fieldRequested != null) {
                return fieldRequested.get(clazz);
            }
        } catch (Exception e) {
        }
        return null;
    }

    private static int convertColor(@NonNull String color) {
        return color.startsWith("0x") ? (int) Long.parseLong(color.substring(2), 16) : Color.parseColor(color);
    }

    private static float convertDimenToPixel(@NonNull String dimen) {
        if (dimen.endsWith("dp")) {
            return DynamicHelper.dpToPx(Float.parseFloat(dimen.substring(0, dimen.length() - 2)));
        }
        if (dimen.endsWith("sp")) {
            return DynamicHelper.spToPx(Float.parseFloat(dimen.substring(0, dimen.length() - 2)));
        }
        if (dimen.endsWith("px")) {
            return Integer.parseInt(dimen.substring(0, dimen.length() - 2));
        }
        if (dimen.endsWith("%")) {
            return (int) ((Float.parseFloat(dimen.substring(0, dimen.length() - 1)) / 100.0f) * DynamicHelper.deviceWidth());
        }
        if ("match_parent".equalsIgnoreCase(dimen)) {
            return -1.0f;
        }
        if ("wrap_content".equalsIgnoreCase(dimen)) {
            return -2.0f;
        }
        return Integer.parseInt(dimen);
    }

    @Nullable
    private Object convertValue(@Nullable Object v) {
        if (v == null) {
            return null;
        }
        switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[this.type.ordinal()]) {
            case 1:
                return Integer.valueOf(Integer.parseInt(v.toString()));
            case 2:
                return Float.valueOf(Float.parseFloat(v.toString()));
            case 3:
                return Float.valueOf(convertDimenToPixel(v.toString()));
            case 4:
                return Integer.valueOf(convertColor(v.toString()));
            case 5:
                String value = v.toString();
                if ("t".equalsIgnoreCase(value)) {
                    return true;
                }
                if ("f".equalsIgnoreCase(value)) {
                    return false;
                }
                if ("true".equalsIgnoreCase(value)) {
                    return true;
                }
                if ("false".equalsIgnoreCase(value)) {
                    return false;
                }
                return Boolean.valueOf(Integer.parseInt(value) == 1);
            case 6:
                try {
                    InputStream stream = new ByteArrayInputStream(Base64.decode(v.toString(), 0));
                    return BitmapFactory.decodeStream(stream);
                } catch (Exception e) {
                    return null;
                }
            case 7:
                JSONObject drawableProperties = (JSONObject) v;
                GradientDrawable gd = new GradientDrawable();
                try {
                    gd.setColor(convertColor(drawableProperties.getString("COLOR")));
                    break;
                } catch (JSONException e2) {
                }
                if (drawableProperties.has("CORNER")) {
                    String cornerValues = null;
                    try {
                        cornerValues = drawableProperties.getString("CORNER");
                        break;
                    } catch (JSONException e3) {
                    }
                    if (!TextUtils.isEmpty(cornerValues)) {
                        if (cornerValues.contains("|")) {
                            float[] corners = new float[8];
                            Arrays.fill(corners, 0.0f);
                            String[] values = cornerValues.split("\\|");
                            int count = Math.min(values.length, corners.length);
                            for (int i = 0; i < count; i++) {
                                try {
                                    corners[i] = convertDimenToPixel(values[i]);
                                } catch (Exception e4) {
                                    corners[i] = 0.0f;
                                }
                            }
                            gd.setCornerRadii(corners);
                        } else {
                            try {
                                gd.setCornerRadius(convertDimenToPixel(cornerValues));
                            } catch (Exception e5) {
                                gd.setCornerRadius(0.0f);
                            }
                        }
                        break;
                    }
                    int strokeColor = 16777215;
                    int strokeSize = 0;
                    if (drawableProperties.has("STROKECOLOR")) {
                        try {
                            strokeColor = convertColor(drawableProperties.getString("STROKECOLOR"));
                            break;
                        } catch (JSONException e6) {
                        }
                    }
                    if (drawableProperties.has("STROKESIZE")) {
                        try {
                            strokeSize = (int) convertDimenToPixel(drawableProperties.getString("STROKESIZE"));
                        } catch (JSONException e7) {
                        }
                    }
                    gd.setStroke(strokeSize, strokeColor);
                    return gd;
                }
                return gd;
            default:
                return v;
        }
    }

    /* JADX INFO: renamed from: com.avocarrot.sdk.nativead.json2view.DynamicProperty$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE = null;

        static {
            Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/DynamicProperty$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.avocarrot")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/json2view/DynamicProperty$1;-><clinit>()V");
                safedk_DynamicProperty$1_clinit_e7e84cd052c859e982b8bab6321924ac();
                startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/json2view/DynamicProperty$1;-><clinit>()V");
            }
        }

        static void safedk_DynamicProperty$1_clinit_e7e84cd052c859e982b8bab6321924ac() {
            $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE = new int[TYPE.values().length];
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[TYPE.INTEGER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[TYPE.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[TYPE.DIMEN.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[TYPE.COLOR.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[TYPE.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[TYPE.BASE64.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[TYPE.DRAWABLE.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
        }
    }

    boolean isValid() {
        return this.value != null;
    }

    int getValueColor() {
        if (this.type == TYPE.COLOR) {
            return ((Integer) Integer.class.cast(this.value)).intValue();
        }
        return -1;
    }

    @NonNull
    String getValueString() {
        return this.value == null ? "" : (String) String.class.cast(this.value);
    }

    int getValueInt() {
        if (this.value instanceof Integer) {
            return ((Integer) Integer.class.cast(this.value)).intValue();
        }
        if (this.value instanceof Float) {
            return (int) getValueFloat();
        }
        return ((Integer) this.value).intValue();
    }

    float getValueFloat() {
        return ((Float) Float.class.cast(this.value)).floatValue();
    }

    @NonNull
    Boolean getValueBoolean() {
        if (this.value == null) {
            return false;
        }
        return (Boolean) Boolean.class.cast(this.value);
    }

    @Nullable
    Bitmap getValueBitmap() {
        return (Bitmap) this.value;
    }

    @NonNull
    Drawable getValueBitmapDrawable() {
        return new BitmapDrawable(Resources.getSystem(), getValueBitmap());
    }

    @Nullable
    Drawable getValueGradientDrawable() {
        return (Drawable) this.value;
    }

    @Nullable
    JSONObject getValueJSON() {
        return (JSONObject) JSONObject.class.cast(this.value);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    static final class TYPE {
        private static final /* synthetic */ TYPE[] $VALUES = null;
        public static final TYPE BASE64 = null;
        public static final TYPE BOOLEAN = null;
        public static final TYPE COLOR = null;
        public static final TYPE DIMEN = null;
        public static final TYPE DRAWABLE = null;
        public static final TYPE FLOAT = null;
        public static final TYPE INTEGER = null;
        public static final TYPE JSON = null;
        public static final TYPE NO_VALID = null;
        public static final TYPE REF = null;
        public static final TYPE STRING = null;

        static {
            Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/DynamicProperty$TYPE;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/json2view/DynamicProperty$TYPE;-><clinit>()V");
            safedk_DynamicProperty$TYPE_clinit_a2d2adca266f4de6d1d884ac67bafd95();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/json2view/DynamicProperty$TYPE;-><clinit>()V");
        }

        private TYPE(String str, int i) {
            super(str, i);
        }

        public static TYPE valueOf(String name) {
            return (TYPE) Enum.valueOf(TYPE.class, name);
        }

        public static TYPE[] values() {
            return (TYPE[]) $VALUES.clone();
        }

        static void safedk_DynamicProperty$TYPE_clinit_a2d2adca266f4de6d1d884ac67bafd95() {
            NO_VALID = new TYPE("NO_VALID", 0);
            STRING = new TYPE("STRING", 1);
            DIMEN = new TYPE("DIMEN", 2);
            INTEGER = new TYPE("INTEGER", 3);
            FLOAT = new TYPE("FLOAT", 4);
            COLOR = new TYPE("COLOR", 5);
            REF = new TYPE("REF", 6);
            BOOLEAN = new TYPE("BOOLEAN", 7);
            BASE64 = new TYPE("BASE64", 8);
            DRAWABLE = new TYPE("DRAWABLE", 9);
            JSON = new TYPE(JsonFactory.FORMAT_NAME_JSON, 10);
            $VALUES = new TYPE[]{NO_VALID, STRING, DIMEN, INTEGER, FLOAT, COLOR, REF, BOOLEAN, BASE64, DRAWABLE, JSON};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    static final class NAME {
        private static final /* synthetic */ NAME[] $VALUES = null;
        public static final NAME ADJUSTVIEWBOUNDS = null;
        public static final NAME BACKGROUND = null;
        public static final NAME CLICKABLE = null;
        public static final NAME DRAWABLEBOTTOM = null;
        public static final NAME DRAWABLELEFT = null;
        public static final NAME DRAWABLERIGHT = null;
        public static final NAME DRAWABLETOP = null;
        public static final NAME ELLIPSIZE = null;
        public static final NAME ENABLED = null;
        public static final NAME FUNCTION = null;
        public static final NAME GRAVITY = null;
        public static final NAME ID = null;
        public static final NAME LAYOUT_ABOVE = null;
        public static final NAME LAYOUT_ALIGNBASELINE = null;
        public static final NAME LAYOUT_ALIGNBOTTOM = null;
        public static final NAME LAYOUT_ALIGNEND = null;
        public static final NAME LAYOUT_ALIGNLEFT = null;
        public static final NAME LAYOUT_ALIGNPARENTBOTTOM = null;
        public static final NAME LAYOUT_ALIGNPARENTEND = null;
        public static final NAME LAYOUT_ALIGNPARENTLEFT = null;
        public static final NAME LAYOUT_ALIGNPARENTRIGHT = null;
        public static final NAME LAYOUT_ALIGNPARENTSTART = null;
        public static final NAME LAYOUT_ALIGNPARENTTOP = null;
        public static final NAME LAYOUT_ALIGNRIGHT = null;
        public static final NAME LAYOUT_ALIGNSTART = null;
        public static final NAME LAYOUT_ALIGNTOP = null;
        public static final NAME LAYOUT_ALIGNWITHPARENTIFMISSING = null;
        public static final NAME LAYOUT_BELOW = null;
        public static final NAME LAYOUT_CENTERHORIZONTAL = null;
        public static final NAME LAYOUT_CENTERINPARENT = null;
        public static final NAME LAYOUT_CENTERVERTICAL = null;
        public static final NAME LAYOUT_GRAVITY = null;
        public static final NAME LAYOUT_HEIGHT = null;
        public static final NAME LAYOUT_MARGIN = null;
        public static final NAME LAYOUT_MARGINBOTTOM = null;
        public static final NAME LAYOUT_MARGINLEFT = null;
        public static final NAME LAYOUT_MARGINRIGHT = null;
        public static final NAME LAYOUT_MARGINTOP = null;
        public static final NAME LAYOUT_TOENDOF = null;
        public static final NAME LAYOUT_TOLEFTOF = null;
        public static final NAME LAYOUT_TORIGHTOF = null;
        public static final NAME LAYOUT_TOSTARTOF = null;
        public static final NAME LAYOUT_WEIGHT = null;
        public static final NAME LAYOUT_WIDTH = null;
        public static final NAME MAXLINES = null;
        public static final NAME MINHEIGTH = null;
        public static final NAME MINWIDTH = null;
        public static final NAME NO_VALID = null;
        public static final NAME ORIENTATION = null;
        public static final NAME PADDING = null;
        public static final NAME PADDING_BOTTOM = null;
        public static final NAME PADDING_LEFT = null;
        public static final NAME PADDING_RIGHT = null;
        public static final NAME PADDING_TOP = null;
        public static final NAME SCALETYPE = null;
        public static final NAME SCALEX = null;
        public static final NAME SCALEY = null;
        public static final NAME SELECTED = null;
        public static final NAME SRC = null;
        public static final NAME SUM_WEIGHT = null;
        public static final NAME TAG = null;
        public static final NAME TEXT = null;
        public static final NAME TEXTCOLOR = null;
        public static final NAME TEXTSIZE = null;
        public static final NAME TEXTSTYLE = null;
        public static final NAME VISIBILITY = null;

        static {
            Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/DynamicProperty$NAME;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/json2view/DynamicProperty$NAME;-><clinit>()V");
            safedk_DynamicProperty$NAME_clinit_b26fed066de9c372874e225d9784779e();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/json2view/DynamicProperty$NAME;-><clinit>()V");
        }

        private NAME(String str, int i) {
            super(str, i);
        }

        public static NAME valueOf(String name) {
            return (NAME) Enum.valueOf(NAME.class, name);
        }

        public static NAME[] values() {
            return (NAME[]) $VALUES.clone();
        }

        static void safedk_DynamicProperty$NAME_clinit_b26fed066de9c372874e225d9784779e() {
            NO_VALID = new NAME("NO_VALID", 0);
            ID = new NAME(SchemaSymbols.ATTVAL_ID, 1);
            LAYOUT_WIDTH = new NAME("LAYOUT_WIDTH", 2);
            LAYOUT_HEIGHT = new NAME("LAYOUT_HEIGHT", 3);
            PADDING_LEFT = new NAME("PADDING_LEFT", 4);
            PADDING_RIGHT = new NAME("PADDING_RIGHT", 5);
            PADDING_TOP = new NAME("PADDING_TOP", 6);
            PADDING_BOTTOM = new NAME("PADDING_BOTTOM", 7);
            PADDING = new NAME("PADDING", 8);
            LAYOUT_MARGINLEFT = new NAME("LAYOUT_MARGINLEFT", 9);
            LAYOUT_MARGINRIGHT = new NAME("LAYOUT_MARGINRIGHT", 10);
            LAYOUT_MARGINTOP = new NAME("LAYOUT_MARGINTOP", 11);
            LAYOUT_MARGINBOTTOM = new NAME("LAYOUT_MARGINBOTTOM", 12);
            LAYOUT_MARGIN = new NAME("LAYOUT_MARGIN", 13);
            BACKGROUND = new NAME("BACKGROUND", 14);
            ENABLED = new NAME("ENABLED", 15);
            SELECTED = new NAME("SELECTED", 16);
            CLICKABLE = new NAME("CLICKABLE", 17);
            SCALEX = new NAME("SCALEX", 18);
            SCALEY = new NAME("SCALEY", 19);
            MINWIDTH = new NAME("MINWIDTH", 20);
            MINHEIGTH = new NAME("MINHEIGTH", 21);
            VISIBILITY = new NAME("VISIBILITY", 22);
            TEXT = new NAME("TEXT", 23);
            TEXTCOLOR = new NAME("TEXTCOLOR", 24);
            TEXTSIZE = new NAME("TEXTSIZE", 25);
            TEXTSTYLE = new NAME("TEXTSTYLE", 26);
            ELLIPSIZE = new NAME("ELLIPSIZE", 27);
            MAXLINES = new NAME("MAXLINES", 28);
            GRAVITY = new NAME("GRAVITY", 29);
            DRAWABLETOP = new NAME("DRAWABLETOP", 30);
            DRAWABLEBOTTOM = new NAME("DRAWABLEBOTTOM", 31);
            DRAWABLELEFT = new NAME("DRAWABLELEFT", 32);
            DRAWABLERIGHT = new NAME("DRAWABLERIGHT", 33);
            SRC = new NAME("SRC", 34);
            SCALETYPE = new NAME("SCALETYPE", 35);
            ADJUSTVIEWBOUNDS = new NAME("ADJUSTVIEWBOUNDS", 36);
            LAYOUT_ABOVE = new NAME("LAYOUT_ABOVE", 37);
            LAYOUT_ALIGNBASELINE = new NAME("LAYOUT_ALIGNBASELINE", 38);
            LAYOUT_ALIGNBOTTOM = new NAME("LAYOUT_ALIGNBOTTOM", 39);
            LAYOUT_ALIGNEND = new NAME("LAYOUT_ALIGNEND", 40);
            LAYOUT_ALIGNLEFT = new NAME("LAYOUT_ALIGNLEFT", 41);
            LAYOUT_ALIGNPARENTBOTTOM = new NAME("LAYOUT_ALIGNPARENTBOTTOM", 42);
            LAYOUT_ALIGNPARENTEND = new NAME("LAYOUT_ALIGNPARENTEND", 43);
            LAYOUT_ALIGNPARENTLEFT = new NAME("LAYOUT_ALIGNPARENTLEFT", 44);
            LAYOUT_ALIGNPARENTRIGHT = new NAME("LAYOUT_ALIGNPARENTRIGHT", 45);
            LAYOUT_ALIGNPARENTSTART = new NAME("LAYOUT_ALIGNPARENTSTART", 46);
            LAYOUT_ALIGNPARENTTOP = new NAME("LAYOUT_ALIGNPARENTTOP", 47);
            LAYOUT_ALIGNRIGHT = new NAME("LAYOUT_ALIGNRIGHT", 48);
            LAYOUT_ALIGNSTART = new NAME("LAYOUT_ALIGNSTART", 49);
            LAYOUT_ALIGNTOP = new NAME("LAYOUT_ALIGNTOP", 50);
            LAYOUT_ALIGNWITHPARENTIFMISSING = new NAME("LAYOUT_ALIGNWITHPARENTIFMISSING", 51);
            LAYOUT_BELOW = new NAME("LAYOUT_BELOW", 52);
            LAYOUT_CENTERHORIZONTAL = new NAME("LAYOUT_CENTERHORIZONTAL", 53);
            LAYOUT_CENTERINPARENT = new NAME("LAYOUT_CENTERINPARENT", 54);
            LAYOUT_CENTERVERTICAL = new NAME("LAYOUT_CENTERVERTICAL", 55);
            LAYOUT_TOENDOF = new NAME("LAYOUT_TOENDOF", 56);
            LAYOUT_TOLEFTOF = new NAME("LAYOUT_TOLEFTOF", 57);
            LAYOUT_TORIGHTOF = new NAME("LAYOUT_TORIGHTOF", 58);
            LAYOUT_TOSTARTOF = new NAME("LAYOUT_TOSTARTOF", 59);
            LAYOUT_GRAVITY = new NAME("LAYOUT_GRAVITY", 60);
            LAYOUT_WEIGHT = new NAME("LAYOUT_WEIGHT", 61);
            SUM_WEIGHT = new NAME("SUM_WEIGHT", 62);
            ORIENTATION = new NAME("ORIENTATION", 63);
            TAG = new NAME("TAG", 64);
            FUNCTION = new NAME("FUNCTION", 65);
            $VALUES = new NAME[]{NO_VALID, ID, LAYOUT_WIDTH, LAYOUT_HEIGHT, PADDING_LEFT, PADDING_RIGHT, PADDING_TOP, PADDING_BOTTOM, PADDING, LAYOUT_MARGINLEFT, LAYOUT_MARGINRIGHT, LAYOUT_MARGINTOP, LAYOUT_MARGINBOTTOM, LAYOUT_MARGIN, BACKGROUND, ENABLED, SELECTED, CLICKABLE, SCALEX, SCALEY, MINWIDTH, MINHEIGTH, VISIBILITY, TEXT, TEXTCOLOR, TEXTSIZE, TEXTSTYLE, ELLIPSIZE, MAXLINES, GRAVITY, DRAWABLETOP, DRAWABLEBOTTOM, DRAWABLELEFT, DRAWABLERIGHT, SRC, SCALETYPE, ADJUSTVIEWBOUNDS, LAYOUT_ABOVE, LAYOUT_ALIGNBASELINE, LAYOUT_ALIGNBOTTOM, LAYOUT_ALIGNEND, LAYOUT_ALIGNLEFT, LAYOUT_ALIGNPARENTBOTTOM, LAYOUT_ALIGNPARENTEND, LAYOUT_ALIGNPARENTLEFT, LAYOUT_ALIGNPARENTRIGHT, LAYOUT_ALIGNPARENTSTART, LAYOUT_ALIGNPARENTTOP, LAYOUT_ALIGNRIGHT, LAYOUT_ALIGNSTART, LAYOUT_ALIGNTOP, LAYOUT_ALIGNWITHPARENTIFMISSING, LAYOUT_BELOW, LAYOUT_CENTERHORIZONTAL, LAYOUT_CENTERINPARENT, LAYOUT_CENTERVERTICAL, LAYOUT_TOENDOF, LAYOUT_TOLEFTOF, LAYOUT_TORIGHTOF, LAYOUT_TOSTARTOF, LAYOUT_GRAVITY, LAYOUT_WEIGHT, SUM_WEIGHT, ORIENTATION, TAG, FUNCTION};
        }
    }
}
