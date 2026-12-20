package com.x.talkingheros.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.DialogFragment;

import com.x.talkingheros.MainActivity;
import com.x.talkingheros.R;
import com.x.talkingheros.game.GamePreferences;

/**
 * First-launch GDPR / Privacy Consent + EULA + Preferences dialog modeled after
 * original consent_initial_screen.xml & consent_screen.xml, featuring Chai Wala illustration.
 */
public final class ConsentDialogFragment extends DialogFragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.dialog_consent, container, false);
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog d = getDialog();
        if (d != null && d.getWindow() != null) {
            d.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            int maxW = (int) (400f * getResources().getDisplayMetrics().density);
            int width = Math.min(getResources().getDisplayMetrics().widthPixels, maxW);
            d.getWindow().setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        setCancelable(false);

        View initialGroup = v.findViewById(R.id.consentInitialGroup);
        View prefsGroup = v.findViewById(R.id.consentPrefsGroup);
        SwitchCompat swPers = v.findViewById(R.id.swConsentPersonalized);
        SwitchCompat swAna = v.findViewById(R.id.swConsentAnalytics);

        GamePreferences prefs = new GamePreferences(requireContext());

        v.findViewById(R.id.btnConsentYes).setOnClickListener(view -> {
            prefs.saveConsentChoices(true, true);
            finishConsent();
        });

        v.findViewById(R.id.btnConsentNo).setOnClickListener(view -> {
            prefs.saveConsentChoices(false, false);
            finishConsent();
        });

        v.findViewById(R.id.tvManagePreferences).setOnClickListener(view -> {
            initialGroup.setVisibility(View.GONE);
            prefsGroup.setVisibility(View.VISIBLE);
        });

        v.findViewById(R.id.btnConsentSavePrefs).setOnClickListener(view -> {
            prefs.saveConsentChoices(swPers.isChecked(), swAna.isChecked());
            finishConsent();
        });

        v.findViewById(R.id.tvConsentEula).setOnClickListener(view ->
                new AlertDialog.Builder(requireContext())
                        .setTitle(R.string.eula_title)
                        .setMessage(R.string.eula_body)
                        .setPositiveButton(R.string.accept, null)
                        .show());
    }

    private void finishConsent() {
        dismissAllowingStateLoss();
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).onOnboardingStepCompleted();
        }
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Dialog dialog = super.onCreateDialog(savedInstanceState);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        return dialog;
    }
}
