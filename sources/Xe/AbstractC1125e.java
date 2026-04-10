package Xe;

import java.util.AbstractList;
import java.util.List;
import mf.InterfaceC2982c;

/* JADX INFO: renamed from: Xe.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC1125e<E> extends AbstractList<E> implements List<E>, InterfaceC2982c {
    public abstract int c();

    public abstract E d(int i10);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i10) {
        return d(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return c();
    }
}
