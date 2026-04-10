package miuix.animation.base;

import A.N;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import miuix.animation.FolmeEase;
import miuix.animation.internal.DesignReview;
import miuix.animation.listener.TransitionListener;
import miuix.animation.property.FloatProperty;
import miuix.animation.utils.CommonUtils;
import miuix.animation.utils.EaseManager;
import miuix.animation.utils.LogUtils;

/* JADX INFO: loaded from: classes6.dex */
public class AnimConfig implements DesignReview {
    public static final long FLAG_AUTO_INIT = 8;
    public static final long FLAG_DELTA = 1;
    public static final long FLAG_INIT = 2;
    public static final long FLAG_INT = 4;
    public static final int TINT_ALPHA = 0;
    public static final int TINT_AUTO = -1;
    public static final int TINT_OPAQUE = 1;
    public static final int TINT_REGION_USER_DEFINED = 3;
    public static final EaseManager.EaseStyle sDefEase = FolmeEase.spring(0.95f, 0.35f);
    public long delay;
    public EaseManager.EaseStyle ease;
    public long flags;
    public float fromSpeed;
    public final HashSet<TransitionListener> listeners;

    @Nullable
    private Set<String> mFocusPropertyNames;
    private Looper mObserverLooper;
    private final Map<String, AnimSpecialConfig> mSpecialNameMap;

