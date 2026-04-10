package L1;

import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import r2.g;
import r2.h;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4627a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getAiAudioTrackItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getFlipItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getParameterResetTip():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getRawItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getTimerBurstItemBuilder():r2.g$a] */
    public /* synthetic */ a(int i10) {
        this.f4627a = i10;
    }

    @Override // r2.g.c
    public final h updateResource(int i10) {
        switch (this.f4627a) {
            case 0:
                int backgroundResourceId = TopBarUtils.getBackgroundResourceId(R.drawable.ic_cosmetic_mirror_mode_close);
                h hVar = new h();
                hVar.f27833a = R.drawable.ic_cosmetic_mirror_mode_close;
                hVar.d = backgroundResourceId;
                hVar.e = 0;
                hVar.f27835f = R.string.ftg;
                hVar.f27836g = null;
                hVar.f27837h = false;
                hVar.f27838i = true;
                hVar.f27839j = 0;
                hVar.f27840k = null;
                hVar.f27841l = false;
                hVar.f27842m = true;
                hVar.f27843n = true;
                hVar.b = new int[2];
                hVar.f27834c = new String[2];
                return hVar;
            case 1:
                return TopBarUtils.lambda$getFlipItemBuilder$134(i10);
            case 2:
                return TopBarUtils.lambda$getParameterResetTip$139(i10);
            case 3:
                return TopBarUtils.lambda$getAiAudioTrackItemBuilder$87(i10);
            case 4:
                return TopConfigItemUtil.getTimerBurstItemBuilder$lambda$416(i10);
            default:
                return TopConfigItemUtil.getRawItemBuilder$lambda$327(i10);
        }
    }
}
