package com.outfit7.funnetworks.agegate;

/* JADX INFO: loaded from: classes4.dex */
public enum AgeGateState {
    AGE_GATE_NEVER_USED(0),
    AGE_GATE_PASSED(1),
    AGE_GATE_FAILED(2),
    AGE_GATE_CANCELLED(3),
    AGE_GATE_FORCE_SHOW(4),
    AGE_GATE_GRID_LIMIT_PENDING(5);

    private final int mValue;

    AgeGateState(int value) {
        this.mValue = value;
    }

    public int getValue() {
        return this.mValue;
    }

    public static AgeGateState getAgeGateStateByValue(int value) {
        if (value == 0) {
            return AGE_GATE_NEVER_USED;
        }
        if (value == 1) {
            return AGE_GATE_PASSED;
        }
        if (value == 2) {
            return AGE_GATE_FAILED;
        }
        if (value == 3) {
            return AGE_GATE_CANCELLED;
        }
        return value == 4 ? AGE_GATE_FORCE_SHOW : AGE_GATE_GRID_LIMIT_PENDING;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (this.mValue) {
            case 0:
                return "Age Gate never used";
            case 1:
                return "Age Gate passed";
            case 2:
                return "Age Gate failed";
            case 3:
                return "Age Gate cancelled";
            case 4:
                return "Age Gate force show";
            case 5:
                return "Age Gate waiting for GRID age limit";
            default:
                return "Unknown state";
        }
    }
}
