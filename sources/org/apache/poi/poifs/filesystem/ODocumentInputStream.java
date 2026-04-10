package org.apache.poi.poifs.filesystem;

import Mf.f;
import java.io.IOException;
import org.apache.poi.poifs.storage.DataInputBlock;

/* JADX INFO: loaded from: classes7.dex */
public final class ODocumentInputStream extends DocumentInputStream {
    private boolean _closed;
    private DataInputBlock _currentBlock;
    private int _current_offset;
    private POIFSDocument _document;
    private int _document_size;
    private int _marked_offset;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ODocumentInputStream(DocumentEntry documentEntry) throws IOException {
        if (!(documentEntry instanceof DocumentNode)) {
            throw new IOException("Cannot open internal document storage");
        }
        DocumentNode documentNode = (DocumentNode) documentEntry;
        if (documentNode.getDocument() == null) {
            throw new IOException("Cannot open internal document storage");
        }
        this._current_offset = 0;
        this._marked_offset = 0;
        this._document_size = documentEntry.getSize();
        this._closed = false;
        this._document = documentNode.getDocument();
        this._currentBlock = getDataInputBlock(0);
    }

    private boolean atEOD() {
        return this._current_offset == this._document_size;
    }

    private void checkAvaliable(int i10) {
        if (this._closed) {
            throw new IllegalStateException("cannot perform requested operation on a closed stream");
        }
        if (i10 <= this._document_size - this._current_offset) {
            return;
        }
        StringBuilder sbG = f.g(i10, "Buffer underrun - requested ", " bytes but ");
        sbG.append(this._document_size - this._current_offset);
        sbG.append(" was available");
        throw new RuntimeException(sbG.toString());
    }

    private void dieIfClosed() throws IOException {
        if (this._closed) {
            throw new IOException("cannot perform requested operation on a closed stream");
        }
    }

    private DataInputBlock getDataInputBlock(int i10) {
        return this._document.getDataInputBlock(i10);
    }

    @Override // org.apache.poi.poifs.filesystem.DocumentInputStream, java.io.InputStream, org.apache.poi.util.LittleEndianInput
    public int available() {
        if (this._closed) {
            throw new IllegalStateException("cannot perform requested operation on a closed stream");
        }
        return this._document_size - this._current_offset;
    }

