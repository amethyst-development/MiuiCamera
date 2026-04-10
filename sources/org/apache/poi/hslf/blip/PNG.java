package org.apache.poi.hslf.blip;

import org.apache.poi.util.PngUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class PNG extends Bitmap {
    @Override // org.apache.poi.hslf.blip.Bitmap, org.apache.poi.hslf.usermodel.PictureData
    public byte[] getData() {
        byte[] data = super.getData();
        if (!PngUtils.matchesPngHeader(data, 16)) {
            return data;
        }
        int length = data.length - 16;
        byte[] bArr = new byte[length];
        System.arraycopy(data, 16, bArr, 0, length);
        return bArr;
    }

    @Override // org.apache.poi.hslf.usermodel.PictureData
    public int getSignature() {
        return 28160;
    }

    @Override // org.apache.poi.hslf.usermodel.PictureData
    public int getType() {
        return 6;
    }
}
