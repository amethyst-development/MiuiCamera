package Xe;

import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class t implements Bg.h<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterable f10166a;

    public t(Iterable iterable) {
        this.f10166a = iterable;
    }

    @Override // Bg.h
    public final Iterator<Object> iterator() {
        return this.f10166a.iterator();
    }
}
