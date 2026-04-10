package org.apache.poi.hdf.event;

import org.apache.poi.hdf.model.hdftypes.ChpxNode;
import org.apache.poi.hdf.model.hdftypes.DocumentProperties;
import org.apache.poi.hdf.model.hdftypes.FontTable;
import org.apache.poi.hdf.model.hdftypes.ListTables;
import org.apache.poi.hdf.model.hdftypes.PapxNode;
import org.apache.poi.hdf.model.hdftypes.SepxNode;
import org.apache.poi.hdf.model.hdftypes.StyleSheet;
import org.apache.poi.hdf.model.hdftypes.TextPiece;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public interface HDFLowLevelParsingListener {
    void bodySection(SepxNode sepxNode);

    void characterRun(ChpxNode chpxNode);

    void document(DocumentProperties documentProperties);

    void endSections();

    void fonts(FontTable fontTable);

    void hdrSection(SepxNode sepxNode);

    void lists(ListTables listTables);

    void mainDocument(byte[] bArr);

    void miscellaneous(int i10, int i11, int i12, int i13, int i14);

    void paragraph(PapxNode papxNode);

    void styleSheet(StyleSheet styleSheet);

    void tableStream(byte[] bArr);

    void text(TextPiece textPiece);
}
