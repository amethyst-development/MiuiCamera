package org.apache.poi.hwpf.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.poi.hwpf.model.types.FSPAAbstractType;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class FSPATable {
    private final Map<Integer, GenericPropertyNode> _byStart = new LinkedHashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FSPATable(byte[] bArr, FileInformationBlock fileInformationBlock, FSPADocumentPart fSPADocumentPart) {
        PlexOfCps plexOfCps = new PlexOfCps(bArr, fileInformationBlock.getFSPAPlcfOffset(fSPADocumentPart), fileInformationBlock.getFSPAPlcfLength(fSPADocumentPart), FSPAAbstractType.getSize());
        for (int i10 = 0; i10 < plexOfCps.length(); i10++) {
            GenericPropertyNode property = plexOfCps.getProperty(i10);
            this._byStart.put(Integer.valueOf(property.getStart()), property);
        }
    }

    public FSPA getFspaFromCp(int i10) {
        GenericPropertyNode genericPropertyNode = this._byStart.get(Integer.valueOf(i10));
        if (genericPropertyNode == null) {
            return null;
        }
        return new FSPA(genericPropertyNode.getBytes(), 0);
    }

    public FSPA[] getShapes() {
        ArrayList arrayList = new ArrayList(this._byStart.size());
        Iterator<GenericPropertyNode> it = this._byStart.values().iterator();
        while (it.hasNext()) {
            arrayList.add(new FSPA(it.next().getBytes(), 0));
        }
        return (FSPA[]) arrayList.toArray(new FSPA[arrayList.size()]);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[FPSA PLC size=");
        stringBuffer.append(this._byStart.size());
        stringBuffer.append("]\n");
        Iterator<Map.Entry<Integer, GenericPropertyNode>> it = this._byStart.entrySet().iterator();
        while (it.hasNext()) {
            Integer key = it.next().getKey();
            stringBuffer.append("  ");
            stringBuffer.append(key.toString());
            stringBuffer.append(" => \t");
            try {
                stringBuffer.append(getFspaFromCp(key.intValue()).toString());
            } catch (Exception e) {
                stringBuffer.append(e.getMessage());
            }
            stringBuffer.append("\n");
        }
        stringBuffer.append("[/FSPA PLC]");
        return stringBuffer.toString();
    }

    @Deprecated
    public FSPATable(byte[] bArr, int i10, int i11, List<TextPiece> list) {
        if (i10 == 0) {
            return;
        }
        PlexOfCps plexOfCps = new PlexOfCps(bArr, i10, i11, FSPA.FSPA_SIZE);
        for (int i12 = 0; i12 < plexOfCps.length(); i12++) {
            GenericPropertyNode property = plexOfCps.getProperty(i12);
            this._byStart.put(Integer.valueOf(property.getStart()), property);
        }
    }
}
