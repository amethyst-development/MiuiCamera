package V1;

import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.xiaomi.camera.basic.Global;
import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8928a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getUltraPixelCustomSizeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getFlashItemBuilder():r2.g$a] */
    public /* synthetic */ k(int i10) {
        this.f8928a = i10;
    }

    @Override // r2.g.c
    public final r2.h updateResource(int i10) {
        switch (this.f8928a) {
            case 0:
                int backgroundResourceId = TopBarUtils.getBackgroundResourceId(R.drawable.ic_vector_config_ai_audio_gain_adjust_top);
                String string = Global.getContext().getString(R.string.g56);
                r2.h hVar = new r2.h();
                hVar.f27833a = R.drawable.ic_vector_config_ai_audio_gain_adjust_top;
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
                hVar.b = new int[2];
                hVar.f27834c = new String[2];
                return hVar;
            case 1:
                return TopBarUtils.lambda$getUltraPixelCustomSizeItemBuilder$106(i10);
            default:
                return TopConfigItemUtil.getFlashItemBuilder$lambda$167(i10);
        }
    }
}
