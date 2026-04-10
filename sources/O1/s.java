package O1;

import V3.R0;
import V3.j1;
import com.android.camera.litegallery.RecyclerVideo2ItemHolder;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5957a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getPrivacyWatermarkItemBuilder$lambda$295(android.view.View):void] */
    public /* synthetic */ s(int i10) {
        this.f5957a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f5957a) {
            case 0:
                j1 it = (j1) obj;
                kotlin.jvm.internal.l.f(it, "it");
                it.H0(6);
                return We.s.f9920a;
            case 1:
                return TopConfigItemUtil.getPrivacyWatermarkItemBuilder$lambda$295$lambda$293((V3.B) obj);
            case 2:
                V3.B obj2 = (V3.B) obj;
                kotlin.jvm.internal.l.f(obj2, "obj");
                obj2.y8();
                return We.s.f9920a;
            default:
                int i10 = RecyclerVideo2ItemHolder.f15522o;
                return Boolean.valueOf(((R0) obj).isRecording());
        }
    }
}
