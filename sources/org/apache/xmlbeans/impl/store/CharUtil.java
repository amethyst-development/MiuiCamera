package org.apache.xmlbeans.impl.store;

import A.C0542c0;
import java.io.PrintStream;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes7.dex */
public final class CharUtil {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static int CHARUTIL_INITIAL_BUFSIZE = 0;
    private static final int MAX_COPY = 64;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$store$CharUtil;
    private static ThreadLocal tl_charUtil;
    public int _cchSrc;
    private int _charBufSize;
    private CharIterator _charIter = new CharIterator();
    private char[] _currentBuffer;
    private int _currentOffset;
    public int _offSrc;

    public static final class CharIterator {
        static final /* synthetic */ boolean $assertionsDisabled;
        private int _cchRoot;
        private int _maxPos;
        private int _minPos;
        private int _offLeaf;
        private int _offRoot;
        private int _pos;
        private char[] _srcLeafChars;
        private String _srcLeafString;
        private Object _srcRoot;

        static {
            if (CharUtil.class$org$apache$xmlbeans$impl$store$CharUtil == null) {
                CharUtil.class$org$apache$xmlbeans$impl$store$CharUtil = CharUtil.class$("org.apache.xmlbeans.impl.store.CharUtil");
            }
            $assertionsDisabled = true;
        }

        private char currentChar() {
            int i10 = (this._offLeaf + this._pos) - this._minPos;
            char[] cArr = this._srcLeafChars;
            return cArr == null ? this._srcLeafString.charAt(i10) : cArr[i10];
        }

        public boolean hasNext() {
            return this._pos < this._cchRoot;
        }

