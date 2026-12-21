package com.x.talkingheros.ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.x.talkingheros.R;
import com.x.talkingheros.game.GamePreferences;

/**
 * Stylized Info, Settings & How-To-Play hub modeled directly after original InfoWebMainView + about.html.
 */
public final class InfoActivity extends AppCompatActivity {

    public static final int RESULT_OPEN_FOOD_SHOP = 42;

    private View mainMenuScroll;
    private View webContainer;
    private View settingsDrawer;
    private WebView wvHowToPlay;
    private GamePreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info);

        View root = findViewById(R.id.infoRoot);
        int pL = root.getPaddingLeft(), pT = root.getPaddingTop(), pR = root.getPaddingRight(), pB = root.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            v.setPadding(pL + bars.left, pT + bars.top, pR + bars.right, pB + bars.bottom);
            return insets;
        });

        prefs = new GamePreferences(this);
        mainMenuScroll = findViewById(R.id.infoMainMenuScroll);
        webContainer = findViewById(R.id.howToPlayWebContainer);
        settingsDrawer = findViewById(R.id.settingsDrawer);
        wvHowToPlay = findViewById(R.id.wvHowToPlay);

        wvHowToPlay.setBackgroundColor(Color.TRANSPARENT);
        wvHowToPlay.loadUrl("file:///android_asset/info/about.html");

        TextView tvMeta = findViewById(R.id.tvInfoAppMeta);
        tvMeta.setText(getString(R.string.company_name) + "  •  v1.0.0-punjabi");

        findViewById(R.id.btnInfoClose).setOnClickListener(v -> finish());
        findViewById(R.id.btnWebBack).setOnClickListener(v -> showMainMenu());

        findViewById(R.id.btnInfoSettings).setOnClickListener(v -> {
            boolean show = settingsDrawer.getVisibility() != View.VISIBLE;
            settingsDrawer.setVisibility(show ? View.VISIBLE : View.GONE);
        });

        setupSettingsControls();

        findViewById(R.id.btnInfoHowToPlay).setOnClickListener(v -> {
            mainMenuScroll.setVisibility(View.GONE);
            webContainer.setVisibility(View.VISIBLE);
        });

        findViewById(R.id.btnInfoFoodShop).setOnClickListener(v -> {
            setResult(RESULT_OPEN_FOOD_SHOP);
            finish();
        });

        findViewById(R.id.btnInfoShare).setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.app_name));
            share.putExtra(Intent.EXTRA_TEXT, getString(R.string.share_app_text));
            startActivity(Intent.createChooser(share, getString(R.string.share)));
        });

        findViewById(R.id.tvPrivacyLink).setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle(R.string.info_privacy_title)
                        .setMessage(R.string.info_privacy)
                        .setPositiveButton(R.string.close, null)
                        .show());
    }

    private void setupSettingsControls() {
        SwitchCompat swAiMode = findViewById(R.id.swAiMode);
        RadioGroup rgAiVoice = findViewById(R.id.rgAiVoice);
        RadioButton rbPaFast = findViewById(R.id.rbVoicePaFast);
        RadioButton rbDiljeet = findViewById(R.id.rbVoiceDiljeet);
        RadioButton rbJagdeep = findViewById(R.id.rbVoiceJagdeep);
        android.widget.EditText etCustom = findViewById(R.id.etCustomVoiceId);
        View btnSaveCustom = findViewById(R.id.btnSaveCustomVoice);
        SwitchCompat swSfx = findViewById(R.id.swSfx);
        SwitchCompat swRewardHand = findViewById(R.id.swRewardHand);
        RadioGroup rgPitch = findViewById(R.id.rgVoicePitch);
        RadioButton rbClassic = findViewById(R.id.rbPitchClassic);
        RadioButton rbHigh = findViewById(R.id.rbPitchHigh);
        RadioButton rbDeep = findViewById(R.id.rbPitchDeep);

        swAiMode.setChecked(prefs.isAiModeEnabled());
        swAiMode.setOnCheckedChangeListener((btn, checked) -> prefs.setAiModeEnabled(checked));

        String curVoice = prefs.getAiVoiceId();
        if (com.x.talkingheros.ai.FishTtsClient.VOICE_DILJEET_DHILLON.equals(curVoice)) {
            rbDiljeet.setChecked(true);
        } else if (com.x.talkingheros.ai.FishTtsClient.VOICE_JAGDEEP_PUNJABI.equals(curVoice)) {
            rbJagdeep.setChecked(true);
        } else if (com.x.talkingheros.ai.FishTtsClient.VOICE_PUNJABI_FAST.equals(curVoice)) {
            rbPaFast.setChecked(true);
        } else if (curVoice != null && !curVoice.trim().isEmpty()) {
            etCustom.setText(curVoice.trim());
        }
        rgAiVoice.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbVoiceDiljeet) {
                prefs.setAiVoiceId(com.x.talkingheros.ai.FishTtsClient.VOICE_DILJEET_DHILLON);
            } else if (checkedId == R.id.rbVoiceJagdeep) {
                prefs.setAiVoiceId(com.x.talkingheros.ai.FishTtsClient.VOICE_JAGDEEP_PUNJABI);
            } else if (checkedId == R.id.rbVoicePaFast) {
                prefs.setAiVoiceId(com.x.talkingheros.ai.FishTtsClient.VOICE_PUNJABI_FAST);
            }
        });
        btnSaveCustom.setOnClickListener(v -> {
            String cid = etCustom.getText().toString().trim();
            if (cid.length() >= 8) {
                rgAiVoice.clearCheck();
                prefs.setAiVoiceId(cid);
                android.widget.Toast.makeText(this, "Custom voice ID saved!", android.widget.Toast.LENGTH_SHORT).show();
            } else {
                android.widget.Toast.makeText(this, "Enter a valid Fish Audio Voice ID", android.widget.Toast.LENGTH_SHORT).show();
            }
        });

        swSfx.setChecked(prefs.isSfxEnabled());
        swSfx.setOnCheckedChangeListener((btn, checked) -> prefs.setSfxEnabled(checked));

        swRewardHand.setChecked(prefs.isRewardHandEnabled());
        swRewardHand.setOnCheckedChangeListener((btn, checked) -> prefs.setRewardHandEnabled(checked));

        float curPitch = prefs.getVoicePitchSemitones();
        if (curPitch > 7.5f) {
            rbHigh.setChecked(true);
        } else if (curPitch < 0f) {
            rbDeep.setChecked(true);
        } else {
            rbClassic.setChecked(true);
        }

        rgPitch.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbPitchHigh) {
                prefs.setVoicePreset(9.0f, 20.0f);
            } else if (checkedId == R.id.rbPitchDeep) {
                prefs.setVoicePreset(-3.0f, 5.0f);
            } else {
                prefs.setVoicePreset(6.0f, 15.0f);
            }
        });
    }

    private void showMainMenu() {
        webContainer.setVisibility(View.GONE);
        mainMenuScroll.setVisibility(View.VISIBLE);
    }

    @Override
    public void onBackPressed() {
        if (webContainer.getVisibility() == View.VISIBLE) {
            showMainMenu();
            return;
        }
        super.onBackPressed();
    }
}
