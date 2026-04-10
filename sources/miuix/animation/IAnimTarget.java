package miuix.animation;

import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import miuix.animation.base.AnimConfigLink;
import miuix.animation.controller.AnimState;
import miuix.animation.internal.AnimManager;
import miuix.animation.internal.NotifyManager;
import miuix.animation.internal.TargetHandler;
import miuix.animation.internal.TargetVelocityTracker;
import miuix.animation.listener.ListenerNotifier;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.FloatProperty;
import miuix.animation.property.IIntValueProperty;
import miuix.animation.utils.CommonUtils;
import miuix.animation.utils.LogUtils;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IAnimTarget<T> {
    public static final long FLAT_ONESHOT = 1;
    static final AtomicInteger sTargetIds = new AtomicInteger(Integer.MAX_VALUE);
    public final AnimManager animManager;

    @Nullable
    protected TargetHandler handler;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public final int f24372id;
    float mDefaultMinVisible;
    long mFlags;
    long mFlagsSetTime;
    boolean mIsSleep;
    Map<Object, Float> mMinVisibleChanges;
    boolean mShouldCheckValue;
    final TargetVelocityTracker mTracker;
    NotifyManager notifyManager;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public IAnimTarget(@Nullable Looper looper) {
        AnimManager animManager = new AnimManager();
        this.animManager = animManager;
        this.notifyManager = new NotifyManager(this);
        this.mDefaultMinVisible = Float.MAX_VALUE;
        this.mMinVisibleChanges = new ConcurrentHashMap();
        this.mShouldCheckValue = true;
        this.f24372id = sTargetIds.decrementAndGet();
        this.mTracker = new TargetVelocityTracker();
        this.handler = createHandler(looper);
        if (LogUtils.isLogMoreEnable()) {
            LogUtils.debug("IAnimTarget create with looper! " + looper, new Object[0]);
        }
        animManager.setTarget(this);
    }

    public boolean allowAnimRun() {
        return true;
    }

    public void awake() {
        this.mIsSleep = false;
    }

    public boolean canClear() {
        return !isValid() || (!this.animManager.hasAnimSetup() && hasFlags(1L) && !isAnimRunning(new FloatProperty[0]) && isValidFlag());
    }

    public boolean canClearInvalid() {
        return !isValid() && isIdle();
    }

    public void cancelRunningAnim() {
        this.animManager.cancel();
    }

    public abstract void clean();

    public TargetHandler createHandler(Looper looper) {
        if (looper == null) {
            Log.w(CommonUtils.TAG, "warning!! the AnimTarget has created in a thread without Looper, the animation will do not work!!you should use HandlerThread instead of Thread, trace:" + Log.getStackTraceString(new Throwable()));
            return null;
        }
        if (Folme.getUiLooperByTid(looper.getThread().getId()) == null) {
            if (LogUtils.isLogDetailEnable()) {
                LogUtils.debug("IAnimTarget.createHandler registerUiLooper " + looper + " tid " + looper.getThread().getId(), new Object[0]);
            }
            Folme.registerUiLooper(looper);
        }
        return new TargetHandler(looper, this);
    }

    public void doSetIntValue(IIntValueProperty iIntValueProperty, int i10) {
        T targetObject = getTargetObject();
        if (targetObject == null || Math.abs(i10) == Integer.MAX_VALUE) {
            return;
        }
        iIntValueProperty.setIntValue(targetObject, i10);
    }

    public void doSetValue(FloatProperty floatProperty, float f10) {
        T targetObject = getTargetObject();
        if (targetObject == null || Math.abs(f10) == Float.MAX_VALUE || Float.isNaN(f10) || Float.isInfinite(f10)) {
            return;
        }
        floatProperty.setValue(targetObject, f10);
    }

    public void enableCheckValue(boolean z4) {
        this.mShouldCheckValue = z4;
    }

    public void executeOnInitialized(Runnable runnable) {
        post(runnable);
    }

    public void finalize() throws Throwable {
        if (LogUtils.isLogMoreEnable()) {
            LogUtils.debug("IAnimTarget was destroyed！" + this, new Object[0]);
        }
        super.finalize();
    }

    public float getDefaultMinVisible() {
        return 1.0f;
    }

    public abstract double getDoubleValue(@NonNull FloatProperty floatProperty);

    @Nullable
    public TargetHandler getHandler() {
        if (this.handler == null) {
            this.handler = createHandler(Looper.myLooper());
        }
        return this.handler;
    }

    public int getId() {
        return this.f24372id;
    }

    public int getIntValue(IIntValueProperty iIntValueProperty) {
        T targetObject = getTargetObject();
        if (targetObject != null) {
            return iIntValueProperty.getIntValue(targetObject);
        }
        return Integer.MAX_VALUE;
    }

    public void getLocationOnScreen(int[] iArr) {
        iArr[1] = 0;
        iArr[0] = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public float getMinVisibleChange(FloatProperty floatProperty) {
        return !this.mMinVisibleChanges.containsKey(floatProperty) ? getMinVisibleChange(floatProperty.getName()) : getMinVisibleChange((Object) floatProperty);
    }

    public ListenerNotifier getNotifier() {
        return this.notifyManager.getNotifier();
    }

    public abstract T getTargetObject();

    public double getThresholdVelocity(@NonNull FloatProperty floatProperty) {
        return floatProperty.getMinVisibleChange() * 0.75f * 8.333333f;
    }

    @NonNull
    public final UpdateInfo getUpdateInfo(FloatProperty floatProperty) {
        return this.animManager.getUpdateInfo(floatProperty);
    }

    public float getValue(FloatProperty floatProperty) {
        T targetObject = getTargetObject();
        if (targetObject != null) {
            return floatProperty.getValue(targetObject);
        }
        return Float.MAX_VALUE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public double getVelocity(String str) {
        return 0.0d;
    }

    public boolean hasFlags(long j10) {
        return CommonUtils.hasFlags(this.mFlags, j10);
    }

    public boolean isAnimRunning(FloatProperty... floatPropertyArr) {
        return this.animManager.isAnimRunning(floatPropertyArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean isIdle() {
        return isIdle(false);
    }

    public boolean isSleep() {
        return this.mIsSleep;
    }

    public boolean isValid() {
        return true;
    }

    public boolean isValidFlag() {
        return SystemClock.elapsedRealtime() - this.mFlagsSetTime > 3;
    }

    public void onFrameEnd(boolean z4) {
    }

    public void post(Runnable runnable) {
        TargetHandler handler = getHandler();
        if (handler == null || handler.isInTargetThread()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    public void postDelayed(Runnable runnable, long j10) {
        TargetHandler handler = getHandler();
        if (handler != null) {
            handler.postDelayed(runnable, j10);
        }
    }

    public void removeTask(Runnable runnable) {
        TargetHandler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
    }

    public IAnimTarget setDefaultMinVisibleChange(float f10) {
        this.mDefaultMinVisible = f10;
        return this;
    }

    public void setFlags(long j10) {
        this.mFlags = j10;
        this.mFlagsSetTime = SystemClock.elapsedRealtime();
    }

    public final void setIntValue(final IIntValueProperty iIntValueProperty, final int i10) {
        TargetHandler handler = getHandler();
        if (handler == null || handler.isInTargetThread()) {
            doSetIntValue(iIntValueProperty, i10);
        } else {
            handler.post(new Runnable() { // from class: miuix.animation.IAnimTarget.2
                @Override // java.lang.Runnable
                public void run() {
                    IAnimTarget.this.doSetIntValue(iIntValueProperty, i10);
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public IAnimTarget setMinVisibleChange(float f10, FloatProperty... floatPropertyArr) {
        for (FloatProperty floatProperty : floatPropertyArr) {
            floatProperty.setMinVisibleChange(f10);
        }
        return this;
    }

    public void setToNotify(AnimState animState, @Nullable AnimConfigLink animConfigLink) {
        this.notifyManager.setToNotify(animState, animConfigLink);
    }

    public final void setValue(final FloatProperty floatProperty, final float f10) {
        TargetHandler handler = getHandler();
        if (handler == null || handler.isInTargetThread()) {
            doSetValue(floatProperty, f10);
        } else {
            handler.post(new Runnable() { // from class: miuix.animation.IAnimTarget.1
                @Override // java.lang.Runnable
                public void run() {
                    IAnimTarget.this.doSetValue(floatProperty, f10);
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setVelocity(String str, double d) {
    }

    public boolean shouldCheckValue() {
        return this.mShouldCheckValue;
    }

    public boolean shouldUseIntValue(FloatProperty floatProperty) {
        return floatProperty instanceof IIntValueProperty;
    }

    public void sleep() {
        this.mIsSleep = true;
    }

    public String toString() {
        if (getTargetObject() != this) {
            StringBuilder sb2 = new StringBuilder("Value{");
            sb2.append(isValid() ? "valid " : "invalid ");
            sb2.append(getTargetObject());
            sb2.append("}");
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder("Value{");
        sb3.append(isValid() ? "valid " : "invalid ");
        sb3.append("@");
        sb3.append(hashCode());
        sb3.append(" self}");
        return sb3.toString();
    }

    public void trackVelocity(FloatProperty floatProperty, double d) {
        this.mTracker.trackVelocity(this, floatProperty, d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public double getVelocity(@Nullable FloatProperty floatProperty) {
        if (floatProperty == null) {
            return 0.0d;
        }
        return this.animManager.getVelocity(floatProperty);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public boolean isIdle(boolean z4) {
        return z4 ? (this.animManager.hasAnimSetup() || isAnimRunning(new FloatProperty[0])) ? false : true : (this.animManager.hasAnimSetup() || isAnimRunning(new FloatProperty[0]) || !isValidFlag()) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setVelocity(FloatProperty floatProperty, double d) {
        if (d != 3.4028234663852886E38d) {
            this.animManager.setVelocity(floatProperty, (float) d);
        }
    }

    @Deprecated
    public IAnimTarget setMinVisibleChange(Object obj, float f10) {
        if (obj instanceof FloatProperty) {
            ((FloatProperty) obj).setMinVisibleChange(f10);
        } else {
            this.mMinVisibleChanges.put(obj, Float.valueOf(f10));
        }
        return this;
    }

    public float getMinVisibleChange(Object obj) {
        Float f10 = this.mMinVisibleChanges.get(obj);
        if (f10 != null) {
            return f10.floatValue();
        }
        float f11 = this.mDefaultMinVisible;
        return f11 != Float.MAX_VALUE ? f11 : getDefaultMinVisible();
    }

    @Deprecated
    public IAnimTarget setMinVisibleChange(float f10, String... strArr) {
        for (String str : strArr) {
            setMinVisibleChange(str, f10);
        }
        return this;
    }

    public IAnimTarget() {
        AnimManager animManager = new AnimManager();
        this.animManager = animManager;
        this.notifyManager = new NotifyManager(this);
        this.mDefaultMinVisible = Float.MAX_VALUE;
        this.mMinVisibleChanges = new ConcurrentHashMap();
        this.mShouldCheckValue = true;
        this.f24372id = sTargetIds.decrementAndGet();
        this.mTracker = new TargetVelocityTracker();
        this.handler = createHandler(Looper.myLooper());
        if (LogUtils.isLogMoreEnable()) {
            LogUtils.debug("IAnimTarget create ! ", new Object[0]);
        }
        animManager.setTarget(this);
    }
}
