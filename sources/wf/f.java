package wf;

import A.C0535a3;
import A.C0542c0;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public interface f<M extends Member> {

    public static final class a {
        public static <M extends Member> void a(f<? extends M> fVar, Object[] args) {
            l.f(args, "args");
            if (C0535a3.h(fVar) == args.length) {
                return;
            }
            StringBuilder sb2 = new StringBuilder("Callable expects ");
            sb2.append(C0535a3.h(fVar));
            sb2.append(" arguments, but ");
            throw new IllegalArgumentException(C0542c0.k(sb2, " were provided.", args.length));
        }
    }

    M a();

    Object call(Object[] objArr);

    List<Type> getParameterTypes();

    Type getReturnType();
}
