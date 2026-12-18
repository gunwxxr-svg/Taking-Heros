package com.google.android.exoplayer2.ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.DrawableRes;
import android.support.annotation.Nullable;
import android.support.annotation.StringRes;
import android.support.v4.app.NotificationCompat;
import android.support.v4.app.NotificationManagerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ControlDispatcher;
import com.google.android.exoplayer2.DefaultControlDispatcher;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NotificationUtil;
import com.google.android.exoplayer2.util.Util;
import com.mintegral.msdk.interstitial.view.MTGInterstitialActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.ExoPlayerNotificationsBridge;
import com.safedk.android.utils.Logger;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes.dex */
public class PlayerNotificationManager {
    public static final String ACTION_FAST_FORWARD = "com.google.android.exoplayer.ffwd";
    public static final String ACTION_NEXT = "com.google.android.exoplayer.next";
    public static final String ACTION_PAUSE = "com.google.android.exoplayer.pause";
    public static final String ACTION_PLAY = "com.google.android.exoplayer.play";
    public static final String ACTION_PREVIOUS = "com.google.android.exoplayer.prev";
    public static final String ACTION_REWIND = "com.google.android.exoplayer.rewind";
    public static final String ACTION_STOP = "com.google.android.exoplayer.stop";
    public static final int DEFAULT_FAST_FORWARD_MS = 15000;
    public static final int DEFAULT_REWIND_MS = 5000;
    private static final long MAX_POSITION_FOR_SEEK_TO_PREVIOUS = 3000;
    private int badgeIconType;
    private final String channelId;
    private int color;
    private boolean colorized;
    private final Context context;
    private ControlDispatcher controlDispatcher;
    private int currentNotificationTag;

    @Nullable
    private final CustomActionReceiver customActionReceiver;
    private final Map<String, NotificationCompat.Action> customActions;
    private int defaults;
    private long fastForwardMs;
    private final IntentFilter intentFilter;
    private boolean isNotificationStarted;
    private int lastPlaybackState;
    private final Handler mainHandler;
    private final MediaDescriptionAdapter mediaDescriptionAdapter;

    @Nullable
    private MediaSessionCompat.Token mediaSessionToken;
    private final NotificationBroadcastReceiver notificationBroadcastReceiver;
    private final int notificationId;

    @Nullable
    private NotificationListener notificationListener;
    private final NotificationManagerCompat notificationManager;
    private boolean ongoing;
    private final Map<String, NotificationCompat.Action> playbackActions;

    @Nullable
    private Player player;
    private final Player.EventListener playerListener;
    private int priority;
    private long rewindMs;

    @DrawableRes
    private int smallIconResourceId;

    @Nullable
    private String stopAction;

    @Nullable
    private PendingIntent stopPendingIntent;
    private boolean useChronometer;
    private boolean useNavigationActions;
    private boolean usePlayPauseActions;
    private int visibility;
    private boolean wasPlayWhenReady;

    public interface CustomActionReceiver {
        Map<String, NotificationCompat.Action> createCustomActions(Context context);

        List<String> getCustomActions(Player player);

        void onCustomAction(Player player, String str, Intent intent);
    }

    public interface MediaDescriptionAdapter {
        @Nullable
        PendingIntent createCurrentContentIntent(Player player);

        @Nullable
        String getCurrentContentText(Player player);

        String getCurrentContentTitle(Player player);

        @Nullable
        Bitmap getCurrentLargeIcon(Player player, BitmapCallback bitmapCallback);
    }

    public interface NotificationListener {
        void onNotificationCancelled(int i);

        void onNotificationStarted(int i, Notification notification);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Priority {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Visibility {
    }

    public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addAction(p1);
    }

    public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
    }

    public final class BitmapCallback {
        private final int notificationTag;

        private BitmapCallback(int notificationTag) {
            this.notificationTag = notificationTag;
        }

