package com.xiaomi.fenshen;

import A.W;
import Mf.f;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.system.Os;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.Queue;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes5.dex */
class VideoRecorder {
    private static final String TAG = "VideoRecorder";
    private static boolean isDebug = Log.isLoggable(TAG, 3);
    private MediaCodec.Callback audioCallback;
    private MediaCodec audioEncoder;
    private HandlerThread handleThread;
    private Handler handler;
    private int height;
    private Surface inputSurface;
    private MediaMuxer muxer;
    private boolean muxerStarted;
    public long nativeRecorder;
    private Date startTime;
    private String vcodecType;
    private MediaCodec.Callback videoCallback;
    private MediaCodec videoEncoder;
    private FileDescriptor videoFd;
    private String videoPath;
    private int width;
    private boolean withAudio = false;
    private boolean useAsync = true;
    private boolean isFd = false;
    private int audioTrack = -1;
    private int videoTrack = -1;
    public int videoBufferCount = 0;
    public int audioBufferCount = 0;
    private Queue<MediaFrame> inAudioFrames = new LinkedList();
    private Queue<MediaFrame> outAudioFrames = new LinkedList();
    private Queue<MediaFrame> outvideoFrames = new LinkedList();

    public class MediaFrame {
        public ByteBuffer buffer;
        public MediaCodec.BufferInfo info;

        public MediaFrame() {
        }
    }

    public class RecordHandler extends Handler {
        public static final int MSG_AUDIO_EOS = 4;
        public static final int MSG_AUDIO_FORMAT = 2;
        public static final int MSG_DRAW_FRAME = 5;
        public static final int MSG_VIDEO_EOS = 3;
        public static final int MSG_VIDEO_FORMAT = 1;

