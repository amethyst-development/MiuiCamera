package rg;

import Bf.InterfaceC0752e;
import Bf.X;
import ag.C1197d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: rg.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3266m extends AbstractC3255b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ef.E f28022c;
    public final List<Bf.Z> d;
    public final Collection<AbstractC3250C> e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3266m(Ef.E e, List list, Collection collection, qg.l lVar) {
        super(lVar);
        if (list == null) {
            o(1);
            throw null;
        }
        if (collection == null) {
            o(2);
            throw null;
        }
        if (lVar == null) {
            o(3);
            throw null;
        }
        this.f28022c = e;
        this.d = Collections.unmodifiableList(new ArrayList(list));
        this.e = Collections.unmodifiableCollection(collection);
    }

    public static /* synthetic */ void o(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getParameters";
        } else if (i10 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i10 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i10 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // rg.a0
    public final boolean d() {
        return true;
    }

    @Override // rg.AbstractC3261h
    public final Collection<AbstractC3250C> f() {
        Collection<AbstractC3250C> collection = this.e;
        if (collection != null) {
            return collection;
        }
        o(6);
        throw null;
    }

    @Override // rg.a0
    public final List<Bf.Z> getParameters() {
        List<Bf.Z> list = this.d;
        if (list != null) {
            return list;
        }
        o(4);
        throw null;
    }

    @Override // rg.AbstractC3261h
    public final Bf.X k() {
        return X.a.f1204a;
    }

    @Override // rg.AbstractC3255b
    /* JADX INFO: renamed from: p */
    public final InterfaceC0752e c() {
        Ef.E e = this.f28022c;
        if (e != null) {
            return e;
        }
        o(5);
        throw null;
    }

    public final String toString() {
        String str = dg.i.g(this.f28022c).f10867a;
        if (str != null) {
            return str;
        }
        C1197d.a(4);
        throw null;
    }
}
