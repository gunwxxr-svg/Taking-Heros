package o7.org.nexage.sourcekit.util;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.outfit7.funnetworks.util.Logger;
import java.math.BigInteger;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import o7.org.nexage.sourcekit.VideoType;
import o7.org.nexage.sourcekit.vast.model.VASTMediaFile;
import o7.org.nexage.sourcekit.vast.processor.VASTMediaPicker;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultMediaPicker implements VASTMediaPicker {
    public static final String SUPPORTED_VAST_TYPE_REGEX = "video/.*(?i)(mp4|3gpp|mp2t|webm|matroska)";
    public static final String SUPPORTED_VPAID_TYPE_REGEX = "application/javascript";
    private static final String TAG = Logger.createTag(DefaultMediaPicker.class);
    private static final int maxPixels = 5000;
    private Context context;
    private int deviceArea;
    private int deviceHeight;
    private int deviceWidth;

    public DefaultMediaPicker(Context context) {
        this.context = context;
        setDeviceWidthHeight();
    }

    public DefaultMediaPicker(int width, int height) {
        setDeviceWidthHeight(width, height);
    }

    @Override // o7.org.nexage.sourcekit.vast.processor.VASTMediaPicker
    public VASTMediaFile pickVideo(List<VASTMediaFile> mediaFiles, VideoType videoType) {
        if (mediaFiles == null || prefilterMediaFiles(mediaFiles) == 0) {
            return null;
        }
        Collections.sort(mediaFiles, new AreaComparator());
        return getBestMatch(mediaFiles, videoType);
    }

    private int prefilterMediaFiles(List<VASTMediaFile> mediaFiles) {
        Iterator<VASTMediaFile> iter = mediaFiles.iterator();
        while (iter.hasNext()) {
            VASTMediaFile mediaFile = iter.next();
            String type = mediaFile.getType();
            if (TextUtils.isEmpty(type)) {
                Logger.debug(TAG, "Validator error: mediaFile type empty");
                iter.remove();
            } else {
                BigInteger height = mediaFile.getHeight();
                if (height == null) {
                    mediaFile.setHeight(BigInteger.valueOf(0L));
                    Logger.debug(TAG, "mediaFile height null -> set 0");
                } else {
                    int videoHeight = height.intValue();
                    if (videoHeight < 0 || videoHeight >= 5000) {
                        Logger.debug(TAG, "Validator error: mediaFile height invalid: %s", (Object) Integer.valueOf(videoHeight));
                        iter.remove();
                    }
                }
                BigInteger width = mediaFile.getWidth();
                if (width == null) {
                    mediaFile.setWidth(BigInteger.valueOf(0L));
                    Logger.debug(TAG, "mediaFile width null -> set 0");
                } else {
                    int videoWidth = width.intValue();
                    if (videoWidth < 0 || videoWidth >= 5000) {
                        Logger.debug(TAG, "Validator error: mediaFile width invalid: %s", (Object) Integer.valueOf(videoWidth));
                        iter.remove();
                    }
                }
                String url = mediaFile.getValue();
                if (TextUtils.isEmpty(url)) {
                    Logger.debug(TAG, "Validator error: mediaFile url empty");
                    iter.remove();
                }
            }
        }
        return mediaFiles.size();
    }

    private void setDeviceWidthHeight() {
        DisplayMetrics metrics = this.context.getResources().getDisplayMetrics();
        this.deviceWidth = metrics.widthPixels;
        this.deviceHeight = metrics.heightPixels;
        this.deviceArea = this.deviceWidth * this.deviceHeight;
    }

    private void setDeviceWidthHeight(int width, int height) {
        this.deviceWidth = width;
        this.deviceHeight = height;
        this.deviceArea = this.deviceWidth * this.deviceHeight;
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class AreaComparator implements Comparator<VASTMediaFile> {
        private AreaComparator() {
        }

        @Override // java.util.Comparator
        public int compare(VASTMediaFile obj1, VASTMediaFile obj2) {
            int obj1Area = obj1.getWidth().intValue() * obj1.getHeight().intValue();
            int obj2Area = obj2.getWidth().intValue() * obj2.getHeight().intValue();
            int obj1Diff = Math.abs(obj1Area - DefaultMediaPicker.this.deviceArea);
            int obj2Diff = Math.abs(obj2Area - DefaultMediaPicker.this.deviceArea);
            Logger.verbose(DefaultMediaPicker.TAG, "AreaComparator: obj1:%s obj2:%s", Integer.valueOf(obj1Diff), Integer.valueOf(obj2Diff));
            if (obj1Diff < obj2Diff) {
                return -1;
            }
            if (obj1Diff > obj2Diff) {
                return 1;
            }
            return 0;
        }
    }

    private boolean isMediaFileCompatible(VASTMediaFile media) {
        return media.getType().matches(SUPPORTED_VAST_TYPE_REGEX);
    }

    private VASTMediaFile getBestMatch(List<VASTMediaFile> list, VideoType videoType) {
        Logger.debug(TAG, "getBestMatch");
        VASTMediaFile vastVideo = null;
        for (VASTMediaFile media : list) {
            if (videoType != null && !videoType.vpaidRestricted() && media.getType().matches(SUPPORTED_VPAID_TYPE_REGEX) && media.getApiFramework().equals("VPAID")) {
                if (Logger.isDebugEnabled()) {
                    Logger.debug("==800==", "mediaINFO = %s", (Object) media);
                    Logger.debug("==800==", "IsVpaidMediaFileCompatible = %s", (Object) Boolean.valueOf(media.getType().matches(SUPPORTED_VPAID_TYPE_REGEX)));
                    Logger.debug("==800==", "MediaFileMatchesVPAIDFramework = %s", (Object) Boolean.valueOf(media.getApiFramework().equals("VPAID")));
                    return media;
                }
                return media;
            }
            if (vastVideo == null && isMediaFileCompatible(media)) {
                vastVideo = media;
            }
        }
        return vastVideo;
    }
}
