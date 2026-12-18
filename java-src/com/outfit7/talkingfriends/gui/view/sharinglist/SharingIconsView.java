package com.outfit7.talkingfriends.gui.view.sharinglist;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.ui.state.UiStateManager;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
public class SharingIconsView extends GridView {
    private ArrayAdapter<SharingAppItem> adapter;
    private LinkedList<SharingAppItem> appItems;

    public SharingIconsView(Context context) {
        super(context);
    }

    public SharingIconsView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public SharingIconsView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            init(new UiStateManager());
        }
    }

    public void init(final UiStateManager stateManager) {
        Preconditions.checkNotNull(stateManager);
        this.adapter = new ArrayAdapter<SharingAppItem>(getContext(), 0) { // from class: com.outfit7.talkingfriends.gui.view.sharinglist.SharingIconsView.1
            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int position, View convertView, ViewGroup parent) {
                SharingIconsItemView iconsItemView;
                if (convertView == null) {
                    iconsItemView = (SharingIconsItemView) View.inflate(getContext(), R.layout.sharing_icons_item, null);
                } else {
                    iconsItemView = (SharingIconsItemView) convertView;
                }
                iconsItemView.updateView(getItem(position));
                return iconsItemView;
            }
        };
        setAdapter((ListAdapter) this.adapter);
        setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.outfit7.talkingfriends.gui.view.sharinglist.SharingIconsView.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                SharingAppItem appItem = (SharingAppItem) SharingIconsView.this.adapter.getItem(position);
                stateManager.fireAction(appItem.getAppUiAction(), appItem);
            }
        });
    }

    public void setAppItems(LinkedList<SharingAppItem> appItems) {
        this.appItems = appItems;
        this.adapter.setNotifyOnChange(false);
        this.adapter.clear();
        for (SharingAppItem sharingAppItem : appItems) {
            this.adapter.add(sharingAppItem);
        }
        this.adapter.notifyDataSetChanged();
    }

    public LinkedList<SharingAppItem> getAppItems() {
        return this.appItems;
    }

    public void destroyView() {
        this.adapter = null;
        this.appItems = null;
        setAdapter((ListAdapter) null);
        setOnItemClickListener(null);
    }
}
