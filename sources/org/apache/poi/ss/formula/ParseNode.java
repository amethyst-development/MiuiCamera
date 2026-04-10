package org.apache.poi.ss.formula;

import K2.j;
import org.apache.poi.ss.formula.ptg.ArrayPtg;
import org.apache.poi.ss.formula.ptg.AttrPtg;
import org.apache.poi.ss.formula.ptg.FuncVarPtg;
import org.apache.poi.ss.formula.ptg.MemAreaPtg;
import org.apache.poi.ss.formula.ptg.MemFuncPtg;
import org.apache.poi.ss.formula.ptg.Ptg;

/* JADX INFO: loaded from: classes7.dex */
final class ParseNode {
    public static final ParseNode[] EMPTY_ARRAY = new ParseNode[0];
    private final ParseNode[] _children;
    private boolean _isIf;
    private final Ptg _token;
    private final int _tokenCount;

    public static final class TokenCollector {
        private int _offset = 0;
        private final Ptg[] _ptgs;

        public TokenCollector(int i10) {
            this._ptgs = new Ptg[i10];
        }

        public void add(Ptg ptg) {
            if (ptg == null) {
                throw new IllegalArgumentException("token must not be null");
            }
            Ptg[] ptgArr = this._ptgs;
            int i10 = this._offset;
            ptgArr[i10] = ptg;
            this._offset = i10 + 1;
        }

        public int createPlaceholder() {
            int i10 = this._offset;
            this._offset = i10 + 1;
            return i10;
        }

        public Ptg[] getResult() {
            return this._ptgs;
        }

        public void setPlaceholder(int i10, Ptg ptg) {
            Ptg[] ptgArr = this._ptgs;
            if (ptgArr[i10] != null) {
                throw new IllegalStateException(j.g(i10, "Invalid placeholder index (", ")"));
            }
            ptgArr[i10] = ptg;
        }

        public int sumTokenSizes(int i10, int i11) {
            int size = 0;
            while (i10 < i11) {
                size += this._ptgs[i10].getSize();
                i10++;
            }
            return size;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ParseNode(Ptg ptg, ParseNode[] parseNodeArr) {
        if (ptg == null) {
            throw new IllegalArgumentException("token must not be null");
        }
        this._token = ptg;
        this._children = parseNodeArr;
        this._isIf = isIf(ptg);
        int tokenCount = 1;
        for (ParseNode parseNode : parseNodeArr) {
            tokenCount += parseNode.getTokenCount();
        }
        this._tokenCount = this._isIf ? tokenCount + parseNodeArr.length : tokenCount;
    }

    private void collectIfPtgs(TokenCollector tokenCollector) {
        getChildren()[0].collectPtgs(tokenCollector);
        int iCreatePlaceholder = tokenCollector.createPlaceholder();
        getChildren()[1].collectPtgs(tokenCollector);
        int iCreatePlaceholder2 = tokenCollector.createPlaceholder();
        AttrPtg attrPtgCreateIf = AttrPtg.createIf(tokenCollector.sumTokenSizes(iCreatePlaceholder + 1, iCreatePlaceholder2) + 4);
        if (getChildren().length > 2) {
            getChildren()[2].collectPtgs(tokenCollector);
            int iCreatePlaceholder3 = tokenCollector.createPlaceholder();
            AttrPtg attrPtgCreateSkip = AttrPtg.createSkip(tokenCollector.sumTokenSizes(iCreatePlaceholder2 + 1, iCreatePlaceholder3) + 7);
            AttrPtg attrPtgCreateSkip2 = AttrPtg.createSkip(3);
            tokenCollector.setPlaceholder(iCreatePlaceholder, attrPtgCreateIf);
            tokenCollector.setPlaceholder(iCreatePlaceholder2, attrPtgCreateSkip);
            tokenCollector.setPlaceholder(iCreatePlaceholder3, attrPtgCreateSkip2);
        } else {
            AttrPtg attrPtgCreateSkip3 = AttrPtg.createSkip(3);
            tokenCollector.setPlaceholder(iCreatePlaceholder, attrPtgCreateIf);
            tokenCollector.setPlaceholder(iCreatePlaceholder2, attrPtgCreateSkip3);
        }
        tokenCollector.add(this._token);
    }

    private void collectPtgs(TokenCollector tokenCollector) {
        if (isIf(this._token)) {
            collectIfPtgs(tokenCollector);
            return;
        }
        Ptg ptg = this._token;
        boolean z4 = (ptg instanceof MemFuncPtg) || (ptg instanceof MemAreaPtg);
        if (z4) {
            tokenCollector.add(ptg);
        }
        for (int i10 = 0; i10 < getChildren().length; i10++) {
            getChildren()[i10].collectPtgs(tokenCollector);
        }
        if (z4) {
            return;
        }
        tokenCollector.add(this._token);
    }

    private int getTokenCount() {
        return this._tokenCount;
    }

    private static boolean isIf(Ptg ptg) {
        return (ptg instanceof FuncVarPtg) && "IF".equals(((FuncVarPtg) ptg).getName());
    }

    public static Ptg[] toTokenArray(ParseNode parseNode) {
        TokenCollector tokenCollector = new TokenCollector(parseNode.getTokenCount());
        parseNode.collectPtgs(tokenCollector);
        return tokenCollector.getResult();
    }

    public ParseNode[] getChildren() {
        return this._children;
    }

    public int getEncodedSize() {
        Ptg ptg = this._token;
        int size = ptg instanceof ArrayPtg ? 8 : ptg.getSize();
        int i10 = 0;
        while (true) {
            ParseNode[] parseNodeArr = this._children;
            if (i10 >= parseNodeArr.length) {
                return size;
            }
            size += parseNodeArr[i10].getEncodedSize();
            i10++;
        }
    }

    public Ptg getToken() {
        return this._token;
    }

    public ParseNode(Ptg ptg) {
        this(ptg, EMPTY_ARRAY);
    }

    public ParseNode(Ptg ptg, ParseNode parseNode) {
        this(ptg, new ParseNode[]{parseNode});
    }

    public ParseNode(Ptg ptg, ParseNode parseNode, ParseNode parseNode2) {
        this(ptg, new ParseNode[]{parseNode, parseNode2});
    }
}
