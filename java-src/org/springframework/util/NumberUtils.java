package org.springframework.util;

import com.ironsource.sdk.constants.Constants;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NumberUtils {
    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends Number> T convertNumberToTargetClass(Number number, Class<T> targetClass) throws IllegalArgumentException {
        Assert.notNull(number, "Number must not be null");
        Assert.notNull(targetClass, "Target class must not be null");
        if (!targetClass.isInstance(number)) {
            if (targetClass.equals(Byte.class)) {
                long value = number.longValue();
                if (value < -128 || value > 127) {
                    raiseOverflowException(number, targetClass);
                }
                return new Byte(number.byteValue());
            }
            if (targetClass.equals(Short.class)) {
                long value2 = number.longValue();
                if (value2 < -32768 || value2 > 32767) {
                    raiseOverflowException(number, targetClass);
                }
                return new Short(number.shortValue());
            }
            if (targetClass.equals(Integer.class)) {
                long value3 = number.longValue();
                if (value3 < -2147483648L || value3 > 2147483647L) {
                    raiseOverflowException(number, targetClass);
                }
                return new Integer(number.intValue());
            }
            if (targetClass.equals(Long.class)) {
                return new Long(number.longValue());
            }
            if (targetClass.equals(BigInteger.class)) {
                if (number instanceof BigDecimal) {
                    return ((BigDecimal) number).toBigInteger();
                }
                return BigInteger.valueOf(number.longValue());
            }
            if (targetClass.equals(Float.class)) {
                return new Float(number.floatValue());
            }
            if (targetClass.equals(Double.class)) {
                return new Double(number.doubleValue());
            }
            if (targetClass.equals(BigDecimal.class)) {
                return new BigDecimal(number.toString());
            }
            throw new IllegalArgumentException("Could not convert number [" + number + "] of type [" + number.getClass().getName() + "] to unknown target class [" + targetClass.getName() + Constants.RequestParameters.RIGHT_BRACKETS);
        }
        return number;
    }

    private static void raiseOverflowException(Number number, Class<?> targetClass) {
        throw new IllegalArgumentException("Could not convert number [" + number + "] of type [" + number.getClass().getName() + "] to target class [" + targetClass.getName() + "]: overflow");
    }

    public static <T extends Number> T parseNumber(String text, Class<T> targetClass) {
        Assert.notNull(text, "Text must not be null");
        Assert.notNull(targetClass, "Target class must not be null");
        String trimmed = StringUtils.trimAllWhitespace(text);
        if (targetClass.equals(Byte.class)) {
            return isHexNumber(trimmed) ? Byte.decode(trimmed) : Byte.valueOf(trimmed);
        }
        if (targetClass.equals(Short.class)) {
            return isHexNumber(trimmed) ? Short.decode(trimmed) : Short.valueOf(trimmed);
        }
        if (targetClass.equals(Integer.class)) {
            return isHexNumber(trimmed) ? Integer.decode(trimmed) : Integer.valueOf(trimmed);
        }
        if (targetClass.equals(Long.class)) {
            return isHexNumber(trimmed) ? Long.decode(trimmed) : Long.valueOf(trimmed);
        }
        if (targetClass.equals(BigInteger.class)) {
            return isHexNumber(trimmed) ? decodeBigInteger(trimmed) : new BigInteger(trimmed);
        }
        if (targetClass.equals(Float.class)) {
            return Float.valueOf(trimmed);
        }
        if (targetClass.equals(Double.class)) {
            return Double.valueOf(trimmed);
        }
        if (targetClass.equals(BigDecimal.class) || targetClass.equals(Number.class)) {
            return new BigDecimal(trimmed);
        }
        throw new IllegalArgumentException("Cannot convert String [" + text + "] to target class [" + targetClass.getName() + Constants.RequestParameters.RIGHT_BRACKETS);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0059 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T extends java.lang.Number> T parseNumber(java.lang.String r8, java.lang.Class<T> r9, java.text.NumberFormat r10) {
        /*
            r7 = 0
            if (r10 == 0) goto L60
            java.lang.String r4 = "Text must not be null"
            org.springframework.util.Assert.notNull(r8, r4)
            java.lang.String r4 = "Target class must not be null"
            org.springframework.util.Assert.notNull(r9, r4)
            r0 = 0
            r3 = 0
            boolean r4 = r10 instanceof java.text.DecimalFormat
            if (r4 == 0) goto L29
            r0 = r10
            java.text.DecimalFormat r0 = (java.text.DecimalFormat) r0
            java.lang.Class<java.math.BigDecimal> r4 = java.math.BigDecimal.class
            boolean r4 = r4.equals(r9)
            if (r4 == 0) goto L29
            boolean r4 = r0.isParseBigDecimal()
            if (r4 != 0) goto L29
            r4 = 1
            r0.setParseBigDecimal(r4)
            r3 = 1
        L29:
            java.lang.String r4 = org.springframework.util.StringUtils.trimAllWhitespace(r8)     // Catch: java.text.ParseException -> L3b java.lang.Throwable -> L59
            java.lang.Number r2 = r10.parse(r4)     // Catch: java.text.ParseException -> L3b java.lang.Throwable -> L59
            java.lang.Number r4 = convertNumberToTargetClass(r2, r9)     // Catch: java.text.ParseException -> L3b java.lang.Throwable -> L59
            if (r3 == 0) goto L3a
            r0.setParseBigDecimal(r7)
        L3a:
            return r4
        L3b:
            r1 = move-exception
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L59
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L59
            r5.<init>()     // Catch: java.lang.Throwable -> L59
            java.lang.String r6 = "Could not parse number: "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L59
            java.lang.String r6 = r1.getMessage()     // Catch: java.lang.Throwable -> L59
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L59
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L59
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L59
            throw r4     // Catch: java.lang.Throwable -> L59
        L59:
            r4 = move-exception
            if (r3 == 0) goto L5f
            r0.setParseBigDecimal(r7)
        L5f:
            throw r4
        L60:
            java.lang.Number r4 = parseNumber(r8, r9)
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: org.springframework.util.NumberUtils.parseNumber(java.lang.String, java.lang.Class, java.text.NumberFormat):java.lang.Number");
    }

    private static boolean isHexNumber(String value) {
        int index = value.startsWith("-") ? 1 : 0;
        return value.startsWith("0x", index) || value.startsWith("0X", index) || value.startsWith("#", index);
    }

    private static BigInteger decodeBigInteger(String value) {
        int radix = 10;
        int index = 0;
        boolean negative = false;
        if (value.startsWith("-")) {
            negative = true;
            index = 0 + 1;
        }
        if (value.startsWith("0x", index) || value.startsWith("0X", index)) {
            index += 2;
            radix = 16;
        } else if (value.startsWith("#", index)) {
            index++;
            radix = 16;
        } else if (value.startsWith("0", index) && value.length() > index + 1) {
            index++;
            radix = 8;
        }
        BigInteger result = new BigInteger(value.substring(index), radix);
        return negative ? result.negate() : result;
    }
}
