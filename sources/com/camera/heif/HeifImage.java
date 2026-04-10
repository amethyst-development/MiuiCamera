package com.camera.heif;

import android.graphics.Bitmap;
import com.camera.heif.meta.ExifHeifMetaData;
import com.camera.heif.meta.XmpHeifMetaData;
import com.camera.heif.meta.water.LensMetaData;
import com.camera.heif.meta.water.SubMetaData;
import com.camera.heif.meta.water.TimeMetaData;
import com.camera.heif.meta.water.UserSettingMetaData;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class HeifImage {
    Bitmap bitmap;
    public final int height;
    long imageHandle;
    byte[] jpegRawBytes;
    private ArrayList<HeifMetadata> metadataList;
    private HeifImage thumbnail;
    HeifImageType type;
    public final int width;

    /* JADX INFO: renamed from: com.camera.heif.HeifImage$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$camera$heif$HeifImageType;

        static {
            int[] iArr = new int[HeifImageType.values().length];
            $SwitchMap$com$camera$heif$HeifImageType = iArr;
            try {
                iArr[HeifImageType.IN_HEIF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$camera$heif$HeifImageType[HeifImageType.BITMAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HeifImage(Bitmap bitmap) {
        this.type = HeifImageType.BITMAP;
        this.imageHandle = 0L;
        this.width = bitmap.getWidth();
        this.height = bitmap.getHeight();
        this.bitmap = bitmap;
        this.metadataList = new ArrayList<>();
    }

    private static native boolean decodeToBitmap(long j10, Bitmap bitmap);

    private static native byte[] getJPEGRawBytes(long j10);

    private static native HeifMetadata[] getMetadatas(long j10);

    public static native boolean isPrimaryImage(long j10);

    public static native void releaseImage(long j10);

    public void addMetadata(HeifMetadata heifMetadata) {
        getMetadataList().add(heifMetadata);
    }

    public Bitmap getBitmap() {
        int i10 = AnonymousClass1.$SwitchMap$com$camera$heif$HeifImageType[this.type.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return null;
            }
            return this.bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.width, this.height, Bitmap.Config.ARGB_8888);
        if (decodeToBitmap(this.imageHandle, bitmapCreateBitmap)) {
            return bitmapCreateBitmap;
        }
        return null;
    }

    public HeifMetadata getExif() {
        return getMetadata(ExifHeifMetaData.MetaDataType, ExifHeifMetaData.ContentType);
    }

    public byte[] getJpegRawBytes() {
        if (this.type == HeifImageType.JPEG_RAW) {
            return this.jpegRawBytes;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HeifMetadata getMetadata(int i10) {
        return getMetadataList().get(i10);
    }

    public int getMetadataCount() {
        return getMetadataList().size();
    }

    public ArrayList<HeifMetadata> getMetadataList() {
        if (this.metadataList == null) {
            HeifMetadata[] metadatas = getMetadatas(this.imageHandle);
            for (HeifMetadata heifMetadata : metadatas) {
                heifMetadata.image = this;
            }
            this.metadataList = new ArrayList<>(Arrays.asList(metadatas));
        }
        return this.metadataList;
    }

    public HeifImage getThumbnail() {
        return this.thumbnail;
    }

    public HeifMetadata getWaterLens() {
        return getMetadata(LensMetaData.MetaDataType, LensMetaData.ContentType);
    }

    public HeifMetadata getWaterSub() {
        return getMetadata(SubMetaData.MetaDataType, SubMetaData.ContentType);
    }

    public HeifMetadata getWaterTime() {
        return getMetadata(TimeMetaData.MetaDataType, TimeMetaData.ContentType);
    }

    public HeifMetadata getWaterUserSetting() {
        return getMetadata(UserSettingMetaData.MetaDataType, UserSettingMetaData.ContentType);
    }

    public HeifMetadata getXMP() {
        return getMetadata(XmpHeifMetaData.MetaDataType, XmpHeifMetaData.ContentType);
    }

    public void release() {
        HeifImage heifImage = this.thumbnail;
        if (heifImage != null) {
            heifImage.release();
            this.thumbnail = null;
        }
        ArrayList<HeifMetadata> arrayList = this.metadataList;
        if (arrayList != null) {
            arrayList.clear();
        }
        releaseImage(this.imageHandle);
        this.imageHandle = 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void removeMetadata(int i10) {
        getMetadataList().remove(i10);
    }

    public void setExif(HeifMetadata heifMetadata) {
        setMetadata(ExifHeifMetaData.MetaDataType, ExifHeifMetaData.ContentType, heifMetadata);
    }

    public void setMetadata(String str, String str2, HeifMetadata heifMetadata) {
        ArrayList<HeifMetadata> metadataList = getMetadataList();
        for (HeifMetadata heifMetadata2 : metadataList) {
            if (str == null || str.equals(heifMetadata2.metadataType)) {
                if (str2 == null || str2.equals(heifMetadata2.contentType)) {
                    metadataList.remove(heifMetadata2);
                    return;
                }
            }
        }
        metadataList.add(heifMetadata);
    }

    public void setThumbnail(HeifImage heifImage) {
        HeifImage heifImage2 = this.thumbnail;
        if (heifImage2 == heifImage) {
            return;
        }
        if (heifImage2 != null) {
            heifImage2.release();
        }
        this.thumbnail = heifImage;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public HeifMetadata getMetadata(String str, String str2) {
        for (HeifMetadata heifMetadata : getMetadataList()) {
            if (str == null || str.equals(heifMetadata.metadataType)) {
                if (str2 == null || str2.equals(heifMetadata.contentType)) {
                    return heifMetadata;
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void removeMetadata(HeifMetadata heifMetadata) {
        getMetadataList().remove(heifMetadata);
    }

    public HeifImage(byte[] bArr, int i10, int i11) {
        this.type = HeifImageType.JPEG_RAW;
        this.imageHandle = 0L;
        this.width = i10;
        this.height = i11;
        this.jpegRawBytes = bArr;
        this.metadataList = new ArrayList<>();
    }

    public HeifImage(long j10, int i10, int i11, HeifImage heifImage) {
        this.type = HeifImageType.IN_HEIF;
        this.imageHandle = j10;
        this.width = i10;
        this.height = i11;
        this.thumbnail = heifImage;
    }
}
