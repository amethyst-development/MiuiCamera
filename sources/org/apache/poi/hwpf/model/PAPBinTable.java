package org.apache.poi.hwpf.model;

import A3.H2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.apache.poi.hwpf.model.PropertyNode;
import org.apache.poi.hwpf.model.io.HWPFFileSystem;
import org.apache.poi.hwpf.model.io.HWPFOutputStream;
import org.apache.poi.hwpf.sprm.SprmBuffer;
import org.apache.poi.hwpf.sprm.SprmIterator;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public class PAPBinTable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final POILogger logger = POILogFactory.getLogger(PAPBinTable.class);
    protected ArrayList<PAPX> _paragraphs;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PAPBinTable() {
        this._paragraphs = new ArrayList<>();
    }

    public void adjustForDelete(int i10, int i11, int i12) {
        int size = this._paragraphs.size();
        int i13 = i11 + i12;
        PAPX papx = this._paragraphs.get(i10);
        int i14 = i10;
        while (papx.getEnd() < i13) {
            i14++;
            papx = this._paragraphs.get(i14);
        }
        if (i10 == i14) {
            PAPX papx2 = this._paragraphs.get(i14);
            papx2.setEnd((papx2.getEnd() - i13) + i11);
        } else {
            this._paragraphs.get(i10).setEnd(i11);
            while (true) {
                i10++;
                if (i10 >= i14) {
                    break;
                }
                PAPX papx3 = this._paragraphs.get(i10);
                papx3.setStart(i11);
                papx3.setEnd(i11);
            }
            PAPX papx4 = this._paragraphs.get(i14);
            papx4.setEnd((papx4.getEnd() - i13) + i11);
        }
        while (true) {
            i14++;
            if (i14 >= size) {
                return;
            }
            PAPX papx5 = this._paragraphs.get(i14);
            papx5.setStart(papx5.getStart() - i12);
            papx5.setEnd(papx5.getEnd() - i12);
        }
    }

    public void adjustForInsert(int i10, int i11) {
        int size = this._paragraphs.size();
        PAPX papx = this._paragraphs.get(i10);
        papx.setEnd(papx.getEnd() + i11);
        while (true) {
            i10++;
            if (i10 >= size) {
                return;
            }
            PAPX papx2 = this._paragraphs.get(i10);
            papx2.setStart(papx2.getStart() + i11);
            papx2.setEnd(papx2.getEnd() + i11);
        }
    }

    public ArrayList<PAPX> getParagraphs() {
        return this._paragraphs;
    }

    public void insert(int i10, int i11, SprmBuffer sprmBuffer) {
        SprmBuffer sprmBuffer2;
        PAPX papx = new PAPX(0, 0, sprmBuffer);
        papx.setStart(i11);
        papx.setEnd(i11);
        if (i10 == this._paragraphs.size()) {
            this._paragraphs.add(papx);
            return;
        }
        PAPX papx2 = this._paragraphs.get(i10);
        if (papx2 == null || papx2.getStart() >= i11) {
            this._paragraphs.add(i10, papx);
            return;
        }
        try {
            sprmBuffer2 = (SprmBuffer) papx2.getSprmBuf().clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            sprmBuffer2 = null;
        }
        PAPX papx3 = new PAPX(0, 0, sprmBuffer2);
        papx3.setStart(i11);
        papx3.setEnd(papx2.getEnd());
        papx2.setEnd(i11);
        this._paragraphs.add(i10 + 1, papx);
        this._paragraphs.add(i10 + 2, papx3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void rebuild(StringBuilder sb2, ComplexFileTable complexFileTable) {
        rebuild(sb2, complexFileTable, this._paragraphs);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public void writeTo(HWPFFileSystem hWPFFileSystem, CharIndexTranslator charIndexTranslator) throws IOException {
        writeTo(hWPFFileSystem.getStream("WordDocument"), hWPFFileSystem.getStream("1Table"), charIndexTranslator);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void rebuild(StringBuilder sb2, ComplexFileTable complexFileTable, List<PAPX> list) {
        boolean z4;
        char c6;
        long jCurrentTimeMillis = System.currentTimeMillis();
        char c10 = 2;
        if (complexFileTable != null) {
            SprmBuffer[] grpprls = complexFileTable.getGrpprls();
            for (TextPiece textPiece : complexFileTable.getTextPieceTable().getTextPieces()) {
                PropertyModifier prm = textPiece.getPieceDescriptor().getPrm();
                if (prm.isComplex()) {
                    short igrpprl = prm.getIgrpprl();
                    if (igrpprl >= 0 && igrpprl < grpprls.length) {
                        SprmBuffer sprmBuffer = grpprls[igrpprl];
                        SprmIterator it = sprmBuffer.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (it.next().getType() == 1) {
                                SprmBuffer sprmBuffer2 = new SprmBuffer(2);
                                sprmBuffer2.append(sprmBuffer.toByteArray());
                                list.add(new PAPX(textPiece.getStart(), textPiece.getEnd(), sprmBuffer2));
                                break;
                            }
                        }
                    } else {
                        logger.log(5, textPiece + "'s PRM references to unknown grpprl");
                    }
                }
            }
            logger.log(1, "Merged (?) with PAPX from complex file table in ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), " ms (", Integer.valueOf(list.size()), " elements in total)");
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, PropertyNode.EndComparator.instance);
        logger.log(1, "PAPX sorted by end position in ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), " ms");
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        final IdentityHashMap identityHashMap = new IdentityHashMap();
        Iterator<PAPX> it2 = list.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            identityHashMap.put(it2.next(), Integer.valueOf(i10));
            i10++;
        }
        Comparator<PAPX> comparator = new Comparator<PAPX>() { // from class: org.apache.poi.hwpf.model.PAPBinTable.1
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
            @Override // java.util.Comparator
            public int compare(PAPX papx, PAPX papx2) {
                return ((Integer) identityHashMap.get(papx)).compareTo((Integer) identityHashMap.get(papx2));
            }
        };
        logger.log(1, "PAPX's order map created in ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2), " ms");
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        LinkedList linkedList = new LinkedList();
        int i11 = 0;
        int i12 = 0;
        int size = 0;
        while (i11 < sb2.length()) {
            char cCharAt = sb2.charAt(i11);
            if (cCharAt == '\r' || cCharAt == 7 || cCharAt == '\f') {
                int i13 = i11 + 1;
                LinkedList<PAPX> linkedList2 = new LinkedList();
                int i14 = size;
                while (true) {
                    if (i14 >= arrayList.size()) {
                        z4 = false;
                        break;
                    }
                    PAPX papx = (PAPX) arrayList.get(i14);
                    if (papx.getEnd() - 1 > i11) {
                        z4 = true;
                        size = i14;
                        break;
                    } else {
                        linkedList2.add(papx);
                        i14++;
                    }
                }
                if (!z4) {
                    size = arrayList.size() - 1;
                }
                if (linkedList2.size() == 0) {
                    logger.log(5, "Paragraph [", Integer.valueOf(i12), "; ", Integer.valueOf(i13), ") has no PAPX. Creating new one.");
                    linkedList.add(new PAPX(i12, i13, new SprmBuffer(2)));
                } else {
                    if (linkedList2.size() == 1) {
                        PAPX papx2 = (PAPX) linkedList2.get(0);
                        if (papx2.getStart() == i12 && papx2.getEnd() == i13) {
                            linkedList.add(papx2);
                        }
                    }
                    Collections.sort(linkedList2, comparator);
                    SprmBuffer sprmBuffer3 = null;
                    for (PAPX papx3 : linkedList2) {
                        if (papx3.getGrpprl() != null && papx3.getGrpprl().length != 0) {
                            if (sprmBuffer3 == null) {
                                try {
                                    sprmBuffer3 = (SprmBuffer) papx3.getSprmBuf().clone();
                                } catch (CloneNotSupportedException e) {
                                    throw new Error(e);
                                }
                            } else {
                                sprmBuffer3.append(papx3.getGrpprl(), 2);
                            }
                        }
                    }
                    c6 = 2;
                    linkedList.add(new PAPX(i12, i13, sprmBuffer3));
                    i12 = i13;
                }
                c6 = 2;
                i12 = i13;
            } else {
                c6 = c10;
            }
            i11++;
            c10 = c6;
        }
        list.clear();
        list.addAll(linkedList);
        logger.log(1, "PAPX rebuilded from document text in ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis3), " ms (", Integer.valueOf(list.size()), " elements)");
        System.currentTimeMillis();
    }

    public PAPBinTable(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, int i11, int i12, TextPieceTable textPieceTable) {
        this(bArr, bArr2, bArr3, i10, i11, textPieceTable);
    }

    public PAPBinTable(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, int i11, CharIndexTranslator charIndexTranslator) {
        this._paragraphs = new ArrayList<>();
        long jCurrentTimeMillis = System.currentTimeMillis();
        PlexOfCps plexOfCps = new PlexOfCps(bArr2, i10, i11, 4);
        int length = plexOfCps.length();
        for (int i12 = 0; i12 < length; i12++) {
            for (PAPX papx : new PAPFormattedDiskPage(bArr, bArr3, LittleEndian.getInt(plexOfCps.getProperty(i12).getBytes()) * 512, charIndexTranslator).getPAPXs()) {
                if (papx != null) {
                    this._paragraphs.add(papx);
                }
            }
        }
        POILogger pOILogger = logger;
        pOILogger.log(1, "PAPX tables loaded in ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), " ms (", Integer.valueOf(this._paragraphs.size()), " elements)");
        if (this._paragraphs.isEmpty()) {
            pOILogger.log(5, "PAPX FKPs are empty");
            this._paragraphs.add(new PAPX(0, 0, new SprmBuffer(2)));
        }
    }

    public void writeTo(HWPFOutputStream hWPFOutputStream, HWPFOutputStream hWPFOutputStream2, CharIndexTranslator charIndexTranslator) throws IOException {
        PlexOfCps plexOfCps = new PlexOfCps(4);
        int offset = hWPFOutputStream.getOffset() % 512;
        if (offset != 0) {
            hWPFOutputStream.write(new byte[512 - offset]);
        }
        int offset2 = hWPFOutputStream.getOffset() / 512;
        int byteIndex = charIndexTranslator.getByteIndex(((PAPX) H2.f(1, this._paragraphs)).getEnd());
        ArrayList<PAPX> overflow = this._paragraphs;
        while (true) {
            int byteIndex2 = charIndexTranslator.getByteIndex(overflow.get(0).getStart());
            PAPFormattedDiskPage pAPFormattedDiskPage = new PAPFormattedDiskPage();
            pAPFormattedDiskPage.fill(overflow);
            hWPFOutputStream.write(pAPFormattedDiskPage.toByteArray(hWPFOutputStream2, charIndexTranslator));
            overflow = pAPFormattedDiskPage.getOverflow();
            int byteIndex3 = overflow != null ? charIndexTranslator.getByteIndex(overflow.get(0).getStart()) : byteIndex;
            byte[] bArr = new byte[4];
            int i10 = offset2 + 1;
            LittleEndian.putInt(bArr, offset2);
            plexOfCps.addProperty(new GenericPropertyNode(byteIndex2, byteIndex3, bArr));
            if (overflow == null) {
                hWPFOutputStream2.write(plexOfCps.toByteArray());
                return;
            }
            offset2 = i10;
        }
    }
}
