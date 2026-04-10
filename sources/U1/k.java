package U1;

import A3.M;
import S3.g;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import com.android.camera.R;
import com.xiaomi.milive.data.LiveMasterProcessing;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends a implements View.OnClickListener {
    public SparseArray<l> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SparseArray<TextView> f8750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8751g;

    @Override // U1.a
    public final SparseArray<TextView> b() {
        return this.f8750f;
    }

    @Override // U1.a
    public final void d(int i10) {
        if (i10 == 0 || this.f8751g == i10) {
            return;
        }
        SparseArray<TextView> sparseArray = this.f8750f;
        TextView textView = this.b;
        if (textView != null) {
            textView.setContentDescription(textView.getText());
            this.b.setActivated(false);
        }
        if (sparseArray != null) {
            boolean z4 = sparseArray.size() > 1;
            TextView textView2 = sparseArray.get(i10);
            if (textView2 != null) {
                if (z4) {
                    textView2.setActivated(true);
                }
                this.b = textView2;
                textView2.setContentDescription(((Object) textView2.getText()) + ", " + textView2.getResources().getString(R.string.eu1));
            }
        }
        this.f8751g = i10;
    }

    @Override // U1.a
    public final void e() {
        this.f8732c.removeAllViews();
        this.f8750f = new SparseArray<>();
        SparseArray<l> sparseArray = this.e;
        if (sparseArray != null) {
            sparseArray.clear();
        } else {
            this.e = new SparseArray<>();
        }
        l lVar = new l();
        lVar.f8752a = 1;
        lVar.b = this.f8731a.getString(R.string.fr5);
        this.e.put(lVar.f8752a, lVar);
        l lVar2 = new l();
        lVar2.f8752a = 2;
        lVar2.b = this.f8731a.getString(R.string.fr3);
        this.e.put(lVar2.f8752a, lVar2);
        l lVar3 = new l();
        lVar3.f8752a = 3;
        lVar3.b = this.f8731a.getString(R.string.fom);
        this.e.put(lVar3.f8752a, lVar3);
        SparseArray<l> sparseArray2 = this.e;
        LiveMasterProcessing liveMasterProcessing = (LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class);
        boolean zH = Y.a.f10219f.h();
        for (int i10 = 0; i10 < sparseArray2.size(); i10++) {
            l lVarValueAt = sparseArray2.valueAt(i10);
            TextView textViewE = this.d.e(this.f8732c);
            if (zH) {
                Y.d.e(textViewE, R.style.h_z);
            } else {
                Y.d.e(textViewE, R.style.h_w);
            }
            textViewE.setText(lVarValueAt.b);
            textViewE.setTag(Integer.valueOf(lVarValueAt.f8752a));
            textViewE.setOnClickListener(this);
            boolean zEquals = String.valueOf(lVarValueAt.f8752a).equals(liveMasterProcessing.getType());
            textViewE.setActivated(zEquals);
            if (zEquals) {
                this.b = textViewE;
                this.f8751g = lVarValueAt.f8752a;
            }
            this.f8750f.put(lVarValueAt.f8752a, textViewE);
            this.f8732c.addView(textViewE);
        }
        super.a();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Z3.a.b()) {
            return;
        }
        String type = ((LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class)).getType();
        String strValueOf = String.valueOf(((Integer) view.getTag()).intValue());
        if (strValueOf.equals(type)) {
            return;
        }
        g.a.f8386a.d(Rc.k.class).ifPresent(new M(strValueOf, 1));
    }
}
