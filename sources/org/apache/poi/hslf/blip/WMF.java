package org.apache.poi.hslf.blip;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.InflaterInputStream;
import org.apache.poi.hslf.blip.Metafile;
import org.apache.poi.hslf.exceptions.HSLFException;
import org.apache.poi.hslf.usermodel.PictureData;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class WMF extends Metafile {

    public class AldusHeader {
        public static final int APMHEADER_KEY = -1698247209;
        public int bottom;
        public int checksum;
        public int handle;
        public int inch = 72;
        public int left;
        public int reserved;
        public int right;
        public int top;

        public AldusHeader() {
        }

        public int getChecksum() {
            return this.inch ^ (((((-43247) ^ this.left) ^ this.top) ^ this.right) ^ this.bottom);
        }

        public int getSize() {
            return 22;
        }

        public void read(byte[] bArr, int i10) {
            int i11 = i10 + 4;
            if (LittleEndian.getInt(bArr, i10) != -1698247209) {
                throw new HSLFException("Not a valid WMF file");
            }
            this.handle = LittleEndian.getUShort(bArr, i11);
            this.left = LittleEndian.getUShort(bArr, i10 + 6);
            this.top = LittleEndian.getUShort(bArr, i10 + 8);
            this.right = LittleEndian.getUShort(bArr, i10 + 10);
            this.bottom = LittleEndian.getUShort(bArr, i10 + 12);
            this.inch = LittleEndian.getUShort(bArr, i10 + 14);
            this.reserved = LittleEndian.getInt(bArr, i10 + 16);
            short s9 = LittleEndian.getShort(bArr, i10 + 20);
            this.checksum = s9;
            if (s9 != getChecksum()) {
                ((PictureData) WMF.this).logger.log(5, "WMF checksum does not match the header data");
            }
        }

        public void write(OutputStream outputStream) throws IOException {
            byte[] bArr = new byte[22];
            LittleEndian.putInt(bArr, 0, APMHEADER_KEY);
            LittleEndian.putUShort(bArr, 4, 0);
            LittleEndian.putUShort(bArr, 6, this.left);
            LittleEndian.putUShort(bArr, 8, this.top);
            LittleEndian.putUShort(bArr, 10, this.right);
            LittleEndian.putUShort(bArr, 12, this.bottom);
            LittleEndian.putUShort(bArr, 14, this.inch);
            LittleEndian.putInt(bArr, 16, 0);
            int checksum = getChecksum();
            this.checksum = checksum;
            LittleEndian.putUShort(bArr, 20, checksum);
            outputStream.write(bArr);
        }
    }

    @Override // org.apache.poi.hslf.usermodel.PictureData
    public byte[] getData() {
        try {
            byte[] rawData = getRawData();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(rawData);
            Metafile.Header header = new Metafile.Header();
            header.read(rawData, 16);
            byteArrayInputStream.skip(header.getSize() + 16);
            AldusHeader aldusHeader = new AldusHeader();
            aldusHeader.left = header.bounds.x;
            aldusHeader.top = header.bounds.y;
            aldusHeader.right = header.bounds.x + header.bounds.width;
            aldusHeader.bottom = header.bounds.y + header.bounds.height;
            aldusHeader.write(byteArrayOutputStream);
            InflaterInputStream inflaterInputStream = new InflaterInputStream(byteArrayInputStream);
            byte[] bArr = new byte[4096];
            while (true) {
                int i10 = inflaterInputStream.read(bArr);
                if (i10 < 0) {
                    inflaterInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException e) {
            throw new HSLFException(e);
        }
    }

    @Override // org.apache.poi.hslf.usermodel.PictureData
    public int getSignature() {
        return 8544;
    }

    @Override // org.apache.poi.hslf.usermodel.PictureData
    public int getType() {
        return 3;
    }

    @Override // org.apache.poi.hslf.usermodel.PictureData
    public void setData(byte[] bArr) throws IOException {
        AldusHeader aldusHeader = new AldusHeader();
        aldusHeader.read(bArr, 0);
        int size = aldusHeader.getSize();
        byte[] bArrCompress = compress(bArr, size, bArr.length - size);
        Metafile.Header header = new Metafile.Header();
        header.wmfsize = bArr.length - aldusHeader.getSize();
        int i10 = aldusHeader.left;
        int i11 = aldusHeader.top;
        header.bounds = new Rectangle((short) i10, (short) i11, ((short) aldusHeader.right) - ((short) i10), ((short) aldusHeader.bottom) - ((short) i11));
        int i12 = 1219200 / aldusHeader.inch;
        header.size = new Dimension(header.bounds.width * i12, header.bounds.height * i12);
        header.zipsize = bArrCompress.length;
        byte[] checksum = PictureData.getChecksum(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(checksum);
        header.write(byteArrayOutputStream);
        byteArrayOutputStream.write(bArrCompress);
        setRawData(byteArrayOutputStream.toByteArray());
    }
}
