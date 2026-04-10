package p5;

import A.C0594m2;
import A.N;
import K2.j;
import android.graphics.Typeface;
import bc.f;
import java.util.Arrays;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: p5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3136b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f27448a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27449c;
    public final float d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC3138d f27450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f27451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f27452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Typeface f27453i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f27454j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f27455k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f27456l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f f27457m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final InterfaceC3137c f27458n;

    public C3136b(int[] iArr, int i10, int i11, float f10, int i12, InterfaceC3138d interfaceC3138d, boolean z4, int i13, Typeface typeface, int i14, boolean z7, boolean z10, f fVar, InterfaceC3137c interfaceC3137c) {
        this.f27448a = iArr;
        this.b = i10;
        this.f27449c = i11;
        this.d = f10;
        this.e = i12;
        this.f27450f = interfaceC3138d;
        this.f27451g = z4;
        this.f27452h = i13;
        this.f27453i = typeface;
        this.f27454j = i14;
        this.f27455k = z7;
        this.f27456l = z10;
        this.f27457m = fVar;
        this.f27458n = interfaceC3137c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3136b)) {
            return false;
        }
        C3136b c3136b = (C3136b) obj;
        return this.f27448a.equals(c3136b.f27448a) && this.b == c3136b.b && this.f27449c == c3136b.f27449c && Float.compare(this.d, c3136b.d) == 0 && this.e == c3136b.e && l.a(this.f27450f, c3136b.f27450f) && this.f27451g == c3136b.f27451g && this.f27452h == c3136b.f27452h && l.a(this.f27453i, c3136b.f27453i) && this.f27454j == c3136b.f27454j && this.f27455k == c3136b.f27455k && this.f27456l == c3136b.f27456l && this.f27457m.equals(c3136b.f27457m) && this.f27458n.equals(c3136b.f27458n);
    }

    public final int hashCode() {
        int iA = C0594m2.a(this.e, (Float.hashCode(this.d) + C0594m2.a(this.f27449c, C0594m2.a(this.b, Arrays.hashCode(this.f27448a) * 31, 31), 31)) * 31, 31);
        InterfaceC3138d interfaceC3138d = this.f27450f;
        int iA2 = C0594m2.a(this.f27452h, j.e((iA + (interfaceC3138d == null ? 0 : interfaceC3138d.hashCode())) * 31, 31, this.f27451g), 31);
        Typeface typeface = this.f27453i;
        return this.f27458n.hashCode() + ((this.f27457m.hashCode() + j.e(j.e(C0594m2.a(this.f27454j, (iA2 + (typeface != null ? typeface.hashCode() : 0)) * 31, 31), 31, this.f27455k), 31, this.f27456l)) * 31);
    }

    public final String toString() {
        StringBuilder sbI = N.i("SeekBarConfig(range=", Arrays.toString(this.f27448a), ", currentNun=");
        sbI.append(this.b);
        sbI.append(", pin=");
        sbI.append(this.f27449c);
        sbI.append(", viewX=");
        sbI.append(this.d);
        sbI.append(", step=");
        sbI.append(this.e);
        sbI.append(", valueConverter=");
        sbI.append(this.f27450f);
        sbI.append(", isInfinityType=");
        sbI.append(this.f27451g);
        sbI.append(", theme=");
        sbI.append(this.f27452h);
        sbI.append(", typeFace=");
        sbI.append(this.f27453i);
        sbI.append(", paintColor=");
        sbI.append(this.f27454j);
        sbI.append(", isFresh=");
        sbI.append(this.f27455k);
        sbI.append(", isForceHideEdgeValue=");
        sbI.append(this.f27456l);
        sbI.append(", moveStateListener=");
        sbI.append(this.f27457m);
        sbI.append(", seekBarValueListener=");
        sbI.append(this.f27458n);
        sbI.append(")");
        return sbI.toString();
    }
}
