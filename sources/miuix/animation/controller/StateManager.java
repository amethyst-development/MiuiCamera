package miuix.animation.controller;

import android.util.ArrayMap;
import java.util.Map;
import miuix.animation.IAnimTarget;
import miuix.animation.base.AnimConfig;
import miuix.animation.base.AnimConfigLink;
import miuix.animation.base.AnimSpecialConfig;
import miuix.animation.listener.TransitionListener;
import miuix.animation.physics.FactorOperator;
import miuix.animation.property.FloatProperty;
import miuix.animation.utils.EaseManager;

/* JADX INFO: loaded from: classes6.dex */
class StateManager {
    static final String TAG_AUTO_SET_TO = "autoSetTo";
    static final String TAG_SET_TO = "defaultSetTo";
    static final String TAG_TO = "defaultTo";
    Object mCurTag;
    final Map<Object, AnimState> mStateMap = new ArrayMap();
    final AnimState mToState = new AnimState((Object) TAG_TO, true);
    final AnimState mSetToState = new AnimState((Object) TAG_SET_TO, true);
    final AnimState mAutoSetToState = new AnimState((Object) TAG_AUTO_SET_TO, true);
    StateHelper mStateHelper = new StateHelper();

    private AnimState getStateByArgs(Object obj, Object... objArr) {
        AnimState state;
        if (objArr.length > 0) {
            state = getState(objArr[0], false);
            if (state == null) {
                state = getStateByName(objArr);
            }
        } else {
            state = null;
        }
        return state == null ? getState(obj) : state;
    }

