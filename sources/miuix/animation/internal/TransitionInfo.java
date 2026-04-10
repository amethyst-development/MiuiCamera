package miuix.animation.internal;

import A.C0589l2;
import A.O;
import A.P;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import miuix.animation.IAnimTarget;
import miuix.animation.ValueTarget;
import miuix.animation.base.AnimConfig;
import miuix.animation.base.AnimConfigLink;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.ColorProperty;
import miuix.animation.property.FloatProperty;
import miuix.animation.property.IntValueProperty;
import miuix.animation.utils.CommonUtils;
import miuix.animation.utils.LinkNode;
import miuix.animation.utils.LogUtils;

/* JADX INFO: loaded from: classes6.dex */
class TransitionInfo extends LinkNode<TransitionInfo> implements DesignReview {
    public static final byte CANCEL = 3;
    public static final byte END = 4;
    public static final byte INIT = -1;
    public static final byte INVALID = -2;
    public static final byte PREPARE = 0;
    public static final byte SETUP = 1;
    public static final byte START = 2;
    private static final AtomicInteger sIdGenerator = new AtomicInteger();
    public List<AnimTask> animTasks;
    public volatile AnimConfig config;
    public long currentTime;
    public int frameCount;

    @Nullable
    public volatile AnimState from;
    public boolean hasOnStart;
    public boolean hasSendNotifyStart;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public final int f24401id;
    public volatile Object key;
    public Set<TransitionListener> listenerSetForNotify;
    private final AnimStats mInfoAnimStats;
    public long startTime;
    public byte state;
    public final Object tag;
    public final IAnimTarget target;

    @NonNull
    public volatile AnimState to;
    public List<UpdateInfo> updateList;
    public List<UpdateInfo> updateListForNotify;
    public Map<String, UpdateInfo> updateMap;

    public interface IUpdateInfoCreator {
        @NonNull
        UpdateInfo getUpdateInfo(FloatProperty floatProperty);
    }

    public TransitionInfo(IAnimTarget iAnimTarget, @Nullable AnimState animState, @NonNull AnimState animState2, AnimConfigLink animConfigLink) {
        int iIncrementAndGet = sIdGenerator.incrementAndGet();
        this.f24401id = iIncrementAndGet;
        this.config = new AnimConfig();
        this.state = (byte) -1;
        this.updateMap = new HashMap();
        this.updateListForNotify = new ArrayList();
        this.listenerSetForNotify = new HashSet();
        this.animTasks = new ArrayList();
        this.mInfoAnimStats = new AnimStats();
        this.target = iAnimTarget;
        this.from = getState(animState);
        this.to = getState(animState2);
        Object tag = this.to.getTag();
        this.tag = tag;
        if (animState2.needDuplicate) {
            this.key = tag + String.valueOf(iIncrementAndGet);
        } else {
            this.key = tag;
        }
        this.updateList = null;
        initValueForColorProperty();
        this.config.copy(animState2.getConfig());
        if (animConfigLink != null) {
            animConfigLink.addTo(this.config);
        }
        iAnimTarget.getNotifier().addListeners(Integer.valueOf(iIncrementAndGet), this.config);
    }

    public static void decreasePrepareCountForDelayAnim(AnimStats animStats, AnimStats animStats2, UpdateInfo updateInfo, byte b) {
        int i10;
        if (b != 1 || updateInfo.animInfo.delay <= 0 || (i10 = animStats.prepareCount) <= 0) {
            return;
        }
        animStats.prepareCount = i10 - 1;
        animStats2.prepareCount--;
    }

    private AnimState getState(AnimState animState) {
        if (animState == null || !animState.needDuplicate) {
            return animState;
        }
        AnimState animState2 = new AnimState();
        animState2.set(animState);
        return animState2;
    }

    private void initValueForColorProperty() {
        if (this.from == null) {
            return;
        }
        Iterator<Object> it = this.to.keySet().iterator();
        while (it.hasNext()) {
            FloatProperty tempProperty = this.to.getTempProperty(it.next());
            if ((tempProperty instanceof ColorProperty) && !AnimValueUtils.isValid(AnimValueUtils.getValueOfTarget(this.target, tempProperty, Double.MAX_VALUE))) {
                double d = this.from.get(this.target, tempProperty);
                if (AnimValueUtils.isValid(d)) {
                    this.target.setIntValue((ColorProperty) tempProperty, (int) d);
                }
            }
        }
    }

