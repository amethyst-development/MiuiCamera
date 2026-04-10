package J;

import A.E;
import A.F;
import A.W;
import H.d;
import V3.InterfaceC1058a;
import android.graphics.Rect;
import android.text.format.DateFormat;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.android.camera.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes.dex */
public final class j extends n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3843j;

    @Override // J.e
    public final void a(H.m mVar) {
        View view = this.f3848a;
        TextView textView = (TextView) view.findViewById(R.id.location_time_2_location);
        TextView textView2 = (TextView) view.findViewById(R.id.location_time_2_time);
        ArrayList<String> arrayList = H.d.d;
        String strB = d.c.f3221a.b(0, 1, mVar.f3225a);
        if (strB.isEmpty()) {
            this.f3843j = false;
            return;
        }
        this.f3843j = true;
        String str = new SimpleDateFormat(W.h(new StringBuilder("yyyy.MM.dd "), DateFormat.is24HourFormat(view.getContext()) ? "HH" : "hh", ":mm"), Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis()));
        k(textView, strB);
        k(textView2, str);
        int i10 = this.e;
        int i11 = this.f3850f;
        int iMin = Math.min(n.j(textView, textView.getPaint().measureText(strB), textView.getMaxWidth()), 3);
        this.e = (int) Math.ceil(Math.max(Math.min(textView2.getPaint().measureText(str), textView2.getMaxWidth()), Math.min(r10, r5)));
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
            layoutParams.bottomMargin = view.getResources().getDimensionPixelSize(R.dimen.d3o);
            layoutParams.leftMargin = view.getResources().getDimensionPixelSize(R.dimen.d3q);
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
        if (this.f3843j) {
            super.c(f10, i10, mVar, rect);
        }
    }

    @Override // J.e
    public final int d() {
        return R.id.eg6;
    }

    @Override // J.n, J.e
    public final void e(H.m mVar, float f10, int i10, boolean z4) {
        mVar.b(z4 ? this.f3848a : null, f10, this.d.width(), this.d.height(), -i10);
    }

    @Override // J.n, J.e
    public final View g() {
        return this.f3848a.findViewById(R.id.location_time_2_location);
    }

    @Override // J.e
    public final int getId() {
        return R.id.location_time_2;
    }

    @Override // J.n, J.e
    public final boolean i() {
        if (!this.f3843j) {
            if (!N3.d.c()) {
                InterfaceC1058a.impl().ifPresent(new E(20));
            }
            return false;
        }
        ArrayList<String> arrayList = H.d.d;
        d.c.f3221a.getClass();
        if (H.d.d.isEmpty()) {
            return false;
        }
        InterfaceC1058a.impl().ifPresent(new F(21));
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
            this.d.left = C3290b.i() - view.getResources().getDimensionPixelSize(R.dimen.d3r);
            this.d.bottom = rect.height() - view.getResources().getDimensionPixelSize(R.dimen.d3o);
        } else {
            this.d.left = view.getResources().getDimensionPixelSize(R.dimen.b9q) + C3290b.p(0).left;
            this.d.bottom = rect.height() - view.getResources().getDimensionPixelSize(R.dimen.d3o);
        }
        Rect rect2 = this.d;
        rect2.top = rect2.bottom - size.getHeight();
        Rect rect3 = this.d;
        rect3.right = size.getWidth() + rect3.left;
    }
}
