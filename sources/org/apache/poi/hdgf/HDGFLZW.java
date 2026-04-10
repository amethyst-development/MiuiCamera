package org.apache.poi.hdgf;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.poi.util.LZWDecompresser;

/* JADX INFO: loaded from: classes7.dex */
public class HDGFLZW extends LZWDecompresser {
    public HDGFLZW() {
        super(false, 3, false);
    }

    @Override // org.apache.poi.util.LZWDecompresser
    public int adjustDictionaryOffset(int i10) {
        return i10 > 4078 ? i10 - 4078 : i10 + 18;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] compress(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        compress(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    @Override // org.apache.poi.util.LZWDecompresser
    public int populateDictionary(byte[] bArr) {
        return 0;
    }

    public void compress(InputStream inputStream, OutputStream outputStream) throws IOException {
        new HDGFLZWCompressor().compress(inputStream, outputStream);
    }
}
