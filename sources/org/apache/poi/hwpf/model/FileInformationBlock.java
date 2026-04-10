package org.apache.poi.hwpf.model;

import K2.j;
import androidx.concurrent.futures.a;
import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.hwpf.model.io.HWPFOutputStream;
import org.apache.poi.hwpf.model.types.FibBaseAbstractType;
import org.apache.poi.hwpf.model.types.FibRgLw97AbstractType;
import org.apache.poi.hwpf.model.types.FibRgW97AbstractType;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class FileInformationBlock implements Cloneable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final POILogger logger = POILogFactory.getLogger(FileInformationBlock.class);
    private int _cbRgFcLcb;
    private int _cslw;
    private int _csw;
    private int _cswNew;
    private FibBase _fibBase;
    private byte[] _fibRgCswNew;
    private FibRgLw _fibRgLw;
    private FibRgW97 _fibRgW;
    private FIBFieldHandler _fieldHandler;
    private int _nFibNew;

    public FileInformationBlock(byte[] bArr) {
        this._fibBase = new FibBase(bArr, 0);
        int size = FibBaseAbstractType.getSize();
        if (this._fibBase.isFEncrypted()) {
            throw new EncryptedDocumentException("Cannot process encrypted word file");
        }
        this._csw = LittleEndian.getUShort(bArr, size);
        int i10 = size + 2;
        this._fibRgW = new FibRgW97(bArr, i10);
        int size2 = FibRgW97AbstractType.getSize() + i10;
        this._cslw = LittleEndian.getUShort(bArr, size2);
        int i11 = size2 + 2;
        if (this._fibBase.getNFib() < 105) {
            this._fibRgLw = new FibRgLw95(bArr, i11);
            int size3 = FibRgLw97AbstractType.getSize() + i11;
            this._cbRgFcLcb = 74;
            LittleEndian.getUShort(bArr, (74 * 4 * 2) + size3);
            this._cswNew = 0;
            this._nFibNew = -1;
            this._fibRgCswNew = new byte[0];
            return;
        }
        this._fibRgLw = new FibRgLw97(bArr, i11);
        int size4 = FibRgLw97AbstractType.getSize() + i11;
        int uShort = LittleEndian.getUShort(bArr, size4);
        this._cbRgFcLcb = uShort;
        int i12 = (uShort * 8) + size4 + 2;
        int uShort2 = LittleEndian.getUShort(bArr, i12);
        this._cswNew = uShort2;
        int i13 = i12 + 2;
        if (uShort2 != 0) {
            this._nFibNew = LittleEndian.getUShort(bArr, i13);
            int i14 = (this._cswNew - 1) * 2;
            this._fibRgCswNew = new byte[i14];
            LittleEndian.getByteArray(bArr, i12 + 4, i14);
        } else {
            this._nFibNew = -1;
            this._fibRgCswNew = new byte[0];
        }
        assertCbRgFcLcb();
        assertCswNew();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void assertCbRgFcLcb() {
        int nFib = getNFib();
        if (nFib == 193) {
            assertCbRgFcLcb("0x00C1", 93, "0x005D", this._cbRgFcLcb);
            return;
        }
        if (nFib == 217) {
            assertCbRgFcLcb("0x00D9", 108, "0x006C", this._cbRgFcLcb);
            return;
        }
        if (nFib == 257) {
            assertCbRgFcLcb("0x0101", 136, "0x0088", this._cbRgFcLcb);
        } else if (nFib == 268) {
            assertCbRgFcLcb("0x010C", 164, "0x00A4", this._cbRgFcLcb);
        } else {
            if (nFib != 274) {
                return;
            }
            assertCbRgFcLcb("0x0112", 183, "0x00B7", this._cbRgFcLcb);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void assertCswNew() {
        int nFib = getNFib();
        if (nFib == 193) {
            assertCswNew("0x00C1", 0, "0x0000", this._cswNew);
            return;
        }
        if (nFib == 217) {
            assertCswNew("0x00D9", 2, "0x0002", this._cswNew);
            return;
        }
        if (nFib == 257) {
            assertCswNew("0x0101", 2, "0x0002", this._cswNew);
        } else if (nFib == 268) {
            assertCswNew("0x010C", 2, "0x0002", this._cswNew);
        } else {
            if (nFib != 274) {
                return;
            }
            assertCswNew("0x0112", 5, "0x0005", this._cswNew);
        }
    }

    public void clearOffsetsSizes() {
        this._fieldHandler.clearFields();
    }

    public void fillVariableFields(byte[] bArr, byte[] bArr2) {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        hashSet.add(33);
        hashSet.add(31);
        hashSet.add(12);
        hashSet.add(13);
        hashSet.add(6);
        hashSet.add(73);
        hashSet.add(74);
        for (FieldsDocumentPart fieldsDocumentPart : FieldsDocumentPart.values()) {
            hashSet.add(Integer.valueOf(fieldsDocumentPart.getFibFieldsField()));
        }
        hashSet.add(22);
        hashSet.add(23);
        hashSet.add(21);
        for (NoteType noteType : NoteType.values()) {
            hashSet.add(Integer.valueOf(noteType.getFibDescriptorsFieldIndex()));
            hashSet.add(Integer.valueOf(noteType.getFibTextPositionsFieldIndex()));
        }
        hashSet.add(15);
        hashSet.add(51);
        hashSet.add(71);
        hashSet.add(87);
        this._fieldHandler = new FIBFieldHandler(bArr, 154, this._cbRgFcLcb, bArr2, hashSet, true);
    }

    public int getCbMac() {
        return this._fibRgLw.getCbMac();
    }

    public int getFSPAPlcfLength(FSPADocumentPart fSPADocumentPart) {
        return this._fieldHandler.getFieldSize(fSPADocumentPart.getFibFieldsField());
    }

    public int getFSPAPlcfOffset(FSPADocumentPart fSPADocumentPart) {
        return this._fieldHandler.getFieldOffset(fSPADocumentPart.getFibFieldsField());
    }

    public int getFcClx() {
        return this._fieldHandler.getFieldOffset(33);
    }

    public int getFcDggInfo() {
        return this._fieldHandler.getFieldOffset(50);
    }

    public int getFcDop() {
        return this._fieldHandler.getFieldOffset(31);
    }

    @Deprecated
    public int getFcPlcfLst() {
        return this._fieldHandler.getFieldOffset(73);
    }

    public int getFcPlcfbkf() {
        return this._fieldHandler.getFieldOffset(22);
    }

    public int getFcPlcfbkl() {
        return this._fieldHandler.getFieldOffset(23);
    }

    public int getFcPlcfbteChpx() {
        return this._fieldHandler.getFieldOffset(12);
    }

    public int getFcPlcfbtePapx() {
        return this._fieldHandler.getFieldOffset(13);
    }

    @Deprecated
    public int getFcPlcffldAtn() {
        return this._fieldHandler.getFieldOffset(19);
    }

    @Deprecated
    public int getFcPlcffldEdn() {
        return this._fieldHandler.getFieldOffset(48);
    }

    @Deprecated
    public int getFcPlcffldFtn() {
        return this._fieldHandler.getFieldOffset(18);
    }

    @Deprecated
    public int getFcPlcffldHdr() {
        return this._fieldHandler.getFieldOffset(17);
    }

    @Deprecated
    public int getFcPlcffldHdrtxbx() {
        return this._fieldHandler.getFieldOffset(59);
    }

    @Deprecated
    public int getFcPlcffldMom() {
        return this._fieldHandler.getFieldOffset(16);
    }

    @Deprecated
    public int getFcPlcffldTxbx() {
        return this._fieldHandler.getFieldOffset(57);
    }

    public int getFcPlcfsed() {
        return this._fieldHandler.getFieldOffset(6);
    }

    @Deprecated
    public int getFcPlcspaMom() {
        return this._fieldHandler.getFieldOffset(40);
    }

    public int getFcPlfLfo() {
        return this._fieldHandler.getFieldOffset(74);
    }

    public int getFcPlfLst() {
        return this._fieldHandler.getFieldOffset(73);
    }

    public int getFcStshf() {
        return this._fieldHandler.getFieldOffset(1);
    }

    public int getFcSttbSavedBy() {
        return this._fieldHandler.getFieldOffset(71);
    }

    public int getFcSttbfRMark() {
        return this._fieldHandler.getFieldOffset(51);
    }

    public int getFcSttbfbkmk() {
        return this._fieldHandler.getFieldOffset(21);
    }

    public int getFcSttbfffn() {
        return this._fieldHandler.getFieldOffset(15);
    }

    public FibBase getFibBase() {
        return this._fibBase;
    }

    public int getFieldsPlcfLength(FieldsDocumentPart fieldsDocumentPart) {
        return this._fieldHandler.getFieldSize(fieldsDocumentPart.getFibFieldsField());
    }

    public int getFieldsPlcfOffset(FieldsDocumentPart fieldsDocumentPart) {
        return this._fieldHandler.getFieldOffset(fieldsDocumentPart.getFibFieldsField());
    }

    public int getLcbClx() {
        return this._fieldHandler.getFieldSize(33);
    }

    public int getLcbDggInfo() {
        return this._fieldHandler.getFieldSize(50);
    }

    public int getLcbDop() {
        return this._fieldHandler.getFieldSize(31);
    }

    @Deprecated
    public int getLcbPlcfLst() {
        return this._fieldHandler.getFieldSize(73);
    }

    public int getLcbPlcfbkf() {
        return this._fieldHandler.getFieldSize(22);
    }

    public int getLcbPlcfbkl() {
        return this._fieldHandler.getFieldSize(23);
    }

    public int getLcbPlcfbteChpx() {
        return this._fieldHandler.getFieldSize(12);
    }

    public int getLcbPlcfbtePapx() {
        return this._fieldHandler.getFieldSize(13);
    }

    @Deprecated
    public int getLcbPlcffldAtn() {
        return this._fieldHandler.getFieldSize(19);
    }

    @Deprecated
    public int getLcbPlcffldEdn() {
        return this._fieldHandler.getFieldSize(48);
    }

    @Deprecated
    public int getLcbPlcffldFtn() {
        return this._fieldHandler.getFieldSize(18);
    }

    @Deprecated
    public int getLcbPlcffldHdr() {
        return this._fieldHandler.getFieldSize(17);
    }

    @Deprecated
    public int getLcbPlcffldHdrtxbx() {
        return this._fieldHandler.getFieldSize(59);
    }

    @Deprecated
    public int getLcbPlcffldMom() {
        return this._fieldHandler.getFieldSize(16);
    }

    @Deprecated
    public int getLcbPlcffldTxbx() {
        return this._fieldHandler.getFieldSize(57);
    }

    public int getLcbPlcfsed() {
        return this._fieldHandler.getFieldSize(6);
    }

    @Deprecated
    public int getLcbPlcspaMom() {
        return this._fieldHandler.getFieldSize(40);
    }

    public int getLcbPlfLfo() {
        return this._fieldHandler.getFieldSize(74);
    }

    public int getLcbPlfLst() {
        return this._fieldHandler.getFieldSize(73);
    }

    public int getLcbStshf() {
        return this._fieldHandler.getFieldSize(1);
    }

    public int getLcbSttbSavedBy() {
        return this._fieldHandler.getFieldSize(71);
    }

    public int getLcbSttbfRMark() {
        return this._fieldHandler.getFieldSize(51);
    }

    public int getLcbSttbfbkmk() {
        return this._fieldHandler.getFieldSize(21);
    }

    public int getLcbSttbfffn() {
        return this._fieldHandler.getFieldSize(15);
    }

    public int getModifiedHigh() {
        return this._fieldHandler.getFieldSize(74);
    }

    public int getModifiedLow() {
        return this._fieldHandler.getFieldOffset(74);
    }

    public int getNFib() {
        return this._cswNew == 0 ? this._fibBase.getNFib() : this._nFibNew;
    }

    public int getNotesDescriptorsOffset(NoteType noteType) {
        return this._fieldHandler.getFieldOffset(noteType.getFibDescriptorsFieldIndex());
    }

    public int getNotesDescriptorsSize(NoteType noteType) {
        return this._fieldHandler.getFieldSize(noteType.getFibDescriptorsFieldIndex());
    }

    public int getNotesTextPositionsOffset(NoteType noteType) {
        return this._fieldHandler.getFieldOffset(noteType.getFibTextPositionsFieldIndex());
    }

    public int getNotesTextPositionsSize(NoteType noteType) {
        return this._fieldHandler.getFieldSize(noteType.getFibTextPositionsFieldIndex());
    }

    public int getPlcfHddOffset() {
        return this._fieldHandler.getFieldOffset(11);
    }

    public int getPlcfHddSize() {
        return this._fieldHandler.getFieldSize(11);
    }

    public int getSize() {
        return this._fieldHandler.sizeInBytes() + FibRgLw97AbstractType.getSize() + FibRgW97AbstractType.getSize() + FibBaseAbstractType.getSize() + 2 + 2 + 2;
    }

    public int getSubdocumentTextStreamLength(SubdocumentType subdocumentType) {
        if (subdocumentType != null) {
            return this._fibRgLw.getSubdocumentTextStreamLength(subdocumentType);
        }
        throw new IllegalArgumentException("argument 'type' is null");
    }

    public void setCbMac(int i10) {
        this._fibRgLw.setCbMac(i10);
    }

    public void setFSPAPlcfLength(FSPADocumentPart fSPADocumentPart, int i10) {
        this._fieldHandler.setFieldSize(fSPADocumentPart.getFibFieldsField(), i10);
    }

    public void setFSPAPlcfOffset(FSPADocumentPart fSPADocumentPart, int i10) {
        this._fieldHandler.setFieldOffset(fSPADocumentPart.getFibFieldsField(), i10);
    }

    public void setFcClx(int i10) {
        this._fieldHandler.setFieldOffset(33, i10);
    }

    public void setFcDop(int i10) {
        this._fieldHandler.setFieldOffset(31, i10);
    }

    @Deprecated
    public void setFcPlcfLst(int i10) {
        this._fieldHandler.setFieldOffset(73, i10);
    }

    public void setFcPlcfbkf(int i10) {
        this._fieldHandler.setFieldOffset(22, i10);
    }

    public void setFcPlcfbkl(int i10) {
        this._fieldHandler.setFieldOffset(23, i10);
    }

    public void setFcPlcfbteChpx(int i10) {
        this._fieldHandler.setFieldOffset(12, i10);
    }

    public void setFcPlcfbtePapx(int i10) {
        this._fieldHandler.setFieldOffset(13, i10);
    }

    @Deprecated
    public void setFcPlcffldAtn(int i10) {
        this._fieldHandler.setFieldOffset(19, i10);
    }

    @Deprecated
    public void setFcPlcffldEdn(int i10) {
        this._fieldHandler.setFieldOffset(48, i10);
    }

    @Deprecated
    public void setFcPlcffldFtn(int i10) {
        this._fieldHandler.setFieldOffset(18, i10);
    }

    @Deprecated
    public void setFcPlcffldHdr(int i10) {
        this._fieldHandler.setFieldOffset(17, i10);
    }

    @Deprecated
    public void setFcPlcffldHdrtxbx(int i10) {
        this._fieldHandler.setFieldOffset(59, i10);
    }

    @Deprecated
    public void setFcPlcffldMom(int i10) {
        this._fieldHandler.setFieldOffset(16, i10);
    }

    @Deprecated
    public void setFcPlcffldTxbx(int i10) {
        this._fieldHandler.setFieldOffset(57, i10);
    }

    public void setFcPlcfsed(int i10) {
        this._fieldHandler.setFieldOffset(6, i10);
    }

    public void setFcPlfLfo(int i10) {
        this._fieldHandler.setFieldOffset(74, i10);
    }

    public void setFcPlfLst(int i10) {
        this._fieldHandler.setFieldOffset(73, i10);
    }

    public void setFcStshf(int i10) {
        this._fieldHandler.setFieldOffset(1, i10);
    }

    public void setFcSttbSavedBy(int i10) {
        this._fieldHandler.setFieldOffset(71, i10);
    }

    public void setFcSttbfRMark(int i10) {
        this._fieldHandler.setFieldOffset(51, i10);
    }

    public void setFcSttbfbkmk(int i10) {
        this._fieldHandler.setFieldOffset(21, i10);
    }

    public void setFcSttbfffn(int i10) {
        this._fieldHandler.setFieldOffset(15, i10);
    }

    public void setFieldsPlcfLength(FieldsDocumentPart fieldsDocumentPart, int i10) {
        this._fieldHandler.setFieldSize(fieldsDocumentPart.getFibFieldsField(), i10);
    }

    public void setFieldsPlcfOffset(FieldsDocumentPart fieldsDocumentPart, int i10) {
        this._fieldHandler.setFieldOffset(fieldsDocumentPart.getFibFieldsField(), i10);
    }

    public void setLcbClx(int i10) {
        this._fieldHandler.setFieldSize(33, i10);
    }

    public void setLcbDop(int i10) {
        this._fieldHandler.setFieldSize(31, i10);
    }

    @Deprecated
    public void setLcbPlcfLst(int i10) {
        this._fieldHandler.setFieldSize(73, i10);
    }

    public void setLcbPlcfbkf(int i10) {
        this._fieldHandler.setFieldSize(22, i10);
    }

    public void setLcbPlcfbkl(int i10) {
        this._fieldHandler.setFieldSize(23, i10);
    }

    public void setLcbPlcfbteChpx(int i10) {
        this._fieldHandler.setFieldSize(12, i10);
    }

    public void setLcbPlcfbtePapx(int i10) {
        this._fieldHandler.setFieldSize(13, i10);
    }

    @Deprecated
    public void setLcbPlcffldAtn(int i10) {
        this._fieldHandler.setFieldSize(19, i10);
    }

    @Deprecated
    public void setLcbPlcffldEdn(int i10) {
        this._fieldHandler.setFieldSize(48, i10);
    }

    @Deprecated
    public void setLcbPlcffldFtn(int i10) {
        this._fieldHandler.setFieldSize(18, i10);
    }

    @Deprecated
    public void setLcbPlcffldHdr(int i10) {
        this._fieldHandler.setFieldSize(17, i10);
    }

    @Deprecated
    public void setLcbPlcffldHdrtxbx(int i10) {
        this._fieldHandler.setFieldSize(59, i10);
    }

    @Deprecated
    public void setLcbPlcffldMom(int i10) {
        this._fieldHandler.setFieldSize(16, i10);
    }

    @Deprecated
    public void setLcbPlcffldTxbx(int i10) {
        this._fieldHandler.setFieldSize(57, i10);
    }

    public void setLcbPlcfsed(int i10) {
        this._fieldHandler.setFieldSize(6, i10);
    }

    public void setLcbPlfLfo(int i10) {
        this._fieldHandler.setFieldSize(74, i10);
    }

    public void setLcbPlfLst(int i10) {
        this._fieldHandler.setFieldSize(73, i10);
    }

    public void setLcbStshf(int i10) {
        this._fieldHandler.setFieldSize(1, i10);
    }

    public void setLcbSttbSavedBy(int i10) {
        this._fieldHandler.setFieldSize(71, i10);
    }

    public void setLcbSttbfRMark(int i10) {
        this._fieldHandler.setFieldSize(51, i10);
    }

    public void setLcbSttbfbkmk(int i10) {
        this._fieldHandler.setFieldSize(21, i10);
    }

    public void setLcbSttbfffn(int i10) {
        this._fieldHandler.setFieldSize(15, i10);
    }

    public void setModifiedHigh(int i10) {
        this._fieldHandler.setFieldSize(74, i10);
    }

    public void setModifiedLow(int i10) {
        this._fieldHandler.setFieldOffset(74, i10);
    }

    public void setNotesDescriptorsOffset(NoteType noteType, int i10) {
        this._fieldHandler.setFieldOffset(noteType.getFibDescriptorsFieldIndex(), i10);
    }

    public void setNotesDescriptorsSize(NoteType noteType, int i10) {
        this._fieldHandler.setFieldSize(noteType.getFibDescriptorsFieldIndex(), i10);
    }

    public void setNotesTextPositionsOffset(NoteType noteType, int i10) {
        this._fieldHandler.setFieldOffset(noteType.getFibTextPositionsFieldIndex(), i10);
    }

    public void setNotesTextPositionsSize(NoteType noteType, int i10) {
        this._fieldHandler.setFieldSize(noteType.getFibTextPositionsFieldIndex(), i10);
    }

    public void setPlcfHddOffset(int i10) {
        this._fieldHandler.setFieldOffset(11, i10);
    }

    public void setPlcfHddSize(int i10) {
        this._fieldHandler.setFieldSize(11, i10);
    }

    public void setSubdocumentTextStreamLength(SubdocumentType subdocumentType, int i10) {
        if (subdocumentType == null) {
            throw new IllegalArgumentException("argument 'type' is null");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(j.g(i10, "Subdocument length can't be less than 0 (passed value is ", "). If there is no subdocument length must be set to zero."));
        }
        this._fibRgLw.setSubdocumentTextStreamLength(subdocumentType, i10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this._fibBase);
        sb2.append("[FIB2]\n\tSubdocuments info:\n");
        for (SubdocumentType subdocumentType : SubdocumentType.values()) {
            sb2.append("\t\t");
            sb2.append(subdocumentType);
            sb2.append(" has length of ");
            sb2.append(getSubdocumentTextStreamLength(subdocumentType));
            sb2.append(" char(s)\n");
        }
        sb2.append("\tFields PLCF info:\n");
        for (FieldsDocumentPart fieldsDocumentPart : FieldsDocumentPart.values()) {
            sb2.append("\t\t");
            sb2.append(fieldsDocumentPart);
            sb2.append(": PLCF starts at ");
            sb2.append(getFieldsPlcfOffset(fieldsDocumentPart));
            sb2.append(" and have length of ");
            sb2.append(getFieldsPlcfLength(fieldsDocumentPart));
            sb2.append("\n");
        }
        sb2.append("\tNotes PLCF info:\n");
        for (NoteType noteType : NoteType.values()) {
            sb2.append("\t\t");
            sb2.append(noteType);
            sb2.append(": descriptions starts ");
            sb2.append(getNotesDescriptorsOffset(noteType));
            sb2.append(" and have length of ");
            sb2.append(getNotesDescriptorsSize(noteType));
            sb2.append(" bytes\n\t\t");
            sb2.append(noteType);
            sb2.append(": text positions starts ");
            sb2.append(getNotesTextPositionsOffset(noteType));
            sb2.append(" and have length of ");
            sb2.append(getNotesTextPositionsSize(noteType));
            sb2.append(" bytes\n");
        }
        sb2.append(this._fieldHandler);
        try {
            sb2.append("\tJava reflection info:\n");
            for (Method method : FileInformationBlock.class.getMethods()) {
                if (method.getName().startsWith("get") && Modifier.isPublic(method.getModifiers()) && !Modifier.isStatic(method.getModifiers()) && method.getParameterTypes().length <= 0) {
                    sb2.append("\t\t");
                    sb2.append(method.getName());
                    sb2.append(" => ");
                    sb2.append(method.invoke(this, null));
                    sb2.append("\n");
                }
            }
        } catch (Exception e) {
            sb2.append("(exc: " + e.getMessage() + ")");
        }
        sb2.append("[/FIB2]\n");
        return sb2.toString();
    }

    public void writeTo(byte[] bArr, HWPFOutputStream hWPFOutputStream) throws IOException {
        this._cbRgFcLcb = this._fieldHandler.getFieldsCount();
        this._fibBase.serialize(bArr, 0);
        int size = FibBaseAbstractType.getSize();
        LittleEndian.putUShort(bArr, size, this._csw);
        int i10 = size + 2;
        this._fibRgW.serialize(bArr, i10);
        int size2 = FibRgW97AbstractType.getSize() + i10;
        LittleEndian.putUShort(bArr, size2, this._cslw);
        int i11 = size2 + 2;
        ((FibRgLw97) this._fibRgLw).serialize(bArr, i11);
        int size3 = FibRgLw97AbstractType.getSize() + i11;
        LittleEndian.putUShort(bArr, size3, this._cbRgFcLcb);
        int i12 = size3 + 2;
        this._fieldHandler.writeTo(bArr, i12, hWPFOutputStream);
        int i13 = (this._cbRgFcLcb * 8) + i12;
        LittleEndian.putUShort(bArr, i13, this._cswNew);
        int i14 = i13 + 2;
        if (this._cswNew != 0) {
            LittleEndian.putUShort(bArr, i14, this._nFibNew);
            byte[] bArr2 = this._fibRgCswNew;
            System.arraycopy(bArr2, 0, bArr, i13 + 4, bArr2.length);
            int length = this._fibRgCswNew.length;
        }
    }

    private static void assertCbRgFcLcb(String str, int i10, String str2, int i11) {
        if (i11 == i10) {
            return;
        }
        logger.log(5, "Since FIB.nFib == ", str, " value of FIB.cbRgFcLcb MUST be ", a.g(str2, ", not 0x"), Integer.toHexString(i11));
    }

    private static void assertCswNew(String str, int i10, String str2, int i11) {
        if (i11 == i10) {
            return;
        }
        logger.log(5, "Since FIB.nFib == ", str, " value of FIB.cswNew MUST be ", a.g(str2, ", not 0x"), Integer.toHexString(i11));
    }
}
