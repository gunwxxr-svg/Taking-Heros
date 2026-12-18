package com.outfit7.promo.news.ui;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Handler;
import android.support.constraint.ConstraintLayout;
import android.support.graphics.drawable.VectorDrawableCompat;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.AppCompatImageView;
import android.support.v7.widget.AppCompatRadioButton;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.outfit7.funnetworks.ui.obstructions.DisplayObstructionsHelper;
import com.outfit7.funnetworks.ui.obstructions.DisplayObstructionsInfo;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.promo.news.NewsContext;
import com.outfit7.promo.news.NewsCreativeHandler;
import com.outfit7.promo.news.NewsInteraction;
import com.outfit7.promo.news.OnNewsController;
import com.outfit7.promo.news.OnNewsViewController;
import com.outfit7.promo.news.R;
import com.outfit7.promo.news.manual.ManualNewsManager;
import com.outfit7.promo.news.ui.viewpager.NewsViewPager;
import com.outfit7.promo.news.ui.viewpager.NewsViewPagerAdapter;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class NewsPagerController implements View.OnClickListener, View.OnTouchListener, OnNewsViewController {
    public static HashMap<String, Boolean> creativeErrors;
    private Activity activity;
    private RadioButton[] arrayRadioButton;
    private OnNewsController callback;
    private boolean hasScaled;
    private AppCompatImageView imageAdLabel;
    private AppCompatImageView imageArrowLeft;
    private AppCompatImageView imageArrowRight;
    private AppCompatImageView imageClose;
    private boolean landscapeMark;
    private boolean landscapeSpecialMode;
    private List<NewsCreativeHandler> list;
    private NewsContext newsContext;
    private NewsInteraction newsInteraction;
    private NewsPageFragment newsPageFragment;
    private View newsPagerLayout;
    private NewsViewPagerAdapter newsViewPagerAdapter;
    private Animation scaleOutAnimation;
    private boolean videoClickEnabled;
    private NewsViewPager viewPager;

    public NewsPagerController(Activity context, OnNewsController cback, View view, NewsInteraction interaction) {
        this.activity = context;
        this.newsPagerLayout = view;
        this.newsInteraction = interaction;
        this.callback = cback;
        this.landscapeMark = this.activity.getResources().getBoolean(R.bool.promoNewsLandscapeMark);
        creativeErrors = new HashMap<>();
        this.newsContext = this.newsInteraction.getNewsManager().getCurrentNewsContext();
        this.list = this.newsContext.getPreparer().getCreativeHandlers();
        if (this.list == null || this.list.isEmpty()) {
            Logger.debug("NewsVideoView", "no handlers");
            removeView();
            return;
        }
        this.landscapeSpecialMode = this.landscapeMark && !this.newsContext.getData().isLandscapeMode();
        if (this.landscapeSpecialMode) {
            this.newsPagerLayout.setOnTouchListener(this);
            this.newsPagerLayout.setBackgroundColor(-16777216);
            this.newsPagerLayout.getBackground().setAlpha((int) (Float.parseFloat(this.activity.getString(R.string.promoNewsLandscapeOpacity)) * 255.0f));
        }
        initializeViewPager(this.newsPagerLayout);
        initializeViewPagerIndicator(this.newsPagerLayout);
        initializeNavigationControls(this.newsPagerLayout);
        if (this.newsInteraction.isNonClassicEnabled()) {
            this.newsPagerLayout.setOnTouchListener(this);
        }
        this.newsInteraction.opened(this.newsContext);
    }

    private void initializeViewPager(View view) {
        boolean isSwipingEnabled = this.newsContext.getData().isSwipingEnabled();
        this.newsViewPagerAdapter = new NewsViewPagerAdapter(this.activity, this.newsInteraction, this.newsContext, this.list, this.callback);
        this.imageAdLabel = (AppCompatImageView) view.findViewById(R.id.image_ad_label);
        if (this.landscapeMark) {
            this.newsViewPagerAdapter.setViewCallback(this);
            this.newsViewPagerAdapter.setAutoAdjustView(this.landscapeSpecialMode);
        } else {
            this.newsViewPagerAdapter.setViewCallback(this);
        }
        if (this.newsContext.getData().isShowAdLabel()) {
            this.imageAdLabel.setVisibility(0);
        } else {
            this.imageAdLabel.setVisibility(8);
        }
        this.viewPager = (NewsViewPager) view.findViewById(R.id.view_pager_news);
        this.viewPager.setAdapter(this.newsViewPagerAdapter);
        this.viewPager.post(new Runnable() { // from class: com.outfit7.promo.news.ui.NewsPagerController.1
            @Override // java.lang.Runnable
            public void run() {
                int position = (NewsPagerController.this.newsViewPagerAdapter.getItems().size() * NewsViewPagerAdapter.LOOPS_COUNT) / 2;
                NewsCreativeHandler handler = NewsPagerController.this.newsInteraction.getUpcomingCreativeHandler(NewsPagerController.this.newsContext);
                List<NewsCreativeHandler> listAdapter = NewsPagerController.this.newsViewPagerAdapter.getItems();
                for (int i = 0; i < listAdapter.size(); i++) {
                    if (listAdapter.get(i).equals(handler) && position + i < NewsPagerController.this.newsViewPagerAdapter.getCount()) {
                        position += i;
                        break;
                    }
                }
                NewsViewPagerAdapter.IS_INITIALIZED = true;
                NewsPagerController.this.viewPager.setCurrentItem(position, false);
            }
        });
        this.viewPager.setViewPagerSwipable(isSwipingEnabled);
        this.viewPager.setScrollDurationFactor(4.0d);
        this.viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.outfit7.promo.news.ui.NewsPagerController.2
            @Override // android.support.v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // android.support.v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                int realPosition = NewsPagerController.this.newsViewPagerAdapter.getRealPosition(position);
                if (realPosition < NewsPagerController.this.arrayRadioButton.length) {
                    NewsPagerController.this.arrayRadioButton[realPosition].setChecked(true);
                }
            }

            @Override // android.support.v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }
        });
    }

    private void initializeViewPagerIndicator(View view) {
        int nrOfItems = this.newsViewPagerAdapter.getItems().size();
        this.arrayRadioButton = new RadioButton[nrOfItems];
        RadioGroup radioGroup = new RadioGroup(this.activity);
        radioGroup.setOrientation(0);
        VectorDrawableCompat checkedImage = VectorDrawableCompat.create(this.activity.getResources(), R.drawable.indicator_on, this.activity.getTheme());
        VectorDrawableCompat uncheckedImage = VectorDrawableCompat.create(this.activity.getResources(), R.drawable.indicator_off, this.activity.getTheme());
        for (int i = 0; i < nrOfItems; i++) {
            AppCompatRadioButton radioButton = new AppCompatRadioButton(this.activity);
            radioButton.setClickable(false);
            radioButton.setButtonDrawable(getStateListDrawable(checkedImage, uncheckedImage));
            this.arrayRadioButton[i] = radioButton;
            if (radioButton != null) {
                radioGroup.addView(radioButton);
            }
            if (i < nrOfItems - 1) {
                int marginMultiplier = nrOfItems >= 5 ? 16 : 24;
                float density = this.activity.getResources().getDisplayMetrics().density;
                RadioGroup.LayoutParams layoutParams = (RadioGroup.LayoutParams) radioButton.getLayoutParams();
                layoutParams.rightMargin = (int) (marginMultiplier * density);
                radioButton.setLayoutParams(layoutParams);
            }
        }
        this.arrayRadioButton[0].setChecked(true);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.view_pager_indicator);
        if (radioGroup != null) {
            linearLayout.addView(radioGroup);
        }
    }

    private void initializeNavigationControls(View view) {
        this.scaleOutAnimation = AnimationUtils.loadAnimation(this.activity, R.anim.navigation_scale_in);
        this.imageClose = (AppCompatImageView) view.findViewById(R.id.image_close);
        this.imageClose.setOnTouchListener(this);
        this.imageClose.setOnClickListener(this);
        this.imageArrowLeft = (AppCompatImageView) view.findViewById(R.id.image_arrow_left);
        this.imageArrowLeft.setOnTouchListener(this);
        this.imageArrowLeft.setOnClickListener(this);
        this.imageArrowRight = (AppCompatImageView) view.findViewById(R.id.image_arrow_right);
        this.imageArrowRight.setOnTouchListener(this);
        this.imageArrowRight.setOnClickListener(this);
        if (this.landscapeSpecialMode) {
            this.imageArrowLeft.setVisibility(8);
            this.imageArrowRight.setVisibility(8);
        }
        long delay = 2000;
        if (this.newsInteraction.getNewsManager() instanceof ManualNewsManager) {
            delay = 500;
        }
        new Handler().postDelayed(new Runnable() { // from class: com.outfit7.promo.news.ui.NewsPagerController.3
            @Override // java.lang.Runnable
            public void run() {
                NewsPagerController.this.imageClose.setVisibility(0);
            }
        }, delay);
        if (this.list.size() <= 1) {
            this.imageArrowLeft.setVisibility(8);
            this.imageArrowRight.setVisibility(8);
            view.findViewById(R.id.view_pager_indicator).setVisibility(8);
            this.viewPager.setViewPagerSwipable(false);
        } else {
            new Handler().postDelayed(new Runnable() { // from class: com.outfit7.promo.news.ui.NewsPagerController.4
                @Override // java.lang.Runnable
                public void run() {
                    NewsPagerController.this.imageArrowLeft.setVisibility(0);
                    NewsPagerController.this.imageArrowRight.setVisibility(0);
                }
            }, 1000L);
        }
        DisplayObstructionsInfo displayObstructionsInfo = DisplayObstructionsHelper.getDisplayObstructionsInfo();
        if (displayObstructionsInfo != null && displayObstructionsInfo.hasObstructions()) {
            int topOffset = DisplayObstructionsHelper.getSafeAreaTop();
            ConstraintLayout.LayoutParams lp = (ConstraintLayout.LayoutParams) this.imageClose.getLayoutParams();
            lp.setMargins(lp.leftMargin, topOffset, lp.rightMargin, lp.bottomMargin);
            this.imageClose.setLayoutParams(lp);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v.getId() == R.id.image_close) {
            closeNewsPager();
            return;
        }
        if (v.getId() == R.id.image_arrow_left) {
            temporaryDisableNavigationControls();
            this.viewPager.setCurrentItem(this.viewPager.getCurrentItem() - 1, true);
        } else if (v.getId() == R.id.image_arrow_right) {
            temporaryDisableNavigationControls();
            this.viewPager.setCurrentItem(this.viewPager.getCurrentItem() + 1, true);
        } else if (v.getId() == R.id.player_view) {
            handleVideoClick();
        }
    }

    private void temporaryDisableNavigationControls() {
        this.imageArrowLeft.setEnabled(false);
        this.imageArrowRight.setEnabled(false);
        new Handler().postDelayed(new Runnable() { // from class: com.outfit7.promo.news.ui.NewsPagerController.5
            @Override // java.lang.Runnable
            public void run() {
                NewsPagerController.this.imageArrowLeft.setEnabled(true);
                NewsPagerController.this.imageArrowRight.setEnabled(true);
            }
        }, 300L);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        View view = null;
        if (v.getId() == R.id.image_close) {
            view = this.imageClose;
        } else if (v.getId() == R.id.image_arrow_left) {
            view = this.imageArrowLeft;
        } else if (v.getId() == R.id.image_arrow_right) {
            view = this.imageArrowRight;
        } else if (v.getId() == R.id.news_view_pager) {
            if (this.landscapeSpecialMode) {
                return true;
            }
            closeNewsPager();
            return true;
        }
        if (view != null) {
            if (event.getAction() == 0) {
                view.startAnimation(this.scaleOutAnimation);
            } else if (event.getAction() == 1 || event.getAction() == 3) {
                view.clearAnimation();
            }
        }
        return false;
    }

    public void closeNewsPager() {
        if (this.newsContext.getData().isVideoMode() && this.newsPageFragment != null) {
            this.newsPageFragment.releasePlayer(true);
        }
        removeView();
        this.newsInteraction.closed(this.newsContext);
        if (this.callback != null) {
            this.callback.onNewsClosed(this.newsInteraction.getNewsManager());
        }
    }

    private void removeView() {
        ViewGroup view = (ViewGroup) this.activity.findViewById(R.id.softViewPlaceholder);
        if (view != null) {
            view.removeView(this.newsPagerLayout);
        }
    }

    public void onPause() {
        if (this.newsInteraction != null) {
            if (this.newsInteraction.shouldCloseOnPause(this.newsContext)) {
                closeNewsPager();
            } else if (this.newsContext != null && this.newsContext.getData().isVideoMode()) {
                this.newsPageFragment.pausePlayer(false);
            }
        }
    }

    public void onResume() {
        if (this.newsContext != null && this.newsContext.getData().isVideoMode()) {
            this.newsPageFragment.pausePlayer(true);
        }
    }

    @Override // com.outfit7.promo.news.OnNewsViewController
    public void onPrimaryPage(NewsPageFragment page) {
        if (page != null && page.isPanoramicView()) {
            this.imageArrowLeft.setVisibility(8);
            this.imageArrowRight.setVisibility(8);
            return;
        }
        if (page != null && this.viewPager != null) {
            int width = page.getAdjustedWidth();
            this.newsPageFragment = page;
            if (width > 0) {
                ViewGroup.LayoutParams lp = new ConstraintLayout.LayoutParams(this.viewPager.getLayoutParams());
                lp.width = width;
                this.viewPager.setLayoutParams(lp);
                float scaleF = Float.parseFloat(this.activity.getString(R.string.promoNewsLandscapeScaleFactor));
                scaleControls(scaleF);
                if (this.landscapeSpecialMode && this.list.size() > 1) {
                    this.imageArrowLeft.setVisibility(0);
                    this.imageArrowRight.setVisibility(0);
                    return;
                }
                return;
            }
            if (!this.landscapeSpecialMode) {
                ViewGroup.LayoutParams lp2 = new ConstraintLayout.LayoutParams(this.viewPager.getLayoutParams());
                lp2.width = -1;
                this.viewPager.setLayoutParams(lp2);
                scaleControls(0.8f);
                if (this.list.size() > 1) {
                    this.imageArrowLeft.setVisibility(0);
                    this.imageArrowRight.setVisibility(0);
                }
            }
        }
    }

    protected void scaleControls(float scaleF) {
        if (!this.hasScaled) {
            scaleView(this.imageClose, (float) (((double) scaleF) - 0.1d));
            scaleView(this.imageArrowLeft, scaleF);
            scaleView(this.imageArrowRight, scaleF);
            LinearLayout layoutIndicator = (LinearLayout) this.newsPagerLayout.findViewById(R.id.view_pager_indicator);
            scaleView(layoutIndicator, scaleF);
            this.hasScaled = true;
        }
    }

    protected void scaleView(View view, float scaleFactor) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams.width > 0 && layoutParams.height > 0) {
            layoutParams.width = (int) (layoutParams.width * scaleFactor);
            layoutParams.height = (int) (layoutParams.height * scaleFactor);
            view.setLayoutParams(layoutParams);
        }
    }

    private void handleVideoClick() {
        if (this.videoClickEnabled) {
            this.videoClickEnabled = false;
            new Handler().postDelayed(new Runnable() { // from class: com.outfit7.promo.news.ui.NewsPagerController.6
                @Override // java.lang.Runnable
                public void run() {
                    NewsPagerController.this.videoClickEnabled = true;
                }
            }, 300L);
        }
    }

    private StateListDrawable getStateListDrawable(Drawable checked, Drawable unchecked) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, checked);
        stateListDrawable.addState(new int[]{-16842912}, unchecked);
        return stateListDrawable;
    }
}
