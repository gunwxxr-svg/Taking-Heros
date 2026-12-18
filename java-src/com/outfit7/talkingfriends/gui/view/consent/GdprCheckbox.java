package com.outfit7.talkingfriends.gui.view.consent;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresApi;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.outfit7.funnetworks.consent.GameEngineConsentDto;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.R;

/* JADX INFO: loaded from: classes.dex */
public class GdprCheckbox extends LinearLayout implements View.OnClickListener {
    private String consentId;
    private GdprCheckboxCallback mCallback;
    private boolean mCheckboxChecked;
    private String mCheckboxTitle;
    private ImageButton mChkBox;
    private TextView mTextBox;

    /* JADX INFO: loaded from: classes2.dex */
    public interface GdprCheckboxCallback {
        void onCheckedChanged(boolean z);
    }

    public GdprCheckbox(Context context) {
        super(context);
        initControl(context);
    }

    public GdprCheckbox(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        TypedArray arr = context.obtainStyledAttributes(attrs, R.styleable.GdprCheckbox);
        this.mCheckboxTitle = arr.getString(R.styleable.GdprCheckbox_checkboxTitle);
        this.mCheckboxChecked = arr.getBoolean(R.styleable.GdprCheckbox_checkboxChecked, false);
        arr.recycle();
        initControl(context);
    }

    public GdprCheckbox(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        TypedArray arr = context.obtainStyledAttributes(attrs, R.styleable.GdprCheckbox);
        this.mCheckboxTitle = arr.getString(R.styleable.GdprCheckbox_checkboxTitle);
        this.mCheckboxChecked = arr.getBoolean(R.styleable.GdprCheckbox_checkboxChecked, false);
        arr.recycle();
        initControl(context);
    }

    @RequiresApi(api = 21)
    public GdprCheckbox(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        TypedArray arr = context.obtainStyledAttributes(attrs, R.styleable.GdprCheckbox);
        this.mCheckboxTitle = arr.getString(R.styleable.GdprCheckbox_checkboxTitle);
        this.mCheckboxChecked = arr.getBoolean(R.styleable.GdprCheckbox_checkboxChecked, false);
        arr.recycle();
        initControl(context);
    }

    private void initControl(Context context) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService("layout_inflater");
        inflater.inflate(R.layout.gdpr_checkbox, this);
        this.mChkBox = (ImageButton) findViewById(R.id.chkBox);
        this.mChkBox.setOnClickListener(this);
        Typeface semiBoldTypeface = Util.loadCustomFont(getContext().getString(R.string.info_web_screen_semi_bold_typeface), getContext().getAssets());
        this.mTextBox = (TextView) findViewById(R.id.textBox);
        this.mTextBox.setTypeface(semiBoldTypeface);
        setOnClickListener(this);
    }

    public void setSettingsCallback(GdprCheckboxCallback callback) {
        this.mCallback = callback;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v.getId() == getId() || this.mChkBox.getId() == v.getId()) {
            toggleOptionChecked();
        }
    }

    private void toggleOptionChecked() {
        if (isOptionChecked()) {
            setOptionUnchecked();
            if (this.mCallback != null) {
                this.mCallback.onCheckedChanged(false);
                return;
            }
            return;
        }
        setOptionChecked();
        if (this.mCallback != null) {
            this.mCallback.onCheckedChanged(true);
        }
    }

    public boolean isOptionChecked() {
        return this.mCheckboxChecked;
    }

    public void setOptionChecked() {
        this.mCheckboxChecked = true;
        this.mChkBox.setImageResource(R.drawable.consent_checkmark);
        this.mChkBox.setColorFilter(getContext().getResources().getColor(R.color.custom_text_color));
    }

    public void setOptionUnchecked() {
        this.mCheckboxChecked = false;
        this.mChkBox.setImageResource(android.R.color.transparent);
    }

    public void setTitleText(String text) {
        this.mCheckboxTitle = text;
        this.mTextBox.setText(text);
    }

    public void setTextSize(int size) {
        this.mTextBox.setTextSize(size);
    }

    public void setTextColor(int color) {
        this.mTextBox.setTextColor(color);
    }

    public void setConsentId(String consentId) {
        this.consentId = consentId;
    }

    public GameEngineConsentDto getJsonObjectForCheckbox() {
        return new GameEngineConsentDto(this.consentId, this.mCheckboxTitle, this.mCheckboxChecked);
    }
}
