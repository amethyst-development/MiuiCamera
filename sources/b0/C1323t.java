package b0;

import V3.j1;
import android.view.View;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import f0.C2291D;
import java.util.List;

/* JADX INFO: renamed from: b0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1323t implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11316a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11317c;

    public /* synthetic */ C1323t(int i10, Object obj, Object obj2) {
        this.f11316a = i10;
        this.b = obj;
        this.f11317c = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f11316a) {
            case 0:
                return C1327v.n((List) this.b, (C1327v) this.f11317c, (C2291D) obj);
            default:
                return TopConfigItemUtil.getMeterItemBuilder$lambda$240$lambda$238$lambda$236((K) this.b, (View) this.f11317c, (j1) obj);
        }
    }
}
