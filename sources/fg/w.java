package fg;

import java.util.List;
import kotlin.jvm.internal.Lambda;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends C2605b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC3250C f22171c;

    public static final class a extends Lambda implements lf.l<Bf.B, AbstractC3250C> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC3250C f22172a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3250C abstractC3250C) {
            super(1);
            this.f22172a = abstractC3250C;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final AbstractC3250C invoke(Bf.B b) {
            Bf.B it = b;
            kotlin.jvm.internal.l.f(it, "it");
            return this.f22172a;
        }
    }

    public w(List<? extends AbstractC2610g<?>> list, AbstractC3250C abstractC3250C) {
        super(list, new a(abstractC3250C));
        this.f22171c = abstractC3250C;
    }
}
