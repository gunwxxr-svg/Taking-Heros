package com.outfit7.repackaged.com.google.gson;

import com.outfit7.repackaged.com.google.gson.internal.C$Gson$Preconditions;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
final class ModifyFirstLetterNamingPolicy extends RecursiveFieldNamingPolicy {
    private final LetterModifier letterModifier;

    public enum LetterModifier {
        UPPER,
        LOWER;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static LetterModifier[] valuesCustom() {
            LetterModifier[] letterModifierArrValuesCustom = values();
            int length = letterModifierArrValuesCustom.length;
            LetterModifier[] letterModifierArr = new LetterModifier[length];
            System.arraycopy(letterModifierArrValuesCustom, 0, letterModifierArr, 0, length);
            return letterModifierArr;
        }
    }

    ModifyFirstLetterNamingPolicy(LetterModifier modifier) {
        this.letterModifier = (LetterModifier) C$Gson$Preconditions.checkNotNull(modifier);
    }

    @Override // com.outfit7.repackaged.com.google.gson.RecursiveFieldNamingPolicy
    protected String translateName(String target, Type fieldType, Collection<Annotation> annotations) {
        StringBuilder fieldNameBuilder = new StringBuilder();
        int index = 0;
        char firstCharacter = target.charAt(0);
        while (index < target.length() - 1 && !Character.isLetter(firstCharacter)) {
            fieldNameBuilder.append(firstCharacter);
            index++;
            firstCharacter = target.charAt(index);
        }
        if (index == target.length()) {
            return fieldNameBuilder.toString();
        }
        boolean capitalizeFirstLetter = this.letterModifier == LetterModifier.UPPER;
        if (capitalizeFirstLetter && !Character.isUpperCase(firstCharacter)) {
            String modifiedTarget = modifyString(Character.toUpperCase(firstCharacter), target, index + 1);
            return fieldNameBuilder.append(modifiedTarget).toString();
        }
        if (!capitalizeFirstLetter && Character.isUpperCase(firstCharacter)) {
            String modifiedTarget2 = modifyString(Character.toLowerCase(firstCharacter), target, index + 1);
            return fieldNameBuilder.append(modifiedTarget2).toString();
        }
        return target;
    }

    private String modifyString(char firstCharacter, String srcString, int indexOfSubstring) {
        if (indexOfSubstring < srcString.length()) {
            return String.valueOf(firstCharacter) + srcString.substring(indexOfSubstring);
        }
        return String.valueOf(firstCharacter);
    }
}
