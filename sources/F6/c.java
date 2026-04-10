package F6;

import A.N2;
import C6.j;
import java.io.IOException;
import z6.AbstractC3745f;
import z6.AbstractC3752m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends A6.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f2763m = C6.a.f1671j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C6.c f2764g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f2765h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2766i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public j f2767j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2768k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2769l;

    public c(C6.c cVar, int i10, AbstractC3752m abstractC3752m) {
        this.f856c = i10;
        this.b = abstractC3752m;
        this.e = new f(0, null, AbstractC3745f.a.STRICT_DUPLICATE_DETECTION.a(i10) ? new b(this) : null);
        this.d = AbstractC3745f.a.WRITE_NUMBERS_AS_STRINGS.a(i10);
        this.f2765h = f2763m;
        this.f2767j = I6.e.f3707h;
        this.f2764g = cVar;
        if (AbstractC3745f.a.ESCAPE_NON_ASCII.a(i10)) {
            this.f2766i = 127;
        }
        this.f2769l = AbstractC3745f.a.WRITE_HEX_UPPER_CASE.a(i10);
        this.f2768k = !AbstractC3745f.a.QUOTE_FIELD_NAMES.a(i10);
    }

    @Override // A6.a
    public final void T(int i10, int i11) {
        if ((A6.a.f855f & i11) != 0) {
            this.d = AbstractC3745f.a.WRITE_NUMBERS_AS_STRINGS.a(i10);
            AbstractC3745f.a aVar = AbstractC3745f.a.ESCAPE_NON_ASCII;
            if (aVar.a(i11)) {
                if (aVar.a(i10)) {
                    this.f2766i = 127;
                } else {
                    this.f2766i = 0;
                }
            }
            AbstractC3745f.a aVar2 = AbstractC3745f.a.STRICT_DUPLICATE_DETECTION;
            if (aVar2.a(i11)) {
                if (aVar2.a(i10)) {
                    f fVar = this.e;
                    if (fVar.d == null) {
                        fVar.d = new b(this);
                        this.e = fVar;
                    }
                } else {
                    f fVar2 = this.e;
                    fVar2.d = null;
                    this.e = fVar2;
                }
            }
        }
        this.f2768k = !AbstractC3745f.a.QUOTE_FIELD_NAMES.a(i10);
        this.f2769l = AbstractC3745f.a.WRITE_HEX_UPPER_CASE.a(i10);
    }

    public final void V(String str) throws IOException {
        a(N2.h("Can not ", str, ", expecting field name (context: ", this.e.h(), ")"));
        throw null;
    }

    @Override // z6.AbstractC3745f
    public final AbstractC3745f e(AbstractC3745f.a aVar) {
        int i10 = aVar.b;
        this.f856c &= ~i10;
        if ((i10 & A6.a.f855f) != 0) {
            if (aVar == AbstractC3745f.a.WRITE_NUMBERS_AS_STRINGS) {
                this.d = false;
            } else if (aVar == AbstractC3745f.a.ESCAPE_NON_ASCII) {
                this.f2766i = 0;
            } else if (aVar == AbstractC3745f.a.STRICT_DUPLICATE_DETECTION) {
                f fVar = this.e;
                fVar.d = null;
                this.e = fVar;
            }
        }
        if (aVar == AbstractC3745f.a.QUOTE_FIELD_NAMES) {
            this.f2768k = true;
        } else if (aVar == AbstractC3745f.a.WRITE_HEX_UPPER_CASE) {
            this.f2769l = false;
        }
        return this;
    }
}
