package net.majorkernelpanic.streaming;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import net.majorkernelpanic.streaming.audio.AudioQuality;
import net.majorkernelpanic.streaming.audio.AudioStream;
import net.majorkernelpanic.streaming.video.VideoQuality;
import net.majorkernelpanic.streaming.video.VideoStream;

/* JADX INFO: loaded from: classes7.dex */
public class Session {
    public static final int ERROR_CONFIGURATION_NOT_SUPPORTED = 0;
    public static final int ERROR_OTHER = 2;
    public static final int ERROR_UNKNOWN_HOST = 1;
    public static final int STREAM_AUDIO = 0;
    public static final int STREAM_VIDEO = 1;
    public static final String TAG = "Session";
    private Callback mCallback;
    private String mDestination;
    private final Handler mHandler;
    private final Handler mMainHandler;
    private String mOrigin;
    private final long mTimestamp;
    private int mTimeToLive = 64;
    private int mSoTimeout = 0;
    private AudioStream mAudioStream = null;
    private VideoStream mVideoStream = null;
    private final Runnable mUpdateBitrate = new Runnable() { // from class: net.majorkernelpanic.streaming.Session.9
        @Override // java.lang.Runnable
        public void run() {
            if (!Session.this.isStreaming()) {
                Session.this.postBitRate(0L);
                return;
            }
            Session session = Session.this;
            session.postBitRate(session.getBitrate());
            Session.this.mHandler.postDelayed(Session.this.mUpdateBitrate, 500L);
        }
    };

    public interface Callback {
        void onBitrateUpdate(long j10);

        void onSessionConfigured();

        void onSessionError(int i10, int i11, Exception exc);

        void onSessionStarted();

        void onSessionStopped();
    }

