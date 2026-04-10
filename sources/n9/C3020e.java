package n9;

import com.xiaomi.cam.watermark.a;
import java.util.Comparator;

/* JADX INFO: renamed from: n9.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3020e<T> implements Comparator {
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t10, T t11) {
        return Ti.b.c(Integer.valueOf(((a.C0262a) t11).e), Integer.valueOf(((a.C0262a) t10).e));
    }
}
