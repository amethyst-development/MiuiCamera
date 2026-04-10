package com.miui.extravideoxmalgo.XiaomiAlgoVideoInterpolatorImp;

import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaMuxer;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes4.dex */
public class XiaomiMediaUtils {
    private XiaomiMediaUtils() {
    }

    private static void addVideoToTrack(MediaExtractor mediaExtractor, MediaMuxer mediaMuxer, int i10) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(mediaExtractor.getTrackFormat(mediaExtractor.getSampleTrackIndex()).getInteger("max-input-size"));
        byteBufferAllocate.position(0);
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        readBufferByExtractor(byteBufferAllocate, bufferInfo, mediaExtractor);
        while (bufferInfo.size > 0) {
            byteBufferAllocate.position(0);
            mediaMuxer.writeSampleData(i10, byteBufferAllocate, bufferInfo);
            if ((bufferInfo.flags & 4) != 0) {
                return;
            }
            mediaExtractor.advance();
            byteBufferAllocate.position(0);
            readBufferByExtractor(byteBufferAllocate, bufferInfo, mediaExtractor);
        }
    }

    public static long computePresentationTime(int i10, int i11) {
        return ((((long) i10) * 1000000) / ((long) i11)) + 132;
    }

    public static void dumpYuv(String str, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                try {
                    fileOutputStream2.write(bArr);
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (Exception unused) {
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream == null) {
                    } else {
                        fileOutputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused3) {
            }
        } catch (Exception unused4) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static MediaExtractor generateExtractor(String str) throws IOException {
        MediaExtractor mediaExtractor = new MediaExtractor();
        mediaExtractor.setDataSource(str);
        int i10 = 0;
        while (true) {
            if (i10 >= mediaExtractor.getTrackCount()) {
                break;
            }
            if (mediaExtractor.getTrackFormat(i10).getString(IMediaFormat.KEY_MIME).startsWith("video/")) {
                mediaExtractor.selectTrack(i10);
                break;
            }
            i10++;
        }
        return mediaExtractor;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    @SuppressLint({"PrintStackTrace"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int mixVideo(String str, String str2, String str3, int i10, Long l8) throws Throwable {
        MediaExtractor mediaExtractorGenerateExtractor;
        MediaExtractor mediaExtractor;
        MediaMuxer mediaMuxer = null;
        mediaExtractorGenerateExtractor = null;
        MediaExtractor mediaExtractorGenerateExtractor2 = null;
        mediaMuxer = null;
        try {
            MediaMuxer mediaMuxer2 = new MediaMuxer(str, 0);
            try {
                mediaMuxer2.setOrientationHint(i10);
                mediaExtractorGenerateExtractor = generateExtractor(str2);
                try {
                    mediaExtractorGenerateExtractor2 = generateExtractor(str3, l8);
                    int iAddTrack = mediaMuxer2.addTrack(mediaExtractorGenerateExtractor.getTrackFormat(mediaExtractorGenerateExtractor.getSampleTrackIndex()));
                    int iAddTrack2 = mediaMuxer2.addTrack(mediaExtractorGenerateExtractor2.getTrackFormat(mediaExtractorGenerateExtractor2.getSampleTrackIndex()));
                    mediaMuxer2.start();
                    addVideoToTrack(mediaExtractorGenerateExtractor, mediaMuxer2, iAddTrack);
                    addVideoToTrack(mediaExtractorGenerateExtractor2, mediaMuxer2, iAddTrack2);
                    mediaMuxer2.stop();
                    mediaMuxer2.release();
                    mediaExtractorGenerateExtractor.release();
                    mediaExtractorGenerateExtractor2.release();
                    return iAddTrack2;
                } catch (Exception e) {
                    e = e;
                    mediaExtractor = mediaExtractorGenerateExtractor2;
                    mediaMuxer = mediaMuxer2;
                    try {
                        e.printStackTrace();
                        if (mediaMuxer != null) {
                            mediaMuxer.stop();
                            mediaMuxer.release();
                        }
                        if (mediaExtractorGenerateExtractor != null) {
                            mediaExtractorGenerateExtractor.release();
                        }
                        if (mediaExtractor != null) {
                            mediaExtractor.release();
                        }
                        return -1;
                    } catch (Throwable th2) {
                        th = th2;
                        if (mediaMuxer != null) {
                            mediaMuxer.stop();
                            mediaMuxer.release();
                        }
                        if (mediaExtractorGenerateExtractor != null) {
                            mediaExtractorGenerateExtractor.release();
                        }
                        if (mediaExtractor != null) {
                            mediaExtractor.release();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    mediaExtractor = mediaExtractorGenerateExtractor2;
                    mediaMuxer = mediaMuxer2;
                    if (mediaMuxer != null) {
                    }
                    if (mediaExtractorGenerateExtractor != null) {
                    }
                    if (mediaExtractor != null) {
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                mediaExtractorGenerateExtractor = null;
                mediaExtractor = null;
            } catch (Throwable th4) {
                th = th4;
                mediaExtractorGenerateExtractor = null;
                mediaExtractor = null;
            }
        } catch (Exception e4) {
            e = e4;
            mediaExtractorGenerateExtractor = null;
            mediaExtractor = null;
        } catch (Throwable th5) {
            th = th5;
            mediaExtractorGenerateExtractor = null;
            mediaExtractor = null;
        }
    }

    @SuppressLint({"WrongConstant"})
    private static void readBufferByExtractor(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, MediaExtractor mediaExtractor) {
        bufferInfo.size = mediaExtractor.readSampleData(byteBuffer, 0);
        bufferInfo.presentationTimeUs = mediaExtractor.getSampleTime();
        bufferInfo.flags = mediaExtractor.getSampleFlags();
        bufferInfo.offset = 0;
    }

    private static MediaExtractor generateExtractor(String str, Long l8) throws IOException {
        MediaExtractor mediaExtractor = new MediaExtractor();
        mediaExtractor.setDataSource(str);
        int i10 = 0;
        while (true) {
            if (i10 >= mediaExtractor.getTrackCount()) {
                break;
            }
            if (mediaExtractor.getTrackFormat(i10).getString(IMediaFormat.KEY_MIME).startsWith("video/")) {
                mediaExtractor.selectTrack(i10);
                break;
            }
            i10++;
        }
        mediaExtractor.seekTo(l8.longValue(), 0);
        return mediaExtractor;
    }
}
