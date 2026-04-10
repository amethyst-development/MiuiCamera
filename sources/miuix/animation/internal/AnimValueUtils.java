package miuix.animation.internal;

import miuix.animation.IAnimTarget;
import miuix.animation.ViewTarget;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.FloatProperty;
import miuix.animation.property.IIntValueProperty;
import miuix.animation.property.ISpecificProperty;
import miuix.animation.utils.CommonUtils;

/* JADX INFO: loaded from: classes6.dex */
public class AnimValueUtils {
    private AnimValueUtils() {
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: miuix.animation.property.FloatProperty */
    /* JADX WARN: Multi-variable type inference failed */
    private static double getCurTargetValue(IAnimTarget iAnimTarget, FloatProperty floatProperty, double d) {
        double dSignum = Math.signum(d);
        double dAbs = Math.abs(d);
        if (dAbs == 1000000.0d) {
            return dSignum * ((double) CommonUtils.getSize(iAnimTarget, floatProperty));
        }
        double intValue = iAnimTarget instanceof ViewTarget ? floatProperty instanceof IIntValueProperty ? iAnimTarget.getIntValue((IIntValueProperty) floatProperty) : iAnimTarget.getValue(floatProperty) : iAnimTarget.getDoubleValue(floatProperty);
        return dAbs == 1000100.0d ? intValue * dSignum : intValue;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: miuix.animation.property.FloatProperty */
    /* JADX WARN: Multi-variable type inference failed */
    public static double getValue(IAnimTarget iAnimTarget, FloatProperty floatProperty, double d) {
        return floatProperty instanceof ISpecificProperty ? ((ISpecificProperty) floatProperty).getSpecificValue((float) d) : getCurTargetValue(iAnimTarget, floatProperty, d);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: miuix.animation.property.FloatProperty */
    /* JADX WARN: Multi-variable type inference failed */
    public static double getValueOfTarget(IAnimTarget iAnimTarget, FloatProperty floatProperty, double d) {
        return d == 2.147483647E9d ? iAnimTarget.getIntValue((IIntValueProperty) floatProperty) : d == 3.4028234663852886E38d ? iAnimTarget.getValue(floatProperty) : getValue(iAnimTarget, floatProperty, d);
    }

    public static boolean handleSetToValue(UpdateInfo updateInfo) {
        AnimInfo animInfo = updateInfo.animInfo;
        if (!isValid(animInfo.setToValue)) {
            return false;
        }
        animInfo.value = animInfo.setToValue;
        animInfo.setToValue = Double.MAX_VALUE;
        return true;
    }

    public static boolean isInvalid(double d) {
        return d == Double.MAX_VALUE || d == 3.4028234663852886E38d || d == 2.147483647E9d;
    }

    public static boolean isValid(double d) {
        return !isInvalid(d);
    }
}
