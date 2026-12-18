package com.facebook.ads;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class R {

    /* JADX INFO: loaded from: classes4.dex */
    public static final class attr {
        public static final int adSize = 0x7f01008b;
        public static final int adSizes = 0x7f01008c;
        public static final int adUnitId = 0x7f01008d;
        public static final int ambientEnabled = 0x7f010168;
        public static final int buttonSize = 0x7f0101ac;
        public static final int cameraBearing = 0x7f010159;
        public static final int cameraMaxZoomPreference = 0x7f01016a;
        public static final int cameraMinZoomPreference = 0x7f010169;
        public static final int cameraTargetLat = 0x7f01015a;
        public static final int cameraTargetLng = 0x7f01015b;
        public static final int cameraTilt = 0x7f01015c;
        public static final int cameraZoom = 0x7f01015d;
        public static final int circleCrop = 0x7f01014f;
        public static final int colorScheme = 0x7f0101ad;
        public static final int fastScrollEnabled = 0x7f010198;
        public static final int fastScrollHorizontalThumbDrawable = 0x7f01019b;
        public static final int fastScrollHorizontalTrackDrawable = 0x7f01019c;
        public static final int fastScrollVerticalThumbDrawable = 0x7f010199;
        public static final int fastScrollVerticalTrackDrawable = 0x7f01019a;
        public static final int font = 0x7f010146;
        public static final int fontProviderAuthority = 0x7f01013f;
        public static final int fontProviderCerts = 0x7f010142;
        public static final int fontProviderFetchStrategy = 0x7f010143;
        public static final int fontProviderFetchTimeout = 0x7f010144;
        public static final int fontProviderPackage = 0x7f010140;
        public static final int fontProviderQuery = 0x7f010141;
        public static final int fontStyle = 0x7f010145;
        public static final int fontWeight = 0x7f010147;
        public static final int imageAspectRatio = 0x7f01014e;
        public static final int imageAspectRatioAdjust = 0x7f01014d;
        public static final int latLngBoundsNorthEastLatitude = 0x7f01016d;
        public static final int latLngBoundsNorthEastLongitude = 0x7f01016e;
        public static final int latLngBoundsSouthWestLatitude = 0x7f01016b;
        public static final int latLngBoundsSouthWestLongitude = 0x7f01016c;
        public static final int layoutManager = 0x7f010194;
        public static final int liteMode = 0x7f01015e;
        public static final int mapType = 0x7f010158;
        public static final int reverseLayout = 0x7f010196;
        public static final int scopeUris = 0x7f0101ae;
        public static final int spanCount = 0x7f010195;
        public static final int stackFromEnd = 0x7f010197;
        public static final int uiCompass = 0x7f01015f;
        public static final int uiMapToolbar = 0x7f010167;
        public static final int uiRotateGestures = 0x7f010160;
        public static final int uiScrollGestures = 0x7f010161;
        public static final int uiTiltGestures = 0x7f010162;
        public static final int uiZoomControls = 0x7f010163;
        public static final int uiZoomGestures = 0x7f010164;
        public static final int useViewLifecycle = 0x7f010165;
        public static final int zOrderOnTop = 0x7f010166;
    }

    public static final class bool {
        public static final int abc_action_bar_embed_tabs = 0x7f0b0001;
    }

    /* JADX INFO: loaded from: classes2.dex */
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
        public static final int notification_action_color_filter = 0x7f0d0001;
        public static final int notification_icon_bg_color = 0x7f0d0075;
        public static final int notification_material_background_media_default_color = 0x7f0d0076;
        public static final int primary_text_default_material_dark = 0x7f0d007d;
        public static final int ripple_material_light = 0x7f0d0083;
        public static final int secondary_text_default_material_dark = 0x7f0d0084;
        public static final int secondary_text_default_material_light = 0x7f0d0085;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class dimen {
        public static final int compat_button_inset_horizontal_material = 0x7f0901e1;
        public static final int compat_button_inset_vertical_material = 0x7f0901e2;
        public static final int compat_button_padding_horizontal_material = 0x7f0901e3;
        public static final int compat_button_padding_vertical_material = 0x7f0901e4;
        public static final int compat_control_corner_material = 0x7f0901e5;
        public static final int fastscroll_default_thickness = 0x7f0901eb;
        public static final int fastscroll_margin = 0x7f0901ec;
        public static final int fastscroll_minimum_range = 0x7f0901ed;
        public static final int item_touch_helper_max_drag_scroll_per_frame = 0x7f0901f7;
        public static final int item_touch_helper_swipe_escape_max_velocity = 0x7f0901f8;
        public static final int item_touch_helper_swipe_escape_velocity = 0x7f0901f9;
        public static final int notification_action_icon_size = 0x7f0901fa;
        public static final int notification_action_text_size = 0x7f0901fb;
        public static final int notification_big_circle_margin = 0x7f0901fc;
        public static final int notification_content_margin_start = 0x7f09017e;
        public static final int notification_large_icon_height = 0x7f0901fd;
        public static final int notification_large_icon_width = 0x7f0901fe;
        public static final int notification_main_column_padding_top = 0x7f09017f;
        public static final int notification_media_narrow_margin = 0x7f090180;
        public static final int notification_right_icon_size = 0x7f0901ff;
        public static final int notification_right_side_padding_top = 0x7f09017c;
        public static final int notification_small_icon_background_padding = 0x7f090200;
        public static final int notification_small_icon_size_as_large = 0x7f090201;
        public static final int notification_subtext_size = 0x7f090202;
        public static final int notification_top_pad = 0x7f090203;
        public static final int notification_top_pad_large_text = 0x7f090204;
    }

    /* JADX INFO: loaded from: classes5.dex */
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
        public static final int ic_plusone_medium_off_client = 0x7f020139;
        public static final int ic_plusone_small_off_client = 0x7f02013a;
        public static final int ic_plusone_standard_off_client = 0x7f02013b;
        public static final int ic_plusone_tall_off_client = 0x7f02013c;
        public static final int notification_action_background = 0x7f0201a1;
        public static final int notification_bg = 0x7f0201a2;
        public static final int notification_bg_low = 0x7f0201a3;
        public static final int notification_bg_low_normal = 0x7f0201a4;
        public static final int notification_bg_low_pressed = 0x7f0201a5;
        public static final int notification_bg_normal = 0x7f0201a6;
        public static final int notification_bg_normal_pressed = 0x7f0201a7;
        public static final int notification_icon_background = 0x7f0201a8;
        public static final int notification_template_icon_bg = 0x7f020237;
        public static final int notification_template_icon_low_bg = 0x7f020238;
        public static final int notification_tile_bg = 0x7f0201a9;
        public static final int notify_panel_notification_icon_bg = 0x7f0201aa;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class id {
        public static final int action0 = 0x7f0f024f;
        public static final int action_container = 0x7f0f024c;
        public static final int action_divider = 0x7f0f0253;
        public static final int action_image = 0x7f0f024d;
        public static final int action_text = 0x7f0f024e;
        public static final int actions = 0x7f0f025c;
        public static final int adjust_height = 0x7f0f0072;
        public static final int adjust_width = 0x7f0f0073;
        public static final int async = 0x7f0f006c;
        public static final int auto = 0x7f0f0087;
        public static final int blocking = 0x7f0f006d;
        public static final int cancel_action = 0x7f0f0250;
        public static final int center = 0x7f0f0033;
        public static final int chronometer = 0x7f0f0258;
        public static final int dark = 0x7f0f0088;
        public static final int end_padder = 0x7f0f025e;
        public static final int forever = 0x7f0f006e;
        public static final int hybrid = 0x7f0f0077;
        public static final int icon = 0x7f0f0092;
        public static final int icon_group = 0x7f0f025d;
        public static final int icon_only = 0x7f0f0085;
        public static final int info = 0x7f0f0259;
        public static final int italic = 0x7f0f006f;
        public static final int item_touch_helper_previous_elevation = 0x7f0f001e;
        public static final int light = 0x7f0f0089;
        public static final int line1 = 0x7f0f001f;
        public static final int line3 = 0x7f0f0020;
        public static final int media_actions = 0x7f0f0252;
        public static final int none = 0x7f0f004c;
        public static final int normal = 0x7f0f0058;
        public static final int notification_background = 0x7f0f025a;
        public static final int notification_main_column = 0x7f0f0255;
        public static final int notification_main_column_container = 0x7f0f0254;
        public static final int progressBar = 0x7f0f01b1;
        public static final int radio = 0x7f0f00a5;
        public static final int right_icon = 0x7f0f025b;
        public static final int right_side = 0x7f0f0256;
        public static final int satellite = 0x7f0f0078;
        public static final int slide = 0x7f0f0288;
        public static final int standard = 0x7f0f004d;
        public static final int status_bar_latest_event_content = 0x7f0f0251;
        public static final int status_text = 0x7f0f0121;
        public static final int terrain = 0x7f0f0079;
        public static final int text = 0x7f0f0027;
        public static final int text2 = 0x7f0f0028;
        public static final int time = 0x7f0f0257;
        public static final int title = 0x7f0f0029;
        public static final int title_view = 0x7f0f0236;
        public static final int wide = 0x7f0f0086;
        public static final int wrap_content = 0x7f0f0067;
    }

    public static final class integer {
        public static final int cancel_button_image_alpha = 0x7f0c0008;
        public static final int google_play_services_version = 0x7f0c000b;
        public static final int status_bar_notification_info_maxnum = 0x7f0c000c;
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class layout {
        public static final int notification_action = 0x7f040076;
        public static final int notification_action_tombstone = 0x7f040077;
        public static final int notification_media_action = 0x7f040078;
        public static final int notification_media_cancel_action = 0x7f040079;
        public static final int notification_template_big_media = 0x7f04007a;
        public static final int notification_template_big_media_custom = 0x7f04007b;
        public static final int notification_template_big_media_narrow = 0x7f04007c;
        public static final int notification_template_big_media_narrow_custom = 0x7f04007d;
        public static final int notification_template_custom_big = 0x7f04007e;
        public static final int notification_template_icon_group = 0x7f04007f;
        public static final int notification_template_lines_media = 0x7f040080;
        public static final int notification_template_media = 0x7f040081;
        public static final int notification_template_media_custom = 0x7f040082;
        public static final int notification_template_part_chronometer = 0x7f040083;
        public static final int notification_template_part_time = 0x7f040084;
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class string {
        public static final int common_google_play_services_enable_button = 0x7f080011;
        public static final int common_google_play_services_enable_text = 0x7f080012;
        public static final int common_google_play_services_enable_title = 0x7f080013;
        public static final int common_google_play_services_install_button = 0x7f080014;
        public static final int common_google_play_services_install_text = 0x7f080015;
        public static final int common_google_play_services_install_title = 0x7f080016;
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
        public static final int fcm_fallback_notification_channel_label = 0x7f080043;
        public static final int s1 = 0x7f080045;
        public static final int s2 = 0x7f080046;
        public static final int s3 = 0x7f080047;
        public static final int s4 = 0x7f080048;
        public static final int s5 = 0x7f080049;
        public static final int s6 = 0x7f08004a;
        public static final int status_bar_notification_info_overflow = 0x7f08004d;
    }

    public static final class style {
        public static final int TextAppearance_Compat_Notification = 0x7f0a0084;
        public static final int TextAppearance_Compat_Notification_Info = 0x7f0a0085;
        public static final int TextAppearance_Compat_Notification_Info_Media = 0x7f0a0086;
        public static final int TextAppearance_Compat_Notification_Line2 = 0x7f0a0155;
        public static final int TextAppearance_Compat_Notification_Line2_Media = 0x7f0a0156;
        public static final int TextAppearance_Compat_Notification_Media = 0x7f0a0087;
        public static final int TextAppearance_Compat_Notification_Time = 0x7f0a0088;
        public static final int TextAppearance_Compat_Notification_Time_Media = 0x7f0a0089;
        public static final int TextAppearance_Compat_Notification_Title = 0x7f0a008a;
        public static final int TextAppearance_Compat_Notification_Title_Media = 0x7f0a008b;
        public static final int Theme_IAPTheme = 0x7f0a0168;
        public static final int Widget_Compat_NotificationActionContainer = 0x7f0a008c;
        public static final int Widget_Compat_NotificationActionText = 0x7f0a008d;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class styleable {
        public static final int[] AdsAttrs = null;
        public static final int AdsAttrs_adSize = 0x00000000;
        public static final int AdsAttrs_adSizes = 0x00000001;
        public static final int AdsAttrs_adUnitId = 0x00000002;
        public static final int[] FontFamily = null;
        public static final int[] FontFamilyFont = null;
        public static final int FontFamilyFont_font = 0x00000004;
        public static final int FontFamilyFont_fontStyle = 0x00000003;
        public static final int FontFamilyFont_fontWeight = 0x00000005;
        public static final int FontFamily_fontProviderAuthority = 0x00000000;
        public static final int FontFamily_fontProviderCerts = 0x00000003;
        public static final int FontFamily_fontProviderFetchStrategy = 0x00000004;
        public static final int FontFamily_fontProviderFetchTimeout = 0x00000005;
        public static final int FontFamily_fontProviderPackage = 0x00000001;
        public static final int FontFamily_fontProviderQuery = 0x00000002;
        public static final int[] LoadingImageView = null;
        public static final int LoadingImageView_circleCrop = 0x00000002;
        public static final int LoadingImageView_imageAspectRatio = 0x00000001;
        public static final int LoadingImageView_imageAspectRatioAdjust = 0x00000000;
        public static final int[] MapAttrs = null;
        public static final int MapAttrs_ambientEnabled = 0x00000010;
        public static final int MapAttrs_cameraBearing = 0x00000001;
        public static final int MapAttrs_cameraMaxZoomPreference = 0x00000012;
        public static final int MapAttrs_cameraMinZoomPreference = 0x00000011;
        public static final int MapAttrs_cameraTargetLat = 0x00000002;
        public static final int MapAttrs_cameraTargetLng = 0x00000003;
        public static final int MapAttrs_cameraTilt = 0x00000004;
        public static final int MapAttrs_cameraZoom = 0x00000005;
        public static final int MapAttrs_latLngBoundsNorthEastLatitude = 0x00000015;
        public static final int MapAttrs_latLngBoundsNorthEastLongitude = 0x00000016;
        public static final int MapAttrs_latLngBoundsSouthWestLatitude = 0x00000013;
        public static final int MapAttrs_latLngBoundsSouthWestLongitude = 0x00000014;
        public static final int MapAttrs_liteMode = 0x00000006;
        public static final int MapAttrs_mapType = 0x00000000;
        public static final int MapAttrs_uiCompass = 0x00000007;
        public static final int MapAttrs_uiMapToolbar = 0x0000000f;
        public static final int MapAttrs_uiRotateGestures = 0x00000008;
        public static final int MapAttrs_uiScrollGestures = 0x00000009;
        public static final int MapAttrs_uiTiltGestures = 0x0000000a;
        public static final int MapAttrs_uiZoomControls = 0x0000000b;
        public static final int MapAttrs_uiZoomGestures = 0x0000000c;
        public static final int MapAttrs_useViewLifecycle = 0x0000000d;
        public static final int MapAttrs_zOrderOnTop = 0x0000000e;
        public static final int[] RecyclerView = null;
        public static final int RecyclerView_android_descendantFocusability = 0x00000001;
        public static final int RecyclerView_android_orientation = 0x00000000;
        public static final int RecyclerView_fastScrollEnabled = 0x00000006;
        public static final int RecyclerView_fastScrollHorizontalThumbDrawable = 0x00000009;
        public static final int RecyclerView_fastScrollHorizontalTrackDrawable = 0x0000000a;
        public static final int RecyclerView_fastScrollVerticalThumbDrawable = 0x00000007;
        public static final int RecyclerView_fastScrollVerticalTrackDrawable = 0x00000008;
        public static final int RecyclerView_layoutManager = 0x00000002;
        public static final int RecyclerView_reverseLayout = 0x00000004;
        public static final int RecyclerView_spanCount = 0x00000003;
        public static final int RecyclerView_stackFromEnd = 0x00000005;
        public static final int[] SignInButton = null;
        public static final int SignInButton_buttonSize = 0x00000000;
        public static final int SignInButton_colorScheme = 0x00000001;
        public static final int SignInButton_scopeUris = 0x00000002;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/R$styleable;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/R$styleable;-><clinit>()V");
                safedk_R$styleable_clinit_fc894c7188e5aeec0d129eb905bc99ac();
                startTimeStats.stopMeasure("Lcom/facebook/ads/R$styleable;-><clinit>()V");
            }
        }

        static void safedk_R$styleable_clinit_fc894c7188e5aeec0d129eb905bc99ac() {
            AdsAttrs = new int[]{com.outfit7.talkingtom.R.attr.adSize, com.outfit7.talkingtom.R.attr.adSizes, com.outfit7.talkingtom.R.attr.adUnitId};
            FontFamily = new int[]{com.outfit7.talkingtom.R.attr.fontProviderAuthority, com.outfit7.talkingtom.R.attr.fontProviderPackage, com.outfit7.talkingtom.R.attr.fontProviderQuery, com.outfit7.talkingtom.R.attr.fontProviderCerts, com.outfit7.talkingtom.R.attr.fontProviderFetchStrategy, com.outfit7.talkingtom.R.attr.fontProviderFetchTimeout};
            FontFamilyFont = new int[]{android.R.attr.font, android.R.attr.fontWeight, android.R.attr.fontStyle, com.outfit7.talkingtom.R.attr.fontStyle, com.outfit7.talkingtom.R.attr.font, com.outfit7.talkingtom.R.attr.fontWeight};
            LoadingImageView = new int[]{com.outfit7.talkingtom.R.attr.imageAspectRatioAdjust, com.outfit7.talkingtom.R.attr.imageAspectRatio, com.outfit7.talkingtom.R.attr.circleCrop};
            MapAttrs = new int[]{com.outfit7.talkingtom.R.attr.mapType, com.outfit7.talkingtom.R.attr.cameraBearing, com.outfit7.talkingtom.R.attr.cameraTargetLat, com.outfit7.talkingtom.R.attr.cameraTargetLng, com.outfit7.talkingtom.R.attr.cameraTilt, com.outfit7.talkingtom.R.attr.cameraZoom, com.outfit7.talkingtom.R.attr.liteMode, com.outfit7.talkingtom.R.attr.uiCompass, com.outfit7.talkingtom.R.attr.uiRotateGestures, com.outfit7.talkingtom.R.attr.uiScrollGestures, com.outfit7.talkingtom.R.attr.uiTiltGestures, com.outfit7.talkingtom.R.attr.uiZoomControls, com.outfit7.talkingtom.R.attr.uiZoomGestures, com.outfit7.talkingtom.R.attr.useViewLifecycle, com.outfit7.talkingtom.R.attr.zOrderOnTop, com.outfit7.talkingtom.R.attr.uiMapToolbar, com.outfit7.talkingtom.R.attr.ambientEnabled, com.outfit7.talkingtom.R.attr.cameraMinZoomPreference, com.outfit7.talkingtom.R.attr.cameraMaxZoomPreference, com.outfit7.talkingtom.R.attr.latLngBoundsSouthWestLatitude, com.outfit7.talkingtom.R.attr.latLngBoundsSouthWestLongitude, com.outfit7.talkingtom.R.attr.latLngBoundsNorthEastLatitude, com.outfit7.talkingtom.R.attr.latLngBoundsNorthEastLongitude};
            RecyclerView = new int[]{android.R.attr.orientation, android.R.attr.descendantFocusability, com.outfit7.talkingtom.R.attr.layoutManager, com.outfit7.talkingtom.R.attr.spanCount, com.outfit7.talkingtom.R.attr.reverseLayout, com.outfit7.talkingtom.R.attr.stackFromEnd, com.outfit7.talkingtom.R.attr.fastScrollEnabled, com.outfit7.talkingtom.R.attr.fastScrollVerticalThumbDrawable, com.outfit7.talkingtom.R.attr.fastScrollVerticalTrackDrawable, com.outfit7.talkingtom.R.attr.fastScrollHorizontalThumbDrawable, com.outfit7.talkingtom.R.attr.fastScrollHorizontalTrackDrawable};
            SignInButton = new int[]{com.outfit7.talkingtom.R.attr.buttonSize, com.outfit7.talkingtom.R.attr.colorScheme, com.outfit7.talkingtom.R.attr.scopeUris};
        }
    }
}
