package mf.org.apache.xerces.impl.xpath.regex;

import java.io.Serializable;
import java.text.CharacterIterator;
import java.util.Locale;
import java.util.Stack;
import mf.org.apache.xerces.util.IntStack;

/* JADX INFO: loaded from: classes3.dex */
public class RegularExpression implements Serializable {
    static final int CARRIAGE_RETURN = 13;
    static final boolean DEBUG = false;
    static final int EXTENDED_COMMENT = 16;
    static final int IGNORE_CASE = 2;
    static final int LINE_FEED = 10;
    static final int LINE_SEPARATOR = 8232;
    static final int MULTIPLE_LINES = 8;
    static final int PARAGRAPH_SEPARATOR = 8233;
    static final int PROHIBIT_FIXED_STRING_OPTIMIZATION = 256;
    static final int PROHIBIT_HEAD_CHARACTER_OPTIMIZATION = 128;
    static final int SINGLE_LINE = 4;
    static final int SPECIAL_COMMA = 1024;
    static final int UNICODE_WORD_BOUNDARY = 64;
    static final int USE_UNICODE_CATEGORY = 32;
    private static final int WT_IGNORE = 0;
    private static final int WT_LETTER = 1;
    private static final int WT_OTHER = 2;
    static final int XMLSCHEMA_MODE = 512;
    private static final long serialVersionUID = 6242499334195006401L;
    transient Context context;
    transient RangeToken firstChar;
    transient String fixedString;
    transient boolean fixedStringOnly;
    transient int fixedStringOptions;
    transient BMPattern fixedStringTable;
    boolean hasBackReferences;
    transient int minlength;
    int nofparen;
    transient int numberOfClosures;
    transient Op operations;
    int options;
    String regex;
    Token tokentree;

    private synchronized void compile(Token tok) {
        if (this.operations == null) {
            this.numberOfClosures = 0;
            this.operations = compile(tok, null, false);
        }
    }

    private Op compile(Token tok, Op next, boolean reverse) {
        Op.ChildOp op;
        Op ret;
        switch (tok.type) {
            case 0:
                Op ret2 = Op.createChar(tok.getChar());
                ret2.next = next;
                return ret2;
            case 1:
                Op ret3 = next;
                if (!reverse) {
                    for (int i = tok.size() - 1; i >= 0; i--) {
                        ret3 = compile(tok.getChild(i), ret3, false);
                    }
                    return ret3;
                }
                for (int i2 = 0; i2 < tok.size(); i2++) {
                    ret3 = compile(tok.getChild(i2), ret3, true);
                }
                return ret3;
            case 2:
                Op.UnionOp uni = Op.createUnion(tok.size());
                for (int i3 = 0; i3 < tok.size(); i3++) {
                    uni.addElement(compile(tok.getChild(i3), next, reverse));
                }
                return uni;
            case 3:
            case 9:
                Token child = tok.getChild(0);
                int min = tok.getMin();
                int max = tok.getMax();
                if (min >= 0 && min == max) {
                    Op ret4 = next;
                    for (int i4 = 0; i4 < min; i4++) {
                        ret4 = compile(child, ret4, reverse);
                    }
                    return ret4;
                }
                if (min > 0 && max > 0) {
                    max -= min;
                }
                if (max > 0) {
                    ret = next;
                    for (int i5 = 0; i5 < max; i5++) {
                        Op.ChildOp q = Op.createQuestion(tok.type == 9);
                        q.next = next;
                        q.setChild(compile(child, ret, reverse));
                        ret = q;
                    }
                } else {
                    if (tok.type == 9) {
                        op = Op.createNonGreedyClosure();
                    } else {
                        int i6 = this.numberOfClosures;
                        this.numberOfClosures = i6 + 1;
                        op = Op.createClosure(i6);
                    }
                    op.next = next;
                    op.setChild(compile(child, op, reverse));
                    ret = op;
                }
                if (min > 0) {
                    for (int i7 = 0; i7 < min; i7++) {
                        ret = compile(child, ret, reverse);
                    }
                    return ret;
                }
                return ret;
            case 4:
            case 5:
                Op ret5 = Op.createRange(tok);
                ret5.next = next;
                return ret5;
            case 6:
                if (tok.getParenNumber() == 0) {
                    Op ret6 = compile(tok.getChild(0), next, reverse);
                    return ret6;
                }
                if (reverse) {
                    Op ret7 = Op.createCapture(-tok.getParenNumber(), compile(tok.getChild(0), Op.createCapture(tok.getParenNumber(), next), reverse));
                    return ret7;
                }
                Op ret8 = Op.createCapture(tok.getParenNumber(), compile(tok.getChild(0), Op.createCapture(-tok.getParenNumber(), next), reverse));
                return ret8;
            case 7:
                return next;
            case 8:
                Op ret9 = Op.createAnchor(tok.getChar());
                ret9.next = next;
                return ret9;
            case 10:
                Op ret10 = Op.createString(tok.getString());
                ret10.next = next;
                return ret10;
            case 11:
                Op ret11 = Op.createDot();
                ret11.next = next;
                return ret11;
            case 12:
                Op ret12 = Op.createBackReference(tok.getReferenceNumber());
                ret12.next = next;
                return ret12;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            default:
                throw new RuntimeException("Unknown token type: " + tok.type);
            case 20:
                Op ret13 = Op.createLook(20, next, compile(tok.getChild(0), null, false));
                return ret13;
            case 21:
                Op ret14 = Op.createLook(21, next, compile(tok.getChild(0), null, false));
                return ret14;
            case 22:
                Op ret15 = Op.createLook(22, next, compile(tok.getChild(0), null, true));
                return ret15;
            case 23:
                Op ret16 = Op.createLook(23, next, compile(tok.getChild(0), null, true));
                return ret16;
            case 24:
                Op ret17 = Op.createIndependent(next, compile(tok.getChild(0), null, reverse));
                return ret17;
            case 25:
                Op ret18 = Op.createModifier(next, compile(tok.getChild(0), null, reverse), ((Token.ModifierToken) tok).getOptions(), ((Token.ModifierToken) tok).getOptionsMask());
                return ret18;
            case 26:
                Token.ConditionToken ctok = (Token.ConditionToken) tok;
                int ref = ctok.refNumber;
                Op condition = ctok.condition == null ? null : compile(ctok.condition, null, reverse);
                Op yes = compile(ctok.yes, next, reverse);
                Op no = ctok.no == null ? null : compile(ctok.no, next, reverse);
                Op ret19 = Op.createCondition(next, ref, condition, yes, no);
                return ret19;
        }
    }

