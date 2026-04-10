package com.camera.heif;

/* JADX INFO: loaded from: classes2.dex */
public class HeifMetadata {
    public final String contentType;
    private byte[] data;
    HeifImage image;
    long metadataId;
    public final String metadataType;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HeifMetadata(String str, String str2) {
        this(0L, str, str2);
    }

    private static native byte[] getData(long j10, long j11);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] getData() {
        HeifImage heifImage = this.image;
        if (heifImage != null && this.data == null) {
            this.data = getData(heifImage.imageHandle, this.metadataId);
            this.image = null;
        }
        return this.data;
    }

    public void setData(byte[] bArr) {
        this.image = null;
        this.data = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public HeifMetadata(long j10, String str, String str2) {
        this.metadataId = j10;
        this.metadataType = str;
        this.contentType = str2;
    }
}
