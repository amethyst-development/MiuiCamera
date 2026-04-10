package I2;

import V3.InterfaceC1065d0;
import V3.c1;
import com.android.camera.fragment.watermark.wmSettingV2.WmGalleryFragment;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;

/* JADX INFO: renamed from: I2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0886c implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3660a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMimojiGifItemBuilder$lambda$248(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getPortraitRepairItemBuilder$lambda$305(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getSuperEisProItemBuilder$lambda$383(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditorHelperKt.initConfigItem(java.util.Optional<c1.l>):java.util.List<java.lang.Integer>] */
    public /* synthetic */ C0886c(int i10) {
        this.f3660a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f3660a) {
            case 0:
                int i10 = WmGalleryFragment.f15097i0;
                return We.s.f9920a;
            case 1:
                InterfaceC1065d0 p10 = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(p10, "p");
                p10.U3(7, 251, 3);
                return We.s.f9920a;
            case 2:
                return TopConfigItemUtil.getPortraitRepairItemBuilder$lambda$305$lambda$303((V3.B) obj);
            case 3:
                return TopConfigItemUtil.getMimojiGifItemBuilder$lambda$248$lambda$246((c1) obj);
            case 4:
                return TopConfigItemUtil.getSuperEisProItemBuilder$lambda$383$lambda$381((V3.B) obj);
            default:
                return ((c1.l) obj).a();
        }
    }
}