    public static void processInitValue(IAnimTarget iAnimTarget, AnimState animState, FloatProperty floatProperty, UpdateInfo updateInfo, boolean z4, boolean z7) {
        double init = animState.getInit(iAnimTarget, floatProperty);
        if (z7) {
            LogUtils.debug(" |---- processInitValue initValue=" + init + " property.name=" + floatProperty.getName() + " isCurValueValid=" + z4, new Object[0]);
        }
        if (AnimValueUtils.isValid(init)) {
            if (!z4) {
                updateInfo.animInfo.startValue = init;
                if (z7) {
                    LogUtils.debug(" |---- processInitValue set startValue with init op=" + ((int) updateInfo.animInfo.op) + " start-v=init-v=" + init + " value=" + updateInfo.animInfo.value, new Object[0]);
                    return;
                }
                return;
            }
            if (z7) {
                LogUtils.debug(" |---- processInitValue target.isIdle()=" + iAnimTarget.isIdle() + " target.isAnimRunning()=" + iAnimTarget.isAnimRunning(new FloatProperty[0]) + " target.isValidFlag()=" + iAnimTarget.isValidFlag(), new Object[0]);
            }
            if (iAnimTarget.animManager.isRunningAnimStateContainsProperty(updateInfo.property)) {
                return;
            }
            AnimInfo animInfo = updateInfo.animInfo;
            animInfo.setToValue = Double.MAX_VALUE;
            animInfo.startValue = init;
            animInfo.value = init;
            if (floatProperty instanceof IntValueProperty) {
                iAnimTarget.setValue(floatProperty, (int) init);
            } else {
                iAnimTarget.setValue(floatProperty, (float) init);
            }
            if (z7) {
                LogUtils.debug(" |---- processInitValue force set startValue / value with init when this property is not running, op=" + ((int) updateInfo.animInfo.op) + " start-v=init-v=" + init + " value=" + updateInfo.animInfo.value, new Object[0]);
            }
        }
    }

    public static void setupAllInfoToTarget(TransitionInfo transitionInfo) {
        IAnimTarget iAnimTarget = transitionInfo.target;
        do {
            iAnimTarget.animManager.setupTransition(transitionInfo);
            transitionInfo = transitionInfo.remove();
        } while (transitionInfo != null);
    }

    public static void tickOnFrame(TransitionInfo transitionInfo, long j10) {
        if (transitionInfo.frameCount != 0 || transitionInfo.config.startImmediately) {
            transitionInfo.currentTime += j10;
        }
        transitionInfo.frameCount++;
    }

    public boolean containsProperty(FloatProperty floatProperty) {
        return this.to.contains(floatProperty);
    }

    public boolean containsPropertyInUpdateList(FloatProperty floatProperty) {
        return this.updateMap.containsKey(floatProperty.getName());
    }

    public int getAnimCount() {
        return this.state >= 1 ? this.updateMap.size() : this.to.keySet().size();
    }

    @Override // miuix.animation.internal.DesignReview
    public String getDesignInfo() {
        StringBuilder sb2 = new StringBuilder("{");
        if (this.from != null) {
            sb2.append("\"fromState\": ");
            sb2.append(this.from.getDesignInfo());
            sb2.append(", ");
        }
        sb2.append("\"toState\": ");
        sb2.append(this.to.getDesignInfo());
        sb2.append(", \"config\": ");
        sb2.append(this.config.getDesignInfo());
        sb2.append('}');
        return sb2.toString();
    }

    public AnimStats getInfoAnimStats() {
        this.mInfoAnimStats.clear();
        Iterator<AnimTask> it = this.animTasks.iterator();
        while (it.hasNext()) {
            AnimStats.add(this.mInfoAnimStats, it.next().animStats);
        }
        return this.mInfoAnimStats;
    }

