package tg;

import A3.H2;
import Bf.A;
import Bf.C0764q;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.U;
import Cf.h;
import Xe.w;
import Xe.y;
import ag.C1199f;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: tg.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C3389e implements kg.i {
    public final String b;

    public C3389e(int i10, String... formatParams) {
        String str;
        H2.j(i10, "kind");
        l.f(formatParams, "formatParams");
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length);
        switch (i10) {
            case 1:
                str = "No member resolution should be done on captured type, it used only during constraint system resolution";
                break;
            case 2:
                str = "Scope for integer literal type (%s)";
                break;
            case 3:
                str = "Error scope for erased receiver type";
                break;
            case 4:
                str = "Scope for abbreviation %s";
                break;
            case 5:
                str = "Scope for stub type %s";
                break;
            case 6:
                str = "A scope for common supertype which is not a normal classifier";
                break;
            case 7:
                str = "Scope for error type %s";
                break;
            case 8:
                str = "Scope for unsupported type %s";
                break;
            case 9:
                str = "Error scope for class %s with arguments: %s";
                break;
            case 10:
                str = "Error resolution candidate for call %s";
                break;
            default:
                throw null;
        }
        this.b = String.format(str, objArrCopyOf2);
    }

    @Override // kg.i
    public Set<C1199f> a() {
        return y.f10170a;
    }

    @Override // kg.i
    public Set<C1199f> c() {
        return y.f10170a;
    }

    @Override // kg.l
    public Collection<InterfaceC0758k> d(kg.d kindFilter, lf.l<? super C1199f, Boolean> nameFilter) {
        l.f(kindFilter, "kindFilter");
        l.f(nameFilter, "nameFilter");
        return w.f10168a;
    }

    @Override // kg.l
    public InterfaceC0755h e(C1199f name, Jf.b location) {
        l.f(name, "name");
        l.f(location, "location");
        return new C3385a(C1199f.i(String.format("<Error class: %s>", Arrays.copyOf(new Object[]{name}, 1))));
    }

    @Override // kg.i
    public Set<C1199f> f() {
        return y.f10170a;
    }

    /* JADX DEBUG: Method merged with bridge method: g(Lag/f;LJf/b;)Ljava/util/Collection; */
    @Override // kg.i
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set g(C1199f name, Jf.b bVar) {
        l.f(name, "name");
        C3385a containingDeclaration = C3393i.f28581c;
        l.f(containingDeclaration, "containingDeclaration");
        C3386b c3386b = new C3386b(containingDeclaration, null, h.a.f1738a, C1199f.i("<Error function>"), InterfaceC0749b.a.f1208a, U.f1202v);
        w wVar = w.f10168a;
        c3386b.F0(null, null, wVar, wVar, wVar, C3393i.c(EnumC3392h.RETURN_TYPE_FOR_FUNCTION, new String[0]), A.f1183c, C0764q.e);
        return Jg.i.z(c3386b);
    }

    /* JADX DEBUG: Method merged with bridge method: b(Lag/f;LJf/b;)Ljava/util/Collection; */
    @Override // kg.i
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set b(C1199f name, Jf.b bVar) {
        l.f(name, "name");
        return C3393i.f28582f;
    }

    public String toString() {
        return androidx.appcompat.widget.a.h(new StringBuilder("ErrorScope{"), this.b, '}');
    }
}
