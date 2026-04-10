package org.apache.poi.util;

import androidx.core.view.InputDeviceCompat;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public abstract class LZWDecompresser {
    private final int codeLengthIncrease;
    private final boolean maskMeansCompressed;
    private final boolean positionIsBigEndian;

    public LZWDecompresser(boolean z4, int i10, boolean z7) {
        this.maskMeansCompressed = z4;
        this.codeLengthIncrease = i10;
        this.positionIsBigEndian = z7;
    }

    public static int fromByte(byte b) {
        return b >= 0 ? b : b + 256;
    }

    public static byte fromInt(int i10) {
        return i10 < 128 ? (byte) i10 : (byte) (i10 + InputDeviceCompat.SOURCE_ANY);
    }

    public abstract int adjustDictionaryOffset(int i10);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] decompress(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        decompress(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public abstract int populateDictionary(byte[] bArr);

    public void decompress(InputStream inputStream, OutputStream outputStream) throws IOException {
        int i10;
        byte[] bArr = new byte[4096];
        int iPopulateDictionary = populateDictionary(bArr);
        byte[] bArr2 = new byte[this.codeLengthIncrease + 16];
        while (true) {
            int i11 = inputStream.read();
            if (i11 == -1) {
                return;
            }
            for (int i12 = 1; i12 < 256; i12 <<= 1) {
                if (((i11 & i12) > 0) ^ this.maskMeansCompressed) {
                    int i13 = inputStream.read();
                    if (i13 != -1) {
                        bArr[iPopulateDictionary & 4095] = fromInt(i13);
                        iPopulateDictionary++;
                        outputStream.write(new byte[]{fromInt(i13)});
                    }
                } else {
                    int i14 = inputStream.read();
                    int i15 = inputStream.read();
                    if (i14 == -1 || i15 == -1) {
                        break;
                    }
                    int i16 = (i15 & 15) + this.codeLengthIncrease;
                    if (this.positionIsBigEndian) {
                        i14 <<= 4;
                        i10 = i15 >> 4;
                    } else {
                        i10 = (i15 & PsExtractor.VIDEO_STREAM_MASK) << 4;
                    }
                    int iAdjustDictionaryOffset = adjustDictionaryOffset(i14 + i10);
                    for (int i17 = 0; i17 < i16; i17++) {
                        byte b = bArr[(iAdjustDictionaryOffset + i17) & 4095];
                        bArr2[i17] = b;
                        bArr[(iPopulateDictionary + i17) & 4095] = b;
                    }
                    outputStream.write(bArr2, 0, i16);
                    iPopulateDictionary += i16;
                }
            }
        }
    }
}
