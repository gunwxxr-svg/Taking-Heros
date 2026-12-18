package com.outfit7.talkingfriends.gui.view.recordermenu;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Parcelable;
import android.support.v4.content.FileProvider;
import android.text.Html;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.outfit7.engine.Engine;
import com.outfit7.funnetworks.agegate.AgeGateState;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.funnetworks.util.FunnetworkFileProvider;
import com.outfit7.talkingfriends.Analytics;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.ViewHandler;
import com.outfit7.talkingfriends.activity.AnimationPlayer;
import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.talkingfriends.gui.O7ImageButton;
import com.outfit7.talkingfriends.gui.view.agegate.AgeGateAction;
import com.outfit7.talkingfriends.gui.view.agegate.AgeGateDialog;
import com.outfit7.talkingfriends.gui.view.agegate.AgeGateView;
import com.outfit7.talkingfriends.gui.view.sharinglist.SharingListObject;
import com.outfit7.talkingfriends.ui.state.UiStateManager;
import com.outfit7.util.MediaScannerNotifier;
import com.outfit7.util.Util;
import com.outfit7.video.avi.AviCreator;
import com.outfit7.video.avi.AviCreatorListener;
import com.outfit7.video.avi.AviData;
import com.outfit7.video.publish.PublishToRingtone;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public class RecorderMenuView extends RecorderViewHelper implements EventListener, OnBannerChangeListener {
    public static final String MIME_TYPE = "video/mp4";
    private static final int PENDING_onButtonClick = 1;
    private static final int PENDING_saveVideoToSDCard = 2;
    private static final int PENDING_sendViaMMS = 4;
    private static final int PENDING_sendViaMail = 3;
    private static final int PENDING_setAsRingtone = 5;
    public static final long RINGTONE_BUTTON_MIN_PRESSED_MS = 3000;
    private static final String SMS_BODY = "sms_body";
    private AgeGateView ageScreeningView;
    private LinearLayout buttonsListView;
    private LinearLayout buttonsListViewLeft;
    private LinearLayout buttonsListViewRight;
    private String contentPath;
    private Uri contentUri;
    private Runnable currentTask;
    private RecorderViewHelper currentView;
    private O7ImageButton galleryButton;
    protected AlertDialog holdRingtoneButtonDialog;
    private int includeID;
    private boolean landscape;
    private int landscapePutButtonCounter;
    private RecorderMenuMailView mailView;
    private Activity main;
    private View mainMenuView;
    protected MainProxy mainProxy;
    private MediaScannerNotifier mediaScannerNotifier;
    private RecorderMenuMMSView mmsView;
    private PackageManager packageManager;
    private Pair<Integer, Pair<String, ResolveInfo>> pendingSharingAction;
    private boolean playActivityLaunched;
    private TextView playText;
    private RecorderMenuProgressView progressView;
    private boolean resumingFromPermissionDialog;
    private O7ImageButton ringtoneButton;
    private AviCreatorListener ringtoneCreatorListener;
    private RecorderMenuRingtoneView ringtoneView;
    private RecorderMenuSDCardView sdCardView;
    private Intent sendIntent;
    protected AlertDialog setAsRingtoneDialog;
    private TextView shareToText;
    private LinkedList<SharingListObject> sharingListObjects;
    private ScrollView sharingListScrollView;
    private UiStateManager uiStateManager;
    private AviCreatorListener videoCreatorListener;
    private ViewHandler viewHandler;

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setType(p1);
    }

    public RecorderMenuView(Activity main, int includeID) {
        this(main, includeID, false);
    }

    public RecorderMenuView(Activity main, int includeID, boolean landscape) {
        this.landscape = false;
        this.playActivityLaunched = false;
        this.resumingFromPermissionDialog = false;
        this.pendingSharingAction = null;
        this.main = main;
        this.includeID = includeID;
        this.landscape = landscape;
        this.mainProxy = TalkingFriendsApplication.getMainActivity();
        this.packageManager = main.getPackageManager();
    }

    private void initView() {
        this.uiStateManager = new UiStateManager();
        ViewGroup container = (ViewGroup) this.main.findViewById(this.includeID);
        this.mainView = this.main.getLayoutInflater().inflate(R.layout.recorder_menu, container);
        int bannerHeightInPx = this.mainProxy.mO7adsManager.getBannerHeightInPx(this.mainProxy.getApplicationContext());
        for (int index = 0; index < ((ViewGroup) this.mainView).getChildCount(); index++) {
            ((ViewGroup) this.mainView).getChildAt(index).setPadding(0, bannerHeightInPx, 0, 0);
        }
        this.mainProxy.mO7adsManager.addOnBannerChangeListener(this);
        this.mainMenuView = this.mainView.findViewById(R.id.recorderMenuMainMenu);
        this.sharingListScrollView = (ScrollView) this.mainView.findViewById(R.id.recorderMenuButtonsScrollView);
        this.buttonsListView = (LinearLayout) this.main.findViewById(R.id.recorderMenuButtonsLinearLayout);
        this.buttonsListViewLeft = (LinearLayout) this.main.findViewById(R.id.recorderMenuButtonsLinearLayoutLeft);
        this.buttonsListViewRight = (LinearLayout) this.main.findViewById(R.id.recorderMenuButtonsLinearLayoutRight);
        this.shareToText = (TextView) this.main.findViewById(R.id.recorderMenuShareToTextView);
        this.playText = (TextView) this.main.findViewById(R.id.recorderMenuButtonPlay);
        Typeface extraBoldTypeface = Util.getFont(this.main.getString(R.string.info_web_screen_extra_bold_typeface), this.main.getAssets());
        Typeface semiBoldTypeface = Util.getFont(this.main.getString(R.string.info_web_screen_semi_bold_typeface), this.main.getAssets());
        if (extraBoldTypeface != null) {
            this.shareToText.setTypeface(semiBoldTypeface);
            this.shareToText.setText(this.shareToText.getText().toString().toUpperCase());
            this.playText.setTypeface(extraBoldTypeface);
        }
        if (this.landscape && !showSingleColumn()) {
            this.buttonsListView.setOrientation(0);
            this.buttonsListViewLeft.setVisibility(0);
            this.buttonsListViewRight.setVisibility(0);
        }
        this.progressView = new RecorderMenuProgressView(this);
        this.sdCardView = new RecorderMenuSDCardView(this);
        this.mailView = new RecorderMenuMailView(this);
        this.mmsView = new RecorderMenuMMSView(this);
        this.ringtoneView = new RecorderMenuRingtoneView(this);
        this.sharingListObjects = SharingListObject.getVideoListFromGridDataOrUseFallback(this.main.getSharedPreferences("prefs", 0));
        this.mediaScannerNotifier = new MediaScannerNotifier(this.main, null) { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.1
            public static Intent safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(Intent p0, String p1, Parcelable p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
            }

            @Override // com.outfit7.util.MediaScannerNotifier, android.media.MediaScannerConnection.OnScanCompletedListener
            public void onScanCompleted(String path, Uri uri) {
                super.onScanCompleted(path, uri);
                RecorderMenuView.this.contentUri = uri;
                RecorderMenuView.this.contentPath = path;
                if (RecorderMenuView.this.sendIntent != null) {
                    safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(RecorderMenuView.this.sendIntent, "android.intent.extra.STREAM", RecorderMenuView.this.contentUri);
                    if (RecorderMenuView.this.currentTask != null) {
                        RecorderMenuView.this.currentTask.run();
                        RecorderMenuView.this.currentTask = null;
                    }
                }
            }
        };
        setupIntent();
        initButtons();
        initViewHandler();
    }

    private void initButtons() {
        this.landscapePutButtonCounter = 0;
        ImageView tempView = (ImageView) this.mainView.findViewById(R.id.recorderMenuButtonClose);
        ButtonOnActionTouchListener closeListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.2
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                RecorderMenuView.this.onBackPressed();
            }
        };
        tempView.setOnTouchListener(closeListener);
        TextView buttonPlay = (TextView) this.mainView.findViewById(R.id.recorderMenuButtonPlay);
        buttonPlay.setText(buttonPlay.getText().toString().toUpperCase());
        ButtonOnActionTouchListener playListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.3
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                RecorderMenuView.this.mainProxy.getEventTracker().logEvent("recording-play", BigQueryCommonEventParams.GroupId.VideoRecording, new String[0]);
                RecorderMenuView.this.playRecordedAnimation();
            }
        };
        buttonPlay.setOnTouchListener(playListener);
        boolean isUserOldEnough = this.mainProxy.getGridManager().getAgeGateInfo().getAgeGatePassed();
        com.outfit7.funnetworks.util.Logger.debug("==AgeGate== initButtons isUserOldEnough: " + isUserOldEnough);
        LinkedHashMap<Pair<String, String>, ResolveInfo> filteredIntents = SharingListObject.filterByIntentsList(this.sharingListObjects, this.packageManager.queryIntentActivities(this.sendIntent, 0));
        for (final Pair<String, String> pair : filteredIntents.keySet()) {
            String groupID = (String) pair.first;
            if (isUserOldEnough || groupID.equalsIgnoreCase(SharingListObject.HARDCODED_GALLERY) || groupID.equalsIgnoreCase(SharingListObject.HARDCODED_RINGTONE)) {
                final ResolveInfo info = filteredIntents.get(pair);
                if (info == null) {
                    handleHardcodedGroup(pair);
                } else {
                    ButtonOnActionTouchListener listener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.4
                        @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
                        public void onRelease(View v, MotionEvent event) {
                            super.onRelease(v, event);
                            RecorderMenuView.this.onButtonClick((String) pair.first, info);
                            RecorderMenuView.this.progressView.setTitleText(((TextView) v).getText().toString());
                        }
                    };
                    O7ImageButton button = createCustomButton(0, 0, listener);
                    button.init(info.loadLabel(this.packageManager), info.loadIcon(this.packageManager));
                    addButton(button);
                }
            }
        }
    }

    private void addButton(View button) {
        if (button != null) {
            Bitmap bmp = com.outfit7.funnetworks.util.Util.drawableToBitmap(button.getBackground());
            BitmapDrawable d = new BitmapDrawable(this.main.getResources(), bmp);
            button.setBackgroundDrawable(d);
            if (!this.landscape) {
                LinearLayout linearLayout = this.buttonsListView;
                if (button != null) {
                    linearLayout.addView(button);
                    return;
                }
                return;
            }
            if (showSingleColumn()) {
                LinearLayout linearLayout2 = this.buttonsListView;
                if (button != null) {
                    linearLayout2.addView(button);
                    return;
                }
                return;
            }
            if (this.landscapePutButtonCounter % 2 == 0) {
                LinearLayout linearLayout3 = this.buttonsListViewLeft;
                if (button != null) {
                    linearLayout3.addView(button);
                }
            } else {
                LinearLayout linearLayout4 = this.buttonsListViewRight;
                if (button != null) {
                    linearLayout4.addView(button);
                }
            }
            this.landscapePutButtonCounter++;
        }
    }

    private void setupIntent() {
        String subject = GridManager.getPromoSharingText(this.main, "video", "MAILSUBJECT", new Object[0]);
        String msg = GridManager.getPromoSharingText(this.main, "video", "default", new Object[0]);
        this.sendIntent = new Intent("android.intent.action.SEND");
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(this.sendIntent, "android.intent.extra.SUBJECT", subject);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(this.sendIntent, "android.intent.extra.TITLE", msg);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(this.sendIntent, "android.intent.extra.TEXT", msg);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(this.sendIntent, SMS_BODY, msg);
        safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(this.sendIntent, "video/mp4");
        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(this.sendIntent, 524288);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkAgeForGroupID(String groupID) {
        if (groupID.equalsIgnoreCase(SharingListObject.HARDCODED_GALLERY) && groupID.equalsIgnoreCase(SharingListObject.HARDCODED_RINGTONE)) {
            return true;
        }
        AgeGateState ageGateState = this.mainProxy.getGridManager().getAgeGateInfo().getAgeGateState();
        com.outfit7.funnetworks.util.Logger.debug("==AgeGate== checkAgeForGroupID ageGateState: " + ageGateState.toString());
        switch (ageGateState) {
            case AGE_GATE_PASSED:
            default:
                return true;
            case AGE_GATE_FAILED:
                return false;
            case AGE_GATE_NEVER_USED:
                showAgeScreeningDialog();
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onButtonClick(final String groupID, final ResolveInfo info) {
        if (!Util.checkSdCard(this.main)) {
            if (Util.showSdCardNeededMessage(this.mainProxy)) {
                this.resumingFromPermissionDialog = true;
                this.pendingSharingAction = new Pair<>(1, new Pair(groupID, info));
                return;
            }
            return;
        }
        Analytics.logEvent("ShareMenuClicked", "video", info.activityInfo.packageName);
        this.mainProxy.getEventTracker().logEvent("share", BigQueryCommonEventParams.GroupId.VideoRecording, "p2", groupID);
        final String msg = GridManager.getPromoSharingText(this.main, "video", groupID, new Object[0]);
        this.currentTask = new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.5
            public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                p0.startActivity(p1);
            }

            public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
            }

            public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
            }

            public static Intent safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(Intent p0, String p1, Parcelable p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
            }

            public static Intent safedk_Intent_putExtra_98e0fe6fa77d20e74eec183e3d653035(Intent p0, String p1, CharSequence p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
            }

            public static Intent safedk_Intent_setClassName_6a64978201389e5c74191fab227b146b(Intent p0, String p1, String p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setClassName(p1, p2);
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean isMail = groupID.equals("MAIL") || groupID.equals("GMAIL");
                if (Build.VERSION.SDK_INT >= 21) {
                    String auth = FunnetworkFileProvider.getFileProviderAuth(RecorderMenuView.this.main);
                    RecorderMenuView.this.contentUri = FileProvider.getUriForFile(RecorderMenuView.this.main, auth, new File(RecorderMenuView.this.contentPath));
                } else {
                    RecorderMenuView.this.contentUri = isMail ? Uri.fromFile(new File(RecorderMenuView.this.getRealPathFromURI(RecorderMenuView.this.mainProxy, RecorderMenuView.this.contentUri))) : RecorderMenuView.this.contentUri;
                }
                safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(RecorderMenuView.this.sendIntent, "android.intent.extra.STREAM", RecorderMenuView.this.contentUri);
                safedk_Intent_putExtra_98e0fe6fa77d20e74eec183e3d653035(RecorderMenuView.this.sendIntent, "android.intent.extra.TEXT", isMail ? Html.fromHtml(msg) : msg);
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(RecorderMenuView.this.sendIntent, RecorderMenuView.SMS_BODY, msg);
                safedk_Intent_setClassName_6a64978201389e5c74191fab227b146b(RecorderMenuView.this.sendIntent, info.activityInfo.packageName, info.activityInfo.name);
                if (Build.VERSION.SDK_INT >= 21) {
                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(RecorderMenuView.this.sendIntent, 2);
                }
                safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(RecorderMenuView.this.main, RecorderMenuView.this.sendIntent);
            }
        };
        if (checkAgeForGroupID(groupID)) {
            if (groupID.equalsIgnoreCase(SharingListObject.HARDCODED_MMS)) {
                convertVideo(true, true, info);
            } else {
                convertVideo(info);
            }
        }
    }

    private void handleHardcodedGroup(Pair<String, String> pair) {
        final String groupID = (String) pair.first;
        View sharingListItem = null;
        if (groupID.equalsIgnoreCase(SharingListObject.HARDCODED_GALLERY)) {
            ButtonOnActionTouchListener listener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.6
                @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
                public void onRelease(View v, MotionEvent event) {
                    super.onRelease(v, event);
                    RecorderMenuView.this.mainProxy.getEventTracker().logEvent("share", BigQueryCommonEventParams.GroupId.VideoRecording, "p2", groupID);
                    RecorderMenuView.this.saveVideoToSDCard();
                    RecorderMenuView.this.progressView.setTitleText(R.string.recorder_menu_button_gallery);
                }
            };
            this.galleryButton = createCustomButton(R.string.recorder_menu_button_gallery, R.drawable.recorder_menu_button_icon_gallery, listener);
            sharingListItem = this.galleryButton;
        } else if (groupID.equalsIgnoreCase(SharingListObject.HARDCODED_MMS) && com.outfit7.funnetworks.util.Util.hasPhoneRadio(this.main)) {
            ButtonOnActionTouchListener listener2 = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.7
                @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
                public void onRelease(View v, MotionEvent event) {
                    super.onRelease(v, event);
                    if (RecorderMenuView.this.checkAgeForGroupID(groupID)) {
                        RecorderMenuView.this.mainProxy.getEventTracker().logEvent("share", BigQueryCommonEventParams.GroupId.VideoRecording, "p2", groupID);
                        RecorderMenuView.this.sendViaMMS();
                        RecorderMenuView.this.progressView.setTitleText(R.string.recorder_menu_button_mms);
                    }
                }
            };
            sharingListItem = createCustomButton(R.string.recorder_menu_button_mms, R.drawable.recorder_menu_button_icon_mms, listener2);
        }
        if (sharingListItem != null) {
            addButton(sharingListItem);
        }
    }

    public O7ImageButton createCustomButton(int stringResourceRID, int imageResourceRID, ButtonOnActionTouchListener listener) {
        O7ImageButton o7ImageButton = (O7ImageButton) View.inflate(this.main, R.layout.o7_image_button, null);
        o7ImageButton.init(stringResourceRID, imageResourceRID);
        o7ImageButton.setOnTouchListener(listener);
        return o7ImageButton;
    }

    public void cancelHoldRingtoneButtonDialog() {
        if (this.holdRingtoneButtonDialog != null) {
            try {
                this.holdRingtoneButtonDialog.cancel();
            } catch (Throwable th) {
            }
            this.holdRingtoneButtonDialog = null;
        }
    }

    private void initViewHandler() {
        this.viewHandler = new ViewHandler() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.8
            @Override // com.outfit7.talkingfriends.ViewHandler
            public boolean onResume() {
                com.outfit7.funnetworks.util.Util.hideSoftKeyboard(RecorderMenuView.this.getMain(), RecorderMenuView.this.getMainView());
                if (RecorderMenuView.this.mainProxy.isGotNewIntent()) {
                    RecorderMenuView.this.hideCurrentView();
                    RecorderMenuView.this.showMainMenuView();
                    RecorderMenuView.this.hideView();
                    return true;
                }
                this.externalAppLaunched = true;
                return false;
            }

            @Override // com.outfit7.talkingfriends.ViewHandler
            public boolean onPause() {
                RecorderMenuView.this.cancelHoldRingtoneButtonDialog();
                RecorderMenuView.this.cancelSetAsRingtoneDialog();
                if (this.activityAlreadyPaused) {
                    return false;
                }
                this.activityAlreadyPaused = true;
                if (!RecorderMenuView.this.getProgressView().isShown()) {
                    return true;
                }
                onBackPressed();
                return true;
            }

            @Override // com.outfit7.talkingfriends.ViewHandler
            public void showView() {
                super.showView();
                RecorderMenuView.this.mainProxy.registerViewHandler(RecorderMenuView.this.viewHandler);
                this.externalAppLaunched = false;
                this.activityAlreadyPaused = false;
            }

            @Override // com.outfit7.talkingfriends.ViewHandler
            public void hideView() {
                super.hideView();
                if (!RecorderMenuView.this.mainProxy.isGotNewIntent()) {
                    if (this.externalAppLaunched) {
                        RecorderMenuView.this.mainProxy.hardResume();
                    } else {
                        RecorderMenuView.this.mainProxy.softResume();
                    }
                }
                RecorderMenuView.this.mainProxy.unregisterViewHandler(this);
            }

            @Override // com.outfit7.talkingfriends.ViewHandler
            public boolean onActivityResult(int requestCode, int resultCode, Intent data) {
                if (requestCode == 7) {
                    RecorderMenuView.this.getMmsView().hideView();
                    RecorderMenuView.this.showMainMenuView();
                    return false;
                }
                if (requestCode == 1) {
                    RecorderMenuView.this.getMailView().hideView();
                    RecorderMenuView.this.showMainMenuView();
                    return false;
                }
                return false;
            }

            @Override // com.outfit7.talkingfriends.ViewHandler
            public boolean isViewVisible() {
                return RecorderMenuView.this.isShown();
            }

            @Override // com.outfit7.talkingfriends.ViewHandler
            public boolean onBackPressed() {
                return RecorderMenuView.this.onBackPressed();
            }
        };
    }

    public void playRecordedAnimation() {
        this.viewHandler.setFlagExternalAppLaunched();
        this.playActivityLaunched = true;
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.main, new Intent(this.main, (Class<?>) AnimationPlayer.class));
    }

    public void saveVideoToSDCard() {
        this.currentTask = null;
        if (!Util.checkSdCard(this.main)) {
            if (Util.showSdCardNeededMessage(this.mainProxy)) {
                this.resumingFromPermissionDialog = true;
                this.pendingSharingAction = new Pair<>(2, null);
                return;
            }
            return;
        }
        Analytics.logEvent("ShareMenuClicked", "video", "library");
        this.currentView = this.sdCardView;
        convertVideo(true);
    }

    public void sendViaMail() {
        this.currentTask = null;
        if (!Util.checkSdCard(this.main)) {
            if (Util.showSdCardNeededMessage(this.mainProxy)) {
                this.resumingFromPermissionDialog = true;
                this.pendingSharingAction = new Pair<>(3, null);
                return;
            }
            return;
        }
        Analytics.logEvent("ShareMenuClicked", "video", "email");
        this.currentView = this.mailView;
        convertVideo(true);
    }

    public void sendViaMMS() {
        this.currentTask = null;
        if (!Util.checkSdCard(this.main)) {
            if (Util.showSdCardNeededMessage(this.mainProxy)) {
                this.resumingFromPermissionDialog = true;
                this.pendingSharingAction = new Pair<>(4, null);
                return;
            }
            return;
        }
        Analytics.logEvent("ShareMenuClicked", "video", "mms");
        this.currentView = this.mmsView;
        convertVideo(true, true);
    }

    public void cancelSetAsRingtoneDialog() {
        if (this.setAsRingtoneDialog != null) {
            try {
                this.setAsRingtoneDialog.cancel();
            } catch (Throwable th) {
            }
            this.setAsRingtoneDialog = null;
        }
    }

    public void setAsRingtone() {
        this.currentTask = null;
        if (!Util.checkSdCard(this.main)) {
            if (Util.showSdCardNeededMessage(this.mainProxy)) {
                this.resumingFromPermissionDialog = true;
                this.pendingSharingAction = new Pair<>(5, null);
                return;
            }
            return;
        }
        Analytics.logEvent("ShareMenuClicked", "video", "ringtone");
        AlertDialog.Builder builder = new AlertDialog.Builder(getMain());
        builder.setMessage(getMain().getString(R.string.recorder_menu_audio_set_as_ringtone_question));
        builder.setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.9
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                RecorderMenuView.this.setAsRingtoneDialog = null;
                Engine.getEngine().getRecorder().stopSoundPlayback();
                RecorderMenuView.this.convertToRingtone();
                dialog.dismiss();
            }
        });
        builder.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.10
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                RecorderMenuView.this.setAsRingtoneDialog = null;
                Engine.getEngine().getRecorder().stopSoundPlayback();
                dialog.dismiss();
            }
        });
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.11
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialog) {
                RecorderMenuView.this.setAsRingtoneDialog = null;
                Engine.getEngine().getRecorder().stopSoundPlayback();
            }
        });
        this.setAsRingtoneDialog = builder.show();
        Engine.getEngine().getRecorder().playbackSound(getMain());
    }

    public boolean onBackPressed() {
        if (!isShown()) {
            return true;
        }
        if (this.main.getResources().getBoolean(R.bool.immersiveMode)) {
            com.outfit7.funnetworks.util.Util.enableImmersiveMode(this.main);
        }
        AviCreator.quitConverting();
        if (this.progressView.isShown()) {
            this.progressView.hideView();
            showMainMenuView();
            return false;
        }
        if (this.currentView != null && this.currentView.isShown()) {
            com.outfit7.funnetworks.util.Util.hideSoftKeyboard(getMain(), getMainView());
            this.currentView.hideView();
            showMainMenuView();
            return false;
        }
        if (!isShown()) {
            return true;
        }
        hideView();
        return false;
    }

    public void convertVideo(ResolveInfo info) {
        convertVideo(true, false, info);
    }

    public void convertVideo() {
        convertVideo(false, false, null);
    }

    public void convertVideo(boolean sdcard) {
        convertVideo(sdcard, false, null);
    }

    public void convertVideo(boolean sdcard, boolean is3gp) {
        convertVideo(sdcard, is3gp, null);
    }

    public void convertVideo(boolean sdcard, boolean is3gp, ResolveInfo info) {
        int newWidth;
        if (this.videoCreatorListener == null) {
            this.videoCreatorListener = createVideoCreatorListener();
        }
        this.progressView.setProgressText(R.string.recorder_menu_converting_video);
        if (info != null) {
            Bitmap icon = com.outfit7.funnetworks.util.Util.drawableToBitmap(info.loadIcon(this.packageManager));
            int width = icon.getWidth();
            int height = icon.getHeight();
            if (this.main.getResources().getBoolean(R.bool.shouldResizeIconToHalfOfSize)) {
                newWidth = this.main.getResources().getDrawable(this.main.getResources().getIdentifier(this.main.getString(R.string.recorder_menu_button_icon_gallery_large_id), "drawable", this.main.getPackageName())).getIntrinsicHeight() / 2;
            } else {
                newWidth = this.main.getResources().getDrawable(this.main.getResources().getIdentifier(this.main.getString(R.string.recorder_menu_button_icon_gallery_large_id), "drawable", this.main.getPackageName())).getIntrinsicHeight();
            }
            int newHeight = newWidth;
            float scaleWidth = newWidth / width;
            float scaleHeight = newHeight / height;
            Matrix matrix = new Matrix();
            matrix.postScale(scaleWidth, scaleHeight);
            Bitmap resizedBitmap = Bitmap.createBitmap(icon, 0, 0, width, height, matrix, true);
            this.progressView.getProgressIcon().setImageDrawable(new BitmapDrawable(this.main.getResources(), resizedBitmap));
        } else {
            this.progressView.setProgressIcon(this.currentView.getProgressIconRID());
        }
        hideMainMenuView();
        Engine.getEngine().recorder.videoGenerator.is3gp = is3gp;
        Engine.getEngine().recorder.videoGenerator.isMP3 = false;
        Engine.getEngine().recorder.videoGenerator.isSDCard = sdcard;
        if (Engine.getEngine().recorder.videoGenerator.start()) {
            AviCreator.renderAvi(sdcard, this.videoCreatorListener, is3gp);
        } else {
            this.videoCreatorListener.onComplete(Engine.getEngine().recorder.getAviData());
        }
    }

    public void convertToRingtone() {
        if (this.ringtoneCreatorListener == null) {
            this.ringtoneCreatorListener = createRingtoneCreatorListener();
        }
        this.currentView = this.ringtoneView;
        this.progressView.setProgressText(R.string.recorder_menu_converting_audio);
        this.progressView.setProgressIcon(this.currentView.getProgressIconRID());
        hideMainMenuView();
        getProgressView().showView();
        Engine.getEngine().recorder.videoGenerator.isMP3 = true;
        if (Engine.getEngine().recorder.videoGenerator.start()) {
            AviCreator.renderAvi(true, this.ringtoneCreatorListener, false, true);
        } else {
            this.ringtoneCreatorListener.onComplete(Engine.getEngine().recorder.getAviData());
        }
    }

    private AviCreatorListener createVideoCreatorListener() {
        return new AviCreatorListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.12
            public static Intent safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(Intent p0, String p1, Parcelable p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
            }

            @Override // com.outfit7.video.avi.AviCreatorListener
            public void onProgressInit(double progressMax) {
                if (RecorderMenuView.this.getProgressView() != null) {
                    RecorderMenuView.this.getProgressView().showView();
                }
            }

            @Override // com.outfit7.video.avi.AviCreatorListener
            public void onProgressUpdate(double progress) {
                if (RecorderMenuView.this.getProgressView() != null) {
                    RecorderMenuView.this.getProgressView().setProgress(progress);
                }
            }

            @Override // com.outfit7.video.avi.AviCreatorListener
            public void onComplete(AviData aviData) {
                TalkingFriendsApplication.getInstance().setAviData(aviData);
                if (RecorderMenuView.this.currentTask != null && RecorderMenuView.this.currentView != null) {
                    RecorderMenuView.this.currentView.hideView();
                    RecorderMenuView.this.currentView = null;
                }
                if (aviData == null) {
                    if (RecorderMenuView.this.currentTask != null && RecorderMenuView.this.sendIntent != null && RecorderMenuView.this.contentUri != null) {
                        safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(RecorderMenuView.this.sendIntent, "android.intent.extra.STREAM", RecorderMenuView.this.contentUri);
                        RecorderMenuView.this.currentTask.run();
                        RecorderMenuView.this.currentTask = null;
                    }
                } else {
                    String path = aviData.getFilePath();
                    if (path.startsWith(Environment.getExternalStorageDirectory().getAbsolutePath())) {
                        RecorderMenuView.this.mediaScannerNotifier.setPath(new File(path));
                        RecorderMenuView.this.mediaScannerNotifier.startMediaScan();
                    } else {
                        RecorderMenuView.this.contentUri = Uri.fromFile(new File(path));
                        if (RecorderMenuView.this.sendIntent != null) {
                            safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(RecorderMenuView.this.sendIntent, "android.intent.extra.STREAM", RecorderMenuView.this.contentUri);
                        }
                    }
                }
                RecorderMenuView.this.progressView.hideView();
                if (RecorderMenuView.this.currentView == null || !RecorderMenuView.this.currentView.showView()) {
                    RecorderMenuView.this.showMainMenuView();
                }
            }

            @Override // com.outfit7.video.avi.AviCreatorListener
            public void onQuit() {
                Engine.getEngine().recorder.videoGenerator.stopProcessing();
            }

            @Override // com.outfit7.video.avi.AviCreatorListener
            public void onError(Throwable t) {
                com.outfit7.funnetworks.util.Logger.verbose("RecorderMenuView: AviCreatorListener: onError(): Throwable = " + t.getLocalizedMessage());
                AlertDialog.Builder builder = new AlertDialog.Builder(RecorderMenuView.this.getMain());
                builder.setTitle(RecorderMenuView.this.getMain().getString(R.string.recorder_menu_converting_video_failed_title));
                builder.setMessage(RecorderMenuView.this.getMain().getString(R.string.recorder_menu_converting_video_failed_text));
                builder.setPositiveButton(RecorderMenuView.this.getMain().getString(R.string.ok), new DialogInterface.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.12.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog, int id) {
                        RecorderMenuView.this.getProgressView().hideView();
                        RecorderMenuView.this.getCurrentView().hideView();
                        RecorderMenuView.this.showMainMenuView();
                        dialog.dismiss();
                    }
                });
                builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.12.2
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialog) {
                        RecorderMenuView.this.getProgressView().hideView();
                        RecorderMenuView.this.getCurrentView().hideView();
                        RecorderMenuView.this.showMainMenuView();
                    }
                });
                builder.show();
            }
        };
    }

    private AviCreatorListener createRingtoneCreatorListener() {
        return new AviCreatorListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.13
            @Override // com.outfit7.video.avi.AviCreatorListener
            public void onProgressUpdate(double progress) {
                RecorderMenuView.this.getProgressView().setProgress(progress);
            }

            @Override // com.outfit7.video.avi.AviCreatorListener
            public void onComplete(AviData aviData) {
                TalkingFriendsApplication.getInstance().setAviData(aviData);
                try {
                    PublishToRingtone.getInstance().setAsRingtone(RecorderMenuView.this.getMain());
                    RecorderMenuView.this.getProgressView().hideView();
                    RecorderMenuView.this.getRingtoneView().showView();
                } catch (Exception e) {
                    onError(e);
                }
            }

            @Override // com.outfit7.video.avi.AviCreatorListener
            public void onError(Throwable t) {
                com.outfit7.funnetworks.util.Logger.error("RecorderMenuView.AudioCreatorListener.onError(): Throwable = " + t.getLocalizedMessage());
                AlertDialog.Builder builder = new AlertDialog.Builder(RecorderMenuView.this.getMain());
                builder.setTitle(RecorderMenuView.this.getMain().getString(R.string.recorder_menu_converting_audio_failed_title));
                builder.setMessage(RecorderMenuView.this.getMain().getString(R.string.recorder_menu_converting_audio_failed_text));
                builder.setNeutralButton(RecorderMenuView.this.getMain().getString(R.string.ok), new DialogInterface.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.13.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog, int id) {
                        RecorderMenuView.this.getProgressView().hideView();
                        RecorderMenuView.this.showMainMenuView();
                        dialog.dismiss();
                    }
                });
                builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.13.2
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialog) {
                        RecorderMenuView.this.getProgressView().hideView();
                        RecorderMenuView.this.showMainMenuView();
                    }
                });
                builder.show();
            }

            @Override // com.outfit7.video.avi.AviCreatorListener
            public void onQuit() {
                Engine.getEngine().recorder.videoGenerator.stopProcessing();
            }
        };
    }

    @Override // com.outfit7.funnetworks.ui.ViewHelper
    protected boolean showViewInternal() {
        ViewGroup container = (ViewGroup) this.main.findViewById(this.includeID);
        if (container.getChildCount() > 0) {
            return false;
        }
        initView();
        if (this.currentView != null) {
            this.currentView.hideView();
        }
        showMainMenuView();
        this.mainView.setVisibility(0);
        container.setVisibility(0);
        this.viewHandler.showView();
        this.mainProxy.softPause();
        this.mainProxy.onRecorderMenuShown();
        this.mainProxy.getEventBus().addListener(-1, this);
        return true;
    }

    @Override // com.outfit7.funnetworks.ui.ViewHelper
    protected boolean hideViewInternal() {
        this.mainView.setVisibility(8);
        AviCreator.quitConverting();
        com.outfit7.funnetworks.util.Util.hideSoftKeyboard(getMain(), getMainView());
        this.viewHandler.hideView();
        ViewGroup container = (ViewGroup) this.main.findViewById(this.includeID);
        this.mainView.setOnTouchListener(null);
        container.setOnTouchListener(null);
        this.mainView.findViewById(R.id.recorderMenuButtonClose).setOnTouchListener(null);
        this.mainView.findViewById(R.id.recorderMenuButtonPlay).setOnTouchListener(null);
        container.setVisibility(8);
        if (container.getChildCount() > 0) {
            container.removeAllViews();
        }
        this.mainView = null;
        this.mainMenuView = null;
        this.sharingListScrollView = null;
        this.buttonsListView = null;
        this.buttonsListViewLeft = null;
        this.buttonsListViewRight = null;
        this.progressView = null;
        this.sdCardView = null;
        this.mailView = null;
        this.mmsView = null;
        this.ringtoneView = null;
        this.galleryButton = null;
        if (this.ringtoneButton != null) {
            this.ringtoneButton.setOnTouchListener(null);
            this.ringtoneButton = null;
        }
        this.currentView = null;
        this.ageScreeningView = null;
        this.mediaScannerNotifier = null;
        this.currentTask = null;
        this.viewHandler = null;
        this.pendingSharingAction = null;
        this.mainProxy.getEventBus().removeListener(-1, this);
        this.mainProxy.getEventTracker().logEvent("screen-exit", "screen-share", new String[0]);
        this.mainProxy.mO7adsManager.removeOnBannerChangeListener(this);
        return true;
    }

    public void showMainMenuView() {
        this.sharingListScrollView.scrollTo(0, 0);
        this.mainMenuView.setVisibility(0);
        this.mainMenuView.requestLayout();
        if (this.main.getResources().getBoolean(R.bool.immersiveMode)) {
            com.outfit7.funnetworks.util.Util.enableImmersiveMode(this.main);
            this.mainProxy.getUiHandler().postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.14
                @Override // java.lang.Runnable
                public void run() {
                    com.outfit7.funnetworks.util.Util.enableImmersiveMode(RecorderMenuView.this.main);
                }
            }, 2000L);
        }
    }

    public void hideMainMenuView() {
        this.mainMenuView.setVisibility(8);
    }

    public void showCurrentView() {
        if (this.currentView != null) {
            this.currentView.showView();
        }
    }

    public void hideCurrentView() {
        if (this.currentView != null) {
            this.currentView.hideView();
        }
    }

    public void showAgeScreeningDialog() {
        AgeGateDialog ageGateDialog = new AgeGateDialog(this.main);
        ageGateDialog.setOnResultListener(new AgeGateDialog.OnResultListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.15
            @Override // com.outfit7.talkingfriends.gui.view.agegate.AgeGateDialog.OnResultListener
            public void onResultListener(AgeGateState ageCheckResult, AgeGateDialog dialog) {
                switch (AnonymousClass17.$SwitchMap$com$outfit7$funnetworks$agegate$AgeGateState[ageCheckResult.ordinal()]) {
                    case 2:
                        com.outfit7.funnetworks.util.Logger.debug("==AgeGate== showAgeScreeningDialog AGE_GATE_FAILED");
                        dialog.getAgeGateView().showVideoNotAvailableView();
                        RecorderMenuView.this.reloadButtons();
                        break;
                    default:
                        dialog.dismiss();
                        break;
                }
            }
        });
        ageGateDialog.setOnSharingButtonPressedListener(new AgeGateDialog.OnSharingButtonPressedListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView.16
            @Override // com.outfit7.talkingfriends.gui.view.agegate.AgeGateDialog.OnSharingButtonPressedListener
            public void onSharingButtonPressedListener(AgeGateAction ageGateAction, AgeGateDialog dialog) {
                switch (AnonymousClass17.$SwitchMap$com$outfit7$talkingfriends$gui$view$agegate$AgeGateAction[ageGateAction.ordinal()]) {
                    case 1:
                        RecorderMenuView.this.saveVideoToSDCard();
                        break;
                    case 2:
                        RecorderMenuView.this.setAsRingtone();
                        break;
                }
                dialog.dismiss();
            }
        });
        ageGateDialog.show();
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView$17, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass17 {
        static final /* synthetic */ int[] $SwitchMap$com$outfit7$talkingfriends$gui$view$agegate$AgeGateAction = new int[AgeGateAction.values().length];

        static {
            try {
                $SwitchMap$com$outfit7$talkingfriends$gui$view$agegate$AgeGateAction[AgeGateAction.BUTTON_GALLERY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$outfit7$talkingfriends$gui$view$agegate$AgeGateAction[AgeGateAction.BUTTON_RINGTONE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $SwitchMap$com$outfit7$funnetworks$agegate$AgeGateState = new int[AgeGateState.values().length];
            try {
                $SwitchMap$com$outfit7$funnetworks$agegate$AgeGateState[AgeGateState.AGE_GATE_PASSED.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$outfit7$funnetworks$agegate$AgeGateState[AgeGateState.AGE_GATE_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$outfit7$funnetworks$agegate$AgeGateState[AgeGateState.AGE_GATE_NEVER_USED.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    public void reloadButtons() {
        if (this.buttonsListView != null && !this.landscape) {
            this.buttonsListView.removeAllViews();
        }
        if (this.buttonsListViewLeft != null) {
            this.buttonsListViewLeft.removeAllViews();
        }
        if (this.buttonsListViewRight != null) {
            this.buttonsListViewRight.removeAllViews();
        }
        initButtons();
    }

    public Activity getMain() {
        return this.main;
    }

    public RecorderViewHelper getCurrentView() {
        return this.currentView;
    }

    public RecorderMenuProgressView getProgressView() {
        return this.progressView;
    }

    public View getMainMenuView() {
        return this.mainMenuView;
    }

    public void setCurrentView(RecorderViewHelper currentView) {
        this.currentView = currentView;
    }

    public RecorderMenuSDCardView getSdCardView() {
        return this.sdCardView;
    }

    public RecorderMenuMailView getMailView() {
        return this.mailView;
    }

    public RecorderMenuMMSView getMmsView() {
        return this.mmsView;
    }

    public RecorderMenuRingtoneView getRingtoneView() {
        return this.ringtoneView;
    }

    public ViewHandler getViewHandler() {
        return this.viewHandler;
    }

    public MainProxy getMainProxy() {
        return this.mainProxy;
    }

    public O7ImageButton getGalleryButton() {
        return this.galleryButton;
    }

    public O7ImageButton getRingtoneButton() {
        return this.ringtoneButton;
    }

    public PackageManager getPackageManager() {
        return this.packageManager;
    }

    public boolean isLandscape() {
        return this.landscape;
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        if (eventId == -1) {
            if (!this.playActivityLaunched) {
                if (!this.resumingFromPermissionDialog) {
                    this.mainProxy.checkAndOpenDialog(-26);
                    return;
                } else {
                    this.resumingFromPermissionDialog = false;
                    return;
                }
            }
            this.playActivityLaunched = false;
        }
    }

    private boolean showSingleColumn() {
        if ((this.main.getResources().getConfiguration().screenLayout & 15) == 1) {
            return true;
        }
        return (this.main.getResources().getConfiguration().screenLayout & 15) == 2 && ((double) this.main.getResources().getDisplayMetrics().density) <= 1.5d;
    }

    public void setPlayActivityLaunched(boolean playActivityLaunched) {
        this.playActivityLaunched = playActivityLaunched;
    }

    public AgeGateView getAgeScreeningView() {
        return this.ageScreeningView;
    }

    public UiStateManager getUiStateManager() {
        return this.uiStateManager;
    }

    public String getRealPathFromURI(Context context, Uri contentUri) {
        Cursor cursor = null;
        try {
            String[] proj = {"_data"};
            cursor = context.getContentResolver().query(contentUri, proj, null, null, null);
            int column_index = cursor.getColumnIndexOrThrow("_data");
            cursor.moveToFirst();
            return cursor.getString(column_index);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (isShown() && this.pendingSharingAction != null && grantResults.length > 0 && grantResults[0] == 0) {
            switch (((Integer) this.pendingSharingAction.first).intValue()) {
                case 1:
                    onButtonClick((String) ((Pair) this.pendingSharingAction.second).first, (ResolveInfo) ((Pair) this.pendingSharingAction.second).second);
                    break;
                case 2:
                    saveVideoToSDCard();
                    break;
                case 3:
                    sendViaMail();
                    break;
                case 4:
                    sendViaMMS();
                    break;
                case 5:
                    setAsRingtone();
                    break;
            }
        }
        this.pendingSharingAction = null;
    }

    @Override // com.outfit7.talkingfriends.gui.view.recordermenu.OnBannerChangeListener
    public void onBannerChange(int bannerHeightInPx) {
        for (int index = 0; index < ((ViewGroup) this.mainView).getChildCount(); index++) {
            ((ViewGroup) this.mainView).getChildAt(index).setPadding(0, bannerHeightInPx, 0, 0);
        }
    }
}
