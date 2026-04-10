package R6;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements Iterable<k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap f8235a;

    @Override // java.lang.Iterable
    public final Iterator<k> iterator() {
        LinkedHashMap linkedHashMap = this.f8235a;
        return linkedHashMap == null ? Collections.emptyIterator() : linkedHashMap.values().iterator();
    }
}
