package com.camera.heif;

import A.Q;
import android.graphics.Bitmap;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class Heif {
    long context;
    private ArrayList<HeifImage> imageList;
    private HeifImage primaryImage;

    /* JADX INFO: renamed from: com.camera.heif.Heif$1, reason: invalid class name */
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
            try {
                $SwitchMap$com$camera$heif$HeifImageType[HeifImageType.JPEG_RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        System.loadLibrary("c++_shared");
        System.loadLibrary("cameraheif");
        System.loadLibrary("heif_jni");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Heif() {
        this.context = 0L;
        this.imageList = new ArrayList<>();
    }

    private static native long addImage(long j10, long j11);

    private static native long addImageBitmap(long j10, Bitmap bitmap);

    private static native long addImageJPEG(long j10, byte[] bArr, int i10, int i11);

    private static native void addMetadata(long j10, long j11, byte[] bArr, String str, String str2);

    private static native long addThumbnail(long j10, long j11, long j12);

    private static native long addThumbnailBitmap(long j10, long j11, Bitmap bitmap);

    private static native long addThumbnailJPEG(long j10, long j11, byte[] bArr, int i10, int i11);

    private static native long createContext();

    private static native HeifImage[] getImages(long j10);

    private void load() {
        HeifImage[] images = getImages(this.context);
        this.imageList = new ArrayList<>(Arrays.asList(images));
        for (HeifImage heifImage : images) {
            if (HeifImage.isPrimaryImage(heifImage.imageHandle)) {
                this.primaryImage = heifImage;
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x004d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x000a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private long prepareSaveContext() {
        long jAddImage;
        long j10;
        long jAddThumbnail;
        long jCreateContext = createContext();
        for (HeifImage heifImage : this.imageList) {
            int[] iArr = AnonymousClass1.$SwitchMap$com$camera$heif$HeifImageType;
            int i10 = iArr[heifImage.type.ordinal()];
            if (i10 == 1) {
                jAddImage = addImage(jCreateContext, heifImage.imageHandle);
            } else if (i10 == 2) {
                jAddImage = addImageBitmap(jCreateContext, heifImage.bitmap);
            } else if (i10 != 3) {
                j10 = 0;
                if (j10 != 0) {
                    HeifImage thumbnail = heifImage.getThumbnail();
                    if (thumbnail != null) {
                        int i11 = iArr[thumbnail.type.ordinal()];
                        if (i11 == 1) {
                            jAddThumbnail = addThumbnail(jCreateContext, j10, thumbnail.imageHandle);
                        } else if (i11 == 2) {
                            jAddThumbnail = addThumbnailBitmap(jCreateContext, j10, thumbnail.bitmap);
                        } else if (i11 != 3) {
                            jAddThumbnail = 0;
                        } else {
                            jAddThumbnail = addThumbnailJPEG(jCreateContext, j10, thumbnail.jpegRawBytes, thumbnail.width, thumbnail.height);
                        }
                        if (jAddThumbnail != 0) {
                            HeifImage.releaseImage(jAddThumbnail);
                        }
                    }
                    for (HeifMetadata heifMetadata : heifImage.getMetadataList()) {
                        addMetadata(jCreateContext, j10, heifMetadata.getData(), heifMetadata.metadataType, heifMetadata.contentType);
                    }
                    if (this.primaryImage == heifImage) {
                        setPrimaryImage(jCreateContext, j10);
                    }
                    HeifImage.releaseImage(j10);
                }
            } else {
                jAddImage = addImageJPEG(jCreateContext, heifImage.jpegRawBytes, heifImage.width, heifImage.height);
            }
            j10 = jAddImage;
            if (j10 != 0) {
            }
        }
        return jCreateContext;
    }

    private static native void readFromBytes(long j10, byte[] bArr);

    private static native void readFromFile(long j10, String str);

    private static native void releaseContext(long j10);

    private static native void setPrimaryImage(long j10, long j11);

    private static native byte[] writeToBytes(long j10);

    private static native void writeToFile(long j10, String str);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addImage(HeifImage heifImage) {
        this.imageList.add(heifImage);
    }

    public void finalize() throws Throwable {
        super.finalize();
        release();
    }

    public HeifImage getImage(int i10) {
        return this.imageList.get(i10);
    }

    public int getImageCount() {
        return this.imageList.size();
    }

    public HeifImage getPrimaryImage() {
        return this.primaryImage;
    }

    public boolean isPrimaryImage(HeifImage heifImage) {
        return HeifImage.isPrimaryImage(heifImage.imageHandle);
    }

    public void release() {
        Iterator<HeifImage> it = this.imageList.iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        this.primaryImage = null;
        long j10 = this.context;
        if (j10 != 0) {
            releaseContext(j10);
            this.context = 0L;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void removeImage(int i10) {
        this.imageList.remove(i10);
    }

    public void save(String str) {
        long jPrepareSaveContext = prepareSaveContext();
        writeToFile(jPrepareSaveContext, str);
        releaseContext(jPrepareSaveContext);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setPrimaryImage(HeifImage heifImage) {
        this.primaryImage = heifImage;
    }

    public byte[] toBytes() {
        long jPrepareSaveContext = prepareSaveContext();
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArrWriteToBytes = writeToBytes(jPrepareSaveContext);
        Log.d("xxx", Q.d(System.currentTimeMillis(), jCurrentTimeMillis, new StringBuilder("")));
        releaseContext(jPrepareSaveContext);
        return bArrWriteToBytes;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void removeImage(HeifImage heifImage) {
        this.imageList.remove(heifImage);
    }

    public Heif(String str) {
        long jCreateContext = createContext();
        this.context = jCreateContext;
        readFromFile(jCreateContext, str);
        load();
    }

    public Heif(byte[] bArr) {
        long jCreateContext = createContext();
        this.context = jCreateContext;
        readFromBytes(jCreateContext, bArr);
        load();
    }
}