        public void onBitmap(final Bitmap bitmap) {
            if (bitmap != null) {
                PlayerNotificationManager.this.mainHandler.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.PlayerNotificationManager.BitmapCallback.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (PlayerNotificationManager.this.player != null && BitmapCallback.this.notificationTag == PlayerNotificationManager.this.currentNotificationTag && PlayerNotificationManager.this.isNotificationStarted) {
                            PlayerNotificationManager.this.updateNotification(bitmap);
                        }
                    }
                });
            }
        }
    }

    public static PlayerNotificationManager createWithNotificationChannel(Context context, String channelId, @StringRes int channelName, int notificationId, MediaDescriptionAdapter mediaDescriptionAdapter) {
        NotificationUtil.createNotificationChannel(context, channelId, channelName, 2);
        return new PlayerNotificationManager(context, channelId, notificationId, mediaDescriptionAdapter);
    }

    public PlayerNotificationManager(Context context, String channelId, int notificationId, MediaDescriptionAdapter mediaDescriptionAdapter) {
        this(context, channelId, notificationId, mediaDescriptionAdapter, null);
    }

    public PlayerNotificationManager(Context context, String channelId, int notificationId, MediaDescriptionAdapter mediaDescriptionAdapter, @Nullable CustomActionReceiver customActionReceiver) {
        Map<String, NotificationCompat.Action> mapEmptyMap;
        this.context = context.getApplicationContext();
        this.channelId = channelId;
        this.notificationId = notificationId;
        this.mediaDescriptionAdapter = mediaDescriptionAdapter;
        this.customActionReceiver = customActionReceiver;
        this.controlDispatcher = new DefaultControlDispatcher();
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.notificationManager = NotificationManagerCompat.from(context);
        this.playerListener = new PlayerListener();
        this.notificationBroadcastReceiver = new NotificationBroadcastReceiver(this);
        this.intentFilter = new IntentFilter();
        this.useNavigationActions = true;
        this.usePlayPauseActions = true;
        this.ongoing = true;
        this.colorized = true;
        this.useChronometer = true;
        this.color = 0;
        this.smallIconResourceId = R.drawable.exo_notification_small_icon;
        this.defaults = 0;
        this.priority = -1;
        this.fastForwardMs = MTGInterstitialActivity.WEB_LOAD_TIME;
        this.rewindMs = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.stopAction = ACTION_STOP;
        this.badgeIconType = 1;
        this.visibility = 1;
        this.playbackActions = createPlaybackActions(context);
        for (String action : this.playbackActions.keySet()) {
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(this.intentFilter, action);
        }
        if (customActionReceiver != null) {
            mapEmptyMap = customActionReceiver.createCustomActions(context);
        } else {
            mapEmptyMap = Collections.emptyMap();
        }
        this.customActions = mapEmptyMap;
        for (String action2 : this.customActions.keySet()) {
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(this.intentFilter, action2);
        }
        this.stopPendingIntent = ((NotificationCompat.Action) Assertions.checkNotNull(this.playbackActions.get(ACTION_STOP))).actionIntent;
    }

    public final void setPlayer(@Nullable Player player) {
        if (this.player != player) {
            if (this.player != null) {
                this.player.removeListener(this.playerListener);
                if (player == null) {
                    stopNotification();
                }
            }
            this.player = player;
            if (player != null) {
                this.wasPlayWhenReady = player.getPlayWhenReady();
                this.lastPlaybackState = player.getPlaybackState();
                player.addListener(this.playerListener);
                if (this.lastPlaybackState != 1) {
                    startOrUpdateNotification();
                }
            }
        }
    }

    public final void setControlDispatcher(ControlDispatcher controlDispatcher) {
        if (controlDispatcher == null) {
            controlDispatcher = new DefaultControlDispatcher();
        }
        this.controlDispatcher = controlDispatcher;
    }

    public final void setNotificationListener(NotificationListener notificationListener) {
        this.notificationListener = notificationListener;
    }

    public final void setFastForwardIncrementMs(long fastForwardMs) {
        if (this.fastForwardMs != fastForwardMs) {
            this.fastForwardMs = fastForwardMs;
            maybeUpdateNotification();
        }
    }

    public final void setRewindIncrementMs(long rewindMs) {
        if (this.rewindMs != rewindMs) {
            this.rewindMs = rewindMs;
            maybeUpdateNotification();
        }
    }

    public final void setUseNavigationActions(boolean useNavigationActions) {
        if (this.useNavigationActions != useNavigationActions) {
            this.useNavigationActions = useNavigationActions;
            maybeUpdateNotification();
        }
    }

    public final void setUsePlayPauseActions(boolean usePlayPauseActions) {
        if (this.usePlayPauseActions != usePlayPauseActions) {
            this.usePlayPauseActions = usePlayPauseActions;
            maybeUpdateNotification();
        }
    }

    public final void setStopAction(@Nullable String stopAction) {
        if (!Util.areEqual(stopAction, this.stopAction)) {
            this.stopAction = stopAction;
            if (ACTION_STOP.equals(stopAction)) {
                this.stopPendingIntent = ((NotificationCompat.Action) Assertions.checkNotNull(this.playbackActions.get(ACTION_STOP))).actionIntent;
            } else if (stopAction != null) {
                this.stopPendingIntent = ((NotificationCompat.Action) Assertions.checkNotNull(this.customActions.get(stopAction))).actionIntent;
            } else {
                this.stopPendingIntent = null;
            }
            maybeUpdateNotification();
        }
    }

    public final void setMediaSessionToken(MediaSessionCompat.Token token) {
        if (!Util.areEqual(this.mediaSessionToken, token)) {
            this.mediaSessionToken = token;
            maybeUpdateNotification();
        }
    }

    public final void setBadgeIconType(int badgeIconType) {
        if (this.badgeIconType != badgeIconType) {
            switch (badgeIconType) {
                case 0:
                case 1:
                case 2:
                    this.badgeIconType = badgeIconType;
                    maybeUpdateNotification();
                    return;
                default:
                    throw new IllegalArgumentException();
            }
        }
    }

    public final void setColorized(boolean colorized) {
        if (this.colorized != colorized) {
            this.colorized = colorized;
            maybeUpdateNotification();
        }
    }

    public final void setDefaults(int defaults) {
        if (this.defaults != defaults) {
            this.defaults = defaults;
            maybeUpdateNotification();
        }
    }

    public final void setColor(int color) {
        if (this.color != color) {
            this.color = color;
            maybeUpdateNotification();
        }
    }

    public final void setOngoing(boolean ongoing) {
        if (this.ongoing != ongoing) {
            this.ongoing = ongoing;
            maybeUpdateNotification();
        }
    }

    public final void setPriority(int priority) {
        if (this.priority != priority) {
            switch (priority) {
                case -2:
                case -1:
                case 0:
                case 1:
                case 2:
                    this.priority = priority;
                    maybeUpdateNotification();
                    return;
                default:
                    throw new IllegalArgumentException();
            }
        }
    }

    public final void setSmallIcon(@DrawableRes int smallIconResourceId) {
        if (this.smallIconResourceId != smallIconResourceId) {
            this.smallIconResourceId = smallIconResourceId;
            maybeUpdateNotification();
        }
    }

    public final void setUseChronometer(boolean useChronometer) {
        if (this.useChronometer != useChronometer) {
            this.useChronometer = useChronometer;
            maybeUpdateNotification();
        }
    }

    public final void setVisibility(int visibility) {
        if (this.visibility != visibility) {
            switch (visibility) {
                case -1:
                case 0:
                case 1:
                    this.visibility = visibility;
                    maybeUpdateNotification();
                    return;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresNonNull({"player"})
    public Notification updateNotification(@Nullable Bitmap bitmap) {
        Notification notification = createNotification(this.player, bitmap);
        ExoPlayerNotificationsBridge.notificationManagerCompatNotify(this.notificationManager, this.notificationId, notification);
        return notification;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startOrUpdateNotification() {
        if (this.player != null) {
            Notification notification = updateNotification(null);
            if (!this.isNotificationStarted) {
                this.isNotificationStarted = true;
                this.context.registerReceiver(this.notificationBroadcastReceiver, this.intentFilter);
                if (this.notificationListener != null) {
                    this.notificationListener.onNotificationStarted(this.notificationId, notification);
                }
            }
        }
    }

    private void maybeUpdateNotification() {
        if (this.isNotificationStarted && this.player != null) {
            updateNotification(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopNotification() {
        if (this.isNotificationStarted) {
            ExoPlayerNotificationsBridge.notificationManagerCompatCancel(this.notificationManager, this.notificationId);
            this.isNotificationStarted = false;
            this.context.unregisterReceiver(this.notificationBroadcastReceiver);
            if (this.notificationListener != null) {
                this.notificationListener.onNotificationCancelled(this.notificationId);
            }
        }
    }

    protected Notification createNotification(Player player, @Nullable Bitmap largeIcon) {
        NotificationCompat.Action action;
        boolean isPlayingAd = player.isPlayingAd();
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this.context, this.channelId);
        List<String> actionNames = getActions(player);
        for (int i = 0; i < actionNames.size(); i++) {
            String actionName = actionNames.get(i);
            if (this.playbackActions.containsKey(actionName)) {
                action = this.playbackActions.get(actionName);
            } else {
                action = this.customActions.get(actionName);
            }
            if (action != null) {
                builder.addAction(action);
            }
        }
        android.support.v4.media.app.NotificationCompat.MediaStyle mediaStyle = new android.support.v4.media.app.NotificationCompat.MediaStyle();
        builder.setStyle(mediaStyle);
        if (this.mediaSessionToken != null) {
            mediaStyle.setMediaSession(this.mediaSessionToken);
        }
        mediaStyle.setShowActionsInCompactView(getActionIndicesForCompactView(player));
        boolean useStopAction = (this.stopAction == null || isPlayingAd) ? false : true;
        mediaStyle.setShowCancelButton(useStopAction);
        if (useStopAction && this.stopPendingIntent != null) {
            builder.setDeleteIntent(this.stopPendingIntent);
            mediaStyle.setCancelButtonIntent(this.stopPendingIntent);
        }
        builder.setBadgeIconType(this.badgeIconType).setOngoing(this.ongoing).setColor(this.color).setColorized(this.colorized).setSmallIcon(this.smallIconResourceId).setVisibility(this.visibility).setPriority(this.priority).setDefaults(this.defaults);
        if (this.useChronometer && !player.isCurrentWindowDynamic() && player.getPlayWhenReady() && player.getPlaybackState() == 3) {
            builder.setWhen(System.currentTimeMillis() - player.getContentPosition()).setShowWhen(true).setUsesChronometer(true);
        } else {
            builder.setShowWhen(false).setUsesChronometer(false);
        }
        builder.setContentTitle(this.mediaDescriptionAdapter.getCurrentContentTitle(player));
        builder.setContentText(this.mediaDescriptionAdapter.getCurrentContentText(player));
        if (largeIcon == null) {
            MediaDescriptionAdapter mediaDescriptionAdapter = this.mediaDescriptionAdapter;
            int i2 = this.currentNotificationTag + 1;
            this.currentNotificationTag = i2;
            largeIcon = mediaDescriptionAdapter.getCurrentLargeIcon(player, new BitmapCallback(i2));
        }
        if (largeIcon != null) {
            builder.setLargeIcon(largeIcon);
        }
        PendingIntent contentIntent = this.mediaDescriptionAdapter.createCurrentContentIntent(player);
        if (contentIntent != null) {
            builder.setContentIntent(contentIntent);
        }
        return builder.build();
    }

    protected List<String> getActions(Player player) {
        List<String> stringActions = new ArrayList<>();
        if (!player.isPlayingAd()) {
            if (this.useNavigationActions) {
                stringActions.add(ACTION_PREVIOUS);
            }
            if (this.rewindMs > 0) {
                stringActions.add(ACTION_REWIND);
            }
            if (this.usePlayPauseActions) {
                if (player.getPlayWhenReady()) {
                    stringActions.add(ACTION_PAUSE);
                } else {
                    stringActions.add(ACTION_PLAY);
                }
            }
            if (this.fastForwardMs > 0) {
                stringActions.add(ACTION_FAST_FORWARD);
            }
            if (this.useNavigationActions && player.getNextWindowIndex() != -1) {
                stringActions.add(ACTION_NEXT);
            }
            if (this.customActionReceiver != null) {
                stringActions.addAll(this.customActionReceiver.getCustomActions(player));
            }
            if (ACTION_STOP.equals(this.stopAction)) {
                stringActions.add(this.stopAction);
            }
        }
        return stringActions;
    }

    protected int[] getActionIndicesForCompactView(Player player) {
        if (!this.usePlayPauseActions) {
            return new int[0];
        }
        int actionIndex = this.useNavigationActions ? 1 : 0;
        return new int[]{actionIndex + (this.fastForwardMs > 0 ? 1 : 0)};
    }

    private static Map<String, NotificationCompat.Action> createPlaybackActions(Context context) {
        Map<String, NotificationCompat.Action> actions = new HashMap<>();
        Intent playIntent = safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(new Intent(ACTION_PLAY), context.getPackageName());
        actions.put(ACTION_PLAY, new NotificationCompat.Action(R.drawable.exo_notification_play, context.getString(R.string.exo_controls_play_description), PendingIntent.getBroadcast(context, 0, playIntent, 268435456)));
        Intent pauseIntent = safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(new Intent(ACTION_PAUSE), context.getPackageName());
        actions.put(ACTION_PAUSE, new NotificationCompat.Action(R.drawable.exo_notification_pause, context.getString(R.string.exo_controls_pause_description), PendingIntent.getBroadcast(context, 0, pauseIntent, 268435456)));
        Intent stopIntent = safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(new Intent(ACTION_STOP), context.getPackageName());
        actions.put(ACTION_STOP, new NotificationCompat.Action(R.drawable.exo_notification_stop, context.getString(R.string.exo_controls_stop_description), PendingIntent.getBroadcast(context, 0, stopIntent, 268435456)));
        Intent rewindIntent = safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(new Intent(ACTION_REWIND), context.getPackageName());
        actions.put(ACTION_REWIND, new NotificationCompat.Action(R.drawable.exo_notification_rewind, context.getString(R.string.exo_controls_rewind_description), PendingIntent.getBroadcast(context, 0, rewindIntent, 268435456)));
        Intent fastForwardIntent = safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(new Intent(ACTION_FAST_FORWARD), context.getPackageName());
        actions.put(ACTION_FAST_FORWARD, new NotificationCompat.Action(R.drawable.exo_notification_fastforward, context.getString(R.string.exo_controls_fastforward_description), PendingIntent.getBroadcast(context, 0, fastForwardIntent, 268435456)));
        Intent previousIntent = safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(new Intent(ACTION_PREVIOUS), context.getPackageName());
        actions.put(ACTION_PREVIOUS, new NotificationCompat.Action(R.drawable.exo_notification_previous, context.getString(R.string.exo_controls_previous_description), PendingIntent.getBroadcast(context, 0, previousIntent, 268435456)));
        Intent nextIntent = safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(new Intent(ACTION_NEXT), context.getPackageName());
        actions.put(ACTION_NEXT, new NotificationCompat.Action(R.drawable.exo_notification_next, context.getString(R.string.exo_controls_next_description), PendingIntent.getBroadcast(context, 0, nextIntent, 268435456)));
        return actions;
    }

    private class PlayerListener extends Player.DefaultEventListener {
        private PlayerListener() {
        }

        @Override // com.google.android.exoplayer2.Player.DefaultEventListener, com.google.android.exoplayer2.Player.EventListener
        public void onPlayerStateChanged(boolean playWhenReady, int playbackState) {
            if ((PlayerNotificationManager.this.wasPlayWhenReady != playWhenReady && playbackState != 1) || PlayerNotificationManager.this.lastPlaybackState != playbackState) {
                PlayerNotificationManager.this.startOrUpdateNotification();
            }
            PlayerNotificationManager.this.wasPlayWhenReady = playWhenReady;
            PlayerNotificationManager.this.lastPlaybackState = playbackState;
        }

        @Override // com.google.android.exoplayer2.Player.DefaultEventListener, com.google.android.exoplayer2.Player.EventListener
        public void onTimelineChanged(Timeline timeline, @Nullable Object manifest, int reason) {
            if (PlayerNotificationManager.this.player != null && PlayerNotificationManager.this.player.getPlaybackState() != 1) {
                PlayerNotificationManager.this.startOrUpdateNotification();
            }
        }

        @Override // com.google.android.exoplayer2.Player.DefaultEventListener, com.google.android.exoplayer2.Player.EventListener
        public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            if (PlayerNotificationManager.this.player != null && PlayerNotificationManager.this.player.getPlaybackState() != 1) {
                PlayerNotificationManager.this.startOrUpdateNotification();
            }
        }

        @Override // com.google.android.exoplayer2.Player.DefaultEventListener, com.google.android.exoplayer2.Player.EventListener
        public void onPositionDiscontinuity(int reason) {
            PlayerNotificationManager.this.startOrUpdateNotification();
        }

        @Override // com.google.android.exoplayer2.Player.DefaultEventListener, com.google.android.exoplayer2.Player.EventListener
        public void onRepeatModeChanged(int repeatMode) {
            if (PlayerNotificationManager.this.player != null && PlayerNotificationManager.this.player.getPlaybackState() != 1) {
                PlayerNotificationManager.this.startOrUpdateNotification();
            }
        }
    }

    private class NotificationBroadcastReceiver extends BroadcastReceiver {
        final /* synthetic */ PlayerNotificationManager this$0;
        private final Timeline.Window window;

        /* JADX WARN: Illegal instructions before constructor call */
        public NotificationBroadcastReceiver(PlayerNotificationManager playerNotificationManager) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerNotificationManager$NotificationBroadcastReceiver;-><init>(Lcom/google/android/exoplayer2/ui/PlayerNotificationManager;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(playerNotificationManager, startTimeStats);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerNotificationManager$NotificationBroadcastReceiver;-><init>(Lcom/google/android/exoplayer2/ui/PlayerNotificationManager;)V");
        }

        public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
            return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerNotificationManager$NotificationBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerNotificationManager$NotificationBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_PlayerNotificationManager$NotificationBroadcastReceiver_onReceive_b3298af421fd987c2490fd88278b4afd(context, intent);
                startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerNotificationManager$NotificationBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private NotificationBroadcastReceiver(PlayerNotificationManager p1, StartTimeStats p2) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerNotificationManager$NotificationBroadcastReceiver;-><init>(Lcom/google/android/exoplayer2/ui/PlayerNotificationManager;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ui/PlayerNotificationManager$NotificationBroadcastReceiver;-><init>(Lcom/google/android/exoplayer2/ui/PlayerNotificationManager;)V")) {
                this.this$0 = p1;
            } else {
                this.this$0 = p1;
                this.window = new Timeline.Window();
            }
        }

        public void safedk_PlayerNotificationManager$NotificationBroadcastReceiver_onReceive_b3298af421fd987c2490fd88278b4afd(Context p0, Intent p1) {
            Player player = this.this$0.player;
            if (player != null && this.this$0.isNotificationStarted) {
                String action = safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1);
                if (PlayerNotificationManager.ACTION_PLAY.equals(action) || PlayerNotificationManager.ACTION_PAUSE.equals(action)) {
                    this.this$0.controlDispatcher.dispatchSetPlayWhenReady(player, PlayerNotificationManager.ACTION_PLAY.equals(action));
                    return;
                }
                if (PlayerNotificationManager.ACTION_FAST_FORWARD.equals(action) || PlayerNotificationManager.ACTION_REWIND.equals(action)) {
                    long increment = PlayerNotificationManager.ACTION_FAST_FORWARD.equals(action) ? this.this$0.fastForwardMs : -this.this$0.rewindMs;
                    this.this$0.controlDispatcher.dispatchSeekTo(player, player.getCurrentWindowIndex(), player.getCurrentPosition() + increment);
                    return;
                }
                if (PlayerNotificationManager.ACTION_NEXT.equals(action)) {
                    int nextWindowIndex = player.getNextWindowIndex();
                    if (nextWindowIndex != -1) {
                        this.this$0.controlDispatcher.dispatchSeekTo(player, nextWindowIndex, C.TIME_UNSET);
                        return;
                    }
                    return;
                }
                if (PlayerNotificationManager.ACTION_PREVIOUS.equals(action)) {
                    player.getCurrentTimeline().getWindow(player.getCurrentWindowIndex(), this.window);
                    int previousWindowIndex = player.getPreviousWindowIndex();
                    if (previousWindowIndex == -1 || (player.getCurrentPosition() > 3000 && (!this.window.isDynamic || this.window.isSeekable))) {
                        this.this$0.controlDispatcher.dispatchSeekTo(player, player.getCurrentWindowIndex(), C.TIME_UNSET);
                        return;
                    } else {
                        this.this$0.controlDispatcher.dispatchSeekTo(player, previousWindowIndex, C.TIME_UNSET);
                        return;
                    }
                }
                if (PlayerNotificationManager.ACTION_STOP.equals(action)) {
                    this.this$0.controlDispatcher.dispatchStop(player, true);
                    this.this$0.stopNotification();
                } else if (this.this$0.customActionReceiver != null && this.this$0.customActions.containsKey(action)) {
                    this.this$0.customActionReceiver.onCustomAction(player, action, p1);
                }
            }
        }
    }
}
