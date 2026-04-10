package V1;

import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.xiaomi.camera.basic.Global;
import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8926a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [V1.m.<init>(android.view.ViewGroup, boolean, Af.m):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getBackItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getShineItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoLogItemBuilder():r2.g$a] */
    public /* synthetic */ i(int i10) {
        this.f8926a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f8926a) {
            case 0:
                int[] iArr = new int[2];
                String[] strArr = new String[2];
                int backgroundResourceId = TopBarUtils.getBackgroundResourceId(R.drawable.ic_disp_mm_bg);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Global.getContext().getString(R.string.etu));
                sb2.append(Global.getContext().getString(com.android.camera.data.data.v.K() ? R.string.et8 : R.string.eqs));
                String string = sb2.toString();
                r2.h hVar = new r2.h();
                hVar.f27833a = R.drawable.ic_disp_mm;
                hVar.d = backgroundResourceId;
                hVar.e = 0;
                hVar.f27835f = 0;
                hVar.f27836g = string;
                hVar.f27837h = false;
                hVar.f27838i = true;
                hVar.f27839j = 0;
                hVar.f27840k = null;
                hVar.f27841l = false;
                hVar.f27842m = true;
                hVar.f27843n = true;
                hVar.b = iArr;
                hVar.f27834c = strArr;
                return hVar;
            case 1:
                return TopBarUtils.lambda$getShineItemBuilder$17(i10);
            case 2:
                return TopBarUtils.lambda$getBackItemBuilder$21(i10);
            default:
                return TopConfigItemUtil.getVideoLogItemBuilder$lambda$215(i10);
        }
    }
}
