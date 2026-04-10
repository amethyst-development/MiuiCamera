package c1;

import V3.B;
import android.view.View;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11618a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.bottom.FragmentBottomPopupTips.ib(int, boolean, boolean, java.lang.Object[]):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getAiAudioZoomItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getTimerItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMenuIndicatorItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMeterItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSuperEisItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSuperEisProItemBuilder():r2.g$a] */
    public /* synthetic */ h(int i10) {
        this.f11618a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f11618a) {
            case 0:
                B.impl().ifPresent(new f(21, 0));
                break;
            case 1:
                TopBarUtils.lambda$getAiAudioZoomItemBuilder$86(view);
                break;
            case 2:
                TopBarUtils.lambda$getTimerItemBuilder$9(view);
                break;
            case 3:
                TopConfigItemUtil.getSuperEisItemBuilder$lambda$377(view);
                break;
            case 4:
                TopConfigItemUtil.getMenuIndicatorItemBuilder$lambda$242(view);
                break;
            case 5:
                TopConfigItemUtil.getMeterItemBuilder$lambda$240(view);
                break;
            default:
                TopConfigItemUtil.getSuperEisProItemBuilder$lambda$387(view);
                break;
        }
    }
}
