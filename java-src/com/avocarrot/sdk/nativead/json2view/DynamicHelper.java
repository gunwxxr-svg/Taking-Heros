package com.avocarrot.sdk.nativead.json2view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class DynamicHelper {
    private DynamicHelper() {
    }

    @NonNull
    public static String applyStyleProperties(@NonNull View view, @NonNull List<DynamicProperty> properties) {
        String id = "";
        for (DynamicProperty dynProp : properties) {
            switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[dynProp.name.ordinal()]) {
                case 1:
                    id = dynProp.getValueString();
                    break;
                case 2:
                    applyBackground(view, dynProp);
                    break;
                case 3:
                    applyText(view, dynProp);
                    break;
                case 4:
                    applyTextColor(view, dynProp);
                    break;
                case 5:
                    applyTextSize(view, dynProp);
                    break;
                case 6:
                    applyTextStyle(view, dynProp);
                    break;
                case 7:
                    applyPadding(view, dynProp);
                    break;
                case 8:
                    applyPadding(view, dynProp, 0);
                    break;
                case 9:
                    applyPadding(view, dynProp, 1);
                    break;
                case 10:
                    applyPadding(view, dynProp, 2);
                    break;
                case 11:
                    applyPadding(view, dynProp, 3);
                    break;
                case 12:
                    applyMinWidth(view, dynProp);
                    break;
                case 13:
                    applyMinHeight(view, dynProp);
                    break;
                case 14:
                    applyEllipsize(view, dynProp);
                    break;
                case 15:
                    applyMaxLines(view, dynProp);
                    break;
                case 16:
                    applyOrientation(view, dynProp);
                    break;
                case 17:
                    applyWeightSum(view, dynProp);
                    break;
                case 18:
                    applyGravity(view, dynProp);
                    break;
                case 19:
                    applySrc(view, dynProp);
                    break;
                case 20:
                    applyScaleType(view, dynProp);
                    break;
                case 21:
                    applyAdjustBounds(view, dynProp);
                    break;
                case 22:
                    applyCompoundDrawable(view, dynProp, 0);
                    break;
                case 23:
                    applyCompoundDrawable(view, dynProp, 1);
                    break;
                case 24:
                    applyCompoundDrawable(view, dynProp, 2);
                    break;
                case 25:
                    applyCompoundDrawable(view, dynProp, 3);
                    break;
                case 26:
                    applyEnabled(view, dynProp);
                    break;
                case 27:
                    applySelected(view, dynProp);
                    break;
                case 28:
                    applyClickable(view, dynProp);
                    break;
                case 29:
                    applyScaleX(view, dynProp);
                    break;
                case 30:
                    applyScaleY(view, dynProp);
                    break;
                case 31:
                    applyTag(view, dynProp);
                    break;
                case 32:
                    applyFunction(view, dynProp);
                    break;
                case 33:
                    applyVisibility(view, dynProp);
                    break;
            }
        }
        return id;
    }

    public static void applyLayoutProperties(@NonNull View view, @NonNull List<DynamicProperty> properties, @NonNull HashMap<String, Integer> ids, @NonNull ViewGroup viewGroup) {
        Object value;
        ViewGroup.LayoutParams params = createLayoutParams(viewGroup);
        for (DynamicProperty dynProp : properties) {
            switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[dynProp.name.ordinal()]) {
                case 34:
                    params.height = dynProp.getValueInt();
                    break;
                case 35:
                    params.width = dynProp.getValueInt();
                    break;
                case 36:
                    if (params instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams p = (ViewGroup.MarginLayoutParams) params;
                        int valueInt = dynProp.getValueInt();
                        p.rightMargin = valueInt;
                        p.leftMargin = valueInt;
                        p.topMargin = valueInt;
                        p.bottomMargin = valueInt;
                    }
                    break;
                case 37:
                    if (params instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) params).leftMargin = dynProp.getValueInt();
                    }
                    break;
                case 38:
                    if (params instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) params).topMargin = dynProp.getValueInt();
                    }
                    break;
                case 39:
                    if (params instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) params).rightMargin = dynProp.getValueInt();
                    }
                    break;
                case 40:
                    if (params instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) params).bottomMargin = dynProp.getValueInt();
                    }
                    break;
                case 41:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).addRule(2, ids.get(dynProp.getValueString()).intValue());
                    }
                    break;
                case 42:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).addRule(3, ids.get(dynProp.getValueString()).intValue());
                    }
                    break;
                case 43:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).addRule(0, ids.get(dynProp.getValueString()).intValue());
                    }
                    break;
                case 44:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).addRule(1, ids.get(dynProp.getValueString()).intValue());
                    }
                    break;
                case 45:
                    if ((params instanceof RelativeLayout.LayoutParams) && Build.VERSION.SDK_INT >= 17) {
                        ((RelativeLayout.LayoutParams) params).addRule(16, ids.get(dynProp.getValueString()).intValue());
                    }
                    break;
                case 46:
                    if ((params instanceof RelativeLayout.LayoutParams) && Build.VERSION.SDK_INT >= 17) {
                        ((RelativeLayout.LayoutParams) params).addRule(17, ids.get(dynProp.getValueString()).intValue());
                    }
                    break;
                case 47:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).addRule(4, ids.get(dynProp.getValueString()).intValue());
                    }
                    break;
                case 48:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).addRule(5, ids.get(dynProp.getValueString()).intValue());
                    }
                    break;
                case 49:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).addRule(6, ids.get(dynProp.getValueString()).intValue());
                    }
                    break;
                case 50:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).addRule(7, ids.get(dynProp.getValueString()).intValue());
                    }
                    break;
                case 51:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).addRule(8, ids.get(dynProp.getValueString()).intValue());
                    }
                    break;
                case 52:
                    if ((params instanceof RelativeLayout.LayoutParams) && Build.VERSION.SDK_INT >= 17) {
                        ((RelativeLayout.LayoutParams) params).addRule(18, ids.get(dynProp.getValueString()).intValue());
                    }
                    break;
                case 53:
                    if ((params instanceof RelativeLayout.LayoutParams) && Build.VERSION.SDK_INT >= 17) {
                        ((RelativeLayout.LayoutParams) params).addRule(19, ids.get(dynProp.getValueString()).intValue());
                    }
                    break;
                case 54:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).alignWithParent = dynProp.getValueBoolean().booleanValue();
                    }
                    break;
                case 55:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).addRule(10);
                    }
                    break;
                case 56:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).addRule(12);
                    }
                    break;
                case 57:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).addRule(9);
                    }
                    break;
                case 58:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).addRule(11);
                    }
                    break;
                case 59:
                    if ((params instanceof RelativeLayout.LayoutParams) && Build.VERSION.SDK_INT >= 17) {
                        ((RelativeLayout.LayoutParams) params).addRule(20);
                    }
                    break;
                case 60:
                    if ((params instanceof RelativeLayout.LayoutParams) && Build.VERSION.SDK_INT >= 17) {
                        ((RelativeLayout.LayoutParams) params).addRule(21);
                    }
                    break;
                case 61:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).addRule(14);
                    }
                    break;
                case 62:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).addRule(15);
                    }
                    break;
                case 63:
                    if (params instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) params).addRule(13);
                    }
                    break;
                case 64:
                    switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[dynProp.type.ordinal()]) {
                        case 1:
                            if (params instanceof LinearLayout.LayoutParams) {
                                ((LinearLayout.LayoutParams) params).gravity = dynProp.getValueInt();
                            }
                            break;
                        case 2:
                            if ((params instanceof LinearLayout.LayoutParams) && (value = DynamicProperty.getValueInt(Gravity.class, dynProp.getValueString().toUpperCase(Locale.getDefault()))) != null) {
                                ((LinearLayout.LayoutParams) params).gravity = ((Integer) value).intValue();
                            }
                            break;
                    }
                    break;
                case 65:
                    switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[dynProp.type.ordinal()]) {
                        case 3:
                            if (params instanceof LinearLayout.LayoutParams) {
                                ((LinearLayout.LayoutParams) params).weight = dynProp.getValueFloat();
                            }
                            break;
                    }
                    break;
            }
        }
        view.setLayoutParams(params);
    }

    /* JADX INFO: renamed from: com.avocarrot.sdk.nativead.json2view.DynamicHelper$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME = null;
        static final /* synthetic */ int[] $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE = null;

        static {
            Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/DynamicHelper$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.avocarrot")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/json2view/DynamicHelper$1;-><clinit>()V");
                safedk_DynamicHelper$1_clinit_a489334bd3990beb342743a5dc132aeb();
                startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/json2view/DynamicHelper$1;-><clinit>()V");
            }
        }

        static void safedk_DynamicHelper$1_clinit_a489334bd3990beb342743a5dc132aeb() {
            $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE = new int[DynamicProperty.TYPE.values().length];
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[DynamicProperty.TYPE.INTEGER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[DynamicProperty.TYPE.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[DynamicProperty.TYPE.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[DynamicProperty.TYPE.COLOR.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[DynamicProperty.TYPE.REF.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[DynamicProperty.TYPE.BASE64.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[DynamicProperty.TYPE.DRAWABLE.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[DynamicProperty.TYPE.DIMEN.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[DynamicProperty.TYPE.BOOLEAN.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME = new int[DynamicProperty.NAME.values().length];
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.ID.ordinal()] = 1;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.BACKGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.TEXTCOLOR.ordinal()] = 4;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.TEXTSIZE.ordinal()] = 5;
            } catch (NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.TEXTSTYLE.ordinal()] = 6;
            } catch (NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.PADDING.ordinal()] = 7;
            } catch (NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.PADDING_LEFT.ordinal()] = 8;
            } catch (NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.PADDING_TOP.ordinal()] = 9;
            } catch (NoSuchFieldError e18) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.PADDING_RIGHT.ordinal()] = 10;
            } catch (NoSuchFieldError e19) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.PADDING_BOTTOM.ordinal()] = 11;
            } catch (NoSuchFieldError e20) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.MINWIDTH.ordinal()] = 12;
            } catch (NoSuchFieldError e21) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.MINHEIGTH.ordinal()] = 13;
            } catch (NoSuchFieldError e22) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.ELLIPSIZE.ordinal()] = 14;
            } catch (NoSuchFieldError e23) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.MAXLINES.ordinal()] = 15;
            } catch (NoSuchFieldError e24) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.ORIENTATION.ordinal()] = 16;
            } catch (NoSuchFieldError e25) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.SUM_WEIGHT.ordinal()] = 17;
            } catch (NoSuchFieldError e26) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.GRAVITY.ordinal()] = 18;
            } catch (NoSuchFieldError e27) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.SRC.ordinal()] = 19;
            } catch (NoSuchFieldError e28) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.SCALETYPE.ordinal()] = 20;
            } catch (NoSuchFieldError e29) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.ADJUSTVIEWBOUNDS.ordinal()] = 21;
            } catch (NoSuchFieldError e30) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.DRAWABLELEFT.ordinal()] = 22;
            } catch (NoSuchFieldError e31) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.DRAWABLETOP.ordinal()] = 23;
            } catch (NoSuchFieldError e32) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.DRAWABLERIGHT.ordinal()] = 24;
            } catch (NoSuchFieldError e33) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.DRAWABLEBOTTOM.ordinal()] = 25;
            } catch (NoSuchFieldError e34) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.ENABLED.ordinal()] = 26;
            } catch (NoSuchFieldError e35) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.SELECTED.ordinal()] = 27;
            } catch (NoSuchFieldError e36) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.CLICKABLE.ordinal()] = 28;
            } catch (NoSuchFieldError e37) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.SCALEX.ordinal()] = 29;
            } catch (NoSuchFieldError e38) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.SCALEY.ordinal()] = 30;
            } catch (NoSuchFieldError e39) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.TAG.ordinal()] = 31;
            } catch (NoSuchFieldError e40) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.FUNCTION.ordinal()] = 32;
            } catch (NoSuchFieldError e41) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.VISIBILITY.ordinal()] = 33;
            } catch (NoSuchFieldError e42) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_HEIGHT.ordinal()] = 34;
            } catch (NoSuchFieldError e43) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_WIDTH.ordinal()] = 35;
            } catch (NoSuchFieldError e44) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_MARGIN.ordinal()] = 36;
            } catch (NoSuchFieldError e45) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_MARGINLEFT.ordinal()] = 37;
            } catch (NoSuchFieldError e46) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_MARGINTOP.ordinal()] = 38;
            } catch (NoSuchFieldError e47) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_MARGINRIGHT.ordinal()] = 39;
            } catch (NoSuchFieldError e48) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_MARGINBOTTOM.ordinal()] = 40;
            } catch (NoSuchFieldError e49) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_ABOVE.ordinal()] = 41;
            } catch (NoSuchFieldError e50) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_BELOW.ordinal()] = 42;
            } catch (NoSuchFieldError e51) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_TOLEFTOF.ordinal()] = 43;
            } catch (NoSuchFieldError e52) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_TORIGHTOF.ordinal()] = 44;
            } catch (NoSuchFieldError e53) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_TOSTARTOF.ordinal()] = 45;
            } catch (NoSuchFieldError e54) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_TOENDOF.ordinal()] = 46;
            } catch (NoSuchFieldError e55) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_ALIGNBASELINE.ordinal()] = 47;
            } catch (NoSuchFieldError e56) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_ALIGNLEFT.ordinal()] = 48;
            } catch (NoSuchFieldError e57) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_ALIGNTOP.ordinal()] = 49;
            } catch (NoSuchFieldError e58) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_ALIGNRIGHT.ordinal()] = 50;
            } catch (NoSuchFieldError e59) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_ALIGNBOTTOM.ordinal()] = 51;
            } catch (NoSuchFieldError e60) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_ALIGNSTART.ordinal()] = 52;
            } catch (NoSuchFieldError e61) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_ALIGNEND.ordinal()] = 53;
            } catch (NoSuchFieldError e62) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_ALIGNWITHPARENTIFMISSING.ordinal()] = 54;
            } catch (NoSuchFieldError e63) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_ALIGNPARENTTOP.ordinal()] = 55;
            } catch (NoSuchFieldError e64) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_ALIGNPARENTBOTTOM.ordinal()] = 56;
            } catch (NoSuchFieldError e65) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_ALIGNPARENTLEFT.ordinal()] = 57;
            } catch (NoSuchFieldError e66) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_ALIGNPARENTRIGHT.ordinal()] = 58;
            } catch (NoSuchFieldError e67) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_ALIGNPARENTSTART.ordinal()] = 59;
            } catch (NoSuchFieldError e68) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_ALIGNPARENTEND.ordinal()] = 60;
            } catch (NoSuchFieldError e69) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_CENTERHORIZONTAL.ordinal()] = 61;
            } catch (NoSuchFieldError e70) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_CENTERVERTICAL.ordinal()] = 62;
            } catch (NoSuchFieldError e71) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_CENTERINPARENT.ordinal()] = 63;
            } catch (NoSuchFieldError e72) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_GRAVITY.ordinal()] = 64;
            } catch (NoSuchFieldError e73) {
            }
            try {
                $SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$NAME[DynamicProperty.NAME.LAYOUT_WEIGHT.ordinal()] = 65;
            } catch (NoSuchFieldError e74) {
            }
        }
    }

    @NonNull
    public static ViewGroup.LayoutParams createLayoutParams(@Nullable ViewGroup viewGroup) {
        ViewGroup.LayoutParams params = null;
        if (viewGroup != null) {
            try {
                Class<?> layoutClass = viewGroup.getClass();
                while (!classExists(layoutClass.getName() + "$LayoutParams")) {
                    layoutClass = layoutClass.getSuperclass();
                }
                String layoutParamsClassname = layoutClass.getName() + "$LayoutParams";
                Class<?> layoutParamsClass = Class.forName(layoutParamsClassname);
                params = (ViewGroup.LayoutParams) layoutParamsClass.getConstructor(Integer.TYPE, Integer.TYPE).newInstance(-2, -2);
            } catch (Exception e) {
                com.avocarrot.sdk.logger.Logger.error("Trying to create LayoutParams", e, new String[0]);
            }
        }
        if (params == null) {
            return new ViewGroup.LayoutParams(-2, -2);
        }
        return params;
    }

    public static void applyBackground(@Nullable View view, @Nullable DynamicProperty property) {
        if (view != null && property != null) {
            switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
                case 4:
                    view.setBackgroundColor(property.getValueColor());
                    break;
                case 5:
                    view.setBackgroundResource(getDrawableId(view.getContext(), property.getValueString()));
                    break;
                case 6:
                    if (Build.VERSION.SDK_INT >= 16) {
                        view.setBackground(property.getValueBitmapDrawable());
                    } else {
                        view.setBackgroundDrawable(property.getValueBitmapDrawable());
                    }
                    break;
                case 7:
                    if (Build.VERSION.SDK_INT >= 16) {
                        view.setBackground(property.getValueGradientDrawable());
                    } else {
                        view.setBackgroundDrawable(property.getValueGradientDrawable());
                    }
                    break;
            }
        }
    }

    public static void applyPadding(@NonNull View view, @NonNull DynamicProperty property) {
        switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
            case 8:
                int padding = property.getValueInt();
                view.setPadding(padding, padding, padding, padding);
                break;
        }
    }

    public static void applyPadding(@NonNull View view, @NonNull DynamicProperty property, int position) {
        switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
            case 8:
                int[] padding = new int[4];
                padding[0] = view.getPaddingLeft();
                padding[1] = view.getPaddingTop();
                padding[2] = view.getPaddingRight();
                padding[3] = view.getPaddingBottom();
                padding[position] = property.getValueInt();
                view.setPadding(padding[0], padding[1], padding[2], padding[3]);
                break;
        }
    }

    public static void applyMinWidth(@NonNull View view, @NonNull DynamicProperty property) {
        if (property.type == DynamicProperty.TYPE.DIMEN) {
            view.setMinimumWidth(property.getValueInt());
        }
    }

    public static void applyMinHeight(@NonNull View view, @NonNull DynamicProperty property) {
        if (property.type == DynamicProperty.TYPE.DIMEN) {
            view.setMinimumHeight(property.getValueInt());
        }
    }

    public static void applyEnabled(@NonNull View view, @NonNull DynamicProperty property) {
        switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
            case 9:
                view.setEnabled(property.getValueBoolean().booleanValue());
                break;
        }
    }

    public static void applySelected(@NonNull View view, @NonNull DynamicProperty property) {
        switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
            case 9:
                view.setSelected(property.getValueBoolean().booleanValue());
                break;
        }
    }

    public static void applyClickable(@NonNull View view, @NonNull DynamicProperty property) {
        switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
            case 9:
                view.setClickable(property.getValueBoolean().booleanValue());
                break;
        }
    }

    public static void applyScaleX(@NonNull View view, @NonNull DynamicProperty property) {
        switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
            case 9:
                view.setScaleX(property.getValueFloat());
                break;
        }
    }

    public static void applyScaleY(@NonNull View view, @NonNull DynamicProperty property) {
        switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
            case 9:
                view.setScaleY(property.getValueFloat());
                break;
        }
    }

    private static void applyVisibility(@NonNull View view, @NonNull DynamicProperty property) {
        switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
            case 2:
                switch (property.getValueString()) {
                    case "gone":
                        view.setVisibility(8);
                        break;
                    case "visible":
                        view.setVisibility(0);
                        break;
                    case "invisible":
                        view.setVisibility(4);
                        break;
                }
                break;
        }
    }

    public static void applyText(@NonNull View view, @NonNull DynamicProperty property) {
        if (view instanceof TextView) {
            switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
                case 2:
                    ((TextView) view).setText(property.getValueString());
                    break;
                case 5:
                    ((TextView) view).setText(getStringId(view.getContext(), property.getValueString()));
                    break;
            }
        }
    }

    public static void applyTextColor(@NonNull View view, @NonNull DynamicProperty property) {
        if (view instanceof TextView) {
            switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
                case 4:
                    ((TextView) view).setTextColor(property.getValueColor());
                    break;
            }
        }
    }

    public static void applyTextSize(@NonNull View view, @NonNull DynamicProperty property) {
        if (view instanceof TextView) {
            switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
                case 8:
                    ((TextView) view).setTextSize(0, property.getValueFloat());
                    break;
            }
        }
    }

    public static void applyTextStyle(@NonNull View view, @NonNull DynamicProperty property) {
        if (view instanceof TextView) {
            switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
                case 1:
                    ((TextView) view).setTypeface(null, property.getValueInt());
                    break;
            }
        }
    }

    public static void applyEllipsize(@NonNull View view, @NonNull DynamicProperty property) {
        if (view instanceof TextView) {
            ((TextView) view).setEllipsize(TextUtils.TruncateAt.valueOf(property.getValueString().toUpperCase(Locale.getDefault()).trim()));
        }
    }

    public static void applyMaxLines(@NonNull View view, @NonNull DynamicProperty property) {
        if (view instanceof TextView) {
            ((TextView) view).setMaxLines(property.getValueInt());
        }
    }

    public static void applyGravity(@NonNull View view, @NonNull DynamicProperty property) {
        if (view instanceof TextView) {
            switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
                case 1:
                    ((TextView) view).setGravity(property.getValueInt());
                    break;
                case 2:
                    Object value = DynamicProperty.getValueInt(Gravity.class, property.getValueString().toUpperCase(Locale.getDefault()));
                    if (value != null) {
                        ((TextView) view).setGravity(((Integer) value).intValue());
                    }
                    break;
            }
        }
    }

    public static void applyCompoundDrawable(@NonNull View view, @NonNull DynamicProperty property, int position) {
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            Drawable[] d = textView.getCompoundDrawables();
            switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
                case 5:
                    try {
                        d[position] = view.getContext().getResources().getDrawable(getDrawableId(view.getContext(), property.getValueString()));
                    } catch (Exception e) {
                        com.avocarrot.sdk.logger.Logger.error("Trying to get drawable from resources", e, new String[0]);
                    }
                    break;
                case 6:
                    d[position] = property.getValueBitmapDrawable();
                    break;
                case 7:
                    d[position] = property.getValueGradientDrawable();
                    break;
            }
            textView.setCompoundDrawablesWithIntrinsicBounds(d[0], d[1], d[2], d[3]);
        }
    }

    public static void applySrc(@NonNull View view, @NonNull DynamicProperty property) {
        if (view instanceof ImageView) {
            switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
                case 5:
                    ((ImageView) view).setImageResource(getDrawableId(view.getContext(), property.getValueString()));
                    break;
                case 6:
                    ((ImageView) view).setImageBitmap(property.getValueBitmap());
                    break;
            }
        }
    }

    public static void applyScaleType(@NonNull View view, @NonNull DynamicProperty property) {
        if (view instanceof ImageView) {
            switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
                case 2:
                    ((ImageView) view).setScaleType(ImageView.ScaleType.valueOf(property.getValueString().toUpperCase(Locale.getDefault())));
                    break;
            }
        }
    }

    public static void applyAdjustBounds(@NonNull View view, @NonNull DynamicProperty property) {
        if (view instanceof ImageView) {
            switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
                case 9:
                    Boolean flag = property.getValueBoolean();
                    ((ImageView) view).setAdjustViewBounds(flag.booleanValue());
                    break;
            }
        }
    }

    public static void applyOrientation(@NonNull View view, @NonNull DynamicProperty property) {
        if (view instanceof LinearLayout) {
            switch (AnonymousClass1.$SwitchMap$com$avocarrot$sdk$nativead$json2view$DynamicProperty$TYPE[property.type.ordinal()]) {
                case 1:
                    ((LinearLayout) view).setOrientation(property.getValueInt() != 0 ? 1 : 0);
                    break;
                case 2:
                    ((LinearLayout) view).setOrientation("HORIZONTAL".equalsIgnoreCase(property.getValueString()) ? 0 : 1);
                    break;
            }
        }
    }

    public static void applyWeightSum(@NonNull View view, @NonNull DynamicProperty property) {
        if ((view instanceof LinearLayout) && property.type == DynamicProperty.TYPE.FLOAT) {
            ((LinearLayout) view).setWeightSum(property.getValueFloat());
        }
    }

    public static void applyTag(@NonNull View view, @NonNull DynamicProperty property) {
        view.setTag(property.getValueString());
    }

    public static void applyFunction(@NonNull View view, @NonNull DynamicProperty property) {
        if (property.type == DynamicProperty.TYPE.JSON) {
            try {
                Class<?>[] clsArr = new Class[0];
                Object[] argsValue = new Object[0];
                JSONObject json = property.getValueJSON();
                if (json != null) {
                    String functionName = json.getString("function");
                    JSONArray args = json.getJSONArray("args");
                    if (args != null) {
                        try {
                            List<Class> classList = new ArrayList<>();
                            List<Object> valueList = new ArrayList<>();
                            int count = args.length();
                            for (int i = 0; i < count; i++) {
                                JSONObject argJsonObj = args.getJSONObject(i);
                                boolean isPrimitive = argJsonObj.has("primitive");
                                String className = argJsonObj.getString(isPrimitive ? "primitive" : "class");
                                String classFullName = className;
                                if (!classFullName.contains(".")) {
                                    classFullName = "java.lang." + className;
                                }
                                Class<?> cls = Class.forName(classFullName);
                                if (isPrimitive) {
                                    Class primitiveType = (Class) cls.getField("TYPE").get(null);
                                    classList.add(primitiveType);
                                } else {
                                    classList.add(cls);
                                }
                                valueList.add(getFromJSON(argJsonObj, "value", cls));
                            }
                            clsArr = (Class[]) classList.toArray(new Class[classList.size()]);
                            argsValue = valueList.toArray(new Object[valueList.size()]);
                        } catch (ClassNotFoundException e) {
                            clsArr = new Class[0];
                            argsValue = new Object[0];
                        } catch (NoSuchFieldException e2) {
                            clsArr = new Class[0];
                            argsValue = new Object[0];
                        }
                    }
                    view.getClass().getMethod(functionName, clsArr).invoke(view, argsValue);
                }
            } catch (IllegalAccessException e3) {
                handleReflectionException(e3);
            } catch (NoSuchMethodException e4) {
                handleReflectionException(e4);
            } catch (InvocationTargetException e5) {
                handleReflectionException(e5);
            } catch (JSONException e6) {
                com.avocarrot.sdk.logger.Logger.error("Error applying json", e6, new String[0]);
            }
        }
    }

    private static void handleReflectionException(@NonNull Exception exception) {
        com.avocarrot.sdk.logger.Logger.error("Reflection error", exception, new String[0]);
    }

    public static int getDrawableId(@NonNull Context context, @NonNull String name) {
        return context.getResources().getIdentifier(name, "drawable", context.getPackageName());
    }

    public static int getStringId(@NonNull Context context, @NonNull String name) {
        return context.getResources().getIdentifier(name, SchemaSymbols.ATTVAL_STRING, context.getPackageName());
    }

    public static float dpToPx(float dp) {
        return TypedValue.applyDimension(1, dp, Resources.getSystem().getDisplayMetrics());
    }

    public static float spToPx(float sp) {
        return TypedValue.applyDimension(2, sp, Resources.getSystem().getDisplayMetrics());
    }

    public static float pxToDp(int px) {
        return px / Resources.getSystem().getDisplayMetrics().density;
    }

    public static float pxToSp(int px) {
        return px / Resources.getSystem().getDisplayMetrics().scaledDensity;
    }

    public static float dpToSp(float dp) {
        return (int) (dpToPx(dp) / Resources.getSystem().getDisplayMetrics().scaledDensity);
    }

    public static int deviceWidth() {
        return Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    public static void parseDynamicView(@NonNull Object target, @NonNull View container, @NonNull HashMap<String, Integer> idsMap) {
        for (Field field : target.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(DynamicViewId.class)) {
                DynamicViewId dynamicViewIdAnnotation = (DynamicViewId) field.getAnnotation(DynamicViewId.class);
                String id = dynamicViewIdAnnotation.id();
                if ("".equalsIgnoreCase(id)) {
                    id = field.getName();
                }
                if (idsMap.containsKey(id)) {
                    try {
                        field.set(target, container.findViewById(idsMap.get(id).intValue()));
                    } catch (IllegalAccessException | IllegalArgumentException e) {
                        com.avocarrot.sdk.logger.Logger.error("Error setting a value into the field", e, new String[0]);
                    }
                }
            } else if ("ids".equalsIgnoreCase(field.getName()) && field.getType() == idsMap.getClass()) {
                try {
                    field.set(target, idsMap);
                } catch (IllegalAccessException | IllegalArgumentException e2) {
                    com.avocarrot.sdk.logger.Logger.error("Error setting a value into the field", e2, new String[0]);
                }
            }
        }
    }

    @NonNull
    private static Object getFromJSON(@NonNull JSONObject json, @NonNull String name, @NonNull Class clazz) throws JSONException {
        if (clazz == Integer.class || clazz == Integer.TYPE) {
            return Integer.valueOf(json.getInt(name));
        }
        if (clazz == Boolean.class || clazz == Boolean.TYPE) {
            return Boolean.valueOf(json.getBoolean(name));
        }
        if (clazz == Double.class || clazz == Double.TYPE) {
            return Double.valueOf(json.getDouble(name));
        }
        if (clazz == Float.class || clazz == Float.TYPE) {
            return Float.valueOf((float) json.getDouble(name));
        }
        if (clazz == Long.class || clazz == Long.TYPE) {
            return Long.valueOf(json.getLong(name));
        }
        if (clazz == String.class) {
            return json.getString(name);
        }
        if (clazz == JSONObject.class) {
            return json.getJSONObject(name);
        }
        return json.get(name);
    }

    public static boolean classExists(@NonNull String className) {
        try {
            Class.forName(className);
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }
}
