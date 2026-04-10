package org.apache.poi.hwpf.model;

import Mf.f;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import org.apache.poi.hwpf.model.io.HWPFOutputStream;
import org.apache.poi.hwpf.model.types.LSTFAbstractType;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class ListTables {
    private static POILogger log = POILogFactory.getLogger(ListTables.class);
    private final LinkedHashMap<Integer, ListData> _listMap = new LinkedHashMap<>();
    private PlfLfo _plfLfo;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ListTables() {
    }

    public int addList(ListData listData, LFO lfo, LFOData lFOData) {
        int lsid = listData.getLsid();
        while (this._listMap.get(Integer.valueOf(lsid)) != null) {
            lsid = listData.resetListID();
            lfo.setLsid(lsid);
        }
        this._listMap.put(Integer.valueOf(lsid), listData);
        if (lfo == null && lFOData != null) {
            throw new IllegalArgumentException("LFO and LFOData should be specified both or noone");
        }
        if (lfo != null) {
            this._plfLfo.add(lfo, lFOData);
        }
        return lsid;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ListTables.class != obj.getClass()) {
            return false;
        }
        ListTables listTables = (ListTables) obj;
        LinkedHashMap<Integer, ListData> linkedHashMap = this._listMap;
        if (linkedHashMap == null) {
            if (listTables._listMap != null) {
                return false;
            }
        } else if (!linkedHashMap.equals(listTables._listMap)) {
            return false;
        }
        PlfLfo plfLfo = this._plfLfo;
        if (plfLfo == null) {
            if (listTables._plfLfo != null) {
                return false;
            }
        } else if (!plfLfo.equals(listTables._plfLfo)) {
            return false;
        }
        return true;
    }

    public ListLevel getLevel(int i10, int i11) {
        ListData listData = this._listMap.get(Integer.valueOf(i10));
        if (i11 < listData.numLevels()) {
            return listData.getLevels()[i11];
        }
        POILogger pOILogger = log;
        StringBuilder sbG = f.g(i11, "Requested level ", " which was greater than the maximum defined (");
        sbG.append(listData.numLevels());
        sbG.append(")");
        pOILogger.log(5, sbG.toString());
        return null;
    }

    public LFO getLfo(int i10) throws NoSuchElementException {
        return this._plfLfo.getLfo(i10);
    }

    public LFOData getLfoData(int i10) throws NoSuchElementException {
        return this._plfLfo.getLfoData(i10);
    }

    public ListData getListData(int i10) {
        return this._listMap.get(Integer.valueOf(i10));
    }

    public int getOverrideIndexFromListID(int i10) throws NoSuchElementException {
        return this._plfLfo.getIlfoByLsid(i10);
    }

    public int hashCode() {
        LinkedHashMap<Integer, ListData> linkedHashMap = this._listMap;
        int iHashCode = ((linkedHashMap == null ? 0 : linkedHashMap.hashCode()) + 31) * 31;
        PlfLfo plfLfo = this._plfLfo;
        return iHashCode + (plfLfo != null ? plfLfo.hashCode() : 0);
    }

    public void writeListDataTo(FileInformationBlock fileInformationBlock, HWPFOutputStream hWPFOutputStream) throws IOException {
        int offset = hWPFOutputStream.getOffset();
        fileInformationBlock.setFcPlfLst(offset);
        int size = this._listMap.size();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[2];
        LittleEndian.putShort(bArr, (short) size);
        hWPFOutputStream.write(bArr);
        Iterator<Integer> it = this._listMap.keySet().iterator();
        while (it.hasNext()) {
            ListData listData = this._listMap.get(it.next());
            hWPFOutputStream.write(listData.toByteArray());
            for (ListLevel listLevel : listData.getLevels()) {
                byteArrayOutputStream.write(listLevel.toByteArray());
            }
        }
        fileInformationBlock.setLcbPlfLst(hWPFOutputStream.getOffset() - offset);
        hWPFOutputStream.write(byteArrayOutputStream.toByteArray());
    }

    public void writeListOverridesTo(FileInformationBlock fileInformationBlock, HWPFOutputStream hWPFOutputStream) throws IOException {
        this._plfLfo.writeTo(fileInformationBlock, hWPFOutputStream);
    }

    public ListTables(byte[] bArr, int i10, int i11, int i12) {
        short s9 = LittleEndian.getShort(bArr, i10);
        int size = i10 + 2;
        int size2 = (LSTFAbstractType.getSize() * s9) + size;
        for (int i13 = 0; i13 < s9; i13++) {
            ListData listData = new ListData(bArr, size);
            this._listMap.put(Integer.valueOf(listData.getLsid()), listData);
            size += LSTFAbstractType.getSize();
            int iNumLevels = listData.numLevels();
            for (int i14 = 0; i14 < iNumLevels; i14++) {
                ListLevel listLevel = new ListLevel();
                size2 += listLevel.read(bArr, size2);
                listData.setLevel(i14, listLevel);
            }
        }
        this._plfLfo = new PlfLfo(bArr, i11, i12);
    }
}
