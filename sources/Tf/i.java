package Tf;

import Bf.InterfaceC0752e;
import Bf.U;
import Tf.h;
import ag.C1195b;
import ag.C1199f;
import fg.AbstractC2610g;
import fg.r;
import java.util.HashMap;
import java.util.List;
import xf.C3637b;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends h.a {
    public final HashMap<C1199f, AbstractC2610g<?>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f8655c;
    public final /* synthetic */ InterfaceC0752e d;
    public final /* synthetic */ C1195b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List<Cf.c> f8656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ U f8657g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(h hVar, InterfaceC0752e interfaceC0752e, C1195b c1195b, List<Cf.c> list, U u10) {
        super();
        this.f8655c = hVar;
        this.d = interfaceC0752e;
        this.e = c1195b;
        this.f8656f = list;
        this.f8657g = u10;
        this.b = new HashMap<>();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v9, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Tf.r.a
    public final void a() {
        HashMap<C1199f, AbstractC2610g<?>> arguments = this.b;
        h hVar = this.f8655c;
        hVar.getClass();
        C1195b c1195b = this.e;
        kotlin.jvm.internal.l.f(arguments, "arguments");
        boolean zP = false;
        if (c1195b.equals(C3637b.b)) {
            AbstractC2610g<?> abstractC2610g = arguments.get(C1199f.f("value"));
            fg.r rVar = abstractC2610g instanceof fg.r ? (fg.r) abstractC2610g : null;
            if (rVar != null) {
                T t10 = rVar.f22162a;
                r.a.b bVar = t10 instanceof r.a.b ? (r.a.b) t10 : null;
                if (bVar != null) {
                    zP = hVar.p(bVar.f22170a.f22161a);
                }
            }
        }
        if (zP || hVar.p(c1195b)) {
            return;
        }
        this.f8656f.add(new Cf.d(this.d.m(), arguments, this.f8657g));
    }
}
