package miuix.animation.listener;

import A.C0644w3;
import androidx.annotation.Nullable;
import java.util.Collection;
import miuix.animation.IAnimTarget;
import miuix.animation.base.AnimSpecialConfig;
import miuix.animation.internal.AnimInfo;
import miuix.animation.internal.AnimTask;
import miuix.animation.property.FloatProperty;
import miuix.animation.property.IIntValueProperty;
import miuix.animation.utils.LogUtils;

/* JADX INFO: loaded from: classes6.dex */
public class UpdateInfo {
    public int frameCount;
    public boolean isCompleted;
    public boolean justStart;
    public final FloatProperty property;
    public final boolean useInt;
    public double velocity;
    public Integer preparedTransitionId = null;
    public final AnimInfo animInfo = new AnimInfo();

    public UpdateInfo(FloatProperty floatProperty) {
        this.property = floatProperty;
        this.useInt = floatProperty instanceof IIntValueProperty;
    }

    public static UpdateInfo findBy(Collection<UpdateInfo> collection, FloatProperty floatProperty) {
        for (UpdateInfo updateInfo : collection) {
            if (updateInfo.property.equals(floatProperty)) {
                return updateInfo;
            }
        }
        return null;
    }

    public static UpdateInfo findByName(Collection<UpdateInfo> collection, String str) {
        for (UpdateInfo updateInfo : collection) {
            if (updateInfo.property.getName().equals(str)) {
                return updateInfo;
            }
        }
        return null;
    }

    public static float getSafeFloatValue(float f10, @Nullable AnimSpecialConfig animSpecialConfig) {
        if (animSpecialConfig == null || !animSpecialConfig.hasSetSafeValue) {
            return f10;
        }
        double d = animSpecialConfig.minValue;
        if (f10 >= ((float) d)) {
            d = animSpecialConfig.maxValue;
            if (f10 <= ((float) d)) {
                return f10;
            }
        }
        return (float) d;
    }

    public static int getSafeIntValue(int i10, @Nullable AnimSpecialConfig animSpecialConfig) {
        if (animSpecialConfig == null || !animSpecialConfig.hasSetSafeValue) {
            return i10;
        }
        double d = animSpecialConfig.minValue;
        if (i10 >= ((int) d)) {
            d = animSpecialConfig.maxValue;
            if (i10 <= ((int) d)) {
                return i10;
            }
        }
        return (int) d;
    }

    public float getFloatValue() {
        AnimInfo animInfo = this.animInfo;
        double d = animInfo.setToValue;
        if (d != Double.MAX_VALUE) {
            return (float) d;
        }
        double d10 = animInfo.value;
        if (d10 >= 3.4028234663852886E38d) {
            d10 = 3.4028234663852886E38d;
        }
        float f10 = (float) d10;
        if (f10 != Float.MAX_VALUE) {
            return Math.max(-3.4028235E38f, f10);
        }
        LogUtils.debug("warning value is Float.MAX_VALUE !! correct to startValue " + this.animInfo.startValue + " " + this, new Object[0]);
        AnimInfo animInfo2 = this.animInfo;
        double d11 = animInfo2.startValue;
        animInfo2.value = d11;
        return (float) d11;
    }

    public int getIntValue() {
        AnimInfo animInfo = this.animInfo;
        double d = animInfo.setToValue;
        if (d != Double.MAX_VALUE) {
            return (int) d;
        }
        double d10 = animInfo.value;
        int i10 = d10 >= Double.MAX_VALUE ? Integer.MAX_VALUE : (int) d10;
        if (i10 != Integer.MAX_VALUE) {
            return Math.max(-2147483647, i10);
        }
        LogUtils.debug("warning value is Integer.MAX_VALUE !! correct to startValue " + this.animInfo.startValue + " " + this, new Object[0]);
        AnimInfo animInfo2 = this.animInfo;
        double d11 = animInfo2.startValue;
        animInfo2.value = d11;
        return (int) d11;
    }

    public Class<?> getType() {
        return this.property instanceof IIntValueProperty ? Integer.TYPE : Float.TYPE;
    }

    public <T> T getValue(Class<T> cls) {
        return (cls == Float.class || cls == Float.TYPE) ? (T) Float.valueOf(getFloatValue()) : (cls == Double.class || cls == Double.TYPE) ? (T) Double.valueOf(this.animInfo.value) : (T) Integer.valueOf(getIntValue());
    }

    public boolean isValid() {
        return this.property != null;
    }

    public void reset() {
        this.isCompleted = false;
        this.frameCount = 0;
    }

    public void setOp(byte b) {
        boolean z4 = b == 0 || b > 2;
        this.isCompleted = z4;
        if (z4 && AnimTask.isRunning(this.animInfo.op)) {
            this.animInfo.justEnd = true;
        }
        this.animInfo.op = b;
        if (LogUtils.isLogMoreEnable()) {
            LogUtils.debug("---- UpdateInfo id=" + hashCode(), "name=" + this.property.getName(), C0644w3.i("setOp=", b), "justEnd=" + this.animInfo.justEnd, "completed=" + this.isCompleted);
        }
    }

    public void setTargetValue(IAnimTarget iAnimTarget, boolean z4) {
        if (z4) {
            if (this.useInt) {
                iAnimTarget.doSetIntValue((IIntValueProperty) this.property, getIntValue());
                return;
            } else {
                iAnimTarget.doSetValue(this.property, getFloatValue());
                return;
            }
        }
        if (this.useInt) {
            iAnimTarget.setIntValue((IIntValueProperty) this.property, getIntValue());
        } else {
            iAnimTarget.setValue(this.property, getFloatValue());
        }
    }

    public void skipToTargetValue(IAnimTarget iAnimTarget) {
        AnimInfo animInfo = this.animInfo;
        double d = animInfo.targetValue;
        if (d != Double.MAX_VALUE) {
            animInfo.value = d;
        }
        this.velocity = 0.0d;
        setTargetValue(iAnimTarget, false);
        setOp((byte) 3);
    }

    public String toString() {
        return "UpdateInfo{id=" + hashCode() + " " + this.property.getName() + "=" + this.animInfo.value + ", v_format=" + (this.useInt ? Integer.toHexString((int) this.animInfo.value) : Double.toString(this.animInfo.value)) + ", p=" + this.property + ", op=" + ((int) this.animInfo.op) + ", v=" + this.animInfo.value + ", start-v=" + this.animInfo.startValue + ", target-v=" + this.animInfo.targetValue + ", useInt=" + this.useInt + ", completed=" + this.isCompleted + ", setTo-v=" + this.animInfo.setToValue + ", velocity=" + this.velocity + ", start-t=" + this.animInfo.startTime + ", frameCount=" + this.frameCount + ", frameInterval=" + this.animInfo.frameInterval + '}';
    }
}
