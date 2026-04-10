package org.apache.poi.hslf.blip;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.DeflaterOutputStream;
import org.apache.poi.hslf.usermodel.PictureData;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Metafile extends PictureData {

    public static class Header {
        public Rectangle bounds;
        public int compression;
        public int filter = 254;
        public Dimension size;
        public int wmfsize;
        public int zipsize;

        public int getSize() {
            return 34;
        }

        public void read(byte[] bArr, int i10) {
            this.wmfsize = LittleEndian.getInt(bArr, i10);
            int i11 = LittleEndian.getInt(bArr, i10 + 4);
            int i12 = LittleEndian.getInt(bArr, i10 + 8);
            this.bounds = new Rectangle(i11, i12, LittleEndian.getInt(bArr, i10 + 12) - i11, LittleEndian.getInt(bArr, i10 + 16) - i12);
            this.size = new Dimension(LittleEndian.getInt(bArr, i10 + 20), LittleEndian.getInt(bArr, i10 + 24));
            this.zipsize = LittleEndian.getInt(bArr, i10 + 28);
            this.compression = LittleEndian.getUnsignedByte(bArr, i10 + 32);
            this.filter = LittleEndian.getUnsignedByte(bArr, i10 + 33);
        }

        public void write(OutputStream outputStream) throws IOException {
            byte[] bArr = new byte[34];
            LittleEndian.putInt(bArr, 0, this.wmfsize);
            LittleEndian.putInt(bArr, 4, this.bounds.x);
            LittleEndian.putInt(bArr, 8, this.bounds.y);
            LittleEndian.putInt(bArr, 12, this.bounds.x + this.bounds.width);
            LittleEndian.putInt(bArr, 16, this.bounds.y + this.bounds.height);
            LittleEndian.putInt(bArr, 20, this.size.width);
            LittleEndian.putInt(bArr, 24, this.size.height);
            LittleEndian.putInt(bArr, 28, this.zipsize);
            bArr[32] = 0;
            bArr[33] = (byte) this.filter;
            outputStream.write(bArr);
        }
    }

    public byte[] compress(byte[] bArr, int i10, int i11) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream);
        deflaterOutputStream.write(bArr, i10, i11);
        deflaterOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }
}
