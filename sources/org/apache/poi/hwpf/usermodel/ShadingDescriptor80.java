package org.apache.poi.hwpf.usermodel;

import org.apache.poi.hwpf.model.Colorref;
import org.apache.poi.hwpf.model.types.SHD80AbstractType;

/* JADX INFO: loaded from: classes7.dex */
public final class ShadingDescriptor80 extends SHD80AbstractType implements Cloneable {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ShadingDescriptor80() {
    }

    public boolean isEmpty() {
        return this.field_1_value == 0;
    }

    @Override // org.apache.poi.hwpf.model.types.SHD80AbstractType
    public byte[] serialize() {
        byte[] bArr = new byte[SHD80AbstractType.getSize()];
        serialize(bArr, 0);
        return bArr;
    }

    public ShadingDescriptor toShadingDescriptor() {
        ShadingDescriptor shadingDescriptor = new ShadingDescriptor();
        shadingDescriptor.setCvFore(Colorref.valueOfIco(getIcoFore()));
        shadingDescriptor.setCvBack(Colorref.valueOfIco(getIcoBack()));
        shadingDescriptor.setIpat(getIpat());
        return shadingDescriptor;
    }

    @Override // org.apache.poi.hwpf.model.types.SHD80AbstractType
    public String toString() {
        if (isEmpty()) {
            return "[SHD80] EMPTY";
        }
        return "[SHD80] (icoFore: " + ((int) getIcoFore()) + "; icoBack: " + ((int) getIcoBack()) + "; iPat: " + ((int) getIpat()) + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ShadingDescriptor80(byte[] bArr, int i10) {
        fillFields(bArr, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    public ShadingDescriptor80 clone() throws CloneNotSupportedException {
        return (ShadingDescriptor80) super.clone();
    }

    public ShadingDescriptor80(short s9) {
        this.field_1_value = s9;
    }
}
