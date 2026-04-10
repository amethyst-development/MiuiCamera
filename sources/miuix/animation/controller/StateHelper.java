package miuix.animation.controller;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import miuix.animation.IAnimTarget;
import miuix.animation.ValueTarget;
import miuix.animation.base.AnimConfig;
import miuix.animation.base.AnimConfigLink;
import miuix.animation.listener.TransitionListener;
import miuix.animation.property.FloatProperty;
import miuix.animation.property.IIntValueProperty;
import miuix.animation.property.IntValueProperty;
import miuix.animation.property.ValueProperty;
import miuix.animation.utils.EaseManager;

/* JADX INFO: loaded from: classes6.dex */
class StateHelper {
    static final ValueProperty DEFAULT_PROPERTY = new ValueProperty("defaultProperty");
    static final IntValueProperty DEFAULT_INT_PROPERTY = new IntValueProperty("defaultIntProperty");

    private boolean addConfigToLink(AnimConfigLink animConfigLink, @NonNull Object obj) {
        if (obj instanceof AnimConfig) {
            animConfigLink.add((AnimConfig) obj, new boolean[0]);
            return true;
        }
        if (obj instanceof AnimConfigLink) {
            animConfigLink.add((AnimConfigLink) obj, new boolean[0]);
        }
        return false;
    }

    private int addProperty(IAnimTarget iAnimTarget, AnimState animState, FloatProperty floatProperty, int i10, boolean z4, Object... objArr) {
        Object propertyValue;
        int i11 = 0;
        if (floatProperty == null) {
            return 0;
        }
        if (z4) {
            propertyValue = getPropertyValue(i10, objArr);
            if (propertyValue != null) {
                i11 = 1;
            }
        } else {
            propertyValue = null;
        }
        int i12 = i11;
        Object propertyValue2 = getPropertyValue(i10 + i11, objArr);
        if (propertyValue2 == null || !addPropertyValues(animState, floatProperty, propertyValue, propertyValue2)) {
            return i12;
        }
        return setInitVelocity(iAnimTarget, floatProperty, i10 + (i11 + 1), objArr) ? i12 + 2 : i12 + 1;
    }

    private boolean addPropertyValues(AnimState animState, FloatProperty floatProperty, @Nullable Object obj, Object obj2) {
        if (!(obj2 instanceof Integer) && !(obj2 instanceof Float) && !(obj2 instanceof Double)) {
            return false;
        }
        if (floatProperty instanceof IIntValueProperty) {
            if (obj != null) {
                animState.addWithInit(floatProperty, toInt(obj, r0), toInt(obj2, r0));
                return true;
            }
            animState.add(floatProperty, toInt(obj2, r0));
            return true;
        }
        if (obj != null) {
            animState.addWithInit(floatProperty, toFloat(obj, r0), toFloat(obj2, r0));
            return true;
        }
        animState.add(floatProperty, toFloat(obj2, r0));
        return true;
    }

    private boolean checkAndSetAnimConfig(AnimConfigLink animConfigLink, @Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if ((obj instanceof TransitionListener) || (obj instanceof EaseManager.EaseStyle)) {
            setTempConfig(animConfigLink.getHead(), obj);
            return true;
        }
        if (!obj.getClass().isArray()) {
            return addConfigToLink(animConfigLink, obj);
        }
        int length = Array.getLength(obj);
        boolean z4 = false;
        for (int i10 = 0; i10 < length; i10++) {
            Object obj2 = Array.get(obj, i10);
            if (obj2 != null) {
                z4 = addConfigToLink(animConfigLink, obj2) || z4;
            }
        }
        return z4;
    }

    private FloatProperty getProperty(IAnimTarget iAnimTarget, Object obj, Object obj2) {
        if (obj instanceof FloatProperty) {
            return (FloatProperty) obj;
        }
        if ((obj instanceof String) && (iAnimTarget instanceof ValueTarget)) {
            return ValueTarget.createProperty((String) obj, obj2 != null ? obj2.getClass() : null);
        }
        if (obj instanceof Float) {
            return DEFAULT_PROPERTY;
        }
        return null;
    }

    private Object getPropertyValue(int i10, Object... objArr) {
        if (i10 < objArr.length) {
            return objArr[i10];
        }
        return null;
    }

    private boolean isDefaultProperty(FloatProperty floatProperty) {
        return floatProperty == DEFAULT_PROPERTY || floatProperty == DEFAULT_INT_PROPERTY;
    }

    private boolean setInitVelocity(IAnimTarget iAnimTarget, FloatProperty floatProperty, int i10, Object... objArr) {
        if (i10 >= objArr.length) {
            return false;
        }
        if (!(objArr[i10] instanceof Float)) {
            return false;
        }
        iAnimTarget.setVelocity(floatProperty, ((Float) r1).floatValue());
        return true;
    }

    private int setPropertyAndValue(IAnimTarget iAnimTarget, AnimState animState, AnimConfigLink animConfigLink, @Nullable Object obj, @Nullable Object obj2, Object obj3, int i10, Object... objArr) {
        int i11;
        FloatProperty property;
        int iAddProperty = 0;
        if (checkAndSetAnimConfig(animConfigLink, obj) || (property = getProperty(iAnimTarget, obj, obj3)) == null) {
            i11 = i10;
        } else {
            i11 = isDefaultProperty(property) ? i10 : i10 + 1;
            iAddProperty = addProperty(iAnimTarget, animState, property, i11, obj2 != null, objArr);
        }
        return iAddProperty > 0 ? i11 + iAddProperty : i11 + 1;
    }

    private void setTempConfig(AnimConfig animConfig, Object obj) {
        if (obj instanceof TransitionListener) {
            animConfig.addListeners((TransitionListener) obj);
        } else if (obj instanceof EaseManager.EaseStyle) {
            animConfig.setEase((EaseManager.EaseStyle) obj);
        }
    }

    private float toFloat(Object obj, boolean z4) {
        return z4 ? ((Integer) obj).intValue() : ((Float) obj).floatValue();
    }

    private int toInt(Object obj, boolean z4) {
        return z4 ? ((Integer) obj).intValue() : (int) ((Float) obj).floatValue();
    }

    public void parse(IAnimTarget iAnimTarget, AnimState animState, AnimConfigLink animConfigLink, boolean z4, Object... objArr) {
        Object obj;
        int i10;
        if (objArr.length == 0) {
            return;
        }
        int i11 = 0;
        Object obj2 = objArr[0];
        if (obj2 != null && obj2.equals(animState.getTag())) {
            i11 = 1;
        }
        int propertyAndValue = i11;
        while (propertyAndValue < objArr.length) {
            Object obj3 = objArr[propertyAndValue];
            if (z4) {
                int i12 = propertyAndValue + 1;
                Object obj4 = i12 < objArr.length ? objArr[i12] : null;
                if ((obj3 instanceof String) && (obj4 instanceof String)) {
                    propertyAndValue = i12;
                } else {
                    i10 = 2;
                    obj = obj4;
                }
            } else {
                obj = null;
                i10 = 1;
            }
            int i13 = i10 + propertyAndValue;
            Object obj5 = i13 < objArr.length ? objArr[i13] : null;
            propertyAndValue = ((obj3 instanceof String) && (obj5 instanceof String)) ? propertyAndValue + 1 : setPropertyAndValue(iAnimTarget, animState, animConfigLink, obj3, obj, obj5, propertyAndValue, objArr);
        }
    }
}
