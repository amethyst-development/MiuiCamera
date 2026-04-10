package O1;

import C3.C0774b;
import com.android.camera2.compat.theme.custom.mm.top.C0;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;
import o3.C3080c;
import o3.C3081d;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5936a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f5936a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f5936a) {
            case 0:
                return (Boolean) ((C0774b) this.b).invoke(obj);
            case 1:
                return TopConfigItemUtil.getVideoQualityItemBuilder$lambda$497$lambda$495$lambda$492((C0) this.b, obj);
            case 2:
                return ((MaterialDynamicColors) this.b).lambda$inversePrimary$66((DynamicScheme) obj);
            case 3:
                n9.j tmp0 = (n9.j) this.b;
                kotlin.jvm.internal.l.f(tmp0, "$tmp0");
                return (String) tmp0.invoke(obj);
            default:
                C3081d c3081d = (C3081d) obj;
                C3080c c3080c = (C3080c) this.b;
                c3080c.getClass();
                c3081d.f27067h = o3.p.b;
                return Ae.b.h(c3081d, c3080c.f27055c);
        }
    }
}
