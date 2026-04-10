package O1;

import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1088p;
import V3.e1;
import b0.V;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor;
import com.xiaomi.camera.mode.doc.ui.fragments.FragmentDocShot;

/* JADX INFO: renamed from: O1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0968b implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5934a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getBeautyItemBuilder$lambda$90(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getDolbyVisionItemBuilder$lambda$156(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getRawItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor.initConfirmBar$lambda$19$lambda$18$lambda$16(com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor, b0.v):We.s, com.xiaomi.camera.mode.doc.ui.fragments.FragmentDocPreview.unRegister(S3.f):void, com.xiaomi.camera.mode.doc.ui.widgets.DocTransitionView.a(com.xiaomi.camera.mode.doc.ui.widgets.DocTransitionView, A3.m2):void] */
    public /* synthetic */ C0968b(int i10) {
        this.f5934a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f5934a) {
            case 0:
                InterfaceC1065d0 p10 = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(p10, "p");
                p10.U3(7, 0, 4);
                return We.s.f9920a;
            case 1:
                InterfaceC1088p it = (InterfaceC1088p) obj;
                kotlin.jvm.internal.l.f(it, "it");
                it.onThumbnailClicked(null);
                return We.s.f9920a;
            case 2:
                InterfaceC1065d0 it2 = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(it2, "it");
                it2.U3(FragmentDocShot.f18492c, 4090, 3);
                return We.s.f9920a;
            case 3:
                InterfaceC1086o p11 = (InterfaceC1086o) obj;
                kotlin.jvm.internal.l.f(p11, "p");
                p11.Bc();
                return We.s.f9920a;
            case 4:
                return TopConfigItemUtil.getDolbyVisionItemBuilder$lambda$156$lambda$154((V3.B) obj);
            case 5:
                return TopConfigItemUtil.getBeautyItemBuilder$lambda$90$lambda$85((V3.B) obj);
            case 6:
                return TopConfigItemUtil.getRawItemBuilder$lambda$323((V) obj);
            case 7:
                return FragmentTopEditor.initConfirmBar$lambda$19$lambda$18$lambda$16$lambda$15$lambda$11((e1) obj);
            default:
                InterfaceC1065d0 p12 = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(p12, "p");
                return Boolean.valueOf(p12.Wb(7, 251) || p12.Wb(7, 4018));
        }
    }
}
