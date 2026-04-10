package u3;

import A.C0644w3;
import Ge.a;
import Xb.C1113c;
import android.content.ContentValues;
import android.graphics.Rect;
import android.net.Uri;
import android.opengl.EGLContext;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.util.Size;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.io.File;
import java.io.FileDescriptor;
import java.io.SyncFailedException;
import java.util.ArrayList;
import l4.C;
import p4.C3134a;
import u3.e;

/* JADX INFO: renamed from: u3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3407c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f28683a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f28684c;
    public final Q0.e d = new Q0.e();
    public ContentValues e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f28685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Size f28686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f28688i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C3134a f28689j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f28690k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f28691l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public Ge.a f28692m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public Ge.a f28693n;

    /* JADX INFO: renamed from: u3.c$a */
    public interface a extends e.a, b {
    }

    /* JADX INFO: renamed from: u3.c$b */
    public interface b {
        @JacocoForceIgnore
        default void b(Uri uri, String str, ContentValues contentValues) {
        }

        default void c(String str, ContentValues contentValues) {
        }

        default void onStop() {
        }
    }

    public C3407c() {
        a.C0042a c0042a = Ge.a.f3097a;
        this.f28692m = c0042a;
        this.f28693n = c0042a;
    }

    public final void a(boolean z4) {
        a aVar;
        ParcelFileDescriptor parcelFileDescriptor;
        g();
        String str = this.f28685f;
        boolean z7 = true;
        boolean z10 = str == null;
        if (z10 || !z4) {
            z7 = z10;
        } else {
            Log.v("LiveMediaRecorder", "delete invalid video " + str);
            if (!new File(str).delete()) {
                Log.v("LiveMediaRecorder", "fail to delete " + str);
            }
        }
        f fVar = this.b;
        if (fVar != null && (parcelFileDescriptor = fVar.f28717g) != null) {
            Ih.e.a(parcelFileDescriptor);
        }
        if (z7 || (aVar = this.f28691l) == null) {
            return;
        }
        if (this.f28690k) {
            aVar.b(this.f28689j.f27439a, this.f28685f, this.e);
        } else {
            aVar.c(this.f28685f, this.e);
        }
    }

    public final boolean b(ContentValues contentValues, int i10, EGLContext eGLContext, @Nullable Ge.a aVar, @Nullable Ge.a aVar2, String str, a aVar3, boolean z4, float f10) {
        int i11;
        Log.d("LiveMediaRecorder", "ColorSpaceTransform: " + aVar + " -> " + aVar2, new Object[0]);
        this.f28692m = aVar;
        this.f28693n = aVar2;
        this.e = contentValues;
        this.f28687h = i10;
        this.f28691l = aVar3;
        this.f28688i = z4;
        this.f28685f = contentValues.getAsString("_data");
        Size sizeH = C1113c.h(contentValues);
        this.f28686g = sizeH;
        boolean z7 = sizeH != null;
        if (!z7) {
            c(0);
        }
        if (!z7) {
            return false;
        }
        boolean zB = C.B(this.f28685f);
        this.f28690k = zB;
        if (zB) {
            C3134a c3134a = new C3134a(Global.getApplication());
            this.f28689j = c3134a;
            c3134a.a();
            this.f28689j.d = contentValues;
        }
        try {
            f();
            if (this.f28690k) {
                this.b = new f(this.f28689j.h());
            } else {
                this.b = new f(this.f28685f);
            }
            try {
                g gVar = new g(eGLContext, this.f28692m, this.f28693n, str, this.b, aVar3, this.f28686g.getWidth(), this.f28686g.getHeight());
                this.f28683a = gVar;
                gVar.d = f10;
                if (this.f28688i) {
                    new C3408d(this.b, aVar3).d = f10;
                }
                f fVar = this.b;
                g gVar2 = fVar.e;
                if (gVar2 != null) {
                    gVar2.k();
                }
                C3408d c3408d = fVar.f28716f;
                if (c3408d != null) {
                    c3408d.j();
                }
                Log.d("LiveMediaRecorder", "rotation: " + i10, new Object[0]);
                this.b.f28714a.setOrientationHint(this.f28687h);
                return true;
            } catch (Exception unused) {
                i11 = 1;
                c(i11);
                return false;
            }
        } catch (Exception unused2) {
            i11 = 1;
        }
    }

    @JacocoForceIgnore
    public final void c(int i10) {
        Log.e("LiveMediaRecorder", C0644w3.i("notifyError: ", i10), new Object[0]);
    }

    public final void d(Q0.b bVar, boolean z4) {
        g gVar;
        synchronized (this) {
            gVar = this.f28683a;
        }
        if (gVar == null || !z4 || !gVar.c() || gVar.f28702f) {
            return;
        }
        h hVar = gVar.f28723u;
        hVar.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(bVar);
        hVar.b(arrayList);
    }

    public final void e(Q0.e eVar) {
        g gVar;
        synchronized (this) {
            gVar = this.f28683a;
        }
        if (gVar != null) {
            this.d.a(eVar.d, eVar.f7955c, new Rect(0, 0, this.f28686g.getWidth(), this.f28686g.getHeight()));
            Q0.e eVar2 = this.d;
            eVar2.f7956f = this.f28692m;
            eVar2.f7957g = this.f28693n;
            gVar.j(eVar2);
        }
    }

    public final void f() {
        StringBuilder sb2 = new StringBuilder("releaseLastMediaRecorder ");
        sb2.append(this.f28684c != null);
        Log.d("LiveMediaRecorder", sb2.toString(), new Object[0]);
        f fVar = this.f28684c;
        if (fVar != null) {
            fVar.a();
            this.f28684c = null;
        }
    }

    public final void g() {
        C3134a c3134a;
        Log.v("LiveMediaRecorder", "releaseMediaRecorder");
        f fVar = this.b;
        if (fVar != null) {
            this.f28684c = fVar;
            if (this.f28685f != null) {
                File file = new File(this.f28685f);
                if (!file.exists()) {
                    Log.d("LiveMediaRecorder", "no video file: " + this.f28685f, new Object[0]);
                    this.f28685f = null;
                    return;
                }
                if (file.length() == 0 && (c3134a = this.f28689j) != null) {
                    FileDescriptor fileDescriptorC = c3134a.c();
                    if (fileDescriptorC != null) {
                        try {
                            fileDescriptorC.sync();
                        } catch (SyncFailedException e) {
                            Log.w("LiveMediaRecorder", e);
                            Log.e("LiveMediaRecorder", "fd sync failed.", e);
                        }
                    }
                    this.f28689j.b();
                }
                if (file.length() == 0) {
                    file.delete();
                    Log.d("LiveMediaRecorder", "delete empty video file: " + this.f28685f, new Object[0]);
                    this.f28685f = null;
                }
            }
        }
    }

    public final boolean h(long j10, boolean z4) {
        long jCurrentTimeMillis = 450 - (System.currentTimeMillis() - j10);
        if (jCurrentTimeMillis < 0) {
            jCurrentTimeMillis = 0;
        }
        boolean zB = this.b.b(jCurrentTimeMillis, z4);
        if (!zB) {
            this.b.d();
            c(2);
            g();
        }
        return zB;
    }

    public final boolean i(long j10) {
        long jUptimeMillis = SystemClock.uptimeMillis() - j10;
        f fVar = this.b;
        if (fVar != null) {
            fVar.d();
        }
        a aVar = this.f28691l;
        if (aVar != null) {
            aVar.onStop();
        }
        boolean z4 = jUptimeMillis >= 1000;
        a(!z4);
        return z4;
    }
}
