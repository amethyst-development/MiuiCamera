package M;

import A.T1;
import Xb.C1113c;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.InterfaceC1480a;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public volatile FlowableEmitter<Integer> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Disposable f5058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ValueAnimator f5059g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5061i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5062j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<InterfaceC1480a> f5056a = new SparseArray<>();
    public final SparseArray<k3.j> b = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f5057c = new AtomicBoolean(true);
    public final AtomicBoolean d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5060h = -1;

    public g() {
        Flowable.create(new T1(this), BackpressureStrategy.BUFFER).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new F3.h(this, 1));
    }

    public final void a(int i10) {
        int i11 = 0;
        int i12 = CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        int i13 = i10 >= 0 ? i10 % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : (i10 % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        if (this.f5060h != i13 || this.d.getAndSet(false)) {
            int i14 = this.f5060h;
            boolean z4 = i14 != -1;
            int i15 = i13 - i14;
            if (i15 < 0) {
                i15 += CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            }
            if (i15 > 180) {
                i15 -= CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            }
            boolean z7 = i15 <= 0;
            this.f5060h = i13;
            int i16 = this.f5061i;
            boolean z10 = (i16 == 0 || i16 == 360) && !Yb.e.b(this.f5059g);
            if (this.f5060h == 0 && z10) {
                Log.w("AnimationComposite", "disposeRotation, return", new Object[0]);
                return;
            }
            StringBuilder sb2 = new StringBuilder("disposeRotation, target degree: ");
            sb2.append(this.f5062j);
            sb2.append(" -> ");
            int i17 = (360 - i13) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            sb2.append(i17);
            sb2.append(", current degree: ");
            sb2.append(this.f5061i);
            Log.d("AnimationComposite", sb2.toString(), new Object[0]);
            this.f5062j = i17;
            ArrayList<View> arrayList = new ArrayList();
            SparseArray<InterfaceC1480a> sparseArray = this.f5056a;
            if (sparseArray.size() > 0) {
                for (int i18 = 0; i18 < sparseArray.size(); i18++) {
                    InterfaceC1480a interfaceC1480aValueAt = sparseArray.valueAt(i18);
                    if (interfaceC1480aValueAt.canProvide()) {
                        interfaceC1480aValueAt.provideRotateItem(arrayList, this.f5062j);
                    }
                }
            }
            if (!z4) {
                this.f5061i = this.f5062j;
                for (View view : arrayList) {
                    if (view != null) {
                        view.setRotation(this.f5062j);
                    }
                }
                return;
            }
            ValueAnimator valueAnimator = this.f5059g;
            Yb.d dVar = Yb.d.f10301a;
            if (valueAnimator != null && valueAnimator.isRunning() && this.f5061i == this.f5062j) {
                C1113c.a(new Animator[]{this.f5059g}, dVar);
                Log.w("AnimationComposite", "disposeRotation, animator run slow, set to the end, current degree: " + this.f5061i + ", target degree: " + this.f5062j, new Object[0]);
            }
            int i19 = this.f5061i;
            int i20 = this.f5062j;
            if (i19 == i20) {
                Log.w("AnimationComposite", "disposeRotation, no need to run animator, current degree: " + this.f5061i + ", target degree: " + this.f5062j, new Object[0]);
                return;
            }
            if (z7) {
                if (i19 == 360) {
                    i19 = 0;
                }
                if (i20 != 0) {
                }
                C1113c.a(new Animator[]{this.f5059g}, dVar);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i19, i12);
                this.f5059g = valueAnimatorOfInt;
                valueAnimatorOfInt.addUpdateListener(new b(i11, this, arrayList));
                this.f5059g.addListener(new f(this, i12, arrayList));
                this.f5059g.setInterpolator(new Ui.j());
                this.f5059g.setDuration(200L);
                this.f5059g.start();
            }
            if (i19 == 0) {
                i19 = 360;
            }
            if (i20 == 360) {
                i20 = 0;
            }
            i12 = i20;
            C1113c.a(new Animator[]{this.f5059g}, dVar);
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i19, i12);
            this.f5059g = valueAnimatorOfInt2;
            valueAnimatorOfInt2.addUpdateListener(new b(i11, this, arrayList));
            this.f5059g.addListener(new f(this, i12, arrayList));
            this.f5059g.setInterpolator(new Ui.j());
            this.f5059g.setDuration(200L);
            this.f5059g.start();
        }
    }

    public final boolean b() {
        return (this.e == null || this.e.isCancelled()) ? false : true;
    }

    public final void c(int i10) {
        if (b()) {
            this.e.onNext(Integer.valueOf(i10));
        }
    }

    public final void d(int i10, @NonNull InterfaceC1480a interfaceC1480a) {
        this.f5056a.put(i10, interfaceC1480a);
        Log.d("AnimationComposite", "put, key " + i10 + ", value " + interfaceC1480a, new Object[0]);
        this.b.put(i10, (k3.j) interfaceC1480a);
    }

    public final void e(boolean z4) {
        SparseArray<InterfaceC1480a> sparseArray = this.f5056a;
        if (sparseArray.size() > 0) {
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                InterfaceC1480a interfaceC1480aValueAt = sparseArray.valueAt(i10);
                if (interfaceC1480aValueAt.canProvide() && interfaceC1480aValueAt.isEnableClick() != z4) {
                    interfaceC1480aValueAt.setClickEnable(z4);
                }
            }
        }
    }
}
