package s0;

import android.graphics.Rect;
import androidx.annotation.CallSuper;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: renamed from: s0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3289a implements InterfaceC3298j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3295g f28091a;

    @Override // s0.InterfaceC3298j
    public Rect E() {
        C3295g c3295g = this.f28091a;
        return new Rect(0, 0, c3295g.f28111a, c3295g.b);
    }

    @Override // s0.InterfaceC3298j
    public int J() {
        return q();
    }

    @CallSuper
    public void K(C3295g c3295g) {
        this.f28091a = c3295g;
    }

    @Override // s0.InterfaceC3298j
    @JacocoForceIgnore
    public int c() {
        return q();
    }

    @Override // s0.InterfaceC3298j
    public Rect d() {
        return null;
    }

    @Override // s0.InterfaceC3298j
    public int g() {
        return y();
    }

    @Override // s0.InterfaceC3298j
    public int m() {
        return I();
    }

    @Override // s0.InterfaceC3298j
    public int q() {
        return s();
    }

    @Override // s0.InterfaceC3298j
    public final boolean r(int i10, int i11) {
        C3295g c3295g = this.f28091a;
        return c3295g.f28111a == i10 && c3295g.b == i11;
    }

    @Override // s0.InterfaceC3298j
    public int s() {
        return I();
    }
}
