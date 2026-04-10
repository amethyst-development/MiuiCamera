package O1;

import V3.InterfaceC1065d0;
import V3.L0;
import V3.j1;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.xiaomi.camera.mode.doc.ui.fragments.FragmentDocShot;
import f0.d0;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5944a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.Camera.Pi(android.os.Bundle):void, com.android.camera.features.mode.street.ui.BaseFragmentEquipStreet.onClick(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getBeautyItemBuilder$lambda$90(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMimojiGifItemBuilder$lambda$248(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoPrompterItemBuilder$lambda$457(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor.initConfirmBar$lambda$19$lambda$18$lambda$16(com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor, b0.v):We.s, com.xiaomi.camera.mode.doc.ui.fragments.FragmentDocPreview.wa(android.graphics.Bitmap, float[], android.util.Size, gd.h):void] */
    public /* synthetic */ l(int i10) {
        this.f5944a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f5944a) {
            case 0:
                InterfaceC1065d0 p10 = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(p10, "p");
                List<Integer> listU0 = p10.u0(7);
                kotlin.jvm.internal.l.e(listU0, "getContainerFragments(...)");
                if (!listU0.isEmpty()) {
                    p10.U3(7, PsExtractor.VIDEO_STREAM_MASK, 4);
                }
                return We.s.f9920a;
            case 1:
                InterfaceC1065d0 it = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(it, "it");
                it.U3(FragmentDocShot.f18492c, 4090, 1);
                return We.s.f9920a;
            case 2:
                V3.B it2 = (V3.B) obj;
                kotlin.jvm.internal.l.f(it2, "it");
                it2.a6();
                it2.Ah(false);
                return We.s.f9920a;
            case 3:
                return TopConfigItemUtil.getBeautyItemBuilder$lambda$90$lambda$88((d0) obj);
            case 4:
                return TopConfigItemUtil.getMimojiGifItemBuilder$lambda$248$lambda$244((V3.B) obj);
            case 5:
                return TopConfigItemUtil.getVideoPrompterItemBuilder$lambda$457$lambda$455((V3.B) obj);
            case 6:
                return FragmentTopEditor.initConfirmBar$lambda$19$lambda$18$lambda$16$lambda$15$lambda$13((j1) obj);
            default:
                L0 obj2 = (L0) obj;
                kotlin.jvm.internal.l.f(obj2, "obj");
                obj2.hide();
                return We.s.f9920a;
        }
    }
}
