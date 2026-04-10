package b0;

import V3.j1;
import android.view.View;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.List;

/* JADX INFO: renamed from: b0.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1325u implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11319a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11320c;

    public /* synthetic */ C1325u(int i10, Object obj, Object obj2) {
        this.f11319a = i10;
        this.b = obj;
        this.f11320c = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f11319a) {
            case 0:
                return C1327v.g((List) this.b, (C1327v) this.f11320c, (C1329w) obj);
            default:
                return TopConfigItemUtil.getRawItemBuilder$lambda$340$lambda$338$lambda$336((V) this.b, (View) this.f11320c, (j1) obj);
        }
    }
}
