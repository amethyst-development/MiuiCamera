package com.xiaomi.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.xiaomi.mediacodec.MoviePlayer;
import com.xiaomi.mediacodec.MoviePlayer.MediaFrame;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import org.apache.poi.ss.util.IEEEDouble;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes6.dex */
public class AudioEncoder {
    private MiHWEncoder encodercallback;
    private FileOutputStream mAudioFile;
    private FileOutputStream outputStream;
    private MediaFormat encoderFormat = null;
    private MediaFormat outputencoderFormat = null;
    private MediaCodec encoder = null;
    private MediaCodec.BufferInfo info = null;
    private int perpcmsize = 0;
    private byte[] outByteBuffer = null;
    private int aacsamplerate = 4;
    private double recordTime = 0.0d;
    private int audioSamplerate = 0;
    private boolean initmediacodec = false;
    private boolean first_frame = false;
    private double last_pcm_timestamp = 0.0d;
    private long last_aac_timestamp = 0;

    private void addADtsHeader(byte[] bArr, int i10, int i11) {
        bArr[0] = -1;
        bArr[1] = -7;
        bArr[2] = (byte) (64 + (i11 << 2));
        bArr[3] = (byte) (128 + (i10 >> 11));
        bArr[4] = (byte) ((i10 & IEEEDouble.BIASED_EXPONENT_SPECIAL_VALUE) >> 3);
        bArr[5] = (byte) (((i10 & 7) << 5) + 31);
        bArr[6] = -4;
    }

    private int getADTSsamplerate(int i10) {
        switch (i10) {
            case 7350:
                return 12;
            case 8000:
                return 11;
            case 11025:
                return 10;
            case 12000:
                return 9;
            case AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND /* 16000 */:
                return 8;
            case 22050:
                return 7;
            case 24000:
                return 6;
            case 32000:
                return 5;
            case 44100:
            default:
                return 4;
            case OpusUtil.SAMPLE_RATE /* 48000 */:
                return 3;
            case 64000:
                return 2;
            case 88200:
                return 1;
            case 96000:
                return 0;
        }
    }

    public void SetEncoderDataCallback(MiHWEncoder miHWEncoder) {
        this.encodercallback = miHWEncoder;
    }

    public boolean encodecPcmToAAc(int i10, byte[] bArr, double d) {
        int iDequeueInputBuffer;
        MediaCodec mediaCodec;
        if (bArr == null || (mediaCodec = this.encoder) == null) {
            iDequeueInputBuffer = 0;
        } else {
            iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
            if (iDequeueInputBuffer >= 0) {
                ByteBuffer byteBuffer = this.encoder.getInputBuffers()[iDequeueInputBuffer];
                byteBuffer.clear();
                byteBuffer.put(bArr, 0, i10);
                this.encoder.queueInputBuffer(iDequeueInputBuffer, 0, i10, (long) (d * 1000.0d), 0);
            }
            int iDequeueOutputBuffer = this.encoder.dequeueOutputBuffer(this.info, 300L);
            if (iDequeueOutputBuffer == -2) {
                if (this.encodercallback != null) {
                    MediaFormat outputFormat = this.encoder.getOutputFormat();
                    this.outputencoderFormat = outputFormat;
                    this.encodercallback.addAudioFormat(outputFormat);
                } else {
                    Logg.LogI("MediaCodec.INFO_OUTPUT_FORMAT_CHANGED");
                }
            }
            while (iDequeueOutputBuffer >= 0) {
                try {
                    ByteBuffer byteBuffer2 = this.encoder.getOutputBuffers()[iDequeueOutputBuffer];
                    byteBuffer2.position(this.info.offset);
                    MediaCodec.BufferInfo bufferInfo = this.info;
                    byteBuffer2.limit(bufferInfo.offset + bufferInfo.size);
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer2.capacity());
                    byteBufferAllocate.clear();
                    byteBufferAllocate.position(this.info.offset);
                    int i11 = this.info.size;
                    byte[] bArr2 = new byte[i11];
                    byteBuffer2.get(bArr2, 0, i11);
                    byteBufferAllocate.put(bArr2, 0, this.info.size);
                    byteBufferAllocate.position(this.info.offset);
                    MediaCodec.BufferInfo bufferInfo2 = this.info;
                    byteBufferAllocate.limit(bufferInfo2.offset + bufferInfo2.size);
                    MoviePlayer.MediaFrame mediaFrame = new MoviePlayer().new MediaFrame();
                    mediaFrame.buffer = byteBufferAllocate;
                    MediaCodec.BufferInfo bufferInfo3 = new MediaCodec.BufferInfo();
                    mediaFrame.info = bufferInfo3;
                    MediaCodec.BufferInfo bufferInfo4 = this.info;
                    bufferInfo3.set(bufferInfo4.offset, bufferInfo4.size, bufferInfo4.presentationTimeUs, bufferInfo4.flags);
                    MediaCodec.BufferInfo bufferInfo5 = this.info;
                    if ((bufferInfo5.flags & 2) != 0) {
                        bufferInfo5.size = 0;
                        Logg.LogI("ignoring BUFFER_FLAG_CODEC_CONFIG");
                    }
                    MiHWEncoder miHWEncoder = this.encodercallback;
                    if (miHWEncoder != null && this.info.size != 0) {
                        miHWEncoder.addAudioFrame(mediaFrame);
                    }
                    this.encoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    iDequeueOutputBuffer = this.encoder.dequeueOutputBuffer(this.info, 0L);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return iDequeueInputBuffer >= 0;
    }

    public void initMediacodec(int i10) {
        try {
            if (this.initmediacodec) {
                Logg.LogI("AudioEncoder craete audio encoder initMediacodec has success");
                return;
            }
            this.aacsamplerate = getADTSsamplerate(i10);
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(MimeTypes.AUDIO_AAC, i10, 2);
            this.encoderFormat = mediaFormatCreateAudioFormat;
            mediaFormatCreateAudioFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, 96000);
            this.encoderFormat.setInteger("aac-profile", 2);
            this.encoderFormat.setInteger("max-input-size", 4096);
            this.encoder = MediaCodec.createEncoderByType(MimeTypes.AUDIO_AAC);
            this.info = new MediaCodec.BufferInfo();
            MediaCodec mediaCodec = this.encoder;
            if (mediaCodec == null) {
                Logg.LogI("craete encoder wrong");
                return;
            }
            this.recordTime = 0.0d;
            mediaCodec.configure(this.encoderFormat, (Surface) null, (MediaCrypto) null, 1);
            this.encoder.start();
            this.initmediacodec = true;
            Logg.LogI("craete audio encoder initMediacodec success");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void releaseMedicacodec() {
        MediaCodec mediaCodec = this.encoder;
        if (mediaCodec == null) {
            return;
        }
        try {
            this.recordTime = 0.0d;
            mediaCodec.stop();
            this.encoder.release();
            this.encoder = null;
            this.encoderFormat = null;
            this.info = null;
            this.initmediacodec = false;
            Logg.LogI("AudioEncoder end!!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