    public boolean hasUpdateInfo() {
        List<UpdateInfo> list = this.updateList;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public boolean initUpdateList(IUpdateInfoCreator iUpdateInfoCreator) {
        boolean z4;
        double d;
        String str;
        boolean z7;
        AnimState animState;
        byte b;
        Integer num;
        String str2;
        String str3;
        Iterator<Object> it;
        String str4;
        IUpdateInfoCreator iUpdateInfoCreator2 = iUpdateInfoCreator;
        long jNanoTime = System.nanoTime();
        this.startTime = jNanoTime;
        this.currentTime = jNanoTime;
        boolean z10 = false;
        this.frameCount = 0;
        AnimState animState2 = this.from;
        AnimState animState3 = this.to;
        boolean zIsLogMainEnabled = LogUtils.isLogMainEnabled();
        if (zIsLogMainEnabled) {
            LogUtils.debug("----- initUpdateList, id=" + this.f24401id + ", key=" + this.key + "@" + this.key.hashCode() + ", start-t=" + this.startTime + ",\nf=" + animState2 + ",\nt=" + animState3 + ",\ntarget=" + this.target + ",\nconfig=" + this.config, new Object[0]);
        }
        ArrayList arrayList = new ArrayList();
        this.updateMap.clear();
        Iterator<Object> it2 = animState3.keySet().iterator();
        while (it2.hasNext()) {
            FloatProperty property = animState3.getProperty(this.target, it2.next());
            UpdateInfo updateInfo = iUpdateInfoCreator2.getUpdateInfo(property);
            boolean zHasFlags = CommonUtils.hasFlags(animState3.getConfigFlags(property), 8L);
            if (PredictTask.sCreator == iUpdateInfoCreator2 || ((num = updateInfo.preparedTransitionId) != null && num.intValue() == this.f24401id)) {
                Iterator<Object> it3 = it2;
                boolean zHandleSetToValue = AnimValueUtils.handleSetToValue(updateInfo);
                if (zIsLogMainEnabled) {
                    z4 = zHandleSetToValue;
                    LogUtils.debug(" |---- start get", "update name=" + updateInfo.property.getName(), "id=" + updateInfo.hashCode(), O.b("needInit=", zHasFlags), O.b("hasSetTo=", zHandleSetToValue), " " + updateInfo);
                } else {
                    z4 = zHandleSetToValue;
                }
                arrayList.add(updateInfo);
                this.updateMap.put(property.getName(), updateInfo);
                if (updateInfo.animInfo.op == 5) {
                    updateInfo.animInfo.reuse();
                    if (zIsLogMainEnabled) {
                        LogUtils.debug(" |---- reset", "update name=" + updateInfo.property.getName(), "id=" + updateInfo.hashCode(), " " + updateInfo);
                    }
                }
                updateInfo.animInfo.targetValue = animState3.get(this.target, property);
                if (animState2 != null) {
                    updateInfo.animInfo.startValue = animState2.get(this.target, property);
                    str = " ";
                    z7 = z4;
                    animState = animState2;
                    b = 5;
                } else {
                    double d10 = updateInfo.animInfo.startValue;
                    double valueOfTarget = AnimValueUtils.getValueOfTarget(this.target, property, d10);
                    boolean zIsValid = AnimValueUtils.isValid(valueOfTarget);
                    if (zIsValid) {
                        updateInfo.animInfo.startValue = valueOfTarget;
                    }
                    if (zHasFlags) {
                        d = valueOfTarget;
                        str = " ";
                        z7 = z4;
                        animState = animState2;
                        b = 5;
                        processInitValue(this.target, animState3, property, updateInfo, zIsValid, zIsLogMainEnabled);
                    } else {
                        d = valueOfTarget;
                        str = " ";
                        z7 = z4;
                        animState = animState2;
                        b = 5;
                    }
                    if (zIsLogMainEnabled) {
                        LogUtils.debug(" |---- f is null op=" + ((int) updateInfo.animInfo.op) + " start-v=" + d10 + " value=" + d, new Object[0]);
                    }
                }
                if (updateInfo.animInfo.op == b) {
                    AnimInfo animInfo = updateInfo.animInfo;
                    animInfo.value = animInfo.startValue;
                    if (zIsLogMainEnabled) {
                        LogUtils.debug(" |---- after reset value <= start-v=" + updateInfo.animInfo.startValue + str + updateInfo, new Object[0]);
                    }
                }
                updateInfo.preparedTransitionId = null;
                if (zIsLogMainEnabled) {
                    StringBuilder sbH = P.h(" |---- finish get ", ", op=", z7);
                    sbH.append((int) updateInfo.animInfo.op);
                    z10 = false;
                    LogUtils.debug(sbH.toString(), new Object[0]);
                } else {
                    z10 = false;
                }
                iUpdateInfoCreator2 = iUpdateInfoCreator;
                it2 = it3;
                animState2 = animState;
            } else {
                if (!zHasFlags || updateInfo.preparedTransitionId == null) {
                    str2 = "update name=";
                    str3 = "needInit=";
                    it = it2;
                    str4 = "id=";
                } else {
                    str2 = "update name=";
                    it = it2;
                    str4 = "id=";
                    str3 = "needInit=";
                    processInitValue(this.target, animState3, property, updateInfo, AnimValueUtils.isValid(AnimValueUtils.getValueOfTarget(this.target, property, updateInfo.animInfo.startValue)), zIsLogMainEnabled);
                }
                if (zIsLogMainEnabled) {
                    LogUtils.debug(" |---- init stop ", str2 + updateInfo.property.getName(), str4 + updateInfo.hashCode(), O.b(str3, zHasFlags), "preparedTransitionId=" + updateInfo.preparedTransitionId, " continue");
                }
                iUpdateInfoCreator2 = iUpdateInfoCreator;
                it2 = it;
                z10 = false;
            }
        }
        if (arrayList.isEmpty()) {
            return z10;
        }
        refreshTasks(arrayList, true);
        return true;
    }

    public void refreshTasks(List<UpdateInfo> list, boolean z4) {
        boolean zIsLogMainEnabled = LogUtils.isLogMainEnabled();
        this.updateList = list;
        int size = list.size();
        int iMax = Math.max(1, size / 100);
        int iCeil = (int) Math.ceil(size / iMax);
        if (this.animTasks.size() < iMax) {
            for (int size2 = this.animTasks.size(); size2 < iMax; size2++) {
                this.animTasks.add(new AnimTask());
            }
        } else {
            List<AnimTask> list2 = this.animTasks;
            list2.subList(iMax, list2.size()).clear();
        }
        int i10 = 0;
        for (AnimTask animTask : this.animTasks) {
            animTask.info = this;
            int i11 = i10 + iCeil > size ? size - i10 : iCeil;
            int i12 = 0;
            if (this.config.getFocusPropertyCount() > 0) {
                for (int i13 = i10; i13 < i10 + i11; i13++) {
                    if (this.config.isFocusPropertyForComplete(this.updateList.get(i13).property)) {
                        i12++;
                    }
                }
            }
            if (zIsLogMainEnabled) {
                StringBuilder sbB = C0589l2.b(i10, i11, " |---- refreshTasks startPos=", " amount=", " config.focusCount=");
                sbB.append(this.config.getFocusPropertyCount());
                sbB.append(" focusCount=");
                sbB.append(i12);
                LogUtils.debug(sbB.toString(), new Object[0]);
            }
            animTask.setup(i10, i11, i12);
            if (z4) {
                animTask.animStats.prepareCount = i11;
            } else {
                animTask.updateAnimStats();
            }
            i10 += i11;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("TransInfo{id=");
        sb2.append(this.f24401id);
        sb2.append(", key=");
        sb2.append(this.key);
        sb2.append("@");
        sb2.append(this.key.hashCode());
        sb2.append(", state=");
        sb2.append((int) this.state);
        sb2.append(", propSize=");
        sb2.append(this.to.keySet().size());
        sb2.append(", delay=");
        sb2.append(this.config.delay);
        sb2.append(", start-t=");
        sb2.append(this.startTime);
        sb2.append(", target=");
        IAnimTarget iAnimTarget = this.target;
        boolean z4 = iAnimTarget instanceof ValueTarget;
        Object targetObject = iAnimTarget;
        if (z4) {
            targetObject = iAnimTarget.getTargetObject();
        }
        sb2.append(targetObject);
        sb2.append(", next=");
        sb2.append(this.next);
        sb2.append('}');
        return sb2.toString();
    }
}
