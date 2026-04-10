package rg;

import A3.H2;

/* JADX INFO: loaded from: classes6.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28018a = new a();

    public static final class a extends i0 {
        @Override // rg.i0
        public final f0 d(AbstractC3250C abstractC3250C) {
            return null;
        }

        public final String toString() {
            return "Empty TypeSubstitution";
        }
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public Cf.h c(Cf.h annotations) {
        kotlin.jvm.internal.l.f(annotations, "annotations");
        return annotations;
    }

    public abstract f0 d(AbstractC3250C abstractC3250C);

    public boolean e() {
        return this instanceof a;
    }

    public AbstractC3250C f(int i10, AbstractC3250C topLevelType) {
        kotlin.jvm.internal.l.f(topLevelType, "topLevelType");
        H2.j(i10, "position");
        return topLevelType;
    }
}
