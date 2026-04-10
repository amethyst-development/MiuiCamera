package R6;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public interface F {

    public static class a implements F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a7.o f8203a;
        public final a7.n b;

        public a(a7.o oVar, a7.n nVar) {
            this.f8203a = oVar;
            this.b = nVar;
        }

        @Override // R6.F
        public final J6.i a(Type type) {
            return this.f8203a.c(null, type, this.b);
        }
    }

    J6.i a(Type type);
}
