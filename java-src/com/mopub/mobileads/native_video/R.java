package com.mopub.mobileads.native_video;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class R {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class attr {
        public static final int layoutManager = 0x7f010194;
        public static final int reverseLayout = 0x7f010196;
        public static final int spanCount = 0x7f010195;
        public static final int stackFromEnd = 0x7f010197;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class dimen {
        public static final int item_touch_helper_max_drag_scroll_per_frame = 0x7f0901f7;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class id {
        public static final int item_touch_helper_previous_elevation = 0x7f0f001e;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class styleable {
        public static final int[] RecyclerView = null;
        public static final int RecyclerView_android_orientation = 0x00000000;
        public static final int RecyclerView_layoutManager = 0x00000002;
        public static final int RecyclerView_reverseLayout = 0x00000004;
        public static final int RecyclerView_spanCount = 0x00000003;
        public static final int RecyclerView_stackFromEnd = 0x00000005;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/native_video/R$styleable;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/native_video/R$styleable;-><clinit>()V");
                safedk_R$styleable_clinit_1f3b84d6877827ee002828bc0280aa37();
                startTimeStats.stopMeasure("Lcom/mopub/mobileads/native_video/R$styleable;-><clinit>()V");
            }
        }

        static void safedk_R$styleable_clinit_1f3b84d6877827ee002828bc0280aa37() {
            RecyclerView = new int[]{android.R.attr.orientation, android.R.attr.descendantFocusability, com.outfit7.talkingtom.R.attr.layoutManager, com.outfit7.talkingtom.R.attr.spanCount, com.outfit7.talkingtom.R.attr.reverseLayout, com.outfit7.talkingtom.R.attr.stackFromEnd, com.outfit7.talkingtom.R.attr.fastScrollEnabled, com.outfit7.talkingtom.R.attr.fastScrollVerticalThumbDrawable, com.outfit7.talkingtom.R.attr.fastScrollVerticalTrackDrawable, com.outfit7.talkingtom.R.attr.fastScrollHorizontalThumbDrawable, com.outfit7.talkingtom.R.attr.fastScrollHorizontalTrackDrawable};
        }
    }
}
