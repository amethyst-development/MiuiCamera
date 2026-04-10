package xb;

import A.C0644w3;
import android.media.AudioRecord;
import android.media.AudioTimestamp;
import com.android.camera.log.Log;
import java.nio.ByteBuffer;
import yb.C3718f;

/* JADX INFO: renamed from: xb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3632c extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f30034a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3631b f30035c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3632c(C3631b c3631b) {
        super("AudioRecordPCM");
        this.f30035c = c3631b;
        this.f30034a = 0L;
        this.b = 0L;
    }

    public final void a(int i10, AudioTimestamp audioTimestamp, ByteBuffer byteBuffer, int i11) {
        C3631b c3631b = this.f30035c;
        if (i10 == 0) {
            long j10 = audioTimestamp.framePosition;
            long j11 = this.f30034a;
            if (j10 > j11) {
                this.b = ((audioTimestamp.nanoTime / 1000) - ((j10 - j11) * ((long) (1000000 / c3631b.f30019a.getSampleRate())))) - ((long) (c3631b.f30030o * 1000.0f));
            }
        }
        C3718f c3718f = new C3718f(byteBuffer, i11, this.b, null);
        C3630a c3630a = c3631b.f30024i;
        c3630a.getClass();
        try {
            c3630a.f30018a.add(c3718f);
        } catch (IllegalStateException e) {
            Log.w("CED_AudioInputBufferQueue", e);
        }
        long j12 = audioTimestamp.framePosition;
        if (j12 > this.f30034a) {
            this.f30034a = j12;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        super.run();
        C3631b.b(this.f30035c);
        C3631b c3631b = this.f30035c;
        int channelCount = c3631b.f30022g;
        AudioRecord audioRecord = c3631b.f30019a;
        if (audioRecord != null) {
            channelCount = audioRecord.getChannelCount() * 2048;
        }
        Log.i("CED_MAudioRecorder", C0644w3.i("AudioRecordPCM readSizeExcept = ", channelCount), new Object[0]);
        while (this.f30035c.f30020c) {
            synchronized (this.f30035c.f30025j) {
                while (this.f30035c.d) {
                    try {
                        this.f30035c.f30025j.wait();
                    } catch (InterruptedException e) {
                        Log.w("CED_MAudioRecorder", "mAudioThread wait ", e);
                        Thread.currentThread().interrupt();
                    }
                }
                if (this.f30035c.f30019a != null) {
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(channelCount);
                    int i10 = this.f30035c.f30019a.read(byteBufferAllocateDirect, channelCount);
                    C3631b c3631b2 = this.f30035c;
                    int timestamp = c3631b2.f30019a.getTimestamp(c3631b2.f30026k, c3631b2.f30029n);
                    if (i10 <= 0 || this.f30035c.d) {
                        C3631b.a(this.f30035c, Thread.currentThread().getName(), i10);
                        byteBufferAllocateDirect.clear();
                    } else {
                        a(timestamp, this.f30035c.f30026k, byteBufferAllocateDirect, i10);
                    }
                }
            }
        }
        try {
            AudioRecord audioRecord2 = this.f30035c.f30019a;
            if (audioRecord2 != null) {
                audioRecord2.stop();
            }
        } catch (IllegalStateException e2) {
            Log.w("CED_MAudioRecorder", "mAudioRecord stop err", e2);
        }
    }
}
