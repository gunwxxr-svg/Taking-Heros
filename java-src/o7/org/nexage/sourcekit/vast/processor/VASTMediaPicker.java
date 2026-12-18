package o7.org.nexage.sourcekit.vast.processor;

import java.util.List;
import o7.org.nexage.sourcekit.VideoType;
import o7.org.nexage.sourcekit.vast.model.VASTMediaFile;

/* JADX INFO: loaded from: classes2.dex */
public interface VASTMediaPicker {
    VASTMediaFile pickVideo(List<VASTMediaFile> list, VideoType videoType);
}
