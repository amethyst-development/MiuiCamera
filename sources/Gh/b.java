package Gh;

import A.C0589l2;
import Ri.f;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3199a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3200c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public int[] f3203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public int[] f3204i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3205j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3206k;

    public static class a {
        public static b a(int i10) {
            int i11 = f.f8324a;
            if (i10 != 2 && i10 != 3) {
                return null;
            }
            b bVar = new b();
            bVar.b = 0;
            bVar.f3200c = 0;
            bVar.d = 0;
            bVar.e = 0;
            bVar.f3201f = true;
            bVar.f3206k = 0;
            bVar.f3203h = new int[]{TypedValues.CycleType.TYPE_EASING, 640, 800};
            bVar.f3204i = new int[]{0, 8, 16, 44};
            bVar.f3205j = 1100;
            return bVar;
        }
    }

    public final int a() {
        int i10 = this.f3204i[this.f3202g];
        return i10 == 0 ? i10 : i10 + this.f3206k;
    }

    public final void b(int i10, int i11, int i12, int i13, float f10, boolean z4) {
        if (this.d == i12 && this.b == i10) {
            return;
        }
        StringBuilder sbB = C0589l2.b(i10, i11, "onContainerSizeChanged new Win w = ", " h = ", " new C w = ");
        sbB.append(i12);
        sbB.append(" h = ");
        sbB.append(i13);
        Log.d("ExtraPaddingPolicy", sbB.toString());
        Log.d("ExtraPaddingPolicy", "onContainerSizeChanged old Win w = " + this.b + " h = " + this.f3200c + " old C w = " + this.d + " h = " + this.e);
        StringBuilder sb2 = new StringBuilder("onContainerSizeChanged density ");
        sb2.append(f10);
        sb2.append(" isInFloatingWindow = ");
        sb2.append(z4);
        Log.d("ExtraPaddingPolicy", sb2.toString());
        this.b = i10;
        this.f3200c = i11;
        this.d = i12;
        this.e = i13;
        float f11 = i12;
        this.f3201f = (1.0f * f11) / (((float) i10) * f10) >= 0.95f || z4;
        Log.d("ExtraPaddingPolicy", "onContainerSizeChanged isFullWindow " + this.f3201f);
        if (this.f3200c <= 550) {
            this.f3202g = 0;
            return;
        }
        int i14 = 0;
        while (true) {
            int[] iArr = this.f3203h;
            if (i14 >= iArr.length) {
                break;
            }
            int i15 = (int) (iArr[i14] * f10);
            if (i14 == 0 && i12 < i15) {
                this.f3202g = i14;
                break;
            } else if (i12 <= i15) {
                this.f3202g = i14;
                break;
            } else {
                if (i14 == iArr.length - 1) {
                    this.f3202g = i14 + 1;
                }
                i14++;
            }
        }
        int i16 = this.f3205j;
        if (i16 > 0) {
            float f12 = (f11 / f10) + 0.5f;
            float f13 = i16;
            if (f12 > f13) {
                this.f3206k = (int) ((f12 - f13) / 2.0f);
                return;
            }
        }
        this.f3206k = 0;
    }
}
