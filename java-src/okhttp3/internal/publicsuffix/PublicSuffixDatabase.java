package okhttp3.internal.publicsuffix;

import com.outfit7.talkingfriends.InterstitialTransitionScene;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.net.IDN;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes.dex */
public final class PublicSuffixDatabase {
    private static final String[] EMPTY_RULE = null;
    private static final byte EXCEPTION_MARKER = 33;
    private static final String[] PREVAILING_RULE = null;
    public static final String PUBLIC_SUFFIX_RESOURCE = "publicsuffixes.gz";
    private static final byte[] WILDCARD_LABEL = null;
    private static final PublicSuffixDatabase instance = null;
    private byte[] publicSuffixExceptionListBytes;
    private byte[] publicSuffixListBytes;
    private final AtomicBoolean listRead = new AtomicBoolean(false);
    private final CountDownLatch readCompleteLatch = new CountDownLatch(1);

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;-><clinit>()V");
            safedk_PublicSuffixDatabase_clinit_ff7a2ed7fcf587848427f0d17a6b2fc9();
            startTimeStats.stopMeasure("Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;-><clinit>()V");
        }
    }

    public static void safedk_BufferedSource_readFully_260a1e526b5cbc4e8c9b78449dc7032d(BufferedSource p0, byte[] p1) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readFully([B)V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readFully([B)V");
            p0.readFully(p1);
            startTimeStats.stopMeasure("Lokio/BufferedSource;->readFully([B)V");
        }
    }

    public static int safedk_BufferedSource_readInt_6ba60d3168e547ae2d900c2e2f350cc0(BufferedSource p0) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readInt()I");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readInt()I");
        int i = p0.readInt();
        startTimeStats.stopMeasure("Lokio/BufferedSource;->readInt()I");
        return i;
    }

    public static GzipSource safedk_GzipSource_init_bdfb413d7141b1cd3c0cf2515278aa71(Source p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/GzipSource;-><init>(Lokio/Source;)V");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/GzipSource;-><init>(Lokio/Source;)V");
        GzipSource gzipSource = new GzipSource(p0);
        startTimeStats.stopMeasure("Lokio/GzipSource;-><init>(Lokio/Source;)V");
        return gzipSource;
    }

    public static BufferedSource safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(Source p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
        BufferedSource bufferedSourceBuffer = Okio.buffer(p0);
        startTimeStats.stopMeasure("Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
        return bufferedSourceBuffer;
    }

    public static Source safedk_Okio_source_4e244d649efa73122c1d44f04e88b415(InputStream p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Okio;->source(Ljava/io/InputStream;)Lokio/Source;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Okio;->source(Ljava/io/InputStream;)Lokio/Source;");
        Source source = Okio.source(p0);
        startTimeStats.stopMeasure("Lokio/Okio;->source(Ljava/io/InputStream;)Lokio/Source;");
        return source;
    }

    static void safedk_PublicSuffixDatabase_clinit_ff7a2ed7fcf587848427f0d17a6b2fc9() {
        WILDCARD_LABEL = new byte[]{42};
        EMPTY_RULE = new String[0];
        PREVAILING_RULE = new String[]{InterstitialTransitionScene.SCENE_WILDCARD};
        instance = new PublicSuffixDatabase();
    }

    public static PublicSuffixDatabase get() {
        return instance;
    }

    public String getEffectiveTldPlusOne(String domain) {
        int firstLabelOffset;
        if (domain == null) {
            throw new NullPointerException("domain == null");
        }
        String unicodeDomain = IDN.toUnicode(domain);
        String[] domainLabels = unicodeDomain.split("\\.");
        String[] rule = findMatchingRule(domainLabels);
        if (domainLabels.length == rule.length && rule[0].charAt(0) != '!') {
            return null;
        }
        if (rule[0].charAt(0) == '!') {
            firstLabelOffset = domainLabels.length - rule.length;
        } else {
            firstLabelOffset = domainLabels.length - (rule.length + 1);
        }
        StringBuilder effectiveTldPlusOne = new StringBuilder();
        String[] punycodeLabels = domain.split("\\.");
        for (int i = firstLabelOffset; i < punycodeLabels.length; i++) {
            effectiveTldPlusOne.append(punycodeLabels[i]).append('.');
        }
        effectiveTldPlusOne.deleteCharAt(effectiveTldPlusOne.length() - 1);
        return effectiveTldPlusOne.toString();
    }

    private String[] findMatchingRule(String[] domainLabels) {
        String[] exactRuleLabels;
        String[] wildcardRuleLabels;
        if (!this.listRead.get() && this.listRead.compareAndSet(false, true)) {
            readTheList();
        } else {
            try {
                this.readCompleteLatch.await();
            } catch (InterruptedException e) {
            }
        }
        synchronized (this) {
            if (this.publicSuffixListBytes == null) {
                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
            }
        }
        byte[][] domainLabelsUtf8Bytes = new byte[domainLabels.length][];
        for (int i = 0; i < domainLabels.length; i++) {
            domainLabelsUtf8Bytes[i] = domainLabels[i].getBytes(Util.UTF_8);
        }
        String exactMatch = null;
        for (int i2 = 0; i2 < domainLabelsUtf8Bytes.length; i2++) {
            String rule = binarySearchBytes(this.publicSuffixListBytes, domainLabelsUtf8Bytes, i2);
            if (rule != null) {
                exactMatch = rule;
                break;
            }
        }
        String wildcardMatch = null;
        if (domainLabelsUtf8Bytes.length > 1) {
            byte[][] labelsWithWildcard = (byte[][]) domainLabelsUtf8Bytes.clone();
            for (int labelIndex = 0; labelIndex < labelsWithWildcard.length - 1; labelIndex++) {
                labelsWithWildcard[labelIndex] = WILDCARD_LABEL;
                String rule2 = binarySearchBytes(this.publicSuffixListBytes, labelsWithWildcard, labelIndex);
                if (rule2 != null) {
                    wildcardMatch = rule2;
                    break;
                }
            }
        }
        String exception = null;
        if (wildcardMatch != null) {
            for (int labelIndex2 = 0; labelIndex2 < domainLabelsUtf8Bytes.length - 1; labelIndex2++) {
                String rule3 = binarySearchBytes(this.publicSuffixExceptionListBytes, domainLabelsUtf8Bytes, labelIndex2);
                if (rule3 != null) {
                    exception = rule3;
                    break;
                }
            }
        }
        if (exception != null) {
            return ("!" + exception).split("\\.");
        }
        if (exactMatch == null && wildcardMatch == null) {
            return PREVAILING_RULE;
        }
        if (exactMatch != null) {
            exactRuleLabels = exactMatch.split("\\.");
        } else {
            exactRuleLabels = EMPTY_RULE;
        }
        if (wildcardMatch != null) {
            wildcardRuleLabels = wildcardMatch.split("\\.");
        } else {
            wildcardRuleLabels = EMPTY_RULE;
        }
        if (exactRuleLabels.length <= wildcardRuleLabels.length) {
            String[] exactRuleLabels2 = wildcardRuleLabels;
            return exactRuleLabels2;
        }
        return exactRuleLabels;
    }

    private static String binarySearchBytes(byte[] bytesToSearch, byte[][] labels, int labelIndex) {
        int byte0;
        int compareResult;
        int low = 0;
        int high = bytesToSearch.length;
        while (low < high) {
            int mid = (low + high) / 2;
            while (mid > -1 && bytesToSearch[mid] != 10) {
                mid--;
            }
            int mid2 = mid + 1;
            int end = 1;
            while (bytesToSearch[mid2 + end] != 10) {
                end++;
            }
            int publicSuffixLength = (mid2 + end) - mid2;
            int currentLabelIndex = labelIndex;
            int currentLabelByteIndex = 0;
            int publicSuffixByteIndex = 0;
            boolean expectDot = false;
            while (true) {
                if (expectDot) {
                    byte0 = 46;
                    expectDot = false;
                } else {
                    byte0 = labels[currentLabelIndex][currentLabelByteIndex] & 255;
                }
                int byte1 = bytesToSearch[mid2 + publicSuffixByteIndex] & 255;
                compareResult = byte0 - byte1;
                if (compareResult != 0) {
                    break;
                }
                publicSuffixByteIndex++;
                currentLabelByteIndex++;
                if (publicSuffixByteIndex == publicSuffixLength) {
                    break;
                }
                if (labels[currentLabelIndex].length == currentLabelByteIndex) {
                    if (currentLabelIndex == labels.length - 1) {
                        break;
                    }
                    currentLabelIndex++;
                    currentLabelByteIndex = -1;
                    expectDot = true;
                }
            }
            if (compareResult < 0) {
                high = mid2 - 1;
            } else if (compareResult > 0) {
                low = mid2 + end + 1;
            } else {
                int publicSuffixBytesLeft = publicSuffixLength - publicSuffixByteIndex;
                int labelBytesLeft = labels[currentLabelIndex].length - currentLabelByteIndex;
                for (int i = currentLabelIndex + 1; i < labels.length; i++) {
                    labelBytesLeft += labels[i].length;
                }
                if (labelBytesLeft < publicSuffixBytesLeft) {
                    high = mid2 - 1;
                } else if (labelBytesLeft > publicSuffixBytesLeft) {
                    low = mid2 + end + 1;
                } else {
                    String match = new String(bytesToSearch, mid2, publicSuffixLength, Util.UTF_8);
                    return match;
                }
            }
        }
        return null;
    }

    private void readTheList() {
        byte[] publicSuffixListBytes = null;
        byte[] publicSuffixExceptionListBytes = null;
        InputStream is = PublicSuffixDatabase.class.getClassLoader().getResourceAsStream("publicsuffixes.gz");
        if (is != null) {
            BufferedSource bufferedSource = safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(safedk_GzipSource_init_bdfb413d7141b1cd3c0cf2515278aa71(safedk_Okio_source_4e244d649efa73122c1d44f04e88b415(is)));
            try {
                try {
                    int totalBytes = safedk_BufferedSource_readInt_6ba60d3168e547ae2d900c2e2f350cc0(bufferedSource);
                    publicSuffixListBytes = new byte[totalBytes];
                    safedk_BufferedSource_readFully_260a1e526b5cbc4e8c9b78449dc7032d(bufferedSource, publicSuffixListBytes);
                    int totalExceptionBytes = safedk_BufferedSource_readInt_6ba60d3168e547ae2d900c2e2f350cc0(bufferedSource);
                    publicSuffixExceptionListBytes = new byte[totalExceptionBytes];
                    safedk_BufferedSource_readFully_260a1e526b5cbc4e8c9b78449dc7032d(bufferedSource, publicSuffixExceptionListBytes);
                    Util.closeQuietly(bufferedSource);
                } catch (IOException e) {
                    Platform.get().log(5, "Failed to read public suffix list", e);
                    publicSuffixListBytes = null;
                    publicSuffixExceptionListBytes = null;
                    Util.closeQuietly(bufferedSource);
                }
            } catch (Throwable th) {
                Util.closeQuietly(bufferedSource);
                throw th;
            }
        }
        synchronized (this) {
            this.publicSuffixListBytes = publicSuffixListBytes;
            this.publicSuffixExceptionListBytes = publicSuffixExceptionListBytes;
        }
        this.readCompleteLatch.countDown();
    }

    void setListBytes(byte[] publicSuffixListBytes, byte[] publicSuffixExceptionListBytes) {
        this.publicSuffixListBytes = publicSuffixListBytes;
        this.publicSuffixExceptionListBytes = publicSuffixExceptionListBytes;
        this.listRead.set(true);
        this.readCompleteLatch.countDown();
    }
}
