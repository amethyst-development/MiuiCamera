package Lf;

import A3.C0671c2;
import Bf.B;
import Bf.d0;
import kotlin.jvm.internal.Lambda;
import lf.l;
import rg.AbstractC3250C;
import tg.C3393i;
import tg.EnumC3392h;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends Lambda implements l<B, AbstractC3250C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f4975a = new d(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final AbstractC3250C invoke(B b) {
        B module = b;
        kotlin.jvm.internal.l.f(module, "module");
        d0 d0VarI = C0671c2.i(c.b, module.j().i(m.a.f30500t));
        AbstractC3250C type = d0VarI != null ? d0VarI.getType() : null;
        return type == null ? C3393i.c(EnumC3392h.UNMAPPED_ANNOTATION_TARGET_TYPE, new String[0]) : type;
    }
}
