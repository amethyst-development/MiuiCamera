package b0;

import V3.e1;
import android.view.View;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.List;

/* JADX INFO: renamed from: b0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1312n implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11302a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11303c;

    public /* synthetic */ C1312n(int i10, Object obj, Object obj2) {
        this.f11302a = i10;
        this.b = obj;
        this.f11303c = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f11302a) {
            case 0:
                return C1327v.q((List) this.b, (C1327v) this.f11303c, (Z) obj);
            default:
                return TopConfigItemUtil.getRawItemBuilder$lambda$332$lambda$330$lambda$328((V) this.b, (View) this.f11303c, (e1) obj);
        }
    }
}
