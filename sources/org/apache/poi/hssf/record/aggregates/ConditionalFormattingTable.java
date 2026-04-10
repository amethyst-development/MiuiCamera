package org.apache.poi.hssf.record.aggregates;

import Mf.f;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.hssf.model.RecordStream;
import org.apache.poi.hssf.record.CFHeaderRecord;
import org.apache.poi.hssf.record.aggregates.RecordAggregate;
import org.apache.poi.ss.formula.FormulaShifter;

/* JADX INFO: loaded from: classes7.dex */
public final class ConditionalFormattingTable extends RecordAggregate {
    private final List _cfHeaders;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ConditionalFormattingTable() {
        this._cfHeaders = new ArrayList();
    }

    private void checkIndex(int i10) {
        if (i10 < 0 || i10 >= this._cfHeaders.size()) {
            StringBuilder sbG = f.g(i10, "Specified CF index ", " is outside the allowable range (0..");
            sbG.append(this._cfHeaders.size() - 1);
            sbG.append(")");
            throw new IllegalArgumentException(sbG.toString());
        }
    }

    public int add(CFRecordsAggregate cFRecordsAggregate) {
        this._cfHeaders.add(cFRecordsAggregate);
        return this._cfHeaders.size() - 1;
    }

    public CFRecordsAggregate get(int i10) {
        checkIndex(i10);
        return (CFRecordsAggregate) this._cfHeaders.get(i10);
    }

    public void remove(int i10) {
        checkIndex(i10);
        this._cfHeaders.remove(i10);
    }

    public int size() {
        return this._cfHeaders.size();
    }

    public void updateFormulasAfterCellShift(FormulaShifter formulaShifter, int i10) {
        int i11 = 0;
        while (i11 < this._cfHeaders.size()) {
            if (!((CFRecordsAggregate) this._cfHeaders.get(i11)).updateFormulasAfterCellShift(formulaShifter, i10)) {
                this._cfHeaders.remove(i11);
                i11--;
            }
            i11++;
        }
    }

    @Override // org.apache.poi.hssf.record.aggregates.RecordAggregate
    public void visitContainedRecords(RecordAggregate.RecordVisitor recordVisitor) {
        for (int i10 = 0; i10 < this._cfHeaders.size(); i10++) {
            ((CFRecordsAggregate) this._cfHeaders.get(i10)).visitContainedRecords(recordVisitor);
        }
    }

    public ConditionalFormattingTable(RecordStream recordStream) {
        ArrayList arrayList = new ArrayList();
        while (recordStream.peekNextClass() == CFHeaderRecord.class) {
            arrayList.add(CFRecordsAggregate.createCFAggregate(recordStream));
        }
        this._cfHeaders = arrayList;
    }
}
