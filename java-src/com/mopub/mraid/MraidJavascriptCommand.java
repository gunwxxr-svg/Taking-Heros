package com.mopub.mraid;

import android.support.annotation.NonNull;
import com.my.target.ab;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public class MraidJavascriptCommand {
    private static final /* synthetic */ MraidJavascriptCommand[] $VALUES = null;
    public static final MraidJavascriptCommand CLOSE = null;
    public static final MraidJavascriptCommand CREATE_CALENDAR_EVENT = null;
    public static final MraidJavascriptCommand EXPAND = null;
    public static final MraidJavascriptCommand OPEN = null;
    public static final MraidJavascriptCommand PLAY_VIDEO = null;
    public static final MraidJavascriptCommand RESIZE = null;
    public static final MraidJavascriptCommand SET_ORIENTATION_PROPERTIES = null;
    public static final MraidJavascriptCommand STORE_PICTURE = null;
    public static final MraidJavascriptCommand UNSPECIFIED = null;
    public static final MraidJavascriptCommand USE_CUSTOM_CLOSE = null;

    @NonNull
    private final String mJavascriptString;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidJavascriptCommand;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mraid/MraidJavascriptCommand;-><clinit>()V");
        safedk_MraidJavascriptCommand_clinit_d8cfb12ca29a48923e79326afa9fae5c();
        startTimeStats.stopMeasure("Lcom/mopub/mraid/MraidJavascriptCommand;-><clinit>()V");
    }

    public static MraidJavascriptCommand valueOf(String name) {
        return (MraidJavascriptCommand) Enum.valueOf(MraidJavascriptCommand.class, name);
    }

    public static MraidJavascriptCommand[] values() {
        return (MraidJavascriptCommand[]) $VALUES.clone();
    }

    static void safedk_MraidJavascriptCommand_clinit_d8cfb12ca29a48923e79326afa9fae5c() {
        CLOSE = new MraidJavascriptCommand("CLOSE", 0, "close");
        EXPAND = new MraidJavascriptCommand("EXPAND", 1, "expand") { // from class: com.mopub.mraid.MraidJavascriptCommand.1
            @Override // com.mopub.mraid.MraidJavascriptCommand
            boolean requiresClick(@NonNull PlacementType placementType) {
                return placementType == PlacementType.INLINE;
            }
        };
        USE_CUSTOM_CLOSE = new MraidJavascriptCommand("USE_CUSTOM_CLOSE", 2, "usecustomclose");
        OPEN = new MraidJavascriptCommand("OPEN", 3, "open") { // from class: com.mopub.mraid.MraidJavascriptCommand.2
            @Override // com.mopub.mraid.MraidJavascriptCommand
            boolean requiresClick(@NonNull PlacementType placementType) {
                return true;
            }
        };
        RESIZE = new MraidJavascriptCommand("RESIZE", 4, ab.br) { // from class: com.mopub.mraid.MraidJavascriptCommand.3
            @Override // com.mopub.mraid.MraidJavascriptCommand
            boolean requiresClick(@NonNull PlacementType placementType) {
                return true;
            }
        };
        SET_ORIENTATION_PROPERTIES = new MraidJavascriptCommand("SET_ORIENTATION_PROPERTIES", 5, ab.bu);
        PLAY_VIDEO = new MraidJavascriptCommand("PLAY_VIDEO", 6, ab.bv) { // from class: com.mopub.mraid.MraidJavascriptCommand.4
            @Override // com.mopub.mraid.MraidJavascriptCommand
            boolean requiresClick(@NonNull PlacementType placementType) {
                return placementType == PlacementType.INLINE;
            }
        };
        STORE_PICTURE = new MraidJavascriptCommand("STORE_PICTURE", 7, "storePicture") { // from class: com.mopub.mraid.MraidJavascriptCommand.5
            @Override // com.mopub.mraid.MraidJavascriptCommand
            boolean requiresClick(@NonNull PlacementType placementType) {
                return true;
            }
        };
        CREATE_CALENDAR_EVENT = new MraidJavascriptCommand("CREATE_CALENDAR_EVENT", 8, ab.bx) { // from class: com.mopub.mraid.MraidJavascriptCommand.6
            @Override // com.mopub.mraid.MraidJavascriptCommand
            boolean requiresClick(@NonNull PlacementType placementType) {
                return true;
            }
        };
        UNSPECIFIED = new MraidJavascriptCommand("UNSPECIFIED", 9, "");
        $VALUES = new MraidJavascriptCommand[]{CLOSE, EXPAND, USE_CUSTOM_CLOSE, OPEN, RESIZE, SET_ORIENTATION_PROPERTIES, PLAY_VIDEO, STORE_PICTURE, CREATE_CALENDAR_EVENT, UNSPECIFIED};
    }

    private MraidJavascriptCommand(@NonNull String str, int i, String javascriptString) {
        super(str, i);
        this.mJavascriptString = javascriptString;
    }

    static MraidJavascriptCommand fromJavascriptString(@NonNull String string) {
        for (MraidJavascriptCommand command : values()) {
            if (command.mJavascriptString.equals(string)) {
                return command;
            }
        }
        return UNSPECIFIED;
    }

    String toJavascriptString() {
        return this.mJavascriptString;
    }

    boolean requiresClick(@NonNull PlacementType placementType) {
        return false;
    }
}
