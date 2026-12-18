package com.outfit7.funnetworks.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Util;

/* JADX INFO: loaded from: classes3.dex */
public class UpdateAppView extends RelativeLayout {
    private ImageView backgroundImage;
    private ImageView closeButton;
    private Context context;
    private ImageView icon;
    private View innerLayout;
    private TextView textNewUpdateAvailable;
    private TextView textUpdateNow;

    public UpdateAppView(Context context) {
        super(context);
        this.context = context;
    }

    public UpdateAppView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.context = context;
    }

    public UpdateAppView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.context = context;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        init();
    }

    private void init() {
        this.textNewUpdateAvailable = (TextView) findViewById(R.id.update_app_text_new_update_available);
        this.textUpdateNow = (TextView) findViewById(R.id.update_app_text_update_now);
        this.backgroundImage = (ImageView) findViewById(R.id.update_app_background);
        this.icon = (ImageView) findViewById(R.id.update_app_icon);
        this.innerLayout = findViewById(R.id.update_app_inner_layout);
        this.closeButton = (ImageView) findViewById(R.id.update_app_close_button);
        if (!shouldShowCustomBanner()) {
            this.textNewUpdateAvailable.setText(getResources().getString(R.string.app_update_dialog_title));
            this.textUpdateNow.setText(getResources().getString(R.string.app_update_dialog_button));
            this.icon.setImageResource(R.mipmap.icon);
            this.icon.setVisibility(0);
        }
        Typeface extraBoldTypeface = Util.loadCustomFont(getContext().getString(R.string.info_web_screen_extra_bold_typeface), getContext().getAssets());
        Typeface semiBoldTypeface = Util.loadCustomFont(getContext().getString(R.string.info_web_screen_semi_bold_typeface), getContext().getAssets());
        if (extraBoldTypeface != null) {
            this.textUpdateNow.setText(this.textUpdateNow.getText().toString().toUpperCase());
            this.textUpdateNow.setTypeface(extraBoldTypeface);
            this.textNewUpdateAvailable.setTypeface(semiBoldTypeface);
            this.icon.setVisibility(8);
        }
    }

    public void destroyView() {
        this.backgroundImage.setImageDrawable(null);
        this.innerLayout.setBackgroundDrawable(null);
        this.icon.setImageDrawable(null);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        this.innerLayout.setOnClickListener(l);
    }

    private boolean shouldShowCustomBanner() {
        if (TextUtils.isEmpty(GridManager.getUpdateTitle(this.context)) || TextUtils.isEmpty(GridManager.getUpdateIcon(this.context))) {
            return false;
        }
        int iconId = getResources().getIdentifier(GridManager.getUpdateIcon(this.context), "mipmap", getContext().getPackageName());
        if (iconId == 0) {
            this.icon.setVisibility(8);
        } else {
            this.icon.setImageDrawable(getResources().getDrawable(iconId));
            this.icon.setVisibility(0);
        }
        getTextNewUpdateAvailable().setText(GridManager.getUpdateTitle(this.context));
        if (!TextUtils.isEmpty(GridManager.getUpdateAction(this.context))) {
            getTextUpdateNow().setText(GridManager.getUpdateAction(this.context));
            getTextUpdateNow().setVisibility(0);
        } else {
            getTextUpdateNow().setVisibility(8);
        }
        return true;
    }

    public TextView getTextUpdateNow() {
        return this.textUpdateNow;
    }

    public void setTextUpdateNow(String textUpdateNow) {
        this.textUpdateNow.setText(textUpdateNow);
    }

    public void setTextUpdateNow(int textUpdateNowRID) {
        this.textUpdateNow.setText(textUpdateNowRID);
    }

    public TextView getTextNewUpdateAvailable() {
        return this.textNewUpdateAvailable;
    }

    public void setTextNewUpdateAvailable(String textNewUpdateAvailable) {
        this.textNewUpdateAvailable.setText(textNewUpdateAvailable);
    }

    public void setTextNewUpdateAvailable(int textNewUpdateAvailableRID) {
        this.textNewUpdateAvailable.setText(textNewUpdateAvailableRID);
    }

    public ImageView getBackgroundImage() {
        return this.backgroundImage;
    }

    public void setBackgroundImage(Bitmap background) {
        this.backgroundImage.setImageBitmap(background);
        this.innerLayout.setBackgroundDrawable(new BitmapDrawable(background));
    }

    public void setBackgroundImage(int backgroundRID) {
        this.backgroundImage.setImageResource(backgroundRID);
        this.innerLayout.setBackgroundResource(backgroundRID);
    }

    public ImageView getIcon() {
        return this.icon;
    }

    public void setIcon(ImageView icon) {
        this.icon = icon;
    }

    public View getInnerLayout() {
        return this.innerLayout;
    }

    public void setInnerLayout(View innerLayout) {
        this.innerLayout = innerLayout;
    }

    public ImageView getCloseButton() {
        return this.closeButton;
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        if (visibility == 8 && GridManager.isPrivacyUpdate(getContext())) {
            GridManager.getUpdateUrl(getContext(), true);
        }
    }

    @Override // android.view.View
    public boolean postDelayed(Runnable action, long delayMillis) {
        if (GridManager.isPrivacyUpdate(getContext())) {
            delayMillis = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        }
        return super.postDelayed(action, delayMillis);
    }
}
