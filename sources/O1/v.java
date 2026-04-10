package O1;

import A3.C0741x1;
import V3.InterfaceC1086o;
import V3.j1;
import Va.b;
import bb.InterfaceC1367a;
import com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenu;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5960a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Va.b.k():void, com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenu.getClickListener$lambda$11(int, android.view.View):void] */
    public /* synthetic */ v(int i10) {
        this.f5960a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f5960a) {
            case 0:
                j1 obj2 = (j1) obj;
                kotlin.jvm.internal.l.f(obj2, "obj");
                return Boolean.valueOf(obj2.isShowing());
            case 1:
                b.a aVar = (b.a) obj;
                float[] fArr = aVar.f9032a;
                int i10 = 1;
                InterfaceC1367a.impl().ifPresent(new C0741x1(new Tb.g(i10, fArr, aVar.b, aVar.f9033c), 10));
                return We.s.f9920a;
            default:
                return MiThemeOperationNewTopMenu.getClickListener$lambda$11$lambda$9((InterfaceC1086o) obj);
        }
    }
}
