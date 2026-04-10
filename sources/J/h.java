package J;

import A.B;
import A.C;
import H.d;
import V3.InterfaceC1058a;
import android.graphics.Rect;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.android.camera.R;
import java.util.ArrayList;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes.dex */
public final class h extends n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3841j;

    @Override // J.e
    public final void a(H.m mVar) {
        View view = this.f3848a;
        TextView textView = (TextView) view.findViewById(R.id.location_text);
        ArrayList<String> arrayList = H.d.d;
        String strB = d.c.f3221a.b(1, 1, mVar.f3225a);
        if (strB.isEmpty()) {
            this.f3841j = false;
            return;
        }
        this.f3841j = true;
        k(textView, strB);
        float fMeasureText = textView.getPaint().measureText(strB);
        float dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.b_2);
        int iMin = Math.min(n.j(textView, fMeasureText, dimensionPixelSize), 3);
        int i10 = this.e;
        int i11 = this.f3850f;
        this.e = iMin <= 1 ? (int) Math.ceil(fMeasureText) : (int) dimensionPixelSize;
        int lineHeight = textView.getLineHeight() * iMin;
        this.f3850f = lineHeight;
        this.f3851g = this.e - i10;
        this.f3852h = lineHeight - i11;
    }

    @Override // J.n, J.e
    public final FrameLayout.LayoutParams b(float f10, int i10, H.m mVar, Rect rect) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (C3290b.U()) {
            View view = this.f3848a;
            layoutParams.leftMargin = view.getResources().getDimensionPixelSize(R.dimen.d3p);
            layoutParams.bottomMargin = view.getResources().getDimensionPixelSize(R.dimen.d3o);
        }
        if (i10 != 90) {
            if (i10 == 180) {
                layoutParams.gravity = GravityCompat.END;
            } else if (i10 != 270) {
                layoutParams.gravity = 80;
            } else {
                layoutParams.gravity = 8388693;
            }
        }
        return layoutParams;
    }

    @Override // J.n, J.e
    public final void c(float f10, int i10, H.m mVar, Rect rect) {
        if (this.f3841j) {
            super.c(f10, i10, mVar, rect);
        }
    }

    @Override // J.e
    public final int d() {
        return R.id.eg7;
    }

    @Override // J.n, J.e
    public final void e(H.m mVar, float f10, int i10, boolean z4) {
        mVar.b(z4 ? this.f3848a : null, f10, this.d.width(), this.d.height(), -i10);
    }

    @Override // J.n, J.e
    public final View g() {
        return this.f3848a.findViewById(R.id.location_text);
    }

    @Override // J.e
    public final int getId() {
        return R.id.location;
    }

    @Override // J.n, J.e
    public final boolean i() {
        if (!this.f3841j) {
            if (!N3.d.c()) {
                InterfaceC1058a.impl().ifPresent(new B(21));
            }
            return false;
        }
        ArrayList<String> arrayList = H.d.d;
        d.c.f3221a.getClass();
        if (H.d.d.isEmpty()) {
            return false;
        }
        InterfaceC1058a.impl().ifPresent(new C(17));
        return true;
    }

    @Override // J.n
    public final void l(int i10, Rect rect, Size size) {
        if (!C3290b.U()) {
            super.l(i10, rect, size);
            return;
        }
        boolean z4 = C3294f.f28108n;
        View view = this.f3848a;
        if (z4) {
            this.d.left = C3290b.i() - view.getResources().getDimensionPixelSize(R.dimen.b9y);
            this.d.bottom = rect.height() - view.getResources().getDimensionPixelSize(R.dimen.d3o);
        } else {
            this.d.left = view.getResources().getDimensionPixelSize(R.dimen.b9y) + C3290b.p(0).left;
            this.d.bottom = rect.height() - view.getResources().getDimensionPixelSize(R.dimen.d3o);
        }
        Rect rect2 = this.d;
        rect2.top = rect2.bottom - size.getHeight();
        Rect rect3 = this.d;
        rect3.right = size.getWidth() + rect3.left;
    }
}
