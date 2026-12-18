package com.outfit7.talkingfriends.event;

import android.content.Intent;
import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityResult {
    private Intent data;
    private int requestCode;
    private int resultCode;

    public ActivityResult() {
    }

    public ActivityResult(int requestCode, int resultCode, Intent data) {
        this.requestCode = requestCode;
        this.resultCode = resultCode;
        this.data = data;
    }

    public int getRequestCode() {
        return this.requestCode;
    }

    public void setRequestCode(int requestCode) {
        this.requestCode = requestCode;
    }

    public int getResultCode() {
        return this.resultCode;
    }

    public void setResultCode(int resultCode) {
        this.resultCode = resultCode;
    }

    public Intent getData() {
        return this.data;
    }

    public void setData(Intent data) {
        this.data = data;
    }

    public String toString() {
        return "ActivityResult [requestCode=" + this.requestCode + ", resultCode=" + this.resultCode + ", data=" + this.data + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
