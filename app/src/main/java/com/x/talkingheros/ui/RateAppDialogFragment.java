package com.x.talkingheros.ui;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.x.talkingheros.R;
import com.x.talkingheros.game.GamePreferences;

/**
 * Classic 5-smiley-star Rate App prompt modeled after original RateThisAppDialog / rate_this_app.xml.
 */
public final class RateAppDialogFragment extends DialogFragment {

    private int selectedRating = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.dialog_rate_app, container, false);
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog d = getDialog();
        if (d != null && d.getWindow() != null) {
            d.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            int maxW = (int) (380f * getResources().getDisplayMetrics().density);
            int width = Math.min(getResources().getDisplayMetrics().widthPixels, maxW);
            d.getWindow().setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        ImageButton[] stars = {
                v.findViewById(R.id.ivRateStar1),
                v.findViewById(R.id.ivRateStar2),
                v.findViewById(R.id.ivRateStar3),
                v.findViewById(R.id.ivRateStar4),
                v.findViewById(R.id.ivRateStar5)
        };
        Button btnOk = v.findViewById(R.id.btnRateSubmit);
        View starsGroup = v.findViewById(R.id.rateStarsGroup);
        View goodGroup = v.findViewById(R.id.rateGoodGroup);
        GamePreferences prefs = new GamePreferences(requireContext());

        for (int i = 0; i < stars.length; i++) {
            final int rating = i + 1;
            stars[i].setOnClickListener(view -> {
                selectedRating = rating;
                btnOk.setEnabled(true);
                btnOk.setAlpha(1f);
                updateStarIcons(stars, rating);
            });
        }

        v.findViewById(R.id.btnRateClose).setOnClickListener(view -> {
            prefs.setRatePromptDone(true);
            dismissAllowingStateLoss();
        });

        v.findViewById(R.id.btnRateLater).setOnClickListener(view -> {
            prefs.setRatePromptDone(true);
            dismissAllowingStateLoss();
        });

        btnOk.setOnClickListener(view -> {
            prefs.setRatePromptDone(true);
            if (selectedRating >= 4) {
                starsGroup.setVisibility(View.GONE);
                goodGroup.setVisibility(View.VISIBLE);
            } else {
                Toast.makeText(requireContext(), R.string.rate_feedback_thanks, Toast.LENGTH_SHORT).show();
                dismissAllowingStateLoss();
            }
        });

        v.findViewById(R.id.btnRatePlayStore).setOnClickListener(view -> {
            prefs.setRatePromptDone(true);
            openStoreListing();
            dismissAllowingStateLoss();
        });
    }

    private void updateStarIcons(ImageButton[] stars, int rating) {
        for (int i = 0; i < stars.length; i++) {
            boolean filled = i < rating;
            if (rating <= 2) {
                stars[i].setImageResource(filled ? R.drawable.full_star_sad : R.drawable.empty_star_sad);
            } else if (rating == 3) {
                stars[i].setImageResource(filled ? R.drawable.full_star_neutral : R.drawable.empty_star_neutral);
            } else {
                stars[i].setImageResource(filled ? R.drawable.full_star_happy : R.drawable.empty_star_happy);
            }
        }
    }

    private void openStoreListing() {
        String pkg = requireContext().getPackageName();
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + pkg)));
        } catch (ActivityNotFoundException e) {
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + pkg)));
            } catch (Throwable ignored) {
            }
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
