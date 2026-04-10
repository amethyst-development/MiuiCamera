package u2;

import Nc.A;
import java.util.List;
import java.util.function.Function;
import kb.InterfaceC2845a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28671a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.features.mode.idcard.IdCardModule.ignoreKeyEvent():boolean, com.android.camera.fragment.bottom.action.FragmentBottomAction.onSnapClick():void] */
    public /* synthetic */ d(int i10) {
        this.f28671a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f28671a) {
            case 0:
                return ((List) obj).stream().max(new A(1));
            default:
                return Boolean.valueOf(((InterfaceC2845a) obj).Zd());
        }
    }
}
