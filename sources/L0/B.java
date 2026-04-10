package L0;

import android.util.Size;
import android.view.Surface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import f6.C2341f;

/* JADX INFO: loaded from: classes.dex */
public final class B implements Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2341f f4497a;
    public boolean b;

    @Override // L0.Y
    public final M0.g a() {
        return M0.g.MAIN_SOURCE;
    }

    @Override // L0.Y
    @JacocoForceIgnore
    public final Surface b() {
        return null;
    }

    @Override // L0.Y
    @JacocoForceIgnore
    public final void c(Size size) {
    }

    @Override // L0.Y
    public final C2341f d() {
        return this.f4497a;
    }

    @Override // L0.Y
    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public final void e() {
        this.b = false;
    }

    @Override // L0.Y
    public final boolean f() {
        return this.b;
    }

    @Override // L0.Y
    public final void g() {
    }

    @Override // L0.Y
    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public final void h() {
        this.b = true;
    }

    @Override // L0.Y
    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public final boolean i() {
        return true;
    }

    @Override // L0.Y
    public final void j() {
    }

    @Override // L0.Y
    public final void release() {
        this.f4497a = null;
        this.b = false;
    }
}
