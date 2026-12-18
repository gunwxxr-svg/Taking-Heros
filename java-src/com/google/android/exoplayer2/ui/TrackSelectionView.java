package com.google.android.exoplayer2.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.support.annotation.AttrRes;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.util.Assertions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class TrackSelectionView extends LinearLayout {
    private boolean allowAdaptiveSelections;
    private final ComponentListener componentListener;
    private final CheckedTextView defaultView;
    private final CheckedTextView disableView;
    private final LayoutInflater inflater;
    private boolean isDisabled;

    @Nullable
    private DefaultTrackSelector.SelectionOverride override;
    private int rendererIndex;
    private final int selectableItemBackgroundResourceId;
    private TrackGroupArray trackGroups;
    private TrackNameProvider trackNameProvider;
    private DefaultTrackSelector trackSelector;
    private CheckedTextView[][] trackViews;

    /* JADX WARN: Illegal instructions before constructor call */
    public TrackSelectionView(Context context) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TrackSelectionView(Context context, @Nullable AttributeSet attrs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TrackSelectionView(Context context, @Nullable AttributeSet attrs, @AttrRes int defStyleAttr) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    static /* synthetic */ void access$000(TrackSelectionView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;->access$000(Lcom/google/android/exoplayer2/ui/TrackSelectionView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/TrackSelectionView;->access$000(Lcom/google/android/exoplayer2/ui/TrackSelectionView;)V");
            x0.applySelection();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;->access$000(Lcom/google/android/exoplayer2/ui/TrackSelectionView;)V");
        }
    }

    static /* synthetic */ void access$200(TrackSelectionView x0, View x1) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;->access$200(Lcom/google/android/exoplayer2/ui/TrackSelectionView;Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/TrackSelectionView;->access$200(Lcom/google/android/exoplayer2/ui/TrackSelectionView;Landroid/view/View;)V");
            x0.onClick(x1);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;->access$200(Lcom/google/android/exoplayer2/ui/TrackSelectionView;Landroid/view/View;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applySelection() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;->applySelection()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/TrackSelectionView;->applySelection()V");
            safedk_TrackSelectionView_applySelection_8c6849d8247bdaf7e3c412edded1543e();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;->applySelection()V");
        }
    }

    public static Pair<AlertDialog, TrackSelectionView> getDialog(Activity activity, CharSequence title, DefaultTrackSelector trackSelector, int rendererIndex) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;->getDialog(Landroid/app/Activity;Ljava/lang/CharSequence;Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;I)Landroid/util/Pair;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (Pair) DexBridge.generateEmptyObject("Landroid/util/Pair;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/TrackSelectionView;->getDialog(Landroid/app/Activity;Ljava/lang/CharSequence;Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;I)Landroid/util/Pair;");
        Pair<AlertDialog, TrackSelectionView> pairSafedk_TrackSelectionView_getDialog_6fd79a25c67f6c966f04e77b83534d20 = safedk_TrackSelectionView_getDialog_6fd79a25c67f6c966f04e77b83534d20(activity, title, trackSelector, rendererIndex);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;->getDialog(Landroid/app/Activity;Ljava/lang/CharSequence;Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;I)Landroid/util/Pair;");
        return pairSafedk_TrackSelectionView_getDialog_6fd79a25c67f6c966f04e77b83534d20;
    }

    private static int[] getTracksAdding(int[] tracks, int addedTrack) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;->getTracksAdding([II)[I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (int[]) DexBridge.generateEmptyObject("[I");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/TrackSelectionView;->getTracksAdding([II)[I");
        int[] iArrSafedk_TrackSelectionView_getTracksAdding_f70882133945ccf291dee6b4b7b793fd = safedk_TrackSelectionView_getTracksAdding_f70882133945ccf291dee6b4b7b793fd(tracks, addedTrack);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;->getTracksAdding([II)[I");
        return iArrSafedk_TrackSelectionView_getTracksAdding_f70882133945ccf291dee6b4b7b793fd;
    }

    private static int[] getTracksRemoving(int[] tracks, int removedTrack) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;->getTracksRemoving([II)[I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (int[]) DexBridge.generateEmptyObject("[I");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/TrackSelectionView;->getTracksRemoving([II)[I");
        int[] iArrSafedk_TrackSelectionView_getTracksRemoving_62bb0b16e6dfab919aa8c4da71575c0f = safedk_TrackSelectionView_getTracksRemoving_62bb0b16e6dfab919aa8c4da71575c0f(tracks, removedTrack);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;->getTracksRemoving([II)[I");
        return iArrSafedk_TrackSelectionView_getTracksRemoving_62bb0b16e6dfab919aa8c4da71575c0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClick(View view) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;->onClick(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/TrackSelectionView;->onClick(Landroid/view/View;)V");
            safedk_TrackSelectionView_onClick_5e1be3fedc1cf680ba74a489d6e8ed6d(view);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;->onClick(Landroid/view/View;)V");
        }
    }

    private void onDefaultViewClicked() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;->onDefaultViewClicked()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/TrackSelectionView;->onDefaultViewClicked()V");
            safedk_TrackSelectionView_onDefaultViewClicked_6906397321a113933176c8e16b5bae12();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;->onDefaultViewClicked()V");
        }
    }

    private void onDisableViewClicked() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;->onDisableViewClicked()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/TrackSelectionView;->onDisableViewClicked()V");
            safedk_TrackSelectionView_onDisableViewClicked_7116477d841c3a6989c7dcdcba0e616c();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;->onDisableViewClicked()V");
        }
    }

    private void onTrackViewClicked(View view) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;->onTrackViewClicked(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/TrackSelectionView;->onTrackViewClicked(Landroid/view/View;)V");
            safedk_TrackSelectionView_onTrackViewClicked_65ad41adb23d8f7081c486adeb67af69(view);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;->onTrackViewClicked(Landroid/view/View;)V");
        }
    }

    private void updateViewStates() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;->updateViewStates()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/TrackSelectionView;->updateViewStates()V");
            safedk_TrackSelectionView_updateViewStates_1a25885a40180b0e733b0967fdc7c69e();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;->updateViewStates()V");
        }
    }

    private void updateViews() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;->updateViews()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/TrackSelectionView;->updateViews()V");
            safedk_TrackSelectionView_updateViews_cb77037c256e5a954ad9c6d545ac9e39();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;->updateViews()V");
        }
    }

    public void init(DefaultTrackSelector trackSelector, int rendererIndex) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;->init(Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/TrackSelectionView;->init(Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;I)V");
            safedk_TrackSelectionView_init_07eeeac1e3432b1f6ee2953bae70c134(trackSelector, rendererIndex);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;->init(Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;I)V");
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setAllowAdaptiveSelections(boolean allowAdaptiveSelections) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;->setAllowAdaptiveSelections(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/TrackSelectionView;->setAllowAdaptiveSelections(Z)V");
            safedk_TrackSelectionView_setAllowAdaptiveSelections_ed7f0178ddf494f5f2e50cf81d6dd3eb(allowAdaptiveSelections);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;->setAllowAdaptiveSelections(Z)V");
        }
    }

    public void setShowDisableOption(boolean showDisableOption) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;->setShowDisableOption(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/TrackSelectionView;->setShowDisableOption(Z)V");
            safedk_TrackSelectionView_setShowDisableOption_12da2479db6ac2a0e154b0e6fac31a25(showDisableOption);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;->setShowDisableOption(Z)V");
        }
    }

    public void setTrackNameProvider(TrackNameProvider trackNameProvider) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;->setTrackNameProvider(Lcom/google/android/exoplayer2/ui/TrackNameProvider;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/TrackSelectionView;->setTrackNameProvider(Lcom/google/android/exoplayer2/ui/TrackNameProvider;)V");
            safedk_TrackSelectionView_setTrackNameProvider_32cc137c084ba7b25a7255615aa2bdb5(trackNameProvider);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/TrackSelectionView;->setTrackNameProvider(Lcom/google/android/exoplayer2/ui/TrackNameProvider;)V");
        }
    }

    public static Pair<AlertDialog, TrackSelectionView> safedk_TrackSelectionView_getDialog_6fd79a25c67f6c966f04e77b83534d20(Activity p0, CharSequence p1, DefaultTrackSelector p2, int p3) {
        AlertDialog.Builder builder = new AlertDialog.Builder(p0);
        LayoutInflater dialogInflater = LayoutInflater.from(builder.getContext());
        View dialogView = dialogInflater.inflate(R.layout.exo_track_selection_dialog, (ViewGroup) null);
        TrackSelectionView selectionView = (TrackSelectionView) dialogView.findViewById(R.id.exo_track_selection_view);
        selectionView.init(p2, p3);
        DialogInterface.OnClickListener okClickListener = new DialogInterface.OnClickListener() { // from class: com.google.android.exoplayer2.ui.TrackSelectionView.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                TrackSelectionView.access$000(TrackSelectionView.this);
            }
        };
        AlertDialog dialog = builder.setTitle(p1).setView(dialogView).setPositiveButton(android.R.string.ok, okClickListener).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null).create();
        return Pair.create(dialog, selectionView);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private TrackSelectionView(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ui/TrackSelectionView;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private TrackSelectionView(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ui/TrackSelectionView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TrackSelectionView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/TrackSelectionView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ui/TrackSelectionView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        TypedArray attributeArray = p1.getTheme().obtainStyledAttributes(new int[]{android.R.attr.selectableItemBackground});
        this.selectableItemBackgroundResourceId = attributeArray.getResourceId(0, 0);
        attributeArray.recycle();
        this.inflater = LayoutInflater.from(p1);
        this.componentListener = new ComponentListener();
        this.trackNameProvider = new DefaultTrackNameProvider(getResources());
        this.disableView = (CheckedTextView) this.inflater.inflate(android.R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.disableView.setBackgroundResource(this.selectableItemBackgroundResourceId);
        this.disableView.setText(R.string.exo_track_selection_none);
        this.disableView.setEnabled(false);
        this.disableView.setFocusable(true);
        this.disableView.setOnClickListener(this.componentListener);
        this.disableView.setVisibility(8);
        CheckedTextView checkedTextView = this.disableView;
        if (checkedTextView != null) {
            addView(checkedTextView);
        }
        View viewInflate = this.inflater.inflate(R.layout.exo_list_divider, (ViewGroup) this, false);
        if (viewInflate != null) {
            addView(viewInflate);
        }
        this.defaultView = (CheckedTextView) this.inflater.inflate(android.R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.defaultView.setBackgroundResource(this.selectableItemBackgroundResourceId);
        this.defaultView.setText(R.string.exo_track_selection_auto);
        this.defaultView.setEnabled(false);
        this.defaultView.setFocusable(true);
        this.defaultView.setOnClickListener(this.componentListener);
        CheckedTextView checkedTextView2 = this.defaultView;
        if (checkedTextView2 != null) {
            addView(checkedTextView2);
        }
    }

    public void safedk_TrackSelectionView_setAllowAdaptiveSelections_ed7f0178ddf494f5f2e50cf81d6dd3eb(boolean p0) {
        if (this.allowAdaptiveSelections != p0) {
            this.allowAdaptiveSelections = p0;
            updateViews();
        }
    }

    public void safedk_TrackSelectionView_setShowDisableOption_12da2479db6ac2a0e154b0e6fac31a25(boolean p0) {
        this.disableView.setVisibility(p0 ? 0 : 8);
    }

    public void safedk_TrackSelectionView_setTrackNameProvider_32cc137c084ba7b25a7255615aa2bdb5(TrackNameProvider p0) {
        this.trackNameProvider = (TrackNameProvider) Assertions.checkNotNull(p0);
        updateViews();
    }

    public void safedk_TrackSelectionView_init_07eeeac1e3432b1f6ee2953bae70c134(DefaultTrackSelector p0, int p1) {
        this.trackSelector = p0;
        this.rendererIndex = p1;
        updateViews();
    }

    private void safedk_TrackSelectionView_updateViews_cb77037c256e5a954ad9c6d545ac9e39() {
        View viewInflate;
        for (int i = getChildCount() - 1; i >= 3; i--) {
            removeViewAt(i);
        }
        MappingTrackSelector.MappedTrackInfo trackInfo = this.trackSelector == null ? null : this.trackSelector.getCurrentMappedTrackInfo();
        if (this.trackSelector == null || trackInfo == null) {
            this.disableView.setEnabled(false);
            this.defaultView.setEnabled(false);
            return;
        }
        this.disableView.setEnabled(true);
        this.defaultView.setEnabled(true);
        this.trackGroups = trackInfo.getTrackGroups(this.rendererIndex);
        DefaultTrackSelector.Parameters parameters = this.trackSelector.getParameters();
        this.isDisabled = parameters.getRendererDisabled(this.rendererIndex);
        this.override = parameters.getSelectionOverride(this.rendererIndex, this.trackGroups);
        this.trackViews = new CheckedTextView[this.trackGroups.length][];
        for (int groupIndex = 0; groupIndex < this.trackGroups.length; groupIndex++) {
            TrackGroup group = this.trackGroups.get(groupIndex);
            boolean enableAdaptiveSelections = this.allowAdaptiveSelections && this.trackGroups.get(groupIndex).length > 1 && trackInfo.getAdaptiveSupport(this.rendererIndex, groupIndex, false) != 0;
            this.trackViews[groupIndex] = new CheckedTextView[group.length];
            for (int trackIndex = 0; trackIndex < group.length; trackIndex++) {
                if (trackIndex == 0 && (viewInflate = this.inflater.inflate(R.layout.exo_list_divider, (ViewGroup) this, false)) != null) {
                    addView(viewInflate);
                }
                int trackViewLayoutId = enableAdaptiveSelections ? android.R.layout.simple_list_item_multiple_choice : android.R.layout.simple_list_item_single_choice;
                CheckedTextView trackView = (CheckedTextView) this.inflater.inflate(trackViewLayoutId, (ViewGroup) this, false);
                trackView.setBackgroundResource(this.selectableItemBackgroundResourceId);
                trackView.setText(this.trackNameProvider.getTrackName(group.getFormat(trackIndex)));
                if (trackInfo.getTrackSupport(this.rendererIndex, groupIndex, trackIndex) == 4) {
                    trackView.setFocusable(true);
                    trackView.setTag(Pair.create(Integer.valueOf(groupIndex), Integer.valueOf(trackIndex)));
                    trackView.setOnClickListener(this.componentListener);
                } else {
                    trackView.setFocusable(false);
                    trackView.setEnabled(false);
                }
                this.trackViews[groupIndex][trackIndex] = trackView;
                if (trackView != null) {
                    addView(trackView);
                }
            }
        }
        updateViewStates();
    }

    private void safedk_TrackSelectionView_updateViewStates_1a25885a40180b0e733b0967fdc7c69e() {
        this.disableView.setChecked(this.isDisabled);
        this.defaultView.setChecked(!this.isDisabled && this.override == null);
        int i = 0;
        while (i < this.trackViews.length) {
            for (int j = 0; j < this.trackViews[i].length; j++) {
                this.trackViews[i][j].setChecked(this.override != null && this.override.groupIndex == i && this.override.containsTrack(j));
            }
            i++;
        }
    }

    private void safedk_TrackSelectionView_applySelection_8c6849d8247bdaf7e3c412edded1543e() {
        DefaultTrackSelector.ParametersBuilder parametersBuilder = this.trackSelector.buildUponParameters();
        parametersBuilder.setRendererDisabled(this.rendererIndex, this.isDisabled);
        if (this.override != null) {
            parametersBuilder.setSelectionOverride(this.rendererIndex, this.trackGroups, this.override);
        } else {
            parametersBuilder.clearSelectionOverrides(this.rendererIndex);
        }
        this.trackSelector.setParameters(parametersBuilder);
    }

    private void safedk_TrackSelectionView_onClick_5e1be3fedc1cf680ba74a489d6e8ed6d(View p0) {
        if (p0 == this.disableView) {
            onDisableViewClicked();
        } else if (p0 == this.defaultView) {
            onDefaultViewClicked();
        } else {
            onTrackViewClicked(p0);
        }
        updateViewStates();
    }

    private void safedk_TrackSelectionView_onDisableViewClicked_7116477d841c3a6989c7dcdcba0e616c() {
        this.isDisabled = true;
        this.override = null;
    }

    private void safedk_TrackSelectionView_onDefaultViewClicked_6906397321a113933176c8e16b5bae12() {
        this.isDisabled = false;
        this.override = null;
    }

    private void safedk_TrackSelectionView_onTrackViewClicked_65ad41adb23d8f7081c486adeb67af69(View p0) {
        this.isDisabled = false;
        Pair<Integer, Integer> tag = (Pair) p0.getTag();
        int groupIndex = ((Integer) tag.first).intValue();
        int trackIndex = ((Integer) tag.second).intValue();
        if (this.override == null || this.override.groupIndex != groupIndex || !this.allowAdaptiveSelections) {
            this.override = new DefaultTrackSelector.SelectionOverride(groupIndex, trackIndex);
            return;
        }
        int overrideLength = this.override.length;
        int[] overrideTracks = this.override.tracks;
        if (((CheckedTextView) p0).isChecked()) {
            if (overrideLength == 1) {
                this.override = null;
                this.isDisabled = true;
                return;
            } else {
                int[] tracks = getTracksRemoving(overrideTracks, trackIndex);
                this.override = new DefaultTrackSelector.SelectionOverride(groupIndex, tracks);
                return;
            }
        }
        int[] tracks2 = getTracksAdding(overrideTracks, trackIndex);
        this.override = new DefaultTrackSelector.SelectionOverride(groupIndex, tracks2);
    }

    private static int[] safedk_TrackSelectionView_getTracksAdding_f70882133945ccf291dee6b4b7b793fd(int[] p0, int p1) {
        int[] p2 = Arrays.copyOf(p0, p0.length + 1);
        p2[p2.length - 1] = p1;
        return p2;
    }

    private static int[] safedk_TrackSelectionView_getTracksRemoving_62bb0b16e6dfab919aa8c4da71575c0f(int[] p0, int p1) {
        int trackCount;
        int[] newTracks = new int[p0.length - 1];
        int length = p0.length;
        int i = 0;
        int trackCount2 = 0;
        while (i < length) {
            int track = p0[i];
            if (track != p1) {
                trackCount = trackCount2 + 1;
                newTracks[trackCount2] = track;
            } else {
                trackCount = trackCount2;
            }
            i++;
            trackCount2 = trackCount;
        }
        return newTracks;
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class ComponentListener implements View.OnClickListener {
        private ComponentListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.access$200(TrackSelectionView.this, view);
        }
    }
}
