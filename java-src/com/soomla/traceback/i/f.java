package com.soomla.traceback.i;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.CallbackSafeRunnable;
import com.soomla.traceback.FieldDefinition;
import com.soomla.traceback.IAgent;
import com.soomla.traceback.IConnectorAdListener;
import com.soomla.traceback.JsCallback;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LocalEventConsts;
import com.soomla.traceback.LocalEventManager;
import com.soomla.traceback.SafeRunnable;
import com.soomla.traceback.SoomlaConnector;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends LocalEventConsts implements IConnectorAdListener {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f1392;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f1393;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f1394;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Map<String, LocalEvent> f1395 = new HashMap();

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private JSONObject f1396;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private SoomlaConnector f1397;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/f;-><clinit>()V");
            safedk_f_clinit_0c5827454586dd4284d8278a8c527bde();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/f;-><clinit>()V");
        }
    }

    static void safedk_f_clinit_0c5827454586dd4284d8278a8c527bde() {
        f1394 = 0;
        f1392 = 1;
        f1393 = 1313062375;
    }

    protected f(SoomlaConnector soomlaConnector) {
        this.f1397 = soomlaConnector;
        setupListeners();
        register();
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public SoomlaConnector getConnector() {
        SoomlaConnector soomlaConnector;
        int i = f1394 + 105;
        f1392 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                soomlaConnector = this.f1397;
                break;
            default:
                soomlaConnector = this.f1397;
                int i2 = 68 / 0;
                break;
        }
        int i3 = f1392 + 89;
        f1394 = i3 % 128;
        switch (i3 % 2 != 0 ? '<' : (char) 3) {
            case '<':
                int i4 = 58 / 0;
            default:
                return soomlaConnector;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public Context getContext() {
        int i = f1392 + 27;
        f1394 = i % 128;
        if (i % 2 != 0) {
        }
        Context context = getConnector().getContext();
        int i2 = f1392 + 95;
        f1394 = i2 % 128;
        switch (i2 % 2 != 0 ? 'X' : '-') {
            default:
                int i3 = 61 / 0;
            case '-':
                return context;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public IAgent getAgent() {
        int i = f1392 + 67;
        f1394 = i % 128;
        if (i % 2 != 0) {
        }
        IAgent agent = getConnector().getAgent();
        int i2 = f1394 + 101;
        f1392 = i2 % 128;
        switch (i2 % 2 == 0 ? '\n' : '!') {
            default:
                Object obj = null;
                super.hashCode();
            case '!':
                return agent;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public JSONObject getCurrentJson() {
        int i = f1394 + 17;
        f1392 = i % 128;
        if (i % 2 == 0) {
        }
        JSONObject jSONObjectCopyJSONObject = getAgent().copyJSONObject(this.f1396);
        int i2 = f1392 + 59;
        f1394 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return jSONObjectCopyJSONObject;
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void setCurrentJson(JSONObject jSONObject) {
        int i = f1394 + 15;
        f1392 = i % 128;
        if (i % 2 == 0) {
        }
        this.f1396 = getAgent().copyJSONObject(jSONObject, true);
        int i2 = f1394 + 13;
        f1392 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                int i3 = 58 / 0;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void sendEvent(String str, JSONObject jSONObject) {
        int i = f1392 + 19;
        f1394 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                LocalEventManager.post(getContext(), str, jSONObject, new Object[0]);
                break;
            default:
                LocalEventManager.post(getContext(), str, jSONObject, new Object[0]);
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void registerForEvent(String str, final LocalEvent localEvent) {
        registerForEventOnMainThread(str, new LocalEvent() { // from class: com.soomla.traceback.i.f.3
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(final JSONObject jSONObject, final Object... objArr) {
                localEvent.setBroadcastReceiver(getBroadcastReceiver());
                f.this.getAgent().getConnectorHandler().post(new SafeRunnable() { // from class: com.soomla.traceback.i.f.3.5
                    @Override // com.soomla.traceback.i.w
                    public final void safeRun() {
                        localEvent.onEvent(jSONObject, objArr);
                    }
                });
            }
        });
        int i = f1392 + 53;
        f1394 = i % 128;
        if (i % 2 != 0) {
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public synchronized void registerForEventOnMainThread(String str, LocalEvent localEvent) {
        int i = f1394 + 7;
        f1392 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                LocalEventManager.register(getContext(), str, localEvent);
                this.f1395.put(str, localEvent);
                int i2 = 40 / 0;
                break;
            default:
                LocalEventManager.register(getContext(), str, localEvent);
                this.f1395.put(str, localEvent);
                break;
        }
    }

    public synchronized void unregisterFromAllEvents() {
        Iterator<LocalEvent> it;
        int i = f1392 + 49;
        f1394 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                Iterator<LocalEvent> it2 = this.f1395.values().iterator();
                Object[] objArr = null;
                int length = objArr.length;
                it = it2;
                break;
            default:
                it = this.f1395.values().iterator();
                break;
        }
        while (true) {
            switch (it.hasNext() ? (char) 29 : (char) 14) {
                case 14:
                    this.f1395.clear();
                    int i2 = f1392 + 109;
                    f1394 = i2 % 128;
                    if (i2 % 2 != 0) {
                        int i3 = 50 / 0;
                    }
                    break;
                default:
                    LocalEventManager.unregister(getContext(), it.next());
                    int i4 = f1394 + 55;
                    f1392 = i4 % 128;
                    if (i4 % 2 == 0) {
                    }
                    break;
            }
            throw th;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void onCallbackReceived(CallbackSafeRunnable callbackSafeRunnable) {
        int i = f1392 + 121;
        f1394 = i % 128;
        if (i % 2 != 0) {
        }
        onCallbackReceived(callbackSafeRunnable, false);
        int i2 = f1392 + 19;
        f1394 = i2 % 128;
        switch (i2 % 2 != 0 ? '>' : ',') {
            case ',':
                break;
            default:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void onCallbackReceived(final CallbackSafeRunnable callbackSafeRunnable, boolean z) {
        int i = f1392 + 97;
        f1394 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            if (z) {
                postOnMainThread(new SafeRunnable() { // from class: com.soomla.traceback.i.f.2
                    @Override // com.soomla.traceback.i.w
                    public final void safeRun() {
                        f.this.postOnConnectorThread(callbackSafeRunnable);
                    }
                });
                int i2 = f1392 + 117;
                f1394 = i2 % 128;
                if (i2 % 2 != 0) {
                }
            } else {
                postOnConnectorThread(callbackSafeRunnable);
            }
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (android.os.Looper.myLooper() != android.os.Looper.getMainLooper()) goto L12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.soomla.traceback.IConnectorAdListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void runOnMainThread(com.soomla.traceback.SafeRunnable r5) {
        /*
            r4 = this;
            r3 = 0
            int r0 = com.soomla.traceback.i.f.f1394
            int r0 = r0 + 105
            int r1 = r0 % 128
            com.soomla.traceback.i.f.f1392 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L21
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            int r2 = r3.length
            if (r0 != r1) goto L46
            r0 = 1
        L19:
            switch(r0) {
                case 0: goto L2b;
                default: goto L1c;
            }
        L1c:
            r5.run()
        L20:
            return
        L21:
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r0 == r1) goto L1c
        L2b:
            r4.postOnMainThread(r5)
            int r0 = com.soomla.traceback.i.f.f1394
            int r0 = r0 + 75
            int r1 = r0 % 128
            com.soomla.traceback.i.f.f1392 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L48
            r0 = 68
        L3c:
            switch(r0) {
                case 38: goto L44;
                default: goto L40;
            }
        L40:
            super.hashCode()
            goto L20
        L44:
            goto L20
        L46:
            r0 = 0
            goto L19
        L48:
            r0 = 38
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.f.runOnMainThread(com.soomla.traceback.SafeRunnable):void");
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void postOnMainThread(SafeRunnable safeRunnable) {
        int i = f1394 + 15;
        f1392 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                getAgent().getMainHandler().post(safeRunnable);
                break;
            default:
                getAgent().getMainHandler().post(safeRunnable);
                int i2 = 74 / 0;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void postDeplayedOnMainThread(SafeRunnable safeRunnable, long j) {
        int i = f1392 + 27;
        f1394 = i % 128;
        if (i % 2 != 0) {
        }
        getAgent().getMainHandler().postDelayed(safeRunnable, j);
        int i2 = f1392 + 57;
        f1394 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0025  */
    @Override // com.soomla.traceback.IConnectorAdListener
    public void runOnConnectorThread(SafeRunnable safeRunnable) {
        int i;
        int i2 = f1394 + 99;
        f1392 = i2 % 128;
        if (i2 % 2 == 0) {
            Looper looperMyLooper = Looper.myLooper();
            Looper looper = getAgent().getConnectorHandler().getLooper();
            Object[] objArr = null;
            int length = objArr.length;
            switch (looperMyLooper == looper ? (char) 23 : 'F') {
                case 23:
                    safeRunnable.run();
                    break;
                default:
                    postOnConnectorThread(safeRunnable);
                    i = f1394 + 85;
                    f1392 = i % 128;
                    if (i % 2 == 0) {
                    }
                    break;
            }
        }
        switch (Looper.myLooper() == getAgent().getConnectorHandler().getLooper() ? (char) 14 : ';') {
            case ';':
                postOnConnectorThread(safeRunnable);
                i = f1394 + 85;
                f1392 = i % 128;
                if (i % 2 == 0) {
                }
                break;
            default:
                safeRunnable.run();
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void postOnConnectorThread(SafeRunnable safeRunnable) {
        int i = f1392 + 29;
        f1394 = i % 128;
        if (i % 2 != 0) {
        }
        getAgent().getConnectorHandler().post(safeRunnable);
        int i2 = f1392 + 117;
        f1394 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void postDelayedOnConnectorThread(SafeRunnable safeRunnable, long j) {
        int i = f1392 + 61;
        f1394 = i % 128;
        switch (i % 2 != 0 ? '&' : 'F') {
            case '&':
                getAgent().getConnectorHandler().postDelayed(safeRunnable, j);
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                getAgent().getConnectorHandler().postDelayed(safeRunnable, j);
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public String getWebViewJs() {
        int i = f1392 + 73;
        f1394 = i % 128;
        if (i % 2 != 0) {
        }
        String str = getConnector().m1207();
        int i2 = f1392 + 51;
        f1394 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return str;
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void callUtilsJsFunction(final JsCallback jsCallback, String str, Object... objArr) {
        getConnector().m1208(new JsCallback() { // from class: com.soomla.traceback.i.f.5
            @Override // com.soomla.traceback.JsCallback
            public final void onResult(final String str2) {
                f.this.postOnConnectorThread(new SafeRunnable() { // from class: com.soomla.traceback.i.f.5.4
                    @Override // com.soomla.traceback.i.w
                    public final void safeRun() {
                        jsCallback.onResult(str2);
                    }
                });
            }

            @Override // com.soomla.traceback.JsCallback
            public final void onError(final String str2) {
                f.this.postOnConnectorThread(new SafeRunnable() { // from class: com.soomla.traceback.i.f.5.2
                    @Override // com.soomla.traceback.i.w
                    public final void safeRun() {
                        jsCallback.onError(str2);
                    }
                });
            }
        }, str, objArr);
        int i = f1394 + 109;
        f1392 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.i.f$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    final class AnonymousClass1 extends SafeRunnable {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private /* synthetic */ View f1398;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        final /* synthetic */ View.OnClickListener f1399;

        AnonymousClass1(View view, View.OnClickListener onClickListener) {
            this.f1398 = view;
            this.f1399 = onClickListener;
        }

        @Override // com.soomla.traceback.i.w
        public final void safeRun() {
            f.this.getAgent().replaceOnClickListener(this.f1398, new View.OnClickListener() { // from class: com.soomla.traceback.i.f.1.1
                @Override // android.view.View.OnClickListener
                public final void onClick(final View view) {
                    f.this.postOnConnectorThread(new SafeRunnable() { // from class: com.soomla.traceback.i.f.1.1.5
                        @Override // com.soomla.traceback.i.w
                        public final void safeRun() {
                            AnonymousClass1.this.f1399.onClick(view);
                        }
                    });
                }
            });
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void replaceOnClickListener(View view, View.OnClickListener onClickListener) {
        runOnMainThread(new AnonymousClass1(view, onClickListener));
        int i = f1394 + 65;
        f1392 = i % 128;
        switch (i % 2 == 0 ? (char) 27 : '^') {
            case '^':
                break;
            default:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.i.f$4, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    final class AnonymousClass4 extends SafeRunnable {

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        final /* synthetic */ View.OnTouchListener f1412;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private /* synthetic */ View f1413;

        AnonymousClass4(View view, View.OnTouchListener onTouchListener) {
            this.f1413 = view;
            this.f1412 = onTouchListener;
        }

        @Override // com.soomla.traceback.i.w
        public final void safeRun() {
            f.this.getAgent().replaceOnTouchListener(this.f1413, new View.OnTouchListener() { // from class: com.soomla.traceback.i.f.4.3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(final View view, final MotionEvent motionEvent) {
                    f.this.postOnConnectorThread(new SafeRunnable() { // from class: com.soomla.traceback.i.f.4.3.4
                        @Override // com.soomla.traceback.i.w
                        public final void safeRun() {
                            AnonymousClass4.this.f1412.onTouch(view, motionEvent);
                        }
                    });
                    return false;
                }
            });
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void replaceOnTouchListener(View view, View.OnTouchListener onTouchListener) {
        runOnMainThread(new AnonymousClass4(view, onTouchListener));
        int i = f1394 + 27;
        f1392 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.i.f$7, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    final class AnonymousClass7 extends SafeRunnable {

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        final /* synthetic */ MediaPlayer.OnCompletionListener f1425;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private /* synthetic */ View f1426;

        AnonymousClass7(View view, MediaPlayer.OnCompletionListener onCompletionListener) {
            this.f1426 = view;
            this.f1425 = onCompletionListener;
        }

        @Override // com.soomla.traceback.i.w
        public final void safeRun() {
            f.this.getAgent().replaceOnMediaCompletionListener(this.f1426, new MediaPlayer.OnCompletionListener() { // from class: com.soomla.traceback.i.f.7.4
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(final MediaPlayer mediaPlayer) {
                    f.this.postOnConnectorThread(new SafeRunnable() { // from class: com.soomla.traceback.i.f.7.4.3
                        @Override // com.soomla.traceback.i.w
                        public final void safeRun() {
                            AnonymousClass7.this.f1425.onCompletion(mediaPlayer);
                        }
                    });
                }
            });
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void replaceOnMediaCompletionListener(View view, MediaPlayer.OnCompletionListener onCompletionListener) {
        runOnMainThread(new AnonymousClass7(view, onCompletionListener));
        int i = f1392 + 97;
        f1394 = i % 128;
        if (i % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.i.f$9, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    final class AnonymousClass9 extends SafeRunnable {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private /* synthetic */ MediaPlayer f1437;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        final /* synthetic */ MediaPlayer.OnCompletionListener f1438;

        AnonymousClass9(MediaPlayer mediaPlayer, MediaPlayer.OnCompletionListener onCompletionListener) {
            this.f1437 = mediaPlayer;
            this.f1438 = onCompletionListener;
        }

        @Override // com.soomla.traceback.i.w
        public final void safeRun() {
            f.this.getAgent().replaceOnMediaCompletionListener(this.f1437, new MediaPlayer.OnCompletionListener() { // from class: com.soomla.traceback.i.f.9.1
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(final MediaPlayer mediaPlayer) {
                    f.this.postOnConnectorThread(new SafeRunnable() { // from class: com.soomla.traceback.i.f.9.1.4
                        @Override // com.soomla.traceback.i.w
                        public final void safeRun() {
                            AnonymousClass9.this.f1438.onCompletion(mediaPlayer);
                        }
                    });
                }
            });
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void replaceOnMediaCompletionListener(MediaPlayer mediaPlayer, MediaPlayer.OnCompletionListener onCompletionListener) {
        runOnMainThread(new AnonymousClass9(mediaPlayer, onCompletionListener));
        int i = f1394 + 3;
        f1392 = i % 128;
        switch (i % 2 == 0 ? '_' : ' ') {
            case ' ':
                break;
            default:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.i.f$8, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    final class AnonymousClass8 extends SafeRunnable {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final /* synthetic */ MediaPlayer.OnPreparedListener f1430;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private /* synthetic */ View f1431;

        AnonymousClass8(View view, MediaPlayer.OnPreparedListener onPreparedListener) {
            this.f1431 = view;
            this.f1430 = onPreparedListener;
        }

        @Override // com.soomla.traceback.i.w
        public final void safeRun() {
            f.this.getAgent().replaceOnMediaPreparedListener(this.f1431, new MediaPlayer.OnPreparedListener() { // from class: com.soomla.traceback.i.f.8.3
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(final MediaPlayer mediaPlayer) {
                    f.this.postOnConnectorThread(new SafeRunnable() { // from class: com.soomla.traceback.i.f.8.3.4
                        @Override // com.soomla.traceback.i.w
                        public final void safeRun() {
                            AnonymousClass8.this.f1430.onPrepared(mediaPlayer);
                        }
                    });
                }
            });
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public void replaceOnMediaPreparedListener(View view, MediaPlayer.OnPreparedListener onPreparedListener) {
        runOnMainThread(new AnonymousClass8(view, onPreparedListener));
        int i = f1394 + 65;
        f1392 = i % 128;
        if (i % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public <T> T getObject(Class cls, FieldDefinition fieldDefinition) {
        Object obj = null;
        int i = f1394 + 1;
        f1392 = i % 128;
        if (i % 2 == 0) {
        }
        T t = (T) getObject(cls, fieldDefinition, (Object) null);
        int i2 = f1392 + 101;
        f1394 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                super.hashCode();
            case 0:
                return t;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public <T> T getObject(Class cls, FieldDefinition fieldDefinition, T t) {
        T t2;
        Object obj = null;
        int i = f1394 + 21;
        f1392 = i % 128;
        switch (i % 2 == 0 ? ';' : '\t') {
            case '\t':
                t2 = (T) getObject(cls, null, fieldDefinition, t);
                break;
            default:
                t2 = (T) getObject(cls, null, fieldDefinition, t);
                super.hashCode();
                break;
        }
        int i2 = f1392 + 33;
        f1394 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return t2;
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public <T> T getObject(Class cls, Object obj, FieldDefinition fieldDefinition) {
        T t;
        int i = f1392 + 23;
        f1394 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                t = (T) getObject(cls, obj, fieldDefinition, null);
                int i2 = 98 / 0;
                break;
            default:
                t = (T) getObject(cls, obj, fieldDefinition, null);
                break;
        }
        int i3 = f1392 + 15;
        f1394 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        return t;
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public <T> T getObject(Class cls, Object obj, FieldDefinition fieldDefinition, T t) {
        int i = f1394 + 31;
        f1392 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            t = (T) getAgent().getObject(cls, obj, fieldDefinition, t);
            int i2 = f1394 + 27;
            f1392 = i2 % 128;
            if (i2 % 2 == 0) {
            }
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1104(0, "褪뽧鄭\udab8", "쟲圉ྂ݇힀瑯淬\uec2a故줁∱䆝᷐㞚䑵\uf2f5\uf0a1쓬噡ꩫ鄇㌤ꁖ\ueacb仭\uec29\uda45섷\ue035封둬ꖿ黁粒", (char) 0, "\u0000\u0000\u0000\u0000").intern(), new StringBuilder().append(m1104(0, "ރ埞杧䟍", "祠鯏孞鶽璥ﰉ\ue55f㇋\ueb21࣒㴯핫є燊", (char) 52583, "\u0000\u0000\u0000\u0000").intern()).append(fieldDefinition.getTypeToFind()).append(m1104(2140812411, "筪騴塿줇", "\ueaa3⺣ᵣ\uda82ோ㝑杖ⲋ\udad2㟎蠀", (char) 0, "\u0000\u0000\u0000\u0000").intern()).append(cls).append(m1104(0, "㼚枳⫆鿼", "ￕ缪ꆪ킻촛贁", (char) 64554, "\u0000\u0000\u0000\u0000").intern()).toString(), getConnector().getConnectorDisplayName(), e);
        }
        return t;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m1104(int i, String str, String str2, char c, String str3) {
        Object charArray;
        char[] charArray2;
        int i2 = f1392 + 49;
        f1394 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        switch (str3 != null ? '0' : '<') {
            case '0':
                charArray = str3.toCharArray();
                break;
            default:
                charArray = str3;
                break;
        }
        char[] cArr = (char[]) charArray;
        switch (str2 != null ? '\f' : (char) 2) {
            case 2:
                charArray2 = str2;
                break;
            default:
                charArray2 = str2.toCharArray();
                break;
        }
        char[] cArr2 = charArray2;
        char[] cArr3 = (char[]) (str != null ? str.toCharArray() : str).clone();
        char[] cArr4 = (char[]) cArr.clone();
        cArr3[0] = (char) (cArr3[0] ^ c);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length = cArr2.length;
        char[] cArr5 = new char[length];
        int i3 = f1392 + 47;
        f1394 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        int i4 = 0;
        while (true) {
            switch (i4 < length ? (char) 1 : (char) 0) {
                case 0:
                    return new String(cArr5);
                default:
                    a.m575(cArr3, cArr4, i4);
                    cArr5[i4] = (char) (((long) (cArr2[i4] ^ cArr3[(i4 + 3) % 4])) ^ ((long) f1393));
                    i4++;
                    break;
            }
        }
    }
}
