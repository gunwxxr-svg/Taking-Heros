package com.google.obf;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public class gc {
    private static final TimeZone a = TimeZone.getTimeZone("UTC");

    /* JADX WARN: Code duplicated, block: B:45:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x021e  */
    public static Date a(String str, ParsePosition parsePosition) throws ParseException {
        Exception exc;
        String str2;
        String message;
        int i;
        int i2;
        int iA;
        int iA2;
        int iA3;
        int length;
        TimeZone timeZone;
        char cCharAt;
        try {
            int index = parsePosition.getIndex();
            int i3 = index + 4;
            int iA4 = a(str, index, i3);
            int i4 = a(str, i3, '-') ? i3 + 1 : i3;
            int i5 = i4 + 2;
            int iA5 = a(str, i4, i5);
            int i6 = a(str, i5, '-') ? i5 + 1 : i5;
            int i7 = i6 + 2;
            int iA6 = a(str, i6, i7);
            boolean zA = a(str, i7, 'T');
            if (!zA && str.length() <= i7) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iA4, iA5 - 1, iA6);
                parsePosition.setIndex(i7);
                return gregorianCalendar.getTime();
            }
            if (zA) {
                int i8 = i7 + 1;
                int i9 = i8 + 2;
                iA2 = a(str, i8, i9);
                int i10 = a(str, i9, ':') ? i9 + 1 : i9;
                int i11 = i10 + 2;
                iA = a(str, i10, i11);
                if (a(str, i11, ':')) {
                    i11++;
                }
                if (str.length() <= i11 || (cCharAt = str.charAt(i11)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
                    i = 0;
                    i2 = 0;
                    iA3 = i11;
                } else {
                    iA3 = i11 + 2;
                    int iA7 = a(str, i11, iA3);
                    if (iA7 > 59 && iA7 < 63) {
                        iA7 = 59;
                    }
                    if (a(str, iA3, '.')) {
                        int i12 = iA3 + 1;
                        iA3 = a(str, i12 + 1);
                        int iMin = Math.min(iA3, i12 + 3);
                        int iA8 = a(str, i12, iMin);
                        switch (iMin - i12) {
                            case 1:
                                iA8 *= 100;
                                break;
                            case 2:
                                iA8 *= 10;
                                break;
                        }
                        i = iA8;
                        i2 = iA7;
                    } else {
                        i = 0;
                        i2 = iA7;
                    }
                }
            } else {
                i = 0;
                i2 = 0;
                iA = 0;
                iA2 = 0;
                iA3 = i7;
            }
            if (str.length() <= iA3) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            char cCharAt2 = str.charAt(iA3);
            if (cCharAt2 == 'Z') {
                timeZone = a;
                length = iA3 + 1;
            } else {
                if (cCharAt2 != '+' && cCharAt2 != '-') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt2 + "'");
                }
                String strSubstring = str.substring(iA3);
                if (strSubstring.length() < 5) {
                    strSubstring = strSubstring + "00";
                }
                length = strSubstring.length() + iA3;
                if ("+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                    timeZone = a;
                } else {
                    String str3 = "GMT" + strSubstring;
                    timeZone = TimeZone.getTimeZone(str3);
                    String id = timeZone.getID();
                    if (!id.equals(str3) && !id.replace(":", "").equals(str3)) {
                        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str3 + " given, resolves to " + timeZone.getID());
                    }
                }
            }
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
            gregorianCalendar2.setLenient(false);
            gregorianCalendar2.set(1, iA4);
            gregorianCalendar2.set(2, iA5 - 1);
            gregorianCalendar2.set(5, iA6);
            gregorianCalendar2.set(11, iA2);
            gregorianCalendar2.set(12, iA);
            gregorianCalendar2.set(13, i2);
            gregorianCalendar2.set(14, i);
            parsePosition.setIndex(length);
            return gregorianCalendar2.getTime();
        } catch (IndexOutOfBoundsException e) {
            exc = e;
            if (str == null) {
                str2 = null;
            } else {
                str2 = '\"' + str + "'";
            }
            message = exc.getMessage();
            if (message != null || message.isEmpty()) {
                message = "(" + exc.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(exc);
            throw parseException;
        } catch (NumberFormatException e2) {
            exc = e2;
            if (str == null) {
                str2 = null;
            } else {
                str2 = '\"' + str + "'";
            }
            message = exc.getMessage();
            if (message != null) {
                message = "(" + exc.getClass().getName() + ")";
            } else {
                message = "(" + exc.getClass().getName() + ")";
            }
            ParseException parseException2 = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException2.initCause(exc);
            throw parseException2;
        } catch (IllegalArgumentException e3) {
            exc = e3;
            if (str == null) {
                str2 = null;
            } else {
                str2 = '\"' + str + "'";
            }
            message = exc.getMessage();
            if (message != null) {
                message = "(" + exc.getClass().getName() + ")";
            } else {
                message = "(" + exc.getClass().getName() + ")";
            }
            ParseException parseException3 = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException3.initCause(exc);
            throw parseException3;
        }
    }

    private static boolean a(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }

    private static int a(String str, int i, int i2) throws NumberFormatException {
        int i3;
        if (i < 0 || i2 > str.length() || i > i2) {
            throw new NumberFormatException(str);
        }
        int i4 = 0;
        if (i < i2) {
            i3 = i + 1;
            int iDigit = Character.digit(str.charAt(i), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
            i4 = -iDigit;
        } else {
            i3 = i;
        }
        while (i3 < i2) {
            int i5 = i3 + 1;
            int iDigit2 = Character.digit(str.charAt(i3), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
            i4 = (i4 * 10) - iDigit2;
            i3 = i5;
        }
        return -i4;
    }

    private static int a(String str, int i) {
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= '0' && cCharAt <= '9') {
                i++;
            } else {
                return i;
            }
        }
        return str.length();
    }
}
