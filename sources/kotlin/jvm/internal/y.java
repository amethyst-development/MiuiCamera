package kotlin.jvm.internal;

import sf.InterfaceC3331c;
import sf.InterfaceC3339k;

/* JADX INFO: loaded from: classes6.dex */
public abstract class y extends AbstractC2856d implements InterfaceC3339k {
    private final boolean syntheticJavaProperty;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public y() {
        this.syntheticJavaProperty = false;
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public InterfaceC3331c compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y) {
            y yVar = (y) obj;
            return getOwner().equals(yVar.getOwner()) && getName().equals(yVar.getName()) && getSignature().equals(yVar.getSignature()) && l.a(getBoundReceiver(), yVar.getBoundReceiver());
        }
        if (obj instanceof InterfaceC3339k) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // sf.InterfaceC3339k
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // sf.InterfaceC3339k
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        InterfaceC3331c interfaceC3331cCompute = compute();
        if (interfaceC3331cCompute != this) {
            return interfaceC3331cCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getReflected()Lsf/c; */
    @Override // kotlin.jvm.internal.AbstractC2856d
    public InterfaceC3339k getReflected() {
        if (this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (InterfaceC3339k) super.getReflected();
    }

    public y(Object obj) {
        super(obj);
        this.syntheticJavaProperty = false;
    }

    public y(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.syntheticJavaProperty = (i10 & 2) == 2;
    }
}
