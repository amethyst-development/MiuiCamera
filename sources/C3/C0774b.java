package C3;

import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.j1;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.xiaomi.camera.module.PhotoBase;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;

/* JADX INFO: renamed from: C3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0774b implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1428a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCineMasterPopupItemBuilder$lambda$124(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSuperEisItemBuilder$lambda$375(android.view.View):void, com.xiaomi.camera.module.PhotoBase.blockSnapClickUntilSaveFinish(boolean):void] */
    public /* synthetic */ C0774b(int i10) {
        this.f1428a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f1428a) {
            case 0:
                V3.L obj2 = (V3.L) obj;
                kotlin.jvm.internal.l.f(obj2, "obj");
                obj2.Z4();
                return We.s.f9920a;
            case 1:
                InterfaceC1065d0 ui2 = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(ui2, "ui");
                return Boolean.valueOf(ui2.u0(7).isEmpty() && ui2.u0(13).isEmpty());
            case 2:
                j1 it = (j1) obj;
                kotlin.jvm.internal.l.f(it, "it");
                it.H0(6);
                return We.s.f9920a;
            case 3:
                ((ba.h) obj).c();
                return We.s.f9920a;
            case 4:
                return TopConfigItemUtil.getSuperEisItemBuilder$lambda$375$lambda$373((V3.B) obj);
            case 5:
                return TopConfigItemUtil.getCineMasterPopupItemBuilder$lambda$124$lambda$122((V3.B) obj);
            case 6:
                return PhotoBase.blockSnapClickUntilSaveFinish$lambda$9((InterfaceC1064d) obj);
            case 7:
                return Boolean.valueOf(Files.isRegularFile((Path) obj, new LinkOption[0]));
            default:
                InterfaceC1065d0 p10 = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(p10, "p");
                return Boolean.valueOf(p10.Wb(7, 254));
        }
    }
}
