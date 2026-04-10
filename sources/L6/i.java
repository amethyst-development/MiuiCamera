package L6;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    public static class a extends i implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f4775c = new a(Collections.emptyMap());
        public static final Object d = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<?, ?> f4776a;
        public final transient HashMap b;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a(Map<?, ?> map) {
            this.f4776a = map;
            this.b = null;
        }

        public a(HashMap map, Map map2) {
            this.f4776a = map2;
            this.b = map;
        }
    }
}
