package com.google.android.gms.auth.api;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class R {

    public static final class attr {
        public static final int buttonSize = 0x7f0101ac;
        public static final int circleCrop = 0x7f01014f;
        public static final int colorScheme = 0x7f0101ad;
        public static final int imageAspectRatio = 0x7f01014e;
        public static final int imageAspectRatioAdjust = 0x7f01014d;
        public static final int scopeUris = 0x7f0101ae;
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class color {
        public static final int common_google_signin_btn_text_dark = 0x7f0d00a8;
        public static final int common_google_signin_btn_text_dark_default = 0x7f0d0002;
        public static final int common_google_signin_btn_text_dark_disabled = 0x7f0d0003;
        public static final int common_google_signin_btn_text_dark_focused = 0x7f0d0004;
        public static final int common_google_signin_btn_text_dark_pressed = 0x7f0d0005;
        public static final int common_google_signin_btn_text_light = 0x7f0d00a9;
        public static final int common_google_signin_btn_text_light_default = 0x7f0d0006;
        public static final int common_google_signin_btn_text_light_disabled = 0x7f0d0007;
        public static final int common_google_signin_btn_text_light_focused = 0x7f0d0008;
        public static final int common_google_signin_btn_text_light_pressed = 0x7f0d0009;
        public static final int common_google_signin_btn_tint = 0x7f0d00aa;
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class drawable {
        public static final int common_full_open_on_phone = 0x7f0200e7;
        public static final int common_google_signin_btn_icon_dark = 0x7f0200e8;
        public static final int common_google_signin_btn_icon_dark_focused = 0x7f0200e9;
        public static final int common_google_signin_btn_icon_dark_normal = 0x7f0200ea;
        public static final int common_google_signin_btn_icon_dark_normal_background = 0x7f0200eb;
        public static final int common_google_signin_btn_icon_disabled = 0x7f0200ec;
        public static final int common_google_signin_btn_icon_light = 0x7f0200ed;
        public static final int common_google_signin_btn_icon_light_focused = 0x7f0200ee;
        public static final int common_google_signin_btn_icon_light_normal = 0x7f0200ef;
        public static final int common_google_signin_btn_icon_light_normal_background = 0x7f0200f0;
        public static final int common_google_signin_btn_text_dark = 0x7f0200f1;
        public static final int common_google_signin_btn_text_dark_focused = 0x7f0200f2;
        public static final int common_google_signin_btn_text_dark_normal = 0x7f0200f3;
        public static final int common_google_signin_btn_text_dark_normal_background = 0x7f0200f4;
        public static final int common_google_signin_btn_text_disabled = 0x7f0200f5;
        public static final int common_google_signin_btn_text_light = 0x7f0200f6;
        public static final int common_google_signin_btn_text_light_focused = 0x7f0200f7;
        public static final int common_google_signin_btn_text_light_normal = 0x7f0200f8;
        public static final int common_google_signin_btn_text_light_normal_background = 0x7f0200f9;
        public static final int googleg_disabled_color_18 = 0x7f02012f;
        public static final int googleg_standard_color_18 = 0x7f020130;
    }

    public static final class id {
        public static final int adjust_height = 0x7f0f0072;
        public static final int adjust_width = 0x7f0f0073;
        public static final int auto = 0x7f0f0087;
        public static final int dark = 0x7f0f0088;
        public static final int icon_only = 0x7f0f0085;
        public static final int light = 0x7f0f0089;
        public static final int none = 0x7f0f004c;
        public static final int standard = 0x7f0f004d;
        public static final int wide = 0x7f0f0086;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class integer {
        public static final int google_play_services_version = 0x7f0c000b;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class string {
        public static final int common_google_play_services_enable_button = 0x7f080011;
        public static final int common_google_play_services_enable_text = 0x7f080012;
        public static final int common_google_play_services_enable_title = 0x7f080013;
        public static final int common_google_play_services_install_button = 0x7f080014;
        public static final int common_google_play_services_install_text = 0x7f080015;
        public static final int common_google_play_services_install_title = 0x7f080016;
        public static final int common_google_play_services_notification_channel_name = 0x7f080017;
        public static final int common_google_play_services_notification_ticker = 0x7f080018;
        public static final int common_google_play_services_unknown_issue = 0x7f080019;
        public static final int common_google_play_services_unsupported_text = 0x7f08001a;
        public static final int common_google_play_services_update_button = 0x7f08001b;
        public static final int common_google_play_services_update_text = 0x7f08001c;
        public static final int common_google_play_services_update_title = 0x7f08001d;
        public static final int common_google_play_services_updating_text = 0x7f08001e;
        public static final int common_google_play_services_wear_update_text = 0x7f08001f;
        public static final int common_open_on_phone = 0x7f080020;
        public static final int common_signin_button_text = 0x7f080021;
        public static final int common_signin_button_text_long = 0x7f080022;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class styleable {
        public static final int[] LoadingImageView = null;
        public static final int LoadingImageView_circleCrop = 0x00000002;
        public static final int LoadingImageView_imageAspectRatio = 0x00000001;
        public static final int LoadingImageView_imageAspectRatioAdjust = 0x00000000;
        public static final int[] SignInButton = null;
        public static final int SignInButton_buttonSize = 0x00000000;
        public static final int SignInButton_colorScheme = 0x00000001;
        public static final int SignInButton_scopeUris = 0x00000002;

        static {
            Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/R$styleable;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.auth", "Lcom/google/android/gms/auth/api/R$styleable;-><clinit>()V");
            safedk_R$styleable_clinit_b04563ba46dda752e7230c5f355658b7();
            startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/R$styleable;-><clinit>()V");
        }

        static void safedk_R$styleable_clinit_b04563ba46dda752e7230c5f355658b7() {
            LoadingImageView = new int[]{com.outfit7.talkingtom.R.attr.imageAspectRatioAdjust, com.outfit7.talkingtom.R.attr.imageAspectRatio, com.outfit7.talkingtom.R.attr.circleCrop};
            SignInButton = new int[]{com.outfit7.talkingtom.R.attr.buttonSize, com.outfit7.talkingtom.R.attr.colorScheme, com.outfit7.talkingtom.R.attr.scopeUris};
        }
    }
}
