package J;

import A.C0587l0;
import V3.InterfaceC1058a;
import android.graphics.Rect;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.camera.R;
import java.text.SimpleDateFormat;
import java.util.Locale;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes.dex */
public final class o extends n {
    @Override // J.e
    public final void a(H.m mVar) {
        Locale locale = Locale.ENGLISH;
        String[] strArrSplit = new SimpleDateFormat("MMM-dd-hh:mm a", locale).format(Long.valueOf(System.currentTimeMillis())).split("-");
        View view = this.f3848a;
        TextView textView = (TextView) view.findViewById(R.id.month);
        TextView textView2 = (TextView) view.findViewById(R.id.date);
        TextView textView3 = (TextView) view.findViewById(R.id.hour);
        textView.setText(strArrSplit[0].toUpperCase(locale));
        textView2.setText(strArrSplit[1]);
        textView3.setText(strArrSplit[2]);
    }

    @Override // J.n, J.e
    public final FrameLayout.LayoutParams b(float f10, int i10, H.m mVar, Rect rect) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (C3290b.U() && !C3294f.f28108n) {
            layoutParams.bottomMargin = this.f3848a.getResources().getDimensionPixelSize(R.dimen.d6g);
        }
        if (i10 == 90) {
            layoutParams.gravity = 16;
        } else if (i10 == 180) {
            layoutParams.gravity = 1;
        } else if (i10 != 270) {
            layoutParams.gravity = 81;
        } else {
            layoutParams.gravity = 8388629;
        }
        return layoutParams;
    }

    @Override // J.n, J.e
    public final void c(float f10, int i10, H.m mVar, Rect rect) {
        float f11 = i10;
        View view = this.f3848a;
        view.setRotation(f11);
        this.d = new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        l(((FrameLayout.LayoutParams) view.getLayoutParams()).gravity, rect, new Size(this.d.width(), this.d.height()));
    }

    @Override // J.e
    public final int d() {
        return R.id.emr;
    }

    @Override // J.e
    public final int getId() {
        return R.id.time;
    }

    @Override // J.n, J.e
    public final boolean i() {
        InterfaceC1058a.impl().ifPresent(new C0587l0(18));
        return true;
    }

    @Override // J.n
    public final void l(int i10, Rect rect, Size size) {
        if (!C3290b.U() || C3294f.f28108n) {
            super.l(i10, rect, size);
            return;
        }
        this.d.bottom = rect.height() - this.f3848a.getResources().getDimensionPixelSize(R.dimen.d6g);
        Rect rect2 = this.d;
        rect2.top = rect2.bottom - size.getHeight();
        this.d.left = Math.round((rect.width() - size.getWidth()) / 2.0f);
        Rect rect3 = this.d;
        rect3.right = size.getWidth() + rect3.left;
    }
}
