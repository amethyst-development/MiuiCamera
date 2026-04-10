package Bd;

import A.C0577j0;
import We.s;
import Xb.F;
import com.faceunity.toolbox.utils.FULogger;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import java.util.HashMap;
import lf.InterfaceC2906a;
import lf.l;
import zd.e;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f1099a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T0.b f1100c;
    public final /* synthetic */ String d;

    public /* synthetic */ b(c cVar, e eVar, T0.b bVar, String str) {
        this.f1099a = cVar;
        this.b = eVar;
        this.f1100c = bVar;
        this.d = str;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        HashMap<e, zd.b> map = this.f1099a.b;
        zd.b bVar = zd.b.f30761a;
        e eVar = this.b;
        map.put(eVar, bVar);
        final String message = ((Throwable) obj).getMessage();
        T0.b bVar2 = this.f1100c;
        final String str = this.d;
        C0577j0 c0577j0 = ((ce.l) bVar2.b).f11805j;
        final String str2 = (String) bVar2.f8499c;
        if (c0577j0 != null) {
            FragmentFu2Edit fragmentFu2Edit = (FragmentFu2Edit) c0577j0.b;
            fragmentFu2Edit.requireActivity().runOnUiThread(new F(fragmentFu2Edit, str2, eVar, bVar));
        }
        FULogger.e("KIT_EditorViewModel", (InterfaceC2906a<? extends Object>) new InterfaceC2906a() { // from class: ce.k
            @Override // lf.InterfaceC2906a
            public final Object invoke() {
                return "preloadingSingleItemBean filed  onError  subKey:" + str2 + "  failedFiles:" + str + "  failedMsg:" + message;
            }
        });
        return s.f9920a;
    }
}
