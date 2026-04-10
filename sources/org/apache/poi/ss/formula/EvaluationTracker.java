package org.apache.poi.ss.formula;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.poi.ss.formula.eval.BlankEval;
import org.apache.poi.ss.formula.eval.ErrorEval;
import org.apache.poi.ss.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes7.dex */
final class EvaluationTracker {
    private final EvaluationCache _cache;
    private final List<CellEvaluationFrame> _evaluationFrames = new ArrayList();
    private final Set<FormulaCellCacheEntry> _currentlyEvaluatingCells = new HashSet();

    public EvaluationTracker(EvaluationCache evaluationCache) {
        this._cache = evaluationCache;
    }

    public void acceptFormulaDependency(CellCacheEntry cellCacheEntry) {
        int size = this._evaluationFrames.size() - 1;
        if (size < 0) {
            return;
        }
        this._evaluationFrames.get(size).addSensitiveInputCell(cellCacheEntry);
    }

    public void acceptPlainValueDependency(int i10, int i11, int i12, int i13, ValueEval valueEval) {
        int size = this._evaluationFrames.size() - 1;
        if (size < 0) {
            return;
        }
        CellEvaluationFrame cellEvaluationFrame = this._evaluationFrames.get(size);
        if (valueEval == BlankEval.instance) {
            cellEvaluationFrame.addUsedBlankCell(i10, i11, i12, i13);
        } else {
            cellEvaluationFrame.addSensitiveInputCell(this._cache.getPlainValueEntry(i10, i11, i12, i13, valueEval));
        }
    }

    public void endEvaluate(CellCacheEntry cellCacheEntry) {
        int size = this._evaluationFrames.size();
        if (size < 1) {
            throw new IllegalStateException("Call to endEvaluate without matching call to startEvaluate");
        }
        int i10 = size - 1;
        if (cellCacheEntry != this._evaluationFrames.get(i10).getCCE()) {
            throw new IllegalStateException("Wrong cell specified. ");
        }
        this._evaluationFrames.remove(i10);
        this._currentlyEvaluatingCells.remove(cellCacheEntry);
    }

    public boolean startEvaluate(FormulaCellCacheEntry formulaCellCacheEntry) {
        if (formulaCellCacheEntry == null) {
            throw new IllegalArgumentException("cellLoc must not be null");
        }
        if (this._currentlyEvaluatingCells.contains(formulaCellCacheEntry)) {
            return false;
        }
        this._currentlyEvaluatingCells.add(formulaCellCacheEntry);
        this._evaluationFrames.add(new CellEvaluationFrame(formulaCellCacheEntry));
        return true;
    }

    public void updateCacheResult(ValueEval valueEval) {
        int size = this._evaluationFrames.size();
        if (size < 1) {
            throw new IllegalStateException("Call to endEvaluate without matching call to startEvaluate");
        }
        CellEvaluationFrame cellEvaluationFrame = this._evaluationFrames.get(size - 1);
        if (valueEval != ErrorEval.CIRCULAR_REF_ERROR || size <= 1) {
            cellEvaluationFrame.updateFormulaResult(valueEval);
        }
    }
}
