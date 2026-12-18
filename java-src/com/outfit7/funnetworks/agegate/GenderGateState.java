package com.outfit7.funnetworks.agegate;

/* JADX INFO: loaded from: classes3.dex */
public enum GenderGateState {
    GENDER_GATE_UNDEFINED(0),
    GENDER_GATE_MALE(1),
    GENDER_GATE_FEMALE(2);

    private final int mValue;

    GenderGateState(int value) {
        this.mValue = value;
    }

    public int getValue() {
        return this.mValue;
    }

    public static GenderGateState getGenderGateStateByValue(int value) {
        if (value == 0) {
            return GENDER_GATE_UNDEFINED;
        }
        if (value == 1) {
            return GENDER_GATE_MALE;
        }
        return value == 2 ? GENDER_GATE_FEMALE : GENDER_GATE_UNDEFINED;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (this.mValue) {
            case 1:
                return "Male";
            case 2:
                return "Female";
            default:
                return "Undefined";
        }
    }
}
