package tv.superawesome.lib.saparentalgate;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.EditText;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public class SAParentalGate {
    private static final int RAND_MAX = 99;
    private static final int RAND_MIN = 50;
    private static final String SA_CHALLANGE_ALERTVIEW_CANCELBUTTON_TITLE = "Cancel";
    private static final String SA_CHALLANGE_ALERTVIEW_CONTINUEBUTTON_TITLE = "Continue";
    private static final String SA_CHALLANGE_ALERTVIEW_MESSAGE = "Please solve the following problem to continue: ";
    private static final String SA_CHALLANGE_ALERTVIEW_TITLE = "Parental Gate";
    private static final String SA_ERROR_ALERTVIEW_CANCELBUTTON_TITLE = "Ok";
    private static final String SA_ERROR_ALERTVIEW_MESSAGE = "Please seek guidance from a responsible adult to help you continue.";
    private static final String SA_ERROR_ALERTVIEW_TITLE = "Oops! That was the wrong answer.";
    private static AlertDialog dialog;
    private static Interface listener;

    /* JADX INFO: loaded from: classes4.dex */
    public interface Interface {
        void parentalGateCancel();

        void parentalGateFailure();

        void parentalGateOpen();

        void parentalGateSuccess();
    }

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/saparentalgate/SAParentalGate;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/saparentalgate/SAParentalGate;-><clinit>()V");
            safedk_SAParentalGate_clinit_cae30bc014044e261790acdeee8d30b5();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/saparentalgate/SAParentalGate;-><clinit>()V");
        }
    }

    static void safedk_SAParentalGate_clinit_cae30bc014044e261790acdeee8d30b5() {
        dialog = null;
        listener = new Interface() { // from class: tv.superawesome.lib.saparentalgate.SAParentalGate.1
            @Override // tv.superawesome.lib.saparentalgate.SAParentalGate.Interface
            public void parentalGateOpen() {
            }

            @Override // tv.superawesome.lib.saparentalgate.SAParentalGate.Interface
            public void parentalGateSuccess() {
            }

            @Override // tv.superawesome.lib.saparentalgate.SAParentalGate.Interface
            public void parentalGateFailure() {
            }

            @Override // tv.superawesome.lib.saparentalgate.SAParentalGate.Interface
            public void parentalGateCancel() {
            }
        };
    }

    public static void show(final Context c) {
        listener.parentalGateOpen();
        final int startNum = randomNumberBetween(50, 99);
        final int endNum = randomNumberBetween(50, 99);
        AlertDialog.Builder alert = new AlertDialog.Builder(c);
        alert.setTitle(SA_CHALLANGE_ALERTVIEW_TITLE);
        alert.setCancelable(false);
        alert.setMessage(SA_CHALLANGE_ALERTVIEW_MESSAGE + startNum + " + " + endNum + " = ? ");
        final EditText input = new EditText(c);
        input.setInputType(2);
        alert.setView(input);
        alert.setPositiveButton(SA_CHALLANGE_ALERTVIEW_CONTINUEBUTTON_TITLE, new DialogInterface.OnClickListener() { // from class: tv.superawesome.lib.saparentalgate.SAParentalGate.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog2, int whichButton) {
                try {
                    int userValue = Integer.parseInt(input.getText().toString());
                    if (userValue == startNum + endNum) {
                        SAParentalGate.listener.parentalGateSuccess();
                    } else {
                        AlertDialog.Builder erroralert = new AlertDialog.Builder(c);
                        erroralert.setTitle(SAParentalGate.SA_ERROR_ALERTVIEW_TITLE);
                        erroralert.setMessage(SAParentalGate.SA_ERROR_ALERTVIEW_MESSAGE);
                        erroralert.setPositiveButton(SAParentalGate.SA_ERROR_ALERTVIEW_CANCELBUTTON_TITLE, new DialogInterface.OnClickListener() { // from class: tv.superawesome.lib.saparentalgate.SAParentalGate.2.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog3, int whichButton2) {
                                SAParentalGate.listener.parentalGateFailure();
                                dialog3.dismiss();
                            }
                        });
                        erroralert.show();
                    }
                } catch (Exception e) {
                    SAParentalGate.listener.parentalGateCancel();
                }
                dialog2.dismiss();
            }
        });
        alert.setNegativeButton(SA_CHALLANGE_ALERTVIEW_CANCELBUTTON_TITLE, new DialogInterface.OnClickListener() { // from class: tv.superawesome.lib.saparentalgate.SAParentalGate.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog2, int which) {
                dialog2.dismiss();
                SAParentalGate.listener.parentalGateCancel();
            }
        });
        dialog = alert.create();
        dialog.show();
    }

    public static void close() {
        if (dialog != null) {
            dialog.cancel();
        }
    }

    public static void setListener(Interface lis) {
        if (lis == null) {
            lis = listener;
        }
        listener = lis;
    }

    private static int randomNumberBetween(int min, int max) {
        Random rand = new Random();
        return rand.nextInt((max - min) + 1) + min;
    }
}
