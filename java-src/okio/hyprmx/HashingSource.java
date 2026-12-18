package okio.hyprmx;

import com.mintegral.msdk.base.utils.CommonMD5;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class HashingSource extends ForwardingSource {
    private final MessageDigest a;
    private final Mac b;

    public static HashingSource md5(Source source) {
        return new HashingSource(source, CommonMD5.TAG);
    }

    public static HashingSource sha1(Source source) {
        return new HashingSource(source, "SHA-1");
    }

    public static HashingSource sha256(Source source) {
        return new HashingSource(source, "SHA-256");
    }

    public static HashingSource hmacSha1(Source source, ByteString key) {
        return new HashingSource(source, key, "HmacSHA1");
    }

    public static HashingSource hmacSha256(Source source, ByteString key) {
        return new HashingSource(source, key, "HmacSHA256");
    }

    private HashingSource(Source source, String algorithm) {
        super(source);
        try {
            this.a = MessageDigest.getInstance(algorithm);
            this.b = null;
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError();
        }
    }

    private HashingSource(Source source, ByteString key, String algorithm) {
        super(source);
        try {
            this.b = Mac.getInstance(algorithm);
            this.b.init(new SecretKeySpec(key.toByteArray(), algorithm));
            this.a = null;
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError();
        }
    }

    @Override // okio.hyprmx.ForwardingSource, okio.hyprmx.Source
    public final long read(Buffer sink, long byteCount) throws IOException {
        long j = super.read(sink, byteCount);
        if (j != -1) {
            long j2 = sink.b - j;
            long j3 = sink.b;
            d dVar = sink.a;
            while (j3 > j2) {
                dVar = dVar.g;
                j3 -= (long) (dVar.c - dVar.b);
            }
            while (true) {
                long j4 = j2;
                if (j3 >= sink.b) {
                    break;
                }
                int i = (int) ((((long) dVar.b) + j4) - j3);
                if (this.a != null) {
                    this.a.update(dVar.a, i, dVar.c - i);
                } else {
                    this.b.update(dVar.a, i, dVar.c - i);
                }
                j2 = ((long) (dVar.c - dVar.b)) + j3;
                dVar = dVar.f;
                j3 = j2;
            }
        }
        return j;
    }

    public final ByteString hash() {
        return ByteString.of(this.a != null ? this.a.digest() : this.b.doFinal());
    }
}
