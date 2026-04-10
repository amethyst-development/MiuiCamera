package A;

import android.util.SparseIntArray;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: renamed from: A.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0602o0 {
    public Disposable d;
    public ObservableEmitter<a> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f351h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f353j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f354k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f348c = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseIntArray f352i = new SparseIntArray(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f347a = com.android.camera.data.data.v.k();
    public final float[] b = ((f0.e0) Z.a.i().v(f0.e0.class)).f21829f;

    /* JADX INFO: renamed from: A.o0$a */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f355a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f356c;
        public boolean d;
    }

    public C0602o0(boolean z4) {
        int i10 = 0;
        boolean z7 = C3593b.f29847h;
        this.f354k = C3593b.C0436b.f29857a.e.L0();
        this.f353j = !C3290b.Z();
        c(z4);
        this.d = Observable.create(new C0577j0(this, i10)).debounce(500L, TimeUnit.MILLISECONDS).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new C0582k0(this, i10));
    }

    public final void a(int i10, int i11, boolean z4) {
        if (com.android.camera.data.data.v.L(i10)) {
            return;
        }
        this.f349f = i11;
        Log.d("AutoSelectZoomManager", "autoSwitchFrontLens: faceCount = " + this.f349f + ", orientationChanged = " + z4 + ", mIsIgnoreSmallFace = " + this.f353j, new Object[0]);
        int iB = this.f348c;
        if (iB < 0) {
            iB = b(com.android.camera.data.data.h.J(i10));
        }
        int iB2 = b(Wb.g.a());
        if (!this.f351h && iB2 > 0) {
            V3.c1.impl().ifPresent(new C0587l0(0));
        }
        int i12 = this.f349f;
        SparseIntArray sparseIntArray = this.f352i;
        int i13 = sparseIntArray.get(i12, -1);
        if (i13 == -1) {
            i13 = sparseIntArray.get(sparseIntArray.keyAt(sparseIntArray.size() - 1));
        }
        ObservableEmitter<a> observableEmitter = this.e;
        if (observableEmitter == null || observableEmitter.isDisposed()) {
            return;
        }
        ObservableEmitter<a> observableEmitter2 = this.e;
        float f10 = this.f347a[i13];
        a aVar = new a();
        aVar.f356c = f10;
        aVar.f355a = i13;
        aVar.b = iB;
        aVar.d = z4;
        observableEmitter2.onNext(aVar);
    }

    public final int b(float f10) {
        for (int length = this.f347a.length - 1; length >= 0; length--) {
            if (f10 >= this.f347a[length]) {
                return length;
            }
        }
        return -1;
    }

    public final void c(boolean z4) {
        d(z4);
        this.f348c = -1;
        this.f351h = F3.f.T().f2680a.f2662a == F3.f.T().J();
        this.f349f = 0;
    }

    public final void d(boolean z4) {
        SparseIntArray sparseIntArray = this.f352i;
        int i10 = this.f354k;
        if (i10 == 1 || sparseIntArray.size() == 0) {
            int i11 = 2;
            if (i10 == 2) {
                z4 = false;
            }
            sparseIntArray.clear();
            int i12 = 0;
            while (true) {
                float[] fArr = this.f347a;
                if (i12 >= fArr.length) {
                    i12 = 0;
                    break;
                } else if (Math.abs(1.0f - fArr[i12]) >= 1.0E-4f) {
                    i12++;
                } else if (z4 && i12 > 0) {
                    i12--;
                }
            }
            sparseIntArray.put(0, i12);
            sparseIntArray.put(1, i12);
            int i13 = i12 - 1;
            while (i13 >= 0) {
                sparseIntArray.put(i11, i13);
                i13--;
                i11++;
            }
        }
    }
}
