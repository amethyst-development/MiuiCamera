package miuix.animation.base;

import android.util.Log;
import miuix.animation.internal.DesignReview;
import miuix.animation.listener.TransitionListener;
import miuix.animation.property.FloatProperty;
import miuix.animation.utils.CommonUtils;
import miuix.animation.utils.EaseManager;

/* JADX INFO: loaded from: classes6.dex */
public class AnimSpecialConfig extends AnimConfig implements DesignReview {
    public boolean hasSetSafeValue;
    public double maxValue;
    public double minValue;

    public AnimSpecialConfig() {
        super(true);
    }

    @Override // miuix.animation.base.AnimConfig
    @Deprecated
    public AnimConfig addListeners(TransitionListener... transitionListenerArr) {
        Log.w(CommonUtils.TAG, "warning: AnimSpecialConfig should not use addListeners trace:" + Log.getStackTraceString(new Throwable()));
        return this;
    }

    @Override // miuix.animation.base.AnimConfig, miuix.animation.internal.DesignReview
    public String getDesignInfo() {
        StringBuilder sb2 = new StringBuilder("{\"ease\": ");
        sb2.append(this.ease.getDesignInfo());
        if (this.delay > 0) {
            sb2.append(", \"delay\": ");
            sb2.append(this.delay);
        }
        sb2.append("}");
        return sb2.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // miuix.animation.base.AnimConfig
    @Deprecated
    public AnimSpecialConfig getSpecialConfig(String str) {
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // miuix.animation.base.AnimConfig
    @Deprecated
    public AnimSpecialConfig queryAndCreateSpecial(String str) {
        return this;
    }

    public AnimSpecialConfig setMinAndMax(double d, double d10) {
        this.hasSetSafeValue = true;
        if (d > d10) {
            this.minValue = d10;
            this.maxValue = d;
        } else {
            this.minValue = d;
            this.maxValue = d10;
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // miuix.animation.base.AnimConfig
    @Deprecated
    public AnimConfig setSpecial(String str, AnimSpecialConfig animSpecialConfig) {
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // miuix.animation.base.AnimConfig
    @Deprecated
    public AnimSpecialConfig getSpecialConfig(FloatProperty floatProperty) {
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // miuix.animation.base.AnimConfig
    @Deprecated
    public AnimSpecialConfig queryAndCreateSpecial(FloatProperty floatProperty) {
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // miuix.animation.base.AnimConfig
    @Deprecated
    public AnimConfig setSpecial(FloatProperty floatProperty, AnimSpecialConfig animSpecialConfig) {
        return this;
    }

    public AnimSpecialConfig setSpecial(long j10, float... fArr) {
        super.setSpecial(this, (EaseManager.EaseStyle) null, j10, fArr);
        return this;
    }

    public AnimSpecialConfig setSpecial(EaseManager.EaseStyle easeStyle, float... fArr) {
        super.setSpecial(this, easeStyle, -1L, fArr);
        return this;
    }

    public AnimSpecialConfig setSpecial(EaseManager.EaseStyle easeStyle, long j10, float... fArr) {
        super.setSpecial(this, easeStyle, j10, fArr);
        return this;
    }

    @Override // miuix.animation.base.AnimConfig
    public AnimConfig setSpecial(String str, long j10, float... fArr) {
        super.setSpecial(this, (EaseManager.EaseStyle) null, j10, fArr);
        return this;
    }

    @Override // miuix.animation.base.AnimConfig
    public AnimConfig setSpecial(String str, EaseManager.EaseStyle easeStyle, float... fArr) {
        super.setSpecial(this, easeStyle, -1L, fArr);
        return this;
    }

    @Override // miuix.animation.base.AnimConfig
    public AnimConfig setSpecial(String str, EaseManager.EaseStyle easeStyle, long j10, float... fArr) {
        super.setSpecial(this, easeStyle, j10, fArr);
        return this;
    }

    @Override // miuix.animation.base.AnimConfig
    public AnimConfig setSpecial(FloatProperty floatProperty, long j10, float... fArr) {
        super.setSpecial(this, (EaseManager.EaseStyle) null, j10, fArr);
        return this;
    }

    @Override // miuix.animation.base.AnimConfig
    public AnimConfig setSpecial(FloatProperty floatProperty, EaseManager.EaseStyle easeStyle, float... fArr) {
        super.setSpecial(this, easeStyle, -1L, fArr);
        return this;
    }

    @Override // miuix.animation.base.AnimConfig
    public AnimConfig setSpecial(FloatProperty floatProperty, EaseManager.EaseStyle easeStyle, long j10, float... fArr) {
        super.setSpecial(this, easeStyle, j10, fArr);
        return this;
    }
}