    private AnimState getStateByName(Object... objArr) {
        Object obj = objArr[0];
        Object obj2 = objArr.length > 1 ? objArr[1] : null;
        if ((obj instanceof String) && (obj2 instanceof String)) {
            return getState(obj, true);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void add(String str, float f10) {
        getCurrentState().add(str, f10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addInitProperty(FloatProperty floatProperty, int i10) {
        add(floatProperty, i10, 2L);
    }

    public void addListener(TransitionListener transitionListener) {
        getCurrentState().getConfig().addListeners(transitionListener);
    }

    public void addState(AnimState animState) {
        this.mStateMap.put(animState.getTag(), animState);
    }

    public void addTempConfig(AnimState animState, AnimConfigLink animConfigLink) {
        AnimState animState2 = this.mToState;
        if (animState != animState2) {
            animConfigLink.add(animState2.getConfig(), new boolean[0]);
        }
    }

    public void clear() {
        this.mStateMap.clear();
    }

    public void clearTempState(AnimState animState) {
        if (animState == this.mToState || animState == this.mSetToState) {
            animState.clear();
        }
    }

    public AnimState getCurrentState() {
        if (this.mCurTag == null) {
            this.mCurTag = this.mToState;
        }
        return getState(this.mCurTag);
    }

    public AnimState getSetToState(IAnimTarget iAnimTarget, AnimConfigLink animConfigLink, Object... objArr) {
        AnimState stateByArgs = getStateByArgs(this.mSetToState, objArr);
        setAnimState(iAnimTarget, stateByArgs, animConfigLink, false, objArr);
        return stateByArgs;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AnimState getState(Object obj) {
        return getState(obj, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AnimState getToState(IAnimTarget iAnimTarget, AnimConfigLink animConfigLink, Object... objArr) {
        return getToState(iAnimTarget, animConfigLink, false, objArr);
    }

    public boolean hasState(Object obj) {
        return this.mStateMap.containsKey(obj);
    }

    public void removeListener(TransitionListener transitionListener) {
        getCurrentState().getConfig().removeListeners(transitionListener);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setAnimState(IAnimTarget iAnimTarget, AnimState animState, AnimConfigLink animConfigLink, Object... objArr) {
        setAnimState(iAnimTarget, animState, animConfigLink, false, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setEase(EaseManager.EaseStyle easeStyle, FloatProperty... floatPropertyArr) {
        AnimConfig config = getCurrentState().getConfig();
        if (floatPropertyArr.length == 0) {
            config.setEase(easeStyle);
            return;
        }
        for (FloatProperty floatProperty : floatPropertyArr) {
            config.setSpecial(floatProperty, easeStyle, new float[0]);
        }
    }

    public void setStateFlags(Object obj, long j10) {
        getState(obj).flags = j10;
    }

    public void setTransitionFlags(Object obj, long j10, FloatProperty... floatPropertyArr) {
        AnimConfig config = getState(obj).getConfig();
        if (floatPropertyArr.length == 0) {
            config.flags = j10;
            return;
        }
        for (FloatProperty floatProperty : floatPropertyArr) {
            AnimSpecialConfig specialConfig = config.getSpecialConfig(floatProperty);
            if (specialConfig == null) {
                specialConfig = new AnimSpecialConfig();
                config.setSpecial(floatProperty, specialConfig);
            }
            specialConfig.flags = j10;
        }
    }

    public AnimState setup(Object obj) {
        AnimState animState;
        if (obj instanceof AnimState) {
            animState = (AnimState) obj;
        } else {
            AnimState animState2 = this.mStateMap.get(obj);
            if (animState2 == null) {
                animState2 = new AnimState(obj);
                addState(animState2);
            }
            animState = animState2;
        }
        this.mCurTag = animState;
        return animState;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private AnimState getState(Object obj, boolean z4) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof AnimState) {
            return (AnimState) obj;
        }
        AnimState animState = this.mStateMap.get(obj);
        if (animState != null || !z4) {
            return animState;
        }
        AnimState animState2 = new AnimState(obj);
        addState(animState2);
        return animState2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void add(String str, int i10) {
        getCurrentState().add(str, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void addInitProperty(FloatProperty floatProperty, float f10) {
        add(floatProperty, f10, 2L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public AnimState getToState(IAnimTarget iAnimTarget, AnimConfigLink animConfigLink, boolean z4, Object... objArr) {
        AnimState stateByArgs = getStateByArgs(getCurrentState(), objArr);
        setAnimState(iAnimTarget, stateByArgs, animConfigLink, z4, objArr);
        return stateByArgs;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setAnimState(IAnimTarget iAnimTarget, AnimState animState, AnimConfigLink animConfigLink, boolean z4, Object... objArr) {
        this.mStateHelper.parse(iAnimTarget, animState, animConfigLink, z4, objArr);
    }

    public void add(String str, float f10, long j10) {
        AnimState currentState = getCurrentState();
        currentState.setConfigFlag(str, j10);
        currentState.add(str, f10);
    }

    public void addInitProperty(String str, int i10) {
        add(str, i10, 2L);
    }

    public void addInitProperty(String str, float f10) {
        add(str, f10, 2L);
    }

    public void add(String str, int i10, long j10) {
        AnimState currentState = getCurrentState();
        currentState.setConfigFlag(str, j10);
        currentState.add(str, i10);
    }

    public void setEase(int i10, FactorOperator... factorOperatorArr) {
        getCurrentState().getConfig().setEase(EaseManager.getStyle(i10, factorOperatorArr));
    }

    public void setEase(int i10, float... fArr) {
        getCurrentState().getConfig().setEase(i10, fArr);
    }

    public void add(FloatProperty floatProperty, int i10) {
        getCurrentState().add(floatProperty, i10);
    }

    public void setEase(FloatProperty floatProperty, int i10, float... fArr) {
        getCurrentState().getConfig().setSpecial(floatProperty, i10, fArr);
    }

    public void add(FloatProperty floatProperty, float f10) {
        getCurrentState().add(floatProperty, f10);
    }

    public void add(FloatProperty floatProperty, int i10, long j10) {
        AnimState currentState = getCurrentState();
        currentState.setConfigFlag(floatProperty, j10);
        currentState.add(floatProperty, i10);
    }

    public void add(FloatProperty floatProperty, float f10, long j10) {
        AnimState currentState = getCurrentState();
        currentState.setConfigFlag(floatProperty, j10);
        currentState.add(floatProperty, f10);
    }
}
