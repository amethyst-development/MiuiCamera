package org.apache.poi.hslf.blip;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.InflaterInputStream;
import org.apache.poi.hslf.blip.Metafile;
import org.apache.poi.hslf.exceptions.HSLFException;
import org.apache.poi.hslf.usermodel.PictureData;

/* JADX INFO: loaded from: classes7.dex */
public final class PICT extends Metafile {
    private byte[] read(byte[] bArr, int i10) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        new Metafile.Header().read(bArr, i10);
        byteArrayInputStream.skip(r1.getSize() + i10);
        InflaterInputStream inflaterInputStream = new InflaterInputStream(byteArrayInputStream);
        byte[] bArr2 = new byte[4096];
        while (true) {
            int i11 = inflaterInputStream.read(bArr2);
            if (i11 < 0) {
                inflaterInputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr2, 0, i11);
        }
    }

    @Override // org.apache.poi.hslf.usermodel.PictureData
    public byte[] getData() {
        byte[] bArr;
        byte[] rawData = getRawData();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(new byte[512]);
            try {
                bArr = read(rawData, 16);
            } catch (IOException unused) {
                bArr = this.read(rawData, 32);
            }
            byteArrayOutputStream.write(bArr);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new HSLFException(e);
        }
    }

    @Override // org.apache.poi.hslf.usermodel.PictureData
    public int getSignature() {
        return 21552;
    }

    @Override // org.apache.poi.hslf.usermodel.PictureData
    public int getType() {
        return 4;
    }

    @Override // org.apache.poi.hslf.usermodel.PictureData
    public void setData(byte[] bArr) throws IOException {
        byte[] bArrCompress = compress(bArr, 512, bArr.length - 512);
        Metafile.Header header = new Metafile.Header();
        header.wmfsize = bArr.length - 512;
        header.bounds = new Rectangle(0, 0, 200, 200);
        header.size = new Dimension(header.bounds.width * 12700, header.bounds.height * 12700);
        header.zipsize = bArrCompress.length;
        byte[] checksum = PictureData.getChecksum(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(checksum);
        byteArrayOutputStream.write(new byte[16]);
        header.write(byteArrayOutputStream);
        byteArrayOutputStream.write(bArrCompress);
        setRawData(byteArrayOutputStream.toByteArray());
    }
}
