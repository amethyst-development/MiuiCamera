package org.apache.poi.hwpf.model;

import A3.H2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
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
public class CHPBinTable {
    private static final POILogger logger = POILogFactory.getLogger(CHPBinTable.class);
    protected ArrayList<CHPX> _textRuns;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CHPBinTable() {
        this._textRuns = new ArrayList<>();
    }

    private static int binarySearch(List<CHPX> list, int i10) {
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            int start = list.get(i12).getStart();
            if (start < i10) {
                i11 = i12 + 1;
            } else {
                if (start <= i10) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public void adjustForDelete(int i10, int i11, int i12) {
        int size = this._textRuns.size();
        int i13 = i11 + i12;
        CHPX chpx = this._textRuns.get(i10);
        int i14 = i10;
        while (chpx.getEnd() < i13) {
            i14++;
            chpx = this._textRuns.get(i14);
        }
        if (i10 == i14) {
            CHPX chpx2 = this._textRuns.get(i14);
            chpx2.setEnd((chpx2.getEnd() - i13) + i11);
        } else {
            this._textRuns.get(i10).setEnd(i11);
            while (true) {
                i10++;
                if (i10 >= i14) {
                    break;
                }
                CHPX chpx3 = this._textRuns.get(i10);
                chpx3.setStart(i11);
                chpx3.setEnd(i11);
            }
            CHPX chpx4 = this._textRuns.get(i14);
            chpx4.setEnd((chpx4.getEnd() - i13) + i11);
        }
        while (true) {
            i14++;
            if (i14 >= size) {
                return;
            }
            CHPX chpx5 = this._textRuns.get(i14);
            chpx5.setStart(chpx5.getStart() - i12);
            chpx5.setEnd(chpx5.getEnd() - i12);
        }
    }

    public void adjustForInsert(int i10, int i11) {
        int size = this._textRuns.size();
        CHPX chpx = this._textRuns.get(i10);
        chpx.setEnd(chpx.getEnd() + i11);
        while (true) {
            i10++;
            if (i10 >= size) {
                return;
            }
            CHPX chpx2 = this._textRuns.get(i10);
            chpx2.setStart(chpx2.getStart() + i11);
            chpx2.setEnd(chpx2.getEnd() + i11);
        }
    }

    public List<CHPX> getTextRuns() {
        return this._textRuns;
    }

    public void insert(int i10, int i11, SprmBuffer sprmBuffer) {
        CHPX chpx = new CHPX(0, 0, sprmBuffer);
        chpx.setStart(i11);
        chpx.setEnd(i11);
        if (i10 == this._textRuns.size()) {
            this._textRuns.add(chpx);
            return;
        }
        CHPX chpx2 = this._textRuns.get(i10);
        if (chpx2.getStart() >= i11) {
            this._textRuns.add(i10, chpx);
            return;
        }
        CHPX chpx3 = new CHPX(0, 0, chpx2.getSprmBuf());
        chpx3.setStart(i11);
        chpx3.setEnd(chpx2.getEnd());
        chpx2.setEnd(i11);
        this._textRuns.add(i10 + 1, chpx);
        this._textRuns.add(i10 + 2, chpx3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        r18._textRuns.add(new org.apache.poi.hwpf.model.CHPX(r5.getStart(), r5.getEnd(), (org.apache.poi.hwpf.sprm.SprmBuffer) r6.clone()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0018, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x020e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void rebuild(ComplexFileTable complexFileTable) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (complexFileTable != null) {
            SprmBuffer[] grpprls = complexFileTable.getGrpprls();
            Iterator<TextPiece> it = complexFileTable.getTextPieceTable().getTextPieces().iterator();
            while (it.hasNext()) {
                TextPiece next = it.next();
                PropertyModifier prm = next.getPieceDescriptor().getPrm();
                if (prm.isComplex()) {
                    short igrpprl = prm.getIgrpprl();
                    if (igrpprl < 0 || igrpprl >= grpprls.length) {
                        logger.log(5, next + "'s PRM references to unknown grpprl");
                    } else {
                        SprmBuffer sprmBuffer = grpprls[igrpprl];
                        SprmIterator it2 = sprmBuffer.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            if (it2.next().getType() == 2) {
                                try {
                                    break;
                                } catch (CloneNotSupportedException e) {
                                    throw new Error(e);
                                }
                            }
                        }
                    }
                }
            }
            logger.log(1, "Merged with CHPX from complex file table in ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), " ms (", Integer.valueOf(this._textRuns.size()), " elements in total)");
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        ArrayList arrayList = new ArrayList(this._textRuns);
        Collections.sort(arrayList, PropertyNode.StartComparator.instance);
        logger.log(1, "CHPX sorted by start position in ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), " ms");
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        final IdentityHashMap identityHashMap = new IdentityHashMap();
        Iterator<CHPX> it3 = this._textRuns.iterator();
        int i10 = 0;
        while (it3.hasNext()) {
            identityHashMap.put(it3.next(), Integer.valueOf(i10));
            i10++;
        }
        Comparator<CHPX> comparator = new Comparator<CHPX>() { // from class: org.apache.poi.hwpf.model.CHPBinTable.1
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
            @Override // java.util.Comparator
            public int compare(CHPX chpx, CHPX chpx2) {
                return ((Integer) identityHashMap.get(chpx)).compareTo((Integer) identityHashMap.get(chpx2));
            }
        };
        logger.log(1, "CHPX's order map created in ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2), " ms");
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        HashSet hashSet = new HashSet();
        for (CHPX chpx : this._textRuns) {
            hashSet.add(Integer.valueOf(chpx.getStart()));
            hashSet.add(Integer.valueOf(chpx.getEnd()));
        }
        hashSet.remove(0);
        ArrayList<Integer> arrayList2 = new ArrayList(hashSet);
        Collections.sort(arrayList2);
        logger.log(1, "Texts CHPX boundaries collected in ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis3), " ms");
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        LinkedList linkedList = new LinkedList();
        int i11 = 0;
        for (Integer num : arrayList2) {
            int iIntValue = num.intValue();
            int iAbs = Math.abs(binarySearch(arrayList, iIntValue));
            while (iAbs >= arrayList.size()) {
                iAbs--;
            }
            while (iAbs > 0 && ((CHPX) arrayList.get(iAbs)).getStart() >= iIntValue) {
                iAbs--;
            }
            LinkedList linkedList2 = new LinkedList();
            while (iAbs < arrayList.size()) {
                CHPX chpx2 = (CHPX) arrayList.get(iAbs);
                if (iIntValue < chpx2.getStart()) {
                    break;
                }
                if (Math.max(i11, chpx2.getStart()) < Math.min(iIntValue, chpx2.getEnd())) {
                    linkedList2.add(chpx2);
                }
                iAbs++;
            }
            if (linkedList2.size() == 0) {
                logger.log(5, "Text piece [", Integer.valueOf(i11), "; ", num, ") has no CHPX. Creating new one.");
                linkedList.add(new CHPX(i11, iIntValue, new SprmBuffer(0)));
            } else if (linkedList2.size() == 1) {
                CHPX chpx3 = (CHPX) linkedList2.get(0);
                if (chpx3.getStart() == i11 && chpx3.getEnd() == iIntValue) {
                    linkedList.add(chpx3);
                } else {
                    Collections.sort(linkedList2, comparator);
                    SprmBuffer sprmBuffer2 = new SprmBuffer(0);
                    Iterator it4 = linkedList2.iterator();
                    while (it4.hasNext()) {
                        sprmBuffer2.append(((CHPX) it4.next()).getGrpprl(), 0);
                    }
                    linkedList.add(new CHPX(i11, iIntValue, sprmBuffer2));
                }
            }
            i11 = iIntValue;
        }
        this._textRuns = new ArrayList<>(linkedList);
        logger.log(1, "CHPX rebuilded in ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis4), " ms (", Integer.valueOf(this._textRuns.size()), " elements)");
        long jCurrentTimeMillis5 = System.currentTimeMillis();
        Iterator<CHPX> it5 = this._textRuns.iterator();
        CHPX chpx4 = null;
        while (it5.hasNext()) {
            CHPX next2 = it5.next();
            if (chpx4 != null && chpx4.getEnd() == next2.getStart() && Arrays.equals(chpx4.getGrpprl(), next2.getGrpprl())) {
                chpx4.setEnd(next2.getEnd());
                it5.remove();
            } else {
                chpx4 = next2;
            }
        }
        logger.log(1, "CHPX compacted in ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis5), " ms (", Integer.valueOf(this._textRuns.size()), " elements)");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public void writeTo(HWPFFileSystem hWPFFileSystem, int i10, CharIndexTranslator charIndexTranslator) throws IOException {
        writeTo(hWPFFileSystem.getStream("WordDocument"), hWPFFileSystem.getStream("1Table"), i10, charIndexTranslator);
    }

    public CHPBinTable(byte[] bArr, byte[] bArr2, int i10, int i11, int i12, TextPieceTable textPieceTable) {
        this(bArr, bArr2, i10, i11, textPieceTable);
    }

    public CHPBinTable(byte[] bArr, byte[] bArr2, int i10, int i11, CharIndexTranslator charIndexTranslator) {
        this._textRuns = new ArrayList<>();
        long jCurrentTimeMillis = System.currentTimeMillis();
        PlexOfCps plexOfCps = new PlexOfCps(bArr2, i10, i11, 4);
        int length = plexOfCps.length();
        for (int i12 = 0; i12 < length; i12++) {
            for (CHPX chpx : new CHPFormattedDiskPage(bArr, LittleEndian.getInt(plexOfCps.getProperty(i12).getBytes()) * 512, charIndexTranslator).getCHPXs()) {
                if (chpx != null) {
                    this._textRuns.add(chpx);
                }
            }
        }
        POILogger pOILogger = logger;
        pOILogger.log(1, "CHPX FKPs loaded in ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), " ms (", Integer.valueOf(this._textRuns.size()), " elements)");
        if (this._textRuns.isEmpty()) {
            pOILogger.log(5, "CHPX FKPs are empty");
            this._textRuns.add(new CHPX(0, 0, new SprmBuffer(0)));
        }
    }

    public void writeTo(HWPFOutputStream hWPFOutputStream, HWPFOutputStream hWPFOutputStream2, int i10, CharIndexTranslator charIndexTranslator) throws IOException {
        PlexOfCps plexOfCps = new PlexOfCps(4);
        int offset = hWPFOutputStream.getOffset() % 512;
        if (offset != 0) {
            hWPFOutputStream.write(new byte[512 - offset]);
        }
        int offset2 = hWPFOutputStream.getOffset() / 512;
        int byteIndex = charIndexTranslator.getByteIndex(((CHPX) H2.f(1, this._textRuns)).getEnd());
        ArrayList<CHPX> overflow = this._textRuns;
        while (true) {
            int byteIndex2 = charIndexTranslator.getByteIndex(overflow.get(0).getStart());
            CHPFormattedDiskPage cHPFormattedDiskPage = new CHPFormattedDiskPage();
            cHPFormattedDiskPage.fill(overflow);
            hWPFOutputStream.write(cHPFormattedDiskPage.toByteArray(charIndexTranslator));
            overflow = cHPFormattedDiskPage.getOverflow();
            int byteIndex3 = overflow != null ? charIndexTranslator.getByteIndex(overflow.get(0).getStart()) : byteIndex;
            byte[] bArr = new byte[4];
            int i11 = offset2 + 1;
            LittleEndian.putInt(bArr, offset2);
            plexOfCps.addProperty(new GenericPropertyNode(byteIndex2, byteIndex3, bArr));
            if (overflow == null) {
                hWPFOutputStream2.write(plexOfCps.toByteArray());
                return;
            }
            offset2 = i11;
        }
    }
}