    public boolean matches(char[] target) {
        return matches(target, 0, target.length, (Match) null);
    }

    public boolean matches(char[] target, int start, int end) {
        return matches(target, start, end, (Match) null);
    }

    public boolean matches(char[] target, Match match) {
        return matches(target, 0, target.length, match);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean matches(char[] cArr, int i, int i2, Match match) {
        Context context;
        int i3;
        synchronized (this) {
            if (this.operations == null) {
                prepare();
            }
            if (this.context == null) {
                this.context = new Context();
            }
        }
        synchronized (this.context) {
            context = this.context.inuse ? new Context() : this.context;
            context.reset(cArr, i, i2, this.numberOfClosures);
        }
        if (match != null) {
            match.setNumberOfGroups(this.nofparen);
            match.setSource(cArr);
        } else if (this.hasBackReferences) {
            match = new Match();
            match.setNumberOfGroups(this.nofparen);
        }
        context.match = match;
        if (isSet(this.options, 512)) {
            int iMatch = match(context, this.operations, context.start, 1, this.options);
            if (iMatch == context.limit) {
                if (context.match != null) {
                    context.match.setBeginning(0, context.start);
                    context.match.setEnd(0, iMatch);
                }
                context.setInUse(false);
                return true;
            }
            return false;
        }
        if (this.fixedStringOnly) {
            int iMatches = this.fixedStringTable.matches(cArr, context.start, context.limit);
            if (iMatches >= 0) {
                if (context.match != null) {
                    context.match.setBeginning(0, iMatches);
                    context.match.setEnd(0, this.fixedString.length() + iMatches);
                }
                context.setInUse(false);
                return true;
            }
            context.setInUse(false);
            return false;
        }
        if (this.fixedString != null && this.fixedStringTable.matches(cArr, context.start, context.limit) < 0) {
            context.setInUse(false);
            return false;
        }
        int i4 = context.limit - this.minlength;
        int iMatch2 = -1;
        if (this.operations != null && this.operations.type == 7 && this.operations.getChild().type == 0) {
            if (isSet(this.options, 4)) {
                int i5 = context.start;
                iMatch2 = match(context, this.operations, context.start, 1, this.options);
                i3 = i5;
            } else {
                boolean z = true;
                i3 = context.start;
                while (i3 <= i4) {
                    if (isEOLChar(cArr[i3])) {
                        z = true;
                    } else {
                        if (z && (iMatch2 = match(context, this.operations, i3, 1, this.options)) >= 0) {
                            break;
                        }
                        z = false;
                    }
                    i3++;
                }
            }
        } else if (this.firstChar != null) {
            RangeToken rangeToken = this.firstChar;
            i3 = context.start;
            while (i3 <= i4) {
                char c = cArr[i3];
                boolean zIsHighSurrogate = REUtil.isHighSurrogate(c);
                int iComposeFromSurrogates = c;
                if (zIsHighSurrogate) {
                    iComposeFromSurrogates = c;
                    if (i3 + 1 < context.limit) {
                        iComposeFromSurrogates = REUtil.composeFromSurrogates(c, cArr[i3 + 1]);
                    }
                }
                if (rangeToken.match(iComposeFromSurrogates) && (iMatch2 = match(context, this.operations, i3, 1, this.options)) >= 0) {
                    break;
                }
                i3++;
            }
        } else {
            i3 = context.start;
            while (i3 <= i4) {
                iMatch2 = match(context, this.operations, i3, 1, this.options);
                if (iMatch2 >= 0) {
                    break;
                }
                i3++;
            }
        }
        if (iMatch2 >= 0) {
            if (context.match != null) {
                context.match.setBeginning(0, i3);
                context.match.setEnd(0, iMatch2);
            }
            context.setInUse(false);
            return true;
        }
        context.setInUse(false);
        return false;
    }

    public boolean matches(String target) {
        return matches(target, 0, target.length(), (Match) null);
    }

    public boolean matches(String target, int start, int end) {
        return matches(target, start, end, (Match) null);
    }

    public boolean matches(String target, Match match) {
        return matches(target, 0, target.length(), match);
    }

    public boolean matches(String target, int start, int end, Match match) {
        Context con;
        int matchStart;
        synchronized (this) {
            if (this.operations == null) {
                prepare();
            }
            if (this.context == null) {
                this.context = new Context();
            }
        }
        synchronized (this.context) {
            con = this.context.inuse ? new Context() : this.context;
            con.reset(target, start, end, this.numberOfClosures);
        }
        if (match != null) {
            match.setNumberOfGroups(this.nofparen);
            match.setSource(target);
        } else if (this.hasBackReferences) {
            match = new Match();
            match.setNumberOfGroups(this.nofparen);
        }
        con.match = match;
        if (isSet(this.options, 512)) {
            int matchEnd = match(con, this.operations, con.start, 1, this.options);
            if (matchEnd == con.limit) {
                if (con.match != null) {
                    con.match.setBeginning(0, con.start);
                    con.match.setEnd(0, matchEnd);
                }
                con.setInUse(false);
                return true;
            }
            return false;
        }
        if (this.fixedStringOnly) {
            int o = this.fixedStringTable.matches(target, con.start, con.limit);
            if (o >= 0) {
                if (con.match != null) {
                    con.match.setBeginning(0, o);
                    con.match.setEnd(0, this.fixedString.length() + o);
                }
                con.setInUse(false);
                return true;
            }
            con.setInUse(false);
            return false;
        }
        if (this.fixedString != null && this.fixedStringTable.matches(target, con.start, con.limit) < 0) {
            con.setInUse(false);
            return false;
        }
        int limit = con.limit - this.minlength;
        int matchEnd2 = -1;
        if (this.operations != null && this.operations.type == 7 && this.operations.getChild().type == 0) {
            if (isSet(this.options, 4)) {
                int matchStart2 = con.start;
                matchEnd2 = match(con, this.operations, con.start, 1, this.options);
                matchStart = matchStart2;
            } else {
                boolean previousIsEOL = true;
                matchStart = con.start;
                while (matchStart <= limit) {
                    if (isEOLChar(target.charAt(matchStart))) {
                        previousIsEOL = true;
                    } else {
                        if (previousIsEOL && (matchEnd2 = match(con, this.operations, matchStart, 1, this.options)) >= 0) {
                            break;
                        }
                        previousIsEOL = false;
                    }
                    matchStart++;
                }
            }
        } else if (this.firstChar != null) {
            RangeToken range = this.firstChar;
            matchStart = con.start;
            while (matchStart <= limit) {
                int ch = target.charAt(matchStart);
                if (REUtil.isHighSurrogate(ch) && matchStart + 1 < con.limit) {
                    ch = REUtil.composeFromSurrogates(ch, target.charAt(matchStart + 1));
                }
                if (range.match(ch) && (matchEnd2 = match(con, this.operations, matchStart, 1, this.options)) >= 0) {
                    break;
                }
                matchStart++;
            }
        } else {
            matchStart = con.start;
            while (matchStart <= limit) {
                matchEnd2 = match(con, this.operations, matchStart, 1, this.options);
                if (matchEnd2 >= 0) {
                    break;
                }
                matchStart++;
            }
        }
        if (matchEnd2 >= 0) {
            if (con.match != null) {
                con.match.setBeginning(0, matchStart);
                con.match.setEnd(0, matchEnd2);
            }
            con.setInUse(false);
            return true;
        }
        con.setInUse(false);
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:250:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x04b9 A[SYNTHETIC] */
    private int match(Context con, Op op, int offset, int dx, int opts) {
        int retValue;
        Op op2;
        ExpressionTarget target = con.target;
        Stack opStack = new Stack();
        IntStack dataStack = new IntStack();
        boolean isSetIgnoreCase = isSet(opts, 2);
        boolean returned = false;
        while (true) {
            if (op == null || offset > con.limit || offset < con.start) {
                if (op == null) {
                    retValue = (!isSet(opts, 512) || offset == con.limit) ? offset : -1;
                } else {
                    retValue = -1;
                }
                returned = true;
            } else {
                retValue = -1;
                switch (op.type) {
                    case 0:
                        int o1 = dx > 0 ? offset : offset - 1;
                        if (o1 >= con.limit || o1 < 0) {
                            returned = true;
                        } else {
                            if (isSet(opts, 4)) {
                                if (REUtil.isHighSurrogate(target.charAt(o1)) && o1 + dx >= 0 && o1 + dx < con.limit) {
                                    o1 += dx;
                                }
                            } else {
                                int ch = target.charAt(o1);
                                if (REUtil.isHighSurrogate(ch) && o1 + dx >= 0 && o1 + dx < con.limit) {
                                    o1 += dx;
                                    ch = REUtil.composeFromSurrogates(ch, target.charAt(o1));
                                }
                                if (isEOLChar(ch)) {
                                    returned = true;
                                }
                            }
                            offset = dx > 0 ? o1 + 1 : o1;
                            op = op.next;
                        }
                        break;
                    case 1:
                        int o2 = dx > 0 ? offset : offset - 1;
                        if (o2 >= con.limit || o2 < 0 || !matchChar(op.getData(), target.charAt(o2), isSetIgnoreCase)) {
                            returned = true;
                        } else {
                            offset += dx;
                            op = op.next;
                        }
                        break;
                    case 2:
                    case 12:
                    case 13:
                    case 14:
                    case 17:
                    case 18:
                    case 19:
                    default:
                        throw new RuntimeException("Unknown operation type: " + op.type);
                    case 3:
                    case 4:
                        int o3 = dx > 0 ? offset : offset - 1;
                        if (o3 >= con.limit || o3 < 0) {
                            returned = true;
                        } else {
                            int ch2 = target.charAt(offset);
                            if (REUtil.isHighSurrogate(ch2) && o3 + dx < con.limit && o3 + dx >= 0) {
                                o3 += dx;
                                ch2 = REUtil.composeFromSurrogates(ch2, target.charAt(o3));
                            }
                            RangeToken tok = op.getToken();
                            if (!tok.match(ch2)) {
                                returned = true;
                            } else {
                                offset = dx > 0 ? o3 + 1 : o3;
                                op = op.next;
                            }
                        }
                        break;
                    case 5:
                        if (!matchAnchor(target, op, con, offset, opts)) {
                            returned = true;
                        } else {
                            op = op.next;
                        }
                        break;
                    case 6:
                        String literal = op.getString();
                        int literallen = literal.length();
                        if (dx > 0) {
                            if (!target.regionMatches(isSetIgnoreCase, offset, con.limit, literal, literallen)) {
                                returned = true;
                            } else {
                                offset += literallen;
                                op = op.next;
                            }
                        } else if (!target.regionMatches(isSetIgnoreCase, offset - literallen, con.limit, literal, literallen)) {
                            returned = true;
                        } else {
                            offset -= literallen;
                            op = op.next;
                        }
                        break;
                    case 7:
                        int id = op.getData();
                        if (con.closureContexts[id].contains(offset)) {
                            returned = true;
                        } else {
                            con.closureContexts[id].addOffset(offset);
                            opStack.push(op);
                            dataStack.push(offset);
                            op = op.getChild();
                        }
                        break;
                    case 8:
                    case 10:
                        opStack.push(op);
                        dataStack.push(offset);
                        op = op.next;
                        break;
                    case 9:
                        opStack.push(op);
                        dataStack.push(offset);
                        op = op.getChild();
                        break;
                    case 11:
                        if (op.size() == 0) {
                            returned = true;
                        } else {
                            opStack.push(op);
                            dataStack.push(0);
                            dataStack.push(offset);
                            op = op.elementAt(0);
                        }
                        break;
                    case 15:
                        int refno = op.getData();
                        if (con.match != null) {
                            if (refno > 0) {
                                dataStack.push(con.match.getBeginning(refno));
                                con.match.setBeginning(refno, offset);
                            } else {
                                int index = -refno;
                                dataStack.push(con.match.getEnd(index));
                                con.match.setEnd(index, offset);
                            }
                            opStack.push(op);
                            dataStack.push(offset);
                        }
                        op = op.next;
                        break;
                    case 16:
                        int refno2 = op.getData();
                        if (refno2 <= 0 || refno2 >= this.nofparen) {
                            throw new RuntimeException("Internal Error: Reference number must be more than zero: " + refno2);
                        }
                        if (con.match.getBeginning(refno2) < 0 || con.match.getEnd(refno2) < 0) {
                            returned = true;
                        } else {
                            int o4 = con.match.getBeginning(refno2);
                            int literallen2 = con.match.getEnd(refno2) - o4;
                            if (dx > 0) {
                                if (!target.regionMatches(isSetIgnoreCase, offset, con.limit, o4, literallen2)) {
                                    returned = true;
                                } else {
                                    offset += literallen2;
                                    op = op.next;
                                }
                            } else if (!target.regionMatches(isSetIgnoreCase, offset - literallen2, con.limit, o4, literallen2)) {
                                returned = true;
                            } else {
                                offset -= literallen2;
                                op = op.next;
                            }
                        }
                        break;
                        break;
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        opStack.push(op);
                        dataStack.push(dx);
                        dataStack.push(offset);
                        dx = (op.type == 20 || op.type == 21) ? 1 : -1;
                        op = op.getChild();
                        break;
                    case 24:
                        opStack.push(op);
                        dataStack.push(offset);
                        op = op.getChild();
                        break;
                    case 25:
                        int localopts = opts;
                        int localopts2 = (localopts | op.getData()) & (op.getData2() ^ (-1));
                        opStack.push(op);
                        dataStack.push(opts);
                        dataStack.push(offset);
                        opts = localopts2;
                        op = op.getChild();
                        break;
                    case 26:
                        Op.ConditionOp cop = (Op.ConditionOp) op;
                        if (cop.refNumber > 0) {
                            if (cop.refNumber >= this.nofparen) {
                                throw new RuntimeException("Internal Error: Reference number must be more than zero: " + cop.refNumber);
                            }
                            if (con.match.getBeginning(cop.refNumber) >= 0 && con.match.getEnd(cop.refNumber) >= 0) {
                                op = cop.yes;
                            } else if (cop.no != null) {
                                op = cop.no;
                            } else {
                                op = cop.next;
                            }
                        } else {
                            opStack.push(op);
                            dataStack.push(offset);
                            op = cop.condition;
                        }
                        break;
                }
            }
            while (returned) {
                if (opStack.isEmpty()) {
                    return retValue;
                }
                op = (Op) opStack.pop();
                offset = dataStack.pop();
                switch (op.type) {
                    case 7:
                    case 9:
                        if (retValue < 0) {
                            op = op.next;
                            returned = false;
                        }
                        break;
                    case 8:
                    case 10:
                        if (retValue < 0) {
                            op = op.getChild();
                            returned = false;
                        }
                        break;
                    case 11:
                        int unionIndex = dataStack.pop();
                        if (retValue < 0) {
                            int unionIndex2 = unionIndex + 1;
                            if (unionIndex2 < op.size()) {
                                opStack.push(op);
                                dataStack.push(unionIndex2);
                                dataStack.push(offset);
                                op = op.elementAt(unionIndex2);
                                returned = false;
                            } else {
                                retValue = -1;
                            }
                        }
                        break;
                    case 15:
                        int refno3 = op.getData();
                        int saved = dataStack.pop();
                        if (retValue < 0) {
                            if (refno3 > 0) {
                                con.match.setBeginning(refno3, saved);
                            } else {
                                con.match.setEnd(-refno3, saved);
                            }
                        }
                        break;
                    case 20:
                    case 22:
                        dx = dataStack.pop();
                        if (retValue >= 0) {
                            op = op.next;
                            returned = false;
                        }
                        retValue = -1;
                        break;
                    case 21:
                    case 23:
                        dx = dataStack.pop();
                        if (retValue < 0) {
                            op = op.next;
                            returned = false;
                        }
                        retValue = -1;
                        break;
                    case 24:
                        if (retValue >= 0) {
                            offset = retValue;
                            op = op.next;
                            returned = false;
                        }
                        break;
                    case 25:
                        opts = dataStack.pop();
                        if (retValue >= 0) {
                            offset = retValue;
                            op = op.next;
                            returned = false;
                        }
                        break;
                    case 26:
                        Op.ConditionOp cop2 = (Op.ConditionOp) op;
                        if (retValue >= 0) {
                            op2 = cop2.yes;
                        } else if (cop2.no != null) {
                            op2 = cop2.no;
                        } else {
                            op2 = cop2.next;
                        }
                        op = op2;
                        returned = false;
                        break;
                }
            }
        }
    }

    private boolean matchChar(int ch, int other, boolean ignoreCase) {
        if (ignoreCase) {
            return matchIgnoreCase(ch, other);
        }
        return ch == other;
    }

    boolean matchAnchor(ExpressionTarget target, Op op, Context con, int offset, int opts) {
        boolean go;
        int after;
        switch (op.getData()) {
            case 36:
                if (isSet(opts, 8)) {
                    if (offset != con.limit) {
                        return offset < con.limit && isEOLChar(target.charAt(offset));
                    }
                    return true;
                }
                if (offset == con.limit) {
                    return true;
                }
                if (offset + 1 == con.limit && isEOLChar(target.charAt(offset))) {
                    return true;
                }
                return offset + 2 == con.limit && target.charAt(offset) == '\r' && target.charAt(offset + 1) == '\n';
            case 60:
                return con.length != 0 && offset != con.limit && getWordType(target, con.start, con.limit, offset, opts) == 1 && getPreviousWordType(target, con.start, con.limit, offset, opts) == 2;
            case 62:
                return con.length != 0 && offset != con.start && getWordType(target, con.start, con.limit, offset, opts) == 2 && getPreviousWordType(target, con.start, con.limit, offset, opts) == 1;
            case 64:
                if (offset != con.start) {
                    return offset > con.start && isEOLChar(target.charAt(offset + (-1)));
                }
                return true;
            case 65:
                return offset == con.start;
            case 66:
                if (con.length == 0) {
                    go = true;
                } else {
                    int after2 = getWordType(target, con.start, con.limit, offset, opts);
                    go = after2 == 0 || after2 == getPreviousWordType(target, con.start, con.limit, offset, opts);
                }
                return go;
            case 90:
                if (offset == con.limit) {
                    return true;
                }
                if (offset + 1 == con.limit && isEOLChar(target.charAt(offset))) {
                    return true;
                }
                return offset + 2 == con.limit && target.charAt(offset) == '\r' && target.charAt(offset + 1) == '\n';
            case 94:
                if (!isSet(opts, 8)) {
                    return offset == con.start;
                }
                if (offset != con.start) {
                    return offset > con.start && offset < con.limit && isEOLChar(target.charAt(offset + (-1)));
                }
                return true;
            case 98:
                if (con.length == 0 || (after = getWordType(target, con.start, con.limit, offset, opts)) == 0) {
                    return false;
                }
                int before = getPreviousWordType(target, con.start, con.limit, offset, opts);
                return after != before;
            case 122:
                return offset == con.limit;
            default:
                return true;
        }
    }

    private static final int getPreviousWordType(ExpressionTarget target, int begin, int end, int offset, int opts) {
        int offset2 = offset - 1;
        int ret = getWordType(target, begin, end, offset2, opts);
        while (ret == 0) {
            offset2--;
            ret = getWordType(target, begin, end, offset2, opts);
        }
        return ret;
    }

    private static final int getWordType(ExpressionTarget target, int begin, int end, int offset, int opts) {
        if (offset < begin || offset >= end) {
            return 2;
        }
        return getWordType0(target.charAt(offset), opts);
    }

    public boolean matches(CharacterIterator target) {
        return matches(target, (Match) null);
    }

    public boolean matches(CharacterIterator target, Match match) {
        Context con;
        int matchStart;
        int start = target.getBeginIndex();
        int end = target.getEndIndex();
        synchronized (this) {
            if (this.operations == null) {
                prepare();
            }
            if (this.context == null) {
                this.context = new Context();
            }
        }
        synchronized (this.context) {
            con = this.context.inuse ? new Context() : this.context;
            con.reset(target, start, end, this.numberOfClosures);
        }
        if (match != null) {
            match.setNumberOfGroups(this.nofparen);
            match.setSource(target);
        } else if (this.hasBackReferences) {
            match = new Match();
            match.setNumberOfGroups(this.nofparen);
        }
        con.match = match;
        if (isSet(this.options, 512)) {
            int matchEnd = match(con, this.operations, con.start, 1, this.options);
            if (matchEnd == con.limit) {
                if (con.match != null) {
                    con.match.setBeginning(0, con.start);
                    con.match.setEnd(0, matchEnd);
                }
                con.setInUse(false);
                return true;
            }
            return false;
        }
        if (this.fixedStringOnly) {
            int o = this.fixedStringTable.matches(target, con.start, con.limit);
            if (o >= 0) {
                if (con.match != null) {
                    con.match.setBeginning(0, o);
                    con.match.setEnd(0, this.fixedString.length() + o);
                }
                con.setInUse(false);
                return true;
            }
            con.setInUse(false);
            return false;
        }
        if (this.fixedString != null && this.fixedStringTable.matches(target, con.start, con.limit) < 0) {
            con.setInUse(false);
            return false;
        }
        int limit = con.limit - this.minlength;
        int matchEnd2 = -1;
        if (this.operations != null && this.operations.type == 7 && this.operations.getChild().type == 0) {
            if (isSet(this.options, 4)) {
                int matchStart2 = con.start;
                matchEnd2 = match(con, this.operations, con.start, 1, this.options);
                matchStart = matchStart2;
            } else {
                boolean previousIsEOL = true;
                matchStart = con.start;
                while (matchStart <= limit) {
                    if (isEOLChar(target.setIndex(matchStart))) {
                        previousIsEOL = true;
                    } else {
                        if (previousIsEOL && (matchEnd2 = match(con, this.operations, matchStart, 1, this.options)) >= 0) {
                            break;
                        }
                        previousIsEOL = false;
                    }
                    matchStart++;
                }
            }
        } else if (this.firstChar != null) {
            RangeToken range = this.firstChar;
            matchStart = con.start;
            while (matchStart <= limit) {
                int ch = target.setIndex(matchStart);
                if (REUtil.isHighSurrogate(ch) && matchStart + 1 < con.limit) {
                    ch = REUtil.composeFromSurrogates(ch, target.setIndex(matchStart + 1));
                }
                if (range.match(ch) && (matchEnd2 = match(con, this.operations, matchStart, 1, this.options)) >= 0) {
                    break;
                }
                matchStart++;
            }
        } else {
            matchStart = con.start;
            while (matchStart <= limit) {
                matchEnd2 = match(con, this.operations, matchStart, 1, this.options);
                if (matchEnd2 >= 0) {
                    break;
                }
                matchStart++;
            }
        }
        if (matchEnd2 >= 0) {
            if (con.match != null) {
                con.match.setBeginning(0, matchStart);
                con.match.setEnd(0, matchEnd2);
            }
            con.setInUse(false);
            return true;
        }
        con.setInUse(false);
        return false;
    }

    static abstract class ExpressionTarget {
        abstract char charAt(int i);

        abstract boolean regionMatches(boolean z, int i, int i2, int i3, int i4);

        abstract boolean regionMatches(boolean z, int i, int i2, String str, int i3);

        ExpressionTarget() {
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class StringTarget extends ExpressionTarget {
        private String target;

        StringTarget(String target) {
            this.target = target;
        }

        final void resetTarget(String target) {
            this.target = target;
        }

        @Override // mf.org.apache.xerces.impl.xpath.regex.RegularExpression.ExpressionTarget
        final char charAt(int index) {
            return this.target.charAt(index);
        }

        @Override // mf.org.apache.xerces.impl.xpath.regex.RegularExpression.ExpressionTarget
        final boolean regionMatches(boolean ignoreCase, int offset, int limit, String part, int partlen) {
            if (limit - offset < partlen) {
                return false;
            }
            return ignoreCase ? this.target.regionMatches(true, offset, part, 0, partlen) : this.target.regionMatches(offset, part, 0, partlen);
        }

        @Override // mf.org.apache.xerces.impl.xpath.regex.RegularExpression.ExpressionTarget
        final boolean regionMatches(boolean ignoreCase, int offset, int limit, int offset2, int partlen) {
            if (limit - offset < partlen) {
                return false;
            }
            return ignoreCase ? this.target.regionMatches(true, offset, this.target, offset2, partlen) : this.target.regionMatches(offset, this.target, offset2, partlen);
        }
    }

    static final class CharArrayTarget extends ExpressionTarget {
        char[] target;

        CharArrayTarget(char[] target) {
            this.target = target;
        }

        final void resetTarget(char[] target) {
            this.target = target;
        }

        @Override // mf.org.apache.xerces.impl.xpath.regex.RegularExpression.ExpressionTarget
        char charAt(int index) {
            return this.target[index];
        }

        @Override // mf.org.apache.xerces.impl.xpath.regex.RegularExpression.ExpressionTarget
        final boolean regionMatches(boolean ignoreCase, int offset, int limit, String part, int partlen) {
            if (offset < 0 || limit - offset < partlen) {
                return false;
            }
            return ignoreCase ? regionMatchesIgnoreCase(offset, limit, part, partlen) : regionMatches(offset, limit, part, partlen);
        }

        private final boolean regionMatches(int offset, int limit, String part, int partlen) {
            int i;
            int offset2;
            int i2 = 0;
            do {
                i = i2;
                int partlen2 = partlen;
                offset2 = offset;
                partlen = partlen2 - 1;
                if (partlen2 <= 0) {
                    return true;
                }
                offset = offset2 + 1;
                i2 = i + 1;
            } while (this.target[offset2] == part.charAt(i));
            return false;
        }

        private final boolean regionMatchesIgnoreCase(int offset, int limit, String part, int partlen) {
            char uch1;
            char uch2;
            int i = 0;
            while (true) {
                int i2 = i;
                int partlen2 = partlen;
                int offset2 = offset;
                partlen = partlen2 - 1;
                if (partlen2 > 0) {
                    offset = offset2 + 1;
                    char ch1 = this.target[offset2];
                    i = i2 + 1;
                    char ch2 = part.charAt(i2);
                    if (ch1 != ch2 && (uch1 = Character.toUpperCase(ch1)) != (uch2 = Character.toUpperCase(ch2)) && Character.toLowerCase(uch1) != Character.toLowerCase(uch2)) {
                        return false;
                    }
                } else {
                    return true;
                }
            }
        }

        @Override // mf.org.apache.xerces.impl.xpath.regex.RegularExpression.ExpressionTarget
        final boolean regionMatches(boolean ignoreCase, int offset, int limit, int offset2, int partlen) {
            if (offset < 0 || limit - offset < partlen) {
                return false;
            }
            return ignoreCase ? regionMatchesIgnoreCase(offset, limit, offset2, partlen) : regionMatches(offset, limit, offset2, partlen);
        }

        private final boolean regionMatches(int offset, int limit, int offset2, int partlen) {
            int i;
            int offset3;
            int i2 = offset2;
            do {
                i = i2;
                int partlen2 = partlen;
                offset3 = offset;
                partlen = partlen2 - 1;
                if (partlen2 <= 0) {
                    return true;
                }
                offset = offset3 + 1;
                i2 = i + 1;
            } while (this.target[offset3] == this.target[i]);
            return false;
        }

        private final boolean regionMatchesIgnoreCase(int offset, int limit, int offset2, int partlen) {
            char uch1;
            char uch2;
            int i = offset2;
            while (true) {
                int i2 = i;
                int partlen2 = partlen;
                int offset3 = offset;
                partlen = partlen2 - 1;
                if (partlen2 > 0) {
                    offset = offset3 + 1;
                    char ch1 = this.target[offset3];
                    i = i2 + 1;
                    char ch2 = this.target[i2];
                    if (ch1 != ch2 && (uch1 = Character.toUpperCase(ch1)) != (uch2 = Character.toUpperCase(ch2)) && Character.toLowerCase(uch1) != Character.toLowerCase(uch2)) {
                        return false;
                    }
                } else {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class CharacterIteratorTarget extends ExpressionTarget {
        CharacterIterator target;

        CharacterIteratorTarget(CharacterIterator target) {
            this.target = target;
        }

        final void resetTarget(CharacterIterator target) {
            this.target = target;
        }

        @Override // mf.org.apache.xerces.impl.xpath.regex.RegularExpression.ExpressionTarget
        final char charAt(int index) {
            return this.target.setIndex(index);
        }

        @Override // mf.org.apache.xerces.impl.xpath.regex.RegularExpression.ExpressionTarget
        final boolean regionMatches(boolean ignoreCase, int offset, int limit, String part, int partlen) {
            if (offset < 0 || limit - offset < partlen) {
                return false;
            }
            return ignoreCase ? regionMatchesIgnoreCase(offset, limit, part, partlen) : regionMatches(offset, limit, part, partlen);
        }

        private final boolean regionMatches(int offset, int limit, String part, int partlen) {
            int i;
            int offset2;
            int i2 = 0;
            do {
                i = i2;
                int partlen2 = partlen;
                offset2 = offset;
                partlen = partlen2 - 1;
                if (partlen2 <= 0) {
                    return true;
                }
                offset = offset2 + 1;
                i2 = i + 1;
            } while (this.target.setIndex(offset2) == part.charAt(i));
            return false;
        }

        private final boolean regionMatchesIgnoreCase(int offset, int limit, String part, int partlen) {
            char uch1;
            char uch2;
            int i = 0;
            while (true) {
                int i2 = i;
                int partlen2 = partlen;
                int offset2 = offset;
                partlen = partlen2 - 1;
                if (partlen2 > 0) {
                    offset = offset2 + 1;
                    char ch1 = this.target.setIndex(offset2);
                    i = i2 + 1;
                    char ch2 = part.charAt(i2);
                    if (ch1 != ch2 && (uch1 = Character.toUpperCase(ch1)) != (uch2 = Character.toUpperCase(ch2)) && Character.toLowerCase(uch1) != Character.toLowerCase(uch2)) {
                        return false;
                    }
                } else {
                    return true;
                }
            }
        }

        @Override // mf.org.apache.xerces.impl.xpath.regex.RegularExpression.ExpressionTarget
        final boolean regionMatches(boolean ignoreCase, int offset, int limit, int offset2, int partlen) {
            if (offset < 0 || limit - offset < partlen) {
                return false;
            }
            return ignoreCase ? regionMatchesIgnoreCase(offset, limit, offset2, partlen) : regionMatches(offset, limit, offset2, partlen);
        }

        private final boolean regionMatches(int offset, int limit, int offset2, int partlen) {
            int i;
            int offset3;
            int i2 = offset2;
            do {
                i = i2;
                int partlen2 = partlen;
                offset3 = offset;
                partlen = partlen2 - 1;
                if (partlen2 <= 0) {
                    return true;
                }
                offset = offset3 + 1;
                i2 = i + 1;
            } while (this.target.setIndex(offset3) == this.target.setIndex(i));
            return false;
        }

        private final boolean regionMatchesIgnoreCase(int offset, int limit, int offset2, int partlen) {
            char uch1;
            char uch2;
            int i = offset2;
            while (true) {
                int i2 = i;
                int partlen2 = partlen;
                int offset3 = offset;
                partlen = partlen2 - 1;
                if (partlen2 > 0) {
                    offset = offset3 + 1;
                    char ch1 = this.target.setIndex(offset3);
                    i = i2 + 1;
                    char ch2 = this.target.setIndex(i2);
                    if (ch1 != ch2 && (uch1 = Character.toUpperCase(ch1)) != (uch2 = Character.toUpperCase(ch2)) && Character.toLowerCase(uch1) != Character.toLowerCase(uch2)) {
                        return false;
                    }
                } else {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class ClosureContext {
        int[] offsets = new int[4];
        int currentIndex = 0;

        ClosureContext() {
        }

        boolean contains(int offset) {
            for (int i = 0; i < this.currentIndex; i++) {
                if (this.offsets[i] == offset) {
                    return true;
                }
            }
            return false;
        }

        void reset() {
            this.currentIndex = 0;
        }

        void addOffset(int offset) {
            if (this.currentIndex == this.offsets.length) {
                this.offsets = expandOffsets();
            }
            int[] iArr = this.offsets;
            int i = this.currentIndex;
            this.currentIndex = i + 1;
            iArr[i] = offset;
        }

        private int[] expandOffsets() {
            int len = this.offsets.length;
            int newLen = len << 1;
            int[] newOffsets = new int[newLen];
            System.arraycopy(this.offsets, 0, newOffsets, 0, this.currentIndex);
            return newOffsets;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class Context {
        private CharArrayTarget charArrayTarget;
        private CharacterIteratorTarget characterIteratorTarget;
        ClosureContext[] closureContexts;
        boolean inuse = false;
        int length;
        int limit;
        Match match;
        int start;
        private StringTarget stringTarget;
        ExpressionTarget target;

        Context() {
        }

        private void resetCommon(int nofclosures) {
            this.length = this.limit - this.start;
            setInUse(true);
            this.match = null;
            if (this.closureContexts == null || this.closureContexts.length != nofclosures) {
                this.closureContexts = new ClosureContext[nofclosures];
            }
            for (int i = 0; i < nofclosures; i++) {
                if (this.closureContexts[i] == null) {
                    this.closureContexts[i] = new ClosureContext();
                } else {
                    this.closureContexts[i].reset();
                }
            }
        }

        void reset(CharacterIterator target, int start, int limit, int nofclosures) {
            if (this.characterIteratorTarget == null) {
                this.characterIteratorTarget = new CharacterIteratorTarget(target);
            } else {
                this.characterIteratorTarget.resetTarget(target);
            }
            this.target = this.characterIteratorTarget;
            this.start = start;
            this.limit = limit;
            resetCommon(nofclosures);
        }

        void reset(String target, int start, int limit, int nofclosures) {
            if (this.stringTarget == null) {
                this.stringTarget = new StringTarget(target);
            } else {
                this.stringTarget.resetTarget(target);
            }
            this.target = this.stringTarget;
            this.start = start;
            this.limit = limit;
            resetCommon(nofclosures);
        }

        void reset(char[] target, int start, int limit, int nofclosures) {
            if (this.charArrayTarget == null) {
                this.charArrayTarget = new CharArrayTarget(target);
            } else {
                this.charArrayTarget.resetTarget(target);
            }
            this.target = this.charArrayTarget;
            this.start = start;
            this.limit = limit;
            resetCommon(nofclosures);
        }

        synchronized void setInUse(boolean inUse) {
            this.inuse = inUse;
        }
    }

    void prepare() {
        compile(this.tokentree);
        this.minlength = this.tokentree.getMinLength();
        this.firstChar = null;
        if (!isSet(this.options, 128) && !isSet(this.options, 512)) {
            RangeToken firstChar = Token.createRange();
            int fresult = this.tokentree.analyzeFirstCharacter(firstChar, this.options);
            if (fresult == 1) {
                firstChar.compactRanges();
                this.firstChar = firstChar;
            }
        }
        if (this.operations != null && ((this.operations.type == 6 || this.operations.type == 1) && this.operations.next == null)) {
            this.fixedStringOnly = true;
            if (this.operations.type == 6) {
                this.fixedString = this.operations.getString();
            } else if (this.operations.getData() >= 65536) {
                this.fixedString = REUtil.decomposeToSurrogates(this.operations.getData());
            } else {
                char[] ac = {(char) this.operations.getData()};
                this.fixedString = new String(ac);
            }
            this.fixedStringOptions = this.options;
            this.fixedStringTable = new BMPattern(this.fixedString, 256, isSet(this.fixedStringOptions, 2));
            return;
        }
        if (!isSet(this.options, 256) && !isSet(this.options, 512)) {
            Token.FixedStringContainer container = new Token.FixedStringContainer();
            this.tokentree.findFixedString(container, this.options);
            this.fixedString = container.token == null ? null : container.token.getString();
            this.fixedStringOptions = container.options;
            if (this.fixedString != null && this.fixedString.length() < 2) {
                this.fixedString = null;
            }
            if (this.fixedString != null) {
                this.fixedStringTable = new BMPattern(this.fixedString, 256, isSet(this.fixedStringOptions, 2));
            }
        }
    }

    private static final boolean isSet(int options, int flag) {
        return (options & flag) == flag;
    }

    public RegularExpression(String regex) throws ParseException {
        this(regex, null);
    }

    public RegularExpression(String regex, String options) throws ParseException {
        this.hasBackReferences = false;
        this.operations = null;
        this.context = null;
        this.firstChar = null;
        this.fixedString = null;
        this.fixedStringTable = null;
        this.fixedStringOnly = false;
        setPattern(regex, options);
    }

    public RegularExpression(String regex, String options, Locale locale) throws ParseException {
        this.hasBackReferences = false;
        this.operations = null;
        this.context = null;
        this.firstChar = null;
        this.fixedString = null;
        this.fixedStringTable = null;
        this.fixedStringOnly = false;
        setPattern(regex, options, locale);
    }

    RegularExpression(String regex, Token tok, int parens, boolean hasBackReferences, int options) {
        this.hasBackReferences = false;
        this.operations = null;
        this.context = null;
        this.firstChar = null;
        this.fixedString = null;
        this.fixedStringTable = null;
        this.fixedStringOnly = false;
        this.regex = regex;
        this.tokentree = tok;
        this.nofparen = parens;
        this.options = options;
        this.hasBackReferences = hasBackReferences;
    }

    public void setPattern(String newPattern) throws ParseException {
        setPattern(newPattern, Locale.getDefault());
    }

    public void setPattern(String newPattern, Locale locale) throws ParseException {
        setPattern(newPattern, this.options, locale);
    }

    private void setPattern(String newPattern, int options, Locale locale) throws ParseException {
        this.regex = newPattern;
        this.options = options;
        RegexParser rp = isSet(this.options, 512) ? new ParserForXMLSchema(locale) : new RegexParser(locale);
        this.tokentree = rp.parse(this.regex, this.options);
        this.nofparen = rp.parennumber;
        this.hasBackReferences = rp.hasBackReferences;
        this.operations = null;
        this.context = null;
    }

    public void setPattern(String newPattern, String options) throws ParseException {
        setPattern(newPattern, options, Locale.getDefault());
    }

    public void setPattern(String newPattern, String options, Locale locale) throws ParseException {
        setPattern(newPattern, REUtil.parseOptions(options), locale);
    }

    public String getPattern() {
        return this.regex;
    }

    public String toString() {
        return this.tokentree.toString(this.options);
    }

    public String getOptions() {
        return REUtil.createOptionString(this.options);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof RegularExpression)) {
            return false;
        }
        RegularExpression r = (RegularExpression) obj;
        return this.regex.equals(r.regex) && this.options == r.options;
    }

    boolean equals(String pattern, int options) {
        return this.regex.equals(pattern) && this.options == options;
    }

    public int hashCode() {
        return (String.valueOf(this.regex) + "/" + getOptions()).hashCode();
    }

    public int getNumberOfGroups() {
        return this.nofparen;
    }

    private static final int getWordType0(char ch, int opts) {
        if (!isSet(opts, 64)) {
            if (isSet(opts, 32)) {
                return Token.getRange("IsWord", true).match(ch) ? 1 : 2;
            }
            return !isWordChar(ch) ? 2 : 1;
        }
        switch (Character.getType(ch)) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
            case 9:
            case 10:
            case 11:
                return 1;
            case 6:
            case 7:
            case 16:
                return 0;
            case 12:
            case 13:
            case 14:
            default:
                return 2;
            case 15:
                switch (ch) {
                    case '\t':
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                        return 2;
                    default:
                        return 0;
                }
        }
    }

    private static final boolean isEOLChar(int ch) {
        return ch == 10 || ch == 13 || ch == LINE_SEPARATOR || ch == PARAGRAPH_SEPARATOR;
    }

    private static final boolean isWordChar(int ch) {
        if (ch == 95) {
            return true;
        }
        if (ch >= 48 && ch <= 122) {
            if (ch <= 57) {
                return true;
            }
            if (ch < 65) {
                return false;
            }
            return ch <= 90 || ch >= 97;
        }
        return false;
    }

    private static final boolean matchIgnoreCase(int chardata, int ch) {
        if (chardata == ch) {
            return true;
        }
        if (chardata > 65535 || ch > 65535) {
            return false;
        }
        char uch1 = Character.toUpperCase((char) chardata);
        char uch2 = Character.toUpperCase((char) ch);
        return uch1 == uch2 || Character.toLowerCase(uch1) == Character.toLowerCase(uch2);
    }
}
