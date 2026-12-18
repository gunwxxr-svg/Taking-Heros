package okio.hyprmx;

import com.google.android.gms.common.util.AndroidUtilsLight;
import com.mintegral.msdk.base.utils.CommonMD5;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class HashingSink extends ForwardingSink {

    @Nullable
    private final MessageDigest a;

    @Nullable
    private final Mac b;

    public static HashingSink md5(Sink sink) {
        return new HashingSink(sink, CommonMD5.TAG);
    }

    public static HashingSink sha1(Sink sink) {
        return new HashingSink(sink, "SHA-1");
    }

    public static HashingSink sha256(Sink sink) {
        return new HashingSink(sink, "SHA-256");
    }

    public static HashingSink sha512(Sink sink) {
        return new HashingSink(sink, AndroidUtilsLight.DIGEST_ALGORITHM_SHA512);
    }

    public static HashingSink hmacSha1(Sink sink, ByteString key) {
        return new HashingSink(sink, key, "HmacSHA1");
    }

    public static HashingSink hmacSha256(Sink sink, ByteString key) {
        return new HashingSink(sink, key, "HmacSHA256");
    }

    public static HashingSink hmacSha512(Sink sink, ByteString key) {
        return new HashingSink(sink, key, "HmacSHA512");
    }

    private HashingSink(Sink sink, String algorithm) {
        super(sink);
        try {
            this.a = MessageDigest.getInstance(algorithm);
            this.b = null;
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError();
        }
    }

    private HashingSink(Sink sink, ByteString key, String algorithm) {
        super(sink);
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

    @Override // okio.hyprmx.ForwardingSink, okio.hyprmx.Sink
    public final void write(Buffer source, long byteCount) throws IOException {
        long j = 0;
        g.a(source.b, 0L, byteCount);
        d dVar = source.a;
        while (j < byteCount) {
            int iMin = (int) Math.min(byteCount - j, dVar.c - dVar.b);
            if (this.a != null) {
                this.a.update(dVar.a, dVar.b, iMin);
            } else {
                this.b.update(dVar.a, dVar.b, iMin);
            }
            j += (long) iMin;
            dVar = dVar.f;
        }
        super.write(source, byteCount);
    }

    public final ByteString hash() {
        return ByteString.of(this.a != null ? this.a.digest() : this.b.doFinal());
    }
}
