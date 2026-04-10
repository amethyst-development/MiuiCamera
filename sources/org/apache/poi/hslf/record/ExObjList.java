package org.apache.poi.hslf.record;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public class ExObjList extends RecordContainer {
    private static long _type = 1033;
    private byte[] _header;
    private ExObjListAtom exObjListAtom;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ExObjList(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[8];
        this._header = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 8);
        this._children = Record.findChildRecords(bArr, i10 + 8, i11 - 8);
        findInterestingChildren();
    }

    private void findInterestingChildren() {
        Record record = this._children[0];
        if (record instanceof ExObjListAtom) {
            this.exObjListAtom = (ExObjListAtom) record;
        } else {
            throw new IllegalStateException("First child record wasn't a ExObjListAtom, was of type " + this._children[0].getRecordType());
        }
    }

    public ExHyperlink get(int i10) {
        int i11 = 0;
        while (true) {
            Record[] recordArr = this._children;
            if (i11 >= recordArr.length) {
                return null;
            }
            Record record = recordArr[i11];
            if (record instanceof ExHyperlink) {
                ExHyperlink exHyperlink = (ExHyperlink) record;
                if (exHyperlink.getExHyperlinkAtom().getNumber() == i10) {
                    return exHyperlink;
                }
            }
            i11++;
        }
    }

    public ExHyperlink[] getExHyperlinks() {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            Record[] recordArr = this._children;
            if (i10 >= recordArr.length) {
                return (ExHyperlink[]) arrayList.toArray(new ExHyperlink[arrayList.size()]);
            }
            Record record = recordArr[i10];
            if (record instanceof ExHyperlink) {
                arrayList.add((ExHyperlink) record);
            }
            i10++;
        }
    }

    public ExObjListAtom getExObjListAtom() {
        return this.exObjListAtom;
    }

    @Override // org.apache.poi.hslf.record.Record
    public long getRecordType() {
        return _type;
    }

    @Override // org.apache.poi.hslf.record.Record
    public void writeOut(OutputStream outputStream) throws IOException {
        byte[] bArr = this._header;
        writeOut(bArr[0], bArr[1], _type, this._children, outputStream);
    }

    public ExObjList() {
        byte[] bArr = new byte[8];
        this._header = bArr;
        this._children = new Record[1];
        bArr[0] = 15;
        LittleEndian.putShort(bArr, 2, (short) _type);
        this._children[0] = new ExObjListAtom();
        findInterestingChildren();
    }
}
