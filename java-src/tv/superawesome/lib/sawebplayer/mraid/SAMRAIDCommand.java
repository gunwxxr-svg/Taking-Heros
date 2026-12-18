package tv.superawesome.lib.sawebplayer.mraid;

import com.ironsource.sdk.constants.Constants;
import com.my.target.aa;
import com.my.target.ab;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SAMRAIDCommand {
    private Command command;
    private Listener listener;
    private Map<String, String> params = new HashMap();

    /* JADX INFO: loaded from: classes3.dex */
    public interface Listener {
        void closeCommand();

        void createCalendarEventCommand(String str);

        void expandCommand(String str);

        void openCommand(String str);

        void playVideoCommand(String str);

        void resizeCommand();

        void setOrientationPropertiesCommand(boolean z, boolean z2);

        void setResizePropertiesCommand(int i, int i2, int i3, int i4, CustomClosePosition customClosePosition, boolean z);

        void storePictureCommand(String str);

        void useCustomCloseCommand(boolean z);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class Command {
        private static final /* synthetic */ Command[] $VALUES = null;
        public static final Command Close = null;
        public static final Command CreateCalendarEvent = null;
        public static final Command Expand = null;
        public static final Command None = null;
        public static final Command Open = null;
        public static final Command PlayVideo = null;
        public static final Command Resize = null;
        public static final Command SetOrientationProperties = null;
        public static final Command SetResizeProperties = null;
        public static final Command StorePicture = null;
        public static final Command UseCustomClose = null;

        static {
            Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/mraid/SAMRAIDCommand$Command;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/mraid/SAMRAIDCommand$Command;-><clinit>()V");
            safedk_SAMRAIDCommand$Command_clinit_ca2b9538226379a24e5073aab844aae3();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/mraid/SAMRAIDCommand$Command;-><clinit>()V");
        }

        private Command(String str, int i) {
            super(str, i);
        }

        public static Command valueOf(String name) {
            return (Command) Enum.valueOf(Command.class, name);
        }

        public static Command[] values() {
            return (Command[]) $VALUES.clone();
        }

        static void safedk_SAMRAIDCommand$Command_clinit_ca2b9538226379a24e5073aab844aae3() {
            None = new Command("None", 0);
            Close = new Command("Close", 1);
            CreateCalendarEvent = new Command("CreateCalendarEvent", 2);
            Expand = new Command("Expand", 3);
            Open = new Command("Open", 4);
            PlayVideo = new Command("PlayVideo", 5);
            Resize = new Command("Resize", 6);
            SetOrientationProperties = new Command("SetOrientationProperties", 7);
            SetResizeProperties = new Command("SetResizeProperties", 8);
            StorePicture = new Command("StorePicture", 9);
            UseCustomClose = new Command("UseCustomClose", 10);
            $VALUES = new Command[]{None, Close, CreateCalendarEvent, Expand, Open, PlayVideo, Resize, SetOrientationProperties, SetResizeProperties, StorePicture, UseCustomClose};
        }

        public static Command fromString(String command) {
            if (command == null) {
                return None;
            }
            switch (command) {
                case "close":
                    return Close;
                case "createCalendarEvent":
                    return CreateCalendarEvent;
                case "expand":
                    return Expand;
                case "open":
                    return Open;
                case "playVideo":
                    return PlayVideo;
                case "resize":
                    return Resize;
                case "setOrientationProperties":
                    return SetOrientationProperties;
                case "setResizeProperties":
                    return SetResizeProperties;
                case "storePicture":
                    return StorePicture;
                case "useCustomClose":
                    return UseCustomClose;
                default:
                    return None;
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class CustomClosePosition {
        private static final /* synthetic */ CustomClosePosition[] $VALUES = null;
        public static final CustomClosePosition Bottom_Center = null;
        public static final CustomClosePosition Bottom_Left = null;
        public static final CustomClosePosition Bottom_Right = null;
        public static final CustomClosePosition Center = null;
        public static final CustomClosePosition Top_Center = null;
        public static final CustomClosePosition Top_Left = null;
        public static final CustomClosePosition Top_Right = null;
        public static final CustomClosePosition Unavailable = null;

        static {
            Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/mraid/SAMRAIDCommand$CustomClosePosition;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/mraid/SAMRAIDCommand$CustomClosePosition;-><clinit>()V");
            safedk_SAMRAIDCommand$CustomClosePosition_clinit_39b7d07b607da18c89d9261b798ed53e();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/mraid/SAMRAIDCommand$CustomClosePosition;-><clinit>()V");
        }

        private CustomClosePosition(String str, int i) {
            super(str, i);
        }

        public static CustomClosePosition valueOf(String name) {
            return (CustomClosePosition) Enum.valueOf(CustomClosePosition.class, name);
        }

        public static CustomClosePosition[] values() {
            return (CustomClosePosition[]) $VALUES.clone();
        }

        static void safedk_SAMRAIDCommand$CustomClosePosition_clinit_39b7d07b607da18c89d9261b798ed53e() {
            Unavailable = new CustomClosePosition("Unavailable", 0);
            Top_Left = new CustomClosePosition("Top_Left", 1);
            Top_Right = new CustomClosePosition("Top_Right", 2);
            Center = new CustomClosePosition("Center", 3);
            Bottom_Left = new CustomClosePosition("Bottom_Left", 4);
            Bottom_Right = new CustomClosePosition("Bottom_Right", 5);
            Top_Center = new CustomClosePosition("Top_Center", 6);
            Bottom_Center = new CustomClosePosition("Bottom_Center", 7);
            $VALUES = new CustomClosePosition[]{Unavailable, Top_Left, Top_Right, Center, Bottom_Left, Bottom_Right, Top_Center, Bottom_Center};
        }

        public static CustomClosePosition fromString(String btnPos) {
            if (btnPos == null) {
                return Top_Right;
            }
            switch (btnPos) {
                case "top-left":
                    return Top_Left;
                case "top-right":
                    return Top_Right;
                case "center":
                    return Center;
                case "bottom-left":
                    return Bottom_Left;
                case "bottom-right":
                    return Bottom_Right;
                case "top-center":
                    return Top_Center;
                case "bottom-center":
                    return Bottom_Center;
                default:
                    return Top_Right;
            }
        }
    }

    public boolean isMRAIDCommand(String query) {
        return query.startsWith("mraid://");
    }

    public void getQuery(String query) {
        String[] parts = query.replace("mraid://", "").split("\\?");
        if (parts.length >= 1) {
            this.command = Command.fromString(parts[0]);
            if (parts.length >= 2) {
                String paramStr = parts[1];
                String[] pairs = paramStr.split(Constants.RequestParameters.AMPERSAND);
                Map<String, String> lparams = new HashMap<>();
                for (String pair : pairs) {
                    String[] kv = pair.split(Constants.RequestParameters.EQUAL);
                    if (kv.length == 2) {
                        String key = kv[0];
                        String value = kv[1];
                        lparams.put(key, value);
                    }
                }
                if (checkParamsForCommand(this.command, lparams)) {
                    this.params = lparams;
                }
            }
            switch (AnonymousClass1.$SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$Command[this.command.ordinal()]) {
                case 2:
                    this.listener.closeCommand();
                    break;
                case 3:
                    this.listener.createCalendarEventCommand(null);
                    break;
                case 4:
                    String url = parseUrl(this.params.get("url"));
                    this.listener.expandCommand(url);
                    break;
                case 5:
                    String url2 = parseUrl(this.params.get("url"));
                    this.listener.openCommand(url2);
                    break;
                case 6:
                    String url3 = parseUrl(this.params.get("url"));
                    this.listener.playVideoCommand(url3);
                    break;
                case 7:
                    String url4 = parseUrl(this.params.get("url"));
                    this.listener.storePictureCommand(url4);
                    break;
                case 8:
                    this.listener.resizeCommand();
                    break;
                case 9:
                    this.listener.setOrientationPropertiesCommand(false, false);
                    break;
                case 10:
                    String width = this.params.get("width");
                    int iWidth = 0;
                    try {
                        iWidth = Integer.parseInt(width);
                        break;
                    } catch (Exception e) {
                    }
                    String height = this.params.get("height");
                    int iHeight = 0;
                    try {
                        iHeight = Integer.parseInt(height);
                        break;
                    } catch (Exception e2) {
                    }
                    String offsetX = this.params.get("offsetX");
                    int iOffsetX = 0;
                    try {
                        iOffsetX = Integer.parseInt(offsetX);
                        break;
                    } catch (Exception e3) {
                    }
                    String offsetY = this.params.get("offsetY");
                    int iOffsetY = 0;
                    try {
                        iOffsetY = Integer.parseInt(offsetY);
                        break;
                    } catch (Exception e4) {
                    }
                    String allowOffscreen = this.params.get("allowOffscreen");
                    boolean bAllowOffscreen = false;
                    try {
                        bAllowOffscreen = Boolean.parseBoolean(allowOffscreen);
                        break;
                    } catch (Exception e5) {
                    }
                    String customClosePosition = this.params.get("customClosePosition");
                    if (customClosePosition == null) {
                        customClosePosition = this.params.get("expandedCustomClosePosition");
                    }
                    CustomClosePosition eCustomClosePosition = CustomClosePosition.fromString(customClosePosition);
                    this.listener.setResizePropertiesCommand(iWidth, iHeight, iOffsetX, iOffsetY, eCustomClosePosition, bAllowOffscreen);
                    break;
                case 11:
                    this.listener.useCustomCloseCommand(true);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: tv.superawesome.lib.sawebplayer.mraid.SAMRAIDCommand$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$Command = null;

        static {
            Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/mraid/SAMRAIDCommand$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("tv.superawesome")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/mraid/SAMRAIDCommand$1;-><clinit>()V");
                safedk_SAMRAIDCommand$1_clinit_1d99e877ae08bc981bfb0af3ce929443();
                startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/mraid/SAMRAIDCommand$1;-><clinit>()V");
            }
        }

        static void safedk_SAMRAIDCommand$1_clinit_1d99e877ae08bc981bfb0af3ce929443() {
            $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$Command = new int[Command.values().length];
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$Command[Command.None.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$Command[Command.Close.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$Command[Command.CreateCalendarEvent.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$Command[Command.Expand.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$Command[Command.Open.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$Command[Command.PlayVideo.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$Command[Command.StorePicture.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$Command[Command.Resize.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$Command[Command.SetOrientationProperties.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$Command[Command.SetResizeProperties.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$Command[Command.UseCustomClose.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
        }
    }

    private boolean checkParamsForCommand(Command command, Map<String, String> params) {
        switch (AnonymousClass1.$SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$Command[command.ordinal()]) {
            case 1:
                return false;
            case 2:
            case 4:
            case 8:
                return true;
            case 3:
                return params.containsKey("eventJSON");
            case 5:
            case 6:
            case 7:
                return params.containsKey("url");
            case 9:
                return params.containsKey(aa.c.bc) && params.containsKey(aa.c.bd);
            case 10:
                return params.containsKey("width") && params.containsKey("height") && params.containsKey("offsetX") && params.containsKey("offsetY") && (params.containsKey("customClosePosition") || params.containsKey("expandedCustomClosePosition")) && params.containsKey("allowOffscreen");
            case 11:
                return params.containsKey(ab.bp);
            default:
                return false;
        }
    }

    private String parseUrl(String url) {
        if (url == null) {
            return null;
        }
        try {
            return URLDecoder.decode(url, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            return null;
        }
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }
}
