package miuix.animation.internal;

import A.M;
import android.animation.FloatEvaluator;
import android.animation.IntEvaluator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.util.Log;
import miuix.animation.FolmeFactory;
import miuix.animation.IAnimTarget;
import miuix.animation.function.Differentiable;
import miuix.animation.motion.Motion;
import miuix.animation.physics.AccelerateOperator;
import miuix.animation.physics.EquilibriumChecker;
import miuix.animation.physics.FrictionOperator;
import miuix.animation.physics.PhysicsOperator;
import miuix.animation.physics.SpringOperator;
import miuix.animation.property.FloatProperty;
import miuix.animation.property.IIntValueProperty;
import miuix.animation.utils.CommonUtils;
import miuix.animation.utils.EaseManager;
import miuix.animation.utils.LogUtils;

/* JADX INFO: loaded from: classes6.dex */
public class FolmeCore {
    private static final long LONGEST_DURATION_NANOS = 10000000000L;
    public static final long NANOS_TO_MS = 1000000;
    public static final long NANOS_TO_S = 1000000000;
    static final SpringOperator sSpring = new SpringOperator();
    static final AccelerateOperator sAccelerate = new AccelerateOperator();
    static final FrictionOperator sFriction = new FrictionOperator();
    static IntEvaluator sIntEvaluator = new IntEvaluator();
    static FloatEvaluator sFloatEvaluator = new FloatEvaluator();
    static final ThreadLocal<EquilibriumChecker> mCheckerLocal = new ThreadLocal<>();

    public static void doAnimationFrame(IAnimTarget iAnimTarget, boolean z4, AnimData animData, long j10, double d, int i10) {
        long j11 = j10 - animData.startTime;
        if (EaseManager.isPhysicsStyle(animData.ease.style)) {
            updatePhysicsAnim(iAnimTarget, animData, z4, j11, d, i10);
            return;
        }
        if (EaseManager.isPhysicsMotionStyle(animData.ease.style)) {
            updatePhysicsMotionAnim(animData, j11);
            return;
        }
        EaseManager.EaseStyle easeStyle = animData.ease;
        if (easeStyle instanceof EaseManager.InterpolateEaseStyle) {
            updateInterpolatorAnim(animData, z4, j11 / 1000000);
        } else if (EaseManager.isDurationMotionStyle(easeStyle.style)) {
            updateDurationMotionAnim(animData, z4, j11);
        }
    }

    private static void doArgbPhysicsCalculation(AnimData animData, double d) {
        boolean z4;
        double d10 = animData.velocity;
        PhysicsOperator phyOperator = getPhyOperator(animData.ease.style);
        if (phyOperator == null || (((z4 = phyOperator instanceof SpringOperator)) && AnimValueUtils.isInvalid(animData.targetValue))) {
            animData.value = 1.0d;
            animData.velocity = 0.0d;
        } else if (z4) {
            if (animData.frameCount == 1) {
                double d11 = animData.progress;
                double d12 = animData.ease.factors[0];
                double[] dArr = animData.ease.parameters;
                SpringOperator.updateValues(animData, d12, dArr[1], dArr[2], d, true);
                animData.progress = d11;
            }
            double d13 = animData.ease.factors[0];
            double[] dArr2 = animData.ease.parameters;
            SpringOperator.updateValues(animData, d13, dArr2[1], dArr2[2], d, true);
        } else {
            double[] dArr3 = animData.ease.parameters;
            double dUpdateVelocity = phyOperator.updateVelocity(d10, dArr3[0], dArr3[1], d, 1.0d, animData.progress);
            double d14 = ((animData.velocity + dUpdateVelocity) * 0.5d * d) + animData.progress;
            animData.progress = d14;
            if (d14 > 1.0d) {
                animData.progress = 1.0d;
            } else if (d14 < 0.0d) {
                animData.progress = 0.0d;
            }
            animData.velocity = dUpdateVelocity;
        }
        Integer num = (Integer) CommonUtils.sArgbEvaluator.evaluate((float) animData.progress, Integer.valueOf((int) animData.startValue), Integer.valueOf((int) animData.targetValue));
        if (LogUtils.isLogFrameEnable() || LogUtils.isLogDetailEnable()) {
            LogUtils.debug("doArgbPhysics p='" + animData.property.getName() + "' color=" + Integer.toHexString(num.intValue()) + " fraction=" + animData.progress, new Object[0]);
        }
        animData.value = num.doubleValue();
    }