        public RecordHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                Log.i(VideoRecorder.TAG, "got msg: video format");
                return;
            }
            if (i10 == 2) {
                Log.i(VideoRecorder.TAG, "got msg: audio format");
                return;
            }
            if (i10 == 3) {
                Log.i(VideoRecorder.TAG, "got msg: video EOS");
                VideoRecorder.this.stopRecorder(message.what);
            } else if (i10 == 4) {
                Log.i(VideoRecorder.TAG, "got msg: audio EOS");
                VideoRecorder.this.stopRecorder(message.what);
            } else {
                if (i10 != 5) {
                    return;
                }
                Log.i(VideoRecorder.TAG, "got msg: draw frame");
            }
        }
    }

    public VideoRecorder() {
        HandlerThread handlerThread = new HandlerThread("record-thread");
        this.handleThread = handlerThread;
        handlerThread.start();
        this.handler = new RecordHandler(this.handleThread.getLooper());
        Log.i(TAG, "construct VideoRecorder");
    }

    private void encodeAudio(int i10, byte[] bArr, long j10) {
        int iDequeueOutputBuffer;
        MediaCodec mediaCodec;
        int iDequeueInputBuffer;
        if (bArr != null && (mediaCodec = this.audioEncoder) != null && (iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L)) >= 0) {
            ByteBuffer inputBuffer = this.audioEncoder.getInputBuffer(iDequeueInputBuffer);
            inputBuffer.clear();
            inputBuffer.put(bArr, 0, i10);
            inputBuffer.flip();
            this.audioEncoder.queueInputBuffer(iDequeueInputBuffer, 0, i10, j10, 0);
        }
        while (true) {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            iDequeueOutputBuffer = this.audioEncoder.dequeueOutputBuffer(bufferInfo, 1000L);
            Log.i(TAG, "audio out index: " + iDequeueOutputBuffer);
            if (iDequeueOutputBuffer != -2) {
                if (iDequeueOutputBuffer < 0) {
                    break;
                }
            } else {
                addTrack(this.audioEncoder.getOutputFormat());
                Log.i(TAG, "audio INFO_OUTPUT_FORMAT_CHANGED");
            }
            if ((bufferInfo.flags & 2) != 0) {
                Log.i(TAG, "audio BUFFER_FLAG_CODEC_CONFIG");
                bufferInfo.size = 0;
            }
            if ((bufferInfo.flags & 4) != 0) {
                Log.i(TAG, "audio got EOS");
                this.handler.sendMessage(this.handler.obtainMessage(4));
            }
            if (bufferInfo.size > 0) {
                ByteBuffer outputBuffer = this.audioEncoder.getOutputBuffer(iDequeueOutputBuffer);
                int i11 = this.audioTrack;
                if (i11 >= 0) {
                    this.muxer.writeSampleData(i11, outputBuffer, bufferInfo);
                    this.audioEncoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                } else {
                    MediaFrame mediaFrame = new MediaFrame();
                    mediaFrame.buffer = ByteBuffer.allocate(bufferInfo.size);
                    int i12 = bufferInfo.size;
                    byte[] bArr2 = new byte[i12];
                    outputBuffer.get(bArr2, 0, i12);
                    mediaFrame.buffer.put(bArr2, 0, bufferInfo.size);
                    mediaFrame.buffer.position(bufferInfo.offset);
                    mediaFrame.buffer.limit(bufferInfo.offset + bufferInfo.size);
                    mediaFrame.info = bufferInfo;
                    this.outAudioFrames.add(mediaFrame);
                }
            }
        }
        if (iDequeueOutputBuffer == -1) {
            Log.i(TAG, "audio INFO_TRY_AGAIN_LATER");
        }
    }

    private void setAudioCallback() {
        MediaCodec.Callback callback = new MediaCodec.Callback() { // from class: com.xiaomi.fenshen.VideoRecorder.2
            @Override // android.media.MediaCodec.Callback
            public void onError(@NonNull MediaCodec mediaCodec, @NonNull MediaCodec.CodecException codecException) {
                Log.i(VideoRecorder.TAG, "Audio onError: " + codecException.toString());
            }

            @Override // android.media.MediaCodec.Callback
            public void onInputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10) {
                if (VideoRecorder.isDebug) {
                    StringBuilder sbG = f.g(i10, "Audio onInputBufferAvailable idx ", " inQueue ");
                    sbG.append(VideoRecorder.this.inAudioFrames.size());
                    Log.d(VideoRecorder.TAG, sbG.toString());
                }
                ByteBuffer inputBuffer = mediaCodec.getInputBuffer(i10);
                if (VideoRecorder.this.inAudioFrames.size() > 0) {
                    MediaFrame mediaFrame = (MediaFrame) VideoRecorder.this.inAudioFrames.poll();
                    if (VideoRecorder.this.inAudioFrames.size() == 0) {
                        mediaFrame.info.flags = 4;
                        Log.i(VideoRecorder.TAG, "input audio EOS frame");
                    }
                    MediaCodec.BufferInfo bufferInfo = mediaFrame.info;
                    int i11 = bufferInfo.size;
                    long j10 = bufferInfo.presentationTimeUs;
                    int i12 = bufferInfo.flags;
                    inputBuffer.put(mediaFrame.buffer);
                    mediaCodec.queueInputBuffer(i10, 0, i11, j10, i12);
                    if (VideoRecorder.isDebug) {
                        Log.d(VideoRecorder.TAG, "Audio queueInputBuffer size " + i11 + " ts " + j10 + " flag " + i12);
                    }
                }
            }

            @Override // android.media.MediaCodec.Callback
            public void onOutputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10, @NonNull MediaCodec.BufferInfo bufferInfo) {
                if (VideoRecorder.isDebug) {
                    StringBuilder sbG = f.g(i10, "Audio onOutputBufferAvailable ", " size ");
                    sbG.append(bufferInfo.size);
                    sbG.append(" offset ");
                    sbG.append(bufferInfo.offset);
                    sbG.append(" ts ");
                    sbG.append(bufferInfo.presentationTimeUs);
                    sbG.append(" flag ");
                    sbG.append(bufferInfo.flags);
                    sbG.append(" count ");
                    W.l(sbG, VideoRecorder.TAG, VideoRecorder.this.audioBufferCount);
                }
                int i11 = bufferInfo.flags;
                if ((i11 & 4) != 0) {
                    Log.i(VideoRecorder.TAG, "Audio got EOS");
                    VideoRecorder.this.handler.sendMessage(VideoRecorder.this.handler.obtainMessage(4));
                    mediaCodec.releaseOutputBuffer(i10, false);
                    return;
                }
                if ((i11 & 2) != 0) {
                    Log.i(VideoRecorder.TAG, "Audio got BUFFER_FLAG_CODEC_CONFIG");
                    bufferInfo.size = 0;
                }
                if ((bufferInfo.flags & 1) != 0) {
                    Log.i(VideoRecorder.TAG, "Audio got BUFFER_FLAG_KEY_FRAME");
                }
                if (bufferInfo.size > 0) {
                    ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i10);
                    if (VideoRecorder.this.muxerStarted) {
                        VideoRecorder.this.muxer.writeSampleData(VideoRecorder.this.audioTrack, outputBuffer, bufferInfo);
                        if (VideoRecorder.isDebug) {
                            StringBuilder sb2 = new StringBuilder("Audio writeSampleData info.ts ");
                            sb2.append(bufferInfo.presentationTimeUs);
                            sb2.append(" size ");
                            W.l(sb2, VideoRecorder.TAG, bufferInfo.size);
                        }
                    } else {
                        MediaFrame mediaFrame = VideoRecorder.this.new MediaFrame();
                        mediaFrame.buffer = ByteBuffer.allocate(bufferInfo.size);
                        int i12 = bufferInfo.size;
                        byte[] bArr = new byte[i12];
                        outputBuffer.get(bArr, 0, i12);
                        mediaFrame.buffer.put(bArr, 0, bufferInfo.size);
                        mediaFrame.buffer.position(bufferInfo.offset);
                        mediaFrame.buffer.limit(bufferInfo.offset + bufferInfo.size);
                        mediaFrame.info = bufferInfo;
                        VideoRecorder.this.outAudioFrames.add(mediaFrame);
                    }
                    VideoRecorder.this.audioBufferCount++;
                    if (VideoRecorder.isDebug) {
                        StringBuilder sb3 = new StringBuilder("Audio getOutputBuffer size ");
                        sb3.append(bufferInfo.size);
                        sb3.append(" ts ");
                        sb3.append(bufferInfo.presentationTimeUs);
                        sb3.append(" flag ");
                        W.l(sb3, VideoRecorder.TAG, bufferInfo.flags);
                    }
                }
                mediaCodec.releaseOutputBuffer(i10, false);
            }

            @Override // android.media.MediaCodec.Callback
            public void onOutputFormatChanged(@NonNull MediaCodec mediaCodec, @NonNull MediaFormat mediaFormat) {
                Log.i(VideoRecorder.TAG, "Audio onOutputFormatChanged: " + mediaFormat.toString());
                if (VideoRecorder.this.audioTrack < 0) {
                    VideoRecorder.this.addTrack(mediaFormat);
                }
            }
        };
        this.audioCallback = callback;
        this.audioEncoder.setCallback(callback, this.handler);
    }

    private void setVideoCallback() {
        MediaCodec.Callback callback = new MediaCodec.Callback() { // from class: com.xiaomi.fenshen.VideoRecorder.1
            @Override // android.media.MediaCodec.Callback
            public void onError(@NonNull MediaCodec mediaCodec, @NonNull MediaCodec.CodecException codecException) {
                Log.i(VideoRecorder.TAG, "video onError: " + codecException.toString());
            }

            @Override // android.media.MediaCodec.Callback
            public void onInputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10) {
                Log.i(VideoRecorder.TAG, "Video onInputBufferAvailable");
            }

            @Override // android.media.MediaCodec.Callback
            public void onOutputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10, @NonNull MediaCodec.BufferInfo bufferInfo) {
                if (VideoRecorder.isDebug) {
                    StringBuilder sb2 = new StringBuilder("tid ");
                    sb2.append(Os.gettid());
                    sb2.append(" Video onOutputBufferAvailable ");
                    sb2.append(i10);
                    sb2.append(" size ");
                    sb2.append(bufferInfo.size);
                    sb2.append(" offset ");
                    sb2.append(bufferInfo.offset);
                    sb2.append(" ts ");
                    sb2.append(bufferInfo.presentationTimeUs);
                    sb2.append(" flag ");
                    sb2.append(bufferInfo.flags);
                    sb2.append(" count ");
                    W.l(sb2, VideoRecorder.TAG, VideoRecorder.this.videoBufferCount);
                }
                int i11 = bufferInfo.flags;
                if ((i11 & 4) != 0) {
                    Log.i(VideoRecorder.TAG, "Video got EOS");
                    VideoRecorder.this.handler.sendMessage(VideoRecorder.this.handler.obtainMessage(3));
                    mediaCodec.releaseOutputBuffer(i10, false);
                    return;
                }
                if ((i11 & 2) != 0) {
                    Log.i(VideoRecorder.TAG, "Video got BUFFER_FLAG_CODEC_CONFIG");
                    bufferInfo.size = 0;
                }
                if ((bufferInfo.flags & 1) != 0) {
                    Log.i(VideoRecorder.TAG, "Video got BUFFER_FLAG_KEY_FRAME");
                }
                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i10);
                if (bufferInfo.size > 0) {
                    if (VideoRecorder.this.muxerStarted) {
                        VideoRecorder.this.muxer.writeSampleData(VideoRecorder.this.videoTrack, outputBuffer, bufferInfo);
                        if (VideoRecorder.isDebug) {
                            StringBuilder sb3 = new StringBuilder("Video writeSampleData info.flag ");
                            sb3.append(bufferInfo.flags);
                            sb3.append(" info.ts ");
                            sb3.append(bufferInfo.presentationTimeUs);
                            sb3.append(" size ");
                            W.l(sb3, VideoRecorder.TAG, bufferInfo.size);
                        }
                    } else {
                        MediaFrame mediaFrame = VideoRecorder.this.new MediaFrame();
                        mediaFrame.buffer = outputBuffer;
                        mediaFrame.info = bufferInfo;
                        VideoRecorder.this.outvideoFrames.add(mediaFrame);
                        Log.i(VideoRecorder.TAG, "queue video");
                    }
                    VideoRecorder.this.videoBufferCount++;
                }
                mediaCodec.releaseOutputBuffer(i10, false);
                if (VideoRecorder.isDebug) {
                    Log.d(VideoRecorder.TAG, "Video releaseOutputBuffer size " + bufferInfo.size + " oidx " + i10);
                }
            }

            @Override // android.media.MediaCodec.Callback
            public void onOutputFormatChanged(@NonNull MediaCodec mediaCodec, @NonNull MediaFormat mediaFormat) {
                Log.i(VideoRecorder.TAG, "video onOutputFormatChanged: " + mediaFormat.toString());
                if (VideoRecorder.this.videoTrack < 0) {
                    VideoRecorder.this.addTrack(mediaFormat);
                }
            }
        };
        this.videoCallback = callback;
        this.videoEncoder.setCallback(callback, this.handler);
    }

    public void addAudioFrame(byte[] bArr, int i10, long j10) {
        MediaFrame mediaFrame = new MediaFrame();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        mediaFrame.buffer = byteBufferAllocate;
        byteBufferAllocate.put(bArr, 0, i10);
        mediaFrame.buffer.flip();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        mediaFrame.info = bufferInfo;
        bufferInfo.set(0, i10, j10, 0);
        this.inAudioFrames.add(mediaFrame);
        Log.i(TAG, "native->java audio data size " + bArr.length + " inQueue " + this.inAudioFrames.size());
    }

    public void addTrack(MediaFormat mediaFormat) {
        if (mediaFormat.getString(IMediaFormat.KEY_MIME).startsWith("audio/")) {
            this.audioTrack = this.muxer.addTrack(mediaFormat);
            Log.i(TAG, "add audio track " + this.audioTrack);
        } else {
            this.videoTrack = this.muxer.addTrack(mediaFormat);
            Log.i(TAG, "add video track " + this.videoTrack);
        }
        if (this.withAudio) {
            if (this.videoTrack != -1 && this.audioTrack != -1 && !this.muxerStarted) {
                this.muxer.start();
                this.muxerStarted = true;
                Log.i(TAG, "muxer started");
                this.startTime = Calendar.getInstance().getTime();
            }
        } else if (this.videoTrack != -1 && !this.muxerStarted) {
            this.muxer.start();
            this.muxerStarted = true;
            this.startTime = Calendar.getInstance().getTime();
            Log.i(TAG, "muxer started");
        }
        if (this.muxerStarted) {
            while (this.outvideoFrames.size() > 0) {
                MediaFrame mediaFramePoll = this.outvideoFrames.poll();
                this.muxer.writeSampleData(this.videoTrack, mediaFramePoll.buffer, mediaFramePoll.info);
                Log.i(TAG, "Video writeSampleData info.ts " + mediaFramePoll.info.presentationTimeUs + " size " + mediaFramePoll.info.size + " queue size " + this.outvideoFrames.size());
            }
            while (this.outAudioFrames.size() > 0) {
                MediaFrame mediaFramePoll2 = this.outAudioFrames.poll();
                this.muxer.writeSampleData(this.audioTrack, mediaFramePoll2.buffer, mediaFramePoll2.info);
                Log.i(TAG, "Audio writeSampleData info.ts " + mediaFramePoll2.info.presentationTimeUs + " size " + mediaFramePoll2.info.size + " queue size " + this.outAudioFrames.size());
            }
        }
    }

    public void createAudioEncoder() {
        if (this.withAudio) {
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(MimeTypes.AUDIO_AAC, 44100, 1);
            mediaFormatCreateAudioFormat.setString(IMediaFormat.KEY_MIME, MimeTypes.AUDIO_AAC);
            mediaFormatCreateAudioFormat.setInteger("aac-profile", 44100);
            mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
            mediaFormatCreateAudioFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, 128000);
            mediaFormatCreateAudioFormat.setInteger("channel-count", 1);
            mediaFormatCreateAudioFormat.setInteger("is-adts", 0);
            mediaFormatCreateAudioFormat.setByteBuffer("csd-0", ByteBuffer.wrap(new byte[]{18, 18}));
            try {
                this.audioEncoder = MediaCodec.createEncoderByType(MimeTypes.AUDIO_AAC);
                setAudioCallback();
                this.audioEncoder.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            } catch (IOException e) {
                Log.i(TAG, "create audio encoder failed!");
                e.printStackTrace();
            }
            Log.i(TAG, "created audio encoder!");
        }
    }

    public void createVideoEncoder(int i10, int i11, String str, long j10) {
        this.width = i10;
        this.height = i11;
        int i12 = i10 * i11 * 32;
        this.vcodecType = str;
        this.nativeRecorder = j10;
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, i10, i11);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, i12);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
        mediaFormatCreateVideoFormat.setInteger("capture-rate", 30);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
        try {
            this.videoEncoder = MediaCodec.createEncoderByType(str);
            if (this.useAsync) {
                setVideoCallback();
            }
            this.videoEncoder.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            this.inputSurface = this.videoEncoder.createInputSurface();
            Log.i(TAG, "created video encoder!");
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            if (this.isFd) {
                this.muxer = new MediaMuxer(this.videoFd, 0);
                Log.i(TAG, "created MediaMuxer with fd!");
            } else {
                this.muxer = new MediaMuxer(this.videoPath, 0);
                Log.i(TAG, "created MediaMuxer with path " + this.videoPath);
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void enableAudio() {
        this.withAudio = true;
        Log.i(TAG, "enable audio");
    }

    public void encodeVideo(int i10) {
        Log.i(TAG, "queue video buffer");
    }

    public void finalize() {
        Log.i(TAG, "destruct VideoRecorder");
    }

    public Surface getSurface() {
        return this.inputSurface;
    }

    public native void nativeDrawFrame(long j10);

    public native void notifySaved(int i10);

    public void setVideoFd(FileDescriptor fileDescriptor) {
        this.videoFd = fileDescriptor;
        this.isFd = true;
    }

    public void setVideoPath(String str) {
        this.videoPath = str;
        this.isFd = false;
    }

    public void signalEOS() {
        this.videoEncoder.signalEndOfInputStream();
        Log.i(TAG, "signal EOS to video encoder");
    }

    public void startRecorder() {
        MediaCodec mediaCodec;
        MediaCodec mediaCodec2 = this.videoEncoder;
        if (mediaCodec2 != null) {
            mediaCodec2.start();
            Log.i(TAG, "video encoder started");
        }
        if (this.withAudio && (mediaCodec = this.audioEncoder) != null) {
            mediaCodec.start();
            Log.i(TAG, "audio encoder started");
        }
        Log.i(TAG, "start audio & video encoder");
    }

    public void stopRecorder(int i10) {
        MediaMuxer mediaMuxer;
        if (!this.withAudio) {
            this.videoEncoder.stop();
            this.videoEncoder.release();
            this.videoEncoder = null;
            MediaMuxer mediaMuxer2 = this.muxer;
            if (mediaMuxer2 != null) {
                mediaMuxer2.stop();
                this.muxer.release();
                this.muxer = null;
                Log.i(TAG, "muxer stop");
                long time = Calendar.getInstance().getTime().getTime() - this.startTime.getTime();
                Log.i(TAG, "video_saved " + time);
                notifySaved((int) time);
                return;
            }
            return;
        }
        if (i10 == 3) {
            this.videoEncoder.stop();
            this.videoEncoder.release();
            this.videoEncoder = null;
            Log.i(TAG, "stop video encoder");
        }
        if (i10 == 4) {
            this.audioEncoder.stop();
            this.audioEncoder.release();
            this.audioEncoder = null;
            Log.i(TAG, "stop audio encoder");
        }
        if (this.videoEncoder == null && this.audioEncoder == null && (mediaMuxer = this.muxer) != null) {
            mediaMuxer.stop();
            this.muxer.release();
            this.muxer = null;
            Log.i(TAG, "stop muxer");
            long time2 = Calendar.getInstance().getTime().getTime() - this.startTime.getTime();
            Log.i(TAG, "video_saved " + time2);
            notifySaved((int) time2);
        }
    }
}
