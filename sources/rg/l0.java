package rg;

import ag.C1196c;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 implements lf.l<C1196c, Boolean> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(C1196c c1196c) {
        if (c1196c != null) {
            return Boolean.valueOf(!r1.equals(m.a.f30505y));
        }
        throw new IllegalArgumentException("Argument for @NotNull parameter 'name' of kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1.invoke must not be null");
    }
}
