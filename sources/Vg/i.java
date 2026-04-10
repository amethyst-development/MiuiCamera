package Vg;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tg.f f9433a;
    public boolean b;

    public /* synthetic */ class a extends kotlin.jvm.internal.k implements lf.p<Rg.d, Integer, Boolean> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final Boolean mo1invoke(Rg.d dVar, Integer num) {
            Rg.d p02 = dVar;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.f(p02, "p0");
            i iVar = (i) this.receiver;
            iVar.getClass();
            boolean z4 = !p02.i(iIntValue) && p02.d(iIntValue).b();
            iVar.b = z4;
            return Boolean.valueOf(z4);
        }
    }

    public i(Rg.d descriptor) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        this.f9433a = new Tg.f(descriptor, new a(2, this, i.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0));
    }
}
