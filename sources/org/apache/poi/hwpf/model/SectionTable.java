package org.apache.poi.hwpf.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.poi.hwpf.model.PropertyNode;
import org.apache.poi.hwpf.model.io.HWPFFileSystem;
import org.apache.poi.hwpf.model.io.HWPFOutputStream;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public class SectionTable {
    private static final int SED_SIZE = 12;
    private static final POILogger _logger = POILogFactory.getLogger(SectionTable.class);
    protected ArrayList<SEPX> _sections = new ArrayList<>();
    protected List<TextPiece> _text;
    private TextPieceTable tpt;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SectionTable() {
    }

    public void adjustForInsert(int i10, int i11) {
        int size = this._sections.size();
        SEPX sepx = this._sections.get(i10);
        sepx.setEnd(sepx.getEnd() + i11);
        while (true) {
            i10++;
            if (i10 >= size) {
                return;
            }
            SEPX sepx2 = this._sections.get(i10);
            sepx2.setStart(sepx2.getStart() + i11);
            sepx2.setEnd(sepx2.getEnd() + i11);
        }
    }

    public ArrayList<SEPX> getSections() {
        return this._sections;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public void writeTo(HWPFFileSystem hWPFFileSystem, int i10) throws IOException {
        writeTo(hWPFFileSystem.getStream("WordDocument"), hWPFFileSystem.getStream("1Table"));
    }

    public SectionTable(byte[] bArr, byte[] bArr2, int i10, int i11, int i12, TextPieceTable textPieceTable, int i13) {
        PlexOfCps plexOfCps = new PlexOfCps(bArr2, i10, i11, 12);
        this.tpt = textPieceTable;
        this._text = textPieceTable.getTextPieces();
        int length = plexOfCps.length();
        for (int i14 = 0; i14 < length; i14++) {
            GenericPropertyNode property = plexOfCps.getProperty(i14);
            SectionDescriptor sectionDescriptor = new SectionDescriptor(property.getBytes(), 0);
            int fc2 = sectionDescriptor.getFc();
            int start = property.getStart();
            int end = property.getEnd();
            if (fc2 == -1) {
                this._sections.add(new SEPX(sectionDescriptor, start, end, new byte[0]));
            } else {
                int i15 = LittleEndian.getShort(bArr, fc2);
                byte[] bArr3 = new byte[i15];
                System.arraycopy(bArr, fc2 + 2, bArr3, 0, i15);
                this._sections.add(new SEPX(sectionDescriptor, start, end, bArr3));
            }
        }
        boolean z4 = false;
        boolean z7 = false;
        for (int i16 = 0; i16 < this._sections.size(); i16++) {
            SEPX sepx = this._sections.get(i16);
            if (sepx.getEnd() == i13) {
                z4 = true;
            } else if (sepx.getEnd() == i13 || sepx.getEnd() == i13 - 1) {
                z7 = true;
            }
        }
        if (!z4 && z7) {
            _logger.log(5, "Your document seemed to be mostly unicode, but the section definition was in bytes! Trying anyway, but things may well go wrong!");
            for (int i17 = 0; i17 < this._sections.size(); i17++) {
                SEPX sepx2 = this._sections.get(i17);
                GenericPropertyNode property2 = plexOfCps.getProperty(i17);
                int start2 = property2.getStart();
                int end2 = property2.getEnd();
                sepx2.setStart(start2);
                sepx2.setEnd(end2);
            }
        }
        Collections.sort(this._sections, PropertyNode.StartComparator.instance);
    }

    public void writeTo(HWPFOutputStream hWPFOutputStream, HWPFOutputStream hWPFOutputStream2) throws IOException {
        int offset = hWPFOutputStream.getOffset();
        int size = this._sections.size();
        PlexOfCps plexOfCps = new PlexOfCps(12);
        for (int i10 = 0; i10 < size; i10++) {
            SEPX sepx = this._sections.get(i10);
            byte[] grpprl = sepx.getGrpprl();
            byte[] bArr = new byte[2];
            LittleEndian.putShort(bArr, (short) grpprl.length);
            hWPFOutputStream.write(bArr);
            hWPFOutputStream.write(grpprl);
            SectionDescriptor sectionDescriptor = sepx.getSectionDescriptor();
            sectionDescriptor.setFc(offset);
            plexOfCps.addProperty(new GenericPropertyNode(sepx.getStart(), sepx.getEnd(), sectionDescriptor.toByteArray()));
            offset = hWPFOutputStream.getOffset();
        }
        hWPFOutputStream2.write(plexOfCps.toByteArray());
    }
}
