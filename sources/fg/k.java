package fg;

import rg.AbstractC3250C;
import tg.C3393i;
import tg.EnumC3392h;

/* JADX INFO: loaded from: classes6.dex */
public abstract class k extends AbstractC2610g<We.s> {

    public static final class a extends k {
        public final String b;

        public a(String str) {
            super(We.s.f9920a);
            this.b = str;
        }

        @Override // fg.AbstractC2610g
        public final AbstractC3250C a(Bf.B module) {
            kotlin.jvm.internal.l.f(module, "module");
            return C3393i.c(EnumC3392h.ERROR_CONSTANT_VALUE, this.b);
        }

        @Override // fg.AbstractC2610g
        public final String toString() {
            return this.b;
        }
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // fg.AbstractC2610g
    public final We.s b() {
        throw new UnsupportedOperationException();
    }
}
