package org.apache.poi.hwpf.model;

import K2.j;
import androidx.core.app.FrameMetricsAggregator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.apache.poi.hwpf.model.io.HWPFOutputStream;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class PAPFormattedDiskPage extends FormattedDiskPage {
    private static final int BX_SIZE = 13;
    private static final int FC_SIZE = 4;
    private ArrayList<PAPX> _overFlow;
    private ArrayList<PAPX> _papxList;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PAPFormattedDiskPage(byte[] bArr) {
        this();
    }

    private ParagraphHeight getParagraphHeight(int i10) {
        return new ParagraphHeight(this._fkp, j.c(i10, 13, (this._crun + 1) * 4, this._offset + 1));
    }

    public void fill(List<PAPX> list) {
        this._papxList.addAll(list);
    }

    @Override // org.apache.poi.hwpf.model.FormattedDiskPage
    public byte[] getGrpprl(int i10) {
        int unsignedByte;
        int unsignedByte2 = LittleEndian.getUnsignedByte(this._fkp, (i10 * 13) + ((this._crun + 1) * 4) + this._offset) * 2;
        int unsignedByte3 = LittleEndian.getUnsignedByte(this._fkp, this._offset + unsignedByte2) * 2;
        if (unsignedByte3 == 0) {
            unsignedByte2++;
            unsignedByte = LittleEndian.getUnsignedByte(this._fkp, this._offset + unsignedByte2) * 2;
        } else {
            unsignedByte = unsignedByte3 - 1;
        }
        byte[] bArr = new byte[unsignedByte];
        System.arraycopy(this._fkp, unsignedByte2 + 1 + this._offset, bArr, 0, unsignedByte);
        return bArr;
    }

    public ArrayList<PAPX> getOverflow() {
        return this._overFlow;
    }

    public PAPX getPAPX(int i10) {
        return this._papxList.get(i10);
    }

    public List<PAPX> getPAPXs() {
        return Collections.unmodifiableList(this._papxList);
    }

    public byte[] toByteArray(HWPFOutputStream hWPFOutputStream, CharIndexTranslator charIndexTranslator) throws IOException {
        int i10;
        int i11;
        byte[] bArr;
        int i12;
        int i13;
        PAPFormattedDiskPage pAPFormattedDiskPage = this;
        byte[] bArr2 = new byte[512];
        int size = pAPFormattedDiskPage._papxList.size();
        byte[] bArr3 = new byte[0];
        int i14 = 0;
        int i15 = 4;
        while (true) {
            i10 = 488;
            i11 = FrameMetricsAggregator.EVERY_DURATION;
            if (i14 >= size) {
                break;
            }
            byte[] grpprl = pAPFormattedDiskPage._papxList.get(i14).getGrpprl();
            int length = grpprl.length;
            if (length > 488) {
                length = 8;
            }
            int i16 = i15 + (!Arrays.equals(grpprl, bArr3) ? length + 18 : 17);
            if (i16 > (i14 % 2) + FrameMetricsAggregator.EVERY_DURATION) {
                break;
            }
            i15 = length % 2 > 0 ? i16 + 1 : i16 + 2;
            i14++;
            bArr3 = grpprl;
        }
        if (i14 != size) {
            ArrayList<PAPX> arrayList = new ArrayList<>();
            pAPFormattedDiskPage._overFlow = arrayList;
            arrayList.addAll(pAPFormattedDiskPage._papxList.subList(i14, size));
        }
        bArr2[511] = (byte) i14;
        int i17 = (i14 * 4) + 4;
        byte[] bArr4 = new byte[0];
        PAPX papx = null;
        int i18 = 0;
        int i19 = 0;
        while (i18 < i14) {
            papx = pAPFormattedDiskPage._papxList.get(i18);
            byte[] byteArray = papx.getParagraphHeight().toByteArray();
            byte[] grpprl2 = papx.getGrpprl();
            if (grpprl2.length > i10) {
                byte[] bArr5 = new byte[grpprl2.length - 2];
                System.arraycopy(grpprl2, 2, bArr5, 0, grpprl2.length - 2);
                int offset = hWPFOutputStream.getOffset();
                hWPFOutputStream.write(bArr5);
                byte[] bArr6 = new byte[8];
                LittleEndian.putUShort(bArr6, 0, LittleEndian.getUShort(grpprl2, 0));
                i12 = 2;
                LittleEndian.putUShort(bArr6, 2, 26182);
                LittleEndian.putInt(bArr6, 4, offset);
                bArr = bArr6;
            } else {
                bArr = grpprl2;
                i12 = 2;
            }
            boolean zEquals = Arrays.equals(bArr4, bArr);
            if (!zEquals) {
                int length2 = i11 - ((2 - (bArr.length % i12)) + bArr.length);
                i11 = length2 - (length2 % 2);
            }
            LittleEndian.putInt(bArr2, i19, charIndexTranslator.getByteIndex(papx.getStart()));
            bArr2[i17] = (byte) (i11 / 2);
            System.arraycopy(byteArray, 0, bArr2, i17 + 1, byteArray.length);
            if (!zEquals) {
                if (bArr.length % 2 > 0) {
                    i13 = i11 + 1;
                    bArr2[i11] = (byte) ((bArr.length + 1) / 2);
                } else {
                    bArr2[i11 + 1] = (byte) (bArr.length / 2);
                    i13 = i11 + 2;
                }
                System.arraycopy(bArr, 0, bArr2, i13, bArr.length);
                bArr4 = bArr;
            }
            i17 += 13;
            i19 += 4;
            i18++;
            pAPFormattedDiskPage = this;
            i10 = 488;
        }
        LittleEndian.putInt(bArr2, i19, charIndexTranslator.getByteIndex(papx.getEnd()));
        return bArr2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public PAPFormattedDiskPage() {
        this._papxList = new ArrayList<>();
    }

    public PAPFormattedDiskPage(byte[] bArr, byte[] bArr2, int i10, int i11, TextPieceTable textPieceTable) {
        this(bArr, bArr2, i10, textPieceTable);
    }

    public PAPFormattedDiskPage(byte[] bArr, byte[] bArr2, int i10, CharIndexTranslator charIndexTranslator) {
        super(bArr, i10);
        this._papxList = new ArrayList<>();
        for (int i11 = 0; i11 < this._crun; i11++) {
            for (int[] iArr : charIndexTranslator.getCharIndexRanges(getStart(i11), getEnd(i11))) {
                this._papxList.add(new PAPX(iArr[0], iArr[1], getGrpprl(i11), getParagraphHeight(i11), bArr2));
            }
        }
        this._fkp = null;
    }
}
