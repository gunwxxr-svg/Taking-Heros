package com.outfit7.talkingfriends.gui.view.sharinglist;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.outfit7.talkingfriends.R;

/* JADX INFO: loaded from: classes3.dex */
public class SharingListView extends RelativeLayout {
    private View buttonClose;
    private LinearLayout buttonsListView;
    private View sharingListMainView;
    private ScrollView sharingListScrollView;
    private SharingListStatusView statusView;

    public SharingListView(Context context) {
        super(context);
    }

    public SharingListView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public SharingListView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.statusView = (SharingListStatusView) findViewById(R.id.sharingListStatusViewInclude);
        this.sharingListMainView = findViewById(R.id.sharingListMainView);
        this.buttonsListView = (LinearLayout) findViewById(R.id.sharingListButtonsList);
        this.sharingListScrollView = (ScrollView) findViewById(R.id.sharingListScrollView);
        this.buttonClose = findViewById(R.id.sharingListButtonClose);
        init();
    }

    private void init() {
        setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.sharinglist.SharingListView.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        });
    }

    public SharingListStatusView getStatusView() {
        return this.statusView;
    }

    public View getSharingListMainView() {
        return this.sharingListMainView;
    }

    public LinearLayout getButtonsListView() {
        return this.buttonsListView;
    }

    public ScrollView getSharingListScrollView() {
        return this.sharingListScrollView;
    }

    public View getButtonClose() {
        return this.buttonClose;
    }
}
