package k3;

import V3.InterfaceC1059a0;
import android.graphics.Rect;
import com.android.camera.ActivityBase;
import s0.C3296h;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActivityBase f23196a;
    public Rect b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f23197c;
    public int d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f23199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC1059a0 f23200h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C3296h f23201i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Q3.a f23202j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        int i10 = this.d;
        int i11 = iVar.d;
        return (i10 == i11 || !(Math.abs(i10 - i11) != 180 || C3594c.f29859c || C3594c.c())) && this.e == iVar.e && this.f23198f == iVar.f23198f && this.f23199g == iVar.f23199g && this.b.equals(iVar.b) && this.f23197c == iVar.f23197c;
    }

    public final int hashCode() {
        k kVar = this.f23197c;
        return ((((((((kVar != null ? kVar.hashCode() : 0) * 31) + this.d) * 31) + (this.e ? 1 : 0)) * 31) + this.f23198f) * 31) + this.f23199g;
    }

    public final String toString() {
        return "LayoutBuilder{mLayoutMode=" + this.f23197c + ", mScreenRotation=" + this.d + ", mFacingFront=" + this.e + ", mUiStyle=" + this.f23198f + ", mModeId=" + this.f23199g + ", mWholeArea=" + this.b + '}';
    }
}
