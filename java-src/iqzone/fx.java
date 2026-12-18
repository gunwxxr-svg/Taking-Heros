package iqzone;

import java.io.Serializable;

/* JADX INFO: compiled from: PropertyExpression.java */
/* JADX INFO: loaded from: classes3.dex */
public class fx implements Serializable {
    private static final long serialVersionUID = 6164269684142553284L;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final int e;
    private final int f;
    private final String g;

    public fx(String expression, String defaultValue, String expressionTrimFront, String expressionTrimEnd, int offset, int startOffset, String expressionTrueValue) {
        this.f = startOffset;
        this.e = offset;
        this.c = expressionTrimFront;
        this.d = expressionTrimEnd;
        this.a = expression;
        this.b = defaultValue;
        this.g = expressionTrueValue;
    }
}
