package J2;

import Cg.p;
import V3.B;
import V3.InterfaceC1088p;
import V3.L0;
import V3.j1;
import We.s;
import com.android.camera.fragment.watermark.wmSettingV2.custom.WmCustomTextActivity;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.xiaomi.camera.module.PhotoBase;
import lf.l;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3862a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getApertureItemBuilder$lambda$83$lambda$81(android.view.View, f0.j):We.s, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSuperNightVideoItemBuilder$lambda$391(android.view.View):void, com.xiaomi.camera.module.PhotoBase.animateCapture(int):void] */
    public /* synthetic */ b(int i10) {
        this.f3862a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.camera.module.PhotoBase.s9(V3.L0):We.s */
    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f3862a) {
            case 0:
                String it = (String) obj;
                int i10 = WmCustomTextActivity.f15174u;
                kotlin.jvm.internal.l.f(it, "it");
                return p.n0(it).toString();
            case 1:
                j1 it2 = (j1) obj;
                kotlin.jvm.internal.l.f(it2, "it");
                it2.H0(1);
                return s.f9920a;
            case 2:
                j1 obj2 = (j1) obj;
                kotlin.jvm.internal.l.f(obj2, "obj");
                return Boolean.valueOf(obj2.isShowing());
            case 3:
                InterfaceC1088p it3 = (InterfaceC1088p) obj;
                kotlin.jvm.internal.l.f(it3, "it");
                it3.onShutterButtonClick(100);
                return s.f9920a;
            case 4:
                return TopConfigItemUtil.getSuperNightVideoItemBuilder$lambda$391$lambda$389((B) obj);
            case 5:
                return TopConfigItemUtil.getApertureItemBuilder$lambda$83$lambda$81$lambda$73((j1) obj);
            case 6:
                return PhotoBase.animateCapture$lambda$7((L0) obj);
            default:
                return Boolean.valueOf(((T3.b) obj).u6());
        }
    }
}
