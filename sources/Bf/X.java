package Bf;

import java.util.Collection;
import rg.C3262i;
import rg.C3263j;

/* JADX INFO: loaded from: classes6.dex */
public interface X {

    public static final class a implements X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f1204a = new a();

        @Override // Bf.X
        public final Collection a(rg.a0 currentTypeConstructor, Collection superTypes, C3262i c3262i, C3263j c3263j) {
            kotlin.jvm.internal.l.f(currentTypeConstructor, "currentTypeConstructor");
            kotlin.jvm.internal.l.f(superTypes, "superTypes");
            return superTypes;
        }
    }

    Collection a(rg.a0 a0Var, Collection collection, C3262i c3262i, C3263j c3263j);
}
