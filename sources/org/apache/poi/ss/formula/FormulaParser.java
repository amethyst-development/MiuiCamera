package org.apache.poi.ss.formula;

import A.C0542c0;
import A.C0589l2;
import A.P;
import A.Q;
import A.W;
import A.X;
import A3.H2;
import androidx.constraintlayout.core.a;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.formula.constant.ErrorConstant;
import org.apache.poi.ss.formula.function.FunctionMetadata;
import org.apache.poi.ss.formula.function.FunctionMetadataRegistry;
import org.apache.poi.ss.formula.ptg.AbstractFunctionPtg;
import org.apache.poi.ss.formula.ptg.AddPtg;
import org.apache.poi.ss.formula.ptg.Area3DPtg;
import org.apache.poi.ss.formula.ptg.AreaPtg;
import org.apache.poi.ss.formula.ptg.ArrayPtg;
import org.apache.poi.ss.formula.ptg.AttrPtg;
import org.apache.poi.ss.formula.ptg.BoolPtg;
import org.apache.poi.ss.formula.ptg.ConcatPtg;
import org.apache.poi.ss.formula.ptg.DividePtg;
import org.apache.poi.ss.formula.ptg.EqualPtg;
import org.apache.poi.ss.formula.ptg.ErrPtg;
import org.apache.poi.ss.formula.ptg.FuncPtg;
import org.apache.poi.ss.formula.ptg.FuncVarPtg;
import org.apache.poi.ss.formula.ptg.GreaterEqualPtg;
import org.apache.poi.ss.formula.ptg.GreaterThanPtg;
import org.apache.poi.ss.formula.ptg.IntPtg;
import org.apache.poi.ss.formula.ptg.LessEqualPtg;
import org.apache.poi.ss.formula.ptg.LessThanPtg;
import org.apache.poi.ss.formula.ptg.MemAreaPtg;
import org.apache.poi.ss.formula.ptg.MemFuncPtg;
import org.apache.poi.ss.formula.ptg.MultiplyPtg;
import org.apache.poi.ss.formula.ptg.NamePtg;
import org.apache.poi.ss.formula.ptg.NameXPtg;
import org.apache.poi.ss.formula.ptg.NotEqualPtg;
import org.apache.poi.ss.formula.ptg.NumberPtg;
import org.apache.poi.ss.formula.ptg.OperandPtg;
import org.apache.poi.ss.formula.ptg.OperationPtg;
import org.apache.poi.ss.formula.ptg.ParenthesisPtg;
import org.apache.poi.ss.formula.ptg.PercentPtg;
import org.apache.poi.ss.formula.ptg.PowerPtg;
import org.apache.poi.ss.formula.ptg.Ptg;
import org.apache.poi.ss.formula.ptg.RangePtg;
import org.apache.poi.ss.formula.ptg.Ref3DPtg;
import org.apache.poi.ss.formula.ptg.RefPtg;
import org.apache.poi.ss.formula.ptg.StringPtg;
import org.apache.poi.ss.formula.ptg.SubtractPtg;
import org.apache.poi.ss.formula.ptg.UnaryMinusPtg;
import org.apache.poi.ss.formula.ptg.UnaryPlusPtg;
import org.apache.poi.ss.formula.ptg.UnionPtg;
import org.apache.poi.ss.formula.ptg.ValueOperatorPtg;
import org.apache.poi.ss.util.AreaReference;
import org.apache.poi.ss.util.CellReference;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class FormulaParser {
    private static final Pattern CELL_REF_PATTERN = Pattern.compile("(\\$?[A-Za-z]+)?(\\$?[0-9]+)?");
    private static final char CR = '\r';
    private static final char LF = '\n';
    private static final char TAB = '\t';
    private FormulaParsingWorkbook _book;
    private final int _formulaLength;
    private final String _formulaString;
    private int _pointer = 0;
    private ParseNode _rootNode;
    private int _sheetIndex;
    private SpreadsheetVersion _ssVersion;
    private char look;

    public static final class Identifier {
        private final boolean _isQuoted;
        private final String _name;

        public Identifier(String str, boolean z4) {
            this._name = str;
            this._isQuoted = z4;
        }

        public String getName() {
            return this._name;
        }

        public boolean isQuoted() {
            return this._isQuoted;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer(64);
            X.l(Identifier.class, stringBuffer, " [");
            if (this._isQuoted) {
                stringBuffer.append("'");
                stringBuffer.append(this._name);
                stringBuffer.append("'");
            } else {
                stringBuffer.append(this._name);
            }
            stringBuffer.append("]");
            return stringBuffer.toString();
        }
    }

    public static final class SheetIdentifier {
        private final String _bookName;
        private final Identifier _sheetIdentifier;

        public SheetIdentifier(String str, Identifier identifier) {
            this._bookName = str;
            this._sheetIdentifier = identifier;
        }

        public String getBookName() {
            return this._bookName;
        }

        public Identifier getSheetIdentifier() {
            return this._sheetIdentifier;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer(64);
            X.l(SheetIdentifier.class, stringBuffer, " [");
            if (this._bookName != null) {
                stringBuffer.append(" [");
                stringBuffer.append(this._sheetIdentifier.getName());
                stringBuffer.append("]");
            }
            if (this._sheetIdentifier.isQuoted()) {
                stringBuffer.append("'");
                stringBuffer.append(this._sheetIdentifier.getName());
                stringBuffer.append("'");
            } else {
                stringBuffer.append(this._sheetIdentifier.getName());
            }
            stringBuffer.append("]");
            return stringBuffer.toString();
        }
    }

    public static final class SimpleRangePart {
        private final String _rep;
        private final Type _type;

        public enum Type {
            CELL,
            ROW,
            COLUMN;

            public static Type get(boolean z4, boolean z7) {
                if (z4) {
                    return z7 ? CELL : COLUMN;
                }
                if (z7) {
                    return ROW;
                }
                throw new IllegalArgumentException("must have either letters or numbers");
            }
        }

        public SimpleRangePart(String str, boolean z4, boolean z7) {
            this._rep = str;
            this._type = Type.get(z4, z7);
        }

        public CellReference getCellReference() {
            if (this._type == Type.CELL) {
                return new CellReference(this._rep);
            }
            throw new IllegalStateException("Not applicable to this type");
        }

        public String getRep() {
            return this._rep;
        }

        public boolean isCell() {
            return this._type == Type.CELL;
        }

        public boolean isColumn() {
            return this._type == Type.COLUMN;
        }

        public boolean isCompatibleForArea(SimpleRangePart simpleRangePart) {
            return this._type == simpleRangePart._type;
        }

        public boolean isRow() {
            return this._type == Type.ROW;
        }

        public boolean isRowOrColumn() {
            return this._type != Type.CELL;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            X.m(SimpleRangePart.class, sb2, " [");
            return W.h(sb2, this._rep, "]");
        }
    }

    private FormulaParser(String str, FormulaParsingWorkbook formulaParsingWorkbook, int i10) {
        this._formulaString = str;
        this._book = formulaParsingWorkbook;
        this._ssVersion = formulaParsingWorkbook == null ? SpreadsheetVersion.EXCEL97 : formulaParsingWorkbook.getSpreadsheetVersion();
        this._formulaLength = str.length();
        this._sheetIndex = i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r3 == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        r0.add(new org.apache.poi.ss.formula.ParseNode(org.apache.poi.ss.formula.ptg.MissingArgPtg.instance));
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (r5.look != ')') goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        r5 = new org.apache.poi.ss.formula.ParseNode[r0.size()];
        r0.toArray(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ParseNode[] Arguments() {
        ArrayList arrayList = new ArrayList(2);
        SkipWhite();
        if (this.look == ')') {
            return ParseNode.EMPTY_ARRAY;
        }
        while (true) {
            boolean z4 = true;
            while (true) {
                SkipWhite();
                if (isArgumentDelimiter(this.look)) {
                    break;
                }
                arrayList.add(comparisonExpression());
                SkipWhite();
                if (!isArgumentDelimiter(this.look)) {
                    throw expected("',' or ')'");
                }
                z4 = false;
            }
            Match(',');
        }
    }

    private void GetChar() {
        int i10 = this._pointer;
        int i11 = this._formulaLength;
        if (i10 > i11) {
            throw new RuntimeException("too far");
        }
        if (i10 < i11) {
            this.look = this._formulaString.charAt(i10);
        } else {
            this.look = (char) 0;
        }
        this._pointer++;
    }

    private String GetNum() {
        StringBuffer stringBuffer = new StringBuffer();
        while (IsDigit(this.look)) {
            stringBuffer.append(this.look);
            GetChar();
        }
        if (stringBuffer.length() == 0) {
            return null;
        }
        return stringBuffer.toString();
    }

    private static boolean IsAlpha(char c6) {
        return Character.isLetter(c6) || c6 == '$' || c6 == '_';
    }

    private static boolean IsDigit(char c6) {
        return Character.isDigit(c6);
    }

    private static boolean IsWhite(char c6) {
        return c6 == ' ' || c6 == '\t' || c6 == '\r' || c6 == '\n';
    }

    private void Match(char c6) {
        if (this.look == c6) {
            GetChar();
            return;
        }
        throw expected("'" + c6 + "'");
    }

    private void SkipWhite() {
        while (IsWhite(this.look)) {
            GetChar();
        }
    }

    private ParseNode Term() {
        ValueOperatorPtg valueOperatorPtg;
        ParseNode parseNodePowerFactor = powerFactor();
        while (true) {
            SkipWhite();
            char c6 = this.look;
            if (c6 == '*') {
                Match('*');
                valueOperatorPtg = MultiplyPtg.instance;
            } else {
                if (c6 != '/') {
                    return parseNodePowerFactor;
                }
                Match('/');
                valueOperatorPtg = DividePtg.instance;
            }
            parseNodePowerFactor = new ParseNode(valueOperatorPtg, parseNodePowerFactor, powerFactor());
        }
    }

    private ParseNode additiveExpression() {
        ValueOperatorPtg valueOperatorPtg;
        ParseNode parseNodeTerm = Term();
        while (true) {
            SkipWhite();
            char c6 = this.look;
            if (c6 == '+') {
                Match('+');
                valueOperatorPtg = AddPtg.instance;
            } else {
                if (c6 != '-') {
                    return parseNodeTerm;
                }
                Match(NameUtil.HYPHEN);
                valueOperatorPtg = SubtractPtg.instance;
            }
            parseNodeTerm = new ParseNode(valueOperatorPtg, parseNodeTerm, Term());
        }
    }

    private static ParseNode augmentWithMemPtg(ParseNode parseNode) {
        return new ParseNode(needsMemFunc(parseNode) ? new MemFuncPtg(parseNode.getEncodedSize()) : new MemAreaPtg(parseNode.getEncodedSize()), parseNode);
    }

    private void checkRowLengths(Object[][] objArr, int i10) {
        for (int i11 = 0; i11 < objArr.length; i11++) {
            int length = objArr[i11].length;
            if (length != i10) {
                StringBuilder sbB = C0589l2.b(i11, length, "Array row ", " has length ", " but row 0 has length ");
                sbB.append(i10);
                throw new FormulaParseException(sbB.toString());
            }
        }
    }

    private static void checkValidRangeOperand(String str, int i10, ParseNode parseNode) {
        if (isValidRangeOperand(parseNode)) {
            return;
        }
        throw new FormulaParseException("The " + str + " of the range operator ':' at position " + i10 + " is not a proper reference.");
    }

    private ParseNode comparisonExpression() {
        ParseNode parseNodeConcatExpression = concatExpression();
        while (true) {
            SkipWhite();
            switch (this.look) {
                case '<':
                case '=':
                case '>':
                    parseNodeConcatExpression = new ParseNode(getComparisonToken(), parseNodeConcatExpression, concatExpression());
                    break;
                default:
                    return parseNodeConcatExpression;
            }
        }
    }

    private ParseNode concatExpression() {
        ParseNode parseNodeAdditiveExpression = additiveExpression();
        while (true) {
            SkipWhite();
            if (this.look != '&') {
                return parseNodeAdditiveExpression;
            }
            Match('&');
            parseNodeAdditiveExpression = new ParseNode(ConcatPtg.instance, parseNodeAdditiveExpression, additiveExpression());
        }
    }

    private static Double convertArrayNumber(Ptg ptg, boolean z4) {
        double value;
        if (ptg instanceof IntPtg) {
            value = ((IntPtg) ptg).getValue();
        } else {
            if (!(ptg instanceof NumberPtg)) {
                throw new RuntimeException("Unexpected ptg (" + ptg.getClass().getName() + ")");
            }
            value = ((NumberPtg) ptg).getValue();
        }
        if (!z4) {
            value = -value;
        }
        return new Double(value);
    }

    private static AreaReference createAreaRef(SimpleRangePart simpleRangePart, SimpleRangePart simpleRangePart2) {
        if (simpleRangePart.isCompatibleForArea(simpleRangePart2)) {
            return simpleRangePart.isRow() ? AreaReference.getWholeRow(simpleRangePart.getRep(), simpleRangePart2.getRep()) : simpleRangePart.isColumn() ? AreaReference.getWholeColumn(simpleRangePart.getRep(), simpleRangePart2.getRep()) : new AreaReference(simpleRangePart.getCellReference(), simpleRangePart2.getCellReference());
        }
        StringBuilder sb2 = new StringBuilder("has incompatible parts: '");
        sb2.append(simpleRangePart.getRep());
        sb2.append("' and '");
        throw new FormulaParseException(W.h(sb2, simpleRangePart2.getRep(), "'."));
    }

    private ParseNode createAreaRefParseNode(SheetIdentifier sheetIdentifier, SimpleRangePart simpleRangePart, SimpleRangePart simpleRangePart2) throws FormulaParseException {
        int externalSheetIndex;
        Ptg area3DPtg;
        Ptg areaPtg;
        if (sheetIdentifier == null) {
            externalSheetIndex = Integer.MIN_VALUE;
        } else {
            String name = sheetIdentifier.getSheetIdentifier().getName();
            externalSheetIndex = sheetIdentifier.getBookName() == null ? this._book.getExternalSheetIndex(name) : this._book.getExternalSheetIndex(sheetIdentifier.getBookName(), name);
        }
        if (simpleRangePart2 == null) {
            CellReference cellReference = simpleRangePart.getCellReference();
            if (sheetIdentifier == null) {
                areaPtg = new RefPtg(cellReference);
            } else {
                area3DPtg = new Ref3DPtg(cellReference, externalSheetIndex);
                areaPtg = area3DPtg;
            }
        } else {
            AreaReference areaReferenceCreateAreaRef = createAreaRef(simpleRangePart, simpleRangePart2);
            if (sheetIdentifier == null) {
                areaPtg = new AreaPtg(areaReferenceCreateAreaRef);
            } else {
                area3DPtg = new Area3DPtg(areaReferenceCreateAreaRef, externalSheetIndex);
                areaPtg = area3DPtg;
            }
        }
        return new ParseNode(areaPtg);
    }

    private RuntimeException expected(String str) {
        String strF;
        if (this.look != '=' || this._formulaString.substring(0, this._pointer - 1).trim().length() >= 1) {
            StringBuilder sb2 = new StringBuilder("Parse error near char ");
            sb2.append(this._pointer - 1);
            sb2.append(" '");
            sb2.append(this.look);
            sb2.append("' in specified formula '");
            strF = P.f(sb2, this._formulaString, "'. Expected ", str);
        } else {
            strF = W.h(new StringBuilder("The specified formula '"), this._formulaString, "' starts with an equals sign which is not allowed.");
        }
        return new FormulaParseException(strF);
    }

    private ParseNode function(String str) {
        Ptg ptgCreatePtg;
        if (AbstractFunctionPtg.isBuiltInFunctionName(str)) {
            ptgCreatePtg = null;
        } else {
            FormulaParsingWorkbook formulaParsingWorkbook = this._book;
            if (formulaParsingWorkbook == null) {
                throw new IllegalStateException(Q.e("Need book to evaluate name '", str, "'"));
            }
            EvaluationName name = formulaParsingWorkbook.getName(str, this._sheetIndex);
            if (name == null) {
                ptgCreatePtg = this._book.getNameXPtg(str);
                if (ptgCreatePtg == null) {
                    throw new FormulaParseException(Q.e("Name '", str, "' is completely unknown in the current workbook"));
                }
            } else {
                if (!name.isFunctionName()) {
                    throw new FormulaParseException(Q.e("Attempt to use name '", str, "' as a function, but defined name in workbook does not refer to a function"));
                }
                ptgCreatePtg = name.createPtg();
            }
        }
        Match('(');
        ParseNode[] parseNodeArrArguments = Arguments();
        Match(')');
        return getFunction(str, ptgCreatePtg, parseNodeArrArguments);
    }

    private Ptg getComparisonToken() {
        char c6 = this.look;
        if (c6 == '=') {
            Match(c6);
            return EqualPtg.instance;
        }
        boolean z4 = c6 == '>';
        Match(c6);
        if (z4) {
            if (this.look != '=') {
                return GreaterThanPtg.instance;
            }
            Match('=');
            return GreaterEqualPtg.instance;
        }
        char c10 = this.look;
        if (c10 == '=') {
            Match('=');
            return LessEqualPtg.instance;
        }
        if (c10 != '>') {
            return LessThanPtg.instance;
        }
        Match('>');
        return NotEqualPtg.instance;
    }

    private ParseNode getFunction(String str, Ptg ptg, ParseNode[] parseNodeArr) {
        FunctionMetadata functionByName = FunctionMetadataRegistry.getFunctionByName(str.toUpperCase());
        int length = parseNodeArr.length;
        if (functionByName == null) {
            if (ptg == null) {
                throw new IllegalStateException("NamePtg must be supplied for external functions");
            }
            int i10 = length + 1;
            ParseNode[] parseNodeArr2 = new ParseNode[i10];
            parseNodeArr2[0] = new ParseNode(ptg);
            System.arraycopy(parseNodeArr, 0, parseNodeArr2, 1, length);
            return new ParseNode(FuncVarPtg.create(str, i10), parseNodeArr2);
        }
        if (ptg != null) {
            throw new IllegalStateException("NamePtg no applicable to internal functions");
        }
        boolean zHasFixedArgsLength = functionByName.hasFixedArgsLength();
        int index = functionByName.getIndex();
        if (index == 4 && parseNodeArr.length == 1) {
            return new ParseNode(AttrPtg.getSumSingle(), parseNodeArr);
        }
        validateNumArgs(parseNodeArr.length, functionByName);
        return new ParseNode(!zHasFixedArgsLength ? FuncVarPtg.create(str, length) : FuncPtg.create(index), parseNodeArr);
    }

    private static Ptg getNumberPtgFromString(String str, String str2, String str3) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str2 == null) {
            stringBuffer.append(str);
            if (str3 != null) {
                stringBuffer.append('E');
                stringBuffer.append(str3);
            }
            String string = stringBuffer.toString();
            try {
                int i10 = Integer.parseInt(string);
                return IntPtg.isInRange(i10) ? new IntPtg(i10) : new NumberPtg(string);
            } catch (NumberFormatException unused) {
                return new NumberPtg(string);
            }
        }
        if (str != null) {
            stringBuffer.append(str);
        }
        stringBuffer.append(NameUtil.PERIOD);
        stringBuffer.append(str2);
        if (str3 != null) {
            stringBuffer.append('E');
            stringBuffer.append(str3);
        }
        return new NumberPtg(stringBuffer.toString());
    }

    private Ptg[] getRPNPtg(int i10) {
        new OperandClassTransformer(i10).transformFormula(this._rootNode);
        return ParseNode.toTokenArray(this._rootNode);
    }

    private static boolean isArgumentDelimiter(char c6) {
        return c6 == ',' || c6 == ')';
    }

    private static boolean isUnquotedSheetNameChar(char c6) {
        return Character.isLetterOrDigit(c6) || c6 == '.' || c6 == '_';
    }

    private boolean isValidCellReference(String str) {
        boolean z4 = CellReference.classifyCellReference(str, this._ssVersion) == CellReference.NameType.CELL;
        if (!z4 || FunctionMetadataRegistry.getFunctionByName(str.toUpperCase()) == null) {
            return z4;
        }
        int i10 = this._pointer;
        resetPointer(str.length() + i10);
        SkipWhite();
        boolean z7 = this.look != '(';
        resetPointer(i10);
        return z7;
    }

    private static boolean isValidDefinedNameChar(char c6) {
        return Character.isLetterOrDigit(c6) || c6 == '.' || c6 == '?' || c6 == '\\' || c6 == '_';
    }

    private static boolean isValidRangeOperand(ParseNode parseNode) {
        Ptg token = parseNode.getToken();
        if (token instanceof OperandPtg) {
            return true;
        }
        if (token instanceof AbstractFunctionPtg) {
            return ((AbstractFunctionPtg) token).getDefaultOperandClass() == 0;
        }
        if (token instanceof ValueOperatorPtg) {
            return false;
        }
        if (token instanceof OperationPtg) {
            return true;
        }
        return token instanceof ParenthesisPtg ? isValidRangeOperand(parseNode.getChildren()[0]) : token == ErrPtg.REF_INVALID;
    }

    private static boolean needsMemFunc(ParseNode parseNode) {
        Ptg token = parseNode.getToken();
        if ((token instanceof AbstractFunctionPtg) || (token instanceof ExternSheetReferenceToken) || (token instanceof NamePtg) || (token instanceof NameXPtg)) {
            return true;
        }
        boolean z4 = token instanceof OperationPtg;
        if (!z4 && !(token instanceof ParenthesisPtg)) {
            return !(token instanceof OperandPtg) && z4;
        }
        for (ParseNode parseNode2 : parseNode.getChildren()) {
            if (needsMemFunc(parseNode2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Ptg[] parse(String str, FormulaParsingWorkbook formulaParsingWorkbook, int i10, int i11) {
        FormulaParser formulaParser = new FormulaParser(str, formulaParsingWorkbook, i11);
        formulaParser.parse();
        return formulaParser.getRPNPtg(i10);
    }

    private ParseNode parseArray() {
        ArrayList arrayList = new ArrayList();
        while (true) {
            arrayList.add(parseArrayRow());
            char c6 = this.look;
            if (c6 == '}') {
                Object[][] objArr = new Object[arrayList.size()][];
                arrayList.toArray(objArr);
                checkRowLengths(objArr, objArr[0].length);
                return new ParseNode(new ArrayPtg(objArr));
            }
            if (c6 != ';') {
                throw expected("'}' or ';'");
            }
            Match(';');
        }
    }

    private Object parseArrayItem() {
        SkipWhite();
        char c6 = this.look;
        if (c6 == '\"') {
            return parseStringLiteral();
        }
        if (c6 == '#') {
            return ErrorConstant.valueOf(parseErrorLiteral());
        }
        if (c6 != '-') {
            return (c6 == 'F' || c6 == 'T' || c6 == 'f' || c6 == 't') ? parseBooleanLiteral() : convertArrayNumber(parseNumber(), true);
        }
        Match(NameUtil.HYPHEN);
        SkipWhite();
        return convertArrayNumber(parseNumber(), false);
    }

    private Object[] parseArrayRow() {
        char c6;
        ArrayList arrayList = new ArrayList();
        while (true) {
            arrayList.add(parseArrayItem());
            SkipWhite();
            c6 = this.look;
            if (c6 != ',') {
                break;
            }
            Match(',');
        }
        if (c6 != ';' && c6 != '}') {
            throw expected("'}' or ','");
        }
        Object[] objArr = new Object[arrayList.size()];
        arrayList.toArray(objArr);
        return objArr;
    }

    private Boolean parseBooleanLiteral() {
        String unquotedIdentifier = parseUnquotedIdentifier();
        if ("TRUE".equalsIgnoreCase(unquotedIdentifier)) {
            return Boolean.TRUE;
        }
        if ("FALSE".equalsIgnoreCase(unquotedIdentifier)) {
            return Boolean.FALSE;
        }
        throw expected("'TRUE' or 'FALSE'");
    }

    private int parseErrorLiteral() {
        Match('#');
        String upperCase = parseUnquotedIdentifier().toUpperCase();
        if (upperCase == null) {
            throw expected("remainder of error constant literal");
        }
        char cCharAt = upperCase.charAt(0);
        if (cCharAt == 'D') {
            if (!upperCase.equals("DIV")) {
                throw expected("#DIV/0!");
            }
            Match('/');
            Match('0');
            Match('!');
            return 7;
        }
        if (cCharAt != 'N') {
            if (cCharAt == 'R') {
                if (!upperCase.equals("REF")) {
                    throw expected("#REF!");
                }
                Match('!');
                return 23;
            }
            if (cCharAt != 'V') {
                throw expected("#VALUE!, #REF!, #DIV/0!, #NAME?, #NUM!, #NULL! or #N/A");
            }
            if (!upperCase.equals("VALUE")) {
                throw expected("#VALUE!");
            }
            Match('!');
            return 15;
        }
        if (upperCase.equals("NAME")) {
            Match('?');
            return 29;
        }
        if (upperCase.equals("NUM")) {
            Match('!');
            return 36;
        }
        if (upperCase.equals("NULL")) {
            Match('!');
            return 0;
        }
        if (!upperCase.equals("N")) {
            throw expected("#NAME?, #NUM!, #NULL! or #N/A");
        }
        Match('/');
        char c6 = this.look;
        if (c6 != 'A' && c6 != 'a') {
            throw expected("#N/A");
        }
        Match(c6);
        return 42;
    }

    private ParseNode parseNonRange(int i10) {
        resetPointer(i10);
        if (Character.isDigit(this.look)) {
            return new ParseNode(parseNumber());
        }
        if (this.look == '\"') {
            return new ParseNode(new StringPtg(parseStringLiteral()));
        }
        StringBuilder sb2 = new StringBuilder();
        if (!Character.isLetter(this.look) && this.look != '_') {
            throw expected("number, string, or defined name");
        }
        while (isValidDefinedNameChar(this.look)) {
            sb2.append(this.look);
            GetChar();
        }
        SkipWhite();
        String string = sb2.toString();
        if (this.look == '(') {
            return function(string);
        }
        if (string.equalsIgnoreCase("TRUE") || string.equalsIgnoreCase("FALSE")) {
            return new ParseNode(BoolPtg.valueOf(string.equalsIgnoreCase("TRUE")));
        }
        FormulaParsingWorkbook formulaParsingWorkbook = this._book;
        if (formulaParsingWorkbook == null) {
            throw new IllegalStateException(Q.e("Need book to evaluate name '", string, "'"));
        }
        EvaluationName name = formulaParsingWorkbook.getName(string, this._sheetIndex);
        if (name == null) {
            throw new FormulaParseException(Q.e("Specified named range '", string, "' does not exist in the current workbook."));
        }
        if (name.isRange()) {
            return new ParseNode(name.createPtg());
        }
        throw new FormulaParseException(Q.e("Specified name '", string, "' is not a range as expected."));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Ptg parseNumber() {
        String strGetNum;
        String str;
        String strGetNum2;
        String strGetNum3 = GetNum();
        String strConcat = null;
        if (this.look == '.') {
            GetChar();
            strGetNum = GetNum();
        } else {
            strGetNum = null;
        }
        if (this.look == 'E') {
            GetChar();
            char c6 = this.look;
            if (c6 == '+') {
                GetChar();
            } else {
                if (c6 == '-') {
                    GetChar();
                    str = "-";
                }
                strGetNum2 = GetNum();
                if (strGetNum2 != null) {
                    throw expected("Integer");
                }
                strConcat = str.concat(strGetNum2);
            }
            str = "";
            strGetNum2 = GetNum();
            if (strGetNum2 != null) {
            }
        }
        if (strGetNum3 == null && strGetNum == null) {
            throw expected("Integer");
        }
        return getNumberPtgFromString(strGetNum3, strGetNum, strConcat);
    }

    private ParseNode parseRangeExpression() {
        ParseNode rangeable = parseRangeable();
        boolean z4 = false;
        while (this.look == ':') {
            int i10 = this._pointer;
            GetChar();
            ParseNode rangeable2 = parseRangeable();
            checkValidRangeOperand("LHS", i10, rangeable);
            checkValidRangeOperand("RHS", i10, rangeable2);
            z4 = true;
            rangeable = new ParseNode(RangePtg.instance, new ParseNode[]{rangeable, rangeable2});
        }
        return z4 ? augmentWithMemPtg(rangeable) : rangeable;
    }

    private ParseNode parseRangeable() {
        char c6;
        SkipWhite();
        int i10 = this._pointer;
        SheetIdentifier sheetName = parseSheetName();
        if (sheetName == null) {
            resetPointer(i10);
        } else {
            SkipWhite();
            i10 = this._pointer;
        }
        SimpleRangePart simpleRangePart = parseSimpleRangePart();
        if (simpleRangePart == null) {
            if (sheetName == null) {
                return parseNonRange(i10);
            }
            if (this.look == '#') {
                return new ParseNode(ErrPtg.valueOf(parseErrorLiteral()));
            }
            throw new FormulaParseException(C0542c0.k(new StringBuilder("Cell reference expected after sheet name at index "), ".", this._pointer));
        }
        boolean zIsWhite = IsWhite(this.look);
        if (zIsWhite) {
            SkipWhite();
        }
        char c10 = this.look;
        if (c10 == ':') {
            int i11 = this._pointer;
            GetChar();
            SkipWhite();
            SimpleRangePart simpleRangePart2 = parseSimpleRangePart();
            SimpleRangePart simpleRangePart3 = (simpleRangePart2 == null || simpleRangePart.isCompatibleForArea(simpleRangePart2)) ? simpleRangePart2 : null;
            if (simpleRangePart3 != null) {
                return createAreaRefParseNode(sheetName, simpleRangePart, simpleRangePart3);
            }
            resetPointer(i11);
            if (simpleRangePart.isCell()) {
                return createAreaRefParseNode(sheetName, simpleRangePart, simpleRangePart3);
            }
            throw new FormulaParseException(W.h(a.g(sheetName == null ? "" : androidx.appcompat.widget.a.h(new StringBuilder("'"), sheetName.getSheetIdentifier().getName(), '!')), simpleRangePart.getRep(), "' is not a proper reference."));
        }
        if (c10 != '.') {
            if (simpleRangePart.isCell() && isValidCellReference(simpleRangePart.getRep())) {
                return createAreaRefParseNode(sheetName, simpleRangePart, null);
            }
            if (sheetName == null) {
                return parseNonRange(i10);
            }
            throw new FormulaParseException(C0542c0.k(new StringBuilder("Second part of cell reference expected after sheet name at index "), ".", this._pointer));
        }
        GetChar();
        int i12 = 1;
        while (true) {
            c6 = this.look;
            if (c6 != '.') {
                break;
            }
            i12++;
            GetChar();
        }
        boolean zIsWhite2 = IsWhite(c6);
        SkipWhite();
        SimpleRangePart simpleRangePart4 = parseSimpleRangePart();
        String strSubstring = this._formulaString.substring(i10 - 1, this._pointer - 1);
        if (simpleRangePart4 == null) {
            if (sheetName == null) {
                return parseNonRange(i10);
            }
            throw new FormulaParseException(C0542c0.k(new StringBuilder("Complete area reference expected after sheet name at index "), ".", this._pointer));
        }
        if (zIsWhite || zIsWhite2) {
            if (simpleRangePart.isRowOrColumn() || simpleRangePart4.isRowOrColumn()) {
                throw new FormulaParseException(Q.e("Dotted range (full row or column) expression '", strSubstring, "' must not contain whitespace."));
            }
            return createAreaRefParseNode(sheetName, simpleRangePart, simpleRangePart4);
        }
        if (i12 == 1 && simpleRangePart.isRow() && simpleRangePart4.isRow()) {
            return parseNonRange(i10);
        }
        if ((simpleRangePart.isRowOrColumn() || simpleRangePart4.isRowOrColumn()) && i12 != 2) {
            throw new FormulaParseException(Q.e("Dotted range (full row or column) expression '", strSubstring, "' must have exactly 2 dots."));
        }
        return createAreaRefParseNode(sheetName, simpleRangePart, simpleRangePart4);
    }

    /* JADX DEBUG: Duplicate block (B:15:0x003d) to fix multi-entry loop: BACK_EDGE: B:15:0x003d -> B:16:0x003e */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        if (r9.look == '\'') goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (r6 != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        r1.append(r9.look);
        GetChar();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        if (r9.look != '\'') goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        Match('\'');
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r9.look == '\'') goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        r4 = new org.apache.poi.ss.formula.FormulaParser.Identifier(r1.toString(), true);
        SkipWhite();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        if (r9.look != '!') goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        GetChar();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006c, code lost:
    
        return new org.apache.poi.ss.formula.FormulaParser.SheetIdentifier(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x003e, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0051 -> B:14:0x003b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private SheetIdentifier parseSheetName() {
        String string;
        if (this.look == '[') {
            StringBuilder sb2 = new StringBuilder();
            GetChar();
            while (true) {
                char c6 = this.look;
                if (c6 == ']') {
                    break;
                }
                sb2.append(c6);
                GetChar();
            }
            GetChar();
            string = sb2.toString();
        } else {
            string = null;
        }
        char c10 = this.look;
        if (c10 != '\'') {
            if (c10 != '_' && !Character.isLetter(c10)) {
                return null;
            }
            StringBuilder sb3 = new StringBuilder();
            while (isUnquotedSheetNameChar(this.look)) {
                sb3.append(this.look);
                GetChar();
            }
            SkipWhite();
            if (this.look != '!') {
                return null;
            }
            GetChar();
            return new SheetIdentifier(string, new Identifier(sb3.toString(), false));
        }
        StringBuffer stringBuffer = new StringBuffer();
        Match('\'');
    }

    private ParseNode parseSimpleFactor() {
        char c6;
        SkipWhite();
        char c10 = this.look;
        if (c10 == '\"') {
            return new ParseNode(new StringPtg(parseStringLiteral()));
        }
        if (c10 == '#') {
            return new ParseNode(ErrPtg.valueOf(parseErrorLiteral()));
        }
        if (c10 == '(') {
            Match('(');
            ParseNode parseNodeComparisonExpression = comparisonExpression();
            Match(')');
            return new ParseNode(ParenthesisPtg.instance, parseNodeComparisonExpression);
        }
        if (c10 == '+') {
            Match('+');
            return parseUnary(true);
        }
        if (c10 == '-') {
            Match(NameUtil.HYPHEN);
            return parseUnary(false);
        }
        if (c10 == '{') {
            Match('{');
            ParseNode array = parseArray();
            Match('}');
            return array;
        }
        if (IsAlpha(c10) || Character.isDigit(this.look) || (c6 = this.look) == '\'' || c6 == '[') {
            return parseRangeExpression();
        }
        if (c6 == '.') {
            return new ParseNode(parseNumber());
        }
        throw expected("cell ref or constant literal");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0073, code lost:
    
        if (r5 <= 65536) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private SimpleRangePart parseSimpleRangePart() {
        int i10 = this._pointer - 1;
        boolean z4 = false;
        boolean z7 = false;
        while (i10 < this._formulaLength) {
            char cCharAt = this._formulaString.charAt(i10);
            if (!Character.isDigit(cCharAt)) {
                if (!Character.isLetter(cCharAt)) {
                    if (cCharAt != '$' && cCharAt != '_') {
                        break;
                    }
                } else {
                    z7 = true;
                }
            } else {
                z4 = true;
            }
            i10++;
        }
        int i11 = this._pointer;
        if (i10 <= i11 - 1) {
            return null;
        }
        String strSubstring = this._formulaString.substring(i11 - 1, i10);
        if (!CELL_REF_PATTERN.matcher(strSubstring).matches()) {
            return null;
        }
        if (z7 && z4) {
            if (!isValidCellReference(strSubstring)) {
                return null;
            }
        } else {
            if (!z7) {
                if (z4) {
                    try {
                        int i12 = Integer.parseInt(strSubstring.replace("$", ""));
                        if (i12 >= 1) {
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
                return null;
            }
            if (!CellReference.isColumnWithnRange(strSubstring.replace("$", ""), this._ssVersion)) {
                return null;
            }
        }
        resetPointer(i10 + 1);
        return new SimpleRangePart(strSubstring, z7, z4);
    }

    private String parseStringLiteral() {
        Match('\"');
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            if (this.look == '\"') {
                GetChar();
                if (this.look != '\"') {
                    return stringBuffer.toString();
                }
            }
            stringBuffer.append(this.look);
            GetChar();
        }
    }

    private ParseNode parseUnary(boolean z4) {
        boolean z7 = IsDigit(this.look) || this.look == '.';
        ParseNode parseNodePowerFactor = powerFactor();
        if (z7) {
            Ptg token = parseNodePowerFactor.getToken();
            if (token instanceof NumberPtg) {
                return z4 ? parseNodePowerFactor : new ParseNode(new NumberPtg(-((NumberPtg) token).getValue()));
            }
            if (token instanceof IntPtg) {
                return z4 ? parseNodePowerFactor : new ParseNode(new NumberPtg(-((IntPtg) token).getValue()));
            }
        }
        return new ParseNode(z4 ? UnaryPlusPtg.instance : UnaryMinusPtg.instance, parseNodePowerFactor);
    }

    private String parseUnquotedIdentifier() {
        if (this.look == '\'') {
            throw expected("unquoted identifier");
        }
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (!Character.isLetterOrDigit(this.look) && this.look != '.') {
                break;
            }
            sb2.append(this.look);
            GetChar();
        }
        if (sb2.length() < 1) {
            return null;
        }
        return sb2.toString();
    }

    private ParseNode percentFactor() {
        ParseNode simpleFactor = parseSimpleFactor();
        while (true) {
            SkipWhite();
            if (this.look != '%') {
                return simpleFactor;
            }
            Match('%');
            simpleFactor = new ParseNode(PercentPtg.instance, simpleFactor);
        }
    }

    private ParseNode powerFactor() {
        ParseNode parseNodePercentFactor = percentFactor();
        while (true) {
            SkipWhite();
            if (this.look != '^') {
                return parseNodePercentFactor;
            }
            Match('^');
            parseNodePercentFactor = new ParseNode(PowerPtg.instance, parseNodePercentFactor, percentFactor());
        }
    }

    private void resetPointer(int i10) {
        this._pointer = i10;
        if (i10 <= this._formulaLength) {
            this.look = this._formulaString.charAt(i10 - 1);
        } else {
            this.look = (char) 0;
        }
    }

    private ParseNode unionExpression() {
        ParseNode parseNodeComparisonExpression = comparisonExpression();
        boolean z4 = false;
        while (true) {
            SkipWhite();
            if (this.look != ',') {
                break;
            }
            GetChar();
            z4 = true;
            parseNodeComparisonExpression = new ParseNode(UnionPtg.instance, parseNodeComparisonExpression, comparisonExpression());
        }
        return z4 ? augmentWithMemPtg(parseNodeComparisonExpression) : parseNodeComparisonExpression;
    }

    private void validateNumArgs(int i10, FunctionMetadata functionMetadata) {
        String strC;
        FormulaParsingWorkbook formulaParsingWorkbook;
        String string;
        if (i10 < functionMetadata.getMinParams()) {
            String str = "Too few arguments to function '" + functionMetadata.getName() + "'. ";
            if (functionMetadata.hasFixedArgsLength()) {
                StringBuilder sbI = H2.i(str, "Expected ");
                sbI.append(functionMetadata.getMinParams());
                string = sbI.toString();
            } else {
                StringBuilder sbI2 = H2.i(str, "At least ");
                sbI2.append(functionMetadata.getMinParams());
                sbI2.append(" were expected");
                string = sbI2.toString();
            }
            throw new FormulaParseException(string + " but got " + i10 + ".");
        }
        int maxParams = (!functionMetadata.hasUnlimitedVarags() || (formulaParsingWorkbook = this._book) == null) ? functionMetadata.getMaxParams() : formulaParsingWorkbook.getSpreadsheetVersion().getMaxFunctionArgs();
        if (i10 > maxParams) {
            String str2 = "Too many arguments to function '" + functionMetadata.getName() + "'. ";
            if (functionMetadata.hasFixedArgsLength()) {
                strC = P.c(maxParams, str2, "Expected ");
            } else {
                strC = str2 + "At most " + maxParams + " were expected";
            }
            throw new FormulaParseException(strC + " but got " + i10 + ".");
        }
    }

    private void parse() {
        this._pointer = 0;
        GetChar();
        this._rootNode = unionExpression();
        if (this._pointer > this._formulaLength) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Unused input [");
        sb2.append(this._formulaString.substring(this._pointer - 1));
        sb2.append("] after attempting to parse the formula [");
        throw new FormulaParseException(W.h(sb2, this._formulaString, "]"));
    }
}
