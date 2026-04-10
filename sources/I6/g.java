package I6;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends ConcurrentHashMap<String, String> {
    public static final g b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3713a;

    public g() {
        super(180, 0.8f, 4);
        this.f3713a = new Object();
    }

    public final String a(String str) {
        String str2 = get(str);
        if (str2 != null) {
            return str2;
        }
        if (size() >= 180) {
            synchronized (this.f3713a) {
                try {
                    if (size() >= 180) {
                        clear();
                    }
                } finally {
                }
            }
        }
        String strIntern = str.intern();
        put(strIntern, strIntern);
        return strIntern;
    }
}
