package mf.org.apache.xerces.impl.xpath.regex;

import com.google.android.gms.drive.MetadataChangeSet;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
class RegexParser {
    protected static final int S_INBRACKETS = 1;
    protected static final int S_INXBRACKETS = 2;
    protected static final int S_NORMAL = 0;
    static final int T_BACKSOLIDUS = 10;
    static final int T_CARET = 11;
    static final int T_CHAR = 0;
    static final int T_COMMENT = 21;
    static final int T_CONDITION = 23;
    static final int T_DOLLAR = 12;
    static final int T_DOT = 8;
    static final int T_EOF = 1;
    static final int T_INDEPENDENT = 18;
    static final int T_LBRACKET = 9;
    static final int T_LOOKAHEAD = 14;
    static final int T_LOOKBEHIND = 16;
    static final int T_LPAREN = 6;
    static final int T_LPAREN2 = 13;
    static final int T_MODIFIERS = 22;
    static final int T_NEGATIVELOOKAHEAD = 15;
    static final int T_NEGATIVELOOKBEHIND = 17;
    static final int T_OR = 2;
    static final int T_PLUS = 4;
    static final int T_POSIX_CHARCLASS_START = 20;
    static final int T_QUESTION = 5;
    static final int T_RPAREN = 7;
    static final int T_SET_OPERATIONS = 19;
    static final int T_STAR = 3;
    static final int T_XMLSCHEMA_CC_SUBTRACTION = 24;
    int chardata;
    boolean hasBackReferences;
    int nexttoken;
    int offset;
    int options;
    String regex;
    int regexlen;
    ResourceBundle resources;
    int context = 0;
    int parenOpened = 1;
    int parennumber = 1;
    Vector references = null;

    /* JADX INFO: loaded from: classes2.dex */
    static class ReferencePosition {
        int position;
        int refNumber;

        ReferencePosition(int n, int pos) {
            this.refNumber = n;
            this.position = pos;
        }
    }

    public RegexParser() {
        setLocale(Locale.getDefault());
    }

    public RegexParser(Locale locale) {
        setLocale(locale);
    }

    public void setLocale(Locale locale) {
        try {
            if (locale != null) {
                this.resources = ResourceBundle.getBundle("mf.org.apache.xerces.impl.xpath.regex.message", locale);
            } else {
                this.resources = ResourceBundle.getBundle("mf.org.apache.xerces.impl.xpath.regex.message");
            }
        } catch (MissingResourceException mre) {
            throw new RuntimeException("Installation Problem???  Couldn't load messages: " + mre.getMessage());
        }
    }

    final ParseException ex(String key, int loc) {
        return new ParseException(this.resources.getString(key), loc);
    }

    protected final boolean isSet(int flag) {
        return (this.options & flag) == flag;
    }

    synchronized Token parse(String regex, int options) throws ParseException {
        Token ret;
        this.options = options;
        this.offset = 0;
        setContext(0);
        this.parennumber = 1;
        this.parenOpened = 1;
        this.hasBackReferences = false;
        this.regex = regex;
        if (isSet(16)) {
            this.regex = REUtil.stripExtendedComment(this.regex);
        }
        this.regexlen = this.regex.length();
        next();
        ret = parseRegex();
        if (this.offset != this.regexlen) {
            throw ex("parser.parse.1", this.offset);
        }
        if (this.references != null) {
            for (int i = 0; i < this.references.size(); i++) {
                ReferencePosition position = (ReferencePosition) this.references.elementAt(i);
                if (this.parennumber <= position.refNumber) {
                    throw ex("parser.parse.2", position.position);
                }
            }
            this.references.removeAllElements();
        }
        return ret;
    }

    protected final void setContext(int con) {
        this.context = con;
    }

