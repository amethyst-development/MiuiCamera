package Qc;

import A.X;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import com.android.camera.log.Log;
import hf.C2712j;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import org.apache.poi.ss.util.IEEEDouble;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes6.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8081a;

    public static int b(MediaExtractor mediaExtractor) {
        for (int i10 = 0; i10 < mediaExtractor.getTrackCount(); i10++) {
            String string = mediaExtractor.getTrackFormat(i10).getString(IMediaFormat.KEY_MIME);
            if (string != null && string.startsWith("audio")) {
                return i10;
            }
        }
        return -1;
    }

    public static byte[] c(String str) {
        Log.d("MusicCut", "getWavHeaderByte", new Object[0]);
        byte[] bArr = new byte[44];
        try {
            DataInputStream dataInputStream = new DataInputStream(Files.newInputStream(Paths.get(str, new String[0]), new OpenOption[0]));
            try {
                if (dataInputStream.read(bArr) >= 0) {
                    dataInputStream.close();
                    return bArr;
                }
                throw new EOFException("empty wav header - " + str);
            } finally {
            }
        } catch (IOException e) {
            Log.e("MusicCut", "read wav header byte", e);
            return bArr;
        }
        Log.e("MusicCut", "read wav header byte", e);
        return bArr;
    }

    public static void d(String str) {
        try {
            MediaExtractor mediaExtractor = new MediaExtractor();
            mediaExtractor.setDataSource(str);
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(b(mediaExtractor));
            Log.d("MusicCut", "codeRate：" + trackFormat.getInteger(IjkMediaMeta.IJKM_KEY_BITRATE), new Object[0]);
            Log.d("MusicCut", "tracks:" + trackFormat.getInteger("channel-count"), new Object[0]);
            Log.d("MusicCut", "SamplingRate：" + trackFormat.getInteger("sample-rate"), new Object[0]);
        } catch (IOException e) {
            Log.e("MusicCut", X.h(e, new StringBuilder("printMusicFormat error ")), new Object[0]);
        }
    }

    public final boolean a(String str, String str2, long j10, long j11) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        Throwable th2;
        d(str);
        int i10 = 0;
        Log.d("MusicCut", "clipMp3: start " + j10 + " end " + j11, new Object[0]);
        boolean zEquals = C2712j.J(new File(str)).equals("aac");
        boolean zEquals2 = C2712j.J(new File(str)).equals("wav");
        MediaExtractor mediaExtractor = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(Files.newOutputStream(Paths.get(str2, new String[0]), new OpenOption[0]), 102400);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                MediaExtractor mediaExtractor2 = new MediaExtractor();
                try {
                    mediaExtractor2.setDataSource(str);
                    int iB = b(mediaExtractor2);
                    try {
                        if (iB < 0) {
                            bufferedOutputStream.close();
                            mediaExtractor2.release();
                            return false;
                        }
                        mediaExtractor2.selectTrack(iB);
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(102400);
                        if (zEquals2) {
                            bufferedOutputStream.write(c(str));
                        }
                        long j12 = j10 * 1000;
                        long j13 = j11 * 1000;
                        int i11 = 0;
                        while (i11 < this.f8081a) {
                            mediaExtractor2.seekTo(j12, i10);
                            while (true) {
                                int sampleData = mediaExtractor2.readSampleData(byteBufferAllocate, i10);
                                if (mediaExtractor2.getSampleTime() > j13 || sampleData <= 0) {
                                    break;
                                }
                                Log.d("MusicCut", "readSampleData sampleSize=" + sampleData, new Object[i10]);
                                int i12 = (!zEquals || byteBufferAllocate.get(i10) == -1) ? i10 : 1;
                                if (i12 != 0) {
                                    i10 = 7;
                                }
                                int i13 = sampleData + i10;
                                long j14 = j12;
                                byte[] bArr = new byte[i13];
                                if (i12 != 0) {
                                    bArr[0] = -1;
                                    bArr[1] = -7;
                                    bArr[2] = (byte) 84;
                                    bArr[3] = (byte) (128 + (i13 >> 11));
                                    bArr[4] = (byte) ((i13 & IEEEDouble.BIASED_EXPONENT_SPECIAL_VALUE) >> 3);
                                    bArr[5] = (byte) (((i13 & 7) << 5) + 31);
                                    bArr[6] = -4;
                                }
                                byteBufferAllocate.get(bArr, i10, sampleData);
                                bufferedOutputStream.write(bArr);
                                byteBufferAllocate.clear();
                                mediaExtractor2.advance();
                                j12 = j14;
                                i10 = 0;
                            }
                            i11++;
                            j12 = j12;
                            i10 = 0;
                        }
                        bufferedOutputStream.close();
                        mediaExtractor2.release();
                        d(str2);
                        return true;
                    } catch (IOException e) {
                        e = e;
                        mediaExtractor = mediaExtractor2;
                    } catch (Throwable th4) {
                        th = th4;
                        mediaExtractor = mediaExtractor2;
                        if (mediaExtractor != null) {
                            mediaExtractor.release();
                        }
                        throw th;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    mediaExtractor = mediaExtractor2;
                    try {
                        bufferedOutputStream.close();
                        throw th2;
                    } catch (Throwable th6) {
                        th2.addSuppressed(th6);
                        throw th2;
                    }
                }
            } catch (Throwable th7) {
                th2 = th7;
            }
        } catch (IOException e2) {
            e = e2;
        }
        Log.e("MusicCut", "Music cut failed", e);
        if (mediaExtractor == null) {
            return false;
        }
        mediaExtractor.release();
        return false;
    }
}
