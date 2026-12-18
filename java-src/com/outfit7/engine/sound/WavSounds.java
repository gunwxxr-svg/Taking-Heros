package com.outfit7.engine.sound;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.media.SoundPool;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class WavSounds {
    private static final String WAV_DIR = "sounds/16000";
    private static SoundPool soundPool = new SoundPool(100, 3, 0);
    Map<String, Speech> sounds = new HashMap();

    /* JADX WARN: Type inference failed for: r3v1, types: [com.outfit7.engine.sound.WavSounds$1] */
    public WavSounds(final Set<String> staticLoad) {
        new Thread() { // from class: com.outfit7.engine.sound.WavSounds.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                AssetManager am = TalkingFriendsApplication.getAppAssets();
                try {
                    for (String f : am.list(WavSounds.WAV_DIR)) {
                        if (staticLoad == null || !staticLoad.contains(f)) {
                            Logger.debug("==410==", "Async load sound = %s", (Object) f);
                            WavSounds.this.loadSound(am, f);
                        }
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }.start();
        if (staticLoad != null) {
            AssetManager am = TalkingFriendsApplication.getAppAssets();
            for (String f : staticLoad) {
                try {
                    Logger.debug("==410==", "Sync load sound = %s", (Object) f);
                    loadSound(am, f);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0062 A[Catch: all -> 0x0067, PHI: r1
      0x0062: PHI (r1v2 's' com.outfit7.engine.sound.Speech) = (r1v1 's' com.outfit7.engine.sound.Speech), (r1v4 's' com.outfit7.engine.sound.Speech) binds: [B:4:0x0010, B:10:0x0059] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0012, B:6:0x0016, B:8:0x003b, B:9:0x0051, B:11:0x005b, B:14:0x0062), top: B:23:0x0001 }] */
    public synchronized Sound getSound(String sound) {
        Sound soundNewInstance;
        Logger.debug("==410==", "getSound = %s", (Object) sound);
        Speech s = this.sounds.get(sound);
        if (s == null) {
            AssetManager am = TalkingFriendsApplication.getAppAssets();
            try {
                Logger.debug("==410==", "On demand load sound = %s", (Object) sound);
                loadSound(am, sound + ".wav");
                if (this.sounds.get(sound) == null) {
                    loadSound(am, sound + ".ram.wav");
                }
            } catch (IOException e) {
            }
            s = this.sounds.get(sound);
            if (s == null) {
                soundNewInstance = new Speech();
            } else {
                soundNewInstance = s.newInstance();
            }
        } else {
            soundNewInstance = s.newInstance();
        }
        return soundNewInstance;
    }

    public void loadSound(AssetManager am, String sound) throws IOException {
        if (TalkingFriendsApplication.dontUseWav) {
            loadToSoundPool(am, sound);
        } else {
            loadWavSound(am, sound);
        }
    }

    static {
        soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: com.outfit7.engine.sound.WavSounds.2
            @Override // android.media.SoundPool.OnLoadCompleteListener
            public void onLoadComplete(SoundPool soundPool2, int sampleId, int status) {
                Logger.debug("==090==", "loaded %s", (Object) Integer.valueOf(sampleId));
            }
        });
    }

    private synchronized void loadToSoundPool(AssetManager am, String sound) throws IOException {
        AssetFileDescriptor fd = am.openFd("sounds/16000/" + sound);
        try {
            int sndID = soundPool.load(fd, 1);
            String soundName = sound.substring(0, sound.length() - 4);
            SoundPoolSound ws = new SoundPoolSound(sndID, soundPool);
            this.sounds.put(soundName, ws);
            fd.close();
        } catch (Throwable th) {
            fd.close();
            throw th;
        }
    }

    private byte[] readData(InputStream is) throws IOException {
        return readData(is, -1);
    }

    private byte[] readData(InputStream is, int maxRead) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        int readSoFar = 0;
        try {
            byte[] buf = new byte[maxRead == -1 ? 16384 : maxRead];
            while (true) {
                int nRead = is.read(buf, 0, maxRead == -1 ? buf.length : maxRead - readSoFar);
                if (nRead == -1 || (maxRead != -1 && readSoFar >= maxRead)) {
                    break;
                }
                baos.write(buf, 0, nRead);
                readSoFar += nRead;
            }
            return baos.toByteArray();
        } finally {
            baos.close();
        }
    }

    private synchronized void loadWavSound(AssetManager am, String sound) throws IOException {
        boolean keepInRam = false;
        String soundName = sound.substring(0, sound.length() - 4);
        if (soundName.endsWith(".ram")) {
            keepInRam = true;
            soundName = soundName.substring(0, soundName.length() - 4);
        }
        if (this.sounds.get(soundName) != null) {
            Logger.debug("==410==", "alreadyLoaded = %s", (Object) sound);
        } else {
            Logger.debug("==410==", "+ loadWavSound = %s", (Object) sound);
            InputStream is = am.open("sounds/16000/" + sound);
            try {
                readData(is, 44);
                byte[] data = readData(is);
                if (TalkingFriendsApplication.pcmDivisor != 1) {
                    byte[] ba = new byte[data.length / TalkingFriendsApplication.pcmDivisor];
                    for (int i = 0; i + 1 < ba.length; i += 2) {
                        ba[i] = data[TalkingFriendsApplication.pcmDivisor * i];
                        ba[i + 1] = data[(TalkingFriendsApplication.pcmDivisor * i) + 1];
                    }
                    data = ba;
                }
                ByteBuffer bb = ByteBuffer.allocateDirect(data.length);
                bb.put(data);
                bb.rewind();
                WavSound ws = new WavSound(bb.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer());
                if (keepInRam) {
                    ws.loadSound();
                }
                this.sounds.put(soundName, ws);
                Logger.debug("==410==", "- loadWavSound = %s", (Object) sound);
                is.close();
            } catch (Throwable th) {
                Logger.debug("==410==", "- loadWavSound = %s", (Object) sound);
                is.close();
                throw th;
            }
        }
    }
}
