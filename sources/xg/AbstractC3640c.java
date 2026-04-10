package xg;

import java.util.Iterator;
import mf.InterfaceC2980a;
import rg.W;

/* JADX INFO: renamed from: xg.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3640c<T> implements Iterable<T>, InterfaceC2980a {
    public abstract int c();

    public abstract void d(int i10, W w5);

    public abstract T get(int i10);

    @Override // java.lang.Iterable
    public abstract Iterator<T> iterator();
}
