package C1;

import A.C0628t2;
import V3.B;
import a6.C1164c;
import android.view.View;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.ScanScreen;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1300a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.bottom.FragmentBottomPopupTips.ib(int, boolean, boolean, java.lang.Object[]):void, com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.ScanScreen.onResume():void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getSlowQualityItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getTimerBurstBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getVideoLogItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMeterItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSuperEisItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSuperEisProItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getTimerBurstItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoLogItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoPrompterItemBuilder():r2.g$a] */
    public /* synthetic */ b(int i10) {
        this.f1300a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.ScanScreen.c(android.view.View):void */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f1300a) {
            case 0:
                if (C0628t2.f402f.d && view != null) {
                    view.postDelayed(new c(view, 0), 400L);
                }
                B bA = B.a();
                if (bA != null) {
                    bA.i7(169);
                }
                break;
            case 1:
                B bA2 = B.a();
                if (bA2 != null) {
                    bA2.i7(146);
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
                ScanScreen.lambda$onResume$0(view);
                break;
            case 3:
                boolean zG = Z.a.f().g("pref_camera_tripod_key", true);
                B.impl().ifPresent(new Y1.d(2));
                G4.a.e("attr_tripod", Boolean.valueOf(zG), "click", "icon");
                break;
            case 4:
                TopBarUtils.lambda$getSlowQualityItemBuilder$74(view);
                break;
            case 5:
                TopBarUtils.lambda$getTimerBurstBuilder$62(view);
                break;
            case 6:
                TopBarUtils.lambda$getVideoLogItemBuilder$109(view);
                break;
            case 7:
                TopConfigItemUtil.getSuperEisItemBuilder$lambda$375(view);
                break;
            case 8:
                TopConfigItemUtil.getVideoPrompterItemBuilder$lambda$457(view);
                break;
            case 9:
                TopConfigItemUtil.getMeterItemBuilder$lambda$232(view);
                break;
            case 10:
                TopConfigItemUtil.getTimerBurstItemBuilder$lambda$423(view);
                break;
            case 11:
                TopConfigItemUtil.getVideoLogItemBuilder$lambda$220(view);
                break;
            default:
                TopConfigItemUtil.getSuperEisProItemBuilder$lambda$383(view);
                break;
        }
    }
}
