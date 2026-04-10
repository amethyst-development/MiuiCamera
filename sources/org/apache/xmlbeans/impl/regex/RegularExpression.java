package org.apache.xmlbeans.impl.regex;

import androidx.appcompat.widget.a;
import java.io.Serializable;
import java.text.CharacterIterator;
import org.apache.xmlbeans.impl.regex.Op;
import org.apache.xmlbeans.impl.regex.Token;

/* JADX INFO: loaded from: classes7.dex */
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RegularExpression(String str) throws ParseException {
        this.hasBackReferences = false;
        this.operations = null;
        this.context = null;
        this.firstChar = null;
        this.fixedString = null;
        this.fixedStringTable = null;
        this.fixedStringOnly = false;
        setPattern(str, (String) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private synchronized void compile(Token token) {
        if (this.operations != null) {
            return;
        }
        this.numberOfClosures = 0;
        this.operations = compile(token, null, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int getPreviousWordType(char[] cArr, int i10, int i11, int i12, int i13) {
        int i14 = i12 - 1;
        int wordType = getWordType(cArr, i10, i11, i14, i13);
        while (wordType == 0) {
            i14--;
            wordType = getWordType(cArr, i10, i11, i14, i13);
        }
        return wordType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int getWordType(char[] cArr, int i10, int i11, int i12, int i13) {
        if (i12 < i10 || i12 >= i11) {
            return 2;
        }
        return getWordType0(cArr[i12], i13);
    }

    private static final int getWordType0(char c6, int i10) {
        if (!isSet(i10, 64)) {
            return isSet(i10, 32) ? Token.getRange("IsWord", true).match(c6) ? 1 : 2 : isWordChar(c6) ? 1 : 2;
        }
        int type = Character.getType(c6);
        if (type == 15) {
            switch (c6) {
            }
        }
        if (type != 16) {
            switch (type) {
            }
        }
        return 0;
    }

    private static final boolean isEOLChar(int i10) {
        return i10 == 10 || i10 == 13 || i10 == LINE_SEPARATOR || i10 == PARAGRAPH_SEPARATOR;
    }

    private static final boolean isSet(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    private static final boolean isWordChar(int i10) {
        if (i10 == 95) {
            return true;
        }
        if (i10 < 48 || i10 > 122) {
            return false;
        }
        if (i10 <= 57) {
            return true;
        }
        if (i10 < 65) {
            return false;
        }
        return i10 <= 90 || i10 >= 97;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0091 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int matchCharArray(Context context, Op op, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int wordType;
        int wordType2;
        int i17;
        char[] cArr = context.charTarget;
        while (op != null) {
            int i18 = context.limit;
            if (i10 <= i18 && i10 >= context.start) {
                int i19 = op.type;
                if (i19 == 0) {
                    if (i11 <= 0) {
                        int i20 = i10 - 1;
                        if (i20 < i18 && i20 >= 0) {
                            char c6 = cArr[i20];
                            if (!isSet(i12, 4)) {
                                boolean zIsLowSurrogate = REUtil.isLowSurrogate(c6);
                                int iComposeFromSurrogates = c6;
                                if (zIsLowSurrogate) {
                                    iComposeFromSurrogates = c6;
                                    if (i10 - 2 >= 0) {
                                        i20 = i10 - 2;
                                        iComposeFromSurrogates = REUtil.composeFromSurrogates(cArr[i20], c6);
                                    }
                                }
                                if (!isEOLChar(iComposeFromSurrogates)) {
                                    return -1;
                                }
                            } else if (REUtil.isLowSurrogate(c6) && i10 - 2 >= 0) {
                                i20 = i10 - 2;
                            }
                            i10 = i20;
                        }
                    } else {
                        if (i10 >= i18) {
                            return -1;
                        }
                        char c10 = cArr[i10];
                        if (!isSet(i12, 4)) {
                            boolean zIsHighSurrogate = REUtil.isHighSurrogate(c10);
                            int iComposeFromSurrogates2 = c10;
                            if (zIsHighSurrogate) {
                                int i21 = i10 + 1;
                                iComposeFromSurrogates2 = c10;
                                if (i21 < context.limit) {
                                    i10 = i21;
                                    iComposeFromSurrogates2 = REUtil.composeFromSurrogates(c10, cArr[i21]);
                                }
                            }
                            if (isEOLChar(iComposeFromSurrogates2)) {
                                return -1;
                            }
                        } else if (REUtil.isHighSurrogate(c10) && (i17 = i10 + 1) < context.limit) {
                            i10 = i17;
                        }
                        i10++;
                    }
                    op = op.next;
                } else if (i19 != 1) {
                    if (i19 == 15) {
                        int data = op.getData();
                        Match match = context.match;
                        if (match != null && data > 0) {
                            int beginning = match.getBeginning(data);
                            context.match.setBeginning(data, i10);
                            int iMatchCharArray = matchCharArray(context, op.next, i10, i11, i12);
                            if (iMatchCharArray < 0) {
                                context.match.setBeginning(data, beginning);
                            }
                            return iMatchCharArray;
                        }
                        if (match != null && data < 0) {
                            int i22 = -data;
                            int end = match.getEnd(i22);
                            context.match.setEnd(i22, i10);
                            int iMatchCharArray2 = matchCharArray(context, op.next, i10, i11, i12);
                            if (iMatchCharArray2 < 0) {
                                context.match.setEnd(i22, end);
                            }
                            return iMatchCharArray2;
                        }
                        op = op.next;
                    } else if (i19 != 16) {
                        switch (i19) {
                            case 3:
                            case 4:
                                if (i11 <= 0) {
                                    int i23 = i10 - 1;
                                    if (i23 >= i18 || i23 < 0) {
                                        return -1;
                                    }
                                    char c11 = cArr[i23];
                                    boolean zIsLowSurrogate2 = REUtil.isLowSurrogate(c11);
                                    int iComposeFromSurrogates3 = c11;
                                    if (zIsLowSurrogate2) {
                                        iComposeFromSurrogates3 = c11;
                                        if (i10 - 2 >= 0) {
                                            i23 = i10 - 2;
                                            iComposeFromSurrogates3 = REUtil.composeFromSurrogates(cArr[i23], c11);
                                        }
                                    }
                                    RangeToken token = op.getToken();
                                    if (isSet(i12, 2)) {
                                        RangeToken caseInsensitiveToken = token.getCaseInsensitiveToken();
                                        if (!caseInsensitiveToken.match(iComposeFromSurrogates3)) {
                                            if (iComposeFromSurrogates3 >= 65536) {
                                                return -1;
                                            }
                                            char upperCase = Character.toUpperCase((char) iComposeFromSurrogates3);
                                            if (!caseInsensitiveToken.match(upperCase) && !caseInsensitiveToken.match(Character.toLowerCase(upperCase))) {
                                                return -1;
                                            }
                                        }
                                    } else if (!token.match(iComposeFromSurrogates3)) {
                                        return -1;
                                    }
                                    i10 = i23;
                                } else {
                                    if (i10 >= i18) {
                                        return -1;
                                    }
                                    char c12 = cArr[i10];
                                    boolean zIsHighSurrogate2 = REUtil.isHighSurrogate(c12);
                                    int iComposeFromSurrogates4 = c12;
                                    if (zIsHighSurrogate2) {
                                        int i24 = i10 + 1;
                                        iComposeFromSurrogates4 = c12;
                                        if (i24 < context.limit) {
                                            i10 = i24;
                                            iComposeFromSurrogates4 = REUtil.composeFromSurrogates(c12, cArr[i24]);
                                        }
                                    }
                                    RangeToken token2 = op.getToken();
                                    if (isSet(i12, 2)) {
                                        RangeToken caseInsensitiveToken2 = token2.getCaseInsensitiveToken();
                                        if (!caseInsensitiveToken2.match(iComposeFromSurrogates4)) {
                                            if (iComposeFromSurrogates4 >= 65536) {
                                                return -1;
                                            }
                                            char upperCase2 = Character.toUpperCase((char) iComposeFromSurrogates4);
                                            if (!caseInsensitiveToken2.match(upperCase2) && !caseInsensitiveToken2.match(Character.toLowerCase(upperCase2))) {
                                                return -1;
                                            }
                                        }
                                    } else if (!token2.match(iComposeFromSurrogates4)) {
                                        return -1;
                                    }
                                    i10++;
                                }
                                op = op.next;
                                break;
                            case 5:
                                int data2 = op.getData();
                                if (data2 != 36) {
                                    if (data2 != 60) {
                                        if (data2 != 62) {
                                            if (data2 == 90) {
                                                int i25 = context.limit;
                                                if (i10 != i25 && (((i16 = i10 + 1) != i25 || !isEOLChar(cArr[i10])) && (i10 + 2 != context.limit || cArr[i10] != '\r' || cArr[i16] != '\n'))) {
                                                    return -1;
                                                }
                                            } else if (data2 != 94) {
                                                if (data2 != 98) {
                                                    if (data2 != 122) {
                                                        switch (data2) {
                                                            case 64:
                                                                int i26 = context.start;
                                                                if (i10 != i26 && (i10 <= i26 || !isEOLChar(cArr[i10 - 1]))) {
                                                                    return -1;
                                                                }
                                                                break;
                                                            case 65:
                                                                if (i10 != context.start) {
                                                                    return -1;
                                                                }
                                                                break;
                                                            case 66:
                                                                if (context.length != 0 && (wordType2 = getWordType(cArr, context.start, context.limit, i10, i12)) != 0 && wordType2 != getPreviousWordType(cArr, context.start, context.limit, i10, i12)) {
                                                                    return -1;
                                                                }
                                                                break;
                                                        }
                                                    } else if (i10 != context.limit) {
                                                        return -1;
                                                    }
                                                } else if (context.length == 0 || (wordType = getWordType(cArr, context.start, context.limit, i10, i12)) == 0 || wordType == getPreviousWordType(cArr, context.start, context.limit, i10, i12)) {
                                                    return -1;
                                                }
                                            } else if (isSet(i12, 8)) {
                                                int i27 = context.start;
                                                if (i10 != i27 && (i10 <= i27 || !isEOLChar(cArr[i10 - 1]))) {
                                                    return -1;
                                                }
                                            } else if (i10 != context.start) {
                                                return -1;
                                            }
                                        } else if (context.length == 0 || i10 == (i15 = context.start) || getWordType(cArr, i15, context.limit, i10, i12) != 2 || getPreviousWordType(cArr, context.start, context.limit, i10, i12) != 1) {
                                            return -1;
                                        }
                                    } else if (context.length == 0 || i10 == (i14 = context.limit) || getWordType(cArr, context.start, i14, i10, i12) != 1 || getPreviousWordType(cArr, context.start, context.limit, i10, i12) != 2) {
                                        return -1;
                                    }
                                } else if (isSet(i12, 8)) {
                                    int i28 = context.limit;
                                    if (i10 != i28 && (i10 >= i28 || !isEOLChar(cArr[i10]))) {
                                        return -1;
                                    }
                                } else {
                                    int i29 = context.limit;
                                    if (i10 != i29 && (((i13 = i10 + 1) != i29 || !isEOLChar(cArr[i10])) && (i10 + 2 != context.limit || cArr[i10] != '\r' || cArr[i13] != '\n'))) {
                                        return -1;
                                    }
                                }
                                op = op.next;
                                break;
                            case 6:
                                String string = op.getString();
                                int length = string.length();
                                if (isSet(i12, 2)) {
                                    if (i11 > 0) {
                                        if (!regionMatchesIgnoreCase(cArr, i10, context.limit, string, length)) {
                                            return -1;
                                        }
                                        i10 += length;
                                        op = op.next;
                                    } else {
                                        i10 -= length;
                                        if (!regionMatchesIgnoreCase(cArr, i10, context.limit, string, length)) {
                                            return -1;
                                        }
                                        op = op.next;
                                    }
                                } else if (i11 > 0) {
                                    if (!regionMatches(cArr, i10, context.limit, string, length)) {
                                        return -1;
                                    }
                                    i10 += length;
                                    op = op.next;
                                } else {
                                    i10 -= length;
                                    if (!regionMatches(cArr, i10, context.limit, string, length)) {
                                        return -1;
                                    }
                                    op = op.next;
                                }
                                break;
                            case 7:
                                int data3 = op.getData();
                                if (data3 >= 0) {
                                    int[] iArr = context.offsets;
                                    int i30 = iArr[data3];
                                    if (i30 >= 0 && i30 == i10) {
                                        iArr[data3] = -1;
                                        op = op.next;
                                    } else {
                                        iArr[data3] = i10;
                                    }
                                    break;
                                }
                                int iMatchCharArray3 = matchCharArray(context, op.getChild(), i10, i11, i12);
                                if (data3 >= 0) {
                                    context.offsets[data3] = -1;
                                }
                                if (iMatchCharArray3 >= 0) {
                                    return iMatchCharArray3;
                                }
                                op = op.next;
                                break;
                                break;
                            case 8:
                            case 10:
                                int iMatchCharArray4 = matchCharArray(context, op.next, i10, i11, i12);
                                if (iMatchCharArray4 >= 0) {
                                    return iMatchCharArray4;
                                }
                                op = op.getChild();
                                break;
                                break;
                            case 9:
                                int iMatchCharArray5 = matchCharArray(context, op.getChild(), i10, i11, i12);
                                if (iMatchCharArray5 >= 0) {
                                    return iMatchCharArray5;
                                }
                                op = op.next;
                                break;
                                break;
                            case 11:
                                for (int i31 = 0; i31 < op.size(); i31++) {
                                    int iMatchCharArray6 = matchCharArray(context, op.elementAt(i31), i10, i11, i12);
                                    if (iMatchCharArray6 >= 0) {
                                        return iMatchCharArray6;
                                    }
                                }
                                return -1;
                            default:
                                switch (i19) {
                                    case 20:
                                        if (matchCharArray(context, op.getChild(), i10, 1, i12) < 0) {
                                            return -1;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 21:
                                        if (matchCharArray(context, op.getChild(), i10, 1, i12) >= 0) {
                                            return -1;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 22:
                                        if (matchCharArray(context, op.getChild(), i10, -1, i12) < 0) {
                                            return -1;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 23:
                                        if (matchCharArray(context, op.getChild(), i10, -1, i12) >= 0) {
                                            return -1;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 24:
                                        i10 = matchCharArray(context, op.getChild(), i10, i11, i12);
                                        if (i10 < 0) {
                                            return i10;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 25:
                                        i10 = matchCharArray(context, op.getChild(), i10, i11, (op.getData() | i12) & (~op.getData2()));
                                        if (i10 < 0) {
                                            return i10;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 26:
                                        Op.ConditionOp conditionOp = (Op.ConditionOp) op;
                                        int i32 = conditionOp.refNumber;
                                        if (i32 > 0) {
                                            if (i32 >= this.nofparen) {
                                                StringBuffer stringBuffer = new StringBuffer("Internal Error: Reference number must be more than zero: ");
                                                stringBuffer.append(conditionOp.refNumber);
                                                throw new RuntimeException(stringBuffer.toString());
                                            }
                                            if (context.match.getBeginning(i32) < 0 || context.match.getEnd(conditionOp.refNumber) < 0) {
                                                Op op2 = conditionOp.no;
                                                op = op2 == null ? op2 : conditionOp.next;
                                            } else {
                                                op = conditionOp.yes;
                                            }
                                            break;
                                        } else if (matchCharArray(context, conditionOp.condition, i10, i11, i12) >= 0) {
                                            op = conditionOp.yes;
                                            break;
                                        } else {
                                            Op op22 = conditionOp.no;
                                            if (op22 == null) {
                                            }
                                        }
                                        break;
                                    default:
                                        StringBuffer stringBuffer2 = new StringBuffer("Unknown operation type: ");
                                        stringBuffer2.append(op.type);
                                        throw new RuntimeException(stringBuffer2.toString());
                                }
                                break;
                        }
                    } else {
                        int data4 = op.getData();
                        if (data4 <= 0 || data4 >= this.nofparen) {
                            throw new RuntimeException(a.f("Internal Error: Reference number must be more than zero: ", data4));
                        }
                        if (context.match.getBeginning(data4) < 0 || context.match.getEnd(data4) < 0) {
                            return -1;
                        }
                        int beginning2 = context.match.getBeginning(data4);
                        int end2 = context.match.getEnd(data4) - beginning2;
                        if (isSet(i12, 2)) {
                            if (i11 > 0) {
                                if (!regionMatchesIgnoreCase(cArr, i10, context.limit, beginning2, end2)) {
                                    return -1;
                                }
                                i10 += end2;
                                op = op.next;
                            } else {
                                i10 -= end2;
                                if (!regionMatchesIgnoreCase(cArr, i10, context.limit, beginning2, end2)) {
                                    return -1;
                                }
                                op = op.next;
                            }
                        } else if (i11 > 0) {
                            if (!regionMatches(cArr, i10, context.limit, beginning2, end2)) {
                                return -1;
                            }
                            i10 += end2;
                            op = op.next;
                        } else {
                            i10 -= end2;
                            if (!regionMatches(cArr, i10, context.limit, beginning2, end2)) {
                                return -1;
                            }
                            op = op.next;
                        }
                    }
                } else if (isSet(i12, 2)) {
                    int data5 = op.getData();
                    if (i11 > 0) {
                        if (i10 >= context.limit || !matchIgnoreCase(data5, cArr[i10])) {
                            return -1;
                        }
                        i10++;
                        op = op.next;
                    } else {
                        i10--;
                        if (i10 >= context.limit || i10 < 0 || !matchIgnoreCase(data5, cArr[i10])) {
                            return -1;
                        }
                        op = op.next;
                    }
                } else {
                    int data6 = op.getData();
                    if (i11 > 0) {
                        if (i10 >= context.limit || data6 != cArr[i10]) {
                            return -1;
                        }
                        i10++;
                        op = op.next;
                    } else {
                        i10--;
                        if (i10 >= context.limit || i10 < 0 || data6 != cArr[i10]) {
                            return -1;
                        }
                        op = op.next;
                    }
                }
            }
            return -1;
        }
        if (!isSet(i12, 512) || i10 == context.limit) {
            return i10;
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0091 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int matchCharacterIterator(Context context, Op op, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int wordType;
        int wordType2;
        int i18;
        int i19;
        CharacterIterator characterIterator = context.ciTarget;
        while (op != null) {
            int i20 = context.limit;
            if (i10 <= i20 && i10 >= context.start) {
                int i21 = op.type;
                if (i21 == 0) {
                    if (i11 <= 0) {
                        int i22 = i10 - 1;
                        if (i22 < i20 && i22 >= 0) {
                            int index = characterIterator.setIndex(i22);
                            if (!isSet(i12, 4)) {
                                if (REUtil.isLowSurrogate(index) && i10 - 2 >= 0) {
                                    i22 = i10 - 2;
                                    index = REUtil.composeFromSurrogates(characterIterator.setIndex(i22), index);
                                }
                                if (!isEOLChar(index)) {
                                    return -1;
                                }
                            } else if (REUtil.isLowSurrogate(index) && i10 - 2 >= 0) {
                                i22 = i10 - 2;
                            }
                            i10 = i22;
                        }
                    } else {
                        if (i10 >= i20) {
                            return -1;
                        }
                        int index2 = characterIterator.setIndex(i10);
                        if (!isSet(i12, 4)) {
                            if (REUtil.isHighSurrogate(index2) && (i18 = i10 + 1) < context.limit) {
                                index2 = REUtil.composeFromSurrogates(index2, characterIterator.setIndex(i18));
                                i10 = i18;
                            }
                            if (isEOLChar(index2)) {
                                return -1;
                            }
                        } else if (REUtil.isHighSurrogate(index2) && (i19 = i10 + 1) < context.limit) {
                            i10 = i19;
                        }
                        i10++;
                    }
                    op = op.next;
                } else if (i21 != 1) {
                    if (i21 == 15) {
                        int data = op.getData();
                        Match match = context.match;
                        if (match != null && data > 0) {
                            int beginning = match.getBeginning(data);
                            context.match.setBeginning(data, i10);
                            int iMatchCharacterIterator = matchCharacterIterator(context, op.next, i10, i11, i12);
                            if (iMatchCharacterIterator < 0) {
                                context.match.setBeginning(data, beginning);
                            }
                            return iMatchCharacterIterator;
                        }
                        if (match != null && data < 0) {
                            int i23 = -data;
                            int end = match.getEnd(i23);
                            context.match.setEnd(i23, i10);
                            int iMatchCharacterIterator2 = matchCharacterIterator(context, op.next, i10, i11, i12);
                            if (iMatchCharacterIterator2 < 0) {
                                context.match.setEnd(i23, end);
                            }
                            return iMatchCharacterIterator2;
                        }
                        op = op.next;
                    } else if (i21 != 16) {
                        switch (i21) {
                            case 3:
                            case 4:
                                if (i11 <= 0) {
                                    int i24 = i10 - 1;
                                    if (i24 >= i20 || i24 < 0) {
                                        return -1;
                                    }
                                    int index3 = characterIterator.setIndex(i24);
                                    if (REUtil.isLowSurrogate(index3) && i10 - 2 >= 0) {
                                        i24 = i10 - 2;
                                        index3 = REUtil.composeFromSurrogates(characterIterator.setIndex(i24), index3);
                                    }
                                    RangeToken token = op.getToken();
                                    if (isSet(i12, 2)) {
                                        RangeToken caseInsensitiveToken = token.getCaseInsensitiveToken();
                                        if (!caseInsensitiveToken.match(index3)) {
                                            if (index3 >= 65536) {
                                                return -1;
                                            }
                                            char upperCase = Character.toUpperCase((char) index3);
                                            if (!caseInsensitiveToken.match(upperCase) && !caseInsensitiveToken.match(Character.toLowerCase(upperCase))) {
                                                return -1;
                                            }
                                        }
                                    } else if (!token.match(index3)) {
                                        return -1;
                                    }
                                    i10 = i24;
                                } else {
                                    if (i10 >= i20) {
                                        return -1;
                                    }
                                    int index4 = characterIterator.setIndex(i10);
                                    if (REUtil.isHighSurrogate(index4) && (i13 = i10 + 1) < context.limit) {
                                        index4 = REUtil.composeFromSurrogates(index4, characterIterator.setIndex(i13));
                                        i10 = i13;
                                    }
                                    RangeToken token2 = op.getToken();
                                    if (isSet(i12, 2)) {
                                        RangeToken caseInsensitiveToken2 = token2.getCaseInsensitiveToken();
                                        if (!caseInsensitiveToken2.match(index4)) {
                                            if (index4 >= 65536) {
                                                return -1;
                                            }
                                            char upperCase2 = Character.toUpperCase((char) index4);
                                            if (!caseInsensitiveToken2.match(upperCase2) && !caseInsensitiveToken2.match(Character.toLowerCase(upperCase2))) {
                                                return -1;
                                            }
                                        }
                                    } else if (!token2.match(index4)) {
                                        return -1;
                                    }
                                    i10++;
                                }
                                op = op.next;
                                break;
                            case 5:
                                int data2 = op.getData();
                                if (data2 != 36) {
                                    if (data2 != 60) {
                                        if (data2 != 62) {
                                            if (data2 == 90) {
                                                int i25 = context.limit;
                                                if (i10 != i25 && (((i17 = i10 + 1) != i25 || !isEOLChar(characterIterator.setIndex(i10))) && (i10 + 2 != context.limit || characterIterator.setIndex(i10) != '\r' || characterIterator.setIndex(i17) != '\n'))) {
                                                    return -1;
                                                }
                                            } else if (data2 != 94) {
                                                if (data2 != 98) {
                                                    if (data2 != 122) {
                                                        switch (data2) {
                                                            case 64:
                                                                int i26 = context.start;
                                                                if (i10 != i26 && (i10 <= i26 || !isEOLChar(characterIterator.setIndex(i10 - 1)))) {
                                                                    return -1;
                                                                }
                                                                break;
                                                            case 65:
                                                                if (i10 != context.start) {
                                                                    return -1;
                                                                }
                                                                break;
                                                            case 66:
                                                                if (context.length != 0 && (wordType2 = getWordType(characterIterator, context.start, context.limit, i10, i12)) != 0 && wordType2 != getPreviousWordType(characterIterator, context.start, context.limit, i10, i12)) {
                                                                    return -1;
                                                                }
                                                                break;
                                                        }
                                                    } else if (i10 != context.limit) {
                                                        return -1;
                                                    }
                                                } else if (context.length == 0 || (wordType = getWordType(characterIterator, context.start, context.limit, i10, i12)) == 0 || wordType == getPreviousWordType(characterIterator, context.start, context.limit, i10, i12)) {
                                                    return -1;
                                                }
                                            } else if (isSet(i12, 8)) {
                                                int i27 = context.start;
                                                if (i10 != i27 && (i10 <= i27 || !isEOLChar(characterIterator.setIndex(i10 - 1)))) {
                                                    return -1;
                                                }
                                            } else if (i10 != context.start) {
                                                return -1;
                                            }
                                        } else if (context.length == 0 || i10 == (i16 = context.start) || getWordType(characterIterator, i16, context.limit, i10, i12) != 2 || getPreviousWordType(characterIterator, context.start, context.limit, i10, i12) != 1) {
                                            return -1;
                                        }
                                    } else if (context.length == 0 || i10 == (i15 = context.limit) || getWordType(characterIterator, context.start, i15, i10, i12) != 1 || getPreviousWordType(characterIterator, context.start, context.limit, i10, i12) != 2) {
                                        return -1;
                                    }
                                } else if (isSet(i12, 8)) {
                                    int i28 = context.limit;
                                    if (i10 != i28 && (i10 >= i28 || !isEOLChar(characterIterator.setIndex(i10)))) {
                                        return -1;
                                    }
                                } else {
                                    int i29 = context.limit;
                                    if (i10 != i29 && (((i14 = i10 + 1) != i29 || !isEOLChar(characterIterator.setIndex(i10))) && (i10 + 2 != context.limit || characterIterator.setIndex(i10) != '\r' || characterIterator.setIndex(i14) != '\n'))) {
                                        return -1;
                                    }
                                }
                                op = op.next;
                                break;
                            case 6:
                                String string = op.getString();
                                int length = string.length();
                                if (isSet(i12, 2)) {
                                    if (i11 > 0) {
                                        if (!regionMatchesIgnoreCase(characterIterator, i10, context.limit, string, length)) {
                                            return -1;
                                        }
                                        i10 += length;
                                        op = op.next;
                                    } else {
                                        i10 -= length;
                                        if (!regionMatchesIgnoreCase(characterIterator, i10, context.limit, string, length)) {
                                            return -1;
                                        }
                                        op = op.next;
                                    }
                                } else if (i11 > 0) {
                                    if (!regionMatches(characterIterator, i10, context.limit, string, length)) {
                                        return -1;
                                    }
                                    i10 += length;
                                    op = op.next;
                                } else {
                                    i10 -= length;
                                    if (!regionMatches(characterIterator, i10, context.limit, string, length)) {
                                        return -1;
                                    }
                                    op = op.next;
                                }
                                break;
                            case 7:
                                int data3 = op.getData();
                                if (data3 >= 0) {
                                    int[] iArr = context.offsets;
                                    int i30 = iArr[data3];
                                    if (i30 >= 0 && i30 == i10) {
                                        iArr[data3] = -1;
                                        op = op.next;
                                    } else {
                                        iArr[data3] = i10;
                                    }
                                    break;
                                }
                                int iMatchCharacterIterator3 = matchCharacterIterator(context, op.getChild(), i10, i11, i12);
                                if (data3 >= 0) {
                                    context.offsets[data3] = -1;
                                }
                                if (iMatchCharacterIterator3 >= 0) {
                                    return iMatchCharacterIterator3;
                                }
                                op = op.next;
                                break;
                                break;
                            case 8:
                            case 10:
                                int iMatchCharacterIterator4 = matchCharacterIterator(context, op.next, i10, i11, i12);
                                if (iMatchCharacterIterator4 >= 0) {
                                    return iMatchCharacterIterator4;
                                }
                                op = op.getChild();
                                break;
                                break;
                            case 9:
                                int iMatchCharacterIterator5 = matchCharacterIterator(context, op.getChild(), i10, i11, i12);
                                if (iMatchCharacterIterator5 >= 0) {
                                    return iMatchCharacterIterator5;
                                }
                                op = op.next;
                                break;
                                break;
                            case 11:
                                for (int i31 = 0; i31 < op.size(); i31++) {
                                    int iMatchCharacterIterator6 = matchCharacterIterator(context, op.elementAt(i31), i10, i11, i12);
                                    if (iMatchCharacterIterator6 >= 0) {
                                        return iMatchCharacterIterator6;
                                    }
                                }
                                return -1;
                            default:
                                switch (i21) {
                                    case 20:
                                        if (matchCharacterIterator(context, op.getChild(), i10, 1, i12) < 0) {
                                            return -1;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 21:
                                        if (matchCharacterIterator(context, op.getChild(), i10, 1, i12) >= 0) {
                                            return -1;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 22:
                                        if (matchCharacterIterator(context, op.getChild(), i10, -1, i12) < 0) {
                                            return -1;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 23:
                                        if (matchCharacterIterator(context, op.getChild(), i10, -1, i12) >= 0) {
                                            return -1;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 24:
                                        i10 = matchCharacterIterator(context, op.getChild(), i10, i11, i12);
                                        if (i10 < 0) {
                                            return i10;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 25:
                                        i10 = matchCharacterIterator(context, op.getChild(), i10, i11, (op.getData() | i12) & (~op.getData2()));
                                        if (i10 < 0) {
                                            return i10;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 26:
                                        Op.ConditionOp conditionOp = (Op.ConditionOp) op;
                                        int i32 = conditionOp.refNumber;
                                        if (i32 > 0) {
                                            if (i32 >= this.nofparen) {
                                                StringBuffer stringBuffer = new StringBuffer("Internal Error: Reference number must be more than zero: ");
                                                stringBuffer.append(conditionOp.refNumber);
                                                throw new RuntimeException(stringBuffer.toString());
                                            }
                                            if (context.match.getBeginning(i32) < 0 || context.match.getEnd(conditionOp.refNumber) < 0) {
                                                Op op2 = conditionOp.no;
                                                op = op2 == null ? op2 : conditionOp.next;
                                            } else {
                                                op = conditionOp.yes;
                                            }
                                            break;
                                        } else if (matchCharacterIterator(context, conditionOp.condition, i10, i11, i12) >= 0) {
                                            op = conditionOp.yes;
                                            break;
                                        } else {
                                            Op op22 = conditionOp.no;
                                            if (op22 == null) {
                                            }
                                        }
                                        break;
                                    default:
                                        StringBuffer stringBuffer2 = new StringBuffer("Unknown operation type: ");
                                        stringBuffer2.append(op.type);
                                        throw new RuntimeException(stringBuffer2.toString());
                                }
                                break;
                        }
                    } else {
                        int data4 = op.getData();
                        if (data4 <= 0 || data4 >= this.nofparen) {
                            throw new RuntimeException(a.f("Internal Error: Reference number must be more than zero: ", data4));
                        }
                        if (context.match.getBeginning(data4) < 0 || context.match.getEnd(data4) < 0) {
                            return -1;
                        }
                        int beginning2 = context.match.getBeginning(data4);
                        int end2 = context.match.getEnd(data4) - beginning2;
                        if (isSet(i12, 2)) {
                            if (i11 > 0) {
                                if (!regionMatchesIgnoreCase(characterIterator, i10, context.limit, beginning2, end2)) {
                                    return -1;
                                }
                                i10 += end2;
                                op = op.next;
                            } else {
                                i10 -= end2;
                                if (!regionMatchesIgnoreCase(characterIterator, i10, context.limit, beginning2, end2)) {
                                    return -1;
                                }
                                op = op.next;
                            }
                        } else if (i11 > 0) {
                            if (!regionMatches(characterIterator, i10, context.limit, beginning2, end2)) {
                                return -1;
                            }
                            i10 += end2;
                            op = op.next;
                        } else {
                            i10 -= end2;
                            if (!regionMatches(characterIterator, i10, context.limit, beginning2, end2)) {
                                return -1;
                            }
                            op = op.next;
                        }
                    }
                } else if (isSet(i12, 2)) {
                    int data5 = op.getData();
                    if (i11 > 0) {
                        if (i10 >= context.limit || !matchIgnoreCase(data5, characterIterator.setIndex(i10))) {
                            return -1;
                        }
                        i10++;
                        op = op.next;
                    } else {
                        i10--;
                        if (i10 >= context.limit || i10 < 0 || !matchIgnoreCase(data5, characterIterator.setIndex(i10))) {
                            return -1;
                        }
                        op = op.next;
                    }
                } else {
                    int data6 = op.getData();
                    if (i11 > 0) {
                        if (i10 >= context.limit || data6 != characterIterator.setIndex(i10)) {
                            return -1;
                        }
                        i10++;
                        op = op.next;
                    } else {
                        i10--;
                        if (i10 >= context.limit || i10 < 0 || data6 != characterIterator.setIndex(i10)) {
                            return -1;
                        }
                        op = op.next;
                    }
                }
            }
            return -1;
        }
        if (!isSet(i12, 512) || i10 == context.limit) {
            return i10;
        }
        return -1;
    }

    private static final boolean matchIgnoreCase(int i10, int i11) {
        if (i10 == i11) {
            return true;
        }
        if (i10 > 65535 || i11 > 65535) {
            return false;
        }
        char upperCase = Character.toUpperCase((char) i10);
        char upperCase2 = Character.toUpperCase((char) i11);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0091 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int matchString(Context context, Op op, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int wordType;
        int wordType2;
        int i18;
        int i19;
        String str = context.strTarget;
        while (op != null) {
            int i20 = context.limit;
            if (i10 <= i20 && i10 >= context.start) {
                int i21 = op.type;
                if (i21 == 0) {
                    if (i11 <= 0) {
                        int i22 = i10 - 1;
                        if (i22 < i20 && i22 >= 0) {
                            int iCharAt = str.charAt(i22);
                            if (!isSet(i12, 4)) {
                                if (REUtil.isLowSurrogate(iCharAt) && i10 - 2 >= 0) {
                                    i22 = i10 - 2;
                                    iCharAt = REUtil.composeFromSurrogates(str.charAt(i22), iCharAt);
                                }
                                if (!isEOLChar(iCharAt)) {
                                    return -1;
                                }
                            } else if (REUtil.isLowSurrogate(iCharAt) && i10 - 2 >= 0) {
                                i22 = i10 - 2;
                            }
                            i10 = i22;
                        }
                    } else {
                        if (i10 >= i20) {
                            return -1;
                        }
                        int iCharAt2 = str.charAt(i10);
                        if (!isSet(i12, 4)) {
                            if (REUtil.isHighSurrogate(iCharAt2) && (i18 = i10 + 1) < context.limit) {
                                iCharAt2 = REUtil.composeFromSurrogates(iCharAt2, str.charAt(i18));
                                i10 = i18;
                            }
                            if (isEOLChar(iCharAt2)) {
                                return -1;
                            }
                        } else if (REUtil.isHighSurrogate(iCharAt2) && (i19 = i10 + 1) < context.limit) {
                            i10 = i19;
                        }
                        i10++;
                    }
                    op = op.next;
                } else if (i21 != 1) {
                    if (i21 == 15) {
                        int data = op.getData();
                        Match match = context.match;
                        if (match != null && data > 0) {
                            int beginning = match.getBeginning(data);
                            context.match.setBeginning(data, i10);
                            int iMatchString = matchString(context, op.next, i10, i11, i12);
                            if (iMatchString < 0) {
                                context.match.setBeginning(data, beginning);
                            }
                            return iMatchString;
                        }
                        if (match != null && data < 0) {
                            int i23 = -data;
                            int end = match.getEnd(i23);
                            context.match.setEnd(i23, i10);
                            int iMatchString2 = matchString(context, op.next, i10, i11, i12);
                            if (iMatchString2 < 0) {
                                context.match.setEnd(i23, end);
                            }
                            return iMatchString2;
                        }
                        op = op.next;
                    } else if (i21 != 16) {
                        switch (i21) {
                            case 3:
                            case 4:
                                if (i11 <= 0) {
                                    int i24 = i10 - 1;
                                    if (i24 >= i20 || i24 < 0) {
                                        return -1;
                                    }
                                    int iCharAt3 = str.charAt(i24);
                                    if (REUtil.isLowSurrogate(iCharAt3) && i10 - 2 >= 0) {
                                        i24 = i10 - 2;
                                        iCharAt3 = REUtil.composeFromSurrogates(str.charAt(i24), iCharAt3);
                                    }
                                    RangeToken token = op.getToken();
                                    if (isSet(i12, 2)) {
                                        RangeToken caseInsensitiveToken = token.getCaseInsensitiveToken();
                                        if (!caseInsensitiveToken.match(iCharAt3)) {
                                            if (iCharAt3 >= 65536) {
                                                return -1;
                                            }
                                            char upperCase = Character.toUpperCase((char) iCharAt3);
                                            if (!caseInsensitiveToken.match(upperCase) && !caseInsensitiveToken.match(Character.toLowerCase(upperCase))) {
                                                return -1;
                                            }
                                        }
                                    } else if (!token.match(iCharAt3)) {
                                        return -1;
                                    }
                                    i10 = i24;
                                } else {
                                    if (i10 >= i20) {
                                        return -1;
                                    }
                                    int iCharAt4 = str.charAt(i10);
                                    if (REUtil.isHighSurrogate(iCharAt4) && (i13 = i10 + 1) < context.limit) {
                                        iCharAt4 = REUtil.composeFromSurrogates(iCharAt4, str.charAt(i13));
                                        i10 = i13;
                                    }
                                    RangeToken token2 = op.getToken();
                                    if (isSet(i12, 2)) {
                                        RangeToken caseInsensitiveToken2 = token2.getCaseInsensitiveToken();
                                        if (!caseInsensitiveToken2.match(iCharAt4)) {
                                            if (iCharAt4 >= 65536) {
                                                return -1;
                                            }
                                            char upperCase2 = Character.toUpperCase((char) iCharAt4);
                                            if (!caseInsensitiveToken2.match(upperCase2) && !caseInsensitiveToken2.match(Character.toLowerCase(upperCase2))) {
                                                return -1;
                                            }
                                        }
                                    } else if (!token2.match(iCharAt4)) {
                                        return -1;
                                    }
                                    i10++;
                                }
                                op = op.next;
                                break;
                            case 5:
                                int data2 = op.getData();
                                if (data2 != 36) {
                                    if (data2 != 60) {
                                        if (data2 != 62) {
                                            if (data2 == 90) {
                                                int i25 = context.limit;
                                                if (i10 != i25 && (((i17 = i10 + 1) != i25 || !isEOLChar(str.charAt(i10))) && (i10 + 2 != context.limit || str.charAt(i10) != '\r' || str.charAt(i17) != '\n'))) {
                                                    return -1;
                                                }
                                            } else if (data2 != 94) {
                                                if (data2 != 98) {
                                                    if (data2 != 122) {
                                                        switch (data2) {
                                                            case 64:
                                                                int i26 = context.start;
                                                                if (i10 != i26 && (i10 <= i26 || !isEOLChar(str.charAt(i10 - 1)))) {
                                                                    return -1;
                                                                }
                                                                break;
                                                            case 65:
                                                                if (i10 != context.start) {
                                                                    return -1;
                                                                }
                                                                break;
                                                            case 66:
                                                                if (context.length != 0 && (wordType2 = getWordType(str, context.start, context.limit, i10, i12)) != 0 && wordType2 != getPreviousWordType(str, context.start, context.limit, i10, i12)) {
                                                                    return -1;
                                                                }
                                                                break;
                                                        }
                                                    } else if (i10 != context.limit) {
                                                        return -1;
                                                    }
                                                } else if (context.length == 0 || (wordType = getWordType(str, context.start, context.limit, i10, i12)) == 0 || wordType == getPreviousWordType(str, context.start, context.limit, i10, i12)) {
                                                    return -1;
                                                }
                                            } else if (isSet(i12, 8)) {
                                                int i27 = context.start;
                                                if (i10 != i27 && (i10 <= i27 || !isEOLChar(str.charAt(i10 - 1)))) {
                                                    return -1;
                                                }
                                            } else if (i10 != context.start) {
                                                return -1;
                                            }
                                        } else if (context.length == 0 || i10 == (i16 = context.start) || getWordType(str, i16, context.limit, i10, i12) != 2 || getPreviousWordType(str, context.start, context.limit, i10, i12) != 1) {
                                            return -1;
                                        }
                                    } else if (context.length == 0 || i10 == (i15 = context.limit) || getWordType(str, context.start, i15, i10, i12) != 1 || getPreviousWordType(str, context.start, context.limit, i10, i12) != 2) {
                                        return -1;
                                    }
                                } else if (isSet(i12, 8)) {
                                    int i28 = context.limit;
                                    if (i10 != i28 && (i10 >= i28 || !isEOLChar(str.charAt(i10)))) {
                                        return -1;
                                    }
                                } else {
                                    int i29 = context.limit;
                                    if (i10 != i29 && (((i14 = i10 + 1) != i29 || !isEOLChar(str.charAt(i10))) && (i10 + 2 != context.limit || str.charAt(i10) != '\r' || str.charAt(i14) != '\n'))) {
                                        return -1;
                                    }
                                }
                                op = op.next;
                                break;
                            case 6:
                                String string = op.getString();
                                int length = string.length();
                                if (isSet(i12, 2)) {
                                    if (i11 > 0) {
                                        if (!regionMatchesIgnoreCase(str, i10, context.limit, string, length)) {
                                            return -1;
                                        }
                                        i10 += length;
                                        op = op.next;
                                    } else {
                                        i10 -= length;
                                        if (!regionMatchesIgnoreCase(str, i10, context.limit, string, length)) {
                                            return -1;
                                        }
                                        op = op.next;
                                    }
                                } else if (i11 > 0) {
                                    if (!regionMatches(str, i10, context.limit, string, length)) {
                                        return -1;
                                    }
                                    i10 += length;
                                    op = op.next;
                                } else {
                                    i10 -= length;
                                    if (!regionMatches(str, i10, context.limit, string, length)) {
                                        return -1;
                                    }
                                    op = op.next;
                                }
                                break;
                            case 7:
                                int data3 = op.getData();
                                if (data3 >= 0) {
                                    int[] iArr = context.offsets;
                                    int i30 = iArr[data3];
                                    if (i30 >= 0 && i30 == i10) {
                                        iArr[data3] = -1;
                                        op = op.next;
                                    } else {
                                        iArr[data3] = i10;
                                    }
                                    break;
                                }
                                int iMatchString3 = matchString(context, op.getChild(), i10, i11, i12);
                                if (data3 >= 0) {
                                    context.offsets[data3] = -1;
                                }
                                if (iMatchString3 >= 0) {
                                    return iMatchString3;
                                }
                                op = op.next;
                                break;
                                break;
                            case 8:
                            case 10:
                                int iMatchString4 = matchString(context, op.next, i10, i11, i12);
                                if (iMatchString4 >= 0) {
                                    return iMatchString4;
                                }
                                op = op.getChild();
                                break;
                                break;
                            case 9:
                                int iMatchString5 = matchString(context, op.getChild(), i10, i11, i12);
                                if (iMatchString5 >= 0) {
                                    return iMatchString5;
                                }
                                op = op.next;
                                break;
                                break;
                            case 11:
                                for (int i31 = 0; i31 < op.size(); i31++) {
                                    int iMatchString6 = matchString(context, op.elementAt(i31), i10, i11, i12);
                                    if (iMatchString6 >= 0) {
                                        return iMatchString6;
                                    }
                                }
                                return -1;
                            default:
                                switch (i21) {
                                    case 20:
                                        if (matchString(context, op.getChild(), i10, 1, i12) < 0) {
                                            return -1;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 21:
                                        if (matchString(context, op.getChild(), i10, 1, i12) >= 0) {
                                            return -1;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 22:
                                        if (matchString(context, op.getChild(), i10, -1, i12) < 0) {
                                            return -1;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 23:
                                        if (matchString(context, op.getChild(), i10, -1, i12) >= 0) {
                                            return -1;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 24:
                                        i10 = matchString(context, op.getChild(), i10, i11, i12);
                                        if (i10 < 0) {
                                            return i10;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 25:
                                        i10 = matchString(context, op.getChild(), i10, i11, (op.getData() | i12) & (~op.getData2()));
                                        if (i10 < 0) {
                                            return i10;
                                        }
                                        op = op.next;
                                        break;
                                        break;
                                    case 26:
                                        Op.ConditionOp conditionOp = (Op.ConditionOp) op;
                                        int i32 = conditionOp.refNumber;
                                        if (i32 > 0) {
                                            if (i32 >= this.nofparen) {
                                                StringBuffer stringBuffer = new StringBuffer("Internal Error: Reference number must be more than zero: ");
                                                stringBuffer.append(conditionOp.refNumber);
                                                throw new RuntimeException(stringBuffer.toString());
                                            }
                                            if (context.match.getBeginning(i32) < 0 || context.match.getEnd(conditionOp.refNumber) < 0) {
                                                Op op2 = conditionOp.no;
                                                op = op2 == null ? op2 : conditionOp.next;
                                            } else {
                                                op = conditionOp.yes;
                                            }
                                            break;
                                        } else if (matchString(context, conditionOp.condition, i10, i11, i12) >= 0) {
                                            op = conditionOp.yes;
                                            break;
                                        } else {
                                            Op op22 = conditionOp.no;
                                            if (op22 == null) {
                                            }
                                        }
                                        break;
                                    default:
                                        StringBuffer stringBuffer2 = new StringBuffer("Unknown operation type: ");
                                        stringBuffer2.append(op.type);
                                        throw new RuntimeException(stringBuffer2.toString());
                                }
                                break;
                        }
                    } else {
                        int data4 = op.getData();
                        if (data4 <= 0 || data4 >= this.nofparen) {
                            throw new RuntimeException(a.f("Internal Error: Reference number must be more than zero: ", data4));
                        }
                        if (context.match.getBeginning(data4) < 0 || context.match.getEnd(data4) < 0) {
                            return -1;
                        }
                        int beginning2 = context.match.getBeginning(data4);
                        int end2 = context.match.getEnd(data4) - beginning2;
                        if (isSet(i12, 2)) {
                            if (i11 > 0) {
                                if (!regionMatchesIgnoreCase(str, i10, context.limit, beginning2, end2)) {
                                    return -1;
                                }
                                i10 += end2;
                                op = op.next;
                            } else {
                                i10 -= end2;
                                if (!regionMatchesIgnoreCase(str, i10, context.limit, beginning2, end2)) {
                                    return -1;
                                }
                                op = op.next;
                            }
                        } else if (i11 > 0) {
                            if (!regionMatches(str, i10, context.limit, beginning2, end2)) {
                                return -1;
                            }
                            i10 += end2;
                            op = op.next;
                        } else {
                            i10 -= end2;
                            if (!regionMatches(str, i10, context.limit, beginning2, end2)) {
                                return -1;
                            }
                            op = op.next;
                        }
                    }
                } else if (isSet(i12, 2)) {
                    int data5 = op.getData();
                    if (i11 > 0) {
                        if (i10 >= context.limit || !matchIgnoreCase(data5, str.charAt(i10))) {
                            return -1;
                        }
                        i10++;
                        op = op.next;
                    } else {
                        i10--;
                        if (i10 >= context.limit || i10 < 0 || !matchIgnoreCase(data5, str.charAt(i10))) {
                            return -1;
                        }
                        op = op.next;
                    }
                } else {
                    int data6 = op.getData();
                    if (i11 > 0) {
                        if (i10 >= context.limit || data6 != str.charAt(i10)) {
                            return -1;
                        }
                        i10++;
                        op = op.next;
                    } else {
                        i10--;
                        if (i10 >= context.limit || i10 < 0 || data6 != str.charAt(i10)) {
                            return -1;
                        }
                        op = op.next;
                    }
                }
            }
            return -1;
        }
        if (!isSet(i12, 512) || i10 == context.limit) {
            return i10;
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean regionMatches(char[] cArr, int i10, int i11, String str, int i12) {
        if (i10 < 0 || i11 - i10 < i12) {
            return false;
        }
        int i13 = 0;
        while (true) {
            int i14 = i12 - 1;
            if (i12 <= 0) {
                return true;
            }
            int i15 = i10 + 1;
            int i16 = i13 + 1;
            if (cArr[i10] != str.charAt(i13)) {
                return false;
            }
            i10 = i15;
            i12 = i14;
            i13 = i16;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean regionMatchesIgnoreCase(char[] cArr, int i10, int i11, String str, int i12) {
        char upperCase;
        char upperCase2;
        if (i10 < 0 || i11 - i10 < i12) {
            return false;
        }
        int i13 = 0;
        while (true) {
            int i14 = i12 - 1;
            if (i12 <= 0) {
                return true;
            }
            int i15 = i10 + 1;
            char c6 = cArr[i10];
            int i16 = i13 + 1;
            char cCharAt = str.charAt(i13);
            if (c6 != cCharAt && (upperCase = Character.toUpperCase(c6)) != (upperCase2 = Character.toUpperCase(cCharAt)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)) {
                return false;
            }
            i10 = i15;
            i12 = i14;
            i13 = i16;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof RegularExpression)) {
            return false;
        }
        RegularExpression regularExpression = (RegularExpression) obj;
        return this.regex.equals(regularExpression.regex) && this.options == regularExpression.options;
    }

    public int getNumberOfGroups() {
        return this.nofparen;
    }

    public String getOptions() {
        return REUtil.createOptionString(this.options);
    }

    public String getPattern() {
        return this.regex;
    }

    public int hashCode() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.regex);
        stringBuffer.append("/");
        stringBuffer.append(getOptions());
        return stringBuffer.toString().hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean matches(char[] cArr) {
        return matches(cArr, 0, cArr.length, (Match) null);
    }

    public void prepare() {
        int i10;
        compile(this.tokentree);
        this.minlength = this.tokentree.getMinLength();
        this.firstChar = null;
        if (!isSet(this.options, 128) && !isSet(this.options, 512)) {
            RangeToken rangeTokenCreateRange = Token.createRange();
            if (this.tokentree.analyzeFirstCharacter(rangeTokenCreateRange, this.options) == 1) {
                rangeTokenCreateRange.compactRanges();
                this.firstChar = rangeTokenCreateRange;
            }
        }
        Op op = this.operations;
        if (op != null && (((i10 = op.type) == 6 || i10 == 1) && op.next == null)) {
            this.fixedStringOnly = true;
            if (i10 == 6) {
                this.fixedString = op.getString();
            } else if (op.getData() >= 65536) {
                this.fixedString = REUtil.decomposeToSurrogates(this.operations.getData());
            } else {
                this.fixedString = new String(new char[]{(char) this.operations.getData()});
            }
            int i11 = this.options;
            this.fixedStringOptions = i11;
            this.fixedStringTable = new BMPattern(this.fixedString, 256, isSet(i11, 2));
            return;
        }
        if (isSet(this.options, 256) || isSet(this.options, 512)) {
            return;
        }
        Token.FixedStringContainer fixedStringContainer = new Token.FixedStringContainer();
        this.tokentree.findFixedString(fixedStringContainer, this.options);
        Token token = fixedStringContainer.token;
        String string = token == null ? null : token.getString();
        this.fixedString = string;
        this.fixedStringOptions = fixedStringContainer.options;
        if (string != null && string.length() < 2) {
            this.fixedString = null;
        }
        String str = this.fixedString;
        if (str != null) {
            this.fixedStringTable = new BMPattern(str, 256, isSet(this.fixedStringOptions, 2));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setPattern(String str) throws ParseException {
        setPattern(str, this.options);
    }

    public String toString() {
        return this.tokentree.toString(this.options);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private static final int getWordType(String str, int i10, int i11, int i12, int i13) {
        if (i12 < i10 || i12 >= i11) {
            return 2;
        }
        return getWordType0(str.charAt(i12), i13);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private static final boolean regionMatches(char[] cArr, int i10, int i11, int i12, int i13) {
        if (i10 < 0 || i11 - i10 < i13) {
            return false;
        }
        while (true) {
            int i14 = i13 - 1;
            if (i13 <= 0) {
                return true;
            }
            int i15 = i10 + 1;
            int i16 = i12 + 1;
            if (cArr[i10] != cArr[i12]) {
                return false;
            }
            i10 = i15;
            i12 = i16;
            i13 = i14;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private void setPattern(String str, int i10) throws ParseException {
        this.regex = str;
        this.options = i10;
        RegexParser parserForXMLSchema = isSet(i10, 512) ? new ParserForXMLSchema() : new RegexParser();
        this.tokentree = parserForXMLSchema.parse(this.regex, this.options);
        this.nofparen = parserForXMLSchema.parennumber;
        this.hasBackReferences = parserForXMLSchema.hasBackReferences;
        this.operations = null;
        this.context = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public boolean matches(char[] cArr, int i10, int i11) {
        return matches(cArr, i10, i11, (Match) null);
    }

    private static final int getPreviousWordType(String str, int i10, int i11, int i12, int i13) {
        int i14 = i12 - 1;
        int wordType = getWordType(str, i10, i11, i14, i13);
        while (wordType == 0) {
            i14--;
            wordType = getWordType(str, i10, i11, i14, i13);
        }
        return wordType;
    }

    private static final int getWordType(CharacterIterator characterIterator, int i10, int i11, int i12, int i13) {
        if (i12 < i10 || i12 >= i11) {
            return 2;
        }
        return getWordType0(characterIterator.setIndex(i12), i13);
    }

    private static final boolean regionMatches(String str, int i10, int i11, String str2, int i12) {
        if (i11 - i10 < i12) {
            return false;
        }
        return str.regionMatches(i10, str2, 0, i12);
    }

    public boolean matches(char[] cArr, Match match) {
        return matches(cArr, 0, cArr.length, match);
    }

    public static final class Context {
        char[] charTarget;
        CharacterIterator ciTarget;
        boolean inuse = false;
        int length;
        int limit;
        Match match;
        int[] offsets;
        int start;
        String strTarget;

        private void resetCommon(int i10) {
            this.length = this.limit - this.start;
            this.inuse = true;
            this.match = null;
            int[] iArr = this.offsets;
            if (iArr == null || iArr.length != i10) {
                this.offsets = new int[i10];
            }
            for (int i11 = 0; i11 < i10; i11++) {
                this.offsets[i11] = -1;
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public void reset(CharacterIterator characterIterator, int i10, int i11, int i12) {
            this.ciTarget = characterIterator;
            this.start = i10;
            this.limit = i11;
            resetCommon(i12);
        }

        public void reset(String str, int i10, int i11, int i12) {
            this.strTarget = str;
            this.start = i10;
            this.limit = i11;
            resetCommon(i12);
        }

        public void reset(char[] cArr, int i10, int i11, int i12) {
            this.charTarget = cArr;
            this.start = i10;
            this.limit = i11;
            resetCommon(i12);
        }
    }

    private static final boolean regionMatches(String str, int i10, int i11, int i12, int i13) {
        if (i11 - i10 < i13) {
            return false;
        }
        return str.regionMatches(i10, str, i12, i13);
    }

    public boolean equals(String str, int i10) {
        return this.regex.equals(str) && this.options == i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x015e  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean matches(char[] cArr, int i10, int i11, Match match) {
        Context context;
        int i12;
        int iMatchCharArray;
        int i13;
        int i14;
        synchronized (this) {
            try {
                if (this.operations == null) {
                    prepare();
                }
                if (this.context == null) {
                    this.context = new Context();
                }
            } finally {
            }
        }
        synchronized (this.context) {
            try {
                Context context2 = this.context;
                if (context2.inuse) {
                    context2 = new Context();
                }
                context = context2;
                context.reset(cArr, i10, i11, this.numberOfClosures);
            } finally {
            }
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
            int iMatchCharArray2 = matchCharArray(context, this.operations, context.start, 1, this.options);
            if (iMatchCharArray2 != context.limit) {
                return false;
            }
            Match match2 = context.match;
            if (match2 != null) {
                match2.setBeginning(0, context.start);
                context.match.setEnd(0, iMatchCharArray2);
            }
            context.inuse = false;
            return true;
        }
        if (this.fixedStringOnly) {
            int iMatches = this.fixedStringTable.matches(cArr, context.start, context.limit);
            if (iMatches >= 0) {
                Match match3 = context.match;
                if (match3 != null) {
                    match3.setBeginning(0, iMatches);
                    context.match.setEnd(0, this.fixedString.length() + iMatches);
                }
                context.inuse = false;
                return true;
            }
            context.inuse = false;
            return false;
        }
        if (this.fixedString != null && this.fixedStringTable.matches(cArr, context.start, context.limit) < 0) {
            context.inuse = false;
            return false;
        }
        int i15 = context.limit - this.minlength;
        Op op = this.operations;
        int iMatchCharArray3 = -1;
        if (op != null && op.type == 7 && op.getChild().type == 0) {
            if (isSet(this.options, 4)) {
                i12 = context.start;
                iMatchCharArray = matchCharArray(context, this.operations, i12, 1, this.options);
            } else {
                int i16 = context.start;
                boolean z4 = true;
                while (i16 <= i15) {
                    if (isEOLChar(cArr[i16])) {
                        z4 = true;
                    } else {
                        if (z4) {
                            iMatchCharArray3 = matchCharArray(context, this.operations, i16, 1, this.options);
                            if (iMatchCharArray3 >= 0) {
                                break;
                            }
                        }
                        z4 = false;
                    }
                    i16++;
                }
                iMatchCharArray = iMatchCharArray3;
                i12 = i16;
            }
        } else {
            RangeToken rangeToken = this.firstChar;
            if (rangeToken != null) {
                if (isSet(this.options, 2)) {
                    RangeToken caseInsensitiveToken = this.firstChar.getCaseInsensitiveToken();
                    i13 = context.start;
                    while (i13 <= i15) {
                        char c6 = cArr[i13];
                        if (REUtil.isHighSurrogate(c6) && (i14 = i13 + 1) < context.limit) {
                            if (!caseInsensitiveToken.match(REUtil.composeFromSurrogates(c6, cArr[i14]))) {
                                continue;
                            }
                            i13++;
                        } else if (!caseInsensitiveToken.match(c6)) {
                            char upperCase = Character.toUpperCase(c6);
                            if (caseInsensitiveToken.match(upperCase) || caseInsensitiveToken.match(Character.toLowerCase(upperCase))) {
                                iMatchCharArray3 = matchCharArray(context, this.operations, i13, 1, this.options);
                                if (iMatchCharArray3 >= 0) {
                                    break;
                                }
                            }
                            i13++;
                        }
                    }
                } else {
                    i13 = context.start;
                    while (i13 <= i15) {
                        char c10 = cArr[i13];
                        boolean zIsHighSurrogate = REUtil.isHighSurrogate(c10);
                        int iComposeFromSurrogates = c10;
                        if (zIsHighSurrogate) {
                            int i17 = i13 + 1;
                            iComposeFromSurrogates = c10;
                            if (i17 < context.limit) {
                                iComposeFromSurrogates = REUtil.composeFromSurrogates(c10, cArr[i17]);
                            }
                        }
                        if (rangeToken.match(iComposeFromSurrogates)) {
                            iMatchCharArray3 = matchCharArray(context, this.operations, i13, 1, this.options);
                            if (iMatchCharArray3 >= 0) {
                                break;
                            }
                        }
                        i13++;
                    }
                }
                iMatchCharArray = iMatchCharArray3;
                i12 = i13;
            } else {
                i12 = context.start;
                while (i12 <= i15) {
                    iMatchCharArray3 = matchCharArray(context, this.operations, i12, 1, this.options);
                    if (iMatchCharArray3 >= 0) {
                        break;
                    }
                    i12++;
                }
                iMatchCharArray = iMatchCharArray3;
            }
        }
        if (iMatchCharArray >= 0) {
            Match match4 = context.match;
            if (match4 != null) {
                match4.setBeginning(0, i12);
                context.match.setEnd(0, iMatchCharArray);
            }
            context.inuse = false;
            return true;
        }
        context.inuse = false;
        return false;
    }

    private static final int getPreviousWordType(CharacterIterator characterIterator, int i10, int i11, int i12, int i13) {
        int i14 = i12 - 1;
        int wordType = getWordType(characterIterator, i10, i11, i14, i13);
        while (wordType == 0) {
            i14--;
            wordType = getWordType(characterIterator, i10, i11, i14, i13);
        }
        return wordType;
    }

    private static final boolean regionMatches(CharacterIterator characterIterator, int i10, int i11, String str, int i12) {
        if (i10 < 0 || i11 - i10 < i12) {
            return false;
        }
        int i13 = 0;
        while (true) {
            int i14 = i12 - 1;
            if (i12 <= 0) {
                return true;
            }
            int i15 = i10 + 1;
            int i16 = i13 + 1;
            if (characterIterator.setIndex(i10) != str.charAt(i13)) {
                return false;
            }
            i10 = i15;
            i12 = i14;
            i13 = i16;
        }
    }

    private Op compile(Token token, Op op, boolean z4) {
        Op opCreateChar;
        Op.ChildOp childOpCreateClosure;
        Op opCompile;
        int i10 = token.type;
        int i11 = 0;
        switch (i10) {
            case 0:
                opCreateChar = Op.createChar(token.getChar());
                opCreateChar.next = op;
                break;
            case 1:
                if (!z4) {
                    for (int size = token.size() - 1; size >= 0; size--) {
                        op = compile(token.getChild(size), op, false);
                    }
                    return op;
                }
                while (i11 < token.size()) {
                    op = compile(token.getChild(i11), op, true);
                    i11++;
                }
                return op;
            case 2:
                Op.UnionOp unionOpCreateUnion = Op.createUnion(token.size());
                while (i11 < token.size()) {
                    unionOpCreateUnion.addElement(compile(token.getChild(i11), op, z4));
                    i11++;
                }
                return unionOpCreateUnion;
            case 3:
            case 9:
                Token child = token.getChild(0);
                int min = token.getMin();
                int max = token.getMax();
                if (min >= 0 && min == max) {
                    while (i11 < min) {
                        op = compile(child, op, z4);
                        i11++;
                    }
                    return op;
                }
                if (min > 0 && max > 0) {
                    max -= min;
                }
                if (max > 0) {
                    Op op2 = op;
                    int i12 = 0;
                    while (i12 < max) {
                        Op.ChildOp childOpCreateQuestion = Op.createQuestion(token.type == 9);
                        childOpCreateQuestion.next = op;
                        childOpCreateQuestion.setChild(compile(child, op2, z4));
                        i12++;
                        op2 = childOpCreateQuestion;
                    }
                    opCompile = op2;
                } else {
                    if (token.type == 9) {
                        childOpCreateClosure = Op.createNonGreedyClosure();
                    } else if (child.getMinLength() == 0) {
                        int i13 = this.numberOfClosures;
                        this.numberOfClosures = i13 + 1;
                        childOpCreateClosure = Op.createClosure(i13);
                    } else {
                        childOpCreateClosure = Op.createClosure(-1);
                    }
                    childOpCreateClosure.next = op;
                    childOpCreateClosure.setChild(compile(child, childOpCreateClosure, z4));
                    opCompile = childOpCreateClosure;
                }
                if (min <= 0) {
                    return opCompile;
                }
                while (i11 < min) {
                    opCompile = compile(child, opCompile, z4);
                    i11++;
                }
                return opCompile;
            case 4:
            case 5:
                opCreateChar = Op.createRange(token);
                opCreateChar.next = op;
                break;
            case 6:
                if (token.getParenNumber() == 0) {
                    return compile(token.getChild(0), op, z4);
                }
                if (z4) {
                    return Op.createCapture(-token.getParenNumber(), compile(token.getChild(0), Op.createCapture(token.getParenNumber(), op), z4));
                }
                return Op.createCapture(token.getParenNumber(), compile(token.getChild(0), Op.createCapture(-token.getParenNumber(), op), z4));
            case 7:
                return op;
            case 8:
                opCreateChar = Op.createAnchor(token.getChar());
                opCreateChar.next = op;
                break;
            case 10:
                opCreateChar = Op.createString(token.getString());
                opCreateChar.next = op;
                break;
            case 11:
                opCreateChar = Op.createDot();
                opCreateChar.next = op;
                break;
            case 12:
                opCreateChar = Op.createBackReference(token.getReferenceNumber());
                opCreateChar.next = op;
                break;
            default:
                switch (i10) {
                    case 20:
                        return Op.createLook(20, op, compile(token.getChild(0), null, false));
                    case 21:
                        return Op.createLook(21, op, compile(token.getChild(0), null, false));
                    case 22:
                        return Op.createLook(22, op, compile(token.getChild(0), null, true));
                    case 23:
                        return Op.createLook(23, op, compile(token.getChild(0), null, true));
                    case 24:
                        return Op.createIndependent(op, compile(token.getChild(0), null, z4));
                    case 25:
                        Op opCompile2 = compile(token.getChild(0), null, z4);
                        Token.ModifierToken modifierToken = (Token.ModifierToken) token;
                        return Op.createModifier(op, opCompile2, modifierToken.getOptions(), modifierToken.getOptionsMask());
                    case 26:
                        Token.ConditionToken conditionToken = (Token.ConditionToken) token;
                        int i14 = conditionToken.refNumber;
                        Token token2 = conditionToken.condition;
                        Op opCompile3 = token2 == null ? null : compile(token2, null, z4);
                        Op opCompile4 = compile(conditionToken.yes, op, z4);
                        Token token3 = conditionToken.no;
                        return Op.createCondition(op, i14, opCompile3, opCompile4, token3 != null ? compile(token3, op, z4) : null);
                    default:
                        StringBuffer stringBuffer = new StringBuffer("Unknown token type: ");
                        stringBuffer.append(token.type);
                        throw new RuntimeException(stringBuffer.toString());
                }
        }
        return opCreateChar;
    }

    private static final boolean regionMatches(CharacterIterator characterIterator, int i10, int i11, int i12, int i13) {
        if (i10 < 0 || i11 - i10 < i13) {
            return false;
        }
        while (true) {
            int i14 = i13 - 1;
            if (i13 <= 0) {
                return true;
            }
            int i15 = i10 + 1;
            int i16 = i12 + 1;
            if (characterIterator.setIndex(i10) != characterIterator.setIndex(i12)) {
                return false;
            }
            i10 = i15;
            i12 = i16;
            i13 = i14;
        }
    }

    private static final boolean regionMatchesIgnoreCase(char[] cArr, int i10, int i11, int i12, int i13) {
        char upperCase;
        char upperCase2;
        if (i10 < 0 || i11 - i10 < i13) {
            return false;
        }
        while (true) {
            int i14 = i13 - 1;
            if (i13 <= 0) {
                return true;
            }
            int i15 = i10 + 1;
            char c6 = cArr[i10];
            int i16 = i12 + 1;
            char c10 = cArr[i12];
            if (c6 != c10 && (upperCase = Character.toUpperCase(c6)) != (upperCase2 = Character.toUpperCase(c10)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)) {
                return false;
            }
            i10 = i15;
            i12 = i16;
            i13 = i14;
        }
    }

    public RegularExpression(String str, String str2) throws ParseException {
        this.hasBackReferences = false;
        this.operations = null;
        this.context = null;
        this.firstChar = null;
        this.fixedString = null;
        this.fixedStringTable = null;
        this.fixedStringOnly = false;
        setPattern(str, str2);
    }

    public void setPattern(String str, String str2) throws ParseException {
        setPattern(str, REUtil.parseOptions(str2));
    }

    private static final boolean regionMatchesIgnoreCase(String str, int i10, int i11, String str2, int i12) {
        return str.regionMatches(true, i10, str2, 0, i12);
    }

    private static final boolean regionMatchesIgnoreCase(String str, int i10, int i11, int i12, int i13) {
        if (i11 - i10 < i13) {
            return false;
        }
        return str.regionMatches(true, i10, str, i12, i13);
    }

    private static final boolean regionMatchesIgnoreCase(CharacterIterator characterIterator, int i10, int i11, String str, int i12) {
        char upperCase;
        char upperCase2;
        if (i10 < 0 || i11 - i10 < i12) {
            return false;
        }
        int i13 = 0;
        while (true) {
            int i14 = i12 - 1;
            if (i12 <= 0) {
                return true;
            }
            int i15 = i10 + 1;
            char index = characterIterator.setIndex(i10);
            int i16 = i13 + 1;
            char cCharAt = str.charAt(i13);
            if (index != cCharAt && (upperCase = Character.toUpperCase(index)) != (upperCase2 = Character.toUpperCase(cCharAt)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)) {
                return false;
            }
            i10 = i15;
            i12 = i14;
            i13 = i16;
        }
    }

    private static final boolean regionMatchesIgnoreCase(CharacterIterator characterIterator, int i10, int i11, int i12, int i13) {
        char upperCase;
        char upperCase2;
        if (i10 < 0 || i11 - i10 < i13) {
            return false;
        }
        while (true) {
            int i14 = i13 - 1;
            if (i13 <= 0) {
                return true;
            }
            int i15 = i10 + 1;
            char index = characterIterator.setIndex(i10);
            int i16 = i12 + 1;
            char index2 = characterIterator.setIndex(i12);
            if (index != index2 && (upperCase = Character.toUpperCase(index)) != (upperCase2 = Character.toUpperCase(index2)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)) {
                return false;
            }
            i10 = i15;
            i12 = i16;
            i13 = i14;
        }
    }

    public RegularExpression(String str, Token token, int i10, boolean z4, int i11) {
        this.operations = null;
        this.context = null;
        this.firstChar = null;
        this.fixedString = null;
        this.fixedStringTable = null;
        this.fixedStringOnly = false;
        this.regex = str;
        this.tokentree = token;
        this.nofparen = i10;
        this.options = i11;
        this.hasBackReferences = z4;
    }

    public boolean matches(String str) {
        return matches(str, 0, str.length(), (Match) null);
    }

    public boolean matches(String str, int i10, int i11) {
        return matches(str, i10, i11, (Match) null);
    }

    public boolean matches(String str, Match match) {
        return matches(str, 0, str.length(), match);
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean matches(String str, int i10, int i11, Match match) {
        Context context;
        int i12;
        int iMatchString;
        int i13;
        int i14;
        int i15;
        synchronized (this) {
            try {
                if (this.operations == null) {
                    prepare();
                }
                if (this.context == null) {
                    this.context = new Context();
                }
            } finally {
            }
        }
        synchronized (this.context) {
            try {
                Context context2 = this.context;
                if (context2.inuse) {
                    context2 = new Context();
                }
                context = context2;
                context.reset(str, i10, i11, this.numberOfClosures);
            } finally {
            }
        }
        if (match != null) {
            match.setNumberOfGroups(this.nofparen);
            match.setSource(str);
        } else if (this.hasBackReferences) {
            match = new Match();
            match.setNumberOfGroups(this.nofparen);
        }
        context.match = match;
        if (isSet(this.options, 512)) {
            int iMatchString2 = matchString(context, this.operations, context.start, 1, this.options);
            if (iMatchString2 != context.limit) {
                return false;
            }
            Match match2 = context.match;
            if (match2 != null) {
                match2.setBeginning(0, context.start);
                context.match.setEnd(0, iMatchString2);
            }
            context.inuse = false;
            return true;
        }
        if (this.fixedStringOnly) {
            int iMatches = this.fixedStringTable.matches(str, context.start, context.limit);
            if (iMatches >= 0) {
                Match match3 = context.match;
                if (match3 != null) {
                    match3.setBeginning(0, iMatches);
                    context.match.setEnd(0, this.fixedString.length() + iMatches);
                }
                context.inuse = false;
                return true;
            }
            context.inuse = false;
            return false;
        }
        if (this.fixedString != null && this.fixedStringTable.matches(str, context.start, context.limit) < 0) {
            context.inuse = false;
            return false;
        }
        int i16 = context.limit - this.minlength;
        Op op = this.operations;
        int iMatchString3 = -1;
        if (op != null && op.type == 7 && op.getChild().type == 0) {
            if (isSet(this.options, 4)) {
                i12 = context.start;
                iMatchString = matchString(context, this.operations, i12, 1, this.options);
            } else {
                int i17 = context.start;
                boolean z4 = true;
                while (i17 <= i16) {
                    if (isEOLChar(str.charAt(i17))) {
                        z4 = true;
                    } else {
                        if (z4) {
                            iMatchString3 = matchString(context, this.operations, i17, 1, this.options);
                            if (iMatchString3 >= 0) {
                                break;
                            }
                        }
                        z4 = false;
                    }
                    i17++;
                }
                iMatchString = iMatchString3;
                i12 = i17;
            }
        } else {
            RangeToken rangeToken = this.firstChar;
            if (rangeToken != null) {
                if (isSet(this.options, 2)) {
                    RangeToken caseInsensitiveToken = this.firstChar.getCaseInsensitiveToken();
                    i13 = context.start;
                    while (i13 <= i16) {
                        char cCharAt = str.charAt(i13);
                        if (REUtil.isHighSurrogate(cCharAt) && (i15 = i13 + 1) < context.limit) {
                            if (!caseInsensitiveToken.match(REUtil.composeFromSurrogates(cCharAt, str.charAt(i15)))) {
                                continue;
                            }
                            i13++;
                        } else if (!caseInsensitiveToken.match(cCharAt)) {
                            char upperCase = Character.toUpperCase(cCharAt);
                            if (caseInsensitiveToken.match(upperCase) || caseInsensitiveToken.match(Character.toLowerCase(upperCase))) {
                                iMatchString3 = matchString(context, this.operations, i13, 1, this.options);
                                if (iMatchString3 >= 0) {
                                    break;
                                }
                            }
                            i13++;
                        }
                    }
                } else {
                    i13 = context.start;
                    while (i13 <= i16) {
                        int iCharAt = str.charAt(i13);
                        if (REUtil.isHighSurrogate(iCharAt) && (i14 = i13 + 1) < context.limit) {
                            iCharAt = REUtil.composeFromSurrogates(iCharAt, str.charAt(i14));
                        }
                        if (rangeToken.match(iCharAt)) {
                            iMatchString3 = matchString(context, this.operations, i13, 1, this.options);
                            if (iMatchString3 >= 0) {
                                break;
                            }
                        }
                        i13++;
                    }
                }
                iMatchString = iMatchString3;
                i12 = i13;
            } else {
                i12 = context.start;
                while (i12 <= i16) {
                    iMatchString3 = matchString(context, this.operations, i12, 1, this.options);
                    if (iMatchString3 >= 0) {
                        break;
                    }
                    i12++;
                }
                iMatchString = iMatchString3;
            }
        }
        if (iMatchString >= 0) {
            Match match4 = context.match;
            if (match4 != null) {
                match4.setBeginning(0, i12);
                context.match.setEnd(0, iMatchString);
            }
            context.inuse = false;
            return true;
        }
        context.inuse = false;
        return false;
    }

    public boolean matches(CharacterIterator characterIterator) {
        return matches(characterIterator, (Match) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean matches(CharacterIterator characterIterator, Match match) {
        Context context;
        int i10;
        int iMatchCharacterIterator;
        int i11;
        int i12;
        int i13;
        int beginIndex = characterIterator.getBeginIndex();
        int endIndex = characterIterator.getEndIndex();
        synchronized (this) {
            try {
                if (this.operations == null) {
                    prepare();
                }
                if (this.context == null) {
                    this.context = new Context();
                }
            } finally {
            }
        }
        synchronized (this.context) {
            try {
                Context context2 = this.context;
                if (context2.inuse) {
                    context2 = new Context();
                }
                context = context2;
                context.reset(characterIterator, beginIndex, endIndex, this.numberOfClosures);
            } finally {
            }
        }
        if (match != null) {
            match.setNumberOfGroups(this.nofparen);
            match.setSource(characterIterator);
        } else if (this.hasBackReferences) {
            match = new Match();
            match.setNumberOfGroups(this.nofparen);
        }
        context.match = match;
        if (isSet(this.options, 512)) {
            int iMatchCharacterIterator2 = matchCharacterIterator(context, this.operations, context.start, 1, this.options);
            if (iMatchCharacterIterator2 != context.limit) {
                return false;
            }
            Match match2 = context.match;
            if (match2 != null) {
                match2.setBeginning(0, context.start);
                context.match.setEnd(0, iMatchCharacterIterator2);
            }
            context.inuse = false;
            return true;
        }
        if (this.fixedStringOnly) {
            int iMatches = this.fixedStringTable.matches(characterIterator, context.start, context.limit);
            if (iMatches >= 0) {
                Match match3 = context.match;
                if (match3 != null) {
                    match3.setBeginning(0, iMatches);
                    context.match.setEnd(0, this.fixedString.length() + iMatches);
                }
                context.inuse = false;
                return true;
            }
            context.inuse = false;
            return false;
        }
        if (this.fixedString != null && this.fixedStringTable.matches(characterIterator, context.start, context.limit) < 0) {
            context.inuse = false;
            return false;
        }
        int i14 = context.limit - this.minlength;
        Op op = this.operations;
        int iMatchCharacterIterator3 = -1;
        if (op != null && op.type == 7 && op.getChild().type == 0) {
            if (isSet(this.options, 4)) {
                i10 = context.start;
                iMatchCharacterIterator = matchCharacterIterator(context, this.operations, i10, 1, this.options);
            } else {
                int i15 = context.start;
                boolean z4 = true;
                while (i15 <= i14) {
                    if (isEOLChar(characterIterator.setIndex(i15))) {
                        z4 = true;
                    } else {
                        if (z4) {
                            iMatchCharacterIterator3 = matchCharacterIterator(context, this.operations, i15, 1, this.options);
                            if (iMatchCharacterIterator3 >= 0) {
                                break;
                            }
                        }
                        z4 = false;
                    }
                    i15++;
                }
                iMatchCharacterIterator = iMatchCharacterIterator3;
                i10 = i15;
            }
        } else {
            RangeToken rangeToken = this.firstChar;
            if (rangeToken != null) {
                if (isSet(this.options, 2)) {
                    RangeToken caseInsensitiveToken = this.firstChar.getCaseInsensitiveToken();
                    i11 = context.start;
                    while (i11 <= i14) {
                        char index = characterIterator.setIndex(i11);
                        if (REUtil.isHighSurrogate(index) && (i13 = i11 + 1) < context.limit) {
                            if (!caseInsensitiveToken.match(REUtil.composeFromSurrogates(index, characterIterator.setIndex(i13)))) {
                                continue;
                            }
                            i11++;
                        } else if (!caseInsensitiveToken.match(index)) {
                            char upperCase = Character.toUpperCase(index);
                            if (caseInsensitiveToken.match(upperCase) || caseInsensitiveToken.match(Character.toLowerCase(upperCase))) {
                                iMatchCharacterIterator3 = matchCharacterIterator(context, this.operations, i11, 1, this.options);
                                if (iMatchCharacterIterator3 >= 0) {
                                    break;
                                }
                            }
                            i11++;
                        }
                    }
                } else {
                    i11 = context.start;
                    while (i11 <= i14) {
                        int index2 = characterIterator.setIndex(i11);
                        if (REUtil.isHighSurrogate(index2) && (i12 = i11 + 1) < context.limit) {
                            index2 = REUtil.composeFromSurrogates(index2, characterIterator.setIndex(i12));
                        }
                        if (rangeToken.match(index2)) {
                            iMatchCharacterIterator3 = matchCharacterIterator(context, this.operations, i11, 1, this.options);
                            if (iMatchCharacterIterator3 >= 0) {
                                break;
                            }
                        }
                        i11++;
                    }
                }
                iMatchCharacterIterator = iMatchCharacterIterator3;
                i10 = i11;
            } else {
                i10 = context.start;
                while (i10 <= i14) {
                    iMatchCharacterIterator3 = matchCharacterIterator(context, this.operations, i10, 1, this.options);
                    if (iMatchCharacterIterator3 >= 0) {
                        break;
                    }
                    i10++;
                }
                iMatchCharacterIterator = iMatchCharacterIterator3;
            }
        }
        if (iMatchCharacterIterator >= 0) {
            Match match4 = context.match;
            if (match4 != null) {
                match4.setBeginning(0, i10);
                context.match.setEnd(0, iMatchCharacterIterator);
            }
            context.inuse = false;
            return true;
        }
        context.inuse = false;
        return false;
    }
}
