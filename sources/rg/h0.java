package rg;

/* JADX INFO: loaded from: classes6.dex */
public final class h0 extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28016a;
    public final AbstractC3250C b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h0(int i10, AbstractC3250C abstractC3250C) {
        if (i10 == 0) {
            d(0);
            throw null;
        }
        if (abstractC3250C == null) {
            d(1);
            throw null;
        }
        this.f28016a = i10;
        this.b = abstractC3250C;
    }

    public static /* synthetic */ void d(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i10 == 3) {
            objArr[2] = "replaceType";
        } else if (i10 != 4 && i10 != 5) {
            if (i10 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // rg.f0
    public final boolean a() {
        return false;
    }

    @Override // rg.f0
    public final int b() {
        int i10 = this.f28016a;
        if (i10 != 0) {
            return i10;
        }
        d(4);
        throw null;
    }

    @Override // rg.f0
    public final f0 c(sg.g gVar) {
        if (gVar != null) {
            return new h0(this.f28016a, gVar.c(this.b));
        }
        d(6);
        throw null;
    }

    @Override // rg.f0
    public final AbstractC3250C getType() {
        AbstractC3250C abstractC3250C = this.b;
        if (abstractC3250C != null) {
            return abstractC3250C;
        }
        d(5);
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h0(AbstractC3250C abstractC3250C) {
        this(1, abstractC3250C);
        if (abstractC3250C != null) {
        } else {
            d(2);
            throw null;
        }
    }
}
