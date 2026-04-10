package org.apache.poi.hdf.event;

import org.apache.poi.hdf.model.hdftypes.CharacterProperties;
import org.apache.poi.hdf.model.hdftypes.DocumentProperties;
import org.apache.poi.hdf.model.hdftypes.ParagraphProperties;
import org.apache.poi.hdf.model.hdftypes.SectionProperties;
import org.apache.poi.hdf.model.hdftypes.TableProperties;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public interface HDFParsingListener {
    void characterRun(CharacterProperties characterProperties, String str, int i10, int i11);

    void document(DocumentProperties documentProperties);

    void footer(int i10, int i11);

    void header(int i10, int i11);

    void listEntry(String str, CharacterProperties characterProperties, ParagraphProperties paragraphProperties, int i10, int i11);

    void paragraph(ParagraphProperties paragraphProperties, int i10, int i11);

    void paragraphInTableRow(ParagraphProperties paragraphProperties, int i10, int i11);

    void section(SectionProperties sectionProperties, int i10, int i11);

    void tableRowEnd(TableProperties tableProperties, int i10, int i11);
}
