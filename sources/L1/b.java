package L1;

import A.E;
import V3.B;
import V3.InterfaceC1065d0;
import android.view.View;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4628a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getAiAudioTrackItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCustomShutterItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getFriendModeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSlowMotionQualityItemBuilder():r2.g$a, p2.i.a():p2.c] */
    public /* synthetic */ b(int i10) {
        this.f4628a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4628a) {
            case 0:
                B.impl().ifPresent(new E(22));
                break;
            case 1:
                TopBarUtils.lambda$getAiAudioTrackItemBuilder$91(view);
                break;
            case 2:
                TopConfigItemUtil.getCustomShutterItemBuilder$lambda$138(view);
                break;
            case 3:
                TopConfigItemUtil.getFriendModeItemBuilder$lambda$180(view);
                break;
            case 4:
                TopConfigItemUtil.getSlowMotionQualityItemBuilder$lambda$361(view);
                break;
            default:
                InterfaceC1065d0.impl().ifPresent(new Qc.c(12));
                break;
        }
    }
}
