package com.outfit7.talkingfriends.gui.view.consent;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import com.mopub.common.GpsHelper;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.outfit7.funnetworks.consent.ConsentFromSceneType;
import com.outfit7.funnetworks.consent.ConsentTool;
import com.outfit7.funnetworks.consent.ConsentToolShow;
import com.outfit7.funnetworks.consent.GameEngineConsentDto;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.AdvertisingIdUtils;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ConsentDialog extends Dialog implements View.OnClickListener {
    private static boolean isShown;
    private Button btnDeselectAll;
    private Button btnSelectAll;
    private Button btnSubmit;
    private ImageButton closeButton;
    private TextView consentsScreenExplanationTextView;
    private TextView consentsScreenTitleTextView;
    private TableLayout consentsTableLayout;
    private boolean mEnableCloseButton;
    private ConsentFromSceneType mMode;
    private MainProxy mainProxy;

    public void setMode(ConsentFromSceneType mode) {
        this.mMode = mode;
    }

    public void enableCloseButton() {
        this.mEnableCloseButton = true;
    }

    public ConsentDialog(@NonNull Context context) {
        super(context, R.style.FullHeightDialog);
        this.mMode = ConsentFromSceneType.MAIN;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        SpannableString spannableString;
        int spanFrom;
        Util.setWindowToFullScreen(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.consent_screen);
        this.mainProxy = TalkingFriendsApplication.getMainActivity();
        isShown = true;
        if (!this.mainProxy.isAppSoftPaused()) {
            this.mainProxy.softPause();
        }
        this.consentsScreenTitleTextView = (TextView) findViewById(R.id.consentsScreenTitleTextView);
        this.consentsScreenExplanationTextView = (TextView) findViewById(R.id.consentsScreenExplanationTextView);
        this.consentsTableLayout = (TableLayout) findViewById(R.id.tblIbaConsentss);
        this.btnSelectAll = (Button) findViewById(R.id.btnSelectAll);
        this.btnDeselectAll = (Button) findViewById(R.id.btnDeselectAll);
        this.btnSubmit = (Button) findViewById(R.id.btnSubmit);
        this.closeButton = (ImageButton) findViewById(R.id.consentDialogCloseButton);
        this.btnSelectAll.setOnClickListener(this);
        this.btnDeselectAll.setOnClickListener(this);
        this.btnSubmit.setOnClickListener(this);
        Typeface extraBoldTypeface = Util.loadCustomFont(getContext().getString(R.string.info_web_screen_extra_bold_typeface), getContext().getAssets());
        this.consentsScreenTitleTextView.setTypeface(extraBoldTypeface);
        this.consentsScreenExplanationTextView.setTypeface(extraBoldTypeface);
        this.consentsScreenExplanationTextView.setMovementMethod(LinkMovementMethod.getInstance());
        this.consentsScreenExplanationTextView.setLinksClickable(true);
        initCheckboxes();
        if (this.mEnableCloseButton) {
            this.closeButton.setVisibility(0);
        }
        this.closeButton.setOnClickListener(this);
        String descr_part1 = getContext().getResources().getString(R.string.select_third_party_partners);
        String descr_part2 = getContext().getResources().getString(R.string.select_third_party_partners_privacy_link);
        String descr_part3 = getContext().getResources().getString(R.string.select_third_party_partners_manage_prefs_below);
        String descr_part4 = getContext().getResources().getString(R.string.select_third_party_partners_last_part);
        String descr_part5 = getContext().getResources().getString(R.string.select_third_party_partners_from_settings);
        sendConsentEvent("preferences-question", null);
        if (this.mEnableCloseButton) {
            spannableString = new SpannableString(descr_part5 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + descr_part2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + descr_part4 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + descr_part3);
            spanFrom = descr_part5.length() + 1;
        } else {
            spannableString = new SpannableString(descr_part1 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + descr_part2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + descr_part4 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + descr_part3);
            spanFrom = descr_part1.length() + 1;
        }
        ClickableSpan cs = new ClickableSpan() { // from class: com.outfit7.talkingfriends.gui.view.consent.ConsentDialog.1
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                p0.startActivity(p1);
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(@NonNull View view) {
                Intent in = new Intent("android.intent.action.VIEW", Uri.parse(FunNetworks.getPrivacyPolicyUrl(ConsentDialog.this.getContext())));
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(ConsentDialog.this.getContext(), in);
            }
        };
        int spanTo = spanFrom + descr_part2.length();
        spannableString.setSpan(cs, spanFrom, spanTo, 33);
        this.consentsScreenExplanationTextView.setText(spannableString);
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        Util.resizeWindowOnStart(getWindow());
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        if (this.mEnableCloseButton && this.mainProxy.isAppSoftPaused()) {
            this.mainProxy.softResume();
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v.getId() == this.btnSelectAll.getId()) {
            selectAll();
        }
        if (v.getId() == this.btnDeselectAll.getId()) {
            deselectAll();
        }
        if (v.getId() == this.btnSubmit.getId()) {
            submit();
        }
        if (v.getId() == this.closeButton.getId()) {
            isShown = false;
            if (this.mainProxy.isAppSoftPaused()) {
                this.mainProxy.softResume();
            }
            cancel();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (!isShowing()) {
            super.show();
            TalkingFriendsApplication.getMainActivity().hideAds();
        }
    }

    private void selectAll() {
        for (int i = 0; i < this.consentsTableLayout.getChildCount(); i++) {
            TableRow tr = (TableRow) this.consentsTableLayout.getChildAt(i);
            if (tr != null) {
                for (int j = 0; j < tr.getChildCount(); j++) {
                    GdprCheckbox chk = (GdprCheckbox) tr.getChildAt(j);
                    if (chk != null) {
                        chk.setOptionChecked();
                    }
                }
            }
        }
    }

    private void deselectAll() {
        for (int i = 0; i < this.consentsTableLayout.getChildCount(); i++) {
            TableRow tr = (TableRow) this.consentsTableLayout.getChildAt(i);
            if (tr != null) {
                for (int j = 0; j < tr.getChildCount(); j++) {
                    GdprCheckbox chk = (GdprCheckbox) tr.getChildAt(j);
                    if (chk != null) {
                        chk.setOptionUnchecked();
                    }
                }
            }
        }
    }

    private void submit() {
        List<GameEngineConsentDto> gameEngineConsents = new ArrayList<>();
        for (int i = 0; i < this.consentsTableLayout.getChildCount(); i++) {
            TableRow tr = (TableRow) this.consentsTableLayout.getChildAt(i);
            if (tr != null) {
                for (int j = 0; j < tr.getChildCount(); j++) {
                    GdprCheckbox chk = (GdprCheckbox) tr.getChildAt(j);
                    if (chk != null) {
                        gameEngineConsents.add(chk.getJsonObjectForCheckbox());
                    }
                }
            }
        }
        ConsentTool.getInstance(getContext()).setConsents(gameEngineConsents);
        isShown = false;
        String data = gameEngineConsents.isEmpty() ? null : getData(gameEngineConsents);
        sendConsentEvent("preferences-decision", data);
        if (this.mainProxy.isAppSoftPaused()) {
            this.mainProxy.softResume();
        }
        cancel();
    }

    private TableRow.LayoutParams getLayoutParamsForCheckbox() {
        TableRow.LayoutParams params = new TableRow.LayoutParams(-1, -2);
        params.weight = 1.0f;
        params.width = 0;
        params.height = (int) TypedValue.applyDimension(1, 50.0f, getContext().getResources().getDisplayMetrics());
        return params;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007d  */
    private void addCheckboxToTable(GameEngineConsentDto gameEngineConsent) {
        TableRow tr;
        int textSize;
        TableRow trToAddItemsTo;
        int childCount = this.consentsTableLayout.getChildCount();
        if (childCount == 0) {
            tr = new TableRow(getContext());
            tr.setLayoutParams(new TableRow.LayoutParams(-1, -2));
        } else {
            tr = (TableRow) this.consentsTableLayout.getChildAt(childCount - 1);
        }
        if (this.mainProxy.isTabletSize()) {
            tr.setPadding(20, 0, 20, 0);
            textSize = 20;
        } else {
            tr.setPadding(0, -10, 0, -10);
            textSize = 16;
        }
        boolean createdNewRow = false;
        int tableRowChildCount = tr.getChildCount();
        if (tableRowChildCount < 2 && this.mainProxy.isTabletSize()) {
            trToAddItemsTo = tr;
        } else {
            trToAddItemsTo = new TableRow(getContext());
            trToAddItemsTo.setLayoutParams(new TableRow.LayoutParams(-1, -2));
            createdNewRow = true;
        }
        GdprCheckbox chkBox = new GdprCheckbox(getContext());
        chkBox.setLayoutParams(getLayoutParamsForCheckbox());
        chkBox.setTitleText(gameEngineConsent.getDisplayName());
        chkBox.setTextSize(textSize);
        chkBox.setTextColor(getContext().getResources().getColor(R.color.custom_text_color));
        chkBox.setConsentId(gameEngineConsent.getId());
        if (gameEngineConsent.isApproved()) {
            chkBox.setOptionChecked();
            if (chkBox != null) {
                trToAddItemsTo.addView(chkBox);
            }
        } else {
            trToAddItemsTo.addView(chkBox);
        }
        if (createdNewRow || trToAddItemsTo.getParent() == null) {
            if (this.mainProxy.isTabletSize()) {
                trToAddItemsTo.setPadding(20, 0, 20, 0);
            }
            TableLayout tableLayout = this.consentsTableLayout;
            TableLayout.LayoutParams layoutParams = new TableLayout.LayoutParams(-1, -2);
            if (trToAddItemsTo != null) {
                tableLayout.addView(trToAddItemsTo, layoutParams);
            }
        }
    }

    private void initCheckboxes() {
        ConsentFromSceneType scene = this.mMode;
        List<GameEngineConsentDto> gameEngineConsents = ConsentTool.getInstance(getContext()).getConsents(scene);
        for (int i = 0; i < gameEngineConsents.size(); i++) {
            addCheckboxToTable(gameEngineConsents.get(i));
        }
    }

    public static boolean isShown() {
        return isShown;
    }

    private void sendConsentEvent(String eid, String data) {
        String str;
        EnumSet<ConsentToolShow> consentToolShow = ConsentTool.getInstance(getContext()).getShowConsentTool();
        BigQueryEvent.Builder bqEvent = new BigQueryEvent.Builder("data-protection", eid);
        bqEvent.setP1(this.mEnableCloseButton ? "manual" : "auto");
        if (this.mEnableCloseButton) {
            str = "settings";
        } else {
            str = ConsentToolShow.isFirstTime(consentToolShow) ? "initial" : "updated";
        }
        bqEvent.setP2(str);
        bqEvent.setCustomData(data);
        GridManager.getBigQueryTracker().addEvent(bqEvent.build(getContext()), true);
        GridManager.getBigQueryTracker().sendEventsToBackend(true);
    }

    private String getData(List<GameEngineConsentDto> gameEngineConsents) {
        JSONArray authorized = new JSONArray();
        JSONArray forbidden = new JSONArray();
        for (int i = 0; i < gameEngineConsents.size(); i++) {
            if (gameEngineConsents.get(i).isApproved()) {
                authorized.put(gameEngineConsents.get(i).getDisplayName());
            } else {
                forbidden.put(gameEngineConsents.get(i).getDisplayName());
            }
        }
        JSONObject data = new JSONObject();
        try {
            data.put("AuthorizedAdProv", authorized);
            data.put("ForbiddenAdProv", forbidden);
            data.put(GpsHelper.ADVERTISING_ID_KEY, AdvertisingIdUtils.getAdvertisingId());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return data.toString();
    }
}
