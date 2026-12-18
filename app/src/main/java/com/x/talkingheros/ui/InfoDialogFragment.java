package com.x.talkingheros.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.x.talkingheros.R;

public final class InfoDialogFragment extends DialogFragment {

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View v = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_info, null);
        TextView tvBrand = v.findViewById(R.id.tvVersionBrand);
        String ver = "4.0.0";
        try {
            ver = requireContext().getPackageManager()
                    .getPackageInfo(requireContext().getPackageName(), 0).versionName;
        } catch (Exception ignored) {
        }
        tvBrand.setText("v" + ver + " • " + getString(R.string.company_name));
        v.findViewById(R.id.btnCloseInfo).setOnClickListener(btn -> dismiss());

        return new AlertDialog.Builder(requireContext())
                .setView(v)
                .create();
    }
}
