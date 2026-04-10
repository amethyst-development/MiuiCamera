package e5;

import android.util.Pair;
import e5.d;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        d.c cVar = (d.c) obj;
        Pair<String, Integer> pair = (Pair) obj2;
        cVar.getClass();
        if (((Integer) pair.second).intValue() == 0) {
            cVar.a(pair, false);
        }
    }
}
