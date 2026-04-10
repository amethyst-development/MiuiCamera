package Xe;

import java.util.AbstractSet;
import java.util.Set;
import mf.InterfaceC2984e;

/* JADX INFO: renamed from: Xe.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC1126f<E> extends AbstractSet<E> implements Set<E>, InterfaceC2984e {
    public abstract int c();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return c();
    }
}
