package com.outfit7.talkingfriends.gui;

import android.R;
import android.content.Context;
import android.preference.CheckBoxPreference;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class LongTitleCheckBoxPreference extends CheckBoxPreference {
    public LongTitleCheckBoxPreference(Context ctx, AttributeSet attrs, int defStyle) {
        super(ctx, attrs, defStyle);
    }

    public LongTitleCheckBoxPreference(Context ctx, AttributeSet attrs) {
        super(ctx, attrs);
    }

    public LongTitleCheckBoxPreference(Context context) {
        super(context);
    }

    @Override // android.preference.CheckBoxPreference, android.preference.Preference
    protected void onBindView(View view) {
        super.onBindView(view);
        TextView title = (TextView) view.findViewById(R.id.title);
        title.setSingleLine(false);
        title.setMaxLines(3);
    }
}
