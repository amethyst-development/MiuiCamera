package gd;

import A.C0628t2;
import Tc.v;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.content.res.ResourcesCompat;
import com.android.camera.R;
import com.android.camera.log.LogU;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22270a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22271c;
    public Context d;
    public RelativeLayout e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinearLayout f22272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LinearLayout f22273g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LinearLayout f22274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f22275i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LinearLayout f22276j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinearLayout f22277k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LinearLayout f22278l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f22279m;

    public final void a() {
        StringBuilder sb2 = new StringBuilder(", ");
        Context context = this.d;
        sb2.append(context.getString(R.string.eu1));
        String string = sb2.toString();
        if (this.b) {
            this.f22275i.setBackground(ResourcesCompat.getDrawable(context.getResources(), R.drawable.gif_round_corner_selected, null));
            this.f22277k.setBackground(ResourcesCompat.getDrawable(context.getResources(), R.drawable.gif_round_corner_selected, null));
            this.f22275i.setContentDescription(context.getString(R.string.fvw) + string);
            this.f22277k.setContentDescription(context.getString(R.string.fvw) + string);
        } else {
            this.f22275i.setBackground(ResourcesCompat.getDrawable(context.getResources(), R.drawable.gif_round_corner_default, null));
            this.f22277k.setBackground(ResourcesCompat.getDrawable(context.getResources(), R.drawable.gif_round_corner_default, null));
            this.f22275i.setContentDescription(context.getString(R.string.fvw));
            this.f22277k.setContentDescription(context.getString(R.string.fvw));
        }
        ((v) Z.a.d().a(v.class)).a(1);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        this.f22272f.setVisibility(8);
        this.f22273g.setVisibility(0);
        if (this.f22271c) {
            this.f22276j.setBackground(ResourcesCompat.getDrawable(context.getResources(), R.drawable.gif_round_corner_selected, null));
            this.f22278l.setBackground(ResourcesCompat.getDrawable(context.getResources(), R.drawable.gif_round_corner_selected, null));
            this.f22276j.setContentDescription(context.getString(R.string.fw1) + string);
            this.f22278l.setContentDescription(context.getString(R.string.fw1) + string);
        } else {
            this.f22276j.setBackground(ResourcesCompat.getDrawable(context.getResources(), R.drawable.gif_round_corner_default, null));
            this.f22278l.setBackground(ResourcesCompat.getDrawable(context.getResources(), R.drawable.gif_round_corner_default, null));
            this.f22276j.setContentDescription(context.getString(R.string.fw1));
            this.f22278l.setContentDescription(context.getString(R.string.fw1));
        }
        this.e.invalidate();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g gVar = this.f22279m;
        if (gVar == null || !gVar.f() || this.f22279m.f22259s) {
            return;
        }
        int id2 = view.getId();
        if (id2 == R.id.ll_clear_bg) {
            LogU.i("MIMOJI_GifViewPresenter", "onClick clear bg");
            this.f22270a = !this.f22270a;
            a();
            g gVar2 = this.f22279m;
            boolean z4 = this.f22270a;
            if (gVar2.f()) {
                if (z4 && gVar2.f22261u) {
                    Hg.g.F(gVar2.f22247g, true, false);
                    gVar2.f22248h.setIsAllowInput(false);
                }
                gVar2.k(true);
                gVar2.f22251k.PausePreView();
                if (z4) {
                    gVar2.f22256p |= 1;
                } else {
                    gVar2.f22256p &= -2;
                }
                gVar2.f22240W.post(new Be.g(gVar2, z4, 1));
            }
        } else if (id2 == R.id.ll_accelerate2 || id2 == R.id.ll_accelerate) {
            LogU.i("MIMOJI_GifViewPresenter", "onClick accelerate");
            this.b = !this.b;
            a();
            g gVar3 = this.f22279m;
            boolean z7 = this.b;
            gVar3.k(true);
            gVar3.f22251k.PausePreView();
            gVar3.f22240W.post(new Oc.b(gVar3, z7, 2));
        } else if (id2 == R.id.ll_reverse2 || id2 == R.id.ll_reverse) {
            LogU.i("MIMOJI_GifViewPresenter", "onClick reverse");
            this.f22271c = !this.f22271c;
            a();
            g gVar4 = this.f22279m;
            boolean z10 = this.f22271c;
            gVar4.k(true);
            gVar4.f22251k.PausePreView();
            gVar4.f22240W.post(new f(gVar4, z10, 0));
        }
        if (C0628t2.f402f.d) {
            view.postDelayed(new i(view, 0), 100L);
        }
    }
}
