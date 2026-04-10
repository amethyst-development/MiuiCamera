package h5;

import A.C0542c0;
import i5.w;

/* JADX INFO: renamed from: h5.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2687d extends AbstractC2686c {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public float f22368I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public float f22369J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public float f22370K;
    public float L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f22371M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f22372N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public float f22373O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public float f22374P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f22375Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public float f22376R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public float f22377S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f22378T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f22379U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f22380V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f22381W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f22382X;

    @Override // h5.AbstractC2686c
    public final void h() {
        super.h();
        float f10 = this.f22375Q;
        this.f22369J = f10;
        float f11 = this.f22376R;
        this.f22370K = f11;
        this.f22377S = f10;
        this.f22378T = f11;
        float f12 = this.f22381W;
        this.L = f12;
        float f13 = this.f22382X;
        this.f22371M = f13;
        this.f22379U = f12;
        this.f22380V = f13;
        ((w) this).f22368I = this.f22374P;
        this.f22373O = this.f22368I;
    }

    @Override // h5.AbstractC2686c
    public final void n(float f10) {
        super.n(f10);
        this.f22372N = Math.round((this.f22356o * 33) / 255);
        float f11 = this.f22375Q;
        float f12 = this.f22377S;
        this.f22369J = C0542c0.d(f11, f12, f10, f12);
        float f13 = this.f22376R;
        float f14 = this.f22378T;
        this.f22370K = C0542c0.d(f13, f14, f10, f14);
        float f15 = this.f22379U;
        this.L = C0542c0.d(this.f22381W, f15, f10, f15);
        float f16 = this.f22380V;
        this.f22371M = C0542c0.d(this.f22382X, f16, f10, f16);
        float f17 = this.f22373O;
        ((w) this).f22368I = C0542c0.d(this.f22374P, f17, f10, f17);
    }

    public final void o(float f10, float f11, float f12, float f13, float f14, float f15) {
        g(f10, f11, f12);
        this.f22375Q = f12;
        this.f22376R = f12;
        this.f22377S = f12;
        this.f22378T = f12;
        this.f22369J = f12;
        this.f22370K = f12;
        this.f22379U = f13;
        this.f22380V = f13;
        this.f22381W = f13;
        this.f22382X = f13;
        this.L = f13;
        this.f22371M = f13;
        this.f22365x = f14;
        this.f22361t = f14;
        this.f22357p = f14;
        this.f22373O = f15;
        this.f22374P = f15;
        ((w) this).f22368I = f15;
    }
}
