package org.apache.poi.hwpf.model;

import A.C0542c0;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class GenericPropertyNode extends PropertyNode<GenericPropertyNode> {
    public GenericPropertyNode(int i10, int i11, byte[] bArr) {
        super(i10, i11, bArr);
    }

    public byte[] getBytes() {
        return (byte[]) this._buf;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GenericPropertyNode [");
        sb2.append(getStart());
        sb2.append("; ");
        sb2.append(getEnd());
        sb2.append(") ");
        sb2.append(getBytes() != null ? C0542c0.k(new StringBuilder(), " byte(s)", getBytes().length) : "null");
        return sb2.toString();
    }
}
