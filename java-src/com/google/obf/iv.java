package com.google.obf;

import java.util.Arrays;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public abstract class iv {

    @Deprecated
    public static final iv a = c();

    @Deprecated
    public static final iv b = d();

    @Deprecated
    public static final iv c = e();

    @Deprecated
    public static final iv d = f();

    @Deprecated
    public static final iv e = g();

    @Deprecated
    public static final iv f = h();

    @Deprecated
    public static final iv g = i();

    @Deprecated
    public static final iv h = j();

    @Deprecated
    public static final iv i = k();

    @Deprecated
    public static final iv j = l();

    @Deprecated
    public static final iv k = m();

    @Deprecated
    public static final iv l = n();

    @Deprecated
    public static final iv m = a();

    @Deprecated
    public static final iv n = b();

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class c extends iv {
        static final iv o = new c();

        private c() {
        }

        @Override // com.google.obf.iv
        public boolean a(char c) {
            switch (c) {
                case '\t':
                case '\n':
                case 11:
                case '\f':
                case '\r':
                case ' ':
                case 133:
                case 5760:
                case 8232:
                case 8233:
                case 8287:
                case 12288:
                    return true;
                case 8199:
                    return false;
                default:
                    return c >= 8192 && c <= 8202;
            }
        }

        @Override // com.google.obf.iv
        public String toString() {
            return "CharMatcher.breakingWhitespace()";
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class d extends o {
        static final d o = new d();

        private static char[] o() {
            return "0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".toCharArray();
        }

        private static char[] p() {
            char[] cArr = new char["0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".length()];
            for (int i = 0; i < "0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".length(); i++) {
                cArr[i] = (char) ("0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".charAt(i) + '\t');
            }
            return cArr;
        }

        private d() {
            super("CharMatcher.digit()", o(), p());
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    static abstract class e extends iv {
        e() {
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class f extends o {
        static final f o = new f();

        private f() {
            super("CharMatcher.invisible()", "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u08e2\u1680\u180e\u2000\u2028\u205f\u2066\u3000\ud800\ufeff\ufff9".toCharArray(), "  \u00ad\u0605\u061c\u06dd\u070f\u08e2\u1680\u180e\u200f \u2064\u206f\u3000\uf8ff\ufeff\ufffb".toCharArray());
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class g extends iv {
        static final g o = new g();

        private g() {
        }

        @Override // com.google.obf.iv
        public boolean a(char c) {
            return Character.isDigit(c);
        }

        @Override // com.google.obf.iv
        public String toString() {
            return "CharMatcher.javaDigit()";
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class i extends iv {
        static final i o = new i();

        private i() {
        }

        @Override // com.google.obf.iv
        public boolean a(char c) {
            return Character.isLetter(c);
        }

        @Override // com.google.obf.iv
        public String toString() {
            return "CharMatcher.javaLetter()";
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class j extends iv {
        static final j o = new j();

        private j() {
        }

        @Override // com.google.obf.iv
        public boolean a(char c) {
            return Character.isLetterOrDigit(c);
        }

        @Override // com.google.obf.iv
        public String toString() {
            return "CharMatcher.javaLetterOrDigit()";
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class k extends iv {
        static final k o = new k();

        private k() {
        }

        @Override // com.google.obf.iv
        public boolean a(char c) {
            return Character.isLowerCase(c);
        }

        @Override // com.google.obf.iv
        public String toString() {
            return "CharMatcher.javaLowerCase()";
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class l extends iv {
        static final l o = new l();

        private l() {
        }

        @Override // com.google.obf.iv
        public boolean a(char c) {
            return Character.isUpperCase(c);
        }

        @Override // com.google.obf.iv
        public String toString() {
            return "CharMatcher.javaUpperCase()";
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class p extends o {
        static final p o = new p();

        private p() {
            super("CharMatcher.singleWidth()", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺﷿\ufeffￜ".toCharArray());
        }
    }

    public static iv a() {
        return a.o;
    }

    public abstract boolean a(char c2);

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class a extends m {
        static final a o = new a();

        private a() {
            super("CharMatcher.any()");
        }

        @Override // com.google.obf.iv
        public boolean a(char c) {
            return true;
        }

        @Override // com.google.obf.iv
        public boolean a(CharSequence charSequence) {
            jb.a(charSequence);
            return true;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class b extends m {
        static final b o = new b();

        b() {
            super("CharMatcher.ascii()");
        }

        @Override // com.google.obf.iv
        public boolean a(char c) {
            return c <= 127;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class h extends m {
        static final h o = new h();

        private h() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // com.google.obf.iv
        public boolean a(char c) {
            return c <= 31 || (c >= 127 && c <= 159);
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class n extends m {
        static final n o = new n();

        private n() {
            super("CharMatcher.none()");
        }

        @Override // com.google.obf.iv
        public boolean a(char c) {
            return false;
        }

        @Override // com.google.obf.iv
        public boolean a(CharSequence charSequence) {
            return charSequence.length() == 0;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    static final class q extends m {
        static final int o = Integer.numberOfLeadingZeros("\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".length() - 1);
        static final q p = new q();

        q() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.google.obf.iv
        public boolean a(char c) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c) >>> o) == c;
        }
    }

    public static iv b() {
        return n.o;
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    static abstract class m extends e {
        private final String o;

        m(String str) {
            this.o = (String) jb.a(str);
        }

        @Override // com.google.obf.iv
        public final String toString() {
            return this.o;
        }
    }

    public static iv c() {
        return q.p;
    }

    public static iv d() {
        return c.o;
    }

    public static iv e() {
        return b.o;
    }

    @Deprecated
    public static iv f() {
        return d.o;
    }

    @Deprecated
    public static iv g() {
        return g.o;
    }

    @Deprecated
    public static iv h() {
        return i.o;
    }

    @Deprecated
    public static iv i() {
        return j.o;
    }

    @Deprecated
    public static iv j() {
        return l.o;
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    private static class o extends iv {
        private final String o;
        private final char[] p;
        private final char[] q;

        o(String str, char[] cArr, char[] cArr2) {
            this.o = str;
            this.p = cArr;
            this.q = cArr2;
            jb.a(cArr.length == cArr2.length);
            for (int i = 0; i < cArr.length; i++) {
                jb.a(cArr[i] <= cArr2[i]);
                if (i + 1 < cArr.length) {
                    jb.a(cArr2[i] < cArr[i + 1]);
                }
            }
        }

        @Override // com.google.obf.iv
        public boolean a(char c) {
            int iBinarySearch = Arrays.binarySearch(this.p, c);
            if (iBinarySearch >= 0) {
                return true;
            }
            int i = (iBinarySearch ^ (-1)) - 1;
            return i >= 0 && c <= this.q[i];
        }

        @Override // com.google.obf.iv
        public String toString() {
            return this.o;
        }
    }

    @Deprecated
    public static iv k() {
        return k.o;
    }

    public static iv l() {
        return h.o;
    }

    @Deprecated
    public static iv m() {
        return f.o;
    }

    @Deprecated
    public static iv n() {
        return p.o;
    }

    protected iv() {
    }

    public boolean a(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!a(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return super.toString();
    }
}
