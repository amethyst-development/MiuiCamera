package net.majorkernelpanic.streaming.video;

import android.content.SharedPreferences;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.android.camera.log.Log;
import java.io.IOException;
import net.majorkernelpanic.streaming.MediaStream;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes7.dex */
public abstract class VideoStream extends MediaStream {
    protected static final String TAG = "VideoStream";
    protected Surface mInputSurface;
    protected VideoQuality mQuality;
    protected VideoQuality mRequestedQuality;
    protected SharedPreferences mSettings;

    public VideoStream() {
        VideoQuality videoQualityCopyOf = VideoQuality.copyOf(VideoQuality.DEFAULT_VIDEO_QUALITY);
        this.mRequestedQuality = videoQualityCopyOf;
        this.mQuality = VideoQuality.copyOf(videoQualityCopyOf);
        this.mSettings = null;
    }

    public abstract MediaFormat createVideoFormat();

    public Surface getInputSurface() {
        return this.mInputSurface;
    }

    public SharedPreferences getPreferences() {
        return this.mSettings;
    }

    @Override // net.majorkernelpanic.streaming.MediaStream, net.majorkernelpanic.streaming.Stream
    public abstract String getSessionDescription() throws IllegalStateException;

    public VideoQuality getVideoQuality() {
        return this.mQuality;
    }

    public void setPreferences(SharedPreferences sharedPreferences) {
        this.mSettings = sharedPreferences;
    }

    public void setVideoQuality(VideoQuality videoQuality) {
        this.mRequestedQuality = VideoQuality.copyOf(videoQuality);
    }

    @Override // net.majorkernelpanic.streaming.MediaStream, net.majorkernelpanic.streaming.Stream
    public synchronized void start() throws IllegalStateException, IOException {
        super.start();
        Log.d(TAG, "Stream configuration: FPS: " + this.mQuality.frameRate + " Width: " + this.mQuality.resX + " Height: " + this.mQuality.resY, new Object[0]);
    }

    @Override // net.majorkernelpanic.streaming.MediaStream
    public void startStreaming() throws IOException, RuntimeException {
        Log.d(TAG, "startStreaming: reuse mediacodec = " + this.mSharedMediaCodecMode, new Object[0]);
        if (this.mSharedMediaCodecMode) {
            this.mMediaCodec = null;
            this.mMediaCodecHandlerThread = null;
            this.mInputSurface = null;
        } else {
            MediaFormat mediaFormatCreateVideoFormat = createVideoFormat();
            Log.d(TAG, "startStreaming: " + mediaFormatCreateVideoFormat, new Object[0]);
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(mediaFormatCreateVideoFormat.getString(IMediaFormat.KEY_MIME));
            this.mMediaCodec = mediaCodecCreateEncoderByType;
            mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            Surface surfaceCreateInputSurface = this.mMediaCodec.createInputSurface();
            HandlerThread handlerThread = new HandlerThread(TAG);
            this.mMediaCodecHandlerThread = handlerThread;
            handlerThread.start();
            this.mMediaCodec.setCallback(this, new Handler(this.mMediaCodecHandlerThread.getLooper()));
            this.mMediaCodec.start();
            this.mInputSurface = surfaceCreateInputSurface;
        }
        this.mPacketizer.start();
        this.mStreaming = true;
    }
}
