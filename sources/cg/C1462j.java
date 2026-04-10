package cg;

import of.AbstractC3110a;
import sf.InterfaceC3339k;

/* JADX INFO: renamed from: cg.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1462j extends AbstractC3110a<Object> {
    public final /* synthetic */ C1461i b;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public C1462j(Object obj, C1461i c1461i) {
        this.b = c1461i;
        this.f27258a = obj;
    }

    @Override // of.AbstractC3110a
    public final void a(InterfaceC3339k property) {
        kotlin.jvm.internal.l.f(property, "property");
        if (this.b.f11900a) {
            throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
        }
    }
}
