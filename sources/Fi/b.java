package Fi;

import Fi.a;
import android.content.Context;
import androidx.annotation.Nullable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap<Integer, a> f2967a = new ConcurrentHashMap<>();
    public static volatile b b;

    public static b a() {
        if (b == null) {
            synchronized (b.class) {
                try {
                    if (b == null) {
                        b = new b();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    @Nullable
    public static a b(Context context, a.C0037a c0037a) {
        if (context == null) {
            return null;
        }
        int iHashCode = context.hashCode();
        ConcurrentHashMap<Integer, a> concurrentHashMap = f2967a;
        a aVar = concurrentHashMap.get(Integer.valueOf(iHashCode));
        if (aVar == null) {
            aVar = new a();
            concurrentHashMap.put(Integer.valueOf(iHashCode), aVar);
        }
        aVar.b = c0037a.f2963a;
        aVar.f2959a = c0037a.b;
        aVar.e = c0037a.e;
        aVar.f2961f = c0037a.f2965f;
        aVar.f2960c = c0037a.f2964c;
        aVar.d = c0037a.d;
        aVar.f2962g = c0037a.f2966g;
        return aVar;
    }
}
