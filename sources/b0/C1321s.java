package b0;

import V3.j1;
import android.view.View;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.List;

/* JADX INFO: renamed from: b0.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1321s implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11314a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11315c;

    public /* synthetic */ C1321s(int i10, Object obj, Object obj2) {
        this.f11314a = i10;
        this.b = obj;
        this.f11315c = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f11314a) {
            case 0:
                return C1327v.h((List) this.b, (C1327v) this.f11315c, (K) obj);
            default:
                return TopConfigItemUtil.getVideoQualityItemBuilder$lambda$497$lambda$495$lambda$489((C1301h0) this.b, (View) this.f11315c, (j1) obj);
        }
    }
}
