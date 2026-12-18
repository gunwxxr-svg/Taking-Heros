package com.unity3d.ads.adunit;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class AdUnitRelativeLayout extends RelativeLayout {
    private int _maxEvents;
    private final ArrayList<AdUnitMotionEvent> _motionEvents;
    private boolean _shouldCapture;

    /* JADX WARN: Illegal instructions before constructor call */
    public AdUnitRelativeLayout(Context context) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;-><init>(Landroid/content/Context;)V");
    }

    public void clearCapture() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->clearCapture()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->clearCapture()V");
            safedk_AdUnitRelativeLayout_clearCapture_fb5ea280dbd1d44579ab9f5d39f9c837();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->clearCapture()V");
        }
    }

    public void endCapture() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->endCapture()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->endCapture()V");
            safedk_AdUnitRelativeLayout_endCapture_06fde5464ef839423f64782c6f0d3e73();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->endCapture()V");
        }
    }

    public int getCurrentEventCount() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->getCurrentEventCount()I");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->getCurrentEventCount()I");
        int iSafedk_AdUnitRelativeLayout_getCurrentEventCount_0c3c1217443ddba184e47bd922c5d6b8 = safedk_AdUnitRelativeLayout_getCurrentEventCount_0c3c1217443ddba184e47bd922c5d6b8();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->getCurrentEventCount()I");
        return iSafedk_AdUnitRelativeLayout_getCurrentEventCount_0c3c1217443ddba184e47bd922c5d6b8;
    }

    public SparseIntArray getEventCount(ArrayList<Integer> arrayList) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->getEventCount(Ljava/util/ArrayList;)Landroid/util/SparseIntArray;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (SparseIntArray) DexBridge.generateEmptyObject("Landroid/util/SparseIntArray;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->getEventCount(Ljava/util/ArrayList;)Landroid/util/SparseIntArray;");
        SparseIntArray sparseIntArraySafedk_AdUnitRelativeLayout_getEventCount_cca9f6f29ef390b19b10e80389d496dd = safedk_AdUnitRelativeLayout_getEventCount_cca9f6f29ef390b19b10e80389d496dd(arrayList);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->getEventCount(Ljava/util/ArrayList;)Landroid/util/SparseIntArray;");
        return sparseIntArraySafedk_AdUnitRelativeLayout_getEventCount_cca9f6f29ef390b19b10e80389d496dd;
    }

    public SparseArray<SparseArray<AdUnitMotionEvent>> getEvents(SparseArray<ArrayList<Integer>> sparseArray) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->getEvents(Landroid/util/SparseArray;)Landroid/util/SparseArray;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (SparseArray) DexBridge.generateEmptyObject("Landroid/util/SparseArray;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->getEvents(Landroid/util/SparseArray;)Landroid/util/SparseArray;");
        SparseArray<SparseArray<AdUnitMotionEvent>> sparseArraySafedk_AdUnitRelativeLayout_getEvents_f38b99b43a0f6f0bb2fe327c775788e7 = safedk_AdUnitRelativeLayout_getEvents_f38b99b43a0f6f0bb2fe327c775788e7(sparseArray);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->getEvents(Landroid/util/SparseArray;)Landroid/util/SparseArray;");
        return sparseArraySafedk_AdUnitRelativeLayout_getEvents_f38b99b43a0f6f0bb2fe327c775788e7;
    }

    public int getMaxEventCount() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->getMaxEventCount()I");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->getMaxEventCount()I");
        int iSafedk_AdUnitRelativeLayout_getMaxEventCount_5972ff88edd8f357faad702472a46f9b = safedk_AdUnitRelativeLayout_getMaxEventCount_5972ff88edd8f357faad702472a46f9b();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->getMaxEventCount()I");
        return iSafedk_AdUnitRelativeLayout_getMaxEventCount_5972ff88edd8f357faad702472a46f9b;
    }

    @Override // android.view.ViewGroup
    @TargetApi(14)
    public boolean onInterceptTouchEvent(MotionEvent e) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            super.onInterceptTouchEvent(e);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_AdUnitRelativeLayout_onInterceptTouchEvent_f2fbe07cba497155b73f86283d72fdcf = safedk_AdUnitRelativeLayout_onInterceptTouchEvent_f2fbe07cba497155b73f86283d72fdcf(e);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_AdUnitRelativeLayout_onInterceptTouchEvent_f2fbe07cba497155b73f86283d72fdcf;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void startCapture(int maxEvents) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->startCapture(I)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->startCapture(I)V");
            safedk_AdUnitRelativeLayout_startCapture_65a34760d9606c998c09e0eefc44f1e1(maxEvents);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;->startCapture(I)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AdUnitRelativeLayout(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.unity3d.ads|Lcom/unity3d/ads/adunit/AdUnitRelativeLayout;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this._motionEvents = new ArrayList<>();
        this._maxEvents = 10000;
        this._shouldCapture = false;
    }

    @TargetApi(14)
    public boolean safedk_AdUnitRelativeLayout_onInterceptTouchEvent_f2fbe07cba497155b73f86283d72fdcf(MotionEvent p0) {
        super.onInterceptTouchEvent(p0);
        if (this._shouldCapture && this._motionEvents.size() < this._maxEvents) {
            boolean isObscured = (p0.getFlags() & 1) != 0;
            synchronized (this._motionEvents) {
                this._motionEvents.add(new AdUnitMotionEvent(p0.getActionMasked(), isObscured, p0.getToolType(0), p0.getSource(), p0.getDeviceId(), p0.getX(0), p0.getY(0), p0.getEventTime(), p0.getPressure(0), p0.getSize(0)));
            }
            return false;
        }
        return false;
    }

    public void safedk_AdUnitRelativeLayout_startCapture_65a34760d9606c998c09e0eefc44f1e1(int p0) {
        this._maxEvents = p0;
        this._shouldCapture = true;
    }

    public void safedk_AdUnitRelativeLayout_endCapture_06fde5464ef839423f64782c6f0d3e73() {
        this._shouldCapture = false;
    }

    public void safedk_AdUnitRelativeLayout_clearCapture_fb5ea280dbd1d44579ab9f5d39f9c837() {
        synchronized (this._motionEvents) {
            this._motionEvents.clear();
        }
    }

    public int safedk_AdUnitRelativeLayout_getMaxEventCount_5972ff88edd8f357faad702472a46f9b() {
        return this._maxEvents;
    }

    public int safedk_AdUnitRelativeLayout_getCurrentEventCount_0c3c1217443ddba184e47bd922c5d6b8() {
        int size;
        synchronized (this._motionEvents) {
            size = this._motionEvents.size();
        }
        return size;
    }

    public SparseArray<SparseArray<AdUnitMotionEvent>> safedk_AdUnitRelativeLayout_getEvents_f38b99b43a0f6f0bb2fe327c775788e7(SparseArray<ArrayList<Integer>> requestedInfos) {
        SparseIntArray countTable = new SparseIntArray();
        SparseArray<SparseArray<AdUnitMotionEvent>> returnData = new SparseArray<>();
        synchronized (this._motionEvents) {
            for (AdUnitMotionEvent currentEvent : this._motionEvents) {
                ArrayList<Integer> currentRequestedInfos = requestedInfos.get(currentEvent.getAction());
                if (currentRequestedInfos != null) {
                    int currentRequestedInfoIndex = currentRequestedInfos.get(0).intValue();
                    if (countTable.get(currentEvent.getAction(), 0) == currentRequestedInfoIndex) {
                        if (returnData.get(currentEvent.getAction()) == null) {
                            returnData.put(currentEvent.getAction(), new SparseArray<>());
                        }
                        returnData.get(currentEvent.getAction()).put(currentRequestedInfoIndex, currentEvent);
                        currentRequestedInfos.remove(0);
                    }
                    countTable.put(currentEvent.getAction(), countTable.get(currentEvent.getAction()) + 1);
                }
            }
        }
        return returnData;
    }

    public SparseIntArray safedk_AdUnitRelativeLayout_getEventCount_cca9f6f29ef390b19b10e80389d496dd(ArrayList<Integer> eventTypes) {
        SparseIntArray returnArray = new SparseIntArray();
        synchronized (this._motionEvents) {
            for (AdUnitMotionEvent currentEvent : this._motionEvents) {
                for (Integer currentType : eventTypes) {
                    if (currentEvent.getAction() == currentType.intValue()) {
                        returnArray.put(currentType.intValue(), returnArray.get(currentType.intValue(), 0) + 1);
                        break;
                    }
                }
            }
        }
        return returnArray;
    }
}
