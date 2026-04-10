package O1;

import A3.C0713o;
import V3.InterfaceC1065d0;
import V3.j1;
import aa.C1171b;
import android.app.Activity;
import com.android.camera.features.mode.street.ui.BaseFragmentEquipStreet;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import io.reactivex.FlowableEmitter;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: O1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0967a implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5933a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0967a(Object obj, int i10) {
        this.f5933a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f5933a) {
            case 0:
                InterfaceC1065d0 p10 = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(p10, "p");
                if (!p10.u0(13).isEmpty()) {
                    j1.impl().filter(new i(new h(0), 0)).ifPresent(new C0713o(new J2.b(1), 5));
                }
                List<Integer> listU0 = p10.u0(7);
                kotlin.jvm.internal.l.e(listU0, "getContainerFragments(...)");
                if (!listU0.isEmpty()) {
                    p10.U3(7, 0, 4);
                }
                BaseFragmentEquipStreet baseFragmentEquipStreet = (BaseFragmentEquipStreet) this.b;
                if (p10.Wb(8, baseFragmentEquipStreet.getFragmentId())) {
                    p10.U3(8, baseFragmentEquipStreet.getFragmentId(), 3);
                }
                return We.s.f9920a;
            case 1:
                C1171b c1171b = (C1171b) this.b;
                ba.h it = (ba.h) obj;
                kotlin.jvm.internal.l.f(it, "it");
                FlowableEmitter<ba.h> flowableEmitter = c1171b.f10827j;
                boolean z4 = false;
                if (flowableEmitter != null && !flowableEmitter.isCancelled()) {
                    z4 = true;
                }
                return Boolean.valueOf(z4);
            case 2:
                return TopConfigItemUtil.getVideoFpsItemBuilder$lambda$479$lambda$477$lambda$475((String) this.b, (V3.B) obj);
            default:
                return Boolean.valueOf(kotlin.jvm.internal.l.a(((WeakReference) obj).get(), (Activity) this.b));
        }
    }
}