    public Session() {
        HandlerThread handlerThread = new HandlerThread("net.majorkernelpanic.streaming.Session");
        handlerThread.start();
        this.mHandler = new Handler(handlerThread.getLooper());
        this.mMainHandler = new Handler(Looper.getMainLooper());
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = jCurrentTimeMillis / 1000;
        this.mTimestamp = (((jCurrentTimeMillis - (j10 * 1000)) >> 32) / 1000) & (j10 << 32);
        this.mOrigin = "127.0.0.1";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postBitRate(final long j10) {
        this.mMainHandler.post(new Runnable() { // from class: net.majorkernelpanic.streaming.Session.8
            @Override // java.lang.Runnable
            public void run() {
                if (Session.this.mCallback != null) {
                    Session.this.mCallback.onBitrateUpdate(j10);
                }
            }
        });
    }

    private void postError(final int i10, final int i11, final Exception exc) {
        this.mMainHandler.post(new Runnable() { // from class: net.majorkernelpanic.streaming.Session.7
            @Override // java.lang.Runnable
            public void run() {
                if (Session.this.mCallback != null) {
                    Session.this.mCallback.onSessionError(i10, i11, exc);
                }
            }
        });
    }

    private void postSessionConfigured() {
        this.mMainHandler.post(new Runnable() { // from class: net.majorkernelpanic.streaming.Session.4
            @Override // java.lang.Runnable
            public void run() {
                if (Session.this.mCallback != null) {
                    Session.this.mCallback.onSessionConfigured();
                }
            }
        });
    }

    private void postSessionStarted() {
        this.mMainHandler.post(new Runnable() { // from class: net.majorkernelpanic.streaming.Session.5
            @Override // java.lang.Runnable
            public void run() {
                if (Session.this.mCallback != null) {
                    Session.this.mCallback.onSessionStarted();
                }
            }
        });
    }

    private void postSessionStopped() {
        this.mMainHandler.post(new Runnable() { // from class: net.majorkernelpanic.streaming.Session.6
            @Override // java.lang.Runnable
            public void run() {
                if (Session.this.mCallback != null) {
                    Session.this.mCallback.onSessionStopped();
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void syncStop(int i10) {
        Stream stream = i10 == 0 ? this.mAudioStream : this.mVideoStream;
        if (stream != null) {
            stream.stop();
        }
    }

    public void addAudioTrack(AudioStream audioStream) {
        removeAudioTrack();
        this.mAudioStream = audioStream;
    }

    public void addVideoTrack(VideoStream videoStream) {
        removeVideoTrack();
        this.mVideoStream = videoStream;
    }

    public void configure() {
        this.mHandler.post(new Runnable() { // from class: net.majorkernelpanic.streaming.Session.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Session.this.syncConfigure();
                } catch (Exception unused) {
                }
            }
        });
    }

    public AudioStream getAudioTrack() {
        return this.mAudioStream;
    }

    public long getBitrate() {
        AudioStream audioStream = this.mAudioStream;
        long bitrate = audioStream != null ? audioStream.getBitrate() : 0L;
        VideoStream videoStream = this.mVideoStream;
        return videoStream != null ? bitrate + videoStream.getBitrate() : bitrate;
    }

    public Callback getCallback() {
        return this.mCallback;
    }

    public String getDestination() {
        return this.mDestination;
    }

    public String getSessionDescription() {
        StringBuilder sb2 = new StringBuilder("v=0\r\n");
        if (this.mDestination == null) {
            throw new IllegalStateException("setDestination() has not been called !");
        }
        sb2.append("o=- " + this.mTimestamp + " " + this.mTimestamp + " IN IP4 " + this.mOrigin + "\r\n");
        sb2.append("s=Unnamed\r\ni=N/A\r\n");
        StringBuilder sb3 = new StringBuilder("c=IN IP4 ");
        sb3.append(this.mDestination);
        sb3.append("\r\n");
        sb2.append(sb3.toString());
        sb2.append("t=0 0\r\na=recvonly\r\n");
        AudioStream audioStream = this.mAudioStream;
        if (audioStream != null) {
            sb2.append(audioStream.getSessionDescription());
            sb2.append("a=control:trackID=0\r\n");
        }
        VideoStream videoStream = this.mVideoStream;
        if (videoStream != null) {
            sb2.append(videoStream.getSessionDescription());
            sb2.append("a=control:trackID=1\r\n");
        }
        return sb2.toString();
    }

    public int getSoTimeout() {
        return this.mSoTimeout;
    }

    public Stream getTrack(int i10) {
        return i10 == 0 ? this.mAudioStream : this.mVideoStream;
    }

    public VideoStream getVideoTrack() {
        return this.mVideoStream;
    }

    public boolean isStreaming() {
        VideoStream videoStream;
        AudioStream audioStream = this.mAudioStream;
        return (audioStream != null && audioStream.isStreaming()) || ((videoStream = this.mVideoStream) != null && videoStream.isStreaming());
    }

    public void release() {
        removeAudioTrack();
        removeVideoTrack();
        this.mHandler.getLooper().quit();
    }

    public void removeAudioTrack() {
        AudioStream audioStream = this.mAudioStream;
        if (audioStream != null) {
            audioStream.stop();
            this.mAudioStream = null;
        }
    }

    public void removeVideoTrack() {
        VideoStream videoStream = this.mVideoStream;
        if (videoStream != null) {
            videoStream.stop();
            this.mVideoStream = null;
        }
    }

    public void setAudioQuality(AudioQuality audioQuality) {
        AudioStream audioStream = this.mAudioStream;
        if (audioStream != null) {
            audioStream.setAudioQuality(audioQuality);
        }
    }

    public void setCallback(Callback callback) {
        this.mCallback = callback;
    }

    public void setDestination(String str) {
        this.mDestination = str;
    }

    public void setHdrExtData(byte[] bArr, byte[] bArr2) {
        VideoStream videoStream = this.mVideoStream;
        if (videoStream != null && videoStream.isStreaming() && bArr2 != null) {
            this.mVideoStream.setHdrExtData(bArr2);
            return;
        }
        AudioStream audioStream = this.mAudioStream;
        if (audioStream == null || !audioStream.isStreaming() || bArr == null) {
            return;
        }
        this.mAudioStream.setHdrExtData(bArr);
    }

    public void setOrigin(String str) {
        this.mOrigin = str;
    }

    public void setSoTimeout(int i10) {
        this.mSoTimeout = i10;
    }

    public void setTimeToLive(int i10) {
        this.mTimeToLive = i10;
    }

    public void setVideoQuality(VideoQuality videoQuality) {
        VideoStream videoStream = this.mVideoStream;
        if (videoStream != null) {
            videoStream.setVideoQuality(videoQuality);
        }
    }

    public void start() {
        this.mHandler.post(new Runnable() { // from class: net.majorkernelpanic.streaming.Session.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Session.this.syncStart();
                } catch (Exception unused) {
                }
            }
        });
    }

    public void stop() {
        this.mHandler.post(new Runnable() { // from class: net.majorkernelpanic.streaming.Session.3
            @Override // java.lang.Runnable
            public void run() {
                Session.this.syncStop();
            }
        });
    }

    public void syncConfigure() throws Exception {
        int i10 = 0;
        while (i10 < 2) {
            Stream stream = i10 == 0 ? this.mAudioStream : this.mVideoStream;
            if (stream != null && !stream.isStreaming()) {
                try {
                    InetAddress byName = InetAddress.getByName(this.mDestination);
                    stream.setTimeToLive(this.mTimeToLive);
                    stream.setDestinationAddress(byName);
                    stream.configure();
                } catch (IOException | RuntimeException e) {
                    postError(0, i10, e);
                    throw e;
                }
            }
            i10++;
        }
        postSessionConfigured();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void syncStart(int i10) throws Exception {
        Stream stream = i10 == 0 ? this.mAudioStream : this.mVideoStream;
        if (stream == null || stream.isStreaming()) {
            return;
        }
        try {
            InetAddress byName = InetAddress.getByName(this.mDestination);
            stream.setTimeToLive(this.mTimeToLive);
            stream.setDestinationAddress(byName);
            stream.start();
            int i11 = 1 - i10;
            if (getTrack(i11) == null || getTrack(i11).isStreaming()) {
                postSessionStarted();
            }
            if (getTrack(i11) == null || !getTrack(i11).isStreaming()) {
                this.mHandler.post(this.mUpdateBitrate);
            }
        } catch (UnknownHostException e) {
            postError(1, i10, e);
            throw e;
        } catch (IOException | RuntimeException e2) {
            postError(0, i10, e2);
            throw e2;
        }
    }

    public String toString() {
        return "Session(origin: " + this.mOrigin + ", destination: " + this.mDestination + ", streaming: " + isStreaming() + ")";
    }

    public boolean trackExists(int i10) {
        return i10 == 0 ? this.mAudioStream != null : this.mVideoStream != null;
    }

    public void syncStop() {
        syncStop(0);
        syncStop(1);
        postSessionStopped();
    }

    public void syncStart() throws Exception {
        syncStart(1);
        try {
            syncStart(0);
        } catch (IOException | RuntimeException e) {
            syncStop(1);
            throw e;
        }
    }
}
