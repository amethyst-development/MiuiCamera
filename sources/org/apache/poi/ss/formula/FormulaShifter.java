package org.apache.poi.ss.formula;

import A.C0542c0;
import A.X;
import androidx.concurrent.futures.a;
import org.apache.poi.ss.formula.ptg.Area2DPtgBase;
import org.apache.poi.ss.formula.ptg.Area3DPtg;
import org.apache.poi.ss.formula.ptg.AreaErrPtg;
import org.apache.poi.ss.formula.ptg.AreaPtg;
import org.apache.poi.ss.formula.ptg.AreaPtgBase;
import org.apache.poi.ss.formula.ptg.DeletedArea3DPtg;
import org.apache.poi.ss.formula.ptg.DeletedRef3DPtg;
import org.apache.poi.ss.formula.ptg.Ptg;
import org.apache.poi.ss.formula.ptg.Ref3DPtg;
import org.apache.poi.ss.formula.ptg.RefErrorPtg;
import org.apache.poi.ss.formula.ptg.RefPtg;
import org.apache.poi.ss.formula.ptg.RefPtgBase;

/* JADX INFO: loaded from: classes7.dex */
public final class FormulaShifter {
    private final int _amountToMove;
    private final int _dstSheetIndex;
    private final int _externSheetIndex;
    private final int _firstMovedIndex;
    private final int _lastMovedIndex;
    private final ShiftMode _mode;
    private final int _srcSheetIndex;

