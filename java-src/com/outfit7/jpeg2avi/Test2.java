package com.outfit7.jpeg2avi;

import com.mintegral.msdk.base.entity.CampaignEx;
import com.tonyodev.fetch.FetchService;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import javax.sound.sampled.AudioFileFormat;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;

/* JADX INFO: loaded from: classes2.dex */
public class Test2 {
    String RAW_SOUND_FILE_PATH = "D:/out.raw";
    private AviAudio audio;
    private byte[] soundBuffer;
    private InputStream soundInputStream;

    private void initAudio() throws IOException {
        this.audio = createAvdio();
        this.soundBuffer = new byte[(this.audio.bits / 8) * this.audio.samplesPerSecond];
        this.soundInputStream = getAudioInputStream();
    }

    private AviAudio createAvdio() {
        return new AviAudio(1, 16, 11025);
    }

    private InputStream getAudioInputStream() throws IOException {
        InputStream in = new FileInputStream(this.RAW_SOUND_FILE_PATH);
        return in;
    }

    private void test() throws Exception {
        initAudio();
        File[] files = new File("D:/Animations/Cat_Drink").listFiles();
        Avi avi = new Avi("d:/out-raw.avi", FetchService.ACTION_LOGGING, 480, "MJPG", 10, this.audio);
        int length = files.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            File file = files[i];
            System.out.println(file.getCanonicalPath());
            RandomAccessFile in = new RandomAccessFile(file, CampaignEx.JSON_KEY_AD_R);
            int length2 = (int) in.length();
            byte[] buffer = new byte[length2];
            in.read(buffer);
            in.close();
            avi.addFrame(buffer, length2);
            int i3 = i2 + 1;
            if (i2 % 10 == 0) {
                int count = this.soundInputStream.read(this.soundBuffer, 0, this.soundBuffer.length);
                avi.addAudio(this.soundBuffer, count);
            }
            i++;
            i2 = i3;
        }
        avi.close();
        this.soundInputStream.close();
    }

    public static void main(String[] args) throws Exception {
        Test2 app = new Test2();
        app.test();
    }

    public void test2() throws Exception {
        InputStream fin = new BufferedInputStream(new FileInputStream("d:/sounds/p_drink_milk.wav"));
        AudioInputStream in = AudioSystem.getAudioInputStream(fin);
        dumpAudioInputStream(in, System.out, "d:/sounds/p_drink_milk.wav");
        System.out.println(" ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++ ");
        File[] files = new File("d:/sounds/").listFiles();
        for (File file : files) {
            AudioInputStream ais = AudioSystem.getAudioInputStream(file);
            long size = file.length() - ((long) ais.available());
            String msg = "Header size: " + size + "     " + file.getCanonicalPath();
            System.out.println(msg);
        }
        byte[] bytes = new byte[22050];
        int i = 0;
        while (true) {
            int n = in.read(bytes);
            if (n != -1) {
                i++;
                if (n != 22050) {
                    System.out.println("n: " + n);
                }
            } else {
                System.out.println("i: " + i);
                in.close();
                return;
            }
        }
    }

    private void dumpAudioInputStream(AudioInputStream in, PrintStream out, String info) throws IOException {
        AudioFormat baseFormat = in.getFormat();
        if (out != null) {
            out.println("  -----  " + info + "  -----");
            out.println("    Available=" + in.available());
            out.println("    FrameLength=" + in.getFrameLength());
            out.println("    SourceFormat=" + baseFormat.toString());
            out.println("    Channels=" + baseFormat.getChannels());
            out.println("    FrameRate=" + baseFormat.getFrameRate());
            out.println("    FrameSize=" + baseFormat.getFrameSize());
            out.println("    SampleRate=" + baseFormat.getSampleRate());
            out.println("    SampleSizeInBits=" + baseFormat.getSampleSizeInBits());
            out.println("    Encoding=" + baseFormat.getEncoding());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.sound.sampled.LineUnavailableException */
    public void testPlay() throws LineUnavailableException {
        try {
            File file = new File("d:/pour_milk.wav");
            AudioInputStream in = AudioSystem.getAudioInputStream(file);
            AudioFormat baseFormat = in.getFormat();
            AudioFormat decodedFormat = new AudioFormat(AudioFormat.Encoding.PCM_SIGNED, baseFormat.getSampleRate(), 16, baseFormat.getChannels(), baseFormat.getChannels() * 2, baseFormat.getSampleRate(), false);
            AudioInputStream din = AudioSystem.getAudioInputStream(decodedFormat, in);
            rawplay(decodedFormat, din);
            in.close();
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.sound.sampled.LineUnavailableException */
    private void rawplay(AudioFormat targetFormat, AudioInputStream din) throws LineUnavailableException, IOException {
        byte[] data = new byte[4096];
        SourceDataLine line = getLine(targetFormat);
        if (line != null) {
            line.start();
            int nBytesRead = 0;
            while (nBytesRead != -1) {
                nBytesRead = din.read(data, 0, data.length);
                if (nBytesRead != -1) {
                    line.write(data, 0, nBytesRead);
                }
            }
            line.drain();
            line.stop();
            line.close();
            din.close();
        }
    }

    private SourceDataLine getLine(AudioFormat audioFormat) throws LineUnavailableException {
        DataLine.Info info = new DataLine.Info(SourceDataLine.class, audioFormat);
        SourceDataLine res = AudioSystem.getLine(info);
        res.open(audioFormat);
        return res;
    }

    private static AudioInputStream convertSampleRate(float fSampleRate, AudioInputStream sourceStream) {
        AudioFormat sourceFormat = sourceStream.getFormat();
        AudioFormat targetFormat = new AudioFormat(sourceFormat.getEncoding(), fSampleRate, sourceFormat.getSampleSizeInBits(), sourceFormat.getChannels(), sourceFormat.getFrameSize(), fSampleRate, sourceFormat.isBigEndian());
        return AudioSystem.getAudioInputStream(targetFormat, sourceStream);
    }

    private void test3() throws Exception {
        AudioInputStream ais = AudioSystem.getAudioInputStream(new File("d:/pour_milk.wav"));
        AudioFormat.Encoding targetEncoding = AudioFormat.Encoding.PCM_SIGNED;
        AudioInputStream pcmAIS = AudioSystem.getAudioInputStream(targetEncoding, ais);
        AudioFileFormat.Type fileType = AudioFileFormat.Type.AU;
        OutputStream out = new FileOutputStream("d:/pcm.au");
        AudioSystem.write(pcmAIS, fileType, out);
    }
}
