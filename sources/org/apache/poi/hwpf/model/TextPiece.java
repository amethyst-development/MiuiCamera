package org.apache.poi.hwpf.model;

import A.B2;
import A.C0542c0;
import A.C0589l2;
import A.C0644w3;
import A.X;
import Mf.f;
import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public class TextPiece extends PropertyNode<TextPiece> {
    private PieceDescriptor _pd;
    private boolean _usesUnicode;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TextPiece(int i10, int i11, byte[] bArr, PieceDescriptor pieceDescriptor, int i12) {
        this(i10, i11, bArr, pieceDescriptor);
    }

    private static StringBuilder buildInitSB(byte[] bArr, PieceDescriptor pieceDescriptor) {
        try {
            return new StringBuilder(pieceDescriptor.isUnicode() ? new String(bArr, C.UTF16LE_NAME) : new String(bArr, "Cp1252"));
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("Your Java is broken! It doesn't know about basic, required character encodings!");
        }
    }

    @Override // org.apache.poi.hwpf.model.PropertyNode
    @Deprecated
    public void adjustForDelete(int i10, int i11) {
        int start = getStart();
        int end = getEnd();
        int i12 = i10 + i11;
        if (i10 <= end && i12 >= start) {
            ((StringBuilder) this._buf).delete(Math.max(start, i10) - start, Math.min(end, i12) - start);
        }
        super.adjustForDelete(i10, i11);
    }

    public int bytesLength() {
        return (getEnd() - getStart()) * (this._usesUnicode ? 2 : 1);
    }

    @Deprecated
    public int characterLength() {
        return getEnd() - getStart();
    }

    @Override // org.apache.poi.hwpf.model.PropertyNode
    public boolean equals(Object obj) {
        if (!limitsAreEqual(obj)) {
            return false;
        }
        TextPiece textPiece = (TextPiece) obj;
        return getStringBuilder().toString().equals(textPiece.getStringBuilder().toString()) && textPiece._usesUnicode == this._usesUnicode && this._pd.equals(textPiece._pd);
    }

    public int getCP() {
        return getStart();
    }

    public PieceDescriptor getPieceDescriptor() {
        return this._pd;
    }

    public byte[] getRawBytes() {
        try {
            return ((CharSequence) this._buf).toString().getBytes(this._usesUnicode ? C.UTF16LE_NAME : "Cp1252");
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("Your Java is broken! It doesn't know about basic, required character encodings!");
        }
    }

    @Deprecated
    public StringBuffer getStringBuffer() {
        return new StringBuffer(getStringBuilder());
    }

    public StringBuilder getStringBuilder() {
        return (StringBuilder) this._buf;
    }

    public boolean isUnicode() {
        return this._usesUnicode;
    }

    @Deprecated
    public String substring(int i10, int i11) {
        StringBuilder sb2 = (StringBuilder) this._buf;
        if (i10 < 0) {
            throw new StringIndexOutOfBoundsException(C0644w3.i("Can't request a substring before 0 - asked for ", i10));
        }
        if (i11 <= sb2.length()) {
            if (i11 >= i10) {
                return sb2.substring(i10, i11);
            }
            throw new StringIndexOutOfBoundsException(X.g(i10, i11, "Asked for text from ", " to ", ", which has an end before the start!"));
        }
        StringBuilder sbG = f.g(i11, "Index ", " out of range 0 -> ");
        sbG.append(sb2.length());
        throw new StringIndexOutOfBoundsException(sbG.toString());
    }

    public String toString() {
        return "TextPiece from " + getStart() + " to " + getEnd() + " (" + getPieceDescriptor() + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public TextPiece(int i10, int i11, byte[] bArr, PieceDescriptor pieceDescriptor) {
        super(i10, i11, buildInitSB(bArr, pieceDescriptor));
        this._usesUnicode = pieceDescriptor.isUnicode();
        this._pd = pieceDescriptor;
        int length = ((CharSequence) this._buf).length();
        if (i11 - i10 != length) {
            throw new IllegalStateException(C0542c0.k(C0589l2.b(i10, i11, "Told we're for characters ", " -> ", ", but actually covers "), " characters!", length));
        }
        if (i11 < i10) {
            throw new IllegalStateException(B2.e(i10, i11, "Told we're of negative size! start=", " end="));
        }
    }
}
