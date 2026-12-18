package android.arch.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.support.annotation.RestrictTo;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ReportFragment extends Fragment {
    private static final String REPORT_FRAGMENT_TAG = "android.arch.lifecycle.LifecycleDispatcher.report_fragment_tag";
    private ActivityInitializationListener mProcessListener;

    interface ActivityInitializationListener {
        void onCreate();

        void onResume();

        void onStart();
    }

    public static FragmentTransaction safedk_FragmentTransaction_add_bdd11bf33e59dc1e345f0291e59b5500(FragmentTransaction p0, Fragment p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/FragmentTransaction;->add(Landroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;");
        return p1 == null ? p0 : p0.add(p1, p2);
    }

    public static void injectIfNeededIn(Activity activity) {
        FragmentManager manager = activity.getFragmentManager();
        if (manager.findFragmentByTag(REPORT_FRAGMENT_TAG) == null) {
            safedk_FragmentTransaction_add_bdd11bf33e59dc1e345f0291e59b5500(manager.beginTransaction(), new ReportFragment(), REPORT_FRAGMENT_TAG).commit();
            manager.executePendingTransactions();
        }
    }

    static ReportFragment get(Activity activity) {
        return (ReportFragment) activity.getFragmentManager().findFragmentByTag(REPORT_FRAGMENT_TAG);
    }

    private void dispatchCreate(ActivityInitializationListener listener) {
        if (listener != null) {
            listener.onCreate();
        }
    }

    private void dispatchStart(ActivityInitializationListener listener) {
        if (listener != null) {
            listener.onStart();
        }
    }

    private void dispatchResume(ActivityInitializationListener listener) {
        if (listener != null) {
            listener.onResume();
        }
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        if (this != null) {
            super.onActivityCreated(savedInstanceState);
        }
        ActivityInitializationListener activityInitializationListener = this.mProcessListener;
        if (this != null) {
            dispatchCreate(activityInitializationListener);
        }
        Lifecycle.Event event = Lifecycle.Event.ON_CREATE;
        if (this != null) {
            dispatch(event);
        }
    }

    @Override // android.app.Fragment
    public void onStart() {
        if (this != null) {
            super.onStart();
        }
        ActivityInitializationListener activityInitializationListener = this.mProcessListener;
        if (this != null) {
            dispatchStart(activityInitializationListener);
        }
        Lifecycle.Event event = Lifecycle.Event.ON_START;
        if (this != null) {
            dispatch(event);
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        if (this != null) {
            super.onResume();
        }
        ActivityInitializationListener activityInitializationListener = this.mProcessListener;
        if (this != null) {
            dispatchResume(activityInitializationListener);
        }
        Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
        if (this != null) {
            dispatch(event);
        }
    }

    @Override // android.app.Fragment
    public void onPause() {
        if (this != null) {
            super.onPause();
        }
        Lifecycle.Event event = Lifecycle.Event.ON_PAUSE;
        if (this != null) {
            dispatch(event);
        }
    }

    @Override // android.app.Fragment
    public void onStop() {
        if (this != null) {
            super.onStop();
        }
        Lifecycle.Event event = Lifecycle.Event.ON_STOP;
        if (this != null) {
            dispatch(event);
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        if (this != null) {
            super.onDestroy();
        }
        Lifecycle.Event event = Lifecycle.Event.ON_DESTROY;
        if (this != null) {
            dispatch(event);
        }
        this.mProcessListener = null;
    }

    private void dispatch(Lifecycle.Event event) {
        ComponentCallbacks2 activity = getActivity();
        if (activity instanceof LifecycleRegistryOwner) {
            ((LifecycleRegistryOwner) activity).getLifecycle().handleLifecycleEvent(event);
        } else if (activity instanceof LifecycleOwner) {
            Lifecycle lifecycle = ((LifecycleOwner) activity).getLifecycle();
            if (lifecycle instanceof LifecycleRegistry) {
                ((LifecycleRegistry) lifecycle).handleLifecycleEvent(event);
            }
        }
    }

    void setProcessListener(ActivityInitializationListener processListener) {
        this.mProcessListener = processListener;
    }
}
