package Ng;

import Ng.d;
import V3.j1;
import We.s;
import android.view.View;
import b0.C1300h;
import b0.C1327v;
import b0.F;
import b0.U;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.List;
import lf.l;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5875a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5876c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f5875a = i10;
        this.b = obj;
        this.f5876c = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f5875a) {
            case 0:
                ((d.a) this.f5876c).getClass();
                ((d) this.b).c(null);
                return s.f9920a;
            case 1:
                return C1327v.w((List) this.b, (C1327v) this.f5876c, (C1300h) obj);
            case 2:
                return TopConfigItemUtil.getHdrItemBuilder$lambda$196$lambda$194$lambda$192((F) this.b, (View) this.f5876c, (j1) obj);
            default:
                return TopConfigItemUtil.getRatioItemBuilder$lambda$322$lambda$320$lambda$318((U) this.b, (View) this.f5876c, (j1) obj);
        }
    }
}
