package org.apache.poi.hwpf.model;

import A3.H2;
import androidx.appcompat.widget.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import org.apache.poi.hwpf.model.io.HWPFOutputStream;
import org.apache.poi.util.Internal;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public class TextPieceTable implements CharIndexTranslator {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final POILogger logger = POILogFactory.getLogger(TextPieceTable.class);
    int _cpMin;
    protected ArrayList<TextPiece> _textPieces;
    protected ArrayList<TextPiece> _textPiecesFCOrder;

    public static class FCComparator implements Comparator<TextPiece> {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private FCComparator() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
        @Override // java.util.Comparator
        public int compare(TextPiece textPiece, TextPiece textPiece2) {
            if (textPiece.getPieceDescriptor().f27284fc > textPiece2.getPieceDescriptor().f27284fc) {
                return 1;
            }
            return textPiece.getPieceDescriptor().f27284fc < textPiece2.getPieceDescriptor().f27284fc ? -1 : 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TextPieceTable() {
        this._textPieces = new ArrayList<>();
        this._textPiecesFCOrder = new ArrayList<>();
    }

    public void add(TextPiece textPiece) {
        this._textPieces.add(textPiece);
        this._textPiecesFCOrder.add(textPiece);
        Collections.sort(this._textPieces);
        Collections.sort(this._textPiecesFCOrder, new FCComparator());
    }

    public int adjustForInsert(int i10, int i11) {
        int size = this._textPieces.size();
        TextPiece textPiece = this._textPieces.get(i10);
        textPiece.setEnd(textPiece.getEnd() + i11);
        while (true) {
            i10++;
            if (i10 >= size) {
                return i11;
            }
            TextPiece textPiece2 = this._textPieces.get(i10);
            textPiece2.setStart(textPiece2.getStart() + i11);
            textPiece2.setEnd(textPiece2.getEnd() + i11);
        }
    }

    public boolean equals(Object obj) {
        TextPieceTable textPieceTable = (TextPieceTable) obj;
        int size = textPieceTable._textPieces.size();
        if (size != this._textPieces.size()) {
            return false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!textPieceTable._textPieces.get(i10).equals(this._textPieces.get(i10))) {
                return false;
            }
        }
        return true;
    }

    @Override // org.apache.poi.hwpf.model.CharIndexTranslator
    public int getByteIndex(int i10) {
        int filePosition = 0;
        for (TextPiece textPiece : this._textPieces) {
            if (i10 >= textPiece.getEnd()) {
                filePosition = textPiece.getPieceDescriptor().getFilePosition() + ((textPiece.getEnd() - textPiece.getStart()) * (textPiece.isUnicode() ? 2 : 1));
                if (i10 == textPiece.getEnd()) {
                    return filePosition;
                }
            } else if (i10 < textPiece.getEnd()) {
                return ((i10 - textPiece.getStart()) * (textPiece.isUnicode() ? 2 : 1)) + textPiece.getPieceDescriptor().getFilePosition();
            }
        }
        return filePosition;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.hwpf.model.CharIndexTranslator
    @Deprecated
    public int getCharIndex(int i10) {
        return getCharIndex(i10, 0);
    }

    @Override // org.apache.poi.hwpf.model.CharIndexTranslator
    public int[][] getCharIndexRanges(int i10, int i11) {
        LinkedList linkedList = new LinkedList();
        for (TextPiece textPiece : this._textPiecesFCOrder) {
            int filePosition = textPiece.getPieceDescriptor().getFilePosition();
            int iBytesLength = textPiece.bytesLength() + textPiece.getPieceDescriptor().getFilePosition();
            if (i10 <= iBytesLength) {
                if (i11 < filePosition) {
                    break;
                }
                int iMax = Math.max(filePosition, i10);
                int iMin = Math.min(iBytesLength, i11);
                int i12 = iMin - iMax;
                if (iMax <= iMin) {
                    int i13 = textPiece.isUnicode() ? 2 : 1;
                    int iB = a.b(iMax, filePosition, i13, textPiece.getStart());
                    linkedList.add(new int[]{iB, (i12 / i13) + iB});
                }
            }
        }
        return (int[][]) linkedList.toArray(new int[linkedList.size()][]);
    }

    public int getCpMin() {
        return this._cpMin;
    }

    public StringBuilder getText() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb2 = new StringBuilder();
        for (TextPiece textPiece : this._textPieces) {
            String string = textPiece.getStringBuilder().toString();
            int length = string.length();
            if (length != textPiece.getEnd() - textPiece.getStart()) {
                logger.log(5, "Text piece has boundaries [", Integer.valueOf(textPiece.getStart()), "; ", Integer.valueOf(textPiece.getEnd()), ") but length ", Integer.valueOf(textPiece.getEnd() - textPiece.getStart()));
            }
            sb2.replace(textPiece.getStart(), textPiece.getStart() + length, string);
        }
        logger.log(1, "Document text were rebuilded in ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), " ms (", Integer.valueOf(sb2.length()), " chars)");
        return sb2;
    }

    public List<TextPiece> getTextPieces() {
        return this._textPieces;
    }

    public int hashCode() {
        return this._textPieces.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.hwpf.model.CharIndexTranslator
    public boolean isIndexInTable(int i10) {
        for (TextPiece textPiece : this._textPiecesFCOrder) {
            int filePosition = textPiece.getPieceDescriptor().getFilePosition();
            if (i10 <= textPiece.bytesLength() + filePosition) {
                return filePosition <= i10;
            }
        }
        return false;
    }

    @Override // org.apache.poi.hwpf.model.CharIndexTranslator
    public int lookIndexBackward(int i10) {
        int iBytesLength = 0;
        for (TextPiece textPiece : this._textPiecesFCOrder) {
            int filePosition = textPiece.getPieceDescriptor().getFilePosition();
            if (i10 <= textPiece.bytesLength() + filePosition) {
                return filePosition > i10 ? iBytesLength : i10;
            }
            iBytesLength = textPiece.bytesLength() + filePosition;
        }
        return i10;
    }

    @Override // org.apache.poi.hwpf.model.CharIndexTranslator
    public int lookIndexForward(int i10) {
        if (this._textPiecesFCOrder.isEmpty()) {
            throw new IllegalStateException("Text pieces table is empty");
        }
        int i11 = 0;
        if (this._textPiecesFCOrder.get(0).getPieceDescriptor().getFilePosition() > i10) {
            return this._textPiecesFCOrder.get(0).getPieceDescriptor().getFilePosition();
        }
        if (((TextPiece) H2.f(1, this._textPiecesFCOrder)).getPieceDescriptor().getFilePosition() <= i10) {
            return i10;
        }
        int size = this._textPiecesFCOrder.size() - 1;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            TextPiece textPiece = this._textPiecesFCOrder.get(i12);
            int filePosition = textPiece.getPieceDescriptor().getFilePosition();
            if (filePosition < i10) {
                i11 = i12 + 1;
            } else {
                if (filePosition <= i10) {
                    return textPiece.getPieceDescriptor().getFilePosition();
                }
                size = i12 - 1;
            }
        }
        return this._textPiecesFCOrder.get(i11 + 1).getPieceDescriptor().getFilePosition();
    }

    public byte[] writeTo(HWPFOutputStream hWPFOutputStream) throws IOException {
        PlexOfCps plexOfCps = new PlexOfCps(PieceDescriptor.getSizeInBytes());
        int size = this._textPieces.size();
        for (int i10 = 0; i10 < size; i10++) {
            TextPiece textPiece = this._textPieces.get(i10);
            PieceDescriptor pieceDescriptor = textPiece.getPieceDescriptor();
            int offset = hWPFOutputStream.getOffset() % 512;
            if (offset != 0) {
                hWPFOutputStream.write(new byte[512 - offset]);
            }
            pieceDescriptor.setFilePosition(hWPFOutputStream.getOffset());
            hWPFOutputStream.write(textPiece.getRawBytes());
            plexOfCps.addProperty(new GenericPropertyNode(textPiece.getStart(), textPiece.getEnd(), pieceDescriptor.toByteArray()));
        }
        return plexOfCps.toByteArray();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.hwpf.model.CharIndexTranslator
    @Deprecated
    public int getCharIndex(int i10, int i11) {
        int iLookIndexForward = lookIndexForward(i10);
        int i12 = 0;
        for (TextPiece textPiece : this._textPieces) {
            int filePosition = textPiece.getPieceDescriptor().getFilePosition();
            int iBytesLength = textPiece.bytesLength();
            int i13 = filePosition + iBytesLength;
            if (iLookIndexForward >= filePosition && iLookIndexForward <= i13) {
                iBytesLength = (iLookIndexForward <= filePosition || iLookIndexForward >= i13) ? iBytesLength - (i13 - iLookIndexForward) : iLookIndexForward - filePosition;
            }
            i12 = textPiece.isUnicode() ? (iBytesLength / 2) + i12 : i12 + iBytesLength;
            if (iLookIndexForward >= filePosition && iLookIndexForward <= i13 && i12 >= i11) {
                break;
            }
        }
        return i12;
    }

    public TextPieceTable(byte[] bArr, byte[] bArr2, int i10, int i11, int i12) {
        this._textPieces = new ArrayList<>();
        this._textPiecesFCOrder = new ArrayList<>();
        PlexOfCps plexOfCps = new PlexOfCps(bArr2, i10, i11, PieceDescriptor.getSizeInBytes());
        int length = plexOfCps.length();
        PieceDescriptor[] pieceDescriptorArr = new PieceDescriptor[length];
        for (int i13 = 0; i13 < length; i13++) {
            pieceDescriptorArr[i13] = new PieceDescriptor(plexOfCps.getProperty(i13).getBytes(), 0);
        }
        this._cpMin = pieceDescriptorArr[0].getFilePosition() - i12;
        for (int i14 = 0; i14 < length; i14++) {
            int filePosition = pieceDescriptorArr[i14].getFilePosition() - i12;
            if (filePosition < this._cpMin) {
                this._cpMin = filePosition;
            }
        }
        for (int i15 = 0; i15 < length; i15++) {
            int filePosition2 = pieceDescriptorArr[i15].getFilePosition();
            GenericPropertyNode property = plexOfCps.getProperty(i15);
            int start = property.getStart();
            int end = property.getEnd();
            int i16 = (end - start) * (pieceDescriptorArr[i15].isUnicode() ? 2 : 1);
            byte[] bArr3 = new byte[i16];
            System.arraycopy(bArr, filePosition2, bArr3, 0, i16);
            this._textPieces.add(new TextPiece(start, end, bArr3, pieceDescriptorArr[i15]));
        }
        Collections.sort(this._textPieces);
        ArrayList<TextPiece> arrayList = new ArrayList<>(this._textPieces);
        this._textPiecesFCOrder = arrayList;
        Collections.sort(arrayList, new FCComparator());
    }

    public boolean isIndexInTable(int i10, int i11) {
        for (TextPiece textPiece : this._textPiecesFCOrder) {
            int filePosition = textPiece.getPieceDescriptor().getFilePosition();
            if (i10 < textPiece.bytesLength() + filePosition) {
                return Math.max(i10, filePosition) < Math.min(i11, textPiece.bytesLength() + filePosition);
            }
        }
        return false;
    }
}
