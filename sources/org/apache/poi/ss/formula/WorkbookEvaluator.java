package org.apache.poi.ss.formula;

import A3.H2;
import K2.j;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Stack;
import java.util.TreeSet;
import org.apache.poi.ss.formula.CollaboratingWorkbooksEnvironment;
import org.apache.poi.ss.formula.atp.AnalysisToolPak;
import org.apache.poi.ss.formula.eval.BlankEval;
import org.apache.poi.ss.formula.eval.BoolEval;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.FunctionEval;
import org.apache.poi.ss.formula.eval.MissingArgEval;
import org.apache.poi.ss.formula.eval.NameEval;
import org.apache.poi.ss.formula.eval.NotImplementedException;
import org.apache.poi.ss.formula.eval.NumberEval;
import org.apache.poi.ss.formula.eval.OperandResolver;
import org.apache.poi.ss.formula.eval.StringEval;
import org.apache.poi.ss.formula.eval.ValueEval;
import org.apache.poi.ss.formula.functions.Choose;
import org.apache.poi.ss.formula.functions.FreeRefFunction;
import org.apache.poi.ss.formula.functions.Function;
import org.apache.poi.ss.formula.functions.IfFunc;
import org.apache.poi.ss.formula.ptg.Area3DPtg;
import org.apache.poi.ss.formula.ptg.AreaErrPtg;
import org.apache.poi.ss.formula.ptg.AreaPtg;
import org.apache.poi.ss.formula.ptg.AttrPtg;
import org.apache.poi.ss.formula.ptg.BoolPtg;
import org.apache.poi.ss.formula.ptg.ControlPtg;
import org.apache.poi.ss.formula.ptg.DeletedArea3DPtg;
import org.apache.poi.ss.formula.ptg.DeletedRef3DPtg;
import org.apache.poi.ss.formula.ptg.ErrPtg;
import org.apache.poi.ss.formula.ptg.ExpPtg;
import org.apache.poi.ss.formula.ptg.FuncVarPtg;
import org.apache.poi.ss.formula.ptg.IntPtg;
import org.apache.poi.ss.formula.ptg.MemAreaPtg;
import org.apache.poi.ss.formula.ptg.MemErrPtg;
import org.apache.poi.ss.formula.ptg.MemFuncPtg;
import org.apache.poi.ss.formula.ptg.MissingArgPtg;
import org.apache.poi.ss.formula.ptg.NamePtg;
import org.apache.poi.ss.formula.ptg.NameXPtg;
import org.apache.poi.ss.formula.ptg.NumberPtg;
import org.apache.poi.ss.formula.ptg.OperationPtg;
import org.apache.poi.ss.formula.ptg.Ptg;
import org.apache.poi.ss.formula.ptg.Ref3DPtg;
import org.apache.poi.ss.formula.ptg.RefErrorPtg;
import org.apache.poi.ss.formula.ptg.RefPtg;
import org.apache.poi.ss.formula.ptg.StringPtg;
import org.apache.poi.ss.formula.ptg.UnionPtg;
import org.apache.poi.ss.formula.ptg.UnknownPtg;
import org.apache.poi.ss.formula.udf.AggregatingUDFFinder;
import org.apache.poi.ss.formula.udf.UDFFinder;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkbookEvaluator {
    private static final POILogger LOG = POILogFactory.getLogger(WorkbookEvaluator.class);
    private final POILogger EVAL_LOG;
    private EvaluationCache _cache;
    private CollaboratingWorkbooksEnvironment _collaboratingWorkbookEnvironment;
    private final IEvaluationListener _evaluationListener;
    private boolean _ignoreMissingWorkbooks;
    private final Map<String, Integer> _sheetIndexesByName;
    private final Map<EvaluationSheet, Integer> _sheetIndexesBySheet;
    private final IStabilityClassifier _stabilityClassifier;
    private final AggregatingUDFFinder _udfFinder;
    private final EvaluationWorkbook _workbook;
    private int _workbookIx;
    private boolean dbgEvaluationOutputForNextEval;
    private int dbgEvaluationOutputIndent;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public WorkbookEvaluator(EvaluationWorkbook evaluationWorkbook, IStabilityClassifier iStabilityClassifier, UDFFinder uDFFinder) {
        this(evaluationWorkbook, null, iStabilityClassifier, uDFFinder);
    }

    private NotImplementedException addExceptionInfo(NotImplementedException notImplementedException, int i10, int i11, int i12) {
        try {
            return new NotImplementedException("Error evaluating cell " + new CellReference(this._workbook.getSheetName(i10), i11, i12, false, false).formatAsString(), notImplementedException);
        } catch (Exception e) {
            e.printStackTrace();
            return notImplementedException;
        }
    }

    private static int countTokensToBeSkipped(Ptg[] ptgArr, int i10, int i11) {
        int i12 = i10;
        while (i11 != 0) {
            i12++;
            i11 -= ptgArr[i12].getSize();
            if (i11 < 0) {
                throw new RuntimeException("Bad skip distance (wrong token size calculation).");
            }
            if (i12 >= ptgArr.length) {
                throw new RuntimeException("Skip distance too far (ran out of formula tokens).");
            }
        }
        return i12 - i10;
    }

    public static ValueEval dereferenceResult(ValueEval valueEval, int i10, int i11) {
        try {
            ValueEval singleValue = OperandResolver.getSingleValue(valueEval, i10, i11);
            return singleValue == BlankEval.instance ? NumberEval.ZERO : singleValue;
        } catch (EvaluationException e) {
            return e.getErrorEval();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v1 ??, still in use, count: 2, list:
          (r6v1 ?? I:org.apache.poi.ss.formula.OperationEvaluationContext) from 0x007a: INVOKE (r1v29 ?? I:org.apache.poi.ss.formula.eval.ValueEval) = 
          (r16v0 'this' ?? I:org.apache.poi.ss.formula.WorkbookEvaluator A[IMMUTABLE_TYPE, THIS])
          (r6v1 ?? I:org.apache.poi.ss.formula.OperationEvaluationContext)
          (r1v28 ?? I:org.apache.poi.ss.formula.ptg.Ptg[])
         VIRTUAL call: org.apache.poi.ss.formula.WorkbookEvaluator.evaluateFormula(org.apache.poi.ss.formula.OperationEvaluationContext, org.apache.poi.ss.formula.ptg.Ptg[]):org.apache.poi.ss.formula.eval.ValueEval A[Catch: all -> 0x006b, RuntimeException -> 0x006f, NotImplementedException -> 0x0071, MD:(org.apache.poi.ss.formula.OperationEvaluationContext, org.apache.poi.ss.formula.ptg.Ptg[]):org.apache.poi.ss.formula.eval.ValueEval (m)]
          (r6v1 ?? I:org.apache.poi.ss.formula.OperationEvaluationContext) from 0x0066: INVOKE (r0v28 ?? I:org.apache.poi.ss.formula.eval.ValueEval) = 
          (r16v0 'this' ?? I:org.apache.poi.ss.formula.WorkbookEvaluator A[IMMUTABLE_TYPE, THIS])
          (r6v1 ?? I:org.apache.poi.ss.formula.OperationEvaluationContext)
          (r1v28 ?? I:org.apache.poi.ss.formula.ptg.Ptg[])
         VIRTUAL call: org.apache.poi.ss.formula.WorkbookEvaluator.evaluateFormula(org.apache.poi.ss.formula.OperationEvaluationContext, org.apache.poi.ss.formula.ptg.Ptg[]):org.apache.poi.ss.formula.eval.ValueEval A[Catch: all -> 0x006b, RuntimeException -> 0x006f, NotImplementedException -> 0x0071, MD:(org.apache.poi.ss.formula.OperationEvaluationContext, org.apache.poi.ss.formula.ptg.Ptg[]):org.apache.poi.ss.formula.eval.ValueEval (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    private org.apache.poi.ss.formula.eval.ValueEval evaluateAny(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v1 ??, still in use, count: 2, list:
          (r6v1 ?? I:org.apache.poi.ss.formula.OperationEvaluationContext) from 0x007a: INVOKE (r1v29 ?? I:org.apache.poi.ss.formula.eval.ValueEval) = 
          (r16v0 'this' ?? I:org.apache.poi.ss.formula.WorkbookEvaluator A[IMMUTABLE_TYPE, THIS])
          (r6v1 ?? I:org.apache.poi.ss.formula.OperationEvaluationContext)
          (r1v28 ?? I:org.apache.poi.ss.formula.ptg.Ptg[])
         VIRTUAL call: org.apache.poi.ss.formula.WorkbookEvaluator.evaluateFormula(org.apache.poi.ss.formula.OperationEvaluationContext, org.apache.poi.ss.formula.ptg.Ptg[]):org.apache.poi.ss.formula.eval.ValueEval A[Catch: all -> 0x006b, RuntimeException -> 0x006f, NotImplementedException -> 0x0071, MD:(org.apache.poi.ss.formula.OperationEvaluationContext, org.apache.poi.ss.formula.ptg.Ptg[]):org.apache.poi.ss.formula.eval.ValueEval (m)]
          (r6v1 ?? I:org.apache.poi.ss.formula.OperationEvaluationContext) from 0x0066: INVOKE (r0v28 ?? I:org.apache.poi.ss.formula.eval.ValueEval) = 
          (r16v0 'this' ?? I:org.apache.poi.ss.formula.WorkbookEvaluator A[IMMUTABLE_TYPE, THIS])
          (r6v1 ?? I:org.apache.poi.ss.formula.OperationEvaluationContext)
          (r1v28 ?? I:org.apache.poi.ss.formula.ptg.Ptg[])
         VIRTUAL call: org.apache.poi.ss.formula.WorkbookEvaluator.evaluateFormula(org.apache.poi.ss.formula.OperationEvaluationContext, org.apache.poi.ss.formula.ptg.Ptg[]):org.apache.poi.ss.formula.eval.ValueEval A[Catch: all -> 0x006b, RuntimeException -> 0x006f, NotImplementedException -> 0x0071, MD:(org.apache.poi.ss.formula.OperationEvaluationContext, org.apache.poi.ss.formula.ptg.Ptg[]):org.apache.poi.ss.formula.eval.ValueEval (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r17v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:407)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    private ValueEval getEvalForPtg(Ptg ptg, OperationEvaluationContext operationEvaluationContext) {
        if (ptg instanceof NamePtg) {
            EvaluationName name = this._workbook.getName((NamePtg) ptg);
            if (name.isFunctionName()) {
                return new NameEval(name.getNameText());
            }
            if (name.hasFormula()) {
                return evaluateNameFormula(name.getNameDefinition(), operationEvaluationContext);
            }
            throw new RuntimeException("Don't now how to evalate name '" + name.getNameText() + "'");
        }
        if (ptg instanceof NameXPtg) {
            return operationEvaluationContext.getNameXEval((NameXPtg) ptg);
        }
        if (ptg instanceof IntPtg) {
            return new NumberEval(((IntPtg) ptg).getValue());
        }
        if (ptg instanceof NumberPtg) {
            return new NumberEval(((NumberPtg) ptg).getValue());
        }
        if (ptg instanceof StringPtg) {
            return new StringEval(((StringPtg) ptg).getValue());
        }
        if (ptg instanceof BoolPtg) {
            return BoolEval.valueOf(((BoolPtg) ptg).getValue());
        }
        if (ptg instanceof ErrPtg) {
            return ErrorEval.valueOf(((ErrPtg) ptg).getErrorCode());
        }
        if (ptg instanceof MissingArgPtg) {
            return MissingArgEval.instance;
        }
        if ((ptg instanceof AreaErrPtg) || (ptg instanceof RefErrorPtg) || (ptg instanceof DeletedArea3DPtg) || (ptg instanceof DeletedRef3DPtg)) {
            return ErrorEval.REF_INVALID;
        }
        if (ptg instanceof Ref3DPtg) {
            Ref3DPtg ref3DPtg = (Ref3DPtg) ptg;
            return operationEvaluationContext.getRef3DEval(ref3DPtg.getRow(), ref3DPtg.getColumn(), ref3DPtg.getExternSheetIndex());
        }
        if (ptg instanceof Area3DPtg) {
            Area3DPtg area3DPtg = (Area3DPtg) ptg;
            return operationEvaluationContext.getArea3DEval(area3DPtg.getFirstRow(), area3DPtg.getFirstColumn(), area3DPtg.getLastRow(), area3DPtg.getLastColumn(), area3DPtg.getExternSheetIndex());
        }
        if (ptg instanceof RefPtg) {
            RefPtg refPtg = (RefPtg) ptg;
            return operationEvaluationContext.getRefEval(refPtg.getRow(), refPtg.getColumn());
        }
        if (ptg instanceof AreaPtg) {
            AreaPtg areaPtg = (AreaPtg) ptg;
            return operationEvaluationContext.getAreaEval(areaPtg.getFirstRow(), areaPtg.getFirstColumn(), areaPtg.getLastRow(), areaPtg.getLastColumn());
        }
        if (ptg instanceof UnknownPtg) {
            throw new RuntimeException("UnknownPtg not allowed");
        }
        if (ptg instanceof ExpPtg) {
            throw new RuntimeException("ExpPtg currently not supported");
        }
        throw new RuntimeException("Unexpected ptg class (" + ptg.getClass().getName() + ")");
    }

    public static Collection<String> getNotSupportedFunctionNames() {
        TreeSet treeSet = new TreeSet();
        treeSet.addAll(FunctionEval.getNotSupportedFunctionNames());
        treeSet.addAll(AnalysisToolPak.getNotSupportedFunctionNames());
        return treeSet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private int getSheetIndex(EvaluationSheet evaluationSheet) {
        Integer numValueOf = this._sheetIndexesBySheet.get(evaluationSheet);
        if (numValueOf == null) {
            int sheetIndex = this._workbook.getSheetIndex(evaluationSheet);
            if (sheetIndex < 0) {
                throw new RuntimeException("Specified sheet from a different book");
            }
            numValueOf = Integer.valueOf(sheetIndex);
            this._sheetIndexesBySheet.put(evaluationSheet, numValueOf);
        }
        return numValueOf.intValue();
    }

    public static Collection<String> getSupportedFunctionNames() {
        TreeSet treeSet = new TreeSet();
        treeSet.addAll(FunctionEval.getSupportedFunctionNames());
        treeSet.addAll(AnalysisToolPak.getSupportedFunctionNames());
        return treeSet;
    }

    public static ValueEval getValueFromNonFormulaCell(EvaluationCell evaluationCell) {
        if (evaluationCell == null) {
            return BlankEval.instance;
        }
        int cellType = evaluationCell.getCellType();
        if (cellType == 0) {
            return new NumberEval(evaluationCell.getNumericCellValue());
        }
        if (cellType == 1) {
            return new StringEval(evaluationCell.getStringCellValue());
        }
        if (cellType == 3) {
            return BlankEval.instance;
        }
        if (cellType == 4) {
            return BoolEval.valueOf(evaluationCell.getBooleanCellValue());
        }
        if (cellType == 5) {
            return ErrorEval.valueOf(evaluationCell.getErrorCellValue());
        }
        throw new RuntimeException(j.g(cellType, "Unexpected cell type (", ")"));
    }

    private static boolean isDebugLogEnabled() {
        return LOG.check(1);
    }

    private static boolean isInfoLogEnabled() {
        return LOG.check(3);
    }

    private static void logDebug(String str) {
        if (isDebugLogEnabled()) {
            LOG.log(1, str);
        }
    }

    private static void logInfo(String str) {
        if (isInfoLogEnabled()) {
            LOG.log(3, str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void registerFunction(String str, FreeRefFunction freeRefFunction) {
        AnalysisToolPak.registerFunction(str, freeRefFunction);
    }

    public void attachToEnvironment(CollaboratingWorkbooksEnvironment collaboratingWorkbooksEnvironment, EvaluationCache evaluationCache, int i10) {
        this._collaboratingWorkbookEnvironment = collaboratingWorkbooksEnvironment;
        this._cache = evaluationCache;
        this._workbookIx = i10;
    }

    public void clearAllCachedResultValues() {
        this._cache.clear();
        this._sheetIndexesBySheet.clear();
    }

    public void detachFromEnvironment() {
        this._collaboratingWorkbookEnvironment = CollaboratingWorkbooksEnvironment.EMPTY;
        this._cache = new EvaluationCache(this._evaluationListener);
        this._workbookIx = 0;
    }

    public ValueEval evaluate(EvaluationCell evaluationCell) {
        return evaluateAny(evaluationCell, getSheetIndex(evaluationCell.getSheet()), evaluationCell.getRowIndex(), evaluationCell.getColumnIndex(), new EvaluationTracker(this._cache));
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0171 A[PHI: r7
      0x0171: PHI (r7v1 org.apache.poi.ss.formula.ptg.Ptg) = (r7v0 org.apache.poi.ss.formula.ptg.Ptg), (r7v5 org.apache.poi.ss.formula.ptg.Ptg) binds: [B:15:0x009c, B:49:0x0153] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ValueEval evaluateFormula(OperationEvaluationContext operationEvaluationContext, Ptg[] ptgArr) {
        ValueEval evalForPtg;
        int iCountTokensToBeSkipped;
        int chooseFuncOffset;
        int i10;
        int iEvaluateFirstArg;
        int iCountTokensToBeSkipped2 = 0;
        if (this.dbgEvaluationOutputForNextEval) {
            this.dbgEvaluationOutputIndent = 1;
            this.dbgEvaluationOutputForNextEval = false;
        }
        int i11 = this.dbgEvaluationOutputIndent;
        String str = "";
        if (i11 > 0) {
            String strSubstring = "                                                                                                    ".substring(0, Math.min(100, i11 * 2));
            POILogger pOILogger = this.EVAL_LOG;
            StringBuilder sbI = H2.i(strSubstring, "- evaluateFormula('");
            sbI.append(operationEvaluationContext.getRefEvaluatorForCurrentSheet().getSheetName());
            sbI.append("'/");
            sbI.append(new CellReference(operationEvaluationContext.getRowIndex(), operationEvaluationContext.getColumnIndex()).formatAsString());
            sbI.append("): ");
            sbI.append(Arrays.toString(ptgArr).replaceAll("\\Qorg.apache.poi.ss.formula.ptg.\\E", ""));
            pOILogger.log(5, sbI.toString());
            this.dbgEvaluationOutputIndent++;
            str = strSubstring;
        }
        Stack stack = new Stack();
        int length = ptgArr.length;
        while (iCountTokensToBeSkipped2 < length) {
            Ptg ptg = ptgArr[iCountTokensToBeSkipped2];
            if (this.dbgEvaluationOutputIndent > 0) {
                this.EVAL_LOG.log(3, str + "  * ptg " + iCountTokensToBeSkipped2 + ": " + ptg);
            }
            if (ptg instanceof AttrPtg) {
                AttrPtg attrPtg = (AttrPtg) ptg;
                if (attrPtg.isSum()) {
                    ptg = FuncVarPtg.SUM;
                }
                if (attrPtg.isOptimizedChoose()) {
                    ValueEval valueEval = (ValueEval) stack.pop();
                    int[] jumpTable = attrPtg.getJumpTable();
                    int length2 = jumpTable.length;
                    try {
                        iEvaluateFirstArg = Choose.evaluateFirstArg(valueEval, operationEvaluationContext.getRowIndex(), operationEvaluationContext.getColumnIndex());
                    } catch (EvaluationException e) {
                        stack.push(e.getErrorEval());
                        chooseFuncOffset = attrPtg.getChooseFuncOffset();
                    }
                    if (iEvaluateFirstArg >= 1 && iEvaluateFirstArg <= length2) {
                        i10 = jumpTable[iEvaluateFirstArg - 1];
                        iCountTokensToBeSkipped = countTokensToBeSkipped(ptgArr, iCountTokensToBeSkipped2, i10 - ((length2 * 2) + 2));
                    }
                    stack.push(ErrorEval.VALUE_INVALID);
                    chooseFuncOffset = attrPtg.getChooseFuncOffset();
                    i10 = chooseFuncOffset + 4;
                    iCountTokensToBeSkipped = countTokensToBeSkipped(ptgArr, iCountTokensToBeSkipped2, i10 - ((length2 * 2) + 2));
                } else if (attrPtg.isOptimizedIf()) {
                    try {
                        if (!IfFunc.evaluateFirstArg((ValueEval) stack.pop(), operationEvaluationContext.getRowIndex(), operationEvaluationContext.getColumnIndex())) {
                            iCountTokensToBeSkipped2 += countTokensToBeSkipped(ptgArr, iCountTokensToBeSkipped2, attrPtg.getData());
                            int i12 = iCountTokensToBeSkipped2 + 1;
                            Ptg ptg2 = ptgArr[i12];
                            if ((ptgArr[iCountTokensToBeSkipped2] instanceof AttrPtg) && (ptg2 instanceof FuncVarPtg)) {
                                stack.push(BoolEval.FALSE);
                                iCountTokensToBeSkipped2 = i12;
                            }
                        }
                    } catch (EvaluationException e2) {
                        stack.push(e2.getErrorEval());
                        iCountTokensToBeSkipped2 += countTokensToBeSkipped(ptgArr, iCountTokensToBeSkipped2, attrPtg.getData());
                        iCountTokensToBeSkipped = countTokensToBeSkipped(ptgArr, iCountTokensToBeSkipped2, ((AttrPtg) ptgArr[iCountTokensToBeSkipped2]).getData() + 1);
                        iCountTokensToBeSkipped2 += iCountTokensToBeSkipped;
                    }
                } else if (attrPtg.isSkip()) {
                    iCountTokensToBeSkipped2 += countTokensToBeSkipped(ptgArr, iCountTokensToBeSkipped2, attrPtg.getData() + 1);
                    if (stack.peek() == MissingArgEval.instance) {
                        stack.pop();
                        stack.push(BlankEval.instance);
                    }
                } else if (!(ptg instanceof ControlPtg) && !(ptg instanceof MemFuncPtg) && !(ptg instanceof MemAreaPtg) && !(ptg instanceof MemErrPtg)) {
                    if (ptg instanceof OperationPtg) {
                        OperationPtg operationPtg = (OperationPtg) ptg;
                        if (operationPtg instanceof UnionPtg) {
                            continue;
                        } else {
                            int numberOfOperands = operationPtg.getNumberOfOperands();
                            ValueEval[] valueEvalArr = new ValueEval[numberOfOperands];
                            for (int i13 = numberOfOperands - 1; i13 >= 0; i13--) {
                                valueEvalArr[i13] = (ValueEval) stack.pop();
                            }
                            evalForPtg = OperationEvaluatorFactory.evaluate(operationPtg, valueEvalArr, operationEvaluationContext);
                        }
                    } else {
                        evalForPtg = getEvalForPtg(ptg, operationEvaluationContext);
                    }
                    if (evalForPtg == null) {
                        throw new RuntimeException("Evaluation result must not be null");
                    }
                    stack.push(evalForPtg);
                    if (this.dbgEvaluationOutputIndent > 0) {
                        this.EVAL_LOG.log(3, str + "    = " + evalForPtg);
                    }
                }
                iCountTokensToBeSkipped2 += iCountTokensToBeSkipped;
            }
            iCountTokensToBeSkipped2++;
        }
        ValueEval valueEval2 = (ValueEval) stack.pop();
        if (!stack.isEmpty()) {
            throw new IllegalStateException("evaluation stack not empty");
        }
        ValueEval valueEvalDereferenceResult = dereferenceResult(valueEval2, operationEvaluationContext.getRowIndex(), operationEvaluationContext.getColumnIndex());
        if (this.dbgEvaluationOutputIndent > 0) {
            POILogger pOILogger2 = this.EVAL_LOG;
            StringBuilder sbI2 = H2.i(str, "finshed eval of ");
            sbI2.append(new CellReference(operationEvaluationContext.getRowIndex(), operationEvaluationContext.getColumnIndex()).formatAsString());
            sbI2.append(": ");
            sbI2.append(valueEvalDereferenceResult);
            pOILogger2.log(3, sbI2.toString());
            int i14 = this.dbgEvaluationOutputIndent - 1;
            this.dbgEvaluationOutputIndent = i14;
            if (i14 == 1) {
                this.dbgEvaluationOutputIndent = -1;
            }
        }
        return valueEvalDereferenceResult;
    }

    public ValueEval evaluateNameFormula(Ptg[] ptgArr, OperationEvaluationContext operationEvaluationContext) {
        return ptgArr.length == 1 ? getEvalForPtg(ptgArr[0], operationEvaluationContext) : evaluateFormula(operationEvaluationContext, ptgArr);
    }

    public ValueEval evaluateReference(EvaluationSheet evaluationSheet, int i10, int i11, int i12, EvaluationTracker evaluationTracker) {
        return evaluateAny(evaluationSheet.getCell(i11, i12), i10, i11, i12, evaluationTracker);
    }

    public FreeRefFunction findUserDefinedFunction(String str) {
        return this._udfFinder.findFunction(str);
    }

    public CollaboratingWorkbooksEnvironment getEnvironment() {
        return this._collaboratingWorkbookEnvironment;
    }

    public IEvaluationListener getEvaluationListener() {
        return this._evaluationListener;
    }

    public EvaluationName getName(String str, int i10) {
        NamePtg namePtgCreatePtg = this._workbook.getName(str, i10).createPtg();
        if (namePtgCreatePtg == null) {
            return null;
        }
        return this._workbook.getName(namePtgCreatePtg);
    }

    public WorkbookEvaluator getOtherWorkbookEvaluator(String str) throws CollaboratingWorkbooksEnvironment.WorkbookNotFoundException {
        return this._collaboratingWorkbookEnvironment.getWorkbookEvaluator(str);
    }

    public EvaluationSheet getSheet(int i10) {
        return this._workbook.getSheet(i10);
    }

    public int getSheetIndexByExternIndex(int i10) {
        return this._workbook.convertFromExternSheetIndex(i10);
    }

    public String getSheetName(int i10) {
        return this._workbook.getSheetName(i10);
    }

    public EvaluationWorkbook getWorkbook() {
        return this._workbook;
    }

    public void notifyDeleteCell(EvaluationCell evaluationCell) {
        this._cache.notifyDeleteCell(this._workbookIx, getSheetIndex(evaluationCell.getSheet()), evaluationCell);
    }

    public void notifyUpdateCell(EvaluationCell evaluationCell) {
        this._cache.notifyUpdateCell(this._workbookIx, getSheetIndex(evaluationCell.getSheet()), evaluationCell);
    }

    public void setDebugEvaluationOutputForNextEval(boolean z4) {
        this.dbgEvaluationOutputForNextEval = z4;
    }

    public void setIgnoreMissingWorkbooks(boolean z4) {
        this._ignoreMissingWorkbooks = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public WorkbookEvaluator(EvaluationWorkbook evaluationWorkbook, IEvaluationListener iEvaluationListener, IStabilityClassifier iStabilityClassifier, UDFFinder uDFFinder) {
        this._ignoreMissingWorkbooks = false;
        this.dbgEvaluationOutputForNextEval = false;
        this.EVAL_LOG = POILogFactory.getLogger("POI.FormulaEval");
        this.dbgEvaluationOutputIndent = -1;
        this._workbook = evaluationWorkbook;
        this._evaluationListener = iEvaluationListener;
        this._cache = new EvaluationCache(iEvaluationListener);
        this._sheetIndexesBySheet = new IdentityHashMap();
        this._sheetIndexesByName = new IdentityHashMap();
        this._collaboratingWorkbookEnvironment = CollaboratingWorkbooksEnvironment.EMPTY;
        this._workbookIx = 0;
        this._stabilityClassifier = iStabilityClassifier;
        AggregatingUDFFinder aggregatingUDFFinder = evaluationWorkbook == null ? null : (AggregatingUDFFinder) evaluationWorkbook.getUDFFinder();
        if (aggregatingUDFFinder != null && uDFFinder != null) {
            aggregatingUDFFinder.add(uDFFinder);
        }
        this._udfFinder = aggregatingUDFFinder;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void registerFunction(String str, Function function) {
        FunctionEval.registerFunction(str, function);
    }

    public int getSheetIndex(String str) {
        Integer numValueOf = this._sheetIndexesByName.get(str);
        if (numValueOf == null) {
            int sheetIndex = this._workbook.getSheetIndex(str);
            if (sheetIndex < 0) {
                return -1;
            }
            numValueOf = Integer.valueOf(sheetIndex);
            this._sheetIndexesByName.put(str, numValueOf);
        }
        return numValueOf.intValue();
    }
}
