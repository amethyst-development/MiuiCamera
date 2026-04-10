package d2;

import A.C0580j3;
import V3.InterfaceC1098u0;
import V3.c1;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.ui.SeekBarCompat;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.C2292E;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import miuix.animation.Folme;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements h, SeekBarCompat.d, Consumer<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SeekBarCompat f20637a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Disposable f20638c;
    public FlowableEmitter<String> d;

    @Override // com.android.camera.ui.SeekBarCompat.d
    @JacocoForceIgnore
    public final void a() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // io.reactivex.functions.Consumer
    public final void accept(String str) throws Exception {
        String str2 = str;
        if (str2.equals(v.i0())) {
            return;
        }
        v.y0(str2);
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        interfaceC1098u0A.fd(str2);
    }

    @Override // d2.h
    public final void b() {
        O.b.e(this.f20637a);
    }

    @Override // d2.h
    public final boolean d() {
        SeekBarCompat seekBarCompat = this.f20637a;
        if (seekBarCompat == null || seekBarCompat.getVisibility() != 0) {
            return false;
        }
        b();
        return true;
    }

    @Override // d2.h
    public final View f() {
        return this.f20637a;
    }

    @Override // d2.h
    public final void g(Context context) {
        this.f20637a.setDegree(this.b);
        this.f20637a.setSupportShowValue(true);
        this.f20637a.setProgressDrawable(context.getResources().getDrawable(R.drawable.seekbar_style));
        this.f20637a.setCenterTwoWayMode(false);
        this.f20637a.setMin(0);
        this.f20637a.setMax(100);
        this.f20637a.setProgress(((C2292E) Z.a.i().v(C2292E.class)).h(), false);
        this.f20637a.getLayoutParams().height = context.getResources().getDimensionPixelSize(R.dimen.bwm);
        this.f20637a.setPadding(0, 0, 0, context.getResources().getDimensionPixelSize(R.dimen.bco));
        O.a.d(this.f20637a);
        if (this.f20638c != null) {
            return;
        }
        this.f20638c = Flowable.create(new C0580j3(this, 9), BackpressureStrategy.DROP).observeOn(CameraSchedulers.sCameraSetupScheduler).onBackpressureDrop(new Gd.b(2)).subscribe(this);
        this.f20637a.setOnSeekBarChangeListener(this);
    }

    @Override // d2.h
    public final boolean h() {
        return m(this.f20637a);
    }

    @Override // com.android.camera.ui.SeekBarCompat.d
    @JacocoForceIgnore
    public final void i() {
    }

    @Override // d2.h
    public final void j(Context context) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f20637a.getLayoutParams();
        if (C3290b.e()) {
            layoutParams.width = -2;
            layoutParams.height = -1;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        this.f20637a.setLayoutParams(layoutParams);
    }

    @Override // d2.h
    public final void k(Context context) {
        g(context);
        this.f20637a.getLayoutParams().height = context.getResources().getDimensionPixelSize(R.dimen.bcu);
        this.f20637a.setPadding(0, 0, 0, 0);
        O.a.d(this.f20637a);
    }

    @Override // d2.h
    public final void l() {
        SeekBarCompat seekBarCompat = this.f20637a;
        if (seekBarCompat != null) {
            seekBarCompat.getClass();
            Folme.clean(seekBarCompat);
        }
        Disposable disposable = this.f20638c;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.f20638c.dispose();
    }

    @Override // com.android.camera.ui.SeekBarCompat.d
    public final String o(int i10) {
        return ((C2292E) Z.a.i().v(C2292E.class)).k(i10);
    }

    @Override // com.android.camera.ui.SeekBarCompat.d
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z4) {
        c1 c1VarA = c1.a();
        String strO = o(i10);
        if (c1VarA != null && z4) {
            if (this.f20637a.isAccessibilityFocused()) {
                this.f20637a.setProgress(i10);
            } else {
                c1VarA.alertUpdateValue(4, 0, "f" + strO);
            }
        }
        this.d.onNext(strO);
    }

    @Override // d2.h
    public final void provideRotateItem(List<View> list, int i10) {
        this.b = i10;
        SeekBarCompat seekBarCompat = this.f20637a;
        if (seekBarCompat == null || !m(seekBarCompat)) {
            return;
        }
        this.f20637a.setDegree(this.b);
    }
}
