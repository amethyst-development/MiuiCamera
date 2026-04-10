package miuix.animation.easing;

import miuix.animation.FolmeEase;
import miuix.animation.function.Differentiable;
import miuix.animation.motion.Motion;
import miuix.animation.motion.PerlinMotion;

/* JADX INFO: loaded from: classes6.dex */
public class PerlinEasing implements FolmeEase {
    public static final Differentiable INTERPOLATOR = PerlinMotion.INTERPOLATOR;
    public static final Differentiable INTERPOLATOR2 = PerlinMotion.INTERPOLATOR2;
    private final double duration;
    private final Differentiable interpolator;
    private final double range;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PerlinEasing(double d, double d10) {
        this(d, d10, INTERPOLATOR);
    }

    @Override // miuix.animation.FolmeEase
    public Motion newMotion() {
        return new PerlinMotion(this.duration, this.range, this.interpolator);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public PerlinEasing(double d, double d10, Differentiable differentiable) {
        this.duration = d;
        this.range = d10;
        this.interpolator = differentiable;
    }
}
