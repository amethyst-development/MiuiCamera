package org.apache.poi.hwpf.model;

import com.google.android.exoplayer2.C;
import java.io.IOException;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public class SinglentonTextPiece extends TextPiece {
    public SinglentonTextPiece(StringBuilder sb2) throws IOException {
        super(0, sb2.length(), sb2.toString().getBytes(C.UTF16LE_NAME), new PieceDescriptor(new byte[8], 0));
    }

    @Override // org.apache.poi.hwpf.model.TextPiece
    public int bytesLength() {
        return getStringBuilder().length() * 2;
    }

    @Override // org.apache.poi.hwpf.model.TextPiece
    public int characterLength() {
        return getStringBuilder().length();
    }

    @Override // org.apache.poi.hwpf.model.TextPiece
    public int getCP() {
        return 0;
    }

    @Override // org.apache.poi.hwpf.model.PropertyNode
    public int getEnd() {
        return characterLength();
    }

    @Override // org.apache.poi.hwpf.model.PropertyNode
    public int getStart() {
        return 0;
    }

    @Override // org.apache.poi.hwpf.model.TextPiece
    public String toString() {
        return "SinglentonTextPiece (" + characterLength() + " chars)";
    }
}
