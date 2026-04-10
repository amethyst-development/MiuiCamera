package Gf;

import A.X;
import Hf.v;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f3155a = new i();

    public static final class a implements Qf.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v f3156a;

        public a(v javaElement) {
            l.f(javaElement, "javaElement");
            this.f3156a = javaElement;
        }

        @Override // Qf.a
        public final v a() {
            return this.f3156a;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            X.m(a.class, sb2, ": ");
            sb2.append(this.f3156a);
            return sb2.toString();
        }
    }

    public final a a(Rf.l javaElement) {
        l.f(javaElement, "javaElement");
        return new a((v) javaElement);
    }
}
