package org.apache.xmlbeans.impl.piccolo.xml;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import org.apache.xmlbeans.impl.piccolo.io.FileFormatException;

/* JADX INFO: loaded from: classes7.dex */
final class XMLDeclParser {
    public static final int ENCODING = 4;
    public static final int GOT_ENCODING = 5;
    public static final int GOT_STANDALONE = 7;
    public static final int GOT_VERSION = 3;
    public static final int NO_DECLARATION = -1;
    public static final int STANDALONE = 6;
    public static final int SUCCESS = 1;
    public static final int VERSION = 2;
    public static final int XML_DECL = 1;
    public static final int YYEOF = -1;
    public static final int YYINITIAL = 0;
    private static final int YY_BUFFERSIZE = 0;
    private static final int YY_ILLEGAL_STATE = 1;
    private static final int YY_NO_MATCH = 2;
    private static final int YY_PUSHBACK_2BIG = 3;
    private static final int YY_SKIP_2BIG = 4;
    private static final int YY_UNKNOWN_ERROR = 0;
    private static final String yy_packed0 = "\u0006\t\u0001\n$\t\u0001\u000b\u0001\f\u0005\u000b\u0001\r5\u000b\u0001\u000e\u0003\u000b\u0001\u000f\u0015\u000b\u0001\u0010\u0005\u000b\u0001\r5\u000b\u0001\u0011\u0003\u000b\u0001\u0012\u0015\u000b\u0001\u0013\u0005\u000b\u0001\r5\u000b\u0001\u0014\u0003\u000b\u0001\u0015\u0015\u000b\u0001\u0016\u0005\u000b\u0001\r#\u000b2\u0000\u0001\u0017$\u0000\u0001\u0018\u0005\u0000\u0001\u0019\u0003\u0000\u0001\u001a\u0001\u001b\u0001\u0000\u0001\u001c8\u0000\u0001\u001d\u0011\u0000\u0003\u001e\u0002\u0000\n\u001e\u0001\u0000\u0001\u001f\u0002\u001e\u0001\u0000\u0005\u001e\u0001\u0000\u000e\u001e\u0003\u0000\u0003 \u0002\u0000\n \u0001\u0000\u0001!\u0002 \u0001\u0000\u0005 \u0001\u0000\u000e \u0001\u0000\u0001\"\u0005\u0000\u0001\u0019\u0004\u0000\u0001\u001b\u0001\u0000\u0001\u001c \u0000\u0001#\u0003\u0000\n#\u0005\u0000\u0005#\u0001\u0000\u0001$\u0002#\u0002\u0000\u0001#\u0001%\u0001#\u0001&\u0001\u0000\u0001#\u0002\u0000\u0001#\u0004\u0000\u0001'\u0003\u0000\n'\u0005\u0000\u0005'\u0001\u0000\u0001(\u0002'\u0002\u0000\u0001'\u0001)\u0001'\u0001*\u0001\u0000\u0001'\u0002\u0000\u0001'\u0001\u0000\u0001+\u0005\u0000\u0001\u0019\u0006\u0000\u0001\u001c-\u0000\u0001,\u0018\u0000\u0001-\u0011\u0000\u0001.\u0018\u0000\u0001/\u0001\u0000\u00010\u0005\u0000\u0001\u0019+\u0000\u00011.\u0000\u00012/\u0000\u000133\u0000\u00014\u0013\u0000\u0003\u001e\u0002\u0000\n\u001e\u00015\u0003\u001e\u0001\u0000\u0005\u001e\u0001\u0000\u000e\u001e\u0003\u0000\u0003\u001e\u0002\u0000\n\u001e\u00015\u0001\u001e\u00016\u0001\u001e\u0001\u0000\u0005\u001e\u0001\u0000\u000e\u001e\u0003\u0000\u0003 \u0002\u0000\n \u0001\u0000\u0003 \u00015\u0005 \u0001\u0000\u000e \u0003\u0000\u0003 \u0002\u0000\n \u0001\u0000\u0001 \u00017\u0001 \u00015\u0005 \u0001\u0000\u000e \u0004\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\u000e#\u0004\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\u0001#\u00019\u0003#\u0001:\b#\u0004\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\u0005#\u0001;\b#\u0004\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\u0005#\u0001<\b#\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\u000e'\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\u0001'\u0001=\u0003'\u0001>\b'\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\u0005'\u0001?\b'\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\u0005'\u0001@\b'\u0010\u0000\u0001A&\u0000\u0001B.\u0000\u0001C&\u0000\u0001D'\u0000\u0001E.\u0000\u0001F4\u0000\u0001G.\u0000\u0001H\u0012\u0000\u0003\u001e\u0002\u0000\n\u001e\u00015\u0002\u001e\u0001I\u0001\u0000\u0005\u001e\u0001\u0000\u000e\u001e\u0003\u0000\u0003 \u0002\u0000\n \u0001\u0000\u0002 \u0001J\u00015\u0005 \u0001\u0000\u000e \u0004\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\u0002#\u0001K\u000b#\u0004\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\u0003#\u0001L\n#\u0004\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\u0007#\u0001M\u0006#\u0004\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\n#\u0001N\u0003#\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\u0002'\u0001O\u000b'\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\u0003'\u0001P\n'\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\u0007'\u0001Q\u0006'\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\n'\u0001R\u0003'\u0012\u0000\u0001S&\u0000\u0001T2\u0000\u0001S\"\u0000\u0001U&\u0000\u0001V.\u0000\u0001W,\u0000\u0001X+\u0000\u0001Y\u001c\u0000\u0003\u001e\u0002\u0000\n\u001e\u0001Z\u0003\u001e\u0001\u0000\u0005\u001e\u0001\u0000\u000e\u001e\u0003\u0000\u0003 \u0002\u0000\n \u0001\u0000\u0003 \u0001Z\u0005 \u0001\u0000\u000e \u0004\u0000\u0002#\u0002\u0000\n#\u00018\u0001[\u0002#\u0001\u0000\u0005#\u0001\u0000\u0003#\u0001\\\u0001]\t#\u0004\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\u0006#\u0001%\u0007#\u0004\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\b#\u0001^\u0005#\u0004\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\u0003#\u0001_\n#\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0001`\u0002'\u00018\u0005'\u0001\u0000\u0003'\u0001a\u0001b\t'\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\u0006'\u0001)\u0007'\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\b'\u0001c\u0005'\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\u0003'\u0001d\n'\u0012\u0000\u0001e.\u0000\u0001e\u0015\u0000\u0001f8\u0000\u0001g3\u0000\u0001h*\u0000\u0001i\u0016\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\t#\u0001j\u0004#\u0004\u0000\u0002#\u0002\u0000\n#\u00018\u0001[\u0002#\u0001\u0000\u0005#\u0001\u0000\u0004#\u0001]\t#\u0004\u0000\u0002#\u0002\u0000\n#\u0001k\u0003#\u0001\u0000\u0005#\u0001\u0000\u000e#\u0004\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\b#\u0001l\u0005#\u0004\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\u0004#\u0001m\t#\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\t'\u0001n\u0004'\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0001`\u0002'\u00018\u0005'\u0001\u0000\u0004'\u0001b\t'\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u0001k\u0005'\u0001\u0000\u000e'\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\b'\u0001o\u0005'\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\u0004'\u0001p\t'\u0010\u0000\u0001q)\u0000\u0001r6\u0000\u0001s\u0013\u0000\u0002#\u0002\u0000\n#\u0001t\u0003#\u0001\u0000\u0005#\u0001\u0000\u000e#\u0004\u0000\u0002#\u0002\u0000\n#\u0001u\u0003#\u0001\u0000\u0005#\u0001\u0000\u000e#\u0004\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\u0004#\u0001v\t#\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u0001t\u0005'\u0001\u0000\u000e'\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u0001u\u0005'\u0001\u0000\u000e'\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\u0004'\u0001w\t'\u0011\u0000\u0001x*\u0000\u0001y#\u0000\u0001z$\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\u000b#\u0001{\u0002#\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\u000b'\u0001|\u0002'\u0001\u0000\u0001x\u0001}A\u0000\u0001~!\u0000\u0001\u007f\u001e\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\f#\u0001\u0080\u0001#\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\f'\u0001\u0081\u0001'\u0001\u0000\u0001}*\u0000\u0001~\u0001\u00829\u0000\u0001\u0083\u001d\u0000\u0002#\u0002\u0000\n#\u00018\u0003#\u0001\u0000\u0005#\u0001\u0000\u0003#\u0001\u0084\n#\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u00018\u0005'\u0001\u0000\u0003'\u0001\u0085\n'\u0001\u0000\u0001\u00825\u0000\u0001\u0086\"\u0000\u0002#\u0002\u0000\n#\u00018\u0001\u0087\u0002#\u0001\u0000\u0005#\u0001\u0000\u000e#\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0001\u0088\u0002'\u00018\u0005'\u0001\u0000\u000e'\u0001\u0000\u0001\u0086\u0001\u0089,\u0000\u0002#\u0002\u0000\n#\u0001\u008a\u0003#\u0001\u0000\u0005#\u0001\u0000\u000e#\u0004\u0000\u0002'\u0002\u0000\n'\u0001\u0000\u0003'\u0001\u008a\u0005'\u0001\u0000\u000e'\u0001\u0000\u0001\u0089)\u0000";
    private String xmlEncoding;
    private boolean xmlStandalone;
    private boolean xmlStandaloneDeclared;
    private String xmlVersion;
    private boolean yy_atBOL;
    private boolean yy_atEOF;
    private char[] yy_buffer;
    private char[] yy_buffer_l;
    private int yy_currentPos;
    private int yy_currentPos_l;
    private int yy_endRead;
    private int yy_endRead_l;
    private int yy_lexical_state;
    private int yy_markedPos;
    private int yy_markedPos_l;
    private boolean yy_prev_sawCR;
    private int yy_pushbackPos;
    private Reader yy_reader;
    private char[] yy_saved_buffer;
    private boolean yy_sawCR;
    private int yy_startRead;
    private int yy_startRead_l;
    private int yy_state;
    private int yychar;
    private char[] yycmap_l;
    private int yycolumn;
    private int yycolumn_next;
    private int yyline;
    private int yyline_next;
    private static final String yycmap_packed = "\t\u0000\u0001\u0001\u0001\u0001\u0002\u0000\u0001\u0001\u0012\u0000\u0001\u0001\u0001\u0000\u0001\u0012\u0004\u0000\u0001\u0016\u0005\u0000\u0001 \u0001\u0014\u0001\u0000\u0001\u0015\u0001\u0013\u0003\u0005\u0001(\u0001&\u0001\u0005\u0001!\u0001)\u0001\u0003\u0001\u0000\u0001\u0006\u0001\u0002\u0001\u001c\u0001\u0007\u0001\u0000\u0001#\u0001\u0004\u0001$\u0002\u0004\u0001\u001f\u0002\u0004\u0001%\u0005\u0004\u0001'\u0003\u0004\u0001\"\u0001\u001e\u0001\u001d\u0005\u0004\u0004\u0000\u0001\u0005\u0001\u0000\u0001\u001b\u0001\u0004\u0001\u0017\u0001\u0018\u0001\f\u0001\u0004\u0001\u0019\u0001\u0004\u0001\u000f\u0002\u0004\u0001\n\u0001\t\u0001\u0011\u0001\u0010\u0002\u0004\u0001\r\u0001\u000e\u0001\u001a\u0001\u0004\u0001\u000b\u0001\u0004\u0001\b\u0001*\u0001\u0004ﾅ\u0000";
    private static final char[] yycmap = yy_unpack_cmap(yycmap_packed);
    private static final int[] yy_rowMap = {0, 43, 86, 129, 172, 215, 258, 301, 344, 387, 344, 430, 473, 516, 559, 602, 645, 688, 731, 774, 817, 860, TypedValues.Custom.TYPE_STRING, 430, 473, 946, 989, 1032, 344, 1075, 1118, 1161, 1204, 602, 1247, 1290, 1333, 1376, 1419, 1462, 1505, 1548, 731, 1591, 1634, 1677, 1720, 860, 1763, 1806, 1849, 1892, 344, 1935, 1978, 344, 2021, 2064, 2107, 2150, 2193, 2236, 2279, 2322, 2365, 2408, 2451, 2494, 2537, 2580, 2623, 2666, 2709, 2752, 2795, 2838, 2881, 2924, 2967, 3010, 3053, 3096, 344, 3139, 3182, 3225, 3268, 3311, 3354, 344, 3397, 3440, 3483, 3526, 3569, 3612, 3655, 3698, 3741, 3784, 344, 3225, 3827, 3870, 3913, 3956, 344, 3999, 4042, 4085, 4128, 4171, 4214, 4257, 4300, 344, 344, 4343, 4386, 4429, 4472, 4515, 4558, 4601, 4644, 4687, 4730, 4773, 4816, 4859, 4902, 4945, 4988, 5031, 5074, 5117, 5160, 344};
    private static final int[] yytrans = yy_unpack();
    private static final String[] YY_ERROR_MSG = {"Unkown internal scanner error", "Internal error: unknown state", "Error: could not match input", "Error: pushback value was too large", "Error: skip value was too large"};
    private static final byte[] YY_ATTRIBUTE = {0, 0, 0, 0, 0, 0, 0, 0, 9, 1, 9, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 9, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 9, 0, 0, 9, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 9, 0, 0, 2, 0, 0, 0, 9, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 9, 5, 0, 0, 0, 0, 9, 0, 0, 0, 0, 0, 0, 0, 0, 9, 9, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1, 9};

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XMLDeclParser(char[] cArr, int i10, int i11) throws IOException {
        this.yy_lexical_state = 0;
        this.yy_buffer = new char[0];
        this.yy_saved_buffer = null;
        this.yy_atBOL = true;
        this.xmlVersion = null;
        this.xmlEncoding = null;
        this.xmlStandalone = false;
        this.xmlStandaloneDeclared = false;
        this.yy_sawCR = false;
        this.yy_prev_sawCR = false;
        this.yyline_next = 0;
        this.yycolumn_next = 0;
        yyreset(cArr, i10, i11);
    }