    @Deprecated
    public long minDuration;
    public boolean startImmediately;
    public Object tag;
    public int tintMode;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AnimConfig() {
        this(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addFocusPropertyForComplete(String... strArr) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        if (this.mFocusPropertyNames == null) {
            this.mFocusPropertyNames = new HashSet();
        }
        this.mFocusPropertyNames.addAll(Arrays.asList(strArr));
    }

    public AnimConfig addListeners(TransitionListener... transitionListenerArr) {
        Collections.addAll(this.listeners, transitionListenerArr);
        return this;
    }

    public void addSpecialConfigs(AnimConfig animConfig) {
        Map<String, AnimSpecialConfig> map = animConfig.mSpecialNameMap;
        if (map != null) {
            this.mSpecialNameMap.putAll(map);
        }
    }

    public void clear() {
        this.delay = 0L;
        this.ease = null;
        this.listeners.clear();
        this.tag = null;
        this.flags = 0L;
        this.fromSpeed = Float.MAX_VALUE;
        this.startImmediately = true;
        this.minDuration = 0L;
        this.tintMode = -1;
        this.mFocusPropertyNames = null;
        Map<String, AnimSpecialConfig> map = this.mSpecialNameMap;
        if (map != null) {
            map.clear();
        }
    }

    public void clearFocusPropertyForComplete() {
        this.mFocusPropertyNames = null;
    }

    public void copy(AnimConfig animConfig) {
        if (animConfig == null || animConfig == this) {
            return;
        }
        this.delay = animConfig.delay;
        this.ease = animConfig.ease;
        this.listeners.addAll(animConfig.listeners);
        this.tag = animConfig.tag;
        this.flags = animConfig.flags;
        this.fromSpeed = animConfig.fromSpeed;
        this.startImmediately = animConfig.startImmediately;
        this.minDuration = animConfig.minDuration;
        this.tintMode = animConfig.tintMode;
        addFocusPropertyForComplete(animConfig);
        Map<String, AnimSpecialConfig> map = this.mSpecialNameMap;
        if (map != null) {
            map.clear();
            this.mSpecialNameMap.putAll(animConfig.mSpecialNameMap);
        }
    }

    public AnimConfig enableStartImmediately(boolean z4) {
        this.startImmediately = z4;
        return this;
    }

    @Override // miuix.animation.internal.DesignReview
    public String getDesignInfo() {
        StringBuilder sb2 = new StringBuilder("{\"ease\": ");
        EaseManager.EaseStyle easeStyle = this.ease;
        ArrayList arrayList = null;
        sb2.append(easeStyle != null ? easeStyle.getDesignInfo() : null);
        if (this.delay > 0) {
            sb2.append(", \"delay\": ");
            sb2.append(this.delay);
        }
        if (!this.mSpecialNameMap.isEmpty()) {
            for (String str : this.mSpecialNameMap.keySet()) {
                if (arrayList == null) {
                    arrayList = new ArrayList(this.mSpecialNameMap.size());
                }
                AnimSpecialConfig animSpecialConfig = this.mSpecialNameMap.get(str);
                if (animSpecialConfig != null && animSpecialConfig.ease != null) {
                    StringBuilder sbI = N.i("\"", str, "\":");
                    sbI.append(animSpecialConfig.getDesignInfo());
                    arrayList.add(sbI.toString());
                }
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            sb2.append(", \"special\": {");
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                sb2.append((String) arrayList.get(i10));
                if (i10 == arrayList.size() - 1) {
                    break;
                }
                sb2.append(", ");
            }
            sb2.append("}");
        }
        sb2.append("}");
        return sb2.toString();
    }

    public int getFocusPropertyCount() {
        Set<String> set = this.mFocusPropertyNames;
        if (set == null) {
            return 0;
        }
        return set.size();
    }

    public Looper getObserverLooper() {
        return this.mObserverLooper;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AnimSpecialConfig getSpecialConfig(FloatProperty floatProperty) {
        return queryAndCreateSpecial(floatProperty, false);
    }

    public Set<String> getSpecialSet() {
        return this.mSpecialNameMap.keySet();
    }

    public boolean isFocusPropertyForComplete(@NonNull FloatProperty floatProperty) {
        Set<String> set = this.mFocusPropertyNames;
        if (set == null) {
            return false;
        }
        return set.contains(floatProperty.getName());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AnimSpecialConfig queryAndCreateSpecial(FloatProperty floatProperty) {
        return queryAndCreateSpecial(floatProperty, true);
    }

    public AnimConfig removeListeners(TransitionListener... transitionListenerArr) {
        if (transitionListenerArr.length == 0) {
            this.listeners.clear();
        } else {
            this.listeners.removeAll(Arrays.asList(transitionListenerArr));
        }
        return this;
    }

    public AnimConfig setDelay(long j10) {
        this.delay = j10;
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AnimConfig setEase(EaseManager.EaseStyle easeStyle) {
        this.ease = easeStyle;
        return this;
    }

    public AnimConfig setFromSpeed(float f10) {
        this.fromSpeed = f10;
        return this;
    }

    public AnimConfig setMinDuration(long j10) {
        this.minDuration = j10;
        return this;
    }

    public void setObserverLooper(@Nullable Looper looper) {
        this.mObserverLooper = looper;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AnimConfig setSpecial(String str, long j10, float... fArr) {
        return setSpecial(str, (EaseManager.EaseStyle) null, j10, fArr);
    }

    public AnimConfig setTag(Object obj) {
        this.tag = obj;
        return this;
    }

    public AnimConfig setTintMode(int i10) {
        this.tintMode = i10;
        return this;
    }

    public String toString() {
        return "AnimConfig@" + hashCode() + "{\n\t\tdelay=" + this.delay + ", minDuration=" + this.minDuration + ", ease=" + this.ease + ",\n\t\tfromSpeed=" + this.fromSpeed + ", startImmediately=" + this.startImmediately + ", tintMode=" + this.tintMode + ", tag=" + this.tag + ",\n\t\tflags=" + this.flags + ", listeners=" + this.listeners + ", focusP=" + ((Object) CommonUtils.setToString(this.mFocusPropertyNames)) + ",\n\t\tspecialNameMap=" + ((Object) CommonUtils.mapToString(this.mSpecialNameMap, "    ")) + "\n\t}";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public AnimConfig(boolean z4) {
        this.fromSpeed = Float.MAX_VALUE;
        this.startImmediately = true;
        this.mFocusPropertyNames = null;
        this.mObserverLooper = null;
        this.tintMode = -1;
        if (z4) {
            this.mSpecialNameMap = null;
            this.listeners = null;
        } else {
            this.mSpecialNameMap = new HashMap();
            this.listeners = new HashSet<>();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public AnimSpecialConfig getSpecialConfig(String str) {
        return queryAndCreateSpecial(str, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public AnimSpecialConfig queryAndCreateSpecial(String str) {
        return queryAndCreateSpecial(str, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Deprecated
    public AnimConfig setEase(int i10, float... fArr) {
        EaseManager.EaseStyle style = EaseManager.getStyle(i10, fArr);
        this.ease = style;
        if ((style instanceof EaseManager.DurationMotionEaseStyle) && (fArr == null || fArr.length == 0)) {
            style.setFactors(300.0d);
            LogUtils.logThread(CommonUtils.TAG, "Folme use warning!! You can't setEase " + FolmeEase.getStyleName(i10) + " by style without factors, trace:" + Log.getStackTraceString(new Throwable()));
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public AnimConfig setSpecial(String str, EaseManager.EaseStyle easeStyle, float... fArr) {
        return setSpecial(str, easeStyle, 0L, fArr);
    }

    private AnimSpecialConfig queryAndCreateSpecial(@Nullable FloatProperty floatProperty, boolean z4) {
        if (floatProperty == null) {
            return null;
        }
        return queryAndCreateSpecial(floatProperty.getName(), z4);
    }

    public AnimConfig setSpecial(String str, EaseManager.EaseStyle easeStyle, long j10, float... fArr) {
        setSpecial(queryAndCreateSpecial(str, true), easeStyle, j10, fArr);
        return this;
    }

    private AnimSpecialConfig queryAndCreateSpecial(String str, boolean z4) {
        AnimSpecialConfig animSpecialConfig = this.mSpecialNameMap.get(str);
        if (animSpecialConfig != null || !z4) {
            return animSpecialConfig;
        }
        AnimSpecialConfig animSpecialConfig2 = new AnimSpecialConfig();
        this.mSpecialNameMap.put(str, animSpecialConfig2);
        return animSpecialConfig2;
    }

    public void addFocusPropertyForComplete(FloatProperty... floatPropertyArr) {
        if (floatPropertyArr == null || floatPropertyArr.length <= 0) {
            return;
        }
        if (this.mFocusPropertyNames == null) {
            this.mFocusPropertyNames = new HashSet();
        }
        for (FloatProperty floatProperty : floatPropertyArr) {
            this.mFocusPropertyNames.add(floatProperty.getName());
        }
    }

    public AnimConfig setSpecial(FloatProperty floatProperty, long j10, float... fArr) {
        return setSpecial(floatProperty, (EaseManager.EaseStyle) null, j10, fArr);
    }

    public AnimConfig setSpecial(FloatProperty floatProperty, EaseManager.EaseStyle easeStyle, float... fArr) {
        setSpecial(floatProperty, easeStyle, -1L, fArr);
        return this;
    }

    public AnimConfig setSpecial(FloatProperty floatProperty, EaseManager.EaseStyle easeStyle, long j10, float... fArr) {
        setSpecial(queryAndCreateSpecial(floatProperty, true), easeStyle, j10, fArr);
        return this;
    }

    public void setSpecial(AnimSpecialConfig animSpecialConfig, EaseManager.EaseStyle easeStyle, long j10, float... fArr) {
        if (easeStyle != null) {
            animSpecialConfig.setEase(easeStyle);
        }
        if (j10 > 0) {
            animSpecialConfig.setDelay(j10);
        }
        if (fArr.length > 0) {
            animSpecialConfig.setFromSpeed(fArr[0]);
        }
    }

    public void addFocusPropertyForComplete(AnimConfig animConfig) {
        if (animConfig.mFocusPropertyNames != null) {
            if (this.mFocusPropertyNames == null) {
                this.mFocusPropertyNames = new HashSet();
            }
            this.mFocusPropertyNames.addAll(animConfig.mFocusPropertyNames);
        }
    }

    public AnimConfig(AnimConfig animConfig) {
        this(false);
        copy(animConfig);
    }

    public AnimConfig setSpecial(FloatProperty floatProperty, AnimSpecialConfig animSpecialConfig) {
        if (animSpecialConfig != null) {
            this.mSpecialNameMap.put(floatProperty.getName(), animSpecialConfig);
        } else {
            this.mSpecialNameMap.remove(floatProperty.getName());
        }
        return this;
    }

    public AnimConfig setSpecial(String str, AnimSpecialConfig animSpecialConfig) {
        if (animSpecialConfig != null) {
            this.mSpecialNameMap.put(str, animSpecialConfig);
        } else {
            this.mSpecialNameMap.remove(str);
        }
        return this;
    }
}
