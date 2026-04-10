package s2;

import A.C0589l2;
import android.media.MediaExtractor;
import com.android.camera.log.Log;
import hf.C2712j;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.apache.poi.ss.util.IEEEDouble;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28140a;

    public static byte[] b(String str) throws Throwable {
        DataInputStream dataInputStream;
        Log.d("MusicCut", "getWavHeaderByte", new Object[0]);
        byte[] bArr = new byte[44];
        DataInputStream dataInputStream2 = null;
        try {
            try {
                dataInputStream = new DataInputStream(new FileInputStream(str));
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            dataInputStream.read(bArr);
            try {
                dataInputStream.close();
                return bArr;
            } catch (IOException e2) {
                Log.e("MusicCut", "read wav header byte", e2);
                return bArr;
            }
        } catch (IOException e4) {
            e = e4;
            dataInputStream2 = dataInputStream;
            Log.e("MusicCut", "read wav header byte", e);
            if (dataInputStream2 != null) {
                try {
                    dataInputStream2.close();
                } catch (IOException e7) {
                    Log.e("MusicCut", "read wav header byte", e7);
                }
            }
            return bArr;
        } catch (Throwable th3) {
            th = th3;
            dataInputStream2 = dataInputStream;
            if (dataInputStream2 != null) {
                try {
                    dataInputStream2.close();
                } catch (IOException e10) {
                    Log.e("MusicCut", "read wav header byte", e10);
                    return bArr;
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015a A[Catch: IOException -> 0x012e, TRY_ENTER, TRY_LEAVE, TryCatch #6 {IOException -> 0x012e, blocks: (B:47:0x0129, B:74:0x015a, B:67:0x014d), top: B:78:0x003d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(String str, String str2, long j10, long j11) throws Throwable {
        MediaExtractor mediaExtractor;
        BufferedOutputStream bufferedOutputStream;
        StringBuilder sbC = C0589l2.c(j10, "clipMp3: start ", " end ");
        sbC.append(j11);
        int i10 = 0;
        Log.d("MusicCut", sbC.toString(), new Object[0]);
        boolean zEquals = C2712j.J(new File(str)).equals("aac");
        boolean zEquals2 = C2712j.J(new File(str)).equals("wav");
        try {
            try {
                MediaExtractor mediaExtractor2 = new MediaExtractor();
                try {
                    mediaExtractor2.setDataSource(str);
                    int i11 = 0;
                    while (true) {
                        if (i11 >= mediaExtractor2.getTrackCount()) {
                            i11 = -1;
                            break;
                        }
                        if (mediaExtractor2.getTrackFormat(i11).getString(IMediaFormat.KEY_MIME).startsWith("audio")) {
                            break;
                        }
                        i11++;
                    }
                    if (i11 < 0) {
                        mediaExtractor2.release();
                        return false;
                    }
                    mediaExtractor2.selectTrack(i11);
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(102400);
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str2), 102400);
                    if (zEquals2) {
                        try {
                            bufferedOutputStream.write(b(str));
                        } catch (IOException e) {
                            e = e;
                            mediaExtractor = mediaExtractor2;
                        } catch (Throwable th2) {
                            th = th2;
                            mediaExtractor = mediaExtractor2;
                            if (mediaExtractor != null) {
                            }
                            if (bufferedOutputStream != null) {
                            }
                            throw th;
                        }
                    }
                    long j12 = j10 * 1000;
                    long j13 = j11 * 1000;
                    for (int i12 = 0; i12 < this.f28140a; i12++) {
                        mediaExtractor2.seekTo(j12, i10);
                        while (true) {
                            int sampleData = mediaExtractor2.readSampleData(byteBufferAllocate, i10);
                            if (mediaExtractor2.getSampleTime() <= j13 && sampleData > 0) {
                                Log.d("MusicCut", "readSampleData sampleSize=" + sampleData, new Object[i10]);
                                int i13 = (!zEquals || byteBufferAllocate.get(i10) == -1) ? i10 : 1;
                                int i14 = i13 != 0 ? 7 : i10;
                                int i15 = sampleData + i14;
                                long j14 = j12;
                                byte[] bArr = new byte[i15];
                                if (i13 != 0) {
                                    bArr[0] = -1;
                                    bArr[1] = -7;
                                    bArr[2] = (byte) 80;
                                    bArr[3] = (byte) (128 + (i15 >> 11));
                                    bArr[4] = (byte) ((i15 & IEEEDouble.BIASED_EXPONENT_SPECIAL_VALUE) >> 3);
                                    bArr[5] = (byte) (((i15 & 7) << 5) + 31);
                                    bArr[6] = -4;
                                }
                                byteBufferAllocate.get(bArr, i14, sampleData);
                                bufferedOutputStream.write(bArr);
                                byteBufferAllocate.clear();
                                mediaExtractor2.advance();
                                j12 = j14;
                                i10 = 0;
                            }
                        }
                    }
                    mediaExtractor2.release();
                    bufferedOutputStream.close();
                    return true;
                } catch (IOException e2) {
                    e = e2;
                    mediaExtractor = mediaExtractor2;
                    bufferedOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    mediaExtractor = mediaExtractor2;
                    bufferedOutputStream = null;
                    if (mediaExtractor != null) {
                    }
                    if (bufferedOutputStream != null) {
                    }
                    throw th;
                }
            } catch (IOException e4) {
                Log.e("MusicCut", "Music cut failed", e4);
                return false;
            }
        } catch (IOException e7) {
            e = e7;
            mediaExtractor = null;
        } catch (Throwable th4) {
            th = th4;
            mediaExtractor = null;
        }
        try {
            Log.e("MusicCut", "Music cut failed", e);
            if (mediaExtractor != null) {
                mediaExtractor.release();
            }
            if (bufferedOutputStream == null) {
                return false;
            }
            bufferedOutputStream.close();
            return false;
        } catch (Throwable th5) {
            th = th5;
            if (mediaExtractor != null) {
                mediaExtractor.release();
            }
            if (bufferedOutputStream != null) {
                bufferedOutputStream.close();
            }
            throw th;
        }
    }
}