    @Override // org.apache.poi.poifs.filesystem.DocumentInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this._closed = true;
    }

    @Override // org.apache.poi.poifs.filesystem.DocumentInputStream, java.io.InputStream
    public void mark(int i10) {
        this._marked_offset = this._current_offset;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.poifs.filesystem.DocumentInputStream, java.io.InputStream
    public int read() throws IOException {
        dieIfClosed();
        if (atEOD()) {
            return -1;
        }
        int uByte = this._currentBlock.readUByte();
        this._current_offset++;
        if (this._currentBlock.available() < 1) {
            this._currentBlock = getDataInputBlock(this._current_offset);
        }
        return uByte;
    }

    @Override // org.apache.poi.poifs.filesystem.DocumentInputStream, org.apache.poi.util.LittleEndianInput
    public byte readByte() {
        return (byte) readUByte();
    }

    @Override // org.apache.poi.poifs.filesystem.DocumentInputStream, org.apache.poi.util.LittleEndianInput
    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // org.apache.poi.poifs.filesystem.DocumentInputStream, org.apache.poi.util.LittleEndianInput
    public void readFully(byte[] bArr, int i10, int i11) {
        checkAvaliable(i11);
        int iAvailable = this._currentBlock.available();
        if (iAvailable > i11) {
            this._currentBlock.readFully(bArr, i10, i11);
            this._current_offset += i11;
            return;
        }
        while (i11 > 0) {
            boolean z4 = i11 >= iAvailable;
            int i12 = z4 ? iAvailable : i11;
            this._currentBlock.readFully(bArr, i10, i12);
            i11 -= i12;
            i10 += i12;
            int i13 = this._current_offset + i12;
            this._current_offset = i13;
            if (z4) {
                if (i13 == this._document_size) {
                    if (i11 > 0) {
                        throw new IllegalStateException("reached end of document stream unexpectedly");
                    }
                    this._currentBlock = null;
                    return;
                } else {
                    DataInputBlock dataInputBlock = getDataInputBlock(i13);
                    this._currentBlock = dataInputBlock;
                    iAvailable = dataInputBlock.available();
                }
            }
        }
    }

    @Override // org.apache.poi.poifs.filesystem.DocumentInputStream, org.apache.poi.util.LittleEndianInput
    public int readInt() {
        int intLE;
        checkAvaliable(4);
        int iAvailable = this._currentBlock.available();
        if (iAvailable > 4) {
            intLE = this._currentBlock.readIntLE();
        } else {
            DataInputBlock dataInputBlock = getDataInputBlock(this._current_offset + iAvailable);
            intLE = iAvailable == 4 ? this._currentBlock.readIntLE() : dataInputBlock.readIntLE(this._currentBlock, iAvailable);
            this._currentBlock = dataInputBlock;
        }
        this._current_offset += 4;
        return intLE;
    }

    @Override // org.apache.poi.poifs.filesystem.DocumentInputStream, org.apache.poi.util.LittleEndianInput
    public long readLong() {
        long longLE;
        checkAvaliable(8);
        int iAvailable = this._currentBlock.available();
        if (iAvailable > 8) {
            longLE = this._currentBlock.readLongLE();
        } else {
            DataInputBlock dataInputBlock = getDataInputBlock(this._current_offset + iAvailable);
            long longLE2 = iAvailable == 8 ? this._currentBlock.readLongLE() : dataInputBlock.readLongLE(this._currentBlock, iAvailable);
            this._currentBlock = dataInputBlock;
            longLE = longLE2;
        }
        this._current_offset += 8;
        return longLE;
    }

    @Override // org.apache.poi.poifs.filesystem.DocumentInputStream, org.apache.poi.util.LittleEndianInput
    public short readShort() {
        return (short) readUShort();
    }

    @Override // org.apache.poi.poifs.filesystem.DocumentInputStream, org.apache.poi.util.LittleEndianInput
    public int readUByte() {
        checkAvaliable(1);
        int uByte = this._currentBlock.readUByte();
        this._current_offset++;
        if (this._currentBlock.available() < 1) {
            this._currentBlock = getDataInputBlock(this._current_offset);
        }
        return uByte;
    }

    @Override // org.apache.poi.poifs.filesystem.DocumentInputStream, org.apache.poi.util.LittleEndianInput
    public int readUShort() {
        int uShortLE;
        checkAvaliable(2);
        int iAvailable = this._currentBlock.available();
        if (iAvailable > 2) {
            uShortLE = this._currentBlock.readUShortLE();
        } else {
            DataInputBlock dataInputBlock = getDataInputBlock(this._current_offset + iAvailable);
            uShortLE = iAvailable == 2 ? this._currentBlock.readUShortLE() : dataInputBlock.readUShortLE(this._currentBlock);
            this._currentBlock = dataInputBlock;
        }
        this._current_offset += 2;
        return uShortLE;
    }

    @Override // org.apache.poi.poifs.filesystem.DocumentInputStream, java.io.InputStream
    public void reset() {
        int i10 = this._marked_offset;
        this._current_offset = i10;
        this._currentBlock = getDataInputBlock(i10);
    }

    @Override // org.apache.poi.poifs.filesystem.DocumentInputStream, java.io.InputStream
    public long skip(long j10) throws IOException {
        dieIfClosed();
        if (j10 < 0) {
            return 0L;
        }
        int i10 = this._current_offset;
        int i11 = ((int) j10) + i10;
        if (i11 < i10) {
            i11 = this._document_size;
        } else {
            int i12 = this._document_size;
            if (i11 > i12) {
                i11 = i12;
            }
        }
        long j11 = i11 - i10;
        this._current_offset = i11;
        this._currentBlock = getDataInputBlock(i11);
        return j11;
    }

    @Override // org.apache.poi.poifs.filesystem.DocumentInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        dieIfClosed();
        if (bArr != null) {
            if (i10 < 0 || i11 < 0 || bArr.length < i10 + i11) {
                throw new IndexOutOfBoundsException("can't read past buffer boundaries");
            }
            if (i11 == 0) {
                return 0;
            }
            if (atEOD()) {
                return -1;
            }
            int iMin = Math.min(available(), i11);
            readFully(bArr, i10, iMin);
            return iMin;
        }
        throw new IllegalArgumentException("buffer must not be null");
    }

    public ODocumentInputStream(POIFSDocument pOIFSDocument) {
        this._current_offset = 0;
        this._marked_offset = 0;
        this._document_size = pOIFSDocument.getSize();
        this._closed = false;
        this._document = pOIFSDocument;
        this._currentBlock = getDataInputBlock(0);
    }
}
