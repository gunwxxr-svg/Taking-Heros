package okio.hyprmx;

import com.google.android.gms.common.util.AndroidUtilsLight;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import mf.org.apache.xml.serialize.LineSeparator;

/* JADX INFO: loaded from: classes.dex */
public class ByteString implements Serializable, Comparable<ByteString> {
    public static final ByteString EMPTY = null;
    static final char[] a = null;
    final byte[] b;
    transient int c;
    transient String d;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lokio/hyprmx/ByteString;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;-><clinit>()V");
            safedk_ByteString_clinit_3a924128719a4fd94d490089da35411c();
            startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;-><clinit>()V");
        }
    }

    static void safedk_ByteString_clinit_3a924128719a4fd94d490089da35411c() {
        a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        EMPTY = of(new byte[0]);
    }

    ByteString(byte[] data) {
        this.b = data;
    }

    public static ByteString of(byte... data) {
        if (data == null) {
            throw new IllegalArgumentException("data == null");
        }
        return new ByteString((byte[]) data.clone());
    }

    public static ByteString of(byte[] data, int offset, int byteCount) {
        if (data == null) {
            throw new IllegalArgumentException("data == null");
        }
        g.a(data.length, offset, byteCount);
        byte[] bArr = new byte[byteCount];
        System.arraycopy(data, offset, bArr, 0, byteCount);
        return new ByteString(bArr);
    }

    public static ByteString of(ByteBuffer data) {
        if (data == null) {
            throw new IllegalArgumentException("data == null");
        }
        byte[] bArr = new byte[data.remaining()];
        data.get(bArr);
        return new ByteString(bArr);
    }

    public static ByteString encodeUtf8(String s) {
        if (s == null) {
            throw new IllegalArgumentException("s == null");
        }
        ByteString byteString = new ByteString(s.getBytes(g.a));
        byteString.d = s;
        return byteString;
    }

    public static ByteString encodeString(String s, Charset charset) {
        if (s == null) {
            throw new IllegalArgumentException("s == null");
        }
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        return new ByteString(s.getBytes(charset));
    }

    public String utf8() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.b, g.a);
        this.d = str2;
        return str2;
    }

    public String string(Charset charset) {
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        return new String(this.b, charset);
    }

    public String base64() {
        return a.a(this.b);
    }

    public ByteString md5() {
        return a(CommonMD5.TAG);
    }

    public ByteString sha1() {
        return a("SHA-1");
    }

    public ByteString sha256() {
        return a("SHA-256");
    }

    public ByteString sha512() {
        return a(AndroidUtilsLight.DIGEST_ALGORITHM_SHA512);
    }

    private ByteString a(String str) {
        try {
            return of(MessageDigest.getInstance(str).digest(this.b));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    public ByteString hmacSha1(ByteString key) {
        return a("HmacSHA1", key);
    }

    public ByteString hmacSha256(ByteString key) {
        return a("HmacSHA256", key);
    }

    public ByteString hmacSha512(ByteString key) {
        return a("HmacSHA512", key);
    }

    private ByteString a(String str, ByteString byteString) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.toByteArray(), str));
            return of(mac.doFinal(this.b));
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    public String base64Url() {
        return a.b(this.b);
    }

    @Nullable
    public static ByteString decodeBase64(String base64) {
        if (base64 == null) {
            throw new IllegalArgumentException("base64 == null");
        }
        byte[] bArrA = a.a(base64);
        if (bArrA != null) {
            return new ByteString(bArrA);
        }
        return null;
    }

    public String hex() {
        char[] cArr = new char[this.b.length * 2];
        byte[] bArr = this.b;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            byte b = bArr[i];
            int i3 = i2 + 1;
            cArr[i2] = a[(b >> 4) & 15];
            cArr[i3] = a[b & 15];
            i++;
            i2 = i3 + 1;
        }
        return new String(cArr);
    }

    public static ByteString decodeHex(String hex) {
        if (hex == null) {
            throw new IllegalArgumentException("hex == null");
        }
        if (hex.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: " + hex);
        }
        byte[] bArr = new byte[hex.length() / 2];
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = (byte) ((a(hex.charAt(i * 2)) << 4) + a(hex.charAt((i * 2) + 1)));
        }
        return of(bArr);
    }

    private static int a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return (c - 'a') + 10;
        }
        if (c < 'A' || c > 'F') {
            throw new IllegalArgumentException("Unexpected hex digit: " + c);
        }
        return (c - 'A') + 10;
    }

    public static ByteString read(InputStream in, int byteCount) throws IOException {
        if (in == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (byteCount < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + byteCount);
        }
        byte[] bArr = new byte[byteCount];
        int i = 0;
        while (i < byteCount) {
            int i2 = in.read(bArr, i, byteCount - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
        return new ByteString(bArr);
    }

    public ByteString toAsciiLowercase() {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.b.length) {
                byte b = this.b[i2];
                if (b < 65 || b > 90) {
                    i = i2 + 1;
                } else {
                    byte[] bArr = (byte[]) this.b.clone();
                    bArr[i2] = (byte) (b + 32);
                    for (int i3 = i2 + 1; i3 < bArr.length; i3++) {
                        byte b2 = bArr[i3];
                        if (b2 >= 65 && b2 <= 90) {
                            bArr[i3] = (byte) (b2 + 32);
                        }
                    }
                    return new ByteString(bArr);
                }
            } else {
                return this;
            }
        }
    }

    public ByteString toAsciiUppercase() {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.b.length) {
                byte b = this.b[i2];
                if (b < 97 || b > 122) {
                    i = i2 + 1;
                } else {
                    byte[] bArr = (byte[]) this.b.clone();
                    bArr[i2] = (byte) (b - 32);
                    for (int i3 = i2 + 1; i3 < bArr.length; i3++) {
                        byte b2 = bArr[i3];
                        if (b2 >= 97 && b2 <= 122) {
                            bArr[i3] = (byte) (b2 - 32);
                        }
                    }
                    return new ByteString(bArr);
                }
            } else {
                return this;
            }
        }
    }

    public ByteString substring(int beginIndex) {
        return substring(beginIndex, this.b.length);
    }

    public ByteString substring(int beginIndex, int endIndex) {
        if (beginIndex < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        if (endIndex > this.b.length) {
            throw new IllegalArgumentException("endIndex > length(" + this.b.length + ")");
        }
        int i = endIndex - beginIndex;
        if (i < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (beginIndex != 0 || endIndex != this.b.length) {
            byte[] bArr = new byte[i];
            System.arraycopy(this.b, beginIndex, bArr, 0, i);
            return new ByteString(bArr);
        }
        return this;
    }

    public byte getByte(int pos) {
        return this.b[pos];
    }

    public int size() {
        return this.b.length;
    }

    public byte[] toByteArray() {
        return (byte[]) this.b.clone();
    }

    byte[] a() {
        return this.b;
    }

    public ByteBuffer asByteBuffer() {
        return ByteBuffer.wrap(this.b).asReadOnlyBuffer();
    }

    public void write(OutputStream out) throws IOException {
        if (out == null) {
            throw new IllegalArgumentException("out == null");
        }
        out.write(this.b);
    }

    void a(Buffer buffer) {
        buffer.write(this.b, 0, this.b.length);
    }

    public boolean rangeEquals(int offset, ByteString other, int otherOffset, int byteCount) {
        return other.rangeEquals(otherOffset, this.b, offset, byteCount);
    }

    public boolean rangeEquals(int offset, byte[] other, int otherOffset, int byteCount) {
        return offset >= 0 && offset <= this.b.length - byteCount && otherOffset >= 0 && otherOffset <= other.length - byteCount && g.a(this.b, offset, other, otherOffset, byteCount);
    }

    public final boolean startsWith(ByteString prefix) {
        return rangeEquals(0, prefix, 0, prefix.size());
    }

    public final boolean startsWith(byte[] prefix) {
        return rangeEquals(0, prefix, 0, prefix.length);
    }

    public final boolean endsWith(ByteString suffix) {
        return rangeEquals(size() - suffix.size(), suffix, 0, suffix.size());
    }

    public final boolean endsWith(byte[] suffix) {
        return rangeEquals(size() - suffix.length, suffix, 0, suffix.length);
    }

    public final int indexOf(ByteString other) {
        return indexOf(other.a(), 0);
    }

    public final int indexOf(ByteString other, int fromIndex) {
        return indexOf(other.a(), fromIndex);
    }

    public final int indexOf(byte[] other) {
        return indexOf(other, 0);
    }

    public int indexOf(byte[] other, int fromIndex) {
        int length = this.b.length - other.length;
        for (int iMax = Math.max(fromIndex, 0); iMax <= length; iMax++) {
            if (g.a(this.b, iMax, other, 0, other.length)) {
                return iMax;
            }
        }
        return -1;
    }

    public final int lastIndexOf(ByteString other) {
        return lastIndexOf(other.a(), size());
    }

    public final int lastIndexOf(ByteString other, int fromIndex) {
        return lastIndexOf(other.a(), fromIndex);
    }

    public final int lastIndexOf(byte[] other) {
        return lastIndexOf(other, size());
    }

    public int lastIndexOf(byte[] other, int fromIndex) {
        for (int iMin = Math.min(fromIndex, this.b.length - other.length); iMin >= 0; iMin--) {
            if (g.a(this.b, iMin, other, 0, other.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        return (o instanceof ByteString) && ((ByteString) o).size() == this.b.length && ((ByteString) o).rangeEquals(0, this.b, 0, this.b.length);
    }

    public int hashCode() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.b);
        this.c = iHashCode;
        return iHashCode;
    }

    @Override // java.lang.Comparable
    public int compareTo(ByteString byteString) {
        int size = size();
        int size2 = byteString.size();
        int iMin = Math.min(size, size2);
        for (int i = 0; i < iMin; i++) {
            int i2 = getByte(i) & 255;
            int i3 = byteString.getByte(i) & 255;
            if (i2 != i3) {
                return i2 < i3 ? -1 : 1;
            }
        }
        if (size == size2) {
            return 0;
        }
        return size >= size2 ? 1 : -1;
    }

    public String toString() {
        if (this.b.length == 0) {
            return "[size=0]";
        }
        String strUtf8 = utf8();
        int length = strUtf8.length();
        int i = 0;
        int length2 = 0;
        while (true) {
            if (length2 < length) {
                if (i != 64) {
                    int iCodePointAt = strUtf8.codePointAt(length2);
                    if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                        length2 = -1;
                        break;
                    }
                    i++;
                    length2 += Character.charCount(iCodePointAt);
                } else {
                    break;
                }
            } else {
                length2 = strUtf8.length();
                break;
            }
        }
        if (length2 == -1) {
            if (this.b.length <= 64) {
                return "[hex=" + hex() + Constants.RequestParameters.RIGHT_BRACKETS;
            }
            return "[size=" + this.b.length + " hex=" + substring(0, 64).hex() + "…]";
        }
        String strReplace = strUtf8.substring(0, length2).replace("\\", "\\\\").replace("\n", "\\n").replace(LineSeparator.Macintosh, "\\r");
        if (length2 < strUtf8.length()) {
            return "[size=" + this.b.length + " text=" + strReplace + "…]";
        }
        return "[text=" + strReplace + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
