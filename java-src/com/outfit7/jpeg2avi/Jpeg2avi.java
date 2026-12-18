package com.outfit7.jpeg2avi;

import com.mintegral.msdk.base.entity.CampaignEx;
import com.tonyodev.fetch.FetchService;
import java.io.File;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
public class Jpeg2avi {
    private static final boolean INCLUDE_SOUND = true;
    private static AviAudio audio;
    private static byte[] soundBuffer;

    static {
        initAudio();
    }

    public static void main(String[] args) throws Exception {
        File[] files = new File("d:/Animations/Cat_Happy/").listFiles();
        Avi avi = new Avi("d:/out-java-audio-2.avi", FetchService.ACTION_LOGGING, 480, "MJPG", 10, audio);
        int i = 0;
        for (File file : files) {
            System.out.println(file.getCanonicalPath());
            RandomAccessFile in = new RandomAccessFile(file, CampaignEx.JSON_KEY_AD_R);
            int length = (int) in.length();
            byte[] buffer = new byte[length];
            in.read(buffer);
            in.close();
            avi.addFrame(buffer, length);
            i++;
            if (i % 10 == 0) {
                avi.addAudio(soundBuffer, audio.samplesPerSecond);
            }
        }
        avi.close();
    }

    private static void initAudio() {
        audio = createAvdio();
        soundBuffer = generateSound();
    }

    private static AviAudio createAvdio() {
        AviAudio audio2 = new AviAudio();
        audio2.channels = 1;
        audio2.bits = 8;
        audio2.samplesPerSecond = 22050;
        return audio2;
    }

    private static byte[] generateSound() {
        byte[] soundBuffer2 = new byte[22050];
        for (int i = 0; i < 22050; i++) {
            double d = (4.0d * ((double) i)) / 22050.0d;
            double x = (Math.sin((((double) ((i * 100) * 2)) * 3.141592653589793d) / 22050.0d) * 256.0d) / 1.0d;
            soundBuffer2[i] = (byte) (((int) x) & 255);
        }
        return soundBuffer2;
    }
}
