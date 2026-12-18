package com.outfit7.jpeg2avi;

import java.io.File;
import java.io.IOException;
import javax.sound.sampled.AudioFileFormat;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;

/* JADX INFO: compiled from: Test2.java */
/* JADX INFO: loaded from: classes2.dex */
class AudioDecoder {
    private static final boolean DEBUG = false;

    AudioDecoder() {
    }

    public static void main(String[] args) {
        if (args.length != 2) {
            printUsageAndExit();
        }
        File encodedFile = new File(args[0]);
        File pcmFile = new File(args[1]);
        AudioInputStream ais = null;
        try {
            ais = AudioSystem.getAudioInputStream(encodedFile);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (ais == null) {
            out("cannot open input file");
            System.exit(1);
        }
        AudioFormat.Encoding targetEncoding = AudioFormat.Encoding.PCM_SIGNED;
        AudioInputStream pcmAIS = AudioSystem.getAudioInputStream(targetEncoding, ais);
        AudioFileFormat.Type fileType = AudioFileFormat.Type.AU;
        try {
            AudioSystem.write(pcmAIS, fileType, pcmFile);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private static void printUsageAndExit() {
        out("AudioDecoder: usage:");
        out("\tjava AudioDecoder <encodedfile> <pcmfile>");
        System.exit(1);
    }

    private static void out(String strMessage) {
        System.out.println(strMessage);
    }
}
