package miuix.animation.property;

import A.C0594m2;

/* JADX INFO: loaded from: classes6.dex */
public class IntValueProperty<T> extends ValueProperty<T> implements IIntValueProperty<T> {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public IntValueProperty(String str) {
        super(str, 1.0f);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.animation.property.IIntValueProperty
    public int getIntValue(T t10) {
        Integer num;
        if (!(t10 instanceof ValueTargetObject) || (num = (Integer) ((ValueTargetObject) t10).getPropertyValue(getName(), Integer.TYPE)) == null) {
            return Integer.MAX_VALUE;
        }
        return num.intValue();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.animation.property.IIntValueProperty
    public void setIntValue(T t10, int i10) {
        if (t10 instanceof ValueTargetObject) {
            ((ValueTargetObject) t10).setPropertyValue(getName(), Integer.TYPE, Integer.valueOf(i10));
        }
    }

    @Override // miuix.animation.property.ValueProperty, miuix.animation.property.FloatProperty
    public String toString() {
        StringBuilder sb2 = new StringBuilder("IntValueProperty@");
        sb2.append(hashCode());
        sb2.append("{name='");
        sb2.append(getName());
        sb2.append("',min='");
        return C0594m2.g(sb2, "'}", this.mMinVisibleChange);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public IntValueProperty(String str, float f10) {
        super(str, f10);
    }
}
