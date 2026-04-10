package ng;

import Bf.AbstractC0763p;
import Bf.C0764q;
import Bf.InterfaceC0749b;

/* JADX INFO: renamed from: ng.G, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3046G {

    /* JADX INFO: renamed from: ng.G$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26826a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Vf.i.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f26826a = iArr;
            int[] iArr2 = new int[InterfaceC0749b.a.values().length];
            try {
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[2] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[3] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr3 = new int[Vf.w.values().length];
            try {
                iArr3[0] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[1] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[4] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[2] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[3] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[5] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            b = iArr3;
        }
    }

    public static final AbstractC0763p a(Vf.w wVar) {
        switch (wVar == null ? -1 : a.b[wVar.ordinal()]) {
            case 1:
                C0764q.g INTERNAL = C0764q.d;
                kotlin.jvm.internal.l.e(INTERNAL, "INTERNAL");
                return INTERNAL;
            case 2:
                C0764q.d PRIVATE = C0764q.f1228a;
                kotlin.jvm.internal.l.e(PRIVATE, "PRIVATE");
                return PRIVATE;
            case 3:
                C0764q.e PRIVATE_TO_THIS = C0764q.b;
                kotlin.jvm.internal.l.e(PRIVATE_TO_THIS, "PRIVATE_TO_THIS");
                return PRIVATE_TO_THIS;
            case 4:
                C0764q.f PROTECTED = C0764q.f1229c;
                kotlin.jvm.internal.l.e(PROTECTED, "PROTECTED");
                return PROTECTED;
            case 5:
                C0764q.h PUBLIC = C0764q.e;
                kotlin.jvm.internal.l.e(PUBLIC, "PUBLIC");
                return PUBLIC;
            case 6:
                C0764q.i LOCAL = C0764q.f1230f;
                kotlin.jvm.internal.l.e(LOCAL, "LOCAL");
                return LOCAL;
            default:
                C0764q.d PRIVATE2 = C0764q.f1228a;
                kotlin.jvm.internal.l.e(PRIVATE2, "PRIVATE");
                return PRIVATE2;
        }
    }

    public static final InterfaceC0749b.a b(Vf.i iVar) {
        int i10 = iVar == null ? -1 : a.f26826a[iVar.ordinal()];
        InterfaceC0749b.a aVar = InterfaceC0749b.a.f1208a;
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? aVar : InterfaceC0749b.a.d : InterfaceC0749b.a.f1209c : InterfaceC0749b.a.b : aVar;
    }
}
