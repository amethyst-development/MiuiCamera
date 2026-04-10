package X2;

import A3.C0689h0;
import C3.C0774b;
import K4.q;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V9.a;
import We.s;
import aa.C1170a;
import b0.C1327v;
import b0.F;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.fragment.top.C1537y;
import io.reactivex.Observable;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.z;
import lf.l;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10037a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10038c;

    public /* synthetic */ g(int i10, Object obj, Object obj2) {
        this.f10037a = i10;
        this.b = obj;
        this.f10038c = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f10038c;
        Object obj3 = this.b;
        switch (this.f10037a) {
            case 0:
                Observable it = (Observable) obj;
                kotlin.jvm.internal.l.f(it, "it");
                return it.flatMap(new d(new c(new AtomicInteger(), (h) obj3, (z) obj2), 0));
            case 1:
                return C1327v.s((C1327v) obj3, (List) obj2, (F) obj);
            default:
                InterfaceC1086o it2 = (InterfaceC1086o) obj;
                kotlin.jvm.internal.l.f(it2, "it");
                ((ya.f) obj3).getClass();
                Optional<U> map = T3.b.impl().map(new O1.g(new q(7), 5));
                Boolean bool = Boolean.FALSE;
                Boolean bool2 = (Boolean) map.orElse(bool);
                Boolean bool3 = (Boolean) InterfaceC1065d0.impl().map(new C1170a(new O1.h(8), 5)).orElse(bool);
                if (!v.e0() && !bool3.booleanValue() && !bool2.booleanValue() && !((Boolean) T3.b.impl().map(new C0689h0(new J2.b(7), 1)).orElse(bool)).booleanValue() && !((Boolean) InterfaceC1065d0.impl().map(new C1537y(new C0774b(8), 3)).orElse(bool)).booleanValue() && !Z3.a.d()) {
                    it2.ib(34, true, false, (String) obj2);
                    boolean z4 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.G0() && o.S()) {
                        a.c.f9012i.a();
                    }
                }
                return s.f9920a;
        }
    }
}
