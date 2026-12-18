package com.mopub.nativeads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DataSpec;
import com.google.android.exoplayer.upstream.DefaultHttpDataSource;
import com.google.android.exoplayer.upstream.HttpDataSource;
import com.google.android.exoplayer.upstream.TransferListener;
import com.google.android.exoplayer.util.Predicate;
import com.mopub.common.CacheService;
import com.mopub.common.Preconditions;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.event.BaseEvent;
import com.mopub.common.event.Event;
import com.mopub.common.event.EventDetails;
import com.mopub.common.event.MoPubEvents;
import com.mopub.common.logging.MoPubLog;
import java.io.IOException;
import java.util.TreeSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class HttpDiskCompositeDataSource implements DataSource {

    @VisibleForTesting
    static final int BLOCK_SIZE = 512000;

    @VisibleForTesting
    static final String EXPECTED_FILE_SIZE_KEY_PREFIX = "expectedsize-";
    private static final int HTTP_RESPONSE_REQUESTED_RANGE_NOT_SATISFIABLE = 416;

    @VisibleForTesting
    static final String INTERVALS_KEY_PREFIX = "intervals-sorted-";
    private static final String LENGTH = "length";

    @VisibleForTesting
    static final int LENGTH_UNBOUNDED = -1;
    private static final String START = "start";

    @Nullable
    private byte[] mCachedBytes;
    private int mDataBlockOffset;

    @Nullable
    private DataSpec mDataSpec;

    @Nullable
    private final EventDetails mEventDetails;

    @Nullable
    private Integer mExpectedFileLength;
    private boolean mHasLoggedDownloadStart;

    @NonNull
    private final HttpDataSource mHttpDataSource;

    @NonNull
    private final TreeSet<IntInterval> mIntervals;
    private boolean mIsDirty;
    private boolean mIsHttpSourceOpen;

    @Nullable
    private String mKey;
    private int mSegment;
    private int mStartInDataBlock;
    private int mStartInFile;

    public HttpDiskCompositeDataSource(@NonNull Context context, @NonNull String userAgent, @Nullable EventDetails eventDetails) {
        this(context, userAgent, eventDetails, new DefaultHttpDataSource(userAgent, (Predicate) null, (TransferListener) null, 8000, 8000, false));
    }

    @VisibleForTesting
    HttpDiskCompositeDataSource(@NonNull Context context, @NonNull String userAgent, @Nullable EventDetails eventDetails, @NonNull HttpDataSource httpDataSource) {
        this.mExpectedFileLength = null;
        this.mHttpDataSource = httpDataSource;
        CacheService.initialize(context);
        this.mIntervals = new TreeSet<>();
        this.mEventDetails = eventDetails;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.android.exoplayer.upstream.HttpDataSource$InvalidResponseCodeException */
    public long open(@NonNull DataSpec dataSpec) throws IOException, HttpDataSource.InvalidResponseCodeException {
        long lengthToUse;
        Preconditions.checkNotNull(dataSpec);
        if (dataSpec.uri == null) {
            return -1L;
        }
        this.mIsDirty = false;
        this.mDataSpec = dataSpec;
        this.mKey = dataSpec.uri.toString();
        if (this.mKey == null) {
            return -1L;
        }
        this.mStartInFile = (int) dataSpec.absoluteStreamPosition;
        this.mSegment = this.mStartInFile / BLOCK_SIZE;
        this.mCachedBytes = CacheService.getFromDiskCache(this.mSegment + this.mKey);
        this.mStartInDataBlock = this.mStartInFile % BLOCK_SIZE;
        this.mDataBlockOffset = 0;
        this.mExpectedFileLength = getExpectedFileLengthFromDisk(this.mKey);
        populateIntervalsFromDisk(this.mKey, this.mIntervals);
        int mDataRequestStartPoint = getFirstContiguousPointAfter(this.mStartInFile, this.mIntervals);
        if (this.mCachedBytes == null) {
            this.mCachedBytes = new byte[BLOCK_SIZE];
            if (mDataRequestStartPoint > this.mStartInFile) {
                MoPubLog.d("Cache segment " + this.mSegment + " was evicted. Invalidating cache");
                this.mIntervals.clear();
                mDataRequestStartPoint = (int) dataSpec.absoluteStreamPosition;
            }
        }
        if (this.mExpectedFileLength != null && mDataRequestStartPoint == this.mExpectedFileLength.intValue()) {
            if (dataSpec.length == -1) {
                return this.mExpectedFileLength.intValue() - this.mStartInFile;
            }
            long size = dataSpec.length;
            return size;
        }
        if (this.mDataSpec.length == -1) {
            lengthToUse = -1;
        } else {
            lengthToUse = this.mDataSpec.length - ((long) (mDataRequestStartPoint - this.mStartInFile));
        }
        DataSpec modifiedDataSpec = new DataSpec(dataSpec.uri, mDataRequestStartPoint, lengthToUse, dataSpec.key, dataSpec.flags);
        try {
            long size2 = this.mHttpDataSource.open(modifiedDataSpec);
            if (this.mExpectedFileLength == null && lengthToUse == -1) {
                this.mExpectedFileLength = Integer.valueOf((int) (((long) this.mStartInFile) + size2));
                CacheService.putToDiskCache(EXPECTED_FILE_SIZE_KEY_PREFIX + this.mKey, String.valueOf(this.mExpectedFileLength).getBytes());
            }
            this.mIsHttpSourceOpen = true;
            if (!this.mHasLoggedDownloadStart) {
                MoPubEvents.log(Event.createEventFromDetails(BaseEvent.Name.DOWNLOAD_START, BaseEvent.Category.NATIVE_VIDEO, BaseEvent.SamplingRate.NATIVE_VIDEO, this.mEventDetails));
                this.mHasLoggedDownloadStart = true;
                return size2;
            }
            return size2;
        } catch (HttpDataSource.InvalidResponseCodeException e) {
            if (e.responseCode == HTTP_RESPONSE_REQUESTED_RANGE_NOT_SATISFIABLE) {
                long size3 = this.mExpectedFileLength == null ? mDataRequestStartPoint - this.mStartInFile : this.mExpectedFileLength.intValue() - this.mStartInFile;
                this.mIsHttpSourceOpen = false;
                return size3;
            }
            throw e;
        }
    }

    private static void populateIntervalsFromDisk(@NonNull String key, @NonNull TreeSet<IntInterval> intervals) {
        Preconditions.checkNotNull(key);
        Preconditions.checkNotNull(intervals);
        intervals.clear();
        byte[] intervalsFromDisk = CacheService.getFromDiskCache(INTERVALS_KEY_PREFIX + key);
        if (intervalsFromDisk != null) {
            String intervalsStringData = new String(intervalsFromDisk);
            try {
                JSONArray jsonIntervalArray = new JSONArray(intervalsStringData);
                for (int i = 0; i < jsonIntervalArray.length(); i++) {
                    JSONObject jsonInterval = new JSONObject((String) jsonIntervalArray.get(i));
                    intervals.add(new IntInterval(jsonInterval.getInt("start"), jsonInterval.getInt(LENGTH)));
                }
            } catch (ClassCastException e) {
                MoPubLog.d("clearing cache since unable to read json data");
                intervals.clear();
            } catch (JSONException e2) {
                MoPubLog.d("clearing cache since invalid json intervals found", e2);
                intervals.clear();
            }
        }
    }

    private static Integer getExpectedFileLengthFromDisk(@NonNull String key) {
        Preconditions.checkNotNull(key);
        byte[] maxSizeByteArray = CacheService.getFromDiskCache(EXPECTED_FILE_SIZE_KEY_PREFIX + key);
        if (maxSizeByteArray == null) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(new String(maxSizeByteArray)));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public void close() throws IOException {
        if (!TextUtils.isEmpty(this.mKey) && this.mCachedBytes != null) {
            CacheService.putToDiskCache(this.mSegment + this.mKey, this.mCachedBytes);
            addNewInterval(this.mIntervals, this.mStartInFile, this.mDataBlockOffset);
            writeIntervalsToDisk(this.mIntervals, this.mKey);
            if (this.mIsDirty && this.mExpectedFileLength != null && getFirstContiguousPointAfter(0, this.mIntervals) == this.mExpectedFileLength.intValue()) {
                MoPubEvents.log(Event.createEventFromDetails(BaseEvent.Name.DOWNLOAD_FINISHED, BaseEvent.Category.NATIVE_VIDEO, BaseEvent.SamplingRate.NATIVE_VIDEO, this.mEventDetails));
            }
        }
        this.mCachedBytes = null;
        this.mHttpDataSource.close();
        this.mIsHttpSourceOpen = false;
        this.mStartInFile = 0;
        this.mDataBlockOffset = 0;
        this.mStartInDataBlock = 0;
        this.mExpectedFileLength = null;
        this.mIsDirty = false;
    }

    private static void writeIntervalsToDisk(@NonNull TreeSet<IntInterval> intervals, @NonNull String key) {
        Preconditions.checkNotNull(intervals);
        Preconditions.checkNotNull(key);
        JSONArray jsonIntervals = new JSONArray();
        for (IntInterval interval : intervals) {
            jsonIntervals.put(interval);
        }
        CacheService.putToDiskCache(INTERVALS_KEY_PREFIX + key, jsonIntervals.toString().getBytes());
    }

    public int read(byte[] buffer, int offset, int length) throws IOException {
        if (length > BLOCK_SIZE) {
            MoPubLog.d("Reading more than the block size (512000 bytes) at once is not possible. length = " + length);
            return -1;
        }
        if (this.mDataSpec == null) {
            MoPubLog.d("Unable to read from data source when no spec provided");
            return -1;
        }
        if (this.mCachedBytes == null) {
            MoPubLog.d("No cache set up. Call open before read.");
            return -1;
        }
        int bytesAvailableInCurrentBlock = (BLOCK_SIZE - this.mStartInDataBlock) - this.mDataBlockOffset;
        int farthestContiguousPoint = getFirstContiguousPointAfter(this.mStartInFile + this.mDataBlockOffset, this.mIntervals);
        int validBytesLeftInCache = (farthestContiguousPoint - this.mStartInFile) - this.mDataBlockOffset;
        int bytesToRead = Math.min(validBytesLeftInCache, length);
        int bytesReadFromDisk = 0;
        if (areBytesAvailableInCache(farthestContiguousPoint, this.mStartInFile, this.mDataBlockOffset)) {
            if (bytesToRead <= bytesAvailableInCurrentBlock) {
                System.arraycopy(this.mCachedBytes, this.mStartInDataBlock + this.mDataBlockOffset, buffer, offset, bytesToRead);
                this.mDataBlockOffset += bytesToRead;
                bytesReadFromDisk = 0 + bytesToRead;
            } else {
                System.arraycopy(this.mCachedBytes, this.mStartInDataBlock + this.mDataBlockOffset, buffer, offset, bytesAvailableInCurrentBlock);
                this.mDataBlockOffset += bytesAvailableInCurrentBlock;
                bytesReadFromDisk = 0 + bytesAvailableInCurrentBlock;
                writeCacheToDiskAndClearVariables();
                this.mCachedBytes = CacheService.getFromDiskCache(this.mSegment + this.mKey);
                if (this.mCachedBytes == null) {
                    MoPubLog.d("Unexpected cache miss. Invalidating cache");
                    this.mIntervals.clear();
                    this.mCachedBytes = new byte[BLOCK_SIZE];
                    this.mHttpDataSource.close();
                    this.mHttpDataSource.open(new DataSpec(this.mDataSpec.uri, this.mStartInFile + this.mDataBlockOffset, -1L, this.mDataSpec.key, this.mDataSpec.flags));
                    this.mIsHttpSourceOpen = true;
                } else {
                    System.arraycopy(this.mCachedBytes, this.mStartInDataBlock + this.mDataBlockOffset, buffer, offset + bytesReadFromDisk, bytesToRead - bytesReadFromDisk);
                    this.mDataBlockOffset += bytesToRead - bytesReadFromDisk;
                    bytesReadFromDisk = bytesToRead;
                }
            }
        }
        int bytesToReadFromNetwork = length - bytesReadFromDisk;
        if (bytesToReadFromNetwork > 0) {
            this.mIsDirty = true;
            if (!this.mIsHttpSourceOpen) {
                MoPubLog.d("end of cache reached. No http source open");
                return -1;
            }
            int bytesReadFromNetwork = this.mHttpDataSource.read(buffer, offset + bytesReadFromDisk, bytesToReadFromNetwork);
            int bytesAvailableInCurrentBlockForNetwork = (BLOCK_SIZE - this.mStartInDataBlock) - this.mDataBlockOffset;
            if (bytesAvailableInCurrentBlockForNetwork < bytesReadFromNetwork) {
                System.arraycopy(buffer, offset + bytesReadFromDisk, this.mCachedBytes, this.mStartInDataBlock + this.mDataBlockOffset, bytesAvailableInCurrentBlockForNetwork);
                this.mDataBlockOffset += bytesAvailableInCurrentBlockForNetwork;
                writeCacheToDiskAndClearVariables();
                this.mCachedBytes = CacheService.getFromDiskCache(this.mSegment + this.mKey);
                if (this.mCachedBytes == null) {
                    this.mCachedBytes = new byte[BLOCK_SIZE];
                }
                System.arraycopy(buffer, offset + bytesAvailableInCurrentBlockForNetwork + bytesReadFromDisk, this.mCachedBytes, this.mStartInDataBlock + this.mDataBlockOffset, bytesReadFromNetwork - bytesAvailableInCurrentBlockForNetwork);
                this.mDataBlockOffset += bytesReadFromNetwork - bytesAvailableInCurrentBlockForNetwork;
            } else {
                System.arraycopy(buffer, offset + bytesReadFromDisk, this.mCachedBytes, this.mStartInDataBlock + this.mDataBlockOffset, bytesReadFromNetwork);
                this.mDataBlockOffset += bytesReadFromNetwork;
            }
            return bytesReadFromDisk + bytesReadFromNetwork;
        }
        return bytesReadFromDisk;
    }

    private static boolean areBytesAvailableInCache(int farthestContiguousPoint, int startInFile, int dataBlockOffset) {
        return farthestContiguousPoint > startInFile + dataBlockOffset;
    }

    private void writeCacheToDiskAndClearVariables() {
        CacheService.putToDiskCache(this.mSegment + this.mKey, this.mCachedBytes);
        addNewInterval(this.mIntervals, this.mStartInFile, this.mDataBlockOffset);
        this.mStartInDataBlock = 0;
        this.mStartInFile += this.mDataBlockOffset;
        this.mDataBlockOffset = 0;
        this.mSegment = this.mStartInFile / BLOCK_SIZE;
    }

    @VisibleForTesting
    static int getFirstContiguousPointAfter(int point, @NonNull TreeSet<IntInterval> intervals) {
        Preconditions.checkNotNull(intervals);
        int lastContiguousPoint = point;
        for (IntInterval interval : intervals) {
            if (interval.getStart() <= lastContiguousPoint) {
                lastContiguousPoint = Math.max(lastContiguousPoint, interval.getStart() + interval.getLength());
            }
        }
        return lastContiguousPoint;
    }

    @VisibleForTesting
    static void addNewInterval(@NonNull TreeSet<IntInterval> intervals, int start, int length) {
        Preconditions.checkNotNull(intervals);
        if (getFirstContiguousPointAfter(start, intervals) < start + length) {
            intervals.add(new IntInterval(start, length));
        }
    }
}
