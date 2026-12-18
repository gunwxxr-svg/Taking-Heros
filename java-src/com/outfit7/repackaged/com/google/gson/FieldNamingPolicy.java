package com.outfit7.repackaged.com.google.gson;

import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'UPPER_CAMEL_CASE_WITH_SPACES' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class FieldNamingPolicy {
    private static final /* synthetic */ FieldNamingPolicy[] ENUM$VALUES;
    public static final FieldNamingPolicy LOWER_CASE_WITH_DASHES;
    public static final FieldNamingPolicy LOWER_CASE_WITH_UNDERSCORES;
    public static final FieldNamingPolicy UPPER_CAMEL_CASE = new FieldNamingPolicy("UPPER_CAMEL_CASE", 0, new ModifyFirstLetterNamingPolicy(ModifyFirstLetterNamingPolicy.LetterModifier.UPPER));
    public static final FieldNamingPolicy UPPER_CAMEL_CASE_WITH_SPACES;
    private final FieldNamingStrategy2 namingPolicy;

    public static FieldNamingPolicy valueOf(String str) {
        return (FieldNamingPolicy) Enum.valueOf(FieldNamingPolicy.class, str);
    }

    public static FieldNamingPolicy[] values() {
        FieldNamingPolicy[] fieldNamingPolicyArr = ENUM$VALUES;
        int length = fieldNamingPolicyArr.length;
        FieldNamingPolicy[] fieldNamingPolicyArr2 = new FieldNamingPolicy[length];
        System.arraycopy(fieldNamingPolicyArr, 0, fieldNamingPolicyArr2, 0, length);
        return fieldNamingPolicyArr2;
    }

    static {
        final String str = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        UPPER_CAMEL_CASE_WITH_SPACES = new FieldNamingPolicy("UPPER_CAMEL_CASE_WITH_SPACES", 1, new CompositionFieldNamingPolicy(str) { // from class: com.outfit7.repackaged.com.google.gson.UpperCamelCaseSeparatorNamingPolicy
            {
                super(new CamelCaseSeparatorNamingPolicy(str), new ModifyFirstLetterNamingPolicy(ModifyFirstLetterNamingPolicy.LetterModifier.UPPER));
            }
        });
        final String str2 = "_";
        LOWER_CASE_WITH_UNDERSCORES = new FieldNamingPolicy("LOWER_CASE_WITH_UNDERSCORES", 2, new CompositionFieldNamingPolicy(str2) { // from class: com.outfit7.repackaged.com.google.gson.LowerCamelCaseSeparatorNamingPolicy
            {
                super(new CamelCaseSeparatorNamingPolicy(str2), new LowerCaseNamingPolicy());
            }
        });
        final String str3 = "-";
        LOWER_CASE_WITH_DASHES = new FieldNamingPolicy("LOWER_CASE_WITH_DASHES", 3, new CompositionFieldNamingPolicy(str3) { // from class: com.outfit7.repackaged.com.google.gson.LowerCamelCaseSeparatorNamingPolicy
            {
                super(new CamelCaseSeparatorNamingPolicy(str3), new LowerCaseNamingPolicy());
            }
        });
        ENUM$VALUES = new FieldNamingPolicy[]{UPPER_CAMEL_CASE, UPPER_CAMEL_CASE_WITH_SPACES, LOWER_CASE_WITH_UNDERSCORES, LOWER_CASE_WITH_DASHES};
    }

    private FieldNamingPolicy(String str, int i, FieldNamingStrategy2 namingPolicy) {
        super(str, i);
        this.namingPolicy = namingPolicy;
    }

    FieldNamingStrategy2 getFieldNamingPolicy() {
        return this.namingPolicy;
    }
}
