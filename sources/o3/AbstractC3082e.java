package o3;

import V3.InterfaceC1065d0;
import com.android.camera2.compat.theme.custom.mm.top.C1607f;
import java.util.HashSet;

/* JADX INFO: renamed from: o3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3082e implements q, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet f27068a;

    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* JADX DEBUG: Method merged with bridge method: clone()Lo3/q; */
    @Override // o3.q
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public AbstractC3082e mo48clone() {
        try {
            return (AbstractC3082e) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public final C3084g b(n nVar) {
        C3084g c3084g = new C3084g(nVar.f27098a);
        c3084g.f27063a = nVar.a();
        c3084g.f27064c = nVar.b;
        int iA = nVar.a();
        int i10 = nVar.d;
        int i11 = nVar.f27099c;
        if (iA != 1) {
            if (iA == 3) {
                if (nVar.b == 0) {
                    InterfaceC1065d0.impl().ifPresent(new C1607f(2, nVar, c3084g));
                }
                if (i10 != 240) {
                    c3084g.d = i10;
                }
            } else if (iA == 5 || iA == 6) {
                if (i11 != 240) {
                    c3084g.d = i11;
                }
                if (i10 != 240) {
                    c3084g.d = i10;
                }
            } else if (iA == 20 || iA == 21) {
                if (i11 != 240) {
                    c3084g.d = i11;
                }
            } else if (i10 != 240) {
                c3084g.d = i10;
            }
        } else if (i10 != 240) {
            c3084g.d = i10;
        }
        c3084g.f27065f = nVar.f27100f;
        c3084g.f27066g = nVar.e;
        c3084g.f27071i = this;
        return c3084g;
    }

    @Override // o3.q
    public boolean j(q qVar) {
        return i();
    }
}
