package J5;

import android.content.Context;
import android.content.res.Resources;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.concurrent.atomic.AtomicReference;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AtomicReference<b> f3866n = new AtomicReference<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3867a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3868c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3873j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3874k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3875l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3876m;

    @JacocoForceIgnore
    public static b a(Context context) {
        while (true) {
            AtomicReference<b> atomicReference = f3866n;
            b bVar = atomicReference.get();
            if (bVar != null) {
                return bVar;
            }
            b bVar2 = new b();
            bVar2.b(context);
            while (!atomicReference.compareAndSet(null, bVar2)) {
                if (atomicReference.get() != null) {
                    break;
                }
            }
            return bVar2;
        }
    }

    public final void b(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.e0l);
        this.f3867a = dimensionPixelOffset;
        this.b = (int) (dimensionPixelOffset * 1.3333334f);
        Log.d("WideSelfieConstants", "mStillPreviewWidth " + this.f3867a + ", mStillPreviewHeight = " + this.b, new Object[0]);
        this.f3868c = resources.getDimensionPixelSize(R.dimen.e0h) + 2;
        Log.d("WideSelfieConstants", "mThumbBgWidth " + this.f3868c + ", mStillPreviewWidth = " + this.f3867a, new Object[0]);
        this.d = resources.getDimensionPixelSize(R.dimen.e0f) + 2;
        this.f3869f = resources.getDimensionPixelSize(R.dimen.e0i) + 2;
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.e0g) + 2;
        this.f3870g = dimensionPixelSize;
        int i10 = this.f3868c;
        int i11 = this.f3867a;
        this.f3871h = i10 + i11;
        this.f3872i = this.d + i11;
        int i12 = this.f3869f;
        int i13 = this.b;
        this.f3874k = i12 + i13;
        this.f3875l = dimensionPixelSize + i13;
        c(context);
    }

    public final void c(Context context) {
        if (C3290b.P()) {
            this.e = C3290b.H() - 1;
        } else {
            this.e = (context.getResources().getDimensionPixelSize(R.dimen.dsy) + C3290b.t(0).top) - 1;
        }
        int i10 = this.e;
        this.f3873j = (i10 + 1) - (this.f3867a / 2);
        this.f3876m = (i10 + 1) - (this.b / 2);
    }
}
