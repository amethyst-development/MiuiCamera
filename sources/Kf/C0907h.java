package Kf;

import Bf.InterfaceC0749b;
import Bf.InterfaceC0767u;
import ag.C1199f;
import hg.C2718b;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Kf.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0907h extends H {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f4455l = 0;

    /* JADX INFO: renamed from: Kf.h$a */
    public static final class a extends Lambda implements lf.l<InterfaceC0749b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4456a = new a(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Boolean invoke(InterfaceC0749b interfaceC0749b) {
            InterfaceC0749b it = interfaceC0749b;
            kotlin.jvm.internal.l.f(it, "it");
            int i10 = C0907h.f4455l;
            return Boolean.valueOf(Xe.u.O(H.f4429f, Tf.u.b(it)));
        }
    }

    public static final InterfaceC0767u a(InterfaceC0767u functionDescriptor) {
        kotlin.jvm.internal.l.f(functionDescriptor, "functionDescriptor");
        C1199f name = functionDescriptor.getName();
        kotlin.jvm.internal.l.e(name, "functionDescriptor.name");
        if (b(name)) {
            return (InterfaceC0767u) C2718b.b(functionDescriptor, a.f4456a);
        }
        return null;
    }

    public static boolean b(C1199f c1199f) {
        kotlin.jvm.internal.l.f(c1199f, "<this>");
        return H.e.contains(c1199f);
    }
}
