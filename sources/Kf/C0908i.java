package Kf;

import Bf.InterfaceC0749b;
import Bf.InterfaceC0767u;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Kf.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0908i extends Lambda implements lf.l<InterfaceC0749b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0908i f4457a = new C0908i(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // lf.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean invoke(InterfaceC0749b interfaceC0749b) {
        boolean z4;
        InterfaceC0749b it = interfaceC0749b;
        kotlin.jvm.internal.l.f(it, "it");
        if (it instanceof InterfaceC0767u) {
            int i10 = C0907h.f4455l;
            z4 = Xe.u.O(H.f4429f, Tf.u.b(it));
        }
        return Boolean.valueOf(z4);
    }
}
