package iqzone;

import com.ironsource.sdk.constants.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: compiled from: JSONTokener.java */
/* JADX INFO: loaded from: classes4.dex */
public class no {
    private long a;
    private boolean b;
    private long c;
    private long d;
    private char e;
    private Reader f;
    private boolean g;

    public no(Reader reader) {
        this.f = reader.markSupported() ? reader : new BufferedReader(reader);
        this.b = false;
        this.g = false;
        this.e = (char) 0;
        this.c = 0L;
        this.a = 1L;
        this.d = 1L;
    }

    public no(String s) {
        this(new np(s));
    }

    public void a() throws nl {
        if (this.g || this.c <= 0) {
            throw new nl("Stepping back two steps is not supported");
        }
        this.c--;
        this.a--;
        this.g = true;
        this.b = false;
    }

    public boolean b() {
        return this.b && !this.g;
    }

    public char c() throws nl {
        int c;
        if (this.g) {
            this.g = false;
            c = this.e;
        } else {
            try {
                c = this.f.read();
                if (c <= 0) {
                    this.b = true;
                    c = 0;
                }
            } catch (IOException exception) {
                throw new nl(exception);
            }
        }
        this.c++;
        if (this.e == '\r') {
            this.d++;
            this.a = c != 10 ? 1L : 0L;
        } else if (c == 10) {
            this.d = 1 + this.d;
            this.a = 0L;
        } else {
            this.a++;
        }
        this.e = (char) c;
        return this.e;
    }

    public String a(int n) throws nl {
        if (n == 0) {
            return "";
        }
        char[] chars = new char[n];
        for (int pos = 0; pos < n; pos++) {
            chars[pos] = c();
            if (b()) {
                throw a("Substring bounds error");
            }
        }
        return new String(chars);
    }

    public char d() throws nl {
        char c;
        do {
            c = c();
            if (c == 0) {
                break;
            }
        } while (c <= ' ');
        return c;
    }

    public String a(char quote) throws nl {
        StringBuilder sb = new StringBuilder();
        while (true) {
            char c = c();
            switch (c) {
                case 0:
                case '\n':
                case '\r':
                    throw a("Unterminated string");
                case '\\':
                    char c2 = c();
                    switch (c2) {
                        case '\"':
                        case '\'':
                        case '/':
                        case '\\':
                            sb.append(c2);
                            break;
                        case 'b':
                            sb.append('\b');
                            break;
                        case 'f':
                            sb.append('\f');
                            break;
                        case 'n':
                            sb.append('\n');
                            break;
                        case 'r':
                            sb.append('\r');
                            break;
                        case 't':
                            sb.append('\t');
                            break;
                        case 'u':
                            sb.append((char) Integer.parseInt(a(4), 16));
                            break;
                        default:
                            throw a("Illegal escape.");
                    }
                    break;
                default:
                    if (c == quote) {
                        return sb.toString();
                    }
                    sb.append(c);
                    break;
                    break;
            }
        }
    }

    public Object e() throws nl {
        char c = d();
        switch (c) {
            case '\"':
            case '\'':
                return a(c);
            case '[':
                a();
                return new nk(this);
            case '{':
                a();
                return new nm(this);
            default:
                StringBuilder sb = new StringBuilder();
                while (c >= ' ' && ",:]}/\\\"[{;=#".indexOf(c) < 0) {
                    sb.append(c);
                    c = c();
                }
                a();
                String string = sb.toString().trim();
                if ("".equals(string)) {
                    throw a("Missing value");
                }
                return nm.l(string);
        }
    }

    public nl a(String message) {
        return new nl(message + toString());
    }

    public String toString() {
        return " at " + this.c + " [character " + this.a + " line " + this.d + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
