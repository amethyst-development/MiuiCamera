package com.xiaomi.mediacodec;

import A.C0589l2;
import A.C0644w3;
import K2.j;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.view.Surface;
import androidx.concurrent.futures.a;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.util.MimeTypes;
import com.xiaomi.mediacodec.MoviePlayer;
import com.xiaomi.mediacodec.MoviePlayer.MediaFrame;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.Queue;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes6.dex */
public class VideoEncoder {
    private static final int IFRAME_INTERVAL = 2;
    private static String TAG = "videoencoder";
    private String VIDEO_MIME_TYPE;
    private MediaCodec.Callback encoderCallback;
    private int mBitrate;
    private MediaCodec.BufferInfo mBufferInfo;
    private VideoEncoderCallBack mCallBack;
    private MediaCodec mEncoder;
    private int mFps;
    private int mHeight;
    private Surface mInputSurface;
    private MediaMuxer mMuxer;
    private FileOutputStream mOutputStream;
    private String mPath;
    private int mRotation;
    private int mWidth;
    private int mTrackIndex = -1;
    private int mAudioTrackIndex = -1;
    private boolean mMuxerStarted = false;
    private long mEncoderFrames = 0;
    private int mNum = 0;
    private boolean mDump = false;
    private String mDumpPath = "/sdcard/voip-data/dump.h264";
    private boolean mAsync = true;
    private Queue<MoviePlayer.MediaFrame> audioFrames = new LinkedList();
    private Queue<MoviePlayer.MediaFrame> videoFrames = new LinkedList();

    public interface VideoEncoderCallBack {
        void onVideoEncodedFrame(boolean z4);

        void onVideoEncoderEOF();

        void onVideoEncoderError(int i10);
    }

