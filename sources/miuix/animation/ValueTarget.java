package miuix.animation;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicInteger;
import miuix.animation.Folme;
import miuix.animation.property.ColorProperty;
import miuix.animation.property.FloatProperty;
import miuix.animation.property.IIntValueProperty;
import miuix.animation.property.IntValueProperty;
import miuix.animation.property.ValueProperty;
import miuix.animation.property.ValueTargetObject;
import miuix.animation.property.ViewProperty;

/* JADX INFO: loaded from: classes6.dex */
public class ValueTarget extends IAnimTarget implements FolmeObject {
    private static final float DEFAULT_MIN_VALUE = 0.002f;
    static ITargetCreator sCreator = new ITargetCreator() { // from class: miuix.animation.ValueTarget.1
        @Override // miuix.animation.ITargetCreator
        public IAnimTarget createTarget(Object obj) {
            return new ValueTarget(Looper.myLooper(), obj);
        }
    };

    @Nullable
    private Folme.ObjectFolmeImpl mCoreAnimator;
    private final AtomicInteger mMaxType;
    private final ValueTargetObject mTargetObj;
    private final boolean mWithoutRealObj;

    public static FloatProperty createProperty(String str, Class<?> cls) {
        return (cls == Integer.TYPE || cls == Integer.class) ? new IntValueProperty(str) : new ValueProperty(str);
    }

    public static FloatProperty getFloatProperty(String str) {
        return createProperty(str, Float.TYPE);
    }

    public static IIntValueProperty getIntValueProperty(String str) {
        return (IIntValueProperty) createProperty(str, Integer.TYPE);
    }

    private static boolean isPredefinedProperty(Object obj) {
        return (obj instanceof ValueProperty) || (obj instanceof ViewProperty) || (obj instanceof ColorProperty);
    }

    @Override // miuix.animation.IAnimTarget
    public void clean() {
        if (isAnimRunning(new FloatProperty[0])) {
            cancelRunningAnim();
        }
        this.animManager.clear();
        getNotifier().removeListeners();
    }