        public boolean hasPrev() {
            return this._pos > 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public void init(Object obj, int i10, int i11) {
            init(obj, i10, i11, 0);
        }

        public void movePos(int i10) {
            if (!$assertionsDisabled && (i10 < 0 || i10 > this._cchRoot)) {
                throw new AssertionError();
            }
            if (i10 < this._minPos || i10 > this._maxPos) {
                Object obj = this._srcRoot;
                int i11 = this._offRoot;
                int i12 = i11 + i10;
                int i13 = this._cchRoot;
                this._offLeaf = i11;
                while (obj instanceof CharJoin) {
                    CharJoin charJoin = (CharJoin) obj;
                    int i14 = charJoin._cchLeft;
                    if (i12 < i14) {
                        Object obj2 = charJoin._srcLeft;
                        int i15 = charJoin._offLeft;
                        this._offLeaf = i15;
                        i12 += i15;
                        obj = obj2;
                        i13 = i14;
                    } else {
                        Object obj3 = charJoin._srcRight;
                        int i16 = charJoin._offRight;
                        this._offLeaf = i16;
                        i12 -= i14 - i16;
                        i13 -= i14;
                        obj = obj3;
                    }
                }
                int i17 = i10 - (i12 - this._offLeaf);
                this._minPos = i17;
                int i18 = i13 + i17;
                this._maxPos = i18;
                if (i10 < this._cchRoot) {
                    this._maxPos = i18 - 1;
                }
                this._srcLeafChars = null;
                this._srcLeafString = null;
                if (obj instanceof char[]) {
                    this._srcLeafChars = (char[]) obj;
                } else {
                    this._srcLeafString = (String) obj;
                }
                if (!$assertionsDisabled && (i10 < i17 || i10 > this._maxPos)) {
                    throw new AssertionError();
                }
            }
            this._pos = i10;
        }

        public char next() {
            if (!$assertionsDisabled && !hasNext()) {
                throw new AssertionError();
            }
            char cCurrentChar = currentChar();
            movePos(this._pos + 1);
            return cCurrentChar;
        }

        public char prev() {
            if (!$assertionsDisabled && !hasPrev()) {
                throw new AssertionError();
            }
            movePos(this._pos - 1);
            return currentChar();
        }

        public void release() {
            this._srcRoot = null;
            this._srcLeafString = null;
            this._srcLeafChars = null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public void init(Object obj, int i10, int i11, int i12) {
            if (!$assertionsDisabled && !CharUtil.isValid(obj, i10, i11)) {
                throw new AssertionError();
            }
            release();
            this._srcRoot = obj;
            this._offRoot = i10;
            this._cchRoot = i11;
            this._maxPos = -1;
            this._minPos = -1;
            movePos(i12);
        }
    }

    public static final class CharJoin {
        static final /* synthetic */ boolean $assertionsDisabled;
        static final int MAX_DEPTH = 64;
        public final int _cchLeft;
        public final int _depth;
        public final int _offLeft;
        public final int _offRight;
        public final Object _srcLeft;
        public final Object _srcRight;

        static {
            if (CharUtil.class$org$apache$xmlbeans$impl$store$CharUtil == null) {
                CharUtil.class$org$apache$xmlbeans$impl$store$CharUtil = CharUtil.class$("org.apache.xmlbeans.impl.store.CharUtil");
            }
            $assertionsDisabled = true;
        }

        public CharJoin(Object obj, int i10, int i11, Object obj2, int i12) {
            int i13;
            this._srcLeft = obj;
            this._offLeft = i10;
            this._cchLeft = i11;
            this._srcRight = obj2;
            this._offRight = i12;
            int i14 = obj instanceof CharJoin ? ((CharJoin) obj)._depth : 0;
            if ((obj2 instanceof CharJoin) && (i13 = ((CharJoin) obj2)._depth) > i14) {
                i14 = i13;
            }
            int i15 = i14 + 1;
            this._depth = i15;
            if (!$assertionsDisabled && i15 > 66) {
                throw new AssertionError();
            }
        }

        private int cchRight(int i10, int i11) {
            return Math.max(0, (i11 - this._cchLeft) - i10);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private void dumpChars(int i10, int i11) {
            dumpChars(System.out, i10, i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void getChars(char[] cArr, int i10, int i11, int i12) {
            if (!$assertionsDisabled && i12 <= 0) {
                throw new AssertionError();
            }
            int i13 = this._cchLeft;
            if (i11 >= i13) {
                CharUtil.getChars(cArr, i10, this._srcRight, (this._offRight + i11) - i13, i12);
                return;
            }
            int iMin = Math.min(i13 - i11, i12);
            CharUtil.getChars(cArr, i10, this._srcLeft, this._offLeft + i11, iMin);
            if (i12 > iMin) {
                CharUtil.getChars(cArr, i10 + iMin, this._srcRight, this._offRight, i12 - iMin);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void getString(StringBuffer stringBuffer, int i10, int i11) {
            if (!$assertionsDisabled && i11 <= 0) {
                throw new AssertionError();
            }
            int i12 = this._cchLeft;
            if (i10 >= i12) {
                CharUtil.getString(stringBuffer, this._srcRight, (this._offRight + i10) - i12, i11);
                return;
            }
            int iMin = Math.min(i12 - i10, i11);
            CharUtil.getString(stringBuffer, this._srcLeft, this._offLeft + i10, iMin);
            if (i11 > iMin) {
                CharUtil.getString(stringBuffer, this._srcRight, this._offRight, i11 - iMin);
            }
        }

        public int depth() {
            Object obj = this._srcLeft;
            int iDepth = obj instanceof CharJoin ? ((CharJoin) obj).depth() : 0;
            Object obj2 = this._srcRight;
            if (obj2 instanceof CharJoin) {
                iDepth = Math.max(((CharJoin) obj2).depth(), iDepth);
            }
            return iDepth + 1;
        }

        public boolean isValid(int i10, int i11) {
            int i12 = this._depth;
            if (i12 > 2) {
                return true;
            }
            if ($assertionsDisabled || i12 == depth()) {
                return i10 >= 0 && i11 >= 0 && CharUtil.isValid(this._srcLeft, this._offLeft, this._cchLeft) && CharUtil.isValid(this._srcRight, this._offRight, cchRight(i10, i11));
            }
            throw new AssertionError();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX INFO: Access modifiers changed from: private */
        public void dumpChars(PrintStream printStream, int i10, int i11) {
            printStream.print("( ");
            CharUtil.dumpChars(printStream, this._srcLeft, this._offLeft, this._cchLeft);
            printStream.print(", ");
            CharUtil.dumpChars(printStream, this._srcRight, this._offRight, cchRight(i10, i11));
            printStream.print(" )");
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$store$CharUtil == null) {
            class$org$apache$xmlbeans$impl$store$CharUtil = class$("org.apache.xmlbeans.impl.store.CharUtil");
        }
        $assertionsDisabled = true;
        CHARUTIL_INITIAL_BUFSIZE = 32768;
        tl_charUtil = new ThreadLocal() { // from class: org.apache.xmlbeans.impl.store.CharUtil.1
            @Override // java.lang.ThreadLocal
            public Object initialValue() {
                return new SoftReference(new CharUtil(CharUtil.CHARUTIL_INITIAL_BUFSIZE));
            }
        };
    }

    public CharUtil(int i10) {
        this._charBufSize = i10;
    }

    private char[] allocate(int i10) {
        char[] cArr;
        boolean z4 = $assertionsDisabled;
        if (!z4 && (cArr = this._currentBuffer) != null && cArr.length - this._currentOffset <= 0) {
            throw new AssertionError();
        }
        if (this._currentBuffer == null) {
            this._currentBuffer = new char[Math.max(i10, this._charBufSize)];
            this._currentOffset = 0;
        }
        int i11 = this._currentOffset;
        this._offSrc = i11;
        int iMin = Math.min(this._currentBuffer.length - i11, i10);
        this._cchSrc = iMin;
        char[] cArr2 = this._currentBuffer;
        if (!z4 && this._currentOffset + iMin > cArr2.length) {
            throw new AssertionError();
        }
        int i12 = this._currentOffset + iMin;
        this._currentOffset = i12;
        if (i12 == cArr2.length) {
            this._currentBuffer = null;
            this._currentOffset = 0;
        }
        return cArr2;
    }

    private boolean canAllocate(int i10) {
        char[] cArr = this._currentBuffer;
        return cArr == null || cArr.length - this._currentOffset >= i10;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static void dump(Object obj, int i10, int i11) {
        PrintStream printStream = System.out;
        dumpChars(printStream, obj, i10, i11);
        printStream.println();
    }

    public static void dumpChars(PrintStream printStream, Object obj, int i10, int i11) {
        int i12;
        int i13;
        StringBuffer stringBuffer = new StringBuffer("off=");
        stringBuffer.append(i10);
        stringBuffer.append(", cch=");
        stringBuffer.append(i11);
        stringBuffer.append(", ");
        printStream.print(stringBuffer.toString());
        if (obj == null) {
            printStream.print("<null-src>");
            return;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            printStream.print("String");
            if (!(i10 == 0 && i11 == str.length()) && (i10 < 0 || i10 > str.length() || (i13 = i10 + i11) < 0 || i13 > str.length())) {
                printStream.print(" (Error)");
                return;
            } else {
                dumpText(printStream, str.substring(i10, i11 + i10));
                return;
            }
        }
        if (!(obj instanceof char[])) {
            if (!(obj instanceof CharJoin)) {
                printStream.print("Unknown text source");
                return;
            } else {
                printStream.print("CharJoin");
                ((CharJoin) obj).dumpChars(printStream, i10, i11);
                return;
            }
        }
        char[] cArr = (char[]) obj;
        printStream.print("char[]");
        if (!(i10 == 0 && i11 == cArr.length) && (i10 < 0 || i10 > cArr.length || (i12 = i10 + i11) < 0 || i12 > cArr.length)) {
            printStream.print(" (Error)");
        } else {
            dumpText(printStream, new String(cArr, i10, i11));
        }
    }

    private static void dumpText(PrintStream printStream, String str) {
        printStream.print("\"");
        int i10 = 0;
        while (true) {
            if (i10 >= str.length()) {
                break;
            }
            char cCharAt = str.charAt(i10);
            if (i10 == 36) {
                printStream.print("...");
                break;
            }
            if (cCharAt == '\n') {
                printStream.print("\\n");
            } else if (cCharAt == '\r') {
                printStream.print("\\r");
            } else if (cCharAt == '\t') {
                printStream.print("\\t");
            } else if (cCharAt == '\f') {
                printStream.print("\\f");
            } else if (cCharAt == '\f') {
                printStream.print("\\f");
            } else if (cCharAt == '\"') {
                printStream.print("\\\"");
            } else {
                printStream.print(cCharAt);
            }
            i10++;
        }
        printStream.print("\"");
    }

    public static void getChars(char[] cArr, int i10, Object obj, int i11, int i12) {
        boolean z4 = $assertionsDisabled;
        if (!z4 && !isValid(obj, i11, i12)) {
            throw new AssertionError();
        }
        if (!z4 && (cArr == null || i10 < 0 || i10 > cArr.length)) {
            throw new AssertionError();
        }
        if (i12 == 0) {
            return;
        }
        if (obj instanceof char[]) {
            System.arraycopy((char[]) obj, i11, cArr, i10, i12);
        } else if (obj instanceof String) {
            ((String) obj).getChars(i11, i12 + i11, cArr, i10);
        } else {
            ((CharJoin) obj).getChars(cArr, i10, i11, i12);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void getString(StringBuffer stringBuffer, Object obj, int i10, int i11) {
        if (!$assertionsDisabled && !isValid(obj, i10, i11)) {
            throw new AssertionError();
        }
        if (i11 == 0) {
            return;
        }
        if (obj instanceof char[]) {
            stringBuffer.append((char[]) obj, i10, i11);
            return;
        }
        if (!(obj instanceof String)) {
            ((CharJoin) obj).getString(stringBuffer, i10, i11);
            return;
        }
        String str = (String) obj;
        if (i10 == 0 && i11 == str.length()) {
            stringBuffer.append(str);
        } else {
            stringBuffer.append(str.substring(i10, i11 + i10));
        }
    }

    public static CharUtil getThreadLocalCharUtil() {
        CharUtil charUtil = (CharUtil) ((SoftReference) tl_charUtil.get()).get();
        if (charUtil != null) {
            return charUtil;
        }
        CharUtil charUtil2 = new CharUtil(CHARUTIL_INITIAL_BUFSIZE);
        tl_charUtil.set(new SoftReference(charUtil2));
        return charUtil2;
    }

    public static boolean isValid(Object obj, int i10, int i11) {
        if (i11 >= 0 && i10 >= 0) {
            if (obj == null) {
                return i10 == 0 && i11 == 0;
            }
            if (obj instanceof char[]) {
                char[] cArr = (char[]) obj;
                return i10 <= cArr.length && i10 + i11 <= cArr.length;
            }
            if (obj instanceof String) {
                String str = (String) obj;
                return i10 <= str.length() && i10 + i11 <= str.length();
            }
            if (obj instanceof CharJoin) {
                return ((CharJoin) obj).isValid(i10, i11);
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isWhiteSpace(char c6) {
        return c6 == '\t' || c6 == '\n' || c6 == '\r' || c6 == ' ';
    }

    private static int sizeof(Object obj) {
        if (!$assertionsDisabled && obj != null && !(obj instanceof String) && !(obj instanceof char[])) {
            throw new AssertionError();
        }
        if (obj instanceof char[]) {
            return ((char[]) obj).length;
        }
        if (obj == null) {
            return 0;
        }
        return ((String) obj).length();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CharIterator getCharIterator(Object obj, int i10, int i11) {
        this._charIter.init(obj, i10, i11);
        return this._charIter;
    }

    public Object insertChars(int i10, Object obj, int i11, int i12, Object obj2, int i13, int i14) {
        Object objSaveChars;
        boolean z4 = $assertionsDisabled;
        if (!z4 && !isValid(obj, i11, i12)) {
            throw new AssertionError();
        }
        if (!z4 && !isValid(obj2, i13, i14)) {
            throw new AssertionError();
        }
        if (!z4 && (i10 < 0 || i10 > i12)) {
            throw new AssertionError();
        }
        if (i14 == 0) {
            this._cchSrc = i12;
            this._offSrc = i11;
            return obj;
        }
        if (i12 == 0) {
            this._cchSrc = i14;
            this._offSrc = i13;
            return obj2;
        }
        int i15 = i12 + i14;
        this._cchSrc = i15;
        if (i15 > 64 || !canAllocate(i15)) {
            this._offSrc = 0;
            CharJoin charJoin = i10 == 0 ? new CharJoin(obj2, i13, i14, obj, i11) : i10 == i12 ? new CharJoin(obj, i11, i12, obj2, i13) : new CharJoin(new CharJoin(obj, i11, i10, obj2, i13), 0, i10 + i14, obj, i11 + i10);
            int i16 = charJoin._depth;
            objSaveChars = charJoin;
            if (i16 > 64) {
                objSaveChars = saveChars(charJoin, this._offSrc, this._cchSrc);
            }
        } else {
            char[] cArrAllocate = allocate(this._cchSrc);
            getChars(cArrAllocate, this._offSrc, obj, i11, i10);
            getChars(cArrAllocate, this._offSrc + i10, obj2, i13, i14);
            getChars(cArrAllocate, this._offSrc + i10 + i14, obj, i11 + i10, i12 - i10);
            objSaveChars = cArrAllocate;
        }
        if (z4 || isValid(objSaveChars, this._offSrc, this._cchSrc)) {
            return objSaveChars;
        }
        throw new AssertionError();
    }

    public Object removeChars(int i10, int i11, Object obj, int i12, int i13) {
        boolean z4 = $assertionsDisabled;
        if (!z4 && !isValid(obj, i12, i13)) {
            throw new AssertionError();
        }
        if (!z4 && (i10 < 0 || i10 > i13)) {
            throw new AssertionError();
        }
        if (!z4 && (i11 < 0 || i10 + i11 > i13)) {
            throw new AssertionError();
        }
        int i14 = i13 - i11;
        this._cchSrc = i14;
        if (i14 == 0) {
            this._offSrc = 0;
            obj = null;
        } else if (i10 == 0) {
            this._offSrc = i12 + i11;
        } else if (i10 + i11 == i13) {
            this._offSrc = i12;
        } else if (i14 > 64 || !canAllocate(i14)) {
            CharJoin charJoin = new CharJoin(obj, i12, i10, obj, i12 + i10 + i11);
            if (charJoin._depth > 64) {
                obj = saveChars(charJoin, 0, this._cchSrc);
            } else {
                this._offSrc = 0;
                obj = charJoin;
            }
        } else {
            char[] cArrAllocate = allocate(i14);
            getChars(cArrAllocate, this._offSrc, obj, i12, i10);
            getChars(cArrAllocate, this._offSrc + i10, obj, i12 + i10 + i11, (i13 - i10) - i11);
            this._offSrc = this._offSrc;
            obj = cArrAllocate;
        }
        if (z4 || isValid(obj, this._offSrc, this._cchSrc)) {
            return obj;
        }
        throw new AssertionError();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Object saveChars(Object obj, int i10, int i11) {
        return saveChars(obj, i10, i11, null, 0, 0);
    }

    public Object stripLeft(Object obj, int i10, int i11) {
        if (!$assertionsDisabled && !isValid(obj, i10, i11)) {
            throw new AssertionError();
        }
        if (i11 > 0) {
            if (obj instanceof char[]) {
                char[] cArr = (char[]) obj;
                while (i11 > 0 && isWhiteSpace(cArr[i10])) {
                    i11--;
                    i10++;
                }
            } else if (obj instanceof String) {
                String str = (String) obj;
                while (i11 > 0 && isWhiteSpace(str.charAt(i10))) {
                    i11--;
                    i10++;
                }
            } else {
                this._charIter.init(obj, i10, i11);
                int i12 = 0;
                while (this._charIter.hasNext() && isWhiteSpace(this._charIter.next())) {
                    i12++;
                }
                this._charIter.release();
                i10 += i12;
            }
        }
        if (i11 == 0) {
            this._offSrc = 0;
            this._cchSrc = 0;
            return null;
        }
        this._offSrc = i10;
        this._cchSrc = i11;
        return obj;
    }

    public Object stripRight(Object obj, int i10, int i11) {
        if (!$assertionsDisabled && !isValid(obj, i10, i11)) {
            throw new AssertionError();
        }
        if (i11 > 0) {
            this._charIter.init(obj, i10, i11, i11);
            while (this._charIter.hasPrev() && isWhiteSpace(this._charIter.prev())) {
                i11--;
            }
            this._charIter.release();
        }
        if (i11 == 0) {
            this._offSrc = 0;
            this._cchSrc = 0;
            return null;
        }
        this._offSrc = i10;
        this._cchSrc = i11;
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final boolean isWhiteSpace(Object obj, int i10, int i11) {
        if (!$assertionsDisabled && !isValid(obj, i10, i11)) {
            throw new AssertionError();
        }
        boolean z4 = true;
        if (i11 <= 0) {
            return true;
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            while (i11 > 0) {
                int i12 = i10 + 1;
                if (!isWhiteSpace(cArr[i10])) {
                    return false;
                }
                i11--;
                i10 = i12;
            }
            return true;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            while (i11 > 0) {
                int i13 = i10 + 1;
                if (!isWhiteSpace(str.charAt(i10))) {
                    return false;
                }
                i11--;
                i10 = i13;
            }
            return true;
        }
        this._charIter.init(obj, i10, i11);
        while (true) {
            if (!this._charIter.hasNext()) {
                break;
            }
            if (!isWhiteSpace(this._charIter.next())) {
                z4 = false;
                break;
            }
        }
        this._charIter.release();
        return z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: char[] */
    /* JADX WARN: Multi-variable type inference failed */
    public Object saveChars(Object obj, int i10, int i11, Object obj2, int i12, int i13) {
        CharJoin charJoin;
        Object obj3;
        Object obj4;
        Object obj5;
        boolean z4 = $assertionsDisabled;
        if (!z4 && !isValid(obj, i10, i11)) {
            throw new AssertionError();
        }
        if (!z4 && !isValid(obj2, i12, i13)) {
            throw new AssertionError();
        }
        char[] cArrAllocate = allocate(i11);
        int i14 = this._offSrc;
        int i15 = this._cchSrc;
        if (!z4 && i15 > i11) {
            throw new AssertionError();
        }
        getChars(cArrAllocate, i14, obj, i10, i15);
        int i16 = i15 + i13;
        int i17 = 0;
        if (i13 == 0) {
            obj4 = cArrAllocate;
        } else {
            if (obj2 == cArrAllocate && i12 + i13 == i14) {
                if (!z4 && !(obj2 instanceof char[])) {
                    throw new AssertionError();
                }
            } else if (!(obj2 instanceof CharJoin) || (obj3 = (charJoin = (CharJoin) obj2)._srcRight) != cArrAllocate || ((i12 + i13) - charJoin._cchLeft) + charJoin._offRight != i14) {
                CharJoin charJoin2 = new CharJoin(obj2, i12, i13, cArrAllocate, i14);
                int i18 = charJoin2._depth;
                Object objSaveChars = charJoin2;
                if (i18 > 64) {
                    objSaveChars = saveChars(charJoin2, 0, i16);
                }
                i14 = 0;
                obj4 = objSaveChars;
            } else if (!z4 && !(obj3 instanceof char[])) {
                throw new AssertionError();
            }
            i14 = i12;
            obj4 = obj2;
        }
        int i19 = i11 - i15;
        if (i19 > 0) {
            char[] cArrAllocate2 = allocate(i19);
            int i20 = this._offSrc;
            int i21 = this._cchSrc;
            if (!z4 && i21 != i19) {
                throw new AssertionError();
            }
            if (!z4 && i20 != 0) {
                throw new AssertionError();
            }
            getChars(cArrAllocate2, i20, obj, (i11 - i19) + i10, i19);
            CharJoin charJoin3 = new CharJoin(obj4, i14, i16, cArrAllocate2, i20);
            i16 += i19;
            int i22 = charJoin3._depth;
            Object objSaveChars2 = charJoin3;
            if (i22 > 64) {
                objSaveChars2 = saveChars(charJoin3, 0, i16);
            }
            obj5 = objSaveChars2;
        } else {
            i17 = i14;
            obj5 = obj4;
        }
        this._offSrc = i17;
        this._cchSrc = i16;
        if (z4 || isValid(obj5, i17, i16)) {
            return obj5;
        }
        throw new AssertionError();
    }

    public CharIterator getCharIterator(Object obj, int i10, int i11, int i12) {
        this._charIter.init(obj, i10, i11, i12);
        return this._charIter;
    }

    public static String getString(Object obj, int i10, int i11) {
        if (!$assertionsDisabled && !isValid(obj, i10, i11)) {
            throw new AssertionError();
        }
        if (i11 == 0) {
            return "";
        }
        if (obj instanceof char[]) {
            return new String((char[]) obj, i10, i11);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            return (i10 == 0 && i11 == str.length()) ? str : str.substring(i10, i11 + i10);
        }
        StringBuffer stringBuffer = new StringBuffer();
        ((CharJoin) obj).getString(stringBuffer, i10, i11);
        return stringBuffer.toString();
    }
}