    public VideoEncoder(int i10, int i11, int i12, int i13, int i14, String str, String str2, VideoEncoderCallBack videoEncoderCallBack) {
        this.mBitrate = 0;
        this.mRotation = 0;
        this.VIDEO_MIME_TYPE = MimeTypes.VIDEO_H264;
        if (str2.equals("hevc")) {
            this.VIDEO_MIME_TYPE = MimeTypes.VIDEO_H265;
        } else {
            this.VIDEO_MIME_TYPE = MimeTypes.VIDEO_H264;
        }
        StringBuilder sbB = C0589l2.b(i10, i11, " video encoder setup with width ", " height ", " bitrate ");
        a.h(sbB, i13, " fps ", i12, " codecName ");
        sbB.append(str2);
        Logg.LogI(sbB.toString());
        this.mCallBack = videoEncoderCallBack;
        this.mWidth = i10;
        this.mHeight = i11;
        this.mFps = i12;
        this.mPath = str;
        this.mBitrate = i13;
        this.mRotation = i14;
        if (this.mDump) {
            try {
                this.mOutputStream = new FileOutputStream(this.mDumpPath);
            } catch (FileNotFoundException e) {
                Logg.LogI(" found exception at dump " + e);
            }
        }
        this.encoderCallback = new MediaCodec.Callback() { // from class: com.xiaomi.mediacodec.VideoEncoder.1
            @Override // android.media.MediaCodec.Callback
            public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
                Logg.LogE(" MediaCodec " + mediaCodec.getName() + " onError:" + codecException.toString() + codecException);
            }

            @Override // android.media.MediaCodec.Callback
            public void onInputBufferAvailable(MediaCodec mediaCodec, int i15) {
                Logg.LogI(" Input Buffer Avail");
            }

            @Override // android.media.MediaCodec.Callback
            public void onOutputBufferAvailable(MediaCodec mediaCodec, int i15, MediaCodec.BufferInfo bufferInfo) {
                if (VideoEncoder.this.mCallBack != null) {
                    VideoEncoder.this.mCallBack.onVideoEncodedFrame(true);
                }
                ByteBuffer outputBuffer = VideoEncoder.this.mEncoder.getOutputBuffer(i15);
                if (outputBuffer == null) {
                    throw new RuntimeException(C0644w3.i("couldn't fetch buffer at index ", i15));
                }
                if ((bufferInfo.flags & 2) != 0) {
                    bufferInfo.size = 0;
                }
                Logg.LogI("add video info.size " + bufferInfo.size + " time:" + bufferInfo.presentationTimeUs + "index:" + i15);
                if (bufferInfo.size != 0) {
                    VideoEncoder.access$208(VideoEncoder.this);
                    outputBuffer.position(bufferInfo.offset);
                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    if (VideoEncoder.this.mMuxerStarted) {
                        VideoEncoder.this.mMuxer.writeSampleData(VideoEncoder.this.mTrackIndex, outputBuffer, bufferInfo);
                    } else {
                        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(outputBuffer.capacity());
                        byteBufferAllocate.clear();
                        byteBufferAllocate.position(bufferInfo.offset);
                        int i16 = bufferInfo.size;
                        byte[] bArr = new byte[i16];
                        outputBuffer.get(bArr, 0, i16);
                        byteBufferAllocate.put(bArr, 0, bufferInfo.size);
                        byteBufferAllocate.position(bufferInfo.offset);
                        byteBufferAllocate.limit(bufferInfo.offset + bufferInfo.size);
                        bufferInfo2.set(bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
                        MoviePlayer.MediaFrame mediaFrame = new MoviePlayer().new MediaFrame();
                        mediaFrame.buffer = byteBufferAllocate;
                        mediaFrame.info = bufferInfo2;
                        VideoEncoder.this.videoFrames.add(mediaFrame);
                    }
                }
                VideoEncoder.this.mEncoder.releaseOutputBuffer(i15, false);
                if ((bufferInfo.flags & 4) == 0 || VideoEncoder.this.mCallBack == null) {
                    return;
                }
                Logg.LogI("encode EOF mEncoderNums " + VideoEncoder.this.mEncoderFrames);
                VideoEncoder.this.mCallBack.onVideoEncoderEOF();
                VideoEncoder.this.mTrackIndex = -1;
                if (VideoEncoder.this.mDump) {
                    try {
                        VideoEncoder.this.mOutputStream.close();
                    } catch (IOException e2) {
                        Logg.LogI(" found exception at dump " + e2);
                    }
                }
            }

            @Override // android.media.MediaCodec.Callback
            public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
                Logg.LogI("encoder Output Format changed " + mediaFormat);
                if (VideoEncoder.this.mTrackIndex >= 0) {
                    throw new RuntimeException("format changed twice");
                }
                VideoEncoder videoEncoder = VideoEncoder.this;
                videoEncoder.addMediaTrack(videoEncoder.mEncoder.getOutputFormat());
            }
        };
        setupEncoder();
    }

    public static /* synthetic */ long access$208(VideoEncoder videoEncoder) {
        long j10 = videoEncoder.mEncoderFrames;
        videoEncoder.mEncoderFrames = 1 + j10;
        return j10;
    }

    private void setupEncoder() {
        if (!this.mAsync) {
            this.mBufferInfo = new MediaCodec.BufferInfo();
        }
        Logg.LogI("GlUtil.mPictureRotation " + GlUtil.mPictureRotation);
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.VIDEO_MIME_TYPE, this.mWidth, this.mHeight);
        int i10 = this.mFps;
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        if (this.mBitrate <= 0) {
            this.mBitrate = this.mWidth * this.mHeight * 8;
        }
        mediaFormatCreateVideoFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, this.mBitrate);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", i10);
        mediaFormatCreateVideoFormat.setInteger("capture-rate", i10);
        mediaFormatCreateVideoFormat.setInteger("repeat-previous-frame-after", 1000000 / i10);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 2);
        StringBuilder sb2 = new StringBuilder(" video encoder setup with mwidth ");
        sb2.append(this.mWidth);
        sb2.append(" mheight ");
        sb2.append(this.mHeight);
        sb2.append(" mBitrate ");
        a.h(sb2, this.mBitrate, " frameRate ", i10, " codecName ");
        sb2.append(this.VIDEO_MIME_TYPE);
        Logg.LogI(sb2.toString());
        Logg.LogI(" set video encoder format " + mediaFormatCreateVideoFormat);
        try {
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(this.VIDEO_MIME_TYPE);
            this.mEncoder = mediaCodecCreateEncoderByType;
            mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            this.mInputSurface = this.mEncoder.createInputSurface();
            if (this.mAsync) {
                this.mEncoder.setCallback(this.encoderCallback);
            }
            Logg.LogI("create encoder and start path:" + this.mPath);
            this.mEncoder.start();
            MediaMuxer mediaMuxer = new MediaMuxer(this.mPath, 0);
            this.mMuxer = mediaMuxer;
            mediaMuxer.setOrientationHint(this.mRotation);
            float[] fArr = GlUtil.location;
            if (fArr != null) {
                this.mMuxer.setLocation(fArr[0], fArr[1]);
            }
        } catch (Exception e) {
            Logg.LogI("find exception at set up encoder:" + e);
            this.mCallBack.onVideoEncoderError(1);
            release();
        }
    }

    public void addMediaTrack(MediaFormat mediaFormat) {
        if (mediaFormat.getString(IMediaFormat.KEY_MIME).startsWith("audio/")) {
            this.mAudioTrackIndex = this.mMuxer.addTrack(mediaFormat);
        } else {
            this.mTrackIndex = this.mMuxer.addTrack(mediaFormat);
        }
        if (this.mTrackIndex != -1 && this.mAudioTrackIndex != -1 && !this.mMuxerStarted) {
            this.mMuxer.start();
            this.mMuxerStarted = true;
        }
        if (this.mMuxerStarted) {
            while (this.audioFrames.size() > 0) {
                MoviePlayer.MediaFrame mediaFramePeek = this.audioFrames.peek();
                Logg.LogI("track audio info.size " + mediaFramePeek.info.size + " time:" + mediaFramePeek.info.presentationTimeUs);
                this.mMuxer.writeSampleData(this.mAudioTrackIndex, mediaFramePeek.buffer, mediaFramePeek.info);
                this.audioFrames.remove();
            }
            while (this.videoFrames.size() > 0) {
                MoviePlayer.MediaFrame mediaFramePeek2 = this.videoFrames.peek();
                Logg.LogI("track video info.size " + mediaFramePeek2.info.size + " time:" + mediaFramePeek2.info.presentationTimeUs);
                this.mMuxer.writeSampleData(this.mTrackIndex, mediaFramePeek2.buffer, mediaFramePeek2.info);
                this.videoFrames.remove();
            }
        }
    }

    public void drainEncoder(boolean z4) {
        if (this.mAsync) {
            return;
        }
        if (z4) {
            Logg.LogI("sending EOS to encoder");
            this.mEncoder.signalEndOfInputStream();
        }
        while (true) {
            int iDequeueOutputBuffer = this.mEncoder.dequeueOutputBuffer(this.mBufferInfo, WorkRequest.MIN_BACKOFF_MILLIS);
            if (iDequeueOutputBuffer == -1) {
                Logg.LogI("MediaCodec.INFO_TRY_AGAIN_LATER");
                if (!z4) {
                    return;
                } else {
                    Logg.LogI("no output available, spinning to await EOS");
                }
            } else if (iDequeueOutputBuffer == -2) {
                Logg.LogI("MediaCodec.INFO_OUTPUT_FORMAT_CHANGED");
                if (this.mMuxerStarted) {
                    throw new RuntimeException("format changed twice");
                }
                MediaFormat outputFormat = this.mEncoder.getOutputFormat();
                Logg.LogI("encoder output format changed: " + outputFormat);
                this.mTrackIndex = this.mMuxer.addTrack(outputFormat);
                this.mMuxer.start();
                this.mMuxerStarted = true;
            } else if (iDequeueOutputBuffer < 0) {
                Logg.LogI("unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
            } else {
                ByteBuffer outputBuffer = this.mEncoder.getOutputBuffer(iDequeueOutputBuffer);
                if (outputBuffer == null) {
                    throw new RuntimeException(j.g(iDequeueOutputBuffer, "encoderOutputBuffer ", " was null"));
                }
                if ((this.mBufferInfo.flags & 2) != 0) {
                    Logg.LogI("ignoring BUFFER_FLAG_CODEC_CONFIG");
                    this.mBufferInfo.size = 0;
                }
                MediaCodec.BufferInfo bufferInfo = this.mBufferInfo;
                if (bufferInfo.size == 0) {
                    Logg.LogI("drainEncoder mBufferInfo: " + this.mBufferInfo.size);
                } else {
                    if (!this.mMuxerStarted) {
                        throw new RuntimeException("muxer hasn't started");
                    }
                    outputBuffer.position(bufferInfo.offset);
                    MediaCodec.BufferInfo bufferInfo2 = this.mBufferInfo;
                    outputBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                    this.mMuxer.writeSampleData(this.mTrackIndex, outputBuffer, this.mBufferInfo);
                    Logg.LogI("sent " + this.mBufferInfo.size + " bytes to muxer, ts=" + this.mBufferInfo.presentationTimeUs + " " + ((int) outputBuffer.get(0)) + " " + ((int) outputBuffer.get(1)) + " " + ((int) outputBuffer.get(2)) + " " + ((int) outputBuffer.get(3)) + " type " + (outputBuffer.get(4) & 31) + " mTrackIndex " + this.mTrackIndex + " mNum " + this.mNum);
                    this.mNum = this.mNum + 1;
                }
                this.mEncoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if ((this.mBufferInfo.flags & 4) != 0) {
                    if (this.mCallBack != null) {
                        Logg.LogI("encode EOF mEncoderNums " + this.mEncoderFrames);
                        this.mCallBack.onVideoEncoderEOF();
                    }
                    if (z4) {
                        Logg.LogI("end of stream reached");
                        return;
                    } else {
                        Logg.LogW("reached end of stream unexpectedly");
                        return;
                    }
                }
            }
        }
    }

    public void flush() {
        MediaCodec mediaCodec;
        MediaCodec mediaCodec2 = this.mEncoder;
        if (mediaCodec2 != null) {
            mediaCodec2.flush();
        }
        if (!this.mAsync || (mediaCodec = this.mEncoder) == null) {
            return;
        }
        mediaCodec.start();
    }

    public Surface getInputSurface() {
        return this.mInputSurface;
    }

    public void release() {
        Logg.LogI("releasing encoder objects");
        MediaCodec mediaCodec = this.mEncoder;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                this.mEncoder.release();
                this.mInputSurface.release();
                this.mBufferInfo = null;
            } catch (Exception unused) {
            }
            this.mEncoder = null;
        }
        if (this.mMuxer != null) {
            Logg.LogI("to stop muxter");
            try {
                this.mMuxer.stop();
                Logg.LogI("to release muxter");
                this.mMuxer.release();
                VideoEncoderCallBack videoEncoderCallBack = this.mCallBack;
                if (videoEncoderCallBack != null) {
                    videoEncoderCallBack.onVideoEncoderEOF();
                }
            } catch (Exception unused2) {
            }
            this.mMuxer = null;
        }
    }

    public void stopEncoder() {
        Logg.LogI("stopEncoder mAsync:" + this.mAsync);
        try {
            if (this.mAsync) {
                MediaCodec mediaCodec = this.mEncoder;
                if (mediaCodec != null) {
                    mediaCodec.signalEndOfInputStream();
                }
            } else {
                drainEncoder(true);
            }
        } catch (Exception unused) {
        }
    }

    public void writeAudioSample(MoviePlayer.MediaFrame mediaFrame) {
        if (!this.mMuxerStarted) {
            this.audioFrames.add(mediaFrame);
            return;
        }
        Logg.LogI("add audio info.size " + mediaFrame.info.size + " time:" + mediaFrame.info.presentationTimeUs);
        this.mMuxer.writeSampleData(this.mAudioTrackIndex, mediaFrame.buffer, mediaFrame.info);
    }
}
