package A;

import android.content.Context;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.HandlerThread;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import java.io.FileOutputStream;
import java.io.IOException;
import w7.C3594c;

/* JADX INFO: renamed from: A.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0537b0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f249l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f250a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f251c;
    public AudioRecord d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FileOutputStream f252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f253g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.android.camera.module.video.j f254h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile b f256j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f257k = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HandlerThread f255i = new HandlerThread("AudioMapWorkerThread");

    /* JADX INFO: renamed from: A.b0$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0537b0 c0537b0 = C0537b0.this;
            if (c0537b0.d == null) {
                return;
            }
            while (true) {
                try {
                    AudioRecord audioRecord = c0537b0.d;
                    int i10 = audioRecord == null ? -1 : audioRecord.read(c0537b0.f251c, 0, c0537b0.b);
                    if (i10 == -1) {
                        c0537b0.f252f.close();
                        break;
                    }
                    if (i10 > 0) {
                        byte[] bArr = new byte[i10];
                        System.arraycopy(c0537b0.f251c, 0, bArr, 0, i10);
                        float f10 = 0.0f;
                        float f11 = 0.0f;
                        for (int i11 = 0; i11 < i10; i11 += 4) {
                            int i12 = (bArr[i11] & 255) + ((bArr[i11 + 1] & 255) << 8);
                            int i13 = (bArr[i11 + 2] & 255) + ((bArr[i11 + 3] & 255) << 8);
                            if (i12 >= 32768) {
                                i12 = 65535 - i12;
                            }
                            if (i13 >= 32768) {
                                i13 = 65535 - i13;
                            }
                            f10 += i12 * i12;
                            f11 += i13 * i13;
                        }
                        float f12 = i10;
                        float[] fArr = {((float) Math.log10(((float) Math.sqrt((f10 / f12) * 4.0f)) + 1.0f)) * 20.0f, ((float) Math.log10(((float) Math.sqrt((f11 / f12) * 4.0f)) + 1.0f)) * 20.0f};
                        com.android.camera.module.video.j jVar = c0537b0.f254h;
                        if (jVar != null) {
                            jVar.a(fArr);
                            LogC.v("AudioCalculateDecibels", "get audio decibel: left = " + fArr[0] + ", right = " + fArr[1], new Object[0]);
                        }
                        FileOutputStream fileOutputStream = c0537b0.f252f;
                        if (fileOutputStream == null) {
                            Log.d("AudioCalculateDecibels", "audio data outputstream is null,return thread:" + Thread.currentThread().getName(), new Object[0]);
                            return;
                        }
                        fileOutputStream.write(c0537b0.f251c, 0, i10);
                    }
                } catch (IOException e) {
                    Log.w("AudioCalculateDecibels", e);
                }
            }
            Log.d("AudioCalculateDecibels", "record stop, current_thread:" + Thread.currentThread().getName(), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: A.b0$b */
    public static class b extends Handler {
    }

    static {
        f249l = C3594c.f29865k ? 48 : 3;
    }

    public C0537b0(Context context) {
        this.e = context.getCacheDir().getAbsolutePath();
        int i10 = f249l;
        int minBufferSize = AudioRecord.getMinBufferSize(44100, i10, 2);
        this.b = minBufferSize;
        int iMax = Math.max(8192, minBufferSize);
        this.b = iMax;
        this.f251c = new byte[iMax];
        this.f253g = 1;
        this.d = new AudioRecord(1, 44100, i10, 2, iMax);
    }

    public final void a() {
        Log.d("AudioCalculateDecibels", "mWorkHandler  stopWork   E", new Object[0]);
        this.f255i.quitSafely();
        synchronized (this.f257k) {
            try {
                if (this.f256j != null) {
                    this.f256j.removeCallbacksAndMessages(null);
                    this.f256j = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.d("AudioCalculateDecibels", "mWorkHandler  stopWork   X", new Object[0]);
    }
}
