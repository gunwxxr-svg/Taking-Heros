package o7.org.nexage.sourcekit.mraid.properties;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.sdk.constants.Constants;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class MRAIDResizeProperties {
    public static final int CUSTOM_CLOSE_POSITION_BOTTOM_CENTER = 5;
    public static final int CUSTOM_CLOSE_POSITION_BOTTOM_LEFT = 4;
    public static final int CUSTOM_CLOSE_POSITION_BOTTOM_RIGHT = 6;
    public static final int CUSTOM_CLOSE_POSITION_CENTER = 3;
    public static final int CUSTOM_CLOSE_POSITION_TOP_CENTER = 1;
    public static final int CUSTOM_CLOSE_POSITION_TOP_LEFT = 0;
    public static final int CUSTOM_CLOSE_POSITION_TOP_RIGHT = 2;
    public boolean allowOffscreen;
    public int customClosePosition;
    public int height;
    public int offsetX;
    public int offsetY;
    public int width;

    public MRAIDResizeProperties() {
        this(0, 0, 0, 0, 2, true);
    }

    public MRAIDResizeProperties(int width, int height, int offsetX, int offsetY, int customClosePosition, boolean allowOffscreen) {
        this.width = width;
        this.height = height;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.customClosePosition = customClosePosition;
        this.allowOffscreen = allowOffscreen;
    }

    public static int customClosePositionFromString(String name) {
        List<String> names = Arrays.asList(Constants.ForceClosePosition.TOP_LEFT, "top-center", Constants.ForceClosePosition.TOP_RIGHT, TtmlNode.CENTER, Constants.ForceClosePosition.BOTTOM_LEFT, "bottom-center", Constants.ForceClosePosition.BOTTOM_RIGHT);
        int idx = names.indexOf(name);
        if (idx != -1) {
            return idx;
        }
        return 2;
    }
}
