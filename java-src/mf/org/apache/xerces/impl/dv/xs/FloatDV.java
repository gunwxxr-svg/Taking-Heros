package mf.org.apache.xerces.impl.dv.xs;

import mf.org.apache.xerces.impl.dv.InvalidDatatypeValueException;
import mf.org.apache.xerces.impl.dv.ValidationContext;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import mf.org.apache.xerces.xs.datatypes.XSFloat;

/* JADX INFO: loaded from: classes2.dex */
public class FloatDV extends TypeValidator {
    @Override // mf.org.apache.xerces.impl.dv.xs.TypeValidator
    public short getAllowedFacets() {
        return (short) 2552;
    }

    @Override // mf.org.apache.xerces.impl.dv.xs.TypeValidator
    public Object getActualValue(String content, ValidationContext context) throws InvalidDatatypeValueException {
        try {
            return new XFloat(content);
        } catch (NumberFormatException e) {
            throw new InvalidDatatypeValueException("cvc-datatype-valid.1.2.1", new Object[]{content, SchemaSymbols.ATTVAL_FLOAT});
        }
    }

    @Override // mf.org.apache.xerces.impl.dv.xs.TypeValidator
    public int compare(Object value1, Object value2) {
        return ((XFloat) value1).compareTo((XFloat) value2);
    }

    @Override // mf.org.apache.xerces.impl.dv.xs.TypeValidator
    public boolean isIdentical(Object value1, Object value2) {
        if (value2 instanceof XFloat) {
            return ((XFloat) value1).isIdentical((XFloat) value2);
        }
        return false;
    }

    private static final class XFloat implements XSFloat {
        private String canonical;
        private final float value;

        public XFloat(String s) throws NumberFormatException {
            if (DoubleDV.isPossibleFP(s)) {
                this.value = Float.parseFloat(s);
                return;
            }
            if (s.equals("INF")) {
                this.value = Float.POSITIVE_INFINITY;
            } else if (s.equals("-INF")) {
                this.value = Float.NEGATIVE_INFINITY;
            } else {
                if (s.equals("NaN")) {
                    this.value = Float.NaN;
                    return;
                }
                throw new NumberFormatException(s);
            }
        }

        public boolean equals(Object val) {
            if (val == this) {
                return true;
            }
            if (!(val instanceof XFloat)) {
                return false;
            }
            XFloat oval = (XFloat) val;
            if (this.value != oval.value) {
                return (this.value == this.value || oval.value == oval.value) ? false : true;
            }
            return true;
        }

        public int hashCode() {
            if (this.value == 0.0f) {
                return 0;
            }
            return Float.floatToIntBits(this.value);
        }

        public boolean isIdentical(XFloat val) {
            if (val == this) {
                return true;
            }
            if (this.value == val.value) {
                return this.value != 0.0f || Float.floatToIntBits(this.value) == Float.floatToIntBits(val.value);
            }
            return (this.value == this.value || val.value == val.value) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int compareTo(XFloat val) {
            float oval = val.value;
            if (this.value < oval) {
                return -1;
            }
            if (this.value > oval) {
                return 1;
            }
            if (this.value != oval) {
                return (this.value == this.value || oval == oval) ? 2 : 0;
            }
            return 0;
        }

        public synchronized String toString() {
            int len;
            int len2;
            if (this.canonical == null) {
                if (this.value == Float.POSITIVE_INFINITY) {
                    this.canonical = "INF";
                } else if (this.value == Float.NEGATIVE_INFINITY) {
                    this.canonical = "-INF";
                } else if (this.value != this.value) {
                    this.canonical = "NaN";
                } else if (this.value == 0.0f) {
                    this.canonical = "0.0E1";
                } else {
                    this.canonical = Float.toString(this.value);
                    if (this.canonical.indexOf(69) == -1) {
                        int len3 = this.canonical.length();
                        char[] chars = new char[len3 + 3];
                        this.canonical.getChars(0, len3, chars, 0);
                        int edp = chars[0] == '-' ? 2 : 1;
                        if (this.value >= 1.0f || this.value <= -1.0f) {
                            int dp = this.canonical.indexOf(46);
                            for (int i = dp; i > edp; i--) {
                                chars[i] = chars[i - 1];
                            }
                            chars[edp] = '.';
                            while (chars[len3 - 1] == '0') {
                                len3--;
                            }
                            int len4 = chars[len3 + (-1)] == '.' ? len3 + 1 : len3;
                            int len5 = len4 + 1;
                            chars[len4] = 'E';
                            int shift = dp - edp;
                            chars[len5] = (char) (shift + 48);
                            len = len5 + 1;
                        } else {
                            int nzp = edp + 1;
                            while (chars[nzp] == '0') {
                                nzp++;
                            }
                            chars[edp - 1] = chars[nzp];
                            chars[edp] = '.';
                            int i2 = nzp + 1;
                            int j = edp + 1;
                            while (i2 < len3) {
                                chars[j] = chars[i2];
                                i2++;
                                j++;
                            }
                            int len6 = len3 - (nzp - edp);
                            if (len6 == edp + 1) {
                                len2 = len6 + 1;
                                chars[len6] = '0';
                            } else {
                                len2 = len6;
                            }
                            int len7 = len2 + 1;
                            chars[len2] = 'E';
                            int len8 = len7 + 1;
                            chars[len7] = '-';
                            int shift2 = nzp - edp;
                            len = len8 + 1;
                            chars[len8] = (char) (shift2 + 48);
                        }
                        this.canonical = new String(chars, 0, len);
                    }
                }
            }
            return this.canonical;
        }

        @Override // mf.org.apache.xerces.xs.datatypes.XSFloat
        public float getValue() {
            return this.value;
        }
    }
}
