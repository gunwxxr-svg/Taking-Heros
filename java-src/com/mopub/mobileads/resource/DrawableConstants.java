package com.mopub.mobileads.resource;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class DrawableConstants {
    public static final int TRANSPARENT_GRAY = -2013265920;

    /* JADX INFO: loaded from: classes3.dex */
    public static class BlurredLastVideoFrame {
        public static final int ALPHA = 100;
    }

    public static class PrivacyInfoIcon {
        public static final int LEFT_MARGIN_DIPS = 12;
        public static final int TOP_MARGIN_DIPS = 12;
    }

    public static class SocialActions {
        public static final int ADS_BY_LEFT_MARGIN_DIPS = 6;
        public static final int SOCIAL_ACTIONS_LEFT_MARGIN_DIPS = 16;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class ProgressBar {
        public static final int BACKGROUND_ALPHA = 128;
        public static final int BACKGROUND_COLOR = -1;
        public static final Paint.Style BACKGROUND_STYLE = null;
        public static final int HEIGHT_DIPS = 4;
        public static final int NUGGET_WIDTH_DIPS = 4;
        public static final int PROGRESS_ALPHA = 255;
        public static final int PROGRESS_COLOR = 0;
        public static final Paint.Style PROGRESS_STYLE = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/resource/DrawableConstants$ProgressBar;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/resource/DrawableConstants$ProgressBar;-><clinit>()V");
                safedk_DrawableConstants$ProgressBar_clinit_06a02c7bcb01d421d1119d1b01787b37();
                startTimeStats.stopMeasure("Lcom/mopub/mobileads/resource/DrawableConstants$ProgressBar;-><clinit>()V");
            }
        }

        static void safedk_DrawableConstants$ProgressBar_clinit_06a02c7bcb01d421d1119d1b01787b37() {
            BACKGROUND_STYLE = Paint.Style.FILL;
            PROGRESS_COLOR = Color.parseColor("#FFCC4D");
            PROGRESS_STYLE = Paint.Style.FILL;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class RadialCountdown {
        public static final int BACKGROUND_ALPHA = 128;
        public static final int BACKGROUND_COLOR = -1;
        public static final Paint.Style BACKGROUND_STYLE = null;
        public static final int CIRCLE_STROKE_WIDTH_DIPS = 3;
        public static final int PADDING_DIPS = 5;
        public static final int PROGRESS_ALPHA = 255;
        public static final int PROGRESS_COLOR = -1;
        public static final Paint.Style PROGRESS_STYLE = null;
        public static final int RIGHT_MARGIN_DIPS = 16;
        public static final int SIDE_LENGTH_DIPS = 45;
        public static final float START_ANGLE = -90.0f;
        public static final Paint.Align TEXT_ALIGN = null;
        public static final int TEXT_COLOR = -1;
        public static final float TEXT_SIZE_SP = 18.0f;
        public static final int TOP_MARGIN_DIPS = 16;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/resource/DrawableConstants$RadialCountdown;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/resource/DrawableConstants$RadialCountdown;-><clinit>()V");
                safedk_DrawableConstants$RadialCountdown_clinit_434264c5efbe7b45ea17caa21f6369a2();
                startTimeStats.stopMeasure("Lcom/mopub/mobileads/resource/DrawableConstants$RadialCountdown;-><clinit>()V");
            }
        }

        static void safedk_DrawableConstants$RadialCountdown_clinit_434264c5efbe7b45ea17caa21f6369a2() {
            BACKGROUND_STYLE = Paint.Style.STROKE;
            PROGRESS_STYLE = Paint.Style.STROKE;
            TEXT_ALIGN = Paint.Align.CENTER;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class CtaButton {
        public static final int BACKGROUND_ALPHA = 51;
        public static final int BACKGROUND_COLOR = -16777216;
        public static final Paint.Style BACKGROUND_STYLE = null;
        public static final int CORNER_RADIUS_DIPS = 6;
        public static final String DEFAULT_CTA_TEXT = "Learn More";
        public static final int HEIGHT_DIPS = 38;
        public static final int MARGIN_DIPS = 16;
        public static final int OUTLINE_ALPHA = 51;
        public static final int OUTLINE_COLOR = -1;
        public static final int OUTLINE_STROKE_WIDTH_DIPS = 2;
        public static final Paint.Style OUTLINE_STYLE = null;
        public static final Paint.Align TEXT_ALIGN = null;
        public static final int TEXT_COLOR = -1;
        public static final float TEXT_SIZE_SP = 15.0f;
        public static final Typeface TEXT_TYPEFACE = null;
        public static final int WIDTH_DIPS = 150;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/resource/DrawableConstants$CtaButton;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/resource/DrawableConstants$CtaButton;-><clinit>()V");
                safedk_DrawableConstants$CtaButton_clinit_b51799fd4db1d4625f13b27b6de11d6f();
                startTimeStats.stopMeasure("Lcom/mopub/mobileads/resource/DrawableConstants$CtaButton;-><clinit>()V");
            }
        }

        static void safedk_DrawableConstants$CtaButton_clinit_b51799fd4db1d4625f13b27b6de11d6f() {
            BACKGROUND_STYLE = Paint.Style.FILL;
            OUTLINE_STYLE = Paint.Style.STROKE;
            TEXT_TYPEFACE = Typeface.create("Helvetica", 0);
            TEXT_ALIGN = Paint.Align.CENTER;
        }
    }

    public static class CloseButton {
        public static final String DEFAULT_CLOSE_BUTTON_TEXT = "";
        public static final int EDGE_PADDING = 6;
        public static final int IMAGE_PADDING_DIPS = 15;
        public static final Paint.Cap STROKE_CAP = null;
        public static final int STROKE_COLOR = -1;
        public static final float STROKE_WIDTH = 8.0f;
        public static final int TEXT_COLOR = -1;
        public static final int TEXT_RIGHT_MARGIN_DIPS = 0;
        public static final float TEXT_SIZE_SP = 20.0f;
        public static final Typeface TEXT_TYPEFACE = null;
        public static final int WIDGET_HEIGHT_DIPS = 56;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/resource/DrawableConstants$CloseButton;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/resource/DrawableConstants$CloseButton;-><clinit>()V");
                safedk_DrawableConstants$CloseButton_clinit_149b97c7aa70ef4905642331f078221e();
                startTimeStats.stopMeasure("Lcom/mopub/mobileads/resource/DrawableConstants$CloseButton;-><clinit>()V");
            }
        }

        static void safedk_DrawableConstants$CloseButton_clinit_149b97c7aa70ef4905642331f078221e() {
            STROKE_CAP = Paint.Cap.ROUND;
            TEXT_TYPEFACE = Typeface.create("Helvetica", 0);
        }
    }

    public static class GradientStrip {
        public static final int END_COLOR = 0;
        public static final int GRADIENT_STRIP_HEIGHT_DIPS = 72;
        public static final int START_COLOR = 0;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/resource/DrawableConstants$GradientStrip;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/resource/DrawableConstants$GradientStrip;-><clinit>()V");
                safedk_DrawableConstants$GradientStrip_clinit_aa6529b0c0842306841efed567d20b55();
                startTimeStats.stopMeasure("Lcom/mopub/mobileads/resource/DrawableConstants$GradientStrip;-><clinit>()V");
            }
        }

        static void safedk_DrawableConstants$GradientStrip_clinit_aa6529b0c0842306841efed567d20b55() {
            START_COLOR = Color.argb(102, 0, 0, 0);
            END_COLOR = Color.argb(0, 0, 0, 0);
        }
    }
}
