package net.majorkernelpanic.streaming.audio;

import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.nio.ByteBuffer;
import miuix.animation.styles.ForegroundColorStyle;
import net.majorkernelpanic.streaming.rtp.AACLATMPacketizer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes7.dex */
public class AACStream extends AudioStream {
    private static final int[] AUDIO_SAMPLING_RATES = {96000, 88200, 64000, OpusUtil.SAMPLE_RATE, 44100, 32000, 24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 12000, 11025, 8000, 7350, -1, -1, -1};
    public static final String TAG = "AACStream";
    private int mAudioRecordBufferSize;
    private byte[] mSampleBuffer;
    private int mSamplingRateIndex;
    private String mSessionDescription = null;
    private AudioRecord mAudioRecord = null;

    public AACStream() {
        this.mPacketizer = new AACLATMPacketizer();
    }

    private MediaFormat createAudioFormat() {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, MimeTypes.AUDIO_AAC);
        mediaFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, this.mQuality.bitRate);
        mediaFormat.setInteger("channel-count", 1);
        mediaFormat.setInteger("sample-rate", this.mQuality.samplingRate);
        mediaFormat.setInteger("aac-profile", 2);
        mediaFormat.setInteger("max-input-size", this.mAudioRecordBufferSize);
        return mediaFormat;
    }

    @Override // net.majorkernelpanic.streaming.MediaStream, net.majorkernelpanic.streaming.Stream
    public synchronized void configure() throws IllegalStateException, IOException {
        try {
            super.configure();
            this.mQuality = AudioQuality.copyOf(this.mRequestedQuality);
            int i10 = 0;
            while (true) {
                int[] iArr = AUDIO_SAMPLING_RATES;
                if (i10 >= iArr.length) {
                    break;
                }
                if (iArr[i10] == this.mQuality.samplingRate) {
                    this.mSamplingRateIndex = i10;
                    break;
                }
                i10++;
            }
            if (i10 > 12) {
                this.mQuality.samplingRate = AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
                this.mSamplingRateIndex = 8;
            }
            this.mSessionDescription = "m=audio " + getDestinationPorts()[0] + " RTP/AVP 96\r\na=rtpmap:96 mpeg4-generic/" + this.mQuality.samplingRate + "\r\na=fmtp:96 streamtype=5; profile-level-id=15; mode=AAC-hbr; config=" + Integer.toHexString(((this.mSamplingRateIndex & 15) << 7) | ForegroundColorStyle.MIUIX_TOUCH_RECT_LOCATION_MODE_RELATIVE) + "; SizeLength=13; IndexLength=3; IndexDeltaLength=3;\r\n";
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // net.majorkernelpanic.streaming.MediaStream, net.majorkernelpanic.streaming.Stream
    public String getSessionDescription() throws IllegalStateException {
        String str = this.mSessionDescription;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("You need to call configure() first !");
    }

    @Override // net.majorkernelpanic.streaming.MediaStream, android.media.MediaCodec.Callback
    public synchronized void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        AudioRecord audioRecord;
        if (this.mMediaCodec != null && (audioRecord = this.mAudioRecord) != null) {
            int i11 = audioRecord.read(this.mSampleBuffer, 0, this.mAudioRecordBufferSize);
            if (i11 == -6) {
                Log.d(TAG, "ERROR_DEAD_OBJECT", new Object[0]);
                return;
            }
            if (i11 == 0) {
                Log.d(TAG, "END_OF_BUFFER", new Object[0]);
                return;
            }
            if (i11 == -3) {
                Log.d(TAG, "ERROR_INVALID_OPERATION", new Object[0]);
                return;
            }
            if (i11 == -2) {
                Log.d(TAG, "ERROR_BAD_VALUE", new Object[0]);
                return;
            }
            ByteBuffer inputBuffer = this.mMediaCodec.getInputBuffer(i10);
            if (inputBuffer != null) {
                inputBuffer.clear();
                inputBuffer.put(this.mSampleBuffer, 0, i11);
                this.mMediaCodec.queueInputBuffer(i10, 0, i11, System.nanoTime() / 1000, 0);
            }
        }
    }

    @Override // net.majorkernelpanic.streaming.MediaStream, net.majorkernelpanic.streaming.Stream
    public synchronized void start() throws IllegalStateException, IOException {
        if (!this.mStreaming) {
            super.configure();
            super.start();
        }
    }

    @Override // net.majorkernelpanic.streaming.MediaStream
    public void startStreaming() throws IOException {
        int minBufferSize = AudioRecord.getMinBufferSize(this.mQuality.samplingRate, 16, 2) * 2;
        this.mAudioRecordBufferSize = minBufferSize;
        this.mSampleBuffer = new byte[minBufferSize];
        this.mAudioRecord = new AudioRecord(1, this.mQuality.samplingRate, 16, 2, this.mAudioRecordBufferSize);
        MediaFormat mediaFormatCreateAudioFormat = createAudioFormat();
        Log.d(TAG, "startStreaming: " + mediaFormatCreateAudioFormat, new Object[0]);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(MimeTypes.AUDIO_AAC);
        this.mMediaCodec = mediaCodecCreateEncoderByType;
        mediaCodecCreateEncoderByType.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
        this.mAudioRecord.startRecording();
        HandlerThread handlerThread = new HandlerThread(TAG);
        this.mMediaCodecHandlerThread = handlerThread;
        handlerThread.start();
        this.mMediaCodec.setCallback(this, new Handler(this.mMediaCodecHandlerThread.getLooper()));
        this.mMediaCodec.start();
        ((AACLATMPacketizer) this.mPacketizer).setSamplingRate(this.mQuality.samplingRate);
        this.mPacketizer.start();
        this.mStreaming = true;
    }

    @Override // net.majorkernelpanic.streaming.MediaStream, net.majorkernelpanic.streaming.Stream
    public synchronized void stop() {
        if (this.mStreaming) {
            try {
                AudioRecord audioRecord = this.mAudioRecord;
                if (audioRecord != null) {
                    audioRecord.stop();
                    this.mAudioRecord.release();
                }
            } catch (Exception unused) {
            }
            super.stop();
        }
    }
}
