package com.bee7.sdk.common;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import com.bee7.sdk.common.task.TaskFeedback;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.DefaultPublisher;
import com.mopub.common.AdType;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ExternalDebugToolsDialog extends Dialog implements NonObfuscatable {
    private static final String TAG = null;
    private List<String> enviromentsList;
    CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
    AdapterView.OnItemSelectedListener onItemSelectedListener;
    View.OnTouchListener onTouchListener;
    private DefaultPublisher publisher;
    private Spinner spinner;
    private Boolean spinnerTouched;
    private TextView textViewConnectedTo;
    private View.OnClickListener triggerLowCurrency;
    private View.OnClickListener triggerReward;
    private View.OnClickListener triggerVideoReward;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/ExternalDebugToolsDialog;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/ExternalDebugToolsDialog;-><clinit>()V");
            safedk_ExternalDebugToolsDialog_clinit_6498d40715926b6a2e8a19db8e46e1ec();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/ExternalDebugToolsDialog;-><clinit>()V");
        }
    }

    static void safedk_ExternalDebugToolsDialog_clinit_6498d40715926b6a2e8a19db8e46e1ec() {
        TAG = ExternalDebugToolsDialog.class.getSimpleName();
    }

    public ExternalDebugToolsDialog(Context context, DefaultPublisher publisher) {
        super(context);
        this.enviromentsList = new ArrayList();
        this.spinnerTouched = false;
        this.triggerReward = new View.OnClickListener() { // from class: com.bee7.sdk.common.ExternalDebugToolsDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
            }
        };
        this.triggerVideoReward = new View.OnClickListener() { // from class: com.bee7.sdk.common.ExternalDebugToolsDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
            }
        };
        this.triggerLowCurrency = new View.OnClickListener() { // from class: com.bee7.sdk.common.ExternalDebugToolsDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
            }
        };
        this.onItemSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: com.bee7.sdk.common.ExternalDebugToolsDialog.4
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (ExternalDebugToolsDialog.this.spinnerTouched.booleanValue()) {
                    Log.d(ExternalDebugToolsDialog.TAG, "Selected " + ((String) ExternalDebugToolsDialog.this.enviromentsList.get(position)));
                    if (!((String) ExternalDebugToolsDialog.this.enviromentsList.get(position)).contains(AdType.CLEAR)) {
                        Utils.overrideBackendUrl(ExternalDebugToolsDialog.this.getContext(), (String) ExternalDebugToolsDialog.this.enviromentsList.get(position));
                    } else {
                        Utils.clearBackendUrl(ExternalDebugToolsDialog.this.getContext());
                    }
                    if (ExternalDebugToolsDialog.this.publisher != null) {
                        ExternalDebugToolsDialog.this.publisher.forceRefresheConfiguration(new TaskFeedback<Boolean>() { // from class: com.bee7.sdk.common.ExternalDebugToolsDialog.4.1
                            @Override // com.bee7.sdk.common.task.TaskFeedback
                            public void onStart() {
                                Toast.makeText(ExternalDebugToolsDialog.this.getContext(), "Start fetching new config", 0).show();
                            }

                            @Override // com.bee7.sdk.common.task.TaskFeedback
                            public void onCancel() {
                                Toast.makeText(ExternalDebugToolsDialog.this.getContext(), "Cancel fetching new config", 0).show();
                            }

                            @Override // com.bee7.sdk.common.task.TaskFeedback
                            public void onResults(Boolean result) {
                                Toast.makeText(ExternalDebugToolsDialog.this.getContext(), "Fetching new config, result: " + result, 0).show();
                            }

                            @Override // com.bee7.sdk.common.task.TaskFeedback
                            public void onFinish(Boolean result) {
                                Toast.makeText(ExternalDebugToolsDialog.this.getContext(), "Finish fetching new config, result: " + result, 0).show();
                            }

                            @Override // com.bee7.sdk.common.task.TaskFeedback
                            public void onError(Exception e) {
                                Toast.makeText(ExternalDebugToolsDialog.this.getContext(), MessageFormat.format("Error fetching new config: {0}", e.getMessage()), 1).show();
                            }
                        });
                    } else {
                        Toast.makeText(ExternalDebugToolsDialog.this.getContext(), "In order for the changes to take effect, please restart the app", 0).show();
                    }
                    ExternalDebugToolsDialog.this.textViewConnectedTo.setText("Connected to: " + Utils.getBackendUrl(ExternalDebugToolsDialog.this.getContext(), "https://sdk-dot-publisher-dot-appetite-v1.appspot.com", "https://api.bee7.com", 0));
                }
                ExternalDebugToolsDialog.this.spinnerTouched = false;
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> parent) {
            }
        };
        this.onTouchListener = new View.OnTouchListener() { // from class: com.bee7.sdk.common.ExternalDebugToolsDialog.5
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                ExternalDebugToolsDialog.this.spinnerTouched = true;
                return false;
            }
        };
        this.onCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.bee7.sdk.common.ExternalDebugToolsDialog.6
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                }
            }
        };
        this.publisher = publisher;
        this.enviromentsList.add("1");
        this.enviromentsList.add("aleksg");
        this.enviromentsList.add("aljakunovar");
        this.enviromentsList.add("andrejg");
        this.enviromentsList.add("davidp");
        this.enviromentsList.add("dev");
        this.enviromentsList.add("dev2");
        this.enviromentsList.add("gasperv");
        this.enviromentsList.add("jelkak");
        this.enviromentsList.add("martinknavs");
        this.enviromentsList.add("maticc");
        this.enviromentsList.add("matics");
        this.enviromentsList.add("matjaz");
        this.enviromentsList.add("matjaz2");
        this.enviromentsList.add("nejc");
        this.enviromentsList.add("primozprislan");
        this.enviromentsList.add("rokstolnik");
        this.enviromentsList.add("sdk");
        this.enviromentsList.add("spock");
        this.enviromentsList.add(AdType.CLEAR);
        setContentView(createLayout());
    }

    private View createLayout() {
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout = new LinearLayout(getContext());
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.gravity = 17;
        linearLayout.setLayoutParams(params);
        linearLayout.setOrientation(1);
        if (linearLayout != null) {
            scrollView.addView(linearLayout);
        }
        TextView isDevBackendEnabled = new TextView(getContext());
        if (Utils.isDevBackendEnabled(getContext())) {
            isDevBackendEnabled.setText("Dev backend enabled");
        } else {
            isDevBackendEnabled.setText("Dev backend not enabled");
        }
        isDevBackendEnabled.setPadding(0, 0, 0, (int) TypedValue.applyDimension(1, 10.0f, getContext().getResources().getDisplayMetrics()));
        if (isDevBackendEnabled != null) {
            linearLayout.addView(isDevBackendEnabled);
        }
        this.textViewConnectedTo = new TextView(getContext());
        this.textViewConnectedTo.setText("Connected to: " + Utils.getBackendUrl(getContext(), "https://sdk-dot-publisher-dot-appetite-v1.appspot.com", "https://api.bee7.com", 0));
        this.textViewConnectedTo.setPadding(0, 0, 0, (int) TypedValue.applyDimension(1, 10.0f, getContext().getResources().getDisplayMetrics()));
        View view = this.textViewConnectedTo;
        if (view != null) {
            linearLayout.addView(view);
        }
        this.spinner = new Spinner(getContext());
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), R.layout.simple_spinner_item, this.enviromentsList);
        adapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        this.spinner.setAdapter((SpinnerAdapter) adapter);
        this.spinner.setOnTouchListener(this.onTouchListener);
        this.spinner.setOnItemSelectedListener(this.onItemSelectedListener);
        if (Utils.isDevBackendEnabled(getContext())) {
            this.spinner.setEnabled(true);
        } else {
            this.spinner.setEnabled(false);
        }
        View view2 = this.spinner;
        if (view2 != null) {
            linearLayout.addView(view2);
        }
        return scrollView;
    }

    private View createHeader() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setText("Debug tools");
        textView.setTextSize(1, 20.0f);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-2, -2);
        params.gravity = 17;
        params.setMargins(0, (int) TypedValue.applyDimension(1, 10.0f, getContext().getResources().getDisplayMetrics()), 0, 0);
        textView.setLayoutParams(params);
        if (textView != null) {
            linearLayout.addView(textView);
        }
        return linearLayout;
    }
}
