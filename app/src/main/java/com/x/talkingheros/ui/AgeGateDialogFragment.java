package com.x.talkingheros.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.x.talkingheros.MainActivity;
import com.x.talkingheros.R;
import com.x.talkingheros.game.GamePreferences;

import java.util.Calendar;

/**
 * First-launch Age Gate screen modeled after original sharing_age_screening.xml / AgeGateDialog.
 * Uses high-contrast TomYearPickerView starting on "--", activates COPPA kid-safe mode under age 13,
 * and triggers consent next.
 */
public final class AgeGateDialogFragment extends DialogFragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.dialog_age_gate, container, false);
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog d = getDialog();
        if (d != null && d.getWindow() != null) {
            d.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            int maxW = (int) (390f * getResources().getDisplayMetrics().density);
            int width = Math.min(getResources().getDisplayMetrics().widthPixels, maxW);
            d.getWindow().setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        setCancelable(false);

        int maxYear = Calendar.getInstance().get(Calendar.YEAR);
        TomYearPickerView picker = v.findViewById(R.id.tomYearPicker);
        TextView tvPreview = v.findViewById(R.id.tvSelectedYearPreview);
        Button btnOk = v.findViewById(R.id.btnAgeGateOk);

        picker.setOnYearChangedListener(yearOrZero -> {
            if (yearOrZero <= 0) {
                tvPreview.setText(R.string.age_scroll_prompt);
                btnOk.setEnabled(false);
                btnOk.setAlpha(0.55f);
                btnOk.setBackgroundResource(R.drawable.bg_btn_gray);
            } else {
                tvPreview.setText(getString(R.string.age_preview_fmt, yearOrZero, Math.max(0, maxYear - yearOrZero)));
                btnOk.setEnabled(true);
                btnOk.setAlpha(1f);
                btnOk.setBackgroundResource(R.drawable.bg_btn_green);
            }
        });

        View inputGroup = v.findViewById(R.id.ageGateInputGroup);
        View kidGroup = v.findViewById(R.id.ageGateKidSafeGroup);

        v.findViewById(R.id.tvAgeGatePrivacy).setOnClickListener(view ->
                new AlertDialog.Builder(requireContext())
                        .setTitle(R.string.eula_title)
                        .setMessage(R.string.eula_body)
                        .setPositiveButton(R.string.close, null)
                        .show());

        btnOk.setOnClickListener(view -> {
            int chosenYear = picker.getSelectedYearOrZero();
            if (chosenYear <= 0) return;

            GamePreferences prefs = new GamePreferences(requireContext());
            prefs.setBirthYear(chosenYear);

            if (prefs.isUnderAge13()) {
                prefs.saveConsentChoices(false, false);
                inputGroup.setVisibility(View.GONE);
                kidGroup.setVisibility(View.VISIBLE);
            } else {
                dismissAllowingStateLoss();
                if (getActivity() instanceof MainActivity) {
                    ((MainActivity) getActivity()).onOnboardingStepCompleted();
                }
            }
        });

        v.findViewById(R.id.btnAgeGateContinueKid).setOnClickListener(view -> {
            dismissAllowingStateLoss();
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).onOnboardingStepCompleted();
            }
        });
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Dialog dialog = super.onCreateDialog(savedInstanceState);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        return dialog;
    }
}
