package U1;

import S3.g;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.camera.R;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase;
import com.android.camera.log.LogU;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import f0.C2309k;
import j0.C2784a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends a implements View.OnClickListener {
    public Tc.v e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SparseArray<l> f8753f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SparseArray<TextView> f8754g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f8755h;

    @Override // U1.a
    public final SparseArray<TextView> b() {
        return this.f8754g;
    }

    @Override // U1.a
    public final void c(Context context, LinearLayout linearLayout, FragmentBottomMenuBase.a aVar) {
        super.c(context, linearLayout, aVar);
        this.e = (Tc.v) Z.a.d().a(Tc.v.class);
    }

    @Override // U1.a
    public final void e() {
        this.f8732c.removeAllViews();
        this.f8754g = new SparseArray<>();
        SparseArray<l> sparseArray = this.f8753f;
        if (sparseArray != null) {
            sparseArray.clear();
        } else {
            this.f8753f = new SparseArray<>();
        }
        String componentValue = ((C2309k) Z.a.i().v(C2309k.class)).getComponentValue(184);
        e0.q qVar = ((C2784a.C0314a) Z.a.h()).b;
        qVar.B(qVar.f21573r);
        int i10 = this.e.f8605f;
        if (i10 == 2) {
            l lVar = new l();
            lVar.f8752a = -1;
            lVar.b = this.f8731a.getString(R.string.jt);
            this.f8753f.put(lVar.f8752a, lVar);
        } else if (i10 == 3) {
            l lVar2 = new l();
            lVar2.f8752a = -1;
            lVar2.b = this.f8731a.getString(R.string.gpa);
            this.f8753f.put(lVar2.f8752a, lVar2);
        } else if (i10 != 4) {
            l lVar3 = new l();
            lVar3.f8752a = 0;
            lVar3.b = this.f8731a.getString(R.string.fx4);
            this.f8753f.put(lVar3.f8752a, lVar3);
            if (!TtmlNode.TAG_BODY.equals(componentValue)) {
                l lVar4 = new l();
                lVar4.f8752a = 1;
                lVar4.b = this.f8731a.getString(R.string.fx3);
                this.f8753f.put(lVar4.f8752a, lVar4);
            }
        } else {
            l lVar5 = new l();
            lVar5.f8752a = -1;
            lVar5.b = this.f8731a.getString(R.string.f2x);
            this.f8753f.put(lVar5.f8752a, lVar5);
        }
        SparseArray<l> sparseArray2 = this.f8753f;
        sparseArray2.size();
        boolean zH = Y.a.f10219f.h();
        for (int i11 = 0; i11 < sparseArray2.size(); i11++) {
            l lVarValueAt = sparseArray2.valueAt(i11);
            TextView textViewE = this.d.e(this.f8732c);
            if (zH) {
                Y.d.e(textViewE, R.style.h_z);
            } else {
                Y.d.e(textViewE, R.style.h_w);
            }
            textViewE.setText(lVarValueAt.b);
            textViewE.setTag(Integer.valueOf(lVarValueAt.f8752a));
            textViewE.setOnClickListener(this);
            int i12 = this.e.e;
            if (i12 == 101 && lVarValueAt.f8752a == 1) {
                this.b = textViewE;
                textViewE.setActivated(true);
            } else if (i12 == 100 && lVarValueAt.f8752a == 0) {
                this.b = textViewE;
                textViewE.setActivated(true);
            } else {
                textViewE.setActivated(false);
            }
            this.f8754g.put(lVarValueAt.f8752a, textViewE);
            this.f8732c.addView(textViewE);
        }
        super.a();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f8755h < 300) {
            return;
        }
        this.f8755h = jCurrentTimeMillis;
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.E0() && this.e.f8605f == 1 && !Z3.a.b()) {
            Yc.a aVar = (Yc.a) g.a.f8386a.c(Yc.a.class);
            int iIntValue = ((Integer) view.getTag()).intValue();
            if (iIntValue == 0) {
                LogU.i("MimojiMenu", "onClick MIMOJI_HUMEN");
                Tc.v vVar = this.e;
                if (vVar.e == 100) {
                    return;
                }
                vVar.e = 100;
                e();
                if (aVar != null) {
                    aVar.G5();
                    return;
                }
                return;
            }
            if (iIntValue != 1) {
                return;
            }
            LogU.i("MimojiMenu", "onClick MIMOJI_CARTOON");
            Tc.v vVar2 = this.e;
            if (vVar2.e != 101) {
                vVar2.e = 101;
                e();
                if (aVar != null) {
                    aVar.G5();
                }
            }
        }
    }
}
