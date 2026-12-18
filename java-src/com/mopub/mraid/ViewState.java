package com.mopub.mraid;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewState {
    private static final /* synthetic */ ViewState[] $VALUES = null;
    public static final ViewState DEFAULT = null;
    public static final ViewState EXPANDED = null;
    public static final ViewState HIDDEN = null;
    public static final ViewState LOADING = null;
    public static final ViewState RESIZED = null;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/ViewState;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mraid/ViewState;-><clinit>()V");
        safedk_ViewState_clinit_83cb873aaa730fe8534b7a1ea2976b8b();
        startTimeStats.stopMeasure("Lcom/mopub/mraid/ViewState;-><clinit>()V");
    }

    private ViewState(String str, int i) {
        super(str, i);
    }

    public static ViewState valueOf(String name) {
        return (ViewState) Enum.valueOf(ViewState.class, name);
    }

    public static ViewState[] values() {
        return (ViewState[]) $VALUES.clone();
    }

    static void safedk_ViewState_clinit_83cb873aaa730fe8534b7a1ea2976b8b() {
        LOADING = new ViewState("LOADING", 0);
        DEFAULT = new ViewState(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 1);
        RESIZED = new ViewState("RESIZED", 2);
        EXPANDED = new ViewState("EXPANDED", 3);
        HIDDEN = new ViewState("HIDDEN", 4);
        $VALUES = new ViewState[]{LOADING, DEFAULT, RESIZED, EXPANDED, HIDDEN};
    }

    public String toJavascriptString() {
        return toString().toLowerCase(Locale.US);
    }
}