    private void yy_ScanError(int i10) {
        String str;
        try {
            str = YY_ERROR_MSG[i10];
        } catch (ArrayIndexOutOfBoundsException unused) {
            str = YY_ERROR_MSG[0];
        }
        throw new Error(str);
    }

    private final int yy_doCount(int i10) {
        if (i10 != 10) {
            if (i10 != 13) {
                this.yy_sawCR = false;
                this.yycolumn_next++;
            } else {
                this.yyline_next++;
                this.yycolumn_next = 0;
                this.yy_sawCR = true;
            }
        } else if (this.yy_sawCR) {
            this.yy_sawCR = false;
        } else {
            this.yyline_next++;
            this.yycolumn_next = 0;
        }
        return i10;
    }

    private boolean yy_refill() throws IOException {
        int i10 = this.yy_startRead;
        if (i10 > 0) {
            char[] cArr = this.yy_buffer;
            System.arraycopy(cArr, i10, cArr, 0, this.yy_endRead - i10);
            int i11 = this.yy_endRead;
            int i12 = this.yy_startRead;
            this.yy_endRead = i11 - i12;
            this.yy_currentPos -= i12;
            this.yy_markedPos -= i12;
            this.yy_pushbackPos -= i12;
            this.yy_startRead = 0;
        }
        int i13 = this.yy_markedPos;
        char[] cArr2 = this.yy_buffer;
        if (i13 >= cArr2.length || this.yy_currentPos >= cArr2.length) {
            char[] cArr3 = new char[cArr2.length * 2];
            System.arraycopy(cArr2, 0, cArr3, 0, cArr2.length);
            this.yy_buffer = cArr3;
        }
        Reader reader = this.yy_reader;
        char[] cArr4 = this.yy_buffer;
        int i14 = this.yy_endRead;
        int i15 = reader.read(cArr4, i14, cArr4.length - i14);
        if (i15 < 0) {
            return true;
        }
        this.yy_endRead += i15;
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int[] yy_unpack() {
        int[] iArr = new int[5203];
        yy_unpack(yy_packed0, 0, iArr);
        return iArr;
    }

    private static char[] yy_unpack_cmap(String str) {
        char[] cArr = new char[65536];
        int i10 = 0;
        int i11 = 0;
        while (i10 < 144) {
            int i12 = i10 + 1;
            int iCharAt = str.charAt(i10);
            i10 += 2;
            char cCharAt = str.charAt(i12);
            do {
                cArr[i11] = cCharAt;
                iCharAt--;
                i11++;
            } while (iCharAt > 0);
        }
        return cArr;
    }

    private void yypushback(int i10) {
        if (i10 > yylength()) {
            yy_ScanError(3);
        }
        this.yy_markedPos -= i10;
        this.yyline_next = this.yyline;
        this.yycolumn_next = this.yycolumn;
        this.yy_sawCR = this.yy_prev_sawCR;
        for (int i11 = this.yy_startRead; i11 < this.yy_markedPos; i11++) {
            yy_doCount(this.yy_buffer[i11]);
        }
    }

    public int getCharsRead() {
        return this.yychar + yylength();
    }

    public String getXMLEncoding() {
        return this.xmlEncoding;
    }

    public String getXMLVersion() {
        return this.xmlVersion;
    }

    public boolean isXMLStandalone() {
        return this.xmlStandalone;
    }

    public boolean isXMLStandaloneDeclared() {
        return this.xmlStandaloneDeclared;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:135:0x00a2 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:138:0x0032 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:139:0x0032 */
    public int parse() throws IOException {
        byte b;
        this.yy_endRead_l = this.yy_endRead;
        this.yy_buffer_l = this.yy_buffer;
        this.yycmap_l = yycmap;
        int[] iArr = yytrans;
        int[] iArr2 = yy_rowMap;
        byte[] bArr = YY_ATTRIBUTE;
        this.yy_pushbackPos = -1;
        int i10 = -1;
        while (true) {
            int i11 = this.yy_markedPos;
            this.yy_markedPos_l = i11;
            this.yychar = (i11 - this.yy_startRead) + this.yychar;
            this.yy_startRead = i11;
            this.yy_currentPos = i11;
            this.yy_currentPos_l = i11;
            this.yy_startRead_l = i11;
            this.yy_state = this.yy_lexical_state;
            int i12 = -1;
            boolean z4 = false;
            while (true) {
                int i13 = this.yy_currentPos_l;
                if (i13 < this.yy_endRead_l) {
                    char[] cArr = this.yy_buffer_l;
                    this.yy_currentPos_l = i13 + 1;
                    b = cArr[i13];
                } else if (this.yy_atEOF) {
                    b = -1;
                } else {
                    this.yy_currentPos = i13;
                    this.yy_markedPos = this.yy_markedPos_l;
                    this.yy_pushbackPos = i10;
                    boolean zYy_refill = yy_refill();
                    int i14 = this.yy_currentPos;
                    this.yy_currentPos_l = i14;
                    this.yy_markedPos_l = this.yy_markedPos;
                    char[] cArr2 = this.yy_buffer;
                    this.yy_buffer_l = cArr2;
                    this.yy_endRead_l = this.yy_endRead;
                    int i15 = this.yy_pushbackPos;
                    if (zYy_refill) {
                        b = -1;
                        i10 = i15;
                    } else {
                        this.yy_currentPos_l = i14 + 1;
                        i10 = i15;
                        b = cArr2[i14];
                    }
                }
                int i16 = iArr[iArr2[this.yy_state] + this.yycmap_l[b == true ? 1 : 0]];
                if (i16 != -1) {
                    this.yy_state = i16;
                    byte b4 = bArr[i16];
                    if ((b4 & 2) == 2) {
                        i10 = this.yy_currentPos_l;
                    }
                    if ((b4 & 1) == 1) {
                        z4 = (b4 & 4) == 4;
                        this.yy_markedPos_l = this.yy_currentPos_l;
                        if ((b4 & 8) == 8) {
                            i12 = i16;
                        } else {
                            i12 = i16;
                        }
                    }
                }
            }
            this.yy_markedPos = this.yy_markedPos_l;
            if (z4) {
                this.yy_markedPos = i10;
            }
            if (i12 == 28) {
                return 1;
            }
            if (i12 == 52) {
                this.xmlVersion = yytext(1, yylength() - 2);
                yybegin(3);
            } else if (i12 == 55) {
                this.xmlEncoding = yytext(1, yylength() - 2);
                yybegin(5);
            } else if (i12 == 82) {
                this.xmlStandalone = false;
                yybegin(7);
            } else if (i12 == 89) {
                this.xmlVersion = "1.0";
                yybegin(3);
            } else if (i12 == 106) {
                this.xmlEncoding = "UTF-8";
                yybegin(5);
            } else if (i12 == 124) {
                yybegin(2);
            } else if (i12 == 129) {
                yybegin(4);
            } else if (i12 == 100) {
                this.xmlStandalone = true;
                yybegin(7);
            } else if (i12 == 101) {
                yybegin(1);
            } else if (i12 == 115) {
                this.xmlEncoding = C.UTF16_NAME;
                yybegin(5);
            } else if (i12 == 116) {
                this.xmlEncoding = C.ASCII_NAME;
                yybegin(5);
            } else if (i12 == 136) {
                this.xmlStandaloneDeclared = true;
                yybegin(6);
            } else if (i12 != 137) {
                switch (i12) {
                    case 8:
                    case 9:
                        return -1;
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                        throw new FileFormatException("XML Declaration not well-formed", -1, -1);
                    default:
                        switch (i12) {
                            case 139:
                            case 140:
                            case 141:
                            case 142:
                            case 143:
                            case 144:
                            case 145:
                            case 146:
                            case 147:
                            case 148:
                            case 149:
                            case 150:
                            case 151:
                            case 152:
                            case 153:
                            case 154:
                                continue;
                            default:
                                if (b == -1 && this.yy_startRead == this.yy_currentPos) {
                                    this.yy_atEOF = true;
                                    return -1;
                                }
                                yy_ScanError(2);
                                break;
                        }
                        break;
                }
            } else {
                this.xmlEncoding = C.ISO88591_NAME;
                yybegin(5);
            }
        }
    }

    public void reset(char[] cArr, int i10, int i11) throws IOException {
        this.xmlEncoding = null;
        this.xmlVersion = null;
        this.xmlStandalone = false;
        this.xmlStandaloneDeclared = false;
        yyreset(cArr, i10, i11);
    }

    public final void yybegin(int i10) {
        this.yy_lexical_state = i10;
    }

    public final int yybufferLeft() {
        return this.yy_endRead - this.yy_markedPos;
    }

    public final char yycharat(int i10) {
        return this.yy_buffer[this.yy_startRead + i10];
    }

    public final void yyclose() throws IOException {
        this.yy_atEOF = true;
        this.yy_endRead = this.yy_startRead;
        Reader reader = this.yy_reader;
        if (reader != null) {
            reader.close();
        }
    }

    public final int yylength() {
        return this.yy_markedPos - this.yy_startRead;
    }

    public final void yynextAction() {
        this.yyline = this.yyline_next;
        this.yycolumn = this.yycolumn_next;
        int i10 = this.yy_markedPos;
        this.yy_startRead = i10;
        this.yy_currentPos = i10;
    }

    public final int yynextBufferChar() throws IOException {
        char[] cArr = this.yy_buffer;
        int i10 = this.yy_markedPos;
        this.yy_markedPos = i10 + 1;
        char c6 = cArr[i10];
        yy_doCount(c6);
        return c6;
    }

    public final int yynextChar() throws IOException {
        char c6;
        int i10 = this.yy_markedPos;
        if (i10 < this.yy_endRead) {
            char[] cArr = this.yy_buffer;
            this.yy_markedPos = i10 + 1;
            c6 = cArr[i10];
        } else {
            if (this.yy_atEOF) {
                return -1;
            }
            boolean zYy_refill = yy_refill();
            char[] cArr2 = this.yy_buffer;
            this.yy_buffer_l = cArr2;
            this.yy_endRead_l = this.yy_endRead;
            if (zYy_refill) {
                return -1;
            }
            int i11 = this.yy_markedPos;
            this.yy_markedPos = i11 + 1;
            c6 = cArr2[i11];
        }
        yy_doCount(c6);
        return c6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void yyreset(Reader reader) throws IOException {
        yyclose();
        char[] cArr = this.yy_saved_buffer;
        if (cArr != null) {
            this.yy_buffer = cArr;
            this.yy_saved_buffer = null;
        }
        this.yy_reader = reader;
        this.yy_atBOL = true;
        this.yy_atEOF = false;
        this.yy_startRead = 0;
        this.yy_endRead = 0;
        this.yy_pushbackPos = 0;
        this.yy_markedPos = 0;
        this.yy_currentPos = 0;
        this.yycolumn = 0;
        this.yychar = 0;
        this.yyline = 0;
        this.yy_lexical_state = 0;
        this.yy_state = 0;
        this.yy_sawCR = false;
        this.yycolumn_next = 0;
        this.yyline_next = 0;
    }

    public final void yyskip(int i10) {
        int i11 = this.yy_markedPos + i10;
        this.yy_markedPos = i11;
        this.yy_markedPos_l = i11;
        if (i11 > this.yy_endRead) {
            yy_ScanError(4);
        }
    }

    public final int yystate() {
        return this.yy_lexical_state;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String yytext() {
        char[] cArr = this.yy_buffer;
        int i10 = this.yy_startRead;
        return new String(cArr, i10, this.yy_markedPos - i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final String yytext(int i10, int i11) {
        return new String(this.yy_buffer, this.yy_startRead + i10, i11);
    }

    private static int yy_unpack(String str, int i10, int[] iArr) {
        int length = str.length();
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            int iCharAt = str.charAt(i11);
            i11 += 2;
            int iCharAt2 = str.charAt(i12) - 1;
            do {
                iArr[i10] = iCharAt2;
                iCharAt--;
                i10++;
            } while (iCharAt > 0);
        }
        return i10;
    }

    public final void yyreset(char[] cArr, int i10, int i11) throws IOException {
        yyclose();
        if (this.yy_saved_buffer == null) {
            this.yy_saved_buffer = this.yy_buffer;
        }
        this.yy_buffer = cArr;
        this.yy_reader = null;
        this.yy_atBOL = true;
        this.yy_atEOF = true;
        this.yy_startRead = i10;
        this.yy_pushbackPos = i10;
        this.yy_markedPos = i10;
        this.yy_currentPos = i10;
        int i12 = i10 + i11;
        this.yy_endRead = i12;
        this.yycolumn = 0;
        this.yychar = 0;
        this.yyline = 0;
        this.yy_lexical_state = 0;
        this.yy_state = 0;
        this.yy_sawCR = false;
        this.yycolumn_next = 0;
        this.yyline_next = 0;
        this.yy_endRead_l = i12;
        this.yy_buffer_l = cArr;
    }

    public XMLDeclParser() {
        this.yy_lexical_state = 0;
        this.yy_buffer = new char[0];
        this.yy_saved_buffer = null;
        this.yy_atBOL = true;
        this.xmlVersion = null;
        this.xmlEncoding = null;
        this.xmlStandalone = false;
        this.xmlStandaloneDeclared = false;
        this.yy_sawCR = false;
        this.yy_prev_sawCR = false;
        this.yyline_next = 0;
        this.yycolumn_next = 0;
    }

    public XMLDeclParser(Reader reader) {
        this.yy_lexical_state = 0;
        this.yy_buffer = new char[0];
        this.yy_saved_buffer = null;
        this.yy_atBOL = true;
        this.xmlVersion = null;
        this.xmlEncoding = null;
        this.xmlStandalone = false;
        this.xmlStandaloneDeclared = false;
        this.yy_sawCR = false;
        this.yy_prev_sawCR = false;
        this.yyline_next = 0;
        this.yycolumn_next = 0;
        this.yy_reader = reader;
    }

    public XMLDeclParser(InputStream inputStream) {
        this(new InputStreamReader(inputStream));
    }
}
