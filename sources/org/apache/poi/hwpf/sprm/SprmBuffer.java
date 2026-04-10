package org.apache.poi.hwpf.sprm;

import java.util.Arrays;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class SprmBuffer implements Cloneable {
    byte[] _buf;
    boolean _istd;
    int _offset;
    private final int _sprmsStartOffset;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public SprmBuffer() {
        this(0);
    }

    private void ensureCapacity(int i10) {
        int i11 = this._offset;
        int i12 = i11 + i10;
        byte[] bArr = this._buf;
        if (i12 >= bArr.length) {
            byte[] bArr2 = new byte[i11 + i10];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this._buf = bArr2;
        }
    }

    private int findSprmOffset(short s9) {
        SprmOperation sprmOperationFindSprm = findSprm(s9);
        if (sprmOperationFindSprm == null) {
            return -1;
        }
        return sprmOperationFindSprm.getGrpprlOffset();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addSprm(short s9, byte b) {
        ensureCapacity(3);
        LittleEndian.putShort(this._buf, this._offset, s9);
        int i10 = this._offset;
        byte[] bArr = this._buf;
        this._offset = i10 + 3;
        bArr[i10 + 2] = b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void append(byte[] bArr) {
        append(bArr, 0);
    }

    public Object clone() throws CloneNotSupportedException {
        SprmBuffer sprmBuffer = (SprmBuffer) super.clone();
        byte[] bArr = new byte[this._buf.length];
        sprmBuffer._buf = bArr;
        byte[] bArr2 = this._buf;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        return sprmBuffer;
    }

    public boolean equals(Object obj) {
        return Arrays.equals(this._buf, ((SprmBuffer) obj)._buf);
    }

    public SprmOperation findSprm(short s9) {
        int operationFromOpcode = SprmOperation.getOperationFromOpcode(s9);
        int typeFromOpcode = SprmOperation.getTypeFromOpcode(s9);
        SprmIterator sprmIterator = new SprmIterator(this._buf, 2);
        while (sprmIterator.hasNext()) {
            SprmOperation next = sprmIterator.next();
            if (next.getOperation() == operationFromOpcode && next.getType() == typeFromOpcode) {
                return next;
            }
        }
        return null;
    }

    public SprmIterator iterator() {
        return new SprmIterator(this._buf, this._sprmsStartOffset);
    }

    public byte[] toByteArray() {
        return this._buf;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Sprms (");
        sb2.append(this._buf.length);
        sb2.append(" byte(s)): ");
        SprmIterator it = iterator();
        while (it.hasNext()) {
            try {
                sb2.append(it.next());
            } catch (Exception unused) {
                sb2.append(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR);
            }
            sb2.append("; ");
        }
        return sb2.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void updateSprm(short s9, byte b) {
        int iFindSprmOffset = findSprmOffset(s9);
        if (iFindSprmOffset != -1) {
            this._buf[iFindSprmOffset] = b;
        } else {
            addSprm(s9, b);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Deprecated
    public SprmBuffer(byte[] bArr) {
        this(bArr, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void append(byte[] bArr, int i10) {
        ensureCapacity(bArr.length - i10);
        System.arraycopy(bArr, i10, this._buf, this._offset, bArr.length - i10);
        this._offset = (bArr.length - i10) + this._offset;
    }

    @Deprecated
    public SprmBuffer(byte[] bArr, boolean z4) {
        this(bArr, z4, 0);
    }

    public SprmBuffer(byte[] bArr, boolean z4, int i10) {
        this._offset = bArr.length;
        this._buf = bArr;
        this._istd = z4;
        this._sprmsStartOffset = i10;
    }

    public void updateSprm(short s9, boolean z4) {
        int iFindSprmOffset = findSprmOffset(s9);
        if (iFindSprmOffset != -1) {
            this._buf[iFindSprmOffset] = z4 ? (byte) 1 : (byte) 0;
        } else {
            addSprm(s9, z4 ? 1 : 0);
        }
    }

    public void addSprm(short s9, byte[] bArr) {
        ensureCapacity(bArr.length + 3);
        LittleEndian.putShort(this._buf, this._offset, s9);
        int i10 = this._offset;
        int i11 = i10 + 2;
        byte[] bArr2 = this._buf;
        int i12 = i10 + 3;
        this._offset = i12;
        bArr2[i11] = (byte) bArr.length;
        System.arraycopy(bArr, 0, bArr2, i12, bArr.length);
    }

    public void updateSprm(short s9, int i10) {
        int iFindSprmOffset = findSprmOffset(s9);
        if (iFindSprmOffset != -1) {
            LittleEndian.putInt(this._buf, iFindSprmOffset, i10);
        } else {
            addSprm(s9, i10);
        }
    }

    public SprmBuffer(byte[] bArr, int i10) {
        this(bArr, false, i10);
    }

    public SprmBuffer(int i10) {
        this._buf = new byte[i10 + 4];
        this._offset = i10;
        this._sprmsStartOffset = i10;
    }

    public void updateSprm(short s9, short s10) {
        int iFindSprmOffset = findSprmOffset(s9);
        if (iFindSprmOffset != -1) {
            LittleEndian.putShort(this._buf, iFindSprmOffset, s10);
        } else {
            addSprm(s9, s10);
        }
    }

    public void addSprm(short s9, int i10) {
        ensureCapacity(6);
        LittleEndian.putShort(this._buf, this._offset, s9);
        int i11 = this._offset + 2;
        this._offset = i11;
        LittleEndian.putInt(this._buf, i11, i10);
        this._offset += 4;
    }

    public void addSprm(short s9, short s10) {
        ensureCapacity(4);
        LittleEndian.putShort(this._buf, this._offset, s9);
        int i10 = this._offset + 2;
        this._offset = i10;
        LittleEndian.putShort(this._buf, i10, s10);
        this._offset += 2;
    }
}
