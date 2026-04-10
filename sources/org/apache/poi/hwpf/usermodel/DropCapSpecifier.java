package org.apache.poi.hwpf.usermodel;

import org.apache.poi.util.BitField;
import org.apache.poi.util.BitFieldFactory;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class DropCapSpecifier implements Cloneable {
    private static BitField _lines = BitFieldFactory.getInstance(248);
    private static BitField _type = BitFieldFactory.getInstance(7);
    private short _fdct;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DropCapSpecifier() {
        this._fdct = (short) 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && DropCapSpecifier.class == obj.getClass() && this._fdct == ((DropCapSpecifier) obj)._fdct;
    }

    public byte getCountOfLinesToDrop() {
        return (byte) _lines.getValue(this._fdct);
    }

    public byte getDropCapType() {
        return (byte) _type.getValue(this._fdct);
    }

    public int hashCode() {
        return this._fdct;
    }

    public boolean isEmpty() {
        return this._fdct == 0;
    }

    public void setCountOfLinesToDrop(byte b) {
        this._fdct = (short) _lines.setValue(this._fdct, b);
    }

    public void setDropCapType(byte b) {
        this._fdct = (short) _type.setValue(this._fdct, b);
    }

    public short toShort() {
        return this._fdct;
    }

    public String toString() {
        if (isEmpty()) {
            return "[DCS] EMPTY";
        }
        return "[DCS] (type: " + ((int) getDropCapType()) + "; count: " + ((int) getCountOfLinesToDrop()) + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    public DropCapSpecifier clone() {
        return new DropCapSpecifier(this._fdct);
    }

    public DropCapSpecifier(byte[] bArr, int i10) {
        this(LittleEndian.getShort(bArr, i10));
    }

    public DropCapSpecifier(short s9) {
        this._fdct = s9;
    }
}
