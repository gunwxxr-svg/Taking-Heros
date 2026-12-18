package com.google.android.exoplayer2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class R {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class attr {
        public static final int ad_marker_color = 0x7f010135;
        public static final int ad_marker_width = 0x7f01012c;
        public static final int auto_show = 0x7f01018d;
        public static final int bar_height = 0x7f01012a;
        public static final int buffered_color = 0x7f010133;
        public static final int controller_layout_id = 0x7f01002c;
        public static final int default_artwork = 0x7f010189;
        public static final int fastforward_increment = 0x7f010030;
        public static final int font = 0x7f010146;
        public static final int fontProviderAuthority = 0x7f01013f;
        public static final int fontProviderCerts = 0x7f010142;
        public static final int fontProviderFetchStrategy = 0x7f010143;
        public static final int fontProviderFetchTimeout = 0x7f010144;
        public static final int fontProviderPackage = 0x7f010140;
        public static final int fontProviderQuery = 0x7f010141;
        public static final int fontStyle = 0x7f010145;
        public static final int fontWeight = 0x7f010147;
        public static final int hide_during_ads = 0x7f01018c;
        public static final int hide_on_touch = 0x7f01018b;
        public static final int keep_content_on_player_reset = 0x7f01018f;
        public static final int played_ad_marker_color = 0x7f010136;
        public static final int played_color = 0x7f010131;
        public static final int player_layout_id = 0x7f010066;
        public static final int repeat_toggle_modes = 0x7f010067;
        public static final int resize_mode = 0x7f010068;
        public static final int rewind_increment = 0x7f010069;
        public static final int scrubber_color = 0x7f010132;
        public static final int scrubber_disabled_size = 0x7f01012e;
        public static final int scrubber_dragged_size = 0x7f01012f;
        public static final int scrubber_drawable = 0x7f010130;
        public static final int scrubber_enabled_size = 0x7f01012d;
        public static final int show_buffering = 0x7f01018e;
        public static final int show_shuffle_button = 0x7f01006a;
        public static final int show_timeout = 0x7f01006b;
        public static final int shutter_background_color = 0x7f010188;
        public static final int surface_type = 0x7f01006c;
        public static final int touch_target_height = 0x7f01012b;
        public static final int unplayed_color = 0x7f010134;
        public static final int use_artwork = 0x7f010187;
        public static final int use_controller = 0x7f01018a;
    }

    public static final class bool {
        public static final int abc_action_bar_embed_tabs = 0x7f0b0001;
    }

    public static final class color {
        public static final int exo_edit_mode_background_color = 0x7f0d004c;
        public static final int exo_error_message_background_color = 0x7f0d004d;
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
        public static final int exo_media_button_height = 0x7f0901e9;
        public static final int exo_media_button_width = 0x7f0901ea;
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
        public static final int exo_controls_fastforward = 0x7f02022a;
        public static final int exo_controls_fullscreen_enter = 0x7f02010f;
        public static final int exo_controls_fullscreen_exit = 0x7f020110;
        public static final int exo_controls_next = 0x7f02022b;
        public static final int exo_controls_pause = 0x7f02022c;
        public static final int exo_controls_play = 0x7f02022d;
        public static final int exo_controls_previous = 0x7f02022e;
        public static final int exo_controls_repeat_all = 0x7f020111;
        public static final int exo_controls_repeat_off = 0x7f020112;
        public static final int exo_controls_repeat_one = 0x7f020113;
        public static final int exo_controls_rewind = 0x7f02022f;
        public static final int exo_controls_shuffle = 0x7f020114;
        public static final int exo_edit_mode_logo = 0x7f020115;
        public static final int exo_icon_fastforward = 0x7f020116;
        public static final int exo_icon_next = 0x7f020117;
        public static final int exo_icon_pause = 0x7f020118;
        public static final int exo_icon_play = 0x7f020119;
        public static final int exo_icon_previous = 0x7f02011a;
        public static final int exo_icon_rewind = 0x7f02011b;
        public static final int exo_icon_stop = 0x7f02011c;
        public static final int exo_notification_fastforward = 0x7f020230;
        public static final int exo_notification_next = 0x7f020231;
        public static final int exo_notification_pause = 0x7f020232;
        public static final int exo_notification_play = 0x7f020233;
        public static final int exo_notification_previous = 0x7f020234;
        public static final int exo_notification_rewind = 0x7f020235;
        public static final int exo_notification_small_icon = 0x7f02011d;
        public static final int exo_notification_stop = 0x7f020236;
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
        public static final int async = 0x7f0f006c;
        public static final int blocking = 0x7f0f006d;
        public static final int cancel_action = 0x7f0f0250;
        public static final int chronometer = 0x7f0f0258;
        public static final int end_padder = 0x7f0f025e;
        public static final int exo_artwork = 0x7f0f0009;
        public static final int exo_buffering = 0x7f0f000a;
        public static final int exo_content_frame = 0x7f0f000b;
        public static final int exo_controller = 0x7f0f000c;
        public static final int exo_controller_placeholder = 0x7f0f000d;
        public static final int exo_duration = 0x7f0f000e;
        public static final int exo_error_message = 0x7f0f000f;
        public static final int exo_ffwd = 0x7f0f0010;
        public static final int exo_next = 0x7f0f0011;
        public static final int exo_overlay = 0x7f0f0012;
        public static final int exo_pause = 0x7f0f0013;
        public static final int exo_play = 0x7f0f0014;
        public static final int exo_position = 0x7f0f0015;
        public static final int exo_prev = 0x7f0f0016;
        public static final int exo_progress = 0x7f0f0017;
        public static final int exo_repeat_toggle = 0x7f0f0018;
        public static final int exo_rew = 0x7f0f0019;
        public static final int exo_shuffle = 0x7f0f001a;
        public static final int exo_shutter = 0x7f0f001b;
        public static final int exo_subtitles = 0x7f0f001c;
        public static final int exo_track_selection_view = 0x7f0f0126;
        public static final int fill = 0x7f0f0050;
        public static final int fit = 0x7f0f0051;
        public static final int fixed_height = 0x7f0f0052;
        public static final int fixed_width = 0x7f0f0053;
        public static final int forever = 0x7f0f006e;
        public static final int icon = 0x7f0f0092;
        public static final int icon_group = 0x7f0f025d;
        public static final int info = 0x7f0f0259;
        public static final int italic = 0x7f0f006f;
        public static final int line1 = 0x7f0f001f;
        public static final int line3 = 0x7f0f0020;
        public static final int media_actions = 0x7f0f0252;
        public static final int none = 0x7f0f004c;
        public static final int normal = 0x7f0f0058;
        public static final int notification_background = 0x7f0f025a;
        public static final int notification_main_column = 0x7f0f0255;
        public static final int notification_main_column_container = 0x7f0f0254;
        public static final int right_icon = 0x7f0f025b;
        public static final int right_side = 0x7f0f0256;
        public static final int status_bar_latest_event_content = 0x7f0f0251;
        public static final int surface_view = 0x7f0f0055;
        public static final int tag_transition_group = 0x7f0f0026;
        public static final int text = 0x7f0f0027;
        public static final int text2 = 0x7f0f0028;
        public static final int texture_view = 0x7f0f0056;
        public static final int time = 0x7f0f0257;
        public static final int title = 0x7f0f0029;
        public static final int zoom = 0x7f0f0054;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class integer {
        public static final int cancel_button_image_alpha = 0x7f0c0008;
        public static final int status_bar_notification_info_maxnum = 0x7f0c000c;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class layout {
        public static final int exo_list_divider = 0x7f040030;
        public static final int exo_playback_control_view = 0x7f040031;
        public static final int exo_player_control_view = 0x7f040032;
        public static final int exo_player_view = 0x7f040033;
        public static final int exo_simple_player_view = 0x7f040034;
        public static final int exo_track_selection_dialog = 0x7f040035;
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

    /* JADX INFO: loaded from: classes4.dex */
    public static final class string {
        public static final int exo_controls_fastforward_description = 0x7f080023;
        public static final int exo_controls_fullscreen_description = 0x7f080024;
        public static final int exo_controls_next_description = 0x7f080025;
        public static final int exo_controls_pause_description = 0x7f080026;
        public static final int exo_controls_play_description = 0x7f080027;
        public static final int exo_controls_previous_description = 0x7f080028;
        public static final int exo_controls_repeat_all_description = 0x7f080029;
        public static final int exo_controls_repeat_off_description = 0x7f08002a;
        public static final int exo_controls_repeat_one_description = 0x7f08002b;
        public static final int exo_controls_rewind_description = 0x7f08002c;
        public static final int exo_controls_shuffle_description = 0x7f08002d;
        public static final int exo_controls_stop_description = 0x7f08002e;
        public static final int exo_download_completed = 0x7f08002f;
        public static final int exo_download_description = 0x7f080030;
        public static final int exo_download_downloading = 0x7f080031;
        public static final int exo_download_failed = 0x7f080032;
        public static final int exo_download_notification_channel_name = 0x7f080033;
        public static final int exo_download_removing = 0x7f080034;
        public static final int exo_item_list = 0x7f080035;
        public static final int exo_track_bitrate = 0x7f080036;
        public static final int exo_track_mono = 0x7f080037;
        public static final int exo_track_resolution = 0x7f080038;
        public static final int exo_track_selection_auto = 0x7f080039;
        public static final int exo_track_selection_none = 0x7f08003a;
        public static final int exo_track_selection_title_audio = 0x7f08003b;
        public static final int exo_track_selection_title_text = 0x7f08003c;
        public static final int exo_track_selection_title_video = 0x7f08003d;
        public static final int exo_track_stereo = 0x7f08003e;
        public static final int exo_track_surround = 0x7f08003f;
        public static final int exo_track_surround_5_point_1 = 0x7f080040;
        public static final int exo_track_surround_7_point_1 = 0x7f080041;
        public static final int exo_track_unknown = 0x7f080042;
        public static final int status_bar_notification_info_overflow = 0x7f08004d;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class style {
        public static final int ExoMediaButton = 0x7f0a00ec;
        public static final int ExoMediaButton_FastForward = 0x7f0a00ed;
        public static final int ExoMediaButton_Next = 0x7f0a00ee;
        public static final int ExoMediaButton_Pause = 0x7f0a00ef;
        public static final int ExoMediaButton_Play = 0x7f0a00f0;
        public static final int ExoMediaButton_Previous = 0x7f0a00f1;
        public static final int ExoMediaButton_Rewind = 0x7f0a00f2;
        public static final int ExoMediaButton_Shuffle = 0x7f0a00f3;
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
        public static final int Widget_Compat_NotificationActionContainer = 0x7f0a008c;
        public static final int Widget_Compat_NotificationActionText = 0x7f0a008d;
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class styleable {
        public static final int[] AspectRatioFrameLayout = null;
        public static final int AspectRatioFrameLayout_resize_mode = 0x00000000;
        public static final int[] DefaultTimeBar = null;
        public static final int DefaultTimeBar_ad_marker_color = 0x0000000b;
        public static final int DefaultTimeBar_ad_marker_width = 0x00000002;
        public static final int DefaultTimeBar_bar_height = 0x00000000;
        public static final int DefaultTimeBar_buffered_color = 0x00000009;
        public static final int DefaultTimeBar_played_ad_marker_color = 0x0000000c;
        public static final int DefaultTimeBar_played_color = 0x00000007;
        public static final int DefaultTimeBar_scrubber_color = 0x00000008;
        public static final int DefaultTimeBar_scrubber_disabled_size = 0x00000004;
        public static final int DefaultTimeBar_scrubber_dragged_size = 0x00000005;
        public static final int DefaultTimeBar_scrubber_drawable = 0x00000006;
        public static final int DefaultTimeBar_scrubber_enabled_size = 0x00000003;
        public static final int DefaultTimeBar_touch_target_height = 0x00000001;
        public static final int DefaultTimeBar_unplayed_color = 0x0000000a;
        public static final int[] FontFamily = null;
        public static final int[] FontFamilyFont = null;
        public static final int FontFamilyFont_android_font = 0x00000000;
        public static final int FontFamilyFont_android_fontStyle = 0x00000002;
        public static final int FontFamilyFont_android_fontWeight = 0x00000001;
        public static final int FontFamilyFont_font = 0x00000004;
        public static final int FontFamilyFont_fontStyle = 0x00000003;
        public static final int FontFamilyFont_fontWeight = 0x00000005;
        public static final int FontFamily_fontProviderAuthority = 0x00000000;
        public static final int FontFamily_fontProviderCerts = 0x00000003;
        public static final int FontFamily_fontProviderFetchStrategy = 0x00000004;
        public static final int FontFamily_fontProviderFetchTimeout = 0x00000005;
        public static final int FontFamily_fontProviderPackage = 0x00000001;
        public static final int FontFamily_fontProviderQuery = 0x00000002;
        public static final int[] PlayerControlView = null;
        public static final int PlayerControlView_controller_layout_id = 0x00000000;
        public static final int PlayerControlView_fastforward_increment = 0x00000001;
        public static final int PlayerControlView_repeat_toggle_modes = 0x00000002;
        public static final int PlayerControlView_rewind_increment = 0x00000003;
        public static final int PlayerControlView_show_shuffle_button = 0x00000004;
        public static final int PlayerControlView_show_timeout = 0x00000005;
        public static final int[] PlayerView = null;
        public static final int PlayerView_auto_show = 0x0000000f;
        public static final int PlayerView_controller_layout_id = 0x00000000;
        public static final int PlayerView_default_artwork = 0x0000000b;
        public static final int PlayerView_fastforward_increment = 0x00000001;
        public static final int PlayerView_hide_during_ads = 0x0000000e;
        public static final int PlayerView_hide_on_touch = 0x0000000d;
        public static final int PlayerView_keep_content_on_player_reset = 0x00000011;
        public static final int PlayerView_player_layout_id = 0x00000002;
        public static final int PlayerView_repeat_toggle_modes = 0x00000003;
        public static final int PlayerView_resize_mode = 0x00000004;
        public static final int PlayerView_rewind_increment = 0x00000005;
        public static final int PlayerView_show_buffering = 0x00000010;
        public static final int PlayerView_show_shuffle_button = 0x00000006;
        public static final int PlayerView_show_timeout = 0x00000007;
        public static final int PlayerView_shutter_background_color = 0x0000000a;
        public static final int PlayerView_surface_type = 0x00000008;
        public static final int PlayerView_use_artwork = 0x00000009;
        public static final int PlayerView_use_controller = 0x0000000c;

        static {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/R$styleable;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/R$styleable;-><clinit>()V");
                safedk_R$styleable_clinit_97efb7893e870ee90205e219deb444a9();
                startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/R$styleable;-><clinit>()V");
            }
        }

        static void safedk_R$styleable_clinit_97efb7893e870ee90205e219deb444a9() {
            AspectRatioFrameLayout = new int[]{com.outfit7.talkingtom.R.attr.resize_mode};
            DefaultTimeBar = new int[]{com.outfit7.talkingtom.R.attr.bar_height, com.outfit7.talkingtom.R.attr.touch_target_height, com.outfit7.talkingtom.R.attr.ad_marker_width, com.outfit7.talkingtom.R.attr.scrubber_enabled_size, com.outfit7.talkingtom.R.attr.scrubber_disabled_size, com.outfit7.talkingtom.R.attr.scrubber_dragged_size, com.outfit7.talkingtom.R.attr.scrubber_drawable, com.outfit7.talkingtom.R.attr.played_color, com.outfit7.talkingtom.R.attr.scrubber_color, com.outfit7.talkingtom.R.attr.buffered_color, com.outfit7.talkingtom.R.attr.unplayed_color, com.outfit7.talkingtom.R.attr.ad_marker_color, com.outfit7.talkingtom.R.attr.played_ad_marker_color};
            FontFamily = new int[]{com.outfit7.talkingtom.R.attr.fontProviderAuthority, com.outfit7.talkingtom.R.attr.fontProviderPackage, com.outfit7.talkingtom.R.attr.fontProviderQuery, com.outfit7.talkingtom.R.attr.fontProviderCerts, com.outfit7.talkingtom.R.attr.fontProviderFetchStrategy, com.outfit7.talkingtom.R.attr.fontProviderFetchTimeout};
            FontFamilyFont = new int[]{android.R.attr.font, android.R.attr.fontWeight, android.R.attr.fontStyle, com.outfit7.talkingtom.R.attr.fontStyle, com.outfit7.talkingtom.R.attr.font, com.outfit7.talkingtom.R.attr.fontWeight};
            PlayerControlView = new int[]{com.outfit7.talkingtom.R.attr.controller_layout_id, com.outfit7.talkingtom.R.attr.fastforward_increment, com.outfit7.talkingtom.R.attr.repeat_toggle_modes, com.outfit7.talkingtom.R.attr.rewind_increment, com.outfit7.talkingtom.R.attr.show_shuffle_button, com.outfit7.talkingtom.R.attr.show_timeout};
            PlayerView = new int[]{com.outfit7.talkingtom.R.attr.controller_layout_id, com.outfit7.talkingtom.R.attr.fastforward_increment, com.outfit7.talkingtom.R.attr.player_layout_id, com.outfit7.talkingtom.R.attr.repeat_toggle_modes, com.outfit7.talkingtom.R.attr.resize_mode, com.outfit7.talkingtom.R.attr.rewind_increment, com.outfit7.talkingtom.R.attr.show_shuffle_button, com.outfit7.talkingtom.R.attr.show_timeout, com.outfit7.talkingtom.R.attr.surface_type, com.outfit7.talkingtom.R.attr.use_artwork, com.outfit7.talkingtom.R.attr.shutter_background_color, com.outfit7.talkingtom.R.attr.default_artwork, com.outfit7.talkingtom.R.attr.use_controller, com.outfit7.talkingtom.R.attr.hide_on_touch, com.outfit7.talkingtom.R.attr.hide_during_ads, com.outfit7.talkingtom.R.attr.auto_show, com.outfit7.talkingtom.R.attr.show_buffering, com.outfit7.talkingtom.R.attr.keep_content_on_player_reset};
        }
    }
}
