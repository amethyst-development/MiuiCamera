package yf;

import ag.C1195b;
import ag.C1199f;

/* JADX INFO: loaded from: classes6.dex */
public enum o {
    UBYTEARRAY(C1195b.e("kotlin/UByteArray", false)),
    USHORTARRAY(C1195b.e("kotlin/UShortArray", false)),
    UINTARRAY(C1195b.e("kotlin/UIntArray", false)),
    ULONGARRAY(C1195b.e("kotlin/ULongArray", false));


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1199f f30510a;

    o(C1195b c1195b) {
        C1199f c1199fI = c1195b.i();
        kotlin.jvm.internal.l.e(c1199fI, "classId.shortClassName");
        this.f30510a = c1199fI;
    }
}
