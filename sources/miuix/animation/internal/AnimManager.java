package miuix.animation.internal;

import A.C0542c0;
import A.N;
import A.P;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import miuix.animation.IAnimTarget;
import miuix.animation.base.AnimConfigLink;
import miuix.animation.controller.AnimState;
import miuix.animation.internal.TransitionInfo;
import miuix.animation.listener.ListenerNotifier;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.FloatProperty;
import miuix.animation.property.IIntValueProperty;
import miuix.animation.utils.CommonUtils;
import miuix.animation.utils.LogUtils;

/* JADX INFO: loaded from: classes6.dex */
public class AnimManager implements TransitionInfo.IUpdateInfoCreator {
    IAnimTarget mTarget;
    private List<UpdateInfo> mUpdateInfoDiff;
    final ConcurrentHashMap<Integer, Object> mPrepareInfo = new ConcurrentHashMap<>();
    final ConcurrentHashMap<Object, TransitionInfo> mRunningInfo = new ConcurrentHashMap<>();
    final ConcurrentHashMap<FloatProperty, UpdateInfo> mUpdateMap = new ConcurrentHashMap<>();
    final ConcurrentLinkedQueue<TransitionInfo> mWaitState = new ConcurrentLinkedQueue<>();
    final Map<Integer, TransitionInfo> mTempTransMap = new ConcurrentHashMap();
    final Map<Integer, TransitionInfo> mTempTransForUpdateMap = new ConcurrentHashMap();
    public ConcurrentHashMap<Long, TargetHandler> mObserverHandlerMap = new ConcurrentHashMap<>();
    private int mRunningAnimCount = 0;

    private void clearRunningInfo() {
        for (TransitionInfo transitionInfo : this.mRunningInfo.values()) {
            this.mTempTransMap.remove(Integer.valueOf(transitionInfo.f24401id));
            this.mTempTransForUpdateMap.remove(Integer.valueOf(transitionInfo.f24401id));
        }
        this.mRunningInfo.clear();
        this.mRunningAnimCount = 0;
    }

    private boolean containProperties(TransitionInfo transitionInfo, FloatProperty... floatPropertyArr) {
        for (FloatProperty floatProperty : floatPropertyArr) {
            if (transitionInfo.containsPropertyInUpdateList(floatProperty)) {
                return true;
            }
        }
        return false;
    }

    private boolean containPropertyInAnimState(TransitionInfo transitionInfo, FloatProperty floatProperty) {
        return transitionInfo.to.contains(floatProperty);
    }

    private static void doNotifyUpdate(IAnimTarget iAnimTarget, Object obj, Object obj2, List<UpdateInfo> list, Set<TransitionListener> set) {
        iAnimTarget.getNotifier().notifyUpdate(obj, obj2, list, set);
    }

    private boolean pendState(TransitionInfo transitionInfo) {
        if (!CommonUtils.hasFlags(transitionInfo.to.flags, 1L)) {
            return false;
        }
        this.mWaitState.add(transitionInfo);
        return true;
    }

    private int removeSameAnim(TransitionInfo transitionInfo) {
        int size = 0;
        for (TransitionInfo transitionInfo2 : this.mRunningInfo.values()) {
            if (transitionInfo2 != transitionInfo) {
                ArrayList<UpdateInfo> arrayList = new ArrayList(transitionInfo2.updateList);
                if (this.mUpdateInfoDiff == null) {
                    this.mUpdateInfoDiff = new ArrayList();
                }
                transitionInfo2.updateMap.clear();
                for (UpdateInfo updateInfo : arrayList) {
                    if (!transitionInfo.containsPropertyInUpdateList(updateInfo.property)) {
                        this.mUpdateInfoDiff.add(updateInfo);
                        transitionInfo2.updateMap.put(updateInfo.property.getName(), updateInfo);
                    }
                }
                if (this.mUpdateInfoDiff.isEmpty()) {
                    if (transitionInfo2.f24401id != transitionInfo.f24401id) {
                        if (LogUtils.isLogMainEnabled()) {
                            LogUtils.debug("----- notifyEndOrCancel-REPLACE in removeSameAnim, " + transitionInfo2, new Object[0]);
                        }
                        notifyTransitionEndOrCancel(transitionInfo2, 5, 4);
                    }
                } else if (this.mUpdateInfoDiff.size() != arrayList.size()) {
                    transitionInfo2.refreshTasks(this.mUpdateInfoDiff, false);
                    size = this.mUpdateInfoDiff.size() - arrayList.size();
                    this.mUpdateInfoDiff = null;
                } else {
                    this.mUpdateInfoDiff.clear();
                }
            }
        }
        return size;
    }

