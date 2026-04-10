package org.apache.poi.hssf.record;

import A.X;
import K2.j;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import org.apache.poi.hssf.record.crypto.Biff8DecryptingStream;
import org.apache.poi.hssf.record.crypto.Biff8EncryptionKey;
import org.apache.poi.util.LittleEndianInput;
import org.apache.poi.util.LittleEndianInputStream;

/* JADX INFO: loaded from: classes7.dex */
public final class RecordInputStream implements LittleEndianInput {
    private static final int DATA_LEN_NEEDS_TO_BE_READ = -1;
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    private static final int INVALID_SID_VALUE = -1;
    public static final short MAX_RECORD_DATA_SIZE = 8224;
    private final BiffHeaderInput _bhi;
    private int _currentDataLength;
    private int _currentDataOffset;
    private int _currentSid;
    private final LittleEndianInput _dataInput;
    private int _nextSid;

    public static final class LeftoverDataException extends RuntimeException {
        public LeftoverDataException(int i10, int i11) {
            super("Initialisation of record 0x" + Integer.toHexString(i10).toUpperCase() + " left " + i11 + " bytes remaining still to be read.");
        }
    }

    public static final class SimpleHeaderInput implements BiffHeaderInput {
        private final LittleEndianInput _lei;

        public SimpleHeaderInput(InputStream inputStream) {
            this._lei = RecordInputStream.getLEI(inputStream);
        }

        @Override // org.apache.poi.hssf.record.BiffHeaderInput
        public int available() {
            return this._lei.available();
        }

        @Override // org.apache.poi.hssf.record.BiffHeaderInput
        public int readDataSize() {
            return this._lei.readUShort();
        }

        @Override // org.apache.poi.hssf.record.BiffHeaderInput
        public int readRecordSID() {
            return this._lei.readUShort();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RecordInputStream(InputStream inputStream) throws RecordFormatException {
        this(inputStream, null, 0);
    }

    private void checkRecordPosition(int i10) {
        int iRemaining = remaining();
        if (iRemaining >= i10) {
            return;
        }
        if (iRemaining != 0 || !isContinueNext()) {
            throw new RecordFormatException(X.g(iRemaining, i10, "Not enough data (", ") to read requested (", ") bytes"));
        }
        nextRecord();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.io.InputStream */
    /* JADX WARN: Multi-variable type inference failed */
    public static LittleEndianInput getLEI(InputStream inputStream) {
        return inputStream instanceof LittleEndianInput ? (LittleEndianInput) inputStream : new LittleEndianInputStream(inputStream);
    }

    private boolean isContinueNext() {
        int i10 = this._currentDataLength;
        if (i10 == -1 || this._currentDataOffset == i10) {
            return hasNextRecord() && this._nextSid == 60;
        }
        throw new IllegalStateException("Should never be called before end of current record");
    }

    private int readNextSid() {
        if (this._bhi.available() < 4) {
            return -1;
        }
        int recordSID = this._bhi.readRecordSID();
        if (recordSID == -1) {
            throw new RecordFormatException(j.g(recordSID, "Found invalid sid (", ")"));
        }
        this._currentDataLength = -1;
        return recordSID;
    }

    private String readStringCommon(int i10, boolean z4) {
        if (i10 < 0 || i10 > 1048576) {
            throw new IllegalArgumentException(j.g(i10, "Bad requested string length (", ")"));
        }
        char[] cArr = new char[i10];
        int i11 = 0;
        while (true) {
            int iRemaining = remaining();
            if (!z4) {
                iRemaining /= 2;
            }
            if (i10 - i11 <= iRemaining) {
                while (i11 < i10) {
                    cArr[i11] = (char) (z4 ? readUByte() : readShort());
                    i11++;
                }
                return new String(cArr);
            }
            while (iRemaining > 0) {
                cArr[i11] = (char) (z4 ? readUByte() : readShort());
                i11++;
                iRemaining--;
            }
            if (!isContinueNext()) {
                throw new RecordFormatException("Expected to find a ContinueRecord in order to read remaining " + (i10 - i11) + " of " + i10 + " chars");
            }
            if (remaining() != 0) {
                throw new RecordFormatException("Odd number of bytes(" + remaining() + ") left behind");
            }
            nextRecord();
            z4 = readByte() == 0;
        }
    }

    @Override // org.apache.poi.util.LittleEndianInput
    public int available() {
        return remaining();
    }

    public int getNextSid() {
        return this._nextSid;
    }

    public short getSid() {
        return (short) this._currentSid;
    }

    public boolean hasNextRecord() throws LeftoverDataException {
        int i10 = this._currentDataLength;
        if (i10 != -1 && i10 != this._currentDataOffset) {
            throw new LeftoverDataException(this._currentSid, remaining());
        }
        if (i10 != -1) {
            this._nextSid = readNextSid();
        }
        return this._nextSid != -1;
    }

    public void nextRecord() throws RecordFormatException {
        int i10 = this._nextSid;
        if (i10 == -1) {
            throw new IllegalStateException("EOF - next record not available");
        }
        if (this._currentDataLength != -1) {
            throw new IllegalStateException("Cannot call nextRecord() without checking hasNextRecord() first");
        }
        this._currentSid = i10;
        this._currentDataOffset = 0;
        int dataSize = this._bhi.readDataSize();
        this._currentDataLength = dataSize;
        if (dataSize > 8224) {
            throw new RecordFormatException("The content of an excel record cannot exceed 8224 bytes");
        }
    }

    public int read(byte[] bArr, int i10, int i11) {
        int iMin = Math.min(i11, remaining());
        if (iMin == 0) {
            return 0;
        }
        readFully(bArr, i10, iMin);
        return iMin;
    }

    public byte[] readAllContinuedRemainder() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16448);
        while (true) {
            byte[] remainder = readRemainder();
            byteArrayOutputStream.write(remainder, 0, remainder.length);
            if (!isContinueNext()) {
                return byteArrayOutputStream.toByteArray();
            }
            nextRecord();
        }
    }

