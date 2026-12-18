package com.outfit7.talkingfriends.gui.view.sharinglist;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.outfit7.talkingfriends.R;

/* JADX INFO: loaded from: classes4.dex */
public class SharingIconsItemView extends LinearLayout {
    private SharingAppItem appItem;
    private ImageView itemIcon;
    private TextView itemTextView;

    public SharingIconsItemView(Context context) {
        super(context);
    }

    public SharingIconsItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        init();
    }

    private void init() {
        this.itemTextView = (TextView) findViewById(R.id.sharingIconsItemTextView);
        this.itemIcon = (ImageView) findViewById(R.id.sharingIconsItemIcon);
    }

    public boolean updateView(SharingAppItem appItem) {
        if (this.appItem == appItem) {
            return false;
        }
        this.appItem = appItem;
        if (appItem.getAppIcon() != null) {
            setItemIcon(appItem.getAppIcon());
        } else {
            setItemIcon(appItem.getAppIconRID());
        }
        setItemText(appItem.getAppTitle());
        return true;
    }

    public void setItemText(String text) {
        this.itemTextView.setText(text);
    }

    public void setItemText(int stringRID) {
        this.itemTextView.setText(stringRID);
    }

    public void setItemIcon(int iconRID) {
        this.itemIcon.setImageResource(iconRID);
    }

    public void setItemIcon(Drawable icon) {
        this.itemIcon.setImageDrawable(icon);
    }
}
