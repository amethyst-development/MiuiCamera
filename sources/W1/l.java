package W1;

import A.B;
import S3.g;
import android.view.View;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9778a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Ya.b.i():java.util.List<p2.a>, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.getBeautyModeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCustomShutterItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getNewMacroModeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSlowMotionFpsItemBuilder():r2.g$a] */
    public /* synthetic */ l(int i10) {
        this.f9778a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f9778a) {
            case 0:
                view.sendAccessibilityEvent(32768);
                break;
            case 1:
                g.a.f8386a.d(kb.b.class).ifPresent(new B(11));
                break;
            case 2:
                TopBarUtils.lambda$getBeautyModeItemBuilder$52(view);
                break;
            case 3:
                TopConfigItemUtil.getNewMacroModeItemBuilder$lambda$276(view);
                break;
            case 4:
                TopConfigItemUtil.getSlowMotionFpsItemBuilder$lambda$357(view);
                break;
            case 5:
                TopConfigItemUtil.getCustomShutterItemBuilder$lambda$136(view);
                break;
            default:
                V3.B.impl().ifPresent(new a2.i(26));
                break;
        }
    }
}
