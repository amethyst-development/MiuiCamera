package L0;

import V3.InterfaceC1065d0;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import java.util.HashSet;
import java.util.Optional;
import java.util.function.Predicate;
import n2.C2995a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4526a;
    public final /* synthetic */ Object b;

    public /* synthetic */ U(Object obj, int i10) {
        this.f4526a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4526a) {
            case 0:
                return ((Y) obj).a() == ((M0.g) this.b);
            case 1:
                Integer num = (Integer) obj;
                boolean zC5 = ((InterfaceC1065d0) this.b).C5(num.intValue());
                Optional optionalOfNullable = Optional.ofNullable(C2995a.f26659a.get(num));
                kotlin.jvm.internal.l.e(optionalOfNullable, "ofNullable(...)");
                return zC5 && !((Boolean) optionalOfNullable.map(new A.J(8)).orElse(Boolean.TRUE)).booleanValue();
            case 2:
                return ((FragmentCinemasterProcess) this.b).lambda$handleEndpointLost$21((I0.c) obj);
            case 3:
                return ((HashSet) this.b).contains(Integer.valueOf(((com.android.camera.data.data.d) obj).f12804p));
            default:
                n9.o tmp0 = (n9.o) this.b;
                kotlin.jvm.internal.l.f(tmp0, "$tmp0");
                return ((Boolean) tmp0.invoke(obj)).booleanValue();
        }
    }
}
