package org.apache.poi.hwpf.model;

import com.google.android.exoplayer2.audio.WavUtil;
import org.apache.poi.util.BitField;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class PropertyModifier implements Cloneable {
    private static BitField _fComplex = new BitField(1);
    private static BitField _figrpprl = new BitField(WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
    private static BitField _fisprm = new BitField(254);
    private static BitField _fval = new BitField(65280);
    private short value;

    public PropertyModifier(short s9) {
        this.value = s9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && PropertyModifier.class == obj.getClass() && this.value == ((PropertyModifier) obj).value;
    }

    public short getIgrpprl() {
        if (isComplex()) {
            return _figrpprl.getShortValue(this.value);
        }
        throw new IllegalStateException("Not complex");
    }

    public short getIsprm() {
        if (isComplex()) {
            throw new IllegalStateException("Not simple");
        }
        return _fisprm.getShortValue(this.value);
    }

    public short getVal() {
        if (isComplex()) {
            throw new IllegalStateException("Not simple");
        }
        return _fval.getShortValue(this.value);
    }

    public short getValue() {
        return this.value;
    }

    public int hashCode() {
        return 31 + this.value;
    }

    public boolean isComplex() {
        return _fComplex.isSet(this.value);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[PRM] (complex: ");
        sb2.append(isComplex());
        sb2.append("; ");
        if (isComplex()) {
            sb2.append("igrpprl: ");
            sb2.append((int) getIgrpprl());
            sb2.append("; ");
        } else {
            sb2.append("isprm: ");
            sb2.append((int) getIsprm());
            sb2.append("; val: ");
            sb2.append((int) getVal());
            sb2.append("; ");
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    public PropertyModifier clone() throws CloneNotSupportedException {
        return new PropertyModifier(this.value);
    }
}
