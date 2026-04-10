package org.apache.poi.hssf.model;

import java.util.Iterator;
import java.util.List;
import org.apache.poi.ddf.EscherOptRecord;
import org.apache.poi.ddf.EscherProperties;
import org.apache.poi.ddf.EscherProperty;
import org.apache.poi.ddf.EscherSimpleProperty;
import org.apache.poi.hssf.record.CommonObjectDataSubRecord;
import org.apache.poi.hssf.record.NoteRecord;
import org.apache.poi.hssf.record.NoteStructureSubRecord;
import org.apache.poi.hssf.record.ObjRecord;
import org.apache.poi.hssf.record.SubRecord;
import org.apache.poi.hssf.usermodel.HSSFComment;
import org.apache.poi.hssf.usermodel.HSSFShape;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class CommentShape extends TextboxShape {
    private NoteRecord _note;

    public CommentShape(HSSFComment hSSFComment, int i10) {
        super(hSSFComment, i10);
        this._note = createNoteRecord(hSSFComment, i10);
        ObjRecord objRecord = getObjRecord();
        List<SubRecord> subRecords = objRecord.getSubRecords();
        int i11 = 0;
        for (int i12 = 0; i12 < subRecords.size(); i12++) {
            SubRecord subRecord = subRecords.get(i12);
            if (subRecord instanceof CommonObjectDataSubRecord) {
                ((CommonObjectDataSubRecord) subRecord).setAutofill(false);
                i11 = i12;
            }
        }
        objRecord.addSubRecord(i11 + 1, new NoteStructureSubRecord());
    }

    private NoteRecord createNoteRecord(HSSFComment hSSFComment, int i10) {
        NoteRecord noteRecord = new NoteRecord();
        noteRecord.setColumn(hSSFComment.getColumn());
        noteRecord.setRow(hSSFComment.getRow());
        noteRecord.setFlags(hSSFComment.isVisible() ? (short) 2 : (short) 0);
        noteRecord.setShapeId(i10);
        noteRecord.setAuthor(hSSFComment.getAuthor() == null ? "" : hSSFComment.getAuthor());
        return noteRecord;
    }

    @Override // org.apache.poi.hssf.model.AbstractShape
    public int addStandardOptions(HSSFShape hSSFShape, EscherOptRecord escherOptRecord) {
        super.addStandardOptions(hSSFShape, escherOptRecord);
        Iterator<EscherProperty> it = escherOptRecord.getEscherProperties().iterator();
        while (it.hasNext()) {
            short id2 = it.next().getId();
            if (id2 != 387 && id2 != 448 && id2 != 959) {
                switch (id2) {
                }
            }
            it.remove();
        }
        escherOptRecord.addEscherProperty(new EscherSimpleProperty((short) 959, ((HSSFComment) hSSFShape).isVisible() ? 655360 : 655362));
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.SHADOWSTYLE__SHADOWOBSURED, 196611));
        escherOptRecord.addEscherProperty(new EscherSimpleProperty((short) 513, 0));
        escherOptRecord.sortProperties();
        return escherOptRecord.getEscherProperties().size();
    }

    @Override // org.apache.poi.hssf.model.AbstractShape
    public int getCmoObjectId(int i10) {
        return i10;
    }

    public NoteRecord getNoteRecord() {
        return this._note;
    }
}
