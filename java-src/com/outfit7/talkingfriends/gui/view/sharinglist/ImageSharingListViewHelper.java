package com.outfit7.talkingfriends.gui.view.sharinglist;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.FileProvider;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.outfit7.funnetworks.agegate.AgeGateState;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.ui.AbstractSoftViewHelper;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.funnetworks.util.ActionUtils;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.Analytics;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.gui.O7ImageButton;
import com.outfit7.talkingfriends.gui.view.agegate.AgeGateAction;
import com.outfit7.talkingfriends.gui.view.agegate.AgeGateDialog;
import com.outfit7.talkingfriends.ui.state.UiAction;
import com.outfit7.talkingfriends.ui.state.UiState;
import com.outfit7.talkingfriends.ui.state.UiStateManager;
import com.outfit7.talkingfriends.vca.GoldCoinsPurchaseHelper;
import com.outfit7.util.MediaScannerNotifier;
import com.outfit7.video.publish.PublishToSDCard;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class ImageSharingListViewHelper extends AbstractSoftViewHelper implements ActivityCompat.OnRequestPermissionsResultCallback {
    public static final int ACTIVITY_REQUEST_CODE = 5827;
    public static final String MIME_TYPE_IMAGE_JPEG = "image/jpeg";
    public static final String PACKAGE_FACEBOOK = "facebook";
    private static final String SMS_BODY = "sms_body";
    private String additionalEventKey;
    private String additionalEventValue;
    private LinearLayout buttonsListView;
    private Uri contentUri;
    private Runnable currentTask;
    private Pair<UiAction, Object> deferredActionPair;
    private Bundle facebookBundle;
    private Runnable facebookRunnable;
    private FacebookSharingFeedback facebookSharingFeedback;
    private Uri fileUri;
    private String flurryShareEvent;
    private String flurryShareEventKey;
    private String flurryShareEventValue;
    private O7ImageButton galleryButton;
    private SharingIconsView iconsView;
    private ImageSharingIconsState imageSharingIconsState;
    protected MainProxy main;
    private SharingListView mainView;
    private MediaScannerNotifier mediaScannerNotifier;
    private String mimeType;
    private OnCloseButtonPressed onCloseButtonPressed;
    private OnPostButtonClicked onPostButtonClicked;
    private OnPreButtonClicked onPreButtonClicked;
    private PackageManager packageManager;
    private ViewGroup parentViewGroup;
    private Boolean pendingSharingAction;
    private Intent sendIntent;
    private SharedPreferences sharedPreferences;
    private View sharingListMainView;
    private LinkedList<SharingListObject> sharingListObjects;
    private ScrollView sharingListScrollView;
    private SharingListStatusView statusView;
    private String text;
    private int textSize;
    private String title;
    private int gallerySuccess = -1;
    private int fbSuccess = -1;
    private boolean externalAppLaunched = false;
    private boolean savedToGallery = false;
    private boolean showAndHideParrentGroupAsWell = false;
    private boolean userOldEnoughToShowButton = true;
    private UiStateManager stateManager = new UiStateManager();
    private ImageSharingState imageSharingState = new ImageSharingState();

    /* JADX INFO: loaded from: classes3.dex */
    public interface OnCloseButtonPressed {
        boolean onCloseButtonPressed();
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface OnPostButtonClicked {
        void onPostButtonClicked(UiAction uiAction, Object obj);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface OnPreButtonClicked {
        boolean onPreButtonClicked(UiAction uiAction, Object obj);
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

    public static Intent safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setType(p1);
    }

    public ImageSharingListViewHelper(MainProxy main, ViewGroup parentViewGroup, GoldCoinsPurchaseHelper goldCoinsPurchaseHelper) {
        this.textSize = 40;
        this.main = main;
        this.parentViewGroup = parentViewGroup;
        this.sharedPreferences = main.getSharedPreferences("prefs", 0);
        this.packageManager = main.getPackageManager();
        this.textSize = main.getResources().getDimensionPixelSize(R.dimen.sharing_list_text_share_to_height);
        this.imageSharingState.setImageSharingListViewHelper(this);
        initObjects();
        main.addOnRequestPermissionsResultListener(this);
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected boolean canShowInternal() {
        boolean canShow = true & (this.title != null);
        return canShow & (this.text != null) & (this.fileUri != null) & (this.mimeType != null);
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void cancelInternal() {
        this.stateManager.fireAction(ImageSharingAction.CLOSE);
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected boolean onBackPressedInternal() {
        this.stateManager.fireAction(ImageSharingAction.BACK);
        return true;
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void showInternal() {
        com.outfit7.funnetworks.util.Logger.verbose("");
        initView();
        this.statusView.hideView();
        this.sharingListScrollView.scrollTo(0, 0);
        this.currentTask = null;
        this.savedToGallery = false;
        this.externalAppLaunched = false;
        if (this.stateManager.getCurrentState() == null) {
            this.stateManager.fireAction(this.imageSharingState, ImageSharingAction.START);
        }
        ViewGroup viewGroup = this.parentViewGroup;
        SharingListView sharingListView = this.mainView;
        if (sharingListView != null) {
            viewGroup.addView(sharingListView);
        }
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void hideInternal() {
        com.outfit7.funnetworks.util.Logger.verbose("");
        this.parentViewGroup.removeView(this.mainView);
        hideStatusView();
        this.additionalEventKey = null;
        this.additionalEventValue = null;
        this.pendingSharingAction = null;
        if (this.stateManager.getCurrentState() instanceof ImageSharingState) {
            exitView();
        }
        this.mainView = null;
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper, com.outfit7.funnetworks.ui.SoftViewHelper
    @Deprecated
    public void show() {
        super.show();
    }

    public void show(String title, String text, Uri fileUri) {
        show(title, text, fileUri, "image/jpeg");
    }

    public void show(String title, String text, Uri fileUri, String mimeType) {
        show(title, text, fileUri, mimeType, null, null);
    }

    public void show(String title, String text, Uri fileUri, String mimeType, String flurryShareEvent, String flurryShareEventValue) {
        show(title, text, fileUri, mimeType, flurryShareEvent, null, flurryShareEventValue);
    }

    public void show(String title, String text, Uri fileUri, String mimeType, String flurryShareEvent, String flurryShareEventKey, String flurryShareEventValue) {
        this.title = title;
        this.text = text;
        this.fileUri = fileUri;
        this.mimeType = mimeType;
        this.flurryShareEvent = flurryShareEvent;
        this.flurryShareEventKey = flurryShareEventKey;
        this.flurryShareEventValue = flurryShareEventValue;
        Preconditions.checkArgument(canShow(), "Image sharing view can't be shown; title == null: %s , text == null: %s, fileUri == null: %s, mimeType == null: %s", Boolean.valueOf(title == null), Boolean.valueOf(text == null), Boolean.valueOf(fileUri == null), Boolean.valueOf(mimeType == null));
        super.show();
    }

    public void exitView() {
        this.title = null;
        this.text = null;
        this.fileUri = null;
        this.mimeType = null;
        this.flurryShareEvent = null;
        this.flurryShareEventKey = null;
        this.flurryShareEventValue = null;
        this.iconsView = null;
        this.sharingListObjects = null;
        this.stateManager.fireAction((UiState) null, (UiAction) null);
    }

    private void initObjects() {
        setupIntent();
        this.facebookRunnable = new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.sharinglist.ImageSharingListViewHelper.1
            @Override // java.lang.Runnable
            public void run() {
                int i;
                if (ImageSharingListViewHelper.this.isStatusViewVisible()) {
                    ImageSharingListViewHelper.this.statusView.showIndeterminateProgressBar(false);
                    SharingListStatusView sharingListStatusView = ImageSharingListViewHelper.this.statusView;
                    if (ImageSharingListViewHelper.this.fbSuccess != -1) {
                        i = ImageSharingListViewHelper.this.fbSuccess;
                    } else {
                        i = R.string.image_uploaded_to_facebook;
                    }
                    sharingListStatusView.setStatusText(i);
                    ImageSharingListViewHelper.this.statusView.showView();
                    if (ImageSharingListViewHelper.this.facebookBundle.getBoolean("reward") && ImageSharingListViewHelper.this.getFacebookSharingFeedback() != null) {
                        ImageSharingListViewHelper.this.getFacebookSharingFeedback().onShared();
                    }
                }
            }
        };
        this.mediaScannerNotifier = new MediaScannerNotifier(this.main, null) { // from class: com.outfit7.talkingfriends.gui.view.sharinglist.ImageSharingListViewHelper.2
            public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
            }

            public static Intent safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(Intent p0, String p1, Parcelable p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
            }

            @Override // com.outfit7.util.MediaScannerNotifier, android.media.MediaScannerConnection.OnScanCompletedListener
            public void onScanCompleted(String path, Uri uri) {
                super.onScanCompleted(path, uri);
                if (Build.VERSION.SDK_INT <= 23) {
                    ImageSharingListViewHelper.this.contentUri = uri;
                } else {
                    String auth = ImageSharingListViewHelper.this.main.getPackageName() + ".o7funnetwork.fileprovider";
                    ImageSharingListViewHelper.this.contentUri = FileProvider.getUriForFile(ImageSharingListViewHelper.this.main, auth, new File(path));
                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(ImageSharingListViewHelper.this.sendIntent, 1);
                }
                safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(ImageSharingListViewHelper.this.sendIntent, "android.intent.extra.STREAM", ImageSharingListViewHelper.this.contentUri);
                if (ImageSharingListViewHelper.this.currentTask != null) {
                    ImageSharingListViewHelper.this.currentTask.run();
                    ImageSharingListViewHelper.this.currentTask = null;
                }
            }
        };
    }

    protected void initView() {
        this.userOldEnoughToShowButton = this.main.getGridManager().getAgeGateInfo().getAgeGatePassed();
        com.outfit7.funnetworks.util.Logger.debug("==AgeGate== initView userOldEnoughToShowButton: " + this.userOldEnoughToShowButton);
        if (this.mainView == null) {
            this.mainView = (SharingListView) View.inflate(this.main, R.layout.sharing_list, null);
        }
        this.statusView = this.mainView.getStatusView();
        this.sharingListMainView = this.mainView.getSharingListMainView();
        this.buttonsListView = this.mainView.getButtonsListView();
        this.sharingListScrollView = this.mainView.getSharingListScrollView();
        if (this.sharingListObjects == null) {
            this.sharingListObjects = SharingListObject.getImageListFromGridDataOrUseFallback(this.sharedPreferences);
        }
        initButtons();
        this.mainView.getButtonClose().setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.sharinglist.ImageSharingListViewHelper.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (ImageSharingListViewHelper.this.onCloseButtonPressed != null) {
                    boolean consumed = ImageSharingListViewHelper.this.onCloseButtonPressed.onCloseButtonPressed();
                    if (consumed) {
                        return;
                    }
                }
                ImageSharingListViewHelper.this.onBackPressed();
            }
        });
    }

    private void initButtons() {
        setupIntent();
        this.buttonsListView.removeAllViews();
        LinkedHashMap<Pair<String, String>, ResolveInfo> filteredIntents = SharingListObject.filterByIntentsList(this.sharingListObjects, this.packageManager.queryIntentActivities(this.sendIntent, 0));
        for (Pair<String, String> pair : filteredIntents.keySet()) {
            ResolveInfo info = filteredIntents.get(pair);
            if (info == null) {
                handleHardcodedGroup(pair);
            } else if (this.userOldEnoughToShowButton) {
                String appTitle = info.loadLabel(this.packageManager).toString();
                Drawable drawable = info.loadIcon(this.packageManager);
                final SharingAppItem appItem = new SharingAppItem(appTitle, drawable, ImageSharingAction.BUTTON_DEFAULT);
                appItem.setResolveInfo(info);
                appItem.setGroupID((String) pair.first);
                O7ImageButton button = (O7ImageButton) this.main.getLayoutInflater().inflate(R.layout.o7_image_button, (ViewGroup) null);
                button.init(appTitle, drawable);
                button.setOnTouchListener(new ButtonOnActionTouchListener(true, -3355444) { // from class: com.outfit7.talkingfriends.gui.view.sharinglist.ImageSharingListViewHelper.4
                    @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
                    public void onRelease(View v, MotionEvent event) {
                        super.onRelease(v, event);
                        if (v.isEnabled()) {
                            ImageSharingListViewHelper.this.stateManager.fireAction(ImageSharingAction.BUTTON_DEFAULT, appItem);
                        }
                    }
                });
                LinearLayout linearLayout = this.buttonsListView;
                if (button != null) {
                    linearLayout.addView(button);
                }
            }
        }
    }

    private LinkedList<SharingAppItem> generateSharingAppItems() {
        SharingAppItem appItem;
        setupIntent();
        LinkedList<SharingAppItem> appItems = new LinkedList<>();
        LinkedHashMap<Pair<String, String>, ResolveInfo> filteredIntents = SharingListObject.filterByIntentsList(this.sharingListObjects, this.packageManager.queryIntentActivities(this.sendIntent, 0));
        for (Pair<String, String> pair : filteredIntents.keySet()) {
            ResolveInfo info = filteredIntents.get(pair);
            if (this.userOldEnoughToShowButton || ((String) pair.first).equalsIgnoreCase(SharingListObject.HARDCODED_GALLERY)) {
                if (info == null) {
                    if (((String) pair.first).equalsIgnoreCase(SharingListObject.HARDCODED_GALLERY)) {
                        String appTitle = this.main.getString(R.string.recorder_menu_button_gallery);
                        int iconRID = R.drawable.menu_sharing_button_icon_gallery;
                        appItem = new SharingAppItem(appTitle, iconRID, ImageSharingAction.BUTTON_HARDCODED_GALLERY);
                    } else if (((String) pair.first).equalsIgnoreCase(SharingListObject.HARDCODED_MMS)) {
                        String appTitle2 = this.main.getString(R.string.recorder_menu_button_mms);
                        int iconRID2 = R.drawable.menu_sharing_button_icon_mss;
                        appItem = new SharingAppItem(appTitle2, iconRID2, ImageSharingAction.BUTTON_HARDCODED_MMS);
                    } else {
                        com.outfit7.funnetworks.util.Logger.error("Unknown hardcoded sharing group ID: " + ((String) pair.first) + " (appID: " + ((String) pair.second) + ")");
                    }
                    appItem.setGroupID((String) pair.first);
                } else {
                    String appTitle3 = info.loadLabel(this.packageManager).toString();
                    Drawable drawable = info.loadIcon(this.packageManager);
                    appItem = new SharingAppItem(appTitle3, drawable, ImageSharingAction.BUTTON_DEFAULT);
                    appItem.setResolveInfo(info);
                    appItem.setGroupID((String) pair.first);
                }
                appItems.add(appItem);
            }
        }
        return appItems;
    }

    private void handleHardcodedGroup(Pair<String, String> pair) {
        boolean z = true;
        int i = -3355444;
        final String groupID = (String) pair.first;
        O7ImageButton sharingListItem = null;
        if (this.userOldEnoughToShowButton || groupID.equalsIgnoreCase(SharingListObject.HARDCODED_GALLERY)) {
            if (groupID.equalsIgnoreCase(SharingListObject.HARDCODED_GALLERY)) {
                sharingListItem = createButton(R.string.recorder_menu_button_gallery, R.drawable.recorder_menu_button_icon_gallery);
                sharingListItem.setOnTouchListener(new ButtonOnActionTouchListener(z, i) { // from class: com.outfit7.talkingfriends.gui.view.sharinglist.ImageSharingListViewHelper.5
                    @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
                    public void onRelease(View v, MotionEvent event) {
                        super.onRelease(v, event);
                        if (v.isEnabled()) {
                            ImageSharingListViewHelper.this.stateManager.fireAction(ImageSharingAction.BUTTON_HARDCODED_GALLERY, new SharingAppItem().setGroupID(groupID));
                        }
                    }
                });
                this.galleryButton = sharingListItem;
            } else if (groupID.equalsIgnoreCase(SharingListObject.HARDCODED_MMS) && Util.hasPhoneRadio(this.main)) {
                sharingListItem = createButton(R.string.recorder_menu_button_mms, R.drawable.menu_sharing_button_icon_mss);
                sharingListItem.setOnTouchListener(new ButtonOnActionTouchListener(z, i) { // from class: com.outfit7.talkingfriends.gui.view.sharinglist.ImageSharingListViewHelper.6
                    @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
                    public void onRelease(View v, MotionEvent event) {
                        super.onRelease(v, event);
                        if (v.isEnabled()) {
                            ImageSharingListViewHelper.this.stateManager.fireAction(ImageSharingAction.BUTTON_HARDCODED_MMS, new SharingAppItem().setGroupID(groupID));
                        }
                    }
                });
            }
            if (sharingListItem != null) {
                LinearLayout linearLayout = this.buttonsListView;
                if (sharingListItem != null) {
                    linearLayout.addView(sharingListItem);
                }
            }
        }
    }

    private O7ImageButton createButton(int textRID, int drawableRID) {
        O7ImageButton button = (O7ImageButton) this.main.getLayoutInflater().inflate(R.layout.o7_image_button, (ViewGroup) null);
        button.init(textRID, drawableRID);
        return button;
    }

    public void onButtonRelease(SharingAppItem sharingAppItem) {
        onButtonRelease(sharingAppItem, true);
    }

    public void onButtonRelease(SharingAppItem sharingAppItem, boolean alsoSaveImageToGallery) {
        final String packageName = sharingAppItem.getResolveInfo().activityInfo.packageName;
        final String name = sharingAppItem.getResolveInfo().activityInfo.name;
        if (this.flurryShareEventKey == null) {
            this.flurryShareEventKey = packageName;
        }
        logEventIfNotNull(this.flurryShareEvent, this.flurryShareEventKey, this.flurryShareEventValue);
        this.currentTask = new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.sharinglist.ImageSharingListViewHelper.7
            public static Intent safedk_Intent_setClassName_6a64978201389e5c74191fab227b146b(Intent p0, String p1, String p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setClassName(p1, p2);
            }

            public static void safedk_MainProxy_startActivityForResult_614c605d8f15f2b465369f2ccef23498(MainProxy p0, Intent p1, int p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Lcom/outfit7/talkingfriends/MainProxy;->startActivityForResult(Landroid/content/Intent;I)V");
                if (p1 == null) {
                    return;
                }
                p0.startActivityForResult(p1, p2);
            }

            @Override // java.lang.Runnable
            public void run() {
                ImageSharingListViewHelper.this.setupIntent();
                safedk_Intent_setClassName_6a64978201389e5c74191fab227b146b(ImageSharingListViewHelper.this.sendIntent, packageName, name);
                ImageSharingListViewHelper.this.externalAppLaunched = true;
                safedk_MainProxy_startActivityForResult_614c605d8f15f2b465369f2ccef23498(ImageSharingListViewHelper.this.main, ImageSharingListViewHelper.this.sendIntent, ImageSharingListViewHelper.ACTIVITY_REQUEST_CODE);
            }
        };
        if (alsoSaveImageToGallery) {
            saveImageToGallery(false);
        }
    }

    private void logEvent(String event, String eventKey, String eventValue) {
        Preconditions.checkNotNull(event, "Event param cannot be NULL!");
        Preconditions.checkNotNull(eventKey, "Event key cannot be NULL!");
        Preconditions.checkNotNull(eventValue, "Event value cannot be NULL!");
        Analytics.logEvent(event, eventKey, eventValue);
    }

    private void logEventIfNotNull(String event, String eventKey, String eventValue) {
        if (event != null && eventKey != null && eventValue != null) {
            Analytics.logEvent(event, eventKey, eventValue);
        }
    }

    public void logImageSharedSuccessfullyEvent(String packageName) {
        logEventIfNotNull("ShareImageSharedSuccessfully", "image", packageName);
    }

    public void logImageSharedAdditionalEvent() {
        if (this.additionalEventKey != null && this.additionalEventValue != null) {
            logEvent("ShareImageAdditionalEvent", this.additionalEventKey, this.additionalEventValue);
        }
    }

    public void logShareImageShared(String eventKey) {
        logEventIfNotNull(this.flurryShareEvent, eventKey, this.flurryShareEventValue);
    }

    private void logShareImageViewOpened() {
        Analytics.logEvent("ShareImageViewOpened", new Object[0]);
    }

    public void saveImageToGallery(boolean calledByGalleryButton) {
        if (!com.outfit7.util.Util.checkSdCard(this.main)) {
            if (com.outfit7.util.Util.showSdCardNeededMessage(this.main)) {
                this.pendingSharingAction = Boolean.valueOf(calledByGalleryButton);
                return;
            }
            return;
        }
        logShareImageShared("library");
        if (!this.savedToGallery && !calledByGalleryButton) {
            this.savedToGallery = PublishToSDCard.getInstance().saveImageToSDCard(this.main, new File(this.fileUri.getPath()), this.mediaScannerNotifier);
            return;
        }
        if (calledByGalleryButton) {
            boolean saved = true;
            if (!this.savedToGallery) {
                saved = PublishToSDCard.getInstance().saveImageToSDCard(this.main, new File(this.fileUri.getPath()), this.mediaScannerNotifier);
            }
            if (saved) {
                this.savedToGallery = true;
                this.statusView.setStatusText(this.gallerySuccess != -1 ? this.gallerySuccess : R.string.sharing_list_postcard_save_success);
            } else {
                this.statusView.setStatusText(R.string.sharing_list_postcard_save_fail);
            }
            this.statusView.setStatusIcon(R.drawable.recorder_menu_button_icon_gallery);
            this.statusView.showView();
            hideMainListView();
            return;
        }
        if (this.currentTask != null) {
            this.currentTask.run();
        }
    }

    public void sendViaMMS() {
        logShareImageShared("mms");
        this.currentTask = new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.sharinglist.ImageSharingListViewHelper.8
            @Override // java.lang.Runnable
            public void run() {
                String chooserTitle = ImageSharingListViewHelper.this.main.getResources().getString(R.string.publish_menu_mms_intent);
                ActionUtils.sendViaVideoMessage(ImageSharingListViewHelper.this.main, ImageSharingListViewHelper.this.text, ImageSharingListViewHelper.this.mediaScannerNotifier.getUri(), ImageSharingListViewHelper.this.mimeType, chooserTitle, 7);
            }
        };
        saveImageToGallery(false);
    }

    private void onError() {
        this.main.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.sharinglist.ImageSharingListViewHelper.9
            @Override // java.lang.Runnable
            public void run() {
                ImageSharingListViewHelper.this.statusView.showIndeterminateProgressBar(false);
                ImageSharingListViewHelper.this.statusView.setStatusText(R.string.upload_failed);
                ImageSharingListViewHelper.this.statusView.showView();
                if (ImageSharingListViewHelper.this.getFacebookSharingFeedback() != null) {
                    ImageSharingListViewHelper.this.getFacebookSharingFeedback().onError();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupIntent() {
        this.sendIntent = new Intent("android.intent.action.SEND");
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(this.sendIntent, "android.intent.extra.SUBJECT", this.title);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(this.sendIntent, "android.intent.extra.TITLE", this.text);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(this.sendIntent, "android.intent.extra.TEXT", this.text);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(this.sendIntent, SMS_BODY, this.text);
        safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(this.sendIntent, this.mimeType);
        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(this.sendIntent, 524288);
        if (Build.VERSION.SDK_INT <= 23 || this.fileUri == null) {
            safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(this.sendIntent, "android.intent.extra.STREAM", this.fileUri);
            return;
        }
        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(this.sendIntent, 1);
        String auth = this.main.getPackageName() + ".o7funnetwork.fileprovider";
        Uri fileProviderUri = FileProvider.getUriForFile(this.main, auth, new File(this.fileUri.getPath()));
        safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(this.sendIntent, "android.intent.extra.STREAM", fileProviderUri);
    }

    private void showMainListView() {
        this.sharingListMainView.setVisibility(0);
    }

    private void hideMainListView() {
        this.sharingListMainView.setVisibility(8);
    }

    public boolean isStatusViewVisible() {
        return this.statusView.isShown();
    }

    public boolean hideStatusView() {
        if (!isStatusViewVisible()) {
            return false;
        }
        this.statusView.hideView();
        this.statusView.showSharingListStatusInviteLayout(false);
        showMainListView();
        return true;
    }

    public boolean isExternalAppLaunched() {
        return this.externalAppLaunched;
    }

    public void setExternalAppLaunched() {
        this.externalAppLaunched = true;
    }

    public void initSharingIconsView(SharingIconsView iconsView, String mimeType) {
        if (this.iconsView != iconsView) {
            this.iconsView = iconsView;
        }
        if (!this.main.getGridManager().getAgeGateInfo().getAgeGatePassed()) {
            this.userOldEnoughToShowButton = false;
            com.outfit7.funnetworks.util.Logger.debug("==AgeGate== initSharingIconsView userOldEnoughToShowButton: " + this.userOldEnoughToShowButton);
        }
        iconsView.init(this.stateManager);
        if (this.sharingListObjects == null) {
            this.sharingListObjects = SharingListObject.getImageIconsListFromGridDataOrUseFallback(this.sharedPreferences);
        }
        Preconditions.checkNotNull(mimeType, "Mime type must not be null here!");
        this.mimeType = mimeType;
        LinkedList<SharingAppItem> appItems = generateSharingAppItems();
        LinkedList<SharingAppItem> appItemsShort = new LinkedList<>();
        SharingAppItem galleryItem = null;
        int numOfIcons = this.main.getResources().getInteger(R.integer.imageSharingIconsNumOfIcons);
        int numOfIcons2 = Math.min(numOfIcons, appItems.size()) - 1;
        for (int i = 0; i < appItems.size(); i++) {
            if (appItems.get(i).getAppUiAction() == ImageSharingAction.BUTTON_HARDCODED_GALLERY) {
                SharingAppItem galleryItem2 = appItems.get(i);
                galleryItem = galleryItem2;
            } else if (appItemsShort.size() < numOfIcons2) {
                appItemsShort.add(appItems.get(i));
            }
        }
        if (galleryItem == null) {
            com.outfit7.funnetworks.util.Logger.error("Gallery item still null!");
        } else {
            appItemsShort.add(galleryItem);
        }
        iconsView.setAppItems(appItemsShort);
        iconsView.setNumColumns(appItemsShort.size());
        if (this.imageSharingIconsState == null) {
            this.imageSharingIconsState = new ImageSharingIconsState();
            this.imageSharingIconsState.setImageSharingListViewHelper(this);
        }
        this.stateManager.fireAction(this.imageSharingIconsState, ImageSharingAction.START);
    }

    public SharingIconsView inflateSharingIconsView() {
        if (this.iconsView == null) {
            this.iconsView = (SharingIconsView) View.inflate(this.main, R.layout.sharing_icons, null);
            initSharingIconsView(this.iconsView, "image/jpeg");
        } else if (!this.main.getGridManager().getAgeGateInfo().getAgeGatePassed()) {
            this.userOldEnoughToShowButton = false;
            com.outfit7.funnetworks.util.Logger.debug("==AgeGate== inflateSharingIconsView userOldEnoughToShowButton: " + this.userOldEnoughToShowButton);
        }
        return this.iconsView;
    }

    public void setSaveSuccessStrings(int gallery, int fb) {
        this.gallerySuccess = gallery;
        this.fbSuccess = fb;
    }

    public void showAgeScreeningDialog() {
        AgeGateDialog ageGateDialog = new AgeGateDialog(this.main);
        ageGateDialog.setOnResultListener(new AgeGateDialog.OnResultListener() { // from class: com.outfit7.talkingfriends.gui.view.sharinglist.ImageSharingListViewHelper.10
            @Override // com.outfit7.talkingfriends.gui.view.agegate.AgeGateDialog.OnResultListener
            public void onResultListener(AgeGateState ageGateState, AgeGateDialog dialog) {
                switch (AnonymousClass12.$SwitchMap$com$outfit7$funnetworks$agegate$AgeGateState[ageGateState.ordinal()]) {
                    case 1:
                        com.outfit7.funnetworks.util.Logger.debug("==AgeGate== showAgeScreeningDialog AGE_GATE_FAILED");
                        dialog.getAgeGateView().showImageNotAvailableView();
                        ImageSharingListViewHelper.this.setUserOldEnoughToShowButton(false);
                        if (ImageSharingListViewHelper.this.iconsView != null) {
                            ImageSharingListViewHelper.this.initSharingIconsView(ImageSharingListViewHelper.this.iconsView, ImageSharingListViewHelper.this.mimeType);
                        } else {
                            ImageSharingListViewHelper.this.initView();
                        }
                        break;
                    default:
                        ImageSharingListViewHelper.this.stateManager.fireAction((UiAction) ImageSharingListViewHelper.this.deferredActionPair.first, ImageSharingListViewHelper.this.deferredActionPair.second);
                        ImageSharingListViewHelper.this.deferredActionPair = null;
                        dialog.dismiss();
                        break;
                }
            }
        });
        ageGateDialog.setOnSharingButtonPressedListener(new AgeGateDialog.OnSharingButtonPressedListener() { // from class: com.outfit7.talkingfriends.gui.view.sharinglist.ImageSharingListViewHelper.11
            @Override // com.outfit7.talkingfriends.gui.view.agegate.AgeGateDialog.OnSharingButtonPressedListener
            public void onSharingButtonPressedListener(AgeGateAction ageGateAction, AgeGateDialog dialog) {
                switch (AnonymousClass12.$SwitchMap$com$outfit7$talkingfriends$gui$view$agegate$AgeGateAction[ageGateAction.ordinal()]) {
                    case 1:
                        ImageSharingListViewHelper.this.stateManager.fireAction(ImageSharingAction.BUTTON_HARDCODED_GALLERY, ImageSharingListViewHelper.this.deferredActionPair.second);
                        ImageSharingListViewHelper.this.deferredActionPair = null;
                        break;
                }
                dialog.dismiss();
            }
        });
        ageGateDialog.show();
    }

    protected boolean checkForAgeCheck(UiAction action, Object actionObject) {
        switch ((ImageSharingAction) action) {
            case BUTTON_HARDCODED_GALLERY:
                break;
            default:
                AgeGateState ageGateState = this.main.getGridManager().getAgeGateInfo().getAgeGateState();
                com.outfit7.funnetworks.util.Logger.debug("==AgeGate== checkForAgeCheck: " + ageGateState.toString());
                switch (ageGateState) {
                    case AGE_GATE_FAILED:
                        this.deferredActionPair = new Pair<>(action, actionObject);
                        return true;
                    case AGE_GATE_PASSED:
                        return false;
                    case AGE_GATE_NEVER_USED:
                        showAgeScreeningDialog();
                        this.deferredActionPair = new Pair<>(action, actionObject);
                        return true;
                }
        }
        return false;
    }

    protected void handleAgeScreeningActions(UiAction action, Object actionObject) {
        switch ((AgeGateAction) action) {
            case START:
                return;
            default:
                if (action != null) {
                    throw new IllegalStateException("Unknown action = " + action.getClass().getSimpleName() + "." + action + ", state = " + this);
                }
                throw new IllegalStateException("Unknown action = " + action + ", state = " + this);
        }
    }

    public String getText() {
        return this.text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public void setMimeType(String mimeType) {
        this.mimeType = mimeType;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Uri getFileUri() {
        return this.fileUri;
    }

    public void setFileUri(Uri fileUri) {
        this.fileUri = fileUri;
    }

    public String getAdditionalEvent() {
        return this.additionalEventKey;
    }

    public void setAdditionalEvent(String additionalEventKey, String additionalEventValue) {
        this.additionalEventKey = additionalEventKey;
        this.additionalEventValue = additionalEventValue;
    }

    public String getAdditionalEventParameter() {
        return this.additionalEventValue;
    }

    public SharingListStatusView getStatusView() {
        return this.statusView;
    }

    public FacebookSharingFeedback getFacebookSharingFeedback() {
        return this.facebookSharingFeedback;
    }

    public void setFacebookSharingFeedback(FacebookSharingFeedback facebookSharingFeedback) {
        this.facebookSharingFeedback = facebookSharingFeedback;
    }

    public boolean isShowAndHideParrentGroupAsWell() {
        return this.showAndHideParrentGroupAsWell;
    }

    public void setShowAndHideParrentGroupAsWell(boolean showAndHideParrentGroupAsWell) {
        this.showAndHideParrentGroupAsWell = showAndHideParrentGroupAsWell;
    }

    public MainProxy getMain() {
        return this.main;
    }

    public OnCloseButtonPressed getOnCloseButtonPressed() {
        return this.onCloseButtonPressed;
    }

    public void setOnCloseButtonPressed(OnCloseButtonPressed onCloseButtonPressed) {
        this.onCloseButtonPressed = onCloseButtonPressed;
    }

    public UiStateManager getStateManager() {
        return this.stateManager;
    }

    public OnPreButtonClicked getOnPreButtonClicked() {
        return this.onPreButtonClicked;
    }

    public void setOnPreButtonClicked(OnPreButtonClicked onPreButtonClicked) {
        this.onPreButtonClicked = onPreButtonClicked;
    }

    public OnPostButtonClicked getOnPostButtonClicked() {
        return this.onPostButtonClicked;
    }

    public void setOnPostButtonClicked(OnPostButtonClicked onPostButtonClicked) {
        this.onPostButtonClicked = onPostButtonClicked;
    }

    public String getFlurryShareEvent() {
        return this.flurryShareEvent;
    }

    public void setFlurryShareEvent(String flurryShareEvent) {
        this.flurryShareEvent = flurryShareEvent;
    }

    public String getFlurryShareEventKey() {
        return this.flurryShareEventKey;
    }

    public void setFlurryShareEventKey(String flurryShareEventKey) {
        this.flurryShareEventKey = flurryShareEventKey;
    }

    public String getFlurryShareEventValue() {
        return this.flurryShareEventValue;
    }

    public void setFlurryShareEventValue(String flurryShareEventValue) {
        this.flurryShareEventValue = flurryShareEventValue;
    }

    protected void setUserOldEnoughToShowButton(boolean userOldEnoughToShowButton) {
        this.userOldEnoughToShowButton = userOldEnoughToShowButton;
    }

    @Override // android.support.v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        switch (requestCode) {
            case MainProxy.STORAGE_PERMISSION_REQUEST /* 195 */:
                if (isShown() && this.pendingSharingAction != null && grantResults.length > 0 && grantResults[0] == 0) {
                    saveImageToGallery(this.pendingSharingAction.booleanValue());
                }
                this.pendingSharingAction = null;
                break;
        }
    }
}
