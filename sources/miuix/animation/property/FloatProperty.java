package miuix.animation.property;

import A.C0594m2;
import android.util.Property;

/* JADX INFO: loaded from: classes6.dex */
public abstract class FloatProperty<T> extends Property<T, Float> {
    float mMinVisibleChange;
    final String mPropertyName;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FloatProperty(String str) {
        this(str, -1.0f);
    }

    public float getMinVisibleChange() {
        return this.mMinVisibleChange;
    }

    public abstract float getValue(T t10);

    public void setMinVisibleChange(float f10) {
        this.mMinVisibleChange = f10;
    }

    public abstract void setValue(T t10, float f10);

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(hashCode());
        sb2.append("{name='");
        sb2.append(this.mPropertyName);
        sb2.append("',min='");
        return C0594m2.g(sb2, "'}", this.mMinVisibleChange);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FloatProperty(String str, float f10) {
        super(Float.class, str);
        this.mPropertyName = str;
        this.mMinVisibleChange = f10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get(Ljava/lang/Object;)Ljava/lang/Object; */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.util.Property
    public Float get(T t10) {
        return t10 == null ? Float.valueOf(0.0f) : Float.valueOf(getValue(t10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: set(Ljava/lang/Object;Ljava/lang/Object;)V */
    @Override // android.util.Property
    public final void set(T t10, Float f10) {
        if (t10 != null) {
            setValue(t10, f10.floatValue());
        }
    }
}
