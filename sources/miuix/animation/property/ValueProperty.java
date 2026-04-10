package miuix.animation.property;

import A.C0594m2;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public class ValueProperty<T> extends FloatProperty<T> {
    private volatile String mName;
    public static final ValueProperty FRACTION = new ValueProperty("fraction", 0.002f);
    public static final ValueProperty TRANSLATION_X = new ValueProperty("translationX", 1.0f);
    public static final ValueProperty TRANSLATION_Y = new ValueProperty("translationY", 1.0f);
    public static final ValueProperty TRANSLATION_Z = new ValueProperty("translationZ", 1.0f);
    public static final ValueProperty SCALE = new ValueProperty("scale", 0.004f);
    public static final ValueProperty SCALE_X = new ValueProperty("scaleX", 0.004f);
    public static final ValueProperty SCALE_Y = new ValueProperty("scaleY", 0.004f);
    public static final ValueProperty ROTATION = new ValueProperty("rotation", 0.1f);
    public static final ValueProperty ROTATION_X = new ValueProperty("rotationX", 0.1f);
    public static final ValueProperty ROTATION_Y = new ValueProperty("rotationY", 0.1f);

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final ValueProperty f24430X = new ValueProperty("x", 1.0f);

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final ValueProperty f24431Y = new ValueProperty("y", 1.0f);

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final ValueProperty f24432Z = new ValueProperty("z", 1.0f);
    public static final ValueProperty HEIGHT = new ValueProperty("height", 1.0f);
    public static final ValueProperty WIDTH = new ValueProperty("width", 1.0f);
    public static final ValueProperty ALPHA = new ValueProperty("alpha", 0.00390625f) { // from class: miuix.animation.property.ValueProperty.1
        @Override // miuix.animation.property.ValueProperty, miuix.animation.property.FloatProperty
        public void setValue(Object obj, float f10) {
            if (f10 > 1.0f) {
                super.setValue(obj, 1.0f);
            } else if (f10 < 0.0f) {
                super.setValue(obj, 0.0f);
            }
            super.setValue(obj, f10);
        }
    };
    public static final ValueProperty ALPHA_INT = new IntValueProperty("alphaInt", 1.0f) { // from class: miuix.animation.property.ValueProperty.2
        @Override // miuix.animation.property.IntValueProperty, miuix.animation.property.IIntValueProperty
        public void setIntValue(Object obj, int i10) {
            if (i10 > 255) {
                super.setIntValue(obj, 255);
            } else if (i10 < 0) {
                super.setIntValue(obj, 0);
            }
            super.setIntValue(obj, i10);
        }
    };
    public static final ColorProperty COLOR_INT = new ColorProperty("colorInt");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ValueProperty(String str) {
        this(str, -1.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !ValueProperty.class.isAssignableFrom(obj.getClass())) {
            return false;
        }
        return Objects.equals(getName(), ((ValueProperty) obj).getName());
    }

    @Override // android.util.Property
    public String getName() {
        return this.mName != null ? this.mName : super.getName();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.animation.property.FloatProperty
    public float getValue(T t10) {
        Float f10;
        if (!(t10 instanceof ValueTargetObject) || (f10 = (Float) ((ValueTargetObject) t10).getPropertyValue(getName(), Float.TYPE)) == null) {
            return Float.MAX_VALUE;
        }
        return f10.floatValue();
    }

    public int hashCode() {
        return Objects.hash(getName());
    }

    public void setName(String str) {
        this.mName = str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.animation.property.FloatProperty
    public void setValue(T t10, float f10) {
        if (t10 instanceof ValueTargetObject) {
            ((ValueTargetObject) t10).setPropertyValue(getName(), Float.TYPE, Float.valueOf(f10));
        }
    }

    @Override // miuix.animation.property.FloatProperty
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ValueProperty@");
        sb2.append(hashCode());
        sb2.append("{name='");
        sb2.append(getName());
        sb2.append("',min='");
        return C0594m2.g(sb2, "'}", this.mMinVisibleChange);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ValueProperty(String str, float f10) {
        super(str, f10);
    }
}
