package rh;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends AbstractC3279a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f28036a;
    public Drawable b;

    @Override // qh.d
    public final void L4() {
    }

    @Override // qh.d
    public final void We() {
    }

    @Override // rh.AbstractC3279a
    public final boolean a() {
        return false;
    }

    @Override // rh.AbstractC3279a
    public final View b() {
        return this.f28036a;
    }

    @Override // rh.AbstractC3279a
    public final ViewGroup.LayoutParams c() {
        return this.f28036a.getLayoutParams();
    }

    @Override // rh.AbstractC3279a
    public final void d() {
    }

    @Override // rh.AbstractC3279a
    public final void e() {
    }

    @Override // rh.AbstractC3279a
    public final void f(View view, boolean z4) {
        View view2 = this.f28036a;
        if (view2 != null) {
            if (Zh.h.d(view2.getContext())) {
                this.f28036a.setBackground(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
            } else {
                this.f28036a.setBackground(this.b);
            }
        }
    }

    @Override // rh.AbstractC3279a
    public final boolean g() {
        return false;
    }

    @Override // rh.AbstractC3279a
    public final void i() {
    }

    @Override // rh.AbstractC3279a
    public final ViewGroup j(View view, boolean z4) {
        this.f28036a = view;
        return (ViewGroup) view;
    }

    @Override // rh.AbstractC3279a
    public final void k(boolean z4) {
    }

    @Override // rh.AbstractC3279a
    public final void l(boolean z4) {
    }

    @Override // rh.AbstractC3279a
    public final void m(qh.e eVar) {
    }

    @Override // rh.AbstractC3279a
    public final boolean n() {
        return false;
    }

    @Override // rh.AbstractC3279a
    public final void o() {
    }

    @Override // qh.d
    public final void r9() {
    }
}