    public void addToTransitionInfoList(List<TransitionInfo> list) {
        if (LogUtils.isLogMoreEnable()) {
            LogUtils.debug("++++ addToTransitionInfoList before add", "list.size=" + list.size(), "target=" + this.mTarget);
        }
        for (TransitionInfo transitionInfo : this.mRunningInfo.values()) {
            if (transitionInfo.hasUpdateInfo()) {
                list.add(transitionInfo);
            }
        }
        if (LogUtils.isLogMoreEnable()) {
            LogUtils.debug("++++ addToTransitionInfoList after add", "list.size=" + list.size(), "target=" + this.mTarget);
        }
    }

    public void cancel() {
        this.mWaitState.clear();
        Iterator<Object> it = this.mPrepareInfo.values().iterator();
        while (it.hasNext()) {
            cancelPrepareTransition((TransitionInfo) it.next());
        }
        Iterator<TransitionInfo> it2 = this.mRunningInfo.values().iterator();
        while (it2.hasNext()) {
            notifyTransitionEndOrCancel(it2.next(), 2, 4);
        }
    }

    public void cancelPrepareTransition(TransitionInfo transitionInfo) {
        this.mPrepareInfo.remove(Integer.valueOf(transitionInfo.f24401id));
        if (!transitionInfo.hasSendNotifyStart) {
            notifyTransitionBegin(transitionInfo, transitionInfo.updateList, false);
        }
        AnimState animState = transitionInfo.to;
        Iterator<Object> it = animState.keySet().iterator();
        while (it.hasNext()) {
            getUpdateInfo(animState.getProperty(this.mTarget, it.next())).preparedTransitionId = null;
            transitionInfo.state = (byte) 3;
            transitionInfo.hasSendNotifyStart = false;
            transitionInfo.hasOnStart = false;
        }
        notifyTransitionEndOrCancel(transitionInfo, 2, 4);
    }

