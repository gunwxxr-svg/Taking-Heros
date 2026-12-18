package o7.org.nexage.sourcekit.vast.processor;

import android.text.TextUtils;
import com.outfit7.funnetworks.util.Logger;
import java.util.List;
import mf.org.apache.xerces.impl.Constants;
import o7.org.nexage.sourcekit.VideoType;
import o7.org.nexage.sourcekit.util.DefaultMediaPicker;
import o7.org.nexage.sourcekit.vast.model.VASTMediaFile;
import o7.org.nexage.sourcekit.vast.model.VASTModel;

/* JADX INFO: loaded from: classes2.dex */
public class VASTModelPostValidator {
    private static final String TAG = Logger.createTag(VASTModelPostValidator.class);

    public static boolean validate(VASTModel model, VASTMediaPicker mediaPicker, VideoType videoType) {
        Logger.debug(TAG, Constants.DOM_VALIDATE);
        if (!validateModel(model, videoType)) {
            Logger.debug(TAG, "Validator returns: not valid (invalid model)");
            return false;
        }
        boolean isValid = false;
        if (mediaPicker != null) {
            List<VASTMediaFile> mediaFiles = model.getMediaFiles();
            VASTMediaFile mediaFile = mediaPicker.pickVideo(mediaFiles, videoType);
            if (mediaFile != null) {
                String url = mediaFile.getValue();
                if (!TextUtils.isEmpty(url)) {
                    isValid = true;
                    model.setPickedMediaFileURL(url);
                    model.setMediaFileGeometry(mediaFile.getWidth().intValue(), mediaFile.getHeight().intValue());
                    Logger.debug(TAG, "mediaPicker selected mediaFile with URL %s", (Object) url);
                }
            }
        } else {
            Logger.warning(TAG, "mediaPicker: We don't have a compatible media file to play");
        }
        Logger.debug(TAG, "Validator returns: %s", (Object) (isValid ? "valid" : "not valid (no media file)"));
        return isValid;
    }

    private static boolean validateModel(VASTModel model, VideoType videoType) {
        Logger.debug(TAG, "validateModel");
        boolean isValid = true;
        List<String> impressions = model.getImpressions();
        model.setIsVpaid(false);
        List<VASTMediaFile> mediaFiles = model.getMediaFiles();
        if (mediaFiles == null || mediaFiles.size() == 0) {
            Logger.debug(TAG, "Validator error: mediaFile list invalid");
            return false;
        }
        if (videoType != null && !videoType.vpaidRestricted()) {
            Logger.debug("==800=", "VASTMediaFileListSize = %s", (Object) Integer.valueOf(mediaFiles.size()));
            for (VASTMediaFile vmf : mediaFiles) {
                if (Logger.isDebugEnabled()) {
                    Logger.debug("==800==", "VASTMediaApiFramework = %s", !TextUtils.isEmpty(vmf.getApiFramework()) ? Boolean.valueOf(vmf.getApiFramework().equals("VPAID")) : "null");
                    Logger.debug("==800==", "VPAIDhasContent = %s", (Object) Boolean.valueOf(!TextUtils.isEmpty(vmf.getValue())));
                }
                if (!TextUtils.isEmpty(vmf.getApiFramework()) && vmf.getApiFramework().equals("VPAID") && vmf.getType().matches(DefaultMediaPicker.SUPPORTED_VPAID_TYPE_REGEX)) {
                    model.setIsVpaid(true);
                }
            }
        }
        Logger.debug("==800==", "IsVPAID = %s", (Object) Boolean.valueOf(model.isVpaid()));
        if (!model.isVpaid() && (impressions == null || impressions.size() == 0)) {
            isValid = false;
        }
        return isValid;
    }
}
