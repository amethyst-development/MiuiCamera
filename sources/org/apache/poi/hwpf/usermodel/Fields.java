package org.apache.poi.hwpf.usermodel;

import java.util.Collection;
import org.apache.poi.hwpf.model.FieldsDocumentPart;

/* JADX INFO: loaded from: classes7.dex */
public interface Fields {
    Field getFieldByStartOffset(FieldsDocumentPart fieldsDocumentPart, int i10);

    Collection<Field> getFields(FieldsDocumentPart fieldsDocumentPart);
}
