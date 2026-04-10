package net.majorkernelpanic.streaming.mp4;

import A.C0594m2;
import A.N;
import A.N2;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class MP4Parser {
    private static final String TAG = "MP4Parser";
    private final RandomAccessFile mFile;
    private final HashMap<String, Long> mBoxes = new HashMap<>();
    private long mPos = 0;

    private MP4Parser(String str) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(new File(str), "r");
        this.mFile = randomAccessFile;
        try {
            parse("", randomAccessFile.length());
        } catch (Exception unused) {
            throw new IOException("Parse error: malformed mp4 file");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static MP4Parser parse(String str) throws IOException {
        return new MP4Parser(str);
    }

    public static String toHexString(byte[] bArr, int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            String hexString = Integer.toHexString(bArr[i12] & 255);
            if (hexString.length() < 2) {
                hexString = SessionDescription.SUPPORTED_SDP_VERSION.concat(hexString);
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    private boolean validBoxName(byte[] bArr) {
        for (int i10 = 0; i10 < 4; i10++) {
            byte b = bArr[i10 + 4];
            if ((b < 97 || b > 122) && (b < 48 || b > 57)) {
                return false;
            }
        }
        return true;
    }

    public void close() {
        try {
            this.mFile.close();
        } catch (Exception unused) {
        }
    }

    public long getBoxPos(String str) throws IOException {
        if (this.mBoxes.get(str) != null) {
            return this.mBoxes.get(str).longValue();
        }
        throw new IOException(N2.g("Box not found: ", str));
    }

    public StsdBox getStsdBox() throws IOException {
        try {
            return new StsdBox(this.mFile, getBoxPos("/moov/trak/mdia/minf/stbl/stsd"));
        } catch (IOException unused) {
            throw new IOException("stsd box could not be found");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private void parse(String str, long j10) throws IOException {
        byte[] bArr;
        long j11;
        int i10 = 8;
        byte[] bArr2 = new byte[8];
        if (!str.equals("")) {
            this.mBoxes.put(str, Long.valueOf(this.mPos - 8));
        }
        long j12 = 0;
        while (j12 < j10) {
            if (this.mFile.read(bArr2, 0, i10) != i10) {
                throw new IOException("read buffer length < 8");
            }
            this.mPos += 8;
            long j13 = j12 + 8;
            if (validBoxName(bArr2)) {
                String str2 = new String(bArr2, 4, 4);
                if (bArr2[3] != 1) {
                    j11 = ByteBuffer.wrap(bArr2, 0, 4).getInt() - i10;
                } else {
                    if (this.mFile.read(bArr2, 0, i10) != i10) {
                        throw new IOException("read buffer length < 8");
                    }
                    this.mPos += 8;
                    j13 = j12 + 16;
                    j11 = ByteBuffer.wrap(bArr2, 0, i10).getLong() - 16;
                }
                if (j11 < 0 || j11 == 1061109559) {
                    throw new IOException("newlen < 0 || newlen == 1061109559");
                }
                StringBuilder sbI = N.i("Atom -> name: ", str2, " position: ");
                bArr = bArr2;
                sbI.append(this.mPos);
                Log.d(TAG, C0594m2.c(j11, ", length: ", sbI), new Object[0]);
                parse(str + '/' + str2, j11);
                j12 = j13 + j11;
            } else {
                bArr = bArr2;
                if (j10 < 8) {
                    RandomAccessFile randomAccessFile = this.mFile;
                    randomAccessFile.seek((randomAccessFile.getFilePointer() - 8) + j10);
                    j12 = (j10 - 8) + j13;
                } else {
                    long j14 = j10 - 8;
                    int i11 = (int) j14;
                    if (this.mFile.skipBytes(i11) < i11) {
                        throw new IOException("skipped < len - 8");
                    }
                    this.mPos += j14;
                    j12 = j13 + j14;
                }
            }
            bArr2 = bArr;
            i10 = 8;
        }
    }
}