    private static void doPhysicsCalculation(AnimData animData, double d) {
        boolean z4;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        double d10;
        String str6;
        double d11 = animData.velocity;
        PhysicsOperator phyOperator = getPhyOperator(animData.ease.style);
        if (phyOperator == null || (((z4 = phyOperator instanceof SpringOperator)) && AnimValueUtils.isInvalid(animData.targetValue))) {
            animData.value = animData.targetValue;
            animData.velocity = 0.0d;
            return;
        }
        if (!z4) {
            double[] dArr = animData.ease.parameters;
            double dUpdateVelocity = phyOperator.updateVelocity(d11, dArr[0], dArr[1], d, animData.targetValue, animData.value);
            double d12 = ((animData.velocity + dUpdateVelocity) * 0.5d * d) + animData.value;
            animData.value = d12;
            if (Double.isInfinite(d12)) {
                Log.e(CommonUtils.TAG, "doPhysicsCalculation data.value isInfinite! startVelocity " + d11 + " velocity " + dUpdateVelocity + " data.ease.parameters " + animData.ease.parameters + " delta " + d + " data.targetValue " + animData.targetValue + " data.velocity " + animData.velocity);
            }
            animData.velocity = dUpdateVelocity;
            return;
        }
        if (animData.frameCount == 1) {
            double d13 = animData.value;
            double d14 = animData.ease.factors[0];
            double[] dArr2 = animData.ease.parameters;
            double d15 = dArr2[1];
            double d16 = dArr2[2];
            str = CommonUtils.TAG;
            str2 = " data.ease.parameters ";
            str3 = "doPhysicsCalculation data.value isInfinite! startVelocity ";
            str4 = " data.targetValue ";
            str5 = " delta ";
            d10 = d11;
            str6 = " data.velocity ";
            SpringOperator.updateValues(animData, d14, d15, d16, d, false);
            animData.value = d13;
        } else {
            str = CommonUtils.TAG;
            str2 = " data.ease.parameters ";
            str3 = "doPhysicsCalculation data.value isInfinite! startVelocity ";
            str4 = " data.targetValue ";
            str5 = " delta ";
            d10 = d11;
            str6 = " data.velocity ";
        }
        double d17 = animData.ease.factors[0];
        double[] dArr3 = animData.ease.parameters;
        SpringOperator.updateValues(animData, d17, dArr3[1], dArr3[2], d, false);
        if (Double.isInfinite(animData.value)) {
            Log.e(str, str3 + d10 + str2 + animData.ease.parameters + str5 + d + str4 + animData.targetValue + str6 + animData.velocity);
        }
    }

    private static double evaluateValue(AnimData animData, float f10) {
        TypeEvaluator evaluator = getEvaluator(animData.property);
        return evaluator instanceof IntEvaluator ? ((IntEvaluator) evaluator).evaluate(f10, Integer.valueOf((int) animData.startValue), Integer.valueOf((int) animData.targetValue)).doubleValue() : ((FloatEvaluator) evaluator).evaluate(f10, (Number) Float.valueOf((float) animData.startValue), (Number) Float.valueOf((float) animData.targetValue)).doubleValue();
    }

    private static TypeEvaluator getEvaluator(FloatProperty floatProperty) {
        return floatProperty instanceof IIntValueProperty ? sIntEvaluator : sFloatEvaluator;
    }

    public static PhysicsOperator getPhyOperator(int i10) {
        if (i10 == -4) {
            return sFriction;
        }
        if (i10 == -3) {
            return sAccelerate;
        }
        if (i10 != -2) {
            return null;
        }
        return sSpring;
    }

    @Deprecated
    public static float getVelocityThreshold() {
        EquilibriumChecker equilibriumChecker = (EquilibriumChecker) CommonUtils.getLocal(FolmeFactory.getEngine().getObjPool(), mCheckerLocal, EquilibriumChecker.class);
        if (equilibriumChecker != null) {
            return equilibriumChecker.getVelocityThreshold();
        }
        return 0.0f;
    }

    public static boolean isAnimRunning(EquilibriumChecker equilibriumChecker, FloatProperty floatProperty, int i10, double d, double d10, long j10) {
        boolean zIsAtEquilibrium = equilibriumChecker.isAtEquilibrium(i10, d, d10);
        boolean z4 = !zIsAtEquilibrium;
        if (!zIsAtEquilibrium && j10 > 10000000000L) {
            z4 = false;
            if (LogUtils.isLogMainEnabled()) {
                LogUtils.debug("animation for " + floatProperty.getName() + " stopped for running time too long, totalTime_nanos = " + j10, new Object[0]);
            }
        }
        return z4;
    }

    private static boolean isUsingSpringPhy(AnimData animData) {
        return animData.ease.style == -2;
    }

    private static float regulateProgress(float f10) {
        if (f10 > 1.0f) {
            return 1.0f;
        }
        if (f10 < 0.0f) {
            return 0.0f;
        }
        return f10;
    }

    private static void setFinishValue(AnimData animData) {
        if (isUsingSpringPhy(animData)) {
            animData.value = animData.targetValue;
        }
    }

