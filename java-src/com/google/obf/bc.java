package com.google.obf;

import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.source.hls.DefaultHlsExtractorFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
abstract class bc {
    public final int aO;
    public static final int a = ea.c("ftyp");
    public static final int b = ea.c("avc1");
    public static final int c = ea.c("avc3");
    public static final int d = ea.c("hvc1");
    public static final int e = ea.c("hev1");
    public static final int f = ea.c("s263");
    public static final int g = ea.c("d263");
    public static final int h = ea.c("mdat");
    public static final int i = ea.c("mp4a");
    public static final int j = ea.c(DefaultHlsExtractorFactory.MP3_FILE_EXTENSION);
    public static final int k = ea.c("wave");
    public static final int l = ea.c("lpcm");
    public static final int m = ea.c("sowt");
    public static final int n = ea.c("ac-3");
    public static final int o = ea.c("dac3");
    public static final int p = ea.c("ec-3");
    public static final int q = ea.c("dec3");
    public static final int r = ea.c("dtsc");
    public static final int s = ea.c("dtsh");
    public static final int t = ea.c("dtsl");
    public static final int u = ea.c("dtse");
    public static final int v = ea.c("ddts");
    public static final int w = ea.c("tfdt");
    public static final int x = ea.c("tfhd");
    public static final int y = ea.c("trex");
    public static final int z = ea.c("trun");
    public static final int A = ea.c("sidx");
    public static final int B = ea.c("moov");
    public static final int C = ea.c("mvhd");
    public static final int D = ea.c("trak");
    public static final int E = ea.c("mdia");
    public static final int F = ea.c("minf");
    public static final int G = ea.c("stbl");
    public static final int H = ea.c("avcC");
    public static final int I = ea.c("hvcC");
    public static final int J = ea.c("esds");
    public static final int K = ea.c("moof");
    public static final int L = ea.c("traf");
    public static final int M = ea.c("mvex");
    public static final int N = ea.c("mehd");
    public static final int O = ea.c("tkhd");
    public static final int P = ea.c("edts");
    public static final int Q = ea.c("elst");
    public static final int R = ea.c("mdhd");
    public static final int S = ea.c("hdlr");
    public static final int T = ea.c("stsd");
    public static final int U = ea.c("pssh");
    public static final int V = ea.c("sinf");
    public static final int W = ea.c("schm");
    public static final int X = ea.c("schi");
    public static final int Y = ea.c("tenc");
    public static final int Z = ea.c("encv");
    public static final int aa = ea.c("enca");
    public static final int ab = ea.c("frma");
    public static final int ac = ea.c("saiz");
    public static final int ad = ea.c("saio");
    public static final int ae = ea.c("sbgp");
    public static final int af = ea.c("sgpd");
    public static final int ag = ea.c("uuid");
    public static final int ah = ea.c("senc");
    public static final int ai = ea.c("pasp");
    public static final int aj = ea.c("TTML");
    public static final int ak = ea.c("vmhd");
    public static final int al = ea.c("mp4v");
    public static final int am = ea.c("stts");
    public static final int an = ea.c("stss");
    public static final int ao = ea.c("ctts");
    public static final int ap = ea.c("stsc");
    public static final int aq = ea.c("stsz");
    public static final int ar = ea.c("stz2");
    public static final int as = ea.c("stco");
    public static final int at = ea.c("co64");
    public static final int au = ea.c("tx3g");
    public static final int av = ea.c("wvtt");
    public static final int aw = ea.c("stpp");
    public static final int ax = ea.c("samr");
    public static final int ay = ea.c("sawb");
    public static final int az = ea.c("udta");
    public static final int aA = ea.c("meta");
    public static final int aB = ea.c("ilst");
    public static final int aC = ea.c("mean");
    public static final int aD = ea.c("name");
    public static final int aE = ea.c("data");
    public static final int aF = ea.c("emsg");
    public static final int aG = ea.c("st3d");
    public static final int aH = ea.c("sv3d");
    public static final int aI = ea.c("proj");
    public static final int aJ = ea.c("vp08");
    public static final int aK = ea.c("vp09");
    public static final int aL = ea.c("vpcC");
    public static final int aM = ea.c("camm");
    public static final int aN = ea.c(InternalFrame.ID);

    /* JADX INFO: compiled from: IMASDK */
    static final class b extends bc {
        public final dw aP;

        public b(int i, dw dwVar) {
            super(i);
            this.aP = dwVar;
        }
    }

    public bc(int i2) {
        this.aO = i2;
    }

    public String toString() {
        return c(this.aO);
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    static final class a extends bc {
        public final long aP;
        public final List<b> aQ;
        public final List<a> aR;

        public a(int i, long j) {
            super(i);
            this.aP = j;
            this.aQ = new ArrayList();
            this.aR = new ArrayList();
        }

        public void a(b bVar) {
            this.aQ.add(bVar);
        }

        public void a(a aVar) {
            this.aR.add(aVar);
        }

        public b d(int i) {
            int size = this.aQ.size();
            for (int i2 = 0; i2 < size; i2++) {
                b bVar = this.aQ.get(i2);
                if (bVar.aO == i) {
                    return bVar;
                }
            }
            return null;
        }

        public a e(int i) {
            int size = this.aR.size();
            for (int i2 = 0; i2 < size; i2++) {
                a aVar = this.aR.get(i2);
                if (aVar.aO == i) {
                    return aVar;
                }
            }
            return null;
        }

        public int f(int i) {
            int i2 = 0;
            int size = this.aQ.size();
            int i3 = 0;
            int i4 = 0;
            while (i3 < size) {
                int i5 = this.aQ.get(i3).aO == i ? i4 + 1 : i4;
                i3++;
                i4 = i5;
            }
            int size2 = this.aR.size();
            while (i2 < size2) {
                int i6 = this.aR.get(i2).aO == i ? i4 + 1 : i4;
                i2++;
                i4 = i6;
            }
            return i4;
        }

        @Override // com.google.obf.bc
        public String toString() {
            String strC = c(this.aO);
            String string = Arrays.toString(this.aQ.toArray(new b[0]));
            String string2 = Arrays.toString(this.aR.toArray(new a[0]));
            return new StringBuilder(String.valueOf(strC).length() + 22 + String.valueOf(string).length() + String.valueOf(string2).length()).append(strC).append(" leaves: ").append(string).append(" containers: ").append(string2).toString();
        }
    }

    public static int a(int i2) {
        return (i2 >> 24) & 255;
    }

    public static int b(int i2) {
        return 16777215 & i2;
    }

    public static String c(int i2) {
        return new StringBuilder(4).append((char) (i2 >> 24)).append((char) ((i2 >> 16) & 255)).append((char) ((i2 >> 8) & 255)).append((char) (i2 & 255)).toString();
    }
}
