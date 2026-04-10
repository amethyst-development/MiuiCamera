package miuix.animation.easing;

import A.C0542c0;
import miuix.animation.function.Accelerate;
import miuix.animation.motion.FunctionMotion;
import miuix.animation.motion.Motion;
import miuix.animation.motion.ScaleMotion;

/* JADX INFO: loaded from: classes6.dex */
public class AccelerateEasing implements SimpleEasing {
    private final double duration;
    private final double factor;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AccelerateEasing() {
        this(1.0d);
    }

    @Override // miuix.animation.easing.SimpleEasing
    public final double duration() {
        return this.duration;
    }

    @Override // miuix.animation.FolmeEase
    public Motion newMotion() {
        return new ScaleMotion(new FunctionMotion(new Accelerate(this.factor)), 1.0d, this.duration);
    }

    @Override // miuix.animation.easing.SimpleEasing
    public double startSpeed() {
        return 0.0d;
    }

    public String toString() {
        return C0542c0.j(new StringBuilder("Accelerate("), this.duration, ")");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public AccelerateEasing(double d) {
        if (d <= 0.0d) {
            throw new IllegalArgumentException("duration must be positive");
        }
        this.factor = 1.0d;
        this.duration = d;
    }

    public AccelerateEasing(double d, double d10) {
        if (d10 > 0.0d) {
            this.factor = Math.max(0.0d, d);
            this.duration = d10;
            return;
        }
        throw new IllegalArgumentException("duration must be positive");
    }
}
