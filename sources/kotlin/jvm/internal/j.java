package kotlin.jvm.internal;

import sf.InterfaceC3331c;
import sf.InterfaceC3335g;

/* JADX INFO: loaded from: classes6.dex */
public class j extends AbstractC2856d implements i, InterfaceC3335g {
    private final int arity;
    private final int flags;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public j(int i10) {
        this(i10, AbstractC2856d.NO_RECEIVER, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public InterfaceC3331c computeReflected() {
        return D.f23411a.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            return getName().equals(jVar.getName()) && getSignature().equals(jVar.getSignature()) && this.flags == jVar.flags && this.arity == jVar.arity && l.a(getBoundReceiver(), jVar.getBoundReceiver()) && l.a(getOwner(), jVar.getOwner());
        }
        if (obj instanceof InterfaceC3335g) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.i
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // sf.InterfaceC3335g
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // sf.InterfaceC3335g
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // sf.InterfaceC3335g
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // sf.InterfaceC3335g
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.AbstractC2856d, sf.InterfaceC3331c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        InterfaceC3331c interfaceC3331cCompute = compute();
        if (interfaceC3331cCompute != this) {
            return interfaceC3331cCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public j(int i10, Object obj) {
        this(i10, obj, null, null, null, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getReflected()Lsf/c; */
    @Override // kotlin.jvm.internal.AbstractC2856d
    public InterfaceC3335g getReflected() {
        return (InterfaceC3335g) super.getReflected();
    }

    public j(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.arity = i10;
        this.flags = i11 >> 1;
    }
}