    public void clear() {
        if (LogUtils.isLogMainEnabled()) {
            LogUtils.debug("- AnimManager.clear() " + this.mTarget + LogUtils.getStackTrace(5), new Object[0]);
        }
        this.mUpdateMap.clear();
        clearRunningInfo();
        this.mWaitState.clear();
        this.mPrepareInfo.clear();
        this.mTempTransMap.clear();
        this.mTempTransForUpdateMap.clear();
        this.mObserverHandlerMap.clear();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: miuix.animation.property.FloatProperty */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void endPrepareTransition(TransitionInfo transitionInfo) {
        transitionInfo.initUpdateList(this);
        this.mPrepareInfo.remove(Integer.valueOf(transitionInfo.f24401id));
        if (!transitionInfo.hasSendNotifyStart) {
            notifyTransitionBegin(transitionInfo, transitionInfo.updateList, false);
        }
        AnimState animState = transitionInfo.to;
        transitionInfo.updateListForNotify.clear();
        Iterator<Object> it = animState.keySet().iterator();
        while (it.hasNext()) {
            FloatProperty property = animState.getProperty(this.mTarget, it.next());
            UpdateInfo updateInfo = getUpdateInfo(property);
            double d = animState.get(this.mTarget, property);
            if (property instanceof IIntValueProperty) {
                this.mTarget.setIntValue((IIntValueProperty) property, (int) d);
            } else {
                this.mTarget.setValue(property, (float) d);
            }
            transitionInfo.updateListForNotify.add(updateInfo);
            updateInfo.preparedTransitionId = null;
            transitionInfo.state = (byte) 4;
            transitionInfo.hasSendNotifyStart = false;
            transitionInfo.hasOnStart = false;
        }
        notifyTransitionUpdate(transitionInfo, transitionInfo.updateListForNotify);
        transitionInfo.updateListForNotify.clear();
        notifyTransitionEndOrCancel(transitionInfo, 2, 3);
    }

    public TransitionInfo getPrepareTransInfoByToState(AnimState animState) {
        boolean zIsLogMoreEnable = LogUtils.isLogMoreEnable();
        Iterator<Object> it = this.mPrepareInfo.values().iterator();
        while (it.hasNext()) {
            TransitionInfo transitionInfo = (TransitionInfo) it.next();
            if (transitionInfo.to == animState) {
                if (zIsLogMoreEnable) {
                    LogUtils.debug("getPrepareTransInfoByToState info.to == toState: " + animState, new Object[0]);
                }
                return transitionInfo;
            }
            if (animState.needDuplicate && transitionInfo.to.getTag().equals(animState.getTag())) {
                if (zIsLogMoreEnable) {
                    LogUtils.debug("getPrepareTransInfoByToState info.to != toState: " + transitionInfo.to, new Object[0]);
                }
                return transitionInfo;
            }
        }
        return null;
    }

    @Nullable
    public TransitionInfo getRunningTransInfoByToState(AnimState animState) {
        boolean zIsLogMoreEnable = LogUtils.isLogMoreEnable();
        for (TransitionInfo transitionInfo : this.mRunningInfo.values()) {
            if (transitionInfo.to == animState) {
                if (zIsLogMoreEnable) {
                    LogUtils.debug("getRunningTransInfoByToState info.to == toState: " + animState, new Object[0]);
                }
                return transitionInfo;
            }
            if (animState.needDuplicate && transitionInfo.to.getTag().equals(animState.getTag())) {
                if (zIsLogMoreEnable) {
                    LogUtils.debug("getRunningTransInfoByToState info.to != toState: " + transitionInfo.to, new Object[0]);
                }
                return transitionInfo;
            }
        }
        return null;
    }

    public int getRunningTransitionCount() {
        return this.mRunningInfo.size();
    }

    public int getTotalAnimCount() {
        return this.mRunningAnimCount;
    }

    @Override // miuix.animation.internal.TransitionInfo.IUpdateInfoCreator
    @NonNull
    public synchronized UpdateInfo getUpdateInfo(FloatProperty floatProperty) {
        UpdateInfo updateInfo;
        updateInfo = this.mUpdateMap.get(floatProperty);
        if (updateInfo == null) {
            updateInfo = new UpdateInfo(floatProperty);
            UpdateInfo updateInfoPutIfAbsent = this.mUpdateMap.putIfAbsent(floatProperty, updateInfo);
            if (updateInfoPutIfAbsent != null) {
                updateInfo = updateInfoPutIfAbsent;
            }
        }
        return updateInfo;
    }

    public double getVelocity(FloatProperty floatProperty) {
        return getUpdateInfo(floatProperty).velocity;
    }

    public boolean hasAnimSetup() {
        return !this.mPrepareInfo.isEmpty();
    }

    public boolean isAnimRunning(FloatProperty... floatPropertyArr) {
        if (CommonUtils.isArrayEmpty(floatPropertyArr) && (!this.mRunningInfo.isEmpty() || !this.mWaitState.isEmpty())) {
            return true;
        }
        Iterator<TransitionInfo> it = this.mRunningInfo.values().iterator();
        while (it.hasNext()) {
            if (containProperties(it.next(), floatPropertyArr)) {
                return true;
            }
        }
        return false;
    }

    public boolean isRunningAnimStateContainsProperty(FloatProperty floatProperty) {
        if (floatProperty == null) {
            return false;
        }
        Iterator<TransitionInfo> it = this.mRunningInfo.values().iterator();
        while (it.hasNext()) {
            if (containPropertyInAnimState(it.next(), floatProperty)) {
                return true;
            }
        }
        return false;
    }

    public void notifyRemoveWait() {
        if (LogUtils.isLogMoreEnable()) {
            LogUtils.debug("- notifyRemoveWait target:" + this.mTarget + LogUtils.getStackTrace(5), new Object[0]);
        }
        TargetHandler handler = this.mTarget.getHandler();
        if (handler == null || handler.isInTargetThread()) {
            onRemoveWait();
        } else {
            handler.sendEmptyMessage(3);
        }
    }

    public void notifyReplaceTargetListeners(TransitionInfo transitionInfo) {
        TargetHandler handler = this.mTarget.getHandler();
        if (handler == null || handler.isInTargetThread()) {
            onReplaceListeners(transitionInfo);
        } else {
            this.mTempTransMap.put(Integer.valueOf(transitionInfo.f24401id), transitionInfo);
            handler.obtainMessage(4, transitionInfo.f24401id, 0).sendToTarget();
        }
    }

    public void notifyTransitionBegin(TransitionInfo transitionInfo, @Nullable List<UpdateInfo> list, boolean z4) {
        TargetHandler handler = this.mTarget.getHandler();
        transitionInfo.hasSendNotifyStart = true;
        transitionInfo.state = (byte) 2;
        if (transitionInfo.config.getObserverLooper() != null) {
            ArrayList arrayList = list == null ? null : new ArrayList(list);
            TargetHandler targetHandler = this.mObserverHandlerMap.get(Long.valueOf(transitionInfo.config.getObserverLooper().getThread().getId()));
            if (targetHandler != null) {
                this.mTempTransMap.put(Integer.valueOf(transitionInfo.f24401id), transitionInfo);
                targetHandler.obtainMessage(0, transitionInfo.f24401id, z4 ? 1 : 0, arrayList).sendToTarget();
                return;
            }
        }
        if (handler == null || handler.isInTargetThread()) {
            onStart(transitionInfo, list, z4);
            return;
        }
        Object arrayList2 = list != null ? new ArrayList(list) : null;
        this.mTempTransMap.put(Integer.valueOf(transitionInfo.f24401id), transitionInfo);
        handler.obtainMessage(0, transitionInfo.f24401id, z4 ? 1 : 0, arrayList2).sendToTarget();
    }

    public void notifyTransitionEndOrCancel(final TransitionInfo transitionInfo, int i10, int i11) {
        TargetHandler targetHandler;
        TargetHandler handler = this.mTarget.getHandler();
        if (transitionInfo.state < 2) {
            if (LogUtils.isLogMainEnabled()) {
                LogUtils.debug(String.format("------ do notifyTransEndOrCancel before start, msg=%d, op=%d, info=%s", Integer.valueOf(i10), Integer.valueOf(i11), transitionInfo), new Object[0]);
            }
            removeRunningInfo(transitionInfo);
            this.mTarget.post(new Runnable() { // from class: miuix.animation.internal.AnimManager.1
                @Override // java.lang.Runnable
                public void run() {
                    if (LogUtils.isLogMoreEnable()) {
                        LogUtils.debug("------ do notifyTransEndOrCancel before start -> removeListeners info=" + transitionInfo, new Object[0]);
                    }
                    transitionInfo.hasSendNotifyStart = true;
                    ListenerNotifier notifier = AnimManager.this.mTarget.getNotifier();
                    Integer numValueOf = Integer.valueOf(transitionInfo.f24401id);
                    TransitionInfo transitionInfo2 = transitionInfo;
                    notifier.notifyBegin(numValueOf, transitionInfo2.tag, null, transitionInfo2.listenerSetForNotify);
                    ListenerNotifier notifier2 = AnimManager.this.mTarget.getNotifier();
                    Integer numValueOf2 = Integer.valueOf(transitionInfo.f24401id);
                    TransitionInfo transitionInfo3 = transitionInfo;
                    notifier2.notifyCancelAll(numValueOf2, transitionInfo3.tag, transitionInfo3.listenerSetForNotify);
                    AnimManager.this.mTarget.getNotifier().removeListeners(Integer.valueOf(transitionInfo.f24401id));
                }
            });
            return;
        }
        if (LogUtils.isLogMainEnabled()) {
            LogUtils.debug(String.format("------ do notifyTransEndOrCancel after start, msg=%d, op=%d, info=%s", Integer.valueOf(i10), Integer.valueOf(i11), transitionInfo), new Object[0]);
        }
        removeRunningInfo(transitionInfo);
        if (transitionInfo.config.getObserverLooper() != null && (targetHandler = this.mObserverHandlerMap.get(Long.valueOf(transitionInfo.config.getObserverLooper().getThread().getId()))) != null) {
            this.mTempTransMap.put(Integer.valueOf(transitionInfo.f24401id), transitionInfo);
            targetHandler.obtainMessage(i10, transitionInfo.f24401id, i11, transitionInfo).sendToTarget();
        } else if (handler != null && !handler.isInTargetThread()) {
            this.mTempTransMap.put(Integer.valueOf(transitionInfo.f24401id), transitionInfo);
            handler.obtainMessage(i10, transitionInfo.f24401id, i11, transitionInfo).sendToTarget();
        } else if (i10 == 5) {
            onReplaced(transitionInfo);
        } else {
            onEnd(transitionInfo, i11);
        }
    }

    public void notifyTransitionUpdate(TransitionInfo transitionInfo, @Nullable List<UpdateInfo> list) {
        TargetHandler handler = this.mTarget.getHandler();
        if (transitionInfo.config.getObserverLooper() != null) {
            ArrayList arrayList = list == null ? null : new ArrayList(list);
            TargetHandler targetHandler = this.mObserverHandlerMap.get(Long.valueOf(transitionInfo.config.getObserverLooper().getThread().getId()));
            if (targetHandler != null) {
                this.mTempTransForUpdateMap.put(Integer.valueOf(transitionInfo.f24401id), transitionInfo);
                targetHandler.obtainMessage(1, transitionInfo.f24401id, 0, arrayList).sendToTarget();
                return;
            }
        }
        if (handler == null || handler.isInTargetThread()) {
            onUpdate(transitionInfo, list);
            return;
        }
        ArrayList arrayList2 = list != null ? new ArrayList(list) : null;
        this.mTempTransForUpdateMap.put(Integer.valueOf(transitionInfo.f24401id), transitionInfo);
        handler.obtainMessage(1, transitionInfo.f24401id, 0, arrayList2).sendToTarget();
    }

    public void onEnd(final TransitionInfo transitionInfo, int i10) {
        boolean zIsLogMainEnabled = LogUtils.isLogMainEnabled();
        if (zIsLogMainEnabled) {
            StringBuilder sbI = N.i(">>> ", i10 == 4 ? "onCancel" : "onEnd", " info.id=");
            sbI.append(transitionInfo.f24401id);
            LogUtils.debug(sbI.toString(), "info.key=" + transitionInfo.key + "@" + transitionInfo.key.hashCode(), "info.startTime=" + transitionInfo.startTime);
        }
        if (zIsLogMainEnabled) {
            StringBuilder sbI2 = N.i(">>> ", i10 == 4 ? "onCancel" : "onEnd", " finish notify info.id=");
            sbI2.append(transitionInfo.f24401id);
            LogUtils.debug(sbI2.toString(), "info.key=" + transitionInfo.key + "@" + transitionInfo.key.hashCode());
        }
        if (i10 == 4) {
            transitionInfo.target.getNotifier().notifyCancelAll(Integer.valueOf(transitionInfo.f24401id), transitionInfo.tag, transitionInfo.listenerSetForNotify);
        } else {
            transitionInfo.target.getNotifier().notifyEndAll(Integer.valueOf(transitionInfo.f24401id), transitionInfo.tag, transitionInfo.listenerSetForNotify);
        }
        this.mTarget.post(new Runnable() { // from class: miuix.animation.internal.AnimManager.2
            @Override // java.lang.Runnable
            public void run() {
                AnimManager.this.mTarget.getNotifier().removeListeners(Integer.valueOf(transitionInfo.f24401id));
            }
        });
        transitionInfo.state = (byte) 4;
        transitionInfo.hasSendNotifyStart = false;
        transitionInfo.hasOnStart = false;
    }

    public void onRemoveWait() {
        if (LogUtils.isLogMainEnabled()) {
            LogUtils.debug(">>> onRemoveWaits", "mWaitState.size = " + this.mTarget.animManager.mWaitState.size());
        }
        this.mTarget.animManager.mWaitState.clear();
    }

    public void onReplaceListeners(TransitionInfo transitionInfo) {
        if (LogUtils.isLogMoreEnable()) {
            LogUtils.debug(">>> onReplaceListeners info.id=" + transitionInfo.f24401id + ", info.key=" + transitionInfo.key, new Object[0]);
        }
        this.mTarget.getNotifier().removeListeners(Integer.valueOf(transitionInfo.f24401id));
        this.mTarget.getNotifier().addListeners(Integer.valueOf(transitionInfo.f24401id), transitionInfo.config);
    }

    public void onReplaced(final TransitionInfo transitionInfo) {
        if (LogUtils.isLogMainEnabled()) {
            LogUtils.debug(">>> onReplaced info.id=" + transitionInfo.f24401id + ", info.key=" + transitionInfo.key + "@" + transitionInfo.key.hashCode() + ", info.startTime=" + transitionInfo.startTime, new Object[0]);
        }
        this.mTarget.getNotifier().notifyCancelAll(Integer.valueOf(transitionInfo.f24401id), transitionInfo.tag, transitionInfo.listenerSetForNotify);
        this.mTarget.post(new Runnable() { // from class: miuix.animation.internal.AnimManager.3
            @Override // java.lang.Runnable
            public void run() {
                AnimManager.this.mTarget.getNotifier().removeListeners(Integer.valueOf(transitionInfo.f24401id));
            }
        });
        transitionInfo.state = (byte) 3;
        transitionInfo.hasSendNotifyStart = false;
        transitionInfo.hasOnStart = false;
    }

    public void onStart(TransitionInfo transitionInfo, @Nullable List<UpdateInfo> list, boolean z4) {
        boolean zIsLogMainEnabled = LogUtils.isLogMainEnabled();
        if (transitionInfo.hasOnStart) {
            if (zIsLogMainEnabled) {
                LogUtils.debug(">>> onStart warning!! this transition has notified start: info.id=" + transitionInfo.f24401id + ", info.key=" + transitionInfo.key, new Object[0]);
                return;
            }
            return;
        }
        if (zIsLogMainEnabled) {
            LogUtils.debug(">>> onStart info.id=" + transitionInfo.f24401id + ", info.key=" + transitionInfo.key + ", info.startTime=" + transitionInfo.startTime + ", mRunningInfo.contains=" + transitionInfo.target.animManager.mRunningInfo.contains(transitionInfo) + ", target=" + this.mTarget, new Object[0]);
        }
        transitionInfo.hasOnStart = true;
        transitionInfo.updateListForNotify.clear();
        if (list == null && transitionInfo.updateList != null) {
            list = new ArrayList<>(transitionInfo.updateList);
        }
        this.mTarget.getNotifier().notifyBegin(Integer.valueOf(transitionInfo.f24401id), transitionInfo.tag, list, transitionInfo.listenerSetForNotify);
        if (z4) {
            onUpdate(transitionInfo, list);
        }
    }

    public void onUpdate(TransitionInfo transitionInfo, @Nullable List<UpdateInfo> list) {
        boolean zIsLogMainEnabled = LogUtils.isLogMainEnabled();
        if (zIsLogMainEnabled) {
            LogUtils.debug(">>> onUpdate info.id=" + transitionInfo.f24401id, "info.key=" + transitionInfo.key, "update.size=" + transitionInfo.updateList.size(), "target=" + this.mTarget);
        }
        if (list == null) {
            list = new ArrayList<>(transitionInfo.updateList);
            if (zIsLogMainEnabled) {
                LogUtils.debug(">>> onUpdate warning!! infoUpdateList is null!!info.id=" + transitionInfo.f24401id, new Object[0]);
            }
        }
        doNotifyUpdate(transitionInfo.target, Integer.valueOf(transitionInfo.f24401id), transitionInfo.tag, list, transitionInfo.listenerSetForNotify);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean prepareAnim(TransitionInfo transitionInfo) {
        return prepareAnim(transitionInfo, false);
    }

    public void removeRunningInfo(TransitionInfo transitionInfo) {
        this.mRunningInfo.remove(Integer.valueOf(transitionInfo.f24401id));
        this.mRunningAnimCount -= transitionInfo.getAnimCount();
        boolean zIsAnimRunning = isAnimRunning(new FloatProperty[0]);
        if (!zIsAnimRunning && !hasAnimSetup()) {
            this.mUpdateMap.clear();
        }
        if (LogUtils.isLogMoreEnable()) {
            StringBuilder sb2 = new StringBuilder("----- removeRunningInfo ,id=");
            sb2.append(transitionInfo.f24401id);
            sb2.append(" ,key=");
            sb2.append(transitionInfo.key);
            sb2.append(" ");
            sb2.append(transitionInfo.key.hashCode());
            sb2.append(" ,runningInfo.size=");
            sb2.append(this.mRunningInfo.size());
            sb2.append(" ,isAnimRunning=");
            sb2.append(zIsAnimRunning);
            sb2.append(" ,target=");
            sb2.append(this.mTarget);
            if (LogUtils.isLogDetailEnable()) {
                sb2.append('\n');
                if (this.mRunningInfo.size() > 0) {
                    for (TransitionInfo transitionInfo2 : this.mRunningInfo.values()) {
                        sb2.append(" |-- after remove resetRunInfo = ");
                        sb2.append(transitionInfo2);
                        sb2.append('\n');
                    }
                }
            }
            LogUtils.debug(sb2.toString(), new Object[0]);
        }
    }

    public void setTarget(IAnimTarget iAnimTarget) {
        this.mTarget = iAnimTarget;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean setTo(AnimState animState, @Nullable AnimConfigLink animConfigLink) {
        return setTo(animState, animConfigLink, false);
    }

    public synchronized void setVelocity(FloatProperty floatProperty, float f10) {
        getUpdateInfo(floatProperty).velocity = f10;
    }

    public void setupTransition(TransitionInfo transitionInfo) {
        boolean zIsLogMainEnabled = LogUtils.isLogMainEnabled();
        if (zIsLogMainEnabled) {
            StringBuilder sb2 = new StringBuilder("----- setupTransition ");
            sb2.append(transitionInfo);
            if (LogUtils.isLogDetailEnable()) {
                sb2.append(LogUtils.getStackTrace(7));
            }
            LogUtils.debug(sb2.toString(), new Object[0]);
        }
        byte b = transitionInfo.state;
        if (b >= 3) {
            if (zIsLogMainEnabled) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("----- setupTransition return because this transition has cancel or end before start: " + ((int) transitionInfo.state));
                sb3.append(transitionInfo.config.getObserverLooper());
                LogUtils.debug(sb3.toString(), new Object[0]);
                return;
            }
            return;
        }
        boolean z4 = b == 2;
        if (b < 1) {
            this.mPrepareInfo.remove(Integer.valueOf(transitionInfo.f24401id));
            if (transitionInfo.config.getObserverLooper() != null && !this.mObserverHandlerMap.containsKey(Long.valueOf(transitionInfo.config.getObserverLooper().getThread().getId()))) {
                this.mObserverHandlerMap.put(Long.valueOf(transitionInfo.config.getObserverLooper().getThread().getId()), new TargetHandler(transitionInfo.config.getObserverLooper(), this.mTarget));
                if (zIsLogMainEnabled) {
                    LogUtils.debug("----- setupTransition create TargetHandler for Looper " + transitionInfo.config.getObserverLooper(), new Object[0]);
                }
            }
        }
        if (!transitionInfo.initUpdateList(this)) {
            notifyTransitionEndOrCancel(transitionInfo, 2, 4);
            if (zIsLogMainEnabled) {
                LogUtils.debug(C0542c0.k(new StringBuilder("----- setupTransition info.id="), " has cancel after setup because all properties have handled setTo.", transitionInfo.f24401id), new Object[0]);
                return;
            }
            return;
        }
        this.mRunningInfo.put(Integer.valueOf(transitionInfo.f24401id), transitionInfo);
        int animCount = this.mRunningAnimCount + transitionInfo.getAnimCount();
        this.mRunningAnimCount = animCount;
        if (transitionInfo.state < 1) {
            transitionInfo.state = (byte) 1;
        }
        this.mRunningAnimCount = animCount + removeSameAnim(transitionInfo);
        if (transitionInfo.config.listeners.isEmpty() || !z4) {
            return;
        }
        notifyReplaceTargetListeners(transitionInfo);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public boolean prepareAnim(TransitionInfo transitionInfo, boolean z4) {
        if (LogUtils.isLogMoreEnable()) {
            StringBuilder sbH = P.h("++ AnimManager.prepareAnim isQueue ", " of ", z4);
            sbH.append(this.mTarget);
            LogUtils.debug(sbH.toString(), new Object[0]);
        }
        if (!z4 && pendState(transitionInfo)) {
            if (LogUtils.isLogMoreEnable()) {
                LogUtils.debug("++ AnimManager.startAnim, pendState info.id=" + transitionInfo.f24401id, new Object[0]);
            }
            return false;
        }
        this.mPrepareInfo.put(Integer.valueOf(transitionInfo.f24401id), transitionInfo);
        transitionInfo.state = (byte) 0;
        Iterator<Object> it = transitionInfo.to.keySet().iterator();
        while (it.hasNext()) {
            getUpdateInfo(transitionInfo.to.getProperty(this.mTarget, it.next())).preparedTransitionId = Integer.valueOf(transitionInfo.f24401id);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: miuix.animation.property.FloatProperty */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean setTo(AnimState animState, @Nullable AnimConfigLink animConfigLink, boolean z4) {
        boolean zIsLogMainEnabled = LogUtils.isLogMainEnabled();
        if (zIsLogMainEnabled) {
            LogUtils.debug("setTo start target=" + this.mTarget, "\nto=\t" + animState + "\nconfig=" + animConfigLink);
        }
        Iterator<Object> it = animState.keySet().iterator();
        while (it.hasNext()) {
            FloatProperty tempProperty = animState.getTempProperty(it.next());
            double d = animState.get(this.mTarget, tempProperty);
            UpdateInfo updateInfo = getUpdateInfo(tempProperty);
            if (zIsLogMainEnabled) {
                LogUtils.debug("setTo setToValue=" + d + " " + tempProperty, new Object[0]);
            }
            AnimInfo animInfo = updateInfo.animInfo;
            animInfo.startValue = d;
            animInfo.setToValue = d;
            updateInfo.preparedTransitionId = null;
            if (tempProperty instanceof IIntValueProperty) {
                this.mTarget.doSetIntValue((IIntValueProperty) tempProperty, (int) d);
            } else {
                if (updateInfo.useInt) {
                    LogUtils.debug("setTo Warning!! the property is not intValueProperty but useInt is true:" + tempProperty, new Object[0]);
                }
                this.mTarget.doSetValue(tempProperty, (float) d);
            }
            if (z4) {
                this.mTarget.setVelocity(tempProperty, 0.0d);
            } else {
                this.mTarget.trackVelocity(tempProperty, d);
            }
        }
        this.mTarget.setToNotify(animState, animConfigLink);
        if (!zIsLogMainEnabled) {
            return true;
        }
        LogUtils.debug("setTo done", new Object[0]);
        return true;
    }
}
