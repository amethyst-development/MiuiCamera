package ba;

import A.C0644w3;
import android.media.Image;
import android.os.SystemClock;
import androidx.annotation.CallSuper;
import com.android.camera.log.LogC;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: ba.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1364a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f11463a;
    public final AtomicInteger b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11464c;
    public volatile boolean d;
    public volatile boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f11465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f11466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f11467h;

    public AbstractC1364a(f decoderParams) {
        l.f(decoderParams, "decoderParams");
        this.f11463a = decoderParams;
        this.b = new AtomicInteger();
        this.f11466g = -1;
        this.f11467h = 6;
    }

    public long a() {
        return 0L;
    }

    public int b() {
        return this.f11466g;
    }

    public boolean c() {
        return false;
    }

    public int d() {
        return this.f11467h;
    }

    public abstract String e();

    public boolean f() {
        return false;
    }

    public void g() {
    }

    @CallSuper
    public boolean h() {
        if (!this.f11465f || this.e) {
            return false;
        }
        return (b() == -1 || this.b.get() < b()) && SystemClock.elapsedRealtime() - this.f11464c >= a();
    }

    @CallSuper
    public void i(Image image) {
        l.f(image, "image");
        n();
    }

    @CallSuper
    public void j(h hVar) {
        n();
    }

    public void k() {
    }

    @CallSuper
    public void l() {
        this.f11465f = false;
        this.e = true;
    }

    @CallSuper
    public void m() {
        this.b.set(0);
    }

    public final void n() {
        this.f11464c = SystemClock.elapsedRealtime();
        AtomicInteger atomicInteger = this.b;
        atomicInteger.getAndIncrement();
        LogC.v(e(), C0644w3.i("updateDecodeStat: decodingCount=", atomicInteger.get()), new Object[0]);
    }
}