    @Override // miuix.animation.IAnimTarget
    public void doSetIntValue(IIntValueProperty iIntValueProperty, int i10) {
        if (this.mWithoutRealObj) {
            this.mTargetObj.setField(this, iIntValueProperty.getName(), Integer.TYPE, Integer.valueOf(i10));
        }
        if (isPredefinedProperty(iIntValueProperty)) {
            this.mTargetObj.setPropertyValue(iIntValueProperty.getName(), Integer.TYPE, Integer.valueOf(i10));
        }
        Class<?> genericClass = this.mTargetObj.getGenericClass(iIntValueProperty);
        Object realObject = this.mTargetObj.getRealObject();
        if (realObject != null && realObject.getClass() == genericClass) {
            iIntValueProperty.setIntValue(realObject, i10);
            return;
        }
        if (getTargetObject().getClass() == genericClass) {
            iIntValueProperty.setIntValue(getTargetObject(), i10);
            return;
        }
        if (getClass() == genericClass) {
            iIntValueProperty.setIntValue(this, i10);
            return;
        }
        try {
            try {
                try {
                    iIntValueProperty.setIntValue(realObject, i10);
                } catch (Exception unused) {
                    iIntValueProperty.setIntValue(getTargetObject(), i10);
                }
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            iIntValueProperty.setIntValue(this, i10);
        }
    }

    @Override // miuix.animation.IAnimTarget
    public void doSetValue(FloatProperty floatProperty, float f10) {
        if (this.mWithoutRealObj) {
            this.mTargetObj.setField(this, floatProperty.getName(), Float.TYPE, Float.valueOf(f10));
        }
        if (isPredefinedProperty(floatProperty)) {
            this.mTargetObj.setPropertyValue(floatProperty.getName(), Float.TYPE, Float.valueOf(f10));
        }
        Object realObject = this.mTargetObj.getRealObject();
        Class<?> genericClass = this.mTargetObj.getGenericClass(floatProperty);
        if (realObject != null && realObject.getClass() == genericClass) {
            floatProperty.setValue(realObject, f10);
            return;
        }
        if (getTargetObject().getClass() == genericClass) {
            floatProperty.setValue(getTargetObject(), f10);
            return;
        }
        if (getClass() == genericClass) {
            floatProperty.setValue(this, f10);
            return;
        }
        if (realObject != null) {
            try {
                floatProperty.setValue(realObject, f10);
                return;
            } catch (Exception unused) {
            }
        }
        try {
            try {
                floatProperty.setValue(getTargetObject(), f10);
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            floatProperty.setValue(this, f10);
        }
    }

    @Override // miuix.animation.FolmeObject
    public Folme.ObjectFolmeImpl folme() {
        return this.mCoreAnimator;
    }

    @Override // miuix.animation.IAnimTarget
    public float getDefaultMinVisible() {
        return 0.002f;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: miuix.animation.property.FloatProperty */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[PHI: r0
      0x002b: PHI (r0v9 float) = (r0v1 float), (r0v11 float) binds: [B:9:0x0020, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    @Override // miuix.animation.IAnimTarget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public double getDoubleValue(@NonNull FloatProperty floatProperty) {
        float value;
        int intValue;
        double d;
        if (floatProperty instanceof IIntValueProperty) {
            try {
                intValue = getIntValue((IIntValueProperty) floatProperty);
            } catch (Exception unused) {
                value = getValue(floatProperty);
                if (value != Float.MAX_VALUE) {
                }
                return d != Double.MAX_VALUE ? d : d;
            }
            d = intValue != Integer.MAX_VALUE ? intValue : Double.MAX_VALUE;
        } else {
            value = getValue(floatProperty);
            if (value != Float.MAX_VALUE) {
                d = value;
            }
        }
        if (d != Double.MAX_VALUE && this.mTargetObj.containProperty(floatProperty.getName())) {
            return this.mTargetObj.getPropertyValue(floatProperty.getName());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getIntValue(String str) {
        return this.mTargetObj.containProperty(str) ? (int) this.mTargetObj.getPropertyValue(str) : getIntValue(getIntValueProperty(str));
    }

    @Override // miuix.animation.IAnimTarget
    public float getMinVisibleChange(Object obj) {
        if (!(obj instanceof IIntValueProperty) || (obj instanceof ColorProperty)) {
            return super.getMinVisibleChange(obj);
        }
        return 1.0f;
    }

    @Override // miuix.animation.IAnimTarget
    public Object getTargetObject() {
        return this.mTargetObj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public float getValue(String str) {
        return this.mTargetObj.containProperty(str) ? (float) this.mTargetObj.getPropertyValue(str) : getValue(getFloatProperty(str));
    }

    @Override // miuix.animation.IAnimTarget
    @Deprecated
    public double getVelocity(String str) {
        return getVelocity(getFloatProperty(str));
    }

    @Override // miuix.animation.IAnimTarget
    public boolean isValid() {
        ValueTargetObject valueTargetObject = this.mTargetObj;
        if (valueTargetObject == null) {
            return false;
        }
        return valueTargetObject.isValid();
    }

    @Override // miuix.animation.FolmeObject
    public void setFolmeImpl(@NonNull Folme.ObjectFolmeImpl objectFolmeImpl) {
        this.mCoreAnimator = objectFolmeImpl;
    }

    public void setIntValue(String str, int i10) {
        if (this.mTargetObj.containProperty(str)) {
            this.mTargetObj.setPropertyValue(str, Integer.TYPE, Integer.valueOf(i10));
        } else {
            setIntValue(getIntValueProperty(str), i10);
        }
    }

    public void setValue(String str, float f10) {
        if (this.mTargetObj.containProperty(str)) {
            this.mTargetObj.setPropertyValue(str, Float.TYPE, Float.valueOf(f10));
        } else {
            setValue(getFloatProperty(str), f10);
        }
    }

    @Override // miuix.animation.IAnimTarget
    @Deprecated
    public void setVelocity(String str, double d) {
        setVelocity(getFloatProperty(str), d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ValueTarget(Looper looper) {
        this(looper, null);
    }

    public ValueTarget() {
        this(Looper.myLooper(), null);
    }

    private ValueTarget(Looper looper, Object obj) {
        super(looper);
        this.mMaxType = new AtomicInteger(1000);
        this.mWithoutRealObj = obj == null;
        this.mTargetObj = new ValueTargetObject(obj == null ? Integer.valueOf(getId()) : obj);
    }

    @Override // miuix.animation.IAnimTarget
    public int getIntValue(IIntValueProperty iIntValueProperty) {
        Class<?> genericClass = this.mTargetObj.getGenericClass(iIntValueProperty);
        Object realObject = this.mTargetObj.getRealObject();
        Integer numValueOf = (realObject == null || realObject.getClass() != genericClass) ? null : Integer.valueOf(iIntValueProperty.getIntValue(realObject));
        if (getTargetObject().getClass() == genericClass) {
            numValueOf = Integer.valueOf(iIntValueProperty.getIntValue(getTargetObject()));
        }
        if (getClass() == genericClass) {
            numValueOf = Integer.valueOf(iIntValueProperty.getIntValue(this));
        }
        if (numValueOf == null || numValueOf.intValue() == Integer.MAX_VALUE) {
            try {
                numValueOf = Integer.valueOf(iIntValueProperty.getIntValue(realObject));
            } catch (Exception unused) {
            }
        }
        if (numValueOf == null || numValueOf.intValue() == Integer.MAX_VALUE) {
            try {
                numValueOf = Integer.valueOf(iIntValueProperty.getIntValue(getTargetObject()));
            } catch (Exception unused2) {
            }
        }
        if (numValueOf == null || numValueOf.intValue() == Integer.MAX_VALUE) {
            try {
                numValueOf = Integer.valueOf(iIntValueProperty.getIntValue(this));
            } catch (Exception unused3) {
            }
        }
        if (numValueOf == null || numValueOf.intValue() == Integer.MAX_VALUE) {
            Object field = this.mWithoutRealObj ? this.mTargetObj.getField(this, iIntValueProperty.getName(), Integer.TYPE) : null;
            if (field != null) {
                return ((Integer) field).intValue();
            }
            if (isPredefinedProperty(iIntValueProperty)) {
                numValueOf = (Integer) this.mTargetObj.getPropertyValue(iIntValueProperty.getName(), Integer.TYPE);
            }
        }
        if (numValueOf == null) {
            return Integer.MAX_VALUE;
        }
        return numValueOf.intValue();
    }

    @Override // miuix.animation.IAnimTarget
    public float getValue(FloatProperty floatProperty) {
        Class<?> genericClass = this.mTargetObj.getGenericClass(floatProperty);
        Object realObject = this.mTargetObj.getRealObject();
        Float fValueOf = (realObject == null || realObject.getClass() != genericClass) ? null : Float.valueOf(floatProperty.getValue(realObject));
        if (fValueOf == null && getTargetObject().getClass() == genericClass) {
            fValueOf = Float.valueOf(floatProperty.getValue(getTargetObject()));
        }
        if (fValueOf == null && getClass() == genericClass) {
            fValueOf = Float.valueOf(floatProperty.getValue(this));
        }
        if (fValueOf == null || fValueOf.floatValue() == Float.MAX_VALUE) {
            try {
                fValueOf = Float.valueOf(floatProperty.getValue(realObject));
            } catch (Exception unused) {
            }
        }
        if (fValueOf == null || fValueOf.floatValue() == Float.MAX_VALUE) {
            try {
                fValueOf = Float.valueOf(floatProperty.getValue(getTargetObject()));
            } catch (Exception unused2) {
            }
        }
        if (fValueOf == null || fValueOf.floatValue() == Float.MAX_VALUE) {
            try {
                fValueOf = Float.valueOf(floatProperty.getValue(this));
            } catch (Exception unused3) {
            }
        }
        if (fValueOf == null || fValueOf.floatValue() == Float.MAX_VALUE) {
            Object field = this.mWithoutRealObj ? this.mTargetObj.getField(this, floatProperty.getName(), Float.TYPE) : null;
            if (field != null) {
                return ((Float) field).floatValue();
            }
            if (isPredefinedProperty(floatProperty)) {
                fValueOf = (Float) this.mTargetObj.getPropertyValue(floatProperty.getName(), Float.TYPE);
            }
        }
        if (fValueOf == null) {
            return Float.MAX_VALUE;
        }
        return fValueOf.floatValue();
    }
}
