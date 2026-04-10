package i1;

import A.X;
import android.widget.SeekBar;
import cc.C1439d;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentCosmeticMirror;
import com.android.camera.ui.SeekBarCompat;
import com.android.camera2.compat.theme.custom.mm.top.C1615j;
import com.android.camera2.compat.theme.custom.mm.top.M;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import gd.C2643b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements SeekBarCompat.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentCosmeticMirror f22565a;

    public e(FragmentCosmeticMirror fragmentCosmeticMirror) {
        this.f22565a = fragmentCosmeticMirror;
    }

    @Override // com.android.camera.ui.SeekBarCompat.d
    public final void a() {
        if (C3294f.t()) {
            this.f22565a.getBaseModule().ifPresent(new C2643b(1));
        }
    }

    @Override // com.android.camera.ui.SeekBarCompat.d
    public final void c() {
        if (Z3.a.h()) {
            return;
        }
        C1439d.f().k();
    }

    @Override // com.android.camera.ui.SeekBarCompat.d
    public final void i() {
        if (C3294f.t()) {
            this.f22565a.getBaseModule().ifPresent(new C1615j(11));
        }
    }

    @Override // com.android.camera.ui.SeekBarCompat.d
    public final void n() {
        this.f22565a.getBaseModule().ifPresent(new M(10));
    }

    @Override // com.android.camera.ui.SeekBarCompat.d
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z4) {
        FragmentCosmeticMirror fragmentCosmeticMirror = this.f22565a;
        X.k(i10, "onProgressChanged: seek bar value = ", ((BaseFragmentV2) fragmentCosmeticMirror).TAG);
        if (z4 && fragmentCosmeticMirror.f13111c.isAccessibilityFocused()) {
            fragmentCosmeticMirror.f13111c.setProgress(i10);
        }
        fragmentCosmeticMirror.getBaseModule().ifPresent(new N0.f(seekBar, i10, 3));
        fragmentCosmeticMirror.e.onNext(Integer.valueOf(i10));
    }
}
