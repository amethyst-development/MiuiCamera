package U1;

import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends a implements View.OnClickListener {
    @Override // U1.a
    public final SparseArray<TextView> b() {
        return null;
    }

    @Override // U1.a
    public final void e() {
        this.f8732c.removeAllViews();
        TextView textViewE = this.d.e(this.f8732c);
        boolean zH = Y.a.f10219f.h();
        textViewE.setTextColor(Y.d.f10231c.a(R.color.withe_cv, zH));
        if (zH) {
            Y.d.e(textViewE, R.style.h_z);
        } else {
            Y.d.e(textViewE, R.style.h_w);
        }
        textViewE.setText(R.string.fom);
        this.f8732c.addView(textViewE);
        super.a();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
    }
}
