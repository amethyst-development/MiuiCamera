package org.apache.poi.hwpf.model;

import A.X;
import org.apache.poi.hwpf.model.BytePropertyNode;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class BytePropertyNode<T extends BytePropertyNode<T>> extends PropertyNode<T> {
    private final int endBytes;
    private final int startBytes;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public BytePropertyNode(int i10, int i11, CharIndexTranslator charIndexTranslator, Object obj) {
        super(charIndexTranslator.getCharIndex(i10), charIndexTranslator.getCharIndex(i11, charIndexTranslator.getCharIndex(i10)), obj);
        if (i10 > i11) {
            throw new IllegalArgumentException(X.g(i10, i11, "fcStart (", ") > fcEnd (", ")"));
        }
        this.startBytes = i10;
        this.endBytes = i11;
    }

    @Deprecated
    public int getEndBytes() {
        return this.endBytes;
    }

    @Deprecated
    public int getStartBytes() {
        return this.startBytes;
    }

    public BytePropertyNode(int i10, int i11, Object obj) {
        super(i10, i11, obj);
        if (i10 <= i11) {
            this.startBytes = -1;
            this.endBytes = -1;
            return;
        }
        throw new IllegalArgumentException(X.g(i10, i11, "charStart (", ") > charEnd (", ")"));
    }
}
