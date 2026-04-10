package U1;

import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.xiaomi.camera.basic.Global;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends a implements View.OnClickListener {
    public SparseArray<l> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SparseArray<TextView> f8749f;

    @Override // U1.a
    public final SparseArray<TextView> b() {
        return this.f8749f;
    }

    @Override // U1.a
    public final void e() {
        this.f8732c.removeAllViews();
        this.f8749f = new SparseArray<>();
        SparseArray<l> sparseArray = this.e;
        if (sparseArray == null) {
            this.e = new SparseArray<>();
            l lVar = new l();
            lVar.f8752a = 0;
            lVar.b = Global.getApplication().getString(R.string.fqy);
            this.e.put(0, lVar);
            sparseArray = this.e;
        }
        sparseArray.size();
        boolean zH = Y.a.f10219f.h();
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            l lVarValueAt = sparseArray.valueAt(i10);
            TextView textViewE = this.d.e(this.f8732c);
            if (zH) {
                Y.d.e(textViewE, R.style.h_z);
            } else {
                Y.d.e(textViewE, R.style.h_w);
            }
            textViewE.setText(lVarValueAt.b);
            textViewE.setTag(Integer.valueOf(lVarValueAt.f8752a));
            textViewE.setOnClickListener(this);
            if (lVarValueAt.f8752a == 0) {
                textViewE.setActivated(true);
                this.b = textViewE;
            } else {
                textViewE.setActivated(false);
            }
            this.f8749f.put(lVarValueAt.f8752a, textViewE);
            this.f8732c.addView(textViewE);
        }
        super.a();
        SparseArray<TextView> sparseArray2 = this.f8749f;
        TextView textView = this.b;
        if (textView != null) {
            textView.setContentDescription(textView.getText());
            this.b.setActivated(false);
        }
        if (sparseArray2 != null) {
            boolean z4 = sparseArray2.size() > 1;
            TextView textView2 = sparseArray2.get(0);
            if (textView2 != null) {
                if (z4) {
                    textView2.setActivated(true);
                }
                this.b = textView2;
                textView2.setContentDescription(((Object) textView2.getText()) + ", " + textView2.getResources().getString(R.string.eu1));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    @JacocoForceIgnore
    public final void onClick(View view) {
    }
}
