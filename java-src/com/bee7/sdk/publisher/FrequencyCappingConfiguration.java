package com.bee7.sdk.publisher;

import com.bee7.sdk.common.NonObfuscatable;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class FrequencyCappingConfiguration implements NonObfuscatable {
    private static final String KEY_ENABLED = "enabled";
    private static final String KEY_MAX_POSITIONS = "maxPositions";
    private static final String KEY_RESET = "reset";
    private static final String KEY_SLOT_PLAN = "slotPlan";
    private boolean enabled;
    private int maxPositions;
    private boolean reset;
    private List<OfferType> slotPlan;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class OfferType implements NonObfuscatable {
        private static final /* synthetic */ OfferType[] $VALUES = null;
        public static final OfferType CROSS_PROMO = null;
        public static final OfferType EXTERNAL = null;
        public static final OfferType REGULAR = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/FrequencyCappingConfiguration$OfferType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/FrequencyCappingConfiguration$OfferType;-><clinit>()V");
            safedk_FrequencyCappingConfiguration$OfferType_clinit_442419819893606d8aeaafd53cd045a9();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/FrequencyCappingConfiguration$OfferType;-><clinit>()V");
        }

        private OfferType(String str, int i) {
            super(str, i);
        }

        public static OfferType valueOf(String name) {
            return (OfferType) Enum.valueOf(OfferType.class, name);
        }

        public static OfferType[] values() {
            return (OfferType[]) $VALUES.clone();
        }

        static void safedk_FrequencyCappingConfiguration$OfferType_clinit_442419819893606d8aeaafd53cd045a9() {
            REGULAR = new OfferType("REGULAR", 0);
            CROSS_PROMO = new OfferType("CROSS_PROMO", 1);
            EXTERNAL = new OfferType("EXTERNAL", 2);
            $VALUES = new OfferType[]{REGULAR, CROSS_PROMO, EXTERNAL};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class SlotType {
        private static final /* synthetic */ SlotType[] $VALUES = null;
        public static final SlotType AD_UNIT = null;
        public static final SlotType AD_UNIT_EXTERNAL = null;
        public static final SlotType PROMO_UNIT = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/FrequencyCappingConfiguration$SlotType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/FrequencyCappingConfiguration$SlotType;-><clinit>()V");
            safedk_FrequencyCappingConfiguration$SlotType_clinit_e92b88d323ec71b9dee84ef7554ad894();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/FrequencyCappingConfiguration$SlotType;-><clinit>()V");
        }

        private SlotType(String str, int i) {
            super(str, i);
        }

        public static SlotType valueOf(String name) {
            return (SlotType) Enum.valueOf(SlotType.class, name);
        }

        public static SlotType[] values() {
            return (SlotType[]) $VALUES.clone();
        }

        static void safedk_FrequencyCappingConfiguration$SlotType_clinit_e92b88d323ec71b9dee84ef7554ad894() {
            AD_UNIT = new SlotType("AD_UNIT", 0);
            PROMO_UNIT = new SlotType("PROMO_UNIT", 1);
            AD_UNIT_EXTERNAL = new SlotType("AD_UNIT_EXTERNAL", 2);
            $VALUES = new SlotType[]{AD_UNIT, PROMO_UNIT, AD_UNIT_EXTERNAL};
        }
    }

    public FrequencyCappingConfiguration(JSONObject configJ) {
        if (configJ != null) {
            this.enabled = configJ.optBoolean("enabled", false);
            this.reset = configJ.optBoolean(KEY_RESET, false);
            this.slotPlan = new ArrayList(5);
            if (configJ.has(KEY_SLOT_PLAN)) {
                try {
                    JSONArray slotPlanJ = configJ.getJSONArray(KEY_SLOT_PLAN);
                    for (int i = 0; i < slotPlanJ.length(); i++) {
                        SlotType slot = SlotType.valueOf(slotPlanJ.getString(i));
                        if (slot.equals(SlotType.AD_UNIT)) {
                            this.slotPlan.add(OfferType.REGULAR);
                        } else if (slot.equals(SlotType.PROMO_UNIT)) {
                            this.slotPlan.add(OfferType.CROSS_PROMO);
                        }
                    }
                } catch (JSONException e) {
                    com.bee7.sdk.common.util.Logger.debug("FrequencyCappingConfiguration", e, "Failed to parse slot plan", new Object[0]);
                }
            }
            this.maxPositions = configJ.optInt(KEY_MAX_POSITIONS, 15);
            return;
        }
        this.enabled = false;
        this.reset = false;
        this.slotPlan = null;
        this.maxPositions = 0;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isReset() {
        return this.reset;
    }

    public List<OfferType> getSlotPlan() {
        return this.slotPlan;
    }

    public int getMaxPositions() {
        return this.maxPositions;
    }

    public String toString() {
        return "FrequencyCappingConfiguration [enabled=" + this.enabled + ", reset=" + this.reset + ", slotPlan=" + this.slotPlan + ", maxPositions=" + this.maxPositions + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
