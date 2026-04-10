package D9;

import We.n;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f1911a = Ag.a.w(new b(0));
    public static final LinkedHashMap b = new LinkedHashMap();

    public static void a(Class cls) {
        if (cls.equals(Integer.class) || cls.equals(Byte.class) || cls.equals(Short.class) || cls.equals(Long.class) || cls.equals(Float.class) || cls.equals(Double.class) || cls.equals(Character.class) || cls.equals(Boolean.class) || cls.equals(String.class) || cls.equals(List.class) || cls.equals(Map.class)) {
            return;
        }
        throw new IllegalArgumentException("Type " + cls + " is not supported.");
    }
}
