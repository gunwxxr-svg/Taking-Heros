package com.outfit7.talkingfriends;

import android.content.Context;
import android.content.res.TypedArray;
import android.preference.DialogPreference;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TimePicker;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes4.dex */
public class TimePreference extends DialogPreference {
    private Calendar calendar;
    private OnDialogClosedInterface onDialogClosedInterface;
    private TimePicker picker;

    public interface OnDialogClosedInterface {
        void onDialogClosed(boolean z);
    }

    public static Calendar getDefaultTime() {
        Calendar defCalendar = new GregorianCalendar();
        defCalendar.set(11, 19);
        defCalendar.set(12, 0);
        defCalendar.set(13, 0);
        return defCalendar;
    }

    public TimePreference(Context ctxt) {
        this(ctxt, null);
    }

    public TimePreference(Context ctxt, AttributeSet attrs) {
        this(ctxt, attrs, 0);
    }

    public TimePreference(Context ctxt, AttributeSet attrs, int defStyle) {
        super(ctxt, attrs, defStyle);
        this.picker = null;
        setPositiveButtonText(R.string.ok);
        setNegativeButtonText(R.string.cancel);
        this.calendar = new GregorianCalendar();
        this.calendar.setTimeInMillis(getDefaultTime().getTimeInMillis());
    }

    @Override // android.preference.DialogPreference
    protected View onCreateDialogView() {
        this.picker = new TimePicker(getContext());
        this.picker.setIs24HourView(Boolean.valueOf(DateFormat.is24HourFormat(getContext())));
        return this.picker;
    }

    @Override // android.preference.DialogPreference
    protected void onBindDialogView(View v) {
        super.onBindDialogView(v);
        this.picker.setCurrentHour(Integer.valueOf(this.calendar.get(11)));
        this.picker.setCurrentMinute(Integer.valueOf(this.calendar.get(12)));
    }

    @Override // android.preference.DialogPreference
    protected void onDialogClosed(boolean positiveResult) {
        super.onDialogClosed(positiveResult);
        if (positiveResult) {
            this.picker.clearFocus();
            this.calendar.set(11, this.picker.getCurrentHour().intValue());
            this.calendar.set(12, this.picker.getCurrentMinute().intValue());
            setSummary(getSummary());
            if (callChangeListener(Long.valueOf(this.calendar.getTimeInMillis()))) {
                persistLong(this.calendar.getTimeInMillis());
                notifyChanged();
            }
        }
        if (this.onDialogClosedInterface != null) {
            this.onDialogClosedInterface.onDialogClosed(positiveResult);
        }
    }

    @Override // android.preference.Preference
    protected Object onGetDefaultValue(TypedArray a, int index) {
        return a.getString(index);
    }

    @Override // android.preference.Preference
    protected void onSetInitialValue(boolean restoreValue, Object defaultValue) {
        if (restoreValue) {
            if (defaultValue == null) {
                this.calendar.setTimeInMillis(getPersistedLong(getDefaultTime().getTimeInMillis()));
            } else {
                this.calendar.setTimeInMillis(getPersistedLong(((Long) defaultValue).longValue()));
            }
        } else if (defaultValue == null) {
            this.calendar.setTimeInMillis(getDefaultTime().getTimeInMillis());
        } else {
            this.calendar.setTimeInMillis(((Long) defaultValue).longValue());
        }
        setSummary(getSummary());
    }

    @Override // android.preference.Preference
    public CharSequence getSummary() {
        if (this.calendar == null) {
            return null;
        }
        return DateFormat.getTimeFormat(getContext()).format(new Date(this.calendar.getTimeInMillis()));
    }

    public void setOnDialogClosed(OnDialogClosedInterface onDialogClosedInterface) {
        this.onDialogClosedInterface = onDialogClosedInterface;
    }
}
