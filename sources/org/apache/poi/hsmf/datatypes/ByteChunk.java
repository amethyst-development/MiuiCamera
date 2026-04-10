package org.apache.poi.hsmf.datatypes;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.poi.hsmf.datatypes.Types;
import org.apache.poi.util.IOUtils;

/* JADX INFO: loaded from: classes7.dex */
public class ByteChunk extends Chunk {
    private byte[] value;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ByteChunk(String str, int i10, Types.MAPIType mAPIType) {
        super(str, i10, mAPIType);
    }

    public String getAs7bitString() {
        return StringChunk.parseAs7BitData(this.value);
    }

    public byte[] getValue() {
        return this.value;
    }

    @Override // org.apache.poi.hsmf.datatypes.Chunk
    public void readValue(InputStream inputStream) throws IOException {
        this.value = IOUtils.toByteArray(inputStream);
    }

    public void setValue(byte[] bArr) {
        this.value = bArr;
    }

    @Override // org.apache.poi.hsmf.datatypes.Chunk
    public void writeValue(OutputStream outputStream) throws IOException {
        outputStream.write(this.value);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ByteChunk(int i10, Types.MAPIType mAPIType) {
        super(i10, mAPIType);
    }
}
