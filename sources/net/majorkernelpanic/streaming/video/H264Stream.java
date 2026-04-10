package net.majorkernelpanic.streaming.video;

import android.content.SharedPreferences;
import android.media.MediaFormat;
import android.util.Base64;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.common.Scopes;
import com.xiaomi.onetrack.b.a;
import com.xiaomi.onetrack.util.ab;
import java.io.IOException;
import net.majorkernelpanic.streaming.hw.EncoderDebugger;
import net.majorkernelpanic.streaming.mp4.MP4Config;
import net.majorkernelpanic.streaming.rtp.AbstractPacketizer;
import net.majorkernelpanic.streaming.rtp.H264Packetizer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes7.dex */
public class H264Stream extends VideoStream {
    public static final String TAG = "H264Stream";
    private MP4Config mConfig;

    public H264Stream() {
        this.mPacketizer = new H264Packetizer();
    }

    private MP4Config testH264() throws UnsupportedOperationException {
        try {
            SharedPreferences sharedPreferences = this.mSettings;
            VideoQuality videoQuality = this.mQuality;
            EncoderDebugger encoderDebuggerDebug = EncoderDebugger.debug(sharedPreferences, videoQuality.resX, videoQuality.resY);
            return new MP4Config(encoderDebuggerDebug.getB64SPS(), encoderDebuggerDebug.getB64PPS(), (String) null);
        } catch (Exception unused) {
            Log.e(TAG, "Resolution not supported with the MediaCodec API.", new Object[0]);
            throw new UnsupportedOperationException("Resolution not supported with the MediaCodec API");
        }
    }

    @Override // net.majorkernelpanic.streaming.MediaStream, net.majorkernelpanic.streaming.Stream
    public synchronized void configure() throws IllegalStateException, IOException {
        super.configure();
        this.mQuality = VideoQuality.copyOf(this.mRequestedQuality);
        this.mConfig = testH264();
        Log.d(TAG, "SPS: " + this.mConfig.getB64SPS() + ", PPS: " + this.mConfig.getB64PPS(), new Object[0]);
    }

    @Override // net.majorkernelpanic.streaming.video.VideoStream
    public MediaFormat createVideoFormat() {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, MimeTypes.VIDEO_H264);
        mediaFormat.setInteger("width", this.mQuality.resX);
        mediaFormat.setInteger("height", this.mQuality.resY);
        mediaFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, this.mQuality.bitRate);
        mediaFormat.setInteger("frame-rate", this.mQuality.frameRate);
        mediaFormat.setInteger("color-format", 2130708361);
        mediaFormat.setFloat("i-frame-interval", 0.2f);
        mediaFormat.setInteger(Scopes.PROFILE, 2);
        mediaFormat.setInteger(a.d, 512);
        return mediaFormat;
    }

    @Override // net.majorkernelpanic.streaming.video.VideoStream, net.majorkernelpanic.streaming.MediaStream, net.majorkernelpanic.streaming.Stream
    public synchronized String getSessionDescription() throws IllegalStateException {
        if (this.mConfig == null) {
            throw new IllegalStateException("You need to call configure() first !");
        }
        return "m=video " + getDestinationPorts()[0] + " RTP/AVP 96\r\na=rtpmap:96 H264/90000\r\na=extmap:1 com.xiaomi.camera.rcs/112022\r\na=fmtp:96 packetization-mode=1;profile-level-id=" + this.mConfig.getProfileLevel() + ";sprop-parameter-sets=" + this.mConfig.getB64SPS() + ab.b + this.mConfig.getB64PPS() + ";\r\n";
    }

    @Override // net.majorkernelpanic.streaming.MediaStream, net.majorkernelpanic.streaming.Stream
    public void setHdrExtData(byte[] bArr) {
        AbstractPacketizer abstractPacketizer = this.mPacketizer;
        if (abstractPacketizer != null) {
            abstractPacketizer.setHdrExtData(bArr);
        }
    }

    @Override // net.majorkernelpanic.streaming.video.VideoStream, net.majorkernelpanic.streaming.MediaStream, net.majorkernelpanic.streaming.Stream
    public synchronized void start() throws IllegalStateException, IOException {
        if (!this.mStreaming) {
            super.configure();
            ((H264Packetizer) this.mPacketizer).setStreamParameters(Base64.decode(this.mConfig.getB64PPS(), 2), Base64.decode(this.mConfig.getB64SPS(), 2));
            super.start();
        }
    }
}
