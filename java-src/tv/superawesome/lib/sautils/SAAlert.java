package tv.superawesome.lib.sautils;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.EditText;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class SAAlert {
    public static final int CANCEL_BUTTON = 1;
    public static final int OK_BUTTON = 0;
    private static SAAlert instance;
    private AlertDialog dialog;
    private EditText input;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sautils/SAAlert;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sautils/SAAlert;-><clinit>()V");
            safedk_SAAlert_clinit_10553cd56efb4e7d4da1042dc0fcc12b();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sautils/SAAlert;-><clinit>()V");
        }
    }

    static void safedk_SAAlert_clinit_10553cd56efb4e7d4da1042dc0fcc12b() {
        instance = new SAAlert();
    }

    private SAAlert() {
    }

    public static SAAlert getInstance() {
        return instance;
    }

    public void show(Context c, String title, String message, String okTitle, String nokTitle, boolean hasInput, int inputType, SAAlertInterface listener1) {
        final SAAlertInterface listener = listener1 != null ? listener1 : new SAAlertInterface() { // from class: tv.superawesome.lib.sautils.SAAlert.1
            @Override // tv.superawesome.lib.sautils.SAAlertInterface
            public void saDidClickOnAlertButton(int button, String message2) {
            }
        };
        AlertDialog.Builder alert = new AlertDialog.Builder(c);
        alert.setCancelable(false);
        alert.setTitle(title);
        alert.setMessage(message);
        if (hasInput) {
            this.input = new EditText(c);
            this.input.setInputType(inputType);
            alert.setView(this.input);
        }
        alert.setPositiveButton(okTitle, new DialogInterface.OnClickListener() { // from class: tv.superawesome.lib.sautils.SAAlert.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int whichButton) {
                String string;
                SAAlertInterface sAAlertInterface = listener;
                if (SAAlert.this.input != null) {
                    string = SAAlert.this.input.getText().toString();
                } else {
                    string = null;
                }
                sAAlertInterface.saDidClickOnAlertButton(0, string);
            }
        });
        if (nokTitle != null) {
            alert.setNegativeButton(nokTitle, new DialogInterface.OnClickListener() { // from class: tv.superawesome.lib.sautils.SAAlert.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    listener.saDidClickOnAlertButton(1, null);
                }
            });
        }
        this.dialog = alert.create();
        this.dialog.show();
    }
}
