package g9;

import lg.InterfaceC2922f;
import rg.AbstractC3250C;
import z6.C3749j;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h implements InterfaceC2922f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22226a = 0;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f22227c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ h() {
    }

    public static /* synthetic */ void c(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2) ? 2 : 3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i10 == 1) {
            objArr[1] = "getType";
        } else if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i10 != 1 && i10 != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // lg.InterfaceC2922f
    public AbstractC3250C getType() {
        AbstractC3250C abstractC3250C = (AbstractC3250C) this.b;
        if (abstractC3250C != null) {
            return abstractC3250C;
        }
        c(1);
        throw null;
    }

    public String toString() {
        switch (this.f22226a) {
            case 0:
                try {
                    return C2639a.d(this);
                } catch (C3749j e) {
                    return e.getMessage();
                }
            default:
                return super.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public h(i iVar, Object obj) {
        this.b = iVar;
        this.f22227c = obj;
    }

    public h(AbstractC3250C abstractC3250C, InterfaceC2922f interfaceC2922f) {
        if (abstractC3250C != null) {
            this.b = abstractC3250C;
            this.f22227c = interfaceC2922f == null ? this : interfaceC2922f;
        } else {
            c(0);
            throw null;
        }
    }
}
