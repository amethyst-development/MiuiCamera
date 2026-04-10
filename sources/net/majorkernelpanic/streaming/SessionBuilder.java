package net.majorkernelpanic.streaming;

import android.content.Context;
import androidx.preference.PreferenceManager;
import java.lang.ref.WeakReference;
import net.majorkernelpanic.streaming.Session;
import net.majorkernelpanic.streaming.audio.AACStream;
import net.majorkernelpanic.streaming.audio.AudioQuality;
import net.majorkernelpanic.streaming.audio.AudioStream;
import net.majorkernelpanic.streaming.video.H264Stream;
import net.majorkernelpanic.streaming.video.VideoQuality;
import net.majorkernelpanic.streaming.video.VideoStream;

/* JADX INFO: loaded from: classes7.dex */
public class SessionBuilder {
    public static final int AUDIO_AAC = 1;
    public static final int AUDIO_NONE = 0;
    public static final String TAG = "SessionBuilder";
    public static final int VIDEO_H264 = 1;
    public static final int VIDEO_H265 = 2;
    public static final int VIDEO_NONE = 0;
    private static volatile SessionBuilder sInstance;
    private WeakReference<Context> mContext;
    private VideoQuality mVideoQuality = VideoQuality.DEFAULT_VIDEO_QUALITY;
    private AudioQuality mAudioQuality = AudioQuality.DEFAULT_AUDIO_QUALITY;
    private int mVideoEncoder = 1;
    private int mAudioEncoder = 1;
    private int mTimeToLive = 64;
    private int mSoTimeout = 0;
    private String mOrigin = null;
    private String mDestination = null;
    private Session.Callback mCallback = null;

    private SessionBuilder() {
    }

    public static SessionBuilder copyOf(SessionBuilder sessionBuilder) {
        return new SessionBuilder().setDestination(sessionBuilder.mDestination).setOrigin(sessionBuilder.mOrigin).setVideoQuality(sessionBuilder.mVideoQuality).setVideoEncoder(sessionBuilder.mVideoEncoder).setTimeToLive(sessionBuilder.mTimeToLive).setSoTimeout(sessionBuilder.mSoTimeout).setAudioEncoder(sessionBuilder.mAudioEncoder).setAudioQuality(sessionBuilder.mAudioQuality).setContext(sessionBuilder.mContext.get()).setCallback(sessionBuilder.mCallback);
    }

    public static SessionBuilder getInstance() {
        if (sInstance == null) {
            synchronized (SessionBuilder.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new SessionBuilder();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public Session build() {
        Session session = new Session();
        session.setOrigin(this.mOrigin);
        session.setDestination(this.mDestination);
        session.setTimeToLive(this.mTimeToLive);
        session.setSoTimeout(this.mSoTimeout);
        session.setCallback(this.mCallback);
        int i10 = this.mAudioEncoder;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new UnsupportedOperationException("Unsupported audio encoder: " + this.mAudioEncoder);
            }
            session.addAudioTrack(new AACStream());
        }
        int i11 = this.mVideoEncoder;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new UnsupportedOperationException("Unsupported video encoder: " + this.mVideoEncoder);
            }
            H264Stream h264Stream = new H264Stream();
            Context context = this.mContext.get();
            if (context != null) {
                h264Stream.setPreferences(PreferenceManager.getDefaultSharedPreferences(context));
            }
            session.addVideoTrack(h264Stream);
        }
        if (session.getVideoTrack() != null) {
            VideoStream videoTrack = session.getVideoTrack();
            videoTrack.setVideoQuality(this.mVideoQuality);
            videoTrack.setDestinationPorts(5006);
        }
        if (session.getAudioTrack() != null) {
            AudioStream audioTrack = session.getAudioTrack();
            audioTrack.setAudioQuality(this.mAudioQuality);
            audioTrack.setDestinationPorts(5004);
        }
        return session;
    }

    public int getAudioEncoder() {
        return this.mAudioEncoder;
    }

    public AudioQuality getAudioQuality() {
        return this.mAudioQuality;
    }

    public Context getContext() {
        return this.mContext.get();
    }

    public String getDestination() {
        return this.mDestination;
    }

    public String getOrigin() {
        return this.mOrigin;
    }

    public int getSoTimeout() {
        return this.mSoTimeout;
    }

    public int getTimeToLive() {
        return this.mTimeToLive;
    }

    public int getVideoEncoder() {
        return this.mVideoEncoder;
    }

    public VideoQuality getVideoQuality() {
        return this.mVideoQuality;
    }

    public SessionBuilder setAudioEncoder(int i10) {
        this.mAudioEncoder = i10;
        return this;
    }

    public SessionBuilder setAudioQuality(AudioQuality audioQuality) {
        this.mAudioQuality = AudioQuality.copyOf(audioQuality);
        return this;
    }

    public SessionBuilder setCallback(Session.Callback callback) {
        this.mCallback = callback;
        return this;
    }

    public SessionBuilder setContext(Context context) {
        this.mContext = new WeakReference<>(context);
        return this;
    }

    public SessionBuilder setDestination(String str) {
        this.mDestination = str;
        return this;
    }

    public SessionBuilder setOrigin(String str) {
        this.mOrigin = str;
        return this;
    }

    public SessionBuilder setSoTimeout(int i10) {
        this.mSoTimeout = i10;
        return this;
    }

    public SessionBuilder setTimeToLive(int i10) {
        this.mTimeToLive = i10;
        return this;
    }

    public SessionBuilder setVideoEncoder(int i10) {
        this.mVideoEncoder = i10;
        return this;
    }

    public SessionBuilder setVideoQuality(VideoQuality videoQuality) {
        this.mVideoQuality = VideoQuality.copyOf(videoQuality);
        return this;
    }
}
