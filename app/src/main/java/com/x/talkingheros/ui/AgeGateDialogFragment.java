package com.x.talkingheros.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.NumberPicker;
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
 * Records birth year cleanly, activates COPPA kid-safe mode under age 13, and triggers consent next.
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
        NumberPicker np = v.findViewById(R.id.npBirthYear);
        TextView tvPreview = v.findViewById(R.id.tvSelectedYearPreview);
        np.setMinValue(1940);
        np.setMaxValue(maxYear);
        np.setWrapSelectorWheel(false);
        int initialYear = Math.min(maxYear - 25, 1998);
        np.setValue(initialYear);
        tvPreview.setText(getString(R.string.age_preview_fmt, initialYear, Math.max(0, maxYear - initialYear)));
        np.setOnValueChangedListener((picker, oldVal, newVal) ->
                tvPreview.setText(getString(R.string.age_preview_fmt, newVal, Math.max(0, maxYear - newVal))));

        View inputGroup = v.findViewById(R.id.ageGateInputGroup);
        View kidGroup = v.findViewById(R.id.ageGateKidSafeGroup);

        v.findViewById(R.id.tvAgeGatePrivacy).setOnClickListener(view ->
                new AlertDialog.Builder(requireContext())
                        .setTitle(R.string.eula_title)
                        .setMessage(R.string.eula_body)
                        .setPositiveButton(R.string.close, null)
                        .show());

        v.findViewById(R.id.btnAgeGateOk).setOnClickListener(view -> {
            int chosenYear = np.getValue();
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