    @Override // org.apache.poi.util.LittleEndianInput
    public byte readByte() {
        checkRecordPosition(1);
        this._currentDataOffset++;
        return this._dataInput.readByte();
    }

    public String readCompressedUnicode(int i10) {
        return readStringCommon(i10, true);
    }

    @Override // org.apache.poi.util.LittleEndianInput
    public double readDouble() {
        double dLongBitsToDouble = Double.longBitsToDouble(readLong());
        Double.isNaN(dLongBitsToDouble);
        return dLongBitsToDouble;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.util.LittleEndianInput
    public void readFully(byte[] bArr) {
        readFully(bArr, 0, bArr.length);
    }

    @Override // org.apache.poi.util.LittleEndianInput
    public int readInt() {
        checkRecordPosition(4);
        this._currentDataOffset += 4;
        return this._dataInput.readInt();
    }

    @Override // org.apache.poi.util.LittleEndianInput
    public long readLong() {
        checkRecordPosition(8);
        this._currentDataOffset += 8;
        return this._dataInput.readLong();
    }

    public byte[] readRemainder() {
        int iRemaining = remaining();
        if (iRemaining == 0) {
            return EMPTY_BYTE_ARRAY;
        }
        byte[] bArr = new byte[iRemaining];
        readFully(bArr);
        return bArr;
    }

    @Override // org.apache.poi.util.LittleEndianInput
    public short readShort() {
        checkRecordPosition(2);
        this._currentDataOffset += 2;
        return this._dataInput.readShort();
    }

    public String readString() {
        return readStringCommon(readUShort(), readByte() == 0);
    }

    @Override // org.apache.poi.util.LittleEndianInput
    public int readUByte() {
        return readByte() & 255;
    }

    @Override // org.apache.poi.util.LittleEndianInput
    public int readUShort() {
        checkRecordPosition(2);
        this._currentDataOffset += 2;
        return this._dataInput.readUShort();
    }

    public String readUnicodeLEString(int i10) {
        return readStringCommon(i10, false);
    }

    public int remaining() {
        int i10 = this._currentDataLength;
        if (i10 == -1) {
            return 0;
        }
        return i10 - this._currentDataOffset;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public RecordInputStream(InputStream inputStream, Biff8EncryptionKey biff8EncryptionKey, int i10) throws RecordFormatException {
        if (biff8EncryptionKey == null) {
            this._dataInput = getLEI(inputStream);
            this._bhi = new SimpleHeaderInput(inputStream);
        } else {
            Biff8DecryptingStream biff8DecryptingStream = new Biff8DecryptingStream(inputStream, i10, biff8EncryptionKey);
            this._bhi = biff8DecryptingStream;
            this._dataInput = biff8DecryptingStream;
        }
        this._nextSid = readNextSid();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.util.LittleEndianInput
    public void readFully(byte[] bArr, int i10, int i11) {
        checkRecordPosition(i11);
        this._dataInput.readFully(bArr, i10, i11);
        this._currentDataOffset += i11;
    }
}
