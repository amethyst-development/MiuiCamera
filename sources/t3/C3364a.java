package t3;

import A.C0542c0;
import A.C0594m2;
import c1.m;
import com.android.camera.Camera;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: t3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3364a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Camera f28515a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28516c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f28517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28518g;

    public C3364a(Camera camera, int i10, int i11, int i12, int i13, m moduleDevice, int i14) {
        l.f(moduleDevice, "moduleDevice");
        this.f28515a = camera;
        this.b = i10;
        this.f28516c = i11;
        this.d = i12;
        this.e = i13;
        this.f28517f = moduleDevice;
        this.f28518g = i14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3364a)) {
            return false;
        }
        C3364a c3364a = (C3364a) obj;
        return this.f28515a.equals(c3364a.f28515a) && this.b == c3364a.b && this.f28516c == c3364a.f28516c && this.d == c3364a.d && this.e == c3364a.e && l.a(this.f28517f, c3364a.f28517f) && this.f28518g == c3364a.f28518g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f28518g) + ((this.f28517f.hashCode() + C0594m2.a(this.e, C0594m2.a(this.d, C0594m2.a(this.f28516c, C0594m2.a(this.b, this.f28515a.hashCode() * 31, 31), 31), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ModuleParameter(callback=");
        sb2.append(this.f28515a);
        sb2.append(", modeType=");
        sb2.append(this.b);
        sb2.append(", supportScreenRotation=");
        sb2.append(this.f28516c);
        sb2.append(", orientation=");
        sb2.append(this.d);
        sb2.append(", orientationCompensation=");
        sb2.append(this.e);
        sb2.append(", moduleDevice=");
        sb2.append(this.f28517f);
        sb2.append(", bogusCameraId=");
        return C0542c0.k(sb2, ")", this.f28518g);
    }
}
