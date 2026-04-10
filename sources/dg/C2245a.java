package dg;

import Bf.InterfaceC0752e;
import hg.C2718b;
import java.util.Comparator;

/* JADX INFO: renamed from: dg.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2245a<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(T t10, T t11) {
        return Ti.b.c(C2718b.g((InterfaceC0752e) t10).b(), C2718b.g((InterfaceC0752e) t11).b());
    }
}
