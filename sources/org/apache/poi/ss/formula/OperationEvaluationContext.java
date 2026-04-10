package org.apache.poi.ss.formula;

import A.Q;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.formula.CollaboratingWorkbooksEnvironment;
import org.apache.poi.ss.formula.EvaluationWorkbook;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.NameXEval;
import org.apache.poi.ss.formula.eval.ValueEval;
import org.apache.poi.ss.formula.functions.FreeRefFunction;
import org.apache.poi.ss.formula.ptg.Area3DPtg;
import org.apache.poi.ss.formula.ptg.NameXPtg;
import org.apache.poi.ss.formula.ptg.Ptg;
import org.apache.poi.ss.formula.ptg.Ref3DPtg;
import org.apache.poi.ss.util.CellReference;

/* JADX INFO: loaded from: classes7.dex */
public final class OperationEvaluationContext {
    public static final FreeRefFunction UDF = UserDefinedFunction.instance;
    private final WorkbookEvaluator _bookEvaluator;
    private final int _columnIndex;
    private final int _rowIndex;
    private final int _sheetIndex;
    private final EvaluationTracker _tracker;
    private final EvaluationWorkbook _workbook;

    /* JADX INFO: renamed from: org.apache.poi.ss.formula.OperationEvaluationContext$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$poi$ss$util$CellReference$NameType;

        static {
            int[] iArr = new int[CellReference.NameType.values().length];
            $SwitchMap$org$apache$poi$ss$util$CellReference$NameType = iArr;
            try {
                iArr[CellReference.NameType.BAD_CELL_OR_NAMED_RANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$poi$ss$util$CellReference$NameType[CellReference.NameType.NAMED_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$poi$ss$util$CellReference$NameType[CellReference.NameType.COLUMN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$apache$poi$ss$util$CellReference$NameType[CellReference.NameType.ROW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$apache$poi$ss$util$CellReference$NameType[CellReference.NameType.CELL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public OperationEvaluationContext(WorkbookEvaluator workbookEvaluator, EvaluationWorkbook evaluationWorkbook, int i10, int i11, int i12, EvaluationTracker evaluationTracker) {
        this._bookEvaluator = workbookEvaluator;
        this._workbook = evaluationWorkbook;
        this._sheetIndex = i10;
        this._rowIndex = i11;
        this._columnIndex = i12;
        this._tracker = evaluationTracker;
    }

    private static CellReference.NameType classifyCellReference(String str, SpreadsheetVersion spreadsheetVersion) {
        return str.length() < 1 ? CellReference.NameType.BAD_CELL_OR_NAMED_RANGE : CellReference.classifyCellReference(str, spreadsheetVersion);
    }

    private static int parseColRef(String str) {
        return Integer.parseInt(str) - 1;
    }

    private static int parseRowRef(String str) {
        return CellReference.convertColStringToIndex(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SheetRefEvaluator createExternSheetRefEvaluator(ExternSheetReferenceToken externSheetReferenceToken) {
        return createExternSheetRefEvaluator(externSheetReferenceToken.getExternSheetIndex());
    }

    public FreeRefFunction findUserDefinedFunction(String str) {
        return this._bookEvaluator.findUserDefinedFunction(str);
    }

    public ValueEval getArea3DEval(int i10, int i11, int i12, int i13, int i14) {
        return new LazyAreaEval(i10, i11, i12, i13, createExternSheetRefEvaluator(i14));
    }

    public ValueEval getAreaEval(int i10, int i11, int i12, int i13) {
        return new LazyAreaEval(i10, i11, i12, i13, getRefEvaluatorForCurrentSheet());
    }

    public int getColumnIndex() {
        return this._columnIndex;
    }

    public ValueEval getDynamicReference(String str, String str2, String str3, String str4, boolean z4) {
        int row;
        int colRef;
        int i10;
        int rowRef;
        if (!z4) {
            throw new RuntimeException("R1C1 style not supported yet");
        }
        SheetRefEvaluator sheetRefEvaluatorCreateExternSheetRefEvaluator = createExternSheetRefEvaluator(str, str2);
        if (sheetRefEvaluatorCreateExternSheetRefEvaluator == null) {
            return ErrorEval.REF_INVALID;
        }
        SpreadsheetVersion spreadsheetVersion = ((FormulaParsingWorkbook) this._workbook).getSpreadsheetVersion();
        CellReference.NameType nameTypeClassifyCellReference = classifyCellReference(str3, spreadsheetVersion);
        int[] iArr = AnonymousClass1.$SwitchMap$org$apache$poi$ss$util$CellReference$NameType;
        int i11 = iArr[nameTypeClassifyCellReference.ordinal()];
        if (i11 == 1) {
            return ErrorEval.REF_INVALID;
        }
        if (i11 == 2) {
            EvaluationName name = ((FormulaParsingWorkbook) this._workbook).getName(str3, this._sheetIndex);
            if (name.isRange()) {
                return this._bookEvaluator.evaluateNameFormula(name.getNameDefinition(), this);
            }
            throw new RuntimeException(Q.e("Specified name '", str3, "' is not a range as expected."));
        }
        if (str4 == null) {
            int i12 = iArr[nameTypeClassifyCellReference.ordinal()];
            if (i12 == 3 || i12 == 4) {
                return ErrorEval.REF_INVALID;
            }
            if (i12 != 5) {
                throw new IllegalStateException(Q.e("Unexpected reference classification of '", str3, "'."));
            }
            CellReference cellReference = new CellReference(str3);
            return new LazyRefEval(cellReference.getRow(), cellReference.getCol(), sheetRefEvaluatorCreateExternSheetRefEvaluator);
        }
        CellReference.NameType nameTypeClassifyCellReference2 = classifyCellReference(str3, spreadsheetVersion);
        int i13 = iArr[nameTypeClassifyCellReference2.ordinal()];
        if (i13 == 1) {
            return ErrorEval.REF_INVALID;
        }
        if (i13 == 2) {
            throw new RuntimeException(Q.e("Cannot evaluate '", str3, "'. Indirect evaluation of defined names not supported yet"));
        }
        if (nameTypeClassifyCellReference2 != nameTypeClassifyCellReference) {
            return ErrorEval.REF_INVALID;
        }
        int i14 = iArr[nameTypeClassifyCellReference.ordinal()];
        if (i14 == 3) {
            int lastRowIndex = spreadsheetVersion.getLastRowIndex();
            int colRef2 = parseColRef(str3);
            row = lastRowIndex;
            colRef = parseColRef(str4);
            i10 = colRef2;
            rowRef = 0;
        } else if (i14 == 4) {
            int lastColumnIndex = spreadsheetVersion.getLastColumnIndex();
            rowRef = parseRowRef(str3);
            int rowRef2 = parseRowRef(str4);
            colRef = lastColumnIndex;
            row = rowRef2;
            i10 = 0;
        } else {
            if (i14 != 5) {
                throw new IllegalStateException(Q.e("Unexpected reference classification of '", str3, "'."));
            }
            CellReference cellReference2 = new CellReference(str3);
            rowRef = cellReference2.getRow();
            short col = cellReference2.getCol();
            CellReference cellReference3 = new CellReference(str4);
            row = cellReference3.getRow();
            colRef = cellReference3.getCol();
            i10 = col;
        }
        return new LazyAreaEval(rowRef, i10, row, colRef, sheetRefEvaluatorCreateExternSheetRefEvaluator);
    }

    public ValueEval getNameXEval(NameXPtg nameXPtg) {
        EvaluationWorkbook.ExternalSheet externalSheet = this._workbook.getExternalSheet(nameXPtg.getSheetRefIndex());
        if (externalSheet == null) {
            return new NameXEval(nameXPtg);
        }
        String workbookName = externalSheet.getWorkbookName();
        EvaluationWorkbook.ExternalName externalName = this._workbook.getExternalName(nameXPtg.getSheetRefIndex(), nameXPtg.getNameIndex());
        try {
            WorkbookEvaluator otherWorkbookEvaluator = this._bookEvaluator.getOtherWorkbookEvaluator(workbookName);
            EvaluationName name = otherWorkbookEvaluator.getName(externalName.getName(), externalName.getIx() - 1);
            if (name != null && name.hasFormula()) {
                if (name.getNameDefinition().length > 1) {
                    throw new RuntimeException("Complex name formulas not supported yet");
                }
                Ptg ptg = name.getNameDefinition()[0];
                if (ptg instanceof Ref3DPtg) {
                    Ref3DPtg ref3DPtg = (Ref3DPtg) ptg;
                    return new LazyRefEval(ref3DPtg.getRow(), ref3DPtg.getColumn(), createExternSheetRefEvaluator(workbookName, otherWorkbookEvaluator.getSheetName(otherWorkbookEvaluator.getSheetIndexByExternIndex(ref3DPtg.getExternSheetIndex()))));
                }
                if (ptg instanceof Area3DPtg) {
                    Area3DPtg area3DPtg = (Area3DPtg) ptg;
                    return new LazyAreaEval(area3DPtg.getFirstRow(), area3DPtg.getFirstColumn(), area3DPtg.getLastRow(), area3DPtg.getLastColumn(), createExternSheetRefEvaluator(workbookName, otherWorkbookEvaluator.getSheetName(otherWorkbookEvaluator.getSheetIndexByExternIndex(area3DPtg.getExternSheetIndex()))));
                }
            }
            return ErrorEval.REF_INVALID;
        } catch (CollaboratingWorkbooksEnvironment.WorkbookNotFoundException unused) {
            return ErrorEval.REF_INVALID;
        }
    }

    public ValueEval getRef3DEval(int i10, int i11, int i12) {
        return new LazyRefEval(i10, i11, createExternSheetRefEvaluator(i12));
    }

    public ValueEval getRefEval(int i10, int i11) {
        return new LazyRefEval(i10, i11, getRefEvaluatorForCurrentSheet());
    }

    public SheetRefEvaluator getRefEvaluatorForCurrentSheet() {
        return new SheetRefEvaluator(this._bookEvaluator, this._tracker, this._sheetIndex);
    }

    public int getRowIndex() {
        return this._rowIndex;
    }

    public EvaluationWorkbook getWorkbook() {
        return this._workbook;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public SheetRefEvaluator createExternSheetRefEvaluator(int i10) {
        WorkbookEvaluator workbookEvaluator;
        int iConvertFromExternSheetIndex;
        EvaluationWorkbook.ExternalSheet externalSheet = this._workbook.getExternalSheet(i10);
        if (externalSheet == null) {
            iConvertFromExternSheetIndex = this._workbook.convertFromExternSheetIndex(i10);
            workbookEvaluator = this._bookEvaluator;
        } else {
            String workbookName = externalSheet.getWorkbookName();
            try {
                WorkbookEvaluator otherWorkbookEvaluator = this._bookEvaluator.getOtherWorkbookEvaluator(workbookName);
                int sheetIndex = otherWorkbookEvaluator.getSheetIndex(externalSheet.getSheetName());
                if (sheetIndex < 0) {
                    throw new RuntimeException("Invalid sheet name '" + externalSheet.getSheetName() + "' in bool '" + workbookName + "'.");
                }
                workbookEvaluator = otherWorkbookEvaluator;
                iConvertFromExternSheetIndex = sheetIndex;
            } catch (CollaboratingWorkbooksEnvironment.WorkbookNotFoundException e) {
                throw new RuntimeException(e.getMessage(), e);
            }
        }
        return new SheetRefEvaluator(workbookEvaluator, this._tracker, iConvertFromExternSheetIndex);
    }

    private SheetRefEvaluator createExternSheetRefEvaluator(String str, String str2) {
        WorkbookEvaluator otherWorkbookEvaluator;
        if (str == null) {
            otherWorkbookEvaluator = this._bookEvaluator;
        } else if (str2 != null) {
            try {
                otherWorkbookEvaluator = this._bookEvaluator.getOtherWorkbookEvaluator(str);
            } catch (CollaboratingWorkbooksEnvironment.WorkbookNotFoundException unused) {
                return null;
            }
        } else {
            throw new IllegalArgumentException("sheetName must not be null if workbookName is provided");
        }
        int sheetIndex = str2 == null ? this._sheetIndex : otherWorkbookEvaluator.getSheetIndex(str2);
        if (sheetIndex < 0) {
            return null;
        }
        return new SheetRefEvaluator(otherWorkbookEvaluator, this._tracker, sheetIndex);
    }
}
