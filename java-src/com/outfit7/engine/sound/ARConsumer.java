package com.outfit7.engine.sound;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.support.v4.app.ActivityCompat;
import com.outfit7.engine.Engine;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class ARConsumer {
    private static final String TAG = ARConsumer.class.getName();
    private Listener listener;
    public boolean shouldQuit;
    public Lock recordLock = new ReentrantLock(true);
    private Condition recordCond = this.recordLock.newCondition();
    private Condition releaseCond = this.recordLock.newCondition();
    private int nRecording = Integer.MIN_VALUE;
    private final int readBufferSize = TalkingFriendsApplication.sRate / 10;
    private LinkedBlockingQueue<ARData> q = new LinkedBlockingQueue<>();
    private ARThread arThread = new ARThread();

    /* JADX INFO: loaded from: classes4.dex */
    public static class ARData {
        public short[] snd;
        public long tm;

        public ARData(short[] snd, long tm) {
            this.snd = snd;
            this.tm = tm;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private class ARThread extends Thread {
        private int initialReadBufferSize;
        private int nZeroes;
        private boolean shouldQuit;

        public ARThread() {
            super("ARConsumer");
            this.initialReadBufferSize = TalkingFriendsApplication.arBufferSize;
        }

        synchronized void reset() {
            if (this.initialReadBufferSize == 0) {
                this.initialReadBufferSize = TalkingFriendsApplication.arBufferSize / 8;
            }
            ARConsumer.this.clear();
        }

        /* JADX WARN: Bottom block not found for handler: all -> 0x008f */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
        
            r4 = r0.read(r2, 0, r2.length);
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
        
            r1.unlock();
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
        
            if (r4 > 0) goto L87;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
        
            if (r13.nZeroes >= 10) goto L88;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
        
            r13.nZeroes++;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
        
            if ((r13.nZeroes % 5) != 0) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0080, code lost:
        
            r0.stop();
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0083, code lost:
        
            r13.this$0.initAudioRecord();
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x008a, code lost:
        
            java.lang.Thread.sleep(100);
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x008d, code lost:
        
            r5 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0093, code lost:
        
            r1.unlock();
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0096, code lost:
        
            throw r7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x009b, code lost:
        
            r5 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x009d, code lost:
        
            if (r4 < 0) goto L91;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00a5, code lost:
        
            if (r13.this$0.nRecording > 0) goto L92;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00a7, code lost:
        
            r5 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00aa, code lost:
        
            r5 = r6 - 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00ac, code lost:
        
            if (r6 > 0) goto L95;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00ae, code lost:
        
            r13.this$0.q.put(new com.outfit7.engine.sound.ARConsumer.ARData(r2, java.lang.System.currentTimeMillis()));
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00c5, code lost:
        
            r7 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x0090, code lost:
        
            r7 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
        
            return;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 205
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.outfit7.engine.sound.ARConsumer.ARThread.run():void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void quit() {
            this.shouldQuit = true;
        }
    }

    public ARConsumer(Listener listener) {
        this.listener = listener;
        this.arThread.start();
        initAudioRecord();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initAudioRecord() {
        Engine.getEngine().arLock.lock();
        while (Engine.getEngine().ar == null) {
            try {
                try {
                    Engine.getEngine().startedCond.await();
                } catch (InterruptedException e) {
                }
            } catch (Throwable th) {
                Engine.getEngine().arLock.unlock();
                throw th;
            }
        }
        Engine.getEngine().arLock.unlock();
        try {
            Engine.getEngine().ar.startRecording();
        } catch (IllegalStateException e2) {
            emergencyExit();
        }
    }

    public void releaseAudioRecord() {
        if (Engine.getEngine().ar != null && Engine.getEngine().ar.getState() == 3) {
            Engine.getEngine().ar.stop();
        }
    }

    void stopRecording() {
        this.recordLock.lock();
        try {
            if (this.nRecording != Integer.MIN_VALUE) {
                int i = this.nRecording;
                this.nRecording = i - 1;
                if (i >= 0) {
                    this.releaseCond.signal();
                }
            }
        } finally {
            this.recordLock.unlock();
        }
    }

    void startRecording() {
        this.recordLock.lock();
        try {
            if (this.nRecording == Integer.MIN_VALUE) {
                this.nRecording = 0;
            }
            int i = this.nRecording + 1;
            this.nRecording = i;
            if (i <= 1) {
                if (this.listener.disableListener == 0) {
                    this.listener.clearSPBuffer();
                    this.arThread.reset();
                }
                this.recordCond.signal();
            }
        } finally {
            this.recordLock.unlock();
        }
    }

    int nRemaining() {
        return this.q.size();
    }

    short[] readRemaining() {
        ARData arData = this.q.poll();
        if (arData == null) {
            return null;
        }
        return arData.snd;
    }

    void clear() {
        this.q.clear();
    }

    short[] read() {
        try {
            ARData arData = this.q.take();
            short[] buffer = arData.snd;
            return buffer;
        } catch (InterruptedException e) {
            return null;
        }
    }

    public void quit() {
        this.arThread.quit();
        this.shouldQuit = true;
        try {
            this.q.put(new ARData(new short[0], 0L));
        } catch (InterruptedException e) {
        }
    }

    /* JADX WARN: Type inference failed for: r3v15, types: [com.outfit7.engine.sound.ARConsumer$3] */
    public static void emergencyExit() {
        if (ActivityCompat.checkSelfPermission(TalkingFriendsApplication.getMainActivity(), "android.permission.RECORD_AUDIO") == 0) {
            final Lock lock = new ReentrantLock();
            final Condition cond = lock.newCondition();
            final AlertDialog.Builder builder = new AlertDialog.Builder(TalkingFriendsApplication.getMainActivity());
            builder.setTitle(TalkingFriendsApplication.getMainActivity().getResources().getString(R.string.audio_reboot_title));
            builder.setMessage(TalkingFriendsApplication.getMainActivity().getResources().getString(R.string.audio_reboot));
            builder.setCancelable(false);
            builder.setPositiveButton(TalkingFriendsApplication.getMainActivity().getResources().getString(R.string.audio_reboot_button), new DialogInterface.OnClickListener() { // from class: com.outfit7.engine.sound.ARConsumer.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int id) {
                    dialog.cancel();
                    lock.lock();
                    try {
                        cond.signal();
                    } finally {
                        lock.unlock();
                    }
                }
            });
            lock.lock();
            try {
                TalkingFriendsApplication.getMainActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.engine.sound.ARConsumer.2
                    @Override // java.lang.Runnable
                    public void run() {
                        AlertDialog alert = builder.create();
                        alert.show();
                    }
                });
                new Thread() { // from class: com.outfit7.engine.sound.ARConsumer.3
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        lock.lock();
                        try {
                            cond.await(5L, TimeUnit.SECONDS);
                            System.exit(1);
                        } catch (InterruptedException e) {
                        } finally {
                            lock.unlock();
                        }
                    }
                }.start();
            } finally {
                lock.unlock();
            }
        }
    }
}
