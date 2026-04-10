package N6;

import M6.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import z6.C3746g;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    public static class a extends x.a {
        public static final a b = new a(ArrayList.class);

        @Override // M6.x
        public final boolean j() {
            return true;
        }

        @Override // M6.x
        public final boolean l() {
            return true;
        }

        @Override // M6.x
        public final Object v(J6.g gVar) throws IOException {
            return new ArrayList();
        }
    }

    public static class b extends x.a {
        public final Object b;

        public b(Object obj) {
            super(obj.getClass());
            this.b = obj;
        }

        @Override // M6.x
        public final boolean j() {
            return true;
        }

        @Override // M6.x
        public final boolean l() {
            return true;
        }

        @Override // M6.x
        public final Object v(J6.g gVar) throws IOException {
            return this.b;
        }
    }

    public static class c extends x.a {
        public static final c b = new c(HashMap.class);

        @Override // M6.x
        public final boolean j() {
            return true;
        }

        @Override // M6.x
        public final boolean l() {
            return true;
        }

        @Override // M6.x
        public final Object v(J6.g gVar) throws IOException {
            return new HashMap();
        }
    }

    public static class d extends x.a {
        public static final d b = new d(LinkedHashMap.class);

        @Override // M6.x
        public final boolean j() {
            return true;
        }

        @Override // M6.x
        public final boolean l() {
            return true;
        }

        @Override // M6.x
        public final Object v(J6.g gVar) throws IOException {
            return new LinkedHashMap();
        }
    }

    public static x.a a(Class cls) {
        if (cls == C3746g.class) {
            return new O6.q(C3746g.class);
        }
        if (Collection.class.isAssignableFrom(cls)) {
            if (cls == ArrayList.class) {
                return a.b;
            }
            Set set = Collections.EMPTY_SET;
            if (set.getClass() == cls) {
                return new b(set);
            }
            List list = Collections.EMPTY_LIST;
            if (list.getClass() == cls) {
                return new b(list);
            }
            return null;
        }
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (cls == LinkedHashMap.class) {
            return d.b;
        }
        if (cls == HashMap.class) {
            return c.b;
        }
        Map map = Collections.EMPTY_MAP;
        if (map.getClass() == cls) {
            return new b(map);
        }
        return null;
    }
}
