package N6;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f5673a;
    public final Object b;

    public static final class a extends x {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final M6.t f5674c;
        public final String d;

        public a(x xVar, Object obj, M6.t tVar, String str) {
            super(xVar, obj);
            this.f5674c = tVar;
            this.d = str;
        }

        @Override // N6.x
        public final void a(Object obj) throws IOException {
            this.f5674c.d(obj, this.d, this.b);
        }
    }

    public static final class b extends x {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f5675c;

        public b(x xVar, Object obj, Object obj2) {
            super(xVar, obj);
            this.f5675c = obj2;
        }

        @Override // N6.x
        public final void a(Object obj) throws IOException {
            ((Map) obj).put(this.f5675c, this.b);
        }
    }

    public static final class c extends x {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final M6.u f5676c;

        public c(x xVar, Object obj, M6.u uVar) {
            super(xVar, obj);
            this.f5676c = uVar;
        }

        @Override // N6.x
        public final void a(Object obj) throws IOException {
            this.f5676c.x(obj, this.b);
        }
    }

    public x(x xVar, Object obj) {
        this.f5673a = xVar;
        this.b = obj;
    }

    public abstract void a(Object obj) throws IOException;
}
