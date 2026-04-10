package Zi;

import Zi.c;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements Map.Entry<Object, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.h f10661a;

    public d(c.h hVar) {
        this.f10661a = hVar;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f10661a.d;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f10661a.f10659f;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
