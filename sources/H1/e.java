package H1;

import A.A;
import A.H;
import V3.B;
import a6.C1164c;
import android.view.View;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3261a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [V1.m.<init>(android.view.ViewGroup, boolean, Af.m):void, com.android.camera.fragment.bottom.FragmentBottomPopupTips.ib(int, boolean, boolean, java.lang.Object[]):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getEquipTopItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getUltraPixelCustomSizeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiSceneItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getBeautyItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getEisItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getFlashItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getLiveShotItemBuilder(boolean):r2.g$a] */
    public /* synthetic */ e(int i10) {
        this.f3261a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f3261a) {
            case 0:
                B.impl().ifPresent(new A(23));
                break;
            case 1:
                B bA = B.a();
                if (bA != null) {
                    bA.i7(180);
                }
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.x1()) {
                    boolean z7 = C1164c.f10706a;
                    String[] strArr = {"lut_n_tone_minus", "lut_n_tone_plus", "lut_n_vibrance_minus", "lut_n_vibrance_plus"};
                    for (int i10 = 0; i10 < 4; i10++) {
                        C1164c.b(strArr[i10]);
                    }
                }
                break;
            case 2:
                B.impl().ifPresent(new H(21));
                break;
            case 3:
                B.impl().ifPresent(new c1.f(20, 0));
                break;
            case 4:
                TopBarUtils.lambda$getUltraPixelCustomSizeItemBuilder$107(view);
                break;
            case 5:
                TopBarUtils.lambda$getEquipTopItemBuilder$43(view);
                break;
            case 6:
                TopConfigItemUtil.getAiSceneItemBuilder$lambda$67(view);
                break;
            case 7:
                TopConfigItemUtil.getBeautyItemBuilder$lambda$95(view);
                break;
            case 8:
                TopConfigItemUtil.getEisItemBuilder$lambda$162(view);
                break;
            case 9:
                TopConfigItemUtil.getFlashItemBuilder$lambda$170(view);
                break;
            case 10:
                TopConfigItemUtil.getLiveShotItemBuilder$lambda$214(view);
                break;
            default:
                Rc.f.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.m(3));
                break;
        }
    }
}
