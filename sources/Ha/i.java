package Ha;

import Ha.d;
import K2.j;
import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaMuxer;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class i implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3395a;
    public final Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3396c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public MediaMuxer f3398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public f f3399h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f3401j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3402k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3403l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3404m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3405n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f3397f = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f3400i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f3406o = new ArrayList();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                i.this.c();
            } catch (Exception unused) {
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3408a;
        public Exception b;
    }

    public class c extends d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3409a;
        public final /* synthetic */ g b;

        public c(g gVar) {
            this.b = gVar;
        }

        public final void a(@Nullable IllegalStateException illegalStateException) {
            if (this.f3409a) {
                return;
            }
            this.f3409a = true;
            b bVar = this.b.f3397f;
            synchronized (bVar) {
                if (!bVar.f3408a) {
                    bVar.f3408a = true;
                    bVar.b = illegalStateException;
                    bVar.notifyAll();
                }
            }
        }
    }

    public i(int i10, int i11, int i12, @Nullable Handler handler) throws IOException {
        if (i12 <= 0) {
            throw new IllegalArgumentException(j.g(i12, "Invalid maxImages (", ") or primaryIndex (0)"));
        }
        this.d = i10;
        this.f3395a = i11;
        this.e = i12;
        Looper looper = handler != null ? handler.getLooper() : null;
        if (looper == null) {
            HandlerThread handlerThread = new HandlerThread("HeifEncoderThread", -2);
            handlerThread.start();
            looper = handlerThread.getLooper();
        }
        this.b = new Handler(looper);
    }

    public final void a(int i10, @NonNull byte[] bArr) {
        b(true);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i10);
        byteBufferAllocateDirect.put(bArr, 0, i10);
        byteBufferAllocateDirect.flip();
        synchronized (this.f3406o) {
            this.f3406o.add(new Pair(0, byteBufferAllocateDirect));
        }
        d();
    }

    public final void b(boolean z4) {
        if (this.f3403l != z4) {
            throw new IllegalStateException("Already started");
        }
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void c() {
        try {
            MediaMuxer mediaMuxer = this.f3398g;
            if (mediaMuxer != null) {
                mediaMuxer.stop();
                this.f3398g.release();
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            this.f3398g = null;
            throw th2;
        }
        this.f3398g = null;
        try {
            f fVar = this.f3399h;
            if (fVar != null) {
                fVar.close();
            }
            synchronized (this) {
                this.f3399h = null;
            }
        } catch (Exception unused2) {
            synchronized (this) {
                this.f3399h = null;
            }
        } catch (Throwable th3) {
            synchronized (this) {
                this.f3399h = null;
                throw th3;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.b.postAtFrontOfQueue(new a());
    }

    @SuppressLint({"WrongConstant"})
    public final void d() {
        Pair pair;
        if (!this.f3400i.get()) {
            return;
        }
        while (true) {
            synchronized (this.f3406o) {
                try {
                    if (this.f3406o.isEmpty()) {
                        return;
                    } else {
                        pair = (Pair) this.f3406o.remove(0);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            bufferInfo.set(((ByteBuffer) pair.second).position(), ((ByteBuffer) pair.second).remaining(), 0L, 16);
            this.f3398g.writeSampleData(this.f3401j[((Integer) pair.first).intValue()], (ByteBuffer) pair.second, bufferInfo);
        }
    }

    public final void e() throws Exception {
        boolean z4;
        b(true);
        synchronized (this) {
            f fVar = this.f3399h;
            if (fVar != null) {
                int i10 = fVar.f3355j;
                if (i10 == 2) {
                    d.e eVar = fVar.f3340Z;
                    synchronized (eVar) {
                        try {
                            if (eVar.f3373a) {
                                if (eVar.b < 0) {
                                    eVar.b = 0L;
                                }
                            } else if (eVar.d < 0) {
                                eVar.d = 0L;
                            }
                            eVar.a();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } else if (i10 == 0) {
                    fVar.a(null);
                }
            }
        }
        b bVar = this.f3397f;
        synchronized (bVar) {
            while (true) {
                z4 = bVar.f3408a;
                if (z4) {
                    break;
                } else {
                    try {
                        bVar.wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
            if (!z4) {
                bVar.f3408a = true;
                bVar.b = new TimeoutException("timed out waiting for result");
            }
            Exception exc = bVar.b;
            if (exc != null) {
                throw exc;
            }
        }
        d();
        c();
    }
}