    private static void updateDurationMotionAnim(AnimData animData, boolean z4, long j10) {
        EaseManager.DurationMotionEaseStyle durationMotionEaseStyle = (EaseManager.DurationMotionEaseStyle) animData.ease;
        double d = j10 / (durationMotionEaseStyle.factors[0] * 1000000.0d);
        Motion durationMotion = EaseManager.getDurationMotion(durationMotionEaseStyle);
        if (d > 1.0d) {
            animData.progress = durationMotion.stopPosition();
            animData.value = animData.targetValue;
            animData.velocity = durationMotion.stopSpeed();
            animData.setOp((byte) 3);
        } else {
            Differentiable differentiableSolve = durationMotion.solve();
            double dApply = differentiableSolve.apply(d);
            animData.progress = dApply;
            if (z4) {
                animData.value = ((Integer) CommonUtils.sArgbEvaluator.evaluate((float) dApply, Integer.valueOf((int) animData.startValue), Integer.valueOf((int) animData.targetValue))).doubleValue();
            } else {
                double d10 = animData.startValue;
                animData.value = M.b(animData.targetValue, d10, dApply, d10);
            }
            animData.velocity = differentiableSolve.derivative().apply(d);
        }
        if (Double.isInfinite(animData.value)) {
            Log.e(CommonUtils.TAG, "updateDurationMotionAnim data.value isInfinite!  data.ease " + durationMotionEaseStyle + " totalTimeNanos " + j10 + " data.progress " + animData.progress);
        }
    }

    @Deprecated
    private static void updateInterpolatorAnim(AnimData animData, boolean z4, long j10) {
        EaseManager.InterpolateEaseStyle interpolateEaseStyle = (EaseManager.InterpolateEaseStyle) animData.ease;
        TimeInterpolator interpolator = EaseManager.getInterpolator(interpolateEaseStyle);
        if (j10 < interpolateEaseStyle.duration) {
            animData.progress = interpolator.getInterpolation(j10 / r2);
        } else {
            animData.setOp((byte) 3);
            animData.progress = 1.0d;
        }
        if (z4) {
            animData.value = ((Integer) CommonUtils.sArgbEvaluator.evaluate((float) animData.progress, Integer.valueOf((int) animData.startValue), Integer.valueOf((int) animData.targetValue))).doubleValue();
        } else {
            animData.value = evaluateValue(animData, (float) animData.progress);
        }
        if (Double.isInfinite(animData.value)) {
            Log.e(CommonUtils.TAG, "updateInterpolatorAnim data.value isInfinite!  data.ease " + interpolateEaseStyle + " totalTime_ms " + j10 + " interpolator " + interpolator + " data.progress " + animData.progress);
        }
    }

    private static void updatePhysicsAnim(IAnimTarget iAnimTarget, AnimData animData, boolean z4, long j10, double d, int i10) {
        EquilibriumChecker equilibriumChecker = (EquilibriumChecker) CommonUtils.getLocal(FolmeFactory.getEngine().getObjPool(), mCheckerLocal, EquilibriumChecker.class);
        if (animData.property.getMinVisibleChange() == -1.0f) {
            FloatProperty floatProperty = animData.property;
            floatProperty.setMinVisibleChange(iAnimTarget.getMinVisibleChange(floatProperty.getName()));
        }
        equilibriumChecker.init(animData.property, animData.targetValue);
        for (int i11 = 0; i11 < i10; i11++) {
            if (z4) {
                doArgbPhysicsCalculation(animData, d);
            } else {
                doPhysicsCalculation(animData, d);
            }
            if (!isAnimRunning(equilibriumChecker, animData.property, animData.ease.style, animData.value, animData.velocity, j10)) {
                animData.setOp((byte) 3);
                if (LogUtils.isLogMoreEnable()) {
                    LogUtils.debug("----- updatePhysicsAnim data.setOp(AnimTask.OP_END)", new Object[0]);
                }
                setFinishValue(animData);
                return;
            }
        }
    }

    private static void updatePhysicsMotionAnim(AnimData animData, long j10) {
        Motion motion = ((EaseManager.PhysicsMotionEaseStyle) animData.ease).motion;
        double dFinishTime = motion.finishTime();
        double d = animData.duration;
        if (!Double.isFinite(dFinishTime) || d < dFinishTime) {
            Differentiable differentiableSolve = motion.solve();
            animData.value = (differentiableSolve.apply(d) * (animData.targetValue - animData.startValue)) + animData.startValue;
            animData.velocity = differentiableSolve.derivative().apply(d);
            return;
        }
        animData.value = (motion.stopPosition() * (animData.targetValue - animData.startValue)) + animData.startValue;
        animData.velocity = motion.stopSpeed();
        animData.setOp((byte) 3);
    }
}