    /* JADX INFO: renamed from: org.apache.poi.ss.formula.FormulaShifter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$poi$ss$formula$FormulaShifter$ShiftMode;

        static {
            int[] iArr = new int[ShiftMode.values().length];
            $SwitchMap$org$apache$poi$ss$formula$FormulaShifter$ShiftMode = iArr;
            try {
                iArr[ShiftMode.Row.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$poi$ss$formula$FormulaShifter$ShiftMode[ShiftMode.Sheet.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum ShiftMode {
        Row,
        Sheet
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private FormulaShifter(int i10, int i11, int i12, int i13) {
        if (i13 == 0) {
            throw new IllegalArgumentException("amountToMove must not be zero");
        }
        if (i11 > i12) {
            throw new IllegalArgumentException("firstMovedIndex, lastMovedIndex out of order");
        }
        this._externSheetIndex = i10;
        this._firstMovedIndex = i11;
        this._lastMovedIndex = i12;
        this._amountToMove = i13;
        this._mode = ShiftMode.Row;
        this._dstSheetIndex = -1;
        this._srcSheetIndex = -1;
    }

    private Ptg adjustPtg(Ptg ptg, int i10) {
        int i11 = AnonymousClass1.$SwitchMap$org$apache$poi$ss$formula$FormulaShifter$ShiftMode[this._mode.ordinal()];
        if (i11 == 1) {
            return adjustPtgDueToRowMove(ptg, i10);
        }
        if (i11 == 2) {
            return adjustPtgDueToShiftMove(ptg);
        }
        throw new IllegalStateException("Unsupported shift mode: " + this._mode);
    }

    private Ptg adjustPtgDueToRowMove(Ptg ptg, int i10) {
        if (ptg instanceof RefPtg) {
            if (i10 != this._externSheetIndex) {
                return null;
            }
            return rowMoveRefPtg((RefPtg) ptg);
        }
        if (ptg instanceof Ref3DPtg) {
            Ref3DPtg ref3DPtg = (Ref3DPtg) ptg;
            if (this._externSheetIndex != ref3DPtg.getExternSheetIndex()) {
                return null;
            }
            return rowMoveRefPtg(ref3DPtg);
        }
        if (ptg instanceof Area2DPtgBase) {
            return i10 != this._externSheetIndex ? ptg : rowMoveAreaPtg((Area2DPtgBase) ptg);
        }
        if (!(ptg instanceof Area3DPtg)) {
            return null;
        }
        Area3DPtg area3DPtg = (Area3DPtg) ptg;
        if (this._externSheetIndex != area3DPtg.getExternSheetIndex()) {
            return null;
        }
        return rowMoveAreaPtg(area3DPtg);
    }

    private Ptg adjustPtgDueToShiftMove(Ptg ptg) {
        if (ptg instanceof Ref3DPtg) {
            Ref3DPtg ref3DPtg = (Ref3DPtg) ptg;
            if (ref3DPtg.getExternSheetIndex() == this._srcSheetIndex) {
                ref3DPtg.setExternSheetIndex(this._dstSheetIndex);
                return ref3DPtg;
            }
            if (ref3DPtg.getExternSheetIndex() == this._dstSheetIndex) {
                ref3DPtg.setExternSheetIndex(this._srcSheetIndex);
                return ref3DPtg;
            }
        }
        return null;
    }

    private static Ptg createDeletedRef(Ptg ptg) {
        if (ptg instanceof RefPtg) {
            return new RefErrorPtg();
        }
        if (ptg instanceof Ref3DPtg) {
            return new DeletedRef3DPtg(((Ref3DPtg) ptg).getExternSheetIndex());
        }
        if (ptg instanceof AreaPtg) {
            return new AreaErrPtg();
        }
        if (ptg instanceof Area3DPtg) {
            return new DeletedArea3DPtg(((Area3DPtg) ptg).getExternSheetIndex());
        }
        throw new IllegalArgumentException("Unexpected ref ptg class (" + ptg.getClass().getName() + ")");
    }

    public static FormulaShifter createForRowShift(int i10, int i11, int i12, int i13) {
        return new FormulaShifter(i10, i11, i12, i13);
    }

    public static FormulaShifter createForSheetShift(int i10, int i11) {
        return new FormulaShifter(i10, i11);
    }

    private Ptg rowMoveAreaPtg(AreaPtgBase areaPtgBase) {
        int firstRow = areaPtgBase.getFirstRow();
        int lastRow = areaPtgBase.getLastRow();
        int i10 = this._firstMovedIndex;
        if (i10 <= firstRow && lastRow <= this._lastMovedIndex) {
            areaPtgBase.setFirstRow(firstRow + this._amountToMove);
            areaPtgBase.setLastRow(lastRow + this._amountToMove);
            return areaPtgBase;
        }
        int i11 = this._amountToMove;
        int i12 = i10 + i11;
        int i13 = this._lastMovedIndex;
        int i14 = i13 + i11;
        if (firstRow < i10 && i13 < lastRow) {
            if (i12 < firstRow && firstRow <= i14) {
                areaPtgBase.setFirstRow(i14 + 1);
                return areaPtgBase;
            }
            if (i12 > lastRow || lastRow >= i14) {
                return null;
            }
            areaPtgBase.setLastRow(i12 - 1);
            return areaPtgBase;
        }
        if (i10 <= firstRow && firstRow <= i13) {
            if (i11 < 0) {
                areaPtgBase.setFirstRow(firstRow + i11);
                return areaPtgBase;
            }
            if (i12 > lastRow) {
                return null;
            }
            int i15 = firstRow + i11;
            if (i14 < lastRow) {
                areaPtgBase.setFirstRow(i15);
                return areaPtgBase;
            }
            int i16 = i13 + 1;
            if (i12 > i16) {
                i15 = i16;
            }
            areaPtgBase.setFirstRow(i15);
            areaPtgBase.setLastRow(Math.max(lastRow, i14));
            return areaPtgBase;
        }
        if (i10 <= lastRow && lastRow <= i13) {
            if (i11 > 0) {
                areaPtgBase.setLastRow(lastRow + i11);
                return areaPtgBase;
            }
            if (i14 < firstRow) {
                return null;
            }
            int i17 = lastRow + i11;
            if (i12 > firstRow) {
                areaPtgBase.setLastRow(i17);
                return areaPtgBase;
            }
            int i18 = i10 - 1;
            if (i14 < i18) {
                i17 = i18;
            }
            areaPtgBase.setFirstRow(Math.min(firstRow, i12));
            areaPtgBase.setLastRow(i17);
            return areaPtgBase;
        }
        if (i14 < firstRow || lastRow < i12) {
            return null;
        }
        if (i12 <= firstRow && lastRow <= i14) {
            return createDeletedRef(areaPtgBase);
        }
        if (firstRow <= i12 && i14 <= lastRow) {
            return null;
        }
        if (i12 < firstRow && firstRow <= i14) {
            areaPtgBase.setFirstRow(i14 + 1);
            return areaPtgBase;
        }
        if (i12 < lastRow && lastRow <= i14) {
            areaPtgBase.setLastRow(i12 - 1);
            return areaPtgBase;
        }
        StringBuilder sb2 = new StringBuilder("Situation not covered: (");
        sb2.append(this._firstMovedIndex);
        sb2.append(", ");
        sb2.append(this._lastMovedIndex);
        sb2.append(", ");
        a.h(sb2, this._amountToMove, ", ", firstRow, ", ");
        throw new IllegalStateException(C0542c0.k(sb2, ")", lastRow));
    }

    private Ptg rowMoveRefPtg(RefPtgBase refPtgBase) {
        int row = refPtgBase.getRow();
        int i10 = this._firstMovedIndex;
        if (i10 <= row && row <= this._lastMovedIndex) {
            refPtgBase.setRow(row + this._amountToMove);
            return refPtgBase;
        }
        int i11 = this._amountToMove;
        int i12 = i10 + i11;
        int i13 = this._lastMovedIndex + i11;
        if (i13 < row || row < i12) {
            return null;
        }
        if (i12 <= row && row <= i13) {
            return createDeletedRef(refPtgBase);
        }
        StringBuilder sb2 = new StringBuilder("Situation not covered: (");
        sb2.append(this._firstMovedIndex);
        sb2.append(", ");
        sb2.append(this._lastMovedIndex);
        sb2.append(", ");
        a.h(sb2, this._amountToMove, ", ", row, ", ");
        throw new IllegalStateException(C0542c0.k(sb2, ")", row));
    }

    public boolean adjustFormula(Ptg[] ptgArr, int i10) {
        boolean z4 = false;
        for (int i11 = 0; i11 < ptgArr.length; i11++) {
            Ptg ptgAdjustPtg = adjustPtg(ptgArr[i11], i10);
            if (ptgAdjustPtg != null) {
                ptgArr[i11] = ptgAdjustPtg;
                z4 = true;
            }
        }
        return z4;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        X.l(FormulaShifter.class, stringBuffer, " [");
        stringBuffer.append(this._firstMovedIndex);
        stringBuffer.append(this._lastMovedIndex);
        stringBuffer.append(this._amountToMove);
        return stringBuffer.toString();
    }

    private FormulaShifter(int i10, int i11) {
        this._amountToMove = -1;
        this._lastMovedIndex = -1;
        this._firstMovedIndex = -1;
        this._externSheetIndex = -1;
        this._srcSheetIndex = i10;
        this._dstSheetIndex = i11;
        this._mode = ShiftMode.Sheet;
    }
}
