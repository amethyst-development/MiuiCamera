package V1;

import A.C0597n0;
import A.C0628t2;
import A.RunnableC0621s0;
import A3.C0708m0;
import L0.C0926s;
import L0.L;
import android.view.View;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import j6.C2802g;
import java.util.LinkedHashMap;
import java.util.Optional;
import p2.C3132a;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8927a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [V1.m.<init>(android.view.ViewGroup, boolean, Af.m):void, com.android.camera.fragment.bottom.FragmentBottomPopupTips.ib(int, boolean, boolean, java.lang.Object[]):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getBackItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getEspDisplayItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getShineItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMotionCaptureItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getTimerItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoLogItemBuilder():r2.g$a] */
    public /* synthetic */ j(int i10) {
        this.f8927a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f8927a) {
            case 0:
                if (C0628t2.f402f.d && view != null) {
                    view.postDelayed(new RunnableC0621s0(view, 11), 400L);
                }
                V3.B.impl().ifPresent(new Uc.b(1));
                break;
            case 1:
                if (C3594c.f29867m && C2802g.c()) {
                    com.android.camera.features.mode.capture.A.b();
                } else {
                    C3132a c3132a = (C3132a) view.getTag();
                    if (c3132a != null) {
                        String str = (String) c3132a.f27384l;
                        Optional.ofNullable(u9.a.b()).map(new C0597n0(1)).filter(new C0926s(str, 2)).filter(new L(2)).ifPresent(new C0708m0(str, 3));
                    }
                }
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_common_tips";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.a(new Lb.a("attr_asd_detect_tip", "qrcode_detected"));
                iVar.d();
                break;
            case 2:
                TopBarUtils.lambda$getShineItemBuilder$18(view);
                break;
            case 3:
                TopBarUtils.lambda$getEspDisplayItemBuilder$27(view);
                break;
            case 4:
                TopBarUtils.lambda$getBackItemBuilder$22(view);
                break;
            case 5:
                TopConfigItemUtil.getMotionCaptureItemBuilder$lambda$268(view);
                break;
            case 6:
                TopConfigItemUtil.getVideoLogItemBuilder$lambda$218(view);
                break;
            default:
                TopConfigItemUtil.getTimerItemBuilder$lambda$413(view);
                break;
        }
    }
}