    final int read() {
        return this.nexttoken;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x019f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0040  */
    /* JADX WARN: Code duplicated, block: B:95:0x018d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    final void next() {
        int ret;
        int ret2;
        int low;
        if (this.offset >= this.regexlen) {
            this.chardata = -1;
            this.nexttoken = 1;
            return;
        }
        String str = this.regex;
        int i = this.offset;
        this.offset = i + 1;
        int ch = str.charAt(i);
        this.chardata = ch;
        if (this.context == 1) {
            switch (ch) {
                case 45:
                    if (this.offset < this.regexlen && this.regex.charAt(this.offset) == '[') {
                        this.offset++;
                        ret2 = 24;
                    } else {
                        ret2 = 0;
                    }
                    this.nexttoken = ret2;
                    return;
                case 91:
                    if (!isSet(512) && this.offset < this.regexlen && this.regex.charAt(this.offset) == ':') {
                        this.offset++;
                        ret2 = 20;
                    } else {
                        if (REUtil.isHighSurrogate(ch) && this.offset < this.regexlen) {
                            low = this.regex.charAt(this.offset);
                            if (REUtil.isLowSurrogate(low)) {
                                this.chardata = REUtil.composeFromSurrogates(ch, low);
                                this.offset++;
                            }
                        }
                        ret2 = 0;
                    }
                    this.nexttoken = ret2;
                    return;
                case 92:
                    ret2 = 10;
                    if (this.offset >= this.regexlen) {
                        throw ex("parser.next.1", this.offset - 1);
                    }
                    String str2 = this.regex;
                    int i2 = this.offset;
                    this.offset = i2 + 1;
                    this.chardata = str2.charAt(i2);
                    this.nexttoken = ret2;
                    return;
                default:
                    if (REUtil.isHighSurrogate(ch)) {
                        low = this.regex.charAt(this.offset);
                        if (REUtil.isLowSurrogate(low)) {
                            this.chardata = REUtil.composeFromSurrogates(ch, low);
                            this.offset++;
                        }
                    }
                    ret2 = 0;
                    this.nexttoken = ret2;
                    return;
            }
        }
        switch (ch) {
            case 36:
                ret = isSet(512) ? 0 : 12;
                break;
            case 40:
                ret = 6;
                if (this.offset < this.regexlen && this.regex.charAt(this.offset) == '?') {
                    int i3 = this.offset + 1;
                    this.offset = i3;
                    if (i3 >= this.regexlen) {
                        throw ex("parser.next.2", this.offset - 1);
                    }
                    String str3 = this.regex;
                    int i4 = this.offset;
                    this.offset = i4 + 1;
                    int ch2 = str3.charAt(i4);
                    switch (ch2) {
                        case 33:
                            ret = 15;
                            break;
                        case 35:
                            while (this.offset < this.regexlen) {
                                String str4 = this.regex;
                                int i5 = this.offset;
                                this.offset = i5 + 1;
                                ch2 = str4.charAt(i5);
                                if (ch2 == 41) {
                                    if (ch2 != 41) {
                                        throw ex("parser.next.4", this.offset - 1);
                                    }
                                    ret = 21;
                                    break;
                                }
                            }
                            if (ch2 != 41) {
                                throw ex("parser.next.4", this.offset - 1);
                            }
                            ret = 21;
                            break;
                            break;
                        case 58:
                            ret = 13;
                            break;
                        case 60:
                            if (this.offset >= this.regexlen) {
                                throw ex("parser.next.2", this.offset - 3);
                            }
                            String str5 = this.regex;
                            int i6 = this.offset;
                            this.offset = i6 + 1;
                            int ch3 = str5.charAt(i6);
                            if (ch3 == 61) {
                                ret = 16;
                            } else if (ch3 == 33) {
                                ret = 17;
                            } else {
                                throw ex("parser.next.3", this.offset - 3);
                            }
                            break;
                            break;
                        case 61:
                            ret = 14;
                            break;
                        case 62:
                            ret = 18;
                            break;
                        case 91:
                            ret = 19;
                            break;
                        default:
                            if (ch2 == 45 || ((97 <= ch2 && ch2 <= 122) || (65 <= ch2 && ch2 <= 90))) {
                                this.offset--;
                                ret = 22;
                            } else if (ch2 == 40) {
                                ret = 23;
                            } else {
                                throw ex("parser.next.2", this.offset - 2);
                            }
                            break;
                    }
                }
                break;
            case 41:
                ret = 7;
                break;
            case 42:
                ret = 3;
                break;
            case 43:
                ret = 4;
                break;
            case 46:
                ret = 8;
                break;
            case 63:
                ret = 5;
                break;
            case 91:
                ret = 9;
                break;
            case 92:
                ret = 10;
                if (this.offset >= this.regexlen) {
                    throw ex("parser.next.1", this.offset - 1);
                }
                String str6 = this.regex;
                int i7 = this.offset;
                this.offset = i7 + 1;
                this.chardata = str6.charAt(i7);
                break;
                break;
            case 94:
                ret = isSet(512) ? 0 : 11;
                break;
            case MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES /* 124 */:
                ret = 2;
                break;
            default:
                ret = 0;
                break;
        }
        this.nexttoken = ret;
    }

    Token parseRegex() throws ParseException {
        Token tok = parseTerm();
        Token parent = null;
        while (read() == 2) {
            next();
            if (parent == null) {
                parent = Token.createUnion();
                parent.addChild(tok);
                tok = parent;
            }
            tok.addChild(parseTerm());
        }
        return tok;
    }

    Token parseTerm() throws ParseException {
        int ch = read();
        if (ch == 2 || ch == 7 || ch == 1) {
            return Token.createEmpty();
        }
        Token tok = parseFactor();
        Token concat = null;
        while (true) {
            int ch2 = read();
            if (ch2 != 2 && ch2 != 7 && ch2 != 1) {
                if (concat == null) {
                    concat = Token.createConcat();
                    concat.addChild(tok);
                    tok = concat;
                }
                concat.addChild(parseFactor());
            } else {
                return tok;
            }
        }
    }

    Token processCaret() throws ParseException {
        next();
        return Token.token_linebeginning;
    }

    Token processDollar() throws ParseException {
        next();
        return Token.token_lineend;
    }

    Token processLookahead() throws ParseException {
        next();
        Token tok = Token.createLook(20, parseRegex());
        if (read() != 7) {
            throw ex("parser.factor.1", this.offset - 1);
        }
        next();
        return tok;
    }

    Token processNegativelookahead() throws ParseException {
        next();
        Token tok = Token.createLook(21, parseRegex());
        if (read() != 7) {
            throw ex("parser.factor.1", this.offset - 1);
        }
        next();
        return tok;
    }

    Token processLookbehind() throws ParseException {
        next();
        Token tok = Token.createLook(22, parseRegex());
        if (read() != 7) {
            throw ex("parser.factor.1", this.offset - 1);
        }
        next();
        return tok;
    }

    Token processNegativelookbehind() throws ParseException {
        next();
        Token tok = Token.createLook(23, parseRegex());
        if (read() != 7) {
            throw ex("parser.factor.1", this.offset - 1);
        }
        next();
        return tok;
    }

    Token processBacksolidus_A() throws ParseException {
        next();
        return Token.token_stringbeginning;
    }

    Token processBacksolidus_Z() throws ParseException {
        next();
        return Token.token_stringend2;
    }

    Token processBacksolidus_z() throws ParseException {
        next();
        return Token.token_stringend;
    }

    Token processBacksolidus_b() throws ParseException {
        next();
        return Token.token_wordedge;
    }

    Token processBacksolidus_B() throws ParseException {
        next();
        return Token.token_not_wordedge;
    }

    Token processBacksolidus_lt() throws ParseException {
        next();
        return Token.token_wordbeginning;
    }

    Token processBacksolidus_gt() throws ParseException {
        next();
        return Token.token_wordend;
    }

    Token processStar(Token tok) throws ParseException {
        next();
        if (read() != 5) {
            return Token.createClosure(tok);
        }
        next();
        return Token.createNGClosure(tok);
    }

    Token processPlus(Token tok) throws ParseException {
        next();
        if (read() != 5) {
            return Token.createConcat(tok, Token.createClosure(tok));
        }
        next();
        return Token.createConcat(tok, Token.createNGClosure(tok));
    }

    Token processQuestion(Token tok) throws ParseException {
        next();
        Token par = Token.createUnion();
        if (read() == 5) {
            next();
            par.addChild(Token.createEmpty());
            par.addChild(tok);
        } else {
            par.addChild(tok);
            par.addChild(Token.createEmpty());
        }
        return par;
    }

    boolean checkQuestion(int off) {
        return off < this.regexlen && this.regex.charAt(off) == '?';
    }

    Token processParen() throws ParseException {
        next();
        int p = this.parenOpened;
        this.parenOpened = p + 1;
        Token tok = Token.createParen(parseRegex(), p);
        if (read() != 7) {
            throw ex("parser.factor.1", this.offset - 1);
        }
        this.parennumber++;
        next();
        return tok;
    }

    Token processParen2() throws ParseException {
        next();
        Token tok = Token.createParen(parseRegex(), 0);
        if (read() != 7) {
            throw ex("parser.factor.1", this.offset - 1);
        }
        next();
        return tok;
    }

    Token processCondition() throws ParseException {
        int ch;
        if (this.offset + 1 >= this.regexlen) {
            throw ex("parser.factor.4", this.offset);
        }
        int refno = -1;
        Token condition = null;
        int ch2 = this.regex.charAt(this.offset);
        if (49 <= ch2 && ch2 <= 57) {
            refno = ch2 - 48;
            int finalRefno = refno;
            if (this.parennumber <= refno) {
                throw ex("parser.parse.2", this.offset);
            }
            while (this.offset + 1 < this.regexlen && 48 <= (ch = this.regex.charAt(this.offset + 1)) && ch <= 57 && (refno = (refno * 10) + (ch - 48)) < this.parennumber) {
                finalRefno = refno;
                this.offset++;
            }
            this.hasBackReferences = true;
            if (this.references == null) {
                this.references = new Vector();
            }
            this.references.addElement(new ReferencePosition(finalRefno, this.offset));
            this.offset++;
            if (this.regex.charAt(this.offset) != ')') {
                throw ex("parser.factor.1", this.offset);
            }
            this.offset++;
        } else {
            if (ch2 == 63) {
                this.offset--;
            }
            next();
            condition = parseFactor();
            switch (condition.type) {
                case 8:
                    if (read() != 7) {
                        throw ex("parser.factor.1", this.offset - 1);
                    }
                    break;
                case 20:
                case 21:
                case 22:
                case 23:
                    break;
                default:
                    throw ex("parser.factor.5", this.offset);
            }
        }
        next();
        Token yesPattern = parseRegex();
        Token noPattern = null;
        if (yesPattern.type == 2) {
            if (yesPattern.size() != 2) {
                throw ex("parser.factor.6", this.offset);
            }
            noPattern = yesPattern.getChild(1);
            yesPattern = yesPattern.getChild(0);
        }
        if (read() != 7) {
            throw ex("parser.factor.1", this.offset - 1);
        }
        next();
        return Token.createCondition(refno, condition, yesPattern, noPattern);
    }

    Token processModifiers() throws ParseException {
        int v;
        int v2;
        int add = 0;
        int mask = 0;
        int ch = -1;
        while (this.offset < this.regexlen && (v2 = REUtil.getOptionValue((ch = this.regex.charAt(this.offset)))) != 0) {
            add |= v2;
            this.offset++;
        }
        if (this.offset >= this.regexlen) {
            throw ex("parser.factor.2", this.offset - 1);
        }
        if (ch == 45) {
            this.offset++;
            while (this.offset < this.regexlen && (v = REUtil.getOptionValue((ch = this.regex.charAt(this.offset)))) != 0) {
                mask |= v;
                this.offset++;
            }
            if (this.offset >= this.regexlen) {
                throw ex("parser.factor.2", this.offset - 1);
            }
        }
        if (ch == 58) {
            this.offset++;
            next();
            Token tok = Token.createModifierGroup(parseRegex(), add, mask);
            if (read() != 7) {
                throw ex("parser.factor.1", this.offset - 1);
            }
            next();
            return tok;
        }
        if (ch == 41) {
            this.offset++;
            next();
            Token tok2 = Token.createModifierGroup(parseRegex(), add, mask);
            return tok2;
        }
        throw ex("parser.factor.3", this.offset);
    }

    Token processIndependent() throws ParseException {
        next();
        Token tok = Token.createLook(24, parseRegex());
        if (read() != 7) {
            throw ex("parser.factor.1", this.offset - 1);
        }
        next();
        return tok;
    }

    Token processBacksolidus_c() throws ParseException {
        if (this.offset < this.regexlen) {
            String str = this.regex;
            int i = this.offset;
            this.offset = i + 1;
            int ch2 = str.charAt(i);
            if ((65504 & ch2) == 64) {
                next();
                return Token.createChar(ch2 - 64);
            }
        }
        throw ex("parser.atom.1", this.offset - 1);
    }

    Token processBacksolidus_C() throws ParseException {
        throw ex("parser.process.1", this.offset);
    }

    Token processBacksolidus_i() throws ParseException {
        Token tok = Token.createChar(105);
        next();
        return tok;
    }

    Token processBacksolidus_I() throws ParseException {
        throw ex("parser.process.1", this.offset);
    }

    Token processBacksolidus_g() throws ParseException {
        next();
        return Token.getGraphemePattern();
    }

    Token processBacksolidus_X() throws ParseException {
        next();
        return Token.getCombiningCharacterSequence();
    }

    Token processBackreference() throws ParseException {
        int ch;
        int refnum = this.chardata - 48;
        int finalRefnum = refnum;
        if (this.parennumber <= refnum) {
            throw ex("parser.parse.2", this.offset - 2);
        }
        while (this.offset < this.regexlen && 48 <= (ch = this.regex.charAt(this.offset)) && ch <= 57 && (refnum = (refnum * 10) + (ch - 48)) < this.parennumber) {
            this.offset++;
            finalRefnum = refnum;
            this.chardata = ch;
        }
        Token tok = Token.createBackReference(finalRefnum);
        this.hasBackReferences = true;
        if (this.references == null) {
            this.references = new Vector();
        }
        this.references.addElement(new ReferencePosition(finalRefnum, this.offset - 2));
        next();
        return tok;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    Token parseFactor() throws ParseException {
        int off;
        Token tok;
        int ch = read();
        switch (ch) {
            case 10:
                switch (this.chardata) {
                    case 60:
                        Token tok2 = processBacksolidus_lt();
                        return tok2;
                    case 62:
                        Token tok3 = processBacksolidus_gt();
                        return tok3;
                    case 65:
                        Token tok4 = processBacksolidus_A();
                        return tok4;
                    case 66:
                        Token tok5 = processBacksolidus_B();
                        return tok5;
                    case 90:
                        Token tok6 = processBacksolidus_Z();
                        return tok6;
                    case 98:
                        Token tok7 = processBacksolidus_b();
                        return tok7;
                    case 122:
                        Token tok8 = processBacksolidus_z();
                        return tok8;
                }
            case 11:
                Token tok9 = processCaret();
                return tok9;
            case 12:
                Token tok10 = processDollar();
                return tok10;
            case 14:
                Token tok11 = processLookahead();
                return tok11;
            case 15:
                Token tok12 = processNegativelookahead();
                return tok12;
            case 16:
                Token tok13 = processLookbehind();
                return tok13;
            case 17:
                Token tok14 = processNegativelookbehind();
                return tok14;
            case 21:
                next();
                Token tok15 = Token.createEmpty();
                return tok15;
        }
        Token tok16 = parseAtom();
        int ch2 = read();
        switch (ch2) {
            case 0:
                if (this.chardata == 123 && this.offset < this.regexlen) {
                    int off2 = this.offset;
                    int off3 = off2 + 1;
                    int ch3 = this.regex.charAt(off2);
                    if (ch3 >= 48 && ch3 <= 57) {
                        int min = ch3 - 48;
                        while (true) {
                            int off4 = off3;
                            if (off4 < this.regexlen) {
                                off3 = off4 + 1;
                                ch3 = this.regex.charAt(off4);
                                if (ch3 >= 48 && ch3 <= 57) {
                                    min = ((min * 10) + ch3) - 48;
                                    if (min < 0) {
                                        throw ex("parser.quantifier.5", this.offset);
                                    }
                                }
                            } else {
                                off3 = off4;
                            }
                        }
                        int max = min;
                        if (ch3 != 44) {
                            off = off3;
                        } else {
                            if (off3 >= this.regexlen) {
                                throw ex("parser.quantifier.3", this.offset);
                            }
                            off = off3 + 1;
                            ch3 = this.regex.charAt(off3);
                            if (ch3 >= 48 && ch3 <= 57) {
                                max = ch3 - 48;
                                while (off < this.regexlen) {
                                    int off5 = off + 1;
                                    ch3 = this.regex.charAt(off);
                                    if (ch3 >= 48 && ch3 <= 57) {
                                        max = ((max * 10) + ch3) - 48;
                                        if (max < 0) {
                                            throw ex("parser.quantifier.5", this.offset);
                                        }
                                        off = off5;
                                    } else {
                                        off = off5;
                                        if (min > max) {
                                            throw ex("parser.quantifier.4", this.offset);
                                        }
                                    }
                                }
                                if (min > max) {
                                    throw ex("parser.quantifier.4", this.offset);
                                }
                            } else {
                                max = -1;
                            }
                        }
                        if (ch3 != 125) {
                            throw ex("parser.quantifier.2", this.offset);
                        }
                        if (checkQuestion(off)) {
                            tok = Token.createNGClosure(tok16);
                            this.offset = off + 1;
                        } else {
                            tok = Token.createClosure(tok16);
                            this.offset = off;
                        }
                        tok.setMin(min);
                        tok.setMax(max);
                        next();
                        return tok;
                    }
                    throw ex("parser.quantifier.1", this.offset);
                }
                return tok16;
            case 1:
            case 2:
            default:
                return tok16;
            case 3:
                return processStar(tok16);
            case 4:
                return processPlus(tok16);
            case 5:
                return processQuestion(tok16);
        }
    }

    Token parseAtom() throws ParseException {
        Token tok;
        int ch = read();
        switch (ch) {
            case 0:
                if (this.chardata == 93 || this.chardata == 123 || this.chardata == 125) {
                    throw ex("parser.atom.4", this.offset - 1);
                }
                tok = Token.createChar(this.chardata);
                int high = this.chardata;
                next();
                if (REUtil.isHighSurrogate(high) && read() == 0 && REUtil.isLowSurrogate(this.chardata)) {
                    char[] sur = {(char) high, (char) this.chardata};
                    tok = Token.createParen(Token.createString(new String(sur)), 0);
                    next();
                }
                break;
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 20:
            case 21:
            default:
                throw ex("parser.atom.4", this.offset - 1);
            case 6:
                return processParen();
            case 8:
                next();
                tok = Token.token_dot;
                break;
            case 9:
                return parseCharacterClass(true);
            case 10:
                switch (this.chardata) {
                    case 49:
                    case 50:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                        return processBackreference();
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 69:
                    case 70:
                    case 71:
                    case 72:
                    case 74:
                    case 75:
                    case 76:
                    case 77:
                    case 78:
                    case 79:
                    case 81:
                    case 82:
                    case 84:
                    case 85:
                    case 86:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    case 93:
                    case 94:
                    case 95:
                    case 96:
                    case 97:
                    case 98:
                    case 104:
                    case 106:
                    case 107:
                    case 108:
                    case 109:
                    case 111:
                    case 113:
                    default:
                        tok = Token.createChar(this.chardata);
                        break;
                    case 67:
                        return processBacksolidus_C();
                    case 68:
                    case 83:
                    case 87:
                    case 100:
                    case 115:
                    case 119:
                        Token tok2 = getTokenForShorthand(this.chardata);
                        next();
                        return tok2;
                    case 73:
                        return processBacksolidus_I();
                    case 80:
                    case 112:
                        int pstart = this.offset;
                        tok = processBacksolidus_pP(this.chardata);
                        if (tok == null) {
                            throw ex("parser.atom.5", pstart);
                        }
                        break;
                    case 88:
                        return processBacksolidus_X();
                    case 99:
                        return processBacksolidus_c();
                    case 101:
                    case 102:
                    case 110:
                    case 114:
                    case 116:
                    case 117:
                    case 118:
                    case 120:
                        int ch2 = decodeEscaped();
                        if (ch2 < 65536) {
                            tok = Token.createChar(ch2);
                        } else {
                            tok = Token.createString(REUtil.decomposeToSurrogates(ch2));
                        }
                        break;
                    case 103:
                        return processBacksolidus_g();
                    case 105:
                        return processBacksolidus_i();
                }
                next();
                break;
            case 13:
                return processParen2();
            case 18:
                return processIndependent();
            case 19:
                return parseSetOperations();
            case 22:
                return processModifiers();
            case 23:
                return processCondition();
        }
        return tok;
    }

    protected RangeToken processBacksolidus_pP(int c) throws ParseException {
        next();
        if (read() != 0 || this.chardata != 123) {
            throw ex("parser.atom.2", this.offset - 1);
        }
        boolean positive = c == 112;
        int namestart = this.offset;
        int nameend = this.regex.indexOf(125, namestart);
        if (nameend < 0) {
            throw ex("parser.atom.3", this.offset);
        }
        String pname = this.regex.substring(namestart, nameend);
        this.offset = nameend + 1;
        return Token.getRange(pname, positive, isSet(512));
    }

    int processCIinCharacterClass(RangeToken tok, int c) {
        return decodeEscaped();
    }

    protected RangeToken parseCharacterClass(boolean z) throws ParseException {
        RangeToken rangeTokenCreateRange;
        setContext(1);
        next();
        boolean z2 = false;
        RangeToken rangeToken = null;
        rangeToken = null;
        if (read() == 0 && this.chardata == 94) {
            z2 = true;
            next();
            if (z) {
                rangeTokenCreateRange = Token.createNRange();
            } else {
                RangeToken rangeTokenCreateRange2 = Token.createRange();
                rangeTokenCreateRange2.addRange(0, 1114111);
                rangeToken = rangeTokenCreateRange2;
                rangeTokenCreateRange = Token.createRange();
            }
        } else {
            rangeTokenCreateRange = Token.createRange();
        }
        boolean z3 = true;
        while (true) {
            int i = read();
            if (i != 1 && (i != 0 || this.chardata != 93 || z3)) {
                int iProcessCIinCharacterClass = this.chardata;
                boolean z4 = false;
                if (i == 10) {
                    switch (iProcessCIinCharacterClass) {
                        case 67:
                        case 73:
                        case 99:
                        case 105:
                            iProcessCIinCharacterClass = processCIinCharacterClass(rangeTokenCreateRange, iProcessCIinCharacterClass);
                            if (iProcessCIinCharacterClass < 0) {
                                z4 = true;
                            }
                            break;
                        case 68:
                        case 83:
                        case 87:
                        case 100:
                        case 115:
                        case 119:
                            rangeTokenCreateRange.mergeRanges(getTokenForShorthand(iProcessCIinCharacterClass));
                            z4 = true;
                            break;
                        case 80:
                        case 112:
                            int i2 = this.offset;
                            RangeToken rangeTokenProcessBacksolidus_pP = processBacksolidus_pP(iProcessCIinCharacterClass);
                            if (rangeTokenProcessBacksolidus_pP == null) {
                                throw ex("parser.atom.5", i2);
                            }
                            rangeTokenCreateRange.mergeRanges(rangeTokenProcessBacksolidus_pP);
                            z4 = true;
                            break;
                        default:
                            iProcessCIinCharacterClass = decodeEscaped();
                            break;
                    }
                } else if (i == 20) {
                    int iIndexOf = this.regex.indexOf(58, this.offset);
                    if (iIndexOf < 0) {
                        throw ex("parser.cc.1", this.offset);
                    }
                    boolean z5 = true;
                    if (this.regex.charAt(this.offset) == '^') {
                        this.offset++;
                        z5 = false;
                    }
                    RangeToken range = Token.getRange(this.regex.substring(this.offset, iIndexOf), z5, isSet(512));
                    if (range == null) {
                        throw ex("parser.cc.3", this.offset);
                    }
                    rangeTokenCreateRange.mergeRanges(range);
                    z4 = true;
                    if (iIndexOf + 1 >= this.regexlen || this.regex.charAt(iIndexOf + 1) != ']') {
                        throw ex("parser.cc.1", iIndexOf);
                    }
                    this.offset = iIndexOf + 2;
                } else if (i == 24 && !z3) {
                    if (z2) {
                        z2 = false;
                        if (z) {
                            rangeTokenCreateRange = (RangeToken) Token.complementRanges(rangeTokenCreateRange);
                        } else {
                            rangeToken.subtractRanges(rangeTokenCreateRange);
                            rangeTokenCreateRange = rangeToken;
                        }
                    }
                    rangeTokenCreateRange.subtractRanges(parseCharacterClass(false));
                    if (read() != 0 || this.chardata != 93) {
                        throw ex("parser.cc.5", this.offset);
                    }
                }
                next();
                if (!z4) {
                    if (read() != 0 || this.chardata != 45) {
                        if (!isSet(2) || iProcessCIinCharacterClass > 65535) {
                            rangeTokenCreateRange.addRange(iProcessCIinCharacterClass, iProcessCIinCharacterClass);
                        } else {
                            addCaseInsensitiveChar(rangeTokenCreateRange, iProcessCIinCharacterClass);
                        }
                    } else {
                        if (i == 24) {
                            throw ex("parser.cc.8", this.offset - 1);
                        }
                        next();
                        int i3 = read();
                        if (i3 == 1) {
                            throw ex("parser.cc.2", this.offset);
                        }
                        if (i3 == 0 && this.chardata == 93) {
                            if (!isSet(2) || iProcessCIinCharacterClass > 65535) {
                                rangeTokenCreateRange.addRange(iProcessCIinCharacterClass, iProcessCIinCharacterClass);
                            } else {
                                addCaseInsensitiveChar(rangeTokenCreateRange, iProcessCIinCharacterClass);
                            }
                            rangeTokenCreateRange.addRange(45, 45);
                        } else {
                            int iDecodeEscaped = this.chardata;
                            if (i3 == 10) {
                                iDecodeEscaped = decodeEscaped();
                            }
                            next();
                            if (iProcessCIinCharacterClass > iDecodeEscaped) {
                                throw ex("parser.ope.3", this.offset - 1);
                            }
                            if (!isSet(2) || (iProcessCIinCharacterClass > 65535 && iDecodeEscaped > 65535)) {
                                rangeTokenCreateRange.addRange(iProcessCIinCharacterClass, iDecodeEscaped);
                            } else {
                                addCaseInsensitiveCharRange(rangeTokenCreateRange, iProcessCIinCharacterClass, iDecodeEscaped);
                            }
                        }
                    }
                }
                if (isSet(1024) && read() == 0 && this.chardata == 44) {
                    next();
                }
                z3 = false;
            }
        }
        RangeToken rangeToken2 = rangeTokenCreateRange;
        rangeToken2 = rangeTokenCreateRange;
        if (read() == 1) {
            throw ex("parser.cc.2", this.offset);
        }
        if (!z && z2) {
            rangeToken.subtractRanges(rangeTokenCreateRange);
            rangeToken2 = rangeToken;
        }
        rangeToken2.sortRanges();
        rangeToken2.compactRanges();
        setContext(0);
        next();
        return rangeToken2;
    }

    protected RangeToken parseSetOperations() throws ParseException {
        RangeToken tok = parseCharacterClass(false);
        while (true) {
            int type = read();
            if (type != 7) {
                int ch = this.chardata;
                if ((type == 0 && (ch == 45 || ch == 38)) || type == 4) {
                    next();
                    if (read() != 9) {
                        throw ex("parser.ope.1", this.offset - 1);
                    }
                    RangeToken t2 = parseCharacterClass(false);
                    if (type == 4) {
                        tok.mergeRanges(t2);
                    } else if (ch == 45) {
                        tok.subtractRanges(t2);
                    } else if (ch == 38) {
                        tok.intersectRanges(t2);
                    } else {
                        throw new RuntimeException("ASSERT");
                    }
                } else {
                    throw ex("parser.ope.2", this.offset - 1);
                }
            } else {
                next();
                return tok;
            }
        }
    }

    Token getTokenForShorthand(int ch) {
        switch (ch) {
            case 68:
                if (isSet(32)) {
                    Token tok = Token.getRange("Nd", false);
                    return tok;
                }
                Token tok2 = Token.token_not_0to9;
                return tok2;
            case 83:
                if (isSet(32)) {
                    Token tok3 = Token.getRange("IsSpace", false);
                    return tok3;
                }
                Token tok4 = Token.token_not_spaces;
                return tok4;
            case 87:
                if (isSet(32)) {
                    Token tok5 = Token.getRange("IsWord", false);
                    return tok5;
                }
                Token tok6 = Token.token_not_wordchars;
                return tok6;
            case 100:
                if (isSet(32)) {
                    Token tok7 = Token.getRange("Nd", true);
                    return tok7;
                }
                Token tok8 = Token.token_0to9;
                return tok8;
            case 115:
                if (isSet(32)) {
                    Token tok9 = Token.getRange("IsSpace", true);
                    return tok9;
                }
                Token tok10 = Token.token_spaces;
                return tok10;
            case 119:
                if (isSet(32)) {
                    Token tok11 = Token.getRange("IsWord", true);
                    return tok11;
                }
                Token tok12 = Token.token_wordchars;
                return tok12;
            default:
                throw new RuntimeException("Internal Error: shorthands: \\u" + Integer.toString(ch, 16));
        }
    }

    int decodeEscaped() throws ParseException {
        int v1;
        int v2;
        int v3;
        int v4;
        int v5;
        int v6;
        int v7;
        int v8;
        int v9;
        int v10;
        int v11;
        int v12;
        if (read() != 10) {
            throw ex("parser.next.1", this.offset - 1);
        }
        int c = this.chardata;
        switch (c) {
            case 65:
            case 90:
            case 122:
                throw ex("parser.descape.5", this.offset - 2);
            case 101:
                return 27;
            case 102:
                return 12;
            case 110:
                return 10;
            case 114:
                return 13;
            case 116:
                return 9;
            case 117:
                next();
                if (read() != 0 || (v7 = hexChar(this.chardata)) < 0) {
                    throw ex("parser.descape.1", this.offset - 1);
                }
                next();
                if (read() != 0 || (v8 = hexChar(this.chardata)) < 0) {
                    throw ex("parser.descape.1", this.offset - 1);
                }
                int uv = (v7 * 16) + v8;
                next();
                if (read() != 0 || (v9 = hexChar(this.chardata)) < 0) {
                    throw ex("parser.descape.1", this.offset - 1);
                }
                int uv2 = (uv * 16) + v9;
                next();
                if (read() != 0 || (v10 = hexChar(this.chardata)) < 0) {
                    throw ex("parser.descape.1", this.offset - 1);
                }
                return (uv2 * 16) + v10;
            case 118:
                next();
                if (read() != 0 || (v1 = hexChar(this.chardata)) < 0) {
                    throw ex("parser.descape.1", this.offset - 1);
                }
                next();
                if (read() != 0 || (v2 = hexChar(this.chardata)) < 0) {
                    throw ex("parser.descape.1", this.offset - 1);
                }
                int uv3 = (v1 * 16) + v2;
                next();
                if (read() != 0 || (v3 = hexChar(this.chardata)) < 0) {
                    throw ex("parser.descape.1", this.offset - 1);
                }
                int uv4 = (uv3 * 16) + v3;
                next();
                if (read() != 0 || (v4 = hexChar(this.chardata)) < 0) {
                    throw ex("parser.descape.1", this.offset - 1);
                }
                int uv5 = (uv4 * 16) + v4;
                next();
                if (read() != 0 || (v5 = hexChar(this.chardata)) < 0) {
                    throw ex("parser.descape.1", this.offset - 1);
                }
                int uv6 = (uv5 * 16) + v5;
                next();
                if (read() != 0 || (v6 = hexChar(this.chardata)) < 0) {
                    throw ex("parser.descape.1", this.offset - 1);
                }
                int uv7 = (uv6 * 16) + v6;
                if (uv7 > 1114111) {
                    throw ex("parser.descappe.4", this.offset - 1);
                }
                return uv7;
            case 120:
                next();
                if (read() != 0) {
                    throw ex("parser.descape.1", this.offset - 1);
                }
                if (this.chardata == 123) {
                    int uv8 = 0;
                    while (true) {
                        next();
                        if (read() != 0) {
                            throw ex("parser.descape.1", this.offset - 1);
                        }
                        int v13 = hexChar(this.chardata);
                        if (v13 >= 0) {
                            if (uv8 > uv8 * 16) {
                                throw ex("parser.descape.2", this.offset - 1);
                            }
                            uv8 = (uv8 * 16) + v13;
                        } else {
                            if (this.chardata != 125) {
                                throw ex("parser.descape.3", this.offset - 1);
                            }
                            if (uv8 > 1114111) {
                                throw ex("parser.descape.4", this.offset - 1);
                            }
                            return uv8;
                        }
                    }
                } else {
                    if (read() != 0 || (v11 = hexChar(this.chardata)) < 0) {
                        throw ex("parser.descape.1", this.offset - 1);
                    }
                    next();
                    if (read() != 0 || (v12 = hexChar(this.chardata)) < 0) {
                        throw ex("parser.descape.1", this.offset - 1);
                    }
                    int uv9 = (v11 * 16) + v12;
                    return uv9;
                }
                break;
            default:
                return c;
        }
    }

    private static final int hexChar(int ch) {
        if (ch < 48 || ch > 102) {
            return -1;
        }
        if (ch <= 57) {
            return ch - 48;
        }
        if (ch < 65) {
            return -1;
        }
        if (ch <= 70) {
            return (ch - 65) + 10;
        }
        if (ch >= 97) {
            return (ch - 97) + 10;
        }
        return -1;
    }

    protected static final void addCaseInsensitiveChar(RangeToken tok, int c) {
        int[] caseMap = CaseInsensitiveMap.get(c);
        tok.addRange(c, c);
        if (caseMap != null) {
            for (int i = 0; i < caseMap.length; i += 2) {
                tok.addRange(caseMap[i], caseMap[i]);
            }
        }
    }

    protected static final void addCaseInsensitiveCharRange(RangeToken tok, int start, int end) {
        int r1;
        int r2;
        if (start <= end) {
            r1 = start;
            r2 = end;
        } else {
            r1 = end;
            r2 = start;
        }
        tok.addRange(r1, r2);
        for (int ch = r1; ch <= r2; ch++) {
            int[] caseMap = CaseInsensitiveMap.get(ch);
            if (caseMap != null) {
                for (int i = 0; i < caseMap.length; i += 2) {
                    tok.addRange(caseMap[i], caseMap[i]);
                }
            }
        }
    }
}
