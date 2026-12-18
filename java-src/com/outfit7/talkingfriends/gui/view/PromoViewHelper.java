package com.outfit7.talkingfriends.gui.view;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import com.outfit7.engine.animation.BitmapProxy;
import com.outfit7.funnetworks.ui.ViewHelper;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.talkingfriends.Analytics;
import com.outfit7.talkingfriends.DefaultViewHandler;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.animations.DefaultSpeechAnimation;
import com.outfit7.util.Util;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class PromoViewHelper extends ViewHelper {
    private static final String PROMO_PATH = "promo/";
    private static final String TAG = PromoViewHelper.class.getName();
    private TextView buttonPaid;
    private String freeBtnText;
    private boolean hasLaunchedAnything;
    private String iapID;
    private String[] imageIDs;
    private int[] imageMss;
    private int includeID;
    protected MainProxy main;
    private String paidMarketString;
    private String promoText;
    private String sashText;
    private boolean showFreeBtn = true;
    private DefaultViewHandler viewHandler = new DefaultViewHandler(this);

    public static void safedk_MainProxy_startActivity_9237e080b8d19a8b8bcd302d3a2d5c35(MainProxy p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/outfit7/talkingfriends/MainProxy;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public PromoViewHelper(MainProxy main, int includeID, String[] imageIDs, int[] imageMss, String promoText, String defaultPaidStoreUrl, String iapID, String sashText, String freeBtnText) {
        this.main = main;
        this.includeID = includeID;
        this.imageIDs = imageIDs;
        this.imageMss = imageMss;
        this.paidMarketString = defaultPaidStoreUrl;
        this.iapID = iapID;
        this.promoText = promoText;
        this.sashText = sashText;
        this.freeBtnText = freeBtnText;
    }

    private String getPaidMarketString() {
        return this.paidMarketString;
    }

    private void init() {
        String price;
        this.buttonPaid = (TextView) this.mainView.findViewById(R.id.promoPaidBtn);
        TextView promoTextView = (TextView) this.main.findViewById(R.id.promotextview);
        final AnimationDrawable animation = new AnimationDrawable();
        Map<String, BitmapDrawable> drs = new HashMap<>();
        for (int i = 0; i < this.imageIDs.length; i++) {
            if (!drs.containsKey(this.imageIDs[i])) {
                String filename = PROMO_PATH + this.imageIDs[i] + DefaultSpeechAnimation.DOT_JPG;
                BitmapProxy bmp = new BitmapProxy(filename);
                try {
                    Bitmap bm = bmp.loadBitmap(this.main);
                    drs.put(this.imageIDs[i], new BitmapDrawable(this.main.getResources(), bm));
                } catch (IOException e) {
                    com.outfit7.funnetworks.util.Logger.warning(TAG, "Cannot load bitmap from " + filename, (Throwable) e);
                }
            }
            animation.addFrame(drs.get(this.imageIDs[i]), this.imageMss[i]);
        }
        animation.setOneShot(false);
        ImageView imageAnim = (ImageView) this.main.findViewById(R.id.slide);
        imageAnim.setImageDrawable(animation);
        imageAnim.post(new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.PromoViewHelper.1
            @Override // java.lang.Runnable
            public void run() {
                animation.start();
            }
        });
        if ((getPaidMarketString() == null && this.iapID == null) || ((this.main.getPurchaseManager() != null && !this.main.getPurchaseManager().isBillingAvailable()) || this.main.getPurchaseManager() == null)) {
            this.buttonPaid.setVisibility(8);
        } else {
            this.buttonPaid.setVisibility(0);
        }
        if (this.buttonPaid.getVisibility() == 8) {
            this.buttonPaid.setVisibility(0);
        }
        ImageView tempView = (ImageView) this.mainView.findViewById(R.id.promoMenuButtonClose);
        ButtonOnActionTouchListener buttonListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.PromoViewHelper.2
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                PromoViewHelper.this.hideView();
            }
        };
        tempView.setOnTouchListener(buttonListener);
        ButtonOnActionTouchListener buttonListener2 = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.PromoViewHelper.3
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                PromoViewHelper.this.hasLaunchedAnything = true;
                PromoViewHelper.this.hideView();
                PromoViewHelper.this.launchBuy();
            }
        };
        this.buttonPaid.setOnTouchListener(buttonListener2);
        RotateAnimation ranim = (RotateAnimation) AnimationUtils.loadAnimation(this.main, R.anim.noads);
        ranim.setFillAfter(true);
        TextView noadsSashText = (TextView) this.main.findViewById(R.id.noadsSashText);
        if (this.sashText != null) {
            noadsSashText.setText(this.sashText);
        }
        noadsSashText.setAnimation(ranim);
        if (this.iapID != null && this.main.getPurchaseManager() != null && (price = this.main.getPurchaseManager().getPrice(this.iapID)) != null) {
            this.buttonPaid.setText(this.main.getString(R.string.promo_paid).replace("$0.99", price));
        }
        promoTextView.setText(this.promoText);
        Typeface extraBoldTypeface = Util.getFont(this.main.getString(R.string.info_web_screen_extra_bold_typeface), this.main.getAssets());
        Typeface semiBoldTypeface = Util.getFont(this.main.getString(R.string.info_web_screen_semi_bold_typeface), this.main.getAssets());
        if (extraBoldTypeface != null) {
            this.buttonPaid.setTypeface(extraBoldTypeface);
            promoTextView.setTypeface(semiBoldTypeface);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchBuy() {
        if (this.iapID == null) {
            safedk_MainProxy_startActivity_9237e080b8d19a8b8bcd302d3a2d5c35(this.main, new Intent("android.intent.action.VIEW", Uri.parse(getPaidMarketString())));
        } else {
            Dialog dialog = this.main.checkAndOpenDialog(-11);
            if (dialog == null) {
                Dialog dialog2 = this.main.checkAndOpenDialog(-14);
                if (dialog2 == null) {
                    this.main.getPurchaseManager().buy(this.iapID);
                    Analytics.logEvent("UpgradeStarted", new Object[0]);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        if (this.iapID == null) {
            this.main.finish();
        }
    }

    @Override // com.outfit7.funnetworks.ui.ViewHelper
    protected boolean showViewInternal() {
        this.viewHandler.showView();
        this.hasLaunchedAnything = false;
        ViewGroup container = (ViewGroup) this.main.findViewById(this.includeID);
        if (container.getChildCount() > 0) {
            return false;
        }
        this.mainView = this.main.getLayoutInflater().inflate(R.layout.promo, container);
        container.setVisibility(0);
        this.mainView.setVisibility(0);
        container.setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.PromoViewHelper.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        });
        init();
        return true;
    }

    @Override // com.outfit7.funnetworks.ui.ViewHelper
    protected boolean hideViewInternal() {
        this.viewHandler.hideView();
        ViewGroup container = (ViewGroup) this.main.findViewById(this.includeID);
        container.setOnTouchListener(null);
        container.setVisibility(8);
        if (container.getChildCount() > 0) {
            container.removeAllViews();
        }
        this.mainView.setVisibility(8);
        this.mainView = null;
        container.post(new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.PromoViewHelper.5
            @Override // java.lang.Runnable
            public void run() {
                PromoViewHelper.this.main.hasPromoLaunchedAnything(PromoViewHelper.this.hasLaunchedAnything);
            }
        });
        return true;
    }

    public PromoViewHelper setShowFreeBtn(boolean showFreeBtn, String sashText) {
        this.showFreeBtn = showFreeBtn;
        this.sashText = sashText;
        return this.main.getPromo();
    }
}
