package u3;

import V1.A;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaMuxer f28714a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28715c;
    public boolean d;
    public g e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3408d f28716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ParcelFileDescriptor f28717g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public f(String str) throws IOException {
        this.f28717g = null;
        this.f28714a = new MediaMuxer(str, 0);
        this.b = 0;
        this.f28715c = 0;
        this.d = false;
    }

    public final void a() {
        Log.d("MediaMuxerWrapper", "join>>>", new Object[0]);
        C3408d c3408d = this.f28716f;
        if (c3408d != null) {
            c3408d.e();
            this.f28716f = null;
        }
        g gVar = this.e;
        if (gVar != null) {
            gVar.e();
            this.e = null;
        }
        Log.d("MediaMuxerWrapper", "join<<<", new Object[0]);
    }

    public final boolean b(long j10, boolean z4) {
        Log.d("MediaMuxerWrapper", A.c(j10, "startRecording: offset="), new Object[0]);
        g gVar = this.e;
        if (gVar != null) {
            gVar.h(j10, z4);
        }
        C3408d c3408d = this.f28716f;
        if (c3408d != null) {
            return c3408d.h(j10, z4);
        }
        return true;
    }

    public final synchronized boolean c() {
        try {
            Log.d("MediaMuxerWrapper", "stop: startedCount=" + this.f28715c, new Object[0]);
            int i10 = this.f28715c - 1;
            this.f28715c = i10;
            if (this.b > 0 && i10 <= 0) {
                this.f28714a.stop();
                this.f28714a.release();
                this.d = false;
                Log.v("MediaMuxerWrapper", "MediaMuxer stopped");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f28715c <= 0;
    }

    public final void d() {
        Log.d("MediaMuxerWrapper", "stopRecording>>>", new Object[0]);
        C3408d c3408d = this.f28716f;
        if (c3408d != null) {
            c3408d.i();
        }
        g gVar = this.e;
        if (gVar != null) {
            gVar.i();
        }
        Log.d("MediaMuxerWrapper", "stopRecording<<<", new Object[0]);
    }

    public f(Uri uri) {
        this.f28717g = null;
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = Global.getApplication().getContentResolver().openFileDescriptor(uri, "rw");
            this.f28717g = parcelFileDescriptorOpenFileDescriptor;
            this.f28714a = new MediaMuxer(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), 0);
        } catch (Exception e) {
            Log.w("MediaMuxerWrapper", "open file failed, uri = " + uri, e);
        }
        this.b = 0;
        this.f28715c = 0;
        this.d = false;
    }
}
