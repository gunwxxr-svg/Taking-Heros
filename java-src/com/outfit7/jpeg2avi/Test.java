package com.outfit7.jpeg2avi;

import com.mintegral.msdk.base.entity.CampaignEx;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes3.dex */
public class Test {

    private static class JpegMetaData {
        long fileLength;
        int height;
        int width;

        private JpegMetaData() {
        }

        /* synthetic */ JpegMetaData(JpegMetaData jpegMetaData) {
            this();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("JpegMetaData[width=").append(this.width).append(" height=").append(this.height).append(" length=").append(this.fileLength);
            return sb.toString();
        }
    }

    private static JpegMetaData getJpegMetaData(RandomAccessFile in) throws IOException {
        JpegMetaData metaData = new JpegMetaData(null);
        while (true) {
            int ch = in.read();
            if (ch == -1) {
                return null;
            }
            if (ch == 255 && in.read() == 192) {
                in.read();
                in.read();
                in.read();
                metaData.height = (in.read() << 8) + in.read();
                metaData.width = (in.read() << 8) + in.read();
                metaData.fileLength = in.length();
                return metaData;
            }
        }
    }

    public static void main(String[] args) throws Exception {
        RandomAccessFile in = new RandomAccessFile("d:/Animations/Cat_Angry/cat_angry0000.jpg", CampaignEx.JSON_KEY_AD_R);
        JpegMetaData metaData = getJpegMetaData(in);
        System.out.println(metaData);
        in.seek(0L);
        byte[] buffer = new byte[(int) metaData.fileLength];
        in.read(buffer, 0, (int) metaData.fileLength);
        in.close();
        byte[] soundBuffer = new byte[22050];
        for (int i = 0; i < 22050; i++) {
            soundBuffer[i] = (byte) (i & 255);
        }
        AviAudio audio = new AviAudio();
        audio.channels = 1;
        audio.bits = 8;
        audio.samplesPerSecond = 22050;
        Avi avi = new Avi("d:/out.avi", metaData.width, metaData.height, "MJPG", 10, audio);
        for (int i2 = 0; i2 < 300; i2++) {
            avi.addFrame(buffer, (int) metaData.fileLength);
            int i3 = (i2 + 1) % 30;
            if (i2 % 100 == 0) {
                System.out.println("Frames so far: " + i2);
            }
        }
        avi.close();
    }
}
