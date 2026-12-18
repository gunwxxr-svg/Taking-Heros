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
import android.view.View;
import android.widget.Button;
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
import com.outfit7.talkingfriends.R;
import com.safedk.android.utils.Logger;
import java.util.EnumSet;
import java.util.List;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ConsentInitialDialog extends Dialog implements View.OnClickListener {
    private Button btnNo;
    private Button btnYes;
    private ConsentFromSceneType mMode;
    private TextView txbGdprFirstScreenExplanation;
    private TextView txvPrivacyPolicyLink;

    public void setMode(ConsentFromSceneType mode) {
        this.mMode = mode;
    }

    public ConsentInitialDialog(@NonNull Context context) {
        super(context, R.style.FullHeightDialog);
        this.mMode = ConsentFromSceneType.MAIN;
    }

    @Override // android.app.Dialog
    public void show() {
        if (!ConsentDialog.isShown()) {
            super.show();
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        Util.setWindowToFullScreen(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.consent_initial_screen);
        this.txbGdprFirstScreenExplanation = (TextView) findViewById(R.id.txbGdprFirstScreenExplanation);
        this.txvPrivacyPolicyLink = (TextView) findViewById(R.id.txvPrivacyPolicyLink);
        Typeface extraBoldTypeface = Util.loadCustomFont(getContext().getString(R.string.info_web_screen_extra_bold_typeface), getContext().getAssets());
        this.txbGdprFirstScreenExplanation.setTypeface(extraBoldTypeface);
        this.txbGdprFirstScreenExplanation.setMovementMethod(LinkMovementMethod.getInstance());
        this.txbGdprFirstScreenExplanation.setLinksClickable(true);
        this.txvPrivacyPolicyLink.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.consent.ConsentInitialDialog.1
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                p0.startActivity(p1);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Intent in = new Intent("android.intent.action.VIEW", Uri.parse(FunNetworks.getPrivacyPolicyUrl(ConsentInitialDialog.this.getContext())));
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(ConsentInitialDialog.this.getContext(), in);
            }
        });
        String descr_part1 = getContext().getResources().getString(R.string.gdpr_explanation_text);
        String descr_part2 = getContext().getResources().getString(R.string.gdpr_explanation_text_link);
        String descr_part3 = getContext().getResources().getString(R.string.turn_off_iba_at_any_time);
        EnumSet<ConsentToolShow> consentToolShow = ConsentTool.getInstance(getContext()).getShowConsentTool();
        if (ConsentToolShow.isNewConsent(consentToolShow)) {
            descr_part1 = getContext().getResources().getString(R.string.gdpr_explanation_text_new_partners);
        }
        sendConsentEvent("consent-question", null, null);
        SpannableString spannableString = new SpannableString(descr_part1 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + descr_part2 + "\n\n" + descr_part3);
        ClickableSpan cs = new ClickableSpan() { // from class: com.outfit7.talkingfriends.gui.view.consent.ConsentInitialDialog.2
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                ConsentDialog dlg = new ConsentDialog(ConsentInitialDialog.this.getContext());
                dlg.setMode(ConsentInitialDialog.this.mMode);
                ConsentInitialDialog.this.sendConsentEvent("consent-decision", "preferences", null);
                ConsentInitialDialog.this.cancel();
                dlg.show();
            }
        };
        int spanFrom = descr_part1.length() + 1;
        int spanTo = spanFrom + descr_part2.length();
        spannableString.setSpan(cs, spanFrom, spanTo, 33);
        this.txbGdprFirstScreenExplanation.setText(spannableString);
        this.btnNo = (Button) findViewById(R.id.btnNo);
        this.btnYes = (Button) findViewById(R.id.btnYes);
        this.btnNo.setOnClickListener(this);
        this.btnYes.setOnClickListener(this);
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        Util.resizeWindowOnStart(getWindow());
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v.getId() == this.btnNo.getId()) {
            setAllToYesOrNo(false);
        }
        if (v.getId() == this.btnYes.getId()) {
            setAllToYesOrNo(true);
        }
    }

    private void setAllToYesOrNo(boolean enableAll) {
        ConsentTool instance = ConsentTool.getInstance(getContext());
        List<GameEngineConsentDto> gameEngineConsents = instance.getConsents(this.mMode);
        for (GameEngineConsentDto gameEngineConsent : gameEngineConsents) {
            gameEngineConsent.setApproved(enableAll);
        }
        String data = getData(gameEngineConsents, enableAll);
        sendConsentEvent("consent-decision", enableAll ? "accept" : "decline", data);
        instance.setConsents(gameEngineConsents);
        cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendConsentEvent(String eid, String p5, String data) {
        EnumSet<ConsentToolShow> consentToolShow = ConsentTool.getInstance(getContext()).getShowConsentTool();
        BigQueryEvent.Builder bqEvent = new BigQueryEvent.Builder("data-protection", eid);
        bqEvent.setP1("auto");
        bqEvent.setP2(ConsentToolShow.isFirstTime(consentToolShow) ? "initial" : "updated");
        bqEvent.setP5(p5);
        bqEvent.setCustomData(data);
        GridManager.getBigQueryTracker().addEvent(bqEvent.build(getContext()), true);
        GridManager.getBigQueryTracker().sendEventsToBackend(true);
    }

    private String getData(List<GameEngineConsentDto> gameEngineConsents, boolean enableAll) {
        JSONArray authorized = new JSONArray();
        JSONArray forbidden = new JSONArray();
        for (int i = 0; i < gameEngineConsents.size(); i++) {
            if (enableAll) {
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
