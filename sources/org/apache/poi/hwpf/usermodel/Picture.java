package org.apache.poi.hwpf.usermodel;

import com.google.common.base.Ascii;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;
import java.util.zip.InflaterInputStream;
import org.apache.poi.ddf.EscherBSERecord;
import org.apache.poi.ddf.EscherBlipRecord;
import org.apache.poi.ddf.EscherComplexProperty;
import org.apache.poi.ddf.EscherOptRecord;
import org.apache.poi.ddf.EscherProperty;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.hslf.model.PPFont;
import org.apache.poi.hwpf.model.PICF;
import org.apache.poi.hwpf.model.PICFAndOfficeArtData;
import org.apache.poi.ss.formula.ptg.RefErrorPtg;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.apache.poi.util.PngUtils;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class Picture {
    private List<? extends EscherRecord> _blipRecords;
    private PICF _picf;
    private PICFAndOfficeArtData _picfAndOfficeArtData;
    private byte[] content;
    private int dataBlockStartOfsset;
    private int height = -1;
    private int width = -1;

    @Deprecated
    public static final byte[] BMP = {66, 77};
    public static final byte[] COMPRESSED1 = {-2, 120, -38};
    public static final byte[] COMPRESSED2 = {-2, 120, -100};

    @Deprecated
    public static final byte[] EMF = {1, 0, 0, 0};

    @Deprecated
    public static final byte[] GIF = {71, 73, 70};
    public static final byte[] IHDR = {73, 72, 68, 82};

    @Deprecated
    public static final byte[] JPG = {-1, -40};
    private static final POILogger log = POILogFactory.getLogger(Picture.class);

    @Deprecated
    public static final byte[] PNG = {-119, PPFont.FF_DECORATIVE, 78, 71, 13, 10, Ascii.SUB, 10};

    @Deprecated
    public static final byte[] TIFF = {73, 73, RefErrorPtg.sid, 0};

    @Deprecated
    public static final byte[] TIFF1 = {77, 77, 0, RefErrorPtg.sid};

    @Deprecated
    public static final byte[] WMF1 = {-41, -51, -58, -102, 0, 0};

    @Deprecated
    public static final byte[] WMF2 = {1, 0, 9, 0, 0, 3};

    /* JADX INFO: renamed from: org.apache.poi.hwpf.usermodel.Picture$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$poi$hwpf$usermodel$PictureType;

        static {
            int[] iArr = new int[PictureType.values().length];
            $SwitchMap$org$apache$poi$hwpf$usermodel$PictureType = iArr;
            try {
                iArr[PictureType.JPEG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$poi$hwpf$usermodel$PictureType[PictureType.PNG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Picture(EscherBlipRecord escherBlipRecord) {
        this._blipRecords = Arrays.asList(escherBlipRecord);
    }

    private void fillImageContent() {
        byte[] bArr = this.content;
        if (bArr != null && bArr.length > 0) {
            return;
        }
        byte[] rawContent = getRawContent();
        if (!matchSignature(rawContent, COMPRESSED1, 32) && !matchSignature(rawContent, COMPRESSED2, 32)) {
            this.content = rawContent;
            if (PngUtils.matchesPngHeader(rawContent, 16)) {
                byte[] bArr2 = this.content;
                int length = bArr2.length - 16;
                byte[] bArr3 = new byte[length];
                System.arraycopy(bArr2, 16, bArr3, 0, length);
                this.content = bArr3;
                return;
            }
            return;
        }
        try {
            InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(rawContent, 33, rawContent.length - 33));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr4 = new byte[4096];
            while (true) {
                int i10 = inflaterInputStream.read(bArr4);
                if (i10 <= 0) {
                    this.content = byteArrayOutputStream.toByteArray();
                    return;
                }
                byteArrayOutputStream.write(bArr4, 0, i10);
            }
        } catch (IOException e) {
            log.log(3, (Object) "Possibly corrupt compression or non-compressed data", (Throwable) e);
        }
    }

    private void fillJPGWidthHeight() {
        byte b;
        byte b4;
        int i10;
        byte[] content = getContent();
        int bigEndianShort = 2;
        byte b10 = content[2];
        byte b11 = content[3];
        int length = content.length;
        while (true) {
            int i11 = length - 1;
            if (bigEndianShort >= i11) {
                return;
            }
            while (true) {
                b = content[bigEndianShort];
                b4 = content[bigEndianShort + 1];
                i10 = bigEndianShort + 2;
                if (b == -1 || i10 >= i11) {
                    break;
                } else {
                    bigEndianShort = i10;
                }
            }
            if (b != -1 || i10 >= i11) {
                bigEndianShort += 3;
            } else {
                if (b4 == -39 || b4 == -38) {
                    return;
                }
                if ((b4 & 240) == 192 && b4 != -60 && b4 != -56 && b4 != -52) {
                    this.height = getBigEndianShort(content, bigEndianShort + 7);
                    this.width = getBigEndianShort(content, bigEndianShort + 9);
                    return;
                } else {
                    int i12 = bigEndianShort + 4;
                    bigEndianShort = i12 + getBigEndianShort(content, i12);
                }
            }
        }
    }

    private void fillWidthHeight() {
        int i10 = AnonymousClass1.$SwitchMap$org$apache$poi$hwpf$usermodel$PictureType[suggestPictureType().ordinal()];
        if (i10 == 1) {
            fillJPGWidthHeight();
        } else {
            if (i10 != 2) {
                return;
            }
            fillPNGWidthHeight();
        }
    }

    private static int getBigEndianInt(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << 24) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    private static int getBigEndianShort(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << 8) + (bArr[i10 + 1] & 255);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x001b, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean matchSignature(byte[] bArr, byte[] bArr2, int i10) {
        boolean z4 = i10 < bArr.length;
        int i11 = 0;
        while (true) {
            int i12 = i11 + i10;
            if (i12 >= bArr.length || i11 >= bArr2.length) {
                break;
            }
            if (bArr[i12] != bArr2[i11]) {
                return false;
            }
            i11++;
        }
    }

    public void fillPNGWidthHeight() {
        byte[] content = getContent();
        int length = PNG.length;
        if (matchSignature(content, IHDR, length + 4)) {
            this.width = getBigEndianInt(content, length + 8);
            this.height = getBigEndianInt(content, length + 12);
        }
    }

    @Deprecated
    public int getAspectRatioX() {
        return this._picf.getMx() / 10;
    }

    @Deprecated
    public int getAspectRatioY() {
        return this._picf.getMy() / 10;
    }

    public byte[] getContent() {
        fillImageContent();
        return this.content;
    }

    public String getDescription() {
        for (EscherRecord escherRecord : this._picfAndOfficeArtData.getShape().getChildRecords()) {
            if (escherRecord instanceof EscherOptRecord) {
                for (EscherProperty escherProperty : ((EscherOptRecord) escherRecord).getEscherProperties()) {
                    if (897 == escherProperty.getPropertyNumber()) {
                        return StringUtil.getFromUnicodeLE(((EscherComplexProperty) escherProperty).getComplexData(), 0, (r4.length / 2) - 1);
                    }
                }
            }
        }
        return null;
    }

    @Deprecated
    public int getDxaCropLeft() {
        return this._picf.getDxaReserved1();
    }

    @Deprecated
    public int getDxaCropRight() {
        return this._picf.getDxaReserved2();
    }

    public int getDxaGoal() {
        return this._picf.getDxaGoal();
    }

    @Deprecated
    public int getDyaCropBottom() {
        return this._picf.getDyaReserved2();
    }

    @Deprecated
    public int getDyaCropTop() {
        return this._picf.getDyaReserved1();
    }

    public int getDyaGoal() {
        return this._picf.getDyaGoal();
    }

    public int getHeight() {
        if (this.height == -1) {
            fillWidthHeight();
        }
        return this.height;
    }

    public int getHorizontalScalingFactor() {
        return this._picf.getMx();
    }

    public String getMimeType() {
        return suggestPictureType().getMime();
    }

    public byte[] getRawContent() {
        List<? extends EscherRecord> list = this._blipRecords;
        if (list == null || list.size() != 1) {
            return new byte[0];
        }
        EscherRecord escherRecord = this._blipRecords.get(0);
        return escherRecord instanceof EscherBlipRecord ? ((EscherBlipRecord) escherRecord).getPicturedata() : escherRecord instanceof EscherBSERecord ? ((EscherBSERecord) escherRecord).getBlipRecord().getPicturedata() : new byte[0];
    }

    public int getSize() {
        return getContent().length;
    }

    public int getStartOffset() {
        return this.dataBlockStartOfsset;
    }

    public int getVerticalScalingFactor() {
        return this._picf.getMy();
    }

    public int getWidth() {
        if (this.width == -1) {
            fillWidthHeight();
        }
        return this.width;
    }

    public String suggestFileExtension() {
        return suggestPictureType().getExtension();
    }

    public String suggestFullFileName() {
        String strSuggestFileExtension = suggestFileExtension();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Integer.toHexString(this.dataBlockStartOfsset));
        sb2.append(strSuggestFileExtension.length() > 0 ? ".".concat(strSuggestFileExtension) : "");
        return sb2.toString();
    }

    public PictureType suggestPictureType() {
        List<? extends EscherRecord> list = this._blipRecords;
        if (list == null || list.size() != 1) {
            return PictureType.UNKNOWN;
        }
        EscherRecord escherRecord = this._blipRecords.get(0);
        short recordId = escherRecord.getRecordId();
        if (recordId != -4089) {
            if (recordId == -4055) {
                return PictureType.TIFF;
            }
            if (recordId == -4054) {
                return PictureType.JPEG;
            }
            switch (recordId) {
                case -4070:
                    return PictureType.EMF;
                case -4069:
                    return PictureType.WMF;
                case -4068:
                    return PictureType.PICT;
                case -4067:
                    return PictureType.JPEG;
                case -4066:
                    return PictureType.PNG;
                case -4065:
                    return PictureType.BMP;
                default:
                    return PictureType.UNKNOWN;
            }
        }
        byte blipTypeWin32 = ((EscherBSERecord) escherRecord).getBlipTypeWin32();
        if (blipTypeWin32 == 17) {
            return PictureType.TIFF;
        }
        if (blipTypeWin32 == 18) {
            return PictureType.JPEG;
        }
        switch (blipTypeWin32) {
            case 0:
                return PictureType.UNKNOWN;
            case 1:
                return PictureType.UNKNOWN;
            case 2:
                return PictureType.EMF;
            case 3:
                return PictureType.WMF;
            case 4:
                return PictureType.PICT;
            case 5:
                return PictureType.JPEG;
            case 6:
                return PictureType.PNG;
            case 7:
                return PictureType.BMP;
            default:
                return PictureType.UNKNOWN;
        }
    }

    public void writeImageContent(OutputStream outputStream) throws IOException {
        byte[] content = getContent();
        if (content == null || content.length <= 0) {
            return;
        }
        outputStream.write(content, 0, content.length);
    }

    public Picture(int i10, byte[] bArr, boolean z4) {
        PICFAndOfficeArtData pICFAndOfficeArtData = new PICFAndOfficeArtData(bArr, i10);
        this._picfAndOfficeArtData = pICFAndOfficeArtData;
        this._picf = pICFAndOfficeArtData.getPicf();
        this.dataBlockStartOfsset = i10;
        PICFAndOfficeArtData pICFAndOfficeArtData2 = this._picfAndOfficeArtData;
        if (pICFAndOfficeArtData2 != null && pICFAndOfficeArtData2.getBlipRecords() != null) {
            this._blipRecords = this._picfAndOfficeArtData.getBlipRecords();
        }
        if (z4) {
            fillImageContent();
        }
    }
}
