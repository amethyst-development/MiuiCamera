package Ef;

import Bf.InterfaceC0749b;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: Ef.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0816t extends Wg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinkedHashSet f2373a;

    public C0816t(LinkedHashSet linkedHashSet) {
        this.f2373a = linkedHashSet;
    }

    public static /* synthetic */ void B(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "fromSuper";
        } else if (i10 != 2) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "fromCurrent";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
        if (i10 == 1 || i10 == 2) {
            objArr[2] = "conflict";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // Wg.b
    public final void h(InterfaceC0749b interfaceC0749b) {
        if (interfaceC0749b == null) {
            B(0);
            throw null;
        }
        dg.m.r(interfaceC0749b, null);
        this.f2373a.add(interfaceC0749b);
    }

    @Override // Wg.b
    public final void j(InterfaceC0749b interfaceC0749b, InterfaceC0749b interfaceC0749b2) {
        if (interfaceC0749b2 != null) {
            return;
        }
        B(2);
        throw null;
    }
}
