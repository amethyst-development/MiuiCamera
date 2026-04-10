package p2;

import A.Y1;
import P5.C0998h;
import V3.B;
import android.app.Application;
import android.view.View;
import com.android.camera.R;
import com.android.camera.data.data.compat.ComponentThemeCompat;
import com.android.camera.features.mode.capture.x;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface;
import f0.d0;
import java.util.List;
import kotlin.jvm.internal.l;
import p2.f;
import p2.g;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f27418a;
    public final int b;

    public i(Application context, int i10) {
        l.f(context, "context");
        this.f27418a = context;
        this.b = i10;
    }

    public final c a() {
        f.a aVar = new f.a(5);
        aVar.f27412s = R.layout.e7x;
        aVar.f27402n = 1;
        aVar.f27413t = new x(this.f27418a, this.b);
        aVar.f27399k = true;
        aVar.f27398j = true;
        aVar.f27392a = new L1.b(5);
        aVar.f27395g = R.string.ew8;
        return new f(aVar);
    }

    public final g b(boolean z4) {
        Object objV = Z.a.i().v(d0.class);
        l.c(objV);
        d0 d0Var = (d0) objV;
        int i10 = z4 ? 1 : 24;
        int i11 = this.b;
        boolean zJ = z4 ? d0Var.j(i11, d0Var.F()) : d0Var.j(i11, MiThemeCompat.getImpl().getOperationNewTopMenu().filterShineForBeauty(d0Var.y(), false));
        g.a aVar = new g.a(i10);
        aVar.f27402n = 3;
        aVar.d = MiThemeCompat.getImpl().getOperationNewTopMenu().getCreateFilter();
        aVar.f27395g = R.string.erk;
        aVar.f27398j = ComponentThemeCompat.getImpl().getComponentThemeFilter().supportChangeColor(zJ);
        aVar.f27392a = new Ya.d(10);
        return aVar.a();
    }

    public final c c(int i10) {
        f.a aVar = new f.a(19);
        aVar.f27402n = i10;
        aVar.f27412s = R.layout.e7w;
        aVar.f27413t = new H1.a(171, this.f27418a, R.string.etm);
        aVar.f27399k = true;
        aVar.f27398j = true;
        new H1.i(4);
        aVar.f27405q = C0998h.x1() ? null : new H1.b();
        aVar.f27392a = new K1.b(8);
        aVar.f27395g = R.string.etm;
        return new f(aVar);
    }

    public final g d(int i10) {
        return e(i10, ComponentThemeCompat.getImpl().getComponentThemeFilter().supportShineSecondPanel(true));
    }

    public final g e(int i10, boolean z4) {
        boolean zSupportShineSecondPanel = ComponentThemeCompat.getImpl().getComponentThemeFilter().supportShineSecondPanel(z4);
        int createFilter = zSupportShineSecondPanel ? R.drawable.ic_vector_shine_cv : MiThemeCompat.getImpl().getOperationNewTopMenu().getCreateFilter();
        int i11 = zSupportShineSecondPanel ? R.string.eq_ : R.string.erk;
        final d0 d0Var = (d0) Z.a.i().v(d0.class);
        MiThemeOperationNewTopMenuInterface operationNewTopMenu = MiThemeCompat.getImpl().getOperationNewTopMenu();
        l.c(d0Var);
        final List<com.android.camera.data.data.d> listFilterShineForBeauty = operationNewTopMenu.filterShineForBeauty(d0Var.y(), false);
        g.a aVar = new g.a(1);
        aVar.f27402n = i10;
        aVar.d = createFilter;
        aVar.f27395g = i11;
        aVar.f27401m = null;
        aVar.f27398j = ComponentThemeCompat.getImpl().getComponentThemeFilter().supportChangeColor(d0Var.j(this.b, listFilterShineForBeauty));
        aVar.f27392a = new View.OnClickListener() { // from class: p2.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                B.impl().ifPresent(new Y1(1, d0Var, listFilterShineForBeauty));
            }
        };
        return aVar.a();
    }
}
