package B3;

import B3.i;
import C3.C0790s;
import P5.C0996g;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.module.BaseModule;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d<M extends i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BaseModule f1067a;
    public C0996g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1068c;
    public long d;

    public abstract void a();

    public abstract void b();

    public abstract boolean c();

    public abstract int d();

    public int e() {
        return 0;
    }

    @NonNull
    public abstract String f();

    public abstract boolean g();

    public abstract boolean h();

    public abstract boolean i(CaptureResult captureResult);

    public void j(CaptureResult captureResult) {
    }

    public abstract boolean k();

    public boolean l() {
        return this instanceof C0790s;
    }
}
