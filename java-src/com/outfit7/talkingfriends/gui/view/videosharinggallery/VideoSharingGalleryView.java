package com.outfit7.talkingfriends.gui.view.videosharinggallery;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.outfit7.engine.Engine;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.ui.ViewHelper;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.funnetworks.ui.event.DelayedButtonOnActionTouchListener;
import com.outfit7.funnetworks.util.ActionUtils;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.QueueDispatcher;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.UnscaledBitmapLoader;
import com.outfit7.repackaged.com.google.gson.Gson;
import com.outfit7.talkingfriends.Analytics;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.ViewHandler;
import com.outfit7.util.Util;
import com.safedk.android.internal.special.SpecialsBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class VideoSharingGalleryView extends ViewHelper {
    private static final int GALLERY_ITEM_COLOR_NOT_SELECTED = -16777216;
    private static final int GALLERY_ITEM_COLOR_SELECTED = -14730164;
    private static final long REPORT_BUTTON_MIN_PRESSED_TIME = 3000;
    public static final int REQUEST_CODE = 9384;
    public static final int REQUEST_CODE_PROMO = 6548;
    private static final int TEXT_COLOR_NOT_SELECTED = -13421773;
    private static final int TEXT_COLOR_SELECTED = -1;
    private static final String TIME_FORMAT = "m:ss";
    private static final int VIDEO_LIST_INDEX_MY = 2;
    private static final int VIDEO_LIST_INDEX_NEW = 1;
    private static final int VIDEO_LIST_INDEX_TOP = 0;
    private static final String YOUTUBE_APP_LINK = "vnd.youtube:";
    private static final String YOUTUBE_WEB_LINK = "http://m.youtube.com/watch?v=";
    private static DecimalFormat decimalFormat;
    private AlertDialog alertDialog;
    private ImageView buttonLike;
    private TextView buttonNew;
    private TextView buttonTop;
    protected ListView currentVideoListView;
    protected List<VideoSharingGalleryObject> currentlySelectedList;
    private int currentlySelectedListIndex;
    protected View currentlySelectedListItem;
    private int includeID;
    private LayoutInflater linearInflater;
    private Activity main;
    private ListView myListView;
    private ListView newListView;
    protected View newlySelectedListItem;
    private Runnable onHideCleanupRunnable;
    private ListView topListView;
    private ViewHandler viewHandler;
    public static final String TAG = VideoSharingGalleryView.class.getName();
    private static String pathToVideoGalleryThumbnailCaches = TalkingFriendsApplication.getPathToApplicationDir() + "files/cache/";
    private static boolean askToPlayInBrowser = false;
    private static SimpleDateFormat simpleDateFormat = (SimpleDateFormat) DateFormat.getTimeInstance();
    protected LinkedList<ImageView> lastFewShownImages = new LinkedList<>();
    protected Hashtable<String, JSONVideoGalleryEventReport> eventReportsTable = new Hashtable<>();
    private Hashtable<String, Boolean> thumbnailCheckedTable = new Hashtable<>();
    protected int flurryVideosWatchedCounter = 0;
    private MainProxy mainProxy = TalkingFriendsApplication.getMainActivity();

    public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    static {
        simpleDateFormat.applyPattern(TIME_FORMAT);
        decimalFormat = new DecimalFormat();
    }

    public VideoSharingGalleryView(Activity main, int includeID) {
        this.main = main;
        this.includeID = includeID;
        this.linearInflater = (LayoutInflater) main.getSystemService("layout_inflater");
        VideoSharingGallery.getInstance().loadListsAsync();
    }

    private void initButtons() {
        ButtonOnActionTouchListener buttonListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.1
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                VideoSharingGalleryView.this.switchToList(0);
            }
        };
        this.buttonTop = (TextView) this.mainView.findViewById(R.id.videoGalleryTopButtonText);
        this.buttonTop.setOnTouchListener(buttonListener);
        if (this.buttonTop.getLayoutParams() != null) {
            this.buttonTop.getLayoutParams().width = this.buttonTop.getBackground().getIntrinsicWidth();
        }
        ButtonOnActionTouchListener buttonListener2 = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.2
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                VideoSharingGalleryView.this.switchToList(1);
            }
        };
        this.buttonNew = (TextView) this.mainView.findViewById(R.id.videoGalleryNewButtonText);
        this.buttonNew.setOnTouchListener(buttonListener2);
        if (this.buttonNew.getLayoutParams() != null) {
            this.buttonNew.getLayoutParams().width = this.buttonNew.getBackground().getIntrinsicWidth();
        }
        ButtonOnActionTouchListener buttonListener3 = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.3
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                VideoSharingGalleryView.this.switchToList(2);
            }
        };
        this.buttonLike = (ImageView) this.mainView.findViewById(R.id.videoGalleryThumbsUpImageButton);
        this.buttonLike.setOnTouchListener(buttonListener3);
        ImageView tempView = (ImageView) this.mainView.findViewById(R.id.videoGalleryCloseButton);
        ButtonOnActionTouchListener buttonListener4 = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.4
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                VideoSharingGalleryView.this.hideView();
            }
        };
        tempView.setOnTouchListener(buttonListener4);
    }

    private ListView initListView(int rID) {
        this.currentVideoListView = (ListView) this.mainView.findViewById(rID);
        this.currentVideoListView.setFastScrollEnabled(true);
        this.currentVideoListView.setSmoothScrollbarEnabled(true);
        this.currentVideoListView.setRecyclerListener(new AbsListView.RecyclerListener() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.5
            @Override // android.widget.AbsListView.RecyclerListener
            public void onMovedToScrapHeap(View view) {
                if (view != null) {
                    if (view.getTag() != null) {
                        ((VideoSharingGalleryObject) view.getTag()).setVisible(false);
                    }
                    if (view.findViewById(R.id.videoGalleryObjectThumbnail) != null) {
                        ((ImageView) view.findViewById(R.id.videoGalleryObjectThumbnail)).setImageDrawable(null);
                        view.findViewById(R.id.videoGalleryObjectThumbnail).destroyDrawingCache();
                    }
                    view.destroyDrawingCache();
                    view.setVisibility(8);
                }
            }
        });
        ListAdapter listAdapter = new BaseAdapter() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.6
            @Override // android.widget.Adapter
            public View getView(int position, View convertView, ViewGroup parent) {
                return VideoSharingGalleryView.this.getRowView(position);
            }

            @Override // android.widget.Adapter
            public long getItemId(int position) {
                return position;
            }

            @Override // android.widget.Adapter
            public Object getItem(int position) {
                return VideoSharingGalleryView.this.currentlySelectedList.get(position);
            }

            @Override // android.widget.Adapter
            public int getCount() {
                if (VideoSharingGalleryView.this.currentlySelectedList == null) {
                    com.outfit7.funnetworks.util.Logger.debug("0 (null)");
                    return 0;
                }
                com.outfit7.funnetworks.util.Logger.debug("" + VideoSharingGalleryView.this.currentlySelectedList.size());
                return VideoSharingGalleryView.this.currentlySelectedList.size();
            }
        };
        this.currentVideoListView.setAdapter(listAdapter);
        return this.currentVideoListView;
    }

    private void initViewHandler() {
        if (this.viewHandler == null) {
            this.viewHandler = new ViewHandler() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.7
                @Override // com.outfit7.talkingfriends.ViewHandler
                public boolean onResume() {
                    if (VideoSharingGalleryView.this.mainProxy.isGotNewIntent()) {
                        VideoSharingGalleryView.this.hideView();
                        return true;
                    }
                    this.externalAppLaunched = true;
                    return false;
                }

                @Override // com.outfit7.talkingfriends.ViewHandler
                public boolean onPause() {
                    if (VideoSharingGalleryView.this.alertDialog != null && VideoSharingGalleryView.this.alertDialog.isShowing()) {
                        VideoSharingGalleryView.this.alertDialog.dismiss();
                    }
                    if (this.activityAlreadyPaused) {
                        return false;
                    }
                    this.activityAlreadyPaused = true;
                    return true;
                }

                @Override // com.outfit7.talkingfriends.ViewHandler
                public boolean onActivityResult(int requestCode, int resultCode, Intent data) {
                    if (9384 != requestCode) {
                        return 6548 != requestCode;
                    }
                    VideoSharingGalleryView.this.showRatingView();
                    VideoSharingGalleryView.this.showPromoDialogOnVideoEnd();
                    return false;
                }

                @Override // com.outfit7.talkingfriends.ViewHandler
                public boolean onBackPressed() {
                    return VideoSharingGalleryView.this.hideView();
                }

                @Override // com.outfit7.talkingfriends.ViewHandler
                public boolean isViewVisible() {
                    return VideoSharingGalleryView.this.mainView.isShown();
                }

                @Override // com.outfit7.talkingfriends.ViewHandler
                public void showView() {
                    super.showView();
                    this.externalAppLaunched = false;
                    this.activityAlreadyPaused = false;
                    VideoSharingGalleryView.this.mainProxy.softPause();
                    VideoSharingGalleryView.this.mainProxy.registerViewHandler(this);
                }

                @Override // com.outfit7.talkingfriends.ViewHandler
                public void hideView() {
                    super.hideView();
                    if (!VideoSharingGalleryView.this.mainProxy.isGotNewIntent()) {
                        if (this.externalAppLaunched) {
                            VideoSharingGalleryView.this.mainProxy.hardResume();
                        } else {
                            VideoSharingGalleryView.this.mainProxy.softResume();
                        }
                    }
                    VideoSharingGalleryView.this.mainProxy.unregisterViewHandler(this);
                }
            };
        }
    }

    protected synchronized View getRowView(int position) {
        View galleryObjectView;
        if (this.currentVideoListView == null) {
            galleryObjectView = new View(this.main);
        } else if (this.currentlySelectedList == null || position >= this.currentlySelectedList.size()) {
            this.currentVideoListView.invalidateViews();
            galleryObjectView = new View(this.main);
        } else {
            final VideoSharingGalleryObject galleryObject = this.currentlySelectedList.get(position);
            galleryObjectView = this.linearInflater.inflate(R.layout.video_sharing_gallery_object, (ViewGroup) null);
            ImageView imageView = (ImageView) galleryObjectView.findViewById(R.id.videoGalleryObjectThumbnail);
            imageView.setImageDrawable(null);
            galleryObject.setVisible(true);
            galleryObjectView.setTag(galleryObject);
            galleryObjectView.setDrawingCacheEnabled(false);
            galleryObjectView.setWillNotCacheDrawing(true);
            imageView.setDrawingCacheEnabled(false);
            imageView.setWillNotCacheDrawing(true);
            String thumbnailCachePath = getPathToVideoGalleryThumbnailCaches() + galleryObject.getVideoId();
            if (!Util.fileExists(thumbnailCachePath)) {
                fetchAndSaveImageToCacheFromURLAsynch(galleryObject, imageView, galleryObjectView, this.currentlySelectedListIndex);
            } else {
                loadBitmapImageFromFileAsynch(galleryObject, imageView, thumbnailCachePath, galleryObjectView, this.currentlySelectedListIndex);
            }
            if (!galleryObject.isImpressionShown() && galleryObject.getImpUrl() != null && !galleryObject.getImpUrl().equals("")) {
                QueueDispatcher.getInstance().post(new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.8
                    @Override // java.lang.Runnable
                    public void run() {
                        MyHttpResponse response = null;
                        try {
                            response = RESTClient.getResponse(galleryObject.getImpUrl());
                        } catch (Exception e) {
                            e.printStackTrace();
                        } finally {
                            if (response != null) {
                                response.closeConnection();
                            }
                        }
                    }
                });
            }
            galleryObject.setImpressionShown(true);
            galleryObjectView.findViewById(R.id.videoGalleryThumbnailProgressBar).setAnimation(AnimationUtils.loadAnimation(this.main, R.anim.net_loading_icon_fade_in));
            ((TextView) galleryObjectView.findViewById(R.id.videoGalleryObjectTitle)).setText(galleryObject.getTitle());
            ((TextView) galleryObjectView.findViewById(R.id.videoGalleryObjectDescription)).setText(galleryObject.getDescription());
            int allThumbs = galleryObject.getThumbsUpCount() + galleryObject.getThumbsDownCount();
            TextView tempTextView = (TextView) galleryObjectView.findViewById(R.id.videoGalleryObjectThumbUpCount);
            double thumbUpRatio = 0.0d;
            if (allThumbs > 0) {
                thumbUpRatio = (100.0d * ((double) galleryObject.getThumbsUpCount())) / ((double) allThumbs);
                tempTextView.setVisibility(0);
                galleryObjectView.findViewById(R.id.videoGalleryObjectThumbUpIcon).setVisibility(0);
            } else {
                tempTextView.setVisibility(8);
                galleryObjectView.findViewById(R.id.videoGalleryObjectThumbUpIcon).setVisibility(8);
            }
            tempTextView.setText(((int) thumbUpRatio) + "%");
            TextView tempTextView2 = (TextView) galleryObjectView.findViewById(R.id.videoGalleryObjectViewsCount);
            if (galleryObject.getViewCount() > 0) {
                tempTextView2.setText(String.format(this.main.getString(R.string.views), decimalFormat.format(galleryObject.getViewCount())));
                tempTextView2.setVisibility(0);
            } else {
                tempTextView2.setVisibility(8);
            }
            String tempString = galleryObject.getAuthor();
            TextView tempTextView3 = (TextView) galleryObjectView.findViewById(R.id.videoGalleryObjectAuthor);
            if (tempString != null && !tempString.equalsIgnoreCase("")) {
                tempTextView3.setText(tempString);
                tempTextView3.setVisibility(0);
            } else {
                tempTextView3.setVisibility(8);
            }
            String tempString2 = simpleDateFormat.format(Integer.valueOf(galleryObject.getDuration() * 1000));
            TextView tempTextView4 = (TextView) galleryObjectView.findViewById(R.id.videoGalleryObjectDuration);
            if (tempString2 != null && galleryObject.getDuration() != 0) {
                tempTextView4.setText(tempString2);
                tempTextView4.setVisibility(0);
            } else {
                tempTextView4.setVisibility(8);
            }
            galleryObjectView.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (galleryObject.getClickUrl() != null && !galleryObject.getClickUrl().equals("")) {
                        QueueDispatcher.getInstance().post(new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.9.1
                            @Override // java.lang.Runnable
                            public void run() {
                                MyHttpResponse response = null;
                                try {
                                    response = RESTClient.getResponse(galleryObject.getClickUrl());
                                } catch (Exception e) {
                                    e.printStackTrace();
                                } finally {
                                    if (response != null) {
                                        response.closeConnection();
                                    }
                                }
                            }
                        });
                    }
                    VideoSharingGalleryView.this.viewHandler.setFlagExternalAppLaunched();
                    Engine.getEngine().releaseMicrophone();
                    VideoSharingGalleryView.this.startYouTubeActivityWithLink(galleryObject.getVideoId());
                    VideoSharingGalleryView.this.flurryVideosWatchedCounter++;
                    if (galleryObject.isRemoved()) {
                        VideoSharingGalleryView.this.newlySelectedListItem = null;
                    } else {
                        VideoSharingGalleryView.this.newlySelectedListItem = view;
                    }
                }
            });
            ImageView tempView = (ImageView) galleryObjectView.findViewById(R.id.videoGalleryObjectButtonRateUp);
            ButtonOnActionTouchListener buttonListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.10
                @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
                public void onRelease(View v, MotionEvent event) {
                    super.onRelease(v, event);
                    VideoSharingGalleryView.this.thumbsUpButtonClicked(galleryObject);
                }
            };
            tempView.setOnTouchListener(buttonListener);
            ImageView tempView2 = (ImageView) galleryObjectView.findViewById(R.id.videoGalleryObjectButtonRateDown);
            ButtonOnActionTouchListener buttonListener2 = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.11
                @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
                public void onRelease(View v, MotionEvent event) {
                    super.onRelease(v, event);
                    VideoSharingGalleryView.this.thumbsDownButtonClicked(galleryObject);
                }
            };
            tempView2.setOnTouchListener(buttonListener2);
            new DelayedButtonOnActionTouchListener(3000L) { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.12
                @Override // com.outfit7.funnetworks.ui.event.DelayedButtonOnActionTouchListener
                public void onMaturePress(View v) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(VideoSharingGalleryView.this.getMain());
                    builder.setMessage(VideoSharingGalleryView.this.getMain().getString(R.string.video_gallery_report_video_question));
                    builder.setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.12.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            VideoSharingGalleryView.this.reportButtonClicked(galleryObject);
                            dialog.dismiss();
                        }
                    });
                    builder.setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.12.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                        }
                    });
                    VideoSharingGalleryView.this.alertDialog = builder.show();
                }

                @Override // com.outfit7.funnetworks.ui.event.DelayedButtonOnActionTouchListener
                public void onPrematureRelease(View v) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(VideoSharingGalleryView.this.getMain());
                    builder.setMessage(String.format(VideoSharingGalleryView.this.getMain().getString(R.string.video_gallery_report_hold_button), 3L));
                    builder.setNeutralButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.12.3
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                        }
                    });
                    VideoSharingGalleryView.this.alertDialog = builder.show();
                }
            };
            if (this.lastFewShownImages.size() >= this.currentVideoListView.getChildCount() + 1) {
                this.lastFewShownImages.removeFirst();
            }
            this.lastFewShownImages.add((ImageView) galleryObjectView.findViewById(R.id.videoGalleryObjectThumbnail));
        }
        return galleryObjectView;
    }

    @Override // com.outfit7.funnetworks.ui.ViewHelper
    protected boolean showViewInternal() {
        if (!VideoSharingGallery.getInstance().isListsLoaded()) {
            com.outfit7.funnetworks.util.Logger.error("Video lists not yet loaded - can't open VSG!");
            return false;
        }
        Dialog dialog = this.mainProxy.checkAndOpenDialog(-9);
        if (dialog != null) {
            return false;
        }
        ViewGroup container = (ViewGroup) this.main.findViewById(this.includeID);
        if (container.getChildCount() > 0) {
            return false;
        }
        this.mainView = this.main.getLayoutInflater().inflate(R.layout.video_sharing_gallery, container);
        initButtons();
        initViewHandler();
        this.topListView = initListView(R.id.topVideoList);
        this.newListView = initListView(R.id.newVideoList);
        this.myListView = initListView(R.id.myVideoList);
        this.viewHandler.showView();
        this.currentlySelectedListIndex = 0;
        switchToList(this.currentlySelectedListIndex);
        this.currentVideoListView.invalidateViews();
        this.mainView.setVisibility(0);
        container.setVisibility(0);
        this.flurryVideosWatchedCounter = 0;
        Analytics.startTimedEvent("VideoGallery", new Object[0]);
        SharedPreferences vgSharedPreferences = this.main.getSharedPreferences("prefs", 0);
        vgSharedPreferences.edit().putString(GridManager.PREFS_VIDEO_GALLERY_BADGE_SHOWN_TIMESTAMP, vgSharedPreferences.getString(GridManager.PREFS_VIDEO_GALLERY_BADGE_TIMESTAMP, "")).apply();
        return true;
    }

    @Override // com.outfit7.funnetworks.ui.ViewHelper
    protected synchronized boolean hideViewInternal() {
        String flurryViewsParameter;
        if (this.flurryVideosWatchedCounter < 1) {
            flurryViewsParameter = "0";
        } else if (this.flurryVideosWatchedCounter < 5) {
            flurryViewsParameter = "1-5";
        } else if (this.flurryVideosWatchedCounter < 15) {
            flurryViewsParameter = "5-15";
        } else if (this.flurryVideosWatchedCounter < 50) {
            flurryViewsParameter = "15-50";
        } else {
            flurryViewsParameter = ">50";
        }
        Analytics.logEvent("VideoGallery", "views", flurryViewsParameter);
        Analytics.endTimedEvent("VideoGallery");
        this.mainView.setVisibility(8);
        ViewGroup container = (ViewGroup) this.main.findViewById(this.includeID);
        container.setOnTouchListener(null);
        container.setVisibility(8);
        if (container.getChildCount() > 0) {
            container.removeAllViews();
        }
        this.mainView = null;
        this.currentVideoListView = null;
        if (this.onHideCleanupRunnable == null) {
            this.onHideCleanupRunnable = new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.13
                @Override // java.lang.Runnable
                public void run() {
                    VideoSharingGallery.getInstance().saveLists();
                    VideoSharingGalleryView.this.deleteUnusedCacheThumbnails();
                    VideoSharingGalleryView.this.sendRESTEventReports();
                }
            };
        }
        QueueDispatcher.getInstance().post(this.onHideCleanupRunnable);
        this.viewHandler.hideView();
        this.topListView = null;
        this.newListView = null;
        this.myListView = null;
        this.lastFewShownImages = new LinkedList<>();
        this.currentlySelectedListItem = null;
        this.newlySelectedListItem = null;
        return true;
    }

    public void startYouTubeActivityWithLink(final String videoID) {
        Intent videoClient = new Intent("android.intent.action.VIEW", Uri.parse(YOUTUBE_APP_LINK + videoID));
        try {
            safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(this.main, videoClient, REQUEST_CODE);
        } catch (Exception e) {
            if (askToPlayInBrowser) {
                AlertDialog.Builder builder = new AlertDialog.Builder(this.main);
                builder.setMessage(this.main.getString(R.string.video_gallery_no_youtube_app));
                builder.setPositiveButton(this.main.getString(R.string.yes), new DialogInterface.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.14
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog, int which) {
                        VideoSharingGalleryView.this.startYouTubeInBrowserActivityWithLink(videoID);
                        dialog.dismiss();
                    }
                });
                builder.setNegativeButton(this.main.getString(R.string.no), new DialogInterface.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.15
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });
                this.alertDialog = builder.show();
                askToPlayInBrowser = false;
                return;
            }
            startYouTubeInBrowserActivityWithLink(videoID);
        }
    }

    public void startYouTubeInBrowserActivityWithLink(String videoID) {
        Intent videoClient = new Intent("android.intent.action.VIEW", Uri.parse(YOUTUBE_WEB_LINK + videoID));
        safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(this.main, videoClient, REQUEST_CODE);
    }

    public void startActivityForResultWithLink(String link) {
        if (link.contains("o7wardrobe")) {
            hideView();
        }
        ActionUtils.openByUri(this.main, Uri.parse(link), REQUEST_CODE_PROMO);
    }

    public void showRatingView() {
        if (this.currentlySelectedListItem != null) {
            this.currentlySelectedListItem.findViewById(R.id.videoGalleryObjectRateVideoLayout).setVisibility(8);
            this.currentlySelectedListItem.setBackgroundColor(-16777216);
        }
        if (this.newlySelectedListItem != null) {
            this.currentlySelectedListItem = this.newlySelectedListItem;
            this.currentlySelectedListItem.findViewById(R.id.videoGalleryObjectRateVideoLayout).setVisibility(0);
            this.currentlySelectedListItem.setBackgroundColor(GALLERY_ITEM_COLOR_SELECTED);
        }
    }

    public void showPromoDialogOnVideoEnd() {
        if (this.newlySelectedListItem != null) {
            final VideoSharingGalleryObject galleryObject = (VideoSharingGalleryObject) this.newlySelectedListItem.getTag();
            if (galleryObject.getPromoUrl() != null && galleryObject.getPromoText() != null) {
                AlertDialog.Builder builder = new AlertDialog.Builder(this.main);
                builder.setMessage(galleryObject.getPromoText());
                builder.setPositiveButton(this.main.getString(R.string.yes), new DialogInterface.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.16
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog, int which) {
                        VideoSharingGalleryView.this.mainProxy.onDialogAnswered(-12);
                        VideoSharingGalleryView.this.startActivityForResultWithLink(galleryObject.getPromoUrl());
                    }
                });
                builder.setNegativeButton(this.main.getString(R.string.no), new DialogInterface.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.17
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog, int which) {
                        VideoSharingGalleryView.this.mainProxy.onDialogAnswered(-12);
                    }
                });
                builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.18
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialog) {
                        VideoSharingGalleryView.this.mainProxy.onDialogCanceled(-12);
                    }
                });
                this.alertDialog = builder.create();
                this.mainProxy.checkAndOpenDialog(-12, this.alertDialog);
            }
        }
    }

    protected void switchToList(int listIndex) {
        this.currentlySelectedListIndex = listIndex;
        switch (this.currentlySelectedListIndex) {
            case 0:
                this.currentVideoListView = this.topListView;
                switchToList(VideoSharingGallery.getInstance().getTopList());
                this.buttonTop.setSelected(true);
                this.buttonNew.setSelected(false);
                this.buttonLike.setSelected(false);
                this.topListView.setVisibility(0);
                this.newListView.setVisibility(8);
                this.myListView.setVisibility(8);
                break;
            case 1:
                this.currentVideoListView = this.newListView;
                switchToList(VideoSharingGallery.getInstance().getNewList());
                this.buttonTop.setSelected(false);
                this.buttonNew.setSelected(true);
                this.buttonLike.setSelected(false);
                this.topListView.setVisibility(8);
                this.newListView.setVisibility(0);
                this.myListView.setVisibility(8);
                break;
            case 2:
                this.currentVideoListView = this.myListView;
                switchToList(VideoSharingGallery.getInstance().getMyList());
                this.buttonTop.setSelected(false);
                this.buttonNew.setSelected(false);
                this.buttonLike.setSelected(true);
                this.topListView.setVisibility(8);
                this.newListView.setVisibility(8);
                this.myListView.setVisibility(0);
                break;
        }
    }

    private void switchToList(List<VideoSharingGalleryObject> currentlySelectedList) {
        if (this.currentlySelectedList != currentlySelectedList) {
            if (this.currentlySelectedListItem != null) {
                this.currentlySelectedListItem.findViewById(R.id.videoGalleryObjectRateVideoLayout).setVisibility(8);
            }
            this.currentlySelectedListItem = null;
            this.currentlySelectedList = currentlySelectedList;
            this.currentVideoListView.invalidateViews();
        }
    }

    protected void thumbsUpButtonClicked(VideoSharingGalleryObject galleryObject) {
        Analytics.logEvent("VideoGalleryFlags", "flags", "up");
        galleryObject.rateThumbsUp();
        JSONVideoGalleryEventReport eventReport = (JSONVideoGalleryEventReport) SpecialsBridge.hashtableGet(this.eventReportsTable, galleryObject.getVideoId());
        if (eventReport == null) {
            SpecialsBridge.hashtablePut(this.eventReportsTable, galleryObject.getVideoId(), new JSONVideoGalleryEventReport(galleryObject.getVideoId(), true, false, false));
        } else {
            eventReport.rateUp();
        }
        this.currentVideoListView.invalidateViews();
        for (VideoSharingGalleryObject myListGalleryObject : VideoSharingGallery.getInstance().getMyList()) {
            if (myListGalleryObject.getVideoId().equalsIgnoreCase(galleryObject.getVideoId())) {
                return;
            }
        }
        VideoSharingGallery.getInstance().addToMyList(galleryObject);
    }

    protected void thumbsDownButtonClicked(VideoSharingGalleryObject galleryObject) {
        Analytics.logEvent("VideoGalleryFlags", "flags", "down");
        galleryObject.rateThumbsDown();
        List<VideoSharingGalleryObject> myList = VideoSharingGallery.getInstance().getMyList();
        myList.remove(galleryObject);
        for (int i = 0; i < myList.size(); i++) {
            if (myList.get(i).getVideoId().equalsIgnoreCase(galleryObject.getVideoId())) {
                myList.remove(i);
                break;
            }
        }
        JSONVideoGalleryEventReport eventReport = (JSONVideoGalleryEventReport) SpecialsBridge.hashtableGet(this.eventReportsTable, galleryObject.getVideoId());
        if (eventReport == null) {
            SpecialsBridge.hashtablePut(this.eventReportsTable, galleryObject.getVideoId(), new JSONVideoGalleryEventReport(galleryObject.getVideoId(), false, true, false));
        } else {
            eventReport.rateDown();
        }
        this.currentVideoListView.invalidateViews();
    }

    protected void reportButtonClicked(final VideoSharingGalleryObject galleryObject) {
        Analytics.logEvent("VideoGalleryFlags", "flags", "offensive");
        VideoSharingGallery.getInstance().addToBlacklist(galleryObject.getVideoId());
        this.currentlySelectedList.remove(galleryObject);
        this.currentVideoListView.invalidateViews();
        Runnable removeReportedRunnable = new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.19
            @Override // java.lang.Runnable
            public void run() {
                VideoSharingGalleryView.this.removeGalleryObjectFromList(galleryObject, VideoSharingGallery.getInstance().getTopList());
                VideoSharingGalleryView.this.removeGalleryObjectFromList(galleryObject, VideoSharingGallery.getInstance().getNewList());
                VideoSharingGalleryView.this.removeGalleryObjectFromList(galleryObject, VideoSharingGallery.getInstance().getMyList());
                JSONVideoGalleryEventReport eventReport = (JSONVideoGalleryEventReport) SpecialsBridge.hashtableGet(VideoSharingGalleryView.this.eventReportsTable, galleryObject.getVideoId());
                if (eventReport == null) {
                    SpecialsBridge.hashtablePut(VideoSharingGalleryView.this.eventReportsTable, galleryObject.getVideoId(), new JSONVideoGalleryEventReport(galleryObject.getVideoId(), false, false, true));
                } else {
                    eventReport.rateOffensive();
                }
            }
        };
        QueueDispatcher.getInstance().post(removeReportedRunnable);
    }

    protected void removeGalleryObjectFromList(VideoSharingGalleryObject galleryObject, List<VideoSharingGalleryObject> galleryObjects) {
        for (int i = 0; i < galleryObjects.size(); i++) {
            if (galleryObjects.get(i).getVideoId().equalsIgnoreCase(galleryObject.getVideoId())) {
                galleryObjects.remove(i);
                return;
            }
        }
    }

    protected void sendRESTEventReports() {
        String udid = Util.getUDID(getMain());
        String timestamp = System.currentTimeMillis() + "";
        int i = 0;
        JSONVideoGalleryEventReport[] eventReportsArray = new JSONVideoGalleryEventReport[this.eventReportsTable.size()];
        for (JSONVideoGalleryEventReport jsonVideoGalleryEventReport : this.eventReportsTable.values()) {
            eventReportsArray[i] = jsonVideoGalleryEventReport;
            i++;
        }
        JSONVideoGalleryEventReports eventReports = new JSONVideoGalleryEventReports(eventReportsArray);
        String body = new Gson().toJson(eventReports);
        String sig = Util.SHA1(FunNetworks.URI_VIDEO_GALLERY_MEDIA_YOUTUBE + udid + timestamp + body + JSONVideoGalleryEventReport.MAGIC_SHA1);
        Uri.Builder uriBuilder = new Uri.Builder();
        uriBuilder.scheme("https");
        uriBuilder.authority(FunNetworks.getProperAuthorityURI(getMain()));
        uriBuilder.path(FunNetworks.URI_VIDEO_GALLERY_REPORT_EVENT_URL + FunNetworks.URI_VIDEO_GALLERY_MEDIA_YOUTUBE + "/");
        uriBuilder.appendQueryParameter(ApiHelperImpl.PARAM_UID, udid);
        uriBuilder.appendQueryParameter("timestamp", timestamp);
        uriBuilder.appendQueryParameter(FunNetworks.URI_PARAM_SIG, sig);
        MyHttpResponse response = null;
        try {
            response = RESTClient.getResponse(FunNetworks.replaceApps2Maybe(uriBuilder.build().toString(), FunNetworks.getBaseUrl(this.main), getMain()), body, RESTClient.RequestType.POST, FunNetworks.getUserAgent());
            if (response.getResponseCode() == 200) {
                this.eventReportsTable.clear();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (response != null) {
                response.closeConnection();
            }
        }
    }

    protected void deleteUnusedCacheThumbnails() {
        File cacheList = new File(getPathToVideoGalleryThumbnailCaches());
        if (cacheList.listFiles() != null) {
            HashSet<String> hashSet = new HashSet<>();
            addElementsToHashSet(VideoSharingGallery.getInstance().getTopList(), hashSet);
            addElementsToHashSet(VideoSharingGallery.getInstance().getNewList(), hashSet);
            addElementsToHashSet(VideoSharingGallery.getInstance().getMyList(), hashSet);
            for (File thumbnail : cacheList.listFiles()) {
                if (!hashSet.contains(thumbnail.getName())) {
                    thumbnail.delete();
                }
            }
        }
    }

    private void addElementsToHashSet(List<VideoSharingGalleryObject> list, HashSet<String> hashSet) {
        synchronized (list) {
            for (VideoSharingGalleryObject videoSharingGalleryObject : list) {
                hashSet.add(videoSharingGalleryObject.getVideoId());
            }
        }
    }

    protected boolean doesListContainVideoId(List<VideoSharingGalleryObject> list, String videoId) {
        synchronized (list) {
            Iterator<VideoSharingGalleryObject> i = list.iterator();
            while (i.hasNext()) {
                VideoSharingGalleryObject videoSharingGalleryObject = i.next();
                if (videoSharingGalleryObject.getVideoId().equalsIgnoreCase(videoId)) {
                    i.remove();
                    return true;
                }
            }
            return false;
        }
    }

    public void fetchAndSaveImageToCacheFromURLAsynch(final VideoSharingGalleryObject galleryObject, final ImageView image, final View viewToRemove, final int listIndex) {
        Runnable runnable = new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.20
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (viewToRemove.getVisibility() == 0) {
                        Bitmap bitmap = Util.fetchAndSaveBitmapToCacheFromURL(galleryObject.getThumbnailUrl(), VideoSharingGalleryView.getPathToVideoGalleryThumbnailCaches() + galleryObject.getVideoId(), image.getLayoutParams().width, image.getLayoutParams().height);
                        if (viewToRemove.getVisibility() != 0) {
                            bitmap.recycle();
                        } else {
                            VideoSharingGalleryView.this.showImage(image, bitmap);
                        }
                    }
                } catch (Exception e) {
                    galleryObject.setRemoved(true);
                    galleryObject.setVisible(false);
                    VideoSharingGalleryView.markRemoved(image);
                    VideoSharingGalleryView.this.removeImage(galleryObject, viewToRemove, listIndex);
                }
            }
        };
        QueueDispatcher.getInstance().postFirst(runnable);
    }

    public void loadBitmapImageFromFileAsynch(final VideoSharingGalleryObject galleryObject, final ImageView image, final String thumbnailCachePath, final View viewToRemove, final int listIndex) {
        Runnable runnable = new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.21
            @Override // java.lang.Runnable
            public void run() {
                boolean thumbnailExists;
                try {
                    if (viewToRemove.getVisibility() == 0) {
                        Boolean thumbnailAlreadyChecked = (Boolean) SpecialsBridge.hashtableGet(VideoSharingGalleryView.this.getThumbnailCheckedTable(), galleryObject.getVideoId());
                        if (thumbnailAlreadyChecked == null) {
                            MyHttpResponse response = RESTClient.getResponse(galleryObject.getThumbnailUrl());
                            thumbnailExists = response.getResponseCode() != 404;
                            response.closeConnection();
                            SpecialsBridge.hashtablePut(VideoSharingGalleryView.this.getThumbnailCheckedTable(), galleryObject.getVideoId(), Boolean.valueOf(thumbnailExists));
                        } else {
                            thumbnailExists = thumbnailAlreadyChecked.booleanValue();
                        }
                        if (thumbnailExists) {
                            if (viewToRemove.getVisibility() == 0) {
                                Bitmap bitmap = UnscaledBitmapLoader.decodeFile(thumbnailCachePath, image.getLayoutParams().width, image.getLayoutParams().height);
                                if (viewToRemove.getVisibility() != 0) {
                                    bitmap.recycle();
                                    return;
                                } else {
                                    VideoSharingGalleryView.this.showImage(image, bitmap);
                                    return;
                                }
                            }
                            return;
                        }
                        galleryObject.setRemoved(true);
                        galleryObject.setVisible(false);
                        VideoSharingGalleryView.markRemoved(image);
                        VideoSharingGalleryView.this.removeImage(galleryObject, viewToRemove, listIndex);
                    }
                } catch (Exception e) {
                    SpecialsBridge.hashtablePut(VideoSharingGalleryView.this.getThumbnailCheckedTable(), galleryObject.getVideoId(), false);
                    e.printStackTrace();
                }
            }
        };
        QueueDispatcher.getInstance().postFirst(runnable);
    }

    protected static void markRemoved(final ImageView image) {
        image.post(new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.22
            @Override // java.lang.Runnable
            public void run() {
                image.setAnimation(AnimationUtils.loadAnimation(image.getContext(), R.anim.net_icon_fade_in));
                image.setScaleType(ImageView.ScaleType.CENTER);
                image.setVisibility(0);
                image.invalidate();
            }
        });
    }

    protected void removeImage(final VideoSharingGalleryObject galleryObject, final View viewToRemove, final int listIndex) {
        viewToRemove.post(new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.23
            @Override // java.lang.Runnable
            public void run() {
                List<VideoSharingGalleryObject> currentlySelectedList;
                ListView currentVideoListView;
                switch (listIndex) {
                    case 0:
                        currentlySelectedList = VideoSharingGallery.getInstance().getTopList();
                        currentVideoListView = VideoSharingGalleryView.this.getTopListView();
                        break;
                    case 1:
                        currentlySelectedList = VideoSharingGallery.getInstance().getNewList();
                        currentVideoListView = VideoSharingGalleryView.this.getNewListView();
                        break;
                    case 2:
                        currentlySelectedList = VideoSharingGallery.getInstance().getMyList();
                        currentVideoListView = VideoSharingGalleryView.this.getMyListView();
                        break;
                    default:
                        return;
                }
                currentlySelectedList.remove(galleryObject);
                if (currentVideoListView != null) {
                    for (int i = 0; i < currentVideoListView.getChildCount(); i++) {
                        if (currentVideoListView.getChildAt(i).getTag().equals(galleryObject)) {
                            currentVideoListView.removeViewInLayout(viewToRemove);
                            try {
                                currentVideoListView.removeViews(0, 0);
                                return;
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                    }
                    try {
                        currentVideoListView.removeViews(0, 1);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        });
    }

    protected void showImage(final ImageView image, final Bitmap bitmap) {
        image.post(new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView.24
            @Override // java.lang.Runnable
            public void run() {
                image.setAnimation(AnimationUtils.loadAnimation(image.getContext(), R.anim.net_icon_fade_in));
                image.setImageBitmap(bitmap);
                image.setVisibility(0);
                image.invalidate();
            }
        });
    }

    public static String getPathToVideoGalleryThumbnailCaches() {
        return pathToVideoGalleryThumbnailCaches;
    }

    public Activity getMain() {
        return this.main;
    }

    public Hashtable<String, Boolean> getThumbnailCheckedTable() {
        return this.thumbnailCheckedTable;
    }

    public ListView getMyListView() {
        return this.myListView;
    }

    public ListView getNewListView() {
        return this.newListView;
    }

    public ListView getTopListView() {
        return this.topListView;
    }
}
